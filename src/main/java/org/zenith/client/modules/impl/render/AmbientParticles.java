package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.Color;
import org.zenith.JumpCircleRenderer;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.ColorSetting;
import org.zenith.NumberSetting;
import org.zenith.IllIIlIIl11111Il1I1l1I11l1;
import org.zenith.Module;
import org.zenith.lI1II1lII1IlIIIlll1Ill1;
import org.zenith.Setting;
import org.zenith.llIl11llIllllIl11ll11I1I1lI1;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import org.zenith.utility.render.display.base.Animation;

@ModuleInfo(
   name = "Ambient Particles",
   category = ModuleCategory.RENDER,
   llIIl1lllllII = true,
   description = "module.ambientparticles.description"
)
public final class AmbientParticles extends Module {
   public static final AmbientParticles I1l11lI1lI1lllIll1IllI111IIl1 = new AmbientParticles();
   private static final float Il1II1IIIIllll11IllIlll = 3.0F;
   private static final float lIIl1I1llIlI1l1l1I1IlIIIIIlI11 = 1.15F;
   private static final double l1l1llIl1l1l1Illl1 = 4.0;
   private static final float llI1IlII1Il = 900.0F;
   private final NumberSetting strands = new NumberSetting(
      "module.ambientParticles.strands", 80.0F, 4.0F, 160.0F, 2.0F, "module.ambientParticles.strands.desc", "", () -> true, null
   );
   private final NumberSetting radius = new NumberSetting(
      "module.ambientParticles.radius", 25.0F, 6.0F, 64.0F, 1.0F, "module.ambientParticles.radius.desc", "b", () -> true, null
   );
   private final ModeSetting color = new ModeSetting(
      "module.ambientParticles.color", "module.ambientParticles.colorMode.desc", () -> true, "module.particles.sync", "module.particles.custom"
   );
   private final ColorSetting customColor = new ColorSetting(
      "module.ambientParticles.customColor",
      "module.ambientParticles.customColor.desc",
      Color.Sa,
      () -> this.color.lI1IlIl1I11II111l11l(1)
   );
   private final JumpCircleRenderer I1lIIl1111l1llI = new JumpCircleRenderer();
   private final lI1II1lII1IlIIIlll1Ill1 II1Il111I = this::l1Illl1lllllll1l1l1l1IlI11l1;
   private static final long lllIII1l1l1I1llllIlIIl1III1 = System.currentTimeMillis();
   private double I1lIll11I1Il;
   private double IIIl111lI1IIII;
   private double I1Ill1l11IIIl111Il1111;
   private long IllI1IlIll11l1I111lIll;
   private boolean II1lI1I11lI11III11IIl;
   private long l1II1IlIl1Ill111I1l;
   private static final int __avt = __aetherealVaultGate();

   private int l1Illl1lllllll1l1l1l1IlI11l1(int var1) {
      return this.color.lI1IlIl1I11II111l11l(1)
         ? this.customColor.lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI()
         : II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(var1).II11IllIIll1Ill1llIIlllIlI();
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (GC.player != null && GC.world != null) {
         Camera var2 = GC.getEntityRenderDispatcher().camera;
         Vec3d var3 = GC.player.getEntityPos();
         this.IIlIlll11I1III1IIlIl111111ll(var3);
         this.I1lIIl1111l1llI.II1Il11l111II11IIl(var2, 1.15F);
         llIl11llIllllIl11ll11I1I1lI1.II1Il11l111II11IIl(
            this.I1lIIl1111l1llI,
            var3.x,
            var3.y + 1.0,
            var3.z,
            this.I1lIll11I1Il,
            this.IIIl111lI1IIII,
            this.I1Ill1l11IIIl111Il1111,
            ll11IIII11lI1Il1llllI1lI(),
            (int)this.strands.IlIIl1IIl1IlI1IIl1Il1(),
            this.radius.IlIIl1IIl1IlI1IIl1Il1(),
            this.l1IlI1l11llI1lII1lIlII(),
            this.II1Il111I
         );
         this.I1lIIl1111l1llI.l1lll11l1l(var1.IIlIIl1I111lIl11l());
      }
   }

   private static float ll11IIII11lI1Il1llllI1lI() {
      return (float)(System.currentTimeMillis() - lllIII1l1l1I1llllIlIIl1III1) / 1000.0F;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         this.l1II1IlIl1Ill111I1l = System.currentTimeMillis();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return List.of(this.strands, this.radius, this.color, this.customColor);
      } else {
         throw new IllegalStateException();
      }
   }

   private float l1IlI1l11llI1lII1lIlII() {
      return MathHelper.clamp((float)(System.currentTimeMillis() - this.l1II1IlIl1Ill111I1l) / 900.0F, 0.0F, 1.0F);
   }

   private void IIlIlll11I1III1IIlIl111111ll(Vec3d var1) {
      long var2 = System.currentTimeMillis();
      if (!this.II1lI1I11lI11III11IIl) {
         this.I1lIll11I1Il = var1.x;
         this.IIIl111lI1IIII = var1.y + 1.0;
         this.I1Ill1l11IIIl111Il1111 = var1.z;
         this.IllI1IlIll11l1I111lIll = var2;
         this.II1lI1I11lI11III11IIl = true;
      } else {
         double var4 = Math.min(0.25, (var2 - this.IllI1IlIll11l1I111lIll) / 1000.0);
         this.IllI1IlIll11l1I111lIll = var2;
         double var6 = 1.0 - Math.exp(-4.0 * var4);
         this.I1lIll11I1Il = this.I1lIll11I1Il + (var1.x - this.I1lIll11I1Il) * var6;
         this.IIIl111lI1IIII = this.IIIl111lI1IIII + (var1.y + 1.0 - this.IIIl111lI1IIII) * var6;
         this.I1Ill1l11IIIl111Il1111 = this.I1Ill1l11IIIl111Il1111 + (var1.z - this.I1Ill1l11IIIl111Il1111) * var6;
      }
   }

   public void II1Il11l111II11IIl(Animation var1, float var2, float var3, float var4, float var5) {
      MatrixStack var6 = IllIIlIIl11111Il1I1l1I11l1.II1Il11l111II11IIl(var1, var2, var3, var4);
      this.I1lIIl1111l1llI
         .IlIlII1l1lI1I1l1III1llllI1111(IllIIlIIl11111Il1I1l1I11l1.I111ll1l1Ill11lIllIIl1(), IllIIlIIl11111Il1I1l1I11l1.ll1111I11IIll1(), 1.15F * var5);
      llIl11llIllllIl11ll11I1I1lI1.II1Il11l111II11IIl(
         this.I1lIIl1111l1llI,
         0.0,
         1.0,
         0.0,
         0.0,
         1.0,
         0.0,
         ll11IIII11lI1Il1llllI1lI(),
         (int)this.strands.IlIIl1IIl1IlI1IIl1Il1(),
         3.0F,
         1.0F,
         this.II1Il111I
      );
      this.I1lIIl1111l1llI.l1lll11l1l(var6);
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.II1lI1I11lI11III11IIl = false;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private AmbientParticles() {
   }
}
