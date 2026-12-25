package org.zenith.utility.render.display.base;

import lombok.Generated;
import net.minecraft.client.util.math.Vector2f;
import org.zenith.Globals;

public final class I1lIIII1III1lIlIl1l implements Globals {
   private static final int __avt = 23070;

   public static boolean l1I1IlllIlI(double var0, double var2, double var4, double var6, int var8, int var9) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var8 >= var0 && var8 < var0 + var4 && var9 >= var2 && var9 < var2 + var6;
      }
   }

   public static Vector2f ll1l1II1ll1lI1Il(double var0) {
      return new Vector2f((float)(GC.mouse.getX() / var0), (float)(GC.mouse.getY() / var0));
   }

   public static boolean l1I1IlllIlI(double var0, double var2, double var4, double var6, double var8, double var10) {
      return var8 >= var0 && var8 < var0 + var4 && var10 >= var2 && var10 < var2 + var6;
   }

   public static boolean II1Il11l111II11IIl(double var0, double var2, double var4, double var6, Animation var8) {
      if (__avt == 23070) {
         return l1I1IlllIlI(var0, var2, var4, var6, var8.getMouseX(), var8.getMouseY());
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   private I1lIIII1III1lIlIl1l() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
