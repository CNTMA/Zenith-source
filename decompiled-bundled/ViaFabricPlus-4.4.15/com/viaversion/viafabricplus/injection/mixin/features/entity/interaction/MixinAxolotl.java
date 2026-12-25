package com.viaversion.viafabricplus.injection.mixin.features.entity.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_5328;
import net.minecraft.class_5762;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_5762.class)
public abstract class MixinAxolotl {
   @Redirect(
      method = "method_6475",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_5328;method_30012(Lnet/minecraft/class_1799;Lnet/minecraft/class_1657;Lnet/minecraft/class_1799;)Lnet/minecraft/class_1799;"
      )
   )
   private class_1799 dontExchangeStack(class_1799 inputStack, class_1657 player, class_1799 outputStack) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_5)
         ? outputStack
         : class_5328.method_30012(inputStack, player, outputStack);
   }
}
