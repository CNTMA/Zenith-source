package com.viaversion.viafabricplus.util;

import com.viaversion.viafabricplus.injection.access.base.IServerData;
import com.viaversion.viafabricplus.injection.access.base.bedrock.IServerAddress;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import dev.kastle.netty.channel.nethernet.config.NetherNetAddress;
import net.minecraft.class_310;
import net.minecraft.class_412;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_642.class_8678;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;

public final class ConnectionUtil {
   public static void connect(String address, ProtocolVersion version) {
      connect(address, address, version);
   }

   public static void connect(String name, String address) {
      connect(name, address, null);
   }

   public static void connect(String name, String address, ProtocolVersion version) {
      class_639 serverAddress = class_639.method_2950(address);
      class_642 entry = new class_642(name, serverAddress.method_2952(), class_8678.field_45611);
      if (version != null) {
         ((IServerData)entry).viaFabricPlus$forceVersion(version);
      }

      class_412.method_36877(class_310.method_1551().field_1755, class_310.method_1551(), serverAddress, entry, false, null);
   }

   public static void connectNetherNet(NetherNetAddress address) {
      class_639 serverAddress = class_639.method_2950(address.getNetworkId() + ".nethernet.viafabricplus.localhost");
      ((IServerAddress)serverAddress).viaFabricPlus$setNetherNetAddress(address);
      class_642 entry = new class_642("Bedrock Realm " + address.getNetworkId(), serverAddress.method_2952(), class_8678.field_45611);
      ((IServerData)entry).viaFabricPlus$forceVersion(BedrockProtocolVersion.bedrockLatest);
      class_412.method_36877(class_310.method_1551().field_1755, class_310.method_1551(), serverAddress, entry, false, null);
   }
}
