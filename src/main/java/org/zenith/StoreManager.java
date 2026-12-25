package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayOutputStream;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodySubscriber;
import java.net.http.HttpResponse.BodySubscribers;
import java.net.http.HttpResponse.ResponseInfo;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Flow.Subscription;
import java.util.function.Function;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class StoreManager {
   private static final Logger l1I1l11l111llIIIllllllll1ll = LoggerFactory.getLogger("Zenith/Store");
   private static final Duration I1lI111ll11llII1l1lllI = Duration.ofSeconds(30L);
   private static final long I11lIllIl1lIlI1I11lIIII = 33554432L;
   private static final Duration III11Il11IlI = Duration.ofSeconds(130L);
   public static final int I111lIIl11IIl1111111I = 524288;
   public static final int l11II1llllll11l = 32;
   public static final String lll1Il111l1lll11lI11lIl1II11ll = "config";
   public static final String I1llll1Il1l1Il1llIl1II = "script";
   public static final String I111Il1II1I11lIlIlIl11l = "PRIVATE";
   public static final String IlIl1lIIIlIlI1ll1II1l11l1l = "FRIENDS";
   public static final String IllIlII1I = "PUBLIC";
   public static final String IIl1lll11I11I = "CODE";
   private final CloudManager I1I1IIII1lII1I;
   private final HttpClient l1lI1l1llll11ll1IlIIl = llIlI1I1Il1I.II1Il11l111II11IIl(Duration.ofSeconds(10L));
   private static final int l11l11llllI11111Il1IIll = 1024;
   private static final LinkedHashMap<UUID, StoreManager.lIIl11l111lIIl1ll> lIlI1ll1I1I = new LinkedHashMap<UUID, StoreManager.lIIl11l111lIIl1ll>(
      64, 0.75F, false
   ) {
      private static final int __avt = 23070;

      @Override
      protected boolean removeEldestEntry(Entry<UUID, StoreManager.lIIl11l111lIIl1ll> var1) {
         if (__avt == 23070) {
            return this.size() > 1024;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   };
   private static final int __avt = __aetherealVaultGate();

   public CompletableFuture<StoreManager.IllI1l1l1> II1Il11l111II11IIl(UUID var1, String var2, String var3, String var4) {
      JsonObject var5 = new JsonObject();
      if (var2 != null) {
         var5.addProperty("name", var2);
      }

      if (var3 != null) {
         var5.addProperty("description", var3);
      }

      if (var4 != null) {
         var5.addProperty("visibility", var4);
      }

      return this.II1Il11l111II11IIl("POST", "edit/" + var1, var5.toString().getBytes(StandardCharsets.UTF_8))
         .thenApply(StoreManager.IllI1l1l1::I1lIl1lIIl1l111lllIlIIlIIlI1);
   }

   public CompletableFuture<int[]> MojangApi(UUID var1) {
      return this.II1Il11l111II11IIl("POST", "like/" + var1, null)
         .thenApply(var0 -> new int[]{II1Il11l111II11IIl(var0, "likes", 0), IllI1l1l1(var0, "liked") ? 1 : 0});
   }

   public CompletableFuture<Void> II1Il11l111II11IIl(long var1, long var3) {
      return this.II1Il11l111II11IIl("DELETE", "dm/" + var1 + "?id=" + var3, null).thenApply(var0 -> null);
   }

   private static boolean IllI1l1l1(JsonObject var0, String var1) {
      try {
         return var0.has(var1) && !var0.get(var1).isJsonNull() && var0.get(var1).getAsBoolean();
      } catch (RuntimeException var3) {
         return false;
      }
   }

   public CompletableFuture<StoreManager.IllI1l1l1> I1lIIII1III1lIlIl1l(UUID var1) {
      return this.II1Il11l111II11IIl("DELETE", "preview/" + var1, null).thenApply(StoreManager.IllI1l1l1::I1lIl1lIIl1l111lllIlIIlIIlI1);
   }

   public CompletableFuture<StoreManager.IllI1l1l1> IllI1l1l1(UUID var1) {
      return this.II1Il11l111II11IIl("DELETE", "market/" + var1, null).thenApply(StoreManager.IllI1l1l1::I1lIl1lIIl1l111lllIlIIlIIlI1);
   }

   public BodySubscriber lIIl11l111lIIl1ll(ResponseInfo var1) {
      return null;
   }

   private static void II1Il11l111II11IIl(UUID var0) {
      if (__avt == 23070) {
         synchronized (lIlI1ll1I1I) {
            lIlI1ll1I1I.remove(var0);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private String II1l11Il1IIlIlIIl() {
      String var1 = lIIl1llIlI1I11Il1I1Illll(this.I1I1IIII1lII1I.IllIII11lll1lIl11I());
      if (var1.isEmpty()) {
         throw new StoreManager.I1lIIII1III1lIlIl1l(503, "адрес облака не задан");
      } else {
         return var1 + "/store/";
      }
   }

   private static <ratioSetting> void II1Il11l111II11IIl(List<ratioSetting> var0, JsonElement var1, Function<JsonObject, ratioSetting> var2) {
      try {
         if (var1 != null && var1.isJsonObject()) {
            var0.add(var2.apply(var1.getAsJsonObject()));
         }
      } catch (RuntimeException var4) {
         l1I1l11l111llIIIllllllll1ll.debug("Склад: запись пропущена: {}", var4.toString());
      }
   }

   public static String reason(Throwable var0) {
      Throwable var1 = var0;

      while (var1.getCause() != null && var1.getCause() != var1) {
         var1 = var1.getCause();
      }

      String var2 = var1.getMessage();
      return var2 != null && !var2.isBlank() ? var2 : var1.getClass().getSimpleName();
   }

   public CompletableFuture<List<StoreManager.IllI1l1l1>> Ill111IlI11l(String var1, String var2) {
      return this.II1Il11l111II11IIl("GET", "catalog?scope=" + encode(var1) + "&kind=" + encode(var2), null)
         .thenApply(StoreManager::PotionItemFilter);
   }

   private static String encode(String var0) {
      return URLEncoder.encode(var0 == null ? "" : var0, StandardCharsets.UTF_8);
   }

   public StoreManager(CloudManager var1) {
      this.I1I1IIII1lII1I = var1;
   }

   public static String lIIl1llIlI1I11Il1I1Illll(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.strip();
         String var2 = var1.startsWith("wss://") ? "https://" + var1.substring(6) : (var1.startsWith("ws://") ? "http://" + var1.substring(5) : var1);
         int var3 = var2.lastIndexOf("/ws");
         String var4 = var3 < 0 ? var2 : var2.substring(0, var3);

         while (var4.endsWith("/")) {
            var4 = var4.substring(0, var4.length() - 1);
         }

         return var4;
      } else {
         return "";
      }
   }

   private static String II1Il11l111II11IIl(byte[] var0, int var1) {
      try {
         JsonObject var2 = JsonParser.parseString(new String(var0, StandardCharsets.UTF_8)).getAsJsonObject();
         if (var2.has("error")) {
            return var2.get("error").getAsString();
         }
      } catch (RuntimeException var3) {
      }

      return "узел ответил " + var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public CompletableFuture<byte[]> lIIl11l111lIIl1ll(UUID var1) {
      return this.l1I1IlllIlI("GET", "preview/" + var1, null);
   }

   public CompletableFuture<List<StoreManager.IllI1l1l1>> EmoteManager(String var1) {
      return this.II1Il11l111II11IIl("GET", "list?kind=" + encode(var1), null).thenApply(StoreManager::PotionItemFilter);
   }

   private static List<StoreManager.IllI1l1l1> PotionItemFilter(JsonObject var0) {
      ArrayList var1 = new ArrayList();
      JsonArray var2 = var0.getAsJsonArray("entries");
      if (var2 != null) {
         for (JsonElement var4 : var2) {
            II1Il11l111II11IIl(var1, var4, StoreManager.IllI1l1l1::I1lIl1lIIl1l111lllIlIIlIIlI1);
         }
      }

      return var1;
   }

   public CompletableFuture<StoreManager.IllI1l1l1> I1lIl1II11ll111l1lI1Il(String var1) {
      return this.II1Il11l111II11IIl("POST", "redeem?code=" + encode(var1), null)
         .thenApply(StoreManager.IllI1l1l1::I1lIl1lIIl1l111lllIlIIlIIlI1);
   }

   private CompletableFuture<byte[]> II1Il11l111II11IIl(String var1, String var2, byte[] var3, Duration var4) {
      String var5;
      try {
         var5 = this.II1l11Il1IIlIlIIl();
      } catch (RuntimeException var16) {
         return CompletableFuture.failedFuture(var16);
      }

      String var6 = var5 + var2;
      String var7 = "/store/" + var2;
      byte[] var8 = var3 == null ? new byte[0] : var3;
      long var9 = lIIll1llIll11I11Il.l1I1lII1llI1Il1I11lII1lll();
      long var11 = accountUid();
      if (var11 <= 0L) {
         return CompletableFuture.failedFuture(new StoreManager.I1lIIII1III1lIlIl1l(401, "аккаунт ещё не готов"));
      }

      HttpRequest var13;
      String var14;
      try {
         Builder var15 = HttpRequest.newBuilder(URI.create(var6))
            .timeout(var4)
            .header("freeLookClip-Nexus-Uid", Long.toString(var11))
            .header("freeLookClip-Nexus-Time", Long.toString(var9))
            .header("freeLookClip-Nexus-Sign", this.II1Il11l111II11IIl(var11, var9, var1, var7, var8));
         var14 = lI11II1lI11llI1I1lIIl.Ill111l1IIIll1ll1IllI();
         if (var14 != null) {
            var15.header("Authorization", "Nexus " + var14);
         }

         if (var3 == null) {
            var15.method(var1, BodyPublishers.noBody());
         } else {
            var15.header("Content-Type", "application/octet-stream").method(var1, BodyPublishers.ofByteArray(var3));
         }

         var13 = var15.build();
      } catch (RuntimeException var17) {
         return CompletableFuture.failedFuture(var17);
      }

      BodyHandler var18 = var0 -> new StoreManager.l1lll11l1l(33554432L);
      return this.l1lI1l1llll11ll1IlIIl.sendAsync(var13, var18).thenApply(var1x -> {
         lIIll1llIll11I11Il.IllI1l1l1((HttpResponse<?>)var1x);
         if (var1x.statusCode() / 100 == 2) {
            return (byte[])var1x.body();
         }

         if (var14 != null && (var1x.statusCode() == 401 || var1x.statusCode() == 403)) {
            lI11II1lI11llI1I1lIIl.invalidate();
         }

         throw new StoreManager.I1lIIII1III1lIlIl1l(var1x.statusCode(), II1Il11l111II11IIl((byte[])var1x.body(), var1x.statusCode()));
      });
   }

   public CompletableFuture<Void> II1Il11l111II11IIl(UUID var1, UUID var2) {
      return this.II1Il11l111II11IIl("DELETE", "codes/" + var1 + "/" + var2, null).thenApply(var0 -> null);
   }

   public CompletableFuture<List<StoreManager.II1Il11l111II11IIl>> l1I1IlllIlI(UUID var1, int var2) {
      return this.II1Il11l111II11IIl("POST", "codes/" + var1 + "?count=" + var2, null).thenApply(StoreManager::SkullItemFilter);
   }

   private CompletableFuture<byte[]> l1I1IlllIlI(String var1, String var2, byte[] var3) {
      return this.II1Il11l111II11IIl(var1, var2, var3, I1lI111ll11llII1l1lllI);
   }

   public CompletableFuture<byte[]> l1lll11l1l(UUID var1) {
      return this.l1I1IlllIlI("GET", "content/" + var1, null);
   }

   public CompletableFuture<StoreManager.IllI1l1l1> II1Il11l111II11IIl(
      String var1, String var2, String var3, String var4, String var5, byte[] var6, UUID var7, long var8, String var10
   ) {
      JsonObject var11 = new JsonObject();
      var11.addProperty("kind", var1);
      var11.addProperty("name", var2);
      var11.addProperty("fileName", var3);
      var11.addProperty("description", var4 == null ? "" : var4);
      var11.addProperty("visibility", var5);
      var11.addProperty("server", var10 == null ? "" : var10);
      var11.addProperty("ownerName", I11llllI1I1lII1Ill1());
      if (var7 != null) {
         var11.addProperty("replace", var7.toString());
         var11.addProperty("version", var8);
      }

      byte[] var12 = var11.toString().getBytes(StandardCharsets.UTF_8);
      ByteArrayOutputStream var13 = new ByteArrayOutputStream(var12.length + var6.length + 4);
      var13.write(var12.length >>> 24);
      var13.write(var12.length >>> 16);
      var13.write(var12.length >>> 8);
      var13.write(var12.length);
      var13.writeBytes(var12);
      var13.writeBytes(var6);
      return this.II1Il11l111II11IIl("POST", "publish", var13.toByteArray())
         .thenApply(var0 -> StoreManager.IllI1l1l1.I1lIl1lIIl1l111lllIlIIlIIlI1(var0));
   }

   public CompletableFuture<StoreManager.IllI1l1l1> II1Il11l111II11IIl(UUID var1, byte[] var2) {
      return this.II1Il11l111II11IIl("POST", "preview/" + var1, var2).thenApply(StoreManager.IllI1l1l1::I1lIl1lIIl1l111lllIlIIlIIlI1);
   }

   private static void II1Il11l111II11IIl(UUID var0, StoreManager.lIIl11l111lIIl1ll var1) {
      if (__avt == 23070) {
         synchronized (lIlI1ll1I1I) {
            lIlI1ll1I1I.remove(var0);
            lIlI1ll1I1I.put(var0, var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int Animation(int var0) {
      return Math.max(0, Math.min(32, var0));
   }

   private static List<StoreManager.II1Il11l111II11IIl> SkullItemFilter(JsonObject var0) {
      ArrayList var1 = new ArrayList();
      JsonArray var2 = var0.getAsJsonArray("codes");
      if (var2 != null) {
         for (JsonElement var4 : var2) {
            II1Il11l111II11IIl(var1, var4, StoreManager.II1Il11l111II11IIl::JsonFileUtils);
         }
      }

      return var1;
   }

   public CompletableFuture<List<StoreManager.II1Il11l111II11IIl>> Animation(UUID var1) {
      return this.II1Il11l111II11IIl("GET", "codes/" + var1, null).thenApply(StoreManager::SkullItemFilter);
   }

   public CompletableFuture<StoreManager.l1I1IlllIlI> II1Il11l111II11IIl(long var1, String var3) {
      return this.II1Il11l111II11IIl("POST", "dm/" + var1, var3.getBytes(StandardCharsets.UTF_8))
         .thenApply(StoreManager.l1I1IlllIlI::CloudManager);
   }

   private static String I11llllI1I1lII1Ill1() {
      return CloudManager.accountName();
   }

   private static long accountUid() {
      return CloudManager.accountUid();
   }

   public CompletableFuture<List<StoreManager.l1IIl11lI>> llll1Il1lII1() {
      return this.II1Il11l111II11IIl("GET", "roster", null).thenApply(var0 -> {
         ArrayList var1 = new ArrayList();
         JsonArray var2 = var0.getAsJsonArray("online");
         if (var2 != null) {
            for (JsonElement var4 : var2) {
               II1Il11l111II11IIl(var1, var4, StoreManager.l1IIl11lI::I111IIll11l);
            }
         }

         return var1;
      });
   }

   public CompletableFuture<String> II1Il11l111II11IIl(byte[] var1, int var2, int var3) {
      if (var1 != null && var1.length != 0) {
         if (var1.length > 524288) {
            return CompletableFuture.failedFuture(new StoreManager.I1lIIII1III1lIlIl1l(400, "картинка капчи больше 512 КБ"));
         }

         JsonObject var4 = new JsonObject();
         var4.addProperty("image", Base64.getEncoder().encodeToString(var1));
         var4.addProperty("min_length", Animation(var2));
         var4.addProperty("max_length", Animation(var3));
         return this.II1Il11l111II11IIl("POST", "captcha", var4.toString().getBytes(StandardCharsets.UTF_8), III11Il11IlI).thenApply(var0 -> {
            JsonObject var1x = JsonParser.parseString(new String(var0, StandardCharsets.UTF_8)).getAsJsonObject();
            return II1Il11l111II11IIl(var1x, "answer", "");
         });
      } else {
         return CompletableFuture.failedFuture(new StoreManager.I1lIIII1III1lIlIl1l(400, "картинка капчи пуста"));
      }
   }

   public CompletableFuture<Void> l1IIl11lI(UUID var1) {
      return this.II1Il11l111II11IIl("DELETE", "entry/" + var1, null).thenApply(var0 -> null);
   }

   public CompletableFuture<Map<String, byte[]>> I1I1lI111lII1(List<String> var1) {
      JsonObject var2 = new JsonObject();
      JsonArray var3 = new JsonArray();
      var1.forEach(var3::add);
      var2.add("models", var3);
      return this.II1Il11l111II11IIl("POST", "wardrobe-keys", var2.toString().getBytes(StandardCharsets.UTF_8)).thenApply(var0 -> {
         HashMap var1x = new HashMap();
         JsonObject var2x = var0.getAsJsonObject("keys");
         if (var2x != null) {
            for (Entry var4 : var2x.entrySet()) {
               try {
                  var1x.put((String)var4.getKey(), Base64.getDecoder().decode(((JsonElement)var4.getValue()).getAsString()));
               } catch (RuntimeException var6) {
                  l1I1l11l111llIIIllllllll1ll.debug("Склад: ключ гардероба {} пропущен: {}", var4.getKey(), var6.toString());
               }
            }
         }

         return var1x;
      });
   }

   public CompletableFuture<List<StoreManager.l1I1IlllIlI>> MojangApi(int var1) {
      return this.II1Il11l111II11IIl("GET", "chat?limit=" + var1, null).thenApply(var0 -> {
         ArrayList var1x = new ArrayList();
         JsonArray var2 = var0.getAsJsonArray("messages");
         if (var2 != null) {
            for (JsonElement var4 : var2) {
               II1Il11l111II11IIl(var1x, var4, StoreManager.l1I1IlllIlI::CloudManager);
            }
         }

         return var1x;
      });
   }

   public CompletableFuture<StoreManager.IllI1l1l1> II1Il11l111II11IIl(UUID var1, int var2) {
      return this.II1Il11l111II11IIl("POST", "market/" + var1 + "?price=" + Math.max(0, var2), null)
         .thenApply(StoreManager.IllI1l1l1::I1lIl1lIIl1l111lllIlIIlIIlI1);
   }

   private static int II1Il11l111II11IIl(JsonObject var0, String var1, int var2) {
      try {
         return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsInt() : var2;
      } catch (RuntimeException var4) {
         return var2;
      }
   }

   private String II1Il11l111II11IIl(long var1, long var3, String var5, String var6, byte[] var7) {
      try {
         Mac var8 = Mac.getInstance("HmacSHA256");
         var8.init(new SecretKeySpec(CloudManager.I1lllIIlIlll().getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
         var8.update(("nexus-cloud-api-v1\n" + var1 + "\n" + var3 + "\n" + var5 + "\n" + var6 + "\n").getBytes(StandardCharsets.UTF_8));
         var8.update(MessageDigest.getInstance("SHA-256").digest(var7));
         return Base64.getUrlEncoder().withoutPadding().encodeToString(var8.doFinal());
      } catch (Exception var9) {
         throw new IllegalStateException("HmacSHA256 недоступен", var9);
      }
   }

   public static StoreManager.lIIl11l111lIIl1ll l1I1IlllIlI(UUID var0) {
      if (var0 == null) {
         return StoreManager.lIIl11l111lIIl1ll.ll1IlI1l1lIlIlI111lII;
      }

      synchronized (lIlI1ll1I1I) {
         return lIlI1ll1I1I.getOrDefault(var0, StoreManager.lIIl11l111lIIl1ll.ll1IlI1l1lIlIlI111lII);
      }
   }

   private static String II1Il11l111II11IIl(JsonObject var0, String var1, String var2) {
      try {
         return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : var2;
      } catch (RuntimeException var4) {
         return var2;
      }
   }

   private CompletableFuture<JsonObject> II1Il11l111II11IIl(String var1, String var2, byte[] var3) {
      return this.l1I1IlllIlI(var1, var2, var3).thenApply(var0 -> JsonParser.parseString(new String(var0, StandardCharsets.UTF_8)).getAsJsonObject());
   }

   public String ll1ll1l1lll1Il11I1I() {
      String var1 = this.II1l11Il1IIlIlIIl();
      return var1.substring(0, var1.length() - "/store/".length());
   }

   public CompletableFuture<List<StoreManager.l1I1IlllIlI>> II1Il11l111II11IIl(long var1, int var3) {
      return this.II1Il11l111II11IIl("GET", "dm/" + var1 + "?limit=" + var3, null).thenApply(var0 -> {
         ArrayList var1x = new ArrayList();
         JsonArray var2 = var0.getAsJsonArray("messages");
         if (var2 != null) {
            for (JsonElement var4 : var2) {
               II1Il11l111II11IIl(var1x, var4, StoreManager.l1I1IlllIlI::CloudManager);
            }
         }

         return var1x;
      });
   }

   public CompletableFuture<StoreManager.IllI1l1l1> II1Il11l111II11IIl(
      String var1, String var2, String var3, String var4, String var5, byte[] var6, UUID var7, long var8
   ) {
      return this.II1Il11l111II11IIl(var1, var2, var3, var4, var5, var6, var7, var8, this.I1I1IIII1lII1I.IllllI1lIIIIl1I1lll111());
   }

   private static long II1Il11l111II11IIl(JsonObject var0, String var1, long var2) {
      try {
         return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsLong() : var2;
      } catch (RuntimeException var5) {
         return var2;
      }
   }

   public static final class I1lIIII1III1lIlIl1l extends RuntimeException {
      private final int Ill1IllIII1I1IlIIl11;
      private static final int __avt = 23070;

      public int ll1I1IllIII111l1lllIIll() {
         if (__avt == 23070) {
            return this.Ill1IllIII1I1IlIIl11;
         } else {
            throw new IllegalStateException();
         }
      }

      public I1lIIII1III1lIlIl1l(int var1, String var2) {
         super(var2);
         this.Ill1IllIII1I1IlIIl11 = var1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class II1Il11l111II11IIl {
      private final UUID l1lIllIl1lIIIIl11lIl1lIll;
      private final String IIlIIIl1I1l111ll1IIIllII;
      private final String l111IIIlIl1II1llIll1IllII1I1;
      private final long lI11I1IIlI1lll1I1l1;
      private final Long lII111l111I1l1Ill1llI;
      private static final int __avt = 23070;

      public Long IIl11IIII1() {
         return this.lII111l111I1l1Ill1llI;
      }

      public String Ill1lI1l1IlI1ll1llll() {
         return this.IIlIIIl1I1l111ll1IIIllII;
      }

      public UUID llIllll1I1I11IIII1II11Il() {
         return this.l1lIllIl1lIIIIl11lIl1lIll;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String l1II1IlIlIlIlI11I1() {
         return this.l111IIIlIl1II1llIll1IllII1I1;
      }

      public static StoreManager.II1Il11l111II11IIl JsonFileUtils(JsonObject var0) {
         if (__avt == 23070) {
            long var1 = StoreManager.II1Il11l111II11IIl(var0, "redeemedAt", -1L);
            return new StoreManager.II1Il11l111II11IIl(
               UUID.fromString(var0.get("id").getAsString()),
               StoreManager.II1Il11l111II11IIl(var0, "code", ""),
               StoreManager.II1Il11l111II11IIl(var0, "status", "ACTIVE"),
               StoreManager.II1Il11l111II11IIl(var0, "createdAt", 0L),
               var1 < 0L ? null : var1
            );
         } else {
            throw new IllegalStateException();
         }
      }

      public long Ill11lI1lIlllIl() {
         return this.lI11I1IIlI1lll1I1l1;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "id=" + this.l1lIllIl1lIIIIl11lIl1lIll + ", " + "code=" + this.IIlIIIl1I1l111ll1IIIllII + ", " + "status=" + this.l111IIIlIl1II1llIll1IllII1I1 + ", " + "createdAt=" + this.lI11I1IIlI1lll1I1l1 + ", " + "redeemedAt=" + this.lII111l111I1l1Ill1llI + "]";
      }

      public II1Il11l111II11IIl(UUID var1, String var2, String var3, long var4, Long var6) {
         this.l1lIllIl1lIIIIl11lIl1lIll = var1;
         this.IIlIIIl1I1l111ll1IIIllII = var2;
         this.l111IIIlIl1II1llIll1IllII1I1 = var3;
         this.lI11I1IIlI1lll1I1l1 = var4;
         this.lII111l111I1l1Ill1llI = var6;
      }
   }

   public static final class IllI1l1l1 {
      private final UUID I11Il1lIIllII1l1I1I11;
      private final String l11l11I111I1ll1II1Illllll1;
      private final String l1IIlll1I1IIIlI1II1IIlll111;
      private final String lII1II1III11lI1Il1lIIIlII;
      private final String lIl1Illl1l;
      private final String I1IIl111IlI1I1l1III1I1l;
      private final long l11lI1II1l1IlIIlIIIl1;
      private final String lIl1I1II1l1I1111l111;
      private final String Il11II111lll1l1IllIIIll11IlIl;
      private final long llI1lIl111l1I1l1;
      private final long IlI11I1l1II11I1I;
      private final long l1II1I111lIlIIl1;
      private final long lll111IIlIIll11ll1lll1I;
      private final String I1lI11lIlllI1;
      private final boolean lll11lIIlllII;
      private final boolean lIIII11IIlIII111;
      private final int l111IlI11IlIIll11l1llll;
      private final boolean lI1IlIlll1IlII11IIIIII1lII;
      private final int lIIIlII1ll11;
      private static final int __avt = 23070;

      public String I11llllI1I1lII1Ill1() {
         return this.I1lI11lIlllI1;
      }

      public final void mine() {
      }

      public boolean hasPreview() {
         return this.lIIII11IIlIII111;
      }

      public String description() {
         return this.lIl1Illl1l;
      }

      public int l1IIl1III() {
         return this.lIIIlII1ll11;
      }

      public boolean mine_R1() {
         return this.lll11lIIlllII;
      }

      public static StoreManager.IllI1l1l1 I1lIl1lIIl1l111lllIlIIlIIlI1(JsonObject var0) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         UUID var1 = UUID.fromString(var0.get("id").getAsString());
         if (var0.has("market") && var0.get("market").isJsonObject()) {
            JsonObject var2 = var0.getAsJsonObject("market");
            StoreManager.II1Il11l111II11IIl(
               var1,
               new StoreManager.lIIl11l111lIIl1ll(
                  StoreManager.II1Il11l111II11IIl(var2, "status", ""),
                  StoreManager.II1Il11l111II11IIl(var2, "price", 0),
                  StoreManager.IllI1l1l1(var2, "sealed"),
                  StoreManager.II1Il11l111II11IIl(var2, "reason", "")
               )
            );
         } else {
            StoreManager.II1Il11l111II11IIl(var1);
         }

         return new StoreManager.IllI1l1l1(
            var1,
            StoreManager.II1Il11l111II11IIl(var0, "kind", "config"),
            StoreManager.II1Il11l111II11IIl(var0, "name", ""),
            StoreManager.II1Il11l111II11IIl(var0, "fileName", ""),
            StoreManager.II1Il11l111II11IIl(var0, "description", ""),
            StoreManager.II1Il11l111II11IIl(var0, "server", ""),
            StoreManager.II1Il11l111II11IIl(var0, "sizeBytes", 0L),
            StoreManager.II1Il11l111II11IIl(var0, "sha256", ""),
            StoreManager.II1Il11l111II11IIl(var0, "visibility", "PRIVATE"),
            StoreManager.II1Il11l111II11IIl(var0, "version", 1L),
            StoreManager.II1Il11l111II11IIl(var0, "createdAt", 0L),
            StoreManager.II1Il11l111II11IIl(var0, "updatedAt", 0L),
            StoreManager.II1Il11l111II11IIl(var0, "ownerUid", 0L),
            StoreManager.II1Il11l111II11IIl(var0, "ownerName", ""),
            StoreManager.IllI1l1l1(var0, "mine"),
            StoreManager.IllI1l1l1(var0, "hasPreview"),
            StoreManager.II1Il11l111II11IIl(var0, "likes", 0),
            StoreManager.IllI1l1l1(var0, "liked"),
            StoreManager.II1Il11l111II11IIl(var0, "codes", 0)
         );
      }

      public String ll1I1lI1l11ll() {
         return this.Il11II111lll1l1IllIIIll11IlIl;
      }

      public boolean lIl1I1I1l1Il() {
         return this.lI1IlIlll1IlII11IIIIII1lII;
      }

      public UUID llIllll1I1I11IIII1II11Il() {
         return this.I11Il1lIIllII1l1I1I11;
      }

      public long Ill11lI1lIlllIl() {
         return this.IlI11I1l1II11I1I;
      }

      public long II1lIIlIII1() {
         return this.l11lI1II1l1IlIIlIIIl1;
      }

      public String lIllIlIIlIlIl1I() {
         return this.lIl1I1II1l1I1111l111;
      }

      public long Il11lIII1l1lI() {
         return this.l1II1I111lIlIIl1;
      }

      public String fileName() {
         return this.lII1II1III11lI1Il1lIIIlII;
      }

      public long lIl11IlII1Ill111llIll() {
         return this.lll111IIlIIll11ll1lll1I;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public IllI1l1l1(
         UUID var1,
         String var2,
         String var3,
         String var4,
         String var5,
         String var6,
         long var7,
         String var9,
         String var10,
         long var11,
         long var13,
         long var15,
         long var17,
         String var19,
         boolean var20,
         boolean var21,
         int var22,
         boolean var23,
         int var24
      ) {
         this.I11Il1lIIllII1l1I1I11 = var1;
         this.l11l11I111I1ll1II1Illllll1 = var2;
         this.l1IIlll1I1IIIlI1II1IIlll111 = var3;
         this.lII1II1III11lI1Il1lIIIlII = var4;
         this.lIl1Illl1l = var5;
         this.I1IIl111IlI1I1l1III1I1l = var6;
         this.l11lI1II1l1IlIIlIIIl1 = var7;
         this.lIl1I1II1l1I1111l111 = var9;
         this.Il11II111lll1l1IllIIIll11IlIl = var10;
         this.llI1lIl111l1I1l1 = var11;
         this.IlI11I1l1II11I1I = var13;
         this.l1II1I111lIlIIl1 = var15;
         this.lll111IIlIIll11ll1lll1I = var17;
         this.I1lI11lIlllI1 = var19;
         this.lll11lIIlllII = var20;
         this.lIIII11IIlIII111 = var21;
         this.l111IlI11IlIIll11l1llll = var22;
         this.lI1IlIlll1IlII11IIIIII1lII = var23;
         this.lIIIlII1ll11 = var24;
      }

      public String name() {
         return this.l1IIlll1I1IIIlI1II1IIlll111;
      }

      public long lI11lIlllIIlIIl1IlIll1II1() {
         return this.llI1lIl111l1I1l1;
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "id=" + this.I11Il1lIIllII1l1I1I11 + ", " + "kind=" + this.l11l11I111I1ll1II1Illllll1 + ", " + "name=" + this.l1IIlll1I1IIIlI1II1IIlll111 + ", " + "fileName=" + this.lII1II1III11lI1Il1lIIIlII + ", " + "description=" + this.lIl1Illl1l + ", " + "server=" + this.I1IIl111IlI1I1l1III1I1l + ", " + "sizeBytes=" + this.l11lI1II1l1IlIIlIIIl1 + ", " + "sha256=" + this.lIl1I1II1l1I1111l111 + ", " + "visibility=" + this.Il11II111lll1l1IllIIIll11IlIl + ", " + "version=" + this.llI1lIl111l1I1l1 + ", " + "createdAt=" + this.IlI11I1l1II11I1I + ", " + "updatedAt=" + this.l1II1I111lIlIIl1 + ", " + "ownerUid=" + this.lll111IIlIIll11ll1lll1I + ", " + "ownerName=" + this.I1lI11lIlllI1 + ", " + "mine=" + this.lll11lIIlllII + ", " + "hasPreview=" + this.lIIII11IIlIII111 + ", " + "likes=" + this.l111IlI11IlIIll11l1llll + ", " + "liked=" + this.lI1IlIlll1IlII11IIIIII1lII + ", " + "codes=" + this.lIIIlII1ll11 + "]";
      }

      public String server() {
         return this.I1IIl111IlI1I1l1III1I1l;
      }

      public String kind() {
         return this.l11l11I111I1ll1II1Illllll1;
      }

      public int Il11llII1l1() {
         return this.l111IlI11IlIIll11l1llll;
      }
   }

   public static final class l1I1IlllIlI {
      private final long l1l1l11Il11l;
      private final long IIlI1I1Ill1Il1IllI;
      private final String l1I11llIl1Il1ll;
      private final long l1llI1IIlIl11lI1IIl;
      private final String lllIllllI;
      private static final int __avt = 23070;

      public static StoreManager.l1I1IlllIlI CloudManager(JsonObject var0) {
         if (__avt == 23070) {
            return new StoreManager.l1I1IlllIlI(
               StoreManager.II1Il11l111II11IIl(var0, "id", 0L),
               StoreManager.II1Il11l111II11IIl(var0, "from", 0L),
               StoreManager.II1Il11l111II11IIl(var0, "fromName", ""),
               StoreManager.II1Il11l111II11IIl(var0, "time", 0L),
               StoreManager.II1Il11l111II11IIl(var0, "text", "")
            );
         } else {
            throw new IllegalStateException();
         }
      }

      public l1I1IlllIlI(long var1, long var3, String var5, long var6, String var8) {
         this.l1l1l11Il11l = var1;
         this.IIlI1I1Ill1Il1IllI = var3;
         this.l1I11llIl1Il1ll = var5;
         this.l1llI1IIlIl11lI1IIl = var6;
         this.lllIllllI = var8;
      }

      public String IIlI1I11II1l1l11Il() {
         return this.l1I11llIl1Il1ll;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "id=" + this.l1l1l11Il11l + ", " + "from=" + this.IIlI1I1Ill1Il1IllI + ", " + "fromName=" + this.l1I11llIl1Il1ll + ", " + "time=" + this.l1llI1IIlIl11lI1IIl + ", " + "text=" + this.lllIllllI + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public final String lIllIIIll11llIlll1ll1l() {
         return null;
      }

      public long lIllIIIll11llIlll1ll1l_R1() {
         return this.l1l1l11Il11l;
      }

      public String text() {
         return this.lllIllllI;
      }

      public long time() {
         return this.l1llI1IIlIl11lI1IIl;
      }

      public long l1Ill1lI1Il1IllIIIIllI1() {
         return this.IIlI1I1Ill1Il1IllI;
      }
   }

   public static final class l1IIl11lI {
      private final long IlIl1lIllIIllII1llll111lI;
      private final String l111llII;
      private final String IlII1111lIII11II;
      private static final int __avt = 23070;

      public long uid() {
         return this.IlIl1lIllIIllII1llll111lI;
      }

      public static StoreManager.l1IIl11lI I111IIll11l(JsonObject var0) {
         if (__avt == 23070) {
            return new StoreManager.l1IIl11lI(
               StoreManager.II1Il11l111II11IIl(var0, "uid", 0L),
               StoreManager.II1Il11l111II11IIl(var0, "username", ""),
               StoreManager.II1Il11l111II11IIl(var0, "mcName", "")
            );
         } else {
            throw new IllegalStateException();
         }
      }

      public String username() {
         return this.l111llII;
      }

      public String CosmeticsCatalog() {
         return this.IlII1111lIII11II;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "l1IIl11lI[" + "uid=" + this.IlIl1lIllIIllII1llll111lI + ", " + "username=" + this.l111llII + ", " + "mcName=" + this.IlII1111lIII11II + "]";
      }

      public l1IIl11lI(long var1, String var3, String var4) {
         this.IlIl1lIllIIllII1llll111lI = var1;
         this.l111llII = var3;
         this.IlII1111lIII11II = var4;
      }

      public final long ll1I1IlIl1ll1lI111I1lIl1I_R1() {
         return 0L;
      }
   }

   public static final class l1lll11l1l implements BodySubscriber<byte[]> {
      private final BodySubscriber<byte[]> Il1lIl1l1lI1111lllll11l1IlIl = BodySubscribers.ofByteArray();
      private final long I1IIlI1IIllll11I1l1lIIl;
      private Subscription l11lllIIl1lI11lI;
      private long l1l1Il1l1lII1II111Ill;
      private boolean IIlIIl1Ill1ll1l1lI;
      private static final int __avt = 23070;

      @Override
      public void onError(Throwable var1) {
         if (!this.IIlIIl1Ill1ll1l1lI) {
            this.Il1lIl1l1lI1111lllll11l1IlIl.onError(var1);
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public CompletionStage<byte[]> getBody() {
         if (__avt == 23070) {
            return this.Il1lIl1l1lI1111lllll11l1IlIl.getBody();
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public void onComplete() {
         if (!this.IIlIIl1Ill1ll1l1lI) {
            this.Il1lIl1l1lI1111lllll11l1IlIl.onComplete();
         }
      }

      l1lll11l1l(long var1) {
         this.I1IIlI1IIllll11I1l1lIIl = var1;
      }

      @Override
      public void onSubscribe(Subscription var1) {
         if (__avt == 23070) {
            this.l11lllIIl1lI11lI = var1;
            this.Il1lIl1l1lI1111lllll11l1IlIl.onSubscribe(var1);
         } else {
            throw new IllegalStateException();
         }
      }

      public void lIll1Il1lll111l11l1I1llllI(List<ByteBuffer> var1) {
         if (!this.IIlIIl1Ill1ll1l1lI) {
            for (ByteBuffer var3 : var1) {
               this.l1l1Il1l1lII1II111Ill = this.l1l1Il1l1lII1II111Ill + var3.remaining();
            }

            if (this.l1l1Il1l1lII1II111Ill > this.I1IIlI1IIllll11I1l1lIIl) {
               this.IIlIIl1Ill1ll1l1lI = true;
               this.l11lllIIl1lI11lI.cancel();
               this.Il1lIl1l1lI1111lllll11l1IlIl
                  .onError(new StoreManager.I1lIIII1III1lIlIl1l(413, "ответ узла больше " + (this.I1IIlI1IIllll11I1l1lIIl >> 20) + " МБ"));
            } else {
               this.Il1lIl1l1lI1111lllll11l1IlIl.onNext(var1);
            }
         }
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final String lIIIIl1IlII1ll1II1111lll;
      private final int IIIl11IIII11llIIl111l;
      private final boolean III1llI1lI1Il11lIl1I1I111;
      private final String lIll1I111lIll1ll1II1I1II;
      public static final StoreManager.lIIl11l111lIIl1ll ll1IlI1l1lIlIlI111lII = new StoreManager.lIIl11l111lIIl1ll(
         "", 0, false, ""
      );
      private static final int __avt = __aetherealVaultGate();

      public boolean lII1l1IlI11Ill1l1() {
         return this.IIIl11IIII11llIIl111l > 0;
      }

      public String l1lI1IIlI1lI1l11I11IlII111() {
         return this.lIll1I111lIll1ll1II1I1II;
      }

      public boolean l1Illl11lI1l11I1lI1llII1l11I1() {
         return "REJECTED".equals(this.lIIIIl1IlII1ll1II1111lll);
      }

      public lIIl11l111lIIl1ll(String var1, int var2, boolean var3, String var4) {
         this.lIIIIl1IlII1ll1II1111lll = var1;
         this.IIIl11IIII11llIIl111l = var2;
         this.III1llI1lI1Il11lIl1I1I111 = var3;
         this.lIll1I111lIll1ll1II1I1II = var4;
      }

      public boolean pending() {
         if (__avt == 23070) {
            return "PENDING".equals(this.lIIIIl1IlII1ll1II1111lll);
         } else {
            throw new IllegalStateException();
         }
      }

      public int I11lIIl1I1() {
         return this.IIIl11IIII11llIIl111l;
      }

      public boolean lII1l1lll1() {
         if (__avt == 23070) {
            return "APPROVED".equals(this.lIIIIl1IlII1ll1II1111lll);
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean lI111l1l1I1l1() {
         return this.III1llI1lI1Il11lIl1I1I111;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String l1II1IlIlIlIlI11I1() {
         return this.lIIIIl1IlII1ll1II1111lll;
      }
   }
}
