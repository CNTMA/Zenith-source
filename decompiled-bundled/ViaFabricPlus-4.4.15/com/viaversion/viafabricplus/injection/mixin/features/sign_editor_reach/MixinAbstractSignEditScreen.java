package com.viaversion.viafabricplus.injection.mixin.features.sign_editor_reach;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_2625;
import net.minecraft.class_7743;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_7743.class)
public abstract class MixinAbstractSignEditScreen {
   @Shadow
   @Final
   protected class_2625 field_40424;

   @Inject(method = "method_49912", at = @At("HEAD"), cancellable = true)
   private void dontCloseTooFarAwaySigns(CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_4)) {
         cir.setReturnValue(this.field_40424.method_11017().method_20526(this.field_40424.method_11010()));
      }
   }
}
