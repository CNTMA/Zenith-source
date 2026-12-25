package com.viaversion.viafabricplus.injection.mixin.features.movement.constants;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_746.class)
public abstract class MixinLocalPlayer {
   @Redirect(method = "method_3136", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_3532;method_33723(D)D"))
   private double changeMagnitude(double n) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_18) ? 9.0E-4 : class_3532.method_33723(n);
   }
}
