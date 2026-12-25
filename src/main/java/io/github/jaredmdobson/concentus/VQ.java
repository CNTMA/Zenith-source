package io.github.jaredmdobson.concentus;

class VQ {
   private static int[] SPREAD_FACTOR = new int[]{15, 10, 5};

   static void exp_rotation1(int[] var0, int var1, int var2, int var3, int var4, int var5) {
      int var8 = var1;
      int var7 = Inlines.NEG16(var5);

      for (int var6 = 0; var6 < var2 - var3; var6++) {
         int var9 = var0[var8];
         int var10 = var0[var8 + var3];
         var0[var8 + var3] = Inlines.EXTRACT16(Inlines.PSHR32(Inlines.MAC16_16(Inlines.MULT16_16(var4, var10), var5, var9), 15));
         var0[var8] = Inlines.EXTRACT16(Inlines.PSHR32(Inlines.MAC16_16(Inlines.MULT16_16(var4, var9), var7, var10), 15));
         var8++;
      }

      var8 = var1 + (var2 - 2 * var3 - 1);

      for (int var11 = var2 - 2 * var3 - 1; var11 >= 0; var11--) {
         int var13 = var0[var8];
         int var14 = var0[var8 + var3];
         var0[var8 + var3] = Inlines.EXTRACT16(Inlines.PSHR32(Inlines.MAC16_16(Inlines.MULT16_16(var4, var14), var5, var13), 15));
         var0[var8] = Inlines.EXTRACT16(Inlines.PSHR32(Inlines.MAC16_16(Inlines.MULT16_16(var4, var13), var7, var14), 15));
         var8--;
      }
   }

   static void exp_rotation(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      int var12 = 0;
      if (2 * var5 < var2 && var6 != 0) {
         int var13 = SPREAD_FACTOR[var6 - 1];
         int var10 = Inlines.celt_div(Inlines.MULT16_16(32767, var2), var2 + var13 * var5);
         int var11 = Inlines.HALF16(Inlines.MULT16_16_Q15(var10, var10));
         int var8 = Inlines.celt_cos_norm(Inlines.EXTEND32(var11));
         int var9 = Inlines.celt_cos_norm(Inlines.EXTEND32(Inlines.SUB16(32767, var11)));
         if (var2 >= 8 * var4) {
            var12 = 1;

            while ((var12 * var12 + var12) * var4 + (var4 >> 2) < var2) {
               var12++;
            }
         }

         var2 = Inlines.celt_udiv(var2, var4);

         for (int var7 = 0; var7 < var4; var7++) {
            if (var3 < 0) {
               if (var12 != 0) {
                  exp_rotation1(var0, var1 + var7 * var2, var2, var12, var9, var8);
               }

               exp_rotation1(var0, var1 + var7 * var2, var2, 1, var8, var9);
            } else {
               exp_rotation1(var0, var1 + var7 * var2, var2, 1, var8, (short)(0 - var9));
               if (var12 != 0) {
                  exp_rotation1(var0, var1 + var7 * var2, var2, var12, var9, (short)(0 - var8));
               }
            }
         }
      }
   }

   static void normalise_residual(int[] var0, int[] var1, int var2, int var3, int var4, int var5) {
      int var7 = Inlines.celt_ilog2(var4) >> 1;
      int var8 = Inlines.VSHR32(var4, 2 * (var7 - 7));
      int var9 = Inlines.MULT16_16_P15(Inlines.celt_rsqrt_norm(var8), var5);
      int var6 = 0;

      do {
         var1[var2 + var6] = Inlines.EXTRACT16(Inlines.PSHR32(Inlines.MULT16_16(var9, var0[var6]), var7 + 1));
      } while (++var6 < var3);
   }

   static int extract_collapse_mask(int[] var0, int var1, int var2) {
      if (var2 <= 1) {
         return 1;
      }

      int var4 = Inlines.celt_udiv(var1, var2);
      int var3 = 0;
      int var5 = 0;

      do {
         int var7 = 0;
         int var6 = 0;

         do {
            var7 |= var0[var5 * var4 + var6];
         } while (++var6 < var4);

         var3 |= (var7 != 0 ? 1 : 0) << var5;
      } while (++var5 < var2);

      return var3;
   }

   static int alg_quant(int[] var0, int var1, int var2, int var3, int var4, int var5, EntropyCoder var6) {
      int[] var7 = new int[var2];
      int[] var8 = new int[var2];
      int[] var9 = new int[var2];
      Inlines.OpusAssert(var3 > 0, "alg_quant() needs at least one pulse");
      Inlines.OpusAssert(var2 > 1, "alg_quant() needs at least two dimensions");
      exp_rotation(var0, var1, var2, 1, var5, var3, var4);
      int var14 = 0;
      int var11 = 0;

      do {
         if (var0[var1 + var11] > 0) {
            var9[var11] = 1;
         } else {
            var9[var11] = -1;
            var0[var1 + var11] = 0 - var0[var1 + var11];
         }

         var8[var11] = 0;
         var7[var11] = 0;
      } while (++var11 < var2);

      int var16 = 0;
      int var15 = 0;
      int var13 = var3;
      if (var3 > var2 >> 1) {
         var11 = 0;

         do {
            var14 += var0[var1 + var11];
         } while (++var11 < var2);

         if (var14 <= var3) {
            var0[var1] = 16384;
            var11 = var1 + 1;

            do {
               var0[var11] = 0;
            } while (++var11 < var2 + var1);

            var14 = 16384;
         }

         short var18 = Inlines.EXTRACT16(Inlines.MULT16_32_Q16(var3 - 1, Inlines.celt_rcp(var14)));
         var11 = 0;

         do {
            var8[var11] = Inlines.MULT16_16_Q15(var0[var1 + var11], var18);
            var7[var11] = var8[var11];
            var16 = Inlines.MAC16_16(var16, var7[var11], var7[var11]);
            var15 = Inlines.MAC16_16(var15, var0[var1 + var11], var7[var11]);
            var7[var11] *= 2;
            var13 -= var8[var11];
         } while (++var11 < var2);
      }

      Inlines.OpusAssert(var13 >= 1, "Allocated too many pulses in the quick pass");
      if (var13 > var2 + 3) {
         int var31 = var13;
         var16 = Inlines.MAC16_16(var16, var31, var31);
         var16 = Inlines.MAC16_16(var16, var31, var7[0]);
         var8[0] += var13;
         var13 = 0;
      }

      byte var12 = 1;

      for (int var10 = 0; var10 < var13; var10++) {
         int var19 = -32767;
         int var20 = 0;
         int var21 = 1 + Inlines.celt_ilog2(var3 - var13 + var10 + 1);
         int var32 = 0;
         var16 = Inlines.ADD16(var16, 1);
         var11 = 0;

         do {
            int var22 = Inlines.EXTRACT16(Inlines.SHR32(Inlines.ADD32(var15, Inlines.EXTEND32(var0[var1 + var11])), var21));
            int var23 = Inlines.ADD16(var16, var7[var11]);
            var22 = Inlines.MULT16_16_Q15(var22, var22);
            if (Inlines.MULT16_16(var20, var22) > Inlines.MULT16_16(var23, var19)) {
               var20 = var23;
               var19 = var22;
               var32 = var11;
            }
         } while (++var11 < var2);

         var15 = Inlines.ADD32(var15, Inlines.EXTEND32(var0[var1 + var32]));
         var16 = Inlines.ADD16(var16, var7[var32]);
         var7[var32] += 2 * var12;
         var8[var32]++;
      }

      var11 = 0;

      do {
         var0[var1 + var11] = Inlines.MULT16_16(var9[var11], var0[var1 + var11]);
         if (var9[var11] < 0) {
            var8[var11] = -var8[var11];
         }
      } while (++var11 < var2);

      CWRS.encode_pulses(var8, var2, var3, var6);
      return extract_collapse_mask(var8, var2, var5);
   }

   static int alg_unquant(int[] var0, int var1, int var2, int var3, int var4, int var5, EntropyCoder var6, int var7) {
      int[] var10 = new int[var2];
      Inlines.OpusAssert(var3 > 0, "alg_unquant() needs at least one pulse");
      Inlines.OpusAssert(var2 > 1, "alg_unquant() needs at least two dimensions");
      int var8 = CWRS.decode_pulses(var10, var2, var3, var6);
      normalise_residual(var10, var0, var1, var2, var8, var7);
      exp_rotation(var0, var1, var2, -1, var5, var3, var4);
      return extract_collapse_mask(var10, var2, var5);
   }

   static void renormalise_vector(int[] var0, int var1, int var2, int var3) {
      int var6 = 1 + Kernels.celt_inner_prod(var0, var1, var0, var1, var2);
      int var5 = Inlines.celt_ilog2(var6) >> 1;
      int var8 = Inlines.VSHR32(var6, 2 * (var5 - 7));
      int var7 = Inlines.MULT16_16_P15(Inlines.celt_rsqrt_norm(var8), var3);
      int var9 = var1;

      for (int var4 = 0; var4 < var2; var4++) {
         var0[var9] = Inlines.EXTRACT16(Inlines.PSHR32(Inlines.MULT16_16(var7, var0[var9]), var5 + 1));
         var9++;
      }
   }

   static int stereo_itheta(int[] var0, int var1, int[] var2, int var3, int var4, int var5) {
      int var11 = 1;
      int var10 = 1;
      if (var4 != 0) {
         for (int var6 = 0; var6 < var5; var6++) {
            int var12 = Inlines.ADD16(Inlines.SHR16(var0[var1 + var6], 1), Inlines.SHR16(var2[var3 + var6], 1));
            int var13 = Inlines.SUB16(Inlines.SHR16(var0[var1 + var6], 1), Inlines.SHR16(var2[var3 + var6], 1));
            var10 = Inlines.MAC16_16(var10, var12, var12);
            var11 = Inlines.MAC16_16(var11, var13, var13);
         }
      } else {
         var10 += Kernels.celt_inner_prod(var0, var1, var0, var1, var5);
         var11 += Kernels.celt_inner_prod(var2, var3, var2, var3, var5);
      }

      int var8 = Inlines.celt_sqrt(var10);
      int var9 = Inlines.celt_sqrt(var11);
      return Inlines.MULT16_16_Q15(20861, Inlines.celt_atan2p(var9, var8));
   }
}
