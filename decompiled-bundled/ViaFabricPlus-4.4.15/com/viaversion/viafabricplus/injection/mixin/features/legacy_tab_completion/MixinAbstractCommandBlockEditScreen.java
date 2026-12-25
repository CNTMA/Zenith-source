package com.viaversion.viafabricplus.injection.mixin.features.legacy_tab_completion;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_463;
import net.minecraft.class_4717;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_463.class)
public abstract class MixinAbstractCommandBlockEditScreen {
   @Redirect(method = "*", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4717;method_23934()V"))
   private void cancelAutoComplete(class_4717 instance) {
      if (ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_13)) {
         instance.method_23934();
      }
   }
}
