package io.github.jaredmdobson.concentus;

class ApplySineWindow {
   private static final short[] freq_table_Q16 = new short[]{
      12111,
      9804,
      8235,
      7100,
      6239,
      5565,
      5022,
      4575,
      4202,
      3885,
      3612,
      3375,
      3167,
      2984,
      2820,
      2674,
      2542,
      2422,
      2313,
      2214,
      2123,
      2038,
      1961,
      1889,
      1822,
      1760,
      1702
   };

   static void silk_apply_sine_window(short[] var0, int var1, short[] var2, int var3, int var4, int var5) {
      Inlines.OpusAssert(var4 == 1 || var4 == 2);
      Inlines.OpusAssert(var5 >= 16 && var5 <= 120);
      Inlines.OpusAssert((var5 & 3) == 0);
      int var6 = (var5 >> 2) - 4;
      Inlines.OpusAssert(var6 >= 0 && var6 <= 26);
      short var7 = freq_table_Q16[var6];
      int var8 = Inlines.silk_SMULWB(var7, -var7);
      Inlines.OpusAssert(var8 >= -32768);
      int var9;
      int var10;
      if (var4 == 1) {
         var9 = 0;
         var10 = var7 + Inlines.silk_RSHIFT(var5, 3);
      } else {
         var9 = 65536;
         var10 = 65536 + Inlines.silk_RSHIFT(var8, 1) + Inlines.silk_RSHIFT(var5, 4);
      }

      for (byte var13 = 0; var13 < var5; var13 += 4) {
         int var11 = var1 + var13;
         int var12 = var3 + var13;
         var0[var11] = (short)Inlines.silk_SMULWB(Inlines.silk_RSHIFT(var9 + var10, 1), var2[var12]);
         var0[var11 + 1] = (short)Inlines.silk_SMULWB(var10, var2[var12 + 1]);
         int var14 = Inlines.silk_SMULWB(var10, var8) + Inlines.silk_LSHIFT(var10, 1) - var9 + 1;
         var9 = Inlines.silk_min(var14, 65536);
         var0[var11 + 2] = (short)Inlines.silk_SMULWB(Inlines.silk_RSHIFT(var9 + var10, 1), var2[var12 + 2]);
         var0[var11 + 3] = (short)Inlines.silk_SMULWB(var9, var2[var12 + 3]);
         var10 = Inlines.silk_SMULWB(var9, var8) + Inlines.silk_LSHIFT(var9, 1) - var10;
         var10 = Inlines.silk_min(var10, 65536);
      }
   }
}
