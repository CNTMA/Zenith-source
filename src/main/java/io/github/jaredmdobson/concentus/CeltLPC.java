package io.github.jaredmdobson.concentus;

class CeltLPC {
   static void celt_lpc(int[] var0, int[] var1, int var2) {
      int var6 = var1[0];
      int[] var7 = new int[var2];
      if (var1[0] != 0) {
         for (int var3 = 0; var3 < var2; var3++) {
            int var8 = 0;

            for (int var4 = 0; var4 < var3; var4++) {
               var8 += Inlines.MULT32_32_Q31(var7[var4], var1[var3 - var4]);
            }

            var8 += Inlines.SHR32(var1[var3 + 1], 3);
            int var5 = 0 - Inlines.frac_div32(Inlines.SHL32(var8, 3), var6);
            var7[var3] = Inlines.SHR32(var5, 3);

            for (int var12 = 0; var12 < var3 + 1 >> 1; var12++) {
               int var9 = var7[var12];
               int var10 = var7[var3 - 1 - var12];
               var7[var12] = var9 + Inlines.MULT32_32_Q31(var5, var10);
               var7[var3 - 1 - var12] = var10 + Inlines.MULT32_32_Q31(var5, var9);
            }

            var6 -= Inlines.MULT32_32_Q31(Inlines.MULT32_32_Q31(var5, var5), var6);
            if (var6 < Inlines.SHR32(var1[0], 10)) {
               break;
            }
         }
      }

      for (int var11 = 0; var11 < var2; var11++) {
         var0[var11] = Inlines.ROUND16(var7[var11], 16);
      }
   }

   static void celt_iir(int[] var0, int var1, int[] var2, int[] var3, int var4, int var5, int var6, int[] var7) {
      int[] var10 = new int[var6];
      int[] var11 = new int[var5 + var6];
      Inlines.OpusAssert((var6 & 3) == 0);
      BoxedValueInt var12 = new BoxedValueInt(0);
      BoxedValueInt var13 = new BoxedValueInt(0);
      BoxedValueInt var14 = new BoxedValueInt(0);
      BoxedValueInt var15 = new BoxedValueInt(0);

      for (int var8 = 0; var8 < var6; var8++) {
         var10[var8] = var2[var6 - var8 - 1];
      }

      int var21;
      for (var21 = 0; var21 < var6; var21++) {
         var11[var21] = 0 - var7[var6 - var21 - 1];
      }

      while (var21 < var5 + var6) {
         var11[var21] = 0;
         var21++;
      }

      for (var21 = 0; var21 < var5 - 3; var21 += 4) {
         var12.Val = var0[var1 + var21];
         var13.Val = var0[var1 + var21 + 1];
         var14.Val = var0[var1 + var21 + 2];
         var15.Val = var0[var1 + var21 + 3];
         Kernels.xcorr_kernel(var10, var11, var21, var12, var13, var14, var15, var6);
         int var16 = var12.Val;
         int var17 = var13.Val;
         int var18 = var14.Val;
         int var19 = var15.Val;
         var11[var21 + var6] = 0 - Inlines.ROUND16(var16, 12);
         var3[var4 + var21] = var16;
         var17 = Inlines.MAC16_16(var17, var11[var21 + var6], var2[0]);
         var11[var21 + var6 + 1] = 0 - Inlines.ROUND16(var17, 12);
         var3[var4 + var21 + 1] = var17;
         var18 = Inlines.MAC16_16(var18, var11[var21 + var6 + 1], var2[0]);
         var18 = Inlines.MAC16_16(var18, var11[var21 + var6], var2[1]);
         var11[var21 + var6 + 2] = 0 - Inlines.ROUND16(var18, 12);
         var3[var4 + var21 + 2] = var18;
         var19 = Inlines.MAC16_16(var19, var11[var21 + var6 + 2], var2[0]);
         var19 = Inlines.MAC16_16(var19, var11[var21 + var6 + 1], var2[1]);
         var19 = Inlines.MAC16_16(var19, var11[var21 + var6], var2[2]);
         var11[var21 + var6 + 3] = 0 - Inlines.ROUND16(var19, 12);
         var3[var4 + var21 + 3] = var19;
      }

      while (var21 < var5) {
         int var20 = var0[var1 + var21];

         for (int var9 = 0; var9 < var6; var9++) {
            var20 -= Inlines.MULT16_16(var10[var9], var11[var21 + var9]);
         }

         var11[var21 + var6] = Inlines.ROUND16(var20, 12);
         var3[var4 + var21] = var20;
         var21++;
      }

      for (int var23 = 0; var23 < var6; var23++) {
         var7[var23] = var3[var4 + var5 - var23 - 1];
      }
   }
}
