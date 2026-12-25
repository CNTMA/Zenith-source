package dev.kosmx.playerAnim.mixin;

import dev.kosmx.playerAnim.api.firstPerson.FirstPersonMode;
import dev.kosmx.playerAnim.impl.IPlayerAnimationState;
import net.minecraft.class_10042;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_4587;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_922.class)
public class LivingEntityRendererMixin {
   @Unique
   private boolean playerAnimator$outerFirstPersonPass;

   @Inject(
      method = "method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V",
      at = @At("HEAD")
   )
   private void enterFirstPersonPass(class_10042 renderState, class_4587 poseStack, class_11659 collector, class_12075 camera, CallbackInfo ci) {
      this.playerAnimator$outerFirstPersonPass = FirstPersonMode.isFirstPersonPass();
      FirstPersonMode.setFirstPersonPass(renderState instanceof IPlayerAnimationState state && state.playerAnimator$isFirstPersonPass());
   }

   @Inject(
      method = "method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V",
      at = @At("RETURN")
   )
   private void leaveFirstPersonPass(class_10042 renderState, class_4587 poseStack, class_11659 collector, class_12075 camera, CallbackInfo ci) {
      FirstPersonMode.setFirstPersonPass(this.playerAnimator$outerFirstPersonPass);
   }
}
