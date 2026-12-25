package org.zenith.utility.mixin.wealti;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets = "net/minecraft/client/util/Window", remap = false)
public abstract class WealtiWindowTitle {
   @ModifyVariable(method = "setTitle", at = @At("HEAD"), argsOnly = true, ordinal = 0, remap = false)
   private String wealti$title(String var1) {
      return "WealtiTEAM & KAZAHTEAM";
   }
}
