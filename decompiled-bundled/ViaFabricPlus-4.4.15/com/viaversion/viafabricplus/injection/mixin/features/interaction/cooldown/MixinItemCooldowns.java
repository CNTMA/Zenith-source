package com.viaversion.viafabricplus.injection.mixin.features.interaction.cooldown;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1796;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1796.class)
public abstract class MixinItemCooldowns {
   @Inject(method = "method_7906(Lnet/minecraft/class_2960;I)V", at = @At("HEAD"), cancellable = true)
   private void dontSetCooldown(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         ci.cancel();
      }
   }
}
