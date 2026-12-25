package com.viaversion.viafabricplus.injection.mixin.features.movement.slowdown;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1777;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_1777.class)
public abstract class MixinEnderEyeItem {
   @WrapWithCondition(method = "method_7836", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_6019(Lnet/minecraft/class_1268;)V"))
   private boolean removeItemSlowdown(class_1657 instance, class_1268 hand) {
      return ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_11);
   }
}
