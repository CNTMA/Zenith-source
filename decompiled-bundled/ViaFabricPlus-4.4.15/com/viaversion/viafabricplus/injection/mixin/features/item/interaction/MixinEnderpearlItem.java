package com.viaversion.viafabricplus.injection.mixin.features.item.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1776;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1776.class)
public abstract class MixinEnderpearlItem {
   @Inject(method = "method_7836", at = @At("HEAD"), cancellable = true)
   private void removeCreativeModeEnderPearl(class_1937 world, class_1657 user, class_1268 hand, CallbackInfoReturnable<class_1269> ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) && user.method_31549().field_7477) {
         ci.setReturnValue(class_1269.field_5811);
      }
   }
}
