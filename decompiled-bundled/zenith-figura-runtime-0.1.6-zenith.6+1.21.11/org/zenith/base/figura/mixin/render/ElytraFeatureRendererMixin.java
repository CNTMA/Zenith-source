package org.zenith.base.figura.mixin.render;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import net.minecraft.class_10034;
import net.minecraft.class_10197;
import net.minecraft.class_10394;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_5321;
import net.minecraft.class_563;
import net.minecraft.class_7833;
import net.minecraft.class_979;
import net.minecraft.class_10186.class_10190;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.ducks.FiguraEntityRenderStateExtension;
import org.zenith.base.figura.model.ParentType;
import org.zenith.base.figura.render.FiguraModelEdits;
import org.zenith.base.figura.render.FiguraWings;

@Mixin(class_979.class)
public abstract class ElytraFeatureRendererMixin {
   @WrapOperation(
      method = "method_17161(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10034;FF)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_10197;method_64078(Lnet/minecraft/class_10186$class_10190;Lnet/minecraft/class_5321;Lnet/minecraft/class_3879;Ljava/lang/Object;Lnet/minecraft/class_1799;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_2960;II)V"
      )
   )
   private void figura$renderElytra(
      class_10197 renderer,
      class_10190 layer,
      class_5321<class_10394> asset,
      class_3879<?> model,
      Object state,
      class_1799 stack,
      class_4587 matrices,
      class_11659 queue,
      int light,
      class_2960 texture,
      int outline,
      int order,
      Operation<Void> original
   ) {
      class_10034 bipedState = (class_10034)state;
      FiguraEntityRenderStateExtension extension = (FiguraEntityRenderStateExtension)bipedState;
      List<Avatar> avatars = List.copyOf(AvatarManager.getAvatars(extension.figura$getEntityUuid()));
      if (!avatars.isEmpty() && model instanceof class_563 elytraModel) {
         elytraModel.method_17079(bipedState);
         class_310 client = class_310.method_1551();
         class_1297 entity = client.field_1687 == null ? null : client.field_1687.method_8469(extension.figura$getEntityId());

         for (Avatar avatar : avatars) {
            if (avatar.luaRuntime != null) {
               avatar.luaRuntime.vanilla_model.ELYTRA.save(elytraModel);
               avatar.luaRuntime.vanilla_model.ELYTRA.preTransform(elytraModel);
            }
         }

         if (entity != null) {
            float delta = extension.figura$getTickDelta();

            for (Avatar avatar : avatars) {
               avatar.elytraRender(entity, queue, matrices, light, delta, elytraModel);
            }
         }

         for (Avatar avatar : avatars) {
            if (avatar.luaRuntime != null) {
               avatar.luaRuntime.vanilla_model.ELYTRA.posTransform(elytraModel);
            }
         }

         for (int i = avatars.size() - 1; i >= 0; i--) {
            Avatar avatar = avatars.get(i);
            if (avatar.luaRuntime != null) {
               avatar.luaRuntime.vanilla_model.ELYTRA.restore(elytraModel);
            }
         }

         if (!figura$hasLuaRuntime(avatars)) {
            original.call(new Object[]{renderer, layer, asset, model, state, stack, matrices, queue, light, texture, outline, order});
         } else if (figura$isVisible(avatars, null)) {
            for (boolean left : new boolean[]{true, false}) {
               FiguraWings.Submit wing = wingMatrices -> FiguraModelEdits.submitWith(
                  FiguraWings.single(elytraModel, left),
                  () -> original.call(new Object[]{renderer, layer, asset, model, state, stack, wingMatrices, queue, light, texture, outline, order})
               );
               figura$renderWingWithFallback(avatars, left ? ParentType.LeftElytraPivot : ParentType.RightElytraPivot, left, matrices, wing);
            }
         }
      } else {
         original.call(new Object[]{renderer, layer, asset, model, state, stack, matrices, queue, light, texture, outline, order});
      }
   }

   @Unique
   private static void figura$renderWingWithFallback(List<Avatar> avatars, ParentType pivot, boolean left, class_4587 matrices, FiguraWings.Submit wing) {
      if (figura$isVisible(avatars, left)) {
         boolean renderedAtPivot = false;

         for (Avatar avatar : avatars) {
            renderedAtPivot |= avatar.pivotPartRender(pivot, pivotStack -> {
               pivotStack.method_22903();
               pivotStack.method_22905(16.0F, 16.0F, 16.0F);
               pivotStack.method_22907(class_7833.field_40714.rotationDegrees(180.0F));
               pivotStack.method_22907(class_7833.field_40716.rotationDegrees(180.0F));
               pivotStack.method_46416(0.0F, 0.0F, 0.125F);
               wing.submit(pivotStack);
               pivotStack.method_22909();
            });
         }

         if (!renderedAtPivot) {
            wing.submit(matrices);
         }
      }
   }

   @Unique
   private static boolean figura$hasLuaRuntime(List<Avatar> avatars) {
      for (Avatar avatar : avatars) {
         if (avatar.luaRuntime != null) {
            return true;
         }
      }

      return false;
   }

   @Unique
   private static boolean figura$isVisible(List<Avatar> avatars, Boolean left) {
      for (Avatar avatar : avatars) {
         if (avatar.luaRuntime != null) {
            boolean visible = left == null
               ? avatar.luaRuntime.vanilla_model.ELYTRA.checkVisible()
               : (left ? avatar.luaRuntime.vanilla_model.LEFT_ELYTRA : avatar.luaRuntime.vanilla_model.RIGHT_ELYTRA).checkVisible();
            if (!visible) {
               return false;
            }
         }
      }

      return true;
   }
}
