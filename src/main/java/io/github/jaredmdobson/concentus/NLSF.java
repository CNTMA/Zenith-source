package io.github.jaredmdobson.concentus;

class NLSF {
   private static final int MAX_STABILIZE_LOOPS = 20;
   private static final int QA = 16;
   private static final int BIN_DIV_STEPS_A2NLSF = 3;
   private static final int MAX_ITERATIONS_A2NLSF = 30;
   private static final byte[] ordering16 = new byte[]{0, 15, 8, 7, 4, 11, 12, 3, 2, 13, 10, 5, 6, 9, 14, 1};
   private static final byte[] ordering10 = new byte[]{0, 9, 6, 3, 4, 5, 8, 1, 2, 7};

   static void silk_NLSF_VQ(int[] var0, short[] var1, short[] var2, int var3, int var4) {
      int var8 = 0;
      Inlines.OpusAssert(var0 != null);
      Inlines.OpusAssert(var4 <= 16);
      Inlines.OpusAssert((var4 & 1) == 0);

      for (int var9 = 0; var9 < var3; var9++) {
         int var7 = 0;

         for (byte var10 = 0; var10 < var4; var10 += 2) {
            int var5 = Inlines.silk_SUB_LSHIFT32(var1[var10], var2[var8++], 7);
            int var6 = Inlines.silk_SMULBB(var5, var5);
            var5 = Inlines.silk_SUB_LSHIFT32(var1[var10 + 1], var2[var8++], 7);
            var6 = Inlines.silk_SMLABB(var6, var5, var5);
            var7 = Inlines.silk_ADD_RSHIFT32(var7, var6, 4);
            Inlines.OpusAssert(var7 >= 0);
            Inlines.OpusAssert(var6 >= 0);
         }

         var0[var9] = var7;
      }
   }

   static void silk_NLSF_VQ_weights_laroia(short[] var0, short[] var1, int var2) {
      Inlines.OpusAssert(var0 != null);
      Inlines.OpusAssert(var2 > 0);
      Inlines.OpusAssert((var2 & 1) == 0);
      int var4 = Inlines.silk_max_int(var1[0], 1);
      var4 = Inlines.silk_DIV32(131072, var4);
      int var5 = Inlines.silk_max_int(var1[1] - var1[0], 1);
      var5 = Inlines.silk_DIV32(131072, var5);
      var0[0] = (short)Inlines.silk_min_int(var4 + var5, 32767);
      Inlines.OpusAssert(var0[0] > 0);

      for (byte var3 = 1; var3 < var2 - 1; var3 += 2) {
         var4 = Inlines.silk_max_int(var1[var3 + 1] - var1[var3], 1);
         var4 = Inlines.silk_DIV32(131072, var4);
         var0[var3] = (short)Inlines.silk_min_int(var4 + var5, 32767);
         Inlines.OpusAssert(var0[var3] > 0);
         int var12 = Inlines.silk_max_int(var1[var3 + 2] - var1[var3 + 1], 1);
         var5 = Inlines.silk_DIV32(131072, var12);
         var0[var3 + 1] = (short)Inlines.silk_min_int(var4 + var5, 32767);
         Inlines.OpusAssert(var0[var3 + 1] > 0);
      }

      var4 = Inlines.silk_max_int('耀' - var1[var2 - 1], 1);
      var4 = Inlines.silk_DIV32(131072, var4);
      var0[var2 - 1] = (short)Inlines.silk_min_int(var4 + var5, 32767);
      Inlines.OpusAssert(var0[var2 - 1] > 0);
   }

   static void silk_NLSF_residual_dequant(short[] var0, byte[] var1, int var2, short[] var3, int var4, short var5) {
      short var8 = 0;

      for (int var6 = var5 - 1; var6 >= 0; var6--) {
         int var7 = Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var8, var3[var6]), 8);
         var8 = Inlines.silk_LSHIFT16(var1[var2 + var6], 10);
         if (var8 > 0) {
            var8 = Inlines.silk_SUB16(var8, (short)102);
         } else if (var8 < 0) {
            var8 = Inlines.silk_ADD16(var8, (short)102);
         }

         var8 = (short)Inlines.silk_SMLAWB(var7, var8, var4);
         var0[var6] = var8;
      }
   }

   static void silk_NLSF_unpack(short[] var0, short[] var1, NLSFCodebook var2, int var3) {
      short[] var6 = var2.ec_sel;
      int var7 = var3 * var2.order / 2;

      for (byte var4 = 0; var4 < var2.order; var4 += 2) {
         short var5 = var6[var7];
         var7++;
         var0[var4] = (short)Inlines.silk_SMULBB(Inlines.silk_RSHIFT(var5, 1) & 7, 9);
         var1[var4] = var2.pred_Q8[var4 + (var5 & 1) * (var2.order - 1)];
         var0[var4 + 1] = (short)Inlines.silk_SMULBB(Inlines.silk_RSHIFT(var5, 5) & 7, 9);
         var1[var4 + 1] = var2.pred_Q8[var4 + (Inlines.silk_RSHIFT(var5, 4) & 1) * (var2.order - 1) + 1];
      }
   }

   static void silk_NLSF_stabilize(short[] var0, short[] var1, int var2) {
      int var4 = 0;
      Inlines.OpusAssert(var1[var2] >= 1);

      int var6;
      for (var6 = 0; var6 < 20; var6++) {
         int var9 = var0[0] - var1[0];
         var4 = 0;

         for (int var3 = 1; var3 <= var2 - 1; var3++) {
            int var8 = var0[var3] - (var0[var3 - 1] + var1[var3]);
            if (var8 < var9) {
               var9 = var8;
               var4 = var3;
            }
         }

         int var16 = 32768 - (var0[var2 - 1] + var1[var2]);
         if (var16 < var9) {
            var9 = var16;
            var4 = var2;
         }

         if (var9 >= 0) {
            return;
         }

         if (var4 == 0) {
            var0[0] = var1[0];
         } else if (var4 == var2) {
            var0[var2 - 1] = (short)('耀' - var1[var2]);
         } else {
            int var10 = 0;

            for (int var5 = 0; var5 < var4; var5++) {
               var10 += var1[var5];
            }

            var10 += Inlines.silk_RSHIFT(var1[var4], 1);
            int var11 = 32768;

            for (int var15 = var2; var15 > var4; var15--) {
               var11 -= var1[var15];
            }

            var11 -= Inlines.silk_RSHIFT(var1[var4], 1);
            short var7 = (short)Inlines.silk_LIMIT_32(Inlines.silk_RSHIFT_ROUND(var0[var4 - 1] + var0[var4], 1), var10, var11);
            var0[var4 - 1] = (short)(var7 - Inlines.silk_RSHIFT(var1[var4], 1));
            var0[var4] = (short)(var0[var4 - 1] + var1[var4]);
         }
      }

      if (var6 == 20) {
         Sort.silk_insertion_sort_increasing_all_values_int16(var0, var2);
         var0[0] = (short)Inlines.silk_max_int(var0[0], var1[0]);

         for (int var12 = 1; var12 < var2; var12++) {
            var0[var12] = (short)Inlines.silk_max_int(var0[var12], var0[var12 - 1] + var1[var12]);
         }

         var0[var2 - 1] = (short)Inlines.silk_min_int(var0[var2 - 1], '耀' - var1[var2]);

         for (int var13 = var2 - 2; var13 >= 0; var13--) {
            var0[var13] = (short)Inlines.silk_min_int(var0[var13], var0[var13 + 1] - var1[var13 + 1]);
         }
      }
   }

   static void silk_NLSF_decode(short[] var0, byte[] var1, NLSFCodebook var2) {
      short[] var4 = new short[var2.order];
      short[] var5 = new short[var2.order];
      short[] var6 = new short[var2.order];
      short[] var7 = new short[var2.order];
      short[] var10 = var2.CB1_NLSF_Q8;
      int var11 = var1[0] * var2.order;

      for (int var3 = 0; var3 < var2.order; var3++) {
         var0[var3] = Inlines.silk_LSHIFT16(var10[var11 + var3], 7);
      }

      silk_NLSF_unpack(var5, var4, var2, var1[0]);
      silk_NLSF_residual_dequant(var6, var1, 1, var4, var2.quantStepSize_Q16, var2.order);
      silk_NLSF_VQ_weights_laroia(var7, var0, var2.order);

      for (int var12 = 0; var12 < var2.order; var12++) {
         int var8 = Inlines.silk_SQRT_APPROX(Inlines.silk_LSHIFT(var7[var12], 16));
         int var9 = Inlines.silk_ADD32(var0[var12], Inlines.silk_DIV32_16(Inlines.silk_LSHIFT(var6[var12], 14), (short)var8));
         var0[var12] = (short)Inlines.silk_LIMIT(var9, 0, 32767);
      }

      silk_NLSF_stabilize(var0, var2.deltaMin_Q15, var2.order);
   }

   static int silk_NLSF_del_dec_quant(
      byte[] var0, short[] var1, short[] var2, short[] var3, short[] var4, short[] var5, int var6, short var7, int var8, short var9
   ) {
      int[] var29 = new int[4];
      byte[][] var30 = new byte[4][];

      for (int var10 = 0; var10 < 4; var10++) {
         var30[var10] = new byte[16];
      }

      short[] var31 = new short[8];
      int[] var32 = new int[8];
      int[] var33 = new int[4];
      int[] var34 = new int[4];
      int[] var36 = new int[20];
      int[] var37 = new int[20];

      for (int var39 = -10; var39 <= 9; var39++) {
         int var20 = Inlines.silk_LSHIFT(var39, 10);
         short var21 = Inlines.silk_ADD16((short)var20, (short)1024);
         if (var39 > 0) {
            var20 = Inlines.silk_SUB16((short)var20, (short)102);
            var21 = Inlines.silk_SUB16((short)var21, (short)102);
         } else if (var39 == 0) {
            var21 = Inlines.silk_SUB16((short)var21, (short)102);
         } else if (var39 == -1) {
            var20 = Inlines.silk_ADD16((short)var20, (short)102);
         } else {
            var20 = Inlines.silk_ADD16((short)var20, (short)102);
            var21 = Inlines.silk_ADD16((short)var21, (short)102);
         }

         var36[var39 + 10] = Inlines.silk_SMULWB(var20, var6);
         var37[var39 + 10] = Inlines.silk_SMULWB(var21, var6);
      }

      Inlines.OpusAssert(true);
      int var12 = 1;
      var32[0] = 0;
      var31[0] = 0;
      int var40 = var9 - 1;

      while (true) {
         int var28 = Inlines.silk_LSHIFT(var3[var40], 8);
         short var16 = var1[var40];

         for (int var11 = 0; var11 < var12; var11++) {
            int var18 = Inlines.silk_SMULWB(var28, var31[var11]);
            short var17 = Inlines.silk_SUB16((short)var16, (short)var18);
            int var13 = Inlines.silk_SMULWB(var7, var17);
            var13 = Inlines.silk_LIMIT(var13, -10, 9);
            var30[var11][var40] = (byte)var13;
            int var35 = var4[var40] + var13;
            int var51 = var36[var13 + 10];
            int var54 = var37[var13 + 10];
            short var52 = Inlines.silk_ADD16((short)var51, (short)var18);
            short var55 = Inlines.silk_ADD16((short)var54, (short)var18);
            var31[var11] = (short)var52;
            var31[var11 + var12] = (short)var55;
            int var22;
            short var23;
            if (var13 + 1 >= 4) {
               if (var13 + 1 == 4) {
                  var22 = var5[var35 + 4];
                  var23 = 280;
               } else {
                  var22 = Inlines.silk_SMLABB(108, 43, var13);
                  var23 = Inlines.silk_ADD16((short)var22, (short)43);
               }
            } else if (var13 <= -4) {
               if (var13 == -4) {
                  var22 = 280;
                  var23 = var5[var35 + 1 + 4];
               } else {
                  var22 = Inlines.silk_SMLABB(108, -43, var13);
                  var23 = Inlines.silk_SUB16((short)var22, (short)43);
               }
            } else {
               var22 = var5[var35 + 4];
               var23 = var5[var35 + 1 + 4];
            }

            int var24 = var32[var11];
            short var19 = Inlines.silk_SUB16((short)var16, (short)var52);
            var32[var11] = Inlines.silk_SMLABB(Inlines.silk_MLA(var24, Inlines.silk_SMULBB(var19, var19), var2[var40]), var8, var22);
            var19 = Inlines.silk_SUB16((short)var16, (short)var55);
            var32[var11 + var12] = Inlines.silk_SMLABB(Inlines.silk_MLA(var24, Inlines.silk_SMULBB(var19, var19), var2[var40]), var8, var23);
         }

         if (var12 <= 2) {
            for (int var46 = 0; var46 < var12; var46++) {
               var30[var46 + var12][var40] = (byte)(var30[var46][var40] + 1);
            }

            var12 = Inlines.silk_LSHIFT(var12, 1);

            for (int var47 = var12; var47 < 4; var47++) {
               var30[var47][var40] = var30[var47 - var12][var40];
            }
         } else {
            if (var40 <= 0) {
               int var49 = 0;
               int var25 = Integer.MAX_VALUE;

               for (int var44 = 0; var44 < 8; var44++) {
                  if (var25 > var32[var44]) {
                     var25 = var32[var44];
                     var49 = var44;
                  }
               }

               for (int var45 = 0; var45 < var9; var45++) {
                  var0[var45] = var30[var49 & 3][var45];
                  Inlines.OpusAssert(var0[var45] >= -10);
                  Inlines.OpusAssert(var0[var45] <= 10);
               }

               var0[0] = (byte)(var0[0] + Inlines.silk_RSHIFT(var49, 2));
               Inlines.OpusAssert(var0[0] <= 10);
               Inlines.OpusAssert(var25 >= 0);
               return var25;
            }

            for (int var41 = 0; var41 < 4; var41++) {
               if (var32[var41] > var32[var41 + 4]) {
                  var34[var41] = var32[var41];
                  var33[var41] = var32[var41 + 4];
                  var32[var41] = var33[var41];
                  var32[var41 + 4] = var34[var41];
                  short var53 = var31[var41];
                  var31[var41] = var31[var41 + 4];
                  var31[var41 + 4] = (short)var53;
                  var29[var41] = var41 + 4;
               } else {
                  var33[var41] = var32[var41];
                  var34[var41] = var32[var41 + 4];
                  var29[var41] = var41;
               }
            }

            label145:
            while (true) {
               int var26 = Integer.MAX_VALUE;
               int var27 = 0;
               int var14 = 0;
               int var15 = 0;

               for (int var42 = 0; var42 < 4; var42++) {
                  if (var26 > var34[var42]) {
                     var26 = var34[var42];
                     var14 = var42;
                  }

                  if (var27 < var33[var42]) {
                     var27 = var33[var42];
                     var15 = var42;
                  }
               }

               if (var26 >= var27) {
                  int var43 = 0;

                  while (true) {
                     if (var43 >= 4) {
                        break label145;
                     }

                     byte var38 = (byte)Inlines.silk_RSHIFT(var29[var43], 2);
                     var30[var43][var40] = (byte)(var30[var43][var40] + var38);
                     var43++;
                  }
               }

               var29[var15] = var29[var14] ^ 4;
               var32[var15] = var32[var14 + 4];
               var31[var15] = var31[var14 + 4];
               var33[var15] = 0;
               var34[var14] = Integer.MAX_VALUE;
               System.arraycopy(var30[var14], 0, var30[var15], 0, var9);
            }
         }

         var40--;
      }
   }

   static int silk_NLSF_encode(byte[] var0, short[] var1, NLSFCodebook var2, short[] var3, int var4, int var5, int var6) {
      short[] var17 = new short[var2.order];
      short[] var18 = new short[var2.order];
      short[] var19 = new short[var2.order];
      short[] var20 = new short[var2.order];
      short[] var21 = new short[var2.order];
      short[] var22 = new short[var2.order];
      short[] var23 = new short[var2.order];
      short[] var24 = var2.CB1_NLSF_Q8;
      Inlines.OpusAssert(var5 <= 32);
      Inlines.OpusAssert(var6 >= 0 && var6 <= 2);
      Inlines.OpusAssert(var4 <= 32767 && var4 >= 0);
      silk_NLSF_stabilize(var1, var2.deltaMin_Q15, var2.order);
      int[] var13 = new int[var2.nVectors];
      silk_NLSF_VQ(var13, var1, var2.CB1_NLSF_Q8, var2.nVectors, var2.order);
      int[] var15 = new int[var5];
      Sort.silk_insertion_sort_increasing(var13, var15, var2.nVectors, var5);
      int[] var14 = new int[var5];
      byte[][] var16 = Arrays.InitTwoDimensionalArrayByte(var5, 16);

      for (int var8 = 0; var8 < var5; var8++) {
         int var9 = var15[var8];
         int var26 = var9 * var2.order;

         for (int var7 = 0; var7 < var2.order; var7++) {
            var19[var7] = Inlines.silk_LSHIFT16(var24[var26 + var7], 7);
            var17[var7] = (short)(var1[var7] - var19[var7]);
         }

         silk_NLSF_VQ_weights_laroia(var20, var19, var2.order);

         for (int var28 = 0; var28 < var2.order; var28++) {
            int var12 = Inlines.silk_SQRT_APPROX(Inlines.silk_LSHIFT(var20[var28], 16));
            var18[var28] = (short)Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var17[var28], var12), 14);
         }

         for (int var29 = 0; var29 < var2.order; var29++) {
            var21[var29] = (short)Inlines.silk_DIV32_16(Inlines.silk_LSHIFT(var3[var29], 5), var20[var29]);
         }

         silk_NLSF_unpack(var23, var22, var2, var9);
         var14[var8] = silk_NLSF_del_dec_quant(
            var16[var8], var18, var21, var22, var23, var2.ec_Rates_Q5, var2.quantStepSize_Q16, var2.invQuantStepSize_Q6, var4, var2.order
         );
         int var25 = (var6 >> 1) * var2.nVectors;
         int var10;
         if (var9 == 0) {
            var10 = 256 - var2.CB1_iCDF[var25 + var9];
         } else {
            var10 = var2.CB1_iCDF[var25 + var9 - 1] - var2.CB1_iCDF[var25 + var9];
         }

         int var11 = 1024 - Inlines.silk_lin2log(var10);
         var14[var8] = Inlines.silk_SMLABB(var14[var8], var11, Inlines.silk_RSHIFT(var4, 2));
      }

      int[] var27 = new int[1];
      Sort.silk_insertion_sort_increasing(var14, var27, var5, 1);
      var0[0] = (byte)var15[var27[0]];
      System.arraycopy(var16[var27[0]], 0, var0, 1, var2.order);
      silk_NLSF_decode(var1, var0, var2);
      return var14[0];
   }

   static void silk_NLSF2A_find_poly(int[] var0, int[] var1, int var2, int var3) {
      var0[0] = Inlines.silk_LSHIFT(1, 16);
      var0[1] = 0 - var1[var2];

      for (int var4 = 1; var4 < var3; var4++) {
         int var6 = var1[var2 + 2 * var4];
         var0[var4 + 1] = Inlines.silk_LSHIFT(var0[var4 - 1], 1) - (int)Inlines.silk_RSHIFT_ROUND64(Inlines.silk_SMULL(var6, var0[var4]), 16);

         for (int var5 = var4; var5 > 1; var5--) {
            var0[var5] += var0[var5 - 2] - (int)Inlines.silk_RSHIFT_ROUND64(Inlines.silk_SMULL(var6, var0[var5 - 1]), 16);
         }

         var0[1] -= var6;
      }
   }

   static void silk_NLSF2A(short[] var0, short[] var1, int var2) {
      int[] var7 = new int[var2];
      int[] var8 = new int[var2 / 2 + 1];
      int[] var9 = new int[var2 / 2 + 1];
      int[] var10 = new int[var2];
      int var19 = 0;
      Inlines.OpusAssert(true);
      Inlines.OpusAssert(var2 == 10 || var2 == 16);
      byte[] var3 = var2 == 16 ? ordering16 : ordering10;

      for (int var4 = 0; var4 < var2; var4++) {
         Inlines.OpusAssert(var1[var4] >= 0);
         int var13 = Inlines.silk_RSHIFT(var1[var4], 8);
         int var14 = var1[var4] - Inlines.silk_LSHIFT(var13, 8);
         Inlines.OpusAssert(var13 >= 0);
         Inlines.OpusAssert(var13 < 128);
         short var15 = SilkTables.silk_LSFCosTab_Q12[var13];
         int var16 = SilkTables.silk_LSFCosTab_Q12[var13 + 1] - var15;
         var7[var3[var4]] = Inlines.silk_RSHIFT_ROUND(Inlines.silk_LSHIFT(var15, 8) + Inlines.silk_MUL(var16, var14), 4);
      }

      int var6 = Inlines.silk_RSHIFT(var2, 1);
      silk_NLSF2A_find_poly(var8, var7, 0, var6);
      silk_NLSF2A_find_poly(var9, var7, 1, var6);

      for (int var21 = 0; var21 < var6; var21++) {
         int var11 = var8[var21 + 1] + var8[var21];
         int var12 = var9[var21 + 1] - var9[var21];
         var10[var21] = -var12 - var11;
         var10[var2 - var21 - 1] = var12 - var11;
      }

      int var5;
      for (var5 = 0; var5 < 10; var5++) {
         int var17 = 0;

         for (int var22 = 0; var22 < var2; var22++) {
            int var18 = Inlines.silk_abs(var10[var22]);
            if (var18 > var17) {
               var17 = var18;
               var19 = var22;
            }
         }

         var17 = Inlines.silk_RSHIFT_ROUND(var17, 5);
         if (var17 <= 32767) {
            break;
         }

         var17 = Inlines.silk_min(var17, 163838);
         int var20 = 65470 - Inlines.silk_DIV32(Inlines.silk_LSHIFT(var17 - 32767, 14), Inlines.silk_RSHIFT32(Inlines.silk_MUL(var17, var19 + 1), 2));
         Filters.silk_bwexpander_32(var10, var2, var20);
      }

      if (var5 == 10) {
         for (int var23 = 0; var23 < var2; var23++) {
            var0[var23] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var10[var23], 5));
            var10[var23] = Inlines.silk_LSHIFT(var0[var23], 5);
         }
      } else {
         for (int var24 = 0; var24 < var2; var24++) {
            var0[var24] = (short)Inlines.silk_RSHIFT_ROUND(var10[var24], 5);
         }
      }

      for (int var26 = 0; var26 < 16 && Filters.silk_LPC_inverse_pred_gain(var0, var2) < 107374; var26++) {
         Filters.silk_bwexpander_32(var10, var2, 65536 - Inlines.silk_LSHIFT(2, var26));

         for (int var25 = 0; var25 < var2; var25++) {
            var0[var25] = (short)Inlines.silk_RSHIFT_ROUND(var10[var25], 5);
         }
      }
   }

   static void silk_A2NLSF_trans_poly(int[] var0, int var1) {
      for (int var2 = 2; var2 <= var1; var2++) {
         for (int var3 = var1; var3 > var2; var3--) {
            var0[var3 - 2] = var0[var3 - 2] - var0[var3];
         }

         var0[var2 - 2] = var0[var2 - 2] - Inlines.silk_LSHIFT(var0[var2], 1);
      }
   }

   static int silk_A2NLSF_eval_poly(int[] var0, int var1, int var2) {
      int var5 = var0[var2];
      int var4 = Inlines.silk_LSHIFT(var1, 4);
      if (8 == var2) {
         var5 = Inlines.silk_SMLAWW(var0[7], var5, var4);
         var5 = Inlines.silk_SMLAWW(var0[6], var5, var4);
         var5 = Inlines.silk_SMLAWW(var0[5], var5, var4);
         var5 = Inlines.silk_SMLAWW(var0[4], var5, var4);
         var5 = Inlines.silk_SMLAWW(var0[3], var5, var4);
         var5 = Inlines.silk_SMLAWW(var0[2], var5, var4);
         var5 = Inlines.silk_SMLAWW(var0[1], var5, var4);
         var5 = Inlines.silk_SMLAWW(var0[0], var5, var4);
      } else {
         for (int var3 = var2 - 1; var3 >= 0; var3--) {
            var5 = Inlines.silk_SMLAWW(var0[var3], var5, var4);
         }
      }

      return var5;
   }

   static void silk_A2NLSF_init(int[] var0, int[] var1, int[] var2, int var3) {
      var1[var3] = Inlines.silk_LSHIFT(1, 16);
      var2[var3] = Inlines.silk_LSHIFT(1, 16);

      for (int var4 = 0; var4 < var3; var4++) {
         var1[var4] = -var0[var3 - var4 - 1] - var0[var3 + var4];
         var2[var4] = -var0[var3 - var4 - 1] + var0[var3 + var4];
      }

      for (int var5 = var3; var5 > 0; var5--) {
         var1[var5 - 1] = var1[var5 - 1] - var1[var5];
         var2[var5 - 1] = var2[var5 - 1] + var2[var5];
      }

      silk_A2NLSF_trans_poly(var1, var3);
      silk_A2NLSF_trans_poly(var2, var3);
   }

   static void silk_A2NLSF(short[] var0, int[] var1, int var2) {
      int[] var18 = new int[9];
      int[] var19 = new int[9];
      int[][] var20 = new int[][]{var18, var19};
      int var6 = Inlines.silk_RSHIFT(var2, 1);
      silk_A2NLSF_init(var1, var18, var19, var6);
      int[] var21 = var18;
      int var9 = SilkTables.silk_LSFCosTab_Q12[0];
      int var12 = silk_A2NLSF_eval_poly(var21, var9, var6);
      int var7;
      if (var12 < 0) {
         var0[0] = 0;
         var21 = var19;
         var12 = silk_A2NLSF_eval_poly(var21, var9, var6);
         var7 = 1;
      } else {
         var7 = 0;
      }

      int var4 = 1;
      int var3 = 0;
      byte var15 = 0;

      while (true) {
         int var10 = SilkTables.silk_LSFCosTab_Q12[var4];
         int var13 = silk_A2NLSF_eval_poly(var21, var10, var6);
         if (var12 <= 0 && var13 >= var15 || var12 >= 0 && var13 <= -var15) {
            if (var13 == 0) {
               var15 = 1;
            } else {
               var15 = 0;
            }

            int var8 = -256;

            for (int var5 = 0; var5 < 3; var5++) {
               int var11 = Inlines.silk_RSHIFT_ROUND(var9 + var10, 1);
               int var14 = silk_A2NLSF_eval_poly(var21, var11, var6);
               if ((var12 > 0 || var14 < 0) && (var12 < 0 || var14 > 0)) {
                  var9 = var11;
                  var12 = var14;
                  var8 = Inlines.silk_ADD_RSHIFT(var8, 128, var5);
               } else {
                  var10 = var11;
                  var13 = var14;
               }
            }

            if (Inlines.silk_abs(var12) < 65536) {
               int var17 = var12 - var13;
               int var16 = Inlines.silk_LSHIFT(var12, 5) + Inlines.silk_RSHIFT(var17, 1);
               if (var17 != 0) {
                  var8 += Inlines.silk_DIV32(var16, var17);
               }
            } else {
               var8 += Inlines.silk_DIV32(var12, Inlines.silk_RSHIFT(var12 - var13, 5));
            }

            var0[var7] = (short)Inlines.silk_min_32(Inlines.silk_LSHIFT(var4, 8) + var8, 32767);
            Inlines.OpusAssert(var0[var7] >= 0);
            if (++var7 >= var2) {
               return;
            }

            var21 = var20[var7 & 1];
            var9 = SilkTables.silk_LSFCosTab_Q12[var4 - 1];
            var12 = Inlines.silk_LSHIFT(1 - (var7 & 2), 12);
         } else {
            var4++;
            var9 = var10;
            var12 = var13;
            var15 = 0;
            if (var4 > 128) {
               if (++var3 > 30) {
                  var0[0] = (short)Inlines.silk_DIV32_16(32768, (short)(var2 + 1));

                  for (int var22 = 1; var22 < var2; var22++) {
                     var0[var22] = (short)Inlines.silk_SMULBB(var22 + 1, var0[0]);
                  }

                  return;
               }

               Filters.silk_bwexpander_32(var1, var2, 65536 - Inlines.silk_SMULBB(10 + var3, var3));
               silk_A2NLSF_init(var1, var18, var19, var6);
               var21 = var18;
               var9 = SilkTables.silk_LSFCosTab_Q12[0];
               var12 = silk_A2NLSF_eval_poly(var21, var9, var6);
               if (var12 < 0) {
                  var0[0] = 0;
                  var21 = var19;
                  var12 = silk_A2NLSF_eval_poly(var21, var9, var6);
                  var7 = 1;
               } else {
                  var7 = 0;
               }

               var4 = 1;
            }
         }
      }
   }

   static void silk_process_NLSFs(SilkChannelEncoder var0, short[][] var1, short[] var2, short[] var3) {
      short[] var8 = new short[16];
      short[] var9 = new short[16];
      short[] var10 = new short[16];
      Inlines.OpusAssert(var0.speech_activity_Q8 >= 0);
      Inlines.OpusAssert(var0.speech_activity_Q8 <= 256);
      Inlines.OpusAssert(var0.useInterpolatedNLSFs == 1 || var0.indices.NLSFInterpCoef_Q2 == 4);
      int var6 = Inlines.silk_SMLAWB(3146, -268434, var0.speech_activity_Q8);
      if (var0.nb_subfr == 2) {
         var6 = Inlines.silk_ADD_RSHIFT(var6, var6, 1);
      }

      Inlines.OpusAssert(var6 > 0);
      Inlines.OpusAssert(var6 <= 5243);
      silk_NLSF_VQ_weights_laroia(var9, var2, var0.predictLPCOrder);
      boolean var5 = var0.useInterpolatedNLSFs == 1 && var0.indices.NLSFInterpCoef_Q2 < 4;
      if (var5) {
         Inlines.silk_interpolate(var8, var3, var2, var0.indices.NLSFInterpCoef_Q2, var0.predictLPCOrder);
         silk_NLSF_VQ_weights_laroia(var10, var8, var0.predictLPCOrder);
         int var7 = Inlines.silk_LSHIFT(Inlines.silk_SMULBB(var0.indices.NLSFInterpCoef_Q2, var0.indices.NLSFInterpCoef_Q2), 11);

         for (int var4 = 0; var4 < var0.predictLPCOrder; var4++) {
            var9[var4] = (short)Inlines.silk_SMLAWB(Inlines.silk_RSHIFT(var9[var4], 1), var10[var4], var7);
            Inlines.OpusAssert(var9[var4] >= 1);
         }
      }

      silk_NLSF_encode(var0.indices.NLSFIndices, var2, var0.psNLSF_CB, var9, var6, var0.NLSF_MSVQ_Survivors, var0.indices.signalType);
      silk_NLSF2A(var1[1], var2, var0.predictLPCOrder);
      if (var5) {
         Inlines.silk_interpolate(var8, var3, var2, var0.indices.NLSFInterpCoef_Q2, var0.predictLPCOrder);
         silk_NLSF2A(var1[0], var8, var0.predictLPCOrder);
      } else {
         System.arraycopy(var1[1], 0, var1[0], 0, var0.predictLPCOrder);
      }
   }
}
