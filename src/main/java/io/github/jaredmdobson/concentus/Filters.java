package io.github.jaredmdobson.concentus;

class Filters {
   private static final short A_fb1_20 = 10788;
   private static final short A_fb1_21 = -24290;
   private static final int QA = 24;
   private static final int A_LIMIT = 16773022;

   static void silk_warped_LPC_analysis_filter(int[] var0, int[] var1, short[] var2, int var3, short[] var4, int var5, short var6, int var7, int var8) {
      Inlines.OpusAssert((var8 & 1) == 0);

      for (int var9 = 0; var9 < var7; var9++) {
         int var13 = Inlines.silk_SMLAWB(var0[0], var0[1], var6);
         var0[0] = Inlines.silk_LSHIFT(var4[var5 + var9], 14);
         int var12 = Inlines.silk_SMLAWB(var0[1], var0[2] - var13, var6);
         var0[1] = var13;
         int var11 = Inlines.silk_RSHIFT(var8, 1);
         var11 = Inlines.silk_SMLAWB(var11, var13, var2[var3]);

         for (byte var10 = 2; var10 < var8; var10 += 2) {
            var13 = Inlines.silk_SMLAWB(var0[var10], var0[var10 + 1] - var12, var6);
            var0[var10] = var12;
            var11 = Inlines.silk_SMLAWB(var11, var12, var2[var3 + var10 - 1]);
            var12 = Inlines.silk_SMLAWB(var0[var10 + 1], var0[var10 + 2] - var13, var6);
            var0[var10 + 1] = var13;
            var11 = Inlines.silk_SMLAWB(var11, var13, var2[var3 + var10]);
         }

         var0[var8] = var12;
         var11 = Inlines.silk_SMLAWB(var11, var12, var2[var3 + var8 - 1]);
         var1[var9] = Inlines.silk_LSHIFT(var4[var5 + var9], 2) - Inlines.silk_RSHIFT_ROUND(var11, 9);
      }
   }

   static void silk_prefilter(SilkChannelEncoder var0, SilkEncoderControl var1, int[] var2, short[] var3, int var4) {
      SilkPrefilterState var5 = var0.sPrefilt;
      short[] var19 = new short[2];
      int var11 = var4;
      int var12 = 0;
      int var8 = var5.lagPrev;
      int[] var17 = new int[var0.subfr_length];
      int[] var18 = new int[var0.subfr_length];

      for (int var7 = 0; var7 < var0.nb_subfr; var7++) {
         if (var0.indices.signalType == 2) {
            var8 = var1.pitchL[var7];
         }

         int var13 = Inlines.silk_SMULWB(var1.HarmShapeGain_Q14[var7], 16384 - var1.HarmBoost_Q14[var7]);
         Inlines.OpusAssert(var13 >= 0);
         int var15 = Inlines.silk_RSHIFT(var13, 2);
         var15 |= Inlines.silk_LSHIFT(Inlines.silk_RSHIFT(var13, 1), 16);
         int var14 = var1.Tilt_Q14[var7];
         int var16 = var1.LF_shp_Q14[var7];
         int var10 = var7 * 16;
         silk_warped_LPC_analysis_filter(
            var5.sAR_shp, var18, var1.AR1_Q13, var10, var3, var11, (short)var0.warping_Q16, var0.subfr_length, var0.shapingLPCOrder
         );
         var19[0] = (short)Inlines.silk_RSHIFT_ROUND(var1.GainsPre_Q14[var7], 4);
         int var9 = Inlines.silk_SMLABB(3355443, var1.HarmBoost_Q14[var7], var13);
         var9 = Inlines.silk_SMLABB(var9, var1.coding_quality_Q14, 410);
         var9 = Inlines.silk_SMULWB(var9, -var1.GainsPre_Q14[var7]);
         var9 = Inlines.silk_RSHIFT_ROUND(var9, 14);
         var19[1] = (short)Inlines.silk_SAT16(var9);
         var17[0] = Inlines.silk_MLA(Inlines.silk_MUL(var18[0], var19[0]), var5.sHarmHP_Q2, var19[1]);

         for (int var6 = 1; var6 < var0.subfr_length; var6++) {
            var17[var6] = Inlines.silk_MLA(Inlines.silk_MUL(var18[var6], var19[0]), var18[var6 - 1], var19[1]);
         }

         var5.sHarmHP_Q2 = var18[var0.subfr_length - 1];
         silk_prefilt(var5, var17, var2, var12, var15, var14, var16, var8, var0.subfr_length);
         var11 += var0.subfr_length;
         var12 += var0.subfr_length;
      }

      var5.lagPrev = var1.pitchL[var0.nb_subfr - 1];
   }

   static void silk_prefilt(SilkPrefilterState var0, int[] var1, int[] var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      short[] var17 = var0.sLTP_shp;
      int var11 = var0.sLTP_shp_buf_idx;
      int var16 = var0.sLF_AR_shp_Q12;
      int var15 = var0.sLF_MA_shp_Q12;

      for (int var9 = 0; var9 < var8; var9++) {
         int var19;
         if (var7 > 0) {
            Inlines.OpusAssert(true);
            int var10 = var7 + var11;
            var19 = Inlines.silk_SMULBB(var17[var10 - 1 - 1 & 511], var4);
            var19 = Inlines.silk_SMLABT(var19, var17[var10 - 1 & 511], var4);
            var19 = Inlines.silk_SMLABB(var19, var17[var10 - 1 + 1 & 511], var4);
         } else {
            var19 = 0;
         }

         int var13 = Inlines.silk_SMULWB(var16, var5);
         int var14 = Inlines.silk_SMLAWB(Inlines.silk_SMULWT(var16, var6), var15, var6);
         var16 = Inlines.silk_SUB32(var1[var9], Inlines.silk_LSHIFT(var13, 2));
         var15 = Inlines.silk_SUB32(var16, Inlines.silk_LSHIFT(var14, 2));
         var11 = var11 - 1 & 511;
         var17[var11] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var15, 12));
         var2[var3 + var9] = Inlines.silk_RSHIFT_ROUND(Inlines.silk_SUB32(var15, var19), 9);
      }

      var0.sLF_AR_shp_Q12 = var16;
      var0.sLF_MA_shp_Q12 = var15;
      var0.sLTP_shp_buf_idx = var11;
   }

   static void silk_biquad_alt(short[] var0, int var1, int[] var2, int[] var3, int[] var4, short[] var5, int var6, int var7, int var8) {
      int var12 = -var3[0] & 16383;
      int var11 = Inlines.silk_RSHIFT(-var3[0], 14);
      int var14 = -var3[1] & 16383;
      int var13 = Inlines.silk_RSHIFT(-var3[1], 14);

      for (int var9 = 0; var9 < var7; var9++) {
         short var10 = var0[var1 + var9 * var8];
         int var15 = Inlines.silk_LSHIFT(Inlines.silk_SMLAWB(var4[0], var2[0], var10), 2);
         var4[0] = var4[1] + Inlines.silk_RSHIFT_ROUND(Inlines.silk_SMULWB(var15, var12), 14);
         var4[0] = Inlines.silk_SMLAWB(var4[0], var15, var11);
         var4[0] = Inlines.silk_SMLAWB(var4[0], var2[1], var10);
         var4[1] = Inlines.silk_RSHIFT_ROUND(Inlines.silk_SMULWB(var15, var14), 14);
         var4[1] = Inlines.silk_SMLAWB(var4[1], var15, var13);
         var4[1] = Inlines.silk_SMLAWB(var4[1], var2[2], var10);
         var5[var6 + var9 * var8] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT(var15 + 16384 - 1, 14));
      }
   }

   static void silk_biquad_alt(short[] var0, int var1, int[] var2, int[] var3, int[] var4, int var5, short[] var6, int var7, int var8, int var9) {
      int var13 = -var3[0] & 16383;
      int var12 = Inlines.silk_RSHIFT(-var3[0], 14);
      int var15 = -var3[1] & 16383;
      int var14 = Inlines.silk_RSHIFT(-var3[1], 14);

      for (int var10 = 0; var10 < var8; var10++) {
         int var17 = var5 + 1;
         short var11 = var0[var1 + var10 * var9];
         int var16 = Inlines.silk_LSHIFT(Inlines.silk_SMLAWB(var4[var5], var2[0], var11), 2);
         var4[var5] = var4[var17] + Inlines.silk_RSHIFT_ROUND(Inlines.silk_SMULWB(var16, var13), 14);
         var4[var5] = Inlines.silk_SMLAWB(var4[var5], var16, var12);
         var4[var5] = Inlines.silk_SMLAWB(var4[var5], var2[1], var11);
         var4[var17] = Inlines.silk_RSHIFT_ROUND(Inlines.silk_SMULWB(var16, var15), 14);
         var4[var17] = Inlines.silk_SMLAWB(var4[var17], var16, var14);
         var4[var17] = Inlines.silk_SMLAWB(var4[var17], var2[2], var11);
         var6[var7 + var10 * var9] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT(var16 + 16384 - 1, 14));
      }
   }

   static void silk_ana_filt_bank_1(short[] var0, int var1, int[] var2, short[] var3, short[] var4, int var5, int var6) {
      int var8 = Inlines.silk_RSHIFT(var6, 1);

      for (int var7 = 0; var7 < var8; var7++) {
         int var9 = Inlines.silk_LSHIFT(var0[var1 + 2 * var7], 10);
         int var11 = Inlines.silk_SUB32(var9, var2[0]);
         int var10 = Inlines.silk_SMLAWB(var11, var11, -24290);
         int var12 = Inlines.silk_ADD32(var2[0], var10);
         var2[0] = Inlines.silk_ADD32(var9, var10);
         var9 = Inlines.silk_LSHIFT(var0[var1 + 2 * var7 + 1], 10);
         var11 = Inlines.silk_SUB32(var9, var2[1]);
         var10 = Inlines.silk_SMULWB(var11, 10788);
         int var13 = Inlines.silk_ADD32(var2[1], var10);
         var2[1] = Inlines.silk_ADD32(var9, var10);
         var3[var7] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(Inlines.silk_ADD32(var13, var12), 11));
         var4[var5 + var7] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(Inlines.silk_SUB32(var13, var12), 11));
      }
   }

   static void silk_bwexpander_32(int[] var0, int var1, int var2) {
      int var4 = var2 - 65536;

      for (int var3 = 0; var3 < var1 - 1; var3++) {
         var0[var3] = Inlines.silk_SMULWW(var2, var0[var3]);
         var2 += Inlines.silk_RSHIFT_ROUND(Inlines.silk_MUL(var2, var4), 16);
      }

      var0[var1 - 1] = Inlines.silk_SMULWW(var2, var0[var1 - 1]);
   }

   static void silk_LP_interpolate_filter_taps(int[] var0, int[] var1, int var2, int var3) {
      if (var2 < 4) {
         if (var3 > 0) {
            if (var3 < 32768) {
               for (int var4 = 0; var4 < 3; var4++) {
                  var0[var4] = Inlines.silk_SMLAWB(
                     SilkTables.silk_Transition_LP_B_Q28[var2][var4],
                     SilkTables.silk_Transition_LP_B_Q28[var2 + 1][var4] - SilkTables.silk_Transition_LP_B_Q28[var2][var4],
                     var3
                  );
               }

               for (int var5 = 0; var5 < 2; var5++) {
                  var1[var5] = Inlines.silk_SMLAWB(
                     SilkTables.silk_Transition_LP_A_Q28[var2][var5],
                     SilkTables.silk_Transition_LP_A_Q28[var2 + 1][var5] - SilkTables.silk_Transition_LP_A_Q28[var2][var5],
                     var3
                  );
               }
            } else {
               Inlines.OpusAssert(var3 - 65536 == Inlines.silk_SAT16(var3 - 65536));

               for (int var6 = 0; var6 < 3; var6++) {
                  var0[var6] = Inlines.silk_SMLAWB(
                     SilkTables.silk_Transition_LP_B_Q28[var2 + 1][var6],
                     SilkTables.silk_Transition_LP_B_Q28[var2 + 1][var6] - SilkTables.silk_Transition_LP_B_Q28[var2][var6],
                     var3 - 65536
                  );
               }

               for (int var7 = 0; var7 < 2; var7++) {
                  var1[var7] = Inlines.silk_SMLAWB(
                     SilkTables.silk_Transition_LP_A_Q28[var2 + 1][var7],
                     SilkTables.silk_Transition_LP_A_Q28[var2 + 1][var7] - SilkTables.silk_Transition_LP_A_Q28[var2][var7],
                     var3 - 65536
                  );
               }
            }
         } else {
            System.arraycopy(SilkTables.silk_Transition_LP_B_Q28[var2], 0, var0, 0, 3);
            System.arraycopy(SilkTables.silk_Transition_LP_A_Q28[var2], 0, var1, 0, 2);
         }
      } else {
         System.arraycopy(SilkTables.silk_Transition_LP_B_Q28[4], 0, var0, 0, 3);
         System.arraycopy(SilkTables.silk_Transition_LP_A_Q28[4], 0, var1, 0, 2);
      }
   }

   static void silk_LPC_analysis_filter(short[] var0, int var1, short[] var2, int var3, short[] var4, int var5, int var6, int var7) {
      short[] var9 = new short[16];
      short[] var10 = new short[16];
      Inlines.OpusAssert(var7 >= 6);
      Inlines.OpusAssert((var7 & 1) == 0);
      Inlines.OpusAssert(var7 <= var6);
      Inlines.OpusAssert(var7 <= 16);

      for (int var8 = 0; var8 < var7; var8++) {
         var10[var8] = (short)(0 - var4[var5 + var8]);
      }

      for (int var11 = 0; var11 < var7; var11++) {
         var9[var11] = var2[var3 + var7 - var11 - 1];
      }

      Kernels.celt_fir(var2, var3 + var7, var10, var0, var1 + var7, var6 - var7, var7, var9);

      for (int var12 = var1; var12 < var1 + var7; var12++) {
         var0[var12] = 0;
      }
   }

   static int LPC_inverse_pred_gain_QA(int[][] var0, int var1) {
      int[] var11 = var0[var1 & 1];
      int var5 = 1073741824;

      for (int var2 = var1 - 1; var2 > 0; var2--) {
         if (var11[var2] > 16773022 || var11[var2] < -16773022) {
            return 0;
         }

         int var6 = 0 - Inlines.silk_LSHIFT(var11[var2], 7);
         int var7 = 1073741824 - Inlines.silk_SMMUL(var6, var6);
         Inlines.OpusAssert(var7 > 32768);
         Inlines.OpusAssert(var7 <= 1073741824);
         int var4 = 32 - Inlines.silk_CLZ32(Inlines.silk_abs(var7));
         int var8 = Inlines.silk_INVERSE32_varQ(var7, var4 + 30);
         var5 = Inlines.silk_LSHIFT(Inlines.silk_SMMUL(var5, var7), 2);
         Inlines.OpusAssert(var5 >= 0);
         Inlines.OpusAssert(var5 <= 1073741824);
         int[] var10 = var11;
         var11 = var0[var2 & 1];

         for (int var3 = 0; var3 < var2; var3++) {
            int var9 = var10[var3] - Inlines.MUL32_FRAC_Q(var10[var2 - var3 - 1], var6, 31);
            var11[var3] = Inlines.MUL32_FRAC_Q(var9, var8, var4);
         }
      }

      if (var11[0] <= 16773022 && var11[0] >= -16773022) {
         int var13 = 0 - Inlines.silk_LSHIFT(var11[0], 7);
         int var14 = 1073741824 - Inlines.silk_SMMUL(var13, var13);
         var5 = Inlines.silk_LSHIFT(Inlines.silk_SMMUL(var5, var14), 2);
         Inlines.OpusAssert(var5 >= 0);
         Inlines.OpusAssert(var5 <= 1073741824);
         return var5;
      } else {
         return 0;
      }
   }

   static int silk_LPC_inverse_pred_gain(short[] var0, int var1) {
      int[][] var3 = new int[][]{new int[var1], new int[var1]};
      short var5 = 0;
      int[] var4 = var3[var1 & 1];

      for (int var2 = 0; var2 < var1; var2++) {
         var5 += var0[var2];
         var4[var2] = Inlines.silk_LSHIFT32(var0[var2], 12);
      }

      return var5 >= 4096 ? 0 : LPC_inverse_pred_gain_QA(var3, var1);
   }
}
