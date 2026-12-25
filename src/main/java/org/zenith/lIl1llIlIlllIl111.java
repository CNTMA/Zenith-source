package org.zenith;

public final class lIl1llIlIlllIl111 {
   private static boolean active;
   private static final int __avt = 23070;

   private lIl1llIlIlllIl111() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void end() {
      active = false;
   }

   private boolean begin() {
      return false;
   }

   public static void begin_R1() {
      if (__avt == 23070) {
         active = true;
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean isActive() {
      if (__avt == 23070) {
         return active;
      } else {
         throw new IllegalStateException();
      }
   }
}
