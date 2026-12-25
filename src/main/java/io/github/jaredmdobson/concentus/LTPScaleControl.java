package io.github.jaredmdobson.concentus;

class LTPScaleControl {
   static void silk_LTP_scale_ctrl(SilkChannelEncoder var0, SilkEncoderControl var1, int var2) {
      if (var2 == 0) {
         int var3 = var0.PacketLoss_perc + var0.nFramesPerPacket;
         var0.indices.LTP_scaleIndex = (byte)Inlines.silk_LIMIT(Inlines.silk_SMULWB(Inlines.silk_SMULBB(var3, var1.LTPredCodGain_Q7), 51), 0, 2);
      } else {
         var0.indices.LTP_scaleIndex = 0;
      }

      var1.LTP_scale_Q14 = SilkTables.silk_LTPScales_table_Q14[var0.indices.LTP_scaleIndex];
   }
}
