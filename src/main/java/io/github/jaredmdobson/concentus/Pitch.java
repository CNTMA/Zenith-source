package io.github.jaredmdobson.concentus;

class Pitch {
   private static final int[] second_check = new int[]{0, 0, 3, 2, 3, 2, 5, 2, 3, 2, 3, 2, 5, 2, 3, 2};

   static void find_best_pitch(int[] var0, int[] var1, int var2, int var3, int[] var4, int var5, int var6) {
      int var9 = 1;
      int var14 = Inlines.celt_ilog2(var6) - 14;
      int var10 = -1;
      int var11 = -1;
      int var12 = 0;
      int var13 = 0;
      var4[0] = 0;
      var4[1] = 1;

      for (int var8 = 0; var8 < var2; var8++) {
         var9 = Inlines.ADD32(var9, Inlines.SHR32(Inlines.MULT16_16(var1[var8], var1[var8]), var5));
      }

      for (int var7 = 0; var7 < var3; var7++) {
         if (var0[var7] > 0) {
            short var16 = Inlines.EXTRACT16(Inlines.VSHR32(var0[var7], var14));
            int var15 = Inlines.MULT16_16_Q15((int)var16, (int)var16);
            if (Inlines.MULT16_32_Q15(var15, var13) > Inlines.MULT16_32_Q15(var11, var9)) {
               if (Inlines.MULT16_32_Q15(var15, var12) > Inlines.MULT16_32_Q15(var10, var9)) {
                  var11 = var10;
                  var13 = var12;
                  var4[1] = var4[0];
                  var10 = var15;
                  var12 = var9;
                  var4[0] = var7;
               } else {
                  var11 = var15;
                  var13 = var9;
                  var4[1] = var7;
               }
            }
         }

         var9 += Inlines.SHR32(Inlines.MULT16_16(var1[var7 + var2], var1[var7 + var2]), var5) - Inlines.SHR32(Inlines.MULT16_16(var1[var7], var1[var7]), var5);
         var9 = Inlines.MAX32(1, var9);
      }
   }

   static void celt_fir5(int[] var0, int[] var1, int[] var2, int var3, int[] var4) {
      int var6 = var1[0];
      int var7 = var1[1];
      int var8 = var1[2];
      int var9 = var1[3];
      int var10 = var1[4];
      int var11 = var4[0];
      int var12 = var4[1];
      int var13 = var4[2];
      int var14 = var4[3];
      int var15 = var4[4];

      for (int var5 = 0; var5 < var3; var5++) {
         int var16 = Inlines.SHL32(Inlines.EXTEND32(var0[var5]), 12);
         var16 = Inlines.MAC16_16(var16, var6, var11);
         var16 = Inlines.MAC16_16(var16, var7, var12);
         var16 = Inlines.MAC16_16(var16, var8, var13);
         var16 = Inlines.MAC16_16(var16, var9, var14);
         var16 = Inlines.MAC16_16(var16, var10, var15);
         var15 = var14;
         var14 = var13;
         var13 = var12;
         var12 = var11;
         var11 = var0[var5];
         var2[var5] = Inlines.ROUND16(var16, 12);
      }

      var4[0] = var11;
      var4[1] = var12;
      var4[2] = var13;
      var4[3] = var14;
      var4[4] = var15;
   }

   static void pitch_downsample(int[][] var0, int[] var1, int var2, int var3) {
      int[] var5 = new int[5];
      int var6 = 32767;
      int[] var7 = new int[4];
      int[] var8 = new int[]{0, 0, 0, 0, 0};
      int[] var9 = new int[5];
      short var10 = 26214;
      int var12 = Inlines.celt_maxabs32(var0[0], 0, var2);
      if (var3 == 2) {
         int var13 = Inlines.celt_maxabs32(var0[1], 0, var2);
         var12 = Inlines.MAX32(var12, var13);
      }

      if (var12 < 1) {
         var12 = 1;
      }

      int var11 = Inlines.celt_ilog2(var12) - 10;
      if (var11 < 0) {
         var11 = 0;
      }

      if (var3 == 2) {
         var11++;
      }

      int var17 = var2 >> 1;

      for (int var4 = 1; var4 < var17; var4++) {
         var1[var4] = Inlines.SHR32(Inlines.HALF32(Inlines.HALF32(var0[0][2 * var4 - 1] + var0[0][2 * var4 + 1]) + var0[0][2 * var4]), var11);
      }

      var1[0] = Inlines.SHR32(Inlines.HALF32(Inlines.HALF32(var0[0][1]) + var0[0][0]), var11);
      if (var3 == 2) {
         for (int var14 = 1; var14 < var17; var14++) {
            var1[var14] += Inlines.SHR32(Inlines.HALF32(Inlines.HALF32(var0[1][2 * var14 - 1] + var0[1][2 * var14 + 1]) + var0[1][2 * var14]), var11);
         }

         var1[0] += Inlines.SHR32(Inlines.HALF32(Inlines.HALF32(var0[1][1]) + var0[1][0]), var11);
      }

      Autocorrelation._celt_autocorr(var1, var5, null, 0, 4, var17);
      var5[0] += Inlines.SHR32(var5[0], 13);

      for (int var15 = 1; var15 <= 4; var15++) {
         var5[var15] -= Inlines.MULT16_32_Q15(2 * var15 * var15, var5[var15]);
      }

      CeltLPC.celt_lpc(var7, var5, 4);

      for (int var16 = 0; var16 < 4; var16++) {
         var6 = Inlines.MULT16_16_Q15(29491, var6);
         var7[var16] = Inlines.MULT16_16_Q15(var7[var16], var6);
      }

      var9[0] = var7[0] + 3277;
      var9[1] = var7[1] + Inlines.MULT16_16_Q15(var10, var7[0]);
      var9[2] = var7[2] + Inlines.MULT16_16_Q15(var10, var7[1]);
      var9[3] = var7[3] + Inlines.MULT16_16_Q15(var10, var7[2]);
      var9[4] = Inlines.MULT16_16_Q15(var10, var7[3]);
      celt_fir5(var1, var9, var1, var17, var8);
   }

   static void pitch_search(int[] var0, int var1, int[] var2, int var3, int var4, BoxedValueInt var5) {
      int[] var9 = new int[]{0, 0};
      int var13 = 0;
      Inlines.OpusAssert(var3 > 0);
      Inlines.OpusAssert(var4 > 0);
      int var8 = var3 + var4;
      int[] var15 = new int[var3 >> 2];
      int[] var16 = new int[var8 >> 2];
      int[] var17 = new int[var4 >> 1];

      for (int var7 = 0; var7 < var3 >> 2; var7++) {
         var15[var7] = var0[var1 + 2 * var7];
      }

      for (int var21 = 0; var21 < var8 >> 2; var21++) {
         var16[var21] = var2[2 * var21];
      }

      int var11 = Inlines.celt_maxabs32(var15, 0, var3 >> 2);
      int var12 = Inlines.celt_maxabs32(var16, 0, var8 >> 2);
      var13 = Inlines.celt_ilog2(Inlines.MAX32(1, Inlines.MAX32(var11, var12))) - 11;
      if (var13 > 0) {
         for (int var22 = 0; var22 < var3 >> 2; var22++) {
            var15[var22] = Inlines.SHR16(var15[var22], var13);
         }

         for (int var23 = 0; var23 < var8 >> 2; var23++) {
            var16[var23] = Inlines.SHR16(var16[var23], var13);
         }

         var13 *= 2;
      } else {
         var13 = 0;
      }

      int var10 = CeltPitchXCorr.pitch_xcorr(var15, var16, var17, var3 >> 2, var4 >> 2);
      find_best_pitch(var17, var16, var3 >> 2, var4 >> 2, var9, 0, var10);
      var10 = 1;

      for (int var6 = 0; var6 < var4 >> 1; var6++) {
         var17[var6] = 0;
         if (Inlines.abs(var6 - 2 * var9[0]) <= 2 || Inlines.abs(var6 - 2 * var9[1]) <= 2) {
            int var18 = 0;

            for (int var24 = 0; var24 < var3 >> 1; var24++) {
               var18 += Inlines.SHR32(Inlines.MULT16_16(var0[var1 + var24], var2[var6 + var24]), var13);
            }

            var17[var6] = Inlines.MAX32(-1, var18);
            var10 = Inlines.MAX32(var10, var18);
         }
      }

      find_best_pitch(var17, var2, var3 >> 1, var4 >> 1, var9, var13 + 1, var10);
      byte var14;
      if (var9[0] > 0 && var9[0] < (var4 >> 1) - 1) {
         int var28 = var17[var9[0] - 1];
         int var19 = var17[var9[0]];
         int var20 = var17[var9[0] + 1];
         if (var20 - var28 > Inlines.MULT16_32_Q15((short)22938, var19 - var28)) {
            var14 = 1;
         } else if (var28 - var20 > Inlines.MULT16_32_Q15((short)22938, var19 - var20)) {
            var14 = -1;
         } else {
            var14 = 0;
         }
      } else {
         var14 = 0;
      }

      var5.Val = 2 * var9[0] - var14;
   }

   static int remove_doubling(int[] var0, int var1, int var2, int var3, BoxedValueInt var4, int var5, int var6) {
      int[] var18 = new int[3];
      int var22 = var2;
      var1 /= 2;
      var2 /= 2;
      var4.Val /= 2;
      var5 /= 2;
      var3 /= 2;
      int var23 = var1;
      if (var4.Val >= var1) {
         var4.Val = var1 - 1;
      }

      int var10 = var4.Val;
      int var9 = var4.Val;
      int[] var24 = new int[var1 + 1];
      BoxedValueInt var25 = new BoxedValueInt(0);
      BoxedValueInt var26 = new BoxedValueInt(0);
      BoxedValueInt var27 = new BoxedValueInt(0);
      Kernels.dual_inner_prod(var0, var23, var0, var23, var0, var23 - var10, var3, var25, var26);
      int var15 = var25.Val;
      int var16 = var26.Val;
      var24[0] = var15;
      int var14 = var15;

      for (int var8 = 1; var8 <= var1; var8++) {
         int var28 = var23 - var8;
         var14 = var14 + Inlines.MULT16_16(var0[var28], var0[var28]) - Inlines.MULT16_16(var0[var28 + var3], var0[var28 + var3]);
         var24[var8] = Inlines.MAX32(0, var14);
      }

      var14 = var24[var10];
      int var19 = var16;
      int var20 = var14;
      int var46 = 1 + Inlines.HALF32(Inlines.MULT32_32_Q31(var15, var14));
      int var29 = Inlines.celt_ilog2(var46) >> 1;
      int var30 = Inlines.VSHR32(var46, 2 * (var29 - 7));
      int var11 = Inlines.VSHR32(Inlines.MULT16_32_Q15(Inlines.celt_rsqrt_norm(var30), var16), var29 + 1);
      int var12 = var11;

      for (int var7 = 2; var7 <= 15; var7++) {
         int var31 = 0;
         var46 = Inlines.celt_udiv(2 * var10 + var7, 2 * var7);
         if (var46 < var2) {
            break;
         }

         if (var7 == 2) {
            if (var46 + var10 > var1) {
               var29 = var10;
            } else {
               var29 = var10 + var46;
            }
         } else {
            var29 = Inlines.celt_udiv(2 * second_check[var7] * var10 + var7, 2 * var7);
         }

         Kernels.dual_inner_prod(var0, var23, var0, var23 - var46, var0, var23 - var29, var3, var26, var27);
         var16 = var26.Val;
         int var17 = var27.Val;
         var16 += var17;
         var14 = var24[var46] + var24[var29];
         int var33 = 1 + Inlines.MULT32_32_Q31(var15, var14);
         int var34 = Inlines.celt_ilog2(var33) >> 1;
         int var35 = Inlines.VSHR32(var33, 2 * (var34 - 7));
         var30 = Inlines.VSHR32(Inlines.MULT16_32_Q15(Inlines.celt_rsqrt_norm(var35), var16), var34 + 1);
         if (Inlines.abs(var46 - var5) <= 1) {
            var31 = var6;
         } else if (Inlines.abs(var46 - var5) <= 2 && 5 * var7 * var7 < var10) {
            var31 = Inlines.HALF16(var6);
         } else {
            var31 = 0;
         }

         int var32 = Inlines.MAX16(9830, Inlines.MULT16_16_Q15(22938, var12) - var31);
         if (var46 < 3 * var2) {
            var32 = Inlines.MAX16(13107, Inlines.MULT16_16_Q15(27853, var12) - var31);
         } else if (var46 < 2 * var2) {
            var32 = Inlines.MAX16(16384, Inlines.MULT16_16_Q15(29491, var12) - var31);
         }

         if (var30 > var32) {
            var19 = var16;
            var20 = var14;
            var9 = var46;
            var11 = var30;
         }
      }

      var19 = Inlines.MAX32(0, var19);
      int var13;
      if (var20 <= var19) {
         var13 = 32767;
      } else {
         var13 = Inlines.SHR32(Inlines.frac_div32(var19, var20 + 1), 16);
      }

      for (int var40 = 0; var40 < 3; var40++) {
         var18[var40] = Kernels.celt_inner_prod(var0, var23, var0, var23 - (var9 + var40 - 1), var3);
      }

      byte var21;
      if (var18[2] - var18[0] > Inlines.MULT16_32_Q15((short)22938, var18[1] - var18[0])) {
         var21 = 1;
      } else if (var18[0] - var18[2] > Inlines.MULT16_32_Q15((short)22938, var18[1] - var18[2])) {
         var21 = -1;
      } else {
         var21 = 0;
      }

      if (var13 > var11) {
         var13 = var11;
      }

      var4.Val = 2 * var9 + var21;
      if (var4.Val < var22) {
         var4.Val = var22;
      }

      return var13;
   }
}
