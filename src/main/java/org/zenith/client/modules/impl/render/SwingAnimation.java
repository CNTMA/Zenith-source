package org.zenith.client.modules.impl.render;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.ModeSetting;
import org.zenith.client.modules.impl.combat.Aura;

@ModuleInfo(name = "SwingAnimation", category = ModuleCategory.RENDER, llIIl1lllllII = true, description = "module.swinganimation.description")
public final class SwingAnimation extends Module {
   public static final SwingAnimation ko = new SwingAnimation();
   private static final int kp = 0;
   private static final int kq = 1;
   private static final int kr = 2;
   private static final int ks = 3;
   private static final int kt = 4;
   private static final int ku = 5;
   private static final int kv = 6;
   private static final int kw = 7;
   private static final int kx = 8;
   public ModeSetting animationMode = new ModeSetting(
      "module.swingAnimation.animationMode",
      "module.swingAnimation.animationMode.desc",
      "module.swingAnimation.normal",
      "module.swingAnimation.first",
      "module.swingAnimation.second",
      "module.swingAnimation.third",
      "module.swingAnimation.fourth",
      "module.swingAnimation.fifth",
      "module.swingAnimation.sixth",
      "module.swingAnimation.orbit",
      "module.swingAnimation.recoil"
   );
   public final NumberSetting duration = new NumberSetting(
      "module.swingAnimation.duration", 2.0F, 1.0F, 5.0F, 0.5F, "module.swingAnimation.duration.desc", "x"
   );
   public final BooleanSetting onlyAura = new BooleanSetting("module.swingAnimation.onlyAura", "module.swingAnimation.onlyAura.desc", false);
   private static final int __avt = __aetherealVaultGate();

   private SwingAnimation() {
   }

   private static void II1Il11l111II11IIl(MatrixStack var0, int var1, float var2) {
      var0.translate(var1 * 0.56F, -0.52F - var2 * 0.6F, -0.72F);
   }

   public int I1ll1lllIII11l1(int var1) {
      if (__avt == 23070) {
         float var2 = this.duration.IlIIl1IIl1IlI1IIl1Il1();
         if (!Float.isFinite(var2)) {
            var2 = 2.0F;
         }

         return Math.max(1, (int)(var1 * MathHelper.clamp(var2, 1.0F, 5.0F)));
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean active() {
      if (__avt == 23070) {
         return !this.isEnabled()
            ? false
            : !this.onlyAura.isEnabled() || Aura.lIII11IlIIIlIIl1llllI11I.isEnabled() && Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11() != null;
      } else {
         throw new IllegalStateException();
      }
   }

   public void II1Il11l111II11IIl(MatrixStack var1, float var2, float var3, Arm var4) {
      int var5 = var4 == Arm.RIGHT ? 1 : -1;
      int var6 = MathHelper.clamp(this.animationMode.getIndex(), 0, 8);
      float var7 = MathHelper.clamp(var2, 0.0F, 1.0F);
      float var8 = MathHelper.sin(MathHelper.sqrt(var7) * (float) Math.PI);
      float var9 = MathHelper.sin(var7 * (float) Math.PI);
      if (var6 <= 6) {
         var1.translate(-var5 * 0.56F, 0.52F + var3 * 0.6F, 0.72F);
      }

      switch (var6) {
         case 1:
            if (var7 > 0.0F) {
               var1.translate(var5 * 0.56F, var3 * -0.2F - 0.5F, -0.7F);
               var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var5 * 45.0F));
               var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var8 * -85.0F));
               var1.translate(var5 * -0.1F, 0.28F, 0.2F);
               var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-85.0F));
            } else {
               II1Il11l111II11IIl(var1, var5, var3);
               l1I1IlllIlI(var1, var7, var5);
            }
            break;
         case 2:
            II1Il11l111II11IIl(var1, var5, 0.0F);
            var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(50.0F));
            var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var5 * -60.0F));
            var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var5 * (110.0F + 20.0F * var8)));
            break;
         case 3:
            II1Il11l111II11IIl(var1, var5, 0.0F);
            var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(50.0F));
            var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var5 * (-30.0F * (1.0F - var8) - 30.0F)));
            var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var5 * 110.0F));
            break;
         case 4:
            II1Il11l111II11IIl(var1, var5, 0.0F);
            var1.translate(var5 * 0.1F, -0.2F, -0.3F);
            var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-30.0F * var9 - 36.0F));
            var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var5 * 25.0F * var9));
            var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var5 * 12.0F));
            break;
         case 5:
            II1Il11l111II11IIl(var1, var5, 0.0F);
            var1.translate(0.0F, -0.2F, -0.4F);
            var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-120.0F * var8 - 3.0F));
            break;
         case 6:
            II1Il11l111II11IIl(var1, var5, var3);
            var1.translate(0.0F, 0.12F * var9, 0.0F);
            l1I1IlllIlI(var1, var7, var5);
            break;
         case 7:
            float var12 = MathHelper.sin(var7 * (float) Math.PI * 2.0F) * var9;
            float var13 = var9;
            II1Il11l111II11IIl(var1, var5, 0.0F, 0.2F, -0.1F, -0.16F * var12, 0.1F * var13, -0.12F * var13, -35.0F * var13, 55.0F * var12, -45.0F * var12);
            break;
         case 8:
            float var10 = var8;
            float var11 = MathHelper.sin(var7 * (float) Math.PI * 3.0F) * var9 * (1.0F - var7);
            II1Il11l111II11IIl(
               var1, var5, 0.0F, -0.1F, 0.05F, -0.05F * var10, 0.06F * var10, -0.22F * var10, -65.0F * var10 + 12.0F * var11, 10.0F * var11, 15.0F * var10
            );
            break;
         default:
            II1Il11l111II11IIl(var1, var5, 0.0F);
            l1I1IlllIlI(var1, var7, var5);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void II1Il11l111II11IIl(
      MatrixStack var0, int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      var0.translate(var1 * var2, var3, var4);
      var0.translate(var1 * var5, var6, var7);
      var0.multiply(
         new Quaternionf().rotationXYZ(var8 * (float) (Math.PI / 180.0), var1 * var9 * (float) (Math.PI / 180.0), var1 * var10 * (float) (Math.PI / 180.0))
      );
      var0.translate(-var1 * var2, -var3, -var4);
   }

   private static void l1I1IlllIlI(MatrixStack var0, float var1, int var2) {
      float var3 = MathHelper.sin(var1 * var1 * (float) Math.PI);
      float var4 = MathHelper.sin(MathHelper.sqrt(var1) * (float) Math.PI);
      var0.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var2 * (45.0F - var3 * 20.0F)));
      var0.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var2 * var4 * -20.0F));
      var0.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var4 * -80.0F));
      var0.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var2 * -45.0F));
   }
}
