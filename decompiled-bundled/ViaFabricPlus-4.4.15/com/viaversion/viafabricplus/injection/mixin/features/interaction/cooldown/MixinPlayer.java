package com.viaversion.viafabricplus.injection.mixin.features.interaction.cooldown;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1657;
import net.minecraft.class_3532;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1657.class)
public abstract class MixinPlayer {
   @Redirect(method = "method_7261", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_3532;method_15363(FFF)F"))
   private float removeAttackCooldown(float value, float min, float max) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) ? 1.0F : class_3532.method_15363(value, min, max);
   }

   @Redirect(method = "method_75194", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_3532;method_15363(FFF)F"))
   private float removeSwapCooldown(float value, float min, float max) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) ? 1.0F : class_3532.method_15363(value, min, max);
   }
}
