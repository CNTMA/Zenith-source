package com.viaversion.viafabricplus.injection.mixin.features.item.interaction;

import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_10124;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1269.class_9860;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_10124.class)
public abstract class MixinConsumable {
   @Redirect(
      method = "method_62845",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1269$class_9860;method_61393(Lnet/minecraft/class_1799;)Lnet/minecraft/class_1269$class_9860;")
   )
   private class_9860 dontExchangeStack(class_9860 instance, class_1799 newHandStack, @Local(argsOnly = true) class_1799 stack) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_5) && stack.method_31574(class_1802.field_8103)
         ? instance.method_61393(stack.method_7960() ? new class_1799(class_1802.field_8550) : stack)
         : instance.method_61393(newHandStack);
   }
}
