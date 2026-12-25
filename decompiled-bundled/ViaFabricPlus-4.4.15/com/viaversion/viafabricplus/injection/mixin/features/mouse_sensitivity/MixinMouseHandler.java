package com.viaversion.viafabricplus.injection.mixin.features.mouse_sensitivity;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.viaversion.viafabricplus.features.mouse_sensitivity.MouseSensitivity1_13_2;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_312;
import net.minecraft.class_7172;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_312.class)
public abstract class MixinMouseHandler {
   @WrapOperation(method = "method_1606", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_7172;method_41753()Ljava/lang/Object;", ordinal = 0))
   private Object adjustMouseSensitivity1_13_2(class_7172<Double> instance, Operation<Double> original) {
      Double value = (Double)original.call(new Object[]{instance});
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2)
         ? (double)MouseSensitivity1_13_2.get1_13SliderValue(value.floatValue()).keyFloat()
         : value;
   }
}
