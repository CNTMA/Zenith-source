package org.zenith.base.cloud.site;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodySubscriber;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.Flow.Subscription;
import org.zenith.NetRegionManager;
import org.zenith.lIIll1llIll11I11Il;
import org.zenith.llIlI1I1Il1I;

public final class l1IIl11lI {
   private static final Duration l1llII111lIIll = Duration.ofSeconds(20L);
   private static final Duration lll1I11l1111II111IlIlI1Il = Duration.ofSeconds(90L);
   private static final String lIIIIl11l111IIIIl1lI1I11I = "application/json; charset=utf-8";
   private static final HttpClient II11lI11l11IIIllIl11l = llIlI1I1Il1I.II1Il11l111II11IIl(Duration.ofSeconds(10L));
   private static final int ll1II1lI1I1Illl11 = 4194304;
   private static volatile String host;
   private static final int __avt = __aetherealVaultGate();

   public static CompletableFuture<JsonObject> IllI1l1l1(String var0, JsonObject var1) {
      String var2 = Ill111IlI11l.l111IlI1l1lII1III1Il();
      if (!var2.isEmpty()) {
         var1.addProperty("token", var2);
      }

      return II1Il11l111II11IIl(var0, var1.toString().getBytes(StandardCharsets.UTF_8), "application/json; charset=utf-8", l1llII111lIIll, I11ll1I1lI(), 0);
   }

   static {
      NetRegionManager.l1I1IlllIlI(() -> host = null);
   }

   private static CompletableFuture<JsonObject> II1Il11l111II11IIl(String var0, byte[] var1, String var2, Duration var3, List<String> var4, int var5) {
      String var6 = (String)var4.get(var5);
      boolean var7 = var5 + 1 >= var4.size();

      HttpRequest var8;
      try {
         var8 = HttpRequest.newBuilder(URI.create(var6 + var0)).timeout(var3).header("Content-Type", var2).POST(BodyPublishers.ofByteArray(var1)).build();
      } catch (RuntimeException var10) {
         return var7
            ? CompletableFuture.failedFuture(new l1IIl11lI.l1I1IlllIlI(l1lll11l1l(var10)))
            : II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5 + 1);
      }

      return II11lI11l11IIIllIl11l.sendAsync(var8, I1I1lI111lII1(4194304))
         .handle(
            (var8x, var9) -> {
               if (var9 != null) {
                  return !var7
                     ? II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5 + 1)
                     : CompletableFuture.failedFuture(new l1IIl11lI.l1I1IlllIlI(l1lll11l1l(var9)));
               }

               lIIll1llIll11I11Il.IllI1l1l1((HttpResponse<?>)var8x);
               int var10x = var8x.statusCode();
               JsonObject var11 = MojangApi(var8x.body());
               if (l1I1IlllIlI(var10x, var11)) {
                  if (!var7) {
                     return II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5 + 1);
                  }

                  if (var11 == null) {
                     return CompletableFuture.failedFuture(new l1IIl11lI.l1I1IlllIlI("сайт ответил " + var10x, var10x));
                  }
               }

               try {
                  JsonObject var12 = IllI1l1l1(var10x, var11);
                  host = var6;
                  return CompletableFuture.completedFuture(var12);
               } catch (RuntimeException var13) {
                  return CompletableFuture.failedFuture(var13);
               }
            }
         )
         .thenCompose(var0x -> (CompletionStage<JsonObject>)var0x);
   }

   public static JsonObject l1lll11l1l(JsonObject var0, String var1) {
      JsonElement var2 = var0 == null ? null : var0.get(var1);
      return var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : null;
   }

   public static boolean l1I1IlllIlI(int var0, JsonObject var1) {
      return var1 == null || var0 >= 500 || var0 == 429;
   }

   public static int II1Il11l111II11IIl(JsonObject var0, String var1, int var2) {
      try {
         return var0 != null && var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsInt() : var2;
      } catch (RuntimeException var4) {
         return var2;
      }
   }

   public static JsonObject MojangApi(byte[] var0) {
      try {
         JsonElement var1 = JsonParser.parseString(new String(var0, StandardCharsets.UTF_8));
         return var1.isJsonObject() ? var1.getAsJsonObject() : null;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   private l1IIl11lI() {
   }

   public static BodyHandler<byte[]> I1I1lI111lII1(int var0) {
      return var1 -> {
         long var2 = var1.headers().firstValueAsLong("Content-Length").orElse(-1L);
         return new l1IIl11lI.II1Il11l111II11IIl(var2 > var0 ? -1 : var0);
      };
   }

   private static CompletableFuture<byte[]> II1Il11l111II11IIl(String var0, int var1, List<String> var2, int var3) {
      String var4 = (String)var2.get(var3);
      boolean var5 = var3 + 1 >= var2.size();

      HttpRequest var6;
      try {
         var6 = HttpRequest.newBuilder(URI.create(var4 + var0)).timeout(lll1I11l1111II111IlIlI1Il).GET().build();
      } catch (RuntimeException var8) {
         return var5 ? CompletableFuture.failedFuture(new l1IIl11lI.l1I1IlllIlI(l1lll11l1l(var8))) : II1Il11l111II11IIl(var0, var1, var2, var3 + 1);
      }

      return II11lI11l11IIIllIl11l.sendAsync(var6, I1I1lI111lII1(var1))
         .handle(
            (var5x, var6x) -> {
               if (var6x == null && var5x.statusCode() < 500 && var5x.statusCode() != 429) {
                  return var5x.statusCode() / 100 != 2
                     ? CompletableFuture.failedFuture(new l1IIl11lI.l1I1IlllIlI("сайт ответил " + var5x.statusCode(), var5x.statusCode()))
                     : CompletableFuture.completedFuture(var5x.body());
               } else {
                  return !var5
                     ? II1Il11l111II11IIl(var0, var1, var2, var3 + 1)
                     : CompletableFuture.failedFuture(new l1IIl11lI.l1I1IlllIlI(var6x != null ? l1lll11l1l(var6x) : "сайт ответил " + var5x.statusCode()));
               }
            }
         )
         .thenCompose(var0x -> (CompletionStage<byte[]>)var0x);
   }

   public static CompletableFuture<JsonObject> II1Il11l111II11IIl(String var0, Map<String, String> var1) {
      String var2 = Ill111IlI11l.l111IlI1l1lII1III1Il();
      if (var2.isEmpty()) {
         return CompletableFuture.failedFuture(new l1IIl11lI.l1I1IlllIlI("нет сессии сайта: войдите в лаунчере"));
      }

      StringBuilder var3 = new StringBuilder("token=").append(URLEncoder.encode(var2, StandardCharsets.UTF_8));

      for (Entry var5 : var1.entrySet()) {
         var3.append('&')
            .append(URLEncoder.encode((String)var5.getKey(), StandardCharsets.UTF_8))
            .append('=')
            .append(URLEncoder.encode((String)var5.getValue(), StandardCharsets.UTF_8));
      }

      return II1Il11l111II11IIl(
         var0, var3.toString().getBytes(StandardCharsets.UTF_8), "application/x-www-form-urlencoded; charset=utf-8", l1llII111lIIll, I11ll1I1lI(), 0
      );
   }

   public static String II1Il11l111II11IIl(JsonObject var0, String var1, String var2) {
      JsonElement var3 = var0 == null ? null : var0.get(var1);
      return var3 != null && var3.isJsonPrimitive() ? var3.getAsString() : var2;
   }

   public static CompletableFuture<JsonObject> l1I1IlllIlI(String var0, JsonObject var1) {
      String var2 = Ill111IlI11l.l111IlI1l1lII1III1Il();
      if (var2.isEmpty()) {
         return CompletableFuture.failedFuture(new l1IIl11lI.l1I1IlllIlI("нет сессии сайта: войдите в лаунчере"));
      }

      var1.addProperty("token", var2);
      byte[] var3 = var1.toString().getBytes(StandardCharsets.UTF_8);
      return II1Il11l111II11IIl(var0, var3, "application/json; charset=utf-8", l1llII111lIIll, I11ll1I1lI(), 0);
   }

   public static JsonArray lIIl11l111lIIl1ll(JsonObject var0, String var1) {
      JsonElement var2 = var0 == null ? null : var0.get(var1);
      return var2 != null && var2.isJsonArray() ? var2.getAsJsonArray() : null;
   }

   private static JsonObject IllI1l1l1(int var0, JsonObject var1) {
      if (var0 == 401 || var0 == 403) {
         Ill111IlI11l.ll1lI1l111lllllI1();
      }

      int var2;
      try {
         var2 = var1.has("status") && !var1.get("status").isJsonNull() ? var1.get("status").getAsInt() : 0;
      } catch (RuntimeException var5) {
         var2 = 1;
      }

      if (var2 == 0 && var0 / 100 == 2) {
         return var1;
      }

      String var3 = var2 != 0 ? "message" : "detail";
      String var4 = var1.has(var3) && var1.get(var3).isJsonPrimitive() ? var1.get(var3).getAsString() : (var2 != 0 ? "отказ сайта" : "сайт ответил " + var0);
      if (var4.equalsIgnoreCase("Unauthorized")) {
         Ill111IlI11l.ll1lI1l111lllllI1();
      }

      throw new l1IIl11lI.l1I1IlllIlI(var4, var0);
   }

   public static String l1Il1l1l11l() {
      if (__avt == 23070) {
         return I11ll1I1lI().get(0);
      } else {
         throw new IllegalStateException();
      }
   }

   public static List<String> I11ll1I1lI() {
      if (__avt == 23070) {
         return NetRegionManager.II1Il11l111II11IIl(NetRegionManager.lIlIlI1l1IIl(), host);
      } else {
         throw new IllegalStateException();
      }
   }

   public static CompletableFuture<byte[]> MojangApi(String var0, int var1) {
      return II1Il11l111II11IIl(var0, var1, I11ll1I1lI(), 0);
   }

   public static String l1lll11l1l(Throwable var0) {
      Throwable var1 = var0;

      while (var1.getCause() != null && var1.getCause() != var1) {
         var1 = var1.getCause();
      }

      String var2 = var1.getMessage();
      return var2 != null && !var2.isBlank() ? var2 : var1.getClass().getSimpleName();
   }

   public static long I111lIlIIll1III1IIII1(String var0) {
      if (var0 != null && !var0.isBlank()) {
         try {
            return Instant.parse(var0).toEpochMilli();
         } catch (DateTimeParseException var4) {
            try {
               return Instant.parse(var0 + "Z").toEpochMilli();
            } catch (DateTimeParseException var3) {
               return 0L;
            }
         }
      } else {
         return 0L;
      }
   }

   private static CompletableFuture l1lll11l1l(String var0, JsonObject var1) {
      return null;
   }

   public static boolean II1Il11l111II11IIl(JsonObject var0, String var1, boolean var2) {
      JsonElement var3 = var0 == null ? null : var0.get(var1);
      if (var3 != null && var3.isJsonPrimitive()) {
         JsonPrimitive var4 = var3.getAsJsonPrimitive();

         try {
            return var4.isNumber() ? var4.getAsDouble() != 0.0 : var4.getAsBoolean();
         } catch (RuntimeException var6) {
            return var2;
         }
      } else {
         return var2;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static CompletableFuture<JsonObject> II1Il11l111II11IIl(String var0, String var1, String var2, byte[] var3) {
      String var4 = Ill111IlI11l.l111IlI1l1lII1III1Il();
      if (var4.isEmpty()) {
         return CompletableFuture.failedFuture(new l1IIl11lI.l1I1IlllIlI("нет сессии сайта: войдите в лаунчере"));
      }

      String var5 = "----zenith" + Long.toHexString(System.nanoTime()) + Long.toHexString(ThreadLocalRandom.current().nextLong());
      String var6 = var1.replaceAll("[\\r\\n\"\\\\]", "_");
      ByteArrayOutputStream var7 = new ByteArrayOutputStream(var3.length + 512);
      byte[] var8 = ("--"
            + var5
            + "\r\nContent-Disposition: form-data; name=\"token\"\r\n\r\n"
            + var4
            + "\r\n--"
            + var5
            + "\r\nContent-Disposition: form-data; name=\"file\"; filename=\""
            + var6
            + "\"\r\nContent-Type: "
            + var2
            + "\r\n\r\n")
         .getBytes(StandardCharsets.UTF_8);
      var7.writeBytes(var8);
      var7.writeBytes(var3);
      var7.writeBytes(("\r\n--" + var5 + "--\r\n").getBytes(StandardCharsets.UTF_8));
      return II1Il11l111II11IIl(var0, var7.toByteArray(), "multipart/form-data; boundary=" + var5, lll1I11l1111II111IlIlI1Il, I11ll1I1lI(), 0);
   }

   public static final class II1Il11l111II11IIl implements BodySubscriber<byte[]> {
      private final int lII1ll11II1ll1I1l111Il1lI;
      private final CompletableFuture<byte[]> l1I11llIIl111llI1IIIll11lI11I = new CompletableFuture<>();
      private final ByteArrayOutputStream l1IIl1llllIII = new ByteArrayOutputStream();
      private Subscription l11lllIIl1lI11lI;
      private static final int __avt = 23070;

      public void lIll1Il1lll111l11l1I1llllI(List<ByteBuffer> var1) {
         if (!this.l1I11llIIl111llI1IIIll11lI11I.isDone()) {
            for (ByteBuffer var3 : var1) {
               int var4 = var3.remaining();
               if ((long)this.l1IIl1llllIII.size() + var4 > this.lII1ll11II1ll1I1l111Il1lI) {
                  this.l11lllIIl1lI11lI.cancel();
                  this.l1I11llIIl111llI1IIIll11lI11I.completeExceptionally(new IOException("ответ больше потолка"));
                  return;
               }

               byte[] var5 = new byte[var4];
               var3.get(var5);
               this.l1IIl1llllIII.write(var5, 0, var4);
            }
         }
      }

      @Override
      public CompletionStage<byte[]> getBody() {
         if (__avt == 23070) {
            return this.l1I11llIIl111llI1IIIll11lI11I;
         } else {
            throw new IllegalStateException();
         }
      }

      II1Il11l111II11IIl(int var1) {
         this.lII1ll11II1ll1I1l111Il1lI = var1;
      }

      @Override
      public void onSubscribe(Subscription var1) {
         if (__avt == 23070) {
            this.l11lllIIl1lI11lI = var1;
            if (this.lII1ll11II1ll1I1l111Il1lI < 0) {
               var1.cancel();
               this.l1I11llIIl111llI1IIIll11lI11I.completeExceptionally(new IOException("ответ больше потолка"));
            } else {
               var1.request(Long.MAX_VALUE);
            }
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public void onComplete() {
         this.l1I11llIIl111llI1IIIll11lI11I.complete(this.l1IIl1llllIII.toByteArray());
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public void onError(Throwable var1) {
         this.l1I11llIIl111llI1IIIll11lI11I.completeExceptionally(var1);
      }
   }

   public static final class l1I1IlllIlI extends RuntimeException {
      private final int lI1I1l1l1I11Il1lI1lll11ll11IlI;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public l1I1IlllIlI(String var1, int var2) {
         super(var1);
         this.lI1I1l1l1I11Il1lI1lll11ll11IlI = var2;
      }

      public boolean lll111ll1I1l11l1() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.lI1I1l1l1I11Il1lI1lll11ll11IlI == 401
               || this.lI1I1l1l1I11Il1lI1lll11ll11IlI == 403
               || "Unauthorized".equalsIgnoreCase(this.getMessage());
         }
      }

      public l1I1IlllIlI(String var1) {
         this(var1, 0);
      }

      public int I1II1lIIl11ll1() {
         if (__avt == 23070) {
            return this.lI1I1l1l1I11Il1lI1lll11ll11IlI;
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
