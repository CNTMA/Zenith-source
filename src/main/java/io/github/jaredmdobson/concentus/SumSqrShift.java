package io.github.jaredmdobson.concentus;

class SumSqrShift {
   static void silk_sum_sqr_shift(BoxedValueInt var0, BoxedValueInt var1, short[] var2, int var3, int var4) {
      int var8 = 0;
      byte var6 = 0;
      var4--;

      byte var5;
      for (var5 = 0; var5 < var4; var5 += 2) {
         var8 = Inlines.silk_SMLABB_ovflw(var8, var2[var3 + var5], var2[var3 + var5]);
         var8 = Inlines.silk_SMLABB_ovflw(var8, var2[var3 + var5 + 1], var2[var3 + var5 + 1]);
         if (var8 < 0) {
            var8 = (int)Inlines.silk_RSHIFT_uint(var8, 2);
            var6 = 2;
            var5 += 2;
            break;
         }
      }

      for (; var5 < var4; var5 += 2) {
         int var7 = Inlines.silk_SMULBB(var2[var3 + var5], var2[var3 + var5]);
         var7 = Inlines.silk_SMLABB_ovflw(var7, var2[var3 + var5 + 1], var2[var3 + var5 + 1]);
         var8 = (int)Inlines.silk_ADD_RSHIFT_uint(var8, var7, var6);
         if (var8 < 0) {
            var8 = (int)Inlines.silk_RSHIFT_uint(var8, 2);
            var6 += 2;
         }
      }

      if (var5 == var4) {
         int var11 = Inlines.silk_SMULBB(var2[var3 + var5], var2[var3 + var5]);
         var8 = (int)Inlines.silk_ADD_RSHIFT_uint(var8, var11, var6);
      }

      if ((var8 & -1073741824) != 0) {
         var8 = (int)Inlines.silk_RSHIFT_uint(var8, 2);
         var6 += 2;
      }

      var1.Val = var6;
      var0.Val = var8;
   }

   static void silk_sum_sqr_shift(BoxedValueInt var0, BoxedValueInt var1, short[] var2, int var3) {
      int var7 = 0;
      byte var5 = 0;
      var3--;

      byte var4;
      for (var4 = 0; var4 < var3; var4 += 2) {
         var7 = Inlines.silk_SMLABB_ovflw(var7, var2[var4], var2[var4]);
         var7 = Inlines.silk_SMLABB_ovflw(var7, var2[var4 + 1], var2[var4 + 1]);
         if (var7 < 0) {
            var7 = (int)Inlines.silk_RSHIFT_uint(var7, 2);
            var5 = 2;
            var4 += 2;
            break;
         }
      }

      for (; var4 < var3; var4 += 2) {
         int var6 = Inlines.silk_SMULBB(var2[var4], var2[var4]);
         var6 = Inlines.silk_SMLABB_ovflw(var6, var2[var4 + 1], var2[var4 + 1]);
         var7 = (int)Inlines.silk_ADD_RSHIFT_uint(var7, var6, var5);
         if (var7 < 0) {
            var7 = (int)Inlines.silk_RSHIFT_uint(var7, 2);
            var5 += 2;
         }
      }

      if (var4 == var3) {
         int var10 = Inlines.silk_SMULBB(var2[var4], var2[var4]);
         var7 = (int)Inlines.silk_ADD_RSHIFT_uint(var7, var10, var5);
      }

      if ((var7 & -1073741824) != 0) {
         var7 = (int)Inlines.silk_RSHIFT_uint(var7, 2);
         var5 += 2;
      }

      var1.Val = var5;
      var0.Val = var7;
   }
}
