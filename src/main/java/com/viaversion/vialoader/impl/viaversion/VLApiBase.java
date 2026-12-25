package com.viaversion.vialoader.impl.viaversion;

import com.viaversion.viaversion.ViaAPIBase;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import io.netty.buffer.ByteBuf;

public class VLApiBase extends ViaAPIBase<UserConnection> {
   public ProtocolVersion getPlayerProtocolVersion(UserConnection var1) {
      return var1.getProtocolInfo().protocolVersion();
   }

   public void sendRawPacket(UserConnection var1, ByteBuf var2) {
      var1.scheduleSendRawPacket(var2);
   }
}
