package io.github.jaredmdobson.concentus;

class ResidualEnergy {
   static void silk_residual_energy(int[] var0, int[] var1, short[] var2, short[][] var3, int[] var4, int var5, int var6, int var7) {
      BoxedValueInt var13 = new BoxedValueInt(0);
      BoxedValueInt var14 = new BoxedValueInt(0);
      int var17 = 0;
      int var8 = var7 + var5;
      short[] var16 = new short[2 * var8];
      Inlines.OpusAssert((var6 >> 1) * 2 == var6);

      for (int var9 = 0; var9 < var6 >> 1; var9++) {
         Filters.silk_LPC_analysis_filter(var16, 0, var2, var17, var3[var9], 0, 2 * var8, var7);
         int var15 = var7;

         for (int var10 = 0; var10 < 2; var10++) {
            SumSqrShift.silk_sum_sqr_shift(var14, var13, var16, var15, var5);
            var0[var9 * 2 + var10] = var14.Val;
            var1[var9 * 2 + var10] = 0 - var13.Val;
            var15 += var8;
         }

         var17 += 2 * var8;
      }

      for (int var19 = 0; var19 < var6; var19++) {
         int var11 = Inlines.silk_CLZ32(var0[var19]) - 1;
         int var12 = Inlines.silk_CLZ32(var4[var19]) - 1;
         int var18 = Inlines.silk_LSHIFT32(var4[var19], var12);
         var18 = Inlines.silk_SMMUL(var18, var18);
         var0[var19] = Inlines.silk_SMMUL(var18, Inlines.silk_LSHIFT32(var0[var19], var11));
         var1[var19] += var11 + 2 * var12 - 32 - 32;
      }
   }

   static int silk_residual_energy16_covar(short[] var0, int var1, int[] var2, int var3, int[] var4, int var5, int var6, int var7) {
      int[] var17 = new int[var6];
      Inlines.OpusAssert(var6 >= 0);
      Inlines.OpusAssert(var6 <= 16);
      Inlines.OpusAssert(var7 > 0);
      Inlines.OpusAssert(var7 < 16);
      int var10 = 16 - var7;
      int var11 = var10;
      int var12 = 0;

      for (int var8 = var1; var8 < var1 + var6; var8++) {
         var12 = Inlines.silk_max_32(var12, Inlines.silk_abs(var0[var8]));
      }

      var11 = Inlines.silk_min_int(var11, Inlines.silk_CLZ32(var12) - 17);
      int var13 = Inlines.silk_max_32(var2[var3], var2[var3 + var6 * var6 - 1]);
      var11 = Inlines.silk_min_int(var11, Inlines.silk_CLZ32(Inlines.silk_MUL(var6, Inlines.silk_RSHIFT(Inlines.silk_SMULWB(var13, var12), 4))) - 5);
      var11 = Inlines.silk_max_int(var11, 0);

      for (int var19 = 0; var19 < var6; var19++) {
         var17[var19] = Inlines.silk_LSHIFT(var0[var1 + var19], var11);
         Inlines.OpusAssert(Inlines.silk_abs(var17[var19]) <= 32768);
      }

      var10 -= var11;
      int var14 = 0;

      for (int var20 = 0; var20 < var6; var20++) {
         var14 = Inlines.silk_SMLAWB(var14, var4[var20], var17[var20]);
      }

      int var16 = Inlines.silk_RSHIFT(var5, 1 + var10) - var14;
      int var15 = 0;

      for (int var21 = 0; var21 < var6; var21++) {
         var14 = 0;
         int var18 = var3 + var21 * var6;

         for (int var9 = var21 + 1; var9 < var6; var9++) {
            var14 = Inlines.silk_SMLAWB(var14, var2[var18 + var9], var17[var9]);
         }

         var14 = Inlines.silk_SMLAWB(var14, Inlines.silk_RSHIFT(var2[var18 + var21], 1), var17[var21]);
         var15 = Inlines.silk_SMLAWB(var15, var14, var17[var21]);
      }

      var16 = Inlines.silk_ADD_LSHIFT32(var16, var15, var10);
      if (var16 < 1) {
         var16 = 1;
      } else if (var16 > Inlines.silk_RSHIFT(Integer.MAX_VALUE, var10 + 2)) {
         var16 = 1073741823;
      } else {
         var16 = Inlines.silk_LSHIFT(var16, var10 + 1);
      }

      return var16;
   }
}
