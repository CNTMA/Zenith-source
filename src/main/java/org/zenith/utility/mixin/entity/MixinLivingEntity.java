package org.zenith.utility.mixin.entity;

import com.darkmagician6.eventapi.EventManager;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.I11lI1Il11IllIlIl11I;
import org.zenith.I1I11lIII111lIll1;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Rotation;
import org.zenith.IIl111l1IIl11I1IIII11;
import org.zenith.IllI1IIIllIll111l;
import org.zenith.RotationManager;
import org.zenith.lII1llllIIIl111IllIlI;
import org.zenith.Globals;
import org.zenith.base.bot.world.BotWorld;
import org.zenith.client.modules.impl.movement.ElytraBooster;
import org.zenith.client.modules.impl.movement.ElytraTarget;
import org.zenith.client.modules.impl.movement.GrimGlide;
import org.zenith.client.modules.impl.render.SwingAnimation;

@Mixin(LivingEntity.class)
public class MixinLivingEntity implements I11lI1Il11IllIlIl11I, Globals {
   @Unique
   float safeYaw = 0.0F;
   @Unique
   float safePitch = 0.0F;
   @Unique
   private double serverX;
   @Unique
   private double serverY;
   @Unique
   private double serverZ;
   @Unique
   double prevServerX;
   @Unique
   double prevServerY;
   @Unique
   double prevServerZ;
   @Unique
   private static final long SERVER_DELTA_MAX_AGE = 4L;
   @Unique
   private static final double SERVER_DELTA_MAX_SQ = 100.0;
   @Unique
   private boolean serverPosTracked;
   @Unique
   private long serverPosTime;

   @Inject(method = "jump()zoomSetting", at = @At("HEAD"), cancellable = true)
   private void zenith$jumpPre(CallbackInfo var1) {
      if (this == GC.player) {
         IllI1IIIllIll111l var2 = new IllI1IIIllIll111l();
         EventManager.call(var2);
         if (var2.isCancelled()) {
            var1.cancel();
         }
      }
   }

   @Inject(method = "jump()zoomSetting", at = @At("RETURN"))
   public void replaceMovePacketPitche3(CallbackInfo var1) {
      if (this == GC.player) {
         EventManager.call(new IIl111l1IIl11I1IIII11());
      }
   }

   @ModifyVariable(method = "jump()zoomSetting", at = @At("STORE"), ordinal = 1)
   private float hookJumpSprintRadians(float var1) {
      if (this != GC.player) {
         return var1;
      }

      Rotation var2 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II();
      return var2 == null ? var1 : var2.I1lIlI1lI11I1lIIII() * (float) (Math.PI / 180.0);
   }

   @Inject(
      method = "tickMovement()zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;travel(Lnet/minecraft/util/math/Vec3d;)zoomSetting", shift = Shift.AFTER)
   )
   public void gownso(CallbackInfo var1) {
      if (this == GC.player && II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II() != null) {
         GC.player.setYaw(this.safeYaw);
         GC.player.setPitch(this.safePitch);
      }
   }

   @Inject(method = "tickMovement()zoomSetting", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;travel(Lnet/minecraft/util/math/Vec3d;)zoomSetting"))
   public void replaceMo(CallbackInfo var1) {
      if (this == GC.player) {
         GC.player.setVelocity(ElytraBooster.lIIllII1l1I1IlI11II1l1I1IllIII.l1I1lI1I11(GC.player.getVelocity()));
         if (II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II() != null) {
            Rotation var2 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II();
            this.safeYaw = GC.player.getYaw();
            this.safePitch = GC.player.getPitch();
            GC.player.setYaw(var2.I1lIlI1lI11I1lIIII());
            GC.player.setPitch(var2.lIl11l1I1lllI1I1l());
         }
      }
   }

   @Inject(method = "calcGlidingVelocity(Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;", at = @At("RETURN"), cancellable = true)
   private void hookLightningGrimPlayerTick(Vec3d var1, CallbackInfoReturnable<Vec3d> var2) {
      if (this == MinecraftClient.getInstance().player) {
         RotationManager var3 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter();
         Rotation var4 = var3.II1lllll1Il1Il11II();
         Vec3d var5 = var4 == null ? MinecraftClient.getInstance().player.getRotationVector() : var4.Il1I1llIIIlIlIllllllIIIlI1();
         Rotation var6 = var3.I1IllIIlI1lI1111IllI();
         Vec3d var7 = var6 == null ? var5 : var6.Il1I1llIIIlIlIllllllIIIlI1();
         Vec3d var8 = ElytraBooster.lIIllII1l1I1IlI11II1l1I1IllIII.II1Il11l111II11IIl(var1, (Vec3d)var2.getReturnValue(), var5, var7);
         var8 = GrimGlide.I111lllIl1IlII11111lll.l1I1IlllIlI(var1, var8, var5);
         var8 = ElytraTarget.lIll1lI1lI1II11lllI.l1I1IlllIlI(var1, var8, var5);
         var2.setReturnValue(var8);
      }
   }

   @ModifyExpressionValue(
      method = "calcGlidingVelocity(Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getPitch()F")
   )
   private float hookModifyFallFlyingPitch(float var1) {
      if (this != MinecraftClient.getInstance().player) {
         return var1;
      }

      Rotation var2 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II();
      return var2 == null ? var1 : var2.lIl11l1I1lllI1I1l();
   }

   @ModifyExpressionValue(
      method = "calcGlidingVelocity(Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getRotationVector()Lnet/minecraft/util/math/Vec3d;")
   )
   private Vec3d hookModifyFallFlyingRotationVector(Vec3d var1) {
      if (this != MinecraftClient.getInstance().player) {
         return var1;
      }

      Rotation var2 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II();
      return var2 == null ? var1 : var2.Il1I1llIIIlIlIllllllIIIlI1();
   }

   @ModifyReturnValue(method = "getHandSwingDuration()I", at = @At("RETURN"))
   private int modifySwingDuration(int var1) {
      SwingAnimation var2 = SwingAnimation.ko;
      return (LivingEntity)this == MinecraftClient.getInstance().player && var2.active() ? var2.I1ll1lllIII11l1(var1) : var1;
   }

   @Inject(method = "onDeath(Lnet/minecraft/entity/damage/DamageSource;)zoomSetting", at = @At("HEAD"), cancellable = true)
   public void onDead(DamageSource var1, CallbackInfo var2) {
      if (!(((LivingEntity)this).getEntityWorld() instanceof BotWorld)) {
         EventManager.call(new lII1llllIIIl111IllIlI((LivingEntity)this));
      }
   }

   @Inject(method = "isPushable()Z", at = @At("HEAD"), cancellable = true)
   public void isPushable(CallbackInfoReturnable<Boolean> var1) {
      if (!(((LivingEntity)this).getEntityWorld() instanceof BotWorld)) {
         I1I11lIII111lIll1 var2 = new I1I11lIII111lIll1(I1I11lIII111lIll1.II1Il11l111II11IIl.I1IIlll111);
         EventManager.call(var2);
         if (var2.isCancelled()) {
            var1.setReturnValue(false);
         }
      }
   }

   @Override
   public double zenithDLC$getPrevServerX() {
      return this.prevServerX;
   }

   @Override
   public double zenithDLC$getPrevServerY() {
      return this.prevServerY;
   }

   @Override
   public double zenithDLC$getPrevServerZ() {
      return this.prevServerZ;
   }

   @Override
   public void zenithDLC$trackServerPos(double var1, double var3, double var5) {
      if (this.serverPosTracked) {
         this.prevServerX = this.serverX;
         this.prevServerY = this.serverY;
         this.prevServerZ = this.serverZ;
      } else {
         this.prevServerX = var1;
         this.prevServerY = var3;
         this.prevServerZ = var5;
         this.serverPosTracked = true;
      }

      this.serverX = var1;
      this.serverY = var3;
      this.serverZ = var5;
      this.serverPosTime = ((LivingEntity)this).getEntityWorld().getTime();
   }

   @Override
   public Vec3d zenithDLC$getServerDelta() {
      if (this.serverPosTracked && ((LivingEntity)this).getEntityWorld().getTime() - this.serverPosTime <= 4L) {
         Vec3d var1 = new Vec3d(this.serverX - this.prevServerX, this.serverY - this.prevServerY, this.serverZ - this.prevServerZ);
         return var1.lengthSquared() > 100.0 ? Vec3d.ZERO : var1;
      } else {
         return Vec3d.ZERO;
      }
   }

   @Override
   public int zenithDLC$getServerPosAge() {
      return !this.serverPosTracked ? -1 : (int)Math.max(0L, ((LivingEntity)this).getEntityWorld().getTime() - this.serverPosTime);
   }
}
