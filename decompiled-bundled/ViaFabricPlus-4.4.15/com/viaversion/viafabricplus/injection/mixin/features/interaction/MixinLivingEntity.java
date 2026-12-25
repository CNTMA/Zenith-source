package com.viaversion.viafabricplus.injection.mixin.features.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1309.class)
public abstract class MixinLivingEntity {
   @Redirect(
      method = "method_6076",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1799;method_7984(Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;)Z")
   )
   private boolean replaceItemStackEqualsCheck(class_1799 left, class_1799 right) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14_3) ? left == right : class_1799.method_7984(left, right);
   }

   @Inject(method = "method_32326", at = @At("HEAD"), cancellable = true)
   private void removeShieldSlotPreference(class_1799 stack, CallbackInfoReturnable<class_1304> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_9_3) && stack.method_31574(class_1802.field_8255)) {
         cir.setReturnValue(class_1304.field_6173);
      }
   }
}
