package org.zenith;

import texture2.unimi.dsi.fastutil.objects.Object2DoubleArrayMap;
import texture2.unimi.dsi.fastutil.objects.Object2DoubleMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LadderBlock;
import net.minecraft.block.PowderSnowBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.UseEffectsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public class SimulatedPlayerInput implements IIIlIl1l1IlIl {
   public final PlayerEntity zt;
   public final SimulatedPlayerInput.II1Il11l111II11IIl zu;
   public Vec3d lIl11lIIIlI1lI1llll;
   public Vec3d I1IllI1II1l11lI1IlIII1;
   public Box zv;
   public float Il11l1Il11;
   public float lllI1l1111l1IlIIl1I1lI;
   public boolean I11I111111II1lI111;
   public float IllIII1I1llll1lll;
   public int lIl1Illl1l1II;
   public boolean zw;
   public boolean zx;
   public boolean IIIlIIllI1I1lI111I11lIl1lIIl;
   public boolean lllllII1lIIIIIIlIllI1I1I;
   public boolean I111I1Il1I;
   public boolean l11IIIll1I1II1Il;
   public boolean zy;
   public boolean I11111llIlllIlllIIl11II1llIl;
   public EntityPose IlIIl1llll1II1l1IIIIlIlIlIIll;
   public boolean inSneakingPose;
   public boolean zz;
   private final Object2DoubleMap<TagKey<Fluid>> zA;
   private final HashSet<TagKey<Fluid>> zB;
   private int zC = 0;
   private boolean zD = false;
   private static final int __avt = 23070;

   public SimulatedPlayerInput ll11ll1I1IllIlllIII11() {
      return new SimulatedPlayerInput(
         this.zt,
         this.zu.ll11llIllI1lI(),
         this.lIl11lIIIlI1lI1llll,
         this.I1IllI1II1l11lI1IlIII1,
         this.zv,
         this.Il11l1Il11,
         this.lllI1l1111l1IlIIl1I1lI,
         this.I11I111111II1lI111,
         this.IllIII1I1llll1lll,
         this.lIl1Illl1l1II,
         this.zw,
         this.zx,
         this.IIIlIIllI1I1lI111I11lIl1lIIl,
         this.lllllII1lIIIIIIlIllI1I1I,
         this.I111I1Il1I,
         this.l11IIIll1I1II1Il,
         this.zy,
         this.I11111llIlllIlllIIl11II1llIl,
         this.IlIIl1llll1II1l1IIIIlIlIlIIll,
         this.inSneakingPose,
         this.zz,
         new Object2DoubleArrayMap(this.zA),
         new HashSet<>(this.zB)
      );
   }

   private float I1II1I111I() {
      return (float)this.lIll1Il1lll111l11l1I1llllI(EntityAttributes.JUMP_STRENGTH) * this.II1I1I1lI1IIIIlll11lIIl() + this.llllIlll1IIl1I1l11I();
   }

   private boolean canSprint(boolean var1) {
      Entity var2 = this.zt.getVehicle();
      return !this.I1l11IIlIIIll1l1lI1II(StatusEffects.BLINDNESS)
         && (
            var2 != null
               ? var2.canSprintAsVehicle() && var2.isLogicalSideForUpdatingMovement()
               : this.zt.getHungerManager().canSprint() || this.zt.getAbilities().allowFlying
         )
         && (var1 || !this.ll1lIII1I1Il11III111llI1111() || this.IIIl11IIIll());
   }

   private float lIIlIlIlI1() {
      return this.zt.getDimensions(this.IlIIl1llll1II1l1IIIIlIlIlIIll).eyeHeight();
   }

   private boolean canStartSprinting() {
      return !this.I11I111111II1lI111
         && this.I1Il1IlIII1ll1l1Il11l1llI1l()
         && this.canSprint(this.zt.getAbilities().flying)
         && !this.isBlockedFromSprinting()
         && (!this.zx || this.IIIl11IIIll())
         && (!this.shouldSlowDown() || this.IIIl11IIIll());
   }

   public void tick() {
      this.zC++;
      this.zD = false;
      if (!(this.lIl11lIIIlI1lI1llll.y <= -70.0)) {
         this.IIll1l1ll1();
         this.II1Il11l111II11IIl(FluidTags.LAVA, 0.007);
         this.l1l1l111lIIlI();
         this.I1111ll1Il1lll1II1l1I1llll1l11();
         this.lI111llIIIl111II1111l1();
         this.lllllI1llIlIlIl11II1IlI1Il1l1I();
         this.zu.update();
         this.lIllIlI11lI1ll1I();
         this.IIIIIII1lIl11llI1I1Ill1IIl();
         if (this.ll1lIII1I1Il11III111llI1111() && this.zu.l1Il1lI11l.sneak() && this.zt.shouldSwimInFluids()) {
            this.ll11l1II11IIIIII1l();
         }

         if (this.lIl1Illl1l1II > 0) {
            this.lIl1Illl1l1II--;
         }

         this.zw = this.zu.l1Il1lI11l.jump();
         double var1 = this.I1IllI1II1l11lI1IlIII1.x;
         double var3 = this.I1IllI1II1l11lI1IlIII1.y;
         double var5 = this.I1IllI1II1l11lI1IlIII1.z;
         if (this.I1IllI1II1l11lI1IlIII1.horizontalLengthSquared() < 9.0E-6) {
            var1 = 0.0;
            var5 = 0.0;
         }

         if (Math.abs(this.I1IllI1II1l11lI1IlIII1.y) < 0.003) {
            var3 = 0.0;
         }

         if (this.IIIlIIllI1I1lI111I11lIl1lIIl) {
            this.zx = false;
         }

         this.I1IllI1II1l11lI1IlIII1 = new Vec3d(var1, var3, var5);
         if (this.zw && this.zt.shouldSwimInFluids()) {
            double var7 = this.llII1IIII1I1lIlI() ? this.l1I1IlllIlI(FluidTags.LAVA) : this.l1I1IlllIlI(FluidTags.WATER);
            boolean var9 = this.ll1lIII1I1Il11III111llI1111() && var7 > 0.0;
            double var10 = this.I1l111l1lI11lI();
            if (!var9 || this.IIIlIIllI1I1lI111I11lIl1lIIl && !(var7 > var10)) {
               if (!this.llII1IIII1I1lIlI() || this.IIIlIIllI1I1lI111I11lIl1lIIl && !(var7 > var10)) {
                  if ((this.IIIlIIllI1I1lI111I11lIl1lIIl || var9 && var7 <= var10) && this.lIl1Illl1l1II == 0) {
                     this.I1111lI1lIIIl111I1l11l();
                     this.lIl1Illl1l1II = 10;
                  }
               } else {
                  this.II1Il11l111II11IIl(FluidTags.LAVA);
               }
            } else {
               this.II1Il11l111II11IIl(FluidTags.WATER);
            }
         } else {
            this.lIl1Illl1l1II = 0;
         }

         float var12 = this.zu.zG * 0.98F;
         float var8 = this.zu.zF * 0.98F;
         float var13 = 0.0F;
         if (this.I1l11IIlIIIll1l1lI1II(StatusEffects.SLOW_FALLING) || this.I1l11IIlIIIll1l1lI1II(StatusEffects.LEVITATION)) {
            this.l1lII1I1lllllI1IIl1lIIl1();
         }

         this.CosmeticsAssets(new Vec3d(var12, var13, var8));
      }
   }

   private float llIIIlI11II1IIIllllIIII11Il() {
      if (this.zt.getAbilities().flying && !this.zt.hasVehicle()) {
         float var1 = this.zt.getAbilities().getFlySpeed();
         return this.llII11l1ll1IlllI1l11l() ? var1 * 2.0F : var1;
      } else {
         return this.llII11l1ll1IlllI1l11l() ? 0.025999999F : 0.02F;
      }
   }

   public boolean I1l11IIlIIIll1l1lI1II(RegistryEntry<StatusEffect> var1) {
      StatusEffectInstance var2 = this.zt.getStatusEffect(var1);
      return var2 != null && var2.getDuration() >= this.zC;
   }

   public static SimulatedPlayerInput l1I1IlllIlI(PlayerEntity var0, int var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      SimulatedPlayerInput var2 = II1Il11l111II11IIl(var0, SimulatedPlayerInput.II1Il11l111II11IIl.NetRegionManager(var0));

      for (int var3 = 0; var3 < var1; var3++) {
         var2.tick();
      }

      return var2;
   }

   private void IIll1l1ll1() {
      if (this.zt.getVehicle() instanceof BoatEntity) {
         BoatEntity var1 = (BoatEntity)this.zt.getVehicle();
         if (!var1.isSubmergedInWater()) {
            this.l11IIIll1I1II1Il = false;
            return;
         }
      }

      if (this.II1Il11l111II11IIl(FluidTags.WATER, 0.014)) {
         this.l1lII1I1lllllI1IIl1lIIl1();
         this.l11IIIll1I1II1Il = true;
      } else {
         this.l11IIIll1I1II1Il = false;
      }
   }

   public void I1111lI1lIIIl111I1l11l() {
      float var1 = this.I1II1I111I();
      if (!(var1 <= 1.0E-5F)) {
         this.I1IllI1II1l11lI1IlIII1 = new Vec3d(this.I1IllI1II1l11lI1IlIII1.x, Math.max(var1, this.I1IllI1II1l11lI1IlIII1.y), this.I1IllI1II1l11lI1IlIII1.z);
         if (this.llII11l1ll1IlllI1l11l()) {
            float var2 = (float)Math.toRadians(this.Il11l1Il11);
            this.I1IllI1II1l11lI1IlIII1 = this.I1IllI1II1l11lI1IlIII1.add(-MathHelper.sin(var2) * 0.2, 0.0, MathHelper.cos(var2) * 0.2);
         }
      }
   }

   public static SimulatedPlayerInput II1Il11l111II11IIl(PlayerEntity var0, SimulatedPlayerInput.II1Il11l111II11IIl var1) {
      Vec3d var2 = var0.getTrackedPosition().getPos();
      Vec3d var3 = ((I11lI1Il11IllIlIl11I)var0).zenithDLC$getServerDelta();
      SimulatedPlayerInput var4 = new SimulatedPlayerInput(
         var0,
         var1,
         var2,
         var3.multiply(0.5),
         var0.getDimensions(var0.getPose()).getBoxAt(var2),
         var0.getInterpolator() == null ? var0.getYaw() : var0.getInterpolator().getLerpedYaw(),
         var0.getInterpolator() == null ? var0.getPitch() : var0.getInterpolator().getLerpedPitch(),
         var0.isSprinting(),
         (float)var0.fallDistance,
         var0.jumpingCooldown,
         var0.jumping,
         var0.isGliding(),
         var0.isOnGround(),
         var0.horizontalCollision,
         var0.verticalCollision,
         var0.isTouchingWater(),
         var0.isSwimming(),
         var0.isSubmergedInWater(),
         var0.getPose(),
         var0.isInSneakingPose(),
         var0.isCrawling(),
         new Object2DoubleArrayMap(var0.fluidHeight),
         new HashSet<>(var0.submergedFluidTag)
      );
      var4.I1IllI1II1l11lI1IlIII1 = var4.llIIIll111I1l();
      int var5 = ((I11lI1Il11IllIlIl11I)var0).zenithDLC$getServerPosAge();

      for (int var6 = 0; var6 < MathHelper.clamp(var5, 0, 1); var6++) {
         var4.tick();
      }

      return var4;
   }

   private void Ill1lI1III11I111IlIIl(Vec3d var1) {
      Vec3d var2 = var1;
      var2 = this.lll11lIl1IlllI11lIlI1IlIlIIIIl(var2);
      Vec3d var3 = this.lIl1IllIII1lI(var2);
      if (var3.lengthSquared() > 1.0E-7) {
         this.lIl11lIIIlI1lI1llll = this.lIl11lIIIlI1lI1llll.add(var3);
         this.zv = this.zv.offset(var3);
      }

      boolean var4 = !MathHelper.approximatelyEquals(var2.x, var3.x);
      boolean var5 = !MathHelper.approximatelyEquals(var2.z, var3.z);
      this.lllllII1lIIIIIIlIllI1I1I = var4 || var5;
      this.I111I1Il1I = var2.y != var3.y;
      this.IIIlIIllI1I1lI111I11lIl1lIIl = this.I111I1Il1I && var2.y < 0.0;
      if (!this.ll1lIII1I1Il11III111llI1111()) {
         this.IIll1l1ll1();
      }

      if (this.IIIlIIllI1I1lI111I11lIl1lIIl) {
         this.l1lII1I1lllllI1IIl1lIIl1();
      } else if (var2.y < 0.0) {
         this.IllIII1I1llll1lll = this.IllIII1I1llll1lll - (float)var2.y;
      }

      Vec3d var6 = this.I1IllI1II1l11lI1IlIII1;
      if (this.lllllII1lIIIIIIlIllI1I1I || this.I111I1Il1I) {
         this.I1IllI1II1l11lI1IlIII1 = new Vec3d(var4 ? 0.0 : var6.x, this.I111I1Il1I ? 0.0 : var6.y, var5 ? 0.0 : var6.z);
      }

      float var7 = this.lII1I1Il1llIIlI111llIIl11();
      this.I1IllI1II1l11lI1IlIII1 = this.I1IllI1II1l11lI1IlIII1.multiply(var7, 1.0, var7);
   }

   public BlockPos II1IIlI11I1IlIllIIIIII111lll1I(Vec3d var1) {
      return new BlockPos(MathHelper.floor(var1.x), MathHelper.floor(var1.y), MathHelper.floor(var1.z));
   }

   private boolean I1Il1IlIII1ll1l1Il11l1llI1l() {
      return this.zu.zF > 1.0E-5F;
   }

   private StatusEffectInstance I1I1lI111lII1(RegistryEntry<StatusEffect> var1) {
      StatusEffectInstance var2 = this.zt.getStatusEffect(var1);
      return var2 != null && var2.getDuration() >= this.zC ? var2 : null;
   }

   private double l1I1IlllIlI(TagKey<Fluid> var1) {
      return this.zA.getDouble(var1);
   }

   private boolean shouldStopSwimSprinting() {
      return !this.canSprint(true)
         || !this.ll1lIII1I1Il11III111llI1111()
         || !this.I1Il1IlIII1ll1l1Il11l1llI1l() && !this.IIIlIIllI1I1lI111I11lIl1lIIl && !this.zu.l1Il1lI11l.sneak();
   }

   private double l1lll11l1l(RegistryEntry var1) {
      return 0.0;
   }

   private void IllI1l1l1(EntityPose var1) {
      if (this.IlIIl1llll1II1l1IIIIlIlIlIIll != var1 || !this.zv.equals(this.zt.getDimensions(var1).getBoxAt(this.lIl11lIIIlI1lI1llll))) {
         this.IlIIl1llll1II1l1IIIIlIlIlIIll = var1;
         this.zv = this.zt.getDimensions(var1).getBoxAt(this.lIl11lIIIlI1lI1llll);
      }
   }

   private float II1I1I1lI1IIIIlll11lIIl() {
      float var1 = 0.0F;
      Block var2 = this.ChatReceiveEvent(this.II1IIlI11I1IlIllIIIIII111lll1I(this.lIl11lIIIlI1lI1llll)).getBlock();
      if (var2 != null) {
         var1 = var2.getJumpVelocityMultiplier();
      }

      float var3 = 0.0F;
      Block var4 = this.ChatReceiveEvent(this.lI11ll1IIl1llIllI()).getBlock();
      if (var4 != null) {
         var3 = var4.getJumpVelocityMultiplier();
      }

      return var1 == 1.0F ? var3 : var1;
   }

   public static SimulatedPlayerInput II1Il11l111II11IIl(SimulatedPlayerInput.II1Il11l111II11IIl var0) {
      ClientPlayerEntity var1 = GC.player;
      return new SimulatedPlayerInput(
         var1,
         var0,
         var1.getEntityPos(),
         var1.getVelocity(),
         var1.getBoundingBox(),
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII(),
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII().lIl11l1I1lllI1I1l(),
         var1.isSprinting(),
         (float)var1.fallDistance,
         var1.jumpingCooldown,
         var1.jumping,
         var1.isGliding(),
         var1.isOnGround(),
         var1.horizontalCollision,
         var1.verticalCollision,
         var1.isTouchingWater(),
         var1.isSwimming(),
         var1.isSubmergedInWater(),
         var1.getPose(),
         var1.isInSneakingPose(),
         var1.isCrawling(),
         new Object2DoubleArrayMap(var1.fluidHeight),
         new HashSet<>(var1.submergedFluidTag)
      );
   }

   private Vec3d II1Il11l111II11IIl(double var1, boolean var3, Vec3d var4) {
      if (var1 != 0.0 && !this.llII11l1ll1IlllI1l11l()) {
         double var5 = var3 && Math.abs(var4.y - 0.005) >= 0.003 && Math.abs(var4.y - var1 / 16.0) < 0.003 ? -0.003 : var4.y - var1 / 16.0;
         return new Vec3d(var4.x, var5, var4.z);
      } else {
         return var4;
      }
   }

   private void II1Il11l111II11IIl(TagKey<Fluid> var1) {
      this.I1IllI1II1l11lI1IlIII1 = this.I1IllI1II1l11lI1IlIII1.add(0.0, 0.04F, 0.0);
   }

   public Vec3d Ill1l1lI11Ill() {
      return this.lIl11lIIIlI1lI1llll;
   }

   private float llllIlll1IIl1I1l11I() {
      if (this.I1l11IIlIIIll1l1lI1II(StatusEffects.JUMP_BOOST)) {
         StatusEffectInstance var1 = this.I1I1lI111lII1(StatusEffects.JUMP_BOOST);
         return 0.1F * (var1.getAmplifier() + 1);
      } else {
         return 0.0F;
      }
   }

   private Vec3d llIIIll111I1l() {
      Vec3d var1 = this.I1IllI1II1l11lI1IlIII1;
      if (!this.zx && !this.ll1lIII1I1Il11III111llI1111() && !this.llII1IIII1I1lIlI() && !this.zt.getAbilities().flying) {
         float var2 = this.IIIlIIllI1I1lI111I11lIl1lIIl ? this.ChatReceiveEvent(this.lI11ll1IIl1llIllI()).getBlock().getSlipperiness() : 1.0F;
         float var3 = var2 * 0.91F;
         StatusEffectInstance var4 = this.I1I1lI111lII1(StatusEffects.LEVITATION);
         double var5 = var4 != null ? var1.y + (0.05 * (var4.getAmplifier() + 1) - var1.y) * 0.2 : var1.y - this.I1IlIl1lII1IIl11l1ll();
         return new Vec3d(var1.x * var3, var5 * 0.98F, var1.z * var3);
      } else {
         return var1;
      }
   }

   private boolean I1I1lI111lII1(BlockPos var1, BlockState var2) {
      if (!(Boolean)var2.get(TrapdoorBlock.OPEN)) {
         return false;
      }

      BlockState var3 = this.zt.getEntityWorld().getBlockState(var1.down());
      return var3.isOf(Blocks.LADDER) && ((Direction)var3.get(LadderBlock.FACING)).equals(var2.get(TrapdoorBlock.FACING));
   }

   private Vec3d I1I1lIIlIl11lIIl11l1111l11I1() {
      return this.CosmeticsLoader(this.lllI1l1111l1IlIIl1I1lI, this.Il11l1Il11);
   }

   private boolean shouldStopSprinting() {
      return !this.canSprint(this.zt.getAbilities().flying) || !this.I1Il1IlIII1ll1l1Il11l1llI1l() || this.lllllII1lIIIIIIlIllI1I1I && !this.zt.collidedSoftly;
   }

   private boolean llII11l1ll1IlllI1l11l() {
      return this.I11I111111II1lI111;
   }

   private void lIllIlI11lI1ll1I() {
      if (this.canStartSprinting() && this.zu.l1Il1lI11l.sprint()) {
         this.I11I111111II1lI111 = true;
      }

      if (this.I11I111111II1lI111) {
         if (this.zy) {
            if (this.shouldStopSwimSprinting()) {
               this.I11I111111II1lI111 = false;
            }
         } else if (this.shouldStopSprinting()) {
            this.I11I111111II1lI111 = false;
         }
      }
   }

   private boolean IlIlII1l1lI1I1l1III1llllI1111(double var1, double var3, double var5) {
      return this.IlIlII1l1lI1I1l1III1llllI1111(this.zv.offset(var1, var3, var5));
   }

   public BlockState ChatReceiveEvent(BlockPos var1) {
      return this.zt.getEntityWorld().getBlockState(var1);
   }

   private UseEffectsComponent IlIlII11I111II() {
      return (UseEffectsComponent)this.zt.getActiveItem().getOrDefault(DataComponentTypes.USE_EFFECTS, UseEffectsComponent.DEFAULT);
   }

   private void CosmeticsAssets(Vec3d var1) {
      if (this.zy && !this.zt.hasVehicle()) {
         double var2 = this.I1I1lIIlIl11lIIl11l1111l11I1().y;
         double var4 = var2 < -0.2 ? 0.085 : 0.06;
         BlockPos var6 = new BlockPos(
            MathHelper.floor(this.lIl11lIIIlI1lI1llll.x),
            MathHelper.floor(this.lIl11lIIIlI1lI1llll.y + 1.0 - 0.1),
            MathHelper.floor(this.lIl11lIIIlI1lI1llll.z)
         );
         if (var2 <= 0.0 || this.zu.l1Il1lI11l.jump() || !this.zt.getEntityWorld().getBlockState(var6).getFluidState().isEmpty()) {
            this.I1IllI1II1l11lI1IlIII1 = this.I1IllI1II1l11lI1IlIII1.add(0.0, (var2 - this.I1IllI1II1l11lI1IlIII1.y) * var4, 0.0);
         }
      }

      double var18 = this.I1IllI1II1l11lI1IlIII1.y;
      double var19 = this.I1IlIl1lII1IIl11l1ll();
      boolean var20 = this.I1IllI1II1l11lI1IlIII1.y <= 0.0;
      if (this.ll1lIII1I1Il11III111llI1111() && this.zt.shouldSwimInFluids()) {
         double var24 = this.lIl11lIIIlI1lI1llll.y;
         float var27 = this.llII11l1ll1IlllI1l11l() ? 0.9F : 0.8F;
         float var29 = 0.02F;
         float var31 = (float)this.lIll1Il1lll111l11l1I1llllI(EntityAttributes.WATER_MOVEMENT_EFFICIENCY);
         if (!this.IIIlIIllI1I1lI111I11lIl1lIIl) {
            var31 *= 0.5F;
         }

         if (var31 > 0.0F) {
            var27 += (0.54600006F - var27) * var31;
            var29 += (this.Il11I1l1ll1l11II11I1l1() - var29) * var31;
         }

         if (this.I1l11IIlIIIll1l1lI1II(StatusEffects.DOLPHINS_GRACE)) {
            var27 = 0.96F;
         }

         this.II1Il11l111II11IIl(var29, var1);
         this.Ill1lI1III11I111IlIIl(this.I1IllI1II1l11lI1IlIII1);
         Vec3d var32 = this.I1IllI1II1l11lI1IlIII1;
         if (this.lllllII1lIIIIIIlIllI1I1I && this.Il1l1I1II11llI1ll1111()) {
            var32 = new Vec3d(var32.x, 0.2, var32.z);
         }

         this.I1IllI1II1l11lI1IlIII1 = var32.multiply(var27, 0.8, var27);
         Vec3d var33 = this.II1Il11l111II11IIl(var19, var20, this.I1IllI1II1l11lI1IlIII1);
         this.I1IllI1II1l11lI1IlIII1 = var33;
         if (this.lllllII1lIIIIIIlIllI1I1I && this.IlIlII1l1lI1I1l1III1llllI1111(var33.x, var33.y + 0.6 - this.lIl11lIIIlI1lI1llll.y + var24, var33.z)) {
            this.I1IllI1II1l11lI1IlIII1 = new Vec3d(var33.x, 0.3, var33.z);
         }
      } else if (this.llII1IIII1I1lIlI() && this.zt.shouldSwimInFluids()) {
         double var23 = this.lIl11lIIIlI1lI1llll.y;
         this.II1Il11l111II11IIl(0.02F, var1);
         this.Ill1lI1III11I111IlIIl(this.I1IllI1II1l11lI1IlIII1);
         if (this.l1I1IlllIlI(FluidTags.LAVA) <= this.I1l111l1lI11lI()) {
            this.I1IllI1II1l11lI1IlIII1 = this.I1IllI1II1l11lI1IlIII1.multiply(0.5, 0.8, 0.5);
            this.I1IllI1II1l11lI1IlIII1 = this.II1Il11l111II11IIl(var19, var20, this.I1IllI1II1l11lI1IlIII1);
         } else {
            this.I1IllI1II1l11lI1IlIII1 = this.I1IllI1II1l11lI1IlIII1.multiply(0.5);
         }

         if (var19 != 0.0) {
            this.I1IllI1II1l11lI1IlIII1 = this.I1IllI1II1l11lI1IlIII1.add(0.0, -var19 / 4.0, 0.0);
         }

         if (this.lllllII1lIIIIIIlIllI1I1I
            && this.IlIlII1l1lI1I1l1III1llllI1111(
               this.I1IllI1II1l11lI1IlIII1.x, this.I1IllI1II1l11lI1IlIII1.y + 0.6 - this.lIl11lIIIlI1lI1llll.y + var23, this.I1IllI1II1l11lI1IlIII1.z
            )) {
            this.I1IllI1II1l11lI1IlIII1 = new Vec3d(this.I1IllI1II1l11lI1IlIII1.x, 0.3, this.I1IllI1II1l11lI1IlIII1.z);
         }
      } else if (this.zx) {
         Vec3d var9 = this.I1IllI1II1l11lI1IlIII1;
         Vec3d var10 = this.I1I1lIIlIl11lIIl11l1111l11I1();
         float var11 = this.lllI1l1111l1IlIIl1I1lI * (float) (Math.PI / 180.0);
         double var12 = Math.sqrt(var10.x * var10.x + var10.z * var10.z);
         double var14 = this.I1IllI1II1l11lI1IlIII1.horizontalLength();
         double var16 = MathHelper.square(MathHelper.cos(var11));
         var9 = this.I1IllI1II1l11lI1IlIII1.add(0.0, var19 * (-1.0 + var16 * 0.75), 0.0);
         if (var9.y < 0.0 && var12 > 0.0) {
            double var7 = var9.y * -0.1 * var16;
            var9 = var9.add(var10.x * var7 / var12, var7, var10.z * var7 / var12);
         }

         if (var11 < 0.0F && var12 > 0.0) {
            double var21 = var14 * -MathHelper.sin(var11) * 0.04;
            var9 = var9.add(-var10.x * var21 / var12, var21 * 3.2, -var10.z * var21 / var12);
         }

         if (var12 > 0.0) {
            var9 = var9.add((var10.x / var12 * var14 - var9.x) * 0.1, 0.0, (var10.z / var12 * var14 - var9.z) * 0.1);
         }

         this.I1IllI1II1l11lI1IlIII1 = var9.multiply(0.99, 0.98, 0.99);
         this.Ill1lI1III11I111IlIIl(this.I1IllI1II1l11lI1IlIII1);
      } else {
         BlockPos var22 = this.lI11ll1IIl1llIllI();
         float var8 = this.IIIlIIllI1I1lI111I11lIl1lIIl ? this.zt.getEntityWorld().getBlockState(var22).getBlock().getSlipperiness() : 1.0F;
         float var26 = var8 * 0.91F;
         Vec3d var28 = this.l1lll11l1l(var1, var8);
         double var30 = var28.y;
         if (this.I1l11IIlIIIll1l1lI1II(StatusEffects.LEVITATION)) {
            StatusEffectInstance var13 = this.I1I1lI111lII1(StatusEffects.LEVITATION);
            if (var13 != null) {
               var30 += (0.05 * (var13.getAmplifier() + 1) - var28.y) * 0.2;
            }
         } else if (this.zt.getEntityWorld().isClient() && !this.zt.getEntityWorld().isChunkLoaded(var22)) {
            var30 = this.lIl11lIIIlI1lI1llll.y > this.zt.getEntityWorld().getBottomY() ? -0.1 : 0.0;
         } else if (var19 != 0.0) {
            var30 -= var19;
         }

         if (this.zt.hasNoDrag()) {
            this.I1IllI1II1l11lI1IlIII1 = new Vec3d(var28.x, var30, var28.z);
         } else {
            this.I1IllI1II1l11lI1IlIII1 = new Vec3d(var28.x * var26, var30 * 0.98F, var28.z * var26);
         }
      }

      if (this.zt.getAbilities().flying && !this.zt.hasVehicle()) {
         this.I1IllI1II1l11lI1IlIII1 = new Vec3d(this.I1IllI1II1l11lI1IlIII1.x, var18 * 0.6, this.I1IllI1II1l11lI1IlIII1.z);
         this.l1lII1I1lllllI1IIl1lIIl1();
      }
   }

   private boolean lIllI1lIII() {
      return this.zu.l1Il1lI11l.sneak();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public double lIll1Il1lll111l11l1I1llllI(RegistryEntry<EntityAttribute> var1) {
      return this.zt.getAttributes().getValue(var1);
   }

   private void IIIIIII1lIl11llI1I1Ill1IIl() {
      if (this.zt.isUsingItem() && !this.zt.hasVehicle()) {
         float var1 = this.IlIlII11I111II().speedMultiplier();
         this.zu.zG *= var1;
         this.zu.zF *= var1;
      }

      if (this.shouldSlowDown()) {
         float var2 = (float)this.lIll1Il1lll111l11l1I1llllI(EntityAttributes.SNEAKING_SPEED);
         this.zu.zG *= var2;
         this.zu.zF *= var2;
      }
   }

   protected boolean Il1111ll1Illl1I1I() {
      return this.zu.l1Il1lI11l.sneak() || this.zu.zE;
   }

   public boolean llII1IIII1I1lIlI() {
      return this.zA.getDouble(FluidTags.LAVA) > 0.0;
   }

   private boolean shouldSlowDown() {
      return this.inSneakingPose || this.zz;
   }

   public BlockPos II111l1Ill() {
      return new BlockPos(
         MathHelper.floor(this.lIl11lIIIlI1lI1llll.x), MathHelper.floor(this.lIl11lIIIlI1lI1llll.y), MathHelper.floor(this.lIl11lIIIlI1lI1llll.z)
      );
   }

   public static SimulatedPlayerInput HandRotationConfig(int var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      SimulatedPlayerInput var1 = II1Il11l111II11IIl(SimulatedPlayerInput.II1Il11l111II11IIl.lIIl11l111lIIl1ll(GC.player.input.playerInput));

      for (int var2 = 0; var2 < var0; var2++) {
         var1.tick();
      }

      return var1;
   }

   private Vec3d l1lll11l1l(Vec3d var1, float var2) {
      this.II1Il11l111II11IIl(this.I1Illl111l11Illl1Il111(var2), var1);
      this.I1IllI1II1l11lI1IlIII1 = this.lIl11I1111lIll1lIll(this.I1IllI1II1l11lI1IlIII1);
      this.Ill1lI1III11I111IlIIl(this.I1IllI1II1l11lI1IlIII1);
      Vec3d var3 = this.I1IllI1II1l11lI1IlIII1;
      BlockPos var4 = this.II1IIlI11I1IlIllIIIIII111lll1I(this.lIl11lIIIlI1lI1llll);
      BlockState var5 = this.ChatReceiveEvent(var4);
      if ((this.lllllII1lIIIIIIlIllI1I1I || this.zw)
         && (this.Il1l1I1II11llI1ll1111() || var5 != null && var5.isOf(Blocks.POWDER_SNOW) && PowderSnowBlock.canWalkOnPowderSnow(this.zt))) {
         var3 = new Vec3d(var3.x, 0.2, var3.z);
      }

      return var3;
   }

   public boolean IIIl11IIIll() {
      return this.I11111llIlllIlllIIl11II1llIl && this.ll1lIII1I1Il11III111llI1111();
   }

   private double I1l111l1lI11lI() {
      return this.lIIlIlIlI1() < 0.4 ? 0.0 : 0.4;
   }

   private boolean lIIIll11lI1IlI111IlI() {
      Box var1 = this.zv.expand(1.0);
      int var2 = MathHelper.floor(var1.minX);
      int var3 = MathHelper.ceil(var1.maxX);
      int var4 = MathHelper.floor(var1.minZ);
      int var5 = MathHelper.ceil(var1.maxZ);
      return !this.zt.getEntityWorld().isRegionLoaded(var2, var4, var3, var5);
   }

   public boolean Il1l1I1II11llI1ll1111() {
      BlockPos var1 = this.II1IIlI11I1IlIllIIIIII111lll1I(this.lIl11lIIIlI1lI1llll);
      BlockState var2 = this.ChatReceiveEvent(var1);
      return var2.isIn(BlockTags.CLIMBABLE) ? true : var2.getBlock() instanceof TrapdoorBlock && this.I1I1lI111lII1(var1, var2);
   }

   private boolean IlIlII1l1lI1I1l1III1llllI1111(Box var1) {
      return this.zt.getEntityWorld().isSpaceEmpty(this.zt, var1) && !this.zt.getEntityWorld().containsFluid(var1);
   }

   private BlockPos lI11ll1IIl1llIllI() {
      return BlockPos.ofFloored(this.lIl11lIIIlI1lI1llll.x, this.zv.minY - 0.5000001, this.lIl11lIIIlI1lI1llll.z);
   }

   private Vec3d lIl1IllIII1lI(Vec3d var1) {
      Box var2 = this.zv;
      List var3 = Collections.emptyList();
      Vec3d var4;
      if (var1.lengthSquared() == 0.0) {
         var4 = var1;
      } else {
         var4 = Entity.adjustMovementForCollisions(this.zt, var1, var2, this.zt.getEntityWorld(), var3);
      }

      boolean var5 = var1.x != var4.x;
      boolean var6 = var1.y != var4.y;
      boolean var7 = var1.z != var4.z;
      boolean var8 = this.IIIlIIllI1I1lI111I11lIl1lIIl || var6 && var1.y < 0.0;
      if (this.zt.getStepHeight() > 0.0F && var8 && (var5 || var7)) {
         Vec3d var9 = Entity.adjustMovementForCollisions(this.zt, new Vec3d(var1.x, this.zt.getStepHeight(), var1.z), var2, this.zt.getEntityWorld(), var3);
         Vec3d var10 = Entity.adjustMovementForCollisions(
            this.zt, new Vec3d(0.0, this.zt.getStepHeight(), 0.0), var2.stretch(var1.x, 0.0, var1.z), this.zt.getEntityWorld(), var3
         );
         Vec3d var11 = Entity.adjustMovementForCollisions(this.zt, new Vec3d(var1.x, 0.0, var1.z), var2.offset(var10), this.zt.getEntityWorld(), var3)
            .add(var10);
         if (var10.y < this.zt.getStepHeight() && var11.horizontalLengthSquared() > var9.horizontalLengthSquared()) {
            var9 = var11;
         }

         if (var9.horizontalLengthSquared() > var4.horizontalLengthSquared()) {
            return var9.add(
               Entity.adjustMovementForCollisions(this.zt, new Vec3d(0.0, -var9.y + var1.y, 0.0), var2.offset(var9), this.zt.getEntityWorld(), var3)
            );
         }
      }

      return var4;
   }

   private void l1lII1I1lllllI1IIl1lIIl1() {
      this.IllIII1I1llll1lll = 0.0F;
   }

   private void II1Il11l111II11IIl(float var1, Vec3d var2) {
      Vec3d var3 = Entity.movementInputToVelocity(var2, var1, this.Il11l1Il11);
      this.I1IllI1II1l11lI1IlIII1 = this.I1IllI1II1l11lI1IlIII1.add(var3);
   }

   private Vec3d CosmeticsLoader(float var1, float var2) {
      float var3 = (float)(var1 * Math.PI / 180.0);
      float var4 = (float)(-var2 * Math.PI / 180.0);
      float var5 = MathHelper.cos(var4);
      float var6 = MathHelper.sin(var4);
      float var7 = MathHelper.cos(var3);
      float var8 = MathHelper.sin(var3);
      return new Vec3d(var6 * var7, -var8, var5 * var7);
   }

   private Vec3d lll11lIl1IlllI11lIlI1IlIlIIIIl(Vec3d var1) {
      double var2 = this.zt.getStepHeight();
      if (var1.y <= 0.0 && !this.zt.getAbilities().flying && this.Il1111ll1Illl1I1I() && this.llII1lI1I1l(var2)) {
         double var4 = var1.x;
         double var6 = var1.z;
         double var8 = 0.05;
         double var10 = Math.signum(var4) * var8;
         double var12 = Math.signum(var6) * var8;

         while (var4 != 0.0 && this.Illll1l1l1Il(var4, 0.0, var2)) {
            if (Math.abs(var4) <= var8) {
               var4 = 0.0;
               break;
            }

            var4 -= var10;
         }

         while (var6 != 0.0 && this.Illll1l1l1Il(0.0, var6, var2)) {
            if (Math.abs(var6) <= var8) {
               var6 = 0.0;
               break;
            }

            var6 -= var12;
         }

         while (var4 != 0.0 && var6 != 0.0 && this.Illll1l1l1Il(var4, var6, var2)) {
            if (Math.abs(var4) <= var8) {
               var4 = 0.0;
            } else {
               var4 -= var10;
            }

            if (Math.abs(var6) <= var8) {
               var6 = 0.0;
               break;
            }

            var6 -= var12;
         }

         if (var1.x != var4 || var1.z != var6) {
            this.zD = true;
         }

         var1 = new Vec3d(var4, var1.y, var6);
      }

      return var1;
   }

   private float Il11I1l1ll1l11II11I1l1() {
      return (float)this.lIll1Il1lll111l11l1I1llllI(EntityAttributes.MOVEMENT_SPEED);
   }

   private boolean ll1lIII1I1Il11III111llI1111() {
      return this.l11IIIll1I1II1Il;
   }

   private boolean l1I1IlllIlI(EntityPose var1) {
      return this.zt.getEntityWorld().isSpaceEmpty(this.zt, this.zt.getDimensions(var1).getBoxAt(this.lIl11lIIIlI1lI1llll).contract(1.0E-7));
   }

   private float lII1I1Il1llIIlI111llIIl11() {
      BlockState var1 = this.ChatReceiveEvent(this.II1IIlI11I1IlIllIIIIII111lll1I(this.lIl11lIIIlI1lI1llll));
      float var2 = var1.getBlock().getVelocityMultiplier();
      if (!var1.isOf(Blocks.WATER) && !var1.isOf(Blocks.BUBBLE_COLUMN)) {
         var2 = var2 == 1.0F ? this.ChatReceiveEvent(this.lI11ll1IIl1llIllI()).getBlock().getVelocityMultiplier() : var2;
      }

      return MathHelper.lerp((float)this.lIll1Il1lll111l11l1I1llllI(EntityAttributes.MOVEMENT_EFFICIENCY), var2, 1.0F);
   }

   private void l1l1l111lIIlI() {
      this.I11111llIlllIlllIIl11II1llIl = this.zB.contains(FluidTags.WATER);
      this.zB.clear();
      double var1 = this.lII1l1Il1Il1IIIlI11I() - 0.11111111F;
      if (!(
         this.zt.getVehicle() instanceof BoatEntity var4
            && !var4.isSubmergedInWater()
            && var4.getBoundingBox().maxY >= var1
            && var4.getBoundingBox().minY <= var1
      )) {
         BlockPos var8 = BlockPos.ofFloored(this.lIl11lIIIlI1lI1llll.x, var1, this.lIl11lIIIlI1lI1llll.z);
         FluidState var5 = this.zt.getEntityWorld().getFluidState(var8);
         double var6 = var8.getY() + var5.getHeight(this.zt.getEntityWorld(), var8);
         if (var6 > var1) {
            this.zB.addAll(var5.streamTags().toList());
         }
      }
   }

   private boolean llII1lI1I1l(double var1) {
      return this.IIIlIIllI1I1lI111I11lIl1lIIl || this.IllIII1I1llll1lll < var1 && !this.Illll1l1l1Il(0.0, 0.0, var1 - this.IllIII1I1llll1lll);
   }

   private void lI111llIIIl111II1111l1() {
      if (!this.l1I1IlllIlI(EntityPose.SWIMMING)) {
         this.zz = this.IlIIl1llll1II1l1IIIIlIlIlIIll == EntityPose.SWIMMING && !this.ll1lIII1I1Il11III111llI1111();
      } else {
         EntityPose var1;
         if (this.zx) {
            var1 = EntityPose.GLIDING;
         } else if (this.zt.isSleeping()) {
            var1 = EntityPose.SLEEPING;
         } else if (this.zy) {
            var1 = EntityPose.SWIMMING;
         } else if (this.zt.isUsingRiptide()) {
            var1 = EntityPose.SPIN_ATTACK;
         } else if (this.lIllI1lIII() && !this.zt.getAbilities().flying) {
            var1 = EntityPose.CROUCHING;
         } else {
            var1 = EntityPose.STANDING;
         }

         EntityPose var2;
         if (this.zt.isSpectator() || this.zt.hasVehicle() || this.l1I1IlllIlI(var1)) {
            var2 = var1;
         } else if (this.l1I1IlllIlI(EntityPose.CROUCHING)) {
            var2 = EntityPose.CROUCHING;
         } else {
            var2 = EntityPose.SWIMMING;
         }

         this.IllI1l1l1(var2);
         this.zz = this.IlIIl1llll1II1l1IIIIlIlIlIIll == EntityPose.SWIMMING && !this.ll1lIII1I1Il11III111llI1111();
      }
   }

   private void lllllI1llIlIlIl11II1IlI1Il1l1I() {
      this.inSneakingPose = !this.zt.getAbilities().flying
         && !this.zy
         && !this.zt.hasVehicle()
         && this.l1I1IlllIlI(EntityPose.CROUCHING)
         && (this.lIllI1lIII() || !this.zt.isSleeping() && !this.l1I1IlllIlI(EntityPose.STANDING));
   }

   public SimulatedPlayerInput(
      PlayerEntity var1,
      SimulatedPlayerInput.II1Il11l111II11IIl var2,
      Vec3d var3,
      Vec3d var4,
      Box var5,
      float var6,
      float var7,
      boolean var8,
      float var9,
      int var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      boolean var18,
      EntityPose var19,
      boolean var20,
      boolean var21,
      Object2DoubleMap<TagKey<Fluid>> var22,
      HashSet<TagKey<Fluid>> var23
   ) {
      this.zt = var1;
      this.zu = var2;
      this.lIl11lIIIlI1lI1llll = var3;
      this.I1IllI1II1l11lI1IlIII1 = var4;
      this.zv = var5;
      this.Il11l1Il11 = var6;
      this.lllI1l1111l1IlIIl1I1lI = var7;
      this.I11I111111II1lI111 = var8;
      this.IllIII1I1llll1lll = var9;
      this.lIl1Illl1l1II = var10;
      this.zw = var11;
      this.zx = var12;
      this.IIIlIIllI1I1lI111I11lIl1lIIl = var13;
      this.lllllII1lIIIIIIlIllI1I1I = var14;
      this.I111I1Il1I = var15;
      this.l11IIIll1I1II1Il = var16;
      this.zy = var17;
      this.I11111llIlllIlllIIl11II1llIl = var18;
      this.IlIIl1llll1II1l1IIIIlIlIlIIll = var19;
      this.inSneakingPose = var20;
      this.zz = var21;
      this.zA = var22;
      this.zB = var23;
   }

   private boolean II1Il11l111II11IIl(TagKey<Fluid> var1, double var2) {
      if (this.lIIIll11lI1IlI111IlI()) {
         return false;
      }

      Box var4 = this.zv.contract(0.001);
      int var5 = MathHelper.floor(var4.minX);
      int var6 = MathHelper.ceil(var4.maxX);
      int var7 = MathHelper.floor(var4.minY);
      int var8 = MathHelper.ceil(var4.maxY);
      int var9 = MathHelper.floor(var4.minZ);
      int var10 = MathHelper.ceil(var4.maxZ);
      double var11 = 0.0;
      boolean var13 = true;
      boolean var14 = false;
      Vec3d var15 = Vec3d.ZERO;
      int var16 = 0;
      Mutable var17 = new Mutable();

      for (int var18 = var5; var18 < var6; var18++) {
         for (int var19 = var7; var19 < var8; var19++) {
            for (int var20 = var9; var20 < var10; var20++) {
               var17.set(var18, var19, var20);
               FluidState var21 = this.zt.getEntityWorld().getFluidState(var17);
               if (var21.isIn(var1)) {
                  double var22 = var19 + var21.getHeight(this.zt.getEntityWorld(), var17);
                  if (var22 >= var4.minY) {
                     var14 = true;
                     var11 = Math.max(var22 - var4.minY, var11);
                     if (var13) {
                        Vec3d var24 = var21.getVelocity(this.zt.getEntityWorld(), var17);
                        if (var11 < 0.4) {
                           var24 = var24.multiply(var11);
                        }

                        var15 = var15.add(var24);
                        var16++;
                     }
                  }
               }
            }
         }
      }

      if (var15.length() > 0.0) {
         if (var16 > 0) {
            var15 = var15.multiply(1.0 / var16);
         }

         var15 = var15.multiply(var2);
         if (Math.abs(this.I1IllI1II1l11lI1IlIII1.x) < 0.003 && Math.abs(this.I1IllI1II1l11lI1IlIII1.z) < 0.003 && var15.length() < 0.0045) {
            var15 = var15.normalize().multiply(0.0045);
         }

         this.I1IllI1II1l11lI1IlIII1 = this.I1IllI1II1l11lI1IlIII1.add(var15);
      }

      this.zA.put(var1, var11);
      return var14;
   }

   private void I1111ll1Il1lll1II1l1I1llll1l11() {
      if (this.zy) {
         this.zy = this.llII11l1ll1IlllI1l11l() && this.ll1lIII1I1Il11III111llI1111() && !this.zt.hasVehicle();
      } else {
         this.zy = this.llII11l1ll1IlllI1l11l()
            && this.IIIl11IIIll()
            && !this.zt.hasVehicle()
            && this.zt.getEntityWorld().getFluidState(this.II1IIlI11I1IlIllIIIIII111lll1I(this.lIl11lIIIlI1lI1llll)).isIn(FluidTags.WATER);
      }
   }

   private void ll11l1II11IIIIII1l() {
      this.I1IllI1II1l11lI1IlIII1 = this.I1IllI1II1l11lI1IlIII1.add(0.0, -0.04F, 0.0);
   }

   private boolean IlIlII11I111II(boolean var1) {
      return false;
   }

   private double lII1l1Il1Il1IIIlI11I() {
      return this.lIl11lIIIlI1lI1llll.y + this.lIIlIlIlI1();
   }

   private float I1Illl111l11Illl1Il111(float var1) {
      return this.IIIlIIllI1I1lI111I11lIl1lIIl ? this.Il11I1l1ll1l11II11I1l1() * (0.21600002F / (var1 * var1 * var1)) : this.llIIIlI11II1IIIllllIIII11Il();
   }

   private boolean isBlockedFromSprinting() {
      return this.zt.isUsingItem() && !this.IlIlII11I111II().canSprint();
   }

   private Vec3d lIl11I1111lIll1lIll(Vec3d var1) {
      if (!this.Il1l1I1II11llI1ll1111()) {
         return var1;
      }

      this.l1lII1I1lllllI1IIl1lIIl1();
      double var2 = MathHelper.clamp(var1.x, -0.15F, 0.15F);
      double var4 = MathHelper.clamp(var1.z, -0.15F, 0.15F);
      double var6 = Math.max(var1.y, -0.15F);
      if (var6 < 0.0
         && !this.ChatReceiveEvent(this.II1IIlI11I1IlIllIIIIII111lll1I(this.lIl11lIIIlI1lI1llll)).isOf(Blocks.SCAFFOLDING)
         && this.lIllI1lIII()) {
         var6 = 0.0;
      }

      return new Vec3d(var2, var6, var4);
   }

   private double I1IlIl1lII1IIl11l1ll() {
      double var1 = this.zt.hasNoGravity() ? 0.0 : this.lIll1Il1lll111l11l1I1llllI(EntityAttributes.GRAVITY);
      return this.I1IllI1II1l11lI1IlIII1.y <= 0.0 && this.I1l11IIlIIIll1l1lI1II(StatusEffects.SLOW_FALLING) ? Math.min(var1, 0.01) : var1;
   }

   private boolean Illll1l1l1Il(double var1, double var3, double var5) {
      Box var7 = this.zv;
      return this.zt
         .getEntityWorld()
         .isSpaceEmpty(this.zt, new Box(var7.minX + var1, var7.minY - var5 - 1.0E-5, var7.minZ + var3, var7.maxX + var1, var7.minY, var7.maxZ + var3));
   }

   public static class II1Il11l111II11IIl extends Input {
      public boolean zE = false;
      public float zF;
      public float zG;
      public PlayerInput l1Il1lI11l;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private SimulatedPlayerInput.II1Il11l111II11IIl ll11llIllI1lI() {
         if (__avt == 23070) {
            SimulatedPlayerInput.II1Il11l111II11IIl var1 = new SimulatedPlayerInput.II1Il11l111II11IIl(this.l1Il1lI11l);
            var1.zE = this.zE;
            var1.zF = this.zF;
            var1.zG = this.zG;
            return var1;
         } else {
            throw new IllegalStateException();
         }
      }

      public void update() {
         if (__avt == 23070) {
            if (this.l1Il1lI11l.forward() != this.l1Il1lI11l.backward()) {
               this.zF = this.l1Il1lI11l.forward() ? 1.0F : -1.0F;
            } else {
               this.zF = 0.0F;
            }

            if (this.l1Il1lI11l.left() == this.l1Il1lI11l.right()) {
               this.zG = 0.0F;
            } else {
               this.zG = this.l1Il1lI11l.left() ? 1.0F : -1.0F;
            }
         } else {
            throw new IllegalStateException();
         }
      }

      public II1Il11l111II11IIl(PlayerInput var1) {
         this.l1Il1lI11l = var1;
      }

      public static SimulatedPlayerInput.II1Il11l111II11IIl lIIl11l111lIIl1ll(PlayerInput var0) {
         return new SimulatedPlayerInput.II1Il11l111II11IIl(var0);
      }

      public static SimulatedPlayerInput.II1Il11l111II11IIl NetRegionManager(PlayerEntity var0) {
         Vec3d var1 = var0.getEntityPos().subtract(new Vec3d(var0.lastX, var0.lastY, var0.lastZ));
         double var2 = var1.horizontalLengthSquared();
         PlayerInput var4 = new PlayerInput(false, false, false, false, !var0.isOnGround(), var0.isSneaking(), var0.isSprinting());
         if (var2 > 0.0025000000000000005) {
            double var5 = ll1ll1l11l1lllIIIIl1.IllI1l1l1(var1, var0.getYaw());
            double var7 = MathHelper.wrapDegrees(var5);
            var4 = ll1ll1l11l1lllIIIIl1.II1Il11l111II11IIl(var4, var7);
         }

         return new SimulatedPlayerInput.II1Il11l111II11IIl(var4);
      }

      public String toString() {
         return "SimulatedPlayerInput(forwards={"
            + this.l1Il1lI11l.forward()
            + "}, backwards={"
            + this.l1Il1lI11l.backward()
            + "}, left={"
            + this.l1Il1lI11l.left()
            + "}, right={"
            + this.l1Il1lI11l.right()
            + "}, jumping={"
            + this.l1Il1lI11l.jump()
            + "}, sprinting="
            + this.l1Il1lI11l.sprint()
            + ", slowDown="
            + this.l1Il1lI11l.sneak()
            + ")";
      }
   }
}
