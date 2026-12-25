package com.viaversion.viafabricplus.protocoltranslator.impl.provider.viaversion;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.protocols.v1_8to1_9.provider.CompressionProvider;
import net.minecraft.class_2535;

public final class ViaFabricPlusCompressionProvider extends CompressionProvider {
   public void handlePlayCompression(UserConnection user, int threshold) {
      class_2535 connection = (class_2535)user.getChannel().attr(ProtocolTranslator.CLIENT_CONNECTION_ATTRIBUTE_KEY).get();
      connection.method_10760(threshold, true);
   }
}
