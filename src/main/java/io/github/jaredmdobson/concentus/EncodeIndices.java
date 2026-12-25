package io.github.jaredmdobson.concentus;

class EncodeIndices {
   static void silk_encode_indices(SilkChannelEncoder var0, EntropyCoder var1, int var2, int var3, int var4) {
      short[] var10 = new short[16];
      short[] var11 = new short[16];
      SideInfoIndices var12;
      if (var3 != 0) {
         var12 = var0.indices_LBRR[var2];
      } else {
         var12 = var0.indices;
      }

      int var7 = 2 * var12.signalType + var12.quantOffsetType;
      Inlines.OpusAssert(var7 >= 0 && var7 < 6);
      Inlines.OpusAssert(var3 == 0 || var7 >= 2);
      if (var3 == 0 && var7 < 2) {
         var1.enc_icdf(var7, SilkTables.silk_type_offset_no_VAD_iCDF, 8);
      } else {
         var1.enc_icdf(var7 - 2, SilkTables.silk_type_offset_VAD_iCDF, 8);
      }

      if (var4 == 2) {
         Inlines.OpusAssert(var12.GainsIndices[0] >= 0 && var12.GainsIndices[0] < 41);
         var1.enc_icdf(var12.GainsIndices[0], SilkTables.silk_delta_gain_iCDF, 8);
      } else {
         Inlines.OpusAssert(var12.GainsIndices[0] >= 0 && var12.GainsIndices[0] < 64);
         var1.enc_icdf(Inlines.silk_RSHIFT(var12.GainsIndices[0], 3), SilkTables.silk_gain_iCDF[var12.signalType], 8);
         var1.enc_icdf(var12.GainsIndices[0] & 7, SilkTables.silk_uniform8_iCDF, 8);
      }

      for (int var5 = 1; var5 < var0.nb_subfr; var5++) {
         Inlines.OpusAssert(var12.GainsIndices[var5] >= 0 && var12.GainsIndices[var5] < 41);
         var1.enc_icdf(var12.GainsIndices[var5], SilkTables.silk_delta_gain_iCDF, 8);
      }

      var1.enc_icdf(var12.NLSFIndices[0], var0.psNLSF_CB.CB1_iCDF, (var12.signalType >> 1) * var0.psNLSF_CB.nVectors, 8);
      NLSF.silk_NLSF_unpack(var10, var11, var0.psNLSF_CB, var12.NLSFIndices[0]);
      Inlines.OpusAssert(var0.psNLSF_CB.order == var0.predictLPCOrder);

      for (int var15 = 0; var15 < var0.psNLSF_CB.order; var15++) {
         if (var12.NLSFIndices[var15 + 1] >= 4) {
            var1.enc_icdf(8, var0.psNLSF_CB.ec_iCDF, var10[var15], 8);
            var1.enc_icdf(var12.NLSFIndices[var15 + 1] - 4, SilkTables.silk_NLSF_EXT_iCDF, 8);
         } else if (var12.NLSFIndices[var15 + 1] <= -4) {
            var1.enc_icdf(0, var0.psNLSF_CB.ec_iCDF, var10[var15], 8);
            var1.enc_icdf(-var12.NLSFIndices[var15 + 1] - 4, SilkTables.silk_NLSF_EXT_iCDF, 8);
         } else {
            var1.enc_icdf(var12.NLSFIndices[var15 + 1] + 4, var0.psNLSF_CB.ec_iCDF, var10[var15], 8);
         }
      }

      if (var0.nb_subfr == 4) {
         Inlines.OpusAssert(var12.NLSFInterpCoef_Q2 >= 0 && var12.NLSFInterpCoef_Q2 < 5);
         var1.enc_icdf(var12.NLSFInterpCoef_Q2, SilkTables.silk_NLSF_interpolation_factor_iCDF, 8);
      }

      if (var12.signalType == 2) {
         boolean var8 = true;
         if (var4 == 2 && var0.ec_prevSignalType == 2) {
            int var9 = var12.lagIndex - var0.ec_prevLagIndex;
            if (var9 >= -8 && var9 <= 11) {
               var9 += 9;
               var8 = false;
            } else {
               var9 = 0;
            }

            Inlines.OpusAssert(var9 >= 0 && var9 < 21);
            var1.enc_icdf(var9, SilkTables.silk_pitch_delta_iCDF, 8);
         }

         if (var8) {
            int var13 = Inlines.silk_DIV32_16(var12.lagIndex, Inlines.silk_RSHIFT(var0.fs_kHz, 1));
            int var14 = var12.lagIndex - Inlines.silk_SMULBB(var13, Inlines.silk_RSHIFT(var0.fs_kHz, 1));
            Inlines.OpusAssert(var14 < var0.fs_kHz / 2);
            Inlines.OpusAssert(var13 < 32);
            var1.enc_icdf(var13, SilkTables.silk_pitch_lag_iCDF, 8);
            var1.enc_icdf(var14, var0.pitch_lag_low_bits_iCDF, 8);
         }

         var0.ec_prevLagIndex = var12.lagIndex;
         Inlines.OpusAssert(var12.contourIndex >= 0);
         Inlines.OpusAssert(
            var12.contourIndex < 34 && var0.fs_kHz > 8 && var0.nb_subfr == 4
               || var12.contourIndex < 11 && var0.fs_kHz == 8 && var0.nb_subfr == 4
               || var12.contourIndex < 12 && var0.fs_kHz > 8 && var0.nb_subfr == 2
               || var12.contourIndex < 3 && var0.fs_kHz == 8 && var0.nb_subfr == 2
         );
         var1.enc_icdf(var12.contourIndex, var0.pitch_contour_iCDF, 8);
         Inlines.OpusAssert(var12.PERIndex >= 0 && var12.PERIndex < 3);
         var1.enc_icdf(var12.PERIndex, SilkTables.silk_LTP_per_index_iCDF, 8);

         for (int var6 = 0; var6 < var0.nb_subfr; var6++) {
            Inlines.OpusAssert(var12.LTPIndex[var6] >= 0 && var12.LTPIndex[var6] < 8 << var12.PERIndex);
            var1.enc_icdf(var12.LTPIndex[var6], SilkTables.silk_LTP_gain_iCDF_ptrs[var12.PERIndex], 8);
         }

         if (var4 == 0) {
            Inlines.OpusAssert(var12.LTP_scaleIndex >= 0 && var12.LTP_scaleIndex < 3);
            var1.enc_icdf(var12.LTP_scaleIndex, SilkTables.silk_LTPscale_iCDF, 8);
         }

         Inlines.OpusAssert(var4 == 0 || var12.LTP_scaleIndex == 0);
      }

      var0.ec_prevSignalType = var12.signalType;
      Inlines.OpusAssert(var12.Seed >= 0 && var12.Seed < 4);
      var1.enc_icdf(var12.Seed, SilkTables.silk_uniform4_iCDF, 8);
   }
}
