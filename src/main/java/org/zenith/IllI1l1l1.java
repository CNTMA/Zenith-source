package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public final class IllI1l1l1 {
   public static final String lIIl1llIlI1I11Il1I1Illll = "54fd49e4-2103-4044-9603-2b028c814ec3";
   private static final String CancellableEvent = "XboxLive.signin XboxLive.offline_access";
   private static final Duration IIIlI11l111Il1ll1I1l1I1lllll = Duration.ofSeconds(30L);
   private static final String l1lll1lllI1I11 = "Zenith/3.5";
   private static final Executor I11ll1111lIl11I = Executors.newCachedThreadPool(var0 -> {
      Thread var1 = new Thread(var0, "Zenith Microsoft Auth");
      var1.setDaemon(true);
      return var1;
   });
   private static final HttpClient l1111IlIlIII1ll1I = llIlI1I1Il1I.II1Il11l111II11IIl(IIIlI11l111Il1ll1I1l1I1lllll, Redirect.NORMAL);
   private static final int __avt = __aetherealVaultGate();

   private static CompletableFuture<String[]> l1IIl11lI(String var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("AuthMethod", "RPS");
      var1.addProperty("SiteName", "user.auth.xboxlive.com");
      var1.addProperty("RpsTicket", "range=" + var0);
      JsonObject var2 = new JsonObject();
      var2.add("Properties", var1);
      var2.addProperty("RelyingParty", "http://auth.xboxlive.com");
      var2.addProperty("TokenType", "JWT");
      return II1Il11l111II11IIl("https://user.auth.xboxlive.com/user/authenticate", "application/json", var2.toString())
         .thenApply(IllI1l1l1::II1Il11l111II11IIl);
   }

   public static CompletableFuture<IllI1l1l1.l1I1IlllIlI> II1Il11l111II11IIl(String var0, Consumer<String> var1) {
      String var2 = "client_id=54fd49e4-2103-4044-9603-2b028c814ec3&refresh_token="
         + encode(var0)
         + "&grant_type=refresh_token&scope="
         + encode("XboxLive.signin XboxLive.offline_access");
      return II1Il11l111II11IIl("https://login.microsoftonline.com/consumers/oauth2/v2.0/token", "application/x-www-form-urlencoded", var2)
         .thenCompose(
            var2x -> II1Il11l111II11IIl(
               var2x.get("access_token").getAsString(), var2x.has("refresh_token") ? var2x.get("refresh_token").getAsString() : var0, var1
            )
         );
   }

   public static CompletableFuture<IllI1l1l1.l1I1IlllIlI> II1Il11l111II11IIl(IllI1l1l1.II1Il11l111II11IIl var0, Consumer<String> var1) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl(var0, var1, () -> false);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static CompletableFuture<String[]> I1lIIII1III1lIlIl1l(String var0) {
      JsonArray var1 = new JsonArray();
      var1.add(var0);
      JsonObject var2 = new JsonObject();
      var2.add("UserTokens", var1);
      var2.addProperty("SandboxId", "RETAIL");
      JsonObject var3 = new JsonObject();
      var3.add("Properties", var2);
      var3.addProperty("RelyingParty", "rp://api.minecraftservices.com/");
      var3.addProperty("TokenType", "JWT");
      return II1Il11l111II11IIl("https://xsts.auth.xboxlive.com/xsts/authorize", "application/json", var3.toString()).thenApply(IllI1l1l1::II1Il11l111II11IIl);
   }

   private static String encode(String var0) {
      return URLEncoder.encode(var0, StandardCharsets.UTF_8);
   }

   private static UUID Ill111IlI11l(String var0) {
      String var1 = var0.length() == 32
         ? var0.replaceFirst("(\\p{XDigit}{8})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}+)", "$1-$2-$3-$4-$5")
         : var0;
      return UUID.fromString(var1);
   }

   private static CompletableFuture<IllI1l1l1.l1I1IlllIlI> II1Il11l111II11IIl(String var0, String var1, Consumer<String> var2) {
      return l1IIl11lI(var0).thenCompose(var1x -> {
         var2.accept("Requesting XSTS token...");
         return I1lIIII1III1lIlIl1l(var1x[0]).thenApply(var0xx -> new String[]{var0xx[0], var0xx[1]});
      }).thenCompose(var1x -> {
         var2.accept("Authenticating with Minecraft...");
         return II1Il11l111II11IIl(var1x[0], var1x[1]);
      }).thenCompose(var2x -> {
         var2.accept("Loading profile...");
         return MojangApi(var2x).thenApply(var2xx -> new IllI1l1l1.l1I1IlllIlI(var2xx[0], Ill111IlI11l(var2xx[1]), var2x, var1));
      });
   }

   public static CompletableFuture<IllI1l1l1.l1I1IlllIlI> II1Il11l111II11IIl(IllI1l1l1.II1Il11l111II11IIl var0, Consumer<String> var1, BooleanSupplier var2) {
      return CompletableFuture.<String[]>supplyAsync(() -> {
         long var2x = System.currentTimeMillis() + var0.lllIlIIIII1l() * 1000L;
         long var4 = Math.max(1, var0.lllI1l1lllIl1l1()) * 1000L;

         while (System.currentTimeMillis() < var2x) {
            if (var2.getAsBoolean()) {
               throw new CancellationException("Login cancelled");
            }

            II1Il11l111II11IIl(var4);
            if (var2.getAsBoolean()) {
               throw new CancellationException("Login cancelled");
            }

            JsonObject var6 = Animation(var0.lllllll1II111IlII1());
            if (var6 != null) {
               if (var6.has("access_token")) {
                  return new String[]{var6.get("access_token").getAsString(), var6.has("refresh_token") ? var6.get("refresh_token").getAsString() : ""};
               }

               String var7 = var6.has("error") ? var6.get("error").getAsString() : "";
               switch (var7) {
                  case "authorization_pending":
                     break;
                  case "slow_down":
                     var4 += 5000L;
                     break;
                  case "authorization_declined":
                     throw new IllegalStateException("Login declined");
                  case "expired_token":
                     throw new IllegalStateException("Code expired");
                  default:
                     throw new IllegalStateException("Microsoft error: " + var7);
               }
            }
         }

         throw new IllegalStateException("Code expired");
      }, I11ll1111lIl11I).thenCompose(var1x -> {
         var1.accept("Signing in to Xbox Live...");
         return II1Il11l111II11IIl(var1x[0], var1x[1], var1);
      });
   }

   private static CompletableFuture<String> II1Il11l111II11IIl(String var0, String var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("identityToken", "XBL3.0 x=" + var1 + ";" + var0);
      return II1Il11l111II11IIl("https://api.minecraftservices.com/authentication/login_with_xbox", "application/json", var2.toString())
         .thenApply(var0x -> var0x.get("access_token").getAsString());
   }

   public static CompletableFuture<IllI1l1l1.II1Il11l111II11IIl> Il11lIIlI111Il() {
      if (__avt == 23070) {
         String var0 = "client_id=54fd49e4-2103-4044-9603-2b028c814ec3&scope=" + encode("XboxLive.signin XboxLive.offline_access");
         return II1Il11l111II11IIl("https://login.microsoftonline.com/consumers/oauth2/v2.0/devicecode", "application/x-www-form-urlencoded", var0)
            .thenApply(
               var0x -> new IllI1l1l1.II1Il11l111II11IIl(
                  var0x.get("user_code").getAsString(),
                  var0x.get("verification_uri").getAsString(),
                  var0x.get("device_code").getAsString(),
                  var0x.has("interval") ? var0x.get("interval").getAsInt() : 5,
                  var0x.has("expires_in") ? var0x.get("expires_in").getAsInt() : 900
               )
            );
      } else {
         throw new IllegalStateException();
      }
   }

   private IllI1l1l1() {
   }

   private static CompletableFuture<String[]> MojangApi(String var0) {
      HttpRequest var1 = HttpRequest.newBuilder()
         .uri(URI.create("https://api.minecraftservices.com/minecraft/profile"))
         .header("Authorization", "Bearer " + var0)
         .header("Accept", "application/json")
         .header("User-Agent", "Zenith/3.5")
         .timeout(IIIlI11l111Il1ll1I1l1I1lllll)
         .GET()
         .build();
      return l1111IlIlIII1ll1I.sendAsync(var1, BodyHandlers.ofString()).thenApplyAsync(var0x -> {
         if (var0x.statusCode() == 404) {
            throw new IllegalStateException("This account does not own Minecraft");
         }

         JsonObject var1x = II1Il11l111II11IIl((HttpResponse<String>)var0x, "profile");
         return new String[]{var1x.get("name").getAsString(), var1x.get("id").getAsString()};
      }, I11ll1111lIl11I);
   }

   private static JsonObject Animation(String var0) {
      String var1 = "grant_type=urn:ietf:params:oauth:grant-type:device_code&client_id=54fd49e4-2103-4044-9603-2b028c814ec3&device_code=" + encode(var0);
      HttpRequest var2 = HttpRequest.newBuilder()
         .uri(URI.create("https://login.microsoftonline.com/consumers/oauth2/v2.0/token"))
         .header("Content-Type", "application/x-www-form-urlencoded")
         .header("Accept", "application/json")
         .header("User-Agent", "Zenith/3.5")
         .timeout(IIIlI11l111Il1ll1I1l1I1lllll)
         .POST(BodyPublishers.ofString(var1))
         .build();

      try {
         HttpResponse var3 = l1111IlIlIII1ll1I.send(var2, BodyHandlers.ofString());
         return JsonParser.parseString((String)var3.body()).getAsJsonObject();
      } catch (Exception var4) {
         return null;
      }
   }

   private static JsonObject II1Il11l111II11IIl(HttpResponse<String> var0, String var1) {
      if (var0.statusCode() / 100 != 2) {
         throw new IllegalStateException("HTTP " + var0.statusCode() + " from " + var1);
      } else {
         return JsonParser.parseString((String)var0.body()).getAsJsonObject();
      }
   }

   private static void II1Il11l111II11IIl(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var3) {
         Thread.currentThread().interrupt();
         throw new IllegalStateException("Interrupted");
      }
   }

   private static CompletableFuture<JsonObject> II1Il11l111II11IIl(String var0, String var1, String var2) {
      HttpRequest var3 = HttpRequest.newBuilder()
         .uri(URI.create(var0))
         .header("Content-Type", var1)
         .header("Accept", "application/json")
         .header("User-Agent", "Zenith/3.5")
         .timeout(IIIlI11l111Il1ll1I1l1I1lllll)
         .POST(BodyPublishers.ofString(var2))
         .build();
      return l1111IlIlIII1ll1I.sendAsync(var3, BodyHandlers.ofString())
         .thenApplyAsync(var1x -> II1Il11l111II11IIl((HttpResponse<String>)var1x, var0), I11ll1111lIl11I);
   }

   private static String[] II1Il11l111II11IIl(JsonObject var0) {
      String var1 = var0.get("Token").getAsString();
      String var2 = var0.getAsJsonObject("DisplayClaims").getAsJsonArray("xui").get(0).getAsJsonObject().get("uhs").getAsString();
      return new String[]{var1, var2};
   }

   public static final class II1Il11l111II11IIl {
      private final String IllIIlIlllIIIIl1lIIl;
      private final String l1lIIl1IlI1IIII1llIII1l1lI;
      private final String l1Il1I1I1I1I1l1l1llI111I;
      private final int lI1II1ll1IIlI1l1lIl1;
      private final int I1IlII1l1l1lll;
      private static final int __avt = 23070;

      public int lllIlIIIII1l() {
         return this.I1IlII1l1l1lll;
      }

      public int lllI1l1lllIl1l1() {
         return this.lI1II1ll1IIlI1l1lIl1;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "userCode=" + this.IllIIlIlllIIIIl1lIIl + ", " + "verificationUri=" + this.l1lIIl1IlI1IIII1llIII1l1lI + ", " + "deviceCode=" + this.l1Il1I1I1I1I1l1l1llI111I + ", " + "interval=" + this.lI1II1ll1IIlI1l1lIl1 + ", " + "expiresIn=" + this.I1IlII1l1l1lll + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String lllllll1II111IlII1() {
         return this.l1Il1I1I1I1I1l1l1llI111I;
      }

      public String llI1lIII() {
         return this.IllIIlIlllIIIIl1lIIl;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IllIIlIlllIIIIl1lIIl, this.l1lIIl1IlI1IIII1llIII1l1lI, this.l1Il1I1I1I1I1l1l1llI111I, this.lI1II1ll1IIlI1l1lIl1, this.I1IlII1l1l1lll);
      }

      public String llII1lI1I1l() {
         return this.l1lIIl1IlI1IIII1llIII1l1lI;
      }

      public String hashCode_R1() {
         return null;
      }

      public II1Il11l111II11IIl(String var1, String var2, String var3, int var4, int var5) {
         this.IllIIlIlllIIIIl1lIIl = var1;
         this.l1lIIl1IlI1IIII1llIII1l1lI = var2;
         this.l1Il1I1I1I1I1l1l1llI111I = var3;
         this.lI1II1ll1IIlI1l1lIl1 = var4;
         this.I1IlII1l1l1lll = var5;
      }
   }

   public static final class l1I1IlllIlI {
      private final String lIllllII11IIIll11I;
      private final UUID lIllll1l1II1Il1Il;
      private final String ll1lI11I11l1Il1II;
      private final String I1Il11lI11lIIll1l;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "name=" + this.lIllllII11IIIll11I + ", " + "uuid=" + this.lIllll1l1II1Il1Il + ", " + "accessToken=" + this.ll1lI11I11l1Il1II + ", " + "refreshToken=" + this.I1Il11lI11lIIll1l + "]";
      }

      public String lI1ll11IlIl1II1lIlll1I() {
         return this.I1Il11lI11lIIll1l;
      }

      public l1I1IlllIlI(String var1, UUID var2, String var3, String var4) {
         this.lIllllII11IIIll11I = var1;
         this.lIllll1l1II1Il1Il = var2;
         this.ll1lI11I11l1Il1II = var3;
         this.I1Il11lI11lIIll1l = var4;
      }

      public String I1IIIlll11l1llIl1ll() {
         return this.ll1lI11I11l1Il1II;
      }

      public String name() {
         return this.lIllllII11IIIll11I;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lIllllII11IIIll11I, this.lIllll1l1II1Il1Il, this.ll1lI11I11l1Il1II, this.I1Il11lI11lIIll1l);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public UUID uuid() {
         return this.lIllll1l1II1Il1Il;
      }
   }
}
