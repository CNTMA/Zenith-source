package io.github.jaredmdobson.concentus;

class FindLPC {
   static void silk_find_LPC(SilkChannelEncoder var0, short[] var1, short[] var2, int var3) {
      int[] var6 = new int[16];
      BoxedValueInt var9 = new BoxedValueInt(0);
      BoxedValueInt var10 = new BoxedValueInt(0);
      BoxedValueInt var11 = new BoxedValueInt(0);
      BoxedValueInt var12 = new BoxedValueInt(0);
      BoxedValueInt var13 = new BoxedValueInt(0);
      BoxedValueInt var14 = new BoxedValueInt(0);
      int[] var15 = new int[16];
      short[] var22 = new short[16];
      short[] var23 = new short[16];
      int var5 = var0.subfr_length + var0.predictLPCOrder;
      var0.indices.NLSFInterpCoef_Q2 = 4;
      BurgModified.silk_burg_modified(var13, var14, var6, var2, 0, var3, var5, var0.nb_subfr, var0.predictLPCOrder);
      int var17 = var13.Val;
      int var20 = var14.Val;
      if (var0.useInterpolatedNLSFs != 0 && var0.first_frame_after_reset == 0 && var0.nb_subfr == 4) {
         BurgModified.silk_burg_modified(var13, var14, var15, var2, 2 * var5, var3, var5, 2, var0.predictLPCOrder);
         int var18 = var13.Val;
         int var21 = var14.Val;
         int var8 = var21 - var20;
         if (var8 >= 0) {
            if (var8 < 32) {
               var17 -= Inlines.silk_RSHIFT(var18, var8);
            }
         } else {
            Inlines.OpusAssert(var8 > -32);
            var17 = Inlines.silk_RSHIFT(var17, -var8) - var18;
            var20 = var21;
         }

         NLSF.silk_A2NLSF(var1, var15, var0.predictLPCOrder);
         short[] var24 = new short[2 * var5];

         for (int var4 = 3; var4 >= 0; var4--) {
            Inlines.silk_interpolate(var23, var0.prev_NLSFq_Q15, var1, var4, var0.predictLPCOrder);
            NLSF.silk_NLSF2A(var22, var23, var0.predictLPCOrder);
            Filters.silk_LPC_analysis_filter(var24, 0, var2, 0, var22, 0, 2 * var5, var0.predictLPCOrder);
            SumSqrShift.silk_sum_sqr_shift(var9, var11, var24, var0.predictLPCOrder, var5 - var0.predictLPCOrder);
            SumSqrShift.silk_sum_sqr_shift(var10, var12, var24, var0.predictLPCOrder + var5, var5 - var0.predictLPCOrder);
            var8 = var11.Val - var12.Val;
            int var19;
            if (var8 >= 0) {
               var10.Val = Inlines.silk_RSHIFT(var10.Val, var8);
               var19 = 0 - var11.Val;
            } else {
               var9.Val = Inlines.silk_RSHIFT(var9.Val, 0 - var8);
               var19 = 0 - var12.Val;
            }

            int var16 = Inlines.silk_ADD32(var9.Val, var10.Val);
            var8 = var19 - var20;
            boolean var7;
            if (var8 >= 0) {
               if (Inlines.silk_RSHIFT(var16, var8) < var17) {
                  var7 = true;
               } else {
                  var7 = false;
               }
            } else if (-var8 < 32) {
               if (var16 < Inlines.silk_RSHIFT(var17, -var8)) {
                  var7 = true;
               } else {
                  var7 = false;
               }
            } else {
               var7 = false;
            }

            if (var7) {
               var17 = var16;
               var20 = var19;
               var0.indices.NLSFInterpCoef_Q2 = (byte)var4;
            }
         }
      }

      if (var0.indices.NLSFInterpCoef_Q2 == 4) {
         NLSF.silk_A2NLSF(var1, var6, var0.predictLPCOrder);
      }

      Inlines.OpusAssert(var0.indices.NLSFInterpCoef_Q2 == 4 || var0.useInterpolatedNLSFs != 0 && var0.first_frame_after_reset == 0 && var0.nb_subfr == 4);
   }
}
