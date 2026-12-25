package com.viaversion.viafabricplus.injection.mixin.features.entity.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1548;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1548.class)
public abstract class MixinCreeper {
   @Redirect(method = "method_5992", at = @At(value = "FIELD", target = "Lnet/minecraft/class_3417;field_15013:Lnet/minecraft/class_3414;"))
   private class_3414 changeSound() {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_1) ? class_3417.field_15145 : class_3417.field_15013;
   }
}
