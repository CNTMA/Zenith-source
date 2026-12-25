package com.viaversion.viafabricplus.injection.mixin.features.movement.sprinting_and_sneaking;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_241;
import net.minecraft.class_743;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_743.class)
public abstract class MixinKeyboardInput {
   @Redirect(method = "method_3129", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_241;method_35581()Lnet/minecraft/class_241;"))
   private class_241 simplifyDiagonalMovementSpeedValues(class_241 instance) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4) ? instance : instance.method_35581();
   }
}
