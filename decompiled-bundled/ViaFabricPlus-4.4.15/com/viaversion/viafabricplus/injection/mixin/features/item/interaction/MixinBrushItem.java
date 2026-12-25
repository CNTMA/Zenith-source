package com.viaversion.viafabricplus.injection.mixin.features.item.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1657;
import net.minecraft.class_8162;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_8162.class)
public abstract class MixinBrushItem {
   @Redirect(method = "method_49999", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_55754()D"))
   private double modifyReachDistance(class_1657 instance) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_2) ? 5.0 : instance.method_55754();
   }
}
