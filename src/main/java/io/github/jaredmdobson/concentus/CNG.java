package io.github.jaredmdobson.concentus;

class CNG {
   static void silk_CNG_exc(int[] var0, int var1, int[] var2, int var3, int var4, BoxedValueInt var5) {
      int var9 = 255;

      while (var9 > var4) {
         var9 = Inlines.silk_RSHIFT(var9, 1);
      }

      int var6 = var5.Val;

      for (int var7 = var1; var7 < var1 + var4; var7++) {
         var6 = Inlines.silk_RAND(var6);
         int var8 = Inlines.silk_RSHIFT(var6, 24) & var9;
         Inlines.OpusAssert(var8 >= 0);
         Inlines.OpusAssert(var8 <= 255);
         var0[var7] = (short)Inlines.silk_SAT16(Inlines.silk_SMULWW(var2[var8], var3 >> 4));
      }

      var5.Val = var6;
   }

   static void silk_CNG_Reset(SilkChannelDecoder var0) {
      int var2 = Inlines.silk_DIV32_16(32767, (short)(var0.LPC_order + 1));
      int var3 = 0;

      for (int var1 = 0; var1 < var0.LPC_order; var1++) {
         var3 += var2;
         var0.sCNG.CNG_smth_NLSF_Q15[var1] = (short)var3;
      }

      var0.sCNG.CNG_smth_Gain_Q16 = 0;
      var0.sCNG.rand_seed = 3176576;
   }

   static void silk_CNG(SilkChannelDecoder var0, SilkDecoderControl var1, short[] var2, int var3, int var4) {
      short[] var10 = new short[var0.LPC_order];
      CNGState var11 = var0.sCNG;
      if (var0.fs_kHz != var11.fs_kHz) {
         silk_CNG_Reset(var0);
         var11.fs_kHz = var0.fs_kHz;
      }

      if (var0.lossCnt == 0 && var0.prevSignalType == 0) {
         for (int var5 = 0; var5 < var0.LPC_order; var5++) {
            var11.CNG_smth_NLSF_Q15[var5] = (short)(
               var11.CNG_smth_NLSF_Q15[var5] + (short)Inlines.silk_SMULWB(var0.prevNLSF_Q15[var5] - var11.CNG_smth_NLSF_Q15[var5], 16348)
            );
         }

         int var8 = 0;
         boolean var6 = false;

         for (int var15 = 0; var15 < var0.nb_subfr; var15++) {
            if (var1.Gains_Q16[var15] > var8) {
               var8 = var1.Gains_Q16[var15];
            }
         }

         Arrays.MemMove(var11.CNG_exc_buf_Q14, 0, var0.subfr_length, (var0.nb_subfr - 1) * var0.subfr_length);

         for (int var16 = 0; var16 < var0.nb_subfr; var16++) {
            var11.CNG_smth_Gain_Q16 = var11.CNG_smth_Gain_Q16 + Inlines.silk_SMULWB(var1.Gains_Q16[var16] - var11.CNG_smth_Gain_Q16, 4634);
         }
      }

      if (var0.lossCnt != 0) {
         int[] var12 = new int[var4 + 16];
         int var9 = Inlines.silk_SMULWW(var0.sPLC.randScale_Q14, var0.sPLC.prevGain_Q16[1]);
         if (var9 < 2097152 && var11.CNG_smth_Gain_Q16 <= 8388608) {
            var9 = Inlines.silk_SMULWW(var9, var9);
            var9 = Inlines.silk_SUB_LSHIFT32(Inlines.silk_SMULWW(var11.CNG_smth_Gain_Q16, var11.CNG_smth_Gain_Q16), var9, 5);
            var9 = Inlines.silk_LSHIFT32(Inlines.silk_SQRT_APPROX(var9), 8);
         } else {
            var9 = Inlines.silk_SMULTT(var9, var9);
            var9 = Inlines.silk_SUB_LSHIFT32(Inlines.silk_SMULTT(var11.CNG_smth_Gain_Q16, var11.CNG_smth_Gain_Q16), var9, 5);
            var9 = Inlines.silk_LSHIFT32(Inlines.silk_SQRT_APPROX(var9), 16);
         }

         BoxedValueInt var13 = new BoxedValueInt(var11.rand_seed);
         silk_CNG_exc(var12, 16, var11.CNG_exc_buf_Q14, var9, var4, var13);
         var11.rand_seed = var13.Val;
         NLSF.silk_NLSF2A(var10, var11.CNG_smth_NLSF_Q15, var0.LPC_order);
         System.arraycopy(var11.CNG_synth_state, 0, var12, 0, 16);

         for (int var17 = 0; var17 < var4; var17++) {
            int var14 = 16 + var17;
            Inlines.OpusAssert(var0.LPC_order == 10 || var0.LPC_order == 16);
            int var7 = Inlines.silk_RSHIFT(var0.LPC_order, 1);
            var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 1], var10[0]);
            var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 2], var10[1]);
            var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 3], var10[2]);
            var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 4], var10[3]);
            var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 5], var10[4]);
            var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 6], var10[5]);
            var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 7], var10[6]);
            var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 8], var10[7]);
            var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 9], var10[8]);
            var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 10], var10[9]);
            if (var0.LPC_order == 16) {
               var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 11], var10[10]);
               var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 12], var10[11]);
               var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 13], var10[12]);
               var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 14], var10[13]);
               var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 15], var10[14]);
               var7 = Inlines.silk_SMLAWB(var7, var12[var14 - 16], var10[15]);
            }

            var12[var14] = Inlines.silk_ADD_LSHIFT(var12[var14], var7, 4);
            var2[var3 + var17] = Inlines.silk_ADD_SAT16(var2[var3 + var17], (short)Inlines.silk_RSHIFT_ROUND(var12[var14], 10));
         }

         System.arraycopy(var12, var4, var11.CNG_synth_state, 0, 16);
      } else {
         Arrays.MemSet(var11.CNG_synth_state, 0, var0.LPC_order);
      }
   }
}
