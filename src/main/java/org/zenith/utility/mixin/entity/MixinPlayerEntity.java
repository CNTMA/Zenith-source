package org.zenith.utility.mixin.entity;

import com.darkmagician6.eventapi.EventManager;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.I1I11lIII111lIll1;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Rotation;
import org.zenith.IIl1111llIIIl1lII1lIlI;
import org.zenith.AttackEntityEvent;
import org.zenith.base.bot.world.BotWorld;
import org.zenith.client.modules.impl.misc.FastBreak;
import org.zenith.client.modules.impl.movement.AutoSprint;

@Mixin(PlayerEntity.class)
public abstract class MixinPlayerEntity {
   @Unique
   private boolean zenith$inBotWorld() {
      return ((PlayerEntity)this).getEntityWorld() instanceof BotWorld;
   }

   @Inject(method = "isPushedByFluids()Z", at = @At("HEAD"), cancellable = true)
   public void isPushedByFluids(CallbackInfoReturnable<Boolean> var1) {
      if (!this.zenith$inBotWorld()) {
         I1I11lIII111lIll1 var2 = new I1I11lIII111lIll1(I1I11lIII111lIll1.II1Il11l111II11IIl.IlII1lIIlII1lIl);
         EventManager.call(var2);
         if (var2.isCancelled()) {
            var1.setReturnValue(false);
         }
      }
   }

   @Redirect(
      method = "travel(Lnet/minecraft/util/math/Vec3d;)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;getRotationVector()Lnet/minecraft/util/math/Vec3d;")
   )
   public Vec3d fixSwing(PlayerEntity var1) {
      return this != MinecraftClient.getInstance().player
         ? var1.getRotationVector()
         : II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII().Il1I1llIIIlIlIllllllIIIlI1();
   }

   @Redirect(
      method = "knockbackTarget(Lnet/minecraft/entity/Entity;FLnet/minecraft/util/math/Vec3d;)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/Vec3d;multiply(DDD)Lnet/minecraft/util/math/Vec3d;")
   )
   private Vec3d hookSlowVelocity(Vec3d var1, double var2, double var4, double var6) {
      if (this == MinecraftClient.getInstance().player && AutoSprint.Il1II1I1Illlll.isEnabled() && AutoSprint.Il1II1I1Illlll.II1l1l1lI1111()) {
         var2 = var6 = AutoSprint.Il1II1I1Illlll.l1lIIIlIllIlII1IIIlII1l1l1();
      }

      return var1.multiply(var2, var4, var6);
   }

   @WrapWithCondition(
      method = "knockbackTarget(Lnet/minecraft/entity/Entity;FLnet/minecraft/util/math/Vec3d;)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;setSprinting(Z)zoomSetting", ordinal = 0)
   )
   private boolean hookSlowVelocity(PlayerEntity var1, boolean var2) {
      return this != MinecraftClient.getInstance().player ? true : AutoSprint.Il1II1I1Illlll.isEnabled() && AutoSprint.Il1II1I1Illlll.II1l1l1lI1111() || var2;
   }

   @ModifyExpressionValue(
      method = "attack(Lnet/minecraft/entity/Entity;)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;isSprinting()Z")
   )
   private boolean hookSlowVelocity(boolean var1) {
      return this == MinecraftClient.getInstance().player && AutoSprint.Il1II1I1Illlll.isEnabled() && AutoSprint.Il1II1I1Illlll.II1l1l1lI1111()
         ? MinecraftClient.getInstance().player.isSprinting()
         : var1;
   }

   @Inject(method = "getBlockInteractionRange()D", at = @At("RETURN"), cancellable = true)
   public void reachBlock(CallbackInfoReturnable<Double> var1) {
      if (this == MinecraftClient.getInstance().player && IIl1111llIIIl1lII1lIlI.IIll1llIllIl1.active()) {
         var1.setReturnValue(IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl(IIl1111llIIIl1lII1lIlI.IIll1llIllIl1, (Double)var1.getReturnValue()));
      }
   }

   @Inject(method = "attack(Lnet/minecraft/entity/Entity;)zoomSetting", at = @At("RETURN"))
   public void eventAttackEnd(Entity var1, CallbackInfo var2) {
      if (!this.zenith$inBotWorld()) {
         EventManager.call(new AttackEntityEvent(var1, AttackEntityEvent.II1Il11l111II11IIl.llII1111IIl1lIl1));
      }
   }

   @Inject(method = "attack(Lnet/minecraft/entity/Entity;)zoomSetting", at = @At("HEAD"))
   public void eventAttackHEad(Entity var1, CallbackInfo var2) {
      if (!this.zenith$inBotWorld()) {
         EventManager.call(new AttackEntityEvent(var1, AttackEntityEvent.II1Il11l111II11IIl.I1l111l1ll11lIl1lIl));
      }
   }

   @Inject(method = "getEntityInteractionRange()D", at = @At("RETURN"), cancellable = true)
   public void reach(CallbackInfoReturnable<Double> var1) {
      if (this == MinecraftClient.getInstance().player && IIl1111llIIIl1lII1lIlI.IIII1II1IIII11II1.active()) {
         var1.setReturnValue(IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl(IIl1111llIIIl1lII1lIlI.IIII1II1IIII11II1, (Double)var1.getReturnValue()));
      }
   }

   @ModifyExpressionValue(
      method = "knockbackTarget(Lnet/minecraft/entity/Entity;FLnet/minecraft/util/math/Vec3d;)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;getYaw()F")
   )
   private float hookFixRotation(float var1) {
      if (this != MinecraftClient.getInstance().player) {
         return var1;
      }

      Rotation var2 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II();
      return var2 == null ? var1 : var2.I1lIlI1lI11I1lIIII();
   }

   @ModifyConstant(method = "getBlockBreakingSpeed(Lnet/minecraft/block/BlockState;)F", constant = @Constant(floatValue = 5.0F))
   private float zenith$airBreakDivisor(float var1) {
      return this != MinecraftClient.getInstance().player ? var1 : FastBreak.l11l1111111I11l11l1IIIlllI1.IIlIlIl11II1I(var1);
   }
}
