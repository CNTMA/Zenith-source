package com.viaversion.viafabricplus.features.classic.cpe_extension;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.connection.UserConnection;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import net.lenni0451.reflect.Enums;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import net.raphimc.vialegacy.protocol.classic.c0_30cpetoc0_28_30.data.ClassicProtocolExtension;
import net.raphimc.vialegacy.protocol.classic.c0_30cpetoc0_28_30.packet.ClientboundPacketsc0_30cpe;

public final class CPEAdditions {
   public static final List<ClassicProtocolExtension> ALLOWED_EXTENSIONS = new ArrayList<>();
   public static final Map<Integer, ClientboundPacketsc0_30cpe> CUSTOM_PACKETS = new HashMap<>();
   public static final List<class_1792> EXTENDED_CLASSIC_ITEMS = new ArrayList<>();
   public static ClientboundPacketsc0_30cpe EXT_WEATHER_TYPE;
   private static boolean snowing = false;

   public static void init() {
      EXTENDED_CLASSIC_ITEMS.add(class_1802.field_8194);
      EXTENDED_CLASSIC_ITEMS.add(class_1802.field_8689);
      EXTENDED_CLASSIC_ITEMS.add(class_1802.field_20384);
      EXTENDED_CLASSIC_ITEMS.add(class_1802.field_8749);
      EXTENDED_CLASSIC_ITEMS.add(class_1802.field_8810);
      EXTENDED_CLASSIC_ITEMS.add(class_1802.field_19056);
      EXTENDED_CLASSIC_ITEMS.add(class_1802.field_8426);
      EXTENDED_CLASSIC_ITEMS.add(class_1802.field_8084);
      EXTENDED_CLASSIC_ITEMS.add(class_1802.field_8702);
      EXTENDED_CLASSIC_ITEMS.add(class_1802.field_8746);
      EXTENDED_CLASSIC_ITEMS.add(class_1802.field_8565);
      EXTENDED_CLASSIC_ITEMS.add(class_1802.field_20395);
      allowExtension(ClassicProtocolExtension.ENV_WEATHER_TYPE);
      EXT_WEATHER_TYPE = createNewPacket(ClassicProtocolExtension.ENV_WEATHER_TYPE, 31, (user, buf) -> buf.readByte());
   }

   public static boolean isSnowing() {
      return ProtocolTranslator.getTargetVersion().equals(LegacyProtocolVersion.c0_30cpe) && snowing;
   }

   public static void setSnowing(boolean snowing) {
      CPEAdditions.snowing = snowing;
   }

   public static void allowExtension(ClassicProtocolExtension classicProtocolExtension) {
      ALLOWED_EXTENSIONS.add(classicProtocolExtension);
   }

   public static ClientboundPacketsc0_30cpe createNewPacket(
      ClassicProtocolExtension classicProtocolExtension, int packetId, BiConsumer<UserConnection, ByteBuf> packetSplitter
   ) {
      ClientboundPacketsc0_30cpe packet = (ClientboundPacketsc0_30cpe)Enums.newInstance(
         ClientboundPacketsc0_30cpe.class,
         classicProtocolExtension.getName(),
         ClassicProtocolExtension.values().length,
         new Class[]{int.class, BiConsumer.class},
         new Object[]{packetId, packetSplitter}
      );
      Enums.addEnumInstance(ClientboundPacketsc0_30cpe.class, packet);
      CUSTOM_PACKETS.put(packetId, packet);
      return packet;
   }
}
