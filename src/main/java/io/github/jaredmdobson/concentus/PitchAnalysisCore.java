package io.github.jaredmdobson.concentus;

class PitchAnalysisCore {
   private static final int SCRATCH_SIZE = 22;
   private static final int SF_LENGTH_4KHZ = 20;
   private static final int SF_LENGTH_8KHZ = 40;
   private static final int MIN_LAG_4KHZ = 8;
   private static final int MIN_LAG_8KHZ = 16;
   private static final int MAX_LAG_4KHZ = 72;
   private static final int MAX_LAG_8KHZ = 143;
   private static final int CSTRIDE_4KHZ = 65;
   private static final int CSTRIDE_8KHZ = 132;
   private static final int D_COMP_MIN = 13;
   private static final int D_COMP_MAX = 147;
   private static final int D_COMP_STRIDE = 134;

   static int silk_pitch_analysis_core(
      short[] var0, int[] var1, BoxedValueShort var2, BoxedValueByte var3, BoxedValueInt var4, int var5, int var6, int var7, int var8, int var9, int var10
   ) {
      int[] var13 = new int[6];
      int[] var34 = new int[24];
      int[] var50 = new int[11];
      Inlines.OpusAssert(var8 == 8 || var8 == 12 || var8 == 16);
      Inlines.OpusAssert(var9 >= 0);
      Inlines.OpusAssert(var9 <= 2);
      Inlines.OpusAssert(var6 >= 0 && var6 <= 65536);
      Inlines.OpusAssert(var7 >= 0 && var7 <= 8192);
      int var53 = (20 + var10 * 5) * var8;
      int var55 = (20 + var10 * 5) * 4;
      int var54 = (20 + var10 * 5) * 8;
      int var56 = 5 * var8;
      int var57 = 2 * var8;
      int var58 = 18 * var8 - 1;
      short[] var11 = new short[var54];
      if (var8 == 16) {
         Arrays.MemSet(var13, 0, 2);
         Resampler.silk_resampler_down2(var13, var11, var0, var53);
      } else if (var8 == 12) {
         Arrays.MemSet(var13, 0, 6);
         Resampler.silk_resampler_down2_3(var13, var11, var0, var53);
      } else {
         Inlines.OpusAssert(var8 == 8);
         System.arraycopy(var0, 0, var11, 0, var54);
      }

      Arrays.MemSet(var13, 0, 2);
      short[] var12 = new short[var55];
      Resampler.silk_resampler_down2(var13, var12, var11, var54);

      for (int var15 = var55 - 1; var15 > 0; var15--) {
         var12[var15] = Inlines.silk_ADD_SAT16(var12[var15], var12[var15 - 1]);
      }

      BoxedValueInt var67 = new BoxedValueInt(0);
      BoxedValueInt var68 = new BoxedValueInt(0);
      SumSqrShift.silk_sum_sqr_shift(var67, var68, var12, var55);
      int var27 = var67.Val;
      int var28 = var68.Val;
      if (var28 > 0) {
         var28 = Inlines.silk_RSHIFT(var28, 1);

         for (int var71 = 0; var71 < var55; var71++) {
            var12[var71] = Inlines.silk_RSHIFT16(var12[var71], var28);
         }
      }

      short[] var19 = new short[var10 * 132];
      int[] var20 = new int[65];
      Arrays.MemSet(var19, (short)0, (var10 >> 1) * 65);
      short[] var23 = var12;
      int var24 = Inlines.silk_LSHIFT(20, 2);

      for (int var16 = 0; var16 < var10 >> 1; var16++) {
         short[] var21 = var23;
         int var22 = var24 - 8;
         CeltPitchXCorr.pitch_xcorr(var23, var24, var23, var24 - 72, var20, 40, 65);
         int var25 = var20[64];
         int var26 = Inlines.silk_inner_prod_self(var23, var24, 40);
         var26 = Inlines.silk_ADD32(var26, Inlines.silk_inner_prod_self(var21, var22, 40));
         var26 = Inlines.silk_ADD32(var26, Inlines.silk_SMULBB(40, 4000));
         Inlines.MatrixSet(var19, var16, 0, 65, (short)Inlines.silk_DIV32_varQ(var25, var26, 14));

         for (int var17 = 9; var17 <= 72; var17++) {
            var22--;
            var25 = var20[72 - var17];
            var26 = Inlines.silk_ADD32(var26, Inlines.silk_SMULBB(var21[var22], var21[var22]) - Inlines.silk_SMULBB(var21[var22 + 40], var21[var22 + 40]));
            Inlines.MatrixSet(var19, var16, var17 - 8, 65, (short)Inlines.silk_DIV32_varQ(var25, var26, 14));
         }

         var24 += 40;
      }

      if (var10 == 4) {
         for (int var72 = 72; var72 >= 8; var72--) {
            int var36 = Inlines.MatrixGet(var19, 0, var72 - 8, 65) + Inlines.MatrixGet(var19, 1, var72 - 8, 65);
            var36 = Inlines.silk_SMLAWB(var36, var36, Inlines.silk_LSHIFT(-var72, 4));
            var19[var72 - 8] = (short)var36;
         }
      } else {
         for (int var73 = 72; var73 >= 8; var73--) {
            int var118 = Inlines.silk_LSHIFT(var19[var73 - 8], 1);
            var118 = Inlines.silk_SMLAWB(var118, var118, Inlines.silk_LSHIFT(-var73, 4));
            var19[var73 - 8] = (short)var118;
         }
      }

      int var32 = Inlines.silk_ADD_LSHIFT32(4, var9, 1);
      Inlines.OpusAssert(3 * var32 <= 24);
      Sort.silk_insertion_sort_decreasing_int16(var19, var34, 65, var32);
      short var31 = var19[0];
      if (var31 < 3277) {
         Arrays.MemSet(var1, 0, var10);
         var4.Val = 0;
         var2.Val = 0;
         var3.Val = 0;
         return 1;
      }

      int var37 = Inlines.silk_SMULWB(var6, var31);

      for (int var74 = 0; var74 < var32; var74++) {
         if (var19[var74] <= var37) {
            var32 = var74;
            break;
         }

         var34[var74] = Inlines.silk_LSHIFT(var34[var74] + 8, 1);
      }

      Inlines.OpusAssert(var32 > 0);
      short[] var35 = new short[134];

      for (int var75 = 13; var75 < 147; var75++) {
         var35[var75 - 13] = 0;
      }

      for (int var76 = 0; var76 < var32; var76++) {
         var35[var34[var76] - 13] = 1;
      }

      for (int var77 = 146; var77 >= 16; var77--) {
         var35[var77 - 13] = (short)(var35[var77 - 13] + (short)(var35[var77 - 1 - 13] + var35[var77 - 2 - 13]));
      }

      var32 = 0;

      for (int var78 = 16; var78 < 144; var78++) {
         if (var35[var78 + 1 - 13] > 0) {
            var34[var32] = var78;
            var32++;
         }
      }

      for (int var79 = 146; var79 >= 16; var79--) {
         var35[var79 - 13] = (short)(var35[var79 - 13] + (short)(var35[var79 - 1 - 13] + var35[var79 - 2 - 13] + var35[var79 - 3 - 13]));
      }

      int var33 = 0;

      for (int var80 = 16; var80 < 147; var80++) {
         if (var35[var80 - 13] > 0) {
            var35[var33] = (short)(var80 - 2);
            var33++;
         }
      }

      var67.Val = 0;
      var68.Val = 0;
      SumSqrShift.silk_sum_sqr_shift(var67, var68, var11, var54);
      var27 = var67.Val;
      var28 = var68.Val;
      if (var28 > 0) {
         var28 = Inlines.silk_RSHIFT(var28, 1);

         for (int var81 = 0; var81 < var54; var81++) {
            var11[var81] = Inlines.silk_RSHIFT16(var11[var81], var28);
         }
      }

      Arrays.MemSet(var19, (short)0, var10 * 132);
      var23 = var11;
      int var100 = 160;

      for (int var85 = 0; var85 < var10; var85++) {
         int var30 = Inlines.silk_ADD32(Inlines.silk_inner_prod(var23, var100, var23, var100, 40), 1);

         for (int var18 = 0; var18 < var33; var18++) {
            short var91 = var35[var18];
            short[] var96 = var23;
            int var97 = var100 - var91;
            int var103 = Inlines.silk_inner_prod(var23, var100, var96, var97, 40);
            if (var103 > 0) {
               int var29 = Inlines.silk_inner_prod_self(var96, var97, 40);
               Inlines.MatrixSet(var19, var85, var91 - 14, 132, (short)Inlines.silk_DIV32_varQ(var103, Inlines.silk_ADD32(var30, var29), 14));
            } else {
               Inlines.MatrixSet(var19, var85, var91 - 14, 132, (short)0);
            }
         }

         var100 += 40;
      }

      int var46 = Integer.MIN_VALUE;
      int var47 = Integer.MIN_VALUE;
      int var39 = 0;
      int var42 = -1;
      int var64;
      if (var5 > 0) {
         if (var8 == 12) {
            var5 = Inlines.silk_DIV32_16(Inlines.silk_LSHIFT(var5, 1), 3);
         } else if (var8 == 16) {
            var5 = Inlines.silk_RSHIFT(var5, 1);
         }

         var64 = Inlines.silk_lin2log(var5);
      } else {
         var64 = 0;
      }

      Inlines.OpusAssert(var7 == Inlines.silk_SAT16(var7));
      byte var61;
      byte[][] var66;
      if (var10 == 4) {
         var66 = SilkTables.silk_CB_lags_stage2;
         if (var8 == 8 && var9 > 0) {
            var61 = 11;
         } else {
            var61 = 3;
         }
      } else {
         var66 = SilkTables.silk_CB_lags_stage2_10_ms;
         var61 = 3;
      }

      for (int var86 = 0; var86 < var32; var86++) {
         int var92 = var34[var86];

         for (int var94 = 0; var94 < var61; var94++) {
            var50[var94] = 0;

            for (int var82 = 0; var82 < var10; var82++) {
               int var69 = var92 + var66[var82][var94];
               var50[var94] += Inlines.MatrixGet(var19, var82, var69 - 14, 132);
            }
         }

         int var49 = Integer.MIN_VALUE;
         int var40 = 0;

         for (int var83 = 0; var83 < var61; var83++) {
            if (var50[var83] > var49) {
               var49 = var50[var83];
               var40 = var83;
            }
         }

         int var63 = Inlines.silk_lin2log(var92);
         Inlines.OpusAssert(var63 == Inlines.silk_SAT16(var63));
         Inlines.OpusAssert(var10 * 1638 == Inlines.silk_SAT16(var10 * 1638));
         int var48 = var49 - Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var10 * 1638, var63), 7);
         Inlines.OpusAssert(var10 * 1638 == Inlines.silk_SAT16(var10 * 1638));
         if (var5 > 0) {
            int var62 = var63 - var64;
            Inlines.OpusAssert(var62 == Inlines.silk_SAT16(var62));
            var62 = Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var62, var62), 7);
            int var65 = Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var10 * 1638, var4.Val), 15);
            var65 = Inlines.silk_DIV32(Inlines.silk_MUL(var65, var62), var62 + 64);
            var48 -= var65;
         }

         if (var48 > var47 && var49 > Inlines.silk_SMULBB(var10, var7) && SilkTables.silk_CB_lags_stage2[0][var40] <= 16) {
            var47 = var48;
            var46 = var49;
            var42 = var92;
            var39 = var40;
         }
      }

      if (var42 == -1) {
         Arrays.MemSet(var1, 0, var10);
         var4.Val = 0;
         var2.Val = 0;
         var3.Val = 0;
         return 1;
      }

      var4.Val = Inlines.silk_LSHIFT(Inlines.silk_DIV32_16(var46, var10), 2);
      Inlines.OpusAssert(var4.Val >= 0);
      if (var8 > 8) {
         var67.Val = 0;
         var68.Val = 0;
         SumSqrShift.silk_sum_sqr_shift(var67, var68, var0, var53);
         var27 = var67.Val;
         var28 = var68.Val;
         short[] var14;
         if (var28 <= 0) {
            var14 = var0;
         } else {
            short[] var130 = new short[var53];
            var28 = Inlines.silk_RSHIFT(var28, 1);

            for (int var84 = 0; var84 < var53; var84++) {
               var130[var84] = Inlines.silk_RSHIFT16(var0[var84], var28);
            }

            var14 = var130;
         }

         int var41 = var39;
         Inlines.OpusAssert(var42 == Inlines.silk_SAT16(var42));
         if (var8 == 12) {
            var42 = Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var42, 3), 1);
         } else if (var8 == 16) {
            var42 = Inlines.silk_LSHIFT(var42, 1);
         } else {
            var42 = Inlines.silk_SMULBB(var42, 3);
         }

         var42 = Inlines.silk_LIMIT_int(var42, var57, var58);
         int var43 = Inlines.silk_max_int(var42 - 2, var57);
         int var44 = Inlines.silk_min_int(var42 + 2, var58);
         int var45 = var42;
         var39 = 0;
         var46 = Integer.MIN_VALUE;

         for (int var87 = 0; var87 < var10; var87++) {
            var1[var87] = var42 + 2 * SilkTables.silk_CB_lags_stage2[var87][var41];
         }

         if (var10 == 4) {
            var61 = SilkTables.silk_nb_cbk_searchs_stage3[var9];
            var66 = SilkTables.silk_CB_lags_stage3;
         } else {
            var61 = 12;
            var66 = SilkTables.silk_CB_lags_stage3_10_ms;
         }

         PitchAnalysisCore.silk_pe_stage3_vals[] var51 = new PitchAnalysisCore.silk_pe_stage3_vals[var10 * var61];
         PitchAnalysisCore.silk_pe_stage3_vals[] var52 = new PitchAnalysisCore.silk_pe_stage3_vals[var10 * var61];

         for (int var70 = 0; var70 < var10 * var61; var70++) {
            var51[var70] = new PitchAnalysisCore.silk_pe_stage3_vals();
            var52[var70] = new PitchAnalysisCore.silk_pe_stage3_vals();
         }

         silk_P_Ana_calc_corr_st3(var52, var14, var43, var56, var10, var9);
         silk_P_Ana_calc_energy_st3(var51, var14, var43, var56, var10, var9);
         int var38 = 0;
         Inlines.OpusAssert(var42 == Inlines.silk_SAT16(var42));
         int var59 = Inlines.silk_DIV32_16(1638, var42);
         var23 = var14;
         var100 = 20 * var8;
         int var115 = Inlines.silk_ADD32(Inlines.silk_inner_prod_self(var23, var100, var10 * var56), 1);

         for (int var93 = var43; var93 <= var44; var93++) {
            for (int var95 = 0; var95 < var61; var95++) {
               int var104 = 0;
               var27 = var115;

               for (int var88 = 0; var88 < var10; var88++) {
                  var104 = Inlines.silk_ADD32(var104, Inlines.MatrixGet(var52, var88, var95, var61).Values[var38]);
                  var27 = Inlines.silk_ADD32(var27, Inlines.MatrixGet(var51, var88, var95, var61).Values[var38]);
                  Inlines.OpusAssert(var27 >= 0);
               }

               int var125;
               if (var104 > 0) {
                  var125 = Inlines.silk_DIV32_varQ(var104, var27, 14);
                  int var60 = 32767 - Inlines.silk_MUL(var59, var95);
                  Inlines.OpusAssert(var60 == Inlines.silk_SAT16(var60));
                  var125 = Inlines.silk_SMULWB(var125, var60);
               } else {
                  var125 = 0;
               }

               if (var125 > var46 && var93 + SilkTables.silk_CB_lags_stage3[0][var95] <= var58) {
                  var46 = var125;
                  var45 = var93;
                  var39 = var95;
               }
            }

            var38++;
         }

         for (int var89 = 0; var89 < var10; var89++) {
            var1[var89] = var45 + var66[var89][var39];
            var1[var89] = Inlines.silk_LIMIT(var1[var89], var57, 18 * var8);
         }

         var2.Val = (short)(var45 - var57);
         var3.Val = (byte)var39;
      } else {
         for (int var90 = 0; var90 < var10; var90++) {
            var1[var90] = var42 + var66[var90][var39];
            var1[var90] = Inlines.silk_LIMIT(var1[var90], 16, 144);
         }

         var2.Val = (short)(var42 - 16);
         var3.Val = (byte)var39;
      }

      Inlines.OpusAssert(var2.Val >= 0);
      return 0;
   }

   private static void silk_P_Ana_calc_corr_st3(PitchAnalysisCore.silk_pe_stage3_vals[] var0, short[] var1, int var2, int var3, int var4, int var5) {
      Inlines.OpusAssert(var5 >= 0);
      Inlines.OpusAssert(var5 <= 2);
      byte var13;
      byte[][] var18;
      byte[][] var19;
      if (var4 == 4) {
         var18 = SilkTables.silk_Lag_range_stage3[var5];
         var19 = SilkTables.silk_CB_lags_stage3;
         var13 = SilkTables.silk_nb_cbk_searchs_stage3[var5];
      } else {
         Inlines.OpusAssert(var4 == 2);
         var18 = SilkTables.silk_Lag_range_stage3_10_ms;
         var19 = SilkTables.silk_CB_lags_stage3_10_ms;
         var13 = 12;
      }

      int[] var16 = new int[22];
      int[] var17 = new int[22];
      int var6 = Inlines.silk_LSHIFT(var3, 2);

      for (int var9 = 0; var9 < var4; var9++) {
         int var10 = 0;
         byte var11 = var18[var9][0];
         byte var12 = var18[var9][1];
         Inlines.OpusAssert(var12 - var11 + 1 <= 22);
         CeltPitchXCorr.pitch_xcorr(var1, var6, var1, var6 - var2 - var12, var17, var3, var12 - var11 + 1);

         for (int var8 = var11; var8 <= var12; var8++) {
            Inlines.OpusAssert(var10 < 22);
            var16[var10] = var17[var12 - var8];
            var10++;
         }

         byte var14 = var18[var9][0];

         for (int var7 = 0; var7 < var13; var7++) {
            int var15 = var19[var9][var7] - var14;

            for (int var20 = 0; var20 < 5; var20++) {
               Inlines.OpusAssert(var15 + var20 < 22);
               Inlines.OpusAssert(var15 + var20 < var10);
               Inlines.MatrixGet(var0, var9, var7, var13).Values[var20] = var16[var15 + var20];
            }
         }

         var6 += var3;
      }
   }

   static void silk_P_Ana_calc_energy_st3(PitchAnalysisCore.silk_pe_stage3_vals[] var0, short[] var1, int var2, int var3, int var4, int var5) {
      Inlines.OpusAssert(var5 >= 0);
      Inlines.OpusAssert(var5 <= 2);
      byte var13;
      byte[][] var18;
      byte[][] var19;
      if (var4 == 4) {
         var18 = SilkTables.silk_Lag_range_stage3[var5];
         var19 = SilkTables.silk_CB_lags_stage3;
         var13 = SilkTables.silk_nb_cbk_searchs_stage3[var5];
      } else {
         Inlines.OpusAssert(var4 == 2);
         var18 = SilkTables.silk_Lag_range_stage3_10_ms;
         var19 = SilkTables.silk_CB_lags_stage3_10_ms;
         var13 = 12;
      }

      int[] var17 = new int[22];
      int var6 = Inlines.silk_LSHIFT(var3, 2);

      for (int var9 = 0; var9 < var4; var9++) {
         int var12 = 0;
         int var7 = var6 - (var2 + var18[var9][0]);
         int var8 = Inlines.silk_inner_prod_self(var1, var7, var3);
         Inlines.OpusAssert(var8 >= 0);
         var17[var12] = var8;
         var12++;
         int var16 = var18[var9][1] - var18[var9][0] + 1;

         for (int var10 = 1; var10 < var16; var10++) {
            int var20 = var8 - Inlines.silk_SMULBB(var1[var7 + var3 - var10], var1[var7 + var3 - var10]);
            Inlines.OpusAssert(var20 >= 0);
            var8 = Inlines.silk_ADD_SAT32(var20, Inlines.silk_SMULBB(var1[var7 - var10], var1[var7 - var10]));
            Inlines.OpusAssert(var8 >= 0);
            Inlines.OpusAssert(var12 < 22);
            var17[var12] = var8;
            var12++;
         }

         byte var14 = var18[var9][0];

         for (int var21 = 0; var21 < var13; var21++) {
            int var15 = var19[var9][var21] - var14;

            for (int var11 = 0; var11 < 5; var11++) {
               Inlines.OpusAssert(var15 + var11 < 22);
               Inlines.OpusAssert(var15 + var11 < var12);
               Inlines.MatrixGet(var0, var9, var21, var13).Values[var11] = var17[var15 + var11];
               Inlines.OpusAssert(Inlines.MatrixGet(var0, var9, var21, var13).Values[var11] >= 0);
            }
         }

         var6 += var3;
      }
   }

   public static class silk_pe_stage3_vals {
      public final int[] Values = new int[5];
   }
}
