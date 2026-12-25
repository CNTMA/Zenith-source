package org.mozilla.javascript.v8dtoa;

public class DoubleHelper {
   static final long kSignMask = Long.MIN_VALUE;
   static final long kExponentMask = 9218868437227405312L;
   static final long kSignificandMask = 4503599627370495L;
   static final long kHiddenBit = 4503599627370496L;
   private static final int kSignificandSize = 52;
   private static final int kExponentBias = 1075;
   private static final int kDenormalExponent = -1074;

   static DiyFp asDiyFp(long var0) {
      assert !isSpecial(var0);
      return new DiyFp(significand(var0), exponent(var0));
   }

   static DiyFp asNormalizedDiyFp(long var0) {
      long var2 = significand(var0);
      int var4 = exponent(var0);
      assert var2 != 0L;

      while ((var2 & 4503599627370496L) == 0L) {
         var2 <<= 1;
         var4--;
      }

      var2 <<= 11;
      var4 -= 11;
      return new DiyFp(var2, var4);
   }

   static int exponent(long var0) {
      if (isDenormal(var0)) {
         return -1074;
      }

      int var2 = (int)((var0 & 9218868437227405312L) >>> 52 & 4294967295L);
      return var2 - 1075;
   }

   static long significand(long var0) {
      long var2 = var0 & 4503599627370495L;
      return !isDenormal(var0) ? var2 + 4503599627370496L : var2;
   }

   static boolean isDenormal(long var0) {
      return (var0 & 9218868437227405312L) == 0L;
   }

   static boolean isSpecial(long var0) {
      return (var0 & 9218868437227405312L) == 9218868437227405312L;
   }

   static boolean isNan(long var0) {
      return (var0 & 9218868437227405312L) == 9218868437227405312L && (var0 & 4503599627370495L) != 0L;
   }

   static boolean isInfinite(long var0) {
      return (var0 & 9218868437227405312L) == 9218868437227405312L && (var0 & 4503599627370495L) == 0L;
   }

   static int sign(long var0) {
      return (var0 & Long.MIN_VALUE) == 0L ? 1 : -1;
   }

   static void normalizedBoundaries(long var0, DiyFp var2, DiyFp var3) {
      DiyFp var4 = asDiyFp(var0);
      boolean var5 = var4.f() == 4503599627370496L;
      var3.setF((var4.f() << 1) + 1L);
      var3.setE(var4.e() - 1);
      var3.normalize();
      if (var5 && var4.e() != -1074) {
         var2.setF((var4.f() << 2) - 1L);
         var2.setE(var4.e() - 2);
      } else {
         var2.setF((var4.f() << 1) - 1L);
         var2.setE(var4.e() - 1);
      }

      var2.setF(var2.f() << var2.e() - var3.e());
      var2.setE(var3.e());
   }
}
