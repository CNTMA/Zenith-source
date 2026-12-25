package com.viaversion.viafabricplus.injection.mixin.features.networking.limitation;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_2535;
import net.minecraft.class_635;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_635.class)
public abstract class MixinClientHandshakePacketListenerImpl {
   @Redirect(method = "method_12585", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_2535;method_10760(IZ)V"))
   private void pre1_17_1CompressionBehaviour(class_2535 instance, int compressionThreshold, boolean rejectsBadPackets) {
      instance.method_10760(compressionThreshold, ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_17));
   }
}
