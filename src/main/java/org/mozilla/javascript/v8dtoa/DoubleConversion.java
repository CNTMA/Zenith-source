package org.mozilla.javascript.v8dtoa;

public final class DoubleConversion {
   private static final long kSignMask = Long.MIN_VALUE;
   private static final long kExponentMask = 9218868437227405312L;
   private static final long kSignificandMask = 4503599627370495L;
   private static final long kHiddenBit = 4503599627370496L;
   private static final int kPhysicalSignificandSize = 52;
   private static final int kSignificandSize = 53;
   private static final int kExponentBias = 1075;
   private static final int kDenormalExponent = -1074;

   private DoubleConversion() {
   }

   private static int exponent(long var0) {
      if (isDenormal(var0)) {
         return -1074;
      }

      int var2 = (int)((var0 & 9218868437227405312L) >> 52);
      return var2 - 1075;
   }

   private static long significand(long var0) {
      long var2 = var0 & 4503599627370495L;
      return !isDenormal(var0) ? var2 + 4503599627370496L : var2;
   }

   private static boolean isDenormal(long var0) {
      return (var0 & 9218868437227405312L) == 0L;
   }

   private static int sign(long var0) {
      return (var0 & Long.MIN_VALUE) == 0L ? 1 : -1;
   }

   public static int doubleToInt32(double var0) {
      int var2 = (int)var0;
      if (var2 == var0) {
         return var2;
      } else {
         long var3 = Double.doubleToLongBits(var0);
         int var5 = exponent(var3);
         if (var5 > -53 && var5 <= 31) {
            long var6 = significand(var3);
            return sign(var3) * (int)(var5 < 0 ? var6 >> -var5 : var6 << var5);
         } else {
            return 0;
         }
      }
   }
}
