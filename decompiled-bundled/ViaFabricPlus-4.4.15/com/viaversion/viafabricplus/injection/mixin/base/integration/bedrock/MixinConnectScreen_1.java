package com.viaversion.viafabricplus.injection.mixin.base.integration.bedrock;

import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import com.viaversion.viafabricplus.injection.access.base.IConnection;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.save.SaveManager;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.io.IOException;
import java.security.KeyPair;
import java.util.UUID;
import net.minecraft.class_2535;
import net.raphimc.minecraftauth.bedrock.BedrockAuthManager;
import net.raphimc.minecraftauth.bedrock.model.MinecraftMultiplayerToken;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import net.raphimc.viabedrock.protocol.storage.AuthData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net/minecraft/class_412$1")
public abstract class MixinConnectScreen_1 {
   @Inject(
      method = "run",
      at = @At(
         value = "INVOKE",
         target = "Lio/netty/channel/ChannelFuture;syncUninterruptibly()Lio/netty/channel/ChannelFuture;",
         remap = false,
         shift = Shift.AFTER
      )
   )
   private void setupBedrockAccount(CallbackInfo ci, @Local class_2535 clientConnection) throws IOException {
      UserConnection connection = ((IConnection)clientConnection).viaFabricPlus$getUserConnection();
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         BedrockAuthManager bedrockSession = SaveManager.INSTANCE.getAccountsSave().getBedrockAccount();
         if (bedrockSession != null) {
            MinecraftMultiplayerToken multiplayerToken = (MinecraftMultiplayerToken)bedrockSession.getMinecraftMultiplayerToken().refresh();
            KeyPair sessionKeyPair = bedrockSession.getSessionKeyPair();
            UUID deviceId = bedrockSession.getDeviceId();
            connection.put(new AuthData(multiplayerToken.getToken(), sessionKeyPair, deviceId));
         } else {
            ViaFabricPlusImpl.INSTANCE.getLogger().warn("Could not get Bedrock account. Joining online mode servers will not work!");
         }
      }
   }
}
