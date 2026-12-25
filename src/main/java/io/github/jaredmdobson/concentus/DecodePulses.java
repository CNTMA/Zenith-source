package io.github.jaredmdobson.concentus;

class DecodePulses {
   static void silk_decode_pulses(EntropyCoder var0, short[] var1, int var2, int var3, int var4) {
      int[] var12 = new int[20];
      int[] var13 = new int[20];
      int var11 = var0.dec_icdf(SilkTables.silk_rate_levels_iCDF[var2 >> 1], 8);
      Inlines.OpusAssert(true);
      int var8 = Inlines.silk_RSHIFT(var4, 4);
      if (var8 * 16 < var4) {
         Inlines.OpusAssert(var4 == 120);
         var8++;
      }

      for (int var5 = 0; var5 < var8; var5++) {
         var13[var5] = 0;

         for (var12[var5] = var0.dec_icdf(SilkTables.silk_pulses_per_block_iCDF[var11], 8);
            var12[var5] == 17;
            var12[var5] = var0.dec_icdf(SilkTables.silk_pulses_per_block_iCDF[9], var13[var5] == 10 ? 1 : 0, 8)
         ) {
            var13[var5]++;
         }
      }

      for (int var15 = 0; var15 < var8; var15++) {
         if (var12[var15] > 0) {
            ShellCoder.silk_shell_decoder(var1, Inlines.silk_SMULBB(var15, 16), var0, var12[var15]);
         } else {
            Arrays.MemSetWithOffset(var1, (short)0, Inlines.silk_SMULBB(var15, 16), 16);
         }
      }

      for (int var16 = 0; var16 < var8; var16++) {
         if (var13[var16] > 0) {
            int var10 = var13[var16];
            int var14 = Inlines.silk_SMULBB(var16, 16);

            for (int var7 = 0; var7 < 16; var7++) {
               int var9 = var1[var14 + var7];

               for (int var6 = 0; var6 < var10; var6++) {
                  var9 = Inlines.silk_LSHIFT(var9, 1);
                  var9 += var0.dec_icdf(SilkTables.silk_lsb_iCDF, 8);
               }

               var1[var14 + var7] = (short)var9;
            }

            var12[var16] |= var10 << 5;
         }
      }

      CodeSigns.silk_decode_signs(var0, var1, var4, var2, var3, var12);
   }
}
