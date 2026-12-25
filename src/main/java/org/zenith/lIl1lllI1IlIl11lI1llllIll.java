package org.zenith;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

public final class lIl1lllI1IlIl11lI1llllIll {
   private static final int __avt = 23070;

   public static MatrixStack IllI1l1l1(
      org.zenith.utility.render.display.base.Animation var0, float var1, float var2, float var3, float var4, float var5
   ) {
      if (__avt == 23070) {
         MatrixStack var6 = l11llIIll11l11I1IIllIll1.l1I1IlllIlI(var0.getMatrices());
         var6.translate(var1, var2, 50.0F);
         var6.scale(var3, -var3, var3 * 0.4F);
         var6.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var4));
         var6.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var5));
         return var6;
      } else {
         throw new IllegalStateException();
      }
   }

   private lIl1lllI1IlIl11lI1llllIll() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
