package org.zenith;

import net.minecraft.client.render.VertexConsumerProvider.Immediate;

public final class lI11l1I1l11 {
   public static boolean enabled = true;
   private static Immediate Tf;
   private static int Il1ll1Ill11I111;
   private static boolean Tg;
   private static boolean Th;
   private static boolean Ti;
   private static boolean I1l1IllIIl11l1II1l11II;
   private static final int __avt = __aetherealVaultGate();

   public static void end() {
      if (Il1ll1Ill11I111 != 0) {
         Il1ll1Ill11I111--;
         if (Il1ll1Ill11I111 <= 0) {
            Ill1llIlIII11IlIIl1IlIl11Il1();
            l1l1IlI11lI1lI();
            Tf = null;
            Il1III11llIlIlIl1l1IlI1IIlI.flush();
         }
      }
   }

   public static void Ill1llIlIII11IlIIl1IlIl11Il1() {
      if (Tg && !I1l1IllIIl11l1II1l11II && Tf != null) {
         I1l1IllIIl11l1II1l11II = true;

         try {
            Tf.draw();
         } finally {
            Tg = false;
            I1l1IllIIl11l1II1l11II = false;
         }

         l1l1IlI11lI1lI();
      }
   }

   public static void begin() {
      if (__avt == 23070) {
         if (enabled) {
            Il1ll1Ill11I111++;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean isActive() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return enabled && Il1ll1Ill11I111 > 0 && !I1l1IllIIl11l1II1l11II;
      }
   }

   public static void I11IlIIIIlIIlll1IIllIl1() {
      Tg = true;
   }

   private lI11l1I1l11() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void l1l1IlI11lI1lI() {
      if (Ti) {
         Ti = false;
      }
   }

   public static void II1Il11l111II11IIl(Immediate var0, boolean var1) {
      if (var0 != Tf) {
         Ill1llIlIII11IlIIl1IlIl11Il1();
         Tf = var0;
      }

      if (Tg && var1 != Th) {
         Ill1llIlIII11IlIIl1IlIl11Il1();
      }

      if (var1 != Ti) {
         if (var1) {
         }

         Ti = var1;
      }

      Th = var1;
   }
}
