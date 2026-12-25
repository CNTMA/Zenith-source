package io.github.jaredmdobson.concentus;

class Autocorrelation {
   private static final int QC = 10;
   private static final int QS = 14;

   static void silk_autocorr(int[] var0, BoxedValueInt var1, short[] var2, int var3, int var4) {
      int var5 = Inlines.silk_min_int(var3, var4);
      var1.Val = _celt_autocorr(var2, var0, var5 - 1, var3);
   }

   static int _celt_autocorr(short[] var0, int[] var1, int var2, int var3) {
      int var7 = var3 - var2;
      short[] var10 = new short[var3];
      Inlines.OpusAssert(var3 > 0);
      short[] var9 = var0;
      int var8 = 0;
      int var11 = 1 + (var3 << 7);
      if ((var3 & 1) != 0) {
         var11 += Inlines.SHR32(Inlines.MULT16_16(var9[0], var9[0]), 9);
      }

      for (int var5 = var3 & 1; var5 < var3; var5 += 2) {
         var11 += Inlines.SHR32(Inlines.MULT16_16(var9[var5], var9[var5]), 9);
         var11 += Inlines.SHR32(Inlines.MULT16_16(var9[var5 + 1], var9[var5 + 1]), 9);
      }

      var8 = Inlines.celt_ilog2(var11) - 30 + 10;
      var8 /= 2;
      if (var8 > 0) {
         for (int var12 = 0; var12 < var3; var12++) {
            var10[var12] = (short)Inlines.PSHR32(var9[var12], var8);
         }

         var9 = var10;
      } else {
         var8 = 0;
      }

      CeltPitchXCorr.pitch_xcorr(var9, var9, var1, var7, var2 + 1);

      for (int var6 = 0; var6 <= var2; var6++) {
         int var13 = var6 + var7;
         int var4 = 0;

         while (var13 < var3) {
            var4 = Inlines.MAC16_16(var4, var9[var13], var9[var13 - var6]);
            var13++;
         }

         var1[var6] += var4;
      }

      var8 = 2 * var8;
      if (var8 <= 0) {
         var1[0] += Inlines.SHL32(1, -var8);
      }

      if (var1[0] < 268435456) {
         var11 = 29 - Inlines.EC_ILOG(var1[0]);

         for (int var14 = 0; var14 <= var2; var14++) {
            var1[var14] = Inlines.SHL32(var1[var14], var11);
         }

         var8 -= var11;
      } else if (var1[0] >= 536870912) {
         var11 = 1;
         if (var1[0] >= 1073741824) {
            var11++;
         }

         for (int var15 = 0; var15 <= var2; var15++) {
            var1[var15] = Inlines.SHR32(var1[var15], var11);
         }

         var8 += var11;
      }

      return var8;
   }

   static int _celt_autocorr(int[] var0, int[] var1, int[] var2, int var3, int var4, int var5) {
      int var9 = var5 - var4;
      int[] var12 = new int[var5];
      Inlines.OpusAssert(var5 > 0);
      Inlines.OpusAssert(var3 >= 0);
      int[] var11;
      if (var3 == 0) {
         var11 = var0;
      } else {
         for (int var7 = 0; var7 < var5; var7++) {
            var12[var7] = var0[var7];
         }

         for (int var15 = 0; var15 < var3; var15++) {
            var12[var15] = Inlines.MULT16_16_Q15(var0[var15], var2[var15]);
            var12[var5 - var15 - 1] = Inlines.MULT16_16_Q15(var0[var5 - var15 - 1], var2[var15]);
         }

         var11 = var12;
      }

      int var10 = 0;
      int var13 = 1 + (var5 << 7);
      if ((var5 & 1) != 0) {
         var13 += Inlines.SHR32(Inlines.MULT16_16(var11[0], var11[0]), 9);
      }

      for (int var16 = var5 & 1; var16 < var5; var16 += 2) {
         var13 += Inlines.SHR32(Inlines.MULT16_16(var11[var16], var11[var16]), 9);
         var13 += Inlines.SHR32(Inlines.MULT16_16(var11[var16 + 1], var11[var16 + 1]), 9);
      }

      var10 = Inlines.celt_ilog2(var13) - 30 + 10;
      var10 /= 2;
      if (var10 > 0) {
         for (int var17 = 0; var17 < var5; var17++) {
            var12[var17] = Inlines.PSHR32(var11[var17], var10);
         }

         var11 = var12;
      } else {
         var10 = 0;
      }

      CeltPitchXCorr.pitch_xcorr(var11, var11, var1, var9, var4 + 1);

      for (int var8 = 0; var8 <= var4; var8++) {
         int var18 = var8 + var9;
         int var6 = 0;

         while (var18 < var5) {
            var6 = Inlines.MAC16_16(var6, var11[var18], var11[var18 - var8]);
            var18++;
         }

         var1[var8] += var6;
      }

      var10 = 2 * var10;
      if (var10 <= 0) {
         var1[0] += Inlines.SHL32(1, -var10);
      }

      if (var1[0] < 268435456) {
         int var14 = 29 - Inlines.EC_ILOG(var1[0]);

         for (int var19 = 0; var19 <= var4; var19++) {
            var1[var19] = Inlines.SHL32(var1[var19], var14);
         }

         var10 -= var14;
      } else if (var1[0] >= 536870912) {
         int var25 = 1;
         if (var1[0] >= 1073741824) {
            var25++;
         }

         for (int var20 = 0; var20 <= var4; var20++) {
            var1[var20] = Inlines.SHR32(var1[var20], var25);
         }

         var10 += var25;
      }

      return var10;
   }

   static void silk_warped_autocorrelation(int[] var0, BoxedValueInt var1, short[] var2, int var3, int var4, int var5) {
      int[] var11 = new int[17];
      long[] var12 = new long[17];
      Inlines.OpusAssert((var5 & 1) == 0);
      Inlines.OpusAssert(true);

      for (int var6 = 0; var6 < var4; var6++) {
         int var9 = Inlines.silk_LSHIFT32(var2[var6], 14);

         for (byte var7 = 0; var7 < var5; var7 += 2) {
            int var10 = Inlines.silk_SMLAWB(var11[var7], var11[var7 + 1] - var9, var3);
            var11[var7] = var9;
            var12[var7] += Inlines.silk_RSHIFT64(Inlines.silk_SMULL(var9, var11[0]), 18);
            var9 = Inlines.silk_SMLAWB(var11[var7 + 1], var11[var7 + 2] - var10, var3);
            var11[var7 + 1] = var10;
            var12[var7 + 1] = var12[var7 + 1] + Inlines.silk_RSHIFT64(Inlines.silk_SMULL(var10, var11[0]), 18);
         }

         var11[var5] = var9;
         var12[var5] += Inlines.silk_RSHIFT64(Inlines.silk_SMULL(var9, var11[0]), 18);
      }

      int var8 = Inlines.silk_CLZ64(var12[0]) - 35;
      var8 = Inlines.silk_LIMIT(var8, -22, 20);
      var1.Val = -(10 + var8);
      Inlines.OpusAssert(var1.Val >= -30 && var1.Val <= 12);
      if (var8 >= 0) {
         for (int var13 = 0; var13 < var5 + 1; var13++) {
            var0[var13] = (int)Inlines.silk_LSHIFT64(var12[var13], var8);
         }
      } else {
         for (int var14 = 0; var14 < var5 + 1; var14++) {
            var0[var14] = (int)Inlines.silk_RSHIFT64(var12[var14], -var8);
         }
      }

      Inlines.OpusAssert(var12[0] >= 0L);
   }
}
