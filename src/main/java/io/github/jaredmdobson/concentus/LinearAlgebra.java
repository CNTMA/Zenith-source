package io.github.jaredmdobson.concentus;

class LinearAlgebra {
   static void silk_solve_LDL(int[] var0, int var1, int var2, int[] var3, int[] var4) {
      Inlines.OpusAssert(var2 <= 16);
      int[] var5 = new int[var2 * var2];
      int[] var6 = new int[16];
      int[] var7 = new int[32];
      silk_LDL_factorize(var0, var1, var2, var5, var7);
      silk_LS_SolveFirst(var5, var2, var3, var6);
      silk_LS_divide_Q16(var6, var7, var2);
      silk_LS_SolveLast(var5, var2, var6, var4);
   }

   private static void silk_LDL_factorize(int[] var0, int var1, int var2, int[] var3, int[] var4) {
      int[] var17 = new int[var2];
      int[] var18 = new int[var2];
      Inlines.OpusAssert(var2 <= 16);
      boolean var8 = true;
      int var14 = Inlines.silk_max_32(Inlines.silk_SMMUL(Inlines.silk_ADD_SAT32(var0[var1], var0[var1 + Inlines.silk_SMULBB(var2, var2) - 1]), 21475), 512);

      for (int var9 = 0; var9 < var2 && var8; var9++) {
         var8 = false;

         for (int var6 = 0; var6 < var2; var6++) {
            int[] var10 = var3;
            int var11 = Inlines.MatrixGetPointer(var6, 0, var2);
            int var15 = 0;

            for (int var5 = 0; var5 < var6; var5++) {
               var17[var5] = Inlines.silk_SMULWW(var18[var5], var10[var11 + var5]);
               var15 = Inlines.silk_SMLAWW(var15, var17[var5], var10[var11 + var5]);
            }

            var15 = Inlines.silk_SUB32(Inlines.MatrixGet(var0, var1, var6, var6, var2), var15);
            if (var15 < var14) {
               var15 = Inlines.silk_SUB32(Inlines.silk_SMULBB(var9 + 1, var14), var15);

               for (int var22 = 0; var22 < var2; var22++) {
                  Inlines.MatrixSet(var0, var1, var22, var22, var2, Inlines.silk_ADD32(Inlines.MatrixGet(var0, var1, var22, var22, var2), var15));
               }

               var8 = true;
               break;
            }

            var18[var6] = var15;
            int var19 = Inlines.silk_INVERSE32_varQ(var15, 36);
            int var20 = Inlines.silk_LSHIFT(var19, 4);
            int var16 = Inlines.silk_SUB32(16777216, Inlines.silk_SMULWW(var15, var20));
            int var21 = Inlines.silk_SMULWW(var16, var20);
            var4[var6 * 2 + 0] = var19;
            var4[var6 * 2 + 1] = var21;
            Inlines.MatrixSet(var3, var6, var6, var2, 65536);
            var10 = var0;
            var11 = Inlines.MatrixGetPointer(var6, 0, var2) + var1;
            int[] var12 = var3;
            int var13 = Inlines.MatrixGetPointer(var6 + 1, 0, var2);

            for (int var23 = var6 + 1; var23 < var2; var23++) {
               var15 = 0;

               for (int var7 = 0; var7 < var6; var7++) {
                  var15 = Inlines.silk_SMLAWW(var15, var17[var7], var12[var13 + var7]);
               }

               var15 = Inlines.silk_SUB32(var10[var11 + var23], var15);
               Inlines.MatrixSet(
                  var3, var23, var6, var2, Inlines.silk_ADD32(Inlines.silk_SMMUL(var15, var21), Inlines.silk_RSHIFT(Inlines.silk_SMULWW(var15, var19), 4))
               );
               var13 += var2;
            }
         }
      }

      Inlines.OpusAssert(!var8);
   }

   private static void silk_LS_divide_Q16(int[] var0, int[] var1, int var2) {
      for (int var3 = 0; var3 < var2; var3++) {
         int var5 = var1[var3 * 2 + 0];
         int var6 = var1[var3 * 2 + 1];
         int var4 = var0[var3];
         var0[var3] = Inlines.silk_ADD32(Inlines.silk_SMMUL(var4, var6), Inlines.silk_RSHIFT(Inlines.silk_SMULWW(var4, var5), 4));
      }
   }

   private static void silk_LS_SolveFirst(int[] var0, int var1, int[] var2, int[] var3) {
      for (int var4 = 0; var4 < var1; var4++) {
         int var6 = Inlines.MatrixGetPointer(var4, 0, var1);
         int var7 = 0;

         for (int var5 = 0; var5 < var4; var5++) {
            var7 = Inlines.silk_SMLAWW(var7, var0[var6 + var5], var3[var5]);
         }

         var3[var4] = Inlines.silk_SUB32(var2[var4], var7);
      }
   }

   private static void silk_LS_SolveLast(int[] var0, int var1, int[] var2, int[] var3) {
      for (int var4 = var1 - 1; var4 >= 0; var4--) {
         int var6 = Inlines.MatrixGetPointer(0, var4, var1);
         int var7 = 0;

         for (int var5 = var1 - 1; var5 > var4; var5--) {
            var7 = Inlines.silk_SMLAWW(var7, var0[var6 + Inlines.silk_SMULBB(var5, var1)], var3[var5]);
         }

         var3[var4] = Inlines.silk_SUB32(var2[var4], var7);
      }
   }
}
