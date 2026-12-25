package org.zenith;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ll1111II11lIlIlI1l1ll1l11II1 {
   private static final Pattern I111lIIlIII1II1lII = Pattern.compile("\\[(\\range{1,2}):(\\range{1,2})(?:[.:](\\range{1,3}))?]");
   private static final HttpClient Ill1111IIlII1111llII1Il1 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(6L)).build();
   private static final Map<String, ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1> lllIIl11lI11lIllI1IllI11l = new ConcurrentHashMap<>();
   private static final Set<String> lII1Il1lllIl1l = ConcurrentHashMap.newKeySet();
   private static volatile ll1111II11lIlIlI1l1ll1l11II1.II1Il11l111II11IIl III1lll1Il1I1lll11Il1Il1;
   private static final Pattern l1I11111IlI1I1 = Pattern.compile("(?i)\\s*[(\\[](feat|ft|prod|explicit|remaster)[^)\\]]*[)\\]]");
   private static final String[] ll1l11l1lIllI11lII111 = new String[]{
      "а",
      "a",
      "б",
      "b",
      "в",
      "v",
      "г",
      "g",
      "д",
      "range",
      "е",
      "e",
      "ё",
      "e",
      "ж",
      "zh",
      "з",
      "z",
      "и",
      "i",
      "й",
      "y",
      "к",
      "k",
      "л",
      "tracers",
      "м",
      "m",
      "н",
      "n",
      "о",
      "o",
      "п",
      "p",
      "р",
      "r",
      "с",
      "s",
      "т",
      "t",
      "у",
      "u",
      "ф",
      "f",
      "х",
      "kh",
      "ц",
      "ts",
      "ч",
      "ch",
      "ш",
      "sh",
      "щ",
      "sch",
      "ъ",
      "",
      "ы",
      "y",
      "ь",
      "",
      "э",
      "e",
      "ю",
      "yu",
      "я",
      "ya"
   };
   private static final int __avt = __aetherealVaultGate();

   private static JsonElement Ill11II1IlIl1lIIlI1IlIIl(String var0) throws Exception {
      HttpRequest var1 = HttpRequest.newBuilder(URI.create(var0))
         .timeout(Duration.ofSeconds(8L))
         .header("User-Agent", "ZenithClient/3.5 (https://zenithdlc.com)")
         .GET()
         .build();
      HttpResponse var2 = Ill1111IIlII1111llII1Il1.send(var1, BodyHandlers.ofString(StandardCharsets.UTF_8));
      return var2.statusCode() != 200 ? null : JsonParser.parseString((String)var2.body());
   }

   public static ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1 II1Il11l111II11IIl(String var0, String var1, double var2) {
      if (__avt == 23070) {
         if (var0 != null && !var0.isBlank()) {
            String var4 = IlIlII1l1lI1I1l1III1llllI1111(var0, var1);
            ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1 var5 = lllIIl11lI11lIllI1IllI11l.get(var4);
            if (var5 != null) {
               return var5;
            }

            if (lII1Il1lllIl1l.add(var4)) {
               Thread var6 = new Thread(() -> {
                  ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1 var5x = II1Il11l111II11IIl(var4, var0, var1, var2);
                  lllIIl11lI11lIllI1IllI11l.put(var4, var5x);
                  lII1Il1lllIl1l.remove(var4);
               }, "zenith-lyrics");
               var6.setDaemon(true);
               var6.start();
            }

            return ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1.lIIlI1I1llllIlll11IlI11I;
         } else {
            return ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1.ll1l1IllII;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private ll1111II11lIlIlI1l1ll1l11II1() {
   }

   private static String lIll1Il1lll111l11l1I1llllI(JsonObject var0, String var1) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : "";
   }

   public static double NetRegionManager(String var0, String var1) {
      if (__avt == 23070) {
         if (var0 != null && !var0.isBlank()) {
            ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1 var2 = lllIIl11lI11lIllI1IllI11l.get(IlIlII1l1lI1I1l1III1llllI1111(var0, var1));
            return var2 == null ? 0.0 : var2.IlII1111lllIlllIlllII();
         } else {
            return 0.0;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static String II1lllIl11I1(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (char var5 : l1ll111IIIl(var0.toLowerCase(Locale.ROOT)).toCharArray()) {
         if (Character.isLetterOrDigit(var5)) {
            var1.append(var5);
         }
      }

      return var1.toString();
   }

   private static String IlIlII1l1lI1I1l1III1llllI1111(String var0, String var1) {
      ll1111II11lIlIlI1l1ll1l11II1.II1Il11l111II11IIl var2 = III1lll1Il1I1lll11Il1Il1;
      if (var2 != null && var2.title() == var0 && var2.IIIIIlllIIlI1llIIIl11() == var1) {
         return var2.key();
      }

      String var3 = (IlII1lIIlllIlll11IIl11lIl1ll(var1) + " - " + lllIIlI1l1II11I1lII1(var0)).toLowerCase(Locale.ROOT);
      III1lll1Il1I1lll11Il1Il1 = new ll1111II11lIlIlI1l1ll1l11II1.II1Il11l111II11IIl(var0, var1, var3);
      return var3;
   }

   static String IlII1lIIlllIlll11IIl11lIl1ll(String var0) {
      String var1 = var0 == null ? "" : var0;

      for (String var5 : new String[]{" — ", " – ", " - "}) {
         int var6 = var1.indexOf(var5);
         if (var6 > 0) {
            var1 = var1.substring(0, var6);
            break;
         }
      }

      return var1.trim();
   }

   private static boolean lIIIlI1III1(JsonObject var0, String var1) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() && !var0.get(var1).getAsString().isBlank();
   }

   private static String encode(String var0) {
      return URLEncoder.encode(var0, StandardCharsets.UTF_8);
   }

   static String l1ll111IIIl(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (char var5 : var0.toCharArray()) {
         char var6 = Character.toLowerCase(var5);
         String var7 = null;

         for (byte var8 = 0; var8 < ll1l11l1lIllI11lII111.length; var8 += 2) {
            if (ll1l11l1lIllI11lII111[var8].charAt(0) == var6) {
               var7 = ll1l11l1lIllI11lII111[var8 + 1];
               break;
            }
         }

         if (var7 == null) {
            var1.append(var5);
         } else if (Character.isUpperCase(var5) && !var7.isEmpty()) {
            var1.append(Character.toUpperCase(var7.charAt(0))).append(var7.substring(1));
         } else {
            var1.append(var7);
         }
      }

      return var1.toString();
   }

   static String lllIIlI1l1II11I1lII1(String var0) {
      return l1I11111IlI1I1.matcher(var0).replaceAll("").trim();
   }

   private static JsonObject II1Il11l111II11IIl(JsonElement var0, String var1, String var2, double var3) {
      if (var0 != null && var0.isJsonArray()) {
         String var5 = II1lllIl11I1(var1);
         String var6 = II1lllIl11I1(l1ll111IIIl(var2));
         JsonObject var7 = null;
         double var8 = Double.MAX_VALUE;

         for (JsonElement var11 : var0.getAsJsonArray()) {
            if (var11.isJsonObject()) {
               JsonObject var12 = var11.getAsJsonObject();
               String var13 = II1lllIl11I1(lIll1Il1lll111l11l1I1llllI(var12, "trackName"));
               String var14 = II1lllIl11I1(l1ll111IIIl(lIll1Il1lll111l11l1I1llllI(var12, "artistName")));
               boolean var15 = !var5.isEmpty() && (var13.equals(var5) || var13.contains(var5) || var5.contains(var13) && var13.length() > 3);
               if (var15) {
                  double var16 = var12.has("duration") && !var12.get("duration").isJsonNull() ? var12.get("duration").getAsDouble() : 0.0;
                  boolean var18 = !var6.isEmpty() && (var14.contains(var6) || var6.contains(var14) || var13.contains(var6));
                  boolean var19 = var3 > 0.0 && var16 > 0.0 && Math.abs(var16 - var3) <= 3.0;
                  if (var18 || var19) {
                     double var20 = (var3 > 0.0 && var16 > 0.0 ? Math.abs(var16 - var3) : 20.0)
                        - (lIIIlI1III1(var12, "syncedLyrics") ? 1000 : 0)
                        - (var18 ? 50 : 0);
                     if (var20 < var8) {
                        var8 = var20;
                        var7 = var12;
                     }
                  }
               }
            }
         }

         return var7;
      } else {
         return null;
      }
   }

   private static ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1 II1Il11l111II11IIl(String var0, String var1, String var2, double var3) {
      Path var5 = null;

      try {
         Path var6 = org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().resolve("media").resolve("lyrics");
         Files.createDirectories(var6);
         var5 = var6.resolve(Integer.toHexString(var0.hashCode()) + ".json");
         if (Files.isRegularFile(var5)) {
            ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1 var7 = lll11lIl1IlllI11lIlI1IlIlIIIIl(
               JsonParser.parseString(Files.readString(var5, StandardCharsets.UTF_8)).getAsJsonObject()
            );
            if (var7 != null) {
               return var7;
            }
         }
      } catch (Throwable var16) {
      }

      String var18 = lllIIlI1l1II11I1lII1(var1);
      String var19 = IlII1lIIlllIlll11IIl11lIl1ll(var2);
      JsonObject var8 = null;

      try {
         JsonElement var9 = Ill11II1IlIl1lIIlI1IlIIl(
            "https://lrclib.net/api/get?track_name=" + encode(var18) + "&artist_name=" + encode(var19) + (var3 > 0.0 ? "&duration=" + Math.round(var3) : "")
         );
         if (var9 != null && var9.isJsonObject() && var9.getAsJsonObject().has("id")) {
            var8 = var9.getAsJsonObject();
         }

         if (var8 == null || !lIIIlI1III1(var8, "syncedLyrics")) {
            ArrayList var10 = new ArrayList();
            var10.add("track_name=" + encode(var18) + "&artist_name=" + encode(var19));
            var10.add("q=" + encode(var19 + " " + var18));
            String var11 = l1ll111IIIl(var19);
            if (!var11.equalsIgnoreCase(var19)) {
               var10.add("q=" + encode(var11 + " " + var18));
               var10.add("q=" + encode(var11 + " " + l1ll111IIIl(var18)));
               var10.add("q=" + encode(var11));
            }

            var10.add("track_name=" + encode(var18));

            for (String var13 : var10) {
               JsonObject var14 = II1Il11l111II11IIl(Ill11II1IlIl1lIIlI1IlIIl("https://lrclib.net/api/search?" + var13), var18, var19, var3);
               if (var14 != null && (var8 == null || lIIIlI1III1(var14, "syncedLyrics"))) {
                  var8 = var14;
                  if (lIIIlI1III1(var14, "syncedLyrics")) {
                     break;
                  }
               }
            }
         }
      } catch (Throwable var17) {
      }

      if (var8 == null) {
         return ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1.ll1l1IllII;
      }

      try {
         if (var5 != null) {
            Files.writeString(var5, var8.toString(), StandardCharsets.UTF_8);
         }
      } catch (Throwable var15) {
      }

      ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1 var20 = lll11lIl1IlllI11lIlI1IlIlIIIIl(var8);
      return var20 == null ? ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1.ll1l1IllII : var20;
   }

   private static ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1 lll11lIl1IlllI11lIlI1IlIlIIIIl(JsonObject var0) {
      boolean var1 = var0.has("instrumental") && !var0.get("instrumental").isJsonNull() && var0.get("instrumental").getAsBoolean();
      double var2 = var0.has("duration") && !var0.get("duration").isJsonNull() ? var0.get("duration").getAsDouble() : 0.0;
      if (lIIIlI1III1(var0, "syncedLyrics")) {
         ArrayList var19 = new ArrayList();

         for (String var23 : var0.get("syncedLyrics").getAsString().split("\n")) {
            Matcher var9 = I111lIIlIII1II1lII.matcher(var23);
            ArrayList var10 = new ArrayList();

            int var11;
            for (var11 = 0; var9.find(); var11 = var9.end()) {
               double var12 = Double.parseDouble(var9.group(1));
               double var14 = Double.parseDouble(var9.group(2));
               String var16 = var9.group(3);
               double var17 = var16 == null ? 0.0 : Double.parseDouble(var16) / Math.pow(10.0, var16.length());
               var10.add(var12 * 60.0 + var14 + var17);
            }

            if (!var10.isEmpty()) {
               String var24 = var23.substring(var11).trim();

               for (double var25 : var10) {
                  var19.add(new ll1111II11lIlIlI1l1ll1l11II1.l1I1IlllIlI(var25, var24));
               }
            }
         }

         var19.sort((var0x, var1x) -> Double.compare(var0x.time(), var1x.time()));
         return new ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1(Collections.unmodifiableList(var19), true, var1, var2);
      } else {
         if (!lIIIlI1III1(var0, "plainLyrics")) {
            return var1 ? new ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1(List.of(), false, true, var2) : null;
         }

         ArrayList var4 = new ArrayList();

         for (String var8 : var0.get("plainLyrics").getAsString().split("\n")) {
            var4.add(new ll1111II11lIlIlI1l1ll1l11II1.l1I1IlllIlI(-1.0, var8.trim()));
         }

         return new ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1(Collections.unmodifiableList(var4), false, var1, var2);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static final class II1Il11l111II11IIl {
      private final String I1l1Ill1IlllllI;
      private final String IIIll11I11lI1IIl1II1lllI1II1;
      private final String I1l1IIIl111Ill;
      private static final int __avt = 23070;

      public String title() {
         return this.I1l1Ill1IlllllI;
      }

      private II1Il11l111II11IIl(String var1, String var2, String var3) {
         this.I1l1Ill1IlllllI = var1;
         this.IIIll11I11lI1IIl1II1lllI1II1 = var2;
         this.I1l1IIIl111Ill = var3;
      }

      public String IIIIIlllIIlI1llIIIl11() {
         return this.IIIll11I11lI1IIl1II1lllI1II1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1l1Ill1IlllllI, this.IIIll11I11lI1IIl1II1lllI1II1, this.I1l1IIIl111Ill);
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "title=" + this.I1l1Ill1IlllllI + ", " + "artist=" + this.IIIll11I11lI1IIl1II1lllI1II1 + ", " + "key=" + this.I1l1IIIl111Ill + "]";
      }

      public String key() {
         return this.I1l1IIIl111Ill;
      }
   }

   public static final class IllI1l1l1 {
      private final List<ll1111II11lIlIlI1l1ll1l11II1.l1I1IlllIlI> l1I1I1II1Il1II1lllll1lI1II1l1;
      private final boolean I1IllII1IIl;
      private final boolean I1111llIIIl1I11lII;
      private final double Il1Il11IIIIlI11l1I;
      public static final ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1 ll1l1IllII = new ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1(List.of(), false, false, 0.0);
      public static final ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1 lIIlI1I1llllIlll11IlI11I = new ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1(
         List.of(), false, false, 0.0
      );
      private static final int __avt = __aetherealVaultGate();

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "lines=" + this.l1I1I1II1Il1II1lllll1lI1II1l1 + ", " + "synced=" + this.I1IllII1IIl + ", " + "instrumental=" + this.I1111llIIIl1I11lII + ", " + "duration=" + this.Il1Il11IIIIlI11l1I + "]";
      }

      public boolean llI11lIl1lIII11() {
         return this.I1IllII1IIl;
      }

      public int MojangApi(double var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         if (this.I1IllII1IIl && !this.l1I1I1II1Il1II1lllll1lI1II1l1.isEmpty()) {
            int var3 = -1;
            int var4 = 0;

            while (var4 < this.l1I1I1II1Il1II1lllll1lI1II1l1.size() && this.l1I1I1II1Il1II1lllll1lI1II1l1.get(var4).time() <= var1 + 0.15) {
               var3 = var4++;
            }

            return var3;
         } else {
            return -1;
         }
      }

      public IllI1l1l1(List<ll1111II11lIlIlI1l1ll1l11II1.l1I1IlllIlI> var1, boolean var2, boolean var3, double var4) {
         this.l1I1I1II1Il1II1lllll1lI1II1l1 = var1;
         this.I1IllII1IIl = var2;
         this.I1111llIIIl1I11lII = var3;
         this.Il1Il11IIIIlI11l1I = var4;
      }

      public boolean l1I1ll1llIIIIllIIllIl1I() {
         return this.I1111llIIIl1I11lII;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public double IlII1111lllIlllIlllII() {
         return this.Il1Il11IIIIlI11l1I;
      }

      public List<ll1111II11lIlIlI1l1ll1l11II1.l1I1IlllIlI> lines() {
         return this.l1I1I1II1Il1II1lllll1lI1II1l1;
      }
   }

   public static final class l1I1IlllIlI {
      private final double Il1llIlllIIl11l1IlI;
      private final String I11llIIllIIIl11l1I;
      private static final int __avt = 23070;

      public String text() {
         return this.I11llIIllIIIl11l1I;
      }

      public double time() {
         return this.Il1llIlllIIl11l1IlI;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Il1llIlllIIl11l1IlI, this.I11llIIllIIIl11l1I);
      }

      public l1I1IlllIlI(double var1, String var3) {
         this.Il1llIlllIIl11l1IlI = var1;
         this.I11llIIllIIIl11l1I = var3;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "time=" + this.Il1llIlllIIl11l1IlI + ", " + "text=" + this.I11llIIllIIIl11l1I + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
