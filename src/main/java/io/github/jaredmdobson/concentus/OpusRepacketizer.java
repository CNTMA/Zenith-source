package io.github.jaredmdobson.concentus;

public class OpusRepacketizer {
   byte toc = 0;
   int nb_frames = 0;
   final byte[][] frames = new byte[48][];
   final short[] len = new short[48];
   int framesize = 0;

   public void Reset() {
      this.nb_frames = 0;
   }

   public OpusRepacketizer() {
      this.Reset();
   }

   int opus_repacketizer_cat_impl(byte[] var1, int var2, int var3, int var4) {
      BoxedValueByte var5 = new BoxedValueByte((byte)0);
      BoxedValueInt var6 = new BoxedValueInt(0);
      if (var3 < 1) {
         return OpusError.OPUS_INVALID_PACKET;
      }

      if (this.nb_frames == 0) {
         this.toc = var1[var2];
         this.framesize = OpusPacketInfo.getNumSamplesPerFrame(var1, var2, 8000);
      } else if ((this.toc & 252) != (var1[var2] & 252)) {
         return OpusError.OPUS_INVALID_PACKET;
      }

      int var7 = OpusPacketInfo.getNumFrames(var1, var2, var3);
      if (var7 < 1) {
         return OpusError.OPUS_INVALID_PACKET;
      }

      if ((var7 + this.nb_frames) * this.framesize > 960) {
         return OpusError.OPUS_INVALID_PACKET;
      }

      int var8 = OpusPacketInfo.opus_packet_parse_impl(var1, var2, var3, var4, var5, this.frames, this.nb_frames, this.len, this.nb_frames, var6, var6);
      if (var8 < 1) {
         return var8;
      }

      this.nb_frames += var7;
      return OpusError.OPUS_OK;
   }

   public int addPacket(byte[] var1, int var2, int var3) {
      return this.opus_repacketizer_cat_impl(var1, var2, var3, 0);
   }

   public int getNumFrames() {
      return this.nb_frames;
   }

   int opus_repacketizer_out_range_impl(int var1, int var2, byte[] var3, int var4, int var5, int var6, int var7) {
      if (var1 >= 0 && var1 < var2 && var2 <= this.nb_frames) {
         int var9 = var2 - var1;
         int var10;
         if (var6 != 0) {
            var10 = 1 + (this.len[var9 - 1] >= 252 ? 1 : 0);
         } else {
            var10 = 0;
         }

         int var22 = var4;
         if (var9 == 1) {
            var10 += this.len[0] + 1;
            if (var10 > var5) {
               return OpusError.OPUS_BUFFER_TOO_SMALL;
            }

            var3[var22++] = (byte)(this.toc & 252);
         } else if (var9 == 2) {
            if (this.len[1] == this.len[0]) {
               var10 += 2 * this.len[0] + 1;
               if (var10 > var5) {
                  return OpusError.OPUS_BUFFER_TOO_SMALL;
               }

               var3[var22++] = (byte)(this.toc & 252 | 1);
            } else {
               var10 += this.len[0] + this.len[1] + 2 + (this.len[0] >= 252 ? 1 : 0);
               if (var10 > var5) {
                  return OpusError.OPUS_BUFFER_TOO_SMALL;
               }

               var3[var22++] = (byte)(this.toc & 252 | 2);
               var22 += OpusPacketInfo.encode_size(this.len[0], var3, var22);
            }
         }

         if (var9 > 2 || var7 != 0 && var10 < var5) {
            int var13 = 0;
            var22 = var4;
            if (var6 != 0) {
               var10 = 1 + (this.len[var9 - 1] >= 252 ? 1 : 0);
            } else {
               var10 = 0;
            }

            boolean var12 = false;

            for (int var8 = 1; var8 < var9; var8++) {
               if (this.len[var8] != this.len[0]) {
                  var12 = true;
                  break;
               }
            }

            if (!var12) {
               var10 += var9 * this.len[0] + 2;
               if (var10 > var5) {
                  return OpusError.OPUS_BUFFER_TOO_SMALL;
               }

               var3[var22++] = (byte)(this.toc & 252 | 3);
               var3[var22++] = (byte)var9;
            } else {
               var10 += 2;

               for (int var15 = 0; var15 < var9 - 1; var15++) {
                  var10 += 1 + (this.len[var15] >= 252 ? 1 : 0) + this.len[var15];
               }

               var10 += this.len[var9 - 1];
               if (var10 > var5) {
                  return OpusError.OPUS_BUFFER_TOO_SMALL;
               }

               var3[var22++] = (byte)(this.toc & 252 | 3);
               var3[var22++] = (byte)(var9 | 128);
            }

            var13 = var7 != 0 ? var5 - var10 : 0;
            if (var13 != 0) {
               var3[var4 + 1] = (byte)(var3[var4 + 1] | 64);
               int var14 = (var13 - 1) / 255;

               for (int var16 = 0; var16 < var14; var16++) {
                  var3[var22++] = -1;
               }

               var3[var22++] = (byte)(var13 - 255 * var14 - 1);
               var10 += var13;
            }

            if (var12) {
               for (int var17 = 0; var17 < var9 - 1; var17++) {
                  var22 += OpusPacketInfo.encode_size(this.len[var17], var3, var22);
               }
            }
         }

         if (var6 != 0) {
            int var25 = OpusPacketInfo.encode_size(this.len[var9 - 1], var3, var22);
            var22 += var25;
         }

         for (int var18 = var1; var18 < var9 + var1; var18++) {
            if (var3 == this.frames[var18]) {
               Arrays.MemMove(var3, 0, var22, this.len[var18]);
            } else {
               System.arraycopy(this.frames[var18], 0, var3, var22, this.len[var18]);
            }

            var22 += this.len[var18];
         }

         if (var7 != 0) {
            Arrays.MemSetWithOffset(var3, (byte)0, var22, var4 + var5 - var22);
         }

         return var10;
      } else {
         return OpusError.OPUS_BAD_ARG;
      }
   }

   public int createPacket(int var1, int var2, byte[] var3, int var4, int var5) {
      return this.opus_repacketizer_out_range_impl(var1, var2, var3, var4, var5, 0, 0);
   }

   public int createPacket(byte[] var1, int var2, int var3) {
      return this.opus_repacketizer_out_range_impl(0, this.nb_frames, var1, var2, var3, 0, 0);
   }

   public static int padPacket(byte[] var0, int var1, int var2, int var3) {
      OpusRepacketizer var4 = new OpusRepacketizer();
      if (var2 < 1) {
         return OpusError.OPUS_BAD_ARG;
      }

      if (var2 == var3) {
         return OpusError.OPUS_OK;
      }

      if (var2 > var3) {
         return OpusError.OPUS_BAD_ARG;
      }

      var4.Reset();
      Arrays.MemMove(var0, var1, var1 + var3 - var2, var2);
      var4.addPacket(var0, var1 + var3 - var2, var2);
      int var5 = var4.opus_repacketizer_out_range_impl(0, var4.nb_frames, var0, var1, var3, 0, 1);
      return var5 > 0 ? OpusError.OPUS_OK : var5;
   }

   public static int unpadPacket(byte[] var0, int var1, int var2) {
      if (var2 < 1) {
         return OpusError.OPUS_BAD_ARG;
      }

      OpusRepacketizer var4 = new OpusRepacketizer();
      var4.Reset();
      int var3 = var4.addPacket(var0, var1, var2);
      if (var3 < 0) {
         return var3;
      }

      var3 = var4.opus_repacketizer_out_range_impl(0, var4.nb_frames, var0, var1, var2, 0, 0);
      Inlines.OpusAssert(var3 > 0 && var3 <= var2);
      return var3;
   }

   public static int padMultistreamPacket(byte[] var0, int var1, int var2, int var3, int var4) {
      BoxedValueByte var7 = new BoxedValueByte((byte)0);
      short[] var8 = new short[48];
      BoxedValueInt var9 = new BoxedValueInt(0);
      BoxedValueInt var10 = new BoxedValueInt(0);
      if (var2 < 1) {
         return OpusError.OPUS_BAD_ARG;
      }

      if (var2 == var3) {
         return OpusError.OPUS_OK;
      }

      if (var2 > var3) {
         return OpusError.OPUS_BAD_ARG;
      }

      int var11 = var3 - var2;

      for (int var5 = 0; var5 < var4 - 1; var5++) {
         if (var2 <= 0) {
            return OpusError.OPUS_INVALID_PACKET;
         }

         int var6 = OpusPacketInfo.opus_packet_parse_impl(var0, var1, var2, 1, var7, (byte[][])null, 0, var8, 0, var10, var9);
         if (var6 < 0) {
            return var6;
         }

         var1 += var9.Val;
         var2 -= var9.Val;
      }

      return padPacket(var0, var1, var2, var2 + var11);
   }

   public static int unpadMultistreamPacket(byte[] var0, int var1, int var2, int var3) {
      BoxedValueByte var5 = new BoxedValueByte((byte)0);
      short[] var6 = new short[48];
      BoxedValueInt var7 = new BoxedValueInt(0);
      BoxedValueInt var8 = new BoxedValueInt(0);
      OpusRepacketizer var9 = new OpusRepacketizer();
      if (var2 < 1) {
         return OpusError.OPUS_BAD_ARG;
      }

      int var10 = var1;
      int var11 = 0;

      for (int var4 = 0; var4 < var3; var4++) {
         int var13 = (var4 != var3 ? 1 : 0) - 1;
         if (var2 <= 0) {
            return OpusError.OPUS_INVALID_PACKET;
         }

         var9.Reset();
         int var12 = OpusPacketInfo.opus_packet_parse_impl(var0, var1, var2, var13, var5, (byte[][])null, 0, var6, 0, var8, var7);
         if (var12 < 0) {
            return var12;
         }

         var12 = var9.opus_repacketizer_cat_impl(var0, var1, var7.Val, var13);
         if (var12 < 0) {
            return var12;
         }

         var12 = var9.opus_repacketizer_out_range_impl(0, var9.nb_frames, var0, var10, var2, var13, 0);
         if (var12 < 0) {
            return var12;
         }

         var11 += var12;
         var10 += var12;
         var1 += var7.Val;
         var2 -= var7.Val;
      }

      return var11;
   }
}
