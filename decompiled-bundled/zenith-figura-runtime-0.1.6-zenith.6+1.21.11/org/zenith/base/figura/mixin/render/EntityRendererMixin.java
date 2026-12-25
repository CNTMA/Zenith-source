package org.zenith.base.figura.mixin.render;

import net.minecraft.class_10017;
import net.minecraft.class_1297;
import net.minecraft.class_897;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.ducks.FiguraEntityRenderStateExtension;

@Mixin(class_897.class)
public abstract class EntityRendererMixin<T extends class_1297, S extends class_10017> {
   @Inject(method = "method_62354(Lnet/minecraft/class_1297;Lnet/minecraft/class_10017;F)V", at = @At("HEAD"))
   private void figura$captureEntity(T entity, S state, float tickDelta, CallbackInfo ci) {
      ((FiguraEntityRenderStateExtension)state).figura$setEntity(entity.method_5667(), entity.method_5628(), tickDelta);
   }
}
