package com.viaversion.viafabricplus.injection.mixin.features.movement.liquid;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1299;
import net.minecraft.class_1496;
import net.minecraft.class_1506;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1506.class)
public abstract class MixinSkeletonHorse extends class_1496 {
   protected MixinSkeletonHorse(class_1299<? extends class_1496> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Inject(method = "method_6120", at = @At("HEAD"), cancellable = true)
   private void modifyBaseWaterMovementSpeedMultiplier(CallbackInfoReturnable<Float> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(super.method_6120());
      }
   }
}
