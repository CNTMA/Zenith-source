package com.viaversion.viafabricplus.injection.mixin.features.networking.keep_player_loaded;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_634.class)
public abstract class MixinClientPacketListener {
   @Inject(method = "method_76760", at = @At("HEAD"), cancellable = true)
   private void alwaysLoadPlayer(CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_2)) {
         cir.setReturnValue(true);
      }
   }
}
