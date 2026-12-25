package dev.kosmx.playerAnim.mixin.firstPerson;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.kosmx.playerAnim.api.firstPerson.FirstPersonMode;
import dev.kosmx.playerAnim.impl.IAnimatedPlayer;
import net.minecraft.class_11658;
import net.minecraft.class_1309;
import net.minecraft.class_4184;
import net.minecraft.class_4604;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_761.class)
public class LevelRendererMixin {
   @ModifyExpressionValue(
      method = "method_72917(Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;Lnet/minecraft/class_9779;Lnet/minecraft/class_11658;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19333()Z")
   )
   private boolean fakeThirdPersonMode(boolean original, class_4184 camera) {
      if (camera.method_19331() instanceof IAnimatedPlayer player
         && player.playerAnimator_getAnimation().getFirstPersonMode() == FirstPersonMode.THIRD_PERSON_MODEL) {
         FirstPersonMode.setFirstPersonPass(!original && !(camera.method_19331() instanceof class_1309 living && living.method_6113()));
         return true;
      } else {
         return original;
      }
   }

   @Inject(
      method = "method_72917(Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;Lnet/minecraft/class_9779;Lnet/minecraft/class_11658;)V",
      at = @At("RETURN")
   )
   private void endFirstPersonExtract(class_4184 camera, class_4604 frustum, class_9779 deltaTracker, class_11658 levelRenderState, CallbackInfo ci) {
      FirstPersonMode.setFirstPersonPass(false);
   }
}
