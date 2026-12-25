package io.github.jaredmdobson.concentus;

public class OpusEncoder {
   final EncControlState silk_mode = new EncControlState();
   OpusApplication application;
   int channels;
   int delay_compensation;
   int force_channels;
   OpusSignal signal_type;
   OpusBandwidth user_bandwidth;
   OpusBandwidth max_bandwidth;
   OpusMode user_forced_mode;
   int voice_ratio;
   int Fs;
   int use_vbr;
   int vbr_constraint;
   OpusFramesize variable_duration;
   int bitrate_bps;
   int user_bitrate_bps;
   int lsb_depth;
   int encoder_buffer;
   int lfe;
   final TonalityAnalysisState analysis = new TonalityAnalysisState();
   int stream_channels;
   short hybrid_stereo_width_Q14;
   int variable_HP_smth2_Q15;
   int prev_HB_gain;
   final int[] hp_mem = new int[4];
   OpusMode mode;
   OpusMode prev_mode;
   int prev_channels;
   int prev_framesize;
   OpusBandwidth bandwidth;
   int silk_bw_switch;
   int first;
   int[] energy_masking;
   final StereoWidthState width_mem = new StereoWidthState();
   final short[] delay_buffer = new short[960];
   OpusBandwidth detected_bandwidth;
   int rangeFinal;
   final SilkEncoder SilkEncoder = new SilkEncoder();
   final CeltEncoder Celt_Encoder = new CeltEncoder();

   OpusEncoder() {
   }

   void reset() {
      this.silk_mode.Reset();
      this.application = OpusApplication.OPUS_APPLICATION_UNIMPLEMENTED;
      this.channels = 0;
      this.delay_compensation = 0;
      this.force_channels = 0;
      this.signal_type = OpusSignal.OPUS_SIGNAL_UNKNOWN;
      this.user_bandwidth = OpusBandwidth.OPUS_BANDWIDTH_UNKNOWN;
      this.max_bandwidth = OpusBandwidth.OPUS_BANDWIDTH_UNKNOWN;
      this.user_forced_mode = OpusMode.MODE_UNKNOWN;
      this.voice_ratio = 0;
      this.Fs = 0;
      this.use_vbr = 0;
      this.vbr_constraint = 0;
      this.variable_duration = OpusFramesize.OPUS_FRAMESIZE_UNKNOWN;
      this.bitrate_bps = 0;
      this.user_bitrate_bps = 0;
      this.lsb_depth = 0;
      this.encoder_buffer = 0;
      this.lfe = 0;
      this.analysis.Reset();
      this.PartialReset();
   }

   void PartialReset() {
      this.stream_channels = 0;
      this.hybrid_stereo_width_Q14 = 0;
      this.variable_HP_smth2_Q15 = 0;
      this.prev_HB_gain = 0;
      Arrays.MemSet(this.hp_mem, 0, 4);
      this.mode = OpusMode.MODE_UNKNOWN;
      this.prev_mode = OpusMode.MODE_UNKNOWN;
      this.prev_channels = 0;
      this.prev_framesize = 0;
      this.bandwidth = OpusBandwidth.OPUS_BANDWIDTH_UNKNOWN;
      this.silk_bw_switch = 0;
      this.first = 0;
      this.energy_masking = null;
      this.width_mem.Reset();
      Arrays.MemSet(this.delay_buffer, (short)0, 960);
      this.detected_bandwidth = OpusBandwidth.OPUS_BANDWIDTH_UNKNOWN;
      this.rangeFinal = 0;
   }

   public void resetState() {
      EncControlState var1 = new EncControlState();
      this.analysis.Reset();
      this.PartialReset();
      this.Celt_Encoder.ResetState();
      EncodeAPI.silk_InitEncoder(this.SilkEncoder, var1);
      this.stream_channels = this.channels;
      this.hybrid_stereo_width_Q14 = 16384;
      this.prev_HB_gain = 32767;
      this.first = 1;
      this.mode = OpusMode.MODE_HYBRID;
      this.bandwidth = OpusBandwidth.OPUS_BANDWIDTH_FULLBAND;
      this.variable_HP_smth2_Q15 = Inlines.silk_LSHIFT(Inlines.silk_lin2log(60), 8);
   }

   public OpusEncoder(int var1, int var2, OpusApplication var3) throws OpusException {
      if (var1 != 48000 && var1 != 24000 && var1 != 16000 && var1 != 12000 && var1 != 8000) {
         throw new IllegalArgumentException("Sample rate is invalid (must be 8/12/16/24/48 Khz)");
      }

      if (var2 != 1 && var2 != 2) {
         throw new IllegalArgumentException("Number of channels must be 1 or 2");
      }

      int var4 = this.opus_init_encoder(var1, var2, var3);
      if (var4 != OpusError.OPUS_OK) {
         if (var4 == OpusError.OPUS_BAD_ARG) {
            throw new IllegalArgumentException("OPUS_BAD_ARG when creating encoder");
         } else {
            throw new OpusException("Error while initializing encoder", var4);
         }
      }
   }

   int opus_init_encoder(int var1, int var2, OpusApplication var3) {
      if ((var1 == 48000 || var1 == 24000 || var1 == 16000 || var1 == 12000 || var1 == 8000)
         && (var2 == 1 || var2 == 2)
         && var3 != OpusApplication.OPUS_APPLICATION_UNIMPLEMENTED) {
         this.reset();
         SilkEncoder var4 = this.SilkEncoder;
         CeltEncoder var5 = this.Celt_Encoder;
         this.stream_channels = this.channels = var2;
         this.Fs = var1;
         int var7 = EncodeAPI.silk_InitEncoder(var4, this.silk_mode);
         if (var7 != 0) {
            return OpusError.OPUS_INTERNAL_ERROR;
         }

         this.silk_mode.nChannelsAPI = var2;
         this.silk_mode.nChannelsInternal = var2;
         this.silk_mode.API_sampleRate = this.Fs;
         this.silk_mode.maxInternalSampleRate = 16000;
         this.silk_mode.minInternalSampleRate = 8000;
         this.silk_mode.desiredInternalSampleRate = 16000;
         this.silk_mode.payloadSize_ms = 20;
         this.silk_mode.bitRate = 25000;
         this.silk_mode.packetLossPercentage = 0;
         this.silk_mode.complexity = 9;
         this.silk_mode.useInBandFEC = 0;
         this.silk_mode.useDTX = 0;
         this.silk_mode.useCBR = 0;
         this.silk_mode.reducedDependency = 0;
         int var6 = var5.celt_encoder_init(var1, var2);
         if (var6 != OpusError.OPUS_OK) {
            return OpusError.OPUS_INTERNAL_ERROR;
         }

         var5.SetSignalling(0);
         var5.SetComplexity(this.silk_mode.complexity);
         this.use_vbr = 1;
         this.vbr_constraint = 1;
         this.user_bitrate_bps = -1000;
         this.bitrate_bps = 3000 + var1 * var2;
         this.application = var3;
         this.signal_type = OpusSignal.OPUS_SIGNAL_AUTO;
         this.user_bandwidth = OpusBandwidth.OPUS_BANDWIDTH_AUTO;
         this.max_bandwidth = OpusBandwidth.OPUS_BANDWIDTH_FULLBAND;
         this.force_channels = -1000;
         this.user_forced_mode = OpusMode.MODE_AUTO;
         this.voice_ratio = -1;
         this.encoder_buffer = this.Fs / 100;
         this.lsb_depth = 24;
         this.variable_duration = OpusFramesize.OPUS_FRAMESIZE_ARG;
         this.delay_compensation = this.Fs / 250;
         this.hybrid_stereo_width_Q14 = 16384;
         this.prev_HB_gain = 32767;
         this.variable_HP_smth2_Q15 = Inlines.silk_LSHIFT(Inlines.silk_lin2log(60), 8);
         this.first = 1;
         this.mode = OpusMode.MODE_HYBRID;
         this.bandwidth = OpusBandwidth.OPUS_BANDWIDTH_FULLBAND;
         Analysis.tonality_analysis_init(this.analysis);
         return OpusError.OPUS_OK;
      } else {
         return OpusError.OPUS_BAD_ARG;
      }
   }

   int user_bitrate_to_bitrate(int var1, int var2) {
      if (var1 == 0) {
         var1 = this.Fs / 400;
      }

      if (this.user_bitrate_bps == -1000) {
         return 60 * this.Fs / var1 + this.Fs * this.channels;
      } else {
         return this.user_bitrate_bps == -1 ? var2 * 8 * this.Fs / var1 : this.user_bitrate_bps;
      }
   }

   int opus_encode_native(
      short[] var1,
      int var2,
      int var3,
      byte[] var4,
      int var5,
      int var6,
      int var7,
      short[] var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14
   ) {
      int var18 = 0;
      EntropyCoder var20 = new EntropyCoder();
      boolean var22 = false;
      byte var23 = 0;
      byte var24 = 0;
      int var25 = 0;
      byte var26 = 0;
      boolean var29 = false;
      int var30 = 0;
      AnalysisInfo var44 = new AnalysisInfo();
      int var45 = -1;
      int var46 = -1;
      int var40 = Inlines.IMIN(1276, var6);
      this.rangeFinal = 0;
      if ((
            this.variable_duration != OpusFramesize.OPUS_FRAMESIZE_UNKNOWN
               || 400 * var3 == this.Fs
               || 200 * var3 == this.Fs
               || 100 * var3 == this.Fs
               || 50 * var3 == this.Fs
               || 25 * var3 == this.Fs
               || 50 * var3 == 3 * this.Fs
         )
         && 400 * var3 >= this.Fs
         && var40 > 0) {
         SilkEncoder var15 = this.SilkEncoder;
         CeltEncoder var16 = this.Celt_Encoder;
         int var35;
         if (this.application == OpusApplication.OPUS_APPLICATION_RESTRICTED_LOWDELAY) {
            var35 = 0;
         } else {
            var35 = this.delay_compensation;
         }

         var7 = Inlines.IMIN(var7, this.lsb_depth);
         CeltMode var43 = var16.GetMode();
         this.voice_ratio = -1;
         if (this.analysis.enabled) {
            var44.valid = 0;
            if (this.silk_mode.complexity >= 7 && this.Fs == 48000) {
               var45 = this.analysis.read_pos;
               var46 = this.analysis.read_subframe;
               Analysis.run_analysis(this.analysis, var43, var8 != null ? var8 : null, var9, var10, var3, var11, var12, var13, this.Fs, var7, var44);
            }

            this.detected_bandwidth = OpusBandwidth.OPUS_BANDWIDTH_UNKNOWN;
            if (var44.valid != 0) {
               if (this.signal_type == OpusSignal.OPUS_SIGNAL_AUTO) {
                  this.voice_ratio = (int)Math.floor(0.5F + 100.0F * (1.0F - var44.music_prob));
               }

               int var48 = var44.bandwidth;
               if (var48 <= 12) {
                  this.detected_bandwidth = OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND;
               } else if (var48 <= 14) {
                  this.detected_bandwidth = OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND;
               } else if (var48 <= 16) {
                  this.detected_bandwidth = OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND;
               } else if (var48 <= 18) {
                  this.detected_bandwidth = OpusBandwidth.OPUS_BANDWIDTH_SUPERWIDEBAND;
               } else {
                  this.detected_bandwidth = OpusBandwidth.OPUS_BANDWIDTH_FULLBAND;
               }
            }
         }

         int var42;
         if (this.channels == 2 && this.force_channels != 1) {
            var42 = CodecHelpers.compute_stereo_width(var1, var2, var3, this.Fs, this.width_mem);
         } else {
            var42 = 0;
         }

         int var41 = var35;
         this.bitrate_bps = this.user_bitrate_to_bitrate(var3, var40);
         int var36 = this.Fs / var3;
         if (this.use_vbr == 0) {
            int var49 = 3 * this.Fs / var3;
            int var72 = Inlines.IMIN((3 * this.bitrate_bps / 8 + var49 / 2) / var49, var40);
            this.bitrate_bps = var72 * var49 * 8 / 3;
            var40 = var72;
         }

         if (var40 < 3 || this.bitrate_bps < 3 * var36 * 8 || var36 < 50 && (var40 * var36 < 300 || this.bitrate_bps < 2400)) {
            OpusMode var89 = this.mode;
            OpusBandwidth var99 = this.bandwidth == OpusBandwidth.OPUS_BANDWIDTH_UNKNOWN ? OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND : this.bandwidth;
            if (var89 == OpusMode.MODE_UNKNOWN) {
               var89 = OpusMode.MODE_SILK_ONLY;
            }

            if (var36 > 100) {
               var89 = OpusMode.MODE_CELT_ONLY;
            }

            if (var36 < 50) {
               var89 = OpusMode.MODE_SILK_ONLY;
            }

            if (var89 == OpusMode.MODE_SILK_ONLY
               && OpusBandwidthHelpers.GetOrdinal(var99) > OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND)) {
               var99 = OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND;
            } else if (var89 == OpusMode.MODE_CELT_ONLY
               && OpusBandwidthHelpers.GetOrdinal(var99) == OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND)) {
               var99 = OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND;
            } else if (var89 == OpusMode.MODE_HYBRID
               && OpusBandwidthHelpers.GetOrdinal(var99) <= OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_SUPERWIDEBAND)) {
               var99 = OpusBandwidth.OPUS_BANDWIDTH_SUPERWIDEBAND;
            }

            var4[var5] = CodecHelpers.gen_toc(var89, var36, var99, this.stream_channels);
            var18 = 1;
            if (this.use_vbr == 0) {
               var18 = OpusRepacketizer.padPacket(var4, var5, var18, var40);
               if (var18 == OpusError.OPUS_OK) {
                  var18 = var40;
               }
            }

            return var18;
         } else {
            int var37 = var36 * var40 * 8;
            int var34 = this.bitrate_bps - (40 * this.channels + 20) * (this.Fs / var3 - 50);
            int var33;
            if (this.signal_type == OpusSignal.OPUS_SIGNAL_VOICE) {
               var33 = 127;
            } else if (this.signal_type == OpusSignal.OPUS_SIGNAL_MUSIC) {
               var33 = 0;
            } else if (this.voice_ratio >= 0) {
               var33 = this.voice_ratio * 327 >> 8;
               if (this.application == OpusApplication.OPUS_APPLICATION_AUDIO) {
                  var33 = Inlines.IMIN(var33, 115);
               }
            } else if (this.application == OpusApplication.OPUS_APPLICATION_VOIP) {
               var33 = 115;
            } else {
               var33 = 48;
            }

            if (this.force_channels != -1000 && this.channels == 2) {
               this.stream_channels = this.force_channels;
            } else if (this.channels == 2) {
               int var73 = 30000 + (var33 * var33 * 0 >> 14);
               if (this.stream_channels == 2) {
                  var73 -= 1000;
               } else {
                  var73 += 1000;
               }

               this.stream_channels = var34 > var73 ? 2 : 1;
            } else {
               this.stream_channels = this.channels;
            }

            var34 = this.bitrate_bps - (40 * this.stream_channels + 20) * (this.Fs / var3 - 50);
            if (this.application == OpusApplication.OPUS_APPLICATION_RESTRICTED_LOWDELAY) {
               this.mode = OpusMode.MODE_CELT_ONLY;
            } else if (this.user_forced_mode == OpusMode.MODE_AUTO) {
               int var75 = Inlines.MULT16_32_Q15(32767 - var42, OpusTables.mode_thresholds[0][0])
                  + Inlines.MULT16_32_Q15(var42, OpusTables.mode_thresholds[1][0]);
               int var90 = Inlines.MULT16_32_Q15(32767 - var42, OpusTables.mode_thresholds[1][1])
                  + Inlines.MULT16_32_Q15(var42, OpusTables.mode_thresholds[1][1]);
               int var50 = var90 + (var33 * var33 * (var75 - var90) >> 14);
               if (this.application == OpusApplication.OPUS_APPLICATION_VOIP) {
                  var50 += 8000;
               }

               if (this.prev_mode == OpusMode.MODE_CELT_ONLY) {
                  var50 -= 4000;
               } else if (this.prev_mode != OpusMode.MODE_AUTO && this.prev_mode != OpusMode.MODE_UNKNOWN) {
                  var50 += 4000;
               }

               this.mode = var34 >= var50 ? OpusMode.MODE_CELT_ONLY : OpusMode.MODE_SILK_ONLY;
               if (this.silk_mode.useInBandFEC != 0 && this.silk_mode.packetLossPercentage > 128 - var33 >> 4) {
                  this.mode = OpusMode.MODE_SILK_ONLY;
               }

               if (this.silk_mode.useDTX != 0 && var33 > 100) {
                  this.mode = OpusMode.MODE_SILK_ONLY;
               }
            } else {
               this.mode = this.user_forced_mode;
            }

            if (this.mode != OpusMode.MODE_CELT_ONLY && var3 < this.Fs / 100) {
               this.mode = OpusMode.MODE_CELT_ONLY;
            }

            if (this.lfe != 0) {
               this.mode = OpusMode.MODE_CELT_ONLY;
            }

            if (var40 < (var36 > 50 ? 12000 : 8000) * var3 / (this.Fs * 8)) {
               this.mode = OpusMode.MODE_CELT_ONLY;
            }

            if (this.stream_channels == 1
               && this.prev_channels == 2
               && this.silk_mode.toMono == 0
               && this.mode != OpusMode.MODE_CELT_ONLY
               && this.prev_mode != OpusMode.MODE_CELT_ONLY) {
               this.silk_mode.toMono = 1;
               this.stream_channels = 2;
            } else {
               this.silk_mode.toMono = 0;
            }

            if (this.prev_mode != OpusMode.MODE_AUTO
               && this.prev_mode != OpusMode.MODE_UNKNOWN
               && (
                  this.mode != OpusMode.MODE_CELT_ONLY && this.prev_mode == OpusMode.MODE_CELT_ONLY
                     || this.mode == OpusMode.MODE_CELT_ONLY && this.prev_mode != OpusMode.MODE_CELT_ONLY
               )) {
               var24 = 1;
               var26 = (byte)(this.mode != OpusMode.MODE_CELT_ONLY ? 1 : 0);
               if (var26 == 0) {
                  if (var3 >= this.Fs / 100) {
                     this.mode = this.prev_mode;
                     var29 = true;
                  } else {
                     var24 = 0;
                  }
               }
            }

            if (this.silk_bw_switch != 0) {
               var24 = 1;
               var26 = 1;
               this.silk_bw_switch = 0;
               var22 = true;
            }

            if (var24 != 0) {
               var25 = Inlines.IMIN(257, var40 * (this.Fs / 200) / (var3 + this.Fs / 200));
               if (this.use_vbr != 0) {
                  var25 = Inlines.IMIN(var25, this.bitrate_bps / 1600);
               }
            }

            if (this.mode != OpusMode.MODE_CELT_ONLY && this.prev_mode == OpusMode.MODE_CELT_ONLY) {
               EncControlState var76 = new EncControlState();
               EncodeAPI.silk_InitEncoder(var15, var76);
               var22 = true;
            }

            if (this.mode == OpusMode.MODE_CELT_ONLY || this.first != 0 || this.silk_mode.allowBandwidthSwitch != 0) {
               int[] var100 = new int[8];
               OpusBandwidth var51 = OpusBandwidth.OPUS_BANDWIDTH_FULLBAND;
               int var52 = var34;
               if (this.mode != OpusMode.MODE_CELT_ONLY) {
                  var52 = var52 * (45 + this.silk_mode.complexity) / 50;
                  if (this.use_vbr == 0) {
                     var52 -= 1000;
                  }
               }

               int[] var77;
               int[] var91;
               if (this.channels == 2 && this.force_channels != 1) {
                  var77 = OpusTables.stereo_voice_bandwidth_thresholds;
                  var91 = OpusTables.stereo_music_bandwidth_thresholds;
               } else {
                  var77 = OpusTables.mono_voice_bandwidth_thresholds;
                  var91 = OpusTables.mono_music_bandwidth_thresholds;
               }

               for (int var17 = 0; var17 < 8; var17++) {
                  var100[var17] = var91[var17] + (var33 * var33 * (var77[var17] - var91[var17]) >> 14);
               }

               do {
                  int var53 = var100[2 * (OpusBandwidthHelpers.GetOrdinal(var51) - OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND))];
                  int var54 = var100[2 * (OpusBandwidthHelpers.GetOrdinal(var51) - OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND))
                     + 1];
                  if (this.first == 0) {
                     if (OpusBandwidthHelpers.GetOrdinal(this.bandwidth) >= OpusBandwidthHelpers.GetOrdinal(var51)) {
                        var53 -= var54;
                     } else {
                        var53 += var54;
                     }
                  }

                  if (var52 >= var53) {
                     break;
                  }

                  var51 = OpusBandwidthHelpers.SUBTRACT(var51, 1);
               } while (OpusBandwidthHelpers.GetOrdinal(var51) > OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND));

               this.bandwidth = var51;
               if (this.first == 0
                  && this.mode != OpusMode.MODE_CELT_ONLY
                  && this.silk_mode.inWBmodeWithoutVariableLP == 0
                  && OpusBandwidthHelpers.GetOrdinal(this.bandwidth) > OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND)) {
                  this.bandwidth = OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND;
               }
            }

            if (OpusBandwidthHelpers.GetOrdinal(this.bandwidth) > OpusBandwidthHelpers.GetOrdinal(this.max_bandwidth)) {
               this.bandwidth = this.max_bandwidth;
            }

            if (this.user_bandwidth != OpusBandwidth.OPUS_BANDWIDTH_AUTO) {
               this.bandwidth = this.user_bandwidth;
            }

            if (this.mode != OpusMode.MODE_CELT_ONLY && var37 < 15000) {
               this.bandwidth = OpusBandwidthHelpers.MIN(this.bandwidth, OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND);
            }

            if (this.Fs <= 24000
               && OpusBandwidthHelpers.GetOrdinal(this.bandwidth) > OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_SUPERWIDEBAND)) {
               this.bandwidth = OpusBandwidth.OPUS_BANDWIDTH_SUPERWIDEBAND;
            }

            if (this.Fs <= 16000 && OpusBandwidthHelpers.GetOrdinal(this.bandwidth) > OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND)) {
               this.bandwidth = OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND;
            }

            if (this.Fs <= 12000 && OpusBandwidthHelpers.GetOrdinal(this.bandwidth) > OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND)) {
               this.bandwidth = OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND;
            }

            if (this.Fs <= 8000 && OpusBandwidthHelpers.GetOrdinal(this.bandwidth) > OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND)) {
               this.bandwidth = OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND;
            }

            if (this.detected_bandwidth != OpusBandwidth.OPUS_BANDWIDTH_UNKNOWN && this.user_bandwidth == OpusBandwidth.OPUS_BANDWIDTH_AUTO) {
               OpusBandwidth var78;
               if (var34 <= 18000 * this.stream_channels && this.mode == OpusMode.MODE_CELT_ONLY) {
                  var78 = OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND;
               } else if (var34 <= 24000 * this.stream_channels && this.mode == OpusMode.MODE_CELT_ONLY) {
                  var78 = OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND;
               } else if (var34 <= 30000 * this.stream_channels) {
                  var78 = OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND;
               } else if (var34 <= 44000 * this.stream_channels) {
                  var78 = OpusBandwidth.OPUS_BANDWIDTH_SUPERWIDEBAND;
               } else {
                  var78 = OpusBandwidth.OPUS_BANDWIDTH_FULLBAND;
               }

               this.detected_bandwidth = OpusBandwidthHelpers.MAX(this.detected_bandwidth, var78);
               this.bandwidth = OpusBandwidthHelpers.MIN(this.bandwidth, this.detected_bandwidth);
            }

            var16.SetLSBDepth(var7);
            if (this.mode == OpusMode.MODE_CELT_ONLY && this.bandwidth == OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND) {
               this.bandwidth = OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND;
            }

            if (this.lfe != 0) {
               this.bandwidth = OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND;
            }

            if (var3 <= this.Fs / 50
               || this.mode != OpusMode.MODE_CELT_ONLY
                  && OpusBandwidthHelpers.GetOrdinal(this.bandwidth) <= OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND)) {
               OpusBandwidth var38 = this.bandwidth;
               if (this.mode == OpusMode.MODE_SILK_ONLY
                  && OpusBandwidthHelpers.GetOrdinal(var38) > OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND)) {
                  this.mode = OpusMode.MODE_HYBRID;
               }

               if (this.mode == OpusMode.MODE_HYBRID
                  && OpusBandwidthHelpers.GetOrdinal(var38) <= OpusBandwidthHelpers.GetOrdinal(OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND)) {
                  this.mode = OpusMode.MODE_SILK_ONLY;
               }

               int var21 = Inlines.IMIN(var40 - var25, this.bitrate_bps * var3 / (this.Fs * 8)) - 1;
               var20.enc_init(var4, ++var5, var40 - 1);
               short[] var27 = new short[(var41 + var3) * this.channels];
               System.arraycopy(this.delay_buffer, (this.encoder_buffer - var41) * this.channels, var27, 0, var41 * this.channels);
               int var32;
               if (this.mode == OpusMode.MODE_CELT_ONLY) {
                  var32 = Inlines.silk_LSHIFT(Inlines.silk_lin2log(60), 8);
               } else {
                  var32 = var15.state_Fxx[0].variable_HP_smth1_Q15;
               }

               this.variable_HP_smth2_Q15 = Inlines.silk_SMLAWB(this.variable_HP_smth2_Q15, var32 - this.variable_HP_smth2_Q15, 983);
               int var31 = Inlines.silk_log2lin(Inlines.silk_RSHIFT(this.variable_HP_smth2_Q15, 8));
               if (this.application == OpusApplication.OPUS_APPLICATION_VOIP) {
                  CodecHelpers.hp_cutoff(var1, var2, var31, var27, var41 * this.channels, this.hp_mem, var3, this.channels, this.Fs);
               } else {
                  CodecHelpers.dc_reject(var1, var2, 3, var27, var41 * this.channels, this.hp_mem, var3, this.channels, this.Fs);
               }

               int var39 = 32767;
               if (this.mode != OpusMode.MODE_CELT_ONLY) {
                  short[] var102 = new short[this.channels * var3];
                  int var80 = 8 * var21 * var36;
                  if (this.mode == OpusMode.MODE_HYBRID) {
                     this.silk_mode.bitRate = this.stream_channels * (5000 + (this.Fs == 100 * var3 ? 1000 : 0));
                     if (var38 == OpusBandwidth.OPUS_BANDWIDTH_SUPERWIDEBAND) {
                        this.silk_mode.bitRate = this.silk_mode.bitRate + (var80 - this.silk_mode.bitRate) * 2 / 3;
                     } else {
                        this.silk_mode.bitRate = this.silk_mode.bitRate + (var80 - this.silk_mode.bitRate) * 3 / 5;
                     }

                     if (this.silk_mode.bitRate > var80 * 4 / 5) {
                        this.silk_mode.bitRate = var80 * 4 / 5;
                     }

                     if (this.energy_masking == null) {
                        int var93 = var80 - this.silk_mode.bitRate;
                        int var105 = var38 == OpusBandwidth.OPUS_BANDWIDTH_SUPERWIDEBAND ? 3000 : 3600;
                        var39 = Inlines.SHL32(var93, 9) / Inlines.SHR32(var93 + this.stream_channels * var105, 6);
                        var39 = var39 < 28086 ? var39 + 4681 : 32767;
                     }
                  } else {
                     this.silk_mode.bitRate = var80;
                  }

                  if (this.energy_masking != null && this.use_vbr != 0 && this.lfe == 0) {
                     int var106 = 0;
                     byte var120 = 17;
                     short var121 = 16000;
                     if (this.bandwidth == OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND) {
                        var120 = 13;
                        var121 = 8000;
                     } else if (this.bandwidth == OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND) {
                        var120 = 15;
                        var121 = 12000;
                     }

                     for (int var119 = 0; var119 < this.channels; var119++) {
                        for (int var62 = 0; var62 < var120; var62++) {
                           int var122 = Inlines.MAX16(Inlines.MIN16(this.energy_masking[21 * var119 + var62], 512), -2048);
                           if (var122 > 0) {
                              var122 = Inlines.HALF16(var122);
                           }

                           var106 += var122;
                        }
                     }

                     int var112 = var106 / var120 * this.channels;
                     var112 += 205;
                     int var116 = Inlines.PSHR32(Inlines.MULT16_16(var121, var112), 10);
                     var116 = Inlines.MAX32(var116, -2 * this.silk_mode.bitRate / 3);
                     if (this.bandwidth != OpusBandwidth.OPUS_BANDWIDTH_SUPERWIDEBAND && this.bandwidth != OpusBandwidth.OPUS_BANDWIDTH_FULLBAND) {
                        this.silk_mode.bitRate += var116;
                     } else {
                        this.silk_mode.bitRate += 3 * var116 / 5;
                     }

                     var21 += var116 * var3 / (8 * this.Fs);
                  }

                  this.silk_mode.payloadSize_ms = 1000 * var3 / this.Fs;
                  this.silk_mode.nChannelsAPI = this.channels;
                  this.silk_mode.nChannelsInternal = this.stream_channels;
                  if (var38 == OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND) {
                     this.silk_mode.desiredInternalSampleRate = 8000;
                  } else if (var38 == OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND) {
                     this.silk_mode.desiredInternalSampleRate = 12000;
                  } else {
                     Inlines.OpusAssert(this.mode == OpusMode.MODE_HYBRID || var38 == OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND);
                     this.silk_mode.desiredInternalSampleRate = 16000;
                  }

                  if (this.mode == OpusMode.MODE_HYBRID) {
                     this.silk_mode.minInternalSampleRate = 16000;
                  } else {
                     this.silk_mode.minInternalSampleRate = 8000;
                  }

                  if (this.mode == OpusMode.MODE_SILK_ONLY) {
                     int var107 = var37;
                     this.silk_mode.maxInternalSampleRate = 16000;
                     if (var36 > 50) {
                        var107 = var107 * 2 / 3;
                     }

                     if (var107 < 13000) {
                        this.silk_mode.maxInternalSampleRate = 12000;
                        this.silk_mode.desiredInternalSampleRate = Inlines.IMIN(12000, this.silk_mode.desiredInternalSampleRate);
                     }

                     if (var107 < 9600) {
                        this.silk_mode.maxInternalSampleRate = 8000;
                        this.silk_mode.desiredInternalSampleRate = Inlines.IMIN(8000, this.silk_mode.desiredInternalSampleRate);
                     }
                  } else {
                     this.silk_mode.maxInternalSampleRate = 16000;
                  }

                  this.silk_mode.useCBR = this.use_vbr == 0 ? 1 : 0;
                  int var19 = Inlines.IMIN(1275, var40 - 1 - var25);
                  this.silk_mode.maxBits = var19 * 8;
                  if (this.mode == OpusMode.MODE_HYBRID) {
                     this.silk_mode.maxBits = this.silk_mode.maxBits * 9 / 10;
                  }

                  if (this.silk_mode.useCBR != 0) {
                     this.silk_mode.maxBits = this.silk_mode.bitRate * var3 / (this.Fs * 8) * 8;
                     this.silk_mode.bitRate = Inlines.IMAX(1, this.silk_mode.bitRate - 2000);
                  }

                  if (var22) {
                     BoxedValueInt var108 = new BoxedValueInt(0);
                     int var114 = this.channels * (this.encoder_buffer - this.delay_compensation - this.Fs / 400);
                     CodecHelpers.gain_fade(this.delay_buffer, var114, 0, 32767, var43.overlap, this.Fs / 400, this.channels, var43.window, this.Fs);
                     Arrays.MemSet(this.delay_buffer, (short)0, var114);
                     System.arraycopy(this.delay_buffer, 0, var102, 0, this.encoder_buffer * this.channels);
                     EncodeAPI.silk_Encode(var15, this.silk_mode, var102, this.encoder_buffer, null, var108, 1);
                  }

                  System.arraycopy(var27, var41 * this.channels, var102, 0, var3 * this.channels);
                  BoxedValueInt var109 = new BoxedValueInt(var19);
                  var18 = EncodeAPI.silk_Encode(var15, this.silk_mode, var102, var3, var20, var109, 0);
                  var19 = var109.Val;
                  if (var18 != 0) {
                     return OpusError.OPUS_INTERNAL_ERROR;
                  }

                  if (var19 == 0) {
                     this.rangeFinal = 0;
                     var4[var5 - 1] = CodecHelpers.gen_toc(this.mode, this.Fs / var3, var38, this.stream_channels);
                     return 1;
                  }

                  if (this.mode == OpusMode.MODE_SILK_ONLY) {
                     if (this.silk_mode.internalSampleRate == 8000) {
                        var38 = OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND;
                     } else if (this.silk_mode.internalSampleRate == 12000) {
                        var38 = OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND;
                     } else if (this.silk_mode.internalSampleRate == 16000) {
                        var38 = OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND;
                     }
                  } else {
                     Inlines.OpusAssert(this.silk_mode.internalSampleRate == 16000);
                  }

                  this.silk_mode.opusCanSwitch = this.silk_mode.switchReady;
                  if (this.silk_mode.opusCanSwitch != 0) {
                     var24 = 1;
                     var26 = 0;
                     this.silk_bw_switch = 1;
                  }
               }

               int var81 = 21;
               switch (var38) {
                  case OPUS_BANDWIDTH_NARROWBAND:
                     var81 = 13;
                     break;
                  case OPUS_BANDWIDTH_MEDIUMBAND:
                  case OPUS_BANDWIDTH_WIDEBAND:
                     var81 = 17;
                     break;
                  case OPUS_BANDWIDTH_SUPERWIDEBAND:
                     var81 = 19;
                     break;
                  case OPUS_BANDWIDTH_FULLBAND:
                     var81 = 21;
               }

               var16.SetEndBand(var81);
               var16.SetChannels(this.stream_channels);
               var16.SetBitrate(-1);
               int var28;
               if (this.mode != OpusMode.MODE_SILK_ONLY) {
                  var81 = (byte)2;
                  var16.SetVBR(false);
                  if (this.silk_mode.reducedDependency != 0) {
                     var81 = (byte)0;
                  }

                  var16.SetPrediction(var81);
                  if (this.mode == OpusMode.MODE_HYBRID) {
                     int var94 = var20.tell() + 7 >> 3;
                     if (var24 != 0) {
                        var94 += this.mode == OpusMode.MODE_HYBRID ? 3 : 1;
                     }

                     if (this.use_vbr != 0) {
                        var28 = var94 + var21 - this.silk_mode.bitRate * var3 / (8 * this.Fs);
                     } else {
                        var28 = var94 > var21 ? var94 : var21;
                     }
                  } else if (this.use_vbr != 0) {
                     int var95 = 0;
                     if (this.analysis.enabled && this.variable_duration == OpusFramesize.OPUS_FRAMESIZE_VARIABLE && var3 != this.Fs / 50) {
                        var95 = (60 * this.stream_channels + 40) * (this.Fs / var3 - 50);
                        if (var44.valid != 0) {
                           var95 = (int)(var95 * (1.0F + 0.5F * var44.tonality));
                        }
                     }

                     var16.SetVBR(true);
                     var16.SetVBRConstraint(this.vbr_constraint != 0);
                     var16.SetBitrate(this.bitrate_bps + var95);
                     var28 = var40 - 1 - var25;
                  } else {
                     var28 = var21;
                  }
               } else {
                  var28 = 0;
               }

               short[] var47 = new short[this.channels * this.Fs / 400];
               if (this.mode != OpusMode.MODE_SILK_ONLY
                  && this.mode != this.prev_mode
                  && this.prev_mode != OpusMode.MODE_AUTO
                  && this.prev_mode != OpusMode.MODE_UNKNOWN) {
                  System.arraycopy(this.delay_buffer, (this.encoder_buffer - var41 - this.Fs / 400) * this.channels, var47, 0, this.channels * this.Fs / 400);
               }

               if (this.channels * (this.encoder_buffer - (var3 + var41)) > 0) {
                  Arrays.MemMove(this.delay_buffer, this.channels * var3, 0, this.channels * (this.encoder_buffer - var3 - var41));
                  System.arraycopy(var27, 0, this.delay_buffer, this.channels * (this.encoder_buffer - var3 - var41), (var3 + var41) * this.channels);
               } else {
                  System.arraycopy(var27, (var3 + var41 - this.encoder_buffer) * this.channels, this.delay_buffer, 0, this.encoder_buffer * this.channels);
               }

               if (this.prev_HB_gain < 32767 || var39 < 32767) {
                  CodecHelpers.gain_fade(var27, 0, this.prev_HB_gain, var39, var43.overlap, var3, this.channels, var43.window, this.Fs);
               }

               this.prev_HB_gain = var39;
               if (this.mode != OpusMode.MODE_HYBRID || this.stream_channels == 1) {
                  this.silk_mode.stereoWidth_Q14 = Inlines.IMIN(16384, 2 * Inlines.IMAX(0, var34 - 30000));
               }

               if (this.energy_masking == null && this.channels == 2 && (this.hybrid_stereo_width_Q14 < 16384 || this.silk_mode.stereoWidth_Q14 < 16384)) {
                  var81 = this.hybrid_stereo_width_Q14;
                  int var96 = this.silk_mode.stereoWidth_Q14;
                  var81 = var81 == 16384 ? 32767 : Inlines.SHL16((int)var81, 1);
                  var96 = var96 == 16384 ? 32767 : Inlines.SHL16(var96, 1);
                  CodecHelpers.stereo_fade(var27, var81, var96, var43.overlap, var3, this.channels, var43.window, this.Fs);
                  this.hybrid_stereo_width_Q14 = (short)this.silk_mode.stereoWidth_Q14;
               }

               if (this.mode != OpusMode.MODE_CELT_ONLY && var20.tell() + 17 + 20 * (this.mode == OpusMode.MODE_HYBRID ? 1 : 0) <= 8 * (var40 - 1)) {
                  if (this.mode == OpusMode.MODE_HYBRID && (var24 != 0 || var20.tell() + 37 <= 8 * var28)) {
                     var20.enc_bit_logp(var24, 12);
                  }

                  if (var24 != 0) {
                     var20.enc_bit_logp(var26, 1);
                     if (this.mode == OpusMode.MODE_HYBRID) {
                        var81 = var40 - 1 - var28;
                     } else {
                        var81 = var40 - 1 - (var20.tell() + 7 >> 3);
                     }

                     var25 = Inlines.IMIN(var81, this.bitrate_bps / 1600);
                     var25 = Inlines.IMIN(257, Inlines.IMAX(2, var25));
                     if (this.mode == OpusMode.MODE_HYBRID) {
                        var20.enc_uint(var25 - 2, 256L);
                     }
                  }
               } else {
                  var24 = 0;
               }

               if (var24 == 0) {
                  this.silk_bw_switch = 0;
                  var25 = 0;
               }

               if (this.mode != OpusMode.MODE_CELT_ONLY) {
                  var23 = 17;
               }

               if (this.mode == OpusMode.MODE_SILK_ONLY) {
                  var18 = var20.tell() + 7 >> 3;
                  var20.enc_done();
                  var28 = var18;
               } else {
                  var28 = Inlines.IMIN(var40 - 1 - var25, var28);
                  var20.enc_shrink(var28);
               }

               if (this.analysis.enabled && var24 != 0 || this.mode != OpusMode.MODE_SILK_ONLY) {
                  var44.enabled = this.analysis.enabled;
                  var16.SetAnalysis(var44);
               }

               if (var24 != 0 && var26 != 0) {
                  var16.SetStartBand(0);
                  var16.SetVBR(false);
                  var81 = var16.celt_encode_with_ec(var27, 0, this.Fs / 200, var4, var5 + var28, var25, null);
                  if (var81 < 0) {
                     return OpusError.OPUS_INTERNAL_ERROR;
                  }

                  var30 = var16.GetFinalRange();
                  var16.ResetState();
               }

               var16.SetStartBand(var23);
               if (this.mode != OpusMode.MODE_SILK_ONLY) {
                  if (this.mode != this.prev_mode && this.prev_mode != OpusMode.MODE_AUTO && this.prev_mode != OpusMode.MODE_UNKNOWN) {
                     byte[] var87 = new byte[2];
                     var16.ResetState();
                     var16.celt_encode_with_ec(var47, 0, this.Fs / 400, var87, 0, 2, null);
                     var16.SetPrediction(0);
                  }

                  if (var20.tell() <= 8 * var28) {
                     var18 = var16.celt_encode_with_ec(var27, 0, var3, null, 0, var28, var20);
                     if (var18 < 0) {
                        return OpusError.OPUS_INTERNAL_ERROR;
                     }
                  }
               }

               if (var24 != 0 && var26 == 0) {
                  byte[] var98 = new byte[2];
                  int var103 = this.Fs / 200;
                  int var110 = this.Fs / 400;
                  var16.ResetState();
                  var16.SetStartBand(0);
                  var16.SetPrediction(0);
                  var16.celt_encode_with_ec(var27, this.channels * (var3 - var103 - var110), var110, var98, 0, 2, null);
                  var81 = var16.celt_encode_with_ec(var27, this.channels * (var3 - var103), var103, var4, var5 + var28, var25, null);
                  if (var81 < 0) {
                     return OpusError.OPUS_INTERNAL_ERROR;
                  }

                  var30 = var16.GetFinalRange();
               }

               var4[--var5] = CodecHelpers.gen_toc(this.mode, this.Fs / var3, var38, this.stream_channels);
               this.rangeFinal = (int)var20.rng ^ var30;
               if (var29) {
                  this.prev_mode = OpusMode.MODE_CELT_ONLY;
               } else {
                  this.prev_mode = this.mode;
               }

               this.prev_channels = this.stream_channels;
               this.prev_framesize = var3;
               this.first = 0;
               if (var20.tell() > (var40 - 1) * 8) {
                  if (var40 < 2) {
                     return OpusError.OPUS_BUFFER_TOO_SMALL;
                  }

                  var4[var5 + 1] = 0;
                  var18 = 1;
                  this.rangeFinal = 0;
               } else if (this.mode == OpusMode.MODE_SILK_ONLY && var24 == 0) {
                  while (var18 > 2 && var4[var5 + var18] == 0) {
                     var18--;
                  }
               }

               var18 += 1 + var25;
               if (this.use_vbr == 0) {
                  if (OpusRepacketizer.padPacket(var4, var5, var18, var40) != OpusError.OPUS_OK) {
                     return OpusError.OPUS_INTERNAL_ERROR;
                  }

                  var18 = var40;
               }

               return var18;
            } else {
               if (this.analysis.enabled && var45 != -1) {
                  this.analysis.read_pos = var45;
                  this.analysis.read_subframe = var46;
               }

               int var92 = var3 > this.Fs / 25 ? 3 : 2;
               int var55 = Inlines.IMIN(1276, (var6 - 3) / var92);
               byte[] var79 = new byte[var92 * var55];
               OpusRepacketizer var118 = new OpusRepacketizer();
               OpusMode var115 = this.user_forced_mode;
               OpusBandwidth var101 = this.user_bandwidth;
               int var104 = this.force_channels;
               this.user_forced_mode = this.mode;
               this.user_bandwidth = this.bandwidth;
               this.force_channels = this.stream_channels;
               int var111 = this.silk_mode.toMono;
               if (var111 != 0) {
                  this.force_channels = 1;
               } else {
                  this.prev_channels = this.stream_channels;
               }

               for (int var61 = 0; var61 < var92; var61++) {
                  this.silk_mode.toMono = 0;
                  if (var29 && var61 == var92 - 1) {
                     this.user_forced_mode = OpusMode.MODE_CELT_ONLY;
                  }

                  int var57 = this.opus_encode_native(
                     var1,
                     var2 + var61 * (this.channels * this.Fs / 50),
                     this.Fs / 50,
                     var79,
                     var61 * var55,
                     var55,
                     var7,
                     null,
                     0,
                     0,
                     var11,
                     var12,
                     var13,
                     var14
                  );
                  if (var57 < 0) {
                     return OpusError.OPUS_INTERNAL_ERROR;
                  }

                  var18 = var118.addPacket(var79, var61 * var55, var57);
                  if (var18 < 0) {
                     return OpusError.OPUS_INTERNAL_ERROR;
                  }
               }

               int var56;
               if (this.use_vbr != 0) {
                  var56 = var6;
               } else {
                  var56 = Inlines.IMIN(3 * this.bitrate_bps / (1200 / var92), var6);
               }

               var18 = var118.opus_repacketizer_out_range_impl(0, var92, var4, var5, var56, 0, this.use_vbr == 0 ? 1 : 0);
               if (var18 < 0) {
                  return OpusError.OPUS_INTERNAL_ERROR;
               }

               this.user_forced_mode = var115;
               this.user_bandwidth = var101;
               this.force_channels = var104;
               this.silk_mode.toMono = var111;
               return var18;
            }
         }
      } else {
         return OpusError.OPUS_BAD_ARG;
      }
   }

   public int encode(short[] var1, int var2, int var3, byte[] var4, int var5, int var6) throws OpusException {
      if (var5 + var6 > var4.length) {
         throw new IllegalArgumentException("Output buffer is too small: Stated size is " + var6 + " bytes, actual size is " + (var4.length - var5) + " bytes");
      }

      int var7;
      if (this.application == OpusApplication.OPUS_APPLICATION_RESTRICTED_LOWDELAY) {
         var7 = 0;
      } else {
         var7 = this.delay_compensation;
      }

      int var8 = CodecHelpers.compute_frame_size(
         var1, var2, var3, this.variable_duration, this.channels, this.Fs, this.bitrate_bps, var7, this.analysis.subframe_mem, this.analysis.enabled
      );
      if (var2 + var8 > var1.length) {
         throw new IllegalArgumentException("Not enough samples provided in input signal: Expected " + var8 + " samples, found " + (var1.length - var2));
      }

      try {
         int var9 = this.opus_encode_native(var1, var2, var8, var4, var5, var6, 16, var1, var2, var3, 0, -2, this.channels, 0);
         if (var9 < 0) {
            if (var9 == OpusError.OPUS_BAD_ARG) {
               throw new IllegalArgumentException("OPUS_BAD_ARG while encoding");
            } else {
               throw new OpusException("An error occurred during encoding", var9);
            }
         } else {
            return var9;
         }
      } catch (ArithmeticException var10) {
         throw new OpusException("Internal error during encoding: " + var10.getMessage());
      }
   }

   public int encode(byte[] var1, int var2, int var3, byte[] var4, int var5, int var6) throws OpusException {
      short[] var7 = new short[var3 * this.channels];
      int var8 = 0;
      int var9 = var2;

      while (var8 < var7.length) {
         var7[var8] = (short)((var1[var9] & 0xFF | var1[var9 + 1] << 8) & 65535);
         var9 += 2;
         var8++;
      }

      return this.encode(var7, 0, var3, var4, var5, var6);
   }

   public OpusApplication getApplication() {
      return this.application;
   }

   public void setApplication(OpusApplication var1) {
      if (this.first == 0 && this.application != var1) {
         throw new IllegalArgumentException("Application cannot be changed after encoding has started");
      }

      this.application = var1;
   }

   public int getBitrate() {
      return this.user_bitrate_to_bitrate(this.prev_framesize, 1276);
   }

   public void setBitrate(int var1) {
      if (var1 != -1000 && var1 != -1) {
         if (var1 <= 0) {
            throw new IllegalArgumentException("Bitrate must be positive");
         }

         if (var1 <= 500) {
            var1 = 500;
         } else if (var1 > 300000 * this.channels) {
            var1 = 300000 * this.channels;
         }
      }

      this.user_bitrate_bps = var1;
   }

   public int getForceChannels() {
      return this.force_channels;
   }

   public void setForceChannels(int var1) {
      if ((var1 < 1 || var1 > this.channels) && var1 != -1000) {
         throw new IllegalArgumentException("Force channels must be <= num. of channels");
      }

      this.force_channels = var1;
   }

   public OpusBandwidth getMaxBandwidth() {
      return this.max_bandwidth;
   }

   public void setMaxBandwidth(OpusBandwidth var1) {
      this.max_bandwidth = var1;
      if (this.max_bandwidth == OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND) {
         this.silk_mode.maxInternalSampleRate = 8000;
      } else if (this.max_bandwidth == OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND) {
         this.silk_mode.maxInternalSampleRate = 12000;
      } else {
         this.silk_mode.maxInternalSampleRate = 16000;
      }
   }

   public OpusBandwidth getBandwidth() {
      return this.bandwidth;
   }

   public void setBandwidth(OpusBandwidth var1) {
      this.user_bandwidth = var1;
      if (this.user_bandwidth == OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND) {
         this.silk_mode.maxInternalSampleRate = 8000;
      } else if (this.user_bandwidth == OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND) {
         this.silk_mode.maxInternalSampleRate = 12000;
      } else {
         this.silk_mode.maxInternalSampleRate = 16000;
      }
   }

   public boolean getUseDTX() {
      return this.silk_mode.useDTX != 0;
   }

   public void setUseDTX(boolean var1) {
      this.silk_mode.useDTX = var1 ? 1 : 0;
   }

   public int getComplexity() {
      return this.silk_mode.complexity;
   }

   public void setComplexity(int var1) {
      if (var1 >= 0 && var1 <= 10) {
         this.silk_mode.complexity = var1;
         this.Celt_Encoder.SetComplexity(var1);
      } else {
         throw new IllegalArgumentException("Complexity must be between 0 and 10");
      }
   }

   public boolean getUseInbandFEC() {
      return this.silk_mode.useInBandFEC != 0;
   }

   public void setUseInbandFEC(boolean var1) {
      this.silk_mode.useInBandFEC = var1 ? 1 : 0;
   }

   public int getPacketLossPercent() {
      return this.silk_mode.packetLossPercentage;
   }

   public void setPacketLossPercent(int var1) {
      if (var1 >= 0 && var1 <= 100) {
         this.silk_mode.packetLossPercentage = var1;
         this.Celt_Encoder.SetPacketLossPercent(var1);
      } else {
         throw new IllegalArgumentException("Packet loss must be between 0 and 100");
      }
   }

   public boolean getUseVBR() {
      return this.use_vbr != 0;
   }

   public void setUseVBR(boolean var1) {
      this.use_vbr = var1 ? 1 : 0;
      this.silk_mode.useCBR = var1 ? 0 : 1;
   }

   public boolean getUseConstrainedVBR() {
      return this.vbr_constraint != 0;
   }

   public void setUseConstrainedVBR(boolean var1) {
      this.vbr_constraint = var1 ? 1 : 0;
   }

   public OpusSignal getSignalType() {
      return this.signal_type;
   }

   public void setSignalType(OpusSignal var1) {
      this.signal_type = var1;
   }

   public int getLookahead() {
      int var1 = this.Fs / 400;
      if (this.application != OpusApplication.OPUS_APPLICATION_RESTRICTED_LOWDELAY) {
         var1 += this.delay_compensation;
      }

      return var1;
   }

   public int getSampleRate() {
      return this.Fs;
   }

   public int getFinalRange() {
      return this.rangeFinal;
   }

   public int getLSBDepth() {
      return this.lsb_depth;
   }

   public void setLSBDepth(int var1) {
      if (var1 >= 8 && var1 <= 24) {
         this.lsb_depth = var1;
      } else {
         throw new IllegalArgumentException("LSB depth must be between 8 and 24");
      }
   }

   public OpusFramesize getExpertFrameDuration() {
      return this.variable_duration;
   }

   public void setExpertFrameDuration(OpusFramesize var1) {
      this.variable_duration = var1;
      this.Celt_Encoder.SetExpertFrameDuration(var1);
   }

   public OpusMode getForceMode() {
      return this.user_forced_mode;
   }

   public void setForceMode(OpusMode var1) {
      this.user_forced_mode = var1;
   }

   public boolean getIsLFE() {
      return this.lfe != 0;
   }

   public void setIsLFE(boolean var1) {
      this.lfe = var1 ? 1 : 0;
      this.Celt_Encoder.SetLFE(var1 ? 1 : 0);
   }

   public boolean getPredictionDisabled() {
      return this.silk_mode.reducedDependency != 0;
   }

   public void setPredictionDisabled(boolean var1) {
      this.silk_mode.reducedDependency = var1 ? 1 : 0;
   }

   public boolean getEnableAnalysis() {
      return this.analysis.enabled;
   }

   public void setEnableAnalysis(boolean var1) {
      this.analysis.enabled = var1;
   }

   void SetEnergyMask(int[] var1) {
      this.energy_masking = var1;
      this.Celt_Encoder.SetEnergyMask(var1);
   }

   CeltMode GetCeltMode() {
      return this.Celt_Encoder.GetMode();
   }
}
