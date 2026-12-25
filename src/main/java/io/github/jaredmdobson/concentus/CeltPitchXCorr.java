package io.github.jaredmdobson.concentus;

class CeltPitchXCorr {
   static int pitch_xcorr(int[] var0, int[] var1, int[] var2, int var3, int var4) {
      int var6 = 1;
      Inlines.OpusAssert(var4 > 0);
      BoxedValueInt var7 = new BoxedValueInt(0);
      BoxedValueInt var8 = new BoxedValueInt(0);
      BoxedValueInt var9 = new BoxedValueInt(0);
      BoxedValueInt var10 = new BoxedValueInt(0);

      int var5;
      for (var5 = 0; var5 < var4 - 3; var5 += 4) {
         var7.Val = 0;
         var8.Val = 0;
         var9.Val = 0;
         var10.Val = 0;
         Kernels.xcorr_kernel(var0, var1, var5, var7, var8, var9, var10, var3);
         var2[var5] = var7.Val;
         var2[var5 + 1] = var8.Val;
         var2[var5 + 2] = var9.Val;
         var2[var5 + 3] = var10.Val;
         var7.Val = Inlines.MAX32(var7.Val, var8.Val);
         var9.Val = Inlines.MAX32(var9.Val, var10.Val);
         var7.Val = Inlines.MAX32(var7.Val, var9.Val);
         var6 = Inlines.MAX32(var6, var7.Val);
      }

      while (var5 < var4) {
         int var11 = Kernels.celt_inner_prod(var0, 0, var1, var5, var3);
         var2[var5] = var11;
         var6 = Inlines.MAX32(var6, var11);
         var5++;
      }

      return var6;
   }

   static int pitch_xcorr(short[] var0, int var1, short[] var2, int var3, int[] var4, int var5, int var6) {
      int var8 = 1;
      Inlines.OpusAssert(var6 > 0);
      BoxedValueInt var9 = new BoxedValueInt(0);
      BoxedValueInt var10 = new BoxedValueInt(0);
      BoxedValueInt var11 = new BoxedValueInt(0);
      BoxedValueInt var12 = new BoxedValueInt(0);

      int var7;
      for (var7 = 0; var7 < var6 - 3; var7 += 4) {
         var9.Val = 0;
         var10.Val = 0;
         var11.Val = 0;
         var12.Val = 0;
         Kernels.xcorr_kernel(var0, var1, var2, var3 + var7, var9, var10, var11, var12, var5);
         var4[var7] = var9.Val;
         var4[var7 + 1] = var10.Val;
         var4[var7 + 2] = var11.Val;
         var4[var7 + 3] = var12.Val;
         var9.Val = Inlines.MAX32(var9.Val, var10.Val);
         var11.Val = Inlines.MAX32(var11.Val, var12.Val);
         var9.Val = Inlines.MAX32(var9.Val, var11.Val);
         var8 = Inlines.MAX32(var8, var9.Val);
      }

      while (var7 < var6) {
         int var13 = Kernels.celt_inner_prod(var0, var1, var2, var3 + var7, var5);
         var4[var7] = var13;
         var8 = Inlines.MAX32(var8, var13);
         var7++;
      }

      return var8;
   }

   static int pitch_xcorr(short[] var0, short[] var1, int[] var2, int var3, int var4) {
      int var6 = 1;
      Inlines.OpusAssert(var4 > 0);
      BoxedValueInt var7 = new BoxedValueInt(0);
      BoxedValueInt var8 = new BoxedValueInt(0);
      BoxedValueInt var9 = new BoxedValueInt(0);
      BoxedValueInt var10 = new BoxedValueInt(0);

      int var5;
      for (var5 = 0; var5 < var4 - 3; var5 += 4) {
         var7.Val = 0;
         var8.Val = 0;
         var9.Val = 0;
         var10.Val = 0;
         Kernels.xcorr_kernel(var0, 0, var1, var5, var7, var8, var9, var10, var3);
         var2[var5] = var7.Val;
         var2[var5 + 1] = var8.Val;
         var2[var5 + 2] = var9.Val;
         var2[var5 + 3] = var10.Val;
         var7.Val = Inlines.MAX32(var7.Val, var8.Val);
         var9.Val = Inlines.MAX32(var9.Val, var10.Val);
         var7.Val = Inlines.MAX32(var7.Val, var9.Val);
         var6 = Inlines.MAX32(var6, var7.Val);
      }

      while (var5 < var4) {
         int var11 = Kernels.celt_inner_prod(var0, var1, var5, var3);
         var2[var5] = var11;
         var6 = Inlines.MAX32(var6, var11);
         var5++;
      }

      return var6;
   }
}
