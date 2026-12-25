package com.viaversion.viafabricplus.injection.mixin.features.networking.srv_resolving;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import java.util.Optional;
import javax.naming.directory.DirContext;
import net.minecraft.class_6371;
import net.minecraft.class_639;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_6371.class)
public interface MixinServerRedirectHandler {
   @Inject(method = "method_36911", at = @At("HEAD"), cancellable = true)
   private static void disableSrvForPre1_3(DirContext context, class_639 address, CallbackInfoReturnable<Optional<class_639>> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThan(LegacyProtocolVersion.r1_3_1tor1_3_2)) {
         cir.setReturnValue(Optional.empty());
      }
   }
}
