package io.github.jaredmdobson.concentus;

class RegularizeCorrelations {
   static void silk_regularize_correlations(int[] var0, int var1, int[] var2, int var3, int var4, int var5) {
      for (int var6 = 0; var6 < var5; var6++) {
         Inlines.MatrixSet(var0, var1, var6, var6, var5, Inlines.silk_ADD32(Inlines.MatrixGet(var0, var1, var6, var6, var5), var4));
      }

      var2[var3] += var4;
   }
}
