package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.Render2DEvent;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.PlayerInputEvent;
import org.zenith.ll1lI1l111lllllI1;
import org.zenith.ll1ll1l11l1lllIIIIl1;
import org.zenith.Render3DEvent;
import org.zenith.base.font.Fonts;

@ModuleInfo(name = "FreeCam", description = "module.freecam.description", category = ModuleCategory.MISC)
public final class FreeCam extends Module {
   public static final FreeCam Il1II11llI1111llll = new FreeCam();
   private final NumberSetting speedSetting = new NumberSetting(
      "module.freeCam.speedSetting", 2.0F, 0.5F, 5.0F, 0.5F, "module.freeCam.speedSetting.desc", "x"
   );
   public Vec3d lIl11lIIIlI1lI1llll;
   public Vec3d IlIl11IIlIl;
   private static final int __avt = __aetherealVaultGate();

   private FreeCam() {
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         Camera var1 = GC.getEntityRenderDispatcher() == null ? null : GC.getEntityRenderDispatcher().camera;
         this.IlIl11IIlIl = this.lIl11lIIIlI1lI1llll = var1 != null && GC.world != null ? new Vec3d(var1.getCameraPos().toVector3f()) : null;
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      if (this.lIl11lIIIlI1lI1llll != null) {
         String var2 = lIlIIlI1IlllI11.round((float)this.lIl11lIIIlI1lI1llll.x)
            + "   "
            + lIlIIlI1IlllI11.round((float)this.lIl11lIIIlI1lI1llll.y)
            + "   "
            + lIlIIlI1IlllI11.round((float)this.lIl11lIIIlI1lI1llll.z);
         float var3 = Fonts.MEDIUM.getWidth(var2, 7.0F);
         var1.l1llII1IIlIlIIlI1()
            .drawText(
               Fonts.MEDIUM.getFont(7.0F),
               var2,
               GC.getWindow().getScaledWidth() / 2.0F - var3 / 2.0F,
               10.0F,
               II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getTextEnable().lI11lIl11Il11111llll()
            );
      }
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (this.lIl11lIIIlI1lI1llll == null) {
         Entity var2 = GC.getCameraEntity();
         if (var2 == null) {
            var1.IllIIll11lIIll1lIl111();
            return;
         }

         this.IlIl11IIlIl = this.lIl11lIIIlI1lI1llll = var2.getEyePos();
      }

      float var4 = this.speedSetting.IlIIl1IIl1IlI1IIl1Il1();
      double[] var3 = ll1ll1l11l1lllIIIIl1.lll11lIl1IlllI11lIlI1IlIlIIIIl(var4);
      this.IlIl11IIlIl = this.lIl11lIIIlI1lI1llll;
      this.lIl11lIIIlI1lI1llll = this.lIl11lIIIlI1lI1llll
         .add(var3[0], var1.Il1l11I1I1Il1lIl1lI1l().jump() ? var4 : (var1.Il1l11I1I1Il1lIl1lI1l().sneak() ? -var4 : 0.0), var3[1]);
      var1.IllIIll11lIIll1lIl111();
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
         GC.player.getBoundingBox().offset(lIlIIlI1IlllI11.StoreManager(GC.player).subtract(GC.player.getEntityPos())),
         Gy.MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(),
         1.0F
      );
   }

   public Vec3d IIll1llIllIl1() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.isEnabled() && this.lIl11lIIIlI1lI1llll != null ? this.lIl11lIIIlI1lI1llll : GC.getCameraEntity().getEyePos();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void II1Il11l111II11IIl(ll1lI1l111lllllI1 var1) {
      if (this.lIl11lIIIlI1lI1llll == null && var1.l111Illlll11I1IIIl() != null) {
         this.IlIl11IIlIl = this.lIl11lIIIlI1lI1llll = var1.l111Illlll11I1IIIl();
      }

      if (this.IlIl11IIlIl != null && this.lIl11lIIIlI1lI1llll != null) {
         var1.IllI1l1l1(lIlIIlI1IlllI11.Illll1l1l1Il(this.IlIl11IIlIl, this.lIl11lIIIlI1lI1llll));
         GC.options.setPerspective(Perspective.THIRD_PERSON_BACK);
      }
   }

   @Override
   public void onDisable() {
      GC.options.setPerspective(Perspective.FIRST_PERSON);
      super.onDisable();
   }
}
