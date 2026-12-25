package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class UserSearchApi {
   private static final String I1lIl1llIIllI1llI1l = "/user/search";
   private static final Duration Il1111IIl1I1lll1I11IlI = Duration.ofSeconds(8L);
   private static final int I11II1lllIIlllII1I1 = 2;
   private static final int I11l1l11ll1I1lIll1I1l11Il = 64;
   private static final HttpClient lllIIIll111lI = llIlI1I1Il1I.II1Il11l111II11IIl(Duration.ofSeconds(5L));
   private static final Map<String, List<UserSearchApi.II1Il11l111II11IIl>> I11lIIII1I11l11l11Il = new LinkedHashMap<>();
   private static volatile String host;
   private static final int __avt = __aetherealVaultGate();

   private static CompletableFuture<JsonObject> II1Il11l111II11IIl(byte[] var0, List<String> var1, int var2) {
      String var3 = (String)var1.get(var2);
      boolean var4 = var2 + 1 >= var1.size();
      long var5 = CloudManager.accountUid();
      if (var5 <= 0L) {
         return CompletableFuture.failedFuture(new IllegalStateException("аккаунт ещё не готов"));
      }

      long var7 = lIIll1llIll11I11Il.l1I1lII1llI1Il1I11lII1lll();

      HttpRequest var9;
      String var10;
      try {
         Builder var11 = HttpRequest.newBuilder(URI.create(var3 + "/user/search"))
            .timeout(Il1111IIl1I1lll1I11IlI)
            .header("Content-Type", "application/json; charset=utf-8")
            .header("freeLookClip-Nexus-Uid", Long.toString(var5))
            .header("freeLookClip-Nexus-Time", Long.toString(var7))
            .header("freeLookClip-Nexus-Sign", II1Il11l111II11IIl(var5, var7, var0));
         var10 = lI11II1lI11llI1I1lIIl.Ill111l1IIIll1ll1IllI();
         if (var10 != null) {
            var11.header("Authorization", "Nexus " + var10);
         }

         var9 = var11.POST(BodyPublishers.ofByteArray(var0)).build();
      } catch (RuntimeException var12) {
         return CompletableFuture.failedFuture(var12);
      }

      return lllIIIll111lI.sendAsync(var9, BodyHandlers.ofByteArray()).handle((var6, var7x) -> {
         if (var7x != null) {
            return !var4 ? II1Il11l111II11IIl(var0, var1, var2 + 1) : CompletableFuture.failedFuture(var7x);
         }

         lIIll1llIll11I11Il.IllI1l1l1((HttpResponse<?>)var6);
         int var8 = var6.statusCode();
         JsonObject var9x = org.zenith.base.cloud.site.l1IIl11lI.MojangApi(var6.body());
         if (org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI(var8, var9x)) {
            if (!var4) {
               return II1Il11l111II11IIl(var0, var1, var2 + 1);
            }

            if (var9x == null) {
               return CompletableFuture.failedFuture(new IllegalStateException("сайт ответил " + var8));
            }
         }

         if (var10 != null && (var8 == 401 || var8 == 403)) {
            lI11II1lI11llI1I1lIIl.invalidate();
         }

         try {
            JsonObject var10x = lIIl11l111lIIl1ll(var9x);
            if (var8 / 100 != 2) {
               return CompletableFuture.failedFuture(new IllegalStateException("сайт ответил " + var8));
            }

            host = var3;
            return CompletableFuture.completedFuture(var10x);
         } catch (RuntimeException var11x) {
            return CompletableFuture.failedFuture(var11x);
         }
      }).thenCompose(var0x -> (CompletionStage<JsonObject>)var0x);
   }

   private static JsonObject lIIl11l111lIIl1ll(JsonObject var0) {
      int var1;
      try {
         var1 = var0.has("status") && !var0.get("status").isJsonNull() ? var0.get("status").getAsInt() : 0;
      } catch (RuntimeException var3) {
         var1 = 1;
      }

      if (var1 == 0) {
         return var0;
      } else {
         throw new IllegalStateException(var0.has("message") && var0.get("message").isJsonPrimitive() ? var0.get("message").getAsString() : "отказ сайта");
      }
   }

   private UserSearchApi() {
   }

   public static boolean UserSearchApi(String var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var0 == null || var0.strip().length() < 2;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static List<UserSearchApi.II1Il11l111II11IIl> l1IIl11lI(JsonObject var0) {
      ArrayList var1 = new ArrayList();
      JsonArray var2 = var0.getAsJsonArray("items");
      if (var2 == null) {
         return List.of();
      }

      for (JsonElement var4 : var2) {
         try {
            JsonObject var5 = var4.getAsJsonObject();
            String var6 = var5.has("name") && !var5.get("name").isJsonNull() ? var5.get("name").getAsString() : "";
            long var7 = var5.has("user_id") && !var5.get("user_id").isJsonNull() ? var5.get("user_id").getAsLong() : 0L;
            if (!var6.isBlank() && var6.length() <= 32) {
               var1.add(new UserSearchApi.II1Il11l111II11IIl(var7, var6));
            }
         } catch (RuntimeException var9) {
         }
      }

      return List.copyOf(var1);
   }

   public static synchronized void ll1lI1l111lllllI1() {
      I11lIIII1I11l11l11Il.clear();
   }

   public static synchronized List<UserSearchApi.II1Il11l111II11IIl> lIIll1llIll11I11Il(String var0) {
      if (__avt == 23070) {
         return I11lIIII1I11l11l11Il.get(key(var0));
      } else {
         throw new IllegalStateException();
      }
   }

   private static String key(String var0) {
      return var0 == null ? "" : var0.strip().toLowerCase(Locale.ROOT);
   }

   private static synchronized void II1Il11l111II11IIl(String var0, List<UserSearchApi.II1Il11l111II11IIl> var1) {
      if (I11lIIII1I11l11l11Il.size() >= 64) {
         I11lIIII1I11l11l11Il.clear();
      }

      I11lIIII1I11l11l11Il.put(key(var0), var1);
   }

   public static CompletableFuture<List<UserSearchApi.II1Il11l111II11IIl>> II1Il11l111II11IIl(String var0, int var1) {
      String var2 = var0 == null ? "" : var0.strip();
      if (var2.length() < 2) {
         return CompletableFuture.completedFuture(List.of());
      }

      List var3 = lIIll1llIll11I11Il(var2);
      if (var3 != null) {
         return CompletableFuture.completedFuture(var3);
      }

      JsonObject var4 = new JsonObject();
      var4.addProperty("query", var2);
      var4.addProperty("limit", Math.max(1, Math.min(25, var1)));
      var4.addProperty("token", org.zenith.base.cloud.site.Ill111IlI11l.l111IlI1l1lII1III1Il());
      byte[] var5 = var4.toString().getBytes(StandardCharsets.UTF_8);
      return II1Il11l111II11IIl(var5, NetRegionManager.II1Il11l111II11IIl(NetRegionManager.lIlIlI1l1IIl(), host), 0).thenApply(var1x -> {
         List var2x = l1IIl11lI(var1x);
         II1Il11l111II11IIl(var2, var2x);
         return var2x;
      });
   }

   private static String II1Il11l111II11IIl(long var0, long var2, byte[] var4) {
      try {
         Mac var5 = Mac.getInstance("HmacSHA256");
         var5.init(new SecretKeySpec(CloudManager.I1lllIIlIlll().getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
         var5.update(("nexus-cloud-api-v1\n" + var0 + "\n" + var2 + "\nPOST\n/user/search\n").getBytes(StandardCharsets.UTF_8));
         var5.update(MessageDigest.getInstance("SHA-256").digest(var4));
         return Base64.getUrlEncoder().withoutPadding().encodeToString(var5.doFinal());
      } catch (Exception var6) {
         throw new IllegalStateException("HmacSHA256 недоступен", var6);
      }
   }

   static {
      NetRegionManager.l1I1IlllIlI(() -> host = null);
   }

   public static final class II1Il11l111II11IIl {
      private final long lI1IlllIll;
      private final String IllI1l1llIll1lIl11;
      private static final int __avt = 23070;

      public II1Il11l111II11IIl(long var1, String var3) {
         this.lI1IlllIll = var1;
         this.IllI1l1llIll1lIl11 = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lI1IlllIll, this.IllI1l1llIll1lIl11);
      }

      public String name() {
         return this.IllI1l1llIll1lIl11;
      }

      public long uid() {
         return this.lI1IlllIll;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "uid=" + this.lI1IlllIll + ", " + "name=" + this.IllI1l1llIll1lIl11 + "]";
      }
   }
}
