package io.github.jaredmdobson.concentus;

class PLC {
   private static final int NB_ATT = 2;
   private static final short[] HARM_ATT_Q15 = new short[]{32440, 31130};
   private static final short[] PLC_RAND_ATTENUATE_V_Q15 = new short[]{31130, 26214};
   private static final short[] PLC_RAND_ATTENUATE_UV_Q15 = new short[]{32440, 29491};

   static void silk_PLC_Reset(SilkChannelDecoder var0) {
      var0.sPLC.pitchL_Q8 = Inlines.silk_LSHIFT(var0.frame_length, 7);
      var0.sPLC.prevGain_Q16[0] = 65536;
      var0.sPLC.prevGain_Q16[1] = 65536;
      var0.sPLC.subfr_length = 20;
      var0.sPLC.nb_subfr = 2;
   }

   static void silk_PLC(SilkChannelDecoder var0, SilkDecoderControl var1, short[] var2, int var3, int var4) {
      if (var0.fs_kHz != var0.sPLC.fs_kHz) {
         silk_PLC_Reset(var0);
         var0.sPLC.fs_kHz = var0.fs_kHz;
      }

      if (var4 != 0) {
         silk_PLC_conceal(var0, var1, var2, var3);
         var0.lossCnt++;
      } else {
         silk_PLC_update(var0, var1);
      }
   }

   static void silk_PLC_update(SilkChannelDecoder var0, SilkDecoderControl var1) {
      PLCStruct var6 = var0.sPLC;
      var0.prevSignalType = var0.indices.signalType;
      short var2 = 0;
      if (var0.indices.signalType == 2) {
         for (int var5 = 0; var5 * var0.subfr_length < var1.pitchL[var0.nb_subfr - 1] && var5 != var0.nb_subfr; var5++) {
            short var3 = 0;

            for (int var4 = 0; var4 < 5; var4++) {
               var3 += var1.LTPCoef_Q14[(var0.nb_subfr - 1 - var5) * 5 + var4];
            }

            if (var3 > var2) {
               var2 = var3;
               System.arraycopy(var1.LTPCoef_Q14, Inlines.silk_SMULBB(var0.nb_subfr - 1 - var5, 5), var6.LTPCoef_Q14, 0, 5);
               var6.pitchL_Q8 = Inlines.silk_LSHIFT(var1.pitchL[var0.nb_subfr - 1 - var5], 8);
            }
         }

         Arrays.MemSet(var6.LTPCoef_Q14, (short)0, 5);
         var6.LTPCoef_Q14[2] = (short)var2;
         if (var2 < 11469) {
            int var8 = Inlines.silk_LSHIFT(11469, 10);
            int var7 = Inlines.silk_DIV32(var8, Inlines.silk_max(var2, 1));

            for (int var9 = 0; var9 < 5; var9++) {
               var6.LTPCoef_Q14[var9] = (short)Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var6.LTPCoef_Q14[var9], var7), 10);
            }
         } else if (var2 > 15565) {
            int var12 = Inlines.silk_LSHIFT(15565, 14);
            int var11 = Inlines.silk_DIV32(var12, Inlines.silk_max(var2, 1));

            for (int var10 = 0; var10 < 5; var10++) {
               var6.LTPCoef_Q14[var10] = (short)Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var6.LTPCoef_Q14[var10], var11), 14);
            }
         }
      } else {
         var6.pitchL_Q8 = Inlines.silk_LSHIFT(Inlines.silk_SMULBB(var0.fs_kHz, 18), 8);
         Arrays.MemSet(var6.LTPCoef_Q14, (short)0, 5);
      }

      System.arraycopy(var1.PredCoef_Q12[1], 0, var6.prevLPC_Q12, 0, var0.LPC_order);
      var6.prevLTP_scale_Q14 = (short)var1.LTP_scale_Q14;
      System.arraycopy(var1.Gains_Q16, var0.nb_subfr - 2, var6.prevGain_Q16, 0, 2);
      var6.subfr_length = var0.subfr_length;
      var6.nb_subfr = var0.nb_subfr;
   }

   static void silk_PLC_energy(BoxedValueInt var0, BoxedValueInt var1, BoxedValueInt var2, BoxedValueInt var3, int[] var4, int[] var5, int var6, int var7) {
      int var10 = 0;
      short[] var11 = new short[2 * var6];

      for (int var9 = 0; var9 < 2; var9++) {
         for (int var8 = 0; var8 < var6; var8++) {
            var11[var10 + var8] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT(Inlines.silk_SMULWW(var4[var8 + (var9 + var7 - 2) * var6], var5[var9]), 8));
         }

         var10 += var6;
      }

      SumSqrShift.silk_sum_sqr_shift(var0, var1, var11, var6);
      SumSqrShift.silk_sum_sqr_shift(var2, var3, var11, var6, var6);
   }

   static void silk_PLC_conceal(SilkChannelDecoder var0, SilkDecoderControl var1, short[] var2, int var3) {
      BoxedValueInt var14 = new BoxedValueInt(0);
      BoxedValueInt var15 = new BoxedValueInt(0);
      BoxedValueInt var16 = new BoxedValueInt(0);
      BoxedValueInt var17 = new BoxedValueInt(0);
      short[] var25 = new short[var0.ltp_mem_length];
      int[] var26 = new int[var0.ltp_mem_length + var0.frame_length];
      PLCStruct var27 = var0.sPLC;
      int[] var28 = new int[]{Inlines.silk_RSHIFT(var27.prevGain_Q16[0], 6), Inlines.silk_RSHIFT(var27.prevGain_Q16[1], 6)};
      if (var0.first_frame_after_reset != 0) {
         Arrays.MemSet(var27.prevLPC_Q12, (short)0, 16);
      }

      silk_PLC_energy(var14, var16, var15, var17, var0.exc_Q14, var28, var0.subfr_length, var0.nb_subfr);
      int var18;
      if (Inlines.silk_RSHIFT(var14.Val, var17.Val) < Inlines.silk_RSHIFT(var15.Val, var16.Val)) {
         var18 = Inlines.silk_max_int(0, (var27.nb_subfr - 1) * var27.subfr_length - 128);
      } else {
         var18 = Inlines.silk_max_int(0, var27.nb_subfr * var27.subfr_length - 128);
      }

      short[] var23 = var27.LTPCoef_Q14;
      short var22 = var27.randScale_Q14;
      short var11 = HARM_ATT_Q15[Inlines.silk_min_int(1, var0.lossCnt)];
      int var12;
      if (var0.prevSignalType == 2) {
         var12 = PLC_RAND_ATTENUATE_V_Q15[Inlines.silk_min_int(1, var0.lossCnt)];
      } else {
         var12 = PLC_RAND_ATTENUATE_UV_Q15[Inlines.silk_min_int(1, var0.lossCnt)];
      }

      BWExpander.silk_bwexpander(var27.prevLPC_Q12, var0.LPC_order, 64881);
      if (var0.lossCnt == 0) {
         var22 = 16384;
         if (var0.prevSignalType == 2) {
            for (int var4 = 0; var4 < 5; var4++) {
               var22 -= var23[var4];
            }

            var22 = Inlines.silk_max_16((short)3277, var22);
            var22 = (short)Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var22, var27.prevLTP_scale_Q14), 14);
         } else {
            int var29 = LPCInversePredGain.silk_LPC_inverse_pred_gain(var27.prevLPC_Q12, var0.LPC_order);
            int var30 = Inlines.silk_min_32(Inlines.silk_RSHIFT(1073741824, 3), var29);
            var30 = Inlines.silk_max_32(Inlines.silk_RSHIFT(1073741824, 8), var30);
            var30 = Inlines.silk_LSHIFT(var30, 3);
            var12 = Inlines.silk_RSHIFT(Inlines.silk_SMULWB(var30, var12), 14);
         }
      }

      int var10 = var27.rand_seed;
      int var7 = Inlines.silk_RSHIFT_ROUND(var27.pitchL_Q8, 8);
      int var9 = var0.ltp_mem_length;
      int var8 = var0.ltp_mem_length - var7 - var0.LPC_order - 2;
      Inlines.OpusAssert(var8 > 0);
      Filters.silk_LPC_analysis_filter(var25, var8, var0.outBuf, var8, var27.prevLPC_Q12, 0, var0.ltp_mem_length - var8, var0.LPC_order);
      int var13 = Inlines.silk_INVERSE32_varQ(var27.prevGain_Q16[1], 46);
      var13 = Inlines.silk_min(var13, 1073741823);

      for (int var31 = var8 + var0.LPC_order; var31 < var0.ltp_mem_length; var31++) {
         var26[var31] = Inlines.silk_SMULWB(var13, var25[var31]);
      }

      for (int var6 = 0; var6 < var0.nb_subfr; var6++) {
         int var19 = var9 - var7 + 2;

         for (int var32 = 0; var32 < var0.subfr_length; var32++) {
            int var21 = 2;
            var21 = Inlines.silk_SMLAWB(var21, var26[var19], var23[0]);
            var21 = Inlines.silk_SMLAWB(var21, var26[var19 - 1], var23[1]);
            var21 = Inlines.silk_SMLAWB(var21, var26[var19 - 2], var23[2]);
            var21 = Inlines.silk_SMLAWB(var21, var26[var19 - 3], var23[3]);
            var21 = Inlines.silk_SMLAWB(var21, var26[var19 - 4], var23[4]);
            var19++;
            var10 = Inlines.silk_RAND(var10);
            var8 = Inlines.silk_RSHIFT(var10, 25) & 127;
            var26[var9] = Inlines.silk_LSHIFT32(Inlines.silk_SMLAWB(var21, var0.exc_Q14[var18 + var8], var22), 2);
            var9++;
         }

         for (int var5 = 0; var5 < 5; var5++) {
            var23[var5] = (short)Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var11, var23[var5]), 15);
         }

         var22 = (short)Inlines.silk_RSHIFT(Inlines.silk_SMULBB(var22, var12), 15);
         var27.pitchL_Q8 = Inlines.silk_SMLAWB(var27.pitchL_Q8, var27.pitchL_Q8, 655);
         var27.pitchL_Q8 = Inlines.silk_min_32(var27.pitchL_Q8, Inlines.silk_LSHIFT(Inlines.silk_SMULBB(18, var0.fs_kHz), 8));
         var7 = Inlines.silk_RSHIFT_ROUND(var27.pitchL_Q8, 8);
      }

      int var24 = var0.ltp_mem_length - 16;
      System.arraycopy(var0.sLPC_Q14_buf, 0, var26, var24, 16);
      Inlines.OpusAssert(var0.LPC_order >= 10);

      for (int var33 = 0; var33 < var0.frame_length; var33++) {
         int var54 = var24 + 16 + var33;
         int var20 = Inlines.silk_RSHIFT(var0.LPC_order, 1);
         var20 = Inlines.silk_SMLAWB(var20, var26[var54 - 1], var27.prevLPC_Q12[0]);
         var20 = Inlines.silk_SMLAWB(var20, var26[var54 - 2], var27.prevLPC_Q12[1]);
         var20 = Inlines.silk_SMLAWB(var20, var26[var54 - 3], var27.prevLPC_Q12[2]);
         var20 = Inlines.silk_SMLAWB(var20, var26[var54 - 4], var27.prevLPC_Q12[3]);
         var20 = Inlines.silk_SMLAWB(var20, var26[var54 - 5], var27.prevLPC_Q12[4]);
         var20 = Inlines.silk_SMLAWB(var20, var26[var54 - 6], var27.prevLPC_Q12[5]);
         var20 = Inlines.silk_SMLAWB(var20, var26[var54 - 7], var27.prevLPC_Q12[6]);
         var20 = Inlines.silk_SMLAWB(var20, var26[var54 - 8], var27.prevLPC_Q12[7]);
         var20 = Inlines.silk_SMLAWB(var20, var26[var54 - 9], var27.prevLPC_Q12[8]);
         var20 = Inlines.silk_SMLAWB(var20, var26[var54 - 10], var27.prevLPC_Q12[9]);

         for (int var35 = 10; var35 < var0.LPC_order; var35++) {
            var20 = Inlines.silk_SMLAWB(var20, var26[var54 - var35 - 1], var27.prevLPC_Q12[var35]);
         }

         var26[var54] = Inlines.silk_ADD_LSHIFT32(var26[var54], var20, 4);
         var2[var3 + var33] = (short)Inlines.silk_SAT16(Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(Inlines.silk_SMULWW(var26[var54], var28[1]), 8)));
      }

      System.arraycopy(var26, var24 + var0.frame_length, var0.sLPC_Q14_buf, 0, 16);
      var27.rand_seed = var10;
      var27.randScale_Q14 = var22;

      for (int var34 = 0; var34 < 4; var34++) {
         var1.pitchL[var34] = var7;
      }
   }

   static void silk_PLC_glue_frames(SilkChannelDecoder var0, short[] var1, int var2, int var3) {
      BoxedValueInt var5 = new BoxedValueInt(0);
      BoxedValueInt var6 = new BoxedValueInt(0);
      PLCStruct var7 = var0.sPLC;
      if (var0.lossCnt != 0) {
         BoxedValueInt var8 = new BoxedValueInt(0);
         BoxedValueInt var9 = new BoxedValueInt(0);
         SumSqrShift.silk_sum_sqr_shift(var8, var9, var1, var2, var3);
         var7.conc_energy = var8.Val;
         var7.conc_energy_shift = var9.Val;
         var7.last_frame_lost = 1;
      } else {
         if (var0.sPLC.last_frame_lost != 0) {
            SumSqrShift.silk_sum_sqr_shift(var6, var5, var1, var2, var3);
            if (var5.Val > var7.conc_energy_shift) {
               var7.conc_energy = Inlines.silk_RSHIFT(var7.conc_energy, var5.Val - var7.conc_energy_shift);
            } else if (var5.Val < var7.conc_energy_shift) {
               var6.Val = Inlines.silk_RSHIFT(var6.Val, var7.conc_energy_shift - var5.Val);
            }

            if (var6.Val > var7.conc_energy) {
               int var13 = Inlines.silk_CLZ32(var7.conc_energy);
               var7.conc_energy = Inlines.silk_LSHIFT(var7.conc_energy, --var13);
               var6.Val = Inlines.silk_RSHIFT(var6.Val, Inlines.silk_max_32(24 - var13, 0));
               int var12 = Inlines.silk_DIV32(var7.conc_energy, Inlines.silk_max(var6.Val, 1));
               int var10 = Inlines.silk_LSHIFT(Inlines.silk_SQRT_APPROX(var12), 4);
               int var11 = Inlines.silk_DIV32_16(65536 - var10, var3);
               var11 = Inlines.silk_LSHIFT(var11, 2);

               for (int var4 = var2; var4 < var2 + var3; var4++) {
                  var1[var4] = (short)Inlines.silk_SMULWB(var10, var1[var4]);
                  var10 += var11;
                  if (var10 > 65536) {
                     break;
                  }
               }
            }
         }

         var7.last_frame_lost = 0;
      }
   }
}
