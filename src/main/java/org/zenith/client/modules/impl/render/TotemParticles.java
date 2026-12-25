package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.zenith.Color;
import org.zenith.JumpCircleRenderer;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.ColorSetting;
import org.zenith.IlI11I1Il11;
import org.zenith.NumberSetting;
import org.zenith.IllIIlIIl11111Il1I1l1I11l1;
import org.zenith.Module;
import org.zenith.Setting;
import org.zenith.lIII1Il1l1I1l1111l1IllIl;
import org.zenith.ll1II1111l11l1IlI;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import org.zenith.utility.render.display.base.Animation;

@ModuleInfo(name = "Totem Particles", category = ModuleCategory.RENDER, llIIl1lllllII = true, description = "module.totemparticles.description")
public final class TotemParticles extends Module {
   public static final TotemParticles lC = new TotemParticles();
   private static final int lD = 35;
   private static final int lE = 8;
   private static final int lF = 3000;
   private static final float lG = 2.5F;
   private static final float lH = 0.5F;
   private static final float lI = 130.0F;
   private static final float lJ = 1.0F;
   private static final float lK = 1.8F;
   private static final float lL = 1.6F;
   private static final float lM = 1.0F;
   private final ModeSetting mode = new ModeSetting(
      "module.totemParticles.mode",
      "module.totemParticles.mode.desc",
      () -> true,
      "module.totemParticles.burst",
      "module.totemParticles.halo",
      "module.totemParticles.storm"
   );
   private final NumberSetting burstDensity = new NumberSetting(
      "module.totemParticles.burstDensity",
      70.0F,
      10.0F,
      160.0F,
      5.0F,
      "module.totemParticles.burstDensity.desc",
      "",
      () -> this.mode.lI1IlIl1I11II111l11l(0),
      null
   );
   private final NumberSetting burstScale = new NumberSetting(
      "module.totemParticles.burstScale", 0.9F, 0.3F, 2.5F, 0.05F, "module.totemParticles.burstScale.desc", "x", () -> this.mode.lI1IlIl1I11II111l11l(0), null
   );
   private final NumberSetting stormDensity = new NumberSetting(
      "module.totemParticles.stormDensity",
      90.0F,
      10.0F,
      160.0F,
      5.0F,
      "module.totemParticles.stormDensity.desc",
      "",
      () -> this.mode.lI1IlIl1I11II111l11l(2),
      null
   );
   private final NumberSetting stormScale = new NumberSetting(
      "module.totemParticles.stormScale", 1.0F, 0.3F, 2.5F, 0.05F, "module.totemParticles.stormScale.desc", "x", () -> this.mode.lI1IlIl1I11II111l11l(2), null
   );
   private final ModeSetting color = new ModeSetting(
      "module.totemParticles.color",
      "module.totemParticles.colorMode.desc",
      () -> true,
      "module.totemParticles.vanilla",
      "module.particles.sync",
      "module.particles.custom"
   );
   private final ColorSetting customColor = new ColorSetting(
      "module.totemParticles.customColor", "module.totemParticles.customColor.desc", Color.Sa, () -> this.color.lI1IlIl1I11II111l11l(2)
   );
   private final List<lIII1Il1l1I1l1111l1IllIl> lU = new ArrayList<>();
   private final JumpCircleRenderer lV = new JumpCircleRenderer();
   private long hh;
   private int hi;
   private lIII1Il1l1I1l1111l1IllIl hl;
   private long hm;
   private static final int __avt = __aetherealVaultGate();

   private int II1Il11l111II11IIl(lIII1Il1l1I1l1111l1IllIl var1) {
      if (this.color.lI1IlIl1I11II111l11l(2)) {
         return this.customColor.lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI();
      }

      if (this.color.lI1IlIl1I11II111l11l(1)) {
         return II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(var1.Ls).II11IllIIll1Ill1llIIlllIlI();
      }

      float var2 = 60.0F + JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, 0, 31) * 60.0F;
      return Color.CloudAvatarApi(var2 / 360.0F, 0.9F, 1.0F).II11IllIIll1Ill1llIIlllIlI();
   }

   private TotemParticles() {
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         this.lU.clear();
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(JumpCircleRenderer var1, lIII1Il1l1I1l1111l1IllIl var2, float var3, float var4) {
      if (!(var3 < 0.0F) && !(var3 >= 1.0F)) {
         var1.llllII1lIII1I1ll1lIIIl(Ill11II1IlIl1lIIlI1IlIIl(var2.Lp) * var4);
         int var5 = this.II1Il11l111II11IIl(var2);
         switch (var2.Lp) {
            case 1:
               ll1II1111l11l1IlI.l1I1IlllIlI(var1, var2, var3, var5, 1.0F, 130.0F);
               break;
            case 2:
               ll1II1111l11l1IlI.l1lll11l1l(var1, var2, var3, var5, this.stormScale.IlIIl1IIl1IlI1IIl1Il1(), this.stormDensity.IlIIl1IIl1IlI1IIl1Il1(), 1.6F);
               break;
            default:
               ll1II1111l11l1IlI.IllI1l1l1(var1, var2, var3, var5, this.burstScale.IlIIl1IIl1IlI1IIl1Il1(), this.burstDensity.IlIIl1IIl1IlI1IIl1Il1(), 2.5F);
         }
      }
   }

   public void IlIlII1l1lI1I1l1III1llllI1111(Entity var1) {
      if (var1 != null) {
         Box var2 = var1.getBoundingBox();
         Vec3d var3 = new Vec3d((var2.minX + var2.maxX) * 0.5, var2.minY, (var2.minZ + var2.maxZ) * 0.5);
         if (this.lU.size() >= 8) {
            this.lU.removeFirst();
         }

         this.lU
            .add(
               new lIII1Il1l1I1l1111l1IllIl(
                     this.IlI11lIIllI1IlIlIII111IIl11l(),
                     var3,
                     new Vec3d(0.0, 1.0, 0.0),
                     var1.getWidth(),
                     var1.getHeight(),
                     var2.minY,
                     3000,
                     this.hi += 53,
                     ++this.hh
                  )
                  .lI11II1lI11llI1I1lIIl(var1 instanceof LivingEntity var4 ? var4 : null)
            );
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.lU.clear();
   }

   private int IlI11lIIllI1IlIlIII111IIl11l() {
      for (int var1 = 0; var1 < 3; var1++) {
         if (this.mode.lI1IlIl1I11II111l11l(var1)) {
            return var1;
         }
      }

      return 0;
   }

   private static float Ill11II1IlIl1lIIlI1IlIIl(int var0) {
      return switch (var0) {
         case 1 -> 1.8F;
         case 2 -> 1.0F;
         default -> 0.5F;
      };
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (!this.lU.isEmpty()) {
         if (GC.player != null && GC.world != null) {
            long var2 = System.currentTimeMillis();
            this.lU.removeIf(var2x -> var2x.l11I11IIlIlI(var2));
            if (!this.lU.isEmpty()) {
               Camera var4 = GC.getEntityRenderDispatcher().camera;
               boolean var5 = false;

               for (lIII1Il1l1I1l1111l1IllIl var7 : this.lU) {
                  if (!var5) {
                     this.lV.II1Il11l111II11IIl(var4, Ill11II1IlIl1lIIlI1IlIIl(this.IlI11lIIllI1IlIlIII111IIl11l()));
                     var5 = true;
                  }

                  this.II1Il11l111II11IIl(this.lV, var7, var7.lII1l1l11IllII1lIllIIlIlIIl111(var2), 1.0F);
               }

               if (var5) {
                  this.lV.l1lll11l1l(var1.IIlIIl1I111lIl11l());
               }
            }
         } else {
            this.lU.clear();
         }
      }
   }

   @EventTarget
   public void II1Il11l111II11IIl(IlI11I1Il11 var1) {
      EntityStatusS2CPacket var2 = var1.II1I1IIlII();
      if (var2.getStatus() == 35 && GC.world != null) {
         this.IlIlII1l1lI1I1l1III1llllI1111(var2.getEntity(GC.world));
      }
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return List.of(this.mode, this.burstDensity, this.burstScale, this.stormDensity, this.stormScale, this.color, this.customColor);
      } else {
         throw new IllegalStateException();
      }
   }

   public void II1Il11l111II11IIl(Animation var1, float var2, float var3, float var4, float var5) {
      long var6 = System.currentTimeMillis();
      if (this.hl == null || var6 >= this.hm) {
         this.hl = new lIII1Il1l1I1l1111l1IllIl(
            this.IlI11lIIllI1IlIlIII111IIl11l(), Vec3d.ZERO, new Vec3d(0.0, 1.0, 0.0), 0.6, 1.8, 0.0, 3000, this.hi += 53, ++this.hh
         );
         this.hm = var6 + 3000L + 350L;
      }

      float var8 = this.hl.lII1l1l11IllII1lIllIIlIlIIl111(var6);
      if (!(var8 >= 1.0F)) {
         MatrixStack var9 = IllIIlIIl11111Il1I1l1I11l1.II1Il11l111II11IIl(var1, var2, var3, var4);
         this.lV
            .IlIlII1l1lI1I1l1III1llllI1111(
               IllIIlIIl11111Il1I1l1I11l1.I111ll1l1Ill11lIllIIl1(), IllIIlIIl11111Il1I1l1I11l1.ll1111I11IIll1(), Ill11II1IlIl1lIIlI1IlIIl(this.hl.Lp)
            );
         this.II1Il11l111II11IIl(this.lV, this.hl, var8, var5);
         this.lV.l1lll11l1l(var9);
      }
   }
}
