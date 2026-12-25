package org.zenith.utility.mixin.render;

import com.darkmagician6.eventapi.EventManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.I1IIlll1lIlI11lll11l11lI1l;
import org.zenith.Rotation;
import org.zenith.ll1lI1l111lllllI1;
import org.zenith.client.modules.impl.movement.Speed;

@Mixin(Camera.class)
public abstract class MixinCamera {
   @Shadow
   private Vec3d pos;
   @Shadow
   private Entity focusedEntity;
   @Shadow
   @Final
   private Mutable blockPos;
   @Shadow
   private float yaw;
   @Shadow
   private float pitch;
   @Shadow
   private float cameraY;
   @Shadow
   private float lastCameraY;

   @Shadow
   protected abstract void setRotation(float var1, float var2);

   @Shadow
   protected abstract void moveBy(float var1, float var2, float var3);

   @Shadow
   protected abstract float clipToSpace(float var1);

   @Inject(method = "updateEyeHeight()zoomSetting", at = @At("HEAD"), cancellable = true)
   private void zenith$keepStandingCameraHeight(CallbackInfo var1) {
      if (this.focusedEntity instanceof ClientPlayerEntity var2
         && var2 == MinecraftClient.getInstance().player
         && Speed.l1IIII111Il.isEnabled()
         && Speed.l1IIII111Il.l1IlIll1lllIIl1IllII()) {
         float var4 = var2.getEyeHeight(EntityPose.STANDING);
         this.cameraY = var4;
         this.lastCameraY = var4;
         var1.cancel();
      }
   }

   @Inject(
      method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setPos(DDD)zoomSetting", shift = Shift.AFTER),
      cancellable = true
   )
   private void updateHook(World var1, Entity var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      I1IIlll1lIlI11lll11l11lI1l var7 = new I1IIlll1lIlI11lll11l11lI1l(false, zenith$vanillaDistance(var2), new Rotation(this.yaw, this.pitch));
      EventManager.call(var7);
      Rotation var8 = var7.I11l111111();
      if (var7.isCancelled() && var2 instanceof ClientPlayerEntity var9 && !var9.isSleeping() && var3) {
         float var10 = var4 ? -var8.lIl11l1I1lllI1I1l() : var8.lIl11l1I1lllI1I1l();
         float var11 = var8.I1lIlI1lI11I1lIIII() - (var4 ? 180 : 0);
         float var12 = var7.II1l11I11I1IIlIlII11l11l();
         this.setRotation(var11, var10);
         this.moveBy(var7.lI1llIl1lI1Il11lll11ll1I11l1() ? -var12 : -this.clipToSpace(var12), 0.0F, 0.0F);
         var6.cancel();
      }
   }

   @Unique
   private static float zenith$vanillaDistance(Entity var0) {
      float var1 = 1.0F;
      float var2 = 4.0F;
      if (var0 instanceof LivingEntity var3) {
         var1 = var3.getScale();
         var2 = (float)var3.getAttributeValue(EntityAttributes.CAMERA_DISTANCE);
      }

      float var7 = var1;
      float var4 = var2;
      if (var0.hasVehicle() && var0.getVehicle() instanceof LivingEntity var5) {
         var7 = var5.getScale();
         var4 = (float)var5.getAttributeValue(EntityAttributes.CAMERA_DISTANCE);
      }

      return Math.max(var1 * var2, var7 * var4);
   }

   @Inject(method = "setPos(Lnet/minecraft/util/math/Vec3d;)zoomSetting", at = @At("HEAD"), cancellable = true)
   private void posHook(Vec3d var1, CallbackInfo var2) {
      ll1lI1l111lllllI1 var3 = new ll1lI1l111lllllI1(var1);
      EventManager.call(var3);
      this.pos = var1 = var3.l111Illlll11I1IIIl();
      this.blockPos.set(var1.x, var1.y, var1.z);
      var2.cancel();
   }
}
