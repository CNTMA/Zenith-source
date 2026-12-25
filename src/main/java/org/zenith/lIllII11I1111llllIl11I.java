package org.zenith;

import com.google.gson.JsonObject;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public final class lIllII11I1111llllIl11I {
   private static final HttpClient l1l1llIIlIlIlllII1Ill1 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
   private static final int __avt = __aetherealVaultGate();

   private lIllII11I1111llllIl11I() {
   }

   public static void IllI1l1l1(String var0, String var1, String var2, String var3) {
      if (__avt == 23070) {
         if (var0 != null && var0.startsWith("https://")) {
            JsonObject var4 = new JsonObject();
            var4.addProperty("content", var3);
            I1lIIII1III1lIlIl1l(var0, "application/json", var4.toString());
         }

         if (var1 != null && !var1.isBlank() && var2 != null && !var2.isBlank()) {
            String var5 = "chat_id=" + URLEncoder.encode(var2.trim(), StandardCharsets.UTF_8) + "&text=" + URLEncoder.encode(var3, StandardCharsets.UTF_8);
            I1lIIII1III1lIlIl1l("https://api.telegram.org/bot" + var1.trim() + "/sendMessage", "application/x-www-form-urlencoded", var5);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void I1lIIII1III1lIlIl1l(String var0, String var1, String var2) {
      if (__avt == 23070) {
         try {
            HttpRequest var3 = HttpRequest.newBuilder(URI.create(var0))
               .timeout(Duration.ofSeconds(10L))
               .header("Content-Type", var1)
               .POST(BodyPublishers.ofString(var2, StandardCharsets.UTF_8))
               .build();
            l1l1llIIlIlIlllII1Ill1.sendAsync(var3, BodyHandlers.discarding());
         } catch (Exception var4) {
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
