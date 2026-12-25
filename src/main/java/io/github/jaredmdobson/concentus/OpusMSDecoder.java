package io.github.jaredmdobson.concentus;

public class OpusMSDecoder {
   ChannelLayout layout = new ChannelLayout();
   OpusDecoder[] decoders = null;

   private OpusMSDecoder(int var1, int var2) {
      this.decoders = new OpusDecoder[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         this.decoders[var3] = new OpusDecoder();
      }
   }

   int opus_multistream_decoder_init(int var1, int var2, int var3, int var4, short[] var5) {
      int var8 = 0;
      if (var2 <= 255 && var2 >= 1 && var4 <= var3 && var3 >= 1 && var4 >= 0 && var3 <= 255 - var4) {
         this.layout.nb_channels = var2;
         this.layout.nb_streams = var3;
         this.layout.nb_coupled_streams = var4;

         for (int var6 = 0; var6 < this.layout.nb_channels; var6++) {
            this.layout.mapping[var6] = var5[var6];
         }

         if (OpusMultistream.validate_layout(this.layout) == 0) {
            throw new IllegalArgumentException("Invalid surround channel layout");
         }

         int var9;
         for (var9 = 0; var9 < this.layout.nb_coupled_streams; var9++) {
            int var7 = this.decoders[var8].opus_decoder_init(var1, 2);
            if (var7 != OpusError.OPUS_OK) {
               return var7;
            }

            var8++;
         }

         while (var9 < this.layout.nb_streams) {
            int var10 = this.decoders[var8].opus_decoder_init(var1, 1);
            if (var10 != OpusError.OPUS_OK) {
               return var10;
            }

            var8++;
            var9++;
         }

         return OpusError.OPUS_OK;
      } else {
         throw new IllegalArgumentException("Invalid channel or coupled stream count");
      }
   }

   public static OpusMSDecoder create(int var0, int var1, int var2, int var3, short[] var4) throws OpusException {
      if (var1 <= 255 && var1 >= 1 && var3 <= var2 && var2 >= 1 && var3 >= 0 && var2 <= 255 - var3) {
         OpusMSDecoder var6 = new OpusMSDecoder(var2, var3);
         int var5 = var6.opus_multistream_decoder_init(var0, var1, var2, var3, var4);
         if (var5 == OpusError.OPUS_OK) {
            return var6;
         } else if (var5 == OpusError.OPUS_BAD_ARG) {
            throw new IllegalArgumentException("Bad argument while creating MS decoder");
         } else {
            throw new OpusException("Could not create MS decoder", var5);
         }
      } else {
         throw new IllegalArgumentException("Invalid channel / stream configuration");
      }
   }

   static int opus_multistream_packet_validate(byte[] var0, int var1, int var2, int var3, int var4) {
      BoxedValueByte var7 = new BoxedValueByte((byte)0);
      short[] var8 = new short[48];
      int var9 = 0;
      BoxedValueInt var10 = new BoxedValueInt(0);
      BoxedValueInt var11 = new BoxedValueInt(0);

      for (int var5 = 0; var5 < var3; var5++) {
         if (var2 <= 0) {
            return OpusError.OPUS_INVALID_PACKET;
         }

         int var6 = OpusPacketInfo.opus_packet_parse_impl(var0, var1, var2, var5 != var3 - 1 ? 1 : 0, var7, (byte[][])null, 0, var8, 0, var11, var10);
         if (var6 < 0) {
            return var6;
         }

         int var12 = OpusPacketInfo.getNumSamples(var0, var1, var10.Val, var4);
         if (var5 != 0 && var9 != var12) {
            return OpusError.OPUS_INVALID_PACKET;
         }

         var9 = var12;
         var1 += var10.Val;
         var2 -= var10.Val;
      }

      return var9;
   }

   int opus_multistream_decode_native(byte[] var1, int var2, int var3, short[] var4, int var5, int var6, int var7, int var8) {
      boolean var13 = false;
      int var9 = this.getSampleRate();
      var6 = Inlines.IMIN(var6, var9 / 25 * 3);
      short[] var14 = new short[2 * var6];
      int var12 = 0;
      if (var3 == 0) {
         var13 = true;
      }

      if (var3 < 0) {
         return OpusError.OPUS_BAD_ARG;
      }

      if (!var13 && var3 < 2 * this.layout.nb_streams - 1) {
         return OpusError.OPUS_INVALID_PACKET;
      }

      if (!var13) {
         int var15 = opus_multistream_packet_validate(var1, var2, var3, this.layout.nb_streams, var9);
         if (var15 < 0) {
            return var15;
         }

         if (var15 > var6) {
            return OpusError.OPUS_BUFFER_TOO_SMALL;
         }
      }

      for (int var10 = 0; var10 < this.layout.nb_streams; var10++) {
         OpusDecoder var21 = this.decoders[var12++];
         if (!var13 && var3 <= 0) {
            return OpusError.OPUS_INTERNAL_ERROR;
         }

         BoxedValueInt var17 = new BoxedValueInt(0);
         int var16 = var21.opus_decode_native(var1, var2, var3, var14, 0, var6, var7, var10 != this.layout.nb_streams - 1 ? 1 : 0, var17, var8);
         var2 += var17.Val;
         var3 -= var17.Val;
         if (var16 <= 0) {
            return var16;
         }

         var6 = var16;
         if (var10 >= this.layout.nb_coupled_streams) {
            int var25 = -1;

            int var23;
            while ((var23 = OpusMultistream.get_mono_channel(this.layout, var10, var25)) != -1) {
               opus_copy_channel_out_short(var4, var5, this.layout.nb_channels, var23, var14, 0, 1, var6);
               var25 = var23;
            }
         } else {
            int var19 = -1;

            int var18;
            while ((var18 = OpusMultistream.get_left_channel(this.layout, var10, var19)) != -1) {
               opus_copy_channel_out_short(var4, var5, this.layout.nb_channels, var18, var14, 0, 2, var6);
               var19 = var18;
            }

            var19 = -1;

            while ((var18 = OpusMultistream.get_right_channel(this.layout, var10, var19)) != -1) {
               opus_copy_channel_out_short(var4, var5, this.layout.nb_channels, var18, var14, 1, 2, var6);
               var19 = var18;
            }
         }
      }

      for (int var11 = 0; var11 < this.layout.nb_channels; var11++) {
         if (this.layout.mapping[var11] == 255) {
            opus_copy_channel_out_short(var4, var5, this.layout.nb_channels, var11, null, 0, 0, var6);
         }
      }

      return var6;
   }

   static void opus_copy_channel_out_short(short[] var0, int var1, int var2, int var3, short[] var4, int var5, int var6, int var7) {
      if (var4 != null) {
         for (int var8 = 0; var8 < var7; var8++) {
            var0[var8 * var2 + var3 + var1] = var4[var8 * var6 + var5];
         }
      } else {
         for (int var9 = 0; var9 < var7; var9++) {
            var0[var9 * var2 + var3 + var1] = 0;
         }
      }
   }

   public int decodeMultistream(byte[] var1, int var2, int var3, short[] var4, int var5, int var6, int var7) {
      return this.opus_multistream_decode_native(var1, var2, var3, var4, var5, var6, var7, 0);
   }

   public OpusBandwidth getBandwidth() {
      if (this.decoders != null && this.decoders.length != 0) {
         return this.decoders[0].getBandwidth();
      } else {
         throw new IllegalStateException("Decoder not initialized");
      }
   }

   public int getSampleRate() {
      if (this.decoders != null && this.decoders.length != 0) {
         return this.decoders[0].getSampleRate();
      } else {
         throw new IllegalStateException("Decoder not initialized");
      }
   }

   public int getGain() {
      if (this.decoders != null && this.decoders.length != 0) {
         return this.decoders[0].getGain();
      } else {
         throw new IllegalStateException("Decoder not initialized");
      }
   }

   public void setGain(int var1) {
      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         this.decoders[var2].setGain(var1);
      }
   }

   public int getLastPacketDuration() {
      return this.decoders != null && this.decoders.length != 0 ? this.decoders[0].getLastPacketDuration() : OpusError.OPUS_INVALID_STATE;
   }

   public int getFinalRange() {
      int var1 = 0;

      for (int var2 = 0; var2 < this.layout.nb_streams; var2++) {
         var1 ^= this.decoders[var2].getFinalRange();
      }

      return var1;
   }

   public void ResetState() {
      for (int var1 = 0; var1 < this.layout.nb_streams; var1++) {
         this.decoders[var1].resetState();
      }
   }

   public OpusDecoder GetMultistreamDecoderState(int var1) {
      return this.decoders[var1];
   }
}
