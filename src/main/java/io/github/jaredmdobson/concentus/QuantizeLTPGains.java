package io.github.jaredmdobson.concentus;

class QuantizeLTPGains {
   static void silk_quant_LTP_gains(short[] var0, byte[] var1, BoxedValueByte var2, BoxedValueInt var3, int[] var4, int var5, int var6, int var7) {
      byte[] var11 = new byte[4];
      int var19 = Integer.MAX_VALUE;
      int var21 = 0;

      for (int var9 = 0; var9 < 3; var9++) {
         byte var24 = 51;
         short[] var12 = SilkTables.silk_LTP_gain_BITS_Q5_ptrs[var9];
         byte[][] var13 = SilkTables.silk_LTP_vq_ptrs_Q7[var9];
         short[] var14 = SilkTables.silk_LTP_vq_gain_ptrs_Q7[var9];
         byte var10 = SilkTables.silk_LTP_vq_sizes[var9];
         byte var16 = 0;
         byte var15 = 0;
         int var18 = 0;
         int var20 = var3.Val;

         for (int var8 = 0; var8 < var7; var8++) {
            int var22 = Inlines.silk_log2lin(5333 - var20 + 896) - var24;
            BoxedValueByte var25 = new BoxedValueByte(var11[var8]);
            BoxedValueInt var26 = new BoxedValueInt(0);
            BoxedValueInt var27 = new BoxedValueInt(0);
            VQ_WMat_EC.silk_VQ_WMat_EC(var25, var26, var27, var0, var15, var4, var16, var13, var14, var12, var5, var22, var10);
            int var17 = var26.Val;
            int var23 = var27.Val;
            var11[var8] = var25.Val;
            var18 = Inlines.silk_ADD_POS_SAT32(var18, var17);
            var20 = Inlines.silk_max(0, var20 + Inlines.silk_lin2log(var24 + var23) - 896);
            var15 += 5;
            var16 += 25;
         }

         var18 = Inlines.silk_min(2147483646, var18);
         if (var18 < var19) {
            var19 = var18;
            var2.Val = (byte)var9;
            System.arraycopy(var11, 0, var1, 0, var7);
            var21 = var20;
         }

         if (var6 != 0 && var18 < 12304) {
            break;
         }
      }

      byte[][] var30 = SilkTables.silk_LTP_vq_ptrs_Q7[var2.Val];

      for (int var28 = 0; var28 < var7; var28++) {
         for (int var29 = 0; var29 < 5; var29++) {
            var0[var28 * 5 + var29] = (short)Inlines.silk_LSHIFT(var30[var1[var28]][var29], 7);
         }
      }

      var3.Val = var21;
   }
}
