package org.zenith.base.figura.mixin;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.render.FiguraModelEdits;

@Mixin(class_310.class)
public abstract class MinecraftClientMixin {
   @Inject(method = "method_1523(Z)V", at = @At("HEAD"))
   private void figura$applyAnimations(boolean tick, CallbackInfo ci) {
      AvatarManager.applyAnimations();
   }

   @Inject(method = "method_1523(Z)V", at = @At("RETURN"))
   private void figura$clearAnimations(boolean tick, CallbackInfo ci) {
      AvatarManager.clearAnimations();
      FiguraModelEdits.endFrame();
   }
}
