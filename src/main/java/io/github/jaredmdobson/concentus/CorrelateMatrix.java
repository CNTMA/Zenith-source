package io.github.jaredmdobson.concentus;

class CorrelateMatrix {
   static void silk_corrVector(short[] var0, int var1, short[] var2, int var3, int var4, int var5, int[] var6, int var7) {
      int var10 = var1 + var5 - 1;
      int var11 = var3;
      if (var7 > 0) {
         for (int var8 = 0; var8 < var5; var8++) {
            int var12 = 0;

            for (int var9 = 0; var9 < var4; var9++) {
               var12 += Inlines.silk_RSHIFT32(Inlines.silk_SMULBB(var0[var10 + var9], var2[var11 + var9]), var7);
            }

            var6[var8] = var12;
            var10--;
         }
      } else {
         Inlines.OpusAssert(var7 == 0);

         for (int var13 = 0; var13 < var5; var13++) {
            var6[var13] = Inlines.silk_inner_prod(var0, var10, var2, var11, var4);
            var10--;
         }
      }
   }

   static void silk_corrMatrix(short[] var0, int var1, int var2, int var3, int var4, int[] var5, int var6, BoxedValueInt var7) {
      BoxedValueInt var16 = new BoxedValueInt(0);
      BoxedValueInt var17 = new BoxedValueInt(0);
      SumSqrShift.silk_sum_sqr_shift(var16, var17, var0, var1, var2 + var3 - 1);
      int var12 = var16.Val;
      int var13 = var17.Val;
      int var11 = Inlines.silk_max(var4 - Inlines.silk_CLZ32(var12), 0);
      var12 = Inlines.silk_RSHIFT32(var12, var11);
      var13 += var11;

      for (int var8 = var1; var8 < var1 + var3 - 1; var8++) {
         var12 -= Inlines.silk_RSHIFT32(Inlines.silk_SMULBB(var0[var8], var0[var8]), var13);
      }

      if (var13 < var7.Val) {
         var12 = Inlines.silk_RSHIFT32(var12, var7.Val - var13);
         var13 = var7.Val;
      }

      Inlines.MatrixSet(var5, var6, 0, 0, var3, var12);
      int var14 = var1 + var3 - 1;

      for (int var9 = 1; var9 < var3; var9++) {
         int var23 = Inlines.silk_SUB32(var12, Inlines.silk_RSHIFT32(Inlines.silk_SMULBB(var0[var14 + var2 - var9], var0[var14 + var2 - var9]), var13));
         var12 = Inlines.silk_ADD32(var23, Inlines.silk_RSHIFT32(Inlines.silk_SMULBB(var0[var14 - var9], var0[var14 - var9]), var13));
         Inlines.MatrixSet(var5, var6, var9, var9, var3, var12);
      }

      int var15 = var1 + var3 - 2;
      if (var13 > 0) {
         for (int var10 = 1; var10 < var3; var10++) {
            var12 = 0;

            for (int var18 = 0; var18 < var2; var18++) {
               var12 += Inlines.silk_RSHIFT32(Inlines.silk_SMULBB(var0[var14 + var18], var0[var15 + var18]), var13);
            }

            Inlines.MatrixSet(var5, var6, var10, 0, var3, var12);
            Inlines.MatrixSet(var5, var6, 0, var10, var3, var12);

            for (int var19 = 1; var19 < var3 - var10; var19++) {
               int var25 = Inlines.silk_SUB32(var12, Inlines.silk_RSHIFT32(Inlines.silk_SMULBB(var0[var14 + var2 - var19], var0[var15 + var2 - var19]), var13));
               var12 = Inlines.silk_ADD32(var25, Inlines.silk_RSHIFT32(Inlines.silk_SMULBB(var0[var14 - var19], var0[var15 - var19]), var13));
               Inlines.MatrixSet(var5, var6, var10 + var19, var19, var3, var12);
               Inlines.MatrixSet(var5, var6, var19, var10 + var19, var3, var12);
            }

            var15--;
         }
      } else {
         for (int var21 = 1; var21 < var3; var21++) {
            var12 = Inlines.silk_inner_prod(var0, var14, var0, var15, var2);
            Inlines.MatrixSet(var5, var6, var21, 0, var3, var12);
            Inlines.MatrixSet(var5, var6, 0, var21, var3, var12);

            for (int var20 = 1; var20 < var3 - var21; var20++) {
               int var27 = Inlines.silk_SUB32(var12, Inlines.silk_SMULBB(var0[var14 + var2 - var20], var0[var15 + var2 - var20]));
               var12 = Inlines.silk_SMLABB(var27, var0[var14 - var20], var0[var15 - var20]);
               Inlines.MatrixSet(var5, var6, var21 + var20, var20, var3, var12);
               Inlines.MatrixSet(var5, var6, var20, var21 + var20, var3, var12);
            }

            var15--;
         }
      }

      var7.Val = var13;
   }
}
