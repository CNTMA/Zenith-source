package com.viaversion.viafabricplus.injection.mixin.features.block.interaction;

import com.viaversion.viafabricplus.features.block.interaction.Block1_14;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2399;
import net.minecraft.class_2537;
import net.minecraft.class_2680;
import net.minecraft.class_4538;
import net.minecraft.class_8810;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_8810.class, class_2399.class, class_2537.class})
public abstract class MixinCanPlaceAt1_14 {
   @Inject(method = "method_9558", at = @At("RETURN"), cancellable = true)
   private void canPlaceAt1_14(class_2680 state, class_4538 world, class_2338 pos, CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14)) {
         class_2248 block = world.method_8320(pos).method_26204();
         if (Block1_14.isExceptBlockForAttachWithPiston(block)) {
            cir.setReturnValue(false);
         }
      }
   }
}
