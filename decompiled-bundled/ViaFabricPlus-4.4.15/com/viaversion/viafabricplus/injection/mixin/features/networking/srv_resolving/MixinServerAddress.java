package com.viaversion.viafabricplus.injection.mixin.features.networking.srv_resolving;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_6370;
import net.minecraft.class_639;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_639.class)
public abstract class MixinServerAddress {
   @Shadow
   @Final
   private static class_639 field_33418;

   @Inject(method = "method_2950", at = @At("RETURN"), cancellable = true)
   private static void resolveSrv(String address, CallbackInfoReturnable<class_639> cir) {
      if (!((class_639)cir.getReturnValue()).equals(field_33418) && ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_16_4)) {
         cir.setReturnValue(
            (class_639)class_6370.field_33745.field_33747.lookupRedirect((class_639)cir.getReturnValue()).orElse((class_639)cir.getReturnValue())
         );
      }
   }
}
