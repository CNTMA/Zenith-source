package org.zenith;

public final class lllll1l1I11I1Il1111IIl1I111I {
   private static volatile float wF = 1.0F;
   private static final int __avt = __aetherealVaultGate();

   private lllll1l1I11I1Il1111IIl1I111I() {
   }

   public static float llIIl1111l() {
      if (__avt == 23070) {
         return wF;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void IllIl11l111Il11IlI1Il(float var0) {
      if (__avt == 23070) {
         if (Float.isFinite(var0) && var0 > 0.0F) {
            wF = var0;
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
