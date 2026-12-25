package org.zenith.base.figura.mixin.render;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import java.util.Collection;
import net.minecraft.class_10017;
import net.minecraft.class_11658;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_761;
import net.minecraft.class_898;
import net.minecraft.class_9779;
import net.minecraft.class_9922;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.ducks.FiguraEntityRenderStateExtension;
import org.zenith.base.figura.model.rendering.EntityRenderMode;

@Mixin(class_761.class)
public abstract class WorldRendererMixin {
   @Shadow
   @Final
   private class_898 field_4109;

   @Inject(
      method = "method_22710(Lnet/minecraft/class_9922;Lnet/minecraft/class_9779;ZLnet/minecraft/class_4184;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
      at = @At("HEAD")
   )
   private void figura$beginWorldRender(
      class_9922 allocator,
      class_9779 tickCounter,
      boolean renderBlockOutline,
      class_4184 camera,
      Matrix4f positionMatrix,
      Matrix4f basicProjectionMatrix,
      Matrix4f projectionMatrix,
      GpuBufferSlice fogBuffer,
      Vector4f fogColor,
      boolean renderSky,
      CallbackInfo ci
   ) {
      float tickDelta = tickCounter.method_60637(false);

      for (Avatar avatar : AvatarManager.getAllAvatars()) {
         avatar.worldRenderEvent(tickDelta);
      }
   }

   @Inject(
      method = "method_22710(Lnet/minecraft/class_9922;Lnet/minecraft/class_9779;ZLnet/minecraft/class_4184;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
      at = @At("RETURN")
   )
   private void figura$endWorldRender(
      class_9922 allocator,
      class_9779 tickCounter,
      boolean renderBlockOutline,
      class_4184 camera,
      Matrix4f positionMatrix,
      Matrix4f basicProjectionMatrix,
      Matrix4f projectionMatrix,
      GpuBufferSlice fogBuffer,
      Vector4f fogColor,
      boolean renderSky,
      CallbackInfo ci
   ) {
      float tickDelta = tickCounter.method_60637(false);

      for (Avatar avatar : AvatarManager.getAllAvatars()) {
         avatar.postWorldRenderEvent(tickDelta);
      }
   }

   @Inject(
      method = "method_72916(Lnet/minecraft/class_4587;Lnet/minecraft/class_11658;Lnet/minecraft/class_11659;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_898;method_72976(Lnet/minecraft/class_10017;Lnet/minecraft/class_12075;DDDLnet/minecraft/class_4587;Lnet/minecraft/class_11659;)V"
      )
   )
   private void figura$renderWorldParts(class_4587 matrices, class_11658 renderStates, class_11659 queue, CallbackInfo ci, @Local class_10017 state) {
      FiguraEntityRenderStateExtension extension = (FiguraEntityRenderStateExtension)state;
      if (extension.figura$getEntityUuid() != null) {
         Collection<Avatar> avatars = AvatarManager.getAvatars(extension.figura$getEntityUuid());
         if (!avatars.isEmpty()) {
            class_310 client = class_310.method_1551();
            class_1297 entity = client.field_1687 == null ? null : client.field_1687.method_8469(extension.figura$getEntityId());
            if (entity != null) {
               class_243 camera = renderStates.field_63082.field_63078;
               float tickDelta = extension.figura$getTickDelta();
               int light = this.field_4109.method_23839(entity, tickDelta);

               for (Avatar avatar : avatars) {
                  avatar.prepareEntity(entity);
                  avatar.renderMode = EntityRenderMode.RENDER;
                  avatar.worldRender(entity, camera.field_1352, camera.field_1351, camera.field_1350, matrices, queue, light, tickDelta, EntityRenderMode.WORLD);
               }
            }
         }
      }
   }
}
