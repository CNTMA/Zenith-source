package io.github.jaredmdobson.concentus;

class FindPitchLags {
   static void silk_find_pitch_lags(SilkChannelEncoder var0, SilkEncoderControl var1, short[] var2, short[] var3, int var4) {
      int[] var14 = new int[17];
      short[] var15 = new short[16];
      int[] var16 = new int[16];
      short[] var17 = new short[16];
      int var5 = var0.la_pitch + var0.frame_length + var0.ltp_mem_length;
      Inlines.OpusAssert(var5 >= var0.pitch_LPC_win_length);
      int var10 = var4 - var0.ltp_mem_length;
      short[] var12 = new short[var0.pitch_LPC_win_length];
      int var11 = var10 + var5 - var0.pitch_LPC_win_length;
      int var13 = 0;
      ApplySineWindow.silk_apply_sine_window(var12, var13, var3, var11, 1, var0.la_pitch);
      var13 += var0.la_pitch;
      var11 += var0.la_pitch;
      System.arraycopy(var3, var11, var12, var13, var0.pitch_LPC_win_length - Inlines.silk_LSHIFT(var0.la_pitch, 1));
      var13 += var0.pitch_LPC_win_length - Inlines.silk_LSHIFT(var0.la_pitch, 1);
      var11 += var0.pitch_LPC_win_length - Inlines.silk_LSHIFT(var0.la_pitch, 1);
      ApplySineWindow.silk_apply_sine_window(var12, var13, var3, var11, 2, var0.la_pitch);
      BoxedValueInt var18 = new BoxedValueInt(0);
      Autocorrelation.silk_autocorr(var14, var18, var12, var0.pitch_LPC_win_length, var0.pitchEstimationLPCOrder + 1);
      int var7 = var18.Val;
      var14[0] = Inlines.silk_SMLAWB(var14[0], var14[0], 66) + 1;
      int var9 = Schur.silk_schur(var15, var14, var0.pitchEstimationLPCOrder);
      var1.predGain_Q16 = Inlines.silk_DIV32_varQ(var14[0], Inlines.silk_max_int(var9, 1), 16);
      K2A.silk_k2a(var16, var15, var0.pitchEstimationLPCOrder);

      for (int var6 = 0; var6 < var0.pitchEstimationLPCOrder; var6++) {
         var17[var6] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT(var16[var6], 12));
      }

      BWExpander.silk_bwexpander(var17, var0.pitchEstimationLPCOrder, 64881);
      Filters.silk_LPC_analysis_filter(var2, 0, var3, var10, var17, 0, var5, var0.pitchEstimationLPCOrder);
      if (var0.indices.signalType != 0 && var0.first_frame_after_reset == 0) {
         int var8 = 4915;
         var8 = Inlines.silk_SMLABB(var8, -32, var0.pitchEstimationLPCOrder);
         var8 = Inlines.silk_SMLAWB(var8, -209714, var0.speech_activity_Q8);
         var8 = Inlines.silk_SMLABB(var8, -1228, Inlines.silk_RSHIFT(var0.prevSignalType, 1));
         var8 = Inlines.silk_SMLAWB(var8, -1637, var0.input_tilt_Q15);
         var8 = Inlines.silk_SAT16(var8);
         BoxedValueShort var19 = new BoxedValueShort(var0.indices.lagIndex);
         BoxedValueByte var20 = new BoxedValueByte(var0.indices.contourIndex);
         BoxedValueInt var21 = new BoxedValueInt(var0.LTPCorr_Q15);
         if (PitchAnalysisCore.silk_pitch_analysis_core(
               var2,
               var1.pitchL,
               var19,
               var20,
               var21,
               var0.prevLag,
               var0.pitchEstimationThreshold_Q16,
               var8,
               var0.fs_kHz,
               var0.pitchEstimationComplexity,
               var0.nb_subfr
            )
            == 0) {
            var0.indices.signalType = 2;
         } else {
            var0.indices.signalType = 1;
         }

         var0.indices.lagIndex = var19.Val;
         var0.indices.contourIndex = var20.Val;
         var0.LTPCorr_Q15 = var21.Val;
      } else {
         Arrays.MemSet(var1.pitchL, 0, 4);
         var0.indices.lagIndex = 0;
         var0.indices.contourIndex = 0;
         var0.LTPCorr_Q15 = 0;
      }
   }
}
