package org.mozilla.javascript.v8dtoa;

public class FastDtoa {
   static final int kFastDtoaMaximalLength = 17;
   static final int minimal_target_exponent = -60;
   static final int maximal_target_exponent = -32;
   static final int kTen4 = 10000;
   static final int kTen5 = 100000;
   static final int kTen6 = 1000000;
   static final int kTen7 = 10000000;
   static final int kTen8 = 100000000;
   static final int kTen9 = 1000000000;

   static boolean roundWeed(FastDtoaBuilder var0, long var1, long var3, long var5, long var7, long var9) {
      long var11 = var1 - var9;
      long var13 = var1 + var9;

      while (var5 < var11 && var3 - var5 >= var7 && (var5 + var7 < var11 || var11 - var5 >= var5 + var7 - var11)) {
         var0.decreaseLast();
         var5 += var7;
      }

      return var5 >= var13 || var3 - var5 < var7 || var5 + var7 >= var13 && var13 - var5 <= var5 + var7 - var13
         ? 2L * var9 <= var5 && var5 <= var3 - 4L * var9
         : false;
   }

   static long biggestPowerTen(int var0, int var1) {
      int var2;
      byte var3;
      switch (var1) {
         case 30:
         case 31:
         case 32:
            if (1000000000 <= var0) {
               var2 = 1000000000;
               var3 = 9;
               break;
            }
         case 27:
         case 28:
         case 29:
            if (100000000 <= var0) {
               var2 = 100000000;
               var3 = 8;
               break;
            }
         case 24:
         case 25:
         case 26:
            if (10000000 <= var0) {
               var2 = 10000000;
               var3 = 7;
               break;
            }
         case 20:
         case 21:
         case 22:
         case 23:
            if (1000000 <= var0) {
               var2 = 1000000;
               var3 = 6;
               break;
            }
         case 17:
         case 18:
         case 19:
            if (100000 <= var0) {
               var2 = 100000;
               var3 = 5;
               break;
            }
         case 14:
         case 15:
         case 16:
            if (10000 <= var0) {
               var2 = 10000;
               var3 = 4;
               break;
            }
         case 10:
         case 11:
         case 12:
         case 13:
            if (1000 <= var0) {
               var2 = 1000;
               var3 = 3;
               break;
            }
         case 7:
         case 8:
         case 9:
            if (100 <= var0) {
               var2 = 100;
               var3 = 2;
               break;
            }
         case 4:
         case 5:
         case 6:
            if (10 <= var0) {
               var2 = 10;
               var3 = 1;
               break;
            }
         case 1:
         case 2:
         case 3:
            if (1 <= var0) {
               var2 = 1;
               var3 = 0;
               break;
            }
         case 0:
            var2 = 0;
            var3 = -1;
            break;
         default:
            var2 = 0;
            var3 = 0;
      }

      return (long)var2 << 32 | 4294967295L & var3;
   }

   private static boolean uint64_lte(long var0, long var2) {
      return var0 == var2 || var0 < var2 ^ var0 < 0L ^ var2 < 0L;
   }

   static boolean digitGen(DiyFp var0, DiyFp var1, DiyFp var2, FastDtoaBuilder var3, int var4) {
      assert var0.e() == var1.e() && var1.e() == var2.e();
      assert uint64_lte(var0.f() + 1L, var2.f() - 1L);
      assert -60 <= var1.e() && var1.e() <= -32;
      long var5 = 1L;
      DiyFp var7 = new DiyFp(var0.f() - var5, var0.e());
      DiyFp var8 = new DiyFp(var2.f() + var5, var2.e());
      DiyFp var9 = DiyFp.minus(var8, var7);
      DiyFp var10 = new DiyFp(1L << -var1.e(), var1.e());
      int var11 = (int)(var8.f() >>> -var10.e() & 4294967295L);
      long var12 = var8.f() & var10.f() - 1L;
      long var14 = biggestPowerTen(var11, 64 - -var10.e());
      int var16 = (int)(var14 >>> 32 & 4294967295L);
      int var17 = (int)(var14 & 4294967295L);

      int var18;
      for (var18 = var17 + 1; var18 > 0; var16 /= 10) {
         int var19 = var11 / var16;
         var3.append((char)(48 + var19));
         var11 %= var16;
         var18--;
         long var20 = ((long)var11 << -var10.e()) + var12;
         if (var20 < var9.f()) {
            var3.point = var3.end - var4 + var18;
            return roundWeed(var3, DiyFp.minus(var8, var1).f(), var9.f(), var20, (long)var16 << -var10.e(), var5);
         }
      }

      do {
         var12 *= 5L;
         var5 *= 5L;
         var9.setF(var9.f() * 5L);
         var9.setE(var9.e() + 1);
         var10.setF(var10.f() >>> 1);
         var10.setE(var10.e() + 1);
         int var23 = (int)(var12 >>> -var10.e() & 4294967295L);
         var3.append((char)(48 + var23));
         var12 &= var10.f() - 1L;
         var18--;
      } while (var12 >= var9.f());

      var3.point = var3.end - var4 + var18;
      return roundWeed(var3, DiyFp.minus(var8, var1).f() * var5, var9.f(), var12, var10.f(), var5);
   }

   static boolean grisu3(double var0, FastDtoaBuilder var2) {
      long var3 = Double.doubleToLongBits(var0);
      DiyFp var5 = DoubleHelper.asNormalizedDiyFp(var3);
      DiyFp var6 = new DiyFp();
      DiyFp var7 = new DiyFp();
      DoubleHelper.normalizedBoundaries(var3, var6, var7);
      assert var7.e() == var5.e();
      DiyFp var8 = new DiyFp();
      int var9 = CachedPowers.getCachedPower(var5.e() + 64, -60, -32, var8);
      assert -60 <= var5.e() + var8.e() + 64 && -32 >= var5.e() + var8.e() + 64;
      DiyFp var10 = DiyFp.times(var5, var8);
      assert var10.e() == var7.e() + var8.e() + 64;
      DiyFp var11 = DiyFp.times(var6, var8);
      DiyFp var12 = DiyFp.times(var7, var8);
      return digitGen(var11, var10, var12, var2, var9);
   }

   public static boolean dtoa(double var0, FastDtoaBuilder var2) {
      assert var0 > 0.0;
      assert !Double.isNaN(var0);
      assert !Double.isInfinite(var0);
      return grisu3(var0, var2);
   }

   public static String numberToString(double var0) {
      FastDtoaBuilder var2 = new FastDtoaBuilder();
      return numberToString(var0, var2) ? var2.format() : null;
   }

   public static boolean numberToString(double var0, FastDtoaBuilder var2) {
      var2.reset();
      if (var0 < 0.0) {
         var2.append('-');
         var0 = -var0;
      }

      return dtoa(var0, var2);
   }
}
