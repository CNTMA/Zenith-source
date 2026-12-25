package com.viaversion.viafabricplus.injection.mixin.features.block.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_12206;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_4969;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_4969.class)
public abstract class MixinRespawnAnchorBlock {
   @Inject(method = "method_55766", at = @At("RETURN"), cancellable = true)
   private void swingHand(
      class_2680 blockState, class_1937 level, class_2338 blockPos, class_1657 player, class_3965 blockHitResult, CallbackInfoReturnable<class_1269> cir
   ) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_9)
         && cir.getReturnValue() == class_1269.field_21466
         && !(Boolean)level.method_75728().method_75697(class_12206.field_63757, blockPos)) {
         cir.setReturnValue(class_1269.field_5812);
      }
   }
}
