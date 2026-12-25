package io.github.jaredmdobson.concentus;

class Schur {
   static int silk_schur(short[] var0, int[] var1, int var2) {
      int[][] var6 = Arrays.InitTwoDimensionalArrayInt(17, 2);
      Inlines.OpusAssert(var2 == 6 || var2 == 8 || var2 == 10 || var2 == 12 || var2 == 14 || var2 == 16);
      int var5 = Inlines.silk_CLZ32(var1[0]);
      if (var5 < 2) {
         for (int var3 = 0; var3 < var2 + 1; var3++) {
            var6[var3][0] = var6[var3][1] = Inlines.silk_RSHIFT(var1[var3], 1);
         }
      } else if (var5 > 2) {
         var5 -= 2;

         for (int var10 = 0; var10 < var2 + 1; var10++) {
            var6[var10][0] = var6[var10][1] = Inlines.silk_LSHIFT(var1[var10], var5);
         }
      } else {
         for (int var11 = 0; var11 < var2 + 1; var11++) {
            var6[var11][0] = var6[var11][1] = var1[var11];
         }
      }

      int var12;
      for (var12 = 0; var12 < var2; var12++) {
         if (Inlines.silk_abs_int32(var6[var12 + 1][0]) >= var6[0][1]) {
            if (var6[var12 + 1][0] > 0) {
               var0[var12] = -32440;
            } else {
               var0[var12] = 32440;
            }

            var12++;
            break;
         }

         int var9 = 0 - Inlines.silk_DIV32_16(var6[var12 + 1][0], Inlines.silk_max_32(Inlines.silk_RSHIFT(var6[0][1], 15), 1));
         var9 = Inlines.silk_SAT16(var9);
         var0[var12] = (short)var9;

         for (int var4 = 0; var4 < var2 - var12; var4++) {
            int var7 = var6[var4 + var12 + 1][0];
            int var8 = var6[var4][1];
            var6[var4 + var12 + 1][0] = Inlines.silk_SMLAWB(var7, Inlines.silk_LSHIFT(var8, 1), var9);
            var6[var4][1] = Inlines.silk_SMLAWB(var8, Inlines.silk_LSHIFT(var7, 1), var9);
         }
      }

      while (var12 < var2) {
         var0[var12] = 0;
         var12++;
      }

      return Inlines.silk_max_32(1, var6[0][1]);
   }

   static int silk_schur64(int[] var0, int[] var1, int var2) {
      int[][] var5 = Arrays.InitTwoDimensionalArrayInt(17, 2);
      Inlines.OpusAssert(var2 == 6 || var2 == 8 || var2 == 10 || var2 == 12 || var2 == 14 || var2 == 16);
      if (var1[0] <= 0) {
         Arrays.MemSet(var0, 0, var2);
         return 0;
      }

      for (int var3 = 0; var3 < var2 + 1; var3++) {
         var5[var3][0] = var5[var3][1] = var1[var3];
      }

      int var9;
      for (var9 = 0; var9 < var2; var9++) {
         if (Inlines.silk_abs_int32(var5[var9 + 1][0]) >= var5[0][1]) {
            if (var5[var9 + 1][0] > 0) {
               var0[var9] = -64881;
            } else {
               var0[var9] = 64881;
            }

            var9++;
            break;
         }

         int var8 = Inlines.silk_DIV32_varQ(-var5[var9 + 1][0], var5[0][1], 31);
         var0[var9] = Inlines.silk_RSHIFT_ROUND(var8, 15);

         for (int var4 = 0; var4 < var2 - var9; var4++) {
            int var6 = var5[var4 + var9 + 1][0];
            int var7 = var5[var4][1];
            var5[var4 + var9 + 1][0] = var6 + Inlines.silk_SMMUL(Inlines.silk_LSHIFT(var7, 1), var8);
            var5[var4][1] = var7 + Inlines.silk_SMMUL(Inlines.silk_LSHIFT(var6, 1), var8);
         }
      }

      while (var9 < var2) {
         var0[var9] = 0;
         var9++;
      }

      return Inlines.silk_max_32(1, var5[0][1]);
   }
}
