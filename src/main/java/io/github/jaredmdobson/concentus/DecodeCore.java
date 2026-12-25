package io.github.jaredmdobson.concentus;

class DecodeCore {
   static void silk_decode_core(SilkChannelDecoder var0, SilkDecoderControl var1, short[] var2, int var3, short[] var4) {
      int var7 = 0;
      short[] var13 = var1.LTPCoef_Q14;
      Inlines.OpusAssert(var0.prev_gain_Q16 != 0);
      short[] var16 = new short[var0.ltp_mem_length];
      int[] var17 = new int[var0.ltp_mem_length + var0.frame_length];
      int[] var29 = new int[var0.subfr_length];
      int[] var30 = new int[var0.subfr_length + 16];
      short var24 = SilkTables.silk_Quantization_Offsets_Q10[var0.indices.signalType >> 1][var0.indices.quantOffsetType];
      boolean var10;
      if (var0.indices.NLSFInterpCoef_Q2 < 4) {
         var10 = true;
      } else {
         var10 = false;
      }

      int var23 = var0.indices.Seed;

      for (int var5 = 0; var5 < var0.frame_length; var5++) {
         var23 = Inlines.silk_RAND(var23);
         var0.exc_Q14[var5] = Inlines.silk_LSHIFT(var4[var5], 14);
         if (var0.exc_Q14[var5] > 0) {
            var0.exc_Q14[var5] = var0.exc_Q14[var5] - 1280;
         } else if (var0.exc_Q14[var5] < 0) {
            var0.exc_Q14[var5] = var0.exc_Q14[var5] + 1280;
         }

         var0.exc_Q14[var5] = var0.exc_Q14[var5] + (var24 << 4);
         if (var23 < 0) {
            var0.exc_Q14[var5] = -var0.exc_Q14[var5];
         }

         var23 = Inlines.silk_ADD32_ovflw(var23, var4[var5]);
      }

      System.arraycopy(var0.sLPC_Q14_buf, 0, var30, 0, 16);
      int var26 = 0;
      int var15 = var3;
      int var9 = var0.ltp_mem_length;

      for (int var6 = 0; var6 < var0.nb_subfr; var6++) {
         int[] var27 = var29;
         int var28 = 0;
         short[] var12 = var1.PredCoef_Q12[var6 >> 1];
         int var14 = var6 * 5;
         byte var11 = var0.indices.signalType;
         int var20 = Inlines.silk_RSHIFT(var1.Gains_Q16[var6], 6);
         int var21 = Inlines.silk_INVERSE32_varQ(var1.Gains_Q16[var6], 47);
         int var22;
         if (var1.Gains_Q16[var6] != var0.prev_gain_Q16) {
            var22 = Inlines.silk_DIV32_varQ(var0.prev_gain_Q16, var1.Gains_Q16[var6], 16);

            for (int var31 = 0; var31 < 16; var31++) {
               var30[var31] = Inlines.silk_SMULWW(var22, var30[var31]);
            }
         } else {
            var22 = 65536;
         }

         Inlines.OpusAssert(var21 != 0);
         var0.prev_gain_Q16 = var1.Gains_Q16[var6];
         if (var0.lossCnt != 0 && var0.prevSignalType == 2 && var0.indices.signalType != 2 && var6 < 2) {
            Arrays.MemSetWithOffset(var13, (short)0, var14, 5);
            var13[var14 + 2] = 4096;
            var11 = 2;
            var1.pitchL[var6] = var0.lagPrev;
         }

         if (var11 == 2) {
            var7 = var1.pitchL[var6];
            if (var6 == 0 || var6 == 2 && var10) {
               int var8 = var0.ltp_mem_length - var7 - var0.LPC_order - 2;
               Inlines.OpusAssert(var8 > 0);
               if (var6 == 2) {
                  System.arraycopy(var2, var3, var0.outBuf, var0.ltp_mem_length, 2 * var0.subfr_length);
               }

               Filters.silk_LPC_analysis_filter(var16, var8, var0.outBuf, var8 + var6 * var0.subfr_length, var12, 0, var0.ltp_mem_length - var8, var0.LPC_order);
               if (var6 == 0) {
                  var21 = Inlines.silk_LSHIFT(Inlines.silk_SMULWB(var21, var1.LTP_scale_Q14), 2);
               }

               for (int var33 = 0; var33 < var7 + 2; var33++) {
                  var17[var9 - var33 - 1] = Inlines.silk_SMULWB(var21, var16[var0.ltp_mem_length - var33 - 1]);
               }
            } else if (var22 != 65536) {
               for (int var32 = 0; var32 < var7 + 2; var32++) {
                  var17[var9 - var32 - 1] = Inlines.silk_SMULWW(var22, var17[var9 - var32 - 1]);
               }
            }
         }

         if (var11 == 2) {
            int var25 = var9 - var7 + 2;

            for (int var34 = 0; var34 < var0.subfr_length; var34++) {
               int var18 = 2;
               var18 = Inlines.silk_SMLAWB(var18, var17[var25], var13[var14]);
               var18 = Inlines.silk_SMLAWB(var18, var17[var25 - 1], var13[var14 + 1]);
               var18 = Inlines.silk_SMLAWB(var18, var17[var25 - 2], var13[var14 + 2]);
               var18 = Inlines.silk_SMLAWB(var18, var17[var25 - 3], var13[var14 + 3]);
               var18 = Inlines.silk_SMLAWB(var18, var17[var25 - 4], var13[var14 + 4]);
               var25++;
               var27[var28 + var34] = Inlines.silk_ADD_LSHIFT32(var0.exc_Q14[var26 + var34], var18, 1);
               var17[var9] = Inlines.silk_LSHIFT(var27[var28 + var34], 1);
               var9++;
            }
         } else {
            var27 = var0.exc_Q14;
            var28 = var26;
         }

         for (int var35 = 0; var35 < var0.subfr_length; var35++) {
            Inlines.OpusAssert(var0.LPC_order == 10 || var0.LPC_order == 16);
            int var19 = Inlines.silk_RSHIFT(var0.LPC_order, 1);
            var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 1], var12[0]);
            var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 2], var12[1]);
            var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 3], var12[2]);
            var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 4], var12[3]);
            var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 5], var12[4]);
            var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 6], var12[5]);
            var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 7], var12[6]);
            var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 8], var12[7]);
            var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 9], var12[8]);
            var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 10], var12[9]);
            if (var0.LPC_order == 16) {
               var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 11], var12[10]);
               var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 12], var12[11]);
               var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 13], var12[12]);
               var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 14], var12[13]);
               var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 15], var12[14]);
               var19 = Inlines.silk_SMLAWB(var19, var30[16 + var35 - 16], var12[15]);
            }

            var30[16 + var35] = Inlines.silk_ADD_LSHIFT32(var27[var28 + var35], var19, 4);
            var2[var15 + var35] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(Inlines.silk_SMULWW(var30[16 + var35], var20), 8));
         }

         System.arraycopy(var30, var0.subfr_length, var30, 0, 16);
         var26 += var0.subfr_length;
         var15 += var0.subfr_length;
      }

      System.arraycopy(var30, 0, var0.sLPC_Q14_buf, 0, 16);
   }
}
