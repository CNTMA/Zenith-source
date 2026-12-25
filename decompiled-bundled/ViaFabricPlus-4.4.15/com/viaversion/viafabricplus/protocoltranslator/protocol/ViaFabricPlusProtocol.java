package com.viaversion.viafabricplus.protocoltranslator.protocol;

import com.google.common.collect.Lists;
import com.viaversion.viafabricplus.features.entity.metadata_handling.WolfHealthTracker1_14_4;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypesProvider;
import com.viaversion.viaversion.api.protocol.packet.provider.SimplePacketTypesProvider;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.version.VersionedTypes;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.packet.ServerboundPackets1_21_6;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ClientboundConfigurationPackets1_21_9;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ServerboundConfigurationPackets1_21_9;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ServerboundPacket1_21_9;
import com.viaversion.viaversion.protocols.v1_21_9to1_21_11.packet.ClientboundPacket1_21_11;
import com.viaversion.viaversion.protocols.v1_21_9to1_21_11.packet.ClientboundPackets1_21_11;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.util.ProtocolUtil;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.Map.Entry;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import net.raphimc.vialegacy.protocol.beta.b1_8_0_1tor1_0_0_1.types.Typesb1_8_0_1;
import net.raphimc.vialegacy.protocol.release.r1_2_4_5tor1_3_1_2.types.Types1_2_4;
import net.raphimc.vialegacy.protocol.release.r1_4_2tor1_4_4_5.types.Types1_4_2;
import net.raphimc.vialegacy.protocol.release.r1_7_6_10tor1_8.types.Types1_7_6;

public final class ViaFabricPlusProtocol
   extends AbstractProtocol<ClientboundPacket1_21_11, ClientboundPacket1_21_11, ServerboundPacket1_21_9, ServerboundPacket1_21_9> {
   public static final ViaFabricPlusProtocol INSTANCE = new ViaFabricPlusProtocol();
   private static final NavigableMap<ProtocolVersion, ViaFabricPlusProtocol.ItemTypes> ITEM_TYPES = new TreeMap<>();

   public ViaFabricPlusProtocol() {
      super(ClientboundPacket1_21_11.class, ClientboundPacket1_21_11.class, ServerboundPacket1_21_9.class, ServerboundPacket1_21_9.class);
   }

   protected void registerPackets() {
      this.registerServerbound(
         ServerboundConfigurationPackets1_21_9.CUSTOM_PAYLOAD,
         wrapper -> {
            ProtocolVersion serverVersion = wrapper.user().getProtocolInfo().serverProtocolVersion();
            if (serverVersion.newerThanOrEqualTo(ProtocolVersion.v1_21_5) && !serverVersion.equals(wrapper.user().getProtocolInfo().protocolVersion())) {
               String channel = Key.namespaced((String)wrapper.passthrough(Types.STRING));
               if (channel.equals("minecraft:register") || channel.equals("minecraft:unregister")) {
                  List<String> channels = Lists.newArrayList(
                     new String((byte[])wrapper.passthrough(Types.SERVERBOUND_CUSTOM_PAYLOAD_DATA), StandardCharsets.UTF_8).split("\u0000")
                  );
                  if (channels.remove("fabric:extended_block_state_particle_effect_sync")) {
                     if (!channels.isEmpty()) {
                        wrapper.set(Types.SERVERBOUND_CUSTOM_PAYLOAD_DATA, 0, String.join("\u0000", channels).getBytes(StandardCharsets.UTF_8));
                     } else {
                        wrapper.cancel();
                     }
                  }
               }
            }
         }
      );
   }

   public void init(UserConnection connection) {
      super.init(connection);
      ProtocolVersion serverVersion = ProtocolTranslator.getTargetVersion(connection.getChannel());
      if (serverVersion.olderThanOrEqualTo(ProtocolVersion.v1_14_4)) {
         connection.put(new WolfHealthTracker1_14_4());
      }
   }

   protected void applySharedRegistrations() {
   }

   public ClientboundPacketType getClientboundCustomPayloadPacketType() {
      return this.packetTypesProvider.unmappedClientboundType(State.PLAY, "CUSTOM_PAYLOAD");
   }

   public ServerboundPacketType getCustomPayloadPacketType() {
      return this.packetTypesProvider.unmappedServerboundType(State.PLAY, "CUSTOM_PAYLOAD");
   }

   public ServerboundPacketType getSetCreativeModeSlot() {
      return this.packetTypesProvider.unmappedServerboundType(State.PLAY, "SET_CREATIVE_MODE_SLOT");
   }

   public Type<Item> getServerboundItemType(ProtocolVersion targetVersion) {
      Entry<ProtocolVersion, ViaFabricPlusProtocol.ItemTypes> entry = ITEM_TYPES.ceilingEntry(targetVersion);
      return entry.getValue().serverbound();
   }

   public Type<Item> getClientboundItemType(ProtocolVersion targetVersion) {
      Entry<ProtocolVersion, ViaFabricPlusProtocol.ItemTypes> entry = ITEM_TYPES.ceilingEntry(targetVersion);
      return entry.getValue().clientbound();
   }

   protected PacketTypesProvider<ClientboundPacket1_21_11, ClientboundPacket1_21_11, ServerboundPacket1_21_9, ServerboundPacket1_21_9> createPacketTypesProvider() {
      return new SimplePacketTypesProvider(
         ProtocolUtil.packetTypeMap(
            this.unmappedClientboundPacketType, new Class[]{ClientboundPackets1_21_11.class, ClientboundConfigurationPackets1_21_9.class}
         ),
         ProtocolUtil.packetTypeMap(this.mappedClientboundPacketType, new Class[]{ClientboundPackets1_21_11.class, ClientboundConfigurationPackets1_21_9.class}),
         ProtocolUtil.packetTypeMap(this.mappedServerboundPacketType, new Class[]{ServerboundPackets1_21_6.class, ServerboundConfigurationPackets1_21_9.class}),
         ProtocolUtil.packetTypeMap(
            this.unmappedServerboundPacketType, new Class[]{ServerboundPackets1_21_6.class, ServerboundConfigurationPackets1_21_9.class}
         )
      );
   }

   static {
      ITEM_TYPES.put(LegacyProtocolVersion.b1_8tob1_8_1, new ViaFabricPlusProtocol.ItemTypes(Types1_4_2.NBTLESS_ITEM, Typesb1_8_0_1.CREATIVE_ITEM));
      ITEM_TYPES.put(LegacyProtocolVersion.r1_2_4tor1_2_5, ViaFabricPlusProtocol.ItemTypes.same(Types1_2_4.NBT_ITEM));
      ITEM_TYPES.put(ProtocolVersion.v1_7_6, ViaFabricPlusProtocol.ItemTypes.same(Types1_7_6.ITEM));
      ITEM_TYPES.put(ProtocolVersion.v1_12_2, ViaFabricPlusProtocol.ItemTypes.same(Types.ITEM1_8));
      ITEM_TYPES.put(ProtocolVersion.v1_13_1, ViaFabricPlusProtocol.ItemTypes.same(Types.ITEM1_13));
      ITEM_TYPES.put(ProtocolVersion.v1_20, ViaFabricPlusProtocol.ItemTypes.same(Types.ITEM1_13_2));
      ITEM_TYPES.put(ProtocolVersion.v1_20_3, ViaFabricPlusProtocol.ItemTypes.same(Types.ITEM1_20_2));
      ITEM_TYPES.put(ProtocolVersion.v1_20_5, ViaFabricPlusProtocol.ItemTypes.same(VersionedTypes.V1_20_5.item));
      ITEM_TYPES.put(ProtocolVersion.v1_21, ViaFabricPlusProtocol.ItemTypes.same(VersionedTypes.V1_21.item));
      ITEM_TYPES.put(ProtocolVersion.v1_21_2, ViaFabricPlusProtocol.ItemTypes.same(VersionedTypes.V1_21_2.item));
      ITEM_TYPES.put(ProtocolVersion.v1_21_4, ViaFabricPlusProtocol.ItemTypes.same(VersionedTypes.V1_21_4.item));
      ITEM_TYPES.put(ProtocolVersion.v1_21_5, new ViaFabricPlusProtocol.ItemTypes(VersionedTypes.V1_21_5.item, VersionedTypes.V1_21_5.lengthPrefixedItem));
      ITEM_TYPES.put(ProtocolVersion.v1_21_7, new ViaFabricPlusProtocol.ItemTypes(VersionedTypes.V1_21_6.item, VersionedTypes.V1_21_6.lengthPrefixedItem));
      ITEM_TYPES.put(ProtocolVersion.v1_21_9, new ViaFabricPlusProtocol.ItemTypes(VersionedTypes.V1_21_9.item, VersionedTypes.V1_21_9.lengthPrefixedItem));
      ITEM_TYPES.put(ProtocolVersion.v1_21_11, new ViaFabricPlusProtocol.ItemTypes(VersionedTypes.V1_21_11.item, VersionedTypes.V1_21_11.lengthPrefixedItem));
      ITEM_TYPES.put(ProtocolVersion.v26_1, new ViaFabricPlusProtocol.ItemTypes(VersionedTypes.V26_1.item, VersionedTypes.V26_1.lengthPrefixedItem));
      ITEM_TYPES.put(ProtocolVersion.v26_2, new ViaFabricPlusProtocol.ItemTypes(VersionedTypes.V26_2.item, VersionedTypes.V26_2.lengthPrefixedItem));
      if (!ITEM_TYPES.containsKey(ProtocolTranslator.NATIVE_VERSION)) {
         throw new IllegalStateException("Missing item type for native version");
      }
   }

   private record ItemTypes(Type<Item> clientbound, Type<Item> serverbound) {
      static ViaFabricPlusProtocol.ItemTypes same(Type<Item> type) {
         return new ViaFabricPlusProtocol.ItemTypes(type, type);
      }
   }
}
