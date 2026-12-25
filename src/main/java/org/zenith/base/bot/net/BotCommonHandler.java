package org.zenith.base.bot.net;

import com.mojang.logging.LogUtils;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.NetworkThreadUtils;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.packet.BrandCustomPayload;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.UnknownCustomPayload;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.common.CookieResponseC2SPacket;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket.Status;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.network.packet.s2c.common.CookieRequestS2CPacket;
import net.minecraft.network.packet.s2c.common.CustomPayloadS2CPacket;
import net.minecraft.network.packet.s2c.common.CustomReportDetailsS2CPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.common.KeepAliveS2CPacket;
import net.minecraft.network.packet.s2c.common.ResourcePackRemoveS2CPacket;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import net.minecraft.network.packet.s2c.common.ServerLinksS2CPacket;
import net.minecraft.network.packet.s2c.common.ServerTransferS2CPacket;
import net.minecraft.network.packet.s2c.common.StoreCookieS2CPacket;
import net.minecraft.server.ServerLinks;
import net.minecraft.server.ServerLinks.Entry;
import net.minecraft.server.ServerLinks.StringifiedEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.zenith.IllIIlIlllIIIIl1lIIl;
import org.zenith.base.bot.client.BotClient;

public abstract class BotCommonHandler implements ClientCommonPacketListener {
   private static final Logger LOGGER = LogUtils.getLogger();
   private static final long RESOURCE_PACK_DOWNLOAD_MIN_MS = 400L;
   private static final long RESOURCE_PACK_DOWNLOAD_MAX_MS = 1600L;
   private static final long RESOURCE_PACK_RELOAD_MIN_MS = 250L;
   private static final long RESOURCE_PACK_RELOAD_MAX_MS = 900L;
   private static final ScheduledExecutorService RESOURCE_PACK_TIMER = Executors.newSingleThreadScheduledExecutor(var0 -> {
      Thread var1 = new Thread(var0, "hbot-resource-pack");
      var1.setDaemon(true);
      return var1;
   });
   protected final BotClient client;
   protected final BotConnection connection;
   protected final Map<Identifier, byte[]> serverCookies;
   @Nullable
   protected String brand;
   protected Map<String, String> customReportDetails;
   protected ServerLinks serverLinks;
   private static final int __avt = __aetherealVaultGate();

   public void onCustomPayload(CustomPayloadS2CPacket packet) {
      CustomPayload var2 = packet.payload();
      if (!(var2 instanceof UnknownCustomPayload)) {
         NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
         if (var2 instanceof BrandCustomPayload var3) {
            this.brand = var3.brand();
         } else {
            this.onCustomPayload(var2);
         }
      }
   }

   public void onDisconnected(DisconnectionInfo info) {
      this.client.onConnectionTerminated(info);
   }

   protected BotCommonHandler(BotClient var1, BotConnection var2, BotConnectionState var3) {
      this.client = var1;
      this.connection = var2;
      this.brand = var3.brand();
      this.serverCookies = var3.serverCookies();
      this.customReportDetails = var3.customReportDetails();
      this.serverLinks = var3.serverLinks();
   }

   protected void onCustomPayload(CustomPayload var1) {
      LOGGER.debug("Bot {} ignored custom payload {}", this.client.getName(), var1.getId().id());
   }

   public void onDisconnect(DisconnectS2CPacket packet) {
      this.connection.disconnect(packet.reason());
   }

   public BotConnection getConnection() {
      return this.connection;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void onKeepAlive(KeepAliveS2CPacket packet) {
      this.sendPacket(new KeepAliveC2SPacket(packet.getId()));
   }

   public void onServerLinks(ServerLinksS2CPacket packet) {
      NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
      ArrayList var2 = new ArrayList(packet.links().size());

      for (StringifiedEntry var4 : packet.links()) {
         try {
            URI var5 = Util.validateUri(var4.link());
            var2.add(new Entry(var4.type(), var5));
         } catch (Exception var6) {
            LOGGER.warn("Bot {} received invalid server link {}: {}", new Object[]{this.client.getName(), var4.type(), var4.link()});
         }
      }

      this.serverLinks = new ServerLinks(var2);
   }

   public void onServerTransfer(ServerTransferS2CPacket packet) {
      this.connection.disconnect(Text.literal("Bot transfer not supported"));
   }

   public void sendPacket(Packet<?> var1) {
      if (this.connection.getPacketListener() == this) {
         this.connection.send(var1);
      }
   }

   public void onResourcePackSend(ResourcePackSendS2CPacket packet) {
      UUID var2 = packet.id();
      if (!isValidResourcePackUrl(packet.url())) {
         this.connection.send(new ResourcePackStatusC2SPacket(var2, Status.INVALID_URL));
      } else {
         this.connection.send(new ResourcePackStatusC2SPacket(var2, Status.ACCEPTED));
         ThreadLocalRandom var3 = ThreadLocalRandom.current();
         long var4 = var3.nextLong(400L, 1600L);
         long var6 = var4 + var3.nextLong(250L, 900L);
         RESOURCE_PACK_TIMER.schedule(() -> this.sendResourcePackStatus(var2, Status.DOWNLOADED), var4, TimeUnit.MILLISECONDS);
         RESOURCE_PACK_TIMER.schedule(() -> this.sendResourcePackStatus(var2, Status.SUCCESSFULLY_LOADED), var6, TimeUnit.MILLISECONDS);
      }
   }

   public void onCustomReportDetails(CustomReportDetailsS2CPacket packet) {
      NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
      this.customReportDetails = packet.details();
   }

   public void onResourcePackRemove(ResourcePackRemoveS2CPacket packet) {
   }

   public void onPacketException(Packet packet, Exception exception) {
      LOGGER.error(
         "Bot {} failed to handle packet {}, disconnecting",
         new Object[]{this.client.getName(), packet == null ? "null" : packet.getClass().getSimpleName(), exception}
      );
      this.connection.disconnect(Text.translatable("disconnect.packetError"));
   }

   final void firePacketEvent(Packet<?> var1) {
      if (__avt == 23070) {
         this.client.getEventBus().call(new IllIIlIlllIIIIl1lIIl(this.client, var1));
      } else {
         throw new IllegalStateException();
      }
   }

   private void sendResourcePackStatus(UUID var1, Status var2) {
      if (this.connection.isOpen()) {
         this.connection.send(new ResourcePackStatusC2SPacket(var1, var2));
      }
   }

   public boolean isConnectionOpen() {
      if (__avt == 23070) {
         return this.connection.isOpen();
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean isValidResourcePackUrl(String var0) {
      try {
         String var1 = new URL(var0).getProtocol();
         return "http".equals(var1) || "https".equals(var1);
      } catch (MalformedURLException var2) {
         return false;
      }
   }

   public void onCookieRequest(CookieRequestS2CPacket packet) {
      NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
      this.connection.send(new CookieResponseC2SPacket(packet.key(), this.serverCookies.get(packet.key())));
   }

   public void onStoreCookie(StoreCookieS2CPacket packet) {
      NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
      this.serverCookies.put(packet.key(), packet.payload());
   }

   public String getBrand() {
      return this.brand == null ? "" : this.brand;
   }

   public void onPing(CommonPingS2CPacket packet) {
      NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
      this.sendPacket(new CommonPongC2SPacket(packet.getParameter()));
   }
}
