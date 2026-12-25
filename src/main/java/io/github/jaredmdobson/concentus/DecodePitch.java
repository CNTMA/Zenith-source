package io.github.jaredmdobson.concentus;

class DecodePitch {
   static void silk_decode_pitch(short var0, byte var1, int[] var2, int var3, int var4) {
      byte[][] var9;
      if (var3 == 8) {
         if (var4 == 4) {
            var9 = SilkTables.silk_CB_lags_stage2;
         } else {
            Inlines.OpusAssert(var4 == 2);
            var9 = SilkTables.silk_CB_lags_stage2_10_ms;
         }
      } else if (var4 == 4) {
         var9 = SilkTables.silk_CB_lags_stage3;
      } else {
         Inlines.OpusAssert(var4 == 2);
         var9 = SilkTables.silk_CB_lags_stage3_10_ms;
      }

      int var7 = Inlines.silk_SMULBB(2, var3);
      int var8 = Inlines.silk_SMULBB(18, var3);
      int var5 = var7 + var0;

      for (int var6 = 0; var6 < var4; var6++) {
         var2[var6] = var5 + var9[var6][var1];
         var2[var6] = Inlines.silk_LIMIT(var2[var6], var7, var8);
      }
   }
}
