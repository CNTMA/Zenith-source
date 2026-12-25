package com.viaversion.viafabricplus.injection.mixin.base.connection;

import com.viaversion.viafabricplus.injection.access.base.IConnection;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_635;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import net.raphimc.vialegacy.protocol.release.r1_6_4tor1_7_2_5.storage.ProtocolMetadataStorage;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_635.class)
public abstract class MixinClientHandshakePacketListenerImpl {
   @Shadow
   @Final
   private class_2535 field_3707;

   @Inject(method = "method_2892", at = @At("HEAD"), cancellable = true)
   private void onlyVerifySessionInOnlineMode(String serverId, CallbackInfoReturnable<class_2561> cir) {
      IConnection mixinClientConnection = (IConnection)this.field_3707;
      if (mixinClientConnection.viaFabricPlus$getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_6_4)
         && !((ProtocolMetadataStorage)mixinClientConnection.viaFabricPlus$getUserConnection().get(ProtocolMetadataStorage.class)).isAuthenticate()) {
         cir.setReturnValue(null);
      }
   }
}
