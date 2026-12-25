package com.viaversion.viafabricplus.injection.mixin.features.swinging;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_1309.class)
public abstract class MixinLivingEntity {
   @WrapWithCondition(method = "method_7329", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_6104(Lnet/minecraft/class_1268;)V"))
   private boolean dontSwingHand(class_1309 instance, class_1268 hand) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_15_2);
   }
}
