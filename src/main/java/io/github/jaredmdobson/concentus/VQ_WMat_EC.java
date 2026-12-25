package io.github.jaredmdobson.concentus;

class VQ_WMat_EC {
   static void silk_VQ_WMat_EC(
      BoxedValueByte var0,
      BoxedValueInt var1,
      BoxedValueInt var2,
      short[] var3,
      int var4,
      int[] var5,
      int var6,
      byte[][] var7,
      short[] var8,
      short[] var9,
      int var10,
      int var11,
      int var12
   ) {
      int var16 = 0;
      short[] var17 = new short[5];
      var1.Val = Integer.MAX_VALUE;

      for (int var13 = 0; var13 < var12; var13++) {
         byte[] var15 = var7[var16++];
         short var14 = var8[var13];
         var17[0] = (short)(var3[var4] - Inlines.silk_LSHIFT(var15[0], 7));
         var17[1] = (short)(var3[var4 + 1] - Inlines.silk_LSHIFT(var15[1], 7));
         var17[2] = (short)(var3[var4 + 2] - Inlines.silk_LSHIFT(var15[2], 7));
         var17[3] = (short)(var3[var4 + 3] - Inlines.silk_LSHIFT(var15[3], 7));
         var17[4] = (short)(var3[var4 + 4] - Inlines.silk_LSHIFT(var15[4], 7));
         int var18 = Inlines.silk_SMULBB(var10, var9[var13]);
         var18 = Inlines.silk_ADD_LSHIFT32(var18, Inlines.silk_max(Inlines.silk_SUB32(var14, var11), 0), 10);
         Inlines.OpusAssert(var18 >= 0);
         int var19 = Inlines.silk_SMULWB(var5[var6 + 1], var17[1]);
         var19 = Inlines.silk_SMLAWB(var19, var5[var6 + 2], var17[2]);
         var19 = Inlines.silk_SMLAWB(var19, var5[var6 + 3], var17[3]);
         var19 = Inlines.silk_SMLAWB(var19, var5[var6 + 4], var17[4]);
         var19 = Inlines.silk_LSHIFT(var19, 1);
         var19 = Inlines.silk_SMLAWB(var19, var5[var6], var17[0]);
         var18 = Inlines.silk_SMLAWB(var18, var19, var17[0]);
         var19 = Inlines.silk_SMULWB(var5[var6 + 7], var17[2]);
         var19 = Inlines.silk_SMLAWB(var19, var5[var6 + 8], var17[3]);
         var19 = Inlines.silk_SMLAWB(var19, var5[var6 + 9], var17[4]);
         var19 = Inlines.silk_LSHIFT(var19, 1);
         var19 = Inlines.silk_SMLAWB(var19, var5[var6 + 6], var17[1]);
         var18 = Inlines.silk_SMLAWB(var18, var19, var17[1]);
         var19 = Inlines.silk_SMULWB(var5[var6 + 13], var17[3]);
         var19 = Inlines.silk_SMLAWB(var19, var5[var6 + 14], var17[4]);
         var19 = Inlines.silk_LSHIFT(var19, 1);
         var19 = Inlines.silk_SMLAWB(var19, var5[var6 + 12], var17[2]);
         var18 = Inlines.silk_SMLAWB(var18, var19, var17[2]);
         var19 = Inlines.silk_SMULWB(var5[var6 + 19], var17[4]);
         var19 = Inlines.silk_LSHIFT(var19, 1);
         var19 = Inlines.silk_SMLAWB(var19, var5[var6 + 18], var17[3]);
         var18 = Inlines.silk_SMLAWB(var18, var19, var17[3]);
         var19 = Inlines.silk_SMULWB(var5[var6 + 24], var17[4]);
         var18 = Inlines.silk_SMLAWB(var18, var19, var17[4]);
         Inlines.OpusAssert(var18 >= 0);
         if (var18 < var1.Val) {
            var1.Val = var18;
            var0.Val = (byte)var13;
            var2.Val = var14;
         }
      }
   }
}
