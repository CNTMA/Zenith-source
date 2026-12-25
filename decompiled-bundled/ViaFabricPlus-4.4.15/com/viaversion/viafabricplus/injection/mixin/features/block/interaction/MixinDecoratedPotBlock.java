package com.viaversion.viafabricplus.injection.mixin.features.block.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_8168;
import net.minecraft.class_1269.class_9860;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_8168.class)
public abstract class MixinDecoratedPotBlock {
   @Redirect(
      method = "method_55765",
      at = @At(value = "FIELD", target = "Lnet/minecraft/class_1269;field_5812:Lnet/minecraft/class_1269$class_9860;", ordinal = 0)
   )
   private class_9860 dontSwingHand() {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21) ? class_1269.field_21466 : class_1269.field_5812;
   }

   @Inject(method = "method_55765", at = @At("HEAD"), cancellable = true)
   private void alwaysPass(
      class_1799 stack,
      class_2680 state,
      class_1937 world,
      class_2338 pos,
      class_1657 player,
      class_1268 hand,
      class_3965 hit,
      CallbackInfoReturnable<class_1269> cir
   ) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_2)) {
         cir.setReturnValue(class_1269.field_5811);
      }
   }
}
