package com.viaversion.viafabricplus.injection.mixin.features.movement.jump;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1309;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1309.class)
public abstract class MixinLivingEntity {
   @Shadow
   protected boolean field_6282;
   @Shadow
   private int field_6228;

   @Redirect(method = "method_6043", at = @At(value = "INVOKE", target = "Ljava/lang/Math;max(DD)D"))
   private double dontLimitJumpVelocity(double a, double b) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21) ? a : Math.max(a, b);
   }

   @Redirect(method = "method_26318", at = @At(value = "FIELD", target = "Lnet/minecraft/class_1309;field_6282:Z"))
   private boolean disableJumpOnLadder(class_1309 self) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_13_2) && this.field_6282;
   }

   @Inject(method = "method_6007", at = @At("HEAD"))
   private void removeJumpDelay(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThan(LegacyProtocolVersion.r1_0_0tor1_0_1)) {
         this.field_6228 = 0;
      }
   }
}
