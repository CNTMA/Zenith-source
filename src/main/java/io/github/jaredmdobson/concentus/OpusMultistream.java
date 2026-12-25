package io.github.jaredmdobson.concentus;

class OpusMultistream {
   static int validate_layout(ChannelLayout var0) {
      int var2 = var0.nb_streams + var0.nb_coupled_streams;
      if (var2 > 255) {
         return 0;
      }

      for (int var1 = 0; var1 < var0.nb_channels; var1++) {
         if (var0.mapping[var1] >= var2 && var0.mapping[var1] != 255) {
            return 0;
         }
      }

      return 1;
   }

   static int get_left_channel(ChannelLayout var0, int var1, int var2) {
      for (int var3 = var2 < 0 ? 0 : var2 + 1; var3 < var0.nb_channels; var3++) {
         if (var0.mapping[var3] == var1 * 2) {
            return var3;
         }
      }

      return -1;
   }

   static int get_right_channel(ChannelLayout var0, int var1, int var2) {
      for (int var3 = var2 < 0 ? 0 : var2 + 1; var3 < var0.nb_channels; var3++) {
         if (var0.mapping[var3] == var1 * 2 + 1) {
            return var3;
         }
      }

      return -1;
   }

   static int get_mono_channel(ChannelLayout var0, int var1, int var2) {
      for (int var3 = var2 < 0 ? 0 : var2 + 1; var3 < var0.nb_channels; var3++) {
         if (var0.mapping[var3] == var1 + var0.nb_coupled_streams) {
            return var3;
         }
      }

      return -1;
   }
}
