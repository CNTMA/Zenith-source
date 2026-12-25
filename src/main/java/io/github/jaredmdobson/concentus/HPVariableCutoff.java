package io.github.jaredmdobson.concentus;

class HPVariableCutoff {
   static void silk_HP_variable_cutoff(SilkChannelEncoder[] var0) {
      SilkChannelEncoder var5 = var0[0];
      if (var5.prevSignalType == 2) {
         int var2 = Inlines.silk_DIV32_16(Inlines.silk_LSHIFT(Inlines.silk_MUL(var5.fs_kHz, 1000), 16), var5.prevLag);
         int var3 = Inlines.silk_lin2log(var2) - 2048;
         int var1 = var5.input_quality_bands_Q15[0];
         var3 = Inlines.silk_SMLAWB(var3, Inlines.silk_SMULWB(Inlines.silk_LSHIFT(-var1, 2), var1), var3 - (Inlines.silk_lin2log(3932160) - 2048));
         int var4 = var3 - Inlines.silk_RSHIFT(var5.variable_HP_smth1_Q15, 8);
         if (var4 < 0) {
            var4 = Inlines.silk_MUL(var4, 3);
         }

         var4 = Inlines.silk_LIMIT_32(var4, -51, 51);
         var5.variable_HP_smth1_Q15 = Inlines.silk_SMLAWB(var5.variable_HP_smth1_Q15, Inlines.silk_SMULBB(var5.speech_activity_Q8, var4), 6554);
         var5.variable_HP_smth1_Q15 = Inlines.silk_LIMIT_32(
            var5.variable_HP_smth1_Q15, Inlines.silk_LSHIFT(Inlines.silk_lin2log(60), 8), Inlines.silk_LSHIFT(Inlines.silk_lin2log(100), 8)
         );
      }
   }
}
