package org.zenith;

import java.util.HashMap;
import java.util.Map;

public final class I1l1I11I1111l11IIl1II {
   private static final long llIllI1IlIl1lI1l1l111lI = 10000000000L;
   private static final long l111lII1llII1llIll = 5000000000L;
   private static final Map<Long, I1l1I11I1111l11IIl1II.II1Il11l111II11IIl> ll1l111IIl11IIlIll11lI111III = new HashMap<>();
   private static long lastPrune;
   private static final int __avt = __aetherealVaultGate();

   private I1l1I11I1111l11IIl1II() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void lllllll1II111IlII1(long var0) {
      if (var0 - lastPrune >= 5000000000L) {
         lastPrune = var0;
         ll1l111IIl11IIlIll11lI111III.entrySet().removeIf(var2 -> var0 - var2.getValue().lll11llll1l > 10000000000L);
      }
   }

   public static I1l1I11I1111l11IIl1II.II1Il11l111II11IIl II1Il11l111II11IIl(int var0, WardrobeItem var1, boolean var2) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl(var0, var1.RotationManager(), var2);
      } else {
         throw new IllegalStateException();
      }
   }

   public static I1l1I11I1111l11IIl1II.II1Il11l111II11IIl II1Il11l111II11IIl(int var0, String var1, boolean var2) {
      if (__avt == 23070) {
         long var3 = System.nanoTime();
         lllllll1II111IlII1(var3);
         long var5 = (long)var0 << 32 ^ var1.hashCode() & 4294967295L ^ (var2 ? 6510615553911029760L : 0L);
         I1l1I11I1111l11IIl1II.II1Il11l111II11IIl var7 = ll1l111IIl11IIlIll11lI111III.computeIfAbsent(
            var5, var0x -> new I1l1I11I1111l11IIl1II.II1Il11l111II11IIl()
         );
         var7.lll11llll1l = var3;
         return var7;
      } else {
         throw new IllegalStateException();
      }
   }

   public static void clear() {
      ll1l111IIl11IIlIll11lI111III.clear();
   }

   public static final class II1Il11l111II11IIl {
      public final lII1llI1Ill1lllIlll11ll11I1l l1l1IlII1lI11IIlII1llIIl1I1l = new lII1llI1Ill1lllIlll11ll11I1l();
      public final lIl1ll1IIIl11IIll1Il1lll1I1 l1IIIIlII1111IIIIllllI1IIlII = new lIl1ll1IIIl11IIll1Il1lll1I1();
      public final Il11I1III1l ll1III1I1l1III1IIlllI111l1lIlI = new Il11I1III1l();
      public float[] I1l1ll111ll11l111ll = new float[0];
      public float I111Il11IlIlllI1IlIIlIl;
      public long lll11llll1l;
      public long lastNanos;
      public float I1II1lIl1I1Il1 = Float.NaN;
      public float lIl1ll1IIIl1llIl;
      private static final int __avt = 23070;

      public float[] lllI1l1lllIl1l1(int var1) {
         if (__avt == 23070) {
            if (this.I1l1ll111ll11l111ll.length != var1) {
               this.I1l1ll111ll11l111ll = new float[var1];
            }

            return this.I1l1ll111ll11l111ll;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float lllI1l1lllIl1l1(long var1) {
         if (__avt == 23070) {
            float var3 = this.lastNanos == 0L ? 0.0F : (float)(var1 - this.lastNanos) / 1.0E9F;
            this.lastNanos = var1;
            return Math.max(0.0F, Math.min(var3, 0.25F));
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
