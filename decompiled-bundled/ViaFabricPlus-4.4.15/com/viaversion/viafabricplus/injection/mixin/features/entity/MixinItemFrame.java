package com.viaversion.viafabricplus.injection.mixin.features.entity;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1533;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1533.class)
public abstract class MixinItemFrame {
   @Redirect(method = "method_59943", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1533;method_43273()Z"))
   private boolean changeBoundingBox(class_1533 instance) {
      return instance.method_43273() && ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_21_7);
   }
}
