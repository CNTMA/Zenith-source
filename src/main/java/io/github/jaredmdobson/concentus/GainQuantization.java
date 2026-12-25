package io.github.jaredmdobson.concentus;

class GainQuantization {
   private static final int OFFSET = 2090;
   private static final int SCALE_Q16 = 2251;
   private static final int INV_SCALE_Q16 = 1907825;

   static void silk_gains_quant(byte[] var0, int[] var1, BoxedValueByte var2, int var3, int var4) {
      for (int var5 = 0; var5 < var4; var5++) {
         var0[var5] = (byte)Inlines.silk_SMULWB(2251, Inlines.silk_lin2log(var1[var5]) - 2090);
         if (var0[var5] < var2.Val) {
            var0[var5]++;
         }

         var0[var5] = (byte)Inlines.silk_LIMIT_int(var0[var5], 0, 63);
         if (var5 == 0 && var3 == 0) {
            var0[var5] = (byte)Inlines.silk_LIMIT_int(var0[var5], var2.Val + -4, 63);
            var2.Val = var0[var5];
         } else {
            var0[var5] -= var2.Val;
            int var6 = 8 + var2.Val;
            if (var0[var5] > var6) {
               var0[var5] = (byte)(var6 + Inlines.silk_RSHIFT(var0[var5] - var6 + 1, 1));
            }

            var0[var5] = (byte)Inlines.silk_LIMIT_int(var0[var5], -4, 36);
            if (var0[var5] > var6) {
               var2.Val = (byte)(var2.Val + (byte)(Inlines.silk_LSHIFT(var0[var5], 1) - var6));
            } else {
               var2.Val = (byte)(var2.Val + var0[var5]);
            }

            var0[var5] -= -4;
         }

         var1[var5] = Inlines.silk_log2lin(Inlines.silk_min_32(Inlines.silk_SMULWB(1907825, var2.Val) + 2090, 3967));
      }
   }

   static void silk_gains_dequant(int[] var0, byte[] var1, BoxedValueByte var2, int var3, int var4) {
      for (int var5 = 0; var5 < var4; var5++) {
         if (var5 == 0 && var3 == 0) {
            var2.Val = (byte)Inlines.silk_max_int(var1[var5], var2.Val - 16);
         } else {
            int var6 = var1[var5] + -4;
            int var7 = 8 + var2.Val;
            if (var6 > var7) {
               var2.Val = (byte)(var2.Val + (byte)(Inlines.silk_LSHIFT(var6, 1) - var7));
            } else {
               var2.Val += (byte)var6;
            }
         }

         var2.Val = (byte)Inlines.silk_LIMIT_int(var2.Val, 0, 63);
         var0[var5] = Inlines.silk_log2lin(Inlines.silk_min_32(Inlines.silk_SMULWB(1907825, var2.Val) + 2090, 3967));
      }
   }

   static int silk_gains_ID(byte[] var0, int var1) {
      int var3 = 0;

      for (int var2 = 0; var2 < var1; var2++) {
         var3 = Inlines.silk_ADD_LSHIFT32(var0[var2], var3, 8);
      }

      return var3;
   }
}
