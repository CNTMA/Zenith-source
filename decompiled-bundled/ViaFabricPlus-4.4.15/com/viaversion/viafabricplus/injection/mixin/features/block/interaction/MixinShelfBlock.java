package com.viaversion.viafabricplus.injection.mixin.features.block.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_11586;
import net.minecraft.class_1799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_11586.class)
public abstract class MixinShelfBlock {
   @Redirect(method = "method_55765", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1799;method_7960()Z", ordinal = 0))
   private boolean swingHand(class_1799 instance) {
      return ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_21_11) && instance.method_7960();
   }
}
