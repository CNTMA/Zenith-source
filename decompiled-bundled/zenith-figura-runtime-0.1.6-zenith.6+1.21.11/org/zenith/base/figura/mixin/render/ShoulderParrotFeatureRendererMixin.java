package org.zenith.base.figura.mixin.render;

import net.minecraft.class_10051;
import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_584;
import net.minecraft.class_7833;
import net.minecraft.class_930;
import net.minecraft.class_983;
import net.minecraft.class_1453.class_7989;
import net.minecraft.class_584.class_585;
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
import org.zenith.base.figura.model.ParentType;

@Mixin(class_983.class)
public abstract class ShoulderParrotFeatureRendererMixin {
   @Shadow
   @Final
   private class_584 field_17154;

   @Inject(
      method = "method_62593(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10055;Lnet/minecraft/class_1453$class_7989;FFZ)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void figura$renderAtPivot(
      class_4587 matrices, class_11659 queue, int light, class_10055 state, class_7989 variant, float headYaw, float headPitch, boolean left, CallbackInfo ci
   ) {
      FiguraEntityRenderStateExtension extension = (FiguraEntityRenderStateExtension)state;
      boolean replaced = false;
      boolean hidden = false;

      for (Avatar avatar : AvatarManager.getAvatars(extension.figura$getEntityUuid())) {
         if (avatar.luaRuntime != null) {
            boolean visible = left ? avatar.luaRuntime.vanilla_model.LEFT_PARROT.checkVisible() : avatar.luaRuntime.vanilla_model.RIGHT_PARROT.checkVisible();
            hidden |= !visible;
         }

         replaced |= avatar.pivotPartRender(
            left ? ParentType.LeftParrotPivot : ParentType.RightParrotPivot,
            pivotStack -> this.figura$renderParrot(pivotStack, queue, light, state, variant, headYaw, headPitch)
         );
      }

      if (hidden || replaced) {
         ci.cancel();
      }
   }

   @Unique
   private void figura$renderParrot(class_4587 matrices, class_11659 queue, int light, class_10055 state, class_7989 variant, float headYaw, float headPitch) {
      matrices.method_22904(0.0, 24.0, 0.0);
      matrices.method_22905(16.0F, 16.0F, 16.0F);
      matrices.method_22907(class_7833.field_40714.rotationDegrees(180.0F));
      matrices.method_22907(class_7833.field_40716.rotationDegrees(180.0F));
      class_10051 parrot = new class_10051();
      parrot.field_53512 = class_585.field_3464;
      parrot.field_53328 = state.field_53328;
      parrot.field_53450 = state.field_53450;
      parrot.field_53451 = state.field_53451;
      parrot.field_53447 = headYaw;
      parrot.field_53448 = headPitch;
      queue.method_73489(
         this.field_17154,
         parrot,
         matrices,
         this.field_17154.method_23500(class_930.method_47906(variant)),
         light,
         class_4608.field_21444,
         state.field_61821,
         null
      );
   }
}
