package org.zenith.base.figura.mixin.render;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import java.util.function.Function;
import net.minecraft.class_10042;
import net.minecraft.class_10444;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_5598;
import net.minecraft.class_804;
import net.minecraft.class_811;
import net.minecraft.class_836;
import net.minecraft.class_976;
import net.minecraft.class_2484.class_2485;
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
import org.zenith.base.figura.lua.api.world.ItemStackAPI;
import org.zenith.base.figura.model.ParentType;
import org.zenith.base.figura.render.FiguraItemTransforms;
import org.zenith.base.figura.render.FiguraRenderFrames;

@Mixin(class_976.class)
public abstract class HeadFeatureRendererMixin {
   @Unique
   private static final String FIGURA_RENDER_METHOD = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/LivingEntityRenderState;FF)V";
   @Shadow
   @Final
   private Function<class_2485, class_5598> field_27771;
   @Unique
   private FiguraRenderFrames.Head figura$headFrame;

   @Shadow
   private class_1921 method_73542(class_10042 state, class_2485 type) {
      throw new AssertionError();
   }

   @Inject(method = "method_17159(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10042;FF)V", at = @At("HEAD"), cancellable = true)
   private void figura$renderAtHelmetPivot(
      class_4587 matrices, class_11659 queue, int light, class_10042 state, float headYaw, float headPitch, CallbackInfo ci
   ) {
      this.figura$headFrame = null;
      if (!state.field_53467.method_65606() || state.field_55315 != null) {
         FiguraEntityRenderStateExtension extension = (FiguraEntityRenderStateExtension)state;
         if (figura$getEntity(extension.figura$getEntityId()) instanceof class_1309 living) {
            List<Avatar> avatars = List.copyOf(AvatarManager.getAvatars(extension.figura$getEntityUuid()));
            if (!avatars.isEmpty()) {
               class_1799 stack = living.method_6118(class_1304.field_6169);
               boolean hidden = false;
               boolean replaced = false;

               for (Avatar avatar : avatars) {
                  if (avatar.luaRuntime != null) {
                     hidden |= !avatar.luaRuntime.vanilla_model.HELMET_ITEM.checkVisible();
                  }

                  if (state.field_55315 != null) {
                     replaced |= avatar.pivotPartRender(ParentType.HelmetItemPivot, pivot -> this.figura$renderSkullAtPivot(pivot, queue, light, state));
                  } else {
                     replaced |= avatar.pivotPartRender(
                        ParentType.HelmetItemPivot, pivot -> this.figura$renderItemAtPivot(avatar, pivot, queue, light, state.field_53467, stack)
                     );
                  }
               }

               if (hidden || replaced) {
                  ci.cancel();
               } else if (state.field_55315 == null && !stack.method_7960()) {
                  this.figura$headFrame = new FiguraRenderFrames.Head(avatars, stack);
               }
            }
         }
      }
   }

   @WrapOperation(
      method = "method_17159(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10042;FF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_10444;method_65604(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;III)V")
   )
   private void figura$itemRenderEvent(class_10444 state, class_4587 matrices, class_11659 queue, int light, int overlay, int outline, Operation<Void> original) {
      FiguraRenderFrames.Head frame = this.figura$headFrame;
      boolean replaced = false;
      if (frame != null) {
         class_804 transform = FiguraItemTransforms.of(state);

         for (Avatar avatar : frame.avatars()) {
            replaced |= avatar.itemRenderEvent(
               ItemStackAPI.verify(frame.stack()),
               class_811.field_4316.name(),
               FiguraItemTransforms.pos(transform),
               FiguraItemTransforms.rot(transform),
               FiguraItemTransforms.scale(transform),
               false,
               matrices,
               queue,
               light,
               overlay
            );
         }
      }

      if (!replaced) {
         original.call(new Object[]{state, matrices, queue, light, overlay, outline});
      }
   }

   @Inject(method = "method_17159(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10042;FF)V", at = @At("RETURN"))
   private void figura$clearHeadFrame(class_4587 matrices, class_11659 queue, int light, class_10042 state, float headYaw, float headPitch, CallbackInfo ci) {
      this.figura$headFrame = null;
   }

   @Unique
   private void figura$renderItemAtPivot(Avatar avatar, class_4587 matrices, class_11659 queue, int light, class_10444 state, class_1799 stack) {
      matrices.method_22904(0.0, 4.0, 0.0);
      matrices.method_22905(10.0F, 10.0F, 10.0F);
      class_804 transform = FiguraItemTransforms.of(state);
      boolean replaced = avatar.itemRenderEvent(
         ItemStackAPI.verify(stack),
         class_811.field_4316.name(),
         FiguraItemTransforms.pos(transform),
         FiguraItemTransforms.rot(transform),
         FiguraItemTransforms.scale(transform),
         false,
         matrices,
         queue,
         light,
         class_4608.field_21444
      );
      if (!replaced) {
         state.method_65604(matrices, queue, light, class_4608.field_21444, 0);
      }
   }

   @Unique
   private void figura$renderSkullAtPivot(class_4587 matrices, class_11659 queue, int light, class_10042 state) {
      matrices.method_22905(19.0F, 19.0F, 19.0F);
      matrices.method_22904(-0.5, 0.0, -0.5);
      class_2485 type = state.field_55315;
      class_5598 model = this.field_27771.apply(type);
      class_1921 layer = this.method_73542(state, type);
      class_836.method_72958(null, 0.0F, state.field_53452, matrices, queue, light, model, layer, state.field_61821, null);
   }

   @Unique
   private static class_1297 figura$getEntity(int id) {
      return class_310.method_1551().field_1687 != null && id != Integer.MIN_VALUE ? class_310.method_1551().field_1687.method_8469(id) : null;
   }
}
