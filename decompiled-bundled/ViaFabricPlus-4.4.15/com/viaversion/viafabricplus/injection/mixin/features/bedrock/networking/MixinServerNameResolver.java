package com.viaversion.viafabricplus.injection.mixin.features.bedrock.networking;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import java.util.Optional;
import net.minecraft.class_6368;
import net.minecraft.class_6369;
import net.minecraft.class_6370;
import net.minecraft.class_639;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_6370.class)
public abstract class MixinServerNameResolver {
   @Shadow
   @Final
   private class_6369 field_33746;

   @Inject(method = "method_36907", at = @At("HEAD"), cancellable = true)
   private void oldResolveBehaviour(class_639 address, CallbackInfoReturnable<Optional<class_6368>> cir) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         cir.setReturnValue(this.field_33746.resolve(address));
      }
   }
}
