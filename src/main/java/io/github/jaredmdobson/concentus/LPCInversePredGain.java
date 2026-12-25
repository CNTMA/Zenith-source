package io.github.jaredmdobson.concentus;

class LPCInversePredGain {
   private static final int QA = 24;
   private static final int A_LIMIT = 16773022;

   static int LPC_inverse_pred_gain_QA(int[][] var0, int var1) {
      int[] var11 = var0[var1 & 1];
      int var5 = 1073741824;

      for (int var2 = var1 - 1; var2 > 0; var2--) {
         if (var11[var2] > 16773022 || var11[var2] < -16773022) {
            return 0;
         }

         int var6 = 0 - Inlines.silk_LSHIFT(var11[var2], 7);
         int var7 = 1073741824 - Inlines.silk_SMMUL(var6, var6);
         Inlines.OpusAssert(var7 > 32768);
         Inlines.OpusAssert(var7 <= 1073741824);
         int var4 = 32 - Inlines.silk_CLZ32(Inlines.silk_abs(var7));
         int var8 = Inlines.silk_INVERSE32_varQ(var7, var4 + 30);
         var5 = Inlines.silk_LSHIFT(Inlines.silk_SMMUL(var5, var7), 2);
         Inlines.OpusAssert(var5 >= 0);
         Inlines.OpusAssert(var5 <= 1073741824);
         int[] var10 = var11;
         var11 = var0[var2 & 1];

         for (int var3 = 0; var3 < var2; var3++) {
            int var9 = var10[var3] - Inlines.MUL32_FRAC_Q(var10[var2 - var3 - 1], var6, 31);
            var11[var3] = Inlines.MUL32_FRAC_Q(var9, var8, var4);
         }
      }

      if (var11[0] <= 16773022 && var11[0] >= -16773022) {
         int var13 = 0 - Inlines.silk_LSHIFT(var11[0], 7);
         int var14 = 1073741824 - Inlines.silk_SMMUL(var13, var13);
         var5 = Inlines.silk_LSHIFT(Inlines.silk_SMMUL(var5, var14), 2);
         Inlines.OpusAssert(var5 >= 0);
         Inlines.OpusAssert(var5 <= 1073741824);
         return var5;
      } else {
         return 0;
      }
   }

   static int silk_LPC_inverse_pred_gain(short[] var0, int var1) {
      int[][] var3 = Arrays.InitTwoDimensionalArrayInt(2, 16);
      short var5 = 0;
      int[] var4 = var3[var1 & 1];

      for (int var2 = 0; var2 < var1; var2++) {
         var5 += var0[var2];
         var4[var2] = Inlines.silk_LSHIFT32(var0[var2], 12);
      }

      return var5 >= 4096 ? 0 : LPC_inverse_pred_gain_QA(var3, var1);
   }

   static int silk_LPC_inverse_pred_gain_Q24(int[] var0, int var1) {
      int[][] var3 = Arrays.InitTwoDimensionalArrayInt(2, 16);
      int[] var4 = var3[var1 & 1];

      for (int var2 = 0; var2 < var1; var2++) {
         var4[var2] = Inlines.silk_RSHIFT32(var0[var2], 0);
      }

      return LPC_inverse_pred_gain_QA(var3, var1);
   }
}
