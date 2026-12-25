package com.viaversion.viafabricplus.protocoltranslator.translator;

import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.protocoltranslator.protocol.ViaFabricPlusProtocol;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.Direction;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_12to1_12_1.packet.ClientboundPackets1_12_1;
import io.netty.buffer.Unpooled;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_9129;

public final class ItemTranslator {
   public static Item mcToVia(class_1799 stack, ProtocolVersion targetVersion) {
      UserConnection connection = ProtocolTranslator.createDummyUserConnection(ProtocolTranslator.NATIVE_VERSION, targetVersion);

      try {
         class_9129 buf = new class_9129(Unpooled.buffer(), class_310.method_1551().method_1562().method_29091());
         buf.method_52998(0);
         class_1799.field_58141.encode(buf, stack);
         PacketWrapper setCreativeModeSlot = PacketWrapper.create(ViaFabricPlusProtocol.INSTANCE.getSetCreativeModeSlot(), buf, connection);
         connection.getProtocolInfo().getPipeline().transform(Direction.SERVERBOUND, State.PLAY, setCreativeModeSlot);
         setCreativeModeSlot.read(Types.SHORT);
         return (Item)setCreativeModeSlot.read(ViaFabricPlusProtocol.INSTANCE.getServerboundItemType(targetVersion));
      } catch (Throwable t) {
         ViaFabricPlusImpl.INSTANCE.getLogger().error("Error converting native item stack to ViaVersion {} item stack", targetVersion, t);
         return null;
      }
   }

   public static class_1799 viaToMc(Item item, ProtocolVersion sourceVersion) {
      UserConnection connection = ProtocolTranslator.createDummyUserConnection(ProtocolTranslator.NATIVE_VERSION, sourceVersion);

      try {
         Protocol<?, ?, ?, ?> sourceProtocol = connection.getProtocolInfo()
            .getPipeline()
            .reversedPipes()
            .stream()
            .filter(p -> !p.isBaseProtocol())
            .findFirst()
            .orElseThrow();
         PacketWrapper containerSetSlot = PacketWrapper.create(
            sourceProtocol.getPacketTypesProvider().unmappedClientboundType(State.PLAY, ClientboundPackets1_12_1.CONTAINER_SET_SLOT.getName()), connection
         );
         if (sourceVersion.newerThanOrEqualTo(ProtocolVersion.v1_8)) {
            containerSetSlot.write(Types.UNSIGNED_BYTE, (short)0);
         } else {
            containerSetSlot.write(Types.BYTE, (byte)0);
         }

         containerSetSlot.write(Types.SHORT, (short)0);
         containerSetSlot.write(ViaFabricPlusProtocol.INSTANCE.getClientboundItemType(sourceVersion), item != null ? item.copy() : null);
         containerSetSlot.resetReader();
         containerSetSlot.user().getProtocolInfo().getPipeline().transform(Direction.CLIENTBOUND, State.PLAY, containerSetSlot);
         class_9129 buf = new class_9129(Unpooled.buffer(), class_310.method_1551().method_1562().method_29091());
         containerSetSlot.setPacketType(null);
         containerSetSlot.writeToBuffer(buf);
         buf.readUnsignedByte();
         buf.method_10816();
         buf.readShort();
         return (class_1799)class_1799.field_49268.decode(buf);
      } catch (Throwable t) {
         ViaFabricPlusImpl.INSTANCE.getLogger().error("Error converting ViaVersion {} item to native item stack", sourceVersion, t);
         return class_1799.field_8037;
      }
   }
}
