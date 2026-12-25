package dev.kosmx.playerAnim.mixin.firstPerson;

import dev.kosmx.playerAnim.impl.IPlayerAnimationState;
import java.util.List;
import net.minecraft.class_10042;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_4587;
import net.minecraft.class_5697;
import net.minecraft.class_922;
import net.minecraft.class_970;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = class_922.class, priority = 2000)
public class LivingEntityRendererMixin {
   @Shadow
   @Final
   protected List<Object> field_4738;

   @Redirect(
      method = "method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V",
      at = @At(value = "FIELD", target = "Lnet/minecraft/class_922;field_4738:Ljava/util/List;", opcode = 180)
   )
   private List<Object> filterLayers(
      class_922<?, ?, ?> instance, class_10042 entityRenderState, class_4587 poseStack, class_11659 collector, class_12075 camera
   ) {
      if (entityRenderState instanceof IPlayerAnimationState state && state.playerAnimator$isFirstPersonPass()) {
         boolean showArmor = state.playerAnimator$getAnimationApplier().getFirstPersonConfiguration().isShowArmor();
         return this.field_4738.stream().filter(layer -> layer instanceof class_5697 || showArmor && layer instanceof class_970).toList();
      } else {
         return this.field_4738;
      }
   }
}
