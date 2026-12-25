package com.viaversion.viafabricplus.injection.mixin.features.movement.constants;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = class_1309.class, priority = 999)
public abstract class MixinLivingEntity {
   @ModifyExpressionValue(method = "method_6050", at = @At(value = "CONSTANT", args = "intValue=4"))
   private int changeParticleDensity(int original) {
      return ProtocolTranslator.getTargetVersion().olderThan(ProtocolVersion.v1_20_5) ? 2 : original;
   }

   @ModifyConstant(method = "method_6007", constant = @Constant(doubleValue = 0.003))
   private double modifyVelocityZero(double constant) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) ? 0.005 : constant;
   }
}
