package io.github.jaredmdobson.concentus;

class Downmix {
   static void downmix_int(short[] var0, int var1, int[] var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      for (int var10 = 0; var10 < var4; var10++) {
         var2[var10 + var3] = var0[(var10 + var5) * var8 + var6];
      }

      if (var7 > -1) {
         for (int var13 = 0; var13 < var4; var13++) {
            var2[var13 + var3] = var2[var13 + var3] + var0[(var13 + var5) * var8 + var7];
         }
      } else if (var7 == -2) {
         for (int var11 = 1; var11 < var8; var11++) {
            for (int var14 = 0; var14 < var4; var14++) {
               var2[var14 + var3] = var2[var14 + var3] + var0[(var14 + var5) * var8 + var11];
            }
         }
      }

      int var9 = 4096;
      if (var8 == -2) {
         var9 /= var8;
      } else {
         var9 /= 2;
      }

      for (int var15 = 0; var15 < var4; var15++) {
         var2[var15 + var3] = var2[var15 + var3] * var9;
      }
   }
}
