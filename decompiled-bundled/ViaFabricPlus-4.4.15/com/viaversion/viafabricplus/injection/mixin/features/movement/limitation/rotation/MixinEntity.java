package com.viaversion.viafabricplus.injection.mixin.features.movement.limitation.rotation;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1297.class)
public abstract class MixinEntity {
   @Redirect(method = "method_36457", at = @At(value = "INVOKE", target = "Ljava/lang/Math;clamp(FFF)F", remap = false))
   private float dontClampPitch(float value, float min, float max) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21) ? value : Math.clamp(value, min, max);
   }

   @Redirect(method = {"method_36456", "method_36457"}, at = @At(value = "INVOKE", target = "Ljava/lang/Float;isFinite(F)Z"))
   private boolean allowInfiniteValues(float f) {
      return Float.isFinite(f) || this instanceof class_746 && ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_16_4);
   }

   @Inject(method = "method_5631(FF)Lnet/minecraft/class_243;", at = @At("HEAD"), cancellable = true)
   private void revertCalculation(float pitch, float yaw, CallbackInfoReturnable<class_243> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(class_243.method_1030(pitch, yaw));
      }
   }
}
