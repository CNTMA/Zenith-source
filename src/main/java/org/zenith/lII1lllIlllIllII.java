package org.zenith;

import net.minecraft.client.MinecraftClient;

public final class lII1lllIlllIllII {
   private static float O;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static float lIllII1llIlIIlll() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      float var0 = O;
      if (var0 <= 1.0F || var0 >= 179.0F) {
         var0 = ((Integer)MinecraftClient.getInstance().options.getFov().getValue()).floatValue();
      }

      return (float)Math.tan(Math.toRadians(var0) * 0.5);
   }

   private lII1lllIlllIllII() {
   }

   public static void lI1llIl1lllIl111Il11l(float var0) {
      if (__avt == 23070) {
         O = var0;
      } else {
         throw new IllegalStateException();
      }
   }
}
