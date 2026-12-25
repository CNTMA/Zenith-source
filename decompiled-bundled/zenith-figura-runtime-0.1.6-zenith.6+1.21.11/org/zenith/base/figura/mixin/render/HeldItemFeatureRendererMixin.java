package org.zenith.base.figura.mixin.render;

import java.util.List;
import net.minecraft.class_10426;
import net.minecraft.class_10444;
import net.minecraft.class_11659;
import net.minecraft.class_1306;
import net.minecraft.class_1799;
import net.minecraft.class_3881;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_7833;
import net.minecraft.class_804;
import net.minecraft.class_989;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarLayer;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.ducks.FiguraEntityRenderStateExtension;
import org.zenith.base.figura.lua.api.vanilla_model.VanillaModelPart;
import org.zenith.base.figura.lua.api.world.ItemStackAPI;
import org.zenith.base.figura.math.vector.FiguraVec3;
import org.zenith.base.figura.model.ParentType;
import org.zenith.base.figura.render.FiguraItemTransforms;

@Mixin(class_989.class)
public abstract class HeldItemFeatureRendererMixin {
   @Inject(
      method = "method_4192(Lnet/minecraft/class_10426;Lnet/minecraft/class_10444;Lnet/minecraft/class_1799;Lnet/minecraft/class_1306;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void figura$renderHeldItem(
      class_10426 state, class_10444 itemState, class_1799 stack, class_1306 arm, class_4587 matrices, class_11659 queue, int light, CallbackInfo ci
   ) {
      if (!itemState.method_65606() && !stack.method_7960()) {
         FiguraEntityRenderStateExtension extension = (FiguraEntityRenderStateExtension)state;
         List<Avatar> items = AvatarManager.getItemAvatars(extension.figura$getEntityUuid());
         if (!items.isEmpty()) {
            List<Avatar> bodies = AvatarManager.getAvatars(extension.figura$getEntityUuid(), AvatarLayer.BODY);
            boolean left = arm == class_1306.field_6182;
            String mode = left ? "THIRD_PERSON_LEFT_HAND" : "THIRD_PERSON_RIGHT_HAND";
            class_804 transform = FiguraItemTransforms.of(itemState);
            FiguraVec3 transformPos = FiguraItemTransforms.pos(transform);
            FiguraVec3 transformRot = FiguraItemTransforms.rot(transform);
            FiguraVec3 transformScale = FiguraItemTransforms.scale(transform);

            for (Avatar avatar : items) {
               if (avatar.luaRuntime != null) {
                  VanillaModelPart itemPart = left ? avatar.luaRuntime.vanilla_model.LEFT_ITEM : avatar.luaRuntime.vanilla_model.RIGHT_ITEM;
                  if (!itemPart.checkVisible()) {
                     ci.cancel();
                     return;
                  }
               }
            }

            ParentType pivot = left ? ParentType.LeftItemPivot : ParentType.RightItemPivot;
            boolean renderedAtPivot = false;

            for (Avatar body : bodies) {
               renderedAtPivot |= body.pivotPartRender(
                  pivot,
                  pivotMatrices -> {
                     pivotMatrices.method_22905(16.0F, 16.0F, 16.0F);
                     pivotMatrices.method_22907(class_7833.field_40714.rotationDegrees(-90.0F));
                     boolean replacedx = false;

                     for (Avatar avatarx : items) {
                        replacedx |= avatarx.itemRenderEvent(
                           ItemStackAPI.verify(stack),
                           mode,
                           transformPos,
                           transformRot,
                           transformScale,
                           left,
                           pivotMatrices,
                           queue,
                           light,
                           class_4608.field_21444
                        );
                     }

                     if (!replacedx) {
                        itemState.method_65604(pivotMatrices, queue, light, class_4608.field_21444, state.field_61821);
                     }
                  }
               );
            }

            if (renderedAtPivot) {
               ci.cancel();
            } else {
               matrices.method_22903();
               class_989<?, ?> renderer = (class_989<?, ?>)this;
               class_3881<class_10426> model = (class_3881<class_10426>)renderer.method_17165();
               model.method_2803(state, arm, matrices);
               matrices.method_22907(class_7833.field_40714.rotationDegrees(-90.0F));
               matrices.method_22907(class_7833.field_40716.rotationDegrees(180.0F));
               matrices.method_46416((left ? -1 : 1) / 16.0F, 0.125F, -0.625F);
               boolean replaced = false;

               for (Avatar avatar : items) {
                  replaced |= avatar.itemRenderEvent(
                     ItemStackAPI.verify(stack), mode, transformPos, transformRot, transformScale, left, matrices, queue, light, class_4608.field_21444
                  );
               }

               matrices.method_22909();
               if (replaced) {
                  ci.cancel();
               }
            }
         }
      }
   }
}
