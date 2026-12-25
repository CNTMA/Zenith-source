package com.viaversion.viafabricplus.injection.mixin.features.movement.sprinting_and_sneaking;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1309.class)
public abstract class MixinLivingEntity {
   @Shadow
   public float field_6212;
   @Shadow
   public float field_6250;

   @Inject(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_6128()Z"))
   private void moveMovementSpeedFactors(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
         this.field_6212 *= 0.98F;
         this.field_6250 *= 0.98F;
      }
   }
}
