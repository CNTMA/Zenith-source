package com.viaversion.viafabricplus.injection.mixin.features.block.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2457;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2457.class)
public abstract class MixinRedStoneWireBlock {
   @Inject(method = "method_55766", at = @At("HEAD"), cancellable = true)
   private void disableTogglingState(
      class_2680 blockState, class_1937 level, class_2338 blockPos, class_1657 player, class_3965 blockHitResult, CallbackInfoReturnable<class_1269> cir
   ) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2)) {
         cir.setReturnValue(class_1269.field_5811);
      }
   }
}
