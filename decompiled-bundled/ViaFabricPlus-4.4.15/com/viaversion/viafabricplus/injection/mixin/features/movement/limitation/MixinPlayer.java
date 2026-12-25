package com.viaversion.viafabricplus.injection.mixin.features.movement.limitation;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1657.class)
public abstract class MixinPlayer extends class_1309 {
   protected MixinPlayer(class_1299<? extends class_1309> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Inject(method = "method_6101", at = @At("HEAD"), cancellable = true)
   private void allowClimbingWhileFlying(CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_2)) {
         cir.setReturnValue(super.method_6101());
      }
   }

   @Redirect(method = "method_52558", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_238;method_1011(D)Lnet/minecraft/class_238;"))
   private class_238 removeContractionOfCollisionBox(class_238 instance, double value) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2) ? instance : instance.method_1011(value);
   }
}
