package io.github.jaredmdobson.concentus;

class Resampler {
   private static final int USE_silk_resampler_copy = 0;
   private static final int USE_silk_resampler_private_up2_HQ_wrapper = 1;
   private static final int USE_silk_resampler_private_IIR_FIR = 2;
   private static final int USE_silk_resampler_private_down_FIR = 3;
   private static final int ORDER_FIR = 4;

   private static int rateID(int var0) {
      return ((var0 >> 12) - (var0 > 16000 ? 1 : 0) >> (var0 > 24000 ? 1 : 0)) - 1;
   }

   static int silk_resampler_init(SilkResamplerState var0, int var1, int var2, int var3) {
      var0.Reset();
      if (var3 != 0) {
         if (var1 != 8000 && var1 != 12000 && var1 != 16000 && var1 != 24000 && var1 != 48000 || var2 != 8000 && var2 != 12000 && var2 != 16000) {
            Inlines.OpusAssert(false);
            return -1;
         }

         var0.inputDelay = SilkTables.delay_matrix_enc[rateID(var1)][rateID(var2)];
      } else {
         if (var1 != 8000 && var1 != 12000 && var1 != 16000 || var2 != 8000 && var2 != 12000 && var2 != 16000 && var2 != 24000 && var2 != 48000) {
            Inlines.OpusAssert(false);
            return -1;
         }

         var0.inputDelay = SilkTables.delay_matrix_dec[rateID(var1)][rateID(var2)];
      }

      var0.Fs_in_kHz = Inlines.silk_DIV32_16(var1, 1000);
      var0.Fs_out_kHz = Inlines.silk_DIV32_16(var2, 1000);
      var0.batchSize = var0.Fs_in_kHz * 10;
      byte var4 = 0;
      if (var2 > var1) {
         if (var2 == Inlines.silk_MUL(var1, 2)) {
            var0.resampler_function = 1;
         } else {
            var0.resampler_function = 2;
            var4 = 1;
         }
      } else if (var2 < var1) {
         var0.resampler_function = 3;
         if (Inlines.silk_MUL(var2, 4) == Inlines.silk_MUL(var1, 3)) {
            var0.FIR_Fracs = 3;
            var0.FIR_Order = 18;
            var0.Coefs = SilkTables.silk_Resampler_3_4_COEFS;
         } else if (Inlines.silk_MUL(var2, 3) == Inlines.silk_MUL(var1, 2)) {
            var0.FIR_Fracs = 2;
            var0.FIR_Order = 18;
            var0.Coefs = SilkTables.silk_Resampler_2_3_COEFS;
         } else if (Inlines.silk_MUL(var2, 2) == var1) {
            var0.FIR_Fracs = 1;
            var0.FIR_Order = 24;
            var0.Coefs = SilkTables.silk_Resampler_1_2_COEFS;
         } else if (Inlines.silk_MUL(var2, 3) == var1) {
            var0.FIR_Fracs = 1;
            var0.FIR_Order = 36;
            var0.Coefs = SilkTables.silk_Resampler_1_3_COEFS;
         } else if (Inlines.silk_MUL(var2, 4) == var1) {
            var0.FIR_Fracs = 1;
            var0.FIR_Order = 36;
            var0.Coefs = SilkTables.silk_Resampler_1_4_COEFS;
         } else {
            if (Inlines.silk_MUL(var2, 6) != var1) {
               Inlines.OpusAssert(false);
               return -1;
            }

            var0.FIR_Fracs = 1;
            var0.FIR_Order = 36;
            var0.Coefs = SilkTables.silk_Resampler_1_6_COEFS;
         }
      } else {
         var0.resampler_function = 0;
      }

      var0.invRatio_Q16 = Inlines.silk_LSHIFT32(Inlines.silk_DIV32(Inlines.silk_LSHIFT32(var1, 14 + var4), var2), 2);

      while (Inlines.silk_SMULWW(var0.invRatio_Q16, var2) < Inlines.silk_LSHIFT32(var1, var4)) {
         var0.invRatio_Q16++;
      }

      return 0;
   }

   static int silk_resampler(SilkResamplerState var0, short[] var1, int var2, short[] var3, int var4, int var5) {
      Inlines.OpusAssert(var5 >= var0.Fs_in_kHz);
      Inlines.OpusAssert(var0.inputDelay <= var0.Fs_in_kHz);
      int var6 = var0.Fs_in_kHz - var0.inputDelay;
      short[] var7 = var0.delayBuf;
      System.arraycopy(var3, var4, var7, var0.inputDelay, var6);
      switch (var0.resampler_function) {
         case 1:
            silk_resampler_private_up2_HQ(var0.sIIR, var1, var2, var7, 0, var0.Fs_in_kHz);
            silk_resampler_private_up2_HQ(var0.sIIR, var1, var2 + var0.Fs_out_kHz, var3, var4 + var6, var5 - var0.Fs_in_kHz);
            break;
         case 2:
            silk_resampler_private_IIR_FIR(var0, var1, var2, var7, 0, var0.Fs_in_kHz);
            silk_resampler_private_IIR_FIR(var0, var1, var2 + var0.Fs_out_kHz, var3, var4 + var6, var5 - var0.Fs_in_kHz);
            break;
         case 3:
            silk_resampler_private_down_FIR(var0, var1, var2, var7, 0, var0.Fs_in_kHz);
            silk_resampler_private_down_FIR(var0, var1, var2 + var0.Fs_out_kHz, var3, var4 + var6, var5 - var0.Fs_in_kHz);
            break;
         default:
            System.arraycopy(var7, 0, var1, var2, var0.Fs_in_kHz);
            System.arraycopy(var3, var4 + var6, var1, var2 + var0.Fs_out_kHz, var5 - var0.Fs_in_kHz);
      }

      System.arraycopy(var3, var4 + var5 - var0.inputDelay, var7, 0, var0.inputDelay);
      return SilkError.SILK_NO_ERROR;
   }

   static void silk_resampler_down2(int[] var0, short[] var1, short[] var2, int var3) {
      int var5 = Inlines.silk_RSHIFT32(var3, 1);
      Inlines.OpusAssert(true);
      Inlines.OpusAssert(true);

      for (int var4 = 0; var4 < var5; var4++) {
         int var6 = Inlines.silk_LSHIFT(var2[2 * var4], 10);
         int var8 = Inlines.silk_SUB32(var6, var0[0]);
         int var9 = Inlines.silk_SMLAWB(var8, var8, -25727);
         int var7 = Inlines.silk_ADD32(var0[0], var9);
         var0[0] = Inlines.silk_ADD32(var6, var9);
         var6 = Inlines.silk_LSHIFT(var2[2 * var4 + 1], 10);
         var8 = Inlines.silk_SUB32(var6, var0[1]);
         var9 = Inlines.silk_SMULWB(var8, 9872);
         var7 = Inlines.silk_ADD32(var7, var0[1]);
         var7 = Inlines.silk_ADD32(var7, var9);
         var0[1] = Inlines.silk_ADD32(var6, var9);
         var1[var4] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var7, 11));
      }
   }

   static void silk_resampler_down2_3(int[] var0, short[] var1, short[] var2, int var3) {
      int[] var7 = new int[484];
      int var9 = 0;
      int var10 = 0;
      System.arraycopy(var0, 0, var7, 0, 4);

      while (true) {
         int var4 = Inlines.silk_min(var3, 480);
         silk_resampler_private_AR2(var0, 4, var7, 4, var2, var9, SilkTables.silk_Resampler_2_3_COEFS_LQ, var4);
         byte var8 = 0;

         for (int var5 = var4; var5 > 2; var5 -= 3) {
            int var6 = Inlines.silk_SMULWB(var7[var8], SilkTables.silk_Resampler_2_3_COEFS_LQ[2]);
            var6 = Inlines.silk_SMLAWB(var6, var7[var8 + 1], SilkTables.silk_Resampler_2_3_COEFS_LQ[3]);
            var6 = Inlines.silk_SMLAWB(var6, var7[var8 + 2], SilkTables.silk_Resampler_2_3_COEFS_LQ[5]);
            var6 = Inlines.silk_SMLAWB(var6, var7[var8 + 3], SilkTables.silk_Resampler_2_3_COEFS_LQ[4]);
            var1[var10++] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var6, 6));
            var6 = Inlines.silk_SMULWB(var7[var8 + 1], SilkTables.silk_Resampler_2_3_COEFS_LQ[4]);
            var6 = Inlines.silk_SMLAWB(var6, var7[var8 + 2], SilkTables.silk_Resampler_2_3_COEFS_LQ[5]);
            var6 = Inlines.silk_SMLAWB(var6, var7[var8 + 3], SilkTables.silk_Resampler_2_3_COEFS_LQ[3]);
            var6 = Inlines.silk_SMLAWB(var6, var7[var8 + 4], SilkTables.silk_Resampler_2_3_COEFS_LQ[2]);
            var1[var10++] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var6, 6));
            var8 += 3;
         }

         var9 += var4;
         var3 -= var4;
         if (var3 <= 0) {
            System.arraycopy(var7, var4, var0, 0, 4);
            return;
         }

         System.arraycopy(var7, var4, var7, 0, 4);
      }
   }

   static void silk_resampler_private_AR2(int[] var0, int var1, int[] var2, int var3, short[] var4, int var5, short[] var6, int var7) {
      for (int var8 = 0; var8 < var7; var8++) {
         int var9 = Inlines.silk_ADD_LSHIFT32(var0[var1], var4[var5 + var8], 8);
         var2[var3 + var8] = var9;
         var9 = Inlines.silk_LSHIFT(var9, 2);
         var0[var1] = Inlines.silk_SMLAWB(var0[var1 + 1], var9, var6[0]);
         var0[var1 + 1] = Inlines.silk_SMULWB(var9, var6[1]);
      }
   }

   static int silk_resampler_private_down_FIR_INTERPOL(short[] var0, int var1, int[] var2, short[] var3, int var4, int var5, int var6, int var7, int var8) {
      switch (var5) {
         case 18:
            int var15 = 0;

            while (var15 < var7) {
               int var64 = Inlines.silk_RSHIFT(var15, 16);
               int var12 = Inlines.silk_SMULWB(var15 & 65535, var6);
               int var13 = var4 + 9 * var12;
               int var45 = Inlines.silk_SMULWB(var2[var64 + 0], var3[var13 + 0]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 1], var3[var13 + 1]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 2], var3[var13 + 2]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 3], var3[var13 + 3]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 4], var3[var13 + 4]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 5], var3[var13 + 5]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 6], var3[var13 + 6]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 7], var3[var13 + 7]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 8], var3[var13 + 8]);
               var13 = var4 + 9 * (var6 - 1 - var12);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 17], var3[var13 + 0]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 16], var3[var13 + 1]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 15], var3[var13 + 2]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 14], var3[var13 + 3]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 13], var3[var13 + 4]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 12], var3[var13 + 5]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 11], var3[var13 + 6]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 10], var3[var13 + 7]);
               var45 = Inlines.silk_SMLAWB(var45, var2[var64 + 9], var3[var13 + 8]);
               var0[var1++] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var45, 6));
               var15 += var8;
            }
            break;
         case 24:
            int var14 = 0;

            while (var14 < var7) {
               int var63 = Inlines.silk_RSHIFT(var14, 16);
               int var33 = Inlines.silk_SMULWB(Inlines.silk_ADD32(var2[var63 + 0], var2[var63 + 23]), var3[var4 + 0]);
               var33 = Inlines.silk_SMLAWB(var33, Inlines.silk_ADD32(var2[var63 + 1], var2[var63 + 22]), var3[var4 + 1]);
               var33 = Inlines.silk_SMLAWB(var33, Inlines.silk_ADD32(var2[var63 + 2], var2[var63 + 21]), var3[var4 + 2]);
               var33 = Inlines.silk_SMLAWB(var33, Inlines.silk_ADD32(var2[var63 + 3], var2[var63 + 20]), var3[var4 + 3]);
               var33 = Inlines.silk_SMLAWB(var33, Inlines.silk_ADD32(var2[var63 + 4], var2[var63 + 19]), var3[var4 + 4]);
               var33 = Inlines.silk_SMLAWB(var33, Inlines.silk_ADD32(var2[var63 + 5], var2[var63 + 18]), var3[var4 + 5]);
               var33 = Inlines.silk_SMLAWB(var33, Inlines.silk_ADD32(var2[var63 + 6], var2[var63 + 17]), var3[var4 + 6]);
               var33 = Inlines.silk_SMLAWB(var33, Inlines.silk_ADD32(var2[var63 + 7], var2[var63 + 16]), var3[var4 + 7]);
               var33 = Inlines.silk_SMLAWB(var33, Inlines.silk_ADD32(var2[var63 + 8], var2[var63 + 15]), var3[var4 + 8]);
               var33 = Inlines.silk_SMLAWB(var33, Inlines.silk_ADD32(var2[var63 + 9], var2[var63 + 14]), var3[var4 + 9]);
               var33 = Inlines.silk_SMLAWB(var33, Inlines.silk_ADD32(var2[var63 + 10], var2[var63 + 13]), var3[var4 + 10]);
               var33 = Inlines.silk_SMLAWB(var33, Inlines.silk_ADD32(var2[var63 + 11], var2[var63 + 12]), var3[var4 + 11]);
               var0[var1++] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var33, 6));
               var14 += var8;
            }
            break;
         case 36:
            int var9 = 0;

            while (var9 < var7) {
               int var11 = Inlines.silk_RSHIFT(var9, 16);
               int var10 = Inlines.silk_SMULWB(Inlines.silk_ADD32(var2[var11 + 0], var2[var11 + 35]), var3[var4 + 0]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 1], var2[var11 + 34]), var3[var4 + 1]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 2], var2[var11 + 33]), var3[var4 + 2]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 3], var2[var11 + 32]), var3[var4 + 3]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 4], var2[var11 + 31]), var3[var4 + 4]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 5], var2[var11 + 30]), var3[var4 + 5]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 6], var2[var11 + 29]), var3[var4 + 6]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 7], var2[var11 + 28]), var3[var4 + 7]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 8], var2[var11 + 27]), var3[var4 + 8]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 9], var2[var11 + 26]), var3[var4 + 9]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 10], var2[var11 + 25]), var3[var4 + 10]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 11], var2[var11 + 24]), var3[var4 + 11]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 12], var2[var11 + 23]), var3[var4 + 12]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 13], var2[var11 + 22]), var3[var4 + 13]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 14], var2[var11 + 21]), var3[var4 + 14]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 15], var2[var11 + 20]), var3[var4 + 15]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 16], var2[var11 + 19]), var3[var4 + 16]);
               var10 = Inlines.silk_SMLAWB(var10, Inlines.silk_ADD32(var2[var11 + 17], var2[var11 + 18]), var3[var4 + 17]);
               var0[var1++] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var10, 6));
               var9 += var8;
            }
            break;
         default:
            Inlines.OpusAssert(false);
      }

      return var1;
   }

   static void silk_resampler_private_down_FIR(SilkResamplerState var0, short[] var1, int var2, short[] var3, int var4, int var5) {
      int[] var9 = new int[var0.batchSize + var0.FIR_Order];
      System.arraycopy(var0.sFIR_i32, 0, var9, 0, var0.FIR_Order);
      int var8 = var0.invRatio_Q16;

      while (true) {
         int var6 = Inlines.silk_min(var5, var0.batchSize);
         silk_resampler_private_AR2(var0.sIIR, 0, var9, var0.FIR_Order, var3, var4, var0.Coefs, var6);
         int var7 = Inlines.silk_LSHIFT32(var6, 16);
         var2 = silk_resampler_private_down_FIR_INTERPOL(var1, var2, var9, var0.Coefs, 2, var0.FIR_Order, var0.FIR_Fracs, var7, var8);
         var4 += var6;
         var5 -= var6;
         if (var5 <= 1) {
            System.arraycopy(var9, var6, var0.sFIR_i32, 0, var0.FIR_Order);
            return;
         }

         System.arraycopy(var9, var6, var9, 0, var0.FIR_Order);
      }
   }

   static int silk_resampler_private_IIR_FIR_INTERPOL(short[] var0, int var1, short[] var2, int var3, int var4) {
      int var5 = 0;

      while (var5 < var3) {
         int var8 = Inlines.silk_SMULWB(var5 & 65535, 12);
         int var7 = var5 >> 16;
         int var6 = Inlines.silk_SMULBB(var2[var7], SilkTables.silk_resampler_frac_FIR_12[var8][0]);
         var6 = Inlines.silk_SMLABB(var6, var2[var7 + 1], SilkTables.silk_resampler_frac_FIR_12[var8][1]);
         var6 = Inlines.silk_SMLABB(var6, var2[var7 + 2], SilkTables.silk_resampler_frac_FIR_12[var8][2]);
         var6 = Inlines.silk_SMLABB(var6, var2[var7 + 3], SilkTables.silk_resampler_frac_FIR_12[var8][3]);
         var6 = Inlines.silk_SMLABB(var6, var2[var7 + 4], SilkTables.silk_resampler_frac_FIR_12[11 - var8][3]);
         var6 = Inlines.silk_SMLABB(var6, var2[var7 + 5], SilkTables.silk_resampler_frac_FIR_12[11 - var8][2]);
         var6 = Inlines.silk_SMLABB(var6, var2[var7 + 6], SilkTables.silk_resampler_frac_FIR_12[11 - var8][1]);
         var6 = Inlines.silk_SMLABB(var6, var2[var7 + 7], SilkTables.silk_resampler_frac_FIR_12[11 - var8][0]);
         var0[var1++] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var6, 15));
         var5 += var4;
      }

      return var1;
   }

   static void silk_resampler_private_IIR_FIR(SilkResamplerState var0, short[] var1, int var2, short[] var3, int var4, int var5) {
      short[] var9 = new short[2 * var0.batchSize + 8];
      System.arraycopy(var0.sFIR_i16, 0, var9, 0, 8);
      int var8 = var0.invRatio_Q16;

      while (true) {
         int var6 = Inlines.silk_min(var5, var0.batchSize);
         silk_resampler_private_up2_HQ(var0.sIIR, var9, 8, var3, var4, var6);
         int var7 = Inlines.silk_LSHIFT32(var6, 17);
         var2 = silk_resampler_private_IIR_FIR_INTERPOL(var1, var2, var9, var7, var8);
         var4 += var6;
         var5 -= var6;
         if (var5 <= 0) {
            System.arraycopy(var9, var6 << 1, var0.sFIR_i16, 0, 8);
            return;
         }

         System.arraycopy(var9, var6 << 1, var9, 0, 8);
      }
   }

   static void silk_resampler_private_up2_HQ(int[] var0, short[] var1, int var2, short[] var3, int var4, int var5) {
      Inlines.OpusAssert(SilkTables.silk_resampler_up2_hq_0[0] > 0);
      Inlines.OpusAssert(SilkTables.silk_resampler_up2_hq_0[1] > 0);
      Inlines.OpusAssert(SilkTables.silk_resampler_up2_hq_0[2] < 0);
      Inlines.OpusAssert(SilkTables.silk_resampler_up2_hq_1[0] > 0);
      Inlines.OpusAssert(SilkTables.silk_resampler_up2_hq_1[1] > 0);
      Inlines.OpusAssert(SilkTables.silk_resampler_up2_hq_1[2] < 0);

      for (int var6 = 0; var6 < var5; var6++) {
         int var7 = Inlines.silk_LSHIFT(var3[var4 + var6], 10);
         int var10 = Inlines.silk_SUB32(var7, var0[0]);
         int var11 = Inlines.silk_SMULWB(var10, SilkTables.silk_resampler_up2_hq_0[0]);
         int var8 = Inlines.silk_ADD32(var0[0], var11);
         var0[0] = Inlines.silk_ADD32(var7, var11);
         var10 = Inlines.silk_SUB32(var8, var0[1]);
         var11 = Inlines.silk_SMULWB(var10, SilkTables.silk_resampler_up2_hq_0[1]);
         int var9 = Inlines.silk_ADD32(var0[1], var11);
         var0[1] = Inlines.silk_ADD32(var8, var11);
         var10 = Inlines.silk_SUB32(var9, var0[2]);
         var11 = Inlines.silk_SMLAWB(var10, var10, SilkTables.silk_resampler_up2_hq_0[2]);
         var8 = Inlines.silk_ADD32(var0[2], var11);
         var0[2] = Inlines.silk_ADD32(var9, var11);
         var1[var2 + 2 * var6] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var8, 10));
         var10 = Inlines.silk_SUB32(var7, var0[3]);
         var11 = Inlines.silk_SMULWB(var10, SilkTables.silk_resampler_up2_hq_1[0]);
         var8 = Inlines.silk_ADD32(var0[3], var11);
         var0[3] = Inlines.silk_ADD32(var7, var11);
         var10 = Inlines.silk_SUB32(var8, var0[4]);
         var11 = Inlines.silk_SMULWB(var10, SilkTables.silk_resampler_up2_hq_1[1]);
         var9 = Inlines.silk_ADD32(var0[4], var11);
         var0[4] = Inlines.silk_ADD32(var8, var11);
         var10 = Inlines.silk_SUB32(var9, var0[5]);
         var11 = Inlines.silk_SMLAWB(var10, var10, SilkTables.silk_resampler_up2_hq_1[2]);
         var8 = Inlines.silk_ADD32(var0[5], var11);
         var0[5] = Inlines.silk_ADD32(var9, var11);
         var1[var2 + 2 * var6 + 1] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(var8, 10));
      }
   }
}
