package com.viaversion.viafabricplus.injection.mixin.features.movement.constants;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1297;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1297.class)
public abstract class MixinEntity {
   @ModifyConstant(
      method = "method_72084(Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_10774$class_10775;Lit/unimi/dsi/fastutil/longs/LongSet;I)I",
      constant = @Constant(doubleValue = 1.0E-5F)
   )
   private double fixBlockCollisionMargin(double constant) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_1)) {
         return 0.001;
      } else {
         return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21) ? 1.0E-7 : constant;
      }
   }

   @ModifyConstant(method = "method_18795", constant = @Constant(doubleValue = 1.0E-7))
   private static double fixVelocityEpsilon(double epsilon) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2) ? 1.0E-4 : epsilon;
   }

   @Inject(method = "method_5871", at = @At("HEAD"), cancellable = true)
   private void expandHitBox(CallbackInfoReturnable<Float> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         cir.setReturnValue(0.1F);
      }
   }
}
