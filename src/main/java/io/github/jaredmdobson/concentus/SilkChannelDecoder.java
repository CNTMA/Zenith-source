package io.github.jaredmdobson.concentus;

class SilkChannelDecoder {
   int prev_gain_Q16 = 0;
   final int[] exc_Q14 = new int[320];
   final int[] sLPC_Q14_buf = new int[16];
   final short[] outBuf = new short[480];
   int lagPrev = 0;
   byte LastGainIndex = 0;
   int fs_kHz = 0;
   int fs_API_hz = 0;
   int nb_subfr = 0;
   int frame_length = 0;
   int subfr_length = 0;
   int ltp_mem_length = 0;
   int LPC_order = 0;
   final short[] prevNLSF_Q15 = new short[16];
   int first_frame_after_reset = 0;
   short[] pitch_lag_low_bits_iCDF;
   short[] pitch_contour_iCDF;
   int nFramesDecoded = 0;
   int nFramesPerPacket = 0;
   int ec_prevSignalType = 0;
   short ec_prevLagIndex = 0;
   final int[] VAD_flags = new int[3];
   int LBRR_flag = 0;
   final int[] LBRR_flags = new int[3];
   final SilkResamplerState resampler_state = new SilkResamplerState();
   NLSFCodebook psNLSF_CB = null;
   final SideInfoIndices indices = new SideInfoIndices();
   final CNGState sCNG = new CNGState();
   int lossCnt = 0;
   int prevSignalType = 0;
   final PLCStruct sPLC = new PLCStruct();

   void Reset() {
      this.prev_gain_Q16 = 0;
      Arrays.MemSet(this.exc_Q14, 0, 320);
      Arrays.MemSet(this.sLPC_Q14_buf, 0, 16);
      Arrays.MemSet(this.outBuf, (short)0, 480);
      this.lagPrev = 0;
      this.LastGainIndex = 0;
      this.fs_kHz = 0;
      this.fs_API_hz = 0;
      this.nb_subfr = 0;
      this.frame_length = 0;
      this.subfr_length = 0;
      this.ltp_mem_length = 0;
      this.LPC_order = 0;
      Arrays.MemSet(this.prevNLSF_Q15, (short)0, 16);
      this.first_frame_after_reset = 0;
      this.pitch_lag_low_bits_iCDF = null;
      this.pitch_contour_iCDF = null;
      this.nFramesDecoded = 0;
      this.nFramesPerPacket = 0;
      this.ec_prevSignalType = 0;
      this.ec_prevLagIndex = 0;
      Arrays.MemSet(this.VAD_flags, 0, 3);
      this.LBRR_flag = 0;
      Arrays.MemSet(this.LBRR_flags, 0, 3);
      this.resampler_state.Reset();
      this.psNLSF_CB = null;
      this.indices.Reset();
      this.sCNG.Reset();
      this.lossCnt = 0;
      this.prevSignalType = 0;
      this.sPLC.Reset();
   }

   int silk_init_decoder() {
      this.Reset();
      this.first_frame_after_reset = 1;
      this.prev_gain_Q16 = 65536;
      this.silk_CNG_Reset();
      this.silk_PLC_Reset();
      return 0;
   }

   private void silk_CNG_Reset() {
      int var2 = Inlines.silk_DIV32_16(32767, this.LPC_order + 1);
      int var3 = 0;

      for (int var1 = 0; var1 < this.LPC_order; var1++) {
         var3 += var2;
         this.sCNG.CNG_smth_NLSF_Q15[var1] = (short)var3;
      }

      this.sCNG.CNG_smth_Gain_Q16 = 0;
      this.sCNG.rand_seed = 3176576;
   }

   private void silk_PLC_Reset() {
      this.sPLC.pitchL_Q8 = Inlines.silk_LSHIFT(this.frame_length, 7);
      this.sPLC.prevGain_Q16[0] = 65536;
      this.sPLC.prevGain_Q16[1] = 65536;
      this.sPLC.subfr_length = 20;
      this.sPLC.nb_subfr = 2;
   }

   int silk_decoder_set_fs(int var1, int var2) {
      int var4 = 0;
      Inlines.OpusAssert(var1 == 8 || var1 == 12 || var1 == 16);
      Inlines.OpusAssert(this.nb_subfr == 4 || this.nb_subfr == 2);
      this.subfr_length = Inlines.silk_SMULBB(5, var1);
      int var3 = Inlines.silk_SMULBB(this.nb_subfr, this.subfr_length);
      if (this.fs_kHz != var1 || this.fs_API_hz != var2) {
         var4 += Resampler.silk_resampler_init(this.resampler_state, Inlines.silk_SMULBB(var1, 1000), var2, 0);
         this.fs_API_hz = var2;
      }

      if (this.fs_kHz != var1 || var3 != this.frame_length) {
         if (var1 == 8) {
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

         if (this.fs_kHz != var1) {
            this.ltp_mem_length = Inlines.silk_SMULBB(20, var1);
            if (var1 != 8 && var1 != 12) {
               this.LPC_order = 16;
               this.psNLSF_CB = SilkTables.silk_NLSF_CB_WB;
            } else {
               this.LPC_order = 10;
               this.psNLSF_CB = SilkTables.silk_NLSF_CB_NB_MB;
            }

            if (var1 == 16) {
               this.pitch_lag_low_bits_iCDF = SilkTables.silk_uniform8_iCDF;
            } else if (var1 == 12) {
               this.pitch_lag_low_bits_iCDF = SilkTables.silk_uniform6_iCDF;
            } else if (var1 == 8) {
               this.pitch_lag_low_bits_iCDF = SilkTables.silk_uniform4_iCDF;
            } else {
               Inlines.OpusAssert(false);
            }

            this.first_frame_after_reset = 1;
            this.lagPrev = 100;
            this.LastGainIndex = 10;
            this.prevSignalType = 0;
            Arrays.MemSet(this.outBuf, (short)0, 480);
            Arrays.MemSet(this.sLPC_Q14_buf, 0, 16);
         }

         this.fs_kHz = var1;
         this.frame_length = var3;
      }

      Inlines.OpusAssert(this.frame_length > 0 && this.frame_length <= 320);
      return var4;
   }

   int silk_decode_frame(EntropyCoder var1, short[] var2, int var3, BoxedValueInt var4, int var5, int var6) {
      SilkDecoderControl var7 = new SilkDecoderControl();
      byte var10 = 0;
      int var8 = this.frame_length;
      var7.LTP_scale_Q14 = 0;
      Inlines.OpusAssert(var8 > 0 && var8 <= 320);
      if (var5 == 0 || var5 == 2 && this.LBRR_flags[this.nFramesDecoded] == 1) {
         short[] var11 = new short[var8 + 16 - 1 & -16];
         DecodeIndices.silk_decode_indices(this, var1, this.nFramesDecoded, var5, var6);
         DecodePulses.silk_decode_pulses(var1, var11, this.indices.signalType, this.indices.quantOffsetType, this.frame_length);
         DecodeParameters.silk_decode_parameters(this, var7, var6);
         DecodeCore.silk_decode_core(this, var7, var2, var3, var11);
         PLC.silk_PLC(this, var7, var2, var3, 0);
         this.lossCnt = 0;
         this.prevSignalType = this.indices.signalType;
         Inlines.OpusAssert(this.prevSignalType >= 0 && this.prevSignalType <= 2);
         this.first_frame_after_reset = 0;
      } else {
         PLC.silk_PLC(this, var7, var2, var3, 1);
      }

      Inlines.OpusAssert(this.ltp_mem_length >= this.frame_length);
      int var9 = this.ltp_mem_length - this.frame_length;
      Arrays.MemMove(this.outBuf, this.frame_length, 0, var9);
      System.arraycopy(var2, var3, this.outBuf, var9, this.frame_length);
      CNG.silk_CNG(this, var7, var2, var3, var8);
      PLC.silk_PLC_glue_frames(this, var2, var3, var8);
      this.lagPrev = var7.pitchL[this.nb_subfr - 1];
      var4.Val = var8;
      return var10;
   }
}
