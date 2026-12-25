package io.github.jaredmdobson.concentus;

class FindPredCoefs {
   static void silk_find_pred_coefs(SilkChannelEncoder var0, SilkEncoderControl var1, short[] var2, short[] var3, int var4, int var5) {
      int[] var7 = new int[4];
      int[] var8 = new int[4];
      int[] var9 = new int[4];
      short[] var10 = new short[16];
      int[] var17 = new int[4];
      int var15 = 33554431;

      for (int var6 = 0; var6 < var0.nb_subfr; var6++) {
         var15 = Inlines.silk_min(var15, var1.Gains_Q16[var6]);
      }

      for (int var22 = 0; var22 < var0.nb_subfr; var22++) {
         Inlines.OpusAssert(var1.Gains_Q16[var22] > 0);
         var7[var22] = Inlines.silk_DIV32_varQ(var15, var1.Gains_Q16[var22], 14);
         var7[var22] = Inlines.silk_max(var7[var22], 363);
         Inlines.OpusAssert(var7[var22] == Inlines.silk_SAT16(var7[var22]));
         int var14 = Inlines.silk_SMULWB(var7[var22], var7[var22]);
         var9[var22] = Inlines.silk_RSHIFT(var14, 1);
         var8[var22] = Inlines.silk_DIV32(65536, var7[var22]);
      }

      short[] var13 = new short[var0.nb_subfr * var0.predictLPCOrder + var0.frame_length];
      if (var0.indices.signalType == 2) {
         Inlines.OpusAssert(var0.ltp_mem_length - var0.predictLPCOrder >= var1.pitchL[0] + 2);
         int[] var18 = new int[var0.nb_subfr * 5 * 5];
         BoxedValueInt var19 = new BoxedValueInt(var1.LTPredCodGain_Q7);
         FindLTP.silk_find_LTP(var1.LTPCoef_Q14, var18, var19, var2, var1.pitchL, var9, var0.subfr_length, var0.nb_subfr, var0.ltp_mem_length, var17);
         var1.LTPredCodGain_Q7 = var19.Val;
         BoxedValueByte var20 = new BoxedValueByte(var0.indices.PERIndex);
         BoxedValueInt var21 = new BoxedValueInt(var0.sum_log_gain_Q7);
         QuantizeLTPGains.silk_quant_LTP_gains(
            var1.LTPCoef_Q14, var0.indices.LTPIndex, var20, var21, var18, var0.mu_LTP_Q9, var0.LTPQuantLowComplexity, var0.nb_subfr
         );
         var0.indices.PERIndex = var20.Val;
         var0.sum_log_gain_Q7 = var21.Val;
         LTPScaleControl.silk_LTP_scale_ctrl(var0, var1, var5);
         LTPAnalysisFilter.silk_LTP_analysis_filter(
            var13, var3, var4 - var0.predictLPCOrder, var1.LTPCoef_Q14, var1.pitchL, var7, var0.subfr_length, var0.nb_subfr, var0.predictLPCOrder
         );
      } else {
         int var11 = var4 - var0.predictLPCOrder;
         int var12 = 0;

         for (int var23 = 0; var23 < var0.nb_subfr; var23++) {
            Inlines.silk_scale_copy_vector16(var13, var12, var3, var11, var7[var23], var0.subfr_length + var0.predictLPCOrder);
            var12 += var0.subfr_length + var0.predictLPCOrder;
            var11 += var0.subfr_length;
         }

         Arrays.MemSet(var1.LTPCoef_Q14, (short)0, var0.nb_subfr * 5);
         var1.LTPredCodGain_Q7 = 0;
         var0.sum_log_gain_Q7 = 0;
      }

      int var16;
      if (var0.first_frame_after_reset != 0) {
         var16 = 10737418;
      } else {
         var16 = Inlines.silk_log2lin(Inlines.silk_SMLAWB(2048, var1.LTPredCodGain_Q7, 21845));
         var16 = Inlines.silk_DIV32_varQ(var16, Inlines.silk_SMULWW(10000, Inlines.silk_SMLAWB(65536, 196608, var1.coding_quality_Q14)), 14);
      }

      FindLPC.silk_find_LPC(var0, var10, var13, var16);
      NLSF.silk_process_NLSFs(var0, var1.PredCoef_Q12, var10, var0.prev_NLSFq_Q15);
      ResidualEnergy.silk_residual_energy(var1.ResNrg, var1.ResNrgQ, var13, var1.PredCoef_Q12, var8, var0.subfr_length, var0.nb_subfr, var0.predictLPCOrder);
      System.arraycopy(var10, 0, var0.prev_NLSFq_Q15, 0, 16);
   }
}
