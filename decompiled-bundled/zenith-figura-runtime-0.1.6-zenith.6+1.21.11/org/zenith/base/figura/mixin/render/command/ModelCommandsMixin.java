package org.zenith.base.figura.mixin.render.command;

import net.minecraft.class_1921;
import net.minecraft.class_11661.class_11670;
import net.minecraft.class_11683.class_12048;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.render.FiguraModelEdits;

@Mixin(class_12048.class)
public abstract class ModelCommandsMixin {
   @Inject(method = "method_74820(Lnet/minecraft/class_1921;Lnet/minecraft/class_11661$class_11670;)V", at = @At("HEAD"))
   private void figura$captureEdit(class_1921 renderLayer, class_11670<?> command, CallbackInfo ci) {
      FiguraModelEdits.capture(command);
   }
}
