package org.zenith;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

public final class IllIIlIIl11111Il1I1l1I11l1 {
   public static final float LR = 18.0F;
   private static final int __avt = 23070;

   public static float ll1111I11IIll1() {
      return 0.0F;
   }

   public static MatrixStack II1Il11l111II11IIl(org.zenith.utility.render.display.base.Animation var0, float var1, float var2, float var3) {
      if (__avt == 23070) {
         MatrixStack var4 = l11llIIll11l11I1IIllIll1.l1I1IlllIlI(var0.getMatrices());
         var4.translate(var1, var2, 50.0F);
         var4.scale(var3, -var3, var3 * 0.4F);
         var4.multiply(RotationAxis.POSITIVE_X.rotationDegrees(18.0F));
         return var4;
      } else {
         throw new IllegalStateException();
      }
   }

   public static float I111ll1l1Ill11lIllIIl1() {
      if (__avt == 23070) {
         return -18.0F;
      } else {
         throw new IllegalStateException();
      }
   }

   private IllIIlIIl11111Il1I1l1I11l1() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
