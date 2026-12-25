package io.github.jaredmdobson.concentus;

class BWExpander {
   static void silk_bwexpander_32(int[] var0, int var1, int var2) {
      int var4 = var2 - 65536;

      for (int var3 = 0; var3 < var1 - 1; var3++) {
         var0[var3] = Inlines.silk_SMULWW(var2, var0[var3]);
         var2 += Inlines.silk_RSHIFT_ROUND(Inlines.silk_MUL(var2, var4), 16);
      }

      var0[var1 - 1] = Inlines.silk_SMULWW(var2, var0[var1 - 1]);
   }

   static void silk_bwexpander(short[] var0, int var1, int var2) {
      int var4 = var2 - 65536;

      for (int var3 = 0; var3 < var1 - 1; var3++) {
         var0[var3] = (short)Inlines.silk_RSHIFT_ROUND(Inlines.silk_MUL(var2, var0[var3]), 16);
         var2 += Inlines.silk_RSHIFT_ROUND(Inlines.silk_MUL(var2, var4), 16);
      }

      var0[var1 - 1] = (short)Inlines.silk_RSHIFT_ROUND(Inlines.silk_MUL(var2, var0[var1 - 1]), 16);
   }
}
