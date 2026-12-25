package dev.kosmx.playerAnim.mixin.firstPerson;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import dev.kosmx.playerAnim.impl.IPlayerAnimationState;
import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_4587;
import net.minecraft.class_898;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_898.class)
public class EntityRenderDispatcherMixin {
   @WrapWithCondition(
      method = "method_72976(Lnet/minecraft/class_10017;Lnet/minecraft/class_12075;DDDLnet/minecraft/class_4587;Lnet/minecraft/class_11659;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_11659;method_73479(Lnet/minecraft/class_4587;FLjava/util/List;)V")
   )
   private boolean skipFirstPersonShadow(
      class_11659 collector, class_4587 poseStack, float radius, List<?> pieces, @Local(argsOnly = true) class_10017 entityRenderState
   ) {
      return !(entityRenderState instanceof IPlayerAnimationState state && state.playerAnimator$isFirstPersonPass());
   }
}
