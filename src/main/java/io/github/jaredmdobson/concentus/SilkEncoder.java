package io.github.jaredmdobson.concentus;

class SilkEncoder {
   final SilkChannelEncoder[] state_Fxx = new SilkChannelEncoder[2];
   final StereoEncodeState sStereo = new StereoEncodeState();
   int nBitsUsedLBRR = 0;
   int nBitsExceeded = 0;
   int nChannelsAPI = 0;
   int nChannelsInternal = 0;
   int nPrevChannelsInternal = 0;
   int timeSinceSwitchAllowed_ms = 0;
   int allowBandwidthSwitch = 0;
   int prev_decode_only_middle = 0;

   SilkEncoder() {
      for (int var1 = 0; var1 < 2; var1++) {
         this.state_Fxx[var1] = new SilkChannelEncoder();
      }
   }

   void Reset() {
      for (int var1 = 0; var1 < 2; var1++) {
         this.state_Fxx[var1].Reset();
      }

      this.sStereo.Reset();
      this.nBitsUsedLBRR = 0;
      this.nBitsExceeded = 0;
      this.nChannelsAPI = 0;
      this.nChannelsInternal = 0;
      this.nPrevChannelsInternal = 0;
      this.timeSinceSwitchAllowed_ms = 0;
      this.allowBandwidthSwitch = 0;
      this.prev_decode_only_middle = 0;
   }

   static int silk_init_encoder(SilkChannelEncoder var0) {
      byte var1 = 0;
      var0.Reset();
      var0.variable_HP_smth1_Q15 = Inlines.silk_LSHIFT(Inlines.silk_lin2log(3932160) - 2048, 8);
      var0.variable_HP_smth2_Q15 = var0.variable_HP_smth1_Q15;
      var0.first_frame_after_reset = 1;
      return var1 + VoiceActivityDetection.silk_VAD_Init(var0.sVAD);
   }
}
