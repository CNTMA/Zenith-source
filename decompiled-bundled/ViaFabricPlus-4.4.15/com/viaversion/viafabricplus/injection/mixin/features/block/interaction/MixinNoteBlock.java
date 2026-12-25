package com.viaversion.viafabricplus.injection.mixin.features.block.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1269;
import net.minecraft.class_2428;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2428.class)
public abstract class MixinNoteBlock {
   @Inject(method = "method_55765", at = @At("HEAD"), cancellable = true)
   private void cancelMobHeadUsage(CallbackInfoReturnable<class_1269> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_4)) {
         cir.setReturnValue(class_1269.field_5812);
      }
   }
}
