package io.github.jaredmdobson.concentus;

class SilkChannelEncoder {
   final int[] In_HP_State = new int[2];
   int variable_HP_smth1_Q15 = 0;
   int variable_HP_smth2_Q15 = 0;
   final SilkLPState sLP = new SilkLPState();
   final SilkVADState sVAD = new SilkVADState();
   final SilkNSQState sNSQ = new SilkNSQState();
   final short[] prev_NLSFq_Q15 = new short[16];
   int speech_activity_Q8 = 0;
   int allow_bandwidth_switch = 0;
   byte LBRRprevLastGainIndex = 0;
   byte prevSignalType = 0;
   int prevLag = 0;
   int pitch_LPC_win_length = 0;
   int max_pitch_lag = 0;
   int API_fs_Hz = 0;
   int prev_API_fs_Hz = 0;
   int maxInternal_fs_Hz = 0;
   int minInternal_fs_Hz = 0;
   int desiredInternal_fs_Hz = 0;
   int fs_kHz = 0;
   int nb_subfr = 0;
   int frame_length = 0;
   int subfr_length = 0;
   int ltp_mem_length = 0;
   int la_pitch = 0;
   int la_shape = 0;
   int shapeWinLength = 0;
   int TargetRate_bps = 0;
   int PacketSize_ms = 0;
   int PacketLoss_perc = 0;
   int frameCounter = 0;
   int Complexity = 0;
   int nStatesDelayedDecision = 0;
   int useInterpolatedNLSFs = 0;
   int shapingLPCOrder = 0;
   int predictLPCOrder = 0;
   int pitchEstimationComplexity = 0;
   int pitchEstimationLPCOrder = 0;
   int pitchEstimationThreshold_Q16 = 0;
   int LTPQuantLowComplexity = 0;
   int mu_LTP_Q9 = 0;
   int sum_log_gain_Q7 = 0;
   int NLSF_MSVQ_Survivors = 0;
   int first_frame_after_reset = 0;
   int controlled_since_last_payload = 0;
   int warping_Q16 = 0;
   int useCBR = 0;
   int prefillFlag = 0;
   short[] pitch_lag_low_bits_iCDF = null;
   short[] pitch_contour_iCDF = null;
   NLSFCodebook psNLSF_CB = null;
   final int[] input_quality_bands_Q15 = new int[4];
   int input_tilt_Q15 = 0;
   int SNR_dB_Q7 = 0;
   final byte[] VAD_flags = new byte[3];
   byte LBRR_flag = 0;
   final int[] LBRR_flags = new int[3];
   final SideInfoIndices indices = new SideInfoIndices();
   final byte[] pulses = new byte[320];
   final short[] inputBuf = new short[322];
   int inputBufIx = 0;
   int nFramesPerPacket = 0;
   int nFramesEncoded = 0;
   int nChannelsAPI = 0;
   int nChannelsInternal = 0;
   int channelNb = 0;
   int frames_since_onset = 0;
   int ec_prevSignalType = 0;
   short ec_prevLagIndex = 0;
   final SilkResamplerState resampler_state = new SilkResamplerState();
   int useDTX = 0;
   int inDTX = 0;
   int noSpeechCounter = 0;
   int useInBandFEC = 0;
   int LBRR_enabled = 0;
   int LBRR_GainIncreases = 0;
   final SideInfoIndices[] indices_LBRR = new SideInfoIndices[3];
   final byte[][] pulses_LBRR = Arrays.InitTwoDimensionalArrayByte(3, 320);
   final SilkShapeState sShape = new SilkShapeState();
   final SilkPrefilterState sPrefilt = new SilkPrefilterState();
   final short[] x_buf = new short[720];
   int LTPCorr_Q15 = 0;

   SilkChannelEncoder() {
      for (int var1 = 0; var1 < 3; var1++) {
         this.indices_LBRR[var1] = new SideInfoIndices();
      }
   }

   void Reset() {
      Arrays.MemSet(this.In_HP_State, 0, 2);
      this.variable_HP_smth1_Q15 = 0;
      this.variable_HP_smth2_Q15 = 0;
      this.sLP.Reset();
      this.sVAD.Reset();
      this.sNSQ.Reset();
      Arrays.MemSet(this.prev_NLSFq_Q15, (short)0, 16);
      this.speech_activity_Q8 = 0;
      this.allow_bandwidth_switch = 0;
      this.LBRRprevLastGainIndex = 0;
      this.prevSignalType = 0;
      this.prevLag = 0;
      this.pitch_LPC_win_length = 0;
      this.max_pitch_lag = 0;
      this.API_fs_Hz = 0;
      this.prev_API_fs_Hz = 0;
      this.maxInternal_fs_Hz = 0;
      this.minInternal_fs_Hz = 0;
      this.desiredInternal_fs_Hz = 0;
      this.fs_kHz = 0;
      this.nb_subfr = 0;
      this.frame_length = 0;
      this.subfr_length = 0;
      this.ltp_mem_length = 0;
      this.la_pitch = 0;
      this.la_shape = 0;
      this.shapeWinLength = 0;
      this.TargetRate_bps = 0;
      this.PacketSize_ms = 0;
      this.PacketLoss_perc = 0;
      this.frameCounter = 0;
      this.Complexity = 0;
      this.nStatesDelayedDecision = 0;
      this.useInterpolatedNLSFs = 0;
      this.shapingLPCOrder = 0;
      this.predictLPCOrder = 0;
      this.pitchEstimationComplexity = 0;
      this.pitchEstimationLPCOrder = 0;
      this.pitchEstimationThreshold_Q16 = 0;
      this.LTPQuantLowComplexity = 0;
      this.mu_LTP_Q9 = 0;
      this.sum_log_gain_Q7 = 0;
      this.NLSF_MSVQ_Survivors = 0;
      this.first_frame_after_reset = 0;
      this.controlled_since_last_payload = 0;
      this.warping_Q16 = 0;
      this.useCBR = 0;
      this.prefillFlag = 0;
      this.pitch_lag_low_bits_iCDF = null;
      this.pitch_contour_iCDF = null;
      this.psNLSF_CB = null;
      Arrays.MemSet(this.input_quality_bands_Q15, 0, 4);
      this.input_tilt_Q15 = 0;
      this.SNR_dB_Q7 = 0;
      Arrays.MemSet(this.VAD_flags, (byte)0, 3);
      this.LBRR_flag = 0;
      Arrays.MemSet(this.LBRR_flags, 0, 3);
      this.indices.Reset();
      Arrays.MemSet(this.pulses, (byte)0, 320);
      Arrays.MemSet(this.inputBuf, (short)0, 322);
      this.inputBufIx = 0;
      this.nFramesPerPacket = 0;
      this.nFramesEncoded = 0;
      this.nChannelsAPI = 0;
      this.nChannelsInternal = 0;
      this.channelNb = 0;
      this.frames_since_onset = 0;
      this.ec_prevSignalType = 0;
      this.ec_prevLagIndex = 0;
      this.resampler_state.Reset();
      this.useDTX = 0;
      this.inDTX = 0;
      this.noSpeechCounter = 0;
      this.useInBandFEC = 0;
      this.LBRR_enabled = 0;
      this.LBRR_GainIncreases = 0;

      for (int var1 = 0; var1 < 3; var1++) {
         this.indices_LBRR[var1].Reset();
         Arrays.MemSet(this.pulses_LBRR[var1], (byte)0, 320);
      }

      this.sShape.Reset();
      this.sPrefilt.Reset();
      Arrays.MemSet(this.x_buf, (short)0, 720);
      this.LTPCorr_Q15 = 0;
   }

   int silk_control_encoder(EncControlState var1, int var2, int var3, int var4, int var5) {
      int var7 = SilkError.SILK_NO_ERROR;
      this.useDTX = var1.useDTX;
      this.useCBR = var1.useCBR;
      this.API_fs_Hz = var1.API_sampleRate;
      this.maxInternal_fs_Hz = var1.maxInternalSampleRate;
      this.minInternal_fs_Hz = var1.minInternalSampleRate;
      this.desiredInternal_fs_Hz = var1.desiredInternalSampleRate;
      this.useInBandFEC = var1.useInBandFEC;
      this.nChannelsAPI = var1.nChannelsAPI;
      this.nChannelsInternal = var1.nChannelsInternal;
      this.allow_bandwidth_switch = var3;
      this.channelNb = var4;
      if (this.controlled_since_last_payload != 0 && this.prefillFlag == 0) {
         if (this.API_fs_Hz != this.prev_API_fs_Hz && this.fs_kHz > 0) {
            var7 = this.silk_setup_resamplers(this.fs_kHz);
         }

         return var7;
      } else {
         int var6 = this.silk_control_audio_bandwidth(var1);
         if (var5 != 0) {
            var6 = var5;
         }

         var7 = this.silk_setup_resamplers(var6);
         var7 = this.silk_setup_fs(var6, var1.payloadSize_ms);
         var7 = this.silk_setup_complexity(var1.complexity);
         this.PacketLoss_perc = var1.packetLossPercentage;
         var7 = this.silk_setup_LBRR(var2);
         this.controlled_since_last_payload = 1;
         return var7;
      }
   }

   private int silk_setup_resamplers(int var1) {
      int var2 = 0;
      if (this.fs_kHz != var1 || this.prev_API_fs_Hz != this.API_fs_Hz) {
         if (this.fs_kHz == 0) {
            var2 += Resampler.silk_resampler_init(this.resampler_state, this.API_fs_Hz, var1 * 1000, 1);
         } else {
            SilkResamplerState var4 = null;
            int var7 = Inlines.silk_LSHIFT(this.nb_subfr * 5, 1) + 5;
            int var6 = var7 * this.fs_kHz;
            var4 = new SilkResamplerState();
            var2 += Resampler.silk_resampler_init(var4, Inlines.silk_SMULBB(this.fs_kHz, 1000), this.API_fs_Hz, 0);
            int var5 = var7 * Inlines.silk_DIV32_16(this.API_fs_Hz, 1000);
            short[] var3 = new short[var5];
            var2 += Resampler.silk_resampler(var4, var3, 0, this.x_buf, 0, var6);
            var2 += Resampler.silk_resampler_init(this.resampler_state, this.API_fs_Hz, Inlines.silk_SMULBB(var1, 1000), 1);
            var2 += Resampler.silk_resampler(this.resampler_state, this.x_buf, 0, var3, 0, var5);
         }
      }

      this.prev_API_fs_Hz = this.API_fs_Hz;
      return var2;
   }

   private int silk_setup_fs(int var1, int var2) {
      int var3 = SilkError.SILK_NO_ERROR;
      if (var2 != this.PacketSize_ms) {
         if (var2 != 10 && var2 != 20 && var2 != 40 && var2 != 60) {
            var3 = SilkError.SILK_ENC_PACKET_SIZE_NOT_SUPPORTED;
         }

         if (var2 <= 10) {
            this.nFramesPerPacket = 1;
            this.nb_subfr = var2 == 10 ? 2 : 1;
            this.frame_length = Inlines.silk_SMULBB(var2, var1);
            this.pitch_LPC_win_length = Inlines.silk_SMULBB(14, var1);
            if (this.fs_kHz == 8) {
               this.pitch_contour_iCDF = SilkTables.silk_pitch_contour_10_ms_NB_iCDF;
            } else {
               this.pitch_contour_iCDF = SilkTables.silk_pitch_contour_10_ms_iCDF;
            }
         } else {
            this.nFramesPerPacket = Inlines.silk_DIV32_16(var2, 20);
            this.nb_subfr = 4;
            this.frame_length = Inlines.silk_SMULBB(20, var1);
            this.pitch_LPC_win_length = Inlines.silk_SMULBB(24, var1);
            if (this.fs_kHz == 8) {
               this.pitch_contour_iCDF = SilkTables.silk_pitch_contour_NB_iCDF;
            } else {
               this.pitch_contour_iCDF = SilkTables.silk_pitch_contour_iCDF;
            }
         }

         this.PacketSize_ms = var2;
         this.TargetRate_bps = 0;
      }

      Inlines.OpusAssert(var1 == 8 || var1 == 12 || var1 == 16);
      Inlines.OpusAssert(this.nb_subfr == 2 || this.nb_subfr == 4);
      if (this.fs_kHz != var1) {
         this.sShape.Reset();
         this.sPrefilt.Reset();
         this.sNSQ.Reset();
         Arrays.MemSet(this.prev_NLSFq_Q15, (short)0, 16);
         Arrays.MemSet(this.sLP.In_LP_State, 0, 2);
         this.inputBufIx = 0;
         this.nFramesEncoded = 0;
         this.TargetRate_bps = 0;
         this.prevLag = 100;
         this.first_frame_after_reset = 1;
         this.sPrefilt.lagPrev = 100;
         this.sShape.LastGainIndex = 10;
         this.sNSQ.lagPrev = 100;
         this.sNSQ.prev_gain_Q16 = 65536;
         this.prevSignalType = 0;
         this.fs_kHz = var1;
         if (this.fs_kHz == 8) {
            if (this.nb_subfr == 4) {
               this.pitch_contour_iCDF = SilkTables.silk_pitch_contour_NB_iCDF;
            } else {
               this.pitch_contour_iCDF = SilkTables.silk_pitch_contour_10_ms_NB_iCDF;
            }
         } else if (this.nb_subfr == 4) {
            this.pitch_contour_iCDF = SilkTables.silk_pitch_contour_iCDF;
         } else {
            this.pitch_contour_iCDF = SilkTables.silk_pitch_contour_10_ms_iCDF;
         }

         if (this.fs_kHz != 8 && this.fs_kHz != 12) {
            this.predictLPCOrder = 16;
            this.psNLSF_CB = SilkTables.silk_NLSF_CB_WB;
         } else {
            this.predictLPCOrder = 10;
            this.psNLSF_CB = SilkTables.silk_NLSF_CB_NB_MB;
         }

         this.subfr_length = 5 * var1;
         this.frame_length = Inlines.silk_SMULBB(this.subfr_length, this.nb_subfr);
         this.ltp_mem_length = Inlines.silk_SMULBB(20, var1);
         this.la_pitch = Inlines.silk_SMULBB(2, var1);
         this.max_pitch_lag = Inlines.silk_SMULBB(18, var1);
         if (this.nb_subfr == 4) {
            this.pitch_LPC_win_length = Inlines.silk_SMULBB(24, var1);
         } else {
            this.pitch_LPC_win_length = Inlines.silk_SMULBB(14, var1);
         }

         if (this.fs_kHz == 16) {
            this.mu_LTP_Q9 = 10;
            this.pitch_lag_low_bits_iCDF = SilkTables.silk_uniform8_iCDF;
         } else if (this.fs_kHz == 12) {
            this.mu_LTP_Q9 = 13;
            this.pitch_lag_low_bits_iCDF = SilkTables.silk_uniform6_iCDF;
         } else {
            this.mu_LTP_Q9 = 15;
            this.pitch_lag_low_bits_iCDF = SilkTables.silk_uniform4_iCDF;
         }
      }

      Inlines.OpusAssert(this.subfr_length * this.nb_subfr == this.frame_length);
      return var3;
   }

   private int silk_setup_complexity(int var1) {
      byte var2 = 0;
      Inlines.OpusAssert(var1 >= 0 && var1 <= 10);
      if (var1 < 2) {
         this.pitchEstimationComplexity = 0;
         this.pitchEstimationThreshold_Q16 = 52429;
         this.pitchEstimationLPCOrder = 6;
         this.shapingLPCOrder = 8;
         this.la_shape = 3 * this.fs_kHz;
         this.nStatesDelayedDecision = 1;
         this.useInterpolatedNLSFs = 0;
         this.LTPQuantLowComplexity = 1;
         this.NLSF_MSVQ_Survivors = 2;
         this.warping_Q16 = 0;
      } else if (var1 < 4) {
         this.pitchEstimationComplexity = 1;
         this.pitchEstimationThreshold_Q16 = 49807;
         this.pitchEstimationLPCOrder = 8;
         this.shapingLPCOrder = 10;
         this.la_shape = 5 * this.fs_kHz;
         this.nStatesDelayedDecision = 1;
         this.useInterpolatedNLSFs = 0;
         this.LTPQuantLowComplexity = 0;
         this.NLSF_MSVQ_Survivors = 4;
         this.warping_Q16 = 0;
      } else if (var1 < 6) {
         this.pitchEstimationComplexity = 1;
         this.pitchEstimationThreshold_Q16 = 48497;
         this.pitchEstimationLPCOrder = 10;
         this.shapingLPCOrder = 12;
         this.la_shape = 5 * this.fs_kHz;
         this.nStatesDelayedDecision = 2;
         this.useInterpolatedNLSFs = 1;
         this.LTPQuantLowComplexity = 0;
         this.NLSF_MSVQ_Survivors = 8;
         this.warping_Q16 = this.fs_kHz * 983;
      } else if (var1 < 8) {
         this.pitchEstimationComplexity = 1;
         this.pitchEstimationThreshold_Q16 = 47186;
         this.pitchEstimationLPCOrder = 12;
         this.shapingLPCOrder = 14;
         this.la_shape = 5 * this.fs_kHz;
         this.nStatesDelayedDecision = 3;
         this.useInterpolatedNLSFs = 1;
         this.LTPQuantLowComplexity = 0;
         this.NLSF_MSVQ_Survivors = 16;
         this.warping_Q16 = this.fs_kHz * 983;
      } else {
         this.pitchEstimationComplexity = 2;
         this.pitchEstimationThreshold_Q16 = 45875;
         this.pitchEstimationLPCOrder = 16;
         this.shapingLPCOrder = 16;
         this.la_shape = 5 * this.fs_kHz;
         this.nStatesDelayedDecision = 4;
         this.useInterpolatedNLSFs = 1;
         this.LTPQuantLowComplexity = 0;
         this.NLSF_MSVQ_Survivors = 32;
         this.warping_Q16 = this.fs_kHz * 983;
      }

      this.pitchEstimationLPCOrder = Inlines.silk_min_int(this.pitchEstimationLPCOrder, this.predictLPCOrder);
      this.shapeWinLength = 5 * this.fs_kHz + 2 * this.la_shape;
      this.Complexity = var1;
      Inlines.OpusAssert(this.pitchEstimationLPCOrder <= 16);
      Inlines.OpusAssert(this.shapingLPCOrder <= 16);
      Inlines.OpusAssert(this.nStatesDelayedDecision <= 4);
      Inlines.OpusAssert(this.warping_Q16 <= 32767);
      Inlines.OpusAssert(this.la_shape <= 80);
      Inlines.OpusAssert(this.shapeWinLength <= 240);
      Inlines.OpusAssert(this.NLSF_MSVQ_Survivors <= 32);
      return var2;
   }

   private int silk_setup_LBRR(int var1) {
      int var3 = SilkError.SILK_NO_ERROR;
      int var2 = this.LBRR_enabled;
      this.LBRR_enabled = 0;
      if (this.useInBandFEC != 0 && this.PacketLoss_perc > 0) {
         short var4;
         if (this.fs_kHz == 8) {
            var4 = 12000;
         } else if (this.fs_kHz == 12) {
            var4 = 14000;
         } else {
            var4 = 16000;
         }

         var4 = Inlines.silk_SMULWB(Inlines.silk_MUL(var4, 125 - Inlines.silk_min(this.PacketLoss_perc, 25)), 655);
         if (var1 > var4) {
            if (var2 == 0) {
               this.LBRR_GainIncreases = 7;
            } else {
               this.LBRR_GainIncreases = Inlines.silk_max_int(7 - Inlines.silk_SMULWB(this.PacketLoss_perc, 26214), 2);
            }

            this.LBRR_enabled = 1;
         }
      }

      return var3;
   }

   int silk_control_audio_bandwidth(EncControlState var1) {
      int var2 = this.fs_kHz;
      int var3 = Inlines.silk_SMULBB(var2, 1000);
      if (var3 == 0) {
         var3 = Inlines.silk_min(this.desiredInternal_fs_Hz, this.API_fs_Hz);
         var2 = Inlines.silk_DIV32_16(var3, 1000);
      } else if (var3 <= this.API_fs_Hz && var3 <= this.maxInternal_fs_Hz && var3 >= this.minInternal_fs_Hz) {
         if (this.sLP.transition_frame_no >= 256) {
            this.sLP.mode = 0;
         }

         if (this.allow_bandwidth_switch != 0 || var1.opusCanSwitch != 0) {
            if (Inlines.silk_SMULBB(this.fs_kHz, 1000) > this.desiredInternal_fs_Hz) {
               if (this.sLP.mode == 0) {
                  this.sLP.transition_frame_no = 256;
                  Arrays.MemSet(this.sLP.In_LP_State, 0, 2);
               }

               if (var1.opusCanSwitch != 0) {
                  this.sLP.mode = 0;
                  var2 = this.fs_kHz == 16 ? 12 : 8;
               } else if (this.sLP.transition_frame_no <= 0) {
                  var1.switchReady = 1;
                  var1.maxBits = var1.maxBits - var1.maxBits * 5 / (var1.payloadSize_ms + 5);
               } else {
                  this.sLP.mode = -2;
               }
            } else if (Inlines.silk_SMULBB(this.fs_kHz, 1000) < this.desiredInternal_fs_Hz) {
               if (var1.opusCanSwitch != 0) {
                  var2 = this.fs_kHz == 8 ? 12 : 16;
                  this.sLP.transition_frame_no = 0;
                  Arrays.MemSet(this.sLP.In_LP_State, 0, 2);
                  this.sLP.mode = 1;
               } else if (this.sLP.mode == 0) {
                  var1.switchReady = 1;
                  var1.maxBits = var1.maxBits - var1.maxBits * 5 / (var1.payloadSize_ms + 5);
               } else {
                  this.sLP.mode = 1;
               }
            } else if (this.sLP.mode < 0) {
               this.sLP.mode = 1;
            }
         }
      } else {
         var3 = this.API_fs_Hz;
         var3 = Inlines.silk_min(var3, this.maxInternal_fs_Hz);
         var3 = Inlines.silk_max(var3, this.minInternal_fs_Hz);
         var2 = Inlines.silk_DIV32_16(var3, 1000);
      }

      return var2;
   }

   int silk_control_SNR(int var1) {
      int var3 = SilkError.SILK_NO_ERROR;
      var1 = Inlines.silk_LIMIT(var1, 5000, 80000);
      if (var1 != this.TargetRate_bps) {
         this.TargetRate_bps = var1;
         int[] var5;
         if (this.fs_kHz == 8) {
            var5 = SilkTables.silk_TargetRate_table_NB;
         } else if (this.fs_kHz == 12) {
            var5 = SilkTables.silk_TargetRate_table_MB;
         } else {
            var5 = SilkTables.silk_TargetRate_table_WB;
         }

         if (this.nb_subfr == 2) {
            var1 -= 2200;
         }

         for (int var2 = 1; var2 < 8; var2++) {
            if (var1 <= var5[var2]) {
               int var4 = Inlines.silk_DIV32(Inlines.silk_LSHIFT(var1 - var5[var2 - 1], 6), var5[var2] - var5[var2 - 1]);
               this.SNR_dB_Q7 = Inlines.silk_LSHIFT(SilkTables.silk_SNR_table_Q1[var2 - 1], 6)
                  + Inlines.silk_MUL(var4, SilkTables.silk_SNR_table_Q1[var2] - SilkTables.silk_SNR_table_Q1[var2 - 1]);
               break;
            }
         }
      }

      return var3;
   }

   void silk_encode_do_VAD() {
      VoiceActivityDetection.silk_VAD_GetSA_Q8(this, this.inputBuf, 1);
      if (this.speech_activity_Q8 < 13) {
         this.indices.signalType = 0;
         this.noSpeechCounter++;
         if (this.noSpeechCounter < 10) {
            this.inDTX = 0;
         } else if (this.noSpeechCounter > 30) {
            this.noSpeechCounter = 10;
            this.inDTX = 0;
         }

         this.VAD_flags[this.nFramesEncoded] = 0;
      } else {
         this.noSpeechCounter = 0;
         this.inDTX = 0;
         this.indices.signalType = 1;
         this.VAD_flags[this.nFramesEncoded] = 1;
      }
   }

   int silk_encode_frame(BoxedValueInt var1, EntropyCoder var2, int var3, int var4, int var5) {
      SilkEncoderControl var6 = new SilkEncoderControl();
      byte var12 = 0;
      EntropyCoder var14 = new EntropyCoder();
      EntropyCoder var15 = new EntropyCoder();
      SilkNSQState var16 = new SilkNSQState();
      SilkNSQState var17 = new SilkNSQState();
      byte var29 = 0;
      short var22 = 0;
      short var21 = 0;
      int var20 = 0;
      int var19 = 0;
      this.indices.Seed = (byte)(this.frameCounter++ & 3);
      int var13 = this.ltp_mem_length;
      this.sLP.silk_LP_variable_cutoff(this.inputBuf, 1, this.frame_length);
      System.arraycopy(this.inputBuf, 1, this.x_buf, var13 + 5 * this.fs_kHz, this.frame_length);
      if (this.prefillFlag == 0) {
         short[] var32 = new short[this.la_pitch + this.frame_length + this.ltp_mem_length];
         int var34 = this.ltp_mem_length;
         FindPitchLags.silk_find_pitch_lags(this, var6, var32, this.x_buf, var13);
         NoiseShapeAnalysis.silk_noise_shape_analysis(this, var6, var32, var34, this.x_buf, var13);
         FindPredCoefs.silk_find_pred_coefs(this, var6, var32, this.x_buf, var13, var3);
         ProcessGains.silk_process_gains(this, var6, var3);
         int[] var31 = new int[this.frame_length];
         Filters.silk_prefilter(this, var6, var31, this.x_buf, var13);
         this.silk_LBRR_encode(var6, var31, var3);
         byte var9 = 6;
         short var26 = 256;
         boolean var11 = false;
         boolean var10 = false;
         int var23 = GainQuantization.silk_gains_ID(this.indices.GainsIndices, this.nb_subfr);
         int var24 = -1;
         int var25 = -1;
         var14.Assign(var2);
         var16.Assign(this.sNSQ);
         byte var30 = this.indices.Seed;
         short var27 = this.ec_prevLagIndex;
         int var28 = this.ec_prevSignalType;
         byte[] var33 = new byte[1275];
         int var8 = 0;

         while (true) {
            int var18;
            if (var23 == var24) {
               var18 = var19;
            } else if (var23 == var25) {
               var18 = var20;
            } else {
               if (var8 > 0) {
                  var2.Assign(var14);
                  this.sNSQ.Assign(var16);
                  this.indices.Seed = var30;
                  this.ec_prevLagIndex = var27;
                  this.ec_prevSignalType = var28;
               }

               if (this.nStatesDelayedDecision <= 1 && this.warping_Q16 <= 0) {
                  this.sNSQ
                     .silk_NSQ(
                        this,
                        this.indices,
                        var31,
                        this.pulses,
                        var6.PredCoef_Q12,
                        var6.LTPCoef_Q14,
                        var6.AR2_Q13,
                        var6.HarmShapeGain_Q14,
                        var6.Tilt_Q14,
                        var6.LF_shp_Q14,
                        var6.Gains_Q16,
                        var6.pitchL,
                        var6.Lambda_Q10,
                        var6.LTP_scale_Q14
                     );
               } else {
                  this.sNSQ
                     .silk_NSQ_del_dec(
                        this,
                        this.indices,
                        var31,
                        this.pulses,
                        var6.PredCoef_Q12,
                        var6.LTPCoef_Q14,
                        var6.AR2_Q13,
                        var6.HarmShapeGain_Q14,
                        var6.Tilt_Q14,
                        var6.LF_shp_Q14,
                        var6.Gains_Q16,
                        var6.pitchL,
                        var6.Lambda_Q10,
                        var6.LTP_scale_Q14
                     );
               }

               EncodeIndices.silk_encode_indices(this, var2, this.nFramesEncoded, 0, var3);
               EncodePulses.silk_encode_pulses(var2, this.indices.signalType, this.indices.quantOffsetType, this.pulses, this.frame_length);
               var18 = var2.tell();
               if (var5 == 0 && var8 == 0 && var18 <= var4) {
                  break;
               }
            }

            if (var8 == var9) {
               if (var11 && (var23 == var24 || var18 > var4)) {
                  var2.Assign(var15);
                  Inlines.OpusAssert(var15.offs <= 1275);
                  var2.write_buffer(var33, 0, 0, var15.offs);
                  this.sNSQ.Assign(var17);
                  this.sShape.LastGainIndex = var29;
               }
               break;
            }

            if (var18 > var4) {
               if (!var11 && var8 >= 2) {
                  var6.Lambda_Q10 = Inlines.silk_ADD_RSHIFT32(var6.Lambda_Q10, var6.Lambda_Q10, 1);
                  var10 = false;
                  var25 = -1;
               } else {
                  var10 = true;
                  var20 = var18;
                  var22 = var26;
                  var25 = var23;
               }
            } else {
               if (var18 >= var4 - 5) {
                  break;
               }

               var11 = true;
               var19 = var18;
               var21 = var26;
               if (var23 != var24) {
                  var24 = var23;
                  var15.Assign(var2);
                  Inlines.OpusAssert(var2.offs <= 1275);
                  System.arraycopy(var2.get_buffer(), 0, var33, 0, var2.offs);
                  var17.Assign(this.sNSQ);
                  var29 = this.sShape.LastGainIndex;
               }
            }

            if (!(var11 & var10)) {
               int var35 = Inlines.silk_log2lin(Inlines.silk_LSHIFT(var18 - var4, 7) / this.frame_length + 2048);
               var35 = Inlines.silk_min_32(var35, 131072);
               if (var18 > var4) {
                  var35 = Inlines.silk_max_32(var35, 85197);
               }

               var26 = (short)Inlines.silk_SMULWB(var35, var26);
            } else {
               var26 = (short)(var21 + Inlines.silk_DIV32_16(Inlines.silk_MUL(var22 - var21, var4 - var19), var20 - var19));
               if (var26 > Inlines.silk_ADD_RSHIFT32(var21, var22 - var21, 2)) {
                  var26 = (short)Inlines.silk_ADD_RSHIFT32(var21, var22 - var21, 2);
               } else if (var26 < Inlines.silk_SUB_RSHIFT32(var22, var22 - var21, 2)) {
                  var26 = (short)Inlines.silk_SUB_RSHIFT32(var22, var22 - var21, 2);
               }
            }

            for (int var7 = 0; var7 < this.nb_subfr; var7++) {
               var6.Gains_Q16[var7] = Inlines.silk_LSHIFT_SAT32(Inlines.silk_SMULWB(var6.GainsUnq_Q16[var7], var26), 8);
            }

            this.sShape.LastGainIndex = var6.lastGainIndexPrev;
            BoxedValueByte var37 = new BoxedValueByte(this.sShape.LastGainIndex);
            GainQuantization.silk_gains_quant(this.indices.GainsIndices, var6.Gains_Q16, var37, var3 == 2 ? 1 : 0, this.nb_subfr);
            this.sShape.LastGainIndex = var37.Val;
            var23 = GainQuantization.silk_gains_ID(this.indices.GainsIndices, this.nb_subfr);
            var8++;
         }
      }

      Arrays.MemMove(this.x_buf, this.frame_length, 0, this.ltp_mem_length + 5 * this.fs_kHz);
      if (this.prefillFlag != 0) {
         var1.Val = 0;
         return var12;
      } else {
         this.prevLag = var6.pitchL[this.nb_subfr - 1];
         this.prevSignalType = this.indices.signalType;
         this.first_frame_after_reset = 0;
         var1.Val = Inlines.silk_RSHIFT(var2.tell() + 7, 3);
         return var12;
      }
   }

   void silk_LBRR_encode(SilkEncoderControl var1, int[] var2, int var3) {
      int[] var4 = new int[this.nb_subfr];
      SideInfoIndices var5 = this.indices_LBRR[this.nFramesEncoded];
      SilkNSQState var6 = new SilkNSQState();
      if (this.LBRR_enabled != 0 && this.speech_activity_Q8 > 77) {
         this.LBRR_flags[this.nFramesEncoded] = 1;
         var6.Assign(this.sNSQ);
         var5.Assign(this.indices);
         System.arraycopy(var1.Gains_Q16, 0, var4, 0, this.nb_subfr);
         if (this.nFramesEncoded == 0 || this.LBRR_flags[this.nFramesEncoded - 1] == 0) {
            this.LBRRprevLastGainIndex = this.sShape.LastGainIndex;
            var5.GainsIndices[0] = (byte)(var5.GainsIndices[0] + this.LBRR_GainIncreases);
            var5.GainsIndices[0] = (byte)Inlines.silk_min_int(var5.GainsIndices[0], 63);
         }

         BoxedValueByte var7 = new BoxedValueByte(this.LBRRprevLastGainIndex);
         GainQuantization.silk_gains_dequant(var1.Gains_Q16, var5.GainsIndices, var7, var3 == 2 ? 1 : 0, this.nb_subfr);
         this.LBRRprevLastGainIndex = var7.Val;
         if (this.nStatesDelayedDecision <= 1 && this.warping_Q16 <= 0) {
            var6.silk_NSQ(
               this,
               var5,
               var2,
               this.pulses_LBRR[this.nFramesEncoded],
               var1.PredCoef_Q12,
               var1.LTPCoef_Q14,
               var1.AR2_Q13,
               var1.HarmShapeGain_Q14,
               var1.Tilt_Q14,
               var1.LF_shp_Q14,
               var1.Gains_Q16,
               var1.pitchL,
               var1.Lambda_Q10,
               var1.LTP_scale_Q14
            );
         } else {
            var6.silk_NSQ_del_dec(
               this,
               var5,
               var2,
               this.pulses_LBRR[this.nFramesEncoded],
               var1.PredCoef_Q12,
               var1.LTPCoef_Q14,
               var1.AR2_Q13,
               var1.HarmShapeGain_Q14,
               var1.Tilt_Q14,
               var1.LF_shp_Q14,
               var1.Gains_Q16,
               var1.pitchL,
               var1.Lambda_Q10,
               var1.LTP_scale_Q14
            );
         }

         System.arraycopy(var4, 0, var1.Gains_Q16, 0, this.nb_subfr);
      }
   }
}
