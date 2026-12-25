package io.github.jaredmdobson.concentus;

class MDCT {
   static void clt_mdct_forward(MDCTLookup var0, int[] var1, int var2, int[] var3, int var4, int[] var5, int var6, int var7, int var8) {
      FFTState var15 = var0.kfft[var7];
      int var17 = 0;
      int var19 = var15.scale_shift - 1;
      short var18 = var15.scale;
      int var10 = var0.n;
      short[] var16 = var0.trig;

      for (int var9 = 0; var9 < var7; var9++) {
         var10 >>= 1;
         var17 += var10;
      }

      int var11 = var10 >> 1;
      int var12 = var10 >> 2;
      int[] var13 = new int[var11];
      int[] var14 = new int[var12 * 2];
      int var20 = var2 + (var6 >> 1);
      int var21 = var2 + var11 - 1 + (var6 >> 1);
      int var22 = 0;
      int var23 = var6 >> 1;
      int var24 = (var6 >> 1) - 1;

      int var28;
      for (var28 = 0; var28 < var6 + 3 >> 2; var28++) {
         var13[var22++] = Inlines.MULT16_32_Q15(var5[var24], var1[var20 + var11]) + Inlines.MULT16_32_Q15(var5[var23], var1[var21]);
         var13[var22++] = Inlines.MULT16_32_Q15(var5[var23], var1[var20]) - Inlines.MULT16_32_Q15(var5[var24], var1[var21 - var11]);
         var20 += 2;
         var21 -= 2;
         var23 += 2;
         var24 -= 2;
      }

      int var41 = 0;
      var24 = var6 - 1;

      while (var28 < var12 - (var6 + 3 >> 2)) {
         var13[var22++] = var1[var21];
         var13[var22++] = var1[var20];
         var20 += 2;
         var21 -= 2;
         var28++;
      }

      while (var28 < var12) {
         var13[var22++] = Inlines.MULT16_32_Q15(var5[var24], var1[var21]) - Inlines.MULT16_32_Q15(var5[var41], var1[var20 - var11]);
         var13[var22++] = Inlines.MULT16_32_Q15(var5[var24], var1[var20]) + Inlines.MULT16_32_Q15(var5[var41], var1[var21 + var11]);
         var20 += 2;
         var21 -= 2;
         var41 += 2;
         var24 -= 2;
         var28++;
      }

      var20 = 0;
      var21 = var17;

      for (int var29 = 0; var29 < var12; var29++) {
         short var39 = var16[var21 + var29];
         var41 = var16[var21 + var12 + var29];
         var24 = var13[var20++];
         int var25 = var13[var20++];
         int var26 = KissFFT.S_MUL(var24, var39) - KissFFT.S_MUL(var25, var41);
         int var27 = KissFFT.S_MUL(var25, var39) + KissFFT.S_MUL(var24, var41);
         var14[2 * var15.bitrev[var29]] = Inlines.PSHR32(Inlines.MULT16_32_Q16((int)var18, var26), var19);
         var14[2 * var15.bitrev[var29] + 1] = Inlines.PSHR32(Inlines.MULT16_32_Q16((int)var18, var27), var19);
      }

      KissFFT.opus_fft_impl(var15, var14, 0);
      byte var33 = 0;
      var21 = var4;
      var22 = var4 + var8 * (var11 - 1);
      var41 = var17;

      for (int var30 = 0; var30 < var12; var30++) {
         var24 = KissFFT.S_MUL(var14[var33 + 1], var16[var41 + var12 + var30]) - KissFFT.S_MUL(var14[var33], var16[var41 + var30]);
         int var47 = KissFFT.S_MUL(var14[var33], var16[var41 + var12 + var30]) + KissFFT.S_MUL(var14[var33 + 1], var16[var41 + var30]);
         var3[var21] = var24;
         var3[var22] = var47;
         var33 += 2;
         var21 += 2 * var8;
         var22 -= 2 * var8;
      }
   }

   static void clt_mdct_backward(MDCTLookup var0, int[] var1, int var2, int[] var3, int var4, int[] var5, int var6, int var7, int var8) {
      int var13 = 0;
      int var10 = var0.n;

      for (int var9 = 0; var9 < var7; var9++) {
         var10 >>= 1;
         var13 += var10;
      }

      int var11 = var10 >> 1;
      int var12 = var10 >> 2;
      int var15 = var2 + var8 * (var11 - 1);
      int var16 = var4 + (var6 >> 1);
      short[] var19 = var0.kfft[var7].bitrev;
      int var20 = 0;

      for (int var30 = 0; var30 < var12; var30++) {
         short var21 = var19[var20++];
         int var22 = var16 + 2 * var21;
         var3[var22 + 1] = KissFFT.S_MUL(var1[var15], var0.trig[var13 + var30]) + KissFFT.S_MUL(var1[var2], var0.trig[var13 + var12 + var30]);
         var3[var22] = KissFFT.S_MUL(var1[var2], var0.trig[var13 + var30]) - KissFFT.S_MUL(var1[var15], var0.trig[var13 + var12 + var30]);
         var2 += 2 * var8;
         var15 -= 2 * var8;
      }

      KissFFT.opus_fft_impl(var0.kfft[var7], var3, var4 + (var6 >> 1));
      int var17 = var4 + (var6 >> 1);
      int var18 = var4 + (var6 >> 1) + var11 - 2;
      int var34 = var13;
      int var35 = var34 + var12 - 1;
      int var23 = var34 + var11 - 1;

      for (int var31 = 0; var31 < var12 + 1 >> 1; var31++) {
         int var24 = var3[var17 + 1];
         int var25 = var3[var17];
         short var28 = var0.trig[var34 + var31];
         short var29 = var0.trig[var34 + var12 + var31];
         int var26 = KissFFT.S_MUL(var24, var28) + KissFFT.S_MUL(var25, var29);
         int var27 = KissFFT.S_MUL(var24, var29) - KissFFT.S_MUL(var25, var28);
         var24 = var3[var18 + 1];
         var25 = var3[var18];
         var3[var17] = var26;
         var3[var18 + 1] = var27;
         var28 = var0.trig[var35 - var31];
         var29 = var0.trig[var23 - var31];
         var26 = KissFFT.S_MUL(var24, var28) + KissFFT.S_MUL(var25, var29);
         var27 = KissFFT.S_MUL(var24, var29) - KissFFT.S_MUL(var25, var28);
         var3[var18] = var26;
         var3[var17 + 1] = var27;
         var17 += 2;
         var18 -= 2;
      }

      int var14 = var4 + var6 - 1;
      var18 = var4;
      int var37 = 0;
      int var39 = var6 - 1;

      for (int var32 = 0; var32 < var6 / 2; var32++) {
         int var41 = var3[var14];
         int var43 = var3[var18];
         var3[var18++] = Inlines.MULT16_32_Q15(var5[var39], var43) - Inlines.MULT16_32_Q15(var5[var37], var41);
         var3[var14--] = Inlines.MULT16_32_Q15(var5[var37], var43) + Inlines.MULT16_32_Q15(var5[var39], var41);
         var37++;
         var39--;
      }
   }
}
