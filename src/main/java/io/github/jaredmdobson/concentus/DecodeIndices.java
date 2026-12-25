package io.github.jaredmdobson.concentus;

class DecodeIndices {
   static void silk_decode_indices(SilkChannelDecoder var0, EntropyCoder var1, int var2, int var3, int var4) {
      short[] var10 = new short[var0.LPC_order];
      short[] var11 = new short[var0.LPC_order];
      int var7;
      if (var3 == 0 && var0.VAD_flags[var2] == 0) {
         var7 = var1.dec_icdf(SilkTables.silk_type_offset_no_VAD_iCDF, 8);
      } else {
         var7 = var1.dec_icdf(SilkTables.silk_type_offset_VAD_iCDF, 8) + 2;
      }

      var0.indices.signalType = (byte)Inlines.silk_RSHIFT(var7, 1);
      var0.indices.quantOffsetType = (byte)(var7 & 1);
      if (var4 == 2) {
         var0.indices.GainsIndices[0] = (byte)var1.dec_icdf(SilkTables.silk_delta_gain_iCDF, 8);
      } else {
         var0.indices.GainsIndices[0] = (byte)Inlines.silk_LSHIFT(var1.dec_icdf(SilkTables.silk_gain_iCDF[var0.indices.signalType], 8), 3);
         var0.indices.GainsIndices[0] = (byte)(var0.indices.GainsIndices[0] + (byte)var1.dec_icdf(SilkTables.silk_uniform8_iCDF, 8));
      }

      for (int var5 = 1; var5 < var0.nb_subfr; var5++) {
         var0.indices.GainsIndices[var5] = (byte)var1.dec_icdf(SilkTables.silk_delta_gain_iCDF, 8);
      }

      var0.indices.NLSFIndices[0] = (byte)var1.dec_icdf(var0.psNLSF_CB.CB1_iCDF, (var0.indices.signalType >> 1) * var0.psNLSF_CB.nVectors, 8);
      NLSF.silk_NLSF_unpack(var10, var11, var0.psNLSF_CB, var0.indices.NLSFIndices[0]);
      Inlines.OpusAssert(var0.psNLSF_CB.order == var0.LPC_order);

      for (int var12 = 0; var12 < var0.psNLSF_CB.order; var12++) {
         var7 = var1.dec_icdf(var0.psNLSF_CB.ec_iCDF, var10[var12], 8);
         if (var7 == 0) {
            var7 -= var1.dec_icdf(SilkTables.silk_NLSF_EXT_iCDF, 8);
         } else if (var7 == 8) {
            var7 += var1.dec_icdf(SilkTables.silk_NLSF_EXT_iCDF, 8);
         }

         var0.indices.NLSFIndices[var12 + 1] = (byte)(var7 - 4);
      }

      if (var0.nb_subfr == 4) {
         var0.indices.NLSFInterpCoef_Q2 = (byte)var1.dec_icdf(SilkTables.silk_NLSF_interpolation_factor_iCDF, 8);
      } else {
         var0.indices.NLSFInterpCoef_Q2 = 4;
      }

      if (var0.indices.signalType == 2) {
         boolean var8 = true;
         if (var4 == 2 && var0.ec_prevSignalType == 2) {
            int var9 = (short)var1.dec_icdf(SilkTables.silk_pitch_delta_iCDF, 8);
            if (var9 > 0) {
               var9 -= 9;
               var0.indices.lagIndex = (short)(var0.ec_prevLagIndex + var9);
               var8 = false;
            }
         }

         if (var8) {
            var0.indices.lagIndex = (short)(var1.dec_icdf(SilkTables.silk_pitch_lag_iCDF, 8) * Inlines.silk_RSHIFT(var0.fs_kHz, 1));
            var0.indices.lagIndex = (short)(var0.indices.lagIndex + (short)var1.dec_icdf(var0.pitch_lag_low_bits_iCDF, 8));
         }

         var0.ec_prevLagIndex = var0.indices.lagIndex;
         var0.indices.contourIndex = (byte)var1.dec_icdf(var0.pitch_contour_iCDF, 8);
         var0.indices.PERIndex = (byte)var1.dec_icdf(SilkTables.silk_LTP_per_index_iCDF, 8);

         for (int var6 = 0; var6 < var0.nb_subfr; var6++) {
            var0.indices.LTPIndex[var6] = (byte)var1.dec_icdf(SilkTables.silk_LTP_gain_iCDF_ptrs[var0.indices.PERIndex], 8);
         }

         if (var4 == 0) {
            var0.indices.LTP_scaleIndex = (byte)var1.dec_icdf(SilkTables.silk_LTPscale_iCDF, 8);
         } else {
            var0.indices.LTP_scaleIndex = 0;
         }
      }

      var0.ec_prevSignalType = var0.indices.signalType;
      var0.indices.Seed = (byte)var1.dec_icdf(SilkTables.silk_uniform4_iCDF, 8);
   }
}
