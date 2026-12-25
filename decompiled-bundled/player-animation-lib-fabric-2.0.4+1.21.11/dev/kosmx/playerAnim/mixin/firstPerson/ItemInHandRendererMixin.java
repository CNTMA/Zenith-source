package dev.kosmx.playerAnim.mixin.firstPerson;

import dev.kosmx.playerAnim.api.PartKey;
import dev.kosmx.playerAnim.api.TransformType;
import dev.kosmx.playerAnim.api.firstPerson.FirstPersonMode;
import dev.kosmx.playerAnim.core.impl.AnimationProcessor;
import dev.kosmx.playerAnim.core.util.Vec3f;
import dev.kosmx.playerAnim.impl.IAnimatedPlayer;
import dev.kosmx.playerAnim.impl.animation.AnimationApplier;
import net.minecraft.class_11659;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_759;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_759.class)
public class ItemInHandRendererMixin {
   @Inject(method = "method_22976(FLnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_746;I)V", at = @At("HEAD"), cancellable = true)
   private void disableDefaultItemIfNeeded(float f, class_4587 poseStack, class_11659 submitNodeCollector, class_746 localPlayer, int i, CallbackInfo ci) {
      if (localPlayer instanceof IAnimatedPlayer player && player.playerAnimator_getAnimation().getFirstPersonMode() == FirstPersonMode.THIRD_PERSON_MODEL) {
         ci.cancel();
      }
   }

   @Inject(
      method = "method_3233(Lnet/minecraft/class_1309;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V",
      at = @At("HEAD")
   )
   void changeItemLocation(
      class_1309 livingEntity,
      class_1799 itemStack,
      class_811 itemDisplayContext,
      class_4587 poseStack,
      class_11659 submitNodeCollector,
      int i,
      CallbackInfo ci
   ) {
      if (livingEntity instanceof IAnimatedPlayer player) {
         AnimationApplier animation = player.playerAnimator_getAnimation();
         if (animation.isActive() && !animation.isFirstPersonAnimationDisabled()) {
            AnimationProcessor anim = player.playerAnimator_getAnimation();
            PartKey key = itemDisplayContext.method_67675() ? PartKey.LEFT_ITEM : PartKey.RIGHT_ITEM;
            Vec3f scale = anim.get3DTransform(key, TransformType.SCALE, new Vec3f(1.0F, 1.0F, 1.0F));
            Vec3f rot = anim.get3DTransform(key, TransformType.ROTATION, Vec3f.ZERO);
            Vec3f pos = anim.get3DTransform(key, TransformType.POSITION, Vec3f.ZERO).scale(0.0625F);
            poseStack.method_22905(scale.getX(), scale.getY(), scale.getZ());
            poseStack.method_46416(pos.getX(), pos.getY(), pos.getZ());
            poseStack.method_22907(class_7833.field_40718.rotation(rot.getZ()));
            poseStack.method_22907(class_7833.field_40716.rotation(rot.getY()));
            poseStack.method_22907(class_7833.field_40714.rotation(rot.getX()));
         }
      }
   }
}
