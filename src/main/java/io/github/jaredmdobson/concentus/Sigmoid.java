package io.github.jaredmdobson.concentus;

class Sigmoid {
   private static final int[] sigm_LUT_slope_Q10 = new int[]{237, 153, 73, 30, 12, 7};
   private static final int[] sigm_LUT_pos_Q15 = new int[]{16384, 23955, 28861, 31213, 32178, 32548};
   private static final int[] sigm_LUT_neg_Q15 = new int[]{16384, 8812, 3906, 1554, 589, 219};

   static int silk_sigm_Q15(int var0) {
      if (var0 < 0) {
         var0 = -var0;
         if (var0 >= 192) {
            return 0;
         }

         int var3 = Inlines.silk_RSHIFT(var0, 5);
         return sigm_LUT_neg_Q15[var3] - Inlines.silk_SMULBB(sigm_LUT_slope_Q10[var3], var0 & 31);
      } else {
         if (var0 >= 192) {
            return 32767;
         }

         int var1 = Inlines.silk_RSHIFT(var0, 5);
         return sigm_LUT_pos_Q15[var1] + Inlines.silk_SMULBB(sigm_LUT_slope_Q10[var1], var0 & 31);
      }
   }
}
