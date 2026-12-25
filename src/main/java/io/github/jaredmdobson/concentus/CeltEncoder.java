package io.github.jaredmdobson.concentus;

class CeltEncoder {
   CeltMode mode = null;
   int channels = 0;
   int stream_channels = 0;
   int force_intra = 0;
   int clip = 0;
   int disable_pf = 0;
   int complexity = 0;
   int upsample = 0;
   int start = 0;
   int end = 0;
   int bitrate = 0;
   int vbr = 0;
   int signalling = 0;
   int constrained_vbr = 0;
   int loss_rate = 0;
   int lsb_depth = 0;
   OpusFramesize variable_duration = OpusFramesize.OPUS_FRAMESIZE_UNKNOWN;
   int lfe = 0;
   int rng = 0;
   int spread_decision = 0;
   int delayedIntra = 0;
   int tonal_average = 0;
   int lastCodedBands = 0;
   int hf_average = 0;
   int tapset_decision = 0;
   int prefilter_period = 0;
   int prefilter_gain = 0;
   int prefilter_tapset = 0;
   int consec_transient = 0;
   AnalysisInfo analysis = new AnalysisInfo();
   final int[] preemph_memE = new int[2];
   final int[] preemph_memD = new int[2];
   int vbr_reservoir = 0;
   int vbr_drift = 0;
   int vbr_offset = 0;
   int vbr_count = 0;
   int overlap_max = 0;
   int stereo_saving = 0;
   int intensity = 0;
   int[] energy_mask = null;
   int spec_avg = 0;
   int[][] in_mem = (int[][])null;
   int[][] prefilter_mem = (int[][])null;
   int[][] oldBandE = (int[][])null;
   int[][] oldLogE = (int[][])null;
   int[][] oldLogE2 = (int[][])null;

   private void Reset() {
      this.mode = null;
      this.channels = 0;
      this.stream_channels = 0;
      this.force_intra = 0;
      this.clip = 0;
      this.disable_pf = 0;
      this.complexity = 0;
      this.upsample = 0;
      this.start = 0;
      this.end = 0;
      this.bitrate = 0;
      this.vbr = 0;
      this.signalling = 0;
      this.constrained_vbr = 0;
      this.loss_rate = 0;
      this.lsb_depth = 0;
      this.variable_duration = OpusFramesize.OPUS_FRAMESIZE_UNKNOWN;
      this.lfe = 0;
      this.PartialReset();
   }

   private void PartialReset() {
      this.rng = 0;
      this.spread_decision = 0;
      this.delayedIntra = 0;
      this.tonal_average = 0;
      this.lastCodedBands = 0;
      this.hf_average = 0;
      this.tapset_decision = 0;
      this.prefilter_period = 0;
      this.prefilter_gain = 0;
      this.prefilter_tapset = 0;
      this.consec_transient = 0;
      this.analysis.Reset();
      this.preemph_memE[0] = 0;
      this.preemph_memE[1] = 0;
      this.preemph_memD[0] = 0;
      this.preemph_memD[1] = 0;
      this.vbr_reservoir = 0;
      this.vbr_drift = 0;
      this.vbr_offset = 0;
      this.vbr_count = 0;
      this.overlap_max = 0;
      this.stereo_saving = 0;
      this.intensity = 0;
      this.energy_mask = null;
      this.spec_avg = 0;
      this.in_mem = (int[][])null;
      this.prefilter_mem = (int[][])null;
      this.oldBandE = (int[][])null;
      this.oldLogE = (int[][])null;
      this.oldLogE2 = (int[][])null;
   }

   void ResetState() {
      this.PartialReset();
      this.in_mem = Arrays.InitTwoDimensionalArrayInt(this.channels, this.mode.overlap);
      this.prefilter_mem = Arrays.InitTwoDimensionalArrayInt(this.channels, 1024);
      this.oldBandE = Arrays.InitTwoDimensionalArrayInt(this.channels, this.mode.nbEBands);
      this.oldLogE = Arrays.InitTwoDimensionalArrayInt(this.channels, this.mode.nbEBands);
      this.oldLogE2 = Arrays.InitTwoDimensionalArrayInt(this.channels, this.mode.nbEBands);

      for (int var1 = 0; var1 < this.mode.nbEBands; var1++) {
         this.oldLogE[0][var1] = this.oldLogE2[0][var1] = -28672;
      }

      if (this.channels == 2) {
         for (int var2 = 0; var2 < this.mode.nbEBands; var2++) {
            this.oldLogE[1][var2] = this.oldLogE2[1][var2] = -28672;
         }
      }

      this.vbr_offset = 0;
      this.delayedIntra = 1;
      this.spread_decision = 2;
      this.tonal_average = 256;
      this.hf_average = 0;
      this.tapset_decision = 0;
   }

   int opus_custom_encoder_init_arch(CeltMode var1, int var2) {
      if (var2 < 0 || var2 > 2) {
         return OpusError.OPUS_BAD_ARG;
      } else if (this != null && var1 != null) {
         this.Reset();
         this.mode = var1;
         this.stream_channels = this.channels = var2;
         this.upsample = 1;
         this.start = 0;
         this.end = this.mode.effEBands;
         this.signalling = 1;
         this.constrained_vbr = 1;
         this.clip = 1;
         this.bitrate = -1;
         this.vbr = 0;
         this.force_intra = 0;
         this.complexity = 5;
         this.lsb_depth = 24;
         this.ResetState();
         return OpusError.OPUS_OK;
      } else {
         return OpusError.OPUS_ALLOC_FAIL;
      }
   }

   int celt_encoder_init(int var1, int var2) {
      int var3 = this.opus_custom_encoder_init_arch(CeltMode.mode48000_960_120, var2);
      if (var3 != OpusError.OPUS_OK) {
         return var3;
      }

      this.upsample = CeltCommon.resampling_factor(var1);
      return OpusError.OPUS_OK;
   }

   int run_prefilter(int[][] var1, int[][] var2, int var3, int var4, int var5, BoxedValueInt var6, BoxedValueInt var7, BoxedValueInt var8, int var9, int var10) {
      int[][] var12 = new int[var3][];
      BoxedValueInt var14 = new BoxedValueInt(0);
      CeltMode var13 = this.mode;
      int var19 = var13.overlap;

      for (int var20 = 0; var20 < var3; var20++) {
         var12[var20] = new int[var4 + 1024];
      }

      int var11 = 0;

      do {
         System.arraycopy(var2[var11], 0, var12[var11], 0, 1024);
         System.arraycopy(var1[var11], var19, var12[var11], 1024, var4);
      } while (++var11 < var3);

      int var22;
      if (var9 != 0) {
         int[] var26 = new int[1024 + var4 >> 1];
         Pitch.pitch_downsample(var12, var26, 1024 + var4, var3);
         Pitch.pitch_search(var26, 512, var26, var4, 979, var14);
         var14.Val = 1024 - var14.Val;
         var22 = Pitch.remove_doubling(var26, 1024, 15, var4, var14, this.prefilter_period, this.prefilter_gain);
         if (var14.Val > 1022) {
            var14.Val = 1022;
         }

         var22 = Inlines.MULT16_16_Q15(22938, var22);
         if (this.loss_rate > 2) {
            var22 = Inlines.HALF32(var22);
         }

         if (this.loss_rate > 4) {
            var22 = Inlines.HALF32(var22);
         }

         if (this.loss_rate > 8) {
            var22 = 0;
         }
      } else {
         var22 = 0;
         var14.Val = 15;
      }

      int var16 = 6554;
      if (Inlines.abs(var14.Val - this.prefilter_period) * 10 > var14.Val) {
         var16 += 6554;
      }

      if (var10 < 25) {
         var16 += 3277;
      }

      if (var10 < 35) {
         var16 += 3277;
      }

      if (this.prefilter_gain > 13107) {
         var16 -= 3277;
      }

      if (this.prefilter_gain > 18022) {
         var16 -= 3277;
      }

      var16 = Inlines.MAX16(var16, 6554);
      byte var17;
      int var18;
      if (var22 < var16) {
         var22 = 0;
         var17 = 0;
         var18 = 0;
      } else {
         if (Inlines.ABS32(var22 - this.prefilter_gain) < 3277) {
            var22 = this.prefilter_gain;
         }

         int var25 = (var22 + 1536 >> 10) / 3 - 1;
         var18 = Inlines.IMAX(0, Inlines.IMIN(7, var25));
         var22 = 3072 * (var18 + 1);
         var17 = 1;
      }

      var11 = 0;

      do {
         int var27 = var13.shortMdctSize - var19;
         this.prefilter_period = Inlines.IMAX(this.prefilter_period, 15);
         System.arraycopy(this.in_mem[var11], 0, var1[var11], 0, var19);
         if (var27 != 0) {
            CeltCommon.comb_filter(
               var1[var11],
               var19,
               var12[var11],
               1024,
               this.prefilter_period,
               this.prefilter_period,
               var27,
               -this.prefilter_gain,
               -this.prefilter_gain,
               this.prefilter_tapset,
               this.prefilter_tapset,
               null,
               0
            );
         }

         CeltCommon.comb_filter(
            var1[var11],
            var19 + var27,
            var12[var11],
            1024 + var27,
            this.prefilter_period,
            var14.Val,
            var4 - var27,
            -this.prefilter_gain,
            -var22,
            this.prefilter_tapset,
            var5,
            var13.window,
            var19
         );
         System.arraycopy(var1[var11], var4, this.in_mem[var11], 0, var19);
         if (var4 > 1024) {
            System.arraycopy(var12[var11], var4, var2[var11], 0, 1024);
         } else {
            Arrays.MemMove(var2[var11], var4, 0, 1024 - var4);
            System.arraycopy(var12[var11], 1024, var2[var11], 1024 - var4, var4);
         }
      } while (++var11 < var3);

      var7.Val = var22;
      var6.Val = var14.Val;
      var8.Val = var18;
      return var17;
   }

   int celt_encode_with_ec(short[] var1, int var2, int var3, byte[] var4, int var5, int var6, EntropyCoder var7) {
      int var26 = 0;
      int var27 = 0;
      int var28 = this.channels;
      int var29 = this.stream_channels;
      int var41 = 15;
      int var42 = 0;
      int var43 = 0;
      int var51 = 0;
      int var54 = 0;
      int var55 = 0;
      int var56 = 0;
      byte var58 = 0;
      boolean var68 = false;
      int var69 = 0;
      int var70 = 0;
      int var71 = 0;
      int var72 = 510000;
      CeltMode var62 = this.mode;
      int var63 = var62.nbEBands;
      int var64 = var62.overlap;
      short[] var65 = var62.eBands;
      int var35 = this.start;
      int var36 = this.end;
      int var57 = 0;
      if (var6 >= 2 && var1 != null) {
         var3 *= this.upsample;
         int var30 = 0;

         while (var30 <= var62.maxLM && var62.shortMdctSize << var30 != var3) {
            var30++;
         }

         if (var30 > var62.maxLM) {
            return OpusError.OPUS_BAD_ARG;
         }

         int var31 = 1 << var30;
         int var10 = var31 * var62.shortMdctSize;
         int var33;
         int var50;
         if (var7 == null) {
            var50 = 1;
            var33 = 0;
         } else {
            var50 = var7.tell();
            var33 = var50 + 4 >> 3;
         }

         Inlines.OpusAssert(this.signalling == 0);
         var6 = Inlines.IMIN(var6, 1275);
         int var34 = var6 - var33;
         int var44;
         int var46;
         if (this.vbr != 0 && this.bitrate != -1) {
            int var124 = var62.Fs >> 3;
            var46 = (this.bitrate * var3 + (var124 >> 1)) / var124;
            var44 = var46 >> 6;
         } else {
            var46 = 0;
            int var74 = this.bitrate * var3;
            if (var50 > 1) {
               var74 += var50;
            }

            if (this.bitrate != -1) {
               var6 = Inlines.IMAX(2, Inlines.IMIN(var6, (var74 + 4 * var62.Fs) / (8 * var62.Fs) - (this.signalling != 0 ? 1 : 0)));
            }

            var44 = var6;
         }

         if (this.bitrate != -1) {
            var72 = this.bitrate - (40 * var29 + 20) * ((400 >> var30) - 50);
         }

         if (var7 == null) {
            var7 = new EntropyCoder();
            var7.enc_init(var4, var5, var6);
         }

         if (var46 > 0 && this.constrained_vbr != 0) {
            int var125 = var46;
            int var75 = Inlines.IMIN(Inlines.IMAX(var50 == 1 ? 2 : 0, var46 + var125 - this.vbr_reservoir >> 6), var34);
            if (var75 < var34) {
               var6 = var33 + var75;
               var34 = var75;
               var7.enc_shrink(var6);
            }
         }

         int var47 = var6 * 8;
         int var37 = var36;
         if (var37 > var62.effEBands) {
            var37 = var62.effEBands;
         }

         int[][] var12 = Arrays.InitTwoDimensionalArrayInt(var28, var10 + var64);
         int var60 = Inlines.MAX32(this.overlap_max, Inlines.celt_maxabs32(var1, var2, var29 * (var10 - var64) / this.upsample));
         this.overlap_max = Inlines.celt_maxabs32(var1, var2 + var29 * (var10 - var64) / this.upsample, var29 * var64 / this.upsample);
         var60 = Inlines.MAX32(var60, this.overlap_max);
         var55 = var60 == 0 ? 1 : 0;
         if (var50 == 1) {
            var7.enc_bit_logp(var55, 15);
         } else {
            var55 = 0;
         }

         if (var55 != 0) {
            if (var46 > 0) {
               var44 = var6 = Inlines.IMIN(var6, var33 + 2);
               var47 = var6 * 8;
               var34 = 2;
               var7.enc_shrink(var6);
            }

            var50 = var6 * 8;
            var7.nbits_total = var7.nbits_total + (var50 - var7.tell());
         }

         int var9 = 0;
         BoxedValueInt var126 = new BoxedValueInt(0);

         do {
            byte var127 = 0;
            var126.Val = this.preemph_memE[var9];
            CeltCommon.celt_preemphasis(var1, var2 + var9, var12[var9], var64, var10, var28, this.upsample, var62.preemph, var126, var127);
            this.preemph_memE[var9] = var126.Val;
         } while (++var9 < var28);

         int var128 = (this.lfe == 0 || var34 <= 3) && var34 <= 12 * var29
               || var35 != 0
               || var55 != 0
               || this.disable_pf != 0
               || this.complexity < 5
               || this.consec_transient != 0 && var30 != 3 && this.variable_duration == OpusFramesize.OPUS_FRAMESIZE_VARIABLE
            ? 0
            : 1;
         var51 = this.tapset_decision;
         BoxedValueInt var77 = new BoxedValueInt(0);
         BoxedValueInt var78 = new BoxedValueInt(0);
         BoxedValueInt var79 = new BoxedValueInt(0);
         int var52 = this.run_prefilter(var12, this.prefilter_mem, var28, var10, var51, var77, var78, var79, var128, var34);
         var41 = var77.Val;
         var42 = var78.Val;
         int var76 = var79.Val;
         if ((var42 > 13107 || this.prefilter_gain > 13107)
            && (this.analysis.valid == 0 || this.analysis.tonality > 0.3)
            && (var41 > 1.26 * this.prefilter_period || var41 < 0.79 * this.prefilter_period)) {
            var58 = 1;
         }

         if (var52 == 0) {
            if (var35 == 0 && var50 + 16 <= var47) {
               var7.enc_bit_logp(0, 1);
            }
         } else {
            var7.enc_bit_logp(1, 1);
            var41++;
            int var80 = Inlines.EC_ILOG(var41) - 5;
            var7.enc_uint(var80, 6L);
            var7.enc_bits(var41 - (16 << var80), 4 + var80);
            var41--;
            var7.enc_bits(var76, 3);
            var7.enc_icdf(var51, CeltTables.tapset_icdf, 2);
         }

         var27 = 0;
         var26 = 0;
         if (this.complexity >= 1 && this.lfe == 0) {
            BoxedValueInt var129 = new BoxedValueInt(0);
            BoxedValueInt var135 = new BoxedValueInt(0);
            var27 = CeltCommon.transient_analysis(var12, var10 + var64, var28, var129, var135);
            var57 = var129.Val;
            var56 = var135.Val;
         }

         if (var30 <= 0 || var7.tell() + 3 > var47) {
            var27 = 0;
            var68 = true;
         } else if (var27 != 0) {
            var26 = var31;
         }

         int[][] var13 = Arrays.InitTwoDimensionalArrayInt(var28, var10);
         int[][] var15 = Arrays.InitTwoDimensionalArrayInt(var28, var63);
         int[][] var16 = Arrays.InitTwoDimensionalArrayInt(var28, var63);
         boolean var66 = var26 != 0 && this.complexity >= 8;
         int[][] var17 = Arrays.InitTwoDimensionalArrayInt(var28, var63);
         if (var66) {
            CeltCommon.compute_mdcts(var62, 0, var12, var13, var29, var28, var30, this.upsample);
            Bands.compute_band_energies(var62, var13, var15, var37, var29, var30);
            QuantizeBands.amp2Log2(var62, var37, var36, var15, var17, var29);

            for (int var8 = 0; var8 < var63; var8++) {
               var17[0][var8] = var17[0][var8] + Inlines.HALF16(Inlines.SHL16(var30, 10));
            }

            if (var29 == 2) {
               for (int var87 = 0; var87 < var63; var87++) {
                  var17[1][var87] = var17[1][var87] + Inlines.HALF16(Inlines.SHL16(var30, 10));
               }
            }
         }

         CeltCommon.compute_mdcts(var62, var26, var12, var13, var29, var28, var30, this.upsample);
         if (var28 == 2 && var29 == 1) {
            var56 = 0;
         }

         Bands.compute_band_energies(var62, var13, var15, var37, var29, var30);
         if (this.lfe != 0) {
            for (int var88 = 2; var88 < var36; var88++) {
               var15[0][var88] = Inlines.IMIN(var15[0][var88], Inlines.MULT16_32_Q15((short)3, var15[0][0]));
               var15[0][var88] = Inlines.MAX32(var15[0][var88], 1);
            }
         }

         QuantizeBands.amp2Log2(var62, var37, var36, var15, var16, var29);
         int[] var73 = new int[var29 * var63];
         if (var35 == 0 && this.energy_mask != null && this.lfe == 0) {
            int var150 = 0;
            int var158 = 0;
            int var167 = 0;
            var128 = Inlines.IMAX(2, this.lastCodedBands);

            for (int var104 = 0; var104 < var29; var104++) {
               for (int var89 = 0; var89 < var128; var89++) {
                  int var81 = Inlines.MAX16(Inlines.MIN16(this.energy_mask[var63 * var104 + var89], 256), -2048);
                  if (var81 > 0) {
                     var81 = Inlines.HALF16(var81);
                  }

                  var150 += Inlines.MULT16_16(var81, var65[var89 + 1] - var65[var89]);
                  var167 += var65[var89 + 1] - var65[var89];
                  var158 += Inlines.MULT16_16(var81, 1 + 2 * var89 - var128);
               }
            }

            Inlines.OpusAssert(var167 > 0);
            int var151 = Inlines.DIV32_16(var150, var167);
            int var152 = var151 + 205;
            int var159 = var158 * 6 / (var29 * (var128 - 1) * (var128 + 1) * var128);
            int var160 = Inlines.HALF32(var159);
            int var161 = Inlines.MAX32(Inlines.MIN32(var160, 32), -32);
            var76 = 0;

            while (var65[var76 + 1] < var65[var128] / 2) {
               var76++;
            }

            int var142 = 0;

            for (int var90 = 0; var90 < var128; var90++) {
               int var171 = var152 + var161 * (var90 - var76);
               int var82;
               if (var29 == 2) {
                  var82 = Inlines.MAX16(this.energy_mask[var90], this.energy_mask[var63 + var90]);
               } else {
                  var82 = this.energy_mask[var90];
               }

               var82 = Inlines.MIN16(var82, 0);
               var82 -= var171;
               if (var82 > 256) {
                  var73[var90] = var82 - 256;
                  var142++;
               }
            }

            if (var142 >= 3) {
               var152 += 256;
               if (var152 > 0) {
                  var152 = 0;
                  var161 = 0;
                  Arrays.MemSet(var73, 0, var128);
               } else {
                  for (int var91 = 0; var91 < var128; var91++) {
                     var73[var91] = Inlines.MAX16(0, var73[var91] - 256);
                  }
               }
            }

            int var153 = var152 + 205;
            var71 = 64 * var161;
            var69 = var153;
         }

         if (this.lfe == 0) {
            var128 = -10240;
            var76 = 0;
            int var143 = var26 != 0 ? Inlines.HALF16(Inlines.SHL16(var30, 10)) : 0;

            for (int var92 = var35; var92 < var36; var92++) {
               var128 = Inlines.MAX16(var128 - 1024, var16[0][var92] - var143);
               if (var29 == 2) {
                  var128 = Inlines.MAX16(var128, var16[1][var92] - var143);
               }

               var76 += var128;
            }

            var76 /= var36 - var35;
            int var123 = Inlines.SUB16(var76, this.spec_avg);
            var70 = Inlines.MIN16(3072, Inlines.MAX16(-1536, var123));
            this.spec_avg = this.spec_avg + (short)Inlines.MULT16_16_Q15(655, var70);
         }

         if (!var66) {
            System.arraycopy(var16[0], 0, var17[0], 0, var63);
            if (var29 == 2) {
               System.arraycopy(var16[1], 0, var17[1], 0, var63);
            }
         }

         if (var30 > 0
            && var7.tell() + 3 <= var47
            && var27 == 0
            && this.complexity >= 5
            && this.lfe == 0
            && CeltCommon.patch_transient_decision(var16, this.oldBandE, var63, var35, var36, var29) != 0) {
            var27 = 1;
            var26 = var31;
            CeltCommon.compute_mdcts(var62, var26, var12, var13, var29, var28, var30, this.upsample);
            Bands.compute_band_energies(var62, var13, var15, var37, var29, var30);
            QuantizeBands.amp2Log2(var62, var37, var36, var15, var16, var29);

            for (int var93 = 0; var93 < var63; var93++) {
               var17[0][var93] = var17[0][var93] + Inlines.HALF16(Inlines.SHL16(var30, 10));
            }

            if (var29 == 2) {
               for (int var94 = 0; var94 < var63; var94++) {
                  var17[1][var94] = var17[1][var94] + Inlines.HALF16(Inlines.SHL16(var30, 10));
               }
            }

            var57 = 3277;
         }

         if (var30 > 0 && var7.tell() + 3 <= var47) {
            var7.enc_bit_logp(var27, 3);
         }

         int[][] var14 = Arrays.InitTwoDimensionalArrayInt(var29, var10);
         Bands.normalise_bands(var62, var13, var14, var15, var37, var29, var31);
         int[] var24 = new int[var63];
         int var32;
         if (var44 >= 15 * var29 && var35 == 0 && this.complexity >= 2 && this.lfe == 0) {
            byte var132;
            if (var44 < 40) {
               var132 = 12;
            } else if (var44 < 60) {
               var132 = 6;
            } else if (var44 < 100) {
               var132 = 4;
            } else {
               var132 = 3;
            }

            var132 *= 2;
            BoxedValueInt var139 = new BoxedValueInt(0);
            var32 = CeltCommon.tf_analysis(var62, var37, var27, var24, var132, var14, var10, var30, var139, var57, var56);
            int var112 = var139.Val;

            for (int var96 = var37; var96 < var36; var96++) {
               var24[var96] = var24[var37 - 1];
            }
         } else {
            boolean var39 = false;

            for (int var95 = 0; var95 < var36; var95++) {
               var24[var95] = var27;
            }

            var32 = 0;
         }

         int[][] var19 = Arrays.InitTwoDimensionalArrayInt(var29, var63);
         BoxedValueInt var134 = new BoxedValueInt(this.delayedIntra);
         QuantizeBands.quant_coarse_energy(
            var62,
            var35,
            var36,
            var37,
            var16,
            this.oldBandE,
            var47,
            var19,
            var7,
            var29,
            var30,
            var34,
            this.force_intra,
            var134,
            this.complexity >= 4 ? 1 : 0,
            this.loss_rate,
            this.lfe
         );
         this.delayedIntra = var134.Val;
         CeltCommon.tf_encode(var35, var36, var27, var24, var30, var32, var7);
         if (var7.tell() + 4 <= var47) {
            if (this.lfe != 0) {
               this.tapset_decision = 0;
               this.spread_decision = 2;
            } else if (var26 == 0 && this.complexity >= 3 && var34 >= 10 * var29 && var35 == 0) {
               BoxedValueInt var140 = new BoxedValueInt(this.tonal_average);
               var77 = new BoxedValueInt(this.tapset_decision);
               var78 = new BoxedValueInt(this.hf_average);
               this.spread_decision = Bands.spreading_decision(
                  var62, var14, var140, this.spread_decision, var78, var77, var52 != 0 && var26 == 0 ? 1 : 0, var37, var29, var31
               );
               this.tonal_average = var140.Val;
               this.tapset_decision = var77.Val;
               this.hf_average = var78.Val;
            } else if (this.complexity == 0) {
               this.spread_decision = 0;
            } else {
               this.spread_decision = 2;
            }

            var7.enc_icdf(this.spread_decision, CeltTables.spread_icdf, 5);
         }

         int[] var22 = new int[var63];
         BoxedValueInt var141 = new BoxedValueInt(0);
         int var61 = CeltCommon.dynalloc_analysis(
            var16,
            var17,
            var63,
            var35,
            var36,
            var29,
            var22,
            this.lsb_depth,
            var62.logN,
            var27,
            this.vbr,
            this.constrained_vbr,
            var65,
            var30,
            var44,
            var141,
            this.lfe,
            var73
         );
         int var59 = var141.Val;
         if (this.lfe != 0) {
            var22[0] = Inlines.IMIN(8, var44 / 3);
         }

         int[] var21 = new int[var63];
         CeltCommon.init_caps(var62, var21, var30, var29);
         int var45 = 6;
         var47 <<= 3;
         int var48 = 0;
         var50 = var7.tell_frac();

         for (int var97 = var35; var97 < var36; var97++) {
            int var145 = var29 * (var65[var97 + 1] - var65[var97]) << var30;
            int var155 = Inlines.IMIN(var145 << 3, Inlines.IMAX(48, var145));
            int var162 = var45;
            int var168 = 0;

            int var172;
            for (var172 = 0; var50 + (var162 << 3) < var47 - var48 && var168 < var21[var97]; var172++) {
               int var176 = var172 < var22[var97] ? 1 : 0;
               var7.enc_bit_logp(var176, var162);
               var50 = var7.tell_frac();
               if (var176 == 0) {
                  break;
               }

               var168 += var155;
               var48 += var155;
               var162 = 1;
            }

            if (var172 != 0) {
               var45 = Inlines.IMAX(2, var45 - 1);
            }

            var22[var97] = var168;
         }

         if (var29 == 2) {
            if (var30 != 0) {
               var43 = CeltCommon.stereo_analysis(var62, var14, var30);
            }

            this.intensity = Bands.hysteresis_decision(var72 / 1000, CeltTables.intensity_thresholds, CeltTables.intensity_histeresis, 21, this.intensity);
            this.intensity = Inlines.IMIN(var36, Inlines.IMAX(var35, this.intensity));
         }

         int var40 = 5;
         if (var50 + 48 <= var47 - var48) {
            if (this.lfe != 0) {
               var40 = 5;
            } else {
               var77 = new BoxedValueInt(this.stereo_saving);
               var40 = CeltCommon.alloc_trim_analysis(var62, var14, var16, var36, var30, var29, this.analysis, var77, var57, this.intensity, var71);
               this.stereo_saving = var77.Val;
            }

            var7.enc_icdf(var40, CeltTables.trim_icdf, 7);
            var50 = var7.tell_frac();
         }

         if (var46 > 0) {
            int var177 = var62.maxLM - var30;
            var6 = Inlines.IMIN(var6, 1275 >> 3 - var30);
            int var169 = var46 - (40 * var29 + 20 << 3);
            if (this.constrained_vbr != 0) {
               var169 += this.vbr_offset >> var177;
            }

            int var163 = CeltCommon.compute_vbr(
               var62,
               this.analysis,
               var169,
               var30,
               var72,
               this.lastCodedBands,
               var29,
               this.intensity,
               this.constrained_vbr,
               this.stereo_saving,
               var59,
               var57,
               var58,
               var61,
               this.variable_duration,
               this.lfe,
               this.energy_mask != null ? 1 : 0,
               var69,
               var70
            );
            int var164 = var163 + var50;
            int var173 = (var50 + var48 + 64 - 1 >> 6) + 2 - var33;
            var34 = var164 + 32 >> 6;
            var34 = Inlines.IMAX(var173, var34);
            var34 = Inlines.IMIN(var6, var34 + var33) - var33;
            int var156 = var164 - var46;
            int var165 = var34 << 6;
            if (var55 != 0) {
               var34 = 2;
               var165 = 128;
               var156 = 0;
            }

            int var147;
            if (this.vbr_count < 970) {
               this.vbr_count++;
               var147 = Inlines.celt_rcp(Inlines.SHL32(this.vbr_count + 20, 16));
            } else {
               var147 = 33;
            }

            if (this.constrained_vbr != 0) {
               this.vbr_reservoir += var165 - var46;
            }

            if (this.constrained_vbr != 0) {
               this.vbr_drift = this.vbr_drift + Inlines.MULT16_32_Q15(var147, var156 * (1 << var177) - this.vbr_offset - this.vbr_drift);
               this.vbr_offset = -this.vbr_drift;
            }

            if (this.constrained_vbr != 0 && this.vbr_reservoir < 0) {
               int var83 = -this.vbr_reservoir / 64;
               var34 += var55 != 0 ? 0 : var83;
               this.vbr_reservoir = 0;
            }

            var6 = Inlines.IMIN(var6, var34 + var33);
            var7.enc_shrink(var6);
         }

         int[] var18 = new int[var63];
         int[] var20 = new int[var63];
         int[] var23 = new int[var63];
         int var11 = (var6 * 8 << 3) - var7.tell_frac() - 1;
         int var53 = var27 != 0 && var30 >= 2 && var11 >= var30 + 2 << 3 ? 8 : 0;
         var11 -= var53;
         int var67 = var36 - 1;
         if (this.analysis.enabled && this.analysis.valid != 0) {
            byte var148;
            if (var72 < 32000 * var29) {
               var148 = 13;
            } else if (var72 < 48000 * var29) {
               var148 = 16;
            } else if (var72 < 60000 * var29) {
               var148 = 18;
            } else if (var72 < 80000 * var29) {
               var148 = 19;
            } else {
               var148 = 20;
            }

            var67 = Inlines.IMAX(this.analysis.bandwidth, var148);
         }

         if (this.lfe != 0) {
            var67 = 1;
         }

         var77 = new BoxedValueInt(this.intensity);
         var78 = new BoxedValueInt(0);
         var79 = new BoxedValueInt(var43);
         int var38 = Rate.compute_allocation(
            var62, var35, var36, var22, var21, var40, var77, var79, var11, var78, var20, var18, var23, var29, var30, var7, 1, this.lastCodedBands, var67
         );
         this.intensity = var77.Val;
         int var49 = var78.Val;
         var43 = var79.Val;
         if (this.lastCodedBands != 0) {
            this.lastCodedBands = Inlines.IMIN(this.lastCodedBands + 1, Inlines.IMAX(this.lastCodedBands - 1, var38));
         } else {
            this.lastCodedBands = var38;
         }

         QuantizeBands.quant_fine_energy(var62, var35, var36, this.oldBandE, var19, var18, var7, var29);
         short[] var25 = new short[var29 * var63];
         BoxedValueInt var170 = new BoxedValueInt(this.rng);
         Bands.quant_all_bands(
            1,
            var62,
            var35,
            var36,
            var14[0],
            var29 == 2 ? var14[1] : null,
            var25,
            var15,
            var20,
            var26,
            this.spread_decision,
            var43,
            this.intensity,
            var24,
            var6 * 64 - var53,
            var49,
            var7,
            var30,
            var38,
            var170
         );
         this.rng = var170.Val;
         if (var53 > 0) {
            var54 = this.consec_transient < 2 ? 1 : 0;
            var7.enc_bits(var54, 1);
         }

         QuantizeBands.quant_energy_finalise(var62, var35, var36, this.oldBandE, var19, var18, var23, var6 * 8 - var7.tell(), var7, var29);
         if (var55 != 0) {
            for (int var98 = 0; var98 < var63; var98++) {
               this.oldBandE[0][var98] = -28672;
            }

            if (var29 == 2) {
               for (int var99 = 0; var99 < var63; var99++) {
                  this.oldBandE[1][var99] = -28672;
               }
            }
         }

         this.prefilter_period = var41;
         this.prefilter_gain = var42;
         this.prefilter_tapset = var51;
         if (var28 == 2 && var29 == 1) {
            System.arraycopy(this.oldBandE[0], 0, this.oldBandE[1], 0, var63);
         }

         if (var27 == 0) {
            System.arraycopy(this.oldLogE[0], 0, this.oldLogE2[0], 0, var63);
            System.arraycopy(this.oldBandE[0], 0, this.oldLogE[0], 0, var63);
            if (var28 == 2) {
               System.arraycopy(this.oldLogE[1], 0, this.oldLogE2[1], 0, var63);
               System.arraycopy(this.oldBandE[1], 0, this.oldLogE[1], 0, var63);
            }
         } else {
            for (int var100 = 0; var100 < var63; var100++) {
               this.oldLogE[0][var100] = Inlines.MIN16(this.oldLogE[0][var100], this.oldBandE[0][var100]);
            }

            if (var28 == 2) {
               for (int var101 = 0; var101 < var63; var101++) {
                  this.oldLogE[1][var101] = Inlines.MIN16(this.oldLogE[1][var101], this.oldBandE[1][var101]);
               }
            }
         }

         var9 = 0;

         do {
            for (int var102 = 0; var102 < var35; var102++) {
               this.oldBandE[var9][var102] = 0;
               this.oldLogE[var9][var102] = this.oldLogE2[var9][var102] = -28672;
            }

            for (int var103 = var36; var103 < var63; var103++) {
               this.oldBandE[var9][var103] = 0;
               this.oldLogE[var9][var103] = this.oldLogE2[var9][var103] = -28672;
            }
         } while (++var9 < var28);

         if (var27 == 0 && !var68) {
            this.consec_transient = 0;
         } else {
            this.consec_transient++;
         }

         this.rng = (int)var7.rng;
         var7.enc_done();
         return var7.get_error() != 0 ? OpusError.OPUS_INTERNAL_ERROR : var6;
      } else {
         return OpusError.OPUS_BAD_ARG;
      }
   }

   void SetComplexity(int var1) {
      if (var1 >= 0 && var1 <= 10) {
         this.complexity = var1;
      } else {
         throw new IllegalArgumentException("Complexity must be between 0 and 10 inclusive");
      }
   }

   void SetStartBand(int var1) {
      if (var1 >= 0 && var1 < this.mode.nbEBands) {
         this.start = var1;
      } else {
         throw new IllegalArgumentException("Start band above max number of ebands (or negative)");
      }
   }

   void SetEndBand(int var1) {
      if (var1 >= 1 && var1 <= this.mode.nbEBands) {
         this.end = var1;
      } else {
         throw new IllegalArgumentException("End band above max number of ebands (or less than 1)");
      }
   }

   void SetPacketLossPercent(int var1) {
      if (var1 >= 0 && var1 <= 100) {
         this.loss_rate = var1;
      } else {
         throw new IllegalArgumentException("Packet loss must be between 0 and 100");
      }
   }

   void SetPrediction(int var1) {
      if (var1 >= 0 && var1 <= 2) {
         this.disable_pf = var1 <= 1 ? 1 : 0;
         this.force_intra = var1 == 0 ? 1 : 0;
      } else {
         throw new IllegalArgumentException("CELT prediction mode must be 0, 1, or 2");
      }
   }

   void SetVBRConstraint(boolean var1) {
      this.constrained_vbr = var1 ? 1 : 0;
   }

   void SetVBR(boolean var1) {
      this.vbr = var1 ? 1 : 0;
   }

   void SetBitrate(int var1) {
      if (var1 <= 500 && var1 != -1) {
         throw new IllegalArgumentException("Bitrate out of range");
      }

      var1 = Inlines.IMIN(var1, 260000 * this.channels);
      this.bitrate = var1;
   }

   void SetChannels(int var1) {
      if (var1 >= 1 && var1 <= 2) {
         this.stream_channels = var1;
      } else {
         throw new IllegalArgumentException("Channel count must be 1 or 2");
      }
   }

   void SetLSBDepth(int var1) {
      if (var1 >= 8 && var1 <= 24) {
         this.lsb_depth = var1;
      } else {
         throw new IllegalArgumentException("Bit depth must be between 8 and 24");
      }
   }

   int GetLSBDepth() {
      return this.lsb_depth;
   }

   void SetExpertFrameDuration(OpusFramesize var1) {
      this.variable_duration = var1;
   }

   void SetSignalling(int var1) {
      this.signalling = var1;
   }

   void SetAnalysis(AnalysisInfo var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("AnalysisInfo");
      }

      this.analysis.Assign(var1);
   }

   CeltMode GetMode() {
      return this.mode;
   }

   int GetFinalRange() {
      return this.rng;
   }

   void SetLFE(int var1) {
      this.lfe = var1;
   }

   void SetEnergyMask(int[] var1) {
      this.energy_mask = var1;
   }
}
