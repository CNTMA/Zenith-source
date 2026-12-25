package com.viaversion.vialoader.util;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.ProtocolInfo;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.ProtocolPathEntry;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypeMap;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.List;

public class PacketTypeUtil {
   public static ServerboundPacketType getServerboundPacketType(String var0, UserConnection var1) {
      return getServerboundPacketType(State.PLAY, var0, var1);
   }

   public static ServerboundPacketType getServerboundPacketType(State var0, String var1, UserConnection var2) {
      ProtocolInfo var3 = var2.getProtocolInfo();
      return getServerboundPacketType(var0, var1, var3.protocolVersion(), var3.serverProtocolVersion());
   }

   public static ServerboundPacketType getServerboundPacketType(State var0, String var1, ProtocolVersion var2, ProtocolVersion var3) {
      List var4 = Via.getManager().getProtocolManager().getProtocolPath(var2, var3);
      if (var4 != null) {
         ProtocolPathEntry var5 = (ProtocolPathEntry)var4.get(var4.size() - 1);
         PacketTypeMap var6 = (PacketTypeMap)var5.protocol().getPacketTypesProvider().mappedServerboundPacketTypes().get(var0);
         if (var6 != null) {
            return (ServerboundPacketType)var6.typeByName(var1);
         }
      }

      return null;
   }

   public static ClientboundPacketType getClientboundPacketType(String var0, UserConnection var1) {
      return getClientboundPacketType(State.PLAY, var0, var1);
   }

   public static ClientboundPacketType getClientboundPacketType(State var0, String var1, UserConnection var2) {
      ProtocolInfo var3 = var2.getProtocolInfo();
      return getClientboundPacketType(var0, var1, var3.protocolVersion(), var3.serverProtocolVersion());
   }

   public static ClientboundPacketType getClientboundPacketType(State var0, String var1, ProtocolVersion var2, ProtocolVersion var3) {
      List var4 = Via.getManager().getProtocolManager().getProtocolPath(var2, var3);
      if (var4 != null) {
         ProtocolPathEntry var5 = (ProtocolPathEntry)var4.get(var4.size() - 1);
         PacketTypeMap var6 = (PacketTypeMap)var5.protocol().getPacketTypesProvider().mappedClientboundPacketTypes().get(var0);
         if (var6 != null) {
            return (ClientboundPacketType)var6.typeByName(var1);
         }
      }

      return null;
   }
}
