package com.viaversion.viafabricplus.injection.mixin.features.movement.constants;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_4050;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1007.class)
public abstract class MixinAvatarRenderer {
   @Inject(method = "method_23206(Lnet/minecraft/class_10055;)Lnet/minecraft/class_243;", at = @At("RETURN"), cancellable = true)
   private void modifySleepingOffset(class_10055 playerEntityRenderState, CallbackInfoReturnable<class_243> cir) {
      if (playerEntityRenderState.field_53465 == class_4050.field_18078) {
         class_2350 sleepingDir = playerEntityRenderState.field_53463;
         if (sleepingDir != null) {
            if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2)) {
               cir.setReturnValue(((class_243)cir.getReturnValue()).method_1023(sleepingDir.method_10148() * 0.4, 0.0, sleepingDir.method_10165() * 0.4));
            }

            if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.b1_5tob1_5_2)) {
               cir.setReturnValue(((class_243)cir.getReturnValue()).method_1023(sleepingDir.method_10148() * 0.1, 0.0, sleepingDir.method_10165() * 0.1));
            }

            if (ProtocolTranslator.getTargetVersion().betweenInclusive(LegacyProtocolVersion.b1_6tob1_6_6, ProtocolVersion.v1_7_6)) {
               cir.setReturnValue(((class_243)cir.getReturnValue()).method_1023(0.0, 0.3F, 0.0));
            }
         }
      }
   }

   @Redirect(
      method = "method_23206(Lnet/minecraft/class_10055;)Lnet/minecraft/class_243;",
      at = @At(value = "FIELD", target = "Lnet/minecraft/class_10055;field_53410:Z")
   )
   private boolean disableSneakPositionOffset(class_10055 instance) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_11_1) && instance.field_53410;
   }
}
