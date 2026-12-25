package com.viaversion.viafabricplus.injection.mixin.features.networking.registry_validation;

import com.mojang.serialization.DataResult;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_6862;
import net.minecraft.class_6885;
import net.minecraft.class_6898;
import net.minecraft.class_7871;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_6898.class)
public abstract class MixinHolderSetCodec {
   @Inject(method = "method_58029", at = @At("RETURN"), cancellable = true)
   private static void workaroundValidation(class_7871 registry, class_6862 tag, CallbackInfoReturnable<DataResult<class_6885>> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21) && ((DataResult)cir.getReturnValue()).isError()) {
         cir.setReturnValue(DataResult.success(class_6885.method_58563()));
      }
   }
}
