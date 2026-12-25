package dev.kosmx.playerAnim.mixin;

import dev.kosmx.playerAnim.impl.IUpperPartHelper;
import net.minecraft.class_10034;
import net.minecraft.class_10197;
import net.minecraft.class_11677;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_572;
import net.minecraft.class_970;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_970.class)
public abstract class ArmorFeatureRendererMixin<S extends class_10034, M extends class_572<S>, A extends class_572<S>> extends class_3887<S, M> {
   protected ArmorFeatureRendererMixin(class_3883<S, M> renderLayerParent) {
      super(renderLayerParent);
   }

   @Inject(method = "<init>(Lnet/minecraft/class_3883;Lnet/minecraft/class_11677;Lnet/minecraft/class_11677;Lnet/minecraft/class_10197;)V", at = @At("RETURN"))
   private void initInject(
      class_3883<S, M> renderLayerParent, class_11677<A> modelSet, class_11677<A> babyModelSet, class_10197 equipmentLayerRenderer, CallbackInfo ci
   ) {
      ((IUpperPartHelper)this).playerAnimator$setUpperPart(false);
   }
}
