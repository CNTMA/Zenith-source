package com.viaversion.viafabricplus.injection.mixin.features.movement.vehicle;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1297;
import net.minecraft.class_1496;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_1496.class)
public abstract class MixinAbstractHorse {
   @WrapWithCondition(method = "method_5627", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1297;method_60608(FF)V"))
   private boolean dontSetPassengerRotation(class_1297 instance, float yRot, float xRot) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_21_7);
   }
}
