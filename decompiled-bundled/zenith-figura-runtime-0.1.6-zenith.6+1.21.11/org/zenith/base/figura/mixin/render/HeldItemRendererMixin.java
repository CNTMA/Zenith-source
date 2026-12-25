package org.zenith.base.figura.mixin.render;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import net.minecraft.class_10442;
import net.minecraft.class_10444;
import net.minecraft.class_11659;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_759;
import net.minecraft.class_804;
import net.minecraft.class_811;
import net.minecraft.class_9334;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarLayer;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.lua.api.world.ItemStackAPI;
import org.zenith.base.figura.math.matrix.FiguraMat4;
import org.zenith.base.figura.model.rendering.EntityRenderMode;
import org.zenith.base.figura.render.FiguraItemTransforms;

@Mixin(class_759.class)
public abstract class HeldItemRendererMixin {
   @Shadow
   private class_1799 field_4047;
   @Shadow
   @Final
   private class_10442 field_55548;
   @Unique
   private final Deque<List<Avatar>> figura$firstPersonFrames = new ArrayDeque<>();
   @Unique
   private final class_10444 figura$itemState = new class_10444();

   @Shadow
   protected abstract void method_3219(class_4587 var1, class_11659 var2, int var3, float var4, float var5, class_1306 var6);

   @Inject(method = "method_22976(FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_746;I)V", at = @At("HEAD"))
   private void figura$beginFirstPerson(float tickDelta, class_4587 matrices, class_11659 queue, class_746 player, int light, CallbackInfo ci) {
      List<Avatar> avatars = AvatarManager.getLayers(player.method_5667());
      this.figura$firstPersonFrames.push(avatars);
      FiguraMat4 pose = new FiguraMat4().set(matrices.method_23760().method_23761());

      for (Avatar avatar : avatars) {
         avatar.renderMode = EntityRenderMode.FIRST_PERSON;
         avatar.renderEvent(tickDelta, pose);
      }
   }

   @Inject(method = "method_22976(FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_746;I)V", at = @At("RETURN"))
   private void figura$endFirstPerson(float tickDelta, class_4587 matrices, class_11659 queue, class_746 player, int light, CallbackInfo ci) {
      List<Avatar> avatars = this.figura$firstPersonFrames.poll();
      if (avatars != null) {
         FiguraMat4 pose = new FiguraMat4().set(matrices.method_23760().method_23761());

         for (Avatar avatar : avatars) {
            avatar.postRenderEvent(tickDelta, pose);
         }
      }
   }

   @Inject(
      method = "method_3228(Lnet/minecraft/class_742;FFLnet/minecraft/class_1268;FLnet/minecraft/class_1799;FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void figura$applyFirstPersonVisibility(
      class_742 player,
      float tickDelta,
      float pitch,
      class_1268 hand,
      float swingProgress,
      class_1799 item,
      float equipProgress,
      class_4587 matrices,
      class_11659 queue,
      int light,
      CallbackInfo ci
   ) {
      if (!player.method_31550()) {
         List<Avatar> bodies = AvatarManager.getAvatars(player.method_5667(), AvatarLayer.BODY);
         List<Avatar> items = AvatarManager.getItemAvatars(player.method_5667());
         if (!bodies.isEmpty() || !items.isEmpty()) {
            boolean main = hand == class_1268.field_5808;
            class_1306 arm = main ? player.method_6068() : player.method_6068().method_5928();
            boolean willRenderItem = !item.method_7960();
            boolean willRenderArm = !willRenderItem && main
               || item.method_57826(class_9334.field_49646)
               || !willRenderItem && this.field_4047.method_57826(class_9334.field_49646);
            boolean hideArm = false;
            boolean forceArm = false;

            for (Avatar avatar : bodies) {
               if (avatar.luaRuntime != null) {
                  Boolean armVisible = arm == class_1306.field_6182 ? avatar.luaRuntime.renderer.renderLeftArm : avatar.luaRuntime.renderer.renderRightArm;
                  hideArm |= Boolean.FALSE.equals(armVisible);
                  forceArm |= Boolean.TRUE.equals(armVisible);
               }
            }

            boolean hideItem = false;

            for (Avatar avatar : items) {
               if (avatar.luaRuntime != null) {
                  hideItem |= !(arm == class_1306.field_6182 ? avatar.luaRuntime.vanilla_model.LEFT_ITEM : avatar.luaRuntime.vanilla_model.RIGHT_ITEM)
                     .checkVisible();
               }
            }

            if (willRenderArm && !willRenderItem && hideArm) {
               ci.cancel();
            } else {
               if (!willRenderArm && !player.method_5767() && forceArm) {
                  matrices.method_22903();
                  this.method_3219(matrices, queue, light, equipProgress, swingProgress, arm);
                  matrices.method_22909();
               }

               if (willRenderItem && hideItem) {
                  ci.cancel();
               }
            }
         }
      }
   }

   @Inject(
      method = "method_3233(Lnet/minecraft/class_1309;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void figura$replaceItem(class_1309 entity, class_1799 stack, class_811 mode, class_4587 matrices, class_11659 queue, int light, CallbackInfo ci) {
      if (entity != null && !stack.method_7960()) {
         List<Avatar> avatars = AvatarManager.getItemAvatars(entity.method_5667());
         if (!avatars.isEmpty()) {
            this.field_55548.method_65598(this.figura$itemState, stack, mode, entity.method_73183(), entity, entity.method_5628() + mode.ordinal());
            class_804 transform = FiguraItemTransforms.of(this.figura$itemState);
            boolean replaced = false;

            for (Avatar avatar : avatars) {
               replaced |= avatar.itemRenderEvent(
                  ItemStackAPI.verify(stack),
                  mode.name(),
                  FiguraItemTransforms.pos(transform),
                  FiguraItemTransforms.rot(transform),
                  FiguraItemTransforms.scale(transform),
                  mode.method_67675(),
                  matrices,
                  queue,
                  light,
                  class_4608.field_21444
               );
            }

            if (replaced) {
               ci.cancel();
            }
         }
      }
   }
}
