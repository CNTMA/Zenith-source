package org.zenith.base.figura.mixin.render;

import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_1665;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_876;
import net.minecraft.class_9999;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.ducks.FiguraEntityRenderStateExtension;
import org.zenith.base.figura.lua.api.entity.EntityAPI;

@Mixin(class_876.class)
public abstract class ProjectileEntityRendererMixin {
   @Inject(
      method = "method_3875(Lnet/minecraft/class_9999;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11659;method_73489(Lnet/minecraft/class_3879;Ljava/lang/Object;Lnet/minecraft/class_4587;Lnet/minecraft/class_1921;IIILnet/minecraft/class_11683$class_11792;)V"
      ),
      cancellable = true
   )
   private void figura$renderArrow(class_9999 state, class_4587 matrices, class_11659 queue, class_12075 camera, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (client.field_1687 != null) {
         int entityId = ((FiguraEntityRenderStateExtension)state).figura$getEntityId();
         if (client.field_1687.method_8469(entityId) instanceof class_1665 projectile) {
            class_1297 owner = projectile.method_24921();
            if (owner != null) {
               boolean replaced = false;
               float tickDelta = ((FiguraEntityRenderStateExtension)state).figura$getTickDelta();

               for (Avatar avatar : AvatarManager.getAvatars(owner.method_5667())) {
                  avatar.prepareEntity(owner);
                  replaced |= avatar.arrowRenderEvent(tickDelta, EntityAPI.wrap(projectile));
                  replaced |= avatar.renderArrow(matrices, queue, tickDelta, state.field_61820);
               }

               if (replaced) {
                  matrices.method_22909();
                  ci.cancel();
               }
            }
         }
      }
   }
}
