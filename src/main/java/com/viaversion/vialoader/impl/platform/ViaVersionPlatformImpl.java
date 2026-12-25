package com.viaversion.vialoader.impl.platform;

import com.viaversion.vialoader.impl.viaversion.VLApiBase;
import com.viaversion.vialoader.impl.viaversion.VLViaConfig;
import com.viaversion.vialoader.util.JLoggerToSLF4J;
import com.viaversion.vialoader.util.PacketTypeUtil;
import com.viaversion.vialoader.util.VLTask;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.ViaAPI;
import com.viaversion.viaversion.api.configuration.ViaVersionConfig;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.ViaPlatform;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.configuration.AbstractViaConfig;
import com.viaversion.viaversion.util.VersionInfo;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import org.slf4j.LoggerFactory;

public class ViaVersionPlatformImpl implements ViaPlatform<UserConnection> {
   private static final Logger LOGGER = new JLoggerToSLF4J(LoggerFactory.getLogger("ViaVersion"));
   private final File dataFolder;
   private final AbstractViaConfig config;
   private final ViaAPI<UserConnection> api;

   public ViaVersionPlatformImpl(File var1) {
      this.dataFolder = new File(var1, "ViaLoader");
      this.config = this.createConfig();
      this.api = this.createApi();
   }

   public Logger getLogger() {
      return LOGGER;
   }

   public String getPlatformName() {
      return "ViaLoader";
   }

   public String getPlatformVersion() {
      return "4.0.6";
   }

   public String getPluginVersion() {
      return VersionInfo.getVersion();
   }

   public VLTask runAsync(Runnable var1) {
      return new VLTask(Via.getManager().getScheduler().execute(var1));
   }

   public VLTask runRepeatingAsync(Runnable var1, long var2) {
      return new VLTask(Via.getManager().getScheduler().scheduleRepeating(var1, 0L, var2 * 50L, TimeUnit.MILLISECONDS));
   }

   public VLTask runSync(Runnable var1) {
      return this.runAsync(var1);
   }

   public VLTask runSync(Runnable var1, long var2) {
      return new VLTask(Via.getManager().getScheduler().schedule(var1, var2 * 50L, TimeUnit.MILLISECONDS));
   }

   public VLTask runRepeatingSync(Runnable var1, long var2) {
      return this.runRepeatingAsync(var1, var2);
   }

   public void sendCustomPayload(UserConnection var1, String var2, byte[] var3) {
      ServerboundPacketType var4 = PacketTypeUtil.getServerboundPacketType("CUSTOM_PAYLOAD", var1);
      if (var4 == null) {
         throw new IllegalStateException("Cannot send custom payload if client and server are on the same version or if the server version does not support it");
      }

      PacketWrapper var5 = PacketWrapper.create(var4, var1);
      var5.write(Types.STRING, var2);
      var5.write(Types.REMAINING_BYTES, var3);
      var5.scheduleSendToServerRaw();
   }

   public boolean hasPlugin(String var1) {
      return false;
   }

   public boolean couldBeReloading() {
      return false;
   }

   public boolean isProxy() {
      return true;
   }

   public ViaAPI<UserConnection> getApi() {
      return this.api;
   }

   public ViaVersionConfig getConf() {
      return this.config;
   }

   public File getDataFolder() {
      return this.dataFolder;
   }

   protected AbstractViaConfig createConfig() {
      return new VLViaConfig(new File(this.dataFolder, "viaversion.yml"), this.getLogger());
   }

   protected ViaAPI<UserConnection> createApi() {
      return new VLApiBase();
   }
}
