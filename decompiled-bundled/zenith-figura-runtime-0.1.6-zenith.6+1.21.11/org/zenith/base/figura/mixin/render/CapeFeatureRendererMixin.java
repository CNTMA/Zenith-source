package org.zenith.base.figura.mixin.render;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_1802;
import net.minecraft.class_1921;
import net.minecraft.class_310;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_572;
import net.minecraft.class_630;
import net.minecraft.class_972;
import net.minecraft.class_11683.class_11792;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.ducks.FiguraEntityRenderStateExtension;
import org.zenith.base.figura.ducks.PlayerModelCapeAccessor;
import org.zenith.base.figura.render.FiguraModelEdits;

@Mixin(class_972.class)
public abstract class CapeFeatureRendererMixin {
   @Unique
   private static final String RENDER = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/PlayerEntityRenderState;FF)V";
   @Shadow
   @Final
   private class_572<class_10055> field_53206;
   @Unique
   private final Deque<List<Avatar>> figura$capeFrames = new ArrayDeque<>();

   @Inject(method = "method_4177(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10055;FF)V", at = @At("HEAD"))
   private void figura$renderCape(class_4587 matrices, class_11659 queue, int light, class_10055 state, float limbAngle, float limbDistance, CallbackInfo ci) {
      FiguraEntityRenderStateExtension extension = (FiguraEntityRenderStateExtension)state;
      List<Avatar> avatars = List.copyOf(AvatarManager.getAvatars(extension.figura$getEntityUuid()));
      this.figura$capeFrames.push(avatars);
      class_310 client = class_310.method_1551();
      if (!avatars.isEmpty() && !state.field_53333 && !state.field_53418.method_31574(class_1802.field_8833) && client.field_1687 != null) {
         class_1297 entity = client.field_1687.method_8469(extension.figura$getEntityId());
         if (entity == null && client.field_1724 != null && client.field_1724.method_5667().equals(extension.figura$getEntityUuid())) {
            entity = client.field_1724;
         }

         if (entity != null) {
            this.field_53206.method_17087(state);
            PlayerModelCapeAccessor accessor = (PlayerModelCapeAccessor)this.field_53206;
            class_630 cape = accessor.figura$getFakeCloak();
            class_630 cloak = accessor.figura$getCloak();
            cape.method_32085(cloak.method_32084());
            cape.field_37938 = cloak.field_37938;
            cape.field_37939 = cloak.field_37939;
            cape.field_37940 = cloak.field_37940;
            float delta = extension.figura$getTickDelta();

            for (Avatar avatar : avatars) {
               if (avatar.luaRuntime != null) {
                  avatar.luaRuntime.vanilla_model.CAPE.save(this.field_53206);
                  avatar.luaRuntime.vanilla_model.CAPE.preTransform(this.field_53206);
               }

               avatar.capeRender(entity, queue, matrices, light, delta, cape);
            }

            for (Avatar avatar : avatars) {
               if (avatar.luaRuntime != null) {
                  avatar.luaRuntime.vanilla_model.CAPE.posTransform(this.field_53206);
               }
            }
         }
      }
   }

   @WrapOperation(
      method = "method_4177(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10055;FF)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11659;method_73489(Lnet/minecraft/class_3879;Ljava/lang/Object;Lnet/minecraft/class_4587;Lnet/minecraft/class_1921;IIILnet/minecraft/class_11683$class_11792;)V"
      )
   )
   private void figura$submitCape(
      class_11659 queue,
      class_3879<?> model,
      Object state,
      class_4587 matrices,
      class_1921 layer,
      int light,
      int overlay,
      int outline,
      class_11792 crumbling,
      Operation<Void> original
   ) {
      List<Avatar> avatars = this.figura$capeFrames.peek();
      if (avatars != null && !avatars.isEmpty()) {
         FiguraModelEdits.submitWith(
            FiguraModelEdits.vanillaParts(avatars, avatar -> avatar.luaRuntime.vanilla_model.CAPE, this.field_53206),
            () -> original.call(new Object[]{queue, model, state, matrices, layer, light, overlay, outline, crumbling})
         );
      } else {
         original.call(new Object[]{queue, model, state, matrices, layer, light, overlay, outline, crumbling});
      }
   }

   @Inject(method = "method_4177(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10055;FF)V", at = @At("RETURN"))
   private void figura$restoreCape(class_4587 matrices, class_11659 queue, int light, class_10055 state, float limbAngle, float limbDistance, CallbackInfo ci) {
      List<Avatar> avatars = this.figura$capeFrames.poll();
      if (avatars != null) {
         for (int i = avatars.size() - 1; i >= 0; i--) {
            Avatar avatar = avatars.get(i);
            if (avatar.luaRuntime != null) {
               avatar.luaRuntime.vanilla_model.CAPE.restore(this.field_53206);
            }
         }
      }
   }
}
