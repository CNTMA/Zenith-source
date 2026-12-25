package io.github.jaredmdobson.concentus;

class DecodeParameters {
   static void silk_decode_parameters(SilkChannelDecoder var0, SilkDecoderControl var1, int var2) {
      short[] var6 = new short[var0.LPC_order];
      short[] var7 = new short[var0.LPC_order];
      BoxedValueByte var9 = new BoxedValueByte(var0.LastGainIndex);
      GainQuantization.silk_gains_dequant(var1.Gains_Q16, var0.indices.GainsIndices, var9, var2 == 2 ? 1 : 0, var0.nb_subfr);
      var0.LastGainIndex = var9.Val;
      NLSF.silk_NLSF_decode(var6, var0.indices.NLSFIndices, var0.psNLSF_CB);
      NLSF.silk_NLSF2A(var1.PredCoef_Q12[1], var6, var0.LPC_order);
      if (var0.first_frame_after_reset == 1) {
         var0.indices.NLSFInterpCoef_Q2 = 4;
      }

      if (var0.indices.NLSFInterpCoef_Q2 < 4) {
         for (int var3 = 0; var3 < var0.LPC_order; var3++) {
            var7[var3] = (short)(
               var0.prevNLSF_Q15[var3] + Inlines.silk_RSHIFT(Inlines.silk_MUL(var0.indices.NLSFInterpCoef_Q2, var6[var3] - var0.prevNLSF_Q15[var3]), 2)
            );
         }

         NLSF.silk_NLSF2A(var1.PredCoef_Q12[0], var7, var0.LPC_order);
      } else {
         System.arraycopy(var1.PredCoef_Q12[1], 0, var1.PredCoef_Q12[0], 0, var0.LPC_order);
      }

      System.arraycopy(var6, 0, var0.prevNLSF_Q15, 0, var0.LPC_order);
      if (var0.lossCnt != 0) {
         BWExpander.silk_bwexpander(var1.PredCoef_Q12[0], var0.LPC_order, 63570);
         BWExpander.silk_bwexpander(var1.PredCoef_Q12[1], var0.LPC_order, 63570);
      }

      if (var0.indices.signalType == 2) {
         DecodePitch.silk_decode_pitch(var0.indices.lagIndex, var0.indices.contourIndex, var1.pitchL, var0.fs_kHz, var0.nb_subfr);
         byte[][] var8 = SilkTables.silk_LTP_vq_ptrs_Q7[var0.indices.PERIndex];

         for (int var4 = 0; var4 < var0.nb_subfr; var4++) {
            byte var5 = var0.indices.LTPIndex[var4];

            for (int var10 = 0; var10 < 5; var10++) {
               var1.LTPCoef_Q14[var4 * 5 + var10] = (short)Inlines.silk_LSHIFT(var8[var5][var10], 7);
            }
         }

         byte var11 = var0.indices.LTP_scaleIndex;
         var1.LTP_scale_Q14 = SilkTables.silk_LTPScales_table_Q14[var11];
      } else {
         Arrays.MemSet(var1.pitchL, 0, var0.nb_subfr);
         Arrays.MemSet(var1.LTPCoef_Q14, (short)0, 5 * var0.nb_subfr);
         var0.indices.PERIndex = 0;
         var1.LTP_scale_Q14 = 0;
      }
   }
}
