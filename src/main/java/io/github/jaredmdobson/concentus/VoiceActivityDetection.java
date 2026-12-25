package io.github.jaredmdobson.concentus;

class VoiceActivityDetection {
   private static final int[] tiltWeights = new int[]{30000, 6000, -12000, -12000};

   static int silk_VAD_Init(SilkVADState var0) {
      byte var2 = 0;
      var0.Reset();

      for (int var1 = 0; var1 < 4; var1++) {
         var0.NoiseLevelBias[var1] = Inlines.silk_max_32(Inlines.silk_DIV32_16(50, (short)(var1 + 1)), 1);
      }

      for (int var3 = 0; var3 < 4; var3++) {
         var0.NL[var3] = Inlines.silk_MUL(100, var0.NoiseLevelBias[var3]);
         var0.inv_NL[var3] = Inlines.silk_DIV32(Integer.MAX_VALUE, var0.NL[var3]);
      }

      var0.counter = 15;

      for (int var4 = 0; var4 < 4; var4++) {
         var0.NrgRatioSmth_Q8[var4] = 25600;
      }

      return var2;
   }

   static int silk_VAD_GetSA_Q8(SilkChannelEncoder var0, short[] var1, int var2) {
      int var15 = 0;
      int[] var19 = new int[4];
      int[] var20 = new int[4];
      int[] var23 = new int[4];
      byte var24 = 0;
      SilkVADState var25 = var0.sVAD;
      Inlines.OpusAssert(true);
      Inlines.OpusAssert(320 >= var0.frame_length);
      Inlines.OpusAssert(var0.frame_length <= 512);
      Inlines.OpusAssert(var0.frame_length == 8 * Inlines.silk_RSHIFT(var0.frame_length, 3));
      int var6 = Inlines.silk_RSHIFT(var0.frame_length, 1);
      int var7 = Inlines.silk_RSHIFT(var0.frame_length, 2);
      int var8 = Inlines.silk_RSHIFT(var0.frame_length, 3);
      var23[0] = 0;
      var23[1] = var8 + var7;
      var23[2] = var23[1] + var8;
      var23[3] = var23[2] + var7;
      short[] var18 = new short[var23[3] + var6];
      Filters.silk_ana_filt_bank_1(var1, var2, var25.AnaState, var18, var18, var23[3], var0.frame_length);
      Filters.silk_ana_filt_bank_1(var18, 0, var25.AnaState1, var18, var18, var23[2], var6);
      Filters.silk_ana_filt_bank_1(var18, 0, var25.AnaState2, var18, var18, var23[1], var7);
      var18[var8 - 1] = (short)Inlines.silk_RSHIFT(var18[var8 - 1], 1);
      short var17 = var18[var8 - 1];

      for (int var12 = var8 - 1; var12 > 0; var12--) {
         var18[var12 - 1] = (short)Inlines.silk_RSHIFT(var18[var12 - 1], 1);
         var18[var12] -= var18[var12 - 1];
      }

      var18[0] -= var25.HPstate;
      var25.HPstate = var17;

      for (int var13 = 0; var13 < 4; var13++) {
         var8 = Inlines.silk_RSHIFT(var0.frame_length, Inlines.silk_min_int(4 - var13, 3));
         int var9 = Inlines.silk_RSHIFT(var8, 2);
         int var10 = 0;
         var19[var13] = var25.XnrgSubfr[var13];

         for (int var14 = 0; var14 < 4; var14++) {
            var15 = 0;

            for (int var28 = 0; var28 < var9; var28++) {
               int var22 = Inlines.silk_RSHIFT(var18[var23[var13] + var28 + var10], 3);
               var15 = Inlines.silk_SMLABB(var15, var22, var22);
               Inlines.OpusAssert(var15 >= 0);
            }

            if (var14 < 3) {
               var19[var13] = Inlines.silk_ADD_POS_SAT32(var19[var13], var15);
            } else {
               var19[var13] = Inlines.silk_ADD_POS_SAT32(var19[var13], Inlines.silk_RSHIFT(var15, 1));
            }

            var10 += var9;
         }

         var25.XnrgSubfr[var13] = var15;
      }

      silk_VAD_GetNoiseLevels(var19, var25);
      var15 = 0;
      int var5 = 0;

      for (int var29 = 0; var29 < 4; var29++) {
         int var21 = var19[var29] - var25.NL[var29];
         if (var21 > 0) {
            if ((var19[var29] & -8388608) == 0) {
               var20[var29] = Inlines.silk_DIV32(Inlines.silk_LSHIFT(var19[var29], 8), var25.NL[var29] + 1);
            } else {
               var20[var29] = Inlines.silk_DIV32(var19[var29], Inlines.silk_RSHIFT(var25.NL[var29], 8) + 1);
            }

            int var11 = Inlines.silk_lin2log(var20[var29]) - 1024;
            var15 = Inlines.silk_SMLABB(var15, var11, var11);
            if (var21 < 1048576) {
               var11 = Inlines.silk_SMULWB(Inlines.silk_LSHIFT(Inlines.silk_SQRT_APPROX(var21), 6), var11);
            }

            var5 = Inlines.silk_SMLAWB(var5, tiltWeights[var29], var11);
         } else {
            var20[var29] = 256;
         }
      }

      var15 = Inlines.silk_DIV32_16(var15, 4);
      short var4 = (short)(3 * Inlines.silk_SQRT_APPROX(var15));
      int var3 = Sigmoid.silk_sigm_Q15(Inlines.silk_SMULWB(45000, var4) - 128);
      var0.input_tilt_Q15 = Inlines.silk_LSHIFT(Sigmoid.silk_sigm_Q15(var5) - 16384, 1);
      int var34 = 0;

      for (int var30 = 0; var30 < 4; var30++) {
         var34 += (var30 + 1) * Inlines.silk_RSHIFT(var19[var30] - var25.NL[var30], 4);
      }

      if (var34 <= 0) {
         var3 = Inlines.silk_RSHIFT(var3, 1);
      } else if (var34 < 32768) {
         if (var0.frame_length == 10 * var0.fs_kHz) {
            var34 = Inlines.silk_LSHIFT_SAT32(var34, 16);
         } else {
            var34 = Inlines.silk_LSHIFT_SAT32(var34, 15);
         }

         var34 = Inlines.silk_SQRT_APPROX(var34);
         var3 = Inlines.silk_SMULWB(32768 + var34, var3);
      }

      var0.speech_activity_Q8 = Inlines.silk_min_int(Inlines.silk_RSHIFT(var3, 7), 255);
      int var16 = Inlines.silk_SMULWB(4096, Inlines.silk_SMULWB(var3, var3));
      if (var0.frame_length == 10 * var0.fs_kHz) {
         var16 >>= 1;
      }

      for (int var31 = 0; var31 < 4; var31++) {
         var25.NrgRatioSmth_Q8[var31] = Inlines.silk_SMLAWB(var25.NrgRatioSmth_Q8[var31], var20[var31] - var25.NrgRatioSmth_Q8[var31], var16);
         int var27 = 3 * (Inlines.silk_lin2log(var25.NrgRatioSmth_Q8[var31]) - 1024);
         var0.input_quality_bands_Q15[var31] = Sigmoid.silk_sigm_Q15(Inlines.silk_RSHIFT(var27 - 2048, 4));
      }

      return var24;
   }

   static void silk_VAD_GetNoiseLevels(int[] var0, SilkVADState var1) {
      int var7;
      if (var1.counter < 1000) {
         var7 = Inlines.silk_DIV32_16(32767, (short)(Inlines.silk_RSHIFT(var1.counter, 4) + 1));
      } else {
         var7 = 0;
      }

      for (int var2 = 0; var2 < 4; var2++) {
         int var3 = var1.NL[var2];
         Inlines.OpusAssert(var3 >= 0);
         int var4 = Inlines.silk_ADD_POS_SAT32(var0[var2], var1.NoiseLevelBias[var2]);
         Inlines.OpusAssert(var4 > 0);
         int var5 = Inlines.silk_DIV32(Integer.MAX_VALUE, var4);
         Inlines.OpusAssert(var5 >= 0);
         int var6;
         if (var4 > Inlines.silk_LSHIFT(var3, 3)) {
            var6 = 128;
         } else if (var4 < var3) {
            var6 = 1024;
         } else {
            var6 = Inlines.silk_SMULWB(Inlines.silk_SMULWW(var5, var3), 2048);
         }

         var6 = Inlines.silk_max_int(var6, var7);
         var1.inv_NL[var2] = Inlines.silk_SMLAWB(var1.inv_NL[var2], var5 - var1.inv_NL[var2], var6);
         Inlines.OpusAssert(var1.inv_NL[var2] >= 0);
         var3 = Inlines.silk_DIV32(Integer.MAX_VALUE, var1.inv_NL[var2]);
         Inlines.OpusAssert(var3 >= 0);
         var3 = Inlines.silk_min(var3, 16777215);
         var1.NL[var2] = var3;
      }

      var1.counter++;
   }
}
