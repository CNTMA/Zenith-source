package com.viaversion.viafabricplus.injection.mixin.features.limitation.allow_negative_amplifier;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1293;
import net.minecraft.class_3532;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1293.class)
public abstract class MixinMobEffectInstance {
   @Redirect(
      method = "<init>(Lnet/minecraft/class_6880;IIZZZLnet/minecraft/class_1293;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_3532;method_15340(III)I")
   )
   private int dontClampValue(int value, int min, int max) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_3) ? value : class_3532.method_15340(value, min, max);
   }
}
