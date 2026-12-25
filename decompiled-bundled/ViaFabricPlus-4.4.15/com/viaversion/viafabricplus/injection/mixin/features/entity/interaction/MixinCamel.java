package com.viaversion.viafabricplus.injection.mixin.features.entity.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1269;
import net.minecraft.class_7689;
import net.minecraft.class_1269.class_9860;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_7689.class)
public abstract class MixinCamel {
   @Redirect(
      method = "method_5992",
      at = @At(value = "FIELD", target = "Lnet/minecraft/class_1269;field_21466:Lnet/minecraft/class_1269$class_9860;", opcode = 178)
   )
   private class_9860 changeInteraction() {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_9) ? class_1269.field_5812 : class_1269.field_21466;
   }
}
