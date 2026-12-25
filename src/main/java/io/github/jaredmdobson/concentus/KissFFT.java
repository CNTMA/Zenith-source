package io.github.jaredmdobson.concentus;

class KissFFT {
   static final int MAXFACTORS = 8;

   static int S_MUL(int var0, int var1) {
      return Inlines.MULT16_32_Q15(var1, var0);
   }

   static int S_MUL(int var0, short var1) {
      return Inlines.MULT16_32_Q15(var1, var0);
   }

   static int HALF_OF(int var0) {
      return var0 >> 1;
   }

   static void kf_bfly2(int[] var0, int var1, int var2, int var3) {
      short var6 = 23170;
      Inlines.OpusAssert(var2 == 4);

      for (int var5 = 0; var5 < var3; var5++) {
         int var4 = var1 + 8;
         int var7 = var0[var4 + 0];
         int var8 = var0[var4 + 1];
         var0[var4 + 0] = var0[var1 + 0] - var7;
         var0[var4 + 1] = var0[var1 + 1] - var8;
         var0[var1 + 0] = var0[var1 + 0] + var7;
         var0[var1 + 1] = var0[var1 + 1] + var8;
         var7 = S_MUL(var0[var4 + 2] + var0[var4 + 3], var6);
         var8 = S_MUL(var0[var4 + 3] - var0[var4 + 2], var6);
         var0[var4 + 2] = var0[var1 + 2] - var7;
         var0[var4 + 3] = var0[var1 + 3] - var8;
         var0[var1 + 2] = var0[var1 + 2] + var7;
         var0[var1 + 3] = var0[var1 + 3] + var8;
         var7 = var0[var4 + 5];
         var8 = 0 - var0[var4 + 4];
         var0[var4 + 4] = var0[var1 + 4] - var7;
         var0[var4 + 5] = var0[var1 + 5] - var8;
         var0[var1 + 4] = var0[var1 + 4] + var7;
         var0[var1 + 5] = var0[var1 + 5] + var8;
         var7 = S_MUL(var0[var4 + 7] - var0[var4 + 6], var6);
         var8 = S_MUL(0 - var0[var4 + 7] - var0[var4 + 6], var6);
         var0[var4 + 6] = var0[var1 + 6] - var7;
         var0[var4 + 7] = var0[var1 + 7] - var8;
         var0[var1 + 6] = var0[var1 + 6] + var7;
         var0[var1 + 7] = var0[var1 + 7] + var8;
         var1 += 16;
      }
   }

   static void kf_bfly4(int[] var0, int var1, int var2, FFTState var3, int var4, int var5, int var6) {
      if (var4 == 1) {
         for (int var7 = 0; var7 < var5; var7++) {
            int var8 = var0[var1 + 0] - var0[var1 + 4];
            int var9 = var0[var1 + 1] - var0[var1 + 5];
            var0[var1 + 0] = var0[var1 + 0] + var0[var1 + 4];
            var0[var1 + 1] = var0[var1 + 1] + var0[var1 + 5];
            int var10 = var0[var1 + 2] + var0[var1 + 6];
            int var11 = var0[var1 + 3] + var0[var1 + 7];
            var0[var1 + 4] = var0[var1 + 0] - var10;
            var0[var1 + 5] = var0[var1 + 1] - var11;
            var0[var1 + 0] = var0[var1 + 0] + var10;
            var0[var1 + 1] = var0[var1 + 1] + var11;
            var10 = var0[var1 + 2] - var0[var1 + 6];
            var11 = var0[var1 + 3] - var0[var1 + 7];
            var0[var1 + 2] = var8 + var11;
            var0[var1 + 3] = var9 - var10;
            var0[var1 + 6] = var8 - var11;
            var0[var1 + 7] = var9 + var10;
            var1 += 8;
         }
      } else {
         int var24 = var1;

         for (int var29 = 0; var29 < var5; var29++) {
            var1 = var24 + 2 * var29 * var6;
            int var25 = var1 + 2 * var4;
            int var26 = var1 + 4 * var4;
            int var27 = var1 + 6 * var4;
            int var21 = 0;
            int var22 = 0;
            int var23 = 0;

            for (int var30 = 0; var30 < var4; var30++) {
               int var31 = S_MUL(var0[var25], var3.twiddles[var21]) - S_MUL(var0[var25 + 1], var3.twiddles[var21 + 1]);
               int var33 = S_MUL(var0[var25], var3.twiddles[var21 + 1]) + S_MUL(var0[var25 + 1], var3.twiddles[var21]);
               int var35 = S_MUL(var0[var26], var3.twiddles[var22]) - S_MUL(var0[var26 + 1], var3.twiddles[var22 + 1]);
               int var12 = S_MUL(var0[var26], var3.twiddles[var22 + 1]) + S_MUL(var0[var26 + 1], var3.twiddles[var22]);
               int var13 = S_MUL(var0[var27], var3.twiddles[var23]) - S_MUL(var0[var27 + 1], var3.twiddles[var23 + 1]);
               int var14 = S_MUL(var0[var27], var3.twiddles[var23 + 1]) + S_MUL(var0[var27 + 1], var3.twiddles[var23]);
               int var19 = var0[var1] - var35;
               int var20 = var0[var1 + 1] - var12;
               var0[var1] += var35;
               var0[var1 + 1] = var0[var1 + 1] + var12;
               int var15 = var31 + var13;
               int var16 = var33 + var14;
               int var17 = var31 - var13;
               int var18 = var33 - var14;
               var0[var26] = var0[var1] - var15;
               var0[var26 + 1] = var0[var1 + 1] - var16;
               var21 += var2 * 2;
               var22 += var2 * 4;
               var23 += var2 * 6;
               var0[var1] += var15;
               var0[var1 + 1] = var0[var1 + 1] + var16;
               var0[var25] = var19 + var18;
               var0[var25 + 1] = var20 - var17;
               var0[var27] = var19 - var18;
               var0[var27 + 1] = var20 + var17;
               var1 += 2;
               var25 += 2;
               var26 += 2;
               var27 += 2;
            }
         }
      }
   }

   static void kf_bfly3(int[] var0, int var1, int var2, FFTState var3, int var4, int var5, int var6) {
      int var9 = 2 * var4;
      int var10 = 4 * var4;
      int var21 = var1;

      for (int var7 = 0; var7 < var5; var7++) {
         var1 = var21 + 2 * var7 * var6;
         int var12 = 0;
         int var11 = 0;
         int var8 = var4;

         do {
            int var15 = S_MUL(var0[var1 + var9], var3.twiddles[var11]) - S_MUL(var0[var1 + var9 + 1], var3.twiddles[var11 + 1]);
            int var16 = S_MUL(var0[var1 + var9], var3.twiddles[var11 + 1]) + S_MUL(var0[var1 + var9 + 1], var3.twiddles[var11]);
            int var17 = S_MUL(var0[var1 + var10], var3.twiddles[var12]) - S_MUL(var0[var1 + var10 + 1], var3.twiddles[var12 + 1]);
            int var18 = S_MUL(var0[var1 + var10], var3.twiddles[var12 + 1]) + S_MUL(var0[var1 + var10 + 1], var3.twiddles[var12]);
            int var19 = var15 + var17;
            int var20 = var16 + var18;
            int var13 = var15 - var17;
            int var14 = var16 - var18;
            var11 += var2 * 2;
            var12 += var2 * 4;
            var0[var1 + var9] = var0[var1 + 0] - HALF_OF(var19);
            var0[var1 + var9 + 1] = var0[var1 + 1] - HALF_OF(var20);
            var13 = S_MUL(var13, -28378);
            var14 = S_MUL(var14, -28378);
            var0[var1 + 0] = var0[var1 + 0] + var19;
            var0[var1 + 1] = var0[var1 + 1] + var20;
            var0[var1 + var10] = var0[var1 + var9] + var14;
            var0[var1 + var10 + 1] = var0[var1 + var9 + 1] - var13;
            var0[var1 + var9] = var0[var1 + var9] - var14;
            var0[var1 + var9 + 1] = var0[var1 + var9 + 1] + var13;
            var1 += 2;
         } while (--var8 != 0);
      }
   }

   static void kf_bfly5(int[] var0, int var1, int var2, FFTState var3, int var4, int var5, int var6) {
      int var40 = var1;
      short var41 = 10126;
      short var42 = -31164;
      short var43 = -26510;
      short var44 = -19261;

      for (int var12 = 0; var12 < var5; var12++) {
         int var48 = 0;
         int var47 = 0;
         int var46 = 0;
         int var45 = 0;
         var1 = var40 + 2 * var12 * var6;
         int var7 = var1;
         int var8 = var1 + 2 * var4;
         int var9 = var1 + 4 * var4;
         int var10 = var1 + 6 * var4;
         int var11 = var1 + 8 * var4;

         for (int var13 = 0; var13 < var4; var13++) {
            int var14 = var0[var7 + 0];
            int var15 = var0[var7 + 1];
            int var16 = S_MUL(var0[var8 + 0], var3.twiddles[var45]) - S_MUL(var0[var8 + 1], var3.twiddles[var45 + 1]);
            int var17 = S_MUL(var0[var8 + 0], var3.twiddles[var45 + 1]) + S_MUL(var0[var8 + 1], var3.twiddles[var45]);
            int var18 = S_MUL(var0[var9 + 0], var3.twiddles[var46]) - S_MUL(var0[var9 + 1], var3.twiddles[var46 + 1]);
            int var19 = S_MUL(var0[var9 + 0], var3.twiddles[var46 + 1]) + S_MUL(var0[var9 + 1], var3.twiddles[var46]);
            int var20 = S_MUL(var0[var10 + 0], var3.twiddles[var47]) - S_MUL(var0[var10 + 1], var3.twiddles[var47 + 1]);
            int var21 = S_MUL(var0[var10 + 0], var3.twiddles[var47 + 1]) + S_MUL(var0[var10 + 1], var3.twiddles[var47]);
            int var22 = S_MUL(var0[var11 + 0], var3.twiddles[var48]) - S_MUL(var0[var11 + 1], var3.twiddles[var48 + 1]);
            int var23 = S_MUL(var0[var11 + 0], var3.twiddles[var48 + 1]) + S_MUL(var0[var11 + 1], var3.twiddles[var48]);
            var45 += 2 * var2;
            var46 += 4 * var2;
            var47 += 6 * var2;
            var48 += 8 * var2;
            int var28 = var16 + var22;
            int var29 = var17 + var23;
            int var34 = var16 - var22;
            int var35 = var17 - var23;
            int var30 = var18 + var20;
            int var31 = var19 + var21;
            int var32 = var18 - var20;
            int var33 = var19 - var21;
            var0[var7 + 0] = var0[var7 + 0] + var28 + var30;
            var0[var7 + 1] = var0[var7 + 1] + var29 + var31;
            int var24 = var14 + S_MUL(var28, var41) + S_MUL(var30, var43);
            int var25 = var15 + S_MUL(var29, var41) + S_MUL(var31, var43);
            int var26 = S_MUL(var35, var42) + S_MUL(var33, var44);
            int var27 = 0 - S_MUL(var34, var42) - S_MUL(var32, var44);
            var0[var8 + 0] = var24 - var26;
            var0[var8 + 1] = var25 - var27;
            var0[var11 + 0] = var24 + var26;
            var0[var11 + 1] = var25 + var27;
            int var36 = var14 + S_MUL(var28, var43) + S_MUL(var30, var41);
            int var37 = var15 + S_MUL(var29, var43) + S_MUL(var31, var41);
            int var38 = 0 - S_MUL(var35, var44) + S_MUL(var33, var42);
            int var39 = S_MUL(var34, var44) - S_MUL(var32, var42);
            var0[var9 + 0] = var36 + var38;
            var0[var9 + 1] = var37 + var39;
            var0[var10 + 0] = var36 - var38;
            var0[var10 + 1] = var37 - var39;
            var7 += 2;
            var8 += 2;
            var9 += 2;
            var10 += 2;
            var11 += 2;
         }
      }
   }

   static void opus_fft_impl(FFTState var0, int[] var1, int var2) {
      int[] var7 = new int[8];
      int var9 = var0.shift > 0 ? var0.shift : 0;
      var7[0] = 1;
      int var6 = 0;

      short var4;
      do {
         short var5 = var0.factors[2 * var6];
         var4 = var0.factors[2 * var6 + 1];
         var7[var6 + 1] = var7[var6] * var5;
         var6++;
      } while (var4 != 1);

      var4 = var0.factors[2 * var6 - 1];

      for (int var8 = var6 - 1; var8 >= 0; var8--) {
         short var3;
         if (var8 != 0) {
            var3 = var0.factors[2 * var8 - 1];
         } else {
            var3 = 1;
         }

         switch (var0.factors[2 * var8]) {
            case 2:
               kf_bfly2(var1, var2, var4, var7[var8]);
               break;
            case 3:
               kf_bfly3(var1, var2, var7[var8] << var9, var0, var4, var7[var8], var3);
               break;
            case 4:
               kf_bfly4(var1, var2, var7[var8] << var9, var0, var4, var7[var8], var3);
               break;
            case 5:
               kf_bfly5(var1, var2, var7[var8] << var9, var0, var4, var7[var8], var3);
         }

         var4 = var3;
      }
   }

   static void opus_fft(FFTState var0, int[] var1, int[] var2) {
      int var4 = var0.scale_shift - 1;
      short var5 = var0.scale;
      Inlines.OpusAssert(var1 != var2, "In-place FFT not supported");

      for (int var3 = 0; var3 < var0.nfft; var3++) {
         var2[2 * var0.bitrev[var3]] = Inlines.SHR32(Inlines.MULT16_32_Q16(var5, var1[2 * var3]), var4);
         var2[2 * var0.bitrev[var3] + 1] = Inlines.SHR32(Inlines.MULT16_32_Q16(var5, var1[2 * var3 + 1]), var4);
      }

      opus_fft_impl(var0, var2, 0);
   }
}
