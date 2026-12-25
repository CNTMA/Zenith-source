package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import org.zenith.Color;
import org.zenith.JumpCircleRenderer;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.ColorSetting;
import org.zenith.NumberSetting;
import org.zenith.IllIIlIIl11111Il1I1l1I11l1;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.Setting;
import org.zenith.lIII1Il1l1I1l1111l1IllIl;
import org.zenith.AttackEntityEvent;
import org.zenith.llIlII11IIll;
import org.zenith.ModeSetting;
import org.zenith.lll1llIl1lIIl11111l111lI1l1l;
import org.zenith.Render3DEvent;
import org.zenith.utility.render.display.base.Animation;

@ModuleInfo(name = "Hit Particles", category = ModuleCategory.RENDER, llIIl1lllllII = true, description = "module.hitparticles.description")
public final class HitParticles extends Module {
   public static final HitParticles gJ = new HitParticles();
   private static final int gK = 16;
   private static final float[] gL = new float[]{0.8F, 1.15F, 1.0F};
   private static final float gM = 100.0F;
   private static final float gN = 2.1F;
   private static final float gO = 110.0F;
   private static final float gP = 0.55F;
   private static final float gQ = 0.3F;
   private static final float gR = 1.2F;
   private static final float gS = 1.5F;
   private static final float gT = 0.4F;
   private static final double gU = 0.18;
   private final ModeSetting mode = new ModeSetting(
      "module.hitParticles.mode",
      "module.hitParticles.mode.desc",
      () -> true,
      "module.hitParticles.impact",
      "module.hitParticles.rift",
      "module.hitParticles.sparks"
   );
   private final NumberSetting impactScale = new NumberSetting(
      "module.hitParticles.impactScale", 0.6F, 0.3F, 1.5F, 0.05F, "module.hitParticles.impactScale.desc", "x", () -> this.mode.lI1IlIl1I11II111l11l(0), null
   );
   private final NumberSetting impactLifetime = new NumberSetting(
      "module.hitParticles.impactLifetime",
      1500.0F,
      200.0F,
      2500.0F,
      50.0F,
      "module.hitParticles.impactLifetime.desc",
      "ms",
      () -> this.mode.lI1IlIl1I11II111l11l(0),
      null
   );
   private final NumberSetting riftSpeed = new NumberSetting(
      "module.hitParticles.riftSpeed", 2.2F, 0.3F, 3.0F, 0.1F, "module.hitParticles.riftSpeed.desc", "x", () -> this.mode.lI1IlIl1I11II111l11l(1), null
   );
   private final NumberSetting riftLifetime = new NumberSetting(
      "module.hitParticles.riftLifetime",
      1750.0F,
      200.0F,
      2500.0F,
      50.0F,
      "module.hitParticles.riftLifetime.desc",
      "ms",
      () -> this.mode.lI1IlIl1I11II111l11l(1),
      null
   );
   private final NumberSetting sparksDensity = new NumberSetting(
      "module.hitParticles.sparksDensity",
      100.0F,
      6.0F,
      100.0F,
      2.0F,
      "module.hitParticles.sparksDensity.desc",
      "",
      () -> this.mode.lI1IlIl1I11II111l11l(2),
      null
   );
   private final NumberSetting sparksLifetime = new NumberSetting(
      "module.hitParticles.sparksLifetime",
      1150.0F,
      200.0F,
      2500.0F,
      50.0F,
      "module.hitParticles.sparksLifetime.desc",
      "ms",
      () -> this.mode.lI1IlIl1I11II111l11l(2),
      null
   );
   private final ModeSetting color = new ModeSetting(
      "module.hitParticles.color", "module.hitParticles.colorMode.desc", () -> true, "module.particles.sync", "module.particles.custom"
   );
   private final ColorSetting customColor = new ColorSetting(
      "module.hitParticles.customColor", "module.hitParticles.customColor.desc", Color.Sa, () -> this.color.lI1IlIl1I11II111l11l(1)
   );
   private final BooleanSetting onlyCrit = new BooleanSetting("module.hitParticles.onlyCrit", "module.hitParticles.onlyCrit.desc", false);
   private final List<lIII1Il1l1I1l1111l1IllIl> hf = new CopyOnWriteArrayList<>();
   private final JumpCircleRenderer hg = new JumpCircleRenderer();
   private long hh;
   private int hi;
   private static final lll1llIl1lIIl11111l111lI1l1l.II1Il11l111II11IIl hj = (var0, var2, var4) -> var2 < 0.0;
   private final lll1llIl1lIIl11111l111lI1l1l.II1Il11l111II11IIl hk = (var0, var2, var4) -> {
      ClientWorld var6 = GC.world;
      if (var6 == null) {
         return false;
      }

      BlockPos var7 = BlockPos.ofFloored(var0, var2, var4);
      if (!var6.isChunkLoaded(var7.getX() >> 4, var7.getZ() >> 4)) {
         return false;
      }

      BlockState var8 = var6.getBlockState(var7);
      if (var8.isAir()) {
         return false;
      }

      VoxelShape var9 = var8.getCollisionShape(var6, var7);
      if (var9.isEmpty()) {
         return false;
      }

      double var10 = var0 - var7.getX();
      double var12 = var2 - var7.getY();
      double var14 = var4 - var7.getZ();

      for (Box var17 : var9.getBoundingBoxes()) {
         if (var17.contains(var10, var12, var14)) {
            return true;
         }
      }

      return false;
   };
   private lIII1Il1l1I1l1111l1IllIl hl;
   private long hm;
   private static final int __avt = __aetherealVaultGate();

   private static float Ill11II1IlIl1lIIlI1IlIIl(int var0) {
      return switch (var0) {
         case 0 -> 2.1F;
         case 1 -> 0.3F;
         default -> 0.4F;
      };
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return List.of(this.mode, this.impactScale, this.impactLifetime, this.riftSpeed, this.riftLifetime, this.sparksDensity, this.sparksLifetime, this.color, this.customColor, this.onlyCrit);
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (!this.hf.isEmpty()) {
         if (GC.player != null && GC.world != null) {
            long var2 = System.currentTimeMillis();
            this.hf.removeIf(var2x -> var2x.l11I11IIlIlI(var2));
            if (!this.hf.isEmpty()) {
               Camera var4 = GC.getEntityRenderDispatcher().camera;
               float var5 = Ill11II1IlIl1lIIlI1IlIIl(this.IlI11lIIllI1IlIlIII111IIl11l());
               lll1llIl1lIIl11111l111lI1l1l.II1Il11l111II11IIl(this.hk);
               this.II1Il11l111II11IIl(var1, var4, var5, var2, false);
               this.II1Il11l111II11IIl(var1, var4, var5, var2, true);
            }
         } else {
            this.hf.clear();
         }
      }
   }

   private void II1Il11l111II11IIl(Render3DEvent var1, Camera var2, float var3, long var4, boolean var6) {
      boolean var7 = false;

      for (lIII1Il1l1I1l1111l1IllIl var9 : this.hf) {
         if (var9.Lp == 0 == var6) {
            if (!var7) {
               this.hg.II1Il11l111II11IIl(var2, var3);
               this.hg.I1I1lI1Illl1I1Il(var6);
               var7 = true;
            }

            this.II1Il11l111II11IIl(this.hg, var9, var9.lII1l1l11IllII1lIllIIlIlIIl111(var4), 1.0F);
         }
      }

      if (var7) {
         this.hg.l1lll11l1l(var1.IIlIIl1I111lIl11l());
      }
   }

   private int IlI11lIIllI1IlIlIII111IIl11l() {
      for (int var1 = 0; var1 < 3; var1++) {
         if (this.mode.lI1IlIl1I11II111l11l(var1)) {
            return var1;
         }
      }

      return 0;
   }

   private void II1Il11l111II11IIl(JumpCircleRenderer var1, lIII1Il1l1I1l1111l1IllIl var2, float var3, float var4) {
      if (!(var3 < 0.0F) && !(var3 >= 1.0F)) {
         var1.llllII1lIII1I1ll1lIIIl(Ill11II1IlIl1lIIlI1IlIIl(var2.Lp) * var4);
         int var5 = this.I1I1lll1lIII1Il1llll1(var2.Ls);
         switch (var2.Lp) {
            case 0:
               llIlII11IIll.II1Il11l111II11IIl(var1, var2, var3, var5, this.impactScale.IlIIl1IIl1IlI1IIl1Il1(), 100.0F);
               break;
            case 1:
               llIlII11IIll.II1Il11l111II11IIl(var1, var2, var3, var5, this.riftSpeed.IlIIl1IIl1IlI1IIl1Il1(), 0.55F, 110.0F);
               break;
            default:
               llIlII11IIll.l1I1IlllIlI(var1, var2, var3, var5, 1.5F, 1.2F, this.sparksDensity.IlIIl1IIl1IlI1IIl1Il1());
         }
      }
   }

   public void II1Il11l111II11IIl(Animation var1, float var2, float var3, float var4, float var5) {
      long var6 = System.currentTimeMillis();
      if (this.hl == null || var6 >= this.hm) {
         int var8 = this.IlI11lIIllI1IlIlIII111IIl11l();
         int var9 = Math.round(this.l1ll111IIIl(var8) * gL[var8]);
         Vec3d var10 = new Vec3d(0.3, 0.16, 0.94).normalize();
         Vec3d var11 = var8 == 0 ? new Vec3d(0.0, 1.62, 0.0) : new Vec3d(0.0, 0.9 + (var8 == 1 ? 0.27 : 0.0), 0.0);
         Vec3d var12 = var8 == 0 ? var11.add(var10.multiply(0.18)) : var11;
         this.hl = new lIII1Il1l1I1l1111l1IllIl(var8, var12, var10, 0.6, var9, this.hi += 37, ++this.hh);
         this.hm = var6 + var9 + 350L;
      }

      float var13 = this.hl.lII1l1l11IllII1lIllIIlIlIIl111(var6);
      if (!(var13 >= 1.0F)) {
         lll1llIl1lIIl11111l111lI1l1l.II1Il11l111II11IIl(hj);
         MatrixStack var14 = IllIIlIIl11111Il1I1l1I11l1.II1Il11l111II11IIl(var1, var2, var3, var4);
         this.hg
            .IlIlII1l1lI1I1l1III1llllI1111(
               IllIIlIIl11111Il1I1l1I11l1.I111ll1l1Ill11lIllIIl1(), IllIIlIIl11111Il1I1l1I11l1.ll1111I11IIll1(), Ill11II1IlIl1lIIlI1IlIIl(this.hl.Lp)
            );
         this.II1Il11l111II11IIl(this.hg, this.hl, var13, var5);
         this.hg.l1lll11l1l(var14);
      }
   }

   private float l1ll111IIIl(int var1) {
      return switch (var1) {
         case 0 -> this.impactLifetime.IlIIl1IIl1IlI1IIl1Il1();
         case 1 -> this.riftLifetime.IlIIl1IIl1IlI1IIl1Il1();
         default -> this.sparksLifetime.IlIIl1IIl1IlI1IIl1Il1();
      };
   }

   private boolean Illl1Il1IlI1II1lIl11l() {
      ClientPlayerEntity var1 = GC.player;
      return var1 != null
         && var1.fallDistance > 0.0
         && !var1.isOnGround()
         && !var1.isClimbing()
         && !var1.isTouchingWater()
         && !var1.hasVehicle()
         && !var1.isSprinting();
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         this.hf.clear();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onAttackEntity(AttackEntityEvent var1) {
      if (var1.l1I1l11llIIlIIl111l1lllI1I() == AttackEntityEvent.II1Il11l111II11IIl.llII1111IIl1lIl1) {
         if (GC.player != null && GC.world != null) {
            Entity var2 = var1.I1l1lII1ll11II1lll11l1l1I();
            if (var2 instanceof LivingEntity && var2 != GC.player) {
               if (!this.onlyCrit.isEnabled() || this.Illl1Il1IlI1II1lIl11l()) {
                  int var3 = this.IlI11lIIllI1IlIlIII111IIl11l();
                  Vec3d var4 = var3 == 0 ? var2.getEyePos() : var2.getBoundingBox().getCenter();
                  if (var3 == 1) {
                     var4 = var4.add(0.0, var2.getHeight() * 0.15, 0.0);
                  }

                  Vec3d var5 = GC.player.getEyePos().subtract(var4);
                  var5 = var5.lengthSquared() > 1.0E-6 ? var5.normalize() : new Vec3d(0.0, 0.0, -1.0);
                  Vec3d var6 = var3 == 0 ? var4.add(var5.multiply(0.18)) : var4;
                  int var7 = Math.round(this.l1ll111IIIl(var3) * gL[var3]);
                  if (this.hf.size() >= 16) {
                     this.hf.stream().findFirst().ifPresent(this.hf::remove);
                  }

                  this.hf
                     .add(
                        new lIII1Il1l1I1l1111l1IllIl(var3, var6, var5, var2.getWidth(), var7, this.hi += 37, ++this.hh)
                           .lI11II1lI11llI1I1lIIl((LivingEntity)var2)
                     );
               }
            }
         }
      }
   }

   private HitParticles() {
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.hf.clear();
   }

   private int I1I1lll1lIII1Il1llll1(int var1) {
      return this.color.lI1IlIl1I11II111l11l(1)
         ? this.customColor.lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI()
         : II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(var1).II11IllIIll1Ill1llIIlllIlI();
   }
}
