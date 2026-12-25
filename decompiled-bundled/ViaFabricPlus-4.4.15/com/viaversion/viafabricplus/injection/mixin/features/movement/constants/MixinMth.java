package com.viaversion.viafabricplus.injection.mixin.features.movement.constants;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_3532;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_3532.class)
public abstract class MixinMth {
   @Shadow
   @Final
   private static float[] field_15725;

   @Inject(method = "method_15374", at = @At("HEAD"), cancellable = true)
   private static void changeSinScaling(double i, CallbackInfoReturnable<Float> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_9)) {
         float index = (float)i;
         cir.setReturnValue(field_15725[(int)(index * 10430.378F) & 65535]);
      }
   }

   @Inject(method = "method_15362", at = @At("HEAD"), cancellable = true)
   private static void changeCosScaling(double i, CallbackInfoReturnable<Float> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_9)) {
         float index = (float)i;
         cir.setReturnValue(field_15725[(int)(index * 10430.378F + 16384.0F) & 65535]);
      }
   }
}
