package com.viaversion.viafabricplus.injection.mixin.features.networking.legacy_chat_signature;

import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import com.viaversion.viafabricplus.injection.access.base.IConnection;
import com.viaversion.viafabricplus.injection.access.networking.legacy_chat_signature.IProfilePublicKey_Data;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.ProfileKey;
import com.viaversion.viaversion.api.minecraft.signature.storage.ChatSession1_19_0;
import com.viaversion.viaversion.api.minecraft.signature.storage.ChatSession1_19_1;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.security.PrivateKey;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.class_2535;
import net.minecraft.class_310;
import net.minecraft.class_7427;
import net.minecraft.class_7428.class_7443;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net/minecraft/class_412$1")
public abstract class MixinConnectScreen_1 {
   @Shadow
   @Final
   class_310 field_33738;

   @Inject(
      method = "run",
      at = @At(
         value = "INVOKE",
         target = "Lio/netty/channel/ChannelFuture;syncUninterruptibly()Lio/netty/channel/ChannelFuture;",
         remap = false,
         shift = Shift.AFTER
      )
   )
   private void setupChatSessions(CallbackInfo ci, @Local class_2535 clientConnection) {
      UserConnection connection = ((IConnection)clientConnection).viaFabricPlus$getUserConnection();
      if (ProtocolTranslator.getTargetVersion().betweenInclusive(ProtocolVersion.v1_19, ProtocolVersion.v1_19_1)) {
         class_7427 keyPair = (class_7427)((Optional)class_310.method_1551().method_43590().method_46522().join()).orElse(null);
         if (keyPair != null) {
            class_7443 publicKeyData = keyPair.comp_742().comp_767();
            PrivateKey privateKey = keyPair.comp_741();
            long expiresAt = publicKeyData.comp_769().toEpochMilli();
            byte[] publicKey = publicKeyData.comp_770().getEncoded();
            UUID uuid = this.field_33738.method_1548().method_44717();
            connection.put(new ChatSession1_19_1(uuid, privateKey, new ProfileKey(expiresAt, publicKey, publicKeyData.comp_771())));
            if (ProtocolTranslator.getTargetVersion() == ProtocolVersion.v1_19) {
               byte[] legacyKeySignature = ((IProfilePublicKey_Data)publicKeyData).viafabricplus$getLegacyPublicKeySignature();
               if (legacyKeySignature != null) {
                  connection.put(new ChatSession1_19_0(uuid, privateKey, new ProfileKey(expiresAt, publicKey, legacyKeySignature)));
               }
            }
         } else {
            ViaFabricPlusImpl.INSTANCE
               .getLogger()
               .error("Could not get public key signature. Joining servers with enforce-secure-profiles enabled will not work!");
         }
      }
   }
}
