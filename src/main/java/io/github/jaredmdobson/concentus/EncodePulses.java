package io.github.jaredmdobson.concentus;

class EncodePulses {
   static int combine_and_check(int[] var0, int var1, int[] var2, int var3, int var4, int var5) {
      for (int var6 = 0; var6 < var5; var6++) {
         int var7 = 2 * var6 + var3;
         int var8 = var2[var7] + var2[var7 + 1];
         if (var8 > var4) {
            return 1;
         }

         var0[var1 + var6] = var8;
      }

      return 0;
   }

   static int combine_and_check(int[] var0, int[] var1, int var2, int var3) {
      for (int var4 = 0; var4 < var3; var4++) {
         int var5 = var1[2 * var4] + var1[2 * var4 + 1];
         if (var5 > var2) {
            return 1;
         }

         var0[var4] = var5;
      }

      return 0;
   }

   static void silk_encode_pulses(EntropyCoder var0, int var1, int var2, byte[] var3, int var4) {
      int var12 = 0;
      int[] var19 = new int[8];
      Arrays.MemSet(var19, 0, 8);
      Inlines.OpusAssert(true);
      int var8 = Inlines.silk_RSHIFT(var4, 4);
      if (var8 * 16 < var4) {
         Inlines.OpusAssert(var4 == 120);
         var8++;
         Arrays.MemSetWithOffset(var3, (byte)0, var4, 16);
      }

      int[] var16 = new int[var8 * 16];
      Inlines.OpusAssert(true);

      for (byte var5 = 0; var5 < var8 * 16; var5 += 4) {
         var16[var5 + 0] = Inlines.silk_abs(var3[var5 + 0]);
         var16[var5 + 1] = Inlines.silk_abs(var3[var5 + 1]);
         var16[var5 + 2] = Inlines.silk_abs(var3[var5 + 2]);
         var16[var5 + 3] = Inlines.silk_abs(var3[var5 + 3]);
      }

      int[] var17 = new int[var8];
      int[] var18 = new int[var8];
      byte var20 = 0;

      for (int var23 = 0; var23 < var8; var23++) {
         var18[var23] = 0;

         while (true) {
            int var11 = combine_and_check(var19, 0, var16, var20, SilkTables.silk_max_pulses_table[0], 8);
            var11 += combine_and_check(var19, var19, SilkTables.silk_max_pulses_table[1], 4);
            var11 += combine_and_check(var19, var19, SilkTables.silk_max_pulses_table[2], 2);
            var11 += combine_and_check(var17, var23, var19, 0, SilkTables.silk_max_pulses_table[3], 1);
            if (var11 == 0) {
               var20 += 16;
               break;
            }

            var18[var23]++;

            for (int var6 = var20; var6 < var20 + 16; var6++) {
               var16[var6] = Inlines.silk_RSHIFT(var16[var6], 1);
            }
         }
      }

      int var14 = Integer.MAX_VALUE;

      for (int var28 = 0; var28 < 9; var28++) {
         short[] var22 = SilkTables.silk_pulses_per_block_BITS_Q5[var28];
         short var15 = SilkTables.silk_rate_levels_BITS_Q5[var1 >> 1][var28];

         for (int var24 = 0; var24 < var8; var24++) {
            if (var18[var24] > 0) {
               var15 += var22[17];
            } else {
               var15 += var22[var17[var24]];
            }
         }

         if (var15 < var14) {
            var14 = var15;
            var12 = var28;
         }
      }

      var0.enc_icdf(var12, SilkTables.silk_rate_levels_iCDF[var1 >> 1], 8);

      for (int var25 = 0; var25 < var8; var25++) {
         if (var18[var25] == 0) {
            var0.enc_icdf(var17[var25], SilkTables.silk_pulses_per_block_iCDF[var12], 8);
         } else {
            var0.enc_icdf(17, SilkTables.silk_pulses_per_block_iCDF[var12], 8);

            for (int var29 = 0; var29 < var18[var25] - 1; var29++) {
               var0.enc_icdf(17, SilkTables.silk_pulses_per_block_iCDF[9], 8);
            }

            var0.enc_icdf(var17[var25], SilkTables.silk_pulses_per_block_iCDF[9], 8);
         }
      }

      for (int var26 = 0; var26 < var8; var26++) {
         if (var17[var26] > 0) {
            ShellCoder.silk_shell_encoder(var0, var16, var26 * 16);
         }
      }

      for (int var27 = 0; var27 < var8; var27++) {
         if (var18[var27] > 0) {
            int var21 = var27 * 16;
            int var10 = var18[var27] - 1;

            for (int var30 = 0; var30 < 16; var30++) {
               byte var13 = (byte)Inlines.silk_abs(var3[var21 + var30]);

               for (int var7 = var10; var7 > 0; var7--) {
                  int var9 = Inlines.silk_RSHIFT(var13, var7) & 1;
                  var0.enc_icdf(var9, SilkTables.silk_lsb_iCDF, 8);
               }

               int var31 = var13 & 1;
               var0.enc_icdf(var31, SilkTables.silk_lsb_iCDF, 8);
            }
         }
      }

      CodeSigns.silk_encode_signs(var0, var3, var4, var1, var2, var17);
   }
}
