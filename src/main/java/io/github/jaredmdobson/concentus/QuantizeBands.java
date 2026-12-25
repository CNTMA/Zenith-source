package io.github.jaredmdobson.concentus;

class QuantizeBands {
   private static final int[] pred_coef = new int[]{29440, 26112, 21248, 16384};
   private static final int[] beta_coef = new int[]{30147, 22282, 12124, 6554};
   private static final int beta_intra = 4915;
   private static short[] small_energy_icdf = new short[]{2, 1, 0};

   static int loss_distortion(int[][] var0, int[][] var1, int var2, int var3, int var4, int var5) {
      int var8 = 0;
      int var6 = 0;

      do {
         for (int var7 = var2; var7 < var3; var7++) {
            int var9 = Inlines.SUB16(Inlines.SHR16(var0[var6][var7], 3), Inlines.SHR16(var1[var6][var7], 3));
            var8 = Inlines.MAC16_16(var8, var9, var9);
         }
      } while (++var6 < var5);

      return Inlines.MIN32(200, Inlines.SHR32(var8, 14));
   }

   static int quant_coarse_energy_impl(
      CeltMode var0,
      int var1,
      int var2,
      int[][] var3,
      int[][] var4,
      int var5,
      int var6,
      short[] var7,
      int[][] var8,
      EntropyCoder var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14
   ) {
      int var17 = 0;
      int[] var18 = new int[]{0, 0};
      if (var6 + 3 <= var5) {
         var9.enc_bit_logp(var12, 3);
      }

      int var19;
      int var20;
      if (var12 != 0) {
         var19 = 0;
         var20 = 4915;
      } else {
         var20 = beta_coef[var11];
         var19 = pred_coef[var11];
      }

      for (int var15 = var1; var15 < var2; var15++) {
         int var16 = 0;

         do {
            int var25 = var3[var16][var15];
            int var28 = Inlines.MAX16(-9216, var4[var16][var15]);
            int var26 = Inlines.SHL32(Inlines.EXTEND32(var25), 7) - Inlines.PSHR32(Inlines.MULT16_16(var19, var28), 8) - var18[var16];
            int var22 = var26 + 65536 >> 17;
            short var29 = Inlines.EXTRACT16(Inlines.MAX32(-28672, Inlines.SUB32(var4[var16][var15], var13)));
            if (var22 < 0 && var25 < var29) {
               var22 += Inlines.SHR16(Inlines.SUB16(var29, var25), 10);
               if (var22 > 0) {
                  var22 = 0;
               }
            }

            int var23 = var22;
            var6 = var9.tell();
            int var21 = var5 - var6 - 3 * var10 * (var2 - var15);
            if (var15 != var1 && var21 < 30) {
               if (var21 < 24) {
                  var22 = Inlines.IMIN(1, var22);
               }

               if (var21 < 16) {
                  var22 = Inlines.IMAX(-1, var22);
               }
            }

            if (var14 != 0 && var15 >= 2) {
               var22 = Inlines.IMIN(var22, 0);
            }

            if (var5 - var6 >= 15) {
               int var30 = 2 * Inlines.IMIN(var15, 20);
               BoxedValueInt var31 = new BoxedValueInt(var22);
               Laplace.ec_laplace_encode(var9, var31, var7[var30] << 7, var7[var30 + 1] << 6);
               var22 = var31.Val;
            } else if (var5 - var6 >= 2) {
               var22 = Inlines.IMAX(-1, Inlines.IMIN(var22, 1));
               var9.enc_icdf(2 * var22 ^ 0 - (var22 < 0 ? 1 : 0), small_energy_icdf, 2);
            } else if (var5 - var6 >= 1) {
               var22 = Inlines.IMIN(0, var22);
               var9.enc_bit_logp(-var22, 1);
            } else {
               var22 = -1;
            }

            var8[var16][var15] = Inlines.PSHR32(var26, 7) - Inlines.SHL16(var22, 10);
            var17 += Inlines.abs(var23 - var22);
            int var24 = Inlines.SHL32(var22, 10);
            int var27 = Inlines.PSHR32(Inlines.MULT16_16(var19, var28), 8) + var18[var16] + Inlines.SHL32(var24, 7);
            var27 = Inlines.MAX32(-3670016, var27);
            var4[var16][var15] = Inlines.PSHR32(var27, 7);
            var18[var16] = var18[var16] + Inlines.SHL32(var24, 7) - Inlines.MULT16_16(var20, Inlines.PSHR32(var24, 8));
         } while (++var16 < var10);
      }

      return var14 != 0 ? 0 : var17;
   }

   static void quant_coarse_energy(
      CeltMode var0,
      int var1,
      int var2,
      int var3,
      int[][] var4,
      int[][] var5,
      int var6,
      int[][] var7,
      EntropyCoder var8,
      int var9,
      int var10,
      int var11,
      int var12,
      BoxedValueInt var13,
      int var14,
      int var15,
      int var16
   ) {
      EntropyCoder var21 = new EntropyCoder();
      int var23 = 0;
      int var17 = var12 == 0 && (var14 != 0 || var13.Val <= 2 * var9 * (var2 - var1) || var11 <= (var2 - var1) * var9) ? 0 : 1;
      int var24 = var6 * var13.Val * var15 / (var9 * 512);
      int var25 = loss_distortion(var4, var5, var1, var3, var0.nbEBands, var9);
      int var22 = var8.tell();
      if (var22 + 3 > var6) {
         var17 = 0;
         var14 = 0;
      }

      int var18 = 16384;
      if (var2 - var1 > 10) {
         var18 = Inlines.MIN32(var18, Inlines.SHL32(var11, 7));
      }

      if (var16 != 0) {
         var18 = 3072;
      }

      var21.Assign(var8);
      int[][] var19 = Arrays.InitTwoDimensionalArrayInt(var9, var0.nbEBands);
      int[][] var20 = Arrays.InitTwoDimensionalArrayInt(var9, var0.nbEBands);
      System.arraycopy(var5[0], 0, var19[0], 0, var0.nbEBands);
      if (var9 == 2) {
         System.arraycopy(var5[1], 0, var19[1], 0, var0.nbEBands);
      }

      if (var14 != 0 || var17 != 0) {
         var23 = quant_coarse_energy_impl(
            var0, var1, var2, var4, var19, var6, var22, CeltTables.e_prob_model[var10][1], var20, var8, var9, var10, 1, var18, var16
         );
      }

      if (var17 == 0) {
         EntropyCoder var27 = new EntropyCoder();
         byte[] var33 = null;
         int var28 = var8.tell_frac();
         var27.Assign(var8);
         int var29 = var21.range_bytes();
         int var30 = var27.range_bytes();
         int var26 = var29;
         int var31 = var30 - var29;
         if (var31 != 0) {
            var33 = new byte[var31];
            System.arraycopy(var27.get_buffer(), var26, var33, 0, var31);
         }

         var8.Assign(var21);
         int var32 = quant_coarse_energy_impl(
            var0, var1, var2, var4, var5, var6, var22, CeltTables.e_prob_model[var10][var17], var7, var8, var9, var10, 0, var18, var16
         );
         if (var14 != 0 && (var23 < var32 || var23 == var32 && var8.tell_frac() + var24 > var28)) {
            var8.Assign(var27);
            if (var33 != null) {
               var27.write_buffer(var33, 0, var26, var30 - var29);
            }

            System.arraycopy(var19[0], 0, var5[0], 0, var0.nbEBands);
            System.arraycopy(var20[0], 0, var7[0], 0, var0.nbEBands);
            if (var9 == 2) {
               System.arraycopy(var19[1], 0, var5[1], 0, var0.nbEBands);
               System.arraycopy(var20[1], 0, var7[1], 0, var0.nbEBands);
            }

            var17 = 1;
         }
      } else {
         System.arraycopy(var19[0], 0, var5[0], 0, var0.nbEBands);
         System.arraycopy(var20[0], 0, var7[0], 0, var0.nbEBands);
         if (var9 == 2) {
            System.arraycopy(var19[1], 0, var5[1], 0, var0.nbEBands);
            System.arraycopy(var20[1], 0, var7[1], 0, var0.nbEBands);
         }
      }

      if (var17 != 0) {
         var13.Val = var25;
      } else {
         var13.Val = Inlines.ADD32(Inlines.MULT16_32_Q15(Inlines.MULT16_16_Q15(pred_coef[var10], pred_coef[var10]), var13.Val), var25);
      }
   }

   static void quant_fine_energy(CeltMode var0, int var1, int var2, int[][] var3, int[][] var4, int[] var5, EntropyCoder var6, int var7) {
      for (int var8 = var1; var8 < var2; var8++) {
         int var10 = 1 << var5[var8];
         if (var5[var8] > 0) {
            int var9 = 0;

            while (true) {
               int var11 = var4[var9][var8] + 512 >> 10 - var5[var8];
               if (var11 > var10 - 1) {
                  var11 = var10 - 1;
               }

               if (var11 < 0) {
                  var11 = 0;
               }

               var6.enc_bits(var11, var5[var8]);
               int var12 = Inlines.SUB16(Inlines.SHR32(Inlines.SHL32(var11, 10) + 512, var5[var8]), 512);
               var3[var9][var8] = var3[var9][var8] + var12;
               var4[var9][var8] = var4[var9][var8] - var12;
               if (++var9 >= var7) {
                  break;
               }
            }
         }
      }
   }

   static void quant_energy_finalise(
      CeltMode var0, int var1, int var2, int[][] var3, int[][] var4, int[] var5, int[] var6, int var7, EntropyCoder var8, int var9
   ) {
      for (int var11 = 0; var11 < 2; var11++) {
         for (int var10 = var1; var10 < var2 && var7 >= var9; var10++) {
            if (var5[var10] < 8 && var6[var10] == var11) {
               int var12 = 0;

               while (true) {
                  int var13 = var4[var12][var10] < 0 ? 0 : 1;
                  var8.enc_bits(var13, 1);
                  int var14 = Inlines.SHR16(Inlines.SHL16(var13, 10) - 512, var5[var10] + 1);
                  var3[var12][var10] = var3[var12][var10] + var14;
                  var7--;
                  if (++var12 >= var9) {
                     break;
                  }
               }
            }
         }
      }
   }

   static void unquant_coarse_energy(CeltMode var0, int var1, int var2, int[] var3, int var4, EntropyCoder var5, int var6, int var7) {
      short[] var8 = CeltTables.e_prob_model[var7][var4];
      int[] var11 = new int[]{0, 0};
      int var12;
      int var13;
      if (var4 != 0) {
         var12 = 0;
         var13 = 4915;
      } else {
         var13 = beta_coef[var7];
         var12 = pred_coef[var7];
      }

      int var14 = var5.storage * 8;

      for (int var9 = var1; var9 < var2; var9++) {
         int var10 = 0;

         do {
            Inlines.OpusAssert(var10 < 2);
            int var15 = var5.tell();
            int var16;
            if (var14 - var15 >= 15) {
               int var19 = 2 * Inlines.IMIN(var9, 20);
               var16 = Laplace.ec_laplace_decode(var5, var8[var19] << 7, var8[var19 + 1] << 6);
            } else if (var14 - var15 >= 2) {
               var16 = var5.dec_icdf(small_energy_icdf, 2);
               var16 = var16 >> 1 ^ -(var16 & 1);
            } else if (var14 - var15 >= 1) {
               var16 = 0 - var5.dec_bit_logp(1L);
            } else {
               var16 = -1;
            }

            int var17 = Inlines.SHL32(var16, 10);
            var3[var9 + var10 * var0.nbEBands] = Inlines.MAX16(-9216, var3[var9 + var10 * var0.nbEBands]);
            int var18 = Inlines.PSHR32(Inlines.MULT16_16(var12, var3[var9 + var10 * var0.nbEBands]), 8) + var11[var10] + Inlines.SHL32(var17, 7);
            var18 = Inlines.MAX32(-3670016, var18);
            var3[var9 + var10 * var0.nbEBands] = Inlines.PSHR32(var18, 7);
            var11[var10] = var11[var10] + Inlines.SHL32(var17, 7) - Inlines.MULT16_16(var13, Inlines.PSHR32(var17, 8));
         } while (++var10 < var6);
      }
   }

   static void unquant_fine_energy(CeltMode var0, int var1, int var2, int[] var3, int[] var4, EntropyCoder var5, int var6) {
      for (int var7 = var1; var7 < var2; var7++) {
         if (var4[var7] > 0) {
            int var8 = 0;

            while (true) {
               int var9 = var5.dec_bits(var4[var7]);
               int var10 = Inlines.SUB16(Inlines.SHR32(Inlines.SHL32(var9, 10) + 512, var4[var7]), 512);
               var3[var7 + var8 * var0.nbEBands] = var3[var7 + var8 * var0.nbEBands] + var10;
               if (++var8 >= var6) {
                  break;
               }
            }
         }
      }
   }

   static void unquant_energy_finalise(CeltMode var0, int var1, int var2, int[] var3, int[] var4, int[] var5, int var6, EntropyCoder var7, int var8) {
      for (int var10 = 0; var10 < 2; var10++) {
         for (int var9 = var1; var9 < var2 && var6 >= var8; var9++) {
            if (var4[var9] < 8 && var5[var9] == var10) {
               int var11 = 0;

               while (true) {
                  int var12 = var7.dec_bits(1);
                  int var13 = Inlines.SHR16(Inlines.SHL16(var12, 10) - 512, var4[var9] + 1);
                  var3[var9 + var11 * var0.nbEBands] = var3[var9 + var11 * var0.nbEBands] + var13;
                  var6--;
                  if (++var11 >= var8) {
                     break;
                  }
               }
            }
         }
      }
   }

   static void amp2Log2(CeltMode var0, int var1, int var2, int[][] var3, int[][] var4, int var5) {
      int var6 = 0;

      do {
         for (int var7 = 0; var7 < var1; var7++) {
            var4[var6][var7] = Inlines.celt_log2(Inlines.SHL32(var3[var6][var7], 2)) - Inlines.SHL16(CeltTables.eMeans[var7], 6);
         }

         for (int var8 = var1; var8 < var2; var8++) {
            var4[var6][var8] = -14336;
         }
      } while (++var6 < var5);
   }

   static void amp2Log2(CeltMode var0, int var1, int var2, int[] var3, int[] var4, int var5, int var6) {
      int var7 = 0;

      do {
         for (int var8 = 0; var8 < var1; var8++) {
            var4[var5 + var7 * var0.nbEBands + var8] = Inlines.celt_log2(Inlines.SHL32(var3[var8 + var7 * var0.nbEBands], 2))
               - Inlines.SHL16(CeltTables.eMeans[var8], 6);
         }

         for (int var9 = var1; var9 < var2; var9++) {
            var4[var5 + var7 * var0.nbEBands + var9] = -14336;
         }
      } while (++var7 < var6);
   }
}
