package org.zenith.utility.mixin.entity;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.events.Event;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.authlib.GameProfile;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MovementType;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.I1I11lIII111lIll1;
import org.zenith.I1I1l1I11l;
import org.zenith.I1Illl111l11Illl1Il111;
import org.zenith.I1llIIIll1Il1l1lIlII1lIIl;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Rotation;
import org.zenith.PlayerTickEndEvent;
import org.zenith.MovementPacketEvent;
import org.zenith.IlllIl1IIII;
import org.zenith.PlayerTickEvent;
import org.zenith.ll11l1I1l1II;
import org.zenith.ll1IlIIl1l1lI11lI111l;
import org.zenith.client.modules.impl.misc.NoFriendDamage;
import org.zenith.client.modules.impl.misc.ViaFabricFix;

@Mixin(ClientPlayerEntity.class)
public abstract class MixinClientPlayerEntity extends AbstractClientPlayerEntity {
   @Shadow
   public Input input;
   @Shadow
   @Final
   protected MinecraftClient client;
   @Unique
   private float zenith$savedYaw;
   @Unique
   private float zenith$savedPitch;
   @Unique
   private boolean zenith$rotationPushed;

   public MixinClientPlayerEntity(ClientWorld var1, GameProfile var2) {
      super(var1, var2);
   }

   @Shadow
   protected abstract void sendSprintingPacket();

   @Shadow
   protected abstract void autoJump(float var1, float var2);

   @Inject(method = "tick()zoomSetting", at = @At("HEAD"))
   public void tick(CallbackInfo var1) {
      dispatchEvent(new PlayerTickEvent());
   }

   @Inject(method = "tick()zoomSetting", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;tick()zoomSetting", shift = Shift.AFTER))
   public void tickEnd(CallbackInfo var1) {
      dispatchEvent(new PlayerTickEndEvent());
   }

   @Inject(method = "sendMovementPackets()zoomSetting", at = @At("RETURN"))
   public void motion(CallbackInfo var1) {
      dispatchEvent(new MovementPacketEvent());
   }

   @Redirect(method = "sendMovementPackets()zoomSetting", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;sendSprintingPacket()zoomSetting"))
   public void invokeSprintUpdate(ClientPlayerEntity var1) {
      ll11l1I1l1II var2 = new ll11l1I1l1II();
      dispatchEvent(var2);
      if (!var2.isCancelled()) {
         this.sendSprintingPacket();
      }

      dispatchEvent(new I1Illl111l11Illl1Il111());
   }

   @Inject(method = "canSprint(Z)Z", at = @At("RETURN"), cancellable = true)
   private void zenith$canSprint(boolean var1, CallbackInfoReturnable<Boolean> var2) {
      I1llIIIll1Il1l1lIlII1lIIl var3 = new I1llIIIll1Il1l1lIlII1lIIl((Boolean)var2.getReturnValue());
      dispatchEvent(var3);
      var2.setReturnValue(var3.isCancelled() || var3.II1Illl11l1I1lIlIIIIllI1IIllI());
   }

   @ModifyExpressionValue(
      method = "shouldStopSprinting()Z",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/network/ClientPlayerEntity;collidedSoftly:Z")
   )
   private boolean zenith$legacySoftCollision(boolean var1) {
      return ViaFabricFix.Il1l11lII.isEnabled() ? false : var1;
   }

   @Inject(method = "pushOutOfBlocks(DD)zoomSetting", at = @At("HEAD"), cancellable = true)
   public void pushOutOfBlocks(double var1, double var3, CallbackInfo var5) {
      I1I11lIII111lIll1 var6 = new I1I11lIII111lIll1(I1I11lIII111lIll1.II1Il11l111II11IIl.lll1lI1Il1l1IlIl);
      dispatchEvent(var6);
      if (var6.isCancelled()) {
         var5.cancel();
      }
   }

   @ModifyExpressionValue(
      method = {"sendMovementPackets()zoomSetting", "tick()zoomSetting"},
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getYaw()F")
   )
   private float hookSilentRotationYaw(float var1) {
      Rotation var2 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II();
      return var2 == null ? var1 : var2.I1lIlI1lI11I1lIIII();
   }

   @ModifyExpressionValue(
      method = {"sendMovementPackets()zoomSetting", "tick()zoomSetting"},
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getPitch()F")
   )
   private float hookSilentRotationPitch(float var1) {
      Rotation var2 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II();
      return var2 == null ? var1 : var2.lIl11l1I1lllI1I1l();
   }

   @Redirect(
      method = "applyMovementSpeedFactors(Lnet/minecraft/util/math/Vec2f;)Lnet/minecraft/util/math/Vec2f;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z"),
      require = 0
   )
   private boolean onIsUsingItemRedirect(ClientPlayerEntity var1) {
      if (var1.isUsingItem()) {
         IlllIl1IIII var2 = new IlllIl1IIII();
         dispatchEvent(var2);
         return var1.isUsingItem() && var1.getVehicle() == null && !var2.isCancelled();
      } else {
         return var1.isUsingItem() && var1.getVehicle() == null;
      }
   }

   @Inject(method = "closeHandledScreen()zoomSetting", at = @At("HEAD"), cancellable = true)
   private void closeHandledScreenHook(CallbackInfo var1) {
      ll1IlIIl1l1lI11lI111l var2 = new ll1IlIIl1l1lI11lI111l(this.client.currentScreen);
      dispatchEvent(var2);
      if (var2.isCancelled()) {
         var1.cancel();
      }
   }

   @Inject(
      method = "move(Lnet/minecraft/entity/MovementType;Lnet/minecraft/util/math/Vec3d;)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;move(Lnet/minecraft/entity/MovementType;Lnet/minecraft/util/math/Vec3d;)zoomSetting"
      ),
      cancellable = true
   )
   public void onMoveHook(MovementType var1, Vec3d var2, CallbackInfo var3) {
      I1I1l1I11l var4 = new I1I1l1I11l(var2);
      dispatchEvent(var4);
      double var5 = this.getX();
      double var7 = this.getZ();
      super.move(var1, var4.IlIlIIIIIl1ll111());
      float var9 = (float)(this.getX() - var5);
      float var10 = (float)(this.getZ() - var7);
      this.autoJump(var9, var10);
      this.addDistanceMoved(MathHelper.hypot(var9, var10) * 0.6F);
      var3.cancel();
   }

   private static void dispatchEvent(Event var0) {
      EventManager.call(var0);
   }

   @Inject(method = "getCrosshairTarget(FLnet/minecraft/entity/Entity;)Lnet/minecraft/util/hit/HitResult;", at = @At("HEAD"))
   private void zenith$pushCrosshairRotation(float var1, Entity var2, CallbackInfoReturnable<HitResult> var3) {
      Rotation var4 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II();
      if (var4 != null && var2 == MinecraftClient.getInstance().player) {
         this.zenith$savedYaw = var2.getYaw();
         this.zenith$savedPitch = var2.getPitch();
         this.zenith$rotationPushed = true;
         var2.setYaw(var4.I1lIlI1lI11I1lIIII());
         var2.setPitch(var4.lIl11l1I1lllI1I1l());
      }
   }

   @Inject(method = "getCrosshairTarget(FLnet/minecraft/entity/Entity;)Lnet/minecraft/util/hit/HitResult;", at = @At("RETURN"))
   private void zenith$popCrosshairRotation(float var1, Entity var2, CallbackInfoReturnable<HitResult> var3) {
      if (this.zenith$rotationPushed) {
         this.zenith$rotationPushed = false;
         var2.setYaw(this.zenith$savedYaw);
         var2.setPitch(this.zenith$savedPitch);
      }
   }

   @ModifyExpressionValue(
      method = "getCrosshairTarget(Lnet/minecraft/entity/Entity;DDF)Lnet/minecraft/util/hit/HitResult;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getRotationVec(F)Lnet/minecraft/util/math/Vec3d;")
   )
   private static Vec3d zenith$crosshairRotationVector(Vec3d var0, Entity var1, double var2, double var4, float var6) {
      if (var1 != MinecraftClient.getInstance().player) {
         return var0;
      }

      Rotation var7 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II();
      return var7 != null ? var7.Il1I1llIIIlIlIllllllIIIlI1() : var0;
   }

   @ModifyExpressionValue(
      method = "getCrosshairTarget(Lnet/minecraft/entity/Entity;DDF)Lnet/minecraft/util/hit/HitResult;",
      at = @At(value = "FIELD", target = "Lnet/minecraft/predicate/entity/EntityPredicates;CAN_HIT:Ljava/util/function/Predicate;")
   )
   private static Predicate<Entity> zenith$noFriendDamage(Predicate<Entity> var0) {
      return !NoFriendDamage.Il1IlIlIlI1I1II111.isEnabled()
         ? var0
         : var1 -> var0.test(var1) && !II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var1);
   }
}
