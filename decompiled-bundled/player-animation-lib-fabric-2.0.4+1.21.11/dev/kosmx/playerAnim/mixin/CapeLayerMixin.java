package dev.kosmx.playerAnim.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import dev.kosmx.playerAnim.impl.IPlayerAnimationState;
import net.minecraft.class_10055;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_972;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_972.class)
public abstract class CapeLayerMixin extends class_3887<class_10055, class_591> {
   private CapeLayerMixin(class_3883<class_10055, class_591> renderLayerParent, Void v) {
      super(renderLayerParent);
   }

   @WrapWithCondition(
      method = "method_4177(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10055;FF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4587;method_46416(FFF)V")
   )
   private boolean translate(class_4587 instance, float f, float g, float h, @Local(argsOnly = true) class_10055 avatarRenderState) {
      return !((IPlayerAnimationState)avatarRenderState).playerAnimator$getAnimationApplier().isActive();
   }
}
