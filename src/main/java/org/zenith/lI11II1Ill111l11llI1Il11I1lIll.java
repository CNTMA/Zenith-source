package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Map.Entry;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import lombok.Generated;

public class lI11II1Ill111l11llI1Il11I1lIll {
   private static final String l1l1lIlllII11ll1 = "https://api.holyworld.reset/v1/events";
   private static final String ll11ll11llI1I = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36";
   private static final int l1Illl1lI1l = 5000;
   private volatile List<IIIlII11IIlIllllI11IIlIll1ll> l111l1lI1Ill1lI1I1Ill1 = List.of();
   private final ScheduledExecutorService IIIIIlllIIllIl1l1111lII1 = Executors.newSingleThreadScheduledExecutor();
   private static final int __avt = 23070;

   public lI11II1Ill111l11llI1Il11I1lIll() {
      this.IIIIIlllIIllIl1l1111lII1.scheduleAtFixedRate(this::llIIlIlIIll11lIIlIll11Il11, 0L, 3L, TimeUnit.SECONDS);
   }

   public void IIIlll111l111() {
   }

   private int lI11II1Ill111l11llI1Il11I1lIll(String var1) {
      int var2 = var1.lastIndexOf(95);
      if (var2 >= 0 && var2 != var1.length() - 1) {
         try {
            return Integer.parseInt(var1.substring(var2 + 1));
         } catch (NumberFormatException var4) {
            return -1;
         }
      } else {
         return -1;
      }
   }

   @Generated
   public List<IIIlII11IIlIllllI11IIlIll1ll> ll1IIIl1IIlI1I11IlII1Il1II() {
      return this.l111l1lI1Ill1lI1I1Ill1;
   }

   private String II1Il11l111II11IIl(TreeSet<Integer> var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var4 : var1) {
         if (!var2.isEmpty()) {
            var2.append(", ");
         }

         var2.append('#').append(var4);
      }

      return var2.toString();
   }

   public void llIIlIlIIll11lIIlIll11Il11() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (!II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl()) {
         this.l111l1lI1Ill1lI1I1Ill1 = List.of();
      } else {
         HttpURLConnection var1 = null;

         try {
            var1 = (HttpURLConnection)URI.create("https://api.holyworld.reset/v1/events").toURL().openConnection();
            var1.setRequestMethod("GET");
            var1.setConnectTimeout(5000);
            var1.setReadTimeout(5000);
            var1.setRequestProperty("Accept", "application/json");
            var1.setRequestProperty(
               "User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36"
            );
            if (var1.getResponseCode() == 200) {
               List var2;
               try (BufferedInputStream var3 = new BufferedInputStream(var1.getInputStream())) {
                  var2 = this.IIIlll111l111(var3);
               }

               this.l111l1lI1Ill1lI1I1Ill1 = List.copyOf(var2);
               return;
            }
         } catch (Exception var13) {
            return;
         } finally {
            if (var1 != null) {
               var1.disconnect();
            }
         }
      }
   }

   private List<IIIlII11IIlIllllI11IIlIll1ll> IIIlll111l111(InputStream var1) throws IOException {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      InputStreamReader var3 = new InputStreamReader(var1, StandardCharsets.UTF_8);

      JsonElement var2;
      try {
         var2 = JsonParser.parseReader(var3);
      } catch (Throwable var13) {
         try {
            var3.close();
         } catch (Throwable var12) {
            var13.addSuppressed(var12);
         }

         throw var13;
      }

      var3.close();
      if (!var2.isJsonObject()) {
         throw new IOException("HolyWorld events response must be a JSON object");
      }

      TreeMap var14 = new TreeMap();

      for (Entry var5 : var2.getAsJsonObject().entrySet()) {
         int var6 = this.lI11II1Ill111l11llI1Il11I1lIll((String)var5.getKey());
         if (var6 > 0 && ((JsonElement)var5.getValue()).isJsonArray()) {
            var14.put(var6, ((JsonElement)var5.getValue()).getAsJsonArray());
         }
      }

      LinkedHashMap var15 = new LinkedHashMap();

      for (Entry var18 : var14.entrySet()) {
         for (JsonElement var8 : (JsonArray)var18.getValue()) {
            if (var8.isJsonObject()) {
               JsonObject var9 = var8.getAsJsonObject();
               JsonElement var10 = var9.get("id");
               if (var10 != null && var10.isJsonPrimitive()) {
                  String var11 = var10.getAsString();
                  if (!var11.isBlank()) {
                     var15.computeIfAbsent(var11, var0 -> new TreeSet<>()).add((Integer)var18.getKey());
                  }
               }
            }
         }
      }

      ArrayList var17 = new ArrayList();

      for (Entry var20 : var15.entrySet()) {
         String var21 = this.II1Il11l111II11IIl((TreeSet<Integer>)var20.getValue());
         IIIlII11IIlIllllI11IIlIll1ll var22 = new IIIlII11IIlIllllI11IIlIll1ll((String)var20.getKey(), var21, 0L);
         if (var22.I111Il11l1I111l1I1l()) {
            var17.add(var22);
         }
      }

      return var17;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
