package com.viaversion.viafabricplus.protocoltranslator.impl.provider.vialegacy;

import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.settings.impl.AuthenticationSettings;
import com.viaversion.viafabricplus.util.ChatUtil;
import com.viaversion.viaversion.api.connection.UserConnection;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.raphimc.vialegacy.protocol.release.r1_2_4_5tor1_3_1_2.provider.OldAuthProvider;

public final class ViaFabricPlusOldAuthProvider extends OldAuthProvider {
   public void sendAuthRequest(UserConnection connection, String serverId) {
      if ((Boolean)AuthenticationSettings.INSTANCE.verifySessionForOnlineModeServers.getValue()) {
         try {
            class_310 client = class_310.method_1551();
            client.method_73361().comp_837().joinServer(client.method_1548().method_44717(), client.method_1548().method_1674(), serverId);
         } catch (Exception e) {
            ((class_2535)connection.getChannel().attr(ProtocolTranslator.CLIENT_CONNECTION_ATTRIBUTE_KEY).get())
               .method_10747(ChatUtil.prefixText(class_2561.method_43471("betacraft.viafabricplus.failed_to_verify_session")));
            ViaFabricPlusImpl.INSTANCE.getLogger().error("Error occurred while calling join server to verify session", e);
         }
      }
   }
}
