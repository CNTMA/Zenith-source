package org.zenith.base.figura.mixin.render;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import net.minecraft.class_1007;
import net.minecraft.class_1058;
import net.minecraft.class_11659;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_630;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.model.rendering.EntityRenderMode;
import org.zenith.base.figura.render.FiguraModelEdits;
import org.zenith.base.figura.render.FiguraRenderFrames;

@Mixin(class_1007.class)
public abstract class PlayerEntityRendererMixin {
   @Unique
   private final Deque<FiguraRenderFrames.Arm> figura$armFrames = new ArrayDeque<>();

   @WrapOperation(
      method = "method_23205(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_2960;Lnet/minecraft/class_630;Z)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11659;method_73491(Lnet/minecraft/class_630;Lnet/minecraft/class_4587;Lnet/minecraft/class_1921;IILnet/minecraft/class_1058;)V"
      )
   )
   private void figura$submitArm(
      class_11659 queue, class_630 part, class_4587 matrices, class_1921 layer, int light, int overlay, class_1058 sprite, Operation<Void> original
   ) {
      class_310 client = class_310.method_1551();
      List<Avatar> avatars = client.field_1724 == null ? List.of() : List.copyOf(AvatarManager.getAvatars(client.field_1724.method_5667()));
      class_591 model = this.figura$model();

      for (Avatar avatar : avatars) {
         if (avatar.luaRuntime != null) {
            avatar.luaRuntime.vanilla_model.PLAYER.save(model);
            avatar.luaRuntime.vanilla_model.PLAYER.preTransform(model);
            avatar.luaRuntime.vanilla_model.PLAYER.posTransform(model);
         }
      }

      this.figura$armFrames.push(new FiguraRenderFrames.Arm(avatars, part));
      if (avatars.isEmpty()) {
         original.call(new Object[]{queue, part, matrices, layer, light, overlay, sprite});
      } else {
         FiguraModelEdits.submitWith(
            FiguraModelEdits.vanillaParts(avatars, avatarx -> avatarx.luaRuntime.vanilla_model.PLAYER, model),
            () -> original.call(new Object[]{queue, part, matrices, layer, light, overlay, sprite})
         );
      }
   }

   @Inject(
      method = "method_23205(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_2960;Lnet/minecraft/class_630;Z)V",
      at = @At("RETURN")
   )
   private void figura$renderArm(
      class_4587 matrices, class_11659 queue, int light, class_2960 skinTexture, class_630 arm, boolean sleeveVisible, CallbackInfo ci
   ) {
      FiguraRenderFrames.Arm frame = this.figura$armFrames.poll();
      class_310 client = class_310.method_1551();
      if (frame != null && client.field_1724 != null) {
         class_1007<?> renderer = (class_1007<?>)this;
         float delta = client.method_61966().method_60637(true);

         for (Avatar avatar : frame.avatars()) {
            avatar.renderMode = EntityRenderMode.FIRST_PERSON;
            avatar.firstPersonRender(matrices, queue, client.field_1724, renderer, frame.arm(), light, delta);
         }

         class_591 model = this.figura$model();

         for (int i = frame.avatars().size() - 1; i >= 0; i--) {
            Avatar avatar = frame.avatars().get(i);
            if (avatar.luaRuntime != null) {
               avatar.luaRuntime.vanilla_model.PLAYER.restore(model);
            }
         }
      }
   }

   @Unique
   private class_591 figura$model() {
      return (class_591)((class_1007)this).method_4038();
   }
}
