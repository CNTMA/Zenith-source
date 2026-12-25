package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.runtime.ObjectMethods;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import javax.imageio.ImageIO;
import net.minecraft.util.Util;

public final class lIlI1I111IIlI11I1I1l {
   public static final String lll11I1l11lIII1 = ".zjs";
   private static final String lIl111l1l1I1II = ".origin.json";
   private static final long lI11Il1II1Ill111IIl1I1Il = 8388608L;
   private static final long IIl1111111I1l1llII1lI1 = 8388608L;
   private static final int IIl11IIIlI1lll11 = 256;
   private static final int ll1llIIII1lI11I11lI1 = 128;
   private static final Map<String, lIlI1I111IIlI11I1I1l.l1I1IlllIlI> lI11I1lIlI = new ConcurrentHashMap<>();
   private static final Map<Path, lIlI1I111IIlI11I1I1l.II1Il11l111II11IIl> llI1IlI1Ill11IIl1IIl1 = new ConcurrentHashMap<>();
   private static final long lI111lIIlIIl = 3000L;
   private static final String lllII11Il1l11I = ".package.json";
   private static final int __avt = __aetherealVaultGate();

   public static boolean IllI1l1l1(StoreManager.IllI1l1l1 var0) {
      return var0 != null && "script".equalsIgnoreCase(var0.kind()) && var0.fileName().toLowerCase(Locale.ROOT).endsWith(".zjs");
   }

   public static byte[] lIl1IllIII1lI(org.zenith.base.scripting.IllI1l1l1 var0) {
      Path var1 = var0.I11lII1l1l11IlIl1I1l1I1();
      if (var1 != null && Files.isRegularFile(var1)) {
         try {
            if (Files.size(var1) > 4194304L) {
               return null;
            }

            BufferedImage var2 = org.zenith.base.scripting.II1Il11l111II11IIl.l1I1IlllIlI(Files.readAllBytes(var1), 512);
            BufferedImage var3 = new BufferedImage(128, 128, 2);
            Graphics2D var4 = var3.createGraphics();
            var4.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            var4.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            int var5 = Math.min(var2.getWidth(), var2.getHeight());
            int var6 = (var2.getWidth() - var5) / 2;
            int var7 = (var2.getHeight() - var5) / 2;
            var4.drawImage(var2, 0, 0, 128, 128, var6, var7, var6 + var5, var7 + var5, null);
            var4.dispose();
            ByteArrayOutputStream var8 = new ByteArrayOutputStream();
            ImageIO.write(var3, "png", var8);
            return var8.toByteArray();
         } catch (Exception var9) {
            return null;
         }
      } else {
         return null;
      }
   }

   public static String CosmeticsAssets(org.zenith.base.scripting.IllI1l1l1 var0) {
      if (__avt == 23070) {
         StringBuilder var1 = new StringBuilder("zjs");
         II1Il11l111II11IIl(var1, "v", var0.IllIIlIl11llIIlIIl1(), 24);
         II1Il11l111II11IIl(var1, "a", var0.III1ll11Il(), 40);
         II1Il11l111II11IIl(var1, "c", var0.Il1IIlI11I() == -1 ? "" : Integer.toHexString(var0.Il1IIlI11I()), 8);
         II1Il11l111II11IIl(var1, "t", var0.lIll1l1II1I1Il11111lII(), 80);
         II1Il11l111II11IIl(var1, "tracers", var0.l111lI11I1(), 80);
         String var2 = var1.toString();
         return var2.length() > 250 ? var2.substring(0, 250) : var2;
      } else {
         throw new IllegalStateException();
      }
   }

   private static void II1Il11l111II11IIl(byte[] var0, Path var1) throws IOException {
      long var2 = 0L;
      int var4 = 0;
      Path var5 = var1.toAbsolutePath().normalize();

      try (ZipInputStream var6 = new ZipInputStream(new ByteArrayInputStream(var0))) {
         byte[] var8 = new byte[8192];

         ZipEntry var7;
         while ((var7 = var6.getNextEntry()) != null) {
            if (++var4 > 256) {
               throw new IOException("слишком много файлов в пакете");
            }

            String var9 = var7.getName().replace('\\', '/');
            if (var9.startsWith("/") || var9.contains("..") || var9.contains(":")) {
               throw new IOException("недопустимый путь: " + var9);
            }

            String var10 = var9.substring(var9.lastIndexOf(47) + 1);
            if (!var10.startsWith(".") && !var10.equals("storage.json")) {
               Path var11 = var5.resolve(var9).normalize();
               if (!var11.startsWith(var5)) {
                  throw new IOException("недопустимый путь: " + var9);
               }

               if (var7.isDirectory()) {
                  Files.createDirectories(var11);
               } else {
                  Files.createDirectories(var11.getParent());

                  int var13;
                  try (OutputStream var12 = Files.newOutputStream(var11)) {
                     while ((var13 = var6.read(var8)) > 0) {
                        var2 += var13;
                        if (var2 > 8388608L) {
                           throw new IOException("пакет слишком большой после распаковки");
                        }

                        var12.write(var8, 0, var13);
                     }
                  }
               }
            }
         }
      }
   }

   public static boolean II1Il11l111II11IIl(org.zenith.base.scripting.lIIl11l111lIIl1ll var0, StoreManager.IllI1l1l1 var1) {
      if (var0 == null) {
         return false;
      }

      lIlI1I111IIlI11I1I1l.IllI1l1l1 var2 = null;

      for (org.zenith.base.scripting.IllI1l1l1 var4 : var0.IIlIIll11ll1l11Il1l1I()) {
         lIlI1I111IIlI11I1I1l.IllI1l1l1 var5 = lIl11I1111lIll1lIll(var4);
         if (var5 != null && var5.llIllll1I1I11IIII1II11Il().equals(var1.llIllll1I1I11IIII1II11Il())) {
            var2 = var5;
         }
      }

      return var2 != null && !var2.mine() && !var2.lIIIlIIl1llI1IllI1l1().equals(var1.lIllIlIIlIlIl1I());
   }

   private static void II1Il11l111II11IIl(Path var0, List<String> var1) throws IOException {
      JsonArray var2 = new JsonArray();
      var1.forEach(var2::add);
      Files.writeString(var0.resolve(".package.json"), var2.toString(), StandardCharsets.UTF_8);
   }

   public static lIlI1I111IIlI11I1I1l.l1I1IlllIlI l1I1IlllIlI(StoreManager.IllI1l1l1 var0) {
      String var1 = var0 == null ? null : var0.server();
      if (var1 != null && var1.startsWith("zjs")) {
         lIlI1I111IIlI11I1I1l.l1I1IlllIlI var2 = lI11I1lIlI.get(var1);
         if (var2 != null) {
            return var2;
         }

         lIlI1I111IIlI11I1I1l.l1I1IlllIlI var3 = I11IIll1llI1lI11Il1IllI1(var1);
         if (lI11I1lIlI.size() > 512) {
            lI11I1lIlI.clear();
         }

         lI11I1lIlI.put(var1, var3);
         return var3;
      } else {
         return lIlI1I111IIlI11I1I1l.l1I1IlllIlI.lIII1I111llIllIl1l1llI;
      }
   }

   public static lIlI1I111IIlI11I1I1l.IllI1l1l1 II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0) {
      return null;
   }

   public static Map<UUID, org.zenith.base.scripting.IllI1l1l1> IllI1l1l1(org.zenith.base.scripting.lIIl11l111lIIl1ll var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      if (var0 == null) {
         return var1;
      }

      for (org.zenith.base.scripting.IllI1l1l1 var3 : var0.IIlIIll11ll1l11Il1l1I()) {
         lIlI1I111IIlI11I1I1l.IllI1l1l1 var4 = lIl11I1111lIll1lIll(var3);
         if (var4 != null) {
            var1.put(var4.llIllll1I1I11IIII1II11Il(), var3);
         }
      }

      return var1;
   }

   public static void II1Il11l111II11IIl(Path var0, StoreManager.IllI1l1l1 var1, boolean var2) throws IOException {
      JsonObject var3 = new JsonObject();
      var3.addProperty("id", var1.llIllll1I1I11IIII1II11Il().toString());
      var3.addProperty("version", var1.lI11lIlllIIlIIl1IlIll1II1());
      var3.addProperty("sha", var1.lIllIlIIlIlIl1I());
      var3.addProperty("name", var1.name());
      var3.addProperty("owner", var1.I11llllI1I1lII1Ill1());
      var3.addProperty("mine", var2);
      var3.addProperty("installedAt", System.currentTimeMillis());
      Files.writeString(var0.resolve(".origin.json"), var3.toString(), StandardCharsets.UTF_8);
      llI1IlI1Ill11IIl1IIl1.remove(var0);
   }

   private lIlI1I111IIlI11I1I1l() {
   }

   private static void I1II1Il1I1ll11Il1I1llI11(Path var0) {
      if (Files.exists(var0)) {
         try (Stream var1 = Files.walk(var0)) {
            for (Path var3 : var1.sorted(Comparator.reverseOrder()).toList()) {
               Files.deleteIfExists(var3);
            }
         } catch (IOException var6) {
         }
      }
   }

   private static void II1Il11l111II11IIl(StringBuilder var0, String var1, String var2, int var3) {
      if (__avt == 23070) {
         if (var2 != null && !var2.isBlank()) {
            String var4 = var2.strip();
            if (var4.length() > var3) {
               var4 = var4.substring(0, var3);
            }

            var0.append('|').append(var1).append('=').append(URLEncoder.encode(var4, StandardCharsets.UTF_8));
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static lIlI1I111IIlI11I1I1l.l1I1IlllIlI I11IIll1llI1lI11Il1IllI1(String var0) {
      LinkedHashMap var1 = new LinkedHashMap();

      for (String var5 : var0.split("\\|")) {
         int var6 = var5.indexOf(61);
         if (var6 > 0) {
            try {
               var1.put(var5.substring(0, var6), URLDecoder.decode(var5.substring(var6 + 1), StandardCharsets.UTF_8));
            } catch (IllegalArgumentException var9) {
            }
         }
      }

      ArrayList var10 = new ArrayList();

      for (String var15 : var1.getOrDefault("t", "").split(",")) {
         if (!var15.isBlank()) {
            var10.add(var15.strip());
         }
      }

      int var12 = -1;

      try {
         if (var1.containsKey("c")) {
            var12 = (int)Long.parseLong((String)var1.get("c"), 16);
         }
      } catch (NumberFormatException var8) {
      }

      return new lIlI1I111IIlI11I1I1l.l1I1IlllIlI(var1.getOrDefault("v", ""), List.copyOf(var10), var12, var1.getOrDefault("a", ""), var1.getOrDefault("tracers", ""));
   }

   private static Set<String> Il1II11Ill1Il11l1llIl11lIIIIl(Path var0) {
      Path var1 = var0.resolve(".package.json");
      if (!Files.isRegularFile(var1)) {
         return null;
      }

      try {
         HashSet var2 = new HashSet();

         for (JsonElement var4 : JsonParser.parseString(Files.readString(var1, StandardCharsets.UTF_8)).getAsJsonArray()) {
            var2.add(var4.getAsString());
         }

         return var2;
      } catch (Exception var5) {
         return null;
      }
   }

   public static void lll11lIl1IlllI11lIlI1IlIlIIIIl(org.zenith.base.scripting.IllI1l1l1 var0) {
      if (var0 != null && var0.l1I1l1lIlIl1l1IlI1l11l() != null) {
         try {
            Files.deleteIfExists(var0.l1I1l1lIlIl1l1IlI1l11l().resolve(".origin.json"));
            llI1IlI1Ill11IIl1IIl1.remove(var0.l1I1l1lIlIl1l1IlI1l11l());
         } catch (IOException var2) {
         }
      }
   }

   public static org.zenith.base.scripting.IllI1l1l1 II1Il11l111II11IIl(
      org.zenith.base.scripting.lIIl11l111lIIl1ll var0, StoreManager.IllI1l1l1 var1, byte[] var2
   ) throws IOException {
      if (!IllI1l1l1(var1)) {
         throw new IOException("это скрипт старого формата");
      }

      org.zenith.base.scripting.IllI1l1l1 var3 = II1Il11l111II11IIl(var0, var1.llIllll1I1I11IIII1II11Il());
      Path var4 = var0.IlI1I1l1l1llIl1l1l1l1ll();
      Path var5 = var4.resolve(".incoming-" + UUID.randomUUID().toString().substring(0, 8));
      Files.createDirectories(var5);

      try {
         II1Il11l111II11IIl(var2, var5);
         if (!Files.isRegularFile(var5.resolve("main.deathMinutes")) && !Files.isRegularFile(var5.resolve("src").resolve("main.deathMinutes"))) {
            throw new IOException("в пакете нет main.deathMinutes");
         }

         Path var6;
         if (var3 != null && var3.l1I1l1lIlIl1l1IlI1l11l() != null) {
            var6 = var3.l1I1l1lIlIl1l1IlI1l11l();
            Set var30 = Il1II11Ill1Il11l1llIl11lIIIIl(var6);

            try (Stream var32 = Files.walk(var6)) {
               for (Path var10 : var32.sorted(Comparator.reverseOrder()).toList()) {
                  if (!var10.equals(var6)) {
                     String var11 = var10.getFileName().toString();
                     if (!var11.equals("storage.json") && !var11.startsWith(".")) {
                        if (Files.isDirectory(var10)) {
                           label235:
                           try (Stream var12 = Files.list(var10)) {
                              if (!var12.findAny().isPresent()) {
                                 break label235;
                              }
                              continue;
                           }

                           Files.deleteIfExists(var10);
                        } else {
                           String var40 = var6.relativize(var10).toString().replace('\\', '/');
                           boolean var13 = var30 != null ? var30.contains(var40) : var40.toLowerCase(Locale.ROOT).endsWith(".deathMinutes") || var40.startsWith("lang/");
                           if (var13) {
                              Files.deleteIfExists(var10);
                           }
                        }
                     }
                  }
               }
            }
         } else {
            String var7 = org.zenith.base.scripting.lIIl11l111lIIl1ll.I1lIII1I1l1I(var1.name().isBlank() ? "script" : var1.name());
            String var8 = var7;

            for (int var9 = 2; var0.I1lIIl1Il1lIll1lIl1l11lIlI(var8) != null || Files.exists(var4.resolve(var8)); var9++) {
               var8 = var7 + "_" + var9;
            }

            var6 = var4.resolve(var8);
            Files.createDirectories(var6);
         }

         ArrayList var31 = new ArrayList();

         try (Stream var33 = Files.walk(var5)) {
            for (Path var38 : var33.sorted().toList()) {
               if (!var38.equals(var5)) {
                  Path var39 = var6.resolve(var5.relativize(var38).toString());
                  if (Files.isDirectory(var38)) {
                     Files.createDirectories(var39);
                  } else {
                     Files.move(var38, var39, StandardCopyOption.REPLACE_EXISTING);
                     var31.add(var5.relativize(var38).toString().replace('\\', '/'));
                  }
               }
            }
         }

         II1Il11l111II11IIl(var6, var31);
         II1Il11l111II11IIl(var6, var1, var1.mine_R1());
         var0.lIlIIIl1Il1l1l();

         for (org.zenith.base.scripting.IllI1l1l1 var37 : var0.IIlIIll11ll1l11Il1l1I()) {
            if (var6.equals(var37.l1I1l1lIlIl1l1IlI1l11l())) {
               return var37;
            }
         }

         return null;
      } finally {
         I1II1Il1I1ll11Il1I1llI11(var5);
      }
   }

   public static byte[] Ill1lI1III11I111IlIIl(org.zenith.base.scripting.IllI1l1l1 var0) throws IOException {
      ArrayList var1 = new ArrayList();
      Path var2;
      if (var0.l1I1l1lIlIl1l1IlI1l11l() == null) {
         var2 = null;
         var1.add(var0.I1lllI11lI1I11Il1Il11I11());
      } else {
         var2 = var0.l1I1l1lIlIl1l1IlI1l11l();

         try (Stream var3 = Files.walk(var2, 6)) {
            var3.filter(var0x -> Files.isRegularFile(var0x)).filter(var0x -> {
               String var1x = var0x.getFileName().toString();
               return !var1x.startsWith(".") && !var1x.equals("storage.json") && !var1x.endsWith(".tmp");
            }).sorted().forEach(var1::add);
         }
      }

      if (var1.size() > 256) {
         throw new IOException("слишком много файлов: " + var1.size());
      }

      ByteArrayOutputStream var12 = new ByteArrayOutputStream();
      ZipOutputStream var4 = new ZipOutputStream(var12);

      try {
         for (Path var6 : var1) {
            String var7 = var2 == null ? "main.deathMinutes" : var2.relativize(var6).toString().replace('\\', '/');
            var4.putNextEntry(new ZipEntry(var7));
            Files.copy(var6, var4);
            var4.closeEntry();
         }
      } catch (Throwable var11) {
         try {
            var4.close();
         } catch (Throwable var8) {
            var11.addSuppressed(var8);
         }

         throw var11;
      }

      var4.close();
      if (var12.size() > 8388608L) {
         throw new IOException("скрипт больше 8 МБ");
      } else {
         return var12.toByteArray();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static lIlI1I111IIlI11I1I1l.IllI1l1l1 lIl11I1111lIll1lIll(org.zenith.base.scripting.IllI1l1l1 var0) {
      if (var0 != null && var0.l1I1l1lIlIl1l1IlI1l11l() != null) {
         Path var1 = var0.l1I1l1lIlIl1l1IlI1l11l();
         long var2 = System.currentTimeMillis();
         lIlI1I111IIlI11I1I1l.II1Il11l111II11IIl var4 = llI1IlI1Ill11IIl1IIl1.get(var1);
         if (var4 != null && var2 - var4.checkedAt() < 3000L) {
            return var4.Il1ll11l1Il1IIl11II1I1();
         } else {
            Path var5 = var1.resolve(".origin.json");
            long var6 = var5.toFile().lastModified();
            if (var4 != null && var4.modified() == var6) {
               llI1IlI1Ill11IIl1IIl1.put(var1, new lIlI1I111IIlI11I1I1l.II1Il11l111II11IIl(var2, var6, var4.Il1ll11l1Il1IIl11II1I1()));
               return var4.Il1ll11l1Il1IIl11II1I1();
            } else {
               lIlI1I111IIlI11I1I1l.IllI1l1l1 var8 = l11Il1Il1IIl(var5);
               llI1IlI1Ill11IIl1IIl1.put(var1, new lIlI1I111IIlI11I1I1l.II1Il11l111II11IIl(var2, var6, var8));
               return var8;
            }
         }
      } else {
         return null;
      }
   }

   public static void uninstall(org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1) throws IOException {
      var0.IIl1IlII1III1IIl1IIl(var1);
   }

   public static CompletableFuture<StoreManager.IllI1l1l1> II1Il11l111II11IIl(
      StoreManager var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, org.zenith.base.scripting.IllI1l1l1 var2, String var3
   ) {
      if (var2.l1I1l1lIlIl1l1IlI1l11l() == null) {
         return CompletableFuture.failedFuture(new IOException("сначала переведите скрипт в папку: одиночные .deathMinutes не публикуются"));
      }

      lIlI1I111IIlI11I1I1l.IllI1l1l1 var4 = lIl11I1111lIll1lIll(var2);
      UUID var5 = var4 != null && var4.mine() ? var4.llIllll1I1I11IIII1II11Il() : null;
      long var6 = var5 == null ? 0L : var4.lI11lIlllIIlIIl1IlIll1II1();
      String var8 = var2.PreRenderTickEvent();
      String var9 = var2.getId() + ".zjs";
      String var10 = var2.getDescription();
      String var11 = CosmeticsAssets(var2);
      return CompletableFuture.<byte[][]>supplyAsync(() -> {
            try {
               return new byte[][]{Ill1lI1III11I111IlIIl(var2), lIl1IllIII1lI(var2)};
            } catch (IOException var2x) {
               throw new CompletionException(var2x);
            }
         }, Util.getIoWorkerExecutor())
         .thenCompose(
            var10x -> var0.II1Il11l111II11IIl("script", var8, var9, var10, var3, var10x[0], var5, var6, var11)
               .thenCompose(
                  var3xx -> {
                     byte[] var4xx = var10x[1];

                     try {
                        II1Il11l111II11IIl(var2.l1I1l1lIlIl1l1IlI1l11l(), var3xx, true);
                     } catch (IOException var6xx) {
                     }

                     if (var4xx != null) {
                        return var0.II1Il11l111II11IIl(var3xx.llIllll1I1I11IIII1II11Il(), var4xx).exceptionally(var1xxx -> var3xx);
                     } else {
                        return var3xx.hasPreview()
                           ? var0.I1lIIII1III1lIlIl1l(var3xx.llIllll1I1I11IIII1II11Il()).exceptionally(var1xxx -> var3xx)
                           : CompletableFuture.completedFuture(var3xx);
                     }
                  }
               )
         );
   }

   public static org.zenith.base.scripting.IllI1l1l1 II1Il11l111II11IIl(org.zenith.base.scripting.lIIl11l111lIIl1ll var0, UUID var1) {
      if (var0 == null) {
         return null;
      }

      org.zenith.base.scripting.IllI1l1l1 var2 = null;

      for (org.zenith.base.scripting.IllI1l1l1 var4 : var0.IIlIIll11ll1l11Il1l1I()) {
         lIlI1I111IIlI11I1I1l.IllI1l1l1 var5 = lIl11I1111lIll1lIll(var4);
         if (var5 != null && var5.llIllll1I1I11IIII1II11Il().equals(var1)) {
            var2 = var4;
         }
      }

      return var2;
   }

   private static lIlI1I111IIlI11I1I1l.IllI1l1l1 l11Il1Il1IIl(Path var0) {
      if (!Files.isRegularFile(var0)) {
         return null;
      }

      try {
         JsonObject var1 = JsonParser.parseString(Files.readString(var0, StandardCharsets.UTF_8)).getAsJsonObject();
         return new lIlI1I111IIlI11I1I1l.IllI1l1l1(
            UUID.fromString(var1.get("id").getAsString()),
            var1.has("version") ? var1.get("version").getAsLong() : 1L,
            var1.has("sha") ? var1.get("sha").getAsString() : "",
            var1.has("name") ? var1.get("name").getAsString() : "",
            var1.has("owner") ? var1.get("owner").getAsString() : "",
            var1.has("mine") && var1.get("mine").getAsBoolean(),
            var1.has("installedAt") ? var1.get("installedAt").getAsLong() : 0L
         );
      } catch (Exception var2) {
         return null;
      }
   }

   public static final class II1Il11l111II11IIl {
      private final long l111I1lIllIl1l1lllIll1IIlll;
      private final long I11lI1111lllII1ll1l1ll11111lll;
      private final lIlI1I111IIlI11I1I1l.IllI1l1l1 IIlIIl1llllI;
      private static final int __avt = 23070;

      public final Object toString(BiFunction var1, Object[] var2) {
         return null;
      }

      private II1Il11l111II11IIl(long var1, long var3, lIlI1I111IIlI11I1I1l.IllI1l1l1 var5) {
         this.l111I1lIllIl1l1lllIll1IIlll = var1;
         this.I11lI1111lllII1ll1l1ll11111lll = var3;
         this.IIlIIl1llllI = var5;
      }

      public long checkedAt() {
         return this.l111I1lIllIl1l1lllIll1IIlll;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l111I1lIllIl1l1lllIll1IIlll, this.I11lI1111lllII1ll1l1ll11111lll, this.IIlIIl1llllI);
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "checkedAt=" + this.l111I1lIllIl1l1lllIll1IIlll + ", " + "modified=" + this.I11lI1111lllII1ll1l1ll11111lll + ", " + "origin=" + this.IIlIIl1llllI + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long modified() {
         return this.I11lI1111lllII1ll1l1ll11111lll;
      }

      public lIlI1I111IIlI11I1I1l.IllI1l1l1 Il1ll11l1Il1IIl11II1I1() {
         return this.IIlIIl1llllI;
      }
   }

   public static final class IllI1l1l1 {
      private final UUID lII1111I1Il111l1;
      private final long lIl11lllll11Ill1l1;
      private final String IlIIl1IlllIII11Il1I;
      private final String I1l1l111111l1IIlll1;
      private final String Il1l11lI1ll1llI1lll1lII1I1Il;
      private final boolean lIIIl1IIIIl;
      private final long IIIlll1Ill1;
      private static final int __avt = 23070;

      public long I11Il1Il11IllI1I1lIl1II1l1I1() {
         return this.IIIlll1Ill1;
      }

      public String I1lllI11l1111lIl111ll() {
         return this.Il1l11lI1ll1llI1lll1lII1I1Il;
      }

      public boolean mine() {
         return this.lIIIl1IIIIl;
      }

      public String lIIIlIIl1llI1IllI1l1() {
         return this.IlIIl1IlllIII11Il1I;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lII1111I1Il111l1, this.lIl11lllll11Ill1l1, this.IlIIl1IlllIII11Il1I, this.I1l1l111111l1IIlll1, this.Il1l11lI1ll1llI1lll1lII1I1Il, this.lIIIl1IIIIl, this.IIIlll1Ill1);
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "id=" + this.lII1111I1Il111l1 + ", " + "version=" + this.lIl11lllll11Ill1l1 + ", " + "sha=" + this.IlIIl1IlllIII11Il1I + ", " + "name=" + this.I1l1l111111l1IIlll1 + ", " + "owner=" + this.Il1l11lI1ll1llI1lll1lII1I1Il + ", " + "mine=" + this.lIIIl1IIIIl + ", " + "installedAt=" + this.IIIlll1Ill1 + "]";
      }

      public UUID llIllll1I1I11IIII1II11Il() {
         return this.lII1111I1Il111l1;
      }

      public long lI11lIlllIIlIIl1IlIll1II1() {
         return this.lIl11lllll11Ill1l1;
      }

      public IllI1l1l1(UUID var1, long var2, String var4, String var5, String var6, boolean var7, long var8) {
         this.lII1111I1Il111l1 = var1;
         this.lIl11lllll11Ill1l1 = var2;
         this.IlIIl1IlllIII11Il1I = var4;
         this.I1l1l111111l1IIlll1 = var5;
         this.Il1l11lI1ll1llI1lll1lII1I1Il = var6;
         this.lIIIl1IIIIl = var7;
         this.IIIlll1Ill1 = var8;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String name() {
         return this.I1l1l111111l1IIlll1;
      }
   }

   public static final class l1I1IlllIlI {
      private final String lIIl1I1lI1llII11l1111I1III1I;
      private final List<String> lIlIllIl1l1ll1IIl1I;
      private final int II1l1lIIIllll1I11lI;
      private final String l1llII11Il1II11III1lll1I;
      private final String lIll1lllllI;
      public static final lIlI1I111IIlI11I1I1l.l1I1IlllIlI lIII1I111llIllIl1l1llI = new lIlI1I111IIlI11I1I1l.l1I1IlllIlI("", List.of(), -1, "", "");
      private static final int __avt = __aetherealVaultGate();

      public int color() {
         return this.II1l1lIIIllll1I11lI;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String version() {
         return this.lIIl1I1lI1llII11l1111I1III1I;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "version=" + this.lIIl1I1lI1llII11l1111I1III1I + ", " + "tags=" + this.lIlIllIl1l1ll1IIl1I + ", " + "color=" + this.II1l1lIIIllll1I11lI + ", " + "author=" + this.l1llII11Il1II11III1lll1I + ", " + "link=" + this.lIll1lllllI + "]";
      }

      public String author() {
         return this.l1llII11Il1II11III1lll1I;
      }

      public List<String> GroupSetting() {
         return this.lIlIllIl1l1ll1IIl1I;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lIIl1I1lI1llII11l1111I1III1I, this.lIlIllIl1l1ll1IIl1I, this.II1l1lIIIllll1I11lI, this.l1llII11Il1II11III1lll1I, this.lIll1lllllI);
      }

      public String II111lIIll1Ill1IlI1() {
         return this.lIll1lllllI;
      }

      public l1I1IlllIlI(String var1, List<String> var2, int var3, String var4, String var5) {
         this.lIIl1I1lI1llII11l1111I1III1I = var1;
         this.lIlIllIl1l1ll1IIl1I = var2;
         this.II1l1lIIIllll1I11lI = var3;
         this.l1llII11Il1II11III1lll1I = var4;
         this.lIll1lllllI = var5;
      }
   }
}
