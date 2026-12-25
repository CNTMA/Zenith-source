package org.zenith.base.bot.client;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

public final class BotClientConfig {
   private final String name;
   private final UUID uuid;
   private final String host;
   private final int port;
   private final String proxy;
   private final String brand;
   private final int protocolVersion;
   public static final String DEFAULT_BRAND = "vanilla";
   public static final int NATIVE_PROTOCOL_VERSION = -1;
   private static final int __avt = 23070;

   public static UUID offlineUuid(String var0) {
      return UUID.nameUUIDFromBytes(("OfflinePlayer:" + var0).getBytes(StandardCharsets.UTF_8));
   }

   public static BotClientConfig offline(String var0, String var1, int var2, String var3, int var4) {
      if (__avt == 23070) {
         return new BotClientConfig(var0, offlineUuid(var0), var1, var2, var3, "vanilla", var4);
      } else {
         throw new IllegalStateException();
      }
   }

   public static BotClientConfig offline(String var0, String var1, int var2, String var3) {
      if (__avt == 23070) {
         return offline(var0, var1, var2, var3, -1);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public BotClientConfig(String var1, UUID var2, String var3, int var4, String var5, String var6, int var7) {
      this.name = var1;
      this.uuid = var2;
      this.host = var3;
      this.port = var4;
      this.proxy = var5;
      this.brand = var6;
      this.protocolVersion = var7;
   }
}
