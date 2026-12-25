package org.zenith;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Version;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
final class IlII1lIIlllIlll11IIl11lIl1ll {
   private static final String lIlII1IIlll = "http://45.90.99.3:8095/api/launcher/v1";
   private static final String lI11I111IIlII11I1ll11l = "lk_mP4CaYsNDvXZ5DtZSI-wt38ttXaqK2AZ";
   private static final Duration llllIIl = Duration.ofSeconds(6L);
   private static final Duration l11l1Ill1l1II1II1IlIll1III1 = Duration.ofSeconds(10L);
   private final HttpClient Il1lIlll1 = HttpClient.newBuilder().version(Version.HTTP_1_1).connectTimeout(llllIIl).build();
   private static final int __avt = __aetherealVaultGate();

   private static String encode(String var0) {
      return URLEncoder.encode(var0, StandardCharsets.UTF_8);
   }

   private IlII1lIIlllIlll11IIl11lIl1ll.II1Il11l111II11IIl II1Il11l111II11IIl(Builder var1) throws IOException, InterruptedException {
      HttpResponse var2 = this.Il1lIlll1.send(var1.build(), BodyHandlers.ofString(StandardCharsets.UTF_8));
      return new IlII1lIIlllIlll11IIl11lIl1ll.II1Il11l111II11IIl(var2.statusCode(), GownoV2RotationConfig((String)var2.body()));
   }

   IlII1lIIlllIlll11IIl11lIl1ll.II1Il11l111II11IIl BcTestNervRotationConfig(String var1) throws IOException, InterruptedException {
      if (__avt == 23070) {
         return this.II1Il11l111II11IIl(GownoRotationConfig("/session/" + encode(var1)).GET());
      } else {
         throw new IllegalStateException();
      }
   }

   private static Builder GownoRotationConfig(String var0) {
      return HttpRequest.newBuilder(URI.create("http://45.90.99.3:8095/api/launcher/v1" + var0))
         .timeout(l11l1Ill1l1II1II1IlIll1III1)
         .header("freeLookClip-Api-Key", "lk_mP4CaYsNDvXZ5DtZSI-wt38ttXaqK2AZ")
         .header("Accept", "application/json")
         .header("User-Agent", "ZenithClient/3.5");
   }

   IlII1lIIlllIlll11IIl11lIl1ll.II1Il11l111II11IIl BcTestNerv2RotationConfig(String var1) throws IOException, InterruptedException {
      if (__avt == 23070) {
         JsonObject var2 = new JsonObject();
         var2.addProperty("hwid", var1);
         return this.II1Il11l111II11IIl(
            GownoRotationConfig("/session")
               .header("Content-Type", "application/json")
               .POST(BodyPublishers.ofString(var2.toString(), StandardCharsets.UTF_8))
         );
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   IlII1lIIlllIlll11IIl11lIl1ll.II1Il11l111II11IIl II1IIIl1ll111III11II1IlllII1(String var1) throws IOException, InterruptedException {
      return this.II1Il11l111II11IIl(GownoRotationConfig("/proxy?hwid=" + encode(var1)).GET());
   }

   private static JsonObject GownoV2RotationConfig(String var0) {
      if (var0 != null && !var0.isBlank()) {
         try {
            JsonElement var1 = JsonParser.parseString(var0);
            return var1.isJsonObject() ? var1.getAsJsonObject() : new JsonObject();
         } catch (RuntimeException var2) {
            return new JsonObject();
         }
      } else {
         return new JsonObject();
      }
   }

   public static final class II1Il11l111II11IIl {
      private final int l1l1IIlII1l1Ill11l1lIII11I1;
      private final JsonObject llll1IIIlI11III;
      private static final int __avt = 23070;

      JsonObject GownoV4RotationConfig(String var1) {
         JsonElement var2 = this.llll1IIIlI11III.get(var1);
         return var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : null;
      }

      String error() {
         String var1 = this.GownoV3RotationConfig("error");
         return var1 != null && !var1.isBlank() ? var1 : "http_" + this.l1l1IIlII1l1Ill11l1lIII11I1;
      }

      String GownoV3RotationConfig(String var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         JsonElement var2 = this.llll1IIIlI11III.get(var1);
         return var2 != null && var2.isJsonPrimitive() ? var2.getAsString() : null;
      }

      public JsonObject Il11I111Il11llIII() {
         return this.llll1IIIlI11III;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      long IllI1l1l1(String var1, long var2) {
         if (__avt == 23070) {
            try {
               JsonElement var4 = this.llll1IIIlI11III.get(var1);
               return var4 != null && var4.isJsonPrimitive() ? var4.getAsLong() : var2;
            } catch (RuntimeException var5) {
               return var2;
            }
         } else {
            throw new IllegalStateException();
         }
      }

      public int IlI11I1111I() {
         return this.l1l1IIlII1l1Ill11l1lIII11I1;
      }

      II1Il11l111II11IIl(int var1, JsonObject var2) {
         this.l1l1IIlII1l1Ill11l1lIII11I1 = var1;
         this.llll1IIIlI11III = var2;
      }
   }
}
