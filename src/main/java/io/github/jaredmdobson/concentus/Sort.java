package io.github.jaredmdobson.concentus;

class Sort {
   static void silk_insertion_sort_increasing(int[] var0, int[] var1, int var2, int var3) {
      Inlines.OpusAssert(var3 > 0);
      Inlines.OpusAssert(var2 > 0);
      Inlines.OpusAssert(var2 >= var3);
      int var5 = 0;

      while (var5 < var3) {
         var1[var5] = var5++;
      }

      var5 = 1;

      while (var5 < var3) {
         int var4 = var0[var5];

         int var6;
         for (var6 = var5 - 1; var6 >= 0 && var4 < var0[var6]; var6--) {
            var0[var6 + 1] = var0[var6];
            var1[var6 + 1] = var1[var6];
         }

         var0[var6 + 1] = var4;
         var1[var6 + 1] = var5++;
      }

      for (int var9 = var3; var9 < var2; var9++) {
         int var7 = var0[var9];
         if (var7 < var0[var3 - 1]) {
            int var10;
            for (var10 = var3 - 2; var10 >= 0 && var7 < var0[var10]; var10--) {
               var0[var10 + 1] = var0[var10];
               var1[var10 + 1] = var1[var10];
            }

            var0[var10 + 1] = var7;
            var1[var10 + 1] = var9;
         }
      }
   }

   static void silk_insertion_sort_increasing_all_values_int16(short[] var0, int var1) {
      Inlines.OpusAssert(var1 > 0);

      for (int var3 = 1; var3 < var1; var3++) {
         short var2 = var0[var3];

         int var4;
         for (var4 = var3 - 1; var4 >= 0 && var2 < var0[var4]; var4--) {
            var0[var4 + 1] = var0[var4];
         }

         var0[var4 + 1] = var2;
      }
   }

   static void silk_insertion_sort_decreasing_int16(short[] var0, int[] var1, int var2, int var3) {
      Inlines.OpusAssert(var3 > 0);
      Inlines.OpusAssert(var2 > 0);
      Inlines.OpusAssert(var2 >= var3);
      int var4 = 0;

      while (var4 < var3) {
         var1[var4] = var4++;
      }

      var4 = 1;

      while (var4 < var3) {
         short var6 = var0[var4];

         int var5;
         for (var5 = var4 - 1; var5 >= 0 && var6 > var0[var5]; var5--) {
            var0[var5 + 1] = var0[var5];
            var1[var5 + 1] = var1[var5];
         }

         var0[var5 + 1] = var6;
         var1[var5 + 1] = var4++;
      }

      for (int var8 = var3; var8 < var2; var8++) {
         short var10 = var0[var8];
         if (var10 > var0[var3 - 1]) {
            int var9;
            for (var9 = var3 - 2; var9 >= 0 && var10 > var0[var9]; var9--) {
               var0[var9 + 1] = var0[var9];
               var1[var9 + 1] = var1[var9];
            }

            var0[var9 + 1] = var10;
            var1[var9 + 1] = var8;
         }
      }
   }
}
