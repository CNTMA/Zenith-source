package io.github.jaredmdobson.concentus;

public class CodecHelpers {
   private static final int MAX_DYNAMIC_FRAMESIZE = 24;

   static byte gen_toc(OpusMode var0, int var1, OpusBandwidth var2, int var3) {
      int var4;
      for (var4 = 0; var1 < 400; var4++) {
         var1 <<= 1;
      }

      short var7;
      if (var0 == OpusMode.MODE_SILK_ONLY) {
         var7 = (short)(OpusBandwidthHelpers.GetOrdinal(var2) - OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND) << 5);
         var7 = (short)(var7 | (short)(var4 - 2 << 3));
      } else if (var0 == OpusMode.MODE_CELT_ONLY) {
         int var6 = OpusBandwidthHelpers.GetOrdinal(var2) - OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND);
         if (var6 < 0) {
            var6 = 0;
         }

         var7 = 128;
         var7 = (short)(var7 | (short)(var6 << 5));
         var7 = (short)(var7 | (short)(var4 << 3));
      } else {
         short var10 = 96;
         var10 = (short)(
            var10 | (short)(OpusBandwidthHelpers.GetOrdinal(var2) - OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_SUPERWIDEBAND) << 4)
         );
         var7 = (short)(var10 | (short)(var4 - 2 << 3));
      }

      var7 = (short)(var7 | (short)((var3 == 2 ? 1 : 0) << 2));
      return (byte)(0xFF & var7);
   }

   static void hp_cutoff(short[] var0, int var1, int var2, short[] var3, int var4, int[] var5, int var6, int var7, int var8) {
      int[] var9 = new int[3];
      int[] var10 = new int[2];
      Inlines.OpusAssert(var2 <= 869074);
      int var11 = Inlines.silk_DIV32_16(Inlines.silk_SMULBB(2471, var2), var8 / 1000);
      Inlines.OpusAssert(var11 > 0 && var11 < 32768);
      int var12 = 268435456 - Inlines.silk_MUL(471, var11);
      var9[0] = var12;
      var9[1] = Inlines.silk_LSHIFT(-var12, 1);
      var9[2] = var12;
      int var13 = Inlines.silk_RSHIFT(var12, 6);
      var10[0] = Inlines.silk_SMULWW(var13, Inlines.silk_SMULWW(var11, var11) - 8388608);
      var10[1] = Inlines.silk_SMULWW(var13, var13);
      Filters.silk_biquad_alt(var0, var1, var9, var10, var5, 0, var3, var4, var6, var7);
      if (var7 == 2) {
         Filters.silk_biquad_alt(var0, var1 + 1, var9, var10, var5, 2, var3, var4 + 1, var6, var7);
      }
   }

   static void dc_reject(short[] var0, int var1, int var2, short[] var3, int var4, int[] var5, int var6, int var7, int var8) {
      int var11 = Inlines.celt_ilog2(var8 / (var2 * 3));

      for (int var9 = 0; var9 < var7; var9++) {
         for (int var10 = 0; var10 < var6; var10++) {
            int var12 = Inlines.SHL32(Inlines.EXTEND32(var0[var7 * var10 + var9 + var1]), 15);
            int var13 = var12 - var5[2 * var9];
            var5[2 * var9] = var5[2 * var9] + Inlines.PSHR32(var12 - var5[2 * var9], var11);
            int var14 = var13 - var5[2 * var9 + 1];
            var5[2 * var9 + 1] = var5[2 * var9 + 1] + Inlines.PSHR32(var13 - var5[2 * var9 + 1], var11);
            var3[var7 * var10 + var9 + var4] = Inlines.EXTRACT16(Inlines.SATURATE(Inlines.PSHR32(var14, 15), 32767));
         }
      }
   }

   static void stereo_fade(short[] var0, int var1, int var2, int var3, int var4, int var5, int[] var6, int var7) {
      int var10 = 48000 / var7;
      int var9 = var3 / var10;
      var1 = 32767 - var1;
      var2 = 32767 - var2;

      int var8;
      for (var8 = 0; var8 < var9; var8++) {
         int var13 = Inlines.MULT16_16_Q15(var6[var8 * var10], var6[var8 * var10]);
         int var12 = Inlines.SHR32(Inlines.MAC16_16(Inlines.MULT16_16(var13, var2), 32767 - var13, var1), 15);
         int var11 = Inlines.EXTRACT16(Inlines.HALF32(var0[var8 * var5] - var0[var8 * var5 + 1]));
         var11 = Inlines.MULT16_16_Q15(var12, var11);
         var0[var8 * var5] = (short)(var0[var8 * var5] - var11);
         var0[var8 * var5 + 1] = (short)(var0[var8 * var5 + 1] + var11);
      }

      while (var8 < var4) {
         int var17 = Inlines.EXTRACT16(Inlines.HALF32(var0[var8 * var5] - var0[var8 * var5 + 1]));
         var17 = Inlines.MULT16_16_Q15(var2, var17);
         var0[var8 * var5] = (short)(var0[var8 * var5] - var17);
         var0[var8 * var5 + 1] = (short)(var0[var8 * var5 + 1] + var17);
         var8++;
      }
   }

   static void gain_fade(short[] var0, int var1, int var2, int var3, int var4, int var5, int var6, int[] var7, int var8) {
      int var10 = 48000 / var8;
      int var11 = var4 / var10;
      if (var6 == 1) {
         for (int var9 = 0; var9 < var11; var9++) {
            int var14 = Inlines.MULT16_16_Q15(var7[var9 * var10], var7[var9 * var10]);
            int var13 = Inlines.SHR32(Inlines.MAC16_16(Inlines.MULT16_16(var14, var3), 32767 - var14, var2), 15);
            var0[var1 + var9] = (short)Inlines.MULT16_16_Q15(var13, var0[var1 + var9]);
         }
      } else {
         for (int var15 = 0; var15 < var11; var15++) {
            int var18 = Inlines.MULT16_16_Q15(var7[var15 * var10], var7[var15 * var10]);
            int var17 = Inlines.SHR32(Inlines.MAC16_16(Inlines.MULT16_16(var18, var3), 32767 - var18, var2), 15);
            var0[var1 + var15 * 2] = (short)Inlines.MULT16_16_Q15(var17, var0[var1 + var15 * 2]);
            var0[var1 + var15 * 2 + 1] = (short)Inlines.MULT16_16_Q15(var17, var0[var1 + var15 * 2 + 1]);
         }
      }

      int var12 = 0;

      do {
         for (int var16 = var11; var16 < var5; var16++) {
            var0[var1 + var16 * var6 + var12] = (short)Inlines.MULT16_16_Q15(var3, var0[var1 + var16 * var6 + var12]);
         }
      } while (++var12 < var6);
   }

   static float transient_boost(float[] var0, int var1, float[] var2, int var3, int var4) {
      float var7 = 0.0F;
      float var8 = 0.0F;
      int var6 = Inlines.IMIN(var4, (1 << var3) + 1);

      for (int var5 = var1; var5 < var6 + var1; var5++) {
         var7 += var0[var5];
         var8 += var2[var5];
      }

      float var9 = var7 * var8 / (var6 * var6);
      return Inlines.MIN16(1.0F, (float)Math.sqrt(Inlines.MAX16(0.0F, 0.05F * (var9 - 2.0F))));
   }

   static int transient_viterbi(float[] var0, float[] var1, int var2, int var3, int var4) {
      float[][] var6 = Arrays.InitTwoDimensionalArrayFloat(24, 16);
      int[][] var7 = Arrays.InitTwoDimensionalArrayInt(24, 16);
      float var10;
      if (var4 < 80) {
         var10 = 0.0F;
      } else if (var4 > 160) {
         var10 = 1.0F;
      } else {
         var10 = (var4 - 80.0F) / 80.0F;
      }

      for (int var5 = 0; var5 < 16; var5++) {
         var7[0][var5] = -1;
         var6[0][var5] = 1.0E10F;
      }

      for (int var16 = 0; var16 < 4; var7[0][1 << var16] = var16++) {
         var6[0][1 << var16] = (var3 + var4 * (1 << var16)) * (1.0F + var10 * transient_boost(var0, 0, var1, var16, var2 + 1));
      }

      for (int var17 = 1; var17 < var2; var17++) {
         for (int var11 = 2; var11 < 16; var11++) {
            var6[var17][var11] = var6[var17 - 1][var11 - 1];
            var7[var17][var11] = var11 - 1;
         }

         for (int var20 = 0; var20 < 4; var20++) {
            var7[var17][1 << var20] = 1;
            float var13 = var6[var17 - 1][1];

            for (int var12 = 1; var12 < 4; var12++) {
               float var15 = var6[var17 - 1][(1 << var12 + 1) - 1];
               if (var15 < var13) {
                  var7[var17][1 << var20] = (1 << var12 + 1) - 1;
                  var13 = var15;
               }
            }

            float var14 = (var3 + var4 * (1 << var20)) * (1.0F + var10 * transient_boost(var0, var17, var1, var20, var2 - var17 + 1));
            var6[var17][1 << var20] = var13;
            if (var2 - var17 < 1 << var20) {
               var6[var17][1 << var20] = var6[var17][1 << var20] + var14 * (var2 - var17) / (1 << var20);
            } else {
               var6[var17][1 << var20] = var6[var17][1 << var20] + var14;
            }
         }
      }

      int var9 = 1;
      float var8 = var6[var2 - 1][1];

      for (int var18 = 2; var18 < 16; var18++) {
         if (var6[var2 - 1][var18] < var8) {
            var8 = var6[var2 - 1][var18];
            var9 = var18;
         }
      }

      for (int var19 = var2 - 1; var19 >= 0; var19--) {
         var9 = var7[var19][var9];
      }

      return var9;
   }

   static int optimize_framesize(short[] var0, int var1, int var2, int var3, int var4, int var5, int var6, float[] var7, int var8) {
      float[] var11 = new float[28];
      float[] var12 = new float[27];
      int var14 = 0;
      int var15 = var4 / 400;
      int[] var18 = new int[var15];
      var11[0] = var7[0];
      var12[0] = 1.0F / (1.0F + var7[0]);
      byte var16;
      int var17;
      if (var8 != 0) {
         var17 = 2 * var15 - var8;
         Inlines.OpusAssert(var17 >= 0 && var17 <= var15);
         var2 -= var17;
         var11[1] = var7[1];
         var12[1] = 1.0F / (1.0F + var7[1]);
         var11[2] = var7[2];
         var12[2] = 1.0F / (1.0F + var7[2]);
         var16 = 3;
      } else {
         var16 = 1;
         var17 = 0;
      }

      int var9 = Inlines.IMIN(var2 / var15, 24);
      int var13 = 0;

      int var10;
      for (var10 = 0; var10 < var9; var10++) {
         float var19 = 1.0F;
         Downmix.downmix_int(var0, var1, var18, 0, var15, var10 * var15 + var17, 0, -2, var3);
         if (var10 == 0) {
            var13 = var18[0];
         }

         for (int var21 = 0; var21 < var15; var21++) {
            int var20 = var18[var21];
            var19 += (float)(var20 - var13) * (var20 - var13);
            var13 = var20;
         }

         var11[var10 + var16] = var19;
         var12[var10 + var16] = 1.0F / var19;
      }

      var11[var10 + var16] = var11[var10 + var16 - 1];
      if (var8 != 0) {
         var9 = Inlines.IMIN(24, var9 + 2);
      }

      var14 = transient_viterbi(var11, var12, var9, (int)((1.0F + 0.5F * var6) * (60 * var3 + 40)), var5 / 400);
      var7[0] = var11[1 << var14];
      if (var8 != 0) {
         var7[1] = var11[(1 << var14) + 1];
         var7[2] = var11[(1 << var14) + 2];
      }

      return var14;
   }

   static int frame_size_select(int var0, OpusFramesize var1, int var2) {
      if (var0 < var2 / 400) {
         return -1;
      }

      int var3;
      if (var1 == OpusFramesize.OPUS_FRAMESIZE_ARG) {
         var3 = var0;
      } else if (var1 == OpusFramesize.OPUS_FRAMESIZE_VARIABLE) {
         var3 = var2 / 50;
      } else {
         if (OpusFramesizeHelpers.GetOrdinal(var1) < OpusFramesizeHelpers.GetOrdinal(OpusFramesize.OPUS_FRAMESIZE_2_5_MS)
            || OpusFramesizeHelpers.GetOrdinal(var1) > OpusFramesizeHelpers.GetOrdinal(OpusFramesize.OPUS_FRAMESIZE_60_MS)) {
            return -1;
         }

         var3 = Inlines.IMIN(
            3 * var2 / 50, var2 / 400 << OpusFramesizeHelpers.GetOrdinal(var1) - OpusFramesizeHelpers.GetOrdinal(OpusFramesize.OPUS_FRAMESIZE_2_5_MS)
         );
      }

      if (var3 > var0) {
         return -1;
      } else {
         return 400 * var3 != var2 && 200 * var3 != var2 && 100 * var3 != var2 && 50 * var3 != var2 && 25 * var3 != var2 && 50 * var3 != 3 * var2 ? -1 : var3;
      }
   }

   static int compute_frame_size(short[] var0, int var1, int var2, OpusFramesize var3, int var4, int var5, int var6, int var7, float[] var8, boolean var9) {
      if (var9 && var3 == OpusFramesize.OPUS_FRAMESIZE_VARIABLE && var2 >= var5 / 200) {
         int var10 = 3;
         var10 = optimize_framesize(var0, var1, var2, var4, var5, var6, 0, var8, var7);

         while (var5 / 400 << var10 > var2) {
            var10--;
         }

         var2 = var5 / 400 << var10;
      } else {
         var2 = frame_size_select(var2, var3, var5);
      }

      return var2 < 0 ? -1 : var2;
   }

   static int compute_stereo_width(short[] var0, int var1, int var2, int var3, StereoWidthState var4) {
      int var15 = var3 / var2;
      int var17 = 32767 - 819175 / Inlines.IMAX(50, var15);
      int var10 = 0;
      int var9 = 0;
      int var8 = 0;

      for (byte var16 = 0; var16 < var2 - 3; var16 += 4) {
         int var18 = 0;
         int var19 = 0;
         int var20 = 0;
         int var23 = var1 + 2 * var16;
         short var21 = var0[var23];
         short var22 = var0[var23 + 1];
         var18 = Inlines.SHR32(Inlines.MULT16_16((int)var21, (int)var21), 2);
         var19 = Inlines.SHR32(Inlines.MULT16_16((int)var21, (int)var22), 2);
         var20 = Inlines.SHR32(Inlines.MULT16_16((int)var22, (int)var22), 2);
         var21 = var0[var23 + 2];
         var22 = var0[var23 + 3];
         var18 += Inlines.SHR32(Inlines.MULT16_16((int)var21, (int)var21), 2);
         var19 += Inlines.SHR32(Inlines.MULT16_16((int)var21, (int)var22), 2);
         var20 += Inlines.SHR32(Inlines.MULT16_16((int)var22, (int)var22), 2);
         var21 = var0[var23 + 4];
         var22 = var0[var23 + 5];
         var18 += Inlines.SHR32(Inlines.MULT16_16((int)var21, (int)var21), 2);
         var19 += Inlines.SHR32(Inlines.MULT16_16((int)var21, (int)var22), 2);
         var20 += Inlines.SHR32(Inlines.MULT16_16((int)var22, (int)var22), 2);
         var21 = var0[var23 + 6];
         var22 = var0[var23 + 7];
         var18 += Inlines.SHR32(Inlines.MULT16_16((int)var21, (int)var21), 2);
         var19 += Inlines.SHR32(Inlines.MULT16_16((int)var21, (int)var22), 2);
         var20 += Inlines.SHR32(Inlines.MULT16_16((int)var22, (int)var22), 2);
         var8 += Inlines.SHR32(var18, 10);
         var9 += Inlines.SHR32(var19, 10);
         var10 += Inlines.SHR32(var20, 10);
      }

      var4.XX = var4.XX + Inlines.MULT16_32_Q15(var17, var8 - var4.XX);
      var4.XY = var4.XY + Inlines.MULT16_32_Q15(var17, var9 - var4.XY);
      var4.YY = var4.YY + Inlines.MULT16_32_Q15(var17, var10 - var4.YY);
      var4.XX = Inlines.MAX32(0, var4.XX);
      var4.XY = Inlines.MAX32(0, var4.XY);
      var4.YY = Inlines.MAX32(0, var4.YY);
      if (Inlines.MAX32(var4.XX, var4.YY) > 210) {
         int var11 = Inlines.celt_sqrt(var4.XX);
         int var12 = Inlines.celt_sqrt(var4.YY);
         int var13 = Inlines.celt_sqrt(var11);
         int var14 = Inlines.celt_sqrt(var12);
         var4.XY = Inlines.MIN32(var4.XY, var11 * var12);
         int var5 = Inlines.SHR32(Inlines.frac_div32(var4.XY, 1 + Inlines.MULT16_16(var11, var12)), 16);
         int var6 = 32767 * Inlines.ABS16(var13 - var14) / (1 + var13 + var14);
         int var7 = Inlines.MULT16_16_Q15(Inlines.celt_sqrt(1073741824 - Inlines.MULT16_16(var5, var5)), var6);
         var4.smoothed_width = var4.smoothed_width + (var7 - var4.smoothed_width) / var15;
         var4.max_follower = Inlines.MAX16(var4.max_follower - 655 / var15, var4.smoothed_width);
      } else {
         boolean var26 = false;
         short var24 = 32767;
         boolean var25 = false;
      }

      return Inlines.EXTRACT16(Inlines.MIN32(32767, 20 * var4.max_follower));
   }

   static void smooth_fade(short[] var0, int var1, short[] var2, int var3, short[] var4, int var5, int var6, int var7, int[] var8, int var9) {
      int var12 = 48000 / var9;

      for (int var11 = 0; var11 < var7; var11++) {
         for (int var10 = 0; var10 < var6; var10++) {
            int var13 = Inlines.MULT16_16_Q15(var8[var10 * var12], var8[var10 * var12]);
            var4[var5 + var10 * var7 + var11] = (short)Inlines.SHR32(
               Inlines.MAC16_16(Inlines.MULT16_16(var13, var2[var3 + var10 * var7 + var11]), 32767 - var13, var0[var1 + var10 * var7 + var11]), 15
            );
         }
      }
   }

   public static String opus_strerror(int var0) {
      String[] var1 = new String[]{
         "success", "invalid argument", "buffer too small", "error", "corrupted stream", "request not implemented", "invalid state", "memory allocation failed"
      };
      return var0 <= 0 && var0 >= -7 ? var1[-var0] : "unknown error";
   }

   public static String GetVersionString() {
      return "concentus 1.0a-java-fixed";
   }
}
