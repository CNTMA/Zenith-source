package io.github.jaredmdobson.concentus;

public class OpusDecoder {
   int channels;
   int Fs;
   final DecControlState DecControl = new DecControlState();
   int decode_gain;
   int stream_channels;
   OpusBandwidth bandwidth;
   OpusMode mode;
   OpusMode prev_mode;
   int frame_size;
   int prev_redundancy;
   int last_packet_duration;
   int rangeFinal;
   SilkDecoder SilkDecoder = new SilkDecoder();
   CeltDecoder Celt_Decoder = new CeltDecoder();
   private static final byte[] SILENCE = new byte[]{-1, -1};

   OpusDecoder() {
   }

   void reset() {
      this.channels = 0;
      this.Fs = 0;
      this.DecControl.Reset();
      this.decode_gain = 0;
      this.partialReset();
   }

   void partialReset() {
      this.stream_channels = 0;
      this.bandwidth = OpusBandwidth.OPUS_BANDWIDTH_UNKNOWN;
      this.mode = OpusMode.MODE_UNKNOWN;
      this.prev_mode = OpusMode.MODE_UNKNOWN;
      this.frame_size = 0;
      this.prev_redundancy = 0;
      this.last_packet_duration = 0;
      this.rangeFinal = 0;
   }

   int opus_decoder_init(int var1, int var2) {
      if ((var1 == 48000 || var1 == 24000 || var1 == 16000 || var1 == 12000 || var1 == 8000) && (var2 == 1 || var2 == 2)) {
         this.reset();
         SilkDecoder var3 = this.SilkDecoder;
         CeltDecoder var4 = this.Celt_Decoder;
         this.stream_channels = this.channels = var2;
         this.Fs = var1;
         this.DecControl.API_sampleRate = this.Fs;
         this.DecControl.nChannelsAPI = this.channels;
         int var5 = DecodeAPI.silk_InitDecoder(var3);
         if (var5 != 0) {
            return OpusError.OPUS_INTERNAL_ERROR;
         }

         var5 = var4.celt_decoder_init(var1, var2);
         if (var5 != OpusError.OPUS_OK) {
            return OpusError.OPUS_INTERNAL_ERROR;
         }

         var4.SetSignalling(0);
         this.prev_mode = OpusMode.MODE_UNKNOWN;
         this.frame_size = var1 / 400;
         return OpusError.OPUS_OK;
      } else {
         return OpusError.OPUS_BAD_ARG;
      }
   }

   public OpusDecoder(int var1, int var2) throws OpusException {
      if (var1 != 48000 && var1 != 24000 && var1 != 16000 && var1 != 12000 && var1 != 8000) {
         throw new IllegalArgumentException("Sample rate is invalid (must be 8/12/16/24/48 Khz)");
      }

      if (var2 != 1 && var2 != 2) {
         throw new IllegalArgumentException("Number of channels must be 1 or 2");
      }

      int var3 = this.opus_decoder_init(var1, var2);
      if (var3 != OpusError.OPUS_OK) {
         if (var3 == OpusError.OPUS_BAD_ARG) {
            throw new IllegalArgumentException("OPUS_BAD_ARG when creating decoder");
         } else {
            throw new OpusException("Error while initializing decoder", var3);
         }
      }
   }

   int opus_decode_frame(byte[] var1, int var2, int var3, short[] var4, int var5, int var6, int var7) {
      int var11 = 0;
      int var12 = 0;
      EntropyCoder var13 = new EntropyCoder();
      short[] var21 = null;
      boolean var26 = false;
      int var28 = 0;
      byte var29 = 0;
      int var30 = 0;
      int var37 = 0;
      SilkDecoder var8 = this.SilkDecoder;
      CeltDecoder var9 = this.Celt_Decoder;
      int var35 = this.Fs / 50;
      int var34 = var35 >> 1;
      int var33 = var34 >> 1;
      int var32 = var33 >> 1;
      if (var6 < var32) {
         return OpusError.OPUS_BUFFER_TOO_SMALL;
      }

      var6 = Inlines.IMIN(var6, this.Fs / 25 * 3);
      if (var3 <= 1) {
         var1 = null;
         var6 = Inlines.IMIN(var6, this.frame_size);
      }

      int var24;
      OpusMode var25;
      if (var1 != null) {
         var24 = this.frame_size;
         var25 = this.mode;
         var13.dec_init(var1, var2, var3);
      } else {
         var24 = var6;
         var25 = this.prev_mode;
         if (var25 == OpusMode.MODE_UNKNOWN) {
            for (int var51 = var5; var51 < var5 + var24 * this.channels; var51++) {
               var4[var51] = 0;
            }

            return var24;
         }

         if (var24 > var35) {
            do {
               int var56 = this.opus_decode_frame(null, 0, 0, var4, var5, Inlines.IMIN(var24, var35), 0);
               if (var56 < 0) {
                  return var56;
               }

               var5 += var56 * this.channels;
               var24 -= var56;
            } while (var24 > 0);

            return var6;
         }

         if (var24 < var35) {
            if (var24 > var34) {
               var24 = var34;
            } else if (var25 != OpusMode.MODE_SILK_ONLY && var24 > var33 && var24 < var34) {
               var24 = var33;
            }
         }
      }

      int var38 = var25 != OpusMode.MODE_CELT_ONLY && var6 >= var34 ? 1 : 0;
      int var17 = 0;
      int var19 = 0;
      if (var1 != null
         && this.prev_mode != OpusMode.MODE_UNKNOWN
         && this.prev_mode != OpusMode.MODE_AUTO
         && (
            var25 == OpusMode.MODE_CELT_ONLY && this.prev_mode != OpusMode.MODE_CELT_ONLY && this.prev_redundancy == 0
               || var25 != OpusMode.MODE_CELT_ONLY && this.prev_mode == OpusMode.MODE_CELT_ONLY
         )) {
         var26 = true;
         if (var25 == OpusMode.MODE_CELT_ONLY) {
            var19 = var33 * this.channels;
         } else {
            var17 = var33 * this.channels;
         }
      }

      short[] var20 = new short[var19];
      if (var26 && var25 == OpusMode.MODE_CELT_ONLY) {
         var21 = var20;
         this.opus_decode_frame(null, 0, 0, var21, 0, Inlines.IMIN(var33, var24), 0);
      }

      if (var24 > var6) {
         return OpusError.OPUS_BAD_ARG;
      }

      var6 = var24;
      int var15 = var25 != OpusMode.MODE_CELT_ONLY && var38 == 0 ? Inlines.IMAX(var34, var6) * this.channels : 0;
      short[] var16 = new short[var15];
      if (var25 != OpusMode.MODE_CELT_ONLY) {
         int var42 = 0;
         short[] var41;
         if (var38 != 0) {
            var41 = var4;
            var42 = var5;
         } else {
            var41 = var16;
            var42 = 0;
         }

         if (this.prev_mode == OpusMode.MODE_CELT_ONLY) {
            DecodeAPI.silk_InitDecoder(var8);
         }

         this.DecControl.payloadSize_ms = Inlines.IMAX(10, 1000 * var24 / this.Fs);
         if (var1 != null) {
            this.DecControl.nChannelsInternal = this.stream_channels;
            if (var25 == OpusMode.MODE_SILK_ONLY) {
               if (this.bandwidth == OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND) {
                  this.DecControl.internalSampleRate = 8000;
               } else if (this.bandwidth == OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND) {
                  this.DecControl.internalSampleRate = 12000;
               } else if (this.bandwidth == OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND) {
                  this.DecControl.internalSampleRate = 16000;
               } else {
                  this.DecControl.internalSampleRate = 16000;
                  Inlines.OpusAssert(false);
               }
            } else {
               this.DecControl.internalSampleRate = 16000;
            }
         }

         int var39 = var1 == null ? 1 : 2 * var7;
         int var40 = 0;

         do {
            int var43 = var40 == 0 ? 1 : 0;
            BoxedValueInt var44 = new BoxedValueInt(0);
            var11 = DecodeAPI.silk_Decode(var8, this.DecControl, var39, var43, var13, var41, var42, var44);
            int var14 = var44.Val;
            if (var11 != 0) {
               if (var39 == 0) {
                  return OpusError.OPUS_INTERNAL_ERROR;
               }

               var14 = var6;
               Arrays.MemSetWithOffset(var41, (short)0, var42, var6 * this.channels);
            }

            var42 += var14 * this.channels;
            var40 += var14;
         } while (var40 < var6);
      }

      byte var27 = 0;
      if (var7 == 0 && var25 != OpusMode.MODE_CELT_ONLY && var1 != null && var13.tell() + 17 + 20 * (this.mode == OpusMode.MODE_HYBRID ? 1 : 0) <= 8 * var3) {
         if (var25 == OpusMode.MODE_HYBRID) {
            var28 = var13.dec_bit_logp(12L);
         } else {
            var28 = 1;
         }

         if (var28 != 0) {
            var30 = var13.dec_bit_logp(1L);
            var29 = (byte)(var25 == OpusMode.MODE_HYBRID ? (int)var13.dec_uint(256L) + 2 : var3 - (var13.tell() + 7 >> 3));
            var3 -= var29;
            if (var3 * 8 < var13.tell()) {
               var3 = 0;
               var29 = 0;
               var28 = 0;
            }

            var13.storage -= var29;
         }
      }

      if (var25 != OpusMode.MODE_CELT_ONLY) {
         var27 = 17;
      }

      int var53 = 21;
      switch (this.bandwidth) {
         case OPUS_BANDWIDTH_NARROWBAND:
            var53 = 13;
            break;
         case OPUS_BANDWIDTH_MEDIUMBAND:
         case OPUS_BANDWIDTH_WIDEBAND:
            var53 = 17;
            break;
         case OPUS_BANDWIDTH_SUPERWIDEBAND:
            var53 = 19;
            break;
         case OPUS_BANDWIDTH_FULLBAND:
            var53 = 21;
      }

      var9.SetEndBand(var53);
      var9.SetChannels(this.stream_channels);
      if (var28 != 0) {
         var26 = false;
         var17 = 0;
      }

      short[] var18 = new short[var17];
      if (var26 && var25 != OpusMode.MODE_CELT_ONLY) {
         var21 = var18;
         this.opus_decode_frame(null, 0, 0, var21, 0, Inlines.IMIN(var33, var24), 0);
      }

      int var22 = var28 != 0 ? var33 * this.channels : 0;
      short[] var23 = new short[var22];
      if (var28 != 0 && var30 != 0) {
         var9.SetStartBand(0);
         var9.celt_decode_with_ec(var1, var2 + var3, var29, var23, 0, var33, null, 0);
         var37 = var9.GetFinalRange();
      }

      var9.SetStartBand(var27);
      if (var25 != OpusMode.MODE_SILK_ONLY) {
         var53 = Inlines.IMIN(var35, var6);
         if (var25 != this.prev_mode && this.prev_mode != OpusMode.MODE_AUTO && this.prev_mode != OpusMode.MODE_UNKNOWN && this.prev_redundancy == 0) {
            var9.ResetState();
         }

         var12 = var9.celt_decode_with_ec(var7 != 0 ? null : var1, var2, var3, var4, var5, var53, var13, var38);
      } else {
         if (var38 == 0) {
            for (int var10 = var5; var10 < var6 * this.channels + var5; var10++) {
               var4[var10] = 0;
            }
         }

         if (this.prev_mode == OpusMode.MODE_HYBRID && (var28 == 0 || var30 == 0 || this.prev_redundancy == 0)) {
            var9.SetStartBand(0);
            var9.celt_decode_with_ec(SILENCE, 0, 2, var4, var5, var32, null, var38);
         }
      }

      if (var25 != OpusMode.MODE_CELT_ONLY && var38 == 0) {
         for (int var47 = 0; var47 < var6 * this.channels; var47++) {
            var4[var5 + var47] = Inlines.SAT16(Inlines.ADD32(var4[var5 + var47], var16[var47]));
         }
      }

      int[] var36 = var9.GetMode().window;
      if (var28 != 0 && var30 == 0) {
         var9.ResetState();
         var9.SetStartBand(0);
         var9.celt_decode_with_ec(var1, var2 + var3, var29, var23, 0, var33, null, 0);
         var37 = var9.GetFinalRange();
         CodecHelpers.smooth_fade(
            var4,
            var5 + this.channels * (var6 - var32),
            var23,
            this.channels * var32,
            var4,
            var5 + this.channels * (var6 - var32),
            var32,
            this.channels,
            var36,
            this.Fs
         );
      }

      if (var28 != 0 && var30 != 0) {
         for (int var31 = 0; var31 < this.channels; var31++) {
            for (int var48 = 0; var48 < var32; var48++) {
               var4[this.channels * var48 + var31 + var5] = var23[this.channels * var48 + var31];
            }
         }

         CodecHelpers.smooth_fade(
            var23, this.channels * var32, var4, var5 + this.channels * var32, var4, var5 + this.channels * var32, var32, this.channels, var36, this.Fs
         );
      }

      if (var26) {
         if (var24 >= var33) {
            for (int var49 = 0; var49 < this.channels * var32; var49++) {
               var4[var49] = var21[var49];
            }

            CodecHelpers.smooth_fade(
               var21, this.channels * var32, var4, var5 + this.channels * var32, var4, var5 + this.channels * var32, var32, this.channels, var36, this.Fs
            );
         } else {
            CodecHelpers.smooth_fade(var21, 0, var4, var5, var4, var5, var32, this.channels, var36, this.Fs);
         }
      }

      if (this.decode_gain != 0) {
         var53 = Inlines.celt_exp2(Inlines.MULT16_16_P15(21771, this.decode_gain));

         for (int var50 = var5; var50 < var5 + var6 * this.channels; var50++) {
            int var57 = Inlines.MULT16_32_P16(var4[var50], var53);
            var4[var50] = (short)Inlines.SATURATE(var57, 32767);
         }
      }

      if (var3 <= 1) {
         this.rangeFinal = 0;
      } else {
         this.rangeFinal = (int)var13.rng ^ var37;
      }

      this.prev_mode = var25;
      this.prev_redundancy = var28 != 0 && var30 == 0 ? 1 : 0;
      return var12 < 0 ? var12 : var24;
   }

   int opus_decode_native(byte[] var1, int var2, int var3, short[] var4, int var5, int var6, int var7, int var8, BoxedValueInt var9, int var10) {
      var9.Val = 0;
      short[] var19 = new short[48];
      if (var7 >= 0 && var7 <= 1) {
         if ((var7 != 0 || var3 == 0 || var1 == null) && var6 % (this.Fs / 400) != 0) {
            return OpusError.OPUS_BAD_ARG;
         }

         if (var3 != 0 && var1 != null) {
            if (var3 < 0) {
               return OpusError.OPUS_BAD_ARG;
            }

            OpusMode var18 = OpusPacketInfo.getEncoderMode(var1, var2);
            OpusBandwidth var17 = OpusPacketInfo.getBandwidth(var1, var2);
            int var15 = OpusPacketInfo.getNumSamplesPerFrame(var1, var2, this.Fs);
            int var16 = OpusPacketInfo.getNumEncodedChannels(var1, var2);
            BoxedValueByte var26 = new BoxedValueByte((byte)0);
            BoxedValueInt var27 = new BoxedValueInt(0);
            int var13 = OpusPacketInfo.opus_packet_parse_impl(var1, var2, var3, var8, var26, (byte[][])null, 0, var19, 0, var27, var9);
            int var14 = var27.Val;
            if (var13 < 0) {
               return var13;
            }

            var2 += var14;
            if (var7 != 0) {
               BoxedValueInt var28 = new BoxedValueInt(0);
               if (var6 >= var15 && var18 != OpusMode.MODE_CELT_ONLY && this.mode != OpusMode.MODE_CELT_ONLY) {
                  int var23 = this.last_packet_duration;
                  if (var6 - var15 != 0) {
                     int var24 = this.opus_decode_native(null, 0, 0, var4, var5, var6 - var15, 0, 0, var28, var10);
                     if (var24 < 0) {
                        this.last_packet_duration = var23;
                        return var24;
                     }

                     Inlines.OpusAssert(var24 == var6 - var15);
                  }

                  this.mode = var18;
                  this.bandwidth = var17;
                  this.frame_size = var15;
                  this.stream_channels = var16;
                  int var29 = this.opus_decode_frame(var1, var2, var19[0], var4, var5 + this.channels * (var6 - var15), var15, 1);
                  if (var29 < 0) {
                     return var29;
                  }

                  this.last_packet_duration = var6;
                  return var6;
               } else {
                  return this.opus_decode_native(null, 0, 0, var4, var5, var6, 0, 0, var28, var10);
               }
            } else {
               if (var13 * var15 > var6) {
                  return OpusError.OPUS_BUFFER_TOO_SMALL;
               }

               this.mode = var18;
               this.bandwidth = var17;
               this.frame_size = var15;
               this.stream_channels = var16;
               int var12 = 0;

               for (int var11 = 0; var11 < var13; var11++) {
                  int var22 = this.opus_decode_frame(var1, var2, var19[var11], var4, var5 + var12 * this.channels, var6 - var12, 0);
                  if (var22 < 0) {
                     return var22;
                  }

                  Inlines.OpusAssert(var22 == var15);
                  var2 += var19[var11];
                  var12 += var22;
               }

               this.last_packet_duration = var12;
               return var12;
            }
         } else {
            int var20 = 0;

            do {
               int var21 = this.opus_decode_frame(null, 0, 0, var4, var5 + var20 * this.channels, var6 - var20, 0);
               if (var21 < 0) {
                  return var21;
               }

               var20 += var21;
            } while (var20 < var6);

            Inlines.OpusAssert(var20 == var6);
            this.last_packet_duration = var20;
            return var20;
         }
      } else {
         return OpusError.OPUS_BAD_ARG;
      }
   }

   public int decode(byte[] var1, int var2, int var3, short[] var4, int var5, int var6, boolean var7) throws OpusException {
      if (var6 <= 0) {
         throw new IllegalArgumentException("Frame size must be > 0");
      }

      try {
         BoxedValueInt var8 = new BoxedValueInt(0);
         int var9 = this.opus_decode_native(var1, var2, var3, var4, var5, var6, var7 ? 1 : 0, 0, var8, 0);
         if (var9 < 0) {
            if (var9 == OpusError.OPUS_BAD_ARG) {
               throw new IllegalArgumentException("OPUS_BAD_ARG while decoding");
            } else {
               throw new OpusException("An error occurred during decoding", var9);
            }
         } else {
            return var9;
         }
      } catch (ArithmeticException var10) {
         throw new OpusException("Internal error during decoding: " + var10.getMessage());
      }
   }

   public int decode(byte[] var1, int var2, int var3, byte[] var4, int var5, int var6, boolean var7) throws OpusException {
      short[] var8 = new short[Math.min(var6, 5760) * this.channels];
      int var9 = this.decode(var1, var2, var3, var8, 0, var6, var7);
      int var10 = 0;
      int var11 = var5;

      while (var10 < var8.length) {
         var4[var11++] = (byte)(var8[var10] & 0xFF);
         var4[var11++] = (byte)(var8[var10] >> 8 & 0xFF);
         var10++;
      }

      return var9;
   }

   public OpusBandwidth getBandwidth() {
      return this.bandwidth;
   }

   public int getFinalRange() {
      return this.rangeFinal;
   }

   public int getSampleRate() {
      return this.Fs;
   }

   public int getPitch() {
      return this.prev_mode == OpusMode.MODE_CELT_ONLY ? this.Celt_Decoder.GetPitch() : this.DecControl.prevPitchLag;
   }

   public int getGain() {
      return this.decode_gain;
   }

   public void setGain(int var1) {
      if (var1 >= -32768 && var1 <= 32767) {
         this.decode_gain = var1;
      } else {
         throw new IllegalArgumentException("Gain must be within the range of a signed int16");
      }
   }

   public int getLastPacketDuration() {
      return this.last_packet_duration;
   }

   public void resetState() {
      this.partialReset();
      this.Celt_Decoder.ResetState();
      DecodeAPI.silk_InitDecoder(this.SilkDecoder);
      this.stream_channels = this.channels;
      this.frame_size = this.Fs / 400;
   }
}
