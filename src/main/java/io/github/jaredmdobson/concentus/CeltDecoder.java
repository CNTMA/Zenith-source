package io.github.jaredmdobson.concentus;

class CeltDecoder {
   CeltMode mode = null;
   int overlap = 0;
   int channels = 0;
   int stream_channels = 0;
   int downsample = 0;
   int start = 0;
   int end = 0;
   int signalling = 0;
   int rng = 0;
   int error = 0;
   int last_pitch_index = 0;
   int loss_count = 0;
   int postfilter_period = 0;
   int postfilter_period_old = 0;
   int postfilter_gain = 0;
   int postfilter_gain_old = 0;
   int postfilter_tapset = 0;
   int postfilter_tapset_old = 0;
   final int[] preemph_memD = new int[2];
   int[][] decode_mem = (int[][])null;
   int[][] lpc = (int[][])null;
   int[] oldEBands = null;
   int[] oldLogE = null;
   int[] oldLogE2 = null;
   int[] backgroundLogE = null;

   private void Reset() {
      this.mode = null;
      this.overlap = 0;
      this.channels = 0;
      this.stream_channels = 0;
      this.downsample = 0;
      this.start = 0;
      this.end = 0;
      this.signalling = 0;
      this.PartialReset();
   }

   private void PartialReset() {
      this.rng = 0;
      this.error = 0;
      this.last_pitch_index = 0;
      this.loss_count = 0;
      this.postfilter_period = 0;
      this.postfilter_period_old = 0;
      this.postfilter_gain = 0;
      this.postfilter_gain_old = 0;
      this.postfilter_tapset = 0;
      this.postfilter_tapset_old = 0;
      Arrays.MemSet(this.preemph_memD, 0, 2);
      this.decode_mem = (int[][])null;
      this.lpc = (int[][])null;
      this.oldEBands = null;
      this.oldLogE = null;
      this.oldLogE2 = null;
      this.backgroundLogE = null;
   }

   void ResetState() {
      this.PartialReset();
      this.decode_mem = new int[this.channels][];
      this.lpc = new int[this.channels][];

      for (int var2 = 0; var2 < this.channels; var2++) {
         this.decode_mem[var2] = new int[2048 + this.mode.overlap];
         this.lpc[var2] = new int[24];
      }

      this.oldEBands = new int[2 * this.mode.nbEBands];
      this.oldLogE = new int[2 * this.mode.nbEBands];
      this.oldLogE2 = new int[2 * this.mode.nbEBands];
      this.backgroundLogE = new int[2 * this.mode.nbEBands];

      for (int var1 = 0; var1 < 2 * this.mode.nbEBands; var1++) {
         this.oldLogE[var1] = this.oldLogE2[var1] = -28672;
      }
   }

   int celt_decoder_init(int var1, int var2) {
      int var3 = this.opus_custom_decoder_init(CeltMode.mode48000_960_120, var2);
      if (var3 != OpusError.OPUS_OK) {
         return var3;
      }

      this.downsample = CeltCommon.resampling_factor(var1);
      return this.downsample == 0 ? OpusError.OPUS_BAD_ARG : OpusError.OPUS_OK;
   }

   private int opus_custom_decoder_init(CeltMode var1, int var2) {
      if (var2 < 0 || var2 > 2) {
         return OpusError.OPUS_BAD_ARG;
      }

      if (this == null) {
         return OpusError.OPUS_ALLOC_FAIL;
      }

      this.Reset();
      this.mode = var1;
      this.overlap = var1.overlap;
      this.stream_channels = this.channels = var2;
      this.downsample = 1;
      this.start = 0;
      this.end = this.mode.effEBands;
      this.signalling = 1;
      this.loss_count = 0;
      this.ResetState();
      return OpusError.OPUS_OK;
   }

   void celt_decode_lost(int var1, int var2) {
      int var5 = this.channels;
      int[][] var6 = new int[2][];
      int[] var7 = new int[2];
      CeltMode var8 = this.mode;
      int var9 = var8.nbEBands;
      int var10 = var8.overlap;
      short[] var12 = var8.eBands;
      int var3 = 0;

      do {
         var6[var3] = this.decode_mem[var3];
         var7[var3] = 2048 - var1;
      } while (++var3 < var5);

      boolean var11 = this.loss_count >= 5 || this.start != 0;
      if (var11) {
         int var15 = this.end;
         int var16 = Inlines.IMAX(this.start, Inlines.IMIN(var15, var8.effEBands));
         int[][] var13 = Arrays.InitTwoDimensionalArrayInt(var5, var1);
         int var17 = this.loss_count == 0 ? 1536 : 512;
         var3 = 0;

         do {
            for (int var4 = this.start; var4 < var15; var4++) {
               this.oldEBands[var3 * var9 + var4] = Inlines.MAX16(this.backgroundLogE[var3 * var9 + var4], this.oldEBands[var3 * var9 + var4] - var17);
            }
         } while (++var3 < var5);

         int var14 = this.rng;

         for (int var32 = 0; var32 < var5; var32++) {
            for (int var35 = this.start; var35 < var16; var35++) {
               int var19 = var12[var35] << var2;
               int var20 = var12[var35 + 1] - var12[var35] << var2;

               for (int var18 = 0; var18 < var20; var18++) {
                  var14 = Bands.celt_lcg_rand(var14);
                  var13[var32][var19 + var18] = var14 >> 20;
               }

               VQ.renormalise_vector(var13[var32], 0, var20, 32767);
            }
         }

         this.rng = var14;
         var3 = 0;

         do {
            Arrays.MemMove(this.decode_mem[var3], var1, 0, 2048 - var1 + (var10 >> 1));
         } while (++var3 < var5);

         CeltCommon.celt_synthesis(var8, var13, var6, var7, this.oldEBands, this.start, var16, var5, var5, 0, var2, this.downsample, 0);
      } else {
         short var48 = 32767;
         int var49;
         if (this.loss_count == 0) {
            this.last_pitch_index = var49 = CeltCommon.celt_plc_pitch_search(this.decode_mem, var5);
         } else {
            var49 = this.last_pitch_index;
            var48 = 26214;
         }

         int[] var50 = new int[var10];
         int[] var51 = new int[1024];
         int[] var47 = var8.window;
         var3 = 0;

         do {
            int var54 = 0;
            int[] var21 = this.decode_mem[var3];

            for (int var36 = 0; var36 < 1024; var36++) {
               var51[var36] = Inlines.ROUND16(var21[1024 + var36], 12);
            }

            if (this.loss_count == 0) {
               int[] var26 = new int[25];
               Autocorrelation._celt_autocorr(var51, var26, var47, var10, 24, 1024);
               var26[0] += Inlines.SHR32(var26[0], 13);

               for (int var37 = 1; var37 <= 24; var37++) {
                  var26[var37] -= Inlines.MULT16_32_Q15(2 * var37 * var37, var26[var37]);
               }

               CeltLPC.celt_lpc(this.lpc[var3], var26, 24);
            }

            int var24 = Inlines.IMIN(2 * var49, 1024);
            int[] var55 = new int[24];

            for (int var38 = 0; var38 < 24; var38++) {
               var55[var38] = Inlines.ROUND16(var21[2048 - var24 - 1 - var38], 12);
            }

            Kernels.celt_fir(var51, 1024 - var24, this.lpc[var3], 0, var51, 1024 - var24, var24, 24, var55);
            int var56 = 1;
            int var27 = 1;
            int var29 = Inlines.IMAX(0, 2 * Inlines.celt_zlog2(Inlines.celt_maxabs16(var51, 1024 - var24, var24)) - 20);
            int var28 = var24 >> 1;

            for (int var39 = 0; var39 < var28; var39++) {
               int var30 = var51[1024 - var28 + var39];
               var56 += Inlines.SHR32(Inlines.MULT16_16(var30, var30), var29);
               var30 = var51[1024 - 2 * var28 + var39];
               var27 += Inlines.SHR32(Inlines.MULT16_16(var30, var30), var29);
            }

            int var57 = Inlines.MIN32(var56, var27);
            int var52 = Inlines.celt_sqrt(Inlines.frac_div32(Inlines.SHR32(var57, 1), var27));
            Arrays.MemMove(var21, var1, 0, 2048 - var1);
            int var22 = 1024 - var49;
            int var23 = var1 + var10;
            int var53 = Inlines.MULT16_16_Q15(var48, var52);
            int var25 = 0;

            for (int var40 = 0; var40 < var23; var25++) {
               if (var25 >= var49) {
                  var25 -= var49;
                  var53 = Inlines.MULT16_16_Q15(var53, var52);
               }

               var21[2048 - var1 + var40] = Inlines.SHL32(Inlines.MULT16_16_Q15(var53, var51[var22 + var25]), 12);
               int var58 = Inlines.ROUND16(var21[1024 - var1 + var22 + var25], 12);
               var54 += Inlines.SHR32(Inlines.MULT16_16(var58, var58), 8);
               var40++;
            }

            var55 = new int[24];

            for (int var41 = 0; var41 < 24; var41++) {
               var55[var41] = Inlines.ROUND16(var21[2048 - var1 - 1 - var41], 12);
            }

            CeltLPC.celt_iir(var21, 2048 - var1, this.lpc[var3], var21, 2048 - var1, var23, 24, var55);
            int var60 = 0;

            for (int var42 = 0; var42 < var23; var42++) {
               var27 = Inlines.ROUND16(var21[2048 - var1 + var42], 12);
               var60 += Inlines.SHR32(Inlines.MULT16_16(var27, var27), 8);
            }

            if (var54 <= Inlines.SHR32(var60, 2)) {
               for (int var45 = 0; var45 < var23; var45++) {
                  var21[2048 - var1 + var45] = 0;
               }
            } else if (var54 < var60) {
               var27 = Inlines.celt_sqrt(Inlines.frac_div32(Inlines.SHR32(var54, 1) + 1, var60 + 1));

               for (int var43 = 0; var43 < var10; var43++) {
                  var28 = 32767 - Inlines.MULT16_16_Q15(var47[var43], 32767 - var27);
                  var21[2048 - var1 + var43] = Inlines.MULT16_32_Q15(var28, var21[2048 - var1 + var43]);
               }

               for (int var44 = var10; var44 < var23; var44++) {
                  var21[2048 - var1 + var44] = Inlines.MULT16_32_Q15(var27, var21[2048 - var1 + var44]);
               }
            }

            CeltCommon.comb_filter(
               var50,
               0,
               var21,
               2048,
               this.postfilter_period,
               this.postfilter_period,
               var10,
               -this.postfilter_gain,
               -this.postfilter_gain,
               this.postfilter_tapset,
               this.postfilter_tapset,
               null,
               0
            );

            for (int var46 = 0; var46 < var10 / 2; var46++) {
               var21[2048 + var46] = Inlines.MULT16_32_Q15(var47[var46], var50[var10 - 1 - var46])
                  + Inlines.MULT16_32_Q15(var47[var10 - var46 - 1], var50[var46]);
            }
         } while (++var3 < var5);
      }

      this.loss_count++;
   }

   int celt_decode_with_ec(byte[] var1, int var2, int var3, short[] var4, int var5, int var6, EntropyCoder var7, int var8) {
      int[][] var22 = new int[2][];
      int[] var23 = new int[2];
      int var31 = this.channels;
      int var41 = 0;
      int var42 = 0;
      int var49 = 0;
      int var51 = this.stream_channels;
      CeltMode var52 = this.mode;
      int var53 = var52.nbEBands;
      int var54 = var52.overlap;
      short[] var55 = var52.eBands;
      int var34 = this.start;
      int var35 = this.end;
      var6 *= this.downsample;
      int[] var24 = this.oldEBands;
      int[] var25 = this.oldLogE;
      int[] var26 = this.oldLogE2;
      int[] var27 = this.backgroundLogE;
      int var32 = 0;

      while (var32 <= var52.maxLM && var52.shortMdctSize << var32 != var6) {
         var32++;
      }

      if (var32 > var52.maxLM) {
         return OpusError.OPUS_BAD_ARG;
      }

      int var33 = 1 << var32;
      if (var3 >= 0 && var3 <= 1275 && var4 != null) {
         int var11 = var33 * var52.shortMdctSize;
         int var9 = 0;

         do {
            var22[var9] = this.decode_mem[var9];
            var23[var9] = 2048 - var11;
         } while (++var9 < var31);

         int var36 = var35;
         if (var36 > var52.effEBands) {
            var36 = var52.effEBands;
         }

         if (var1 != null && var3 > 1) {
            if (var7 == null) {
               var7 = new EntropyCoder();
               var7.dec_init(var1, var2, var3);
            }

            if (var51 == 1) {
               for (int var10 = 0; var10 < var53; var10++) {
                  var24[var10] = Inlines.MAX16(var24[var10], var24[var53 + var10]);
               }
            }

            int var43 = var3 * 8;
            int var45 = var7.tell();
            int var50;
            if (var45 >= var43) {
               var50 = 1;
            } else if (var45 == 1) {
               var50 = var7.dec_bit_logp(15L);
            } else {
               var50 = 0;
            }

            if (var50 != 0) {
               var45 = var3 * 8;
               var7.nbits_total = var7.nbits_total + (var45 - var7.tell());
            }

            int var40 = 0;
            int var39 = 0;
            int var47 = 0;
            if (var34 == 0 && var45 + 16 <= var43) {
               if (var7.dec_bit_logp(1L) != 0) {
                  int var57 = (int)var7.dec_uint(6L);
                  var39 = (16 << var57) + var7.dec_bits(4 + var57) - 1;
                  int var56 = var7.dec_bits(3);
                  if (var7.tell() + 2 <= var43) {
                     var47 = var7.dec_icdf(CeltTables.tapset_icdf, 2);
                  }

                  var40 = 3072 * (var56 + 1);
               }

               var45 = var7.tell();
            }

            int var29;
            if (var32 > 0 && var45 + 3 <= var43) {
               var29 = var7.dec_bit_logp(3L);
               var45 = var7.tell();
            } else {
               var29 = 0;
            }

            int var28;
            if (var29 != 0) {
               var28 = var33;
            } else {
               var28 = 0;
            }

            int var30 = var45 + 3 <= var43 ? var7.dec_bit_logp(3L) : 0;
            QuantizeBands.unquant_coarse_energy(var52, var34, var35, var24, var30, var7, var51, var32);
            int[] var20 = new int[var53];
            CeltCommon.tf_decode(var34, var35, var29, var20, var32, var7);
            var45 = var7.tell();
            int var12 = 2;
            if (var45 + 4 <= var43) {
               var12 = var7.dec_icdf(CeltTables.spread_icdf, 5);
            }

            int[] var17 = new int[var53];
            CeltCommon.init_caps(var52, var17, var32, var51);
            int[] var18 = new int[var53];
            int var46 = 6;
            var43 <<= 3;
            var45 = var7.tell_frac();

            for (int var65 = var34; var65 < var35; var65++) {
               int var77 = var51 * (var55[var65 + 1] - var55[var65]) << var32;
               int var79 = Inlines.IMIN(var77 << 3, Inlines.IMAX(48, var77));
               int var58 = var46;

               int var59;
               for (var59 = 0; var45 + (var58 << 3) < var43 && var59 < var17[var65]; var58 = 1) {
                  int var60 = var7.dec_bit_logp(var58);
                  var45 = var7.tell_frac();
                  if (var60 == 0) {
                     break;
                  }

                  var59 += var79;
                  var43 -= var79;
               }

               var18[var65] = var59;
               if (var59 > 0) {
                  var46 = Inlines.IMAX(2, var46 - 1);
               }
            }

            int[] var15 = new int[var53];
            int var38 = var45 + 48 <= var43 ? var7.dec_icdf(CeltTables.trim_icdf, 7) : 5;
            int var13 = (var3 * 8 << 3) - var7.tell_frac() - 1;
            int var48 = var29 != 0 && var32 >= 2 && var13 >= var32 + 2 << 3 ? 8 : 0;
            var13 -= var48;
            int[] var16 = new int[var53];
            int[] var19 = new int[var53];
            BoxedValueInt var78 = new BoxedValueInt(var41);
            BoxedValueInt var80 = new BoxedValueInt(var42);
            BoxedValueInt var81 = new BoxedValueInt(0);
            int var37 = Rate.compute_allocation(
               var52, var34, var35, var18, var17, var38, var78, var80, var13, var81, var16, var15, var19, var51, var32, var7, 0, 0, 0
            );
            var41 = var78.Val;
            var42 = var80.Val;
            int var44 = var81.Val;
            QuantizeBands.unquant_fine_energy(var52, var34, var35, var24, var15, var7, var51);
            var9 = 0;

            do {
               Arrays.MemMove(this.decode_mem[var9], var11, 0, 2048 - var11 + var54 / 2);
            } while (++var9 < var31);

            short[] var21 = new short[var51 * var53];
            int[][] var14 = Arrays.InitTwoDimensionalArrayInt(var51, var11);
            BoxedValueInt var82 = new BoxedValueInt(this.rng);
            Bands.quant_all_bands(
               0,
               var52,
               var34,
               var35,
               var14[0],
               var51 == 2 ? var14[1] : null,
               var21,
               (int[][])null,
               var16,
               var28,
               var12,
               var42,
               var41,
               var20,
               var3 * 64 - var48,
               var44,
               var7,
               var32,
               var37,
               var82
            );
            this.rng = var82.Val;
            if (var48 > 0) {
               var49 = var7.dec_bits(1);
            }

            QuantizeBands.unquant_energy_finalise(var52, var34, var35, var24, var15, var19, var3 * 8 - var7.tell(), var7, var51);
            if (var49 != 0) {
               Bands.anti_collapse(var52, var14, var21, var32, var51, var11, var34, var35, var24, var25, var26, var16, this.rng);
            }

            if (var50 != 0) {
               for (int var66 = 0; var66 < var51 * var53; var66++) {
                  var24[var66] = -28672;
               }
            }

            CeltCommon.celt_synthesis(var52, var14, var22, var23, var24, var34, var36, var51, var31, var29, var32, this.downsample, var50);
            var9 = 0;

            do {
               this.postfilter_period = Inlines.IMAX(this.postfilter_period, 15);
               this.postfilter_period_old = Inlines.IMAX(this.postfilter_period_old, 15);
               CeltCommon.comb_filter(
                  var22[var9],
                  var23[var9],
                  var22[var9],
                  var23[var9],
                  this.postfilter_period_old,
                  this.postfilter_period,
                  var52.shortMdctSize,
                  this.postfilter_gain_old,
                  this.postfilter_gain,
                  this.postfilter_tapset_old,
                  this.postfilter_tapset,
                  var52.window,
                  var54
               );
               if (var32 != 0) {
                  CeltCommon.comb_filter(
                     var22[var9],
                     var23[var9] + var52.shortMdctSize,
                     var22[var9],
                     var23[var9] + var52.shortMdctSize,
                     this.postfilter_period,
                     var39,
                     var11 - var52.shortMdctSize,
                     this.postfilter_gain,
                     var40,
                     this.postfilter_tapset,
                     var47,
                     var52.window,
                     var54
                  );
               }
            } while (++var9 < var31);

            this.postfilter_period_old = this.postfilter_period;
            this.postfilter_gain_old = this.postfilter_gain;
            this.postfilter_tapset_old = this.postfilter_tapset;
            this.postfilter_period = var39;
            this.postfilter_gain = var40;
            this.postfilter_tapset = var47;
            if (var32 != 0) {
               this.postfilter_period_old = this.postfilter_period;
               this.postfilter_gain_old = this.postfilter_gain;
               this.postfilter_tapset_old = this.postfilter_tapset;
            }

            if (var51 == 1) {
               System.arraycopy(var24, 0, var24, var53, var53);
            }

            if (var29 == 0) {
               System.arraycopy(var25, 0, var26, 0, 2 * var53);
               System.arraycopy(var24, 0, var25, 0, 2 * var53);
               int var83;
               if (this.loss_count < 10) {
                  var83 = var33 * 1;
               } else {
                  var83 = 1024;
               }

               for (int var67 = 0; var67 < 2 * var53; var67++) {
                  var27[var67] = Inlines.MIN16(var27[var67] + var83, var24[var67]);
               }
            } else {
               for (int var68 = 0; var68 < 2 * var53; var68++) {
                  var25[var68] = Inlines.MIN16(var25[var68], var24[var68]);
               }
            }

            var9 = 0;

            do {
               for (int var69 = 0; var69 < var34; var69++) {
                  var24[var9 * var53 + var69] = 0;
                  var25[var9 * var53 + var69] = var26[var9 * var53 + var69] = -28672;
               }

               for (int var70 = var35; var70 < var53; var70++) {
                  var24[var9 * var53 + var70] = 0;
                  var25[var9 * var53 + var70] = var26[var9 * var53 + var70] = -28672;
               }
            } while (++var9 < 2);

            this.rng = (int)var7.rng;
            CeltCommon.deemphasis(var22, var23, var4, var5, var11, var31, this.downsample, var52.preemph, this.preemph_memD, var8);
            this.loss_count = 0;
            if (var7.tell() > 8 * var3) {
               return OpusError.OPUS_INTERNAL_ERROR;
            }

            if (var7.get_error() != 0) {
               this.error = 1;
            }

            return var6 / this.downsample;
         } else {
            this.celt_decode_lost(var11, var32);
            CeltCommon.deemphasis(var22, var23, var4, var5, var11, var31, this.downsample, var52.preemph, this.preemph_memD, var8);
            return var6 / this.downsample;
         }
      } else {
         return OpusError.OPUS_BAD_ARG;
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

   void SetChannels(int var1) {
      if (var1 >= 1 && var1 <= 2) {
         this.stream_channels = var1;
      } else {
         throw new IllegalArgumentException("Channel count must be 1 or 2");
      }
   }

   int GetAndClearError() {
      int var1 = this.error;
      this.error = 0;
      return var1;
   }

   public int GetLookahead() {
      return this.overlap / this.downsample;
   }

   public int GetPitch() {
      return this.postfilter_period;
   }

   public CeltMode GetMode() {
      return this.mode;
   }

   public void SetSignalling(int var1) {
      this.signalling = var1;
   }

   public int GetFinalRange() {
      return this.rng;
   }
}
