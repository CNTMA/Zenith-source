package org.zenith;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.Environment;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import java.net.Proxy;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.SocialInteractionsManager;
import net.minecraft.client.session.ProfileKeys;
import net.minecraft.client.session.Session;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.client.session.report.ReporterEnvironment;
import net.minecraft.client.session.telemetry.TelemetryManager;
import net.minecraft.util.ApiServices;
import net.minecraft.util.Util;
import org.zenith.utility.mixin.accessors.MinecraftClientAccessor;

public final class MojangApi {
   private static final Environment EventSetScreen = new Environment(
      "https://sessionserver.mojang.com", "https://api.minecraftservices.com", "https://api.mojang.com", "PROD"
   );
   private static Session lllIl11lIl1l1l1l1;
   private static ApiServices ll11II1I1l1;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void II1Il11l111II11IIl(MinecraftClient var0, Session var1, boolean var2) {
      MinecraftClientAccessor var3 = (MinecraftClientAccessor)var0;
      Proxy var4 = var3.zenith$getNetworkProxy();
      String var5 = var2 ? "Mojang PROD" : "окружение по умолчанию";
      System.out.println("[ZenithAlts] Сессия " + var1.getUsername() + ": пересобираю сервисы на " + var5 + "...");
      CompletableFuture.runAsync(() -> {
         YggdrasilAuthenticationService var6 = var2 ? new YggdrasilAuthenticationService(var4, EventSetScreen) : new YggdrasilAuthenticationService(var4);
         ApiServices var7 = ApiServices.create(var6, var0.runDirectory);
         UUID var8 = var1.getUuidOrNull();
         CompletableFuture var9 = CompletableFuture.supplyAsync(() -> var7.sessionService().fetchProfile(var8, true), Util.getDownloadWorkerExecutor());
         UserApiService var10 = UserApiService.OFFLINE;
         String var11 = var1.getAccessToken();
         if (var11 != null && !var11.isBlank()) {
            try {
               var10 = var6.createUserApiService(var11);
            } catch (Throwable var18) {
               System.err.println("[ZenithAlts] Не удалось создать UserApiService: " + var18.getMessage());
            }
         }

         UserApiService var12 = var10;
         CompletableFuture var13 = CompletableFuture.supplyAsync(() -> {
            try {
               return var12.fetchProperties();
            } catch (AuthenticationException var2xx) {
               System.err.println("[ZenithAlts] Не удалось получить свойства аккаунта: " + var2xx.getMessage());
               return UserApiService.OFFLINE_PROPERTIES;
            }
         }, Util.getDownloadWorkerExecutor());
         SocialInteractionsManager var14 = new SocialInteractionsManager(var0, var12);
         TelemetryManager var15 = new TelemetryManager(var0, var12, var1);
         ProfileKeys var16 = ProfileKeys.create(var12, var1, var0.runDirectory.toPath());
         AbuseReportContext var17 = AbuseReportContext.create(ReporterEnvironment.ofIntegratedServer(), var12);
         var0.execute(() -> {
            if (var0.getSession() == var1) {
               var3.zenith$setApiServices(var7);
               var3.zenith$setGameProfileFuture(var9);
               var3.zenith$setUserApiService(var12);
               var3.zenith$setUserPropertiesFuture(var13);
               var3.zenith$setSocialInteractionsManager(var14);
               var3.zenith$setTelemetryManager(var15);
               var3.zenith$setProfileKeys(var16);
               var3.zenith$setAbuseReportContext(var17);
               ll11II1I1l1 = var2 ? var7 : null;
               System.out.println("[ZenithAlts] Сервисы для " + var1.getUsername() + " переключены на " + var5 + ".");
            }
         });
      }, Util.getDownloadWorkerExecutor()).exceptionally(var0x -> {
         System.err.println("[ZenithAlts] Ошибка пересборки сервисов: " + var0x.getMessage());
         var0x.printStackTrace();
         return null;
      });
   }

   private MojangApi() {
   }

   public static void IllI1l1l1(MinecraftClient var0) {
      if (__avt == 23070) {
         Session var1 = var0.getSession();
         if (var1 != null && var1 != lllIl11lIl1l1l1l1) {
            lllIl11lIl1l1l1l1 = var1;
            if (l1I1IlllIlI(var1)) {
               II1Il11l111II11IIl(var0, var1, true);
            } else if (ll11II1I1l1 != null && var0.getApiServices() == ll11II1I1l1) {
               II1Il11l111II11IIl(var0, var1, false);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static String II1Il11l111II11IIl(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && var2.isJsonPrimitive() ? var2.getAsString() : null;
   }

   public static boolean l1I1IlllIlI(Session var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (var0.getXuid().isPresent()) {
         return true;
      }

      String var1 = var0.getAccessToken();
      if (var1 == null) {
         return false;
      }

      String[] var2 = var1.split("\\.");
      if (var2.length != 3) {
         return false;
      }

      try {
         JsonElement var3 = JsonParser.parseString(new String(Base64.getUrlDecoder().decode(var2[1]), StandardCharsets.UTF_8));
         if (!var3.isJsonObject()) {
            return false;
         }

         JsonObject var4 = var3.getAsJsonObject();
         return var4.has("xuid") || "XBOX".equalsIgnoreCase(II1Il11l111II11IIl(var4, "auth"));
      } catch (RuntimeException var5) {
         return false;
      }
   }
}
