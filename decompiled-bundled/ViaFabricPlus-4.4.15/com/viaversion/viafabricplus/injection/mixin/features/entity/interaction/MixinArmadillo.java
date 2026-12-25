package com.viaversion.viafabricplus.injection.mixin.features.entity.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_9069;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_9069.class)
public abstract class MixinArmadillo {
   @Redirect(method = "method_5992", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_9069;method_55723()Z"))
   private boolean changeCondition(class_9069 instance) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_20_5) && instance.method_55723();
   }
}
