package com.viaversion.viafabricplus.injection.mixin.features.item.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1269;
import net.minecraft.class_1743;
import net.minecraft.class_1838;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1743.class)
public abstract class MixinAxeItem {
   @Shadow
   private static boolean method_59967(class_1838 context) {
      return false;
   }

   @Redirect(method = "method_7884", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1743;method_59967(Lnet/minecraft/class_1838;)Z"))
   private boolean neverCancelStripAttempt(class_1838 context) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_20_5) && method_59967(context);
   }

   @Inject(method = "method_7884", at = @At("HEAD"), cancellable = true)
   private void disableUse(class_1838 context, CallbackInfoReturnable<class_1269> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(class_1269.field_5811);
      }
   }
}
