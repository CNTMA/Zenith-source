package com.viaversion.viafabricplus.protocoltranslator.impl.platform;

import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.protocoltranslator.impl.viaversion.ViaFabricPlusConfig;
import com.viaversion.viafabricplus.protocoltranslator.protocol.ViaFabricPlusProtocol;
import com.viaversion.viafabricplus.protocoltranslator.util.JLoggerToSLF4J;
import com.viaversion.viafabricplus.save.SaveManager;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.configuration.AbstractViaConfig;
import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.platform.UserConnectionViaVersionPlatform;
import com.viaversion.viaversion.util.GsonUtil;
import java.io.File;
import java.util.Collection;
import java.util.Map;
import java.util.logging.Logger;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.ModMetadata;
import net.fabricmc.loader.api.metadata.Person;
import net.minecraft.class_310;
import org.slf4j.LoggerFactory;

public final class ViaFabricPlusViaVersionPlatform extends UserConnectionViaVersionPlatform {
   public ViaFabricPlusViaVersionPlatform(File dataFolder) {
      super(dataFolder);
   }

   public Logger createLogger(String name) {
      return new JLoggerToSLF4J(LoggerFactory.getLogger(name));
   }

   public String getPlatformName() {
      return "ViaFabricPlus";
   }

   public String getPlatformVersion() {
      return ViaFabricPlusImpl.INSTANCE.getVersion();
   }

   protected AbstractViaConfig createConfig() {
      return new ViaFabricPlusConfig(new File(this.getDataFolder(), "viaversion.yml"), this.getLogger());
   }

   public void sendCustomPayload(UserConnection connection, String channel, byte[] message) {
      PacketWrapper customPayload = PacketWrapper.create(ViaFabricPlusProtocol.INSTANCE.getCustomPayloadPacketType(), connection);
      customPayload.write(Types.STRING, channel);
      customPayload.write(Types.REMAINING_BYTES, message);
      customPayload.scheduleSendToServer(ViaFabricPlusProtocol.class);
   }

   public void sendCustomPayloadToClient(UserConnection connection, String channel, byte[] message) {
      PacketWrapper customPayload = PacketWrapper.create(ViaFabricPlusProtocol.INSTANCE.getClientboundCustomPayloadPacketType(), connection);
      customPayload.write(Types.STRING, channel);
      customPayload.write(Types.REMAINING_BYTES, message);
      customPayload.scheduleSend(ViaFabricPlusProtocol.class);
   }

   public JsonObject getDump() {
      JsonObject platformDump = new JsonObject();
      platformDump.addProperty("impl_version", ViaFabricPlusImpl.INSTANCE.getImplVersion());
      platformDump.addProperty("native_version", ProtocolTranslator.NATIVE_VERSION.toString());
      platformDump.addProperty("target_version", ProtocolTranslator.getTargetVersion().toString());
      platformDump.addProperty("in_world", class_310.method_1551().field_1687 != null);
      Collection<ModContainer> allMods = FabricLoader.getInstance().getAllMods();
      JsonArray mods = new JsonArray(allMods.size());

      for (ModContainer modContainer : allMods) {
         ModMetadata metadata = modContainer.getMetadata();
         JsonObject mod = new JsonObject();
         mod.addProperty("id", metadata.getId());
         mod.addProperty("name", metadata.getName());
         mod.addProperty("version", metadata.getVersion().getFriendlyString());
         JsonArray authors = new JsonArray(metadata.getAuthors().size());

         for (Person person : metadata.getAuthors()) {
            JsonObject info = new JsonObject();
            Map<String, String> contactMap = person.getContact().asMap();
            if (!contactMap.isEmpty()) {
               JsonObject contact = new JsonObject();
               contactMap.forEach(contact::addProperty);
               info.add("contact", contact);
            }

            info.addProperty("name", person.getName());
            authors.add(info);
         }

         mod.add("authors", authors);
         mods.add(mod);
      }

      platformDump.add("mods", mods);
      com.google.gson.JsonObject settings = new com.google.gson.JsonObject();
      SaveManager.INSTANCE.getSettingsSave().writeSettings(settings);
      platformDump.add("settings", (JsonElement)GsonUtil.getGson().fromJson(settings.toString(), JsonObject.class));
      return platformDump;
   }
}
