package org.zenith;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.util.Util;
import net.minecraft.util.Util.OperatingSystem;

public final class I1111lII1IIl1Il1I1lIIIlI11llI {
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static boolean IIIl1lIl1I1111llIlI1IIlIlI(int var0, int var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Window var2 = MinecraftClient.getInstance().getWindow();
      return InputUtil.isKeyPressed(var2, var0) || InputUtil.isKeyPressed(var2, var1);
   }

   private I1111lII1IIl1Il1I1lIIIlI11llI() {
   }

   public static boolean lI1Illl111II11111lllllII1Il1l() {
      return IIIl1lIl1I1111llIlI1IIlIlI(342, 346);
   }

   public static boolean II1lIlI1Il() {
      return IIIl1lIl1I1111llIlI1IIlIlI(340, 344);
   }

   public static boolean llIlIlllII1llIlII11lll1II1llI1() {
      if (__avt == 23070) {
         return Util.getOperatingSystem() == OperatingSystem.OSX ? IIIl1lIl1I1111llIlI1IIlIlI(343, 347) : IIIl1lIl1I1111llIlI1IIlIlI(341, 345);
      } else {
         throw new IllegalStateException();
      }
   }
}
