package io.github.jaredmdobson.concentus;

class Laplace {
   private static final int LAPLACE_LOG_MINP = 0;
   private static final long LAPLACE_MINP = 1L;
   private static final int LAPLACE_NMIN = 16;

   static long ec_laplace_get_freq1(long var0, int var2) {
      long var3 = Inlines.CapToUInt32(32736L - var0);
      return Inlines.CapToUInt32(var3 * (16384 - var2)) >> 15;
   }

   static void ec_laplace_encode(EntropyCoder var0, BoxedValueInt var1, long var2, int var4) {
      int var7 = var1.Val;
      long var5 = 0L;
      if (var7 != 0) {
         int var8 = 0 - (var7 < 0 ? 1 : 0);
         var7 = var7 + var8 ^ var8;
         var5 = var2;
         var2 = ec_laplace_get_freq1(var2, var4);

         int var9;
         for (var9 = 1; var2 > 0L && var9 < var7; var9++) {
            var2 *= 2L;
            var5 = Inlines.CapToUInt32(var5 + var2 + 2L);
            var2 = Inlines.CapToUInt32(var2 * var4 >> 15);
         }

         if (var2 == 0L) {
            int var11 = (int)(32768L - var5 + 1L - 1L) >> 0;
            var11 = var11 - var8 >> 1;
            int var10 = Inlines.IMIN(var7 - var9, var11 - 1);
            var5 = Inlines.CapToUInt32(var5 + (2 * var10 + 1 + var8) * 1L);
            var2 = Inlines.IMIN(1L, 32768L - var5);
            var1.Val = var9 + var10 + var8 ^ var8;
         } else {
            var5 += Inlines.CapToUInt32(++var2 & ~var8);
         }

         Inlines.OpusAssert(var5 + var2 <= 32768L);
         Inlines.OpusAssert(var2 > 0L);
      }

      var0.encode_bin(var5, var5 + var2, 15);
   }

   static int ec_laplace_decode(EntropyCoder var0, long var1, int var3) {
      int var4 = 0;
      long var7 = var0.decode_bin(15);
      long var5 = 0L;
      if (var7 >= var1) {
         var4++;
         var5 = var1;

         for (var1 = ec_laplace_get_freq1(var1, var3) + 1L; var1 > 1L && var7 >= var5 + 2L * var1; var4++) {
            var1 *= 2L;
            var5 = Inlines.CapToUInt32(var5 + var1);
            var1 = Inlines.CapToUInt32((var1 - 2L) * var3 >> 15);
            var1++;
         }

         if (var1 <= 1L) {
            int var9 = (int)(var7 - var5) >> 1;
            var4 += var9;
            var5 = Inlines.CapToUInt32(var5 + Inlines.CapToUInt32(2 * var9 * 1L));
         }

         if (var7 < var5 + var1) {
            var4 = -var4;
         } else {
            var5 = Inlines.CapToUInt32(var5 + var1);
         }
      }

      Inlines.OpusAssert(var5 < 32768L);
      Inlines.OpusAssert(var1 > 0L);
      Inlines.OpusAssert(var5 <= var7);
      Inlines.OpusAssert(var7 < Inlines.IMIN(var5 + var1, 32768L));
      var0.dec_update(var5, Inlines.IMIN(var5 + var1, 32768L), 32768L);
      return var4;
   }
}
