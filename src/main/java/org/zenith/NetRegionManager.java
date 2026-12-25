package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class NetRegionManager {
   private static final Logger Il1ll111lIIlI1ll11lIIl = LoggerFactory.getLogger("Zenith/NetRegion");
   private static final String lI11l1lIlIlI1l = "net-region.json";
   private static final String lIllII11I1111llllIl11I = "/net/region";
   private static final String l11llI1Ill1IllIIlI1lllIIlIII = "zenith.region";
   public static final String lI1l11l1IIIl1l1lIIllIIII = "api";
   public static final String ll11Il11Il1lIlII1IlIIlIl = "site";
   public static final String ll1lIlI11I1l11lll1ll = "files";
   public static final String l11l1IIlIlIl1l1llIl1Illl1 = "nexus";
   private static final Map<String, List<String>> llll1lI1lIll1Il11IIII11I1l = Map.of(
      "api",
      List.of("https://api.zenithdlc.com", "https://api.zenithdlc.org"),
      "site",
      List.of("https://zenithdlc.com", "https://zenithdlc.org"),
      "files",
      List.of("https://launcher.zenithdlc.com:8443", "https://launcher.zenithdlc.org:8443"),
      "nexus",
      List.of("wss://api.zenithdlc.com/nexus/ws", "wss://api.zenithdlc.org/nexus/ws")
   );
   private static final Duration l1IlIII1I1l11l1l11 = Duration.ofSeconds(4L);
   private static final Duration l1III1lI11IlIl11lI1 = Duration.ofSeconds(6L);
   private static final long II1lI1IlII1l1ll1 = 21600L;
   private static final long lI11ll1II111 = 604800L;
   private static final long l11Il1IlIl1l = 300L;
   private static final long l1lIll1I1llII = 600L;
   private static final int l1l11lII1I = 8;
   private static final HttpClient I1llIIl1l11lIIl1IlIIl1 = llIlI1I1Il1I.II1Il11l111II11IIl(l1IlIII1I1l11l1l11);
   private static final List<Runnable> I1lIIIl1l11II1l1l11lIIIIl11ll = new CopyOnWriteArrayList<>();
   private static volatile Map<String, List<String>> ll1I1Il1111lIIIl = llll1lI1lIll1Il11IIII11I1l;
   private static volatile String IIII11ll111l1llIlll1l1IllIl11 = "default";
   private static volatile int version;
   private static volatile Path file;
   private static volatile Map<String, List<String>> lll11I11I1IIIlIIIlI1IlIl;
   private static volatile String IlIIlI1llIII1I1Il1IIlIl1lIl1lI = "default";
   private static volatile boolean lIllIlIIlIlIl1I;
   private static final int __avt = __aetherealVaultGate();

   public static String ll11l1I1l1II() {
      return IIII11ll111l1llIlll1l1IllIl11;
   }

   private static long PlayerTickEvent() {
      JsonObject var0 = JsonFileUtils.l1IIl11lI(file);
      if (var0 == null) {
         return 0L;
      }

      try {
         Map var1 = l1lll11l1l(var0.getAsJsonObject("hosts"));
         if (var1.isEmpty()) {
            return 0L;
         } else {
            long var2 = l1IIl11lI(var0.has("ttl") ? var0.get("ttl").getAsLong() : 21600L);
            long var4 = var0.has("fetched_at") ? var0.get("fetched_at").getAsLong() : 0L;
            long var6 = (System.currentTimeMillis() - var4) / 1000L;
            String var8 = var0.has("region") ? var0.get("region").getAsString() : "default";
            if (var6 >= -60L && var6 < var2) {
               var6 = Math.max(0L, var6);
               II1Il11l111II11IIl(var1, var8, "кеш");
               return var2 - var6;
            } else {
               lll11I11I1IIIlIIIlI1IlIl = var1;
               IlIIlI1llIII1I1Il1IIlIl1lIl1lI = var8;
               return 0L;
            }
         }
      } catch (RuntimeException var9) {
         Il1ll111lIIlI1ll11lIIl.warn("Регион: кеш {} не разобрался — спросим сайт", file);
         return 0L;
      }
   }

   private static void refresh() {
      II1Il11l111II11IIl(lIlIlI1l1IIl(), 0).whenComplete((var0, var1) -> {
         if (var0 == null) {
            Map var7 = lll11I11I1IIIlIIIlI1IlIl;
            if (var7 != null) {
               lll11I11I1IIIlIIIlI1IlIl = null;
               II1Il11l111II11IIl(var7, IlIIlI1llIII1I1Il1IIlIl1lIl1lI, "протухший кеш");
            }

            Il1ll111lIIlI1ll11lIIl.info("Регион: сайт не ответил ({}), повтор через {} с", var1 == null ? "нет ответа" : var1.getMessage(), 600L);
            lIIl11l111lIIl1ll(600L);
         } else {
            Map var2 = l1lll11l1l(var0.getAsJsonObject("hosts"));

            long var3;
            try {
               var3 = l1IIl11lI(var0.has("ttl") ? var0.get("ttl").getAsLong() : 21600L);
            } catch (RuntimeException var6) {
               var3 = 21600L;
            }

            String var5 = var0.has("region") && var0.get("region").isJsonPrimitive() ? var0.get("region").getAsString() : "default";
            lll11I11I1IIIlIIIlI1IlIl = null;
            II1Il11l111II11IIl(var2, var5, "сайт");
            II1Il11l111II11IIl(var2, var5, var3);
            lIIl11l111lIIl1ll(var3);
         }
      });
   }

   public static int version() {
      return version;
   }

   public static List<String> lIlIlI1l1IIl() {
      if (__avt == 23070) {
         return l1I1lI1I11("api");
      } else {
         throw new IllegalStateException();
      }
   }

   private static Map<String, List<String>> PlayerTickEndEvent() {
      LinkedHashMap var0 = new LinkedHashMap();
      llll1lI1lIll1Il11IIII11I1l.forEach((var1, var2) -> var0.put(var1, List.of(var2.get(1), var2.get(0))));
      return var0;
   }

   static boolean PlayerTickEvent(String var0) {
      return false;
   }

   private static void lIIl11l111lIIl1ll(long var0) {
      CompletableFuture.delayedExecutor(Math.max(1L, var0), TimeUnit.SECONDS).execute(NetRegionManager::refresh);
   }

   private static Map<String, List<String>> l1lll11l1l(JsonObject var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      if (var0 == null) {
         return var1;
      }

      for (String var3 : llll1lI1lIll1Il11IIII11I1l.keySet()) {
         JsonElement var4 = var0.get(var3);
         if (var4 != null && var4.isJsonArray()) {
            ArrayList var5 = new ArrayList();

            for (JsonElement var7 : var4.getAsJsonArray()) {
               String var8 = var7.isJsonPrimitive() ? l1lll11l1l(var3, var7.getAsString()) : null;
               if (var8 != null && !var5.contains(var8) && var5.size() < 8) {
                  var5.add(var8);
               }
            }

            if (!var5.isEmpty()) {
               var1.put(var3, List.copyOf(var5));
            }
         }
      }

      return var1;
   }

   private static long l1IIl11lI(long var0) {
      return Math.max(300L, Math.min(604800L, var0 <= 0L ? 21600L : var0));
   }

   public static List<String> IlllIl1IIII() {
      return l1I1lI1I11("files");
   }

   private static synchronized void II1Il11l111II11IIl(Map<String, List<String>> var0, String var1, String var2) {
      LinkedHashMap var3 = new LinkedHashMap<>(llll1lI1lIll1Il11IIII11I1l);
      var3.putAll(var0);
      Map var4 = Map.copyOf(var3);
      boolean var5 = !var4.equals(ll1I1Il1111lIIIl);
      ll1I1Il1111lIIIl = var4;
      IIII11ll111l1llIlll1l1IllIl11 = var1 != null && !var1.isBlank() ? var1 : "default";
      if (var5) {
         version++;
         Il1ll111lIIlI1ll11lIIl.info("Регион: {} ({}), api первым {}", new Object[]{IIII11ll111l1llIlll1l1IllIl11, var2, l1I1lI1I11("api").get(0)});

         for (Runnable var7 : I1lIIIl1l11II1l1l11lIIIIl11ll) {
            try {
               var7.run();
            } catch (RuntimeException var9) {
               Il1ll111lIIlI1ll11lIIl.warn("Регион: слушатель упал", var9);
            }
         }
      }
   }

   public static List<String> II1Il11l111II11IIl(List<String> var0, String var1) {
      if (var1 != null && var0.contains(var1) && !((String)var0.get(0)).equals(var1)) {
         ArrayList var2 = new ArrayList(var0.size());
         var2.add(var1);

         for (String var4 : var0) {
            if (!var4.equals(var1)) {
               var2.add(var4);
            }
         }

         return var2;
      } else {
         return var0;
      }
   }

   public static void l1I1IlllIlI(Runnable var0) {
      I1lIIIl1l11II1l1l11lIIIIl11ll.add(var0);
   }

   private static void II1Il11l111II11IIl(Map<String, List<String>> var0, String var1, long var2) {
      Path var4 = file;
      if (var4 != null) {
         JsonObject var5 = new JsonObject();
         var5.addProperty("fetched_at", System.currentTimeMillis());
         var5.addProperty("ttl", var2);
         var5.addProperty("region", var1);
         JsonObject var6 = new JsonObject();
         var0.forEach((var1x, var2x) -> {
            JsonArray var3 = new JsonArray();
            var2x.forEach(var3::add);
            var6.add(var1x, var3);
         });
         var5.add("hosts", var6);
         JsonFileUtils.II1Il11l111II11IIl(var4, var5);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean NetRegionManager(String var0) {
      if (var0 == null) {
         return false;
      }

      String var1 = var0.toLowerCase(Locale.ROOT);
      return var1.equals("zenithdlc.org") || var1.endsWith(".zenithdlc.org") || var1.equals("zenithdlc.com") || var1.endsWith(".zenithdlc.com");
   }

   public static synchronized void lIIl11l111lIIl1ll(Path var0) {
      if (!lIllIlIIlIlIl1I) {
         lIllIlIIlIlIl1I = true;
         String var1 = System.getProperty("zenith.region", "").strip().toLowerCase(Locale.ROOT);
         if (!var1.equals("ru") && !var1.equals("world")) {
            file = var0.resolve("net-region.json");
            long var2 = PlayerTickEvent();
            if (var2 > 0L) {
               lIIl11l111lIIl1ll(var2);
            } else {
               refresh();
            }
         } else {
            II1Il11l111II11IIl(var1.equals("ru") ? PlayerTickEndEvent() : llll1lI1lIll1Il11IIII11I1l, var1, "-Dzenith.region");
         }
      }
   }

   static String l1lll11l1l(String var0, String var1) {
      if (var1 == null) {
         return null;
      }

      String var2 = var1.strip();

      while (var2.endsWith("/")) {
         var2 = var2.substring(0, var2.length() - 1);
      }

      URI var3;
      try {
         var3 = new URI(var2);
      } catch (Exception var6) {
         return null;
      }

      String var4 = var3.getScheme() == null ? "" : var3.getScheme().toLowerCase(Locale.ROOT);
      boolean var5 = var0.equals("nexus");
      if (!var4.equals(var5 ? "wss" : "https")) {
         return null;
      } else if (var3.getRawUserInfo() == null && var3.getRawQuery() == null && var3.getRawFragment() == null) {
         return NetRegionManager(var3.getHost()) ? var2 : null;
      } else {
         return null;
      }
   }

   private static CompletableFuture<JsonObject> II1Il11l111II11IIl(List<String> var0, int var1) {
      if (var1 >= var0.size()) {
         return CompletableFuture.failedFuture(new IllegalStateException("все домены молчат"));
      }

      HttpRequest var2;
      try {
         var2 = HttpRequest.newBuilder(URI.create((String)var0.get(var1) + "/net/region"))
            .timeout(l1III1lI11IlIl11lI1)
            .header("Accept", "application/json")
            .GET()
            .build();
      } catch (RuntimeException var4) {
         return II1Il11l111II11IIl(var0, var1 + 1);
      }

      return I1llIIl1l11lIIl1IlIIl1.sendAsync(var2, BodyHandlers.ofByteArray()).handle((var2x, var3) -> {
         JsonObject var4x = var3 == null ? l1I1IlllIlI((HttpResponse<byte[]>)var2x) : null;
         return var4x != null ? CompletableFuture.completedFuture(var4x) : II1Il11l111II11IIl(var0, var1 + 1);
      }).thenCompose(var0x -> (CompletionStage<JsonObject>)var0x);
   }

   public static List<String> I1llIIIll1Il1l1lIlII1lIIl() {
      return l1I1lI1I11("nexus");
   }

   private static JsonObject l1I1IlllIlI(HttpResponse<byte[]> var0) {
      if (var0.statusCode() / 100 != 2) {
         return null;
      }

      try {
         JsonObject var1 = JsonParser.parseString(new String((byte[])var0.body(), StandardCharsets.UTF_8)).getAsJsonObject();
         if (var1.has("status") && var1.get("status").getAsInt() != 0) {
            return null;
         } else {
            return var1.has("hosts") && var1.get("hosts").isJsonObject() ? var1 : null;
         }
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public static List<String> l1I1lI1I11(String var0) {
      List var1 = ll1I1Il1111lIIIl.get(var0);
      return var1 != null && !var1.isEmpty() ? var1 : llll1lI1lIll1Il11IIII11I1l.getOrDefault(var0, List.of());
   }

   public static List<String> IllIlll1II11l1I1l() {
      if (__avt == 23070) {
         return l1I1lI1I11("site");
      } else {
         throw new IllegalStateException();
      }
   }

   private NetRegionManager() {
   }
}
