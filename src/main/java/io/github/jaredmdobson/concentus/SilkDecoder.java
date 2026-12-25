package io.github.jaredmdobson.concentus;

class SilkDecoder {
   final SilkChannelDecoder[] channel_state = new SilkChannelDecoder[2];
   final StereoDecodeState sStereo = new StereoDecodeState();
   int nChannelsAPI = 0;
   int nChannelsInternal = 0;
   int prev_decode_only_middle = 0;

   SilkDecoder() {
      for (int var1 = 0; var1 < 2; var1++) {
         this.channel_state[var1] = new SilkChannelDecoder();
      }
   }

   void Reset() {
      for (int var1 = 0; var1 < 2; var1++) {
         this.channel_state[var1].Reset();
      }

      this.sStereo.Reset();
      this.nChannelsAPI = 0;
      this.nChannelsInternal = 0;
      this.prev_decode_only_middle = 0;
   }
}
