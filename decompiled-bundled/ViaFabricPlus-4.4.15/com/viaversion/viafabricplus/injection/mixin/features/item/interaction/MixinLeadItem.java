package com.viaversion.viafabricplus.injection.mixin.features.item.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1269;
import net.minecraft.class_1804;
import net.minecraft.class_1838;
import net.minecraft.class_3481;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1804.class)
public abstract class MixinLeadItem {
   @Inject(method = "method_7884", at = @At("RETURN"), cancellable = true)
   private void swingHand(class_1838 context, CallbackInfoReturnable<class_1269> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21)
         && context.method_8045().method_8320(context.method_8037()).method_26164(class_3481.field_16584)) {
         cir.setReturnValue(class_1269.field_5812);
      }
   }
}
