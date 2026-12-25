package io.github.jaredmdobson.concentus;

class Bands {
   private static final byte[] bit_interleave_table = new byte[]{0, 1, 1, 1, 2, 3, 3, 3, 2, 3, 3, 3, 2, 3, 3, 3};
   private static final short[] bit_deinterleave_table = new short[]{0, 3, 12, 15, 48, 51, 60, 63, 192, 195, 204, 207, 240, 243, 252, 255};

   static int hysteresis_decision(int var0, int[] var1, int[] var2, int var3, int var4) {
      int var5 = 0;

      while (var5 < var3 && var0 >= var1[var5]) {
         var5++;
      }

      if (var5 > var4 && var0 < var1[var4] + var2[var4]) {
         var5 = var4;
      }

      if (var5 < var4 && var0 > var1[var4 - 1] - var2[var4 - 1]) {
         var5 = var4;
      }

      return var5;
   }

   static int celt_lcg_rand(int var0) {
      return 1664525 * var0 + 1013904223;
   }

   static int bitexact_cos(int var0) {
      int var1 = 4096 + var0 * var0 >> 13;
      Inlines.OpusAssert(var1 <= 32767);
      int var2 = var1;
      var2 = 32767 - var2 + Inlines.FRAC_MUL16(var2, -7651 + Inlines.FRAC_MUL16(var2, 8277 + Inlines.FRAC_MUL16(-626, var2)));
      Inlines.OpusAssert(var2 <= 32766);
      return 1 + var2;
   }

   static int bitexact_log2tan(int var0, int var1) {
      int var2 = Inlines.EC_ILOG(var1);
      int var3 = Inlines.EC_ILOG(var0);
      var1 <<= 15 - var2;
      var0 <<= 15 - var3;
      return (var3 - var2) * 2048
         + Inlines.FRAC_MUL16(var0, Inlines.FRAC_MUL16(var0, -2597) + 7932)
         - Inlines.FRAC_MUL16(var1, Inlines.FRAC_MUL16(var1, -2597) + 7932);
   }

   static void compute_band_energies(CeltMode var0, int[][] var1, int[][] var2, int var3, int var4, int var5) {
      short[] var9 = var0.eBands;
      int var8 = var0.shortMdctSize << var5;
      int var7 = 0;

      do {
         for (int var6 = 0; var6 < var3; var6++) {
            int var11 = 0;
            int var12 = 0;
            var11 = Inlines.celt_maxabs32(var1[var7], var9[var6] << var5, var9[var6 + 1] - var9[var6] << var5);
            if (var11 <= 0) {
               var2[var7][var6] = 1;
            } else {
               int var13 = Inlines.celt_ilog2(var11) - 14 + ((var0.logN[var6] >> 3) + var5 + 1 >> 1);
               int var10 = var9[var6] << var5;
               if (var13 > 0) {
                  do {
                     var12 = Inlines.MAC16_16(
                        var12, Inlines.EXTRACT16(Inlines.SHR32(var1[var7][var10], var13)), Inlines.EXTRACT16(Inlines.SHR32(var1[var7][var10], var13))
                     );
                  } while (++var10 < var9[var6 + 1] << var5);
               } else {
                  do {
                     var12 = Inlines.MAC16_16(
                        var12, Inlines.EXTRACT16(Inlines.SHL32(var1[var7][var10], -var13)), Inlines.EXTRACT16(Inlines.SHL32(var1[var7][var10], -var13))
                     );
                  } while (++var10 < var9[var6 + 1] << var5);
               }

               var2[var7][var6] = 1 + Inlines.VSHR32(Inlines.celt_sqrt(var12), -var13);
            }
         }
      } while (++var7 < var4);
   }

   static void normalise_bands(CeltMode var0, int[][] var1, int[][] var2, int[][] var3, int var4, int var5, int var6) {
      short[] var9 = var0.eBands;
      int var8 = 0;

      do {
         int var7 = 0;

         do {
            int var12 = Inlines.celt_zlog2(var3[var8][var7]) - 13;
            int var13 = Inlines.VSHR32(var3[var8][var7], var12);
            short var10 = Inlines.EXTRACT16(Inlines.celt_rcp(Inlines.SHL32(var13, 3)));
            int var11 = var6 * var9[var7];

            do {
               var2[var8][var11] = Inlines.MULT16_16_Q15(Inlines.VSHR32(var1[var8][var11], var12 - 1), var10);
            } while (++var11 < var6 * var9[var7 + 1]);
         } while (++var7 < var4);
      } while (++var8 < var5);
   }

   static void denormalise_bands(CeltMode var0, int[] var1, int[] var2, int var3, int[] var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      short[] var16 = var0.eBands;
      int var12 = var8 * var0.shortMdctSize;
      int var13 = var8 * var16[var7];
      if (var9 != 1) {
         var13 = Inlines.IMIN(var13, var12 / var9);
      }

      if (var10 != 0) {
         var13 = 0;
         var7 = 0;
         var6 = 0;
      }

      int var14 = var3;
      int var15 = var8 * var16[var6];

      for (int var11 = 0; var11 < var8 * var16[var6]; var11++) {
         var2[var14++] = 0;
      }

      for (int var22 = var6; var22 < var7; var22++) {
         int var17 = var8 * var16[var22];
         int var18 = var8 * var16[var22 + 1];
         int var20 = Inlines.ADD16(var4[var5 + var22], Inlines.SHL16(CeltTables.eMeans[var22], 6));
         int var21 = 16 - (var20 >> 10);
         int var19;
         if (var21 > 31) {
            var21 = 0;
            var19 = 0;
         } else {
            var19 = Inlines.celt_exp2_frac(var20 & 1023);
         }

         if (var21 < 0) {
            if (var21 < -2) {
               var19 = 32767;
               var21 = -2;
            }

            while (true) {
               var2[var14] = Inlines.SHR32(Inlines.MULT16_16(var1[var15], var19), -var21);
               if (++var17 >= var18) {
                  break;
               }
            }
         } else {
            while (true) {
               var2[var14++] = Inlines.SHR32(Inlines.MULT16_16(var1[var15++], var19), var21);
               if (++var17 >= var18) {
                  break;
               }
            }
         }
      }

      Inlines.OpusAssert(var6 <= var7);
      Arrays.MemSetWithOffset(var2, 0, var3 + var13, var12 - var13);
   }

   static void anti_collapse(
      CeltMode var0, int[][] var1, short[] var2, int var3, int var4, int var5, int var6, int var7, int[] var8, int[] var9, int[] var10, int[] var11, int var12
   ) {
      for (int var14 = var6; var14 < var7; var14++) {
         int var17 = var0.eBands[var14 + 1] - var0.eBands[var14];
         Inlines.OpusAssert(var11[var14] >= 0);
         int var20 = Inlines.celt_udiv(1 + var11[var14], var0.eBands[var14 + 1] - var0.eBands[var14]) >> var3;
         int var22 = Inlines.SHR32(Inlines.celt_exp2(0 - Inlines.SHL16(var20, 7)), 1);
         int var18 = Inlines.MULT16_32_Q15((short)16384, Inlines.MIN32(32767, var22));
         int var23 = var17 << var3;
         int var21 = Inlines.celt_ilog2(var23) >> 1;
         var23 = Inlines.SHL32(var23, 7 - var21 << 1);
         int var19 = Inlines.celt_rsqrt_norm(var23);
         int var13 = 0;

         do {
            boolean var28 = false;
            int var24 = var9[var13 * var0.nbEBands + var14];
            int var25 = var10[var13 * var0.nbEBands + var14];
            if (var4 == 1) {
               var24 = Inlines.MAX16(var24, var9[var0.nbEBands + var14]);
               var25 = Inlines.MAX16(var25, var10[var0.nbEBands + var14]);
            }

            int var26 = Inlines.EXTEND32(var8[var13 * var0.nbEBands + var14]) - Inlines.EXTEND32(Inlines.MIN16(var24, var25));
            var26 = Inlines.MAX32(0, var26);
            int var27;
            if (var26 < 16384) {
               int var29 = Inlines.SHR32(Inlines.celt_exp2((short)(0 - Inlines.EXTRACT16(var26))), 1);
               var27 = 2 * Inlines.MIN16(16383, var29);
            } else {
               var27 = 0;
            }

            if (var3 == 3) {
               var27 = Inlines.MULT16_16_Q14(23170, Inlines.MIN32(23169, var27));
            }

            var27 = Inlines.SHR16(Inlines.MIN16(var18, var27), 1);
            var27 = Inlines.SHR32(Inlines.MULT16_16_Q15(var19, var27), var21);
            var23 = var0.eBands[var14] << var3;

            for (int var16 = 0; var16 < 1 << var3; var16++) {
               if ((var2[var14 * var4 + var13] & 1 << var16) == 0) {
                  int var35 = var23 + var16;

                  for (int var15 = 0; var15 < var17; var15++) {
                     var12 = celt_lcg_rand(var12);
                     var1[var13][var35 + (var15 << var3)] = (var12 & 32768) != 0 ? var27 : 0 - var27;
                  }

                  var28 = true;
               }
            }

            if (var28) {
               VQ.renormalise_vector(var1[var13], var23, var17 << var3, 32767);
            }
         } while (++var13 < var4);
      }
   }

   static void intensity_stereo(CeltMode var0, int[] var1, int var2, int[] var3, int var4, int[][] var5, int var6, int var7) {
      int var8 = var6;
      int var15 = Inlines.celt_zlog2(Inlines.MAX32(var5[0][var8], var5[1][var8])) - 13;
      int var12 = Inlines.VSHR32(var5[0][var8], var15);
      int var13 = Inlines.VSHR32(var5[1][var8], var15);
      int var14 = 1 + Inlines.celt_sqrt(1 + Inlines.MULT16_16(var12, var12) + Inlines.MULT16_16(var13, var13));
      int var10 = Inlines.DIV32_16(Inlines.SHL32(var12, 14), var14);
      int var11 = Inlines.DIV32_16(Inlines.SHL32(var13, 14), var14);

      for (int var9 = 0; var9 < var7; var9++) {
         int var17 = var1[var2 + var9];
         int var16 = var3[var4 + var9];
         var1[var2 + var9] = Inlines.EXTRACT16(Inlines.SHR32(Inlines.MAC16_16(Inlines.MULT16_16(var10, var17), var11, var16), 14));
      }
   }

   static void stereo_split(int[] var0, int var1, int[] var2, int var3, int var4) {
      for (int var5 = 0; var5 < var4; var5++) {
         int var7 = Inlines.MULT16_16(23170, var0[var1 + var5]);
         int var6 = Inlines.MULT16_16(23170, var2[var3 + var5]);
         var0[var1 + var5] = Inlines.EXTRACT16(Inlines.SHR32(Inlines.ADD32(var7, var6), 15));
         var2[var3 + var5] = Inlines.EXTRACT16(Inlines.SHR32(Inlines.SUB32(var6, var7), 15));
      }
   }

   static void stereo_merge(int[] var0, int var1, int[] var2, int var3, int var4, int var5) {
      BoxedValueInt var7 = new BoxedValueInt(0);
      BoxedValueInt var8 = new BoxedValueInt(0);
      Kernels.dual_inner_prod(var2, var3, var0, var1, var2, var3, var5, var7, var8);
      var7.Val = Inlines.MULT16_32_Q15(var4, var7.Val);
      int var11 = Inlines.SHR16(var4, 1);
      int var9 = Inlines.MULT16_16(var11, var11) + var8.Val - 2 * var7.Val;
      int var10 = Inlines.MULT16_16(var11, var11) + var8.Val + 2 * var7.Val;
      if (var10 >= 161061 && var9 >= 161061) {
         int var12 = Inlines.celt_ilog2(var9) >> 1;
         int var13 = Inlines.celt_ilog2(var10) >> 1;
         int var14 = Inlines.VSHR32(var9, var12 - 7 << 1);
         int var15 = Inlines.celt_rsqrt_norm(var14);
         var14 = Inlines.VSHR32(var10, var13 - 7 << 1);
         int var16 = Inlines.celt_rsqrt_norm(var14);
         if (var12 < 7) {
            var12 = 7;
         }

         if (var13 < 7) {
            var13 = 7;
         }

         for (int var6 = 0; var6 < var5; var6++) {
            int var18 = Inlines.MULT16_16_P15(var4, var0[var1 + var6]);
            int var17 = var2[var3 + var6];
            var0[var1 + var6] = Inlines.EXTRACT16(Inlines.PSHR32(Inlines.MULT16_16(var15, Inlines.SUB16(var18, var17)), var12 + 1));
            var2[var3 + var6] = Inlines.EXTRACT16(Inlines.PSHR32(Inlines.MULT16_16(var16, Inlines.ADD16(var18, var17)), var13 + 1));
         }
      } else {
         System.arraycopy(var0, var1, var2, var3, var5);
      }
   }

   static int spreading_decision(
      CeltMode var0, int[][] var1, BoxedValueInt var2, int var3, BoxedValueInt var4, BoxedValueInt var5, int var6, int var7, int var8, int var9
   ) {
      int var12 = 0;
      int var13 = 0;
      short[] var14 = var0.eBands;
      int var16 = 0;
      Inlines.OpusAssert(var7 > 0);
      if (var9 * (var14[var7] - var14[var7 - 1]) <= 8) {
         return 0;
      }

      int var11 = 0;

      do {
         for (int var10 = 0; var10 < var7; var10++) {
            int var19 = 0;
            int[] var20 = new int[]{0, 0, 0};
            int[] var21 = var1[var11];
            int var22 = var9 * var14[var10];
            int var18 = var9 * (var14[var10 + 1] - var14[var10]);
            if (var18 > 8) {
               for (int var17 = var22; var17 < var18 + var22; var17++) {
                  int var23 = Inlines.MULT16_16(Inlines.MULT16_16_Q15(var21[var17], var21[var17]), var18);
                  if (var23 < 2048) {
                     var20[0]++;
                  }

                  if (var23 < 512) {
                     var20[1]++;
                  }

                  if (var23 < 128) {
                     var20[2]++;
                  }
               }

               if (var10 > var0.nbEBands - 4) {
                  var16 += Inlines.celt_udiv(32 * (var20[1] + var20[0]), var18);
               }

               var19 = (2 * var20[2] >= var18 ? 1 : 0) + (2 * var20[1] >= var18 ? 1 : 0) + (2 * var20[0] >= var18 ? 1 : 0);
               var12 += var19 * 256;
               var13++;
            }
         }
      } while (++var11 < var8);

      if (var6 != 0) {
         if (var16 != 0) {
            var16 = Inlines.celt_udiv(var16, var8 * (4 - var0.nbEBands + var7));
         }

         var4.Val = var4.Val + var16 >> 1;
         var16 = var4.Val;
         if (var5.Val == 2) {
            var16 += 4;
         } else if (var5.Val == 0) {
            var16 -= 4;
         }

         if (var16 > 22) {
            var5.Val = 2;
         } else if (var16 > 18) {
            var5.Val = 1;
         } else {
            var5.Val = 0;
         }
      }

      Inlines.OpusAssert(var13 > 0);
      Inlines.OpusAssert(var12 >= 0);
      var12 = Inlines.celt_udiv(var12, var13);
      var12 = var12 + var2.Val >> 1;
      var2.Val = var12;
      var12 = 3 * var12 + (3 - var3 << 7) + 64 + 2 >> 2;
      byte var15;
      if (var12 < 80) {
         var15 = 3;
      } else if (var12 < 256) {
         var15 = 2;
      } else if (var12 < 384) {
         var15 = 1;
      } else {
         var15 = 0;
      }

      return var15;
   }

   static void deinterleave_hadamard(int[] var0, int var1, int var2, int var3, int var4) {
      int var7 = var2 * var3;
      int[] var8 = new int[var7];
      Inlines.OpusAssert(var3 > 0);
      if (var4 != 0) {
         int var9 = var3 - 2;

         for (int var5 = 0; var5 < var3; var5++) {
            for (int var6 = 0; var6 < var2; var6++) {
               var8[CeltTables.ordery_table[var9 + var5] * var2 + var6] = var0[var6 * var3 + var5 + var1];
            }
         }
      } else {
         for (int var10 = 0; var10 < var3; var10++) {
            for (int var11 = 0; var11 < var2; var11++) {
               var8[var10 * var2 + var11] = var0[var11 * var3 + var10 + var1];
            }
         }
      }

      System.arraycopy(var8, 0, var0, var1, var7);
   }

   static void interleave_hadamard(int[] var0, int var1, int var2, int var3, int var4) {
      int var7 = var2 * var3;
      int[] var8 = new int[var7];
      if (var4 != 0) {
         int var9 = var3 - 2;

         for (int var5 = 0; var5 < var3; var5++) {
            for (int var6 = 0; var6 < var2; var6++) {
               var8[var6 * var3 + var5] = var0[CeltTables.ordery_table[var9 + var5] * var2 + var6 + var1];
            }
         }
      } else {
         for (int var10 = 0; var10 < var3; var10++) {
            for (int var11 = 0; var11 < var2; var11++) {
               var8[var11 * var3 + var10] = var0[var10 * var2 + var11 + var1];
            }
         }
      }

      System.arraycopy(var8, 0, var0, var1, var7);
   }

   static void haar1(int[] var0, int var1, int var2, int var3) {
      var2 >>= 1;

      for (int var4 = 0; var4 < var3; var4++) {
         for (int var5 = 0; var5 < var2; var5++) {
            int var6 = var1 + var4 + var3 * 2 * var5;
            int var7 = Inlines.MULT16_16(23170, var0[var6]);
            int var8 = Inlines.MULT16_16(23170, var0[var6 + var3]);
            var0[var6] = Inlines.EXTRACT16(Inlines.PSHR32(Inlines.ADD32(var7, var8), 15));
            var0[var6 + var3] = Inlines.EXTRACT16(Inlines.PSHR32(Inlines.SUB32(var7, var8), 15));
         }
      }
   }

   static void haar1ZeroOffset(int[] var0, int var1, int var2) {
      var1 >>= 1;

      for (int var3 = 0; var3 < var2; var3++) {
         for (int var4 = 0; var4 < var1; var4++) {
            int var5 = var3 + var2 * 2 * var4;
            int var6 = Inlines.MULT16_16(23170, var0[var5]);
            int var7 = Inlines.MULT16_16(23170, var0[var5 + var2]);
            var0[var5] = Inlines.EXTRACT16(Inlines.PSHR32(Inlines.ADD32(var6, var7), 15));
            var0[var5 + var2] = Inlines.EXTRACT16(Inlines.PSHR32(Inlines.SUB32(var6, var7), 15));
         }
      }
   }

   static int compute_qn(int var0, int var1, int var2, int var3, int var4) {
      short[] var5 = new short[]{16384, 17866, 19483, 21247, 23170, 25267, 27554, 30048};
      int var8 = 2 * var0 - 1;
      if (var4 != 0 && var0 == 2) {
         var8--;
      }

      int var7 = Inlines.celt_sudiv(var1 + var8 * var2, var8);
      var7 = Inlines.IMIN(var1 - var3 - 32, var7);
      var7 = Inlines.IMIN(64, var7);
      int var6;
      if (var7 < 4) {
         var6 = 1;
      } else {
         var6 = var5[var7 & 7] >> 14 - (var7 >> 3);
         var6 = var6 + 1 >> 1 << 1;
      }

      Inlines.OpusAssert(var6 <= 256);
      return var6;
   }

   static void compute_theta(
      Bands.band_ctx var0,
      Bands.split_ctx var1,
      int[] var2,
      int var3,
      int[] var4,
      int var5,
      int var6,
      BoxedValueInt var7,
      int var8,
      int var9,
      int var10,
      int var11,
      BoxedValueInt var12
   ) {
      int var14 = 0;
      int var22 = 0;
      int var23 = var0.encode;
      CeltMode var24 = var0.m;
      int var25 = var0.i;
      int var26 = var0.intensity;
      EntropyCoder var27 = var0.ec;
      int[][] var28 = var0.bandE;
      int var19 = var24.logN[var25] + var10 * 8;
      int var20 = (var19 >> 1) - (var11 != 0 && var6 == 2 ? 16 : 4);
      int var13 = compute_qn(var6, var7.Val, var20, var19, var11);
      if (var11 != 0 && var25 >= var26) {
         var13 = 1;
      }

      if (var23 != 0) {
         var14 = VQ.stereo_itheta(var2, var3, var4, var5, var11, var6);
      }

      int var21 = var27.tell_frac();
      if (var13 != 1) {
         if (var23 != 0) {
            var14 = var14 * var13 + 8192 >> 14;
         }

         if (var11 != 0 && var6 > 2) {
            byte var37 = 3;
            int var39 = var14;
            int var43 = var13 / 2;
            long var44 = Inlines.CapToUInt32(var37 * (var43 + 1) + var43);
            if (var23 != 0) {
               var27.encode(
                  var39 <= var43 ? var37 * var39 : var39 - 1 - var43 + (var43 + 1) * var37,
                  var39 <= var43 ? var37 * (var39 + 1) : var39 - var43 + (var43 + 1) * var37,
                  var44
               );
            } else {
               int var34 = (int)var27.decode(var44);
               if (var34 < (var43 + 1) * var37) {
                  var39 = var34 / var37;
               } else {
                  var39 = var43 + 1 + (var34 - (var43 + 1) * var37);
               }

               var27.dec_update(
                  var39 <= var43 ? var37 * var39 : var39 - 1 - var43 + (var43 + 1) * var37,
                  var39 <= var43 ? var37 * (var39 + 1) : var39 - var43 + (var43 + 1) * var37,
                  var44
               );
               var14 = var39;
            }
         } else if (var9 <= 1 && var11 == 0) {
            int var29 = 1;
            int var30 = ((var13 >> 1) + 1) * ((var13 >> 1) + 1);
            if (var23 != 0) {
               var29 = var14 <= var13 >> 1 ? var14 + 1 : var13 + 1 - var14;
               int var31 = var14 <= var13 >> 1 ? var14 * (var14 + 1) >> 1 : var30 - ((var13 + 1 - var14) * (var13 + 2 - var14) >> 1);
               var27.encode(var31, var31 + var29, var30);
            } else {
               int var41 = 0;
               int var32 = (int)var27.decode(var30);
               if (var32 < (var13 >> 1) * ((var13 >> 1) + 1) >> 1) {
                  var14 = Inlines.isqrt32(8 * var32 + 1) - 1 >> 1;
                  var29 = var14 + 1;
                  var41 = var14 * (var14 + 1) >> 1;
               } else {
                  var14 = 2 * (var13 + 1) - Inlines.isqrt32(8 * (var30 - var32 - 1) + 1) >> 1;
                  var29 = var13 + 1 - var14;
                  var41 = var30 - ((var13 + 1 - var14) * (var13 + 2 - var14) >> 1);
               }

               var27.dec_update(var41, var41 + var29, var30);
            }
         } else if (var23 != 0) {
            var27.enc_uint(var14, var13 + 1);
         } else {
            var14 = (int)var27.dec_uint(var13 + 1);
         }

         Inlines.OpusAssert(var14 >= 0);
         var14 = Inlines.celt_udiv(var14 * 16384, var13);
         if (var23 != 0 && var11 != 0) {
            if (var14 == 0) {
               intensity_stereo(var24, var2, var3, var4, var5, var28, var25, var6);
            } else {
               stereo_split(var2, var3, var4, var5, var6);
            }
         }
      } else if (var11 != 0) {
         if (var23 != 0) {
            var22 = var14 > 8192 ? 1 : 0;
            if (var22 != 0) {
               for (int var38 = 0; var38 < var6; var38++) {
                  var4[var5 + var38] = 0 - var4[var5 + var38];
               }
            }

            intensity_stereo(var24, var2, var3, var4, var5, var28, var25, var6);
         }

         if (var7.Val <= 16 || var0.remaining_bits <= 16) {
            var22 = 0;
         } else if (var23 != 0) {
            var27.enc_bit_logp(var22, 2);
         } else {
            var22 = var27.dec_bit_logp(2L);
         }

         var14 = 0;
      }

      int var18 = var27.tell_frac() - var21;
      var7.Val -= var18;
      int var15;
      int var16;
      int var17;
      if (var14 == 0) {
         var16 = 32767;
         var17 = 0;
         var12.Val &= (1 << var8) - 1;
         var15 = -16384;
      } else if (var14 == 16384) {
         var16 = 0;
         var17 = 32767;
         var12.Val &= (1 << var8) - 1 << var8;
         var15 = 16384;
      } else {
         var16 = bitexact_cos((short)var14);
         var17 = bitexact_cos((short)(16384 - var14));
         var15 = Inlines.FRAC_MUL16(var6 - 1 << 7, bitexact_log2tan(var17, var16));
      }

      var1.inv = var22;
      var1.imid = var16;
      var1.iside = var17;
      var1.delta = var15;
      var1.itheta = var14;
      var1.qalloc = var18;
   }

   static int quant_band_n1(Bands.band_ctx var0, int[] var1, int var2, int[] var3, int var4, int var5, int[] var6, int var7) {
      boolean var8 = var0.encode == 0;
      int[] var11 = var1;
      int var12 = var2;
      int var13 = var0.encode;
      EntropyCoder var14 = var0.ec;
      int var10 = var3 != null ? 1 : 0;
      int var9 = 0;

      do {
         int var15 = 0;
         if (var0.remaining_bits >= 8) {
            if (var13 != 0) {
               var15 = var11[var12] < 0 ? 1 : 0;
               var14.enc_bits(var15, 1);
            } else {
               var15 = var14.dec_bits(1);
            }

            var0.remaining_bits -= 8;
            var5 -= 8;
         }

         if (var8) {
            var11[var12] = var15 != 0 ? -16384 : 16384;
         }

         var11 = var3;
         var12 = var4;
      } while (++var9 < 1 + var10);

      if (var6 != null) {
         var6[var7] = Inlines.SHR16(var1[var2], 4);
      }

      return 1;
   }

   static int quant_partition(Bands.band_ctx var0, int[] var1, int var2, int var3, int var4, int var5, int[] var6, int var7, int var8, int var9, int var10) {
      int var14 = 0;
      int var15 = 0;
      int var16 = var5;
      int var17 = 0;
      int var18 = 0;
      int var19 = 0;
      boolean var20 = var0.encode == 0;
      int var21 = 0;
      int var22 = var0.encode;
      CeltMode var23 = var0.m;
      int var24 = var0.i;
      int var25 = var0.spread;
      EntropyCoder var26 = var0.ec;
      short[] var27 = var23.cache.bits;
      short var11 = var23.cache.index[(var8 + 1) * var23.nbEBands + var24];
      if (var8 != -1 && var4 > var27[var11 + var27[var11]] + 12 && var3 > 2) {
         Bands.split_ctx var33 = new Bands.split_ctx();
         int var34 = 0;
         var3 >>= 1;
         var21 = var2 + var3;
         var8--;
         if (var5 == 1) {
            var10 = var10 & 1 | var10 << 1;
         }

         var5 = var5 + 1 >> 1;
         BoxedValueInt var36 = new BoxedValueInt(var4);
         BoxedValueInt var37 = new BoxedValueInt(var10);
         compute_theta(var0, var33, var1, var2, var1, var21, var3, var36, var5, var16, var8, 0, var37);
         var4 = var36.Val;
         var10 = var37.Val;
         var14 = var33.imid;
         var15 = var33.iside;
         int var56 = var33.delta;
         int var31 = var33.itheta;
         int var32 = var33.qalloc;
         var17 = var14;
         var18 = var15;
         if (var16 > 1 && (var31 & 16383) != 0) {
            if (var31 > 8192) {
               var56 -= var56 >> 4 - var8;
            } else {
               var56 = Inlines.IMIN(0, var56 + (var3 << 3 >> 5 - var8));
            }
         }

         int var53 = Inlines.IMAX(0, Inlines.IMIN(var4, (var4 - var56) / 2));
         int var54 = var4 - var53;
         var0.remaining_bits -= var32;
         if (var6 != null) {
            var34 = var7 + var3;
         }

         int var35 = var0.remaining_bits;
         if (var53 >= var54) {
            var19 = quant_partition(var0, var1, var2, var3, var53, var5, var6, var7, var8, Inlines.MULT16_16_P15(var9, var17), var10);
            var35 = var53 - (var35 - var0.remaining_bits);
            if (var35 > 24 && var31 != 0) {
               var54 += var35 - 24;
            }

            var19 |= quant_partition(var0, var1, var21, var3, var54, var5, var6, var34, var8, Inlines.MULT16_16_P15(var9, var18), var10 >> var5)
               << (var16 >> 1);
         } else {
            var19 = quant_partition(var0, var1, var21, var3, var54, var5, var6, var34, var8, Inlines.MULT16_16_P15(var9, var18), var10 >> var5) << (var16 >> 1);
            var35 = var54 - (var35 - var0.remaining_bits);
            if (var35 > 24 && var31 != 16384) {
               var53 += var35 - 24;
            }

            var19 |= quant_partition(var0, var1, var2, var3, var53, var5, var6, var7, var8, Inlines.MULT16_16_P15(var9, var17), var10);
         }
      } else {
         int var12 = Rate.bits2pulses(var23, var24, var8, var4);
         int var13 = Rate.pulses2bits(var23, var24, var8, var12);

         for (var0.remaining_bits -= var13; var0.remaining_bits < 0 && var12 > 0; var0.remaining_bits -= var13) {
            var0.remaining_bits += var13;
            var13 = Rate.pulses2bits(var23, var24, var8, --var12);
         }

         if (var12 != 0) {
            int var28 = Rate.get_pulses(var12);
            if (var22 != 0) {
               var19 = VQ.alg_quant(var1, var2, var3, var28, var25, var5, var26);
            } else {
               var19 = VQ.alg_unquant(var1, var2, var3, var28, var25, var5, var26, var9);
            }
         } else if (var20) {
            int var29 = (1 << var5) - 1;
            var10 &= var29;
            if (var10 == 0) {
               Arrays.MemSetWithOffset(var1, 0, var2, var3);
            } else {
               if (var6 == null) {
                  for (int var52 = 0; var52 < var3; var52++) {
                     var0.seed = celt_lcg_rand(var0.seed);
                     var1[var2 + var52] = var0.seed >> 20;
                  }

                  var19 = var29;
               } else {
                  for (int var51 = 0; var51 < var3; var51++) {
                     var0.seed = celt_lcg_rand(var0.seed);
                     int var30 = 4;
                     var30 = (var0.seed & 32768) != 0 ? var30 : 0 - var30;
                     var1[var2 + var51] = var6[var7 + var51] + var30;
                  }

                  var19 = var10;
               }

               VQ.renormalise_vector(var1, var2, var3, var9);
            }
         }
      }

      return var19;
   }

   static int quant_band(
      Bands.band_ctx var0,
      int[] var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int[] var6,
      int var7,
      int var8,
      int[] var9,
      int var10,
      int var11,
      int[] var12,
      int var13,
      int var14
   ) {
      int var15 = var3;
      int var16 = var3;
      int var18 = var5;
      int var19 = 0;
      int var20 = 0;
      int var22 = 0;
      boolean var23 = var0.encode == 0;
      int var25 = var0.encode;
      int var26 = var0.tf_change;
      int var21 = var18 == 1 ? 1 : 0;
      var16 = Inlines.celt_udiv(var16, var5);
      if (var3 == 1) {
         return quant_band_n1(var0, var1, var2, null, 0, var4, var9, var10);
      }

      if (var26 > 0) {
         var20 = var26;
      }

      if (var12 != null && var6 != null && (var20 != 0 || (var16 & 1) == 0 && var26 < 0 || var18 > 1)) {
         System.arraycopy(var6, var7, var12, var13, var3);
         var6 = var12;
         var7 = var13;
      }

      for (int var24 = 0; var24 < var20; var24++) {
         if (var25 != 0) {
            haar1(var1, var2, var3 >> var24, 1 << var24);
         }

         if (var6 != null) {
            haar1(var6, var7, var3 >> var24, 1 << var24);
         }

         int var27 = var14 & 15;
         int var28 = var14 >> 4;
         if (var27 < 0) {
            System.out.println("e");
         }

         if (var28 < 0) {
            System.out.println("e");
         }

         var14 = bit_interleave_table[var14 & 15] | bit_interleave_table[var14 >> 4] << 2;
      }

      var5 >>= var20;

      for (var16 <<= var20; (var16 & 1) == 0 && var26 < 0; var26++) {
         if (var25 != 0) {
            haar1(var1, var2, var16, var5);
         }

         if (var6 != null) {
            haar1(var6, var7, var16, var5);
         }

         var14 |= var14 << var5;
         var5 <<= 1;
         var16 >>= 1;
         var19++;
      }

      var18 = var5;
      int var17 = var16;
      if (var18 > 1) {
         if (var25 != 0) {
            deinterleave_hadamard(var1, var2, var16 >> var20, var18 << var20, var21);
         }

         if (var6 != null) {
            deinterleave_hadamard(var6, var7, var16 >> var20, var18 << var20, var21);
         }
      }

      var22 = quant_partition(var0, var1, var2, var3, var4, var5, var6, var7, var8, var11, var14);
      if (var23) {
         if (var18 > 1) {
            interleave_hadamard(var1, var2, var16 >> var20, var18 << var20, var21);
         }

         var16 = var17;
         var5 = var18;

         for (int var37 = 0; var37 < var19; var37++) {
            var5 >>= 1;
            var16 <<= 1;
            var22 |= var22 >> var5;
            haar1(var1, var2, var16, var5);
         }

         for (int var38 = 0; var38 < var20; var38++) {
            var22 = bit_deinterleave_table[var22];
            haar1(var1, var2, var15 >> var38, 1 << var38);
         }

         var5 <<= var20;
         if (var9 != null) {
            int var40 = Inlines.celt_sqrt(Inlines.SHL32(var15, 22));

            for (int var39 = 0; var39 < var15; var39++) {
               var9[var10 + var39] = Inlines.MULT16_16_Q15(var40, var1[var2 + var39]);
            }
         }

         var22 &= (1 << var5) - 1;
      }

      return var22;
   }

   static int quant_band_stereo(
      Bands.band_ctx var0,
      int[] var1,
      int var2,
      int[] var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int[] var8,
      int var9,
      int var10,
      int[] var11,
      int var12,
      int[] var13,
      int var14,
      int var15
   ) {
      int var16 = 0;
      int var17 = 0;
      int var18 = 0;
      int var19 = 0;
      int var20 = 0;
      int var21 = 0;
      boolean var22 = var0.encode == 0;
      Bands.split_ctx var28 = new Bands.split_ctx();
      int var30 = var0.encode;
      EntropyCoder var31 = var0.ec;
      if (var5 == 1) {
         return quant_band_n1(var0, var1, var2, var3, var4, var6, var11, var12);
      }

      int var29 = var15;
      BoxedValueInt var32 = new BoxedValueInt(var6);
      BoxedValueInt var33 = new BoxedValueInt(var15);
      compute_theta(var0, var28, var1, var2, var3, var4, var5, var32, var7, var7, var10, 1, var33);
      var6 = var32.Val;
      var15 = var33.Val;
      var18 = var28.inv;
      var16 = var28.imid;
      var17 = var28.iside;
      int var25 = var28.delta;
      int var26 = var28.itheta;
      int var27 = var28.qalloc;
      var19 = var16;
      var20 = var17;
      if (var5 == 2) {
         int var35 = 0;
         int var23 = var6;
         byte var24 = 0;
         if (var26 != 0 && var26 != 16384) {
            var24 = 8;
         }

         var23 -= var24;
         boolean var34 = var26 > 8192;
         var0.remaining_bits -= var27 + var24;
         int[] var36;
         int[] var37;
         int var38;
         if (var34) {
            var36 = var3;
            var38 = var4;
            var37 = var1;
         } else {
            var36 = var1;
            var38 = var2;
            var37 = var3;
         }

         if (var24 != 0) {
            if (var30 != 0) {
               var35 = var36[var38] * var37[var4 + 1] - var36[var38 + 1] * var37[var4] < 0 ? 1 : 0;
               var31.enc_bits(var35, 1);
            } else {
               var35 = var31.dec_bits(1);
            }
         }

         var35 = 1 - 2 * var35;
         var21 = quant_band(var0, var36, var38, var5, var23, var7, var8, var9, var10, var11, var12, 32767, var13, var14, var29);
         var37[var4] = (0 - var35) * var36[var38 + 1];
         var37[var4 + 1] = var35 * var36[var38];
         if (var22) {
            var1[var2] = Inlines.MULT16_16_Q15(var19, var1[var2]);
            var1[var2 + 1] = Inlines.MULT16_16_Q15(var19, var1[var2 + 1]);
            var3[var4] = Inlines.MULT16_16_Q15(var20, var3[var4]);
            var3[var4 + 1] = Inlines.MULT16_16_Q15(var20, var3[var4 + 1]);
            int var40 = var1[var2];
            var1[var2] = Inlines.SUB16(var40, var3[var4]);
            var3[var4] = Inlines.ADD16(var40, var3[var4]);
            var40 = var1[var2 + 1];
            var1[var2 + 1] = Inlines.SUB16(var40, var3[var4 + 1]);
            var3[var4 + 1] = Inlines.ADD16(var40, var3[var4 + 1]);
         }
      } else {
         int var52 = Inlines.IMAX(0, Inlines.IMIN(var6, (var6 - var25) / 2));
         int var53 = var6 - var52;
         var0.remaining_bits -= var27;
         int var54 = var0.remaining_bits;
         if (var52 >= var53) {
            var21 = quant_band(var0, var1, var2, var5, var52, var7, var8, var9, var10, var11, var12, 32767, var13, var14, var15);
            var54 = var52 - (var54 - var0.remaining_bits);
            if (var54 > 24 && var26 != 0) {
               var53 += var54 - 24;
            }

            var21 |= quant_band(var0, var3, var4, var5, var53, var7, null, 0, var10, null, 0, var20, null, 0, var15 >> var7);
         } else {
            var21 = quant_band(var0, var3, var4, var5, var53, var7, null, 0, var10, null, 0, var20, null, 0, var15 >> var7);
            var54 = var53 - (var54 - var0.remaining_bits);
            if (var54 > 24 && var26 != 16384) {
               var52 += var54 - 24;
            }

            var21 |= quant_band(var0, var1, var2, var5, var52, var7, var8, var9, var10, var11, var12, 32767, var13, var14, var15);
         }
      }

      if (var22) {
         if (var5 != 2) {
            stereo_merge(var1, var2, var3, var4, var19, var5);
         }

         if (var18 != 0) {
            for (int var57 = var4; var57 < var5 + var4; var57++) {
               var3[var57] = (short)(0 - var3[var57]);
            }
         }
      }

      return var21;
   }

   static void quant_all_bands(
      int var0,
      CeltMode var1,
      int var2,
      int var3,
      int[] var4,
      int[] var5,
      short[] var6,
      int[][] var7,
      int[] var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int[] var13,
      int var14,
      int var15,
      EntropyCoder var16,
      int var17,
      int var18,
      BoxedValueInt var19
   ) {
      short[] var22 = var1.eBands;
      boolean var30 = true;
      int var31 = var5 != null ? 2 : 1;
      boolean var33 = var0 == 0;
      Bands.band_ctx var34 = new Bands.band_ctx();
      int var28 = 1 << var17;
      int var27 = var9 != 0 ? var28 : 1;
      int var32 = var28 * var22[var2];
      int[] var23 = new int[var31 * (var28 * var22[var1.nbEBands - 1] - var32)];
      int var24 = var28 * var22[var1.nbEBands - 1] - var32;
      int[] var25 = var4;
      int var26 = var28 * var22[var1.nbEBands - 1];
      int var29 = 0;
      var34.bandE = var7;
      var34.ec = var16;
      var34.encode = var0;
      var34.intensity = var12;
      var34.m = var1;
      var34.seed = var19.Val;
      var34.spread = var10;

      for (int var20 = var2; var20 < var3; var20++) {
         int var39 = -1;
         int var43 = 0;
         int var44 = 0;
         var34.i = var20;
         boolean var49 = var20 == var3 - 1;
         int[] var40 = var4;
         int var42 = var28 * var22[var20];
         int[] var41;
         if (var5 != null) {
            var41 = var5;
            var43 = var28 * var22[var20];
         } else {
            var41 = null;
         }

         int var37 = var28 * var22[var20 + 1] - var28 * var22[var20];
         int var35 = var16.tell_frac();
         if (var20 != var2) {
            var15 -= var35;
         }

         int var21 = var14 - var35 - 1;
         var34.remaining_bits = var21;
         int var36;
         if (var20 <= var18 - 1) {
            int var38 = Inlines.celt_sudiv(var15, Inlines.IMIN(3, var18 - var20));
            var36 = Inlines.IMAX(0, Inlines.IMIN(16383, Inlines.IMIN(var21 + 1, var8[var20] + var38)));
         } else {
            var36 = 0;
         }

         if (var33 && var28 * var22[var20] - var37 >= var28 * var22[var2] && (var30 || var29 == 0)) {
            var29 = var20;
         }

         var44 = var13[var20];
         var34.tf_change = var44;
         if (var20 >= var1.effEBands) {
            var40 = var23;
            var42 = 0;
            if (var5 != null) {
               var41 = var23;
               var43 = 0;
            }

            var25 = null;
         }

         if (var20 == var3 - 1) {
            var25 = null;
         }

         long var45;
         long var47;
         if (var29 != 0 && (var10 != 3 || var27 > 1 || var44 < 0)) {
            var39 = Inlines.IMAX(0, var28 * var22[var29] - var32 - var37);
            int var50 = var29;

            while (var28 * var22[--var50] > var39 + var32) {
            }

            int var51 = var29 - 1;

            while (var28 * var22[++var51] < var39 + var32 + var37) {
            }

            var47 = 0L;
            var45 = 0L;
            int var52 = var50;

            do {
               var45 |= var6[var52 * var31 + 0];
               var47 |= var6[var52 * var31 + var31 - 1];
            } while (++var52 < var51);
         } else {
            var45 = var47 = (1 << var27) - 1;
         }

         if (var11 != 0 && var20 == var12) {
            var11 = 0;
            if (var33) {
               for (int var56 = 0; var56 < var28 * var22[var20] - var32; var56++) {
                  var23[var56] = Inlines.HALF32(var23[var56] + var23[var24 + var56]);
               }
            }
         }

         if (var11 != 0) {
            var45 = quant_band(
               var34,
               var40,
               var42,
               var37,
               var36 / 2,
               var27,
               var39 != -1 ? var23 : null,
               var39,
               var17,
               var49 ? null : var23,
               var28 * var22[var20] - var32,
               32767,
               var25,
               var26,
               (int)var45
            );
            var47 = quant_band(
               var34,
               var41,
               var43,
               var37,
               var36 / 2,
               var27,
               var39 != -1 ? var23 : null,
               var24 + var39,
               var17,
               var49 ? null : var23,
               var24 + (var28 * var22[var20] - var32),
               32767,
               var25,
               var26,
               (int)var47
            );
         } else {
            if (var41 != null) {
               var45 = quant_band_stereo(
                  var34,
                  var40,
                  var42,
                  var41,
                  var43,
                  var37,
                  var36,
                  var27,
                  var39 != -1 ? var23 : null,
                  var39,
                  var17,
                  var49 ? null : var23,
                  var28 * var22[var20] - var32,
                  var25,
                  var26,
                  (int)(var45 | var47)
               );
            } else {
               var45 = quant_band(
                  var34,
                  var40,
                  var42,
                  var37,
                  var36,
                  var27,
                  var39 != -1 ? var23 : null,
                  var39,
                  var17,
                  var49 ? null : var23,
                  var28 * var22[var20] - var32,
                  32767,
                  var25,
                  var26,
                  (int)(var45 | var47)
               );
            }

            var47 = var45;
         }

         var6[var20 * var31 + 0] = (short)(var45 & 255L);
         var6[var20 * var31 + var31 - 1] = (short)(var47 & 255L);
         var15 += var8[var20] + var35;
         var30 = var36 > var37 << 3;
      }

      var19.Val = var34.seed;
   }

   public static class band_ctx {
      public int encode;
      public CeltMode m;
      public int i;
      public int intensity;
      public int spread;
      public int tf_change;
      public EntropyCoder ec;
      public int remaining_bits;
      public int[][] bandE;
      public int seed;
   }

   public static class split_ctx {
      public int inv;
      public int imid;
      public int iside;
      public int delta;
      public int itheta;
      public int qalloc;
   }
}
