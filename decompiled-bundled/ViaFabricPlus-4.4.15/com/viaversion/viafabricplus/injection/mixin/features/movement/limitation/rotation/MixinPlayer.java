package com.viaversion.viafabricplus.injection.mixin.features.movement.limitation.rotation;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1657.class)
public abstract class MixinPlayer {
   @Redirect(method = "method_53964", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_6039()Z"))
   private boolean dontModifyHeadRotationWhenBlocking(class_1657 instance) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_20_2) && instance.method_6039();
   }
}
