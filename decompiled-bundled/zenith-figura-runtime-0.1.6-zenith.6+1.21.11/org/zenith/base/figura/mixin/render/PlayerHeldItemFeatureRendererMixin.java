package org.zenith.base.figura.mixin.render;

import java.util.List;
import net.minecraft.class_10055;
import net.minecraft.class_10444;
import net.minecraft.class_11659;
import net.minecraft.class_1306;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_5697;
import net.minecraft.class_804;
import net.minecraft.class_811;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarLayer;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.ducks.FiguraEntityRenderStateExtension;
import org.zenith.base.figura.lua.api.world.ItemStackAPI;
import org.zenith.base.figura.math.vector.FiguraVec3;
import org.zenith.base.figura.model.ParentType;
import org.zenith.base.figura.render.FiguraItemTransforms;

@Mixin(class_5697.class)
public abstract class PlayerHeldItemFeatureRendererMixin {
   @Inject(
      method = "method_65576(Lnet/minecraft/class_10055;Lnet/minecraft/class_1306;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void figura$renderSpyglassPivot(class_10055 state, class_1306 arm, class_4587 matrices, class_11659 queue, int light, CallbackInfo ci) {
      class_10444 itemState = state.field_55317;
      if (!itemState.method_65606()) {
         FiguraEntityRenderStateExtension extension = (FiguraEntityRenderStateExtension)state;
         List<Avatar> items = AvatarManager.getItemAvatars(extension.figura$getEntityUuid());
         if (!items.isEmpty()) {
            List<Avatar> bodies = AvatarManager.getAvatars(extension.figura$getEntityUuid(), AvatarLayer.BODY);
            class_310 client = class_310.method_1551();
            class_1657 player = client.field_1687 != null && client.field_1687.method_8469(extension.figura$getEntityId()) instanceof class_1657 value
               ? value
               : null;
            if (player != null) {
               boolean left = arm == class_1306.field_6182;

               for (Avatar avatar : items) {
                  if (avatar.luaRuntime != null
                     && !(left ? avatar.luaRuntime.vanilla_model.LEFT_ITEM : avatar.luaRuntime.vanilla_model.RIGHT_ITEM).checkVisible()) {
                     ci.cancel();
                     return;
                  }
               }

               class_1799 stack = player.method_6030();
               if (stack.method_7960()) {
                  stack = arm == player.method_6068() ? player.method_6047() : player.method_6079();
               }

               if (!stack.method_7960()) {
                  class_1799 renderedStack = stack;
                  ParentType pivot = left ? ParentType.LeftSpyglassPivot : ParentType.RightSpyglassPivot;
                  class_804 transform = FiguraItemTransforms.of(itemState);
                  FiguraVec3 pos = FiguraItemTransforms.pos(transform);
                  FiguraVec3 rot = FiguraItemTransforms.rot(transform);
                  FiguraVec3 scale = FiguraItemTransforms.scale(transform);
                  boolean rendered = false;

                  for (Avatar body : bodies) {
                     rendered |= body.pivotPartRender(
                        pivot,
                        pivotStack -> {
                           pivotStack.method_22905(10.0F, 10.0F, 10.0F);
                           pivotStack.method_46416(0.0F, 0.0F, 0.4375F);
                           boolean replaced = false;

                           for (Avatar avatar : items) {
                              replaced |= avatar.itemRenderEvent(
                                 ItemStackAPI.verify(renderedStack),
                                 class_811.field_4316.name(),
                                 pos,
                                 rot,
                                 scale,
                                 false,
                                 pivotStack,
                                 queue,
                                 light,
                                 class_4608.field_21444
                              );
                           }

                           if (!replaced) {
                              itemState.method_65604(pivotStack, queue, light, class_4608.field_21444, state.field_61821);
                           }
                        }
                     );
                  }

                  if (rendered) {
                     ci.cancel();
                  }
               }
            }
         }
      }
   }
}
