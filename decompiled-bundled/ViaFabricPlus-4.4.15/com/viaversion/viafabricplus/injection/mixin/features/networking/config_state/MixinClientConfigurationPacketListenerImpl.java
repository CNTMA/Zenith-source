package com.viaversion.viafabricplus.injection.mixin.features.networking.config_state;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_2535;
import net.minecraft.class_310;
import net.minecraft.class_8673;
import net.minecraft.class_8674;
import net.minecraft.class_8675;
import net.minecraft.class_8733;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_8674.class)
public abstract class MixinClientConfigurationPacketListenerImpl extends class_8673 {
   protected MixinClientConfigurationPacketListenerImpl(class_310 client, class_2535 connection, class_8675 connectionState) {
      super(client, connection, connectionState);
   }

   @Inject(method = "method_52794", at = @At("HEAD"))
   private void disableAutoRead(class_8733 packet, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_3)) {
         this.field_45589.field_11651.config().setAutoRead(false);
      }
   }

   @Inject(method = "method_52794", at = @At("RETURN"))
   private void enableAutoRead(class_8733 packet, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_3)) {
         this.field_45589.field_11651.config().setAutoRead(true);
      }
   }
}
