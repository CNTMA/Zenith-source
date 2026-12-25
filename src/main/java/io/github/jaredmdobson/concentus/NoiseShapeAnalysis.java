package io.github.jaredmdobson.concentus;

class NoiseShapeAnalysis {
   static int warped_gain(int[] var0, int var1, int var2) {
      var1 = -var1;
      int var4 = var0[var2 - 1];

      for (int var3 = var2 - 2; var3 >= 0; var3--) {
         var4 = Inlines.silk_SMLAWB(var0[var3], var4, var1);
      }

      var4 = Inlines.silk_SMLAWB(16777216, var4, -var1);
      return Inlines.silk_INVERSE32_varQ(var4, 40);
   }

   static void limit_warped_coefs(int[] var0, int[] var1, int var2, int var3, int var4) {
      int var7 = 0;
      var2 = -var2;

      for (int var5 = var4 - 1; var5 > 0; var5--) {
         var0[var5 - 1] = Inlines.silk_SMLAWB(var0[var5 - 1], var0[var5], var2);
         var1[var5 - 1] = Inlines.silk_SMLAWB(var1[var5 - 1], var1[var5], var2);
      }

      var2 = -var2;
      int var13 = Inlines.silk_SMLAWB(65536, -var2, var2);
      int var14 = Inlines.silk_SMLAWB(16777216, var0[0], var2);
      int var11 = Inlines.silk_DIV32_varQ(var13, var14, 24);
      var14 = Inlines.silk_SMLAWB(16777216, var1[0], var2);
      int var12 = Inlines.silk_DIV32_varQ(var13, var14, 24);

      for (int var18 = 0; var18 < var4; var18++) {
         var0[var18] = Inlines.silk_SMULWW(var11, var0[var18]);
         var1[var18] = Inlines.silk_SMULWW(var12, var1[var18]);
      }

      for (int var6 = 0; var6 < 10; var6++) {
         int var9 = -1;

         for (int var19 = 0; var19 < var4; var19++) {
            int var8 = Inlines.silk_max(Inlines.silk_abs_int32(var0[var19]), Inlines.silk_abs_int32(var1[var19]));
            if (var8 > var9) {
               var9 = var8;
               var7 = var19;
            }
         }

         if (var9 <= var3) {
            return;
         }

         for (int var20 = 1; var20 < var4; var20++) {
            var0[var20 - 1] = Inlines.silk_SMLAWB(var0[var20 - 1], var0[var20], var2);
            var1[var20 - 1] = Inlines.silk_SMLAWB(var1[var20 - 1], var1[var20], var2);
         }

         var11 = Inlines.silk_INVERSE32_varQ(var11, 32);
         var12 = Inlines.silk_INVERSE32_varQ(var12, 32);

         for (int var21 = 0; var21 < var4; var21++) {
            var0[var21] = Inlines.silk_SMULWW(var11, var0[var21]);
            var1[var21] = Inlines.silk_SMULWW(var12, var1[var21]);
         }

         int var10 = 64881
            - Inlines.silk_DIV32_varQ(Inlines.silk_SMULWB(var9 - var3, Inlines.silk_SMLABB(819, 102, var6)), Inlines.silk_MUL(var9, var7 + 1), 22);
         BWExpander.silk_bwexpander_32(var0, var4, var10);
         BWExpander.silk_bwexpander_32(var1, var4, var10);
         var2 = -var2;

         for (int var22 = var4 - 1; var22 > 0; var22--) {
            var0[var22 - 1] = Inlines.silk_SMLAWB(var0[var22 - 1], var0[var22], var2);
            var1[var22 - 1] = Inlines.silk_SMLAWB(var1[var22 - 1], var1[var22], var2);
         }

         var2 = -var2;
         var13 = Inlines.silk_SMLAWB(65536, -var2, var2);
         var14 = Inlines.silk_SMLAWB(16777216, var0[0], var2);
         var11 = Inlines.silk_DIV32_varQ(var13, var14, 24);
         var14 = Inlines.silk_SMLAWB(16777216, var1[0], var2);
         var12 = Inlines.silk_DIV32_varQ(var13, var14, 24);

         for (int var23 = 0; var23 < var4; var23++) {
            var0[var23] = Inlines.silk_SMULWW(var11, var0[var23]);
            var1[var23] = Inlines.silk_SMULWW(var12, var1[var23]);
         }
      }

      Inlines.OpusAssert(false);
   }

   static void silk_noise_shape_analysis(SilkChannelEncoder var0, SilkEncoderControl var1, short[] var2, int var3, short[] var4, int var5) {
      SilkShapeState var6 = var0.sShape;
      int var13 = 0;
      int[] var31 = new int[17];
      int[] var32 = new int[16];
      int[] var33 = new int[16];
      int[] var34 = new int[16];
      int var37 = var5 - var0.la_shape;
      int var14 = var0.SNR_dB_Q7;
      var1.input_quality_Q14 = Inlines.silk_RSHIFT(var0.input_quality_bands_Q15[0] + var0.input_quality_bands_Q15[1], 2);
      var1.coding_quality_Q14 = Inlines.silk_RSHIFT(Sigmoid.silk_sigm_Q15(Inlines.silk_RSHIFT_ROUND(var14 - 2560, 4)), 1);
      if (var0.useCBR == 0) {
         int var30 = 256 - var0.speech_activity_Q8;
         var30 = Inlines.silk_SMULWB(Inlines.silk_LSHIFT(var30, 8), var30);
         var14 = Inlines.silk_SMLAWB(var14, Inlines.silk_SMULBB(-8, var30), Inlines.silk_SMULWB(16384 + var1.input_quality_Q14, var1.coding_quality_Q14));
      }

      if (var0.indices.signalType == 2) {
         var14 = Inlines.silk_SMLAWB(var14, 512, var0.LTPCorr_Q15);
      } else {
         var14 = Inlines.silk_SMLAWB(var14, Inlines.silk_SMLAWB(3072, -104858, var0.SNR_dB_Q7), 16384 - var1.input_quality_Q14);
      }

      if (var0.indices.signalType == 2) {
         var0.indices.quantOffsetType = 0;
         var1.sparseness_Q8 = 0;
      } else {
         int var9 = Inlines.silk_LSHIFT(var0.fs_kHz, 1);
         int var23 = 0;
         int var22 = 0;
         int var36 = var3;
         BoxedValueInt var38 = new BoxedValueInt(0);
         BoxedValueInt var39 = new BoxedValueInt(0);

         for (int var7 = 0; var7 < Inlines.silk_SMULBB(5, var0.nb_subfr) / 2; var7++) {
            SumSqrShift.silk_sum_sqr_shift(var38, var39, var2, var36, var9);
            int var19 = var38.Val;
            var13 = var39.Val;
            var19 += Inlines.silk_RSHIFT(var9, var13);
            int var21 = Inlines.silk_lin2log(var19);
            if (var7 > 0) {
               var23 += Inlines.silk_abs(var21 - var22);
            }

            var22 = var21;
            var36 += var9;
         }

         var1.sparseness_Q8 = Inlines.silk_RSHIFT(Sigmoid.silk_sigm_Q15(Inlines.silk_SMULWB(var23 - 640, 6554)), 7);
         if (var1.sparseness_Q8 > 192) {
            var0.indices.quantOffsetType = 0;
         } else {
            var0.indices.quantOffsetType = 1;
         }

         var14 = Inlines.silk_SMLAWB(var14, 65536, var1.sparseness_Q8 - 128);
      }

      int var29 = Inlines.silk_SMULWB(var1.predGain_Q16, 66);
      int var26;
      int var25 = var26 = Inlines.silk_DIV32_varQ(62259, Inlines.silk_SMLAWW(65536, var29, var29), 16);
      int var24 = Inlines.silk_SMULWB(65536 - Inlines.silk_SMULBB(3, var1.coding_quality_Q14), 655);
      var25 = Inlines.silk_SUB32(var25, var24);
      var26 = Inlines.silk_ADD32(var26, var24);
      var25 = Inlines.silk_DIV32_16(Inlines.silk_LSHIFT(var25, 14), Inlines.silk_RSHIFT(var26, 2));
      int var12;
      if (var0.warping_Q16 > 0) {
         var12 = Inlines.silk_SMLAWB(var0.warping_Q16, var1.coding_quality_Q14, 2621);
      } else {
         var12 = 0;
      }

      short[] var35 = new short[var0.shapeWinLength];

      for (int var42 = 0; var42 < var0.nb_subfr; var42++) {
         int var40 = var0.fs_kHz * 3;
         int var68 = Inlines.silk_RSHIFT(var0.shapeWinLength - var40, 1);
         ApplySineWindow.silk_apply_sine_window(var35, 0, var4, var37, 1, var68);
         int var65 = var68;
         System.arraycopy(var4, var37 + var65, var35, var65, var40);
         var65 += var40;
         ApplySineWindow.silk_apply_sine_window(var35, var65, var4, var37 + var65, 2, var68);
         var37 += var0.subfr_length;
         BoxedValueInt var41 = new BoxedValueInt(var13);
         if (var0.warping_Q16 > 0) {
            Autocorrelation.silk_warped_autocorrelation(var31, var41, var35, var12, var0.shapeWinLength, var0.shapingLPCOrder);
         } else {
            Autocorrelation.silk_autocorr(var31, var41, var35, var0.shapeWinLength, var0.shapingLPCOrder + 1);
         }

         var13 = var41.Val;
         var31[0] = Inlines.silk_ADD32(var31[0], Inlines.silk_max_32(Inlines.silk_SMULWB(Inlines.silk_RSHIFT(var31[0], 4), 52), 1));
         int var54 = Schur.silk_schur64(var32, var31, var0.shapingLPCOrder);
         Inlines.OpusAssert(var54 >= 0);
         K2A.silk_k2a_Q16(var34, var32, var0.shapingLPCOrder);
         int var10 = -var13;
         Inlines.OpusAssert(var10 >= -12);
         Inlines.OpusAssert(var10 <= 30);
         if ((var10 & 1) != 0) {
            var10--;
            var54 >>= 1;
         }

         int var18 = Inlines.silk_SQRT_APPROX(var54);
         var10 >>= 1;
         var1.Gains_Q16[var42] = Inlines.silk_LSHIFT_SAT32(var18, 16 - var10);
         if (var0.warping_Q16 > 0) {
            int var27 = warped_gain(var34, var12, var0.shapingLPCOrder);
            Inlines.OpusAssert(var1.Gains_Q16[var42] >= 0);
            if (Inlines.silk_SMULWW(Inlines.silk_RSHIFT_ROUND(var1.Gains_Q16[var42], 1), var27) >= 1073741823) {
               var1.Gains_Q16[var42] = Integer.MAX_VALUE;
            } else {
               var1.Gains_Q16[var42] = Inlines.silk_SMULWW(var1.Gains_Q16[var42], var27);
            }
         }

         BWExpander.silk_bwexpander_32(var34, var0.shapingLPCOrder, var26);
         System.arraycopy(var34, 0, var33, 0, var0.shapingLPCOrder);
         Inlines.OpusAssert(var25 <= 65536);
         BWExpander.silk_bwexpander_32(var33, var0.shapingLPCOrder, var25);
         int var20 = LPCInversePredGain.silk_LPC_inverse_pred_gain_Q24(var34, var0.shapingLPCOrder);
         var54 = LPCInversePredGain.silk_LPC_inverse_pred_gain_Q24(var33, var0.shapingLPCOrder);
         var20 = Inlines.silk_LSHIFT32(Inlines.silk_SMULWB(var20, 22938), 1);
         var1.GainsPre_Q14[var42] = 4915 + Inlines.silk_DIV32_varQ(var20, var54, 14);
         limit_warped_coefs(var34, var33, var12, 67092088, var0.shapingLPCOrder);

         for (int var8 = 0; var8 < var0.shapingLPCOrder; var8++) {
            var1.AR1_Q13[var42 * 16 + var8] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var33[var8], 11));
            var1.AR2_Q13[var42 * 16 + var8] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var34[var8], 11));
         }
      }

      int var60 = Inlines.silk_log2lin(-Inlines.silk_SMLAWB(-2048, var14, 10486));
      int var28 = Inlines.silk_log2lin(Inlines.silk_SMLAWB(2048, 256, 10486));
      Inlines.OpusAssert(var60 > 0);

      for (int var43 = 0; var43 < var0.nb_subfr; var43++) {
         var1.Gains_Q16[var43] = Inlines.silk_SMULWW(var1.Gains_Q16[var43], var60);
         Inlines.OpusAssert(var1.Gains_Q16[var43] >= 0);
         var1.Gains_Q16[var43] = Inlines.silk_ADD_POS_SAT32(var1.Gains_Q16[var43], var28);
      }

      var60 = 65536 + Inlines.silk_RSHIFT_ROUND(Inlines.silk_MLA(3355443, var1.coding_quality_Q14, 410), 10);

      for (int var44 = 0; var44 < var0.nb_subfr; var44++) {
         var1.GainsPre_Q14[var44] = Inlines.silk_SMULWB(var60, var1.GainsPre_Q14[var44]);
      }

      var29 = Inlines.silk_MUL(64, Inlines.silk_SMLAWB(4096, 4096, var0.input_quality_bands_Q15[0] - 32768));
      var29 = Inlines.silk_RSHIFT(Inlines.silk_MUL(var29, var0.speech_activity_Q8), 8);
      int var17;
      if (var0.indices.signalType == 2) {
         int var67 = Inlines.silk_DIV32_16(3277, var0.fs_kHz);

         for (int var45 = 0; var45 < var0.nb_subfr; var45++) {
            int var11 = var67 + Inlines.silk_DIV32_16(49152, var1.pitchL[var45]);
            var1.LF_shp_Q14[var45] = Inlines.silk_LSHIFT(16384 - var11 - Inlines.silk_SMULWB(var29, var11), 16);
            var1.LF_shp_Q14[var45] = var1.LF_shp_Q14[var45] | var11 - 16384 & 65535;
         }

         Inlines.OpusAssert(true);
         var17 = -16384 - Inlines.silk_SMULWB(49152, Inlines.silk_SMULWB(5872026, var0.speech_activity_Q8));
      } else {
         int var49 = Inlines.silk_DIV32_16(21299, var0.fs_kHz);
         var1.LF_shp_Q14[0] = Inlines.silk_LSHIFT(16384 - var49 - Inlines.silk_SMULWB(var29, Inlines.silk_SMULWB(39322, var49)), 16);
         var1.LF_shp_Q14[0] = var1.LF_shp_Q14[0] | var49 - 16384 & 65535;

         for (int var46 = 1; var46 < var0.nb_subfr; var46++) {
            var1.LF_shp_Q14[var46] = var1.LF_shp_Q14[0];
         }

         var17 = -16384;
      }

      int var15 = Inlines.silk_SMULWB(Inlines.silk_SMULWB(131072 - Inlines.silk_LSHIFT(var1.coding_quality_Q14, 3), var0.LTPCorr_Q15), 6554);
      var15 = Inlines.silk_SMLAWB(var15, 65536 - Inlines.silk_LSHIFT(var1.input_quality_Q14, 2), 6554);
      int var52;
      if (var0.indices.signalType == 2) {
         var52 = Inlines.silk_SMLAWB(
            19661, 65536 - Inlines.silk_SMULWB(262144 - Inlines.silk_LSHIFT(var1.coding_quality_Q14, 4), var1.input_quality_Q14), 13107
         );
         var52 = Inlines.silk_SMULWB(Inlines.silk_LSHIFT(var52, 1), Inlines.silk_SQRT_APPROX(Inlines.silk_LSHIFT(var0.LTPCorr_Q15, 15)));
      } else {
         var52 = 0;
      }

      for (int var47 = 0; var47 < 4; var47++) {
         var6.HarmBoost_smth_Q16 = Inlines.silk_SMLAWB(var6.HarmBoost_smth_Q16, var15 - var6.HarmBoost_smth_Q16, 26214);
         var6.HarmShapeGain_smth_Q16 = Inlines.silk_SMLAWB(var6.HarmShapeGain_smth_Q16, var52 - var6.HarmShapeGain_smth_Q16, 26214);
         var6.Tilt_smth_Q16 = Inlines.silk_SMLAWB(var6.Tilt_smth_Q16, var17 - var6.Tilt_smth_Q16, 26214);
         var1.HarmBoost_Q14[var47] = Inlines.silk_RSHIFT_ROUND(var6.HarmBoost_smth_Q16, 2);
         var1.HarmShapeGain_Q14[var47] = Inlines.silk_RSHIFT_ROUND(var6.HarmShapeGain_smth_Q16, 2);
         var1.Tilt_Q14[var47] = Inlines.silk_RSHIFT_ROUND(var6.Tilt_smth_Q16, 2);
      }
   }
}
