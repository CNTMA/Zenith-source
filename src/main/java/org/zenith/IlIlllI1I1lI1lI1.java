package org.zenith;

import net.minecraft.client.render.Frustum;
import org.jetbrains.annotations.Nullable;

public final class IlIlllI1I1lI1lI1 {
   @Nullable
   private static volatile Frustum WJ;
   private static final int __avt = 23070;

   @Nullable
   public static Frustum Il11lIl1111lI() {
      if (__avt == 23070) {
         return WJ;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void II1Il11l111II11IIl(@Nullable Frustum var0) {
      if (__avt == 23070) {
         WJ = var0;
      } else {
         throw new IllegalStateException();
      }
   }

   private IlIlllI1I1lI1lI1() {
   }
}
