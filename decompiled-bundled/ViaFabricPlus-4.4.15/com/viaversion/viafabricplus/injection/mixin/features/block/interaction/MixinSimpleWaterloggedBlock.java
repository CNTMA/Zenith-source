package com.viaversion.viafabricplus.injection.mixin.features.block.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1309;
import net.minecraft.class_1922;
import net.minecraft.class_1936;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3610;
import net.minecraft.class_3611;
import net.minecraft.class_3737;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_3737.class)
public interface MixinSimpleWaterloggedBlock {
   @Inject(method = "method_10310", at = @At("RETURN"), cancellable = true)
   private void preventLiquidPlacement1_12_2(
      class_1309 livingEntity, class_1922 blockGetter, class_2338 blockPos, class_2680 blockState, class_3611 fluid, CallbackInfoReturnable<Boolean> cir
   ) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(false);
      }
   }

   @Inject(method = "method_10311", at = @At("HEAD"), cancellable = true)
   private void preventLiquidPlacement1_12_2(
      class_1936 levelAccessor, class_2338 blockPos, class_2680 blockState, class_3610 fluidState, CallbackInfoReturnable<Boolean> cir
   ) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(false);
      }
   }
}
