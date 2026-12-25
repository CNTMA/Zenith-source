package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Arrays;
import java.util.function.Supplier;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IIl1111llIIIl1lII1lIlI;
import org.zenith.ListSetting;
import org.zenith.GroupSetting;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.Render2DEvent;
import org.zenith.ModeSetting;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "ElytraBooster", category = ModuleCategory.MOVEMENT, description = "module.elytrabooster.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class ElytraBooster extends Module {
   public static final ElytraBooster lIIllII1l1I1IlI11II1l1I1IllIII = new ElytraBooster();
   private static final int IIlIIIII1l1Ill11II1 = 30;
   private static final int lI1l1IIl1lllIlI1III1III = 56;
   private static final int lI1IIllll1111lI11111lII1Il1I11 = 25;
   private static final float[] IIllll11ll1IIl1lll11 = new float[]{1.67F, 1.68F, 1.69F, 1.72F, 1.72F, 1.73F, 1.74F, 1.75F, 1.76F};
   private static final float[] I1I11l1lII1IIl1I = new float[]{1.72F, 1.72F, 1.72F, 1.72F, 1.72F, 1.73F, 1.74F, 1.76F, 1.8F};
   private static final float[] l1I11IlI11I1lIlIIlllII1IlIIII = new float[]{1.6F, 1.63F, 1.66F, 1.71F, 1.73F, 1.81F, 1.81F, 1.81F, 1.81F};
   private static final float[] II111I1111III1l11IlII1IlI = new float[]{1.6F, 1.62F, 1.6F, 1.62F, 1.64F, 1.68F, 1.75F, 1.9F, 2.16F};
   private final BooleanSetting acceleration = new BooleanSetting("module.elytraBooster.acceleration", "module.elytraBooster.acceleration.desc", true);
   private final ModeSetting mode = new ModeSetting(
      "module.elytraBooster.mode",
      "module.elytraBooster.mode.desc",
      this.acceleration::isEnabled,
      "module.elytraBooster.mode.reallyWorld",
      "module.elytraBooster.mode.bravo",
      "module.elytraBooster.mode.bravoGrief",
      "module.elytraBooster.mode.lightningGrim",
      "module.elytraBooster.mode.custom"
   );
   private final ModeSetting.II1Il11l111II11IIl l1IIll1IlI = this.mode.getValues().get(0);
   private final ModeSetting.II1Il11l111II11IIl II11111Illl111III11l1l1Il = this.mode.getValues().get(1);
   private final ModeSetting.II1Il11l111II11IIl I1lI11IIlIIllIl1II1Il1 = this.mode.getValues().get(2);
   private final ModeSetting.II1Il11l111II11IIl ll1I1IlllIlII = this.mode.getValues().get(3);
   private final ModeSetting.II1Il11l111II11IIl IIlII1IlIIlIl1111III1III1I1I = this.mode.getValues().get(4);
   private final NumberSetting lightningGrimMaxVelocity = new NumberSetting(
      "module.elytraBooster.lightningGrimMaxVelocity",
      1.67F,
      0.1F,
      3.0F,
      0.01F,
      "module.elytraBooster.lightningGrimMaxVelocity.desc",
      "",
      () -> this.acceleration.isEnabled() && this.ll1I1IlllIlII.isSelected()
   );
   private final NumberSetting[] IIll111l1II1l1ll1l = II1Il11l111II11IIl(
      "module.elytraBooster.slider.xz", 9, 1.52F, () -> this.acceleration.isEnabled() && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
   );
   private final NumberSetting[] llIl1IllI1IIlI1l1l11 = II1Il11l111II11IIl(
      "module.elytraBooster.slider.y",
      11,
      1.51F,
      () -> this.acceleration.isEnabled() && this.IIlII1IlIIlIl1111III1III1I1I.isSelected() && !this.individualY.isEnabled()
   );
   private final NumberSetting[] l1Ill1IIlI1l1Il1llll = l1I1IlllIlI(
      "module.elytraBooster.slider.individualY",
      () -> this.acceleration.isEnabled()
         && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
         && this.individualY.isEnabled()
         && !this.customAcceleration.isEnabled()
   );
   private final NumberSetting[] I1llllIl1I = l1I1IlllIlI(
      "module.elytraBooster.slider.accelerationStart",
      () -> this.acceleration.isEnabled()
         && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
         && this.individualY.isEnabled()
         && this.customAcceleration.isEnabled()
   );
   private final NumberSetting[] l1Il1l1IIlllIIIlllII111I = l1I1IlllIlI(
      "module.elytraBooster.slider.accelerationFurther",
      () -> this.acceleration.isEnabled()
         && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
         && this.individualY.isEnabled()
         && this.customAcceleration.isEnabled()
   );
   private final GroupSetting xz = new GroupSetting(
      "module.elytraBooster.window.xz", () -> this.acceleration.isEnabled() && this.IIlII1IlIIlIl1111III1III1I1I.isSelected(), this.IIll111l1II1l1ll1l
   );
   private final BooleanSetting individualY = new BooleanSetting(
      "module.elytraBooster.individualY",
      "module.elytraBooster.individualY.desc",
      false,
      () -> this.acceleration.isEnabled() && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
   );
   private final GroupSetting windowY = new GroupSetting(
      "module.elytraBooster.window.y",
      () -> this.acceleration.isEnabled() && this.IIlII1IlIIlIl1111III1III1I1I.isSelected() && !this.individualY.isEnabled(),
      this.llIl1IllI1IIlI1l1l11
   );
   private final BooleanSetting customAcceleration = new BooleanSetting(
      "module.elytraBooster.customAcceleration",
      "module.elytraBooster.customAcceleration.desc",
      false,
      () -> this.acceleration.isEnabled() && this.IIlII1IlIIlIl1111III1III1I1I.isSelected() && this.individualY.isEnabled()
   );
   private final GroupSetting individualY = new GroupSetting(
      "module.elytraBooster.window.individualY",
      () -> this.acceleration.isEnabled()
         && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
         && this.individualY.isEnabled()
         && !this.customAcceleration.isEnabled(),
      Arrays.copyOfRange(this.l1Ill1IIlI1l1Il1llll, 0, 25)
   );
   private final GroupSetting individualYContinuation = new GroupSetting(
      "module.elytraBooster.window.individualYContinuation",
      () -> this.acceleration.isEnabled()
         && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
         && this.individualY.isEnabled()
         && !this.customAcceleration.isEnabled(),
      Arrays.copyOfRange(this.l1Ill1IIlI1l1Il1llll, 25, 50)
   );
   private final GroupSetting individualYContinuationSecond = new GroupSetting(
      "module.elytraBooster.window.individualYContinuationSecond",
      () -> this.acceleration.isEnabled()
         && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
         && this.individualY.isEnabled()
         && !this.customAcceleration.isEnabled(),
      Arrays.copyOfRange(this.l1Ill1IIlI1l1Il1llll, 50, 56)
   );
   private final GroupSetting accelerationStart = new GroupSetting(
      "module.elytraBooster.window.accelerationStart",
      () -> this.acceleration.isEnabled()
         && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
         && this.individualY.isEnabled()
         && this.customAcceleration.isEnabled(),
      Arrays.copyOfRange(this.I1llllIl1I, 0, 25)
   );
   private final GroupSetting accelerationStartContinuation = new GroupSetting(
      "module.elytraBooster.window.accelerationStartContinuation",
      () -> this.acceleration.isEnabled()
         && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
         && this.individualY.isEnabled()
         && this.customAcceleration.isEnabled(),
      Arrays.copyOfRange(this.I1llllIl1I, 25, 50)
   );
   private final GroupSetting accelerationStartContinuationSecond = new GroupSetting(
      "module.elytraBooster.window.accelerationStartContinuationSecond",
      () -> this.acceleration.isEnabled()
         && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
         && this.individualY.isEnabled()
         && this.customAcceleration.isEnabled(),
      Arrays.copyOfRange(this.I1llllIl1I, 50, 56)
   );
   private final GroupSetting accelerationFurther = new GroupSetting(
      "module.elytraBooster.window.accelerationFurther",
      () -> this.acceleration.isEnabled()
         && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
         && this.individualY.isEnabled()
         && this.customAcceleration.isEnabled(),
      Arrays.copyOfRange(this.l1Il1l1IIlllIIIlllII111I, 0, 25)
   );
   private final GroupSetting accelerationFurtherContinuation = new GroupSetting(
      "module.elytraBooster.window.accelerationFurtherContinuation",
      () -> this.acceleration.isEnabled()
         && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
         && this.individualY.isEnabled()
         && this.customAcceleration.isEnabled(),
      Arrays.copyOfRange(this.l1Il1l1IIlllIIIlllII111I, 25, 50)
   );
   private final GroupSetting accelerationFurtherContinuationSecond = new GroupSetting(
      "module.elytraBooster.window.accelerationFurtherContinuationSecond",
      () -> this.acceleration.isEnabled()
         && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
         && this.individualY.isEnabled()
         && this.customAcceleration.isEnabled(),
      Arrays.copyOfRange(this.l1Il1l1IIlllIIIlllII111I, 50, 56)
   );
   private final ListSetting render = new ListSetting("module.elytraBooster.render", "module.elytraBooster.render.desc");
   private final ListSetting.II1Il11l111II11IIl l11IlI1lIIIIllI11lIllIll = new ListSetting.II1Il11l111II11IIl(
      this.render, "module.elytraBooster.renderAngles", false
   );
   private int l1llIII1ll11lI1llIlIllllI1Il;
   private static final int __avt = __aetherealVaultGate();

   public boolean lI111ll1llIIlI11lllI() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.isEnabled() && this.acceleration.isEnabled() && GC.player != null && GC.player.isGliding();
      }
   }

   public Vec3d II1Il11l111II11IIl(Vec3d var1, Vec3d var2, Vec3d var3, Vec3d var4) {
      return var2;
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      if (GC.player != null
         && GC.world != null
         && !GC.getDebugHud().shouldShowDebugHud()
         && this.IIlII1IlIIlIl1111III1III1I1I.isSelected()
         && this.l11IlI1lIIIIllI11lIllIll.isEnabled()) {
         String var2 = "Pitch: " + (int)GC.player.getPitch();
         int var3 = (GC.getWindow().getScaledWidth() - GC.textRenderer.getWidth(var2)) / 2;
         int var4 = GC.getWindow().getScaledHeight() / 2 + 25;
         var1.l1llII1IIlIlIIlI1().drawText(GC.textRenderer, var2, var3, var4, -1, true);
      }
   }

   private ElytraBooster() {
      this.render.setVisible(this.IIlII1IlIIlIl1111III1III1I1I::isSelected);
      IIl1111llIIIl1lII1lIlI.I1I1llllIIIl1.II1Il11l111II11IIl(0, var1 -> {
         if (this.lI111ll1llIIlI11lllI()) {
            if (this.II1Il11l111II11IIl(var1.I11II111l11I1II11l, var1.lI1lII1IlII11IIlllI1111lI1Illl, var1.l1I11l1I1l1)) {
               var1.I1IllI1II1l11lI1IlIII1 = var1.l1I11l1I1l1;
            } else {
               var1.I1IllI1II1l11lI1IlIII1 = this.I1l11IIlIIIll1l1lI1II(var1.l1I11l1I1l1, var1.III1Ill111I1lIllll1I);
            }
         }
      });
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static NumberSetting[] l1I1IlllIlI(String var0, Supplier<Boolean> var1) {
      NumberSetting[] var2 = new NumberSetting[56];

      for (int var3 = 0; var3 < 56; var3++) {
         float var4 = 1.5F + var3 / 55.0F * 0.11F;
         var2[var3] = new NumberSetting(var0 + "." + var3, var4, 1.5F, 3.0F, 0.01F, var1);
      }

      return var2;
   }

   private float IlllI1l1llII1II1II1llllII1I1l(float var1) {
      float var2 = Math.abs(var1);
      if (var2 >= 37.0F && var2 <= 38.0F) {
         return 2.03F;
      } else if (var2 >= 25.0F && var2 <= 30.0F) {
         return 2.0F;
      } else if (var2 >= 35.0F && var2 <= 45.0F) {
         return 1.99F;
      } else if (var2 >= 40.0F && var2 <= 50.0F) {
         return 1.97F;
      } else if (var2 >= 50.0F && var2 <= 60.0F) {
         return 1.96F;
      } else if (var2 >= 51.0F && var2 <= 61.0F) {
         return 1.85F;
      } else {
         return var2 >= 52.0F && var2 <= 65.0F ? 1.8F : 1.59F;
      }
   }

   public boolean II1Il11l111II11IIl(int var1, int var2, Vec3d var3) {
      if (__avt == 23070) {
         this.l1llIII1ll11lI1llIlIllllI1Il = var1;
         return false;
      } else {
         throw new IllegalStateException();
      }
   }

   private float IllI1l1l1(float var1, boolean var2) {
      int var3 = MathHelper.clamp(Math.round(KeyEvent(var1)), 0, 55);
      return !this.customAcceleration.isEnabled()
         ? this.l1Ill1IIlI1l1Il1llll[var3].IlIIl1IIl1IlI1IIl1Il1()
         : (var2 ? this.I1llllIl1I[var3] : this.l1Il1l1IIlllIIIlllII111I[var3]).IlIIl1IIl1IlI1IIl1Il1();
   }

   private static boolean IIl1IlII1III1IIl1IIl(float var0, float var1, float var2) {
      return var0 >= var1 && var0 <= var2;
   }

   private static float I111lIlIIll1III1IIII1(float var0) {
      float var1 = KeyEvent(var0);
      return var1 > 45.0F ? 90.0F - var1 : var1;
   }

   public Vec3d I1l11IIlIIIll1l1lI1II(Vec3d var1, Vec3d var2) {
      ClientPlayerEntity var3 = GC.player;
      if (var3 != null && var2 != null) {
         float var4 = MathHelper.wrapDegrees(var3.getYaw());
         float var5 = var3.getPitch();
         Vec3d var6 = var2.normalize();
         if (var6.lengthSquared() > 0.0) {
            var4 = (float)Math.toDegrees(Math.atan2(-var6.x, var6.z));
            var5 = (float)(-Math.toDegrees(Math.asin(MathHelper.clamp(var6.y, -1.0, 1.0))));
         }

         float var7;
         float var8;
         if (this.ll1I1IlllIlII.isSelected()) {
            var7 = this.lightningGrimMaxVelocity.IlIIl1IIl1IlI1IIl1Il1();
            var8 = var7;
         } else if (this.IIlII1IlIIlIl1111III1III1I1I.isSelected()) {
            boolean var9 = this.customAcceleration.isEnabled() && this.l1llIII1ll11lI1llIlIllllI1Il < 30;
            var7 = this.II1Il11l111II11IIl(var4, this.IIll111l1II1l1ll1l);
            var8 = this.individualY.isEnabled() ? this.IllI1l1l1(var5, var9) : this.II1Il11l111II11IIl(var5, this.llIl1IllI1IIlI1l1l11);
            var7 = Math.max(var7, var8);
         } else if (this.II11111Illl111III11l1l1Il.isSelected()) {
            var7 = this.I111IIll11l(var5, var4);
            var8 = this.IlllI1l1llII1II1II1llllII1I1l(var5);
         } else if (this.I1lI11IIlIIllIl1II1Il1.isSelected()) {
            var7 = l1lll11l1l(IIllll11ll1IIl1lll11, var4);
            var8 = l1lll11l1l(I1I11l1lII1IIl1I, var5);
         } else {
            if (!this.l1IIll1IlI.isSelected()) {
               return var1;
            }

            var7 = l1lll11l1l(l1I11IlI11I1lIlIIlllII1IlIIII, var4);
            var8 = l1lll11l1l(II111I1111III1l11IlII1IlI, var5);
            var7 = Math.max(var7, var8);
         }

         return var1.add(
            var2.x * 0.1 + (var2.x * var7 - var1.x) * 0.5, var2.y * 0.1 + (var2.y * var8 - var1.y) * 0.5, var2.z * 0.1 + (var2.z * var7 - var1.z) * 0.5
         );
      } else {
         return var1;
      }
   }

   public Vec3d l1I1lI1I11(Vec3d var1) {
      return var1;
   }

   private float II1Il11l111II11IIl(float var1, NumberSetting[] var2) {
      int var3 = MathHelper.clamp((int)(I111lIlIIll1III1IIII1(var1) / 5.0F), 0, var2.length - 1);
      return var2[var3].IlIIl1IIl1IlI1IIl1Il1();
   }

   private float I111IIll11l(float var1, float var2) {
      float var3 = Math.abs(var1);
      float var4 = Math.abs(MathHelper.wrapDegrees(var2) % 90.0F);
      float var5;
      if (var3 >= 38.0F && var3 <= 52.0F) {
         var5 = 2.0F;
      } else if (var3 >= 32.0F && var3 <= 58.0F) {
         var5 = 1.96F;
      } else if (var3 >= 28.0F && var3 <= 62.0F) {
         var5 = 1.95F;
      } else if (IIl1IlII1III1IIl1IIl(var4, 29.0F, 61.0F) || IIl1IlII1III1IIl1IIl(var3, 29.0F, 61.0F)) {
         var5 = 1.963F;
      } else if (IIl1IlII1III1IIl1IIl(var4, 28.0F, 60.0F) || IIl1IlII1III1IIl1IIl(var3, 28.0F, 60.0F)) {
         var5 = 1.954F;
      } else if (IIl1IlII1III1IIl1IIl(var4, 26.0F, 64.0F) || IIl1IlII1III1IIl1IIl(var3, 26.0F, 64.0F)) {
         var5 = 1.874F;
      } else if (IIl1IlII1III1IIl1IIl(var4, 24.0F, 66.0F) || IIl1IlII1III1IIl1IIl(var3, 24.0F, 66.0F)) {
         var5 = 1.75F;
      } else if (IIl1IlII1III1IIl1IIl(var4, 15.0F, 75.0F) || IIl1IlII1III1IIl1IIl(var3, 15.0F, 75.0F)) {
         var5 = 1.75F;
      } else if (IIl1IlII1III1IIl1IIl(var4, 13.0F, 77.0F) || IIl1IlII1III1IIl1IIl(var3, 13.0F, 77.0F)) {
         var5 = 1.75F;
      } else if (IIl1IlII1III1IIl1IIl(var4, 12.0F, 78.0F) || IIl1IlII1III1IIl1IIl(var3, 12.0F, 78.0F)) {
         var5 = 1.75F;
      } else if (IIl1IlII1III1IIl1IIl(var4, 8.0F, 82.0F) || IIl1IlII1III1IIl1IIl(var3, 11.0F, 79.0F)) {
         var5 = 1.75F;
      } else if (!IIl1IlII1III1IIl1IIl(var4, 5.0F, 85.0F) && !IIl1IlII1III1IIl1IIl(var3, 8.0F, 82.0F)) {
         var5 = !(var4 <= 90.0F) && !(var3 <= 90.0F) ? 1.66F : 1.67F;
      } else {
         var5 = 1.67F;
      }

      return var1 > 15.0F ? var5 - 0.068F : var5;
   }

   private static float l1lll11l1l(float[] var0, float var1) {
      int var2 = MathHelper.clamp((int)(I111lIlIIll1III1IIII1(var1) / 5.0F), 0, var0.length - 1);
      return var0[var2];
   }

   private static float KeyEvent(float var0) {
      float var1 = Math.abs(var0);
      return var1 > 90.0F ? 180.0F - var1 : var1;
   }

   private static NumberSetting[] II1Il11l111II11IIl(String var0, int var1, float var2, Supplier<Boolean> var3) {
      NumberSetting[] var4 = new NumberSetting[var1];

      for (int var5 = 0; var5 < var1; var5++) {
         var4[var5] = new NumberSetting(var0 + "." + var5 * 5 + "-" + (var5 + 1) * 5, var2 + var5 * 0.01F, 1.5F, 3.0F, 0.01F, var3);
      }

      return var4;
   }
}
