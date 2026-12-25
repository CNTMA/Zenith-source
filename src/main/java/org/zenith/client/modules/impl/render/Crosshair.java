package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.I111I1III11111IIIlIllll11ll;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1lI1lI11I11l1111;
import org.zenith.ButtonSetting;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.ColorSetting;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.Setting;
import org.zenith.RenderScreenEvent;
import org.zenith.ll1111llIII1IIIlll111II1I11;
import org.zenith.AttackEntityEvent;
import org.zenith.ModeSetting;
import org.zenith.lllll1l1IlIIIIIIIlIlII11;
import org.zenith.utility.render.display.base.Animation;

@ModuleInfo(name = "Crosshair", category = ModuleCategory.RENDER, description = "module.crosshair.description")
public final class Crosshair extends Module {
   public static final Crosshair cO = new Crosshair();
   private static final int cP = 0;
   private static final int cQ = 1;
   private static final int cR = 2;
   private static final int cS = 3;
   private static final int cT = 4;
   private static final float cU = 220.0F;
   private static final long cV = System.currentTimeMillis();
   private final I111I1III11111IIIlIllll11ll cW = new I111I1III11111IIIlIllll11ll("module.crosshair.canvas");
   private final ButtonSetting editor = new ButtonSetting("module.crosshair.editor", "w", this::lll11l1ll11I1I11I1III1l1l111);
   private final NumberSetting scale2 = new NumberSetting("module.crosshair.scale", 2.0F, 1.0F, 6.0F, 1.0F, "module.crosshair.scale.desc", "x");
   private final ModeSetting color = new ModeSetting(
      "module.crosshair.color", "module.crosshair.colorMode.desc", "module.crosshair.asDrawn", "module.particles.sync", "module.particles.custom"
   );
   private final ColorSetting customColor = new ColorSetting(
      "module.crosshair.customColor", "module.crosshair.customColor.desc", Color.Sa, () -> this.color.lI1IlIl1I11II111l11l(2)
   );
   private final ModeSetting animation = new ModeSetting(
      "module.crosshair.animation",
      "module.crosshair.animation.desc",
      "module.crosshair.animNone",
      "module.crosshair.animSpin",
      "module.crosshair.animPulse",
      "module.crosshair.animRecoil",
      "module.crosshair.animHit"
   );
   private final NumberSetting animationSpeed = new NumberSetting(
      "module.crosshair.animationSpeed", 1.0F, 0.2F, 3.0F, 0.1F, "module.crosshair.animationSpeed.desc", "x", () -> !this.animation.lI1IlIl1I11II111l11l(0), null
   );
   private long dd;
   private static final int __avt = __aetherealVaultGate();

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return List.of(this.editor, this.cW);
      } else {
         throw new IllegalStateException();
      }
   }

   private void lll11l1ll11I1I11I1III1l1l111() {
      II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getCrosshairEditor().open(this.cW.ll1I111l1l1lIllllIlI1l1(), this.l1I1l1I1llIII1I1lIlI1());
   }

   @EventTarget
   public void onAttackEntity(AttackEntityEvent var1) {
      if (var1.l1I1l11llIIlIIl111l1lllI1I() == AttackEntityEvent.II1Il11l111II11IIl.llII1111IIl1lIl1) {
         this.dd = System.currentTimeMillis();
      }
   }

   private int lI111Ill1I11l1I() {
      for (int var1 = 0; var1 < 5; var1++) {
         if (this.animation.lI1IlIl1I11II111l11l(var1)) {
            return var1;
         }
      }

      return 0;
   }

   private void lambda$new$0(lllll1l1IlIIIIIIIlIlII11 var1, LivingEntity var2, boolean var3, float var4, boolean var5, double var6) {
   }

   @EventTarget(0)
   public void onRenderScreen(RenderScreenEvent var1) {
      if (GC.player != null && GC.world != null) {
         if (GC.options.getPerspective() == Perspective.FIRST_PERSON) {
            ll1111llIII1IIIlll111II1I11 var2 = this.cW.ll1I111l1l1lIllllIlI1l1();
            if (!var2.isEmpty()) {
               Animation var3 = var1.II1IlI1l11I1llI11IllI1lI1l();
               float var4 = GC.getWindow().getScaledWidth() / 2.0F;
               float var5 = GC.getWindow().getScaledHeight() / 2.0F;
               float var6 = this.scale2.IlIIl1IIl1IlI1IIl1Il1();
               float var7 = this.animationSpeed.IlIIl1IIl1IlI1IIl1Il1();
               float var8 = (float)(System.currentTimeMillis() - cV) / 1000.0F;
               float var9 = 0.0F;
               float var10 = 1.0F;
               float var11 = 1.0F;
               switch (this.lI111Ill1I11l1I()) {
                  case 1:
                     var9 = var8 * 60.0F * var7;
                     break;
                  case 2:
                     var10 = 1.0F + 0.14F * MathHelper.sin(var8 * 3.0F * var7);
                     break;
                  case 3:
                     float var16 = MathHelper.clamp(GC.player.getAttackCooldownProgress(0.0F), 0.0F, 1.0F);
                     var10 = 1.0F + 0.45F * (1.0F - var16) * var7;
                     break;
                  case 4:
                     float var12 = (float)(System.currentTimeMillis() - this.dd) / (220.0F / var7);
                     float var13 = var12 >= 1.0F ? 0.0F : (1.0F - var12) * (1.0F - var12);
                     var10 = 1.0F + 0.5F * var13;
                     var11 = 1.0F + 0.8F * var13;
               }

               var3.pushMatrix();
               var3.getMatrices().translate(var4, var5);
               if (var9 != 0.0F) {
                  var3.getMatrices().rotate((float)Math.toRadians(var9));
               }

               if (var10 != 1.0F) {
                  var3.getMatrices().scale(var10, var10);
               }

               var3.beginRectBatch();
               float var17 = -15.0F * var6;

               for (int var18 = 0; var18 < 31; var18++) {
                  for (int var14 = 0; var14 < 31; var14++) {
                     int var15 = var2.Il11I1lI1llll1I1111ll(var14, var18);
                     if (var15 >>> 24 != 0) {
                        var3.drawRectBatched(var17 + var14 * var6, var17 + var18 * var6, var6, var6, this.Animation(var15, var11));
                     }
                  }
               }

               var3.flushRects();
               var3.popMatrix();
            }
         }
      }
   }

   private Color Animation(int var1, float var2) {
      int var3 = var1 >>> 24;
      int var4 = var1 >> 16 & 0xFF;
      int var5 = var1 >> 8 & 0xFF;
      int var6 = var1 & 0xFF;
      if (this.color.lI1IlIl1I11II111l11l(1)) {
         Color var7 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(0);
         var4 = var7.ll1Il1I111I1II11l1();
         var5 = var7.I11l1III1l11l1llII();
         var6 = var7.l111lIlll1l();
      } else if (this.color.lI1IlIl1I11II111l11l(2)) {
         Color var8 = this.customColor.lI11lIl11Il11111llll();
         var4 = var8.ll1Il1I111I1II11l1();
         var5 = var8.I11l1III1l11l1llII();
         var6 = var8.l111lIlll1l();
      }

      if (var2 != 1.0F) {
         var4 = Math.min(255, Math.round(var4 * var2));
         var5 = Math.min(255, Math.round(var5 * var2));
         var6 = Math.min(255, Math.round(var6 * var2));
      }

      return new Color(var4, var5, var6, var3);
   }

   private Crosshair() {
      this.cW.ll1I111l1l1lIllllIlI1l1().IllI1l1l1(I1lI1lI11I11l1111.l1lI1IIlI1lI1l11I11IlII111(0));
   }

   private List<Setting> l1I1l1I1llIII1I1lIlI1() {
      if (__avt == 23070) {
         return List.of(this.scale2, this.color, this.customColor, this.animation, this.animationSpeed);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
