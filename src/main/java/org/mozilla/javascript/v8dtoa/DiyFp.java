package org.mozilla.javascript.v8dtoa;

class DiyFp {
   private long f;
   private int e;
   static final int kSignificandSize = 64;
   static final long kUint64MSB = Long.MIN_VALUE;

   DiyFp() {
      this.f = 0L;
      this.e = 0;
   }

   DiyFp(long var1, int var3) {
      this.f = var1;
      this.e = var3;
   }

   private static boolean uint64_gte(long var0, long var2) {
      return var0 == var2 || var0 > var2 ^ var0 < 0L ^ var2 < 0L;
   }

   void subtract(DiyFp var1) {
      assert this.e == var1.e;
      assert uint64_gte(this.f, var1.f);
      this.f = this.f - var1.f;
   }

   static DiyFp minus(DiyFp var0, DiyFp var1) {
      DiyFp var2 = new DiyFp(var0.f, var0.e);
      var2.subtract(var1);
      return var2;
   }

   void multiply(DiyFp var1) {
      long var2 = 4294967295L;
      long var4 = this.f >>> 32;
      long var6 = this.f & 4294967295L;
      long var8 = var1.f >>> 32;
      long var10 = var1.f & 4294967295L;
      long var12 = var4 * var8;
      long var14 = var6 * var8;
      long var16 = var4 * var10;
      long var18 = var6 * var10;
      long var20 = (var18 >>> 32) + (var16 & 4294967295L) + (var14 & 4294967295L);
      var20 += 2147483648L;
      long var22 = var12 + (var16 >>> 32) + (var14 >>> 32) + (var20 >>> 32);
      this.e = this.e + var1.e + 64;
      this.f = var22;
   }

   static DiyFp times(DiyFp var0, DiyFp var1) {
      DiyFp var2 = new DiyFp(var0.f, var0.e);
      var2.multiply(var1);
      return var2;
   }

   void normalize() {
      assert this.f != 0L;
      long var1 = this.f;
      int var3 = this.e;
      long var4 = -18014398509481984L;

      while ((var1 & -18014398509481984L) == 0L) {
         var1 <<= 10;
         var3 -= 10;
      }

      while ((var1 & Long.MIN_VALUE) == 0L) {
         var1 <<= 1;
         var3--;
      }

      this.f = var1;
      this.e = var3;
   }

   static DiyFp normalize(DiyFp var0) {
      DiyFp var1 = new DiyFp(var0.f, var0.e);
      var1.normalize();
      return var1;
   }

   long f() {
      return this.f;
   }

   int e() {
      return this.e;
   }

   void setF(long var1) {
      this.f = var1;
   }

   void setE(int var1) {
      this.e = var1;
   }

   @Override
   public String toString() {
      return "[DiyFp f:" + this.f + ", e:" + this.e + "]";
   }
}
