package io.github.jaredmdobson.concentus;

class OpusBandwidthHelpers {
   static int GetOrdinal(OpusBandwidth var0) {
      switch (var0) {
         case OPUS_BANDWIDTH_NARROWBAND:
            return 1;
         case OPUS_BANDWIDTH_MEDIUMBAND:
            return 2;
         case OPUS_BANDWIDTH_WIDEBAND:
            return 3;
         case OPUS_BANDWIDTH_SUPERWIDEBAND:
            return 4;
         case OPUS_BANDWIDTH_FULLBAND:
            return 5;
         default:
            return -1;
      }
   }

   static OpusBandwidth GetBandwidth(int var0) {
      switch (var0) {
         case 1:
            return OpusBandwidth.OPUS_BANDWIDTH_NARROWBAND;
         case 2:
            return OpusBandwidth.OPUS_BANDWIDTH_MEDIUMBAND;
         case 3:
            return OpusBandwidth.OPUS_BANDWIDTH_WIDEBAND;
         case 4:
            return OpusBandwidth.OPUS_BANDWIDTH_SUPERWIDEBAND;
         case 5:
            return OpusBandwidth.OPUS_BANDWIDTH_FULLBAND;
         default:
            return OpusBandwidth.OPUS_BANDWIDTH_AUTO;
      }
   }

   static OpusBandwidth MIN(OpusBandwidth var0, OpusBandwidth var1) {
      return GetOrdinal(var0) < GetOrdinal(var1) ? var0 : var1;
   }

   static OpusBandwidth MAX(OpusBandwidth var0, OpusBandwidth var1) {
      return GetOrdinal(var0) > GetOrdinal(var1) ? var0 : var1;
   }

   static OpusBandwidth SUBTRACT(OpusBandwidth var0, int var1) {
      return GetBandwidth(GetOrdinal(var0) - var1);
   }
}
