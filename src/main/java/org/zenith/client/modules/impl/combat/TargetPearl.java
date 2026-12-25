package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.util.Comparator;
import java.util.Objects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.KeybindSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.IlllI1l1llII1II1II1llllII1I1l;
import org.zenith.l1lII1IllIII;
import org.zenith.ll1I1II1Il;
import org.zenith.ModeSetting;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.client.modules.impl.render.predictions.Predictions;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "TargetPearl", description = "module.targetpearl.description", category = ModuleCategory.COMBAT)
@Allow2Generation(level = GenerationLevel.FAST)
public final class TargetPearl extends Module {
   public static final TargetPearl I1Ill1IlllI11llIl = new TargetPearl();
   private static final double II1l1I111l111l = 1.5;
   private static final double IlIl11IIlI1I1I1IllI = 0.03;
   private static final double II1l1llI1IIII1IlII11I1I1III = 2.0;
   private static final int l1ll11lIl11IlllII = 200;
   private static final int llI1lI1I11l = 10;
   private static final int l1111IIIll = 8;
   private final IlI11lIIlIl1Il1I1lI lIIIll111IlllI11III1IllI1Ill1 = new IlI11lIIlIl1Il1I1lI();
   private final ModeSetting modeSetting = new ModeSetting(
      "module.targetPearl.modeSetting", "module.targetPearl.modeSetting.desc", "module.targetPearl.modeBind", "module.targetPearl.modeAlways"
   );
   private final KeybindSetting throwSetting = new KeybindSetting(
      "module.targetPearl.throwSetting", "module.targetPearl.throwSetting.desc", () -> this.modeSetting.lI1IlIl1I11II111l11l(0)
   );
   private final ModeSetting targetSetting = new ModeSetting(
      "module.targetPearl.targetSetting", "module.targetPearl.targetSetting.desc", "module.targetPearl.targetTarget", "module.targetPearl.targetAll"
   );
   private final NumberSetting distanceSetting = new NumberSetting(
      "module.targetPearl.distanceSetting", 6.0F, 3.0F, 15.0F, 1.0F, "module.targetPearl.distanceSetting.desc", "b"
   );
   private final ModeSetting versionSetting = new ModeSetting(
      "module.targetPearl.versionSetting", "module.targetPearl.versionSetting.desc", "1.17.1", "1.21.4"
   );
   private Rotation ll1lI1I1l11;
   private Vec3d I1Ill1I1111lIIIIl1lIl;
   private int l1lI1lIll1Il1lIlIll1ll1IIlI111;
   private boolean I1l1Ill1I1I1;
   private int l1I1IIl11llIlI1l;
   private static final int __avt = __aetherealVaultGate();

   private Vec3d IIl1I1ll1llIIllIIIII() {
      return new Vec3d(GC.player.getX(), GC.player.getEyeY() - 0.1, GC.player.getZ());
   }

   private void l1I1I1I111Illl1lII1II111lI() {
      Predictions var1 = Predictions.rL;
      Vec3d var2 = GC.player.getEntityPos();
      Rotation var3 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
      this.ll1lI1I1l11 = null;
      this.I1Ill1I1111lIIIIl1lIl = null;
      IllIlII1l1IIII11lllll1III1.lII11l1lIlIl1ll1I1II1IlllIIlll()
         .filter(EnderPearlEntity.class::isInstance)
         .map(EnderPearlEntity.class::cast)
         .filter(this::II1Il11l111II11IIl)
         .map(var1::II1Il11l111II11IIl)
         .filter(Objects::nonNull)
         .<Vec3d>map(HitResult::getPos)
         .filter(var2x -> var2x.distanceTo(var2) >= this.distanceSetting.IlIIl1IIl1IlI1IIl1Il1())
         .map(var1x -> new TargetPearl.II1Il11l111II11IIl(var1x, this.NbtItemFilter(var1x)))
         .filter(var0 -> var0.rotation() != null)
         .min(Comparator.comparingDouble(var1x -> var3.CosmeticsConfig(var1x.rotation()).lll1lI1llll1IIllIIIII1lll()))
         .ifPresent(var1x -> {
            this.ll1lI1I1l11 = var1x.rotation();
            this.I1Ill1I1111lIIIIl1lIl = var1x.l1IlllI();
         });
   }

   private boolean I1I1Il11l1I1l() {
      if (!this.lIIIll111IlllI11III1IllI1Ill1.IIIIlIllI1111I1lIl(1000L)) {
         return false;
      } else if (this.modeSetting.lI1IlIl1I11II111l11l(0) && !IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.throwSetting)) {
         return false;
      } else if (GC.currentScreen != null || GC.player.isUsingItem()) {
         return false;
      } else if (l1lII1IllIII.l11IllI1I11(Items.ENDER_PEARL) == null) {
         return false;
      } else {
         return GC.player.getItemCooldownManager().getCooldownProgress(Items.ENDER_PEARL.getDefaultStack(), 0.0F) > 0.0F
            ? false
            : IllIlII1l1IIII11lllll1III1.lII11l1lIlIl1ll1I1II1IlllIIlll()
               .filter(EnderPearlEntity.class::isInstance)
               .map(EnderPearlEntity.class::cast)
               .noneMatch(var0 -> Objects.equals(var0.getOwner(), GC.player));
      }
   }

   private boolean l1I1IlllIlI(Rotation var1, Vec3d var2) {
      return var1 != null && this.II1Il11l111II11IIl(var1, var2, this.IIl1I1ll1llIIllIIIII(), this.ll1lIIIlI1llI1l1111II1lI(), new Mutable()) <= 2.0;
   }

   private Vec3d ll1lIIIlI1llI1l1111II1lI() {
      Vec3d var1 = GC.player.getEntityPos().subtract(GC.player.lastX, GC.player.lastY, GC.player.lastZ);
      return new Vec3d(var1.x, GC.player.isOnGround() ? 0.0 : var1.y, var1.z);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private Rotation NbtItemFilter(Vec3d var1) {
      Vec3d var2 = this.IIl1I1ll1llIIllIIIII();
      Vec3d var3 = this.ll1lIIIlI1llI1l1111II1lI();
      Mutable var4 = new Mutable();
      float var5 = (float)(MathHelper.atan2(var1.z - var2.z, var1.x - var2.x) * (180.0 / Math.PI)) - 90.0F;
      float var6 = Float.NaN;
      double var7 = Double.MAX_VALUE;
      double var9 = this.II1Il11l111II11IIl(new Rotation(var5, 89.0F), var1, var2, var3, var4);

      for (int var11 = 0; var11 < 179; var11++) {
         double var12 = var11 == 178 ? Double.MAX_VALUE : this.II1Il11l111II11IIl(new Rotation(var5, 89 - (var11 + 1)), var1, var2, var3, var4);
         if (var9 < 8.0 && var9 <= var7 && var9 <= var12) {
            var6 = 89 - var11;
            break;
         }

         var7 = var9;
         var9 = var12;
      }

      if (Float.isNaN(var6)) {
         return null;
      }

      Rotation var19 = null;
      double var20 = Double.MAX_VALUE;

      for (float var14 = var6 - 1.0F; var14 <= var6 + 1.0F; var14 += 0.1F) {
         for (float var15 = var5 - 1.5F; var15 <= var5 + 1.5F; var15 += 0.5F) {
            Rotation var16 = new Rotation(var15, MathHelper.clamp(var14, -90.0F, 90.0F));
            double var17 = this.II1Il11l111II11IIl(var16, var1, var2, var3, var4);
            if (var17 < var20) {
               var20 = var17;
               var19 = var16;
            }
         }
      }

      return var20 <= 2.0 ? var19 : null;
   }

   private void lIIl1IIl1lII11III1lI() {
      Rotation var1 = this.ll1lI1I1l11;
      if (var1 != null) {
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
            .PotionItemFilter()
            .II1Il11l111II11IIl(
               new lllllIIII1l1111IllI(var1, () -> GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), var1), GB.IIIl11IIII11llIIl111l()), 20, this, 2
            );
      }
   }

   private TargetPearl() {
   }

   private void II1IlII11I1I1I1Il11Il1() {
      if (l1lII1IllIII.l11IllI1I11(Items.ENDER_PEARL) == null) {
         this.I1IIlI1lIIllI11I1III();
      } else {
         this.I1l1Ill1I1I1 = true;
         this.l1I1IIl11llIlI1l = 0;
         this.lIIIll111IlllI11III1IllI1Ill1.reset();
         l1lII1IllIII.ItemFilter(Items.ENDER_PEARL);
      }
   }

   @EventTarget(0)
   public void II1Il11l111II11IIl(IlllI1l1llII1II1II1llllII1I1l var1) {
      if (this.I1l1Ill1I1I1 && GC.player != null) {
         if (GC.player.getMainHandStack().isOf(Items.ENDER_PEARL) || GC.player.getOffHandStack().isOf(Items.ENDER_PEARL)) {
            this.I1IIlI1lIIllI11I1III();
         }
      }
   }

   private Vec3d II1Il11l111II11IIl(Rotation var1, Vec3d var2, Vec3d var3, Mutable var4) {
      Vec3d var5 = var2;
      Vec3d var6 = var1.Il1I1llIIIlIlIllllllIIIlI1().multiply(1.5).add(var3);

      for (int var7 = 0; var7 < 200; var7++) {
         Vec3d var8 = var5.add(var6);
         BlockHitResult var9 = GC.world.raycast(new RaycastContext(var5, var8, ShapeType.COLLIDER, FluidHandling.NONE, GC.player));
         if (var9.getType() != Type.MISS) {
            return var9.getPos();
         }

         boolean var10 = GC.world.getBlockState(var4.set(var5.x, var5.y, var5.z)).getFluidState().isIn(FluidTags.WATER);
         var6 = var6.multiply(var10 ? 0.8 : 0.99).add(0.0, -0.03, 0.0);
         var5 = var8;
         if (var5.y < GC.world.getBottomY() - 64) {
            return null;
         }
      }

      return null;
   }

   @Override
   public void onDisable() {
      this.I1IIlI1lIIllI11I1III();
      super.onDisable();
   }

   private boolean II1Il11l111II11IIl(EnderPearlEntity var1) {
      Entity var2 = var1.getOwner();
      if (var2 == null || var2 == GC.player || org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var2)) {
         return false;
      } else if (!this.targetSetting.lI1IlIl1I11II111l11l(1) && Aura.lIII11IlIIIlIIl1llllI11I.isEnabled()) {
         LivingEntity var3 = Aura.lIII11IlIIIlIIl1llllI11I.IlIIl11I1lllI1I1lI();
         return var3 == null || var3.equals(var2);
      } else {
         return true;
      }
   }

   private void I1IIlI1lIIllI11I1III() {
      this.ll1lI1I1l11 = null;
      this.I1Ill1I1111lIIIIl1lIl = null;
      this.l1lI1lIll1Il1lIlIll1ll1IIlI111 = 0;
      this.I1l1Ill1I1I1 = false;
      this.l1I1IIl11llIlI1l = 0;
   }

   @EventTarget
   public void l1lll11l1l(ll1I1II1Il var1) {
      if (__avt == 23070) {
         if (GC.world != null && GC.player != null) {
            if (var1.lII111IlIl1l1l() instanceof EnderPearlEntity var2 && var2.getOwner() == null) {
               GC.world
                  .getPlayers()
                  .stream()
                  .filter(var1x -> var1x != GC.player && var1x.distanceTo(var2) <= 3.0F)
                  .min(Comparator.comparingDouble(var1x -> var1x.distanceTo(var2)))
                  .ifPresent(var2::setOwner);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private double II1Il11l111II11IIl(Rotation var1, Vec3d var2, Vec3d var3, Vec3d var4, Mutable var5) {
      Vec3d var6 = this.II1Il11l111II11IIl(var1, var3, var4, var5);
      return var6 == null ? Double.MAX_VALUE : var6.distanceTo(var2);
   }

   @EventTarget
   public void l1IIl11lI(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (__avt == 23070) {
         if (GC.player == null || GC.world == null) {
            this.I1IIlI1lIIllI11I1III();
         } else if (this.I1l1Ill1I1I1) {
            if (++this.l1I1IIl11llIlI1l > 10) {
               this.I1IIlI1lIIllI11I1III();
            } else {
               this.lIIl1IIl1lII11III1lI();
            }
         } else if (!this.I1I1Il11l1I1l()) {
            this.I1IIlI1lIIllI11I1III();
         } else if (this.ll1lI1I1l11 != null && ++this.l1lI1lIll1Il1lIlIll1ll1IIlI111 > 8) {
            this.I1IIlI1lIIllI11I1III();
            this.lIIIll111IlllI11III1IllI1Ill1.reset();
         } else {
            Rotation var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().I1IllIIlI1lI1111IllI();
            if (this.ll1lI1I1l11 != null
               && this.I1Ill1I1111lIIIIl1lIl != null
               && this.versionSetting.lI1IlIl1I11II111l11l(0)
               && this.l1I1IlllIlI(var2, this.I1Ill1I1111lIIIIl1lIl)) {
               this.ll1lI1I1l11 = var2;
               this.lIIl1IIl1lII11III1lI();
               this.II1IlII11I1I1I1Il11Il1();
            } else {
               this.l1I1I1I111Illl1lII1II111lI();
               if (this.ll1lI1I1l11 != null) {
                  this.lIIl1IIl1lII11III1lI();
                  if (this.versionSetting.lI1IlIl1I11II111l11l(1)) {
                     this.II1IlII11I1I1I1Il11Il1();
                  }
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      private final Vec3d lllI1l11;
      private final Rotation Ill11ll1IlII11ll111I;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "goal=" + this.lllI1l11 + ", " + "rotation=" + this.Ill11ll1IlII11ll111I + "]";
      }

      public Rotation rotation() {
         return this.Ill11ll1IlII11ll111I;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public final void equals(Vec3d var1, Rotation var2) {
      }

      private II1Il11l111II11IIl(Vec3d var1, Rotation var2) {
         this.lllI1l11 = var1;
         this.Ill11ll1IlII11ll111I = var2;
      }

      public Vec3d l1IlllI() {
         return this.lllI1l11;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lllI1l11, this.Ill11ll1IlII11ll111I);
      }
   }
}
