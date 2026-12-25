package com.viaversion.viafabricplus.injection.mixin.features.movement.constants;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_1922.class)
public interface MixinBlockGetter {
   @ModifyExpressionValue(method = "method_67677", at = @At(value = "CONSTANT", args = "floatValue=1.0E-5"))
   private static float use1_21_8Epsilon(float original) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_7) ? 0.99999F : original;
   }
}
