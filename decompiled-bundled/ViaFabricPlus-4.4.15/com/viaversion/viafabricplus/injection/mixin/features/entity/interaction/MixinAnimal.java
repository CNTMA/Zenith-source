package com.viaversion.viafabricplus.injection.mixin.features.entity.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1269;
import net.minecraft.class_1429;
import net.minecraft.class_1937;
import net.minecraft.class_1269.class_9860;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1429.class)
public abstract class MixinAnimal {
   @Redirect(method = "method_5992", at = @At(value = "FIELD", target = "Lnet/minecraft/class_1269;field_52422:Lnet/minecraft/class_1269$class_9860;"))
   private class_9860 swingHand() {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21) ? class_1269.field_5812 : class_1269.field_52422;
   }

   @Redirect(method = "method_5992", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1937;method_8608()Z"))
   private boolean changeIsClientCondition(class_1937 instance) {
      return instance.method_8608() && ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_15);
   }
}
