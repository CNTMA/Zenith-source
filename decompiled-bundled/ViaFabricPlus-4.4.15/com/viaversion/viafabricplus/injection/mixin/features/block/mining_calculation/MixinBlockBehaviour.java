package com.viaversion.viafabricplus.injection.mixin.features.block.mining_calculation;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_1657;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_4970;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_4970.class)
public abstract class MixinBlockBehaviour {
   @Inject(method = "method_9594", at = @At("HEAD"), cancellable = true)
   private void changeMiningSpeedCalculation(class_2680 state, class_1657 player, class_1922 world, class_2338 pos, CallbackInfoReturnable<Float> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_4_6tor1_4_7)) {
         float hardness = state.method_26214(world, pos);
         if (hardness == -1.0F) {
            cir.setReturnValue(0.0F);
         } else if (!player.method_7305(state)) {
            cir.setReturnValue(1.0F / hardness / 100.0F);
         } else {
            cir.setReturnValue(player.method_7351(state) / hardness / 30.0F);
         }
      }
   }
}
