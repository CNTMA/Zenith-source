package com.viaversion.viafabricplus.injection.mixin.features.block.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1269;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2362;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2362.class)
public abstract class MixinFlowerPotBlock {
   @Shadow
   @Final
   private class_2248 field_11101;

   @Inject(
      method = "method_55766",
      at = @At(value = "FIELD", target = "Lnet/minecraft/class_2362;field_11101:Lnet/minecraft/class_2248;", ordinal = 0),
      cancellable = true
   )
   private void alwaysConsume(CallbackInfoReturnable<class_1269> ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_10) && this.field_11101 != class_2246.field_10124) {
         ci.setReturnValue(class_1269.field_21466);
      }
   }
}
