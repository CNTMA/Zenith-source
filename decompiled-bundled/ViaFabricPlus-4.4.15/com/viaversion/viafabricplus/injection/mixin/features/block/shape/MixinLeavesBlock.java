package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2397;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_4970.class_2251;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2397.class)
public abstract class MixinLeavesBlock extends class_2248 {
   public MixinLeavesBlock(class_2251 settings) {
      super(settings);
   }

   @Inject(method = "method_25959", at = @At("HEAD"), cancellable = true)
   private void changeSidesShape(class_2680 state, class_1922 world, class_2338 pos, CallbackInfoReturnable<class_265> cir) {
      if (ProtocolTranslator.getTargetVersion().betweenInclusive(ProtocolVersion.v1_14, ProtocolVersion.v1_15_2)) {
         cir.setReturnValue(super.method_25959(state, world, pos));
      }
   }
}
