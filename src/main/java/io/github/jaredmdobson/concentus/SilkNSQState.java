package io.github.jaredmdobson.concentus;

class SilkNSQState {
   final short[] xq = new short[640];
   final int[] sLTP_shp_Q14 = new int[640];
   final int[] sLPC_Q14 = new int[80 + SilkConstants.NSQ_LPC_BUF_LENGTH];
   final int[] sAR2_Q14 = new int[16];
   int sLF_AR_shp_Q14 = 0;
   int lagPrev = 0;
   int sLTP_buf_idx = 0;
   int sLTP_shp_buf_idx = 0;
   int rand_seed = 0;
   int prev_gain_Q16 = 0;
   int rewhite_flag = 0;

   void Reset() {
      Arrays.MemSet(this.xq, (short)0, 640);
      Arrays.MemSet(this.sLTP_shp_Q14, 0, 640);
      Arrays.MemSet(this.sLPC_Q14, 0, 80 + SilkConstants.NSQ_LPC_BUF_LENGTH);
      Arrays.MemSet(this.sAR2_Q14, 0, 16);
      this.sLF_AR_shp_Q14 = 0;
      this.lagPrev = 0;
      this.sLTP_buf_idx = 0;
      this.sLTP_shp_buf_idx = 0;
      this.rand_seed = 0;
      this.prev_gain_Q16 = 0;
      this.rewhite_flag = 0;
   }

   void Assign(SilkNSQState var1) {
      this.sLF_AR_shp_Q14 = var1.sLF_AR_shp_Q14;
      this.lagPrev = var1.lagPrev;
      this.sLTP_buf_idx = var1.sLTP_buf_idx;
      this.sLTP_shp_buf_idx = var1.sLTP_shp_buf_idx;
      this.rand_seed = var1.rand_seed;
      this.prev_gain_Q16 = var1.prev_gain_Q16;
      this.rewhite_flag = var1.rewhite_flag;
      System.arraycopy(var1.xq, 0, this.xq, 0, 640);
      System.arraycopy(var1.sLTP_shp_Q14, 0, this.sLTP_shp_Q14, 0, 640);
      System.arraycopy(var1.sLPC_Q14, 0, this.sLPC_Q14, 0, 80 + SilkConstants.NSQ_LPC_BUF_LENGTH);
      System.arraycopy(var1.sAR2_Q14, 0, this.sAR2_Q14, 0, 16);
   }

   void silk_NSQ(
      SilkChannelEncoder var1,
      SideInfoIndices var2,
      int[] var3,
      byte[] var4,
      short[][] var5,
      short[] var6,
      short[] var7,
      int[] var8,
      int[] var9,
      int[] var10,
      int[] var11,
      int[] var12,
      int var13,
      int var14
   ) {
      int var28 = 0;
      int var29 = 0;
      this.rand_seed = var2.Seed;
      int var16 = this.lagPrev;
      Inlines.OpusAssert(this.prev_gain_Q16 != 0);
      short var26 = SilkTables.silk_Quantization_Offsets_Q10[var2.signalType >> 1][var2.quantOffsetType];
      byte var18;
      if (var2.NLSFInterpCoef_Q2 == 4) {
         var18 = 0;
      } else {
         var18 = 1;
      }

      int[] var23 = new int[var1.ltp_mem_length + var1.frame_length];
      short[] var24 = new short[var1.ltp_mem_length + var1.frame_length];
      int[] var27 = new int[var1.subfr_length];
      this.sLTP_shp_buf_idx = var1.ltp_mem_length;
      this.sLTP_buf_idx = var1.ltp_mem_length;
      int var22 = var1.ltp_mem_length;

      for (int var15 = 0; var15 < var1.nb_subfr; var15++) {
         int var19 = var15 >> 1 | 1 - var18;
         int var20 = var15 * 5;
         int var21 = var15 * 16;
         Inlines.OpusAssert(var8[var15] >= 0);
         int var25 = Inlines.silk_RSHIFT(var8[var15], 2);
         var25 |= Inlines.silk_LSHIFT(Inlines.silk_RSHIFT(var8[var15], 1), 16);
         this.rewhite_flag = 0;
         if (var2.signalType == 2) {
            var16 = var12[var15];
            if ((var15 & 3 - Inlines.silk_LSHIFT(var18, 1)) == 0) {
               int var17 = var1.ltp_mem_length - var16 - var1.predictLPCOrder - 2;
               Inlines.OpusAssert(var17 > 0);
               Filters.silk_LPC_analysis_filter(
                  var24, var17, this.xq, var17 + var15 * var1.subfr_length, var5[var19], 0, var1.ltp_mem_length - var17, var1.predictLPCOrder
               );
               this.rewhite_flag = 1;
               this.sLTP_buf_idx = var1.ltp_mem_length;
            }
         }

         this.silk_nsq_scale_states(var1, var3, var29, var27, var24, var23, var15, var14, var11, var12, var2.signalType);
         this.silk_noise_shape_quantizer(
            var2.signalType,
            var27,
            var4,
            var28,
            this.xq,
            var22,
            var23,
            var5[var19],
            var6,
            var20,
            var7,
            var21,
            var16,
            var25,
            var9[var15],
            var10[var15],
            var11[var15],
            var13,
            var26,
            var1.subfr_length,
            var1.shapingLPCOrder,
            var1.predictLPCOrder
         );
         var29 += var1.subfr_length;
         var28 += var1.subfr_length;
         var22 += var1.subfr_length;
      }

      this.lagPrev = var12[var1.nb_subfr - 1];
      Arrays.MemMove(this.xq, var1.frame_length, 0, var1.ltp_mem_length);
      Arrays.MemMove(this.sLTP_shp_Q14, var1.frame_length, 0, var1.ltp_mem_length);
   }

   private void silk_noise_shape_quantizer(
      int var1,
      int[] var2,
      byte[] var3,
      int var4,
      short[] var5,
      int var6,
      int[] var7,
      short[] var8,
      short[] var9,
      int var10,
      short[] var11,
      int var12,
      int var13,
      int var14,
      int var15,
      int var16,
      int var17,
      int var18,
      int var19,
      int var20,
      int var21,
      int var22
   ) {
      int var45 = this.sLTP_shp_buf_idx - var13 + 1;
      int var46 = this.sLTP_buf_idx - var13 + 2;
      int var40 = Inlines.silk_RSHIFT(var17, 6);
      int var44 = SilkConstants.NSQ_LPC_BUF_LENGTH - 1;

      for (int var23 = 0; var23 < var20; var23++) {
         this.rand_seed = Inlines.silk_RAND(this.rand_seed);
         Inlines.OpusAssert(var22 == 10 || var22 == 16);
         int var26 = Inlines.silk_RSHIFT(var22, 1);
         var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 0], var8[0]);
         var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 1], var8[1]);
         var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 2], var8[2]);
         var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 3], var8[3]);
         var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 4], var8[4]);
         var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 5], var8[5]);
         var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 6], var8[6]);
         var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 7], var8[7]);
         var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 8], var8[8]);
         var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 9], var8[9]);
         if (var22 == 16) {
            var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 10], var8[10]);
            var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 11], var8[11]);
            var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 12], var8[12]);
            var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 13], var8[13]);
            var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 14], var8[14]);
            var26 = Inlines.silk_SMLAWB(var26, this.sLPC_Q14[var44 - 15], var8[15]);
         }

         int var51;
         if (var1 == 2) {
            int var25 = 2;
            var25 = Inlines.silk_SMLAWB(var25, var7[var46], var9[var10]);
            var25 = Inlines.silk_SMLAWB(var25, var7[var46 - 1], var9[var10 + 1]);
            var25 = Inlines.silk_SMLAWB(var25, var7[var46 - 2], var9[var10 + 2]);
            var25 = Inlines.silk_SMLAWB(var25, var7[var46 - 3], var9[var10 + 3]);
            var51 = Inlines.silk_SMLAWB(var25, var7[var46 - 4], var9[var10 + 4]);
            var46++;
         } else {
            var51 = 0;
         }

         Inlines.OpusAssert((var21 & 1) == 0);
         int var42 = this.sLPC_Q14[var44];
         int var41 = this.sAR2_Q14[0];
         this.sAR2_Q14[0] = var42;
         int var27 = Inlines.silk_RSHIFT(var21, 1);
         var27 = Inlines.silk_SMLAWB(var27, var42, var11[var12]);

         for (byte var24 = 2; var24 < var21; var24 += 2) {
            var42 = this.sAR2_Q14[var24 - 1];
            this.sAR2_Q14[var24 - 1] = var41;
            var27 = Inlines.silk_SMLAWB(var27, var41, var11[var12 + var24 - 1]);
            var41 = this.sAR2_Q14[var24 + 0];
            this.sAR2_Q14[var24 + 0] = var42;
            var27 = Inlines.silk_SMLAWB(var27, var42, var11[var12 + var24]);
         }

         this.sAR2_Q14[var21 - 1] = var41;
         var27 = Inlines.silk_SMLAWB(var27, var41, var11[var12 + var21 - 1]);
         var27 = Inlines.silk_LSHIFT32(var27, 1);
         var27 = Inlines.silk_SMLAWB(var27, this.sLF_AR_shp_Q14, var15);
         int var29 = Inlines.silk_SMULWB(this.sLTP_shp_Q14[this.sLTP_shp_buf_idx - 1], var16);
         var29 = Inlines.silk_SMLAWT(var29, this.sLF_AR_shp_Q14, var16);
         Inlines.OpusAssert(var13 > 0 || var1 != 2);
         var41 = Inlines.silk_SUB32(Inlines.silk_LSHIFT32(var26, 2), var27);
         var41 = Inlines.silk_SUB32(var41, var29);
         if (var13 > 0) {
            int var28 = Inlines.silk_SMULWB(Inlines.silk_ADD32(this.sLTP_shp_Q14[var45], this.sLTP_shp_Q14[var45 - 2]), var14);
            var28 = Inlines.silk_SMLAWT(var28, this.sLTP_shp_Q14[var45 - 1], var14);
            var28 = Inlines.silk_LSHIFT(var28, 1);
            var45++;
            var42 = Inlines.silk_SUB32(var51, var28);
            var41 = Inlines.silk_ADD_LSHIFT32(var42, var41, 1);
            var41 = Inlines.silk_RSHIFT_ROUND(var41, 3);
         } else {
            var41 = Inlines.silk_RSHIFT_ROUND(var41, 2);
         }

         int var30 = Inlines.silk_SUB32(var2[var23], var41);
         if (this.rand_seed < 0) {
            var30 = -var30;
         }

         var30 = Inlines.silk_LIMIT_32(var30, -31744, 30720);
         int var33 = Inlines.silk_SUB32(var30, var19);
         int var32 = Inlines.silk_RSHIFT(var33, 10);
         int var34;
         int var35;
         int var36;
         if (var32 > 0) {
            int var77 = Inlines.silk_SUB32(Inlines.silk_LSHIFT(var32, 10), 80);
            var33 = Inlines.silk_ADD32(var77, var19);
            var34 = Inlines.silk_ADD32(var33, 1024);
            var35 = Inlines.silk_SMULBB(var33, var18);
            var36 = Inlines.silk_SMULBB(var34, var18);
         } else if (var32 == 0) {
            var33 = var19;
            var34 = Inlines.silk_ADD32(var33, 944);
            var35 = Inlines.silk_SMULBB(var33, var18);
            var36 = Inlines.silk_SMULBB(var34, var18);
         } else if (var32 == -1) {
            var34 = var19;
            var33 = Inlines.silk_SUB32(var34, 944);
            var35 = Inlines.silk_SMULBB(-var33, var18);
            var36 = Inlines.silk_SMULBB(var34, var18);
         } else {
            int var79 = Inlines.silk_ADD32(Inlines.silk_LSHIFT(var32, 10), 80);
            var33 = Inlines.silk_ADD32(var79, var19);
            var34 = Inlines.silk_ADD32(var33, 1024);
            var35 = Inlines.silk_SMULBB(-var33, var18);
            var36 = Inlines.silk_SMULBB(-var34, var18);
         }

         int var31 = Inlines.silk_SUB32(var30, var33);
         var35 = Inlines.silk_SMLABB(var35, var31, var31);
         var31 = Inlines.silk_SUB32(var30, var34);
         var36 = Inlines.silk_SMLABB(var36, var31, var31);
         if (var36 < var35) {
            var33 = var34;
         }

         var3[var4 + var23] = (byte)Inlines.silk_RSHIFT_ROUND(var33, 10);
         int var37 = Inlines.silk_LSHIFT(var33, 4);
         if (this.rand_seed < 0) {
            var37 = -var37;
         }

         int var38 = Inlines.silk_ADD_LSHIFT32(var37, var51, 1);
         int var39 = Inlines.silk_ADD_LSHIFT32(var38, var26, 4);
         var5[var6 + var23] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(Inlines.silk_SMULWW(var39, var40), 8));
         this.sLPC_Q14[++var44] = var39;
         int var43 = Inlines.silk_SUB_LSHIFT32(var39, var27, 2);
         this.sLF_AR_shp_Q14 = var43;
         this.sLTP_shp_Q14[this.sLTP_shp_buf_idx] = Inlines.silk_SUB_LSHIFT32(var43, var29, 2);
         var7[this.sLTP_buf_idx] = Inlines.silk_LSHIFT(var38, 1);
         this.sLTP_shp_buf_idx++;
         this.sLTP_buf_idx++;
         this.rand_seed = Inlines.silk_ADD32_ovflw(this.rand_seed, var3[var4 + var23]);
      }

      System.arraycopy(this.sLPC_Q14, var20, this.sLPC_Q14, 0, SilkConstants.NSQ_LPC_BUF_LENGTH);
   }

   private void silk_nsq_scale_states(
      SilkChannelEncoder var1, int[] var2, int var3, int[] var4, short[] var5, int[] var6, int var7, int var8, int[] var9, int[] var10, int var11
   ) {
      int var13 = var10[var7];
      int var15 = Inlines.silk_INVERSE32_varQ(Inlines.silk_max(var9[var7], 1), 47);
      Inlines.OpusAssert(var15 != 0);
      int var14;
      if (var9[var7] != this.prev_gain_Q16) {
         var14 = Inlines.silk_DIV32_varQ(this.prev_gain_Q16, var9[var7], 16);
      } else {
         var14 = 65536;
      }

      int var16 = Inlines.silk_RSHIFT_ROUND(var15, 8);

      for (int var12 = 0; var12 < var1.subfr_length; var12++) {
         var4[var12] = Inlines.silk_SMULWW(var2[var3 + var12], var16);
      }

      this.prev_gain_Q16 = var9[var7];
      if (this.rewhite_flag != 0) {
         if (var7 == 0) {
            var15 = Inlines.silk_LSHIFT(Inlines.silk_SMULWB(var15, var8), 2);
         }

         for (int var17 = this.sLTP_buf_idx - var13 - 2; var17 < this.sLTP_buf_idx; var17++) {
            Inlines.OpusAssert(var17 < 320);
            var6[var17] = Inlines.silk_SMULWB(var15, var5[var17]);
         }
      }

      if (var14 != 65536) {
         for (int var18 = this.sLTP_shp_buf_idx - var1.ltp_mem_length; var18 < this.sLTP_shp_buf_idx; var18++) {
            this.sLTP_shp_Q14[var18] = Inlines.silk_SMULWW(var14, this.sLTP_shp_Q14[var18]);
         }

         if (var11 == 2 && this.rewhite_flag == 0) {
            for (int var19 = this.sLTP_buf_idx - var13 - 2; var19 < this.sLTP_buf_idx; var19++) {
               var6[var19] = Inlines.silk_SMULWW(var14, var6[var19]);
            }
         }

         this.sLF_AR_shp_Q14 = Inlines.silk_SMULWW(var14, this.sLF_AR_shp_Q14);

         for (int var20 = 0; var20 < SilkConstants.NSQ_LPC_BUF_LENGTH; var20++) {
            this.sLPC_Q14[var20] = Inlines.silk_SMULWW(var14, this.sLPC_Q14[var20]);
         }

         for (int var21 = 0; var21 < 16; var21++) {
            this.sAR2_Q14[var21] = Inlines.silk_SMULWW(var14, this.sAR2_Q14[var21]);
         }
      }
   }

   void silk_NSQ_del_dec(
      SilkChannelEncoder var1,
      SideInfoIndices var2,
      int[] var3,
      byte[] var4,
      short[][] var5,
      short[] var6,
      short[] var7,
      int[] var8,
      int[] var9,
      int[] var10,
      int[] var11,
      int[] var12,
      int var13,
      int var14
   ) {
      int var26 = 0;
      int var36 = 0;
      int var17 = this.lagPrev;
      Inlines.OpusAssert(this.prev_gain_Q16 != 0);
      SilkNSQState.NSQ_del_dec_struct[] var37 = new SilkNSQState.NSQ_del_dec_struct[var1.nStatesDelayedDecision];

      for (int var39 = 0; var39 < var1.nStatesDelayedDecision; var39++) {
         var37[var39] = new SilkNSQState.NSQ_del_dec_struct(var1.shapingLPCOrder);
      }

      for (int var16 = 0; var16 < var1.nStatesDelayedDecision; var16++) {
         SilkNSQState.NSQ_del_dec_struct var38 = var37[var16];
         var38.Seed = var16 + var2.Seed & 3;
         var38.SeedInit = var38.Seed;
         var38.RD_Q10 = 0;
         var38.LF_AR_Q14 = this.sLF_AR_shp_Q14;
         var38.Shape_Q14[0] = this.sLTP_shp_Q14[var1.ltp_mem_length - 1];
         System.arraycopy(this.sLPC_Q14, 0, var38.sLPC_Q14, 0, SilkConstants.NSQ_LPC_BUF_LENGTH);
         System.arraycopy(this.sAR2_Q14, 0, var38.sAR2_Q14, 0, var1.shapingLPCOrder);
      }

      short var31 = SilkTables.silk_Quantization_Offsets_Q10[var2.signalType >> 1][var2.quantOffsetType];
      int var23 = 0;
      int var24 = Inlines.silk_min_int(32, var1.subfr_length);
      if (var2.signalType == 2) {
         for (int var43 = 0; var43 < var1.nb_subfr; var43++) {
            var24 = Inlines.silk_min_int(var24, var12[var43] - 2 - 1);
         }
      } else if (var17 > 0) {
         var24 = Inlines.silk_min_int(var24, var17 - 2 - 1);
      }

      byte var19;
      if (var2.NLSFInterpCoef_Q2 == 4) {
         var19 = 0;
      } else {
         var19 = 1;
      }

      int[] var28 = new int[var1.ltp_mem_length + var1.frame_length];
      short[] var29 = new short[var1.ltp_mem_length + var1.frame_length];
      int[] var34 = new int[var1.subfr_length];
      int[] var35 = new int[32];
      int var27 = var1.ltp_mem_length;
      this.sLTP_shp_buf_idx = var1.ltp_mem_length;
      this.sLTP_buf_idx = var1.ltp_mem_length;
      int var21 = 0;

      for (int var44 = 0; var44 < var1.nb_subfr; var44++) {
         int var25 = var44 >> 1 | 1 - var19;
         Inlines.OpusAssert(var8[var44] >= 0);
         int var30 = Inlines.silk_RSHIFT(var8[var44], 2);
         var30 |= Inlines.silk_LSHIFT(Inlines.silk_RSHIFT(var8[var44], 1), 16);
         this.rewhite_flag = 0;
         if (var2.signalType == 2) {
            var17 = var12[var44];
            if ((var44 & 3 - Inlines.silk_LSHIFT(var19, 1)) == 0) {
               if (var44 == 2) {
                  int var32 = var37[0].RD_Q10;
                  int var20 = 0;

                  for (int var15 = 1; var15 < var1.nStatesDelayedDecision; var15++) {
                     if (var37[var15].RD_Q10 < var32) {
                        var32 = var37[var15].RD_Q10;
                        var20 = var15;
                     }
                  }

                  for (int var40 = 0; var40 < var1.nStatesDelayedDecision; var40++) {
                     if (var40 != var20) {
                        var37[var40].RD_Q10 += 134217727;
                        Inlines.OpusAssert(var37[var40].RD_Q10 >= 0);
                     }
                  }

                  SilkNSQState.NSQ_del_dec_struct var50 = var37[var20];
                  int var22 = var23 + var24;

                  for (int var41 = 0; var41 < var24; var41++) {
                     var22 = var22 - 1 & 31;
                     var4[var26 + var41 - var24] = (byte)Inlines.silk_RSHIFT_ROUND(var50.Q_Q10[var22], 10);
                     this.xq[var27 + var41 - var24] = (short)Inlines.silk_SAT16(
                        Inlines.silk_RSHIFT_ROUND(Inlines.silk_SMULWW(var50.Xq_Q14[var22], var11[1]), 14)
                     );
                     this.sLTP_shp_Q14[this.sLTP_shp_buf_idx - var24 + var41] = var50.Shape_Q14[var22];
                  }

                  var21 = 0;
               }

               int var18 = var1.ltp_mem_length - var17 - var1.predictLPCOrder - 2;
               Inlines.OpusAssert(var18 > 0);
               Filters.silk_LPC_analysis_filter(
                  var29, var18, this.xq, var18 + var44 * var1.subfr_length, var5[var25], 0, var1.ltp_mem_length - var18, var1.predictLPCOrder
               );
               this.sLTP_buf_idx = var1.ltp_mem_length;
               this.rewhite_flag = 1;
            }
         }

         this.silk_nsq_del_dec_scale_states(
            var1, var37, var3, var36, var34, var29, var28, var44, var1.nStatesDelayedDecision, var14, var11, var12, var2.signalType, var24
         );
         BoxedValueInt var52 = new BoxedValueInt(var23);
         this.silk_noise_shape_quantizer_del_dec(
            var37,
            var2.signalType,
            var34,
            var4,
            var26,
            this.xq,
            var27,
            var28,
            var35,
            var5[var25],
            var6,
            var44 * 5,
            var7,
            var44 * 16,
            var17,
            var30,
            var9[var44],
            var10[var44],
            var11[var44],
            var13,
            var31,
            var1.subfr_length,
            var21++,
            var1.shapingLPCOrder,
            var1.predictLPCOrder,
            var1.warping_Q16,
            var1.nStatesDelayedDecision,
            var52,
            var24
         );
         var23 = var52.Val;
         var36 += var1.subfr_length;
         var26 += var1.subfr_length;
         var27 += var1.subfr_length;
      }

      int var49 = var37[0].RD_Q10;
      int var46 = 0;

      for (int var45 = 1; var45 < var1.nStatesDelayedDecision; var45++) {
         if (var37[var45].RD_Q10 < var49) {
            var49 = var37[var45].RD_Q10;
            var46 = var45;
         }
      }

      SilkNSQState.NSQ_del_dec_struct var51 = var37[var46];
      var2.Seed = (byte)var51.SeedInit;
      int var47 = var23 + var24;
      int var33 = Inlines.silk_RSHIFT32(var11[var1.nb_subfr - 1], 6);

      for (int var42 = 0; var42 < var24; var42++) {
         var47 = var47 - 1 & 31;
         var4[var26 + var42 - var24] = (byte)Inlines.silk_RSHIFT_ROUND(var51.Q_Q10[var47], 10);
         this.xq[var27 + var42 - var24] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(Inlines.silk_SMULWW(var51.Xq_Q14[var47], var33), 8));
         this.sLTP_shp_Q14[this.sLTP_shp_buf_idx - var24 + var42] = var51.Shape_Q14[var47];
      }

      System.arraycopy(var51.sLPC_Q14, var1.subfr_length, this.sLPC_Q14, 0, SilkConstants.NSQ_LPC_BUF_LENGTH);
      System.arraycopy(var51.sAR2_Q14, 0, this.sAR2_Q14, 0, var1.shapingLPCOrder);
      this.sLF_AR_shp_Q14 = var51.LF_AR_Q14;
      this.lagPrev = var12[var1.nb_subfr - 1];
      Arrays.MemMove(this.xq, var1.frame_length, 0, var1.ltp_mem_length);
      Arrays.MemMove(this.sLTP_shp_Q14, var1.frame_length, 0, var1.ltp_mem_length);
   }

   private void silk_noise_shape_quantizer_del_dec(
      SilkNSQState.NSQ_del_dec_struct[] var1,
      int var2,
      int[] var3,
      byte[] var4,
      int var5,
      short[] var6,
      int var7,
      int[] var8,
      int[] var9,
      short[] var10,
      short[] var11,
      int var12,
      short[] var13,
      int var14,
      int var15,
      int var16,
      int var17,
      int var18,
      int var19,
      int var20,
      int var21,
      int var22,
      int var23,
      int var24,
      int var25,
      int var26,
      int var27,
      BoxedValueInt var28,
      int var29
   ) {
      Inlines.OpusAssert(var27 > 0);
      SilkNSQState.NSQ_sample_struct[] var62 = new SilkNSQState.NSQ_sample_struct[2 * var27];

      for (int var66 = 0; var66 < 2 * var27; var66++) {
         var62[var66] = new SilkNSQState.NSQ_sample_struct();
      }

      int var60 = this.sLTP_shp_buf_idx - var15 + 1;
      int var59 = this.sLTP_buf_idx - var15 + 2;
      int var55 = Inlines.silk_RSHIFT(var19, 6);

      for (int var30 = 0; var30 < var22; var30++) {
         int var77;
         if (var2 == 2) {
            int var38 = 2;
            var38 = Inlines.silk_SMLAWB(var38, var8[var59], var11[var12 + 0]);
            var38 = Inlines.silk_SMLAWB(var38, var8[var59 - 1], var11[var12 + 1]);
            var38 = Inlines.silk_SMLAWB(var38, var8[var59 - 2], var11[var12 + 2]);
            var38 = Inlines.silk_SMLAWB(var38, var8[var59 - 3], var11[var12 + 3]);
            var38 = Inlines.silk_SMLAWB(var38, var8[var59 - 4], var11[var12 + 4]);
            var77 = Inlines.silk_LSHIFT(var38, 1);
            var59++;
         } else {
            var77 = 0;
         }

         int var101;
         if (var15 > 0) {
            var101 = Inlines.silk_SMULWB(Inlines.silk_ADD32(this.sLTP_shp_Q14[var60], this.sLTP_shp_Q14[var60 - 2]), var16);
            var101 = Inlines.silk_SMLAWT(var101, this.sLTP_shp_Q14[var60 - 1], var16);
            var101 = Inlines.silk_SUB_LSHIFT32(var77, var101, 2);
            var60++;
         } else {
            var101 = 0;
         }

         for (int var32 = 0; var32 < var27; var32++) {
            SilkNSQState.NSQ_del_dec_struct var63 = var1[var32];
            int[] var125 = var63.sAR2_Q14;
            int var64 = 2 * var32;
            int var65 = var64 + 1;
            var63.Seed = Inlines.silk_RAND(var63.Seed);
            int var61 = SilkConstants.NSQ_LPC_BUF_LENGTH - 1 + var30;
            Inlines.OpusAssert(var25 == 10 || var25 == 16);
            int var39 = Inlines.silk_RSHIFT(var25, 1);
            var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61], var10[0]);
            var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 1], var10[1]);
            var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 2], var10[2]);
            var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 3], var10[3]);
            var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 4], var10[4]);
            var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 5], var10[5]);
            var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 6], var10[6]);
            var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 7], var10[7]);
            var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 8], var10[8]);
            var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 9], var10[9]);
            if (var25 == 16) {
               var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 10], var10[10]);
               var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 11], var10[11]);
               var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 12], var10[12]);
               var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 13], var10[13]);
               var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 14], var10[14]);
               var39 = Inlines.silk_SMLAWB(var39, var63.sLPC_Q14[var61 - 15], var10[15]);
            }

            var39 = Inlines.silk_LSHIFT(var39, 4);
            Inlines.OpusAssert((var24 & 1) == 0);
            int var57 = Inlines.silk_SMLAWB(var63.sLPC_Q14[var61], var125[0], var26);
            int var56 = Inlines.silk_SMLAWB(var125[0], var125[1] - var57, var26);
            var125[0] = var57;
            int var40 = Inlines.silk_RSHIFT(var24, 1);
            var40 = Inlines.silk_SMLAWB(var40, var57, var13[var14]);

            for (byte var31 = 2; var31 < var24; var31 += 2) {
               var57 = Inlines.silk_SMLAWB(var125[var31 - 1], var125[var31 + 0] - var56, var26);
               var125[var31 - 1] = var56;
               var40 = Inlines.silk_SMLAWB(var40, var56, var13[var14 + var31 - 1]);
               var56 = Inlines.silk_SMLAWB(var125[var31 + 0], var125[var31 + 1] - var57, var26);
               var125[var31 + 0] = var57;
               var40 = Inlines.silk_SMLAWB(var40, var57, var13[var14 + var31]);
            }

            var125[var24 - 1] = var56;
            var40 = Inlines.silk_SMLAWB(var40, var56, var13[var14 + var24 - 1]);
            var40 = Inlines.silk_LSHIFT(var40, 1);
            var40 = Inlines.silk_SMLAWB(var40, var63.LF_AR_Q14, var17);
            var40 = Inlines.silk_LSHIFT(var40, 2);
            int var42 = Inlines.silk_SMULWB(var63.Shape_Q14[var28.Val], var18);
            var42 = Inlines.silk_SMLAWT(var42, var63.LF_AR_Q14, var18);
            var42 = Inlines.silk_LSHIFT(var42, 2);
            var56 = Inlines.silk_ADD32(var40, var42);
            var57 = Inlines.silk_ADD32(var101, var39);
            var56 = Inlines.silk_SUB32(var57, var56);
            var56 = Inlines.silk_RSHIFT_ROUND(var56, 4);
            int var43 = Inlines.silk_SUB32(var3[var30], var56);
            if (var63.Seed < 0) {
               var43 = -var43;
            }

            var43 = Inlines.silk_LIMIT_32(var43, -31744, 30720);
            int var50 = Inlines.silk_SUB32(var43, var21);
            int var49 = Inlines.silk_RSHIFT(var50, 10);
            int var45;
            int var46;
            int var51;
            if (var49 > 0) {
               int var109 = Inlines.silk_SUB32(Inlines.silk_LSHIFT(var49, 10), 80);
               var50 = Inlines.silk_ADD32(var109, var21);
               var51 = Inlines.silk_ADD32(var50, 1024);
               var45 = Inlines.silk_SMULBB(var50, var20);
               var46 = Inlines.silk_SMULBB(var51, var20);
            } else if (var49 == 0) {
               var50 = var21;
               var51 = Inlines.silk_ADD32(var50, 944);
               var45 = Inlines.silk_SMULBB(var50, var20);
               var46 = Inlines.silk_SMULBB(var51, var20);
            } else if (var49 == -1) {
               var51 = var21;
               var50 = Inlines.silk_SUB32(var51, 944);
               var45 = Inlines.silk_SMULBB(-var50, var20);
               var46 = Inlines.silk_SMULBB(var51, var20);
            } else {
               int var111 = Inlines.silk_ADD32(Inlines.silk_LSHIFT(var49, 10), 80);
               var50 = Inlines.silk_ADD32(var111, var21);
               var51 = Inlines.silk_ADD32(var50, 1024);
               var45 = Inlines.silk_SMULBB(-var50, var20);
               var46 = Inlines.silk_SMULBB(-var51, var20);
            }

            int var44 = Inlines.silk_SUB32(var43, var50);
            var45 = Inlines.silk_RSHIFT(Inlines.silk_SMLABB(var45, var44, var44), 10);
            var44 = Inlines.silk_SUB32(var43, var51);
            var46 = Inlines.silk_RSHIFT(Inlines.silk_SMLABB(var46, var44, var44), 10);
            if (var45 < var46) {
               var62[var64].RD_Q10 = Inlines.silk_ADD32(var63.RD_Q10, var45);
               var62[var65].RD_Q10 = Inlines.silk_ADD32(var63.RD_Q10, var46);
               var62[var64].Q_Q10 = var50;
               var62[var65].Q_Q10 = var51;
            } else {
               var62[var64].RD_Q10 = Inlines.silk_ADD32(var63.RD_Q10, var46);
               var62[var65].RD_Q10 = Inlines.silk_ADD32(var63.RD_Q10, var45);
               var62[var64].Q_Q10 = var51;
               var62[var65].Q_Q10 = var50;
            }

            int var52 = Inlines.silk_LSHIFT32(var62[var64].Q_Q10, 4);
            if (var63.Seed < 0) {
               var52 = -var52;
            }

            int var53 = Inlines.silk_ADD32(var52, var77);
            int var54 = Inlines.silk_ADD32(var53, var39);
            int var58 = Inlines.silk_SUB32(var54, var40);
            var62[var64].sLTP_shp_Q14 = Inlines.silk_SUB32(var58, var42);
            var62[var64].LF_AR_Q14 = var58;
            var62[var64].LPC_exc_Q14 = var53;
            var62[var64].xq_Q14 = var54;
            var52 = Inlines.silk_LSHIFT32(var62[var65].Q_Q10, 4);
            if (var63.Seed < 0) {
               var52 = -var52;
            }

            var53 = Inlines.silk_ADD32(var52, var77);
            var54 = Inlines.silk_ADD32(var53, var39);
            var58 = Inlines.silk_SUB32(var54, var40);
            var62[var65].sLTP_shp_Q14 = Inlines.silk_SUB32(var58, var42);
            var62[var65].LF_AR_Q14 = var58;
            var62[var65].LPC_exc_Q14 = var53;
            var62[var65].xq_Q14 = var54;
         }

         var28.Val = var28.Val - 1 & 31;
         int var36 = var28.Val + var29 & 31;
         int var47 = var62[0].RD_Q10;
         int var33 = 0;

         for (int var67 = 1; var67 < var27; var67++) {
            if (var62[var67 * 2].RD_Q10 < var47) {
               var47 = var62[var67 * 2].RD_Q10;
               var33 = var67;
            }
         }

         int var37 = var1[var33].RandState[var36];

         for (int var68 = 0; var68 < var27; var68++) {
            if (var1[var68].RandState[var36] != var37) {
               int var126 = var68 * 2;
               var62[var126].RD_Q10 = Inlines.silk_ADD32(var62[var126].RD_Q10, 134217727);
               var62[var126 + 1].RD_Q10 = Inlines.silk_ADD32(var62[var126 + 1].RD_Q10, 134217727);
               Inlines.OpusAssert(var62[var126].RD_Q10 >= 0);
            }
         }

         int var48 = var62[0].RD_Q10;
         var47 = var62[1].RD_Q10;
         int var35 = 0;
         int var34 = 0;

         for (int var69 = 1; var69 < var27; var69++) {
            int var127 = var69 * 2;
            if (var62[var127].RD_Q10 > var48) {
               var48 = var62[var127].RD_Q10;
               var35 = var69;
            }

            if (var62[var127 + 1].RD_Q10 < var47) {
               var47 = var62[var127 + 1].RD_Q10;
               var34 = var69;
            }
         }

         if (var47 < var48) {
            var1[var35].PartialCopyFrom(var1[var34], var30);
            var62[var35 * 2].Assign(var62[var34 * 2 + 1]);
         }

         SilkNSQState.NSQ_del_dec_struct var121 = var1[var33];
         if (var23 > 0 || var30 >= var29) {
            var4[var5 + var30 - var29] = (byte)Inlines.silk_RSHIFT_ROUND(var121.Q_Q10[var36], 10);
            var6[var7 + var30 - var29] = (short)Inlines.silk_SAT16(Inlines.silk_RSHIFT_ROUND(Inlines.silk_SMULWW(var121.Xq_Q14[var36], var9[var36]), 8));
            this.sLTP_shp_Q14[this.sLTP_shp_buf_idx - var29] = var121.Shape_Q14[var36];
            var8[this.sLTP_buf_idx - var29] = var121.Pred_Q15[var36];
         }

         this.sLTP_shp_buf_idx++;
         this.sLTP_buf_idx++;

         for (int var70 = 0; var70 < var27; var70++) {
            var121 = var1[var70];
            int var124 = var70 * 2;
            var121.LF_AR_Q14 = var62[var124].LF_AR_Q14;
            var121.sLPC_Q14[SilkConstants.NSQ_LPC_BUF_LENGTH + var30] = var62[var124].xq_Q14;
            var121.Xq_Q14[var28.Val] = var62[var124].xq_Q14;
            var121.Q_Q10[var28.Val] = var62[var124].Q_Q10;
            var121.Pred_Q15[var28.Val] = Inlines.silk_LSHIFT32(var62[var124].LPC_exc_Q14, 1);
            var121.Shape_Q14[var28.Val] = var62[var124].sLTP_shp_Q14;
            var121.Seed = Inlines.silk_ADD32_ovflw(var121.Seed, Inlines.silk_RSHIFT_ROUND(var62[var124].Q_Q10, 10));
            var121.RandState[var28.Val] = var121.Seed;
            var121.RD_Q10 = var62[var124].RD_Q10;
         }

         var9[var28.Val] = var55;
      }

      for (int var71 = 0; var71 < var27; var71++) {
         SilkNSQState.NSQ_del_dec_struct var123 = var1[var71];
         System.arraycopy(var123.sLPC_Q14, var22, var123.sLPC_Q14, 0, SilkConstants.NSQ_LPC_BUF_LENGTH);
      }
   }

   private void silk_nsq_del_dec_scale_states(
      SilkChannelEncoder var1,
      SilkNSQState.NSQ_del_dec_struct[] var2,
      int[] var3,
      int var4,
      int[] var5,
      short[] var6,
      int[] var7,
      int var8,
      int var9,
      int var10,
      int[] var11,
      int[] var12,
      int var13,
      int var14
   ) {
      int var17 = var12[var8];
      int var19 = Inlines.silk_INVERSE32_varQ(Inlines.silk_max(var11[var8], 1), 47);
      Inlines.OpusAssert(var19 != 0);
      int var18;
      if (var11[var8] != this.prev_gain_Q16) {
         var18 = Inlines.silk_DIV32_varQ(this.prev_gain_Q16, var11[var8], 16);
      } else {
         var18 = 65536;
      }

      int var20 = Inlines.silk_RSHIFT_ROUND(var19, 8);

      for (int var15 = 0; var15 < var1.subfr_length; var15++) {
         var5[var15] = Inlines.silk_SMULWW(var3[var4 + var15], var20);
      }

      this.prev_gain_Q16 = var11[var8];
      if (this.rewhite_flag != 0) {
         if (var8 == 0) {
            var19 = Inlines.silk_LSHIFT(Inlines.silk_SMULWB(var19, var10), 2);
         }

         for (int var22 = this.sLTP_buf_idx - var17 - 2; var22 < this.sLTP_buf_idx; var22++) {
            Inlines.OpusAssert(var22 < 320);
            var7[var22] = Inlines.silk_SMULWB(var19, var6[var22]);
         }
      }

      if (var18 != 65536) {
         for (int var23 = this.sLTP_shp_buf_idx - var1.ltp_mem_length; var23 < this.sLTP_shp_buf_idx; var23++) {
            this.sLTP_shp_Q14[var23] = Inlines.silk_SMULWW(var18, this.sLTP_shp_Q14[var23]);
         }

         if (var13 == 2 && this.rewhite_flag == 0) {
            for (int var24 = this.sLTP_buf_idx - var17 - 2; var24 < this.sLTP_buf_idx - var14; var24++) {
               var7[var24] = Inlines.silk_SMULWW(var18, var7[var24]);
            }
         }

         for (int var16 = 0; var16 < var9; var16++) {
            SilkNSQState.NSQ_del_dec_struct var21 = var2[var16];
            var21.LF_AR_Q14 = Inlines.silk_SMULWW(var18, var21.LF_AR_Q14);

            for (int var25 = 0; var25 < SilkConstants.NSQ_LPC_BUF_LENGTH; var25++) {
               var21.sLPC_Q14[var25] = Inlines.silk_SMULWW(var18, var21.sLPC_Q14[var25]);
            }

            for (int var26 = 0; var26 < var1.shapingLPCOrder; var26++) {
               var21.sAR2_Q14[var26] = Inlines.silk_SMULWW(var18, var21.sAR2_Q14[var26]);
            }

            for (int var27 = 0; var27 < 32; var27++) {
               var21.Pred_Q15[var27] = Inlines.silk_SMULWW(var18, var21.Pred_Q15[var27]);
               var21.Shape_Q14[var27] = Inlines.silk_SMULWW(var18, var21.Shape_Q14[var27]);
            }
         }
      }
   }

   class NSQ_del_dec_struct {
      final int[] sLPC_Q14 = new int[80 + SilkConstants.NSQ_LPC_BUF_LENGTH];
      final int[] RandState = new int[32];
      final int[] Q_Q10 = new int[32];
      final int[] Xq_Q14 = new int[32];
      final int[] Pred_Q15 = new int[32];
      final int[] Shape_Q14 = new int[32];
      int[] sAR2_Q14;
      int LF_AR_Q14 = 0;
      int Seed = 0;
      int SeedInit = 0;
      int RD_Q10 = 0;

      NSQ_del_dec_struct(int var2) {
         this.sAR2_Q14 = new int[var2];
      }

      void PartialCopyFrom(SilkNSQState.NSQ_del_dec_struct var1, int var2) {
         System.arraycopy(var1.sLPC_Q14, var2, this.sLPC_Q14, var2, 80 + SilkConstants.NSQ_LPC_BUF_LENGTH - var2);
         System.arraycopy(var1.RandState, 0, this.RandState, 0, 32);
         System.arraycopy(var1.Q_Q10, 0, this.Q_Q10, 0, 32);
         System.arraycopy(var1.Xq_Q14, 0, this.Xq_Q14, 0, 32);
         System.arraycopy(var1.Pred_Q15, 0, this.Pred_Q15, 0, 32);
         System.arraycopy(var1.Shape_Q14, 0, this.Shape_Q14, 0, 32);
         System.arraycopy(var1.sAR2_Q14, 0, this.sAR2_Q14, 0, this.sAR2_Q14.length);
         this.LF_AR_Q14 = var1.LF_AR_Q14;
         this.Seed = var1.Seed;
         this.SeedInit = var1.SeedInit;
         this.RD_Q10 = var1.RD_Q10;
      }

      void Assign(SilkNSQState.NSQ_del_dec_struct var1) {
         this.PartialCopyFrom(var1, 0);
      }
   }

   class NSQ_sample_struct {
      int Q_Q10;
      int RD_Q10;
      int xq_Q14;
      int LF_AR_Q14;
      int sLTP_shp_Q14;
      int LPC_exc_Q14;

      private NSQ_sample_struct() {
      }

      void Assign(SilkNSQState.NSQ_sample_struct var1) {
         this.Q_Q10 = var1.Q_Q10;
         this.RD_Q10 = var1.RD_Q10;
         this.xq_Q14 = var1.xq_Q14;
         this.LF_AR_Q14 = var1.LF_AR_Q14;
         this.sLTP_shp_Q14 = var1.sLTP_shp_Q14;
         this.LPC_exc_Q14 = var1.LPC_exc_Q14;
      }
   }
}
