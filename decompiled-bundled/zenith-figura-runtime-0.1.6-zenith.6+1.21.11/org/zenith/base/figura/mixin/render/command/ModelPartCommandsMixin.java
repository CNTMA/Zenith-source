package org.zenith.base.figura.mixin.render.command;

import net.minecraft.class_1921;
import net.minecraft.class_11661.class_11789;
import net.minecraft.class_11793.class_12049;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.render.FiguraModelEdits;

@Mixin(class_12049.class)
public abstract class ModelPartCommandsMixin {
   @Inject(method = "method_74825(Lnet/minecraft/class_1921;Lnet/minecraft/class_11661$class_11789;)V", at = @At("HEAD"))
   private void figura$captureEdit(class_1921 renderLayer, class_11789 command, CallbackInfo ci) {
      FiguraModelEdits.capture(command);
   }
}
