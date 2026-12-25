package org.zenith.utility.mixin.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.l1Ill111l1ll1IlllIl11;
import org.zenith.lIl1lIll1IllIllllIl;
import org.zenith.llII1lI1I1l;
import org.zenith.client.modules.impl.misc.StreamerMode;
import org.zenith.client.modules.impl.movement.Speed;
import org.zenith.client.modules.impl.render.EntityESP;

@Mixin(PlayerEntityRenderer.class)
public class MixinPlayerEntityRenderer {
   @Inject(
      method = "updateRenderState(Lnet/minecraft/entity/PlayerLikeEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)zoomSetting",
      at = @At("RETURN")
   )
   private void zenith$hideGrimElytraGlidingPose(PlayerLikeEntity var1, PlayerEntityRenderState var2, float var3, CallbackInfo var4) {
      if (var1 == MinecraftClient.getInstance().player
         && Speed.l1IIII111Il.isEnabled()
         && Speed.l1IIII111Il.l1IlIll1lllIIl1IllII()
         && (var1.isGliding() || var1.getPose() == EntityPose.GLIDING)) {
         var2.isGliding = false;
         var2.glidingTicks = 0.0F;
         var2.leaningPitch = 0.0F;
         var2.pose = EntityPose.STANDING;
         var2.height = var1.getDimensions(EntityPose.STANDING).height();
         var2.width = var1.getDimensions(EntityPose.STANDING).width();
         var2.standingEyeHeight = var1.getEyeHeight(EntityPose.STANDING);
         var2.isInSneakingPose = false;
         var2.isSwimming = false;
         var2.applyFlyingRotation = false;
         var2.flyingRotation = 0.0F;
      }
   }

   @Inject(
      method = "renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)zoomSetting",
      at = @At("HEAD"),
      cancellable = true
   )
   public void render(PlayerEntityRenderState var1, MatrixStack var2, OrderedRenderCommandQueue var3, CameraRenderState var4, CallbackInfo var5) {
      if (EntityESP.dm.llIII1111ll1llIIll1111lI()) {
         var5.cancel();
      }

      if (lIl1lIll1IllIllllIl.CloudAvatarApi(var1.id)) {
         var5.cancel();
      }
   }

   @Inject(
      method = "updateRenderState(Lnet/minecraft/entity/PlayerLikeEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)zoomSetting",
      at = @At("TAIL")
   )
   private void zenith$hideCosmeticParts(PlayerLikeEntity var1, PlayerEntityRenderState var2, float var3, CallbackInfo var4) {
      ((llII1lI1I1l)var2).zenith$setProfileName(var1 instanceof PlayerEntity var5 ? var5.getGameProfile().name() : null);
      l1Ill111l1ll1IlllIl11.MojangApi(var2);
      var2.displayName = StreamerMode.IlIII1IIlIlll.MojangApi(var2.displayName);
      var2.playerName = StreamerMode.IlIII1IIlIlll.MojangApi(var2.playerName);
   }
}
