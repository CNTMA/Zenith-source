package io.github.jaredmdobson.concentus;

class ProcessGains {
   static void silk_process_gains(SilkChannelEncoder var0, SilkEncoderControl var1, int var2) {
      SilkShapeState var3 = var0.sShape;
      if (var0.indices.signalType == 2) {
         int var5 = 0 - Sigmoid.silk_sigm_Q15(Inlines.silk_RSHIFT_ROUND(var1.LTPredCodGain_Q7 - 1536, 4));

         for (int var4 = 0; var4 < var0.nb_subfr; var4++) {
            var1.Gains_Q16[var4] = Inlines.silk_SMLAWB(var1.Gains_Q16[var4], var1.Gains_Q16[var4], var5);
         }
      }

      int var6 = Inlines.silk_DIV32_16(Inlines.silk_log2lin(Inlines.silk_SMULWB(8894 - var0.SNR_dB_Q7, 21627)), var0.subfr_length);

      for (int var13 = 0; var13 < var0.nb_subfr; var13++) {
         int var9 = var1.ResNrg[var13];
         int var10 = Inlines.silk_SMULWW(var9, var6);
         if (var1.ResNrgQ[var13] > 0) {
            var10 = Inlines.silk_RSHIFT_ROUND(var10, var1.ResNrgQ[var13]);
         } else if (var10 >= Inlines.silk_RSHIFT(Integer.MAX_VALUE, -var1.ResNrgQ[var13])) {
            var10 = Integer.MAX_VALUE;
         } else {
            var10 = Inlines.silk_LSHIFT(var10, -var1.ResNrgQ[var13]);
         }

         int var7 = var1.Gains_Q16[var13];
         int var8 = Inlines.silk_ADD_SAT32(var10, Inlines.silk_SMMUL(var7, var7));
         if (var8 < 32767) {
            var8 = Inlines.silk_SMLAWW(Inlines.silk_LSHIFT(var10, 16), var7, var7);
            Inlines.OpusAssert(var8 > 0);
            var7 = Inlines.silk_SQRT_APPROX(var8);
            var7 = Inlines.silk_min(var7, 8388607);
            var1.Gains_Q16[var13] = Inlines.silk_LSHIFT_SAT32(var7, 8);
         } else {
            var7 = Inlines.silk_SQRT_APPROX(var8);
            var7 = Inlines.silk_min(var7, 32767);
            var1.Gains_Q16[var13] = Inlines.silk_LSHIFT_SAT32(var7, 16);
         }
      }

      System.arraycopy(var1.Gains_Q16, 0, var1.GainsUnq_Q16, 0, var0.nb_subfr);
      var1.lastGainIndexPrev = var3.LastGainIndex;
      BoxedValueByte var12 = new BoxedValueByte(var3.LastGainIndex);
      GainQuantization.silk_gains_quant(var0.indices.GainsIndices, var1.Gains_Q16, var12, var2 == 2 ? 1 : 0, var0.nb_subfr);
      var3.LastGainIndex = var12.Val;
      if (var0.indices.signalType == 2) {
         if (var1.LTPredCodGain_Q7 + Inlines.silk_RSHIFT(var0.input_tilt_Q15, 8) > 128) {
            var0.indices.quantOffsetType = 0;
         } else {
            var0.indices.quantOffsetType = 1;
         }
      }

      short var11 = SilkTables.silk_Quantization_Offsets_Q10[var0.indices.signalType >> 1][var0.indices.quantOffsetType];
      var1.Lambda_Q10 = 1229
         + Inlines.silk_SMULBB(-50, var0.nStatesDelayedDecision)
         + Inlines.silk_SMULWB(-52428, var0.speech_activity_Q8)
         + Inlines.silk_SMULWB(-409, var1.input_quality_Q14)
         + Inlines.silk_SMULWB(-818, var1.coding_quality_Q14)
         + Inlines.silk_SMULWB(52429, var11);
      Inlines.OpusAssert(var1.Lambda_Q10 > 0);
      Inlines.OpusAssert(var1.Lambda_Q10 < 2048);
   }
}
