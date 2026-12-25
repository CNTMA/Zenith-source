package com.viaversion.viafabricplus.injection.mixin.features.movement.packet;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_10182;
import net.minecraft.class_3532;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_10182.class)
public abstract class MixinPositionMoveRotation {
   @Redirect(method = "method_63639", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_3532;method_15363(FFF)F"))
   private static float uncapPlayerPitchMovement(float value, float min, float max) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4) ? value : class_3532.method_15363(value, min, max);
   }
}
