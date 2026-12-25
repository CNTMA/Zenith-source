package io.github.jaredmdobson.concentus;

class K2A {
   static void silk_k2a(int[] var0, short[] var1, int var2) {
      int[] var5 = new int[16];

      for (int var3 = 0; var3 < var2; var3++) {
         for (int var4 = 0; var4 < var3; var4++) {
            var5[var4] = var0[var4];
         }

         for (int var6 = 0; var6 < var3; var6++) {
            var0[var6] = Inlines.silk_SMLAWB(var0[var6], Inlines.silk_LSHIFT(var5[var3 - var6 - 1], 1), var1[var3]);
         }

         var0[var3] = 0 - Inlines.silk_LSHIFT(var1[var3], 9);
      }
   }

   static void silk_k2a_Q16(int[] var0, int[] var1, int var2) {
      int[] var5 = new int[16];

      for (int var3 = 0; var3 < var2; var3++) {
         for (int var4 = 0; var4 < var3; var4++) {
            var5[var4] = var0[var4];
         }

         for (int var6 = 0; var6 < var3; var6++) {
            var0[var6] = Inlines.silk_SMLAWW(var0[var6], var5[var3 - var6 - 1], var1[var3]);
         }

         var0[var3] = 0 - Inlines.silk_LSHIFT(var1[var3], 8);
      }
   }
}
