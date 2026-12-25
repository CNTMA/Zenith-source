package com.viaversion.viafabricplus.injection.mixin.features.bedrock.movement;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_746;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_746.class)
public abstract class MixinLocalPlayer {
   @Shadow
   protected abstract boolean method_74047(boolean var1);

   @Redirect(method = {"method_65949", "method_48300"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_74047(Z)Z"))
   private boolean allowNonSwimWaterSprinting(class_746 instance, boolean allowTouchingWater) {
      return this.method_74047(
         allowTouchingWater
            || ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) && (instance.method_5681() || instance.method_24828())
      );
   }
}
