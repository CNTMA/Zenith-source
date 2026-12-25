package io.github.jaredmdobson.concentus;

class LTPAnalysisFilter {
   static void silk_LTP_analysis_filter(short[] var0, short[] var1, int var2, short[] var3, int[] var4, int[] var5, int var6, int var7, int var8) {
      short[] var11 = new short[5];
      int var9 = var2;
      int var12 = 0;

      for (int var13 = 0; var13 < var7; var13++) {
         int var10 = var9 - var4[var13];
         var11[0] = var3[var13 * 5];
         var11[1] = var3[var13 * 5 + 1];
         var11[2] = var3[var13 * 5 + 2];
         var11[3] = var3[var13 * 5 + 3];
         var11[4] = var3[var13 * 5 + 4];

         for (int var14 = 0; var14 < var6 + var8; var14++) {
            int var16 = var12 + var14;
            var0[var16] = var1[var9 + var14];
            int var15 = Inlines.silk_SMULBB(var1[var10 + 2], var11[0]);
            var15 = Inlines.silk_SMLABB_ovflw(var15, var1[var10 + 1], var11[1]);
            var15 = Inlines.silk_SMLABB_ovflw(var15, var1[var10], var11[2]);
            var15 = Inlines.silk_SMLABB_ovflw(var15, var1[var10 - 1], var11[3]);
            var15 = Inlines.silk_SMLABB_ovflw(var15, var1[var10 - 2], var11[4]);
            var15 = Inlines.silk_RSHIFT_ROUND(var15, 14);
            var0[var16] = (short)Inlines.silk_SAT16(var1[var9 + var14] - var15);
            var0[var16] = (short)Inlines.silk_SMULWB(var5[var13], var0[var16]);
            var10++;
         }

         var12 += var6 + var8;
         var9 += var6;
      }
   }
}
