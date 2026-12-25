package org.zenith.utility.discord;

import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.util.Locale;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.CloudPresence;
import org.zenith.NetRegionManager;
import org.zenith.base.cloud.site.IllI1l1l1;
import org.zenith.base.cloud.site.MojangApi;
import org.zenith.client.screens.nlgui.chat.ChatCompose;
import org.zenith.client.screens.nlgui.panel.ProfilePanel;
import org.zenith.utility.discord.utils.DiscordEventHandlers;
import org.zenith.utility.discord.utils.DiscordRPC;
import org.zenith.utility.discord.utils.DiscordRichPresence;
import org.zenith.utility.discord.utils.RPCButton;

public class DiscordManager {
   private static final DiscordManager.DiscordInfo OFFLINE = new DiscordManager.DiscordInfo("Unknown", "", "");
   private static final long PUSH_MS = 5000L;
   private final DiscordManager.DiscordDaemonThread discordDaemonThread = new DiscordManager.DiscordDaemonThread();
   private volatile boolean running = true;
   private volatile boolean connected;
   private DiscordManager.DiscordInfo info = OFFLINE;
   private final long sessionStart = System.currentTimeMillis() / 1000L;
   private String lastPushed = "";
   private long lastPushAt;
   private DiscordEventHandlers handlers;
   private static final int __avt = __aetherealVaultGate();

   @Generated
   public void setLastPushed(String var1) {
      this.lastPushed = var1;
   }

   public void load() throws IOException {
   }

   private void connect() {
      this.handlers = new DiscordEventHandlers.Builder()
         .ready(
            var1 -> {
               II1Il11l111II11IIl.l1I1IlllIlI()
                  .lIIIlI1III1()
                  .setInfo(
                     new DiscordManager.DiscordInfo(
                        var1.username, "https://cdn.discordapp.com/avatars/" + var1.userId + "/" + var1.avatar + ".png", var1.userId
                     )
                  );
               this.lastPushed = "";
               this.lastPushAt = 0L;
               this.push();
            }
         )
         .build();
      DiscordRPC.INSTANCE.Discord_Initialize("1524110600555331776", this.handlers, true, "");
      this.connected = true;
   }

   @Generated
   public DiscordManager.DiscordInfo getInfo() {
      return this.info;
   }

   public void init() {
      if (__avt == 23070) {
         String var1 = System.getProperty("os.name").toLowerCase();
         if (!var1.contains("linux")) {
            DiscordManager.DiscordDaemonThread var10000 = this.discordDaemonThread;
            this.discordDaemonThread.setDaemon(true);
            var10000.start();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static String where() {
      try {
         String var0 = ChatCompose.server();
         if (var0.isEmpty()) {
            return "В главном меню";
         }

         if (var0.startsWith("singleplayer")) {
            return "Одиночная игра";
         }

         String var1 = IllI1l1l1.lIll1Il1lll111l11l1I1llllI(var0, ChatCompose.mode());
         return var1.isEmpty() ? "В игре" : var1;
      } catch (Throwable var2) {
         return "В главном меню";
      }
   }

   @Generated
   public void setRunning(boolean var1) {
      this.running = var1;
   }

   private static String withStatus(String var0) {
      try {
         CloudPresence var1 = CloudPresence.III1II11I111();
         if (var1 == null) {
            return var0;
         }

         String var2 = var1.l11llIlIl1();
         String var3 = II1Il11l111II11IIl.l1I1IlllIlI().CloudPresence().I1II1lIIl11ll1.getValue();
         String var4 = !"online".equals(var2) && !"menu".equals(var2) ? CloudPresence.IIIl1llll1lIIlI1lIlII1l1lI1III(var2) : "";
         if (var3 != null && !var3.isBlank()) {
            var4 = var4.isEmpty() ? var3.strip() : var4 + ": " + var3.strip();
         }

         String var5 = var4.isEmpty() ? var0 : var0 + " · " + var4;
         return var5.length() > 120 ? var5.substring(0, 120) : var5;
      } catch (Throwable var6) {
         return var0;
      }
   }

   private void disconnect() {
      if (this.connected) {
         this.connected = false;
         this.lastPushed = "";
         this.lastPushAt = 0L;
         DiscordRPC var10000 = DiscordRPC.INSTANCE;
         DiscordRPC.INSTANCE.Discord_ClearPresence();
         var10000.Discord_Shutdown();
         this.handlers = null;
         this.info = OFFLINE;
      }
   }

   private static String identity() {
      try {
         II1Il11l111II11IIl.II1Il11l111II11IIl_1 var0 = II1Il11l111II11IIl.l1I1IlllIlI().lI11II1lI11llI1I1lIIl();
         String var1 = var0.getUsername();
         String var2 = var0.I1Il11IlI();
         String var3 = roleLabel();
         String var4 = var1 + (var2 != null && !var2.isBlank() ? " [" + var2 + "]" : "");
         return var3.isEmpty() ? var4 : var4 + " · " + var3;
      } catch (Exception var5) {
         return "Zenith";
      }
   }

   @Generated
   public void setConnected(boolean var1) {
      this.connected = var1;
   }

   @Generated
   public String getLastPushed() {
      return this.lastPushed;
   }

   private boolean wanted() {
      try {
         ProfilePanel var1 = II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getProfilePanel();
         return var1 == null || var1.getDiscordRPC().getSetting().isEnabled();
      } catch (Exception var2) {
         return true;
      }
   }

   @Generated
   public void setInfo(DiscordManager.DiscordInfo var1) {
      this.info = var1;
   }

   public void stopRPC() {
      if (__avt == 23070) {
         this.running = false;
         this.disconnect();
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public boolean isRunning() {
      return this.running;
   }

   private void push() {
      String var1 = identity();
      String var2 = withStatus(where());
      String var3 = var1 + "\u0000" + var2;
      long var4 = System.currentTimeMillis();
      if (!var3.equals(this.lastPushed) && var4 - this.lastPushAt >= 5000L) {
         this.lastPushed = var3;
         this.lastPushAt = var4;
         DiscordRichPresence var6 = new DiscordRichPresence.Builder()
            .setStartTimestamp(this.sessionStart)
            .setDetails(var1)
            .setState(var2)
            .setLargeImage("https://s13.gifyu.com/images/blr1p.png", "zenithdlc.com")
            .setButtons(
               RPCButton.create("Telegram", "https://t.reset/zenithdlc"), RPCButton.create("Сайт", NetRegionManager.IllIlll1II11l1I1l().get(0) + "/")
            )
            .build();
         DiscordRPC.INSTANCE.Discord_UpdatePresence(var6);
      }
   }

   @Generated
   public DiscordManager.DiscordDaemonThread getDiscordDaemonThread() {
      return this.discordDaemonThread;
   }

   @Generated
   public boolean isConnected() {
      return this.connected;
   }

   @Generated
   public long getSessionStart() {
      return this.sessionStart;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static String roleLabel() {
      String var0 = "";

      try {
         String var1 = MojangApi.lll11I11I1IIIlIIIlI1IlIl().IlIIl1l1Ill1();
         var0 = var1 == null ? "" : var1.trim();
      } catch (Throwable var4) {
      }

      if (var0.isEmpty()) {
         try {
            var0 = II1Il11l111II11IIl.l1I1IlllIlI().lI11II1lI11llI1I1lIIl().Il1lI1l1I1II1I1IIIllI().getName();
         } catch (Exception var3) {
            return "";
         }
      }
      return switch (var0.toLowerCase(Locale.ROOT)) {
         case "administrator", "admin" -> "Админ";
         case "support", "moderator" -> "Модератор";
         case "media" -> "Медиа";
         case "private" -> "Private";
         case "opus", "recode" -> "Opus";
         case "opus/private" -> "Opus/Private";
         case "legacy" -> "Legacy";
         case "autobuy" -> "AutoBuy";
         case "alpha" -> "Opus/Private";
         case "user" -> "Игрок";
         default -> var0;
      };
   }

   @Generated
   public void setLastPushAt(long var1) {
      this.lastPushAt = var1;
   }

   @Generated
   public long getLastPushAt() {
      return this.lastPushAt;
   }

   class DiscordDaemonThread extends Thread {
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public void run() {
         if (__avt == 23070) {
            this.setName("Discord-RPC");

            try {
               for (MinecraftClient var1 = MinecraftClient.getInstance();
                  var1 == null || var1.getTextureManager() == null;
                  var1 = MinecraftClient.getInstance()
               ) {
                  Thread.sleep(500L);
               }

               for (; DiscordManager.this.running; Thread.sleep(500L)) {
                  boolean var2 = DiscordManager.this.wanted();
                  if (var2 && !DiscordManager.this.connected) {
                     DiscordManager.this.connect();
                  } else if (!var2 && DiscordManager.this.connected) {
                     DiscordManager.this.disconnect();
                  }

                  if (DiscordManager.this.connected) {
                     DiscordRPC.INSTANCE.Discord_RunCallbacks();
                     DiscordManager.this.push();
                     DiscordManager.this.load();
                  }
               }
            } catch (Exception var3) {
               DiscordManager.this.stopRPC();
            }

            super.run();
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class DiscordInfo {
      private final String userName;
      private final String avatarUrl;
      private final String userId;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.userName, this.avatarUrl, this.userId);
      }

      @Override
      public final String toString() {
         return "DiscordInfo[" + "userName=" + this.userName + ", " + "avatarUrl=" + this.avatarUrl + ", " + "userId=" + this.userId + "]";
      }

      public DiscordInfo(String var1, String var2, String var3) {
         this.userName = var1;
         this.avatarUrl = var2;
         this.userId = var3;
      }
   }
}
