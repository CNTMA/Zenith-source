package org.zenith.base.figura.mixin.render;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import net.minecraft.class_10042;
import net.minecraft.class_1058;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1921;
import net.minecraft.class_310;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_583;
import net.minecraft.class_922;
import net.minecraft.class_11683.class_11792;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.ducks.FiguraEntityRenderStateExtension;
import org.zenith.base.figura.math.matrix.FiguraMat4;
import org.zenith.base.figura.model.rendering.EntityRenderMode;
import org.zenith.base.figura.model.rendering.PartFilterScheme;
import org.zenith.base.figura.render.FiguraModelEdits;
import org.zenith.base.figura.render.FiguraRenderFrames;

@Mixin(class_922.class)
public abstract class LivingEntityRendererMixin<T extends class_1309, S extends class_10042, M extends class_583<? super S>> {
   @Unique
   private static final String RENDER = "render(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V";
   @Unique
   private final Deque<FiguraRenderFrames.Living> figura$frames = new ArrayDeque<>();

   @Shadow
   protected abstract boolean method_4056(S var1);

   @Shadow
   protected abstract float method_23185(S var1);

   @Shadow
   public abstract M method_4038();

   @Inject(
      method = "method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V",
      at = @At("HEAD")
   )
   private void figura$beginRender(S state, class_4587 matrices, class_11659 queue, class_12075 camera, CallbackInfo ci) {
      FiguraEntityRenderStateExtension extension = (FiguraEntityRenderStateExtension)state;
      List<Avatar> avatars = List.copyOf(AvatarManager.getAvatars(extension.figura$getEntityUuid()));
      List<Avatar> weapons = AvatarManager.getWeaponAvatars(extension.figura$getEntityUuid());
      Matrix4f pose = avatars.isEmpty() && weapons.isEmpty() ? null : new Matrix4f(matrices.method_23760().method_23761());
      this.figura$frames.push(new FiguraRenderFrames.Living(avatars, weapons, pose));
   }

   @WrapOperation(
      method = "method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11659;method_73490(Lnet/minecraft/class_3879;Ljava/lang/Object;Lnet/minecraft/class_4587;Lnet/minecraft/class_1921;IIILnet/minecraft/class_1058;ILnet/minecraft/class_11683$class_11792;)V"
      )
   )
   private void figura$submitBody(
      class_11659 queue,
      class_3879<?> model,
      Object state,
      class_4587 matrices,
      class_1921 layer,
      int light,
      int overlay,
      int color,
      class_1058 sprite,
      int outline,
      class_11792 crumbling,
      Operation<Void> original
   ) {
      FiguraRenderFrames.Living frame = this.figura$frames.peek();
      if (frame != null && !frame.avatars.isEmpty() && model instanceof class_583<?> entityModel) {
         FiguraModelEdits.submitWith(
            FiguraModelEdits.vanillaParts(frame.avatars, avatar -> avatar.luaRuntime.vanilla_model.PLAYER, entityModel),
            () -> original.call(new Object[]{queue, model, state, matrices, layer, light, overlay, color, sprite, outline, crumbling})
         );
      } else {
         original.call(new Object[]{queue, model, state, matrices, layer, light, overlay, color, sprite, outline, crumbling});
      }
   }

   @Inject(
      method = "method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_583;method_2819(Ljava/lang/Object;)V", shift = Shift.AFTER)
   )
   private void figura$renderAvatars(S state, class_4587 matrices, class_11659 queue, class_12075 camera, CallbackInfo ci) {
      FiguraRenderFrames.Living frame = this.figura$frames.peek();
      if (frame != null && !frame.processed) {
         frame.processed = true;
         List<Avatar> avatars = frame.avatars;
         List<Avatar> weapons = frame.weapons;
         if (frame.initialPose != null && (!avatars.isEmpty() || !weapons.isEmpty())) {
            FiguraEntityRenderStateExtension extension = (FiguraEntityRenderStateExtension)state;
            class_1297 entity = figura$resolveEntity(extension);
            if (entity != null) {
               boolean showBody = this.method_4056(state);
               boolean translucent = !showBody && !state.field_53461;
               boolean glowing = !showBody && state.method_72997();
               boolean invisible = !showBody && !translucent && !glowing;
               PartFilterScheme filter = invisible ? PartFilterScheme.PIVOTS : PartFilterScheme.MODEL;
               int overlay = class_922.method_23622(state, this.method_23185(state));
               float tickDelta = extension.figura$getTickDelta();
               FiguraMat4 poseMatrix = new FiguraMat4().set(new Matrix4f(frame.initialPose).invert().mul(matrices.method_23760().method_23761()));
               class_922<?, ?, ?> renderer = (class_922<?, ?, ?>)this;
               class_583<?> model = this.method_4038();

               for (Avatar avatar : avatars) {
                  avatar.prepareEntity(entity);
                  if (avatar.luaRuntime != null) {
                     avatar.luaRuntime.vanilla_model.PLAYER.save(model);
                     avatar.luaRuntime.vanilla_model.PLAYER.preTransform(model);
                     frame.vanillaTransformed = true;
                  }
               }

               for (Avatar avatar : avatars) {
                  figura$useFallbackMode(avatar);
                  avatar.renderEvent(tickDelta, poseMatrix);
                  avatar.render(
                     entity,
                     state.field_53447,
                     tickDelta,
                     translucent ? 0.15F : 1.0F,
                     matrices,
                     queue,
                     state.field_61820,
                     overlay,
                     renderer,
                     filter,
                     translucent,
                     glowing
                  );
                  avatar.postRenderEvent(tickDelta, poseMatrix);
               }

               for (Avatar avatar : avatars) {
                  if (avatar.luaRuntime != null) {
                     avatar.luaRuntime.vanilla_model.PLAYER.posTransform(model);
                  }
               }

               for (Avatar avatar : weapons) {
                  avatar.prepareEntity(entity);
                  figura$useFallbackMode(avatar);
                  avatar.renderEvent(tickDelta, poseMatrix);
                  avatar.postRenderEvent(tickDelta, poseMatrix);
               }
            }
         }
      }
   }

   @Inject(
      method = "method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4587;method_22909()V")
   )
   private void figura$restoreVanillaModel(S state, class_4587 matrices, class_11659 queue, class_12075 camera, CallbackInfo ci) {
      FiguraRenderFrames.Living frame = this.figura$frames.poll();
      if (frame != null && frame.vanillaTransformed) {
         class_583<?> model = this.method_4038();

         for (int i = frame.avatars.size() - 1; i >= 0; i--) {
            Avatar avatar = frame.avatars.get(i);
            if (avatar.luaRuntime != null) {
               avatar.luaRuntime.vanilla_model.PLAYER.restore(model);
            }
         }
      }
   }

   @Unique
   private static class_1297 figura$resolveEntity(FiguraEntityRenderStateExtension extension) {
      class_310 client = class_310.method_1551();
      if (client.field_1687 == null) {
         return null;
      }

      class_1297 entity = client.field_1687.method_8469(extension.figura$getEntityId());
      if (entity == null && client.field_1724 != null && client.field_1724.method_5667().equals(extension.figura$getEntityUuid())) {
         entity = client.field_1724;
      }

      return entity;
   }

   @Unique
   private static void figura$useFallbackMode(Avatar avatar) {
      if (avatar.renderMode == EntityRenderMode.OTHER) {
         avatar.renderMode = EntityRenderMode.RENDER;
      }
   }
}
