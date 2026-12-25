package io.github.jaredmdobson.concentus;

class Kernels {
   static void celt_fir(short[] var0, int var1, short[] var2, short[] var3, int var4, int var5, int var6, short[] var7) {
      short[] var10 = new short[var6];
      short[] var11 = new short[var5 + var6];

      for (int var8 = 0; var8 < var6; var8++) {
         var10[var8] = var2[var6 - var8 - 1];
      }

      for (int var17 = 0; var17 < var6; var17++) {
         var11[var17] = var7[var6 - var17 - 1];
      }

      for (int var18 = 0; var18 < var5; var18++) {
         var11[var18 + var6] = var0[var1 + var18];
      }

      for (int var19 = 0; var19 < var6; var19++) {
         var7[var19] = var0[var1 + var5 - var19 - 1];
      }

      BoxedValueInt var12 = new BoxedValueInt(0);
      BoxedValueInt var13 = new BoxedValueInt(0);
      BoxedValueInt var14 = new BoxedValueInt(0);
      BoxedValueInt var15 = new BoxedValueInt(0);

      int var20;
      for (var20 = 0; var20 < var5 - 3; var20 += 4) {
         var12.Val = 0;
         var13.Val = 0;
         var14.Val = 0;
         var15.Val = 0;
         xcorr_kernel(var10, 0, var11, var20, var12, var13, var14, var15, var6);
         var3[var4 + var20] = Inlines.SATURATE16(Inlines.ADD32(Inlines.EXTEND32(var0[var1 + var20]), Inlines.PSHR32(var12.Val, 12)));
         var3[var4 + var20 + 1] = Inlines.SATURATE16(Inlines.ADD32(Inlines.EXTEND32(var0[var1 + var20 + 1]), Inlines.PSHR32(var13.Val, 12)));
         var3[var4 + var20 + 2] = Inlines.SATURATE16(Inlines.ADD32(Inlines.EXTEND32(var0[var1 + var20 + 2]), Inlines.PSHR32(var14.Val, 12)));
         var3[var4 + var20 + 3] = Inlines.SATURATE16(Inlines.ADD32(Inlines.EXTEND32(var0[var1 + var20 + 3]), Inlines.PSHR32(var15.Val, 12)));
      }

      while (var20 < var5) {
         int var16 = 0;

         for (int var9 = 0; var9 < var6; var9++) {
            var16 = Inlines.MAC16_16(var16, var10[var9], var11[var20 + var9]);
         }

         var3[var4 + var20] = Inlines.SATURATE16(Inlines.ADD32(Inlines.EXTEND32(var0[var1 + var20]), Inlines.PSHR32(var16, 12)));
         var20++;
      }
   }

   static void celt_fir(int[] var0, int var1, int[] var2, int var3, int[] var4, int var5, int var6, int var7, int[] var8) {
      int[] var11 = new int[var7];
      int[] var12 = new int[var6 + var7];

      for (int var9 = 0; var9 < var7; var9++) {
         var11[var9] = var2[var3 + var7 - var9 - 1];
      }

      for (int var18 = 0; var18 < var7; var18++) {
         var12[var18] = var8[var7 - var18 - 1];
      }

      for (int var19 = 0; var19 < var6; var19++) {
         var12[var19 + var7] = var0[var1 + var19];
      }

      for (int var20 = 0; var20 < var7; var20++) {
         var8[var20] = var0[var1 + var6 - var20 - 1];
      }

      BoxedValueInt var13 = new BoxedValueInt(0);
      BoxedValueInt var14 = new BoxedValueInt(0);
      BoxedValueInt var15 = new BoxedValueInt(0);
      BoxedValueInt var16 = new BoxedValueInt(0);

      int var21;
      for (var21 = 0; var21 < var6 - 3; var21 += 4) {
         var13.Val = 0;
         var14.Val = 0;
         var15.Val = 0;
         var16.Val = 0;
         xcorr_kernel(var11, var12, var21, var13, var14, var15, var16, var7);
         var4[var5 + var21] = Inlines.SATURATE16(Inlines.ADD32(Inlines.EXTEND32(var0[var1 + var21]), Inlines.PSHR32(var13.Val, 12)));
         var4[var5 + var21 + 1] = Inlines.SATURATE16(Inlines.ADD32(Inlines.EXTEND32(var0[var1 + var21 + 1]), Inlines.PSHR32(var14.Val, 12)));
         var4[var5 + var21 + 2] = Inlines.SATURATE16(Inlines.ADD32(Inlines.EXTEND32(var0[var1 + var21 + 2]), Inlines.PSHR32(var15.Val, 12)));
         var4[var5 + var21 + 3] = Inlines.SATURATE16(Inlines.ADD32(Inlines.EXTEND32(var0[var1 + var21 + 3]), Inlines.PSHR32(var16.Val, 12)));
      }

      while (var21 < var6) {
         int var17 = 0;

         for (int var10 = 0; var10 < var7; var10++) {
            var17 = Inlines.MAC16_16(var17, var11[var10], var12[var21 + var10]);
         }

         var4[var5 + var21] = Inlines.SATURATE16(Inlines.ADD32(Inlines.EXTEND32(var0[var1 + var21]), Inlines.PSHR32(var17, 12)));
         var21++;
      }
   }

   static void xcorr_kernel(
      short[] var0, int var1, short[] var2, int var3, BoxedValueInt var4, BoxedValueInt var5, BoxedValueInt var6, BoxedValueInt var7, int var8
   ) {
      int var9 = var4.Val;
      int var10 = var5.Val;
      int var11 = var6.Val;
      int var12 = var7.Val;
      Inlines.OpusAssert(var8 >= 3);
      short var17 = 0;
      short var14 = var2[var3++];
      short var15 = var2[var3++];
      short var16 = var2[var3++];

      int var13;
      for (var13 = 0; var13 < var8 - 3; var13 += 4) {
         short var18 = var0[var1++];
         var17 = var2[var3++];
         var9 = Inlines.MAC16_16(var9, var18, var14);
         var10 = Inlines.MAC16_16(var10, var18, var15);
         var11 = Inlines.MAC16_16(var11, var18, var16);
         var12 = Inlines.MAC16_16(var12, var18, var17);
         var18 = var0[var1++];
         var14 = var2[var3++];
         var9 = Inlines.MAC16_16(var9, var18, var15);
         var10 = Inlines.MAC16_16(var10, var18, var16);
         var11 = Inlines.MAC16_16(var11, var18, var17);
         var12 = Inlines.MAC16_16(var12, var18, var14);
         var18 = var0[var1++];
         var15 = var2[var3++];
         var9 = Inlines.MAC16_16(var9, var18, var16);
         var10 = Inlines.MAC16_16(var10, var18, var17);
         var11 = Inlines.MAC16_16(var11, var18, var14);
         var12 = Inlines.MAC16_16(var12, var18, var15);
         var18 = var0[var1++];
         var16 = var2[var3++];
         var9 = Inlines.MAC16_16(var9, var18, var17);
         var10 = Inlines.MAC16_16(var10, var18, var14);
         var11 = Inlines.MAC16_16(var11, var18, var15);
         var12 = Inlines.MAC16_16(var12, var18, var16);
      }

      if (var13++ < var8) {
         short var48 = var0[var1++];
         var17 = var2[var3++];
         var9 = Inlines.MAC16_16(var9, var48, var14);
         var10 = Inlines.MAC16_16(var10, var48, var15);
         var11 = Inlines.MAC16_16(var11, var48, var16);
         var12 = Inlines.MAC16_16(var12, var48, var17);
      }

      if (var13++ < var8) {
         short var49 = var0[var1++];
         var14 = var2[var3++];
         var9 = Inlines.MAC16_16(var9, var49, var15);
         var10 = Inlines.MAC16_16(var10, var49, var16);
         var11 = Inlines.MAC16_16(var11, var49, var17);
         var12 = Inlines.MAC16_16(var12, var49, var14);
      }

      if (var13 < var8) {
         short var50 = var0[var1++];
         var15 = var2[var3++];
         var9 = Inlines.MAC16_16(var9, var50, var16);
         var10 = Inlines.MAC16_16(var10, var50, var17);
         var11 = Inlines.MAC16_16(var11, var50, var14);
         var12 = Inlines.MAC16_16(var12, var50, var15);
      }

      var4.Val = var9;
      var5.Val = var10;
      var6.Val = var11;
      var7.Val = var12;
   }

   static void xcorr_kernel(int[] var0, int[] var1, int var2, BoxedValueInt var3, BoxedValueInt var4, BoxedValueInt var5, BoxedValueInt var6, int var7) {
      int var8 = var3.Val;
      int var9 = var4.Val;
      int var10 = var5.Val;
      int var11 = var6.Val;
      int var17 = 0;
      Inlines.OpusAssert(var7 >= 3);
      int var16 = 0;
      int var13 = var1[var2++];
      int var14 = var1[var2++];
      int var15 = var1[var2++];

      int var12;
      for (var12 = 0; var12 < var7 - 3; var12 += 4) {
         int var18 = var0[var17++];
         var16 = var1[var2++];
         var8 = Inlines.MAC16_16(var8, var18, var13);
         var9 = Inlines.MAC16_16(var9, var18, var14);
         var10 = Inlines.MAC16_16(var10, var18, var15);
         var11 = Inlines.MAC16_16(var11, var18, var16);
         var18 = var0[var17++];
         var13 = var1[var2++];
         var8 = Inlines.MAC16_16(var8, var18, var14);
         var9 = Inlines.MAC16_16(var9, var18, var15);
         var10 = Inlines.MAC16_16(var10, var18, var16);
         var11 = Inlines.MAC16_16(var11, var18, var13);
         var18 = var0[var17++];
         var14 = var1[var2++];
         var8 = Inlines.MAC16_16(var8, var18, var15);
         var9 = Inlines.MAC16_16(var9, var18, var16);
         var10 = Inlines.MAC16_16(var10, var18, var13);
         var11 = Inlines.MAC16_16(var11, var18, var14);
         var18 = var0[var17++];
         var15 = var1[var2++];
         var8 = Inlines.MAC16_16(var8, var18, var16);
         var9 = Inlines.MAC16_16(var9, var18, var13);
         var10 = Inlines.MAC16_16(var10, var18, var14);
         var11 = Inlines.MAC16_16(var11, var18, var15);
      }

      if (var12++ < var7) {
         int var48 = var0[var17++];
         var16 = var1[var2++];
         var8 = Inlines.MAC16_16(var8, var48, var13);
         var9 = Inlines.MAC16_16(var9, var48, var14);
         var10 = Inlines.MAC16_16(var10, var48, var15);
         var11 = Inlines.MAC16_16(var11, var48, var16);
      }

      if (var12++ < var7) {
         int var49 = var0[var17++];
         var13 = var1[var2++];
         var8 = Inlines.MAC16_16(var8, var49, var14);
         var9 = Inlines.MAC16_16(var9, var49, var15);
         var10 = Inlines.MAC16_16(var10, var49, var16);
         var11 = Inlines.MAC16_16(var11, var49, var13);
      }

      if (var12 < var7) {
         int var50 = var0[var17++];
         var14 = var1[var2++];
         var8 = Inlines.MAC16_16(var8, var50, var15);
         var9 = Inlines.MAC16_16(var9, var50, var16);
         var10 = Inlines.MAC16_16(var10, var50, var13);
         var11 = Inlines.MAC16_16(var11, var50, var14);
      }

      var3.Val = var8;
      var4.Val = var9;
      var5.Val = var10;
      var6.Val = var11;
   }

   static int celt_inner_prod(short[] var0, int var1, short[] var2, int var3, int var4) {
      int var6 = 0;

      for (int var5 = 0; var5 < var4; var5++) {
         var6 = Inlines.MAC16_16(var6, var0[var1 + var5], var2[var3 + var5]);
      }

      return var6;
   }

   static int celt_inner_prod(short[] var0, short[] var1, int var2, int var3) {
      int var5 = 0;

      for (int var4 = 0; var4 < var3; var4++) {
         var5 = Inlines.MAC16_16(var5, var0[var4], var1[var2 + var4]);
      }

      return var5;
   }

   static int celt_inner_prod(int[] var0, int var1, int[] var2, int var3, int var4) {
      int var6 = 0;

      for (int var5 = 0; var5 < var4; var5++) {
         var6 = Inlines.MAC16_16(var6, var0[var1 + var5], var2[var3 + var5]);
      }

      return var6;
   }

   static void dual_inner_prod(int[] var0, int var1, int[] var2, int var3, int[] var4, int var5, int var6, BoxedValueInt var7, BoxedValueInt var8) {
      int var10 = 0;
      int var11 = 0;

      for (int var9 = 0; var9 < var6; var9++) {
         var10 = Inlines.MAC16_16(var10, var0[var1 + var9], var2[var3 + var9]);
         var11 = Inlines.MAC16_16(var11, var0[var1 + var9], var4[var5 + var9]);
      }

      var7.Val = var10;
      var8.Val = var11;
   }
}
