package com.viaversion.viafabricplus.injection.mixin.features.bedrock.inventory;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Types;
import net.minecraft.class_490;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import net.raphimc.viabedrock.protocol.BedrockProtocol;
import net.raphimc.viabedrock.protocol.ServerboundBedrockPackets;
import net.raphimc.viabedrock.protocol.data.enums.bedrock.generated.InteractPacket_Action;
import net.raphimc.viabedrock.protocol.storage.EntityTracker;
import net.raphimc.viabedrock.protocol.types.BedrockTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_490.class)
public abstract class MixinInventoryScreen {
   @Inject(method = "<init>", at = @At("RETURN"))
   private void sendBedrockPacket(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         UserConnection connection = ProtocolTranslator.getPlayNetworkUserConnection();
         PacketWrapper interact = PacketWrapper.create(ServerboundBedrockPackets.INTERACT, connection);
         interact.write(Types.UNSIGNED_BYTE, (short)InteractPacket_Action.OpenInventory.getValue());
         interact.write(BedrockTypes.UNSIGNED_VAR_LONG, ((EntityTracker)connection.get(EntityTracker.class)).getClientPlayer().runtimeId());
         interact.write(BedrockTypes.OPTIONAL_POSITION_3F, null);
         interact.sendToServer(BedrockProtocol.class);
      }
   }
}
