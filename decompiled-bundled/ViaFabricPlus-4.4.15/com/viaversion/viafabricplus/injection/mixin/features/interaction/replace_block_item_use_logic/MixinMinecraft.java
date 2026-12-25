package com.viaversion.viafabricplus.injection.mixin.features.interaction.replace_block_item_use_logic;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_310.class)
public abstract class MixinMinecraft {
   @ModifyExpressionValue(method = "method_1590", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_6115()Z"))
   private boolean allowBlockBreakAndItemUsageAtTheSameTime(boolean original) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_7_6) && original;
   }

   @ModifyExpressionValue(method = "method_1583", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_636;method_2923()Z"))
   private boolean allowItemUsageAndBlockBreakAtTheSameTime(boolean original) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_7_6) && original;
   }
}
