package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class IIIl1lIl1I1111llIlI1IIlIlI {
   private static final Logger IlIlIIl1ll11 = LoggerFactory.getLogger("Zenith/Cosmetics");
   private static final String I1I1l11111llI111IIlI = "index.json";
   private static final String II1IIlII1Il1l1I = "/cosmetics/index.json";
   private static final String ll11I1I1I111l = "/cosmetics/blobs/";
   private static final String l11lllII1ll1IIlllIlI1IlI = ".model";
   private static final String llllI111I111I1III11l = "/cosmetics/overrides.json";
   private static final String I111111II11l = "/cosmetics/overrides";
   private static final Duration lI11l1III11lll = Duration.ofSeconds(10L);
   private static final Duration Ill11IllI1 = Duration.ofSeconds(30L);
   private static final Duration II11l1IIll1I1lII1lIll1l = Duration.ofSeconds(60L);
   private final Path l1ll1II111lI;
   private final Path llI1ll1l1l11lIIlIlI111;
   private final Supplier<List<String>> I111l1Il11l1l;
   private volatile String IlIlIll111;
   private volatile HttpClient l1lI1l1llll11ll1IlIIl;
   private volatile String lastError = "";
   private volatile boolean ll1l1IIlIII1111;
   private static final int l1I1l1I11I1lIll1l1l1I1Il1 = 3;
   private static final long IIIll1llIlI1Il1Il1IIlII1 = 1500L;
   private static final int __avt = __aetherealVaultGate();

   public byte[] lll1lI1I1l1l() {
      try {
         return this.II1Il11l111II11IIl("/cosmetics/overrides.json", Ill11IllI1);
      } catch (IOException var2) {
         IlIlIIl1ll11.debug("Косметика: общей подгонки на узле нет ({})", var2.getMessage());
         return null;
      }
   }

   private String I1llIIIll1Il1l1lIlII1lIIl(String var1) {
      List var2 = this.lII1lllIlllIllII();
      return var2.isEmpty() ? var1 : (String)var2.get(0) + var1;
   }

   private Path I1llllIIIIllIl() {
      if (__avt == 23070) {
         if (this.llI1ll1l1l11lIIlIlI111 == null) {
            return null;
         }

         Path var1 = this.llI1ll1l1l11lIIlIlI111.resolve("index.json");
         return Files.isRegularFile(var1) ? var1 : null;
      } else {
         throw new IllegalStateException();
      }
   }

   public List<I1II1Il1I1ll11Il1I1llI11> lI11l1IIl1II11l11lI11() {
      if (__avt == 23070) {
         Path var1 = this.I1llllIIIIllIl();
         if (var1 != null) {
            List var2 = lIIIlI1III1(I1I1lI111lII1(var1));
            if (!var2.isEmpty()) {
               this.lastError = "";
               IlIlIIl1ll11.info("Косметика: каталог из локального пака {} ({} элементов)", var1, var2.size());
               return var2;
            }

            IlIlIIl1ll11.warn("Косметика: локальный каталог {} пуст или битый — идём на узел", var1);
         }

         Path var7 = this.l1ll1II111lI.resolve("index.json");
         boolean var3 = Files.isRegularFile(var7);
         if (var3 && !this.ll1l1IIlIII1111) {
            List var4 = lIIIlI1III1(I1I1lI111lII1(var7));
            if (!var4.isEmpty()) {
               return var4;
            }

            IlIlIIl1ll11.warn("Косметика: кеш каталога пуст или битый — перечитываем с узла");
         }

         byte[] var8 = this.IllI1l1l1("/cosmetics/index.json", Ill11IllI1);
         List var5 = lIIIlI1III1(var8);
         if (!var5.isEmpty()) {
            this.ll1l1IIlIII1111 = false;
            l1I1IlllIlI(var7, var8);
            return var5;
         }

         if (var3) {
            List var6 = lIIIlI1III1(I1I1lI111lII1(var7));
            if (!var6.isEmpty()) {
               IlIlIIl1ll11.info("Косметика: узел недоступен, каталог из кеша ({} элементов)", var6.size());
               return var6;
            }
         }

         IlIlIIl1ll11.warn("Косметика: каталог недоступен — ни сети, ни кеша");
         return List.of();
      } else {
         throw new IllegalStateException();
      }
   }

   private static void l1I1IlllIlI(Path var0, byte[] var1) {
      if (var1 != null) {
         try {
            Files.createDirectories(var0.getParent());
            Path var2 = var0.resolveSibling(var0.getFileName() + ".tmp");
            Files.write(var2, var1);
            Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
         } catch (IOException var3) {
            IlIlIIl1ll11.warn("Косметика: не записать кеш {}", var0, var3);
         }
      }
   }

   private byte[] l1I1IlllIlI(String var1, Duration var2) throws IOException {
      HttpRequest var3;
      try {
         var3 = HttpRequest.newBuilder(URI.create(var1)).timeout(var2).header("User-Agent", "ZenithDLC").GET().build();
      } catch (RuntimeException var6) {
         throw new IOException("неверный адрес " + var1, var6);
      }

      try {
         HttpResponse var4 = this.lI1I11Ill1l().send(var3, BodyHandlers.ofByteArray());
         if (var4.statusCode() != 200) {
            throw new IOException("узел ответил " + var4.statusCode() + " на " + var1);
         } else {
            return (byte[])var4.body();
         }
      } catch (InterruptedException var5) {
         Thread.currentThread().interrupt();
         throw new IOException("загрузка прервана", var5);
      }
   }

   public String lIll1l1lllIlIlIl1I() {
      return this.lastError;
   }

   private static byte[] I1I1lI111lII1(Path var0) {
      try {
         return Files.readAllBytes(var0);
      } catch (IOException var2) {
         IlIlIIl1ll11.warn("Косметика: не читается {}", var0, var2);
         return null;
      }
   }

   public Path lIIlIlll1IlIl1() {
      return this.l1ll1II111lI;
   }

   private static void II1Il11l111II11IIl(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var3) {
         Thread.currentThread().interrupt();
      }
   }

   private static boolean IllI1l1l1(byte[] var0, String var1) {
      return var1 != null && !var1.isBlank() ? Ill111IlI11l(var0).equalsIgnoreCase(var1) : true;
   }

   private List<String> lII1lllIlllIllII() {
      List var1 = this.I111l1Il11l1l.get();
      ArrayList var2 = new ArrayList();
      if (var1 != null) {
         for (String var4 : var1) {
            if (var4 != null && !var4.isBlank()) {
               String var5 = var4.strip();

               while (var5.endsWith("/")) {
                  var5 = var5.substring(0, var5.length() - 1);
               }

               if (!var2.contains(var5)) {
                  var2.add(var5);
               }
            }
         }
      }

      return NetRegionManager.II1Il11l111II11IIl(var2, this.IlIlIll111);
   }

   public IIIl1lIl1I1111llIlI1IIlIlI(Path var1, Supplier<List<String>> var2) {
      this.l1ll1II111lI = var1;
      this.I111l1Il11l1l = var2;
      this.llI1ll1l1l11lIIlIlI111 = var1.getParent() == null ? null : var1.getParent().resolve("pack");
   }

   private static List<I1II1Il1I1ll11Il1I1llI11> lIIIlI1III1(byte[] var0) {
      if (var0 != null && var0.length != 0) {
         try {
            JsonObject var1 = JsonParser.parseString(new String(var0, StandardCharsets.UTF_8)).getAsJsonObject();
            if (var1.has("items") && var1.get("items").isJsonArray()) {
               JsonArray var2 = var1.getAsJsonArray("items");
               ArrayList var3 = new ArrayList(var2.size());

               for (JsonElement var5 : var2) {
                  if (var5.isJsonObject()) {
                     I1II1Il1I1ll11Il1I1llI11 var6 = I1II1Il1I1ll11Il1I1llI11.lIl1IllIII1lI(var5.getAsJsonObject());
                     if (var6 != null) {
                        var3.add(var6);
                     }
                  }
               }

               return var3;
            } else {
               return List.of();
            }
         } catch (RuntimeException var7) {
            IlIlIIl1ll11.warn("Косметика: каталог не разобрался: {}", var7.toString());
            return List.of();
         }
      } else {
         return List.of();
      }
   }

   private byte[] IllI1l1l1(String var1, Duration var2) {
      try {
         byte[] var3 = this.II1Il11l111II11IIl(var1, var2);
         this.lastError = "";
         return var3;
      } catch (IOException var5) {
         String var4 = this.I1llIIIll1Il1l1lIlII1lIIl(var1);
         this.lastError = var4 + " — " + var5.getMessage();
         IlIlIIl1ll11.info("Косметика: {} недоступен ({})", var4, var5.getMessage());
         return null;
      }
   }

   public void Il111IllIIlIIIIIlIIl1Il() {
      this.ll1l1IIlIII1111 = true;
   }

   private HttpClient lI1I11Ill1l() {
      HttpClient var1 = this.l1lI1l1llll11ll1IlIIl;
      if (var1 == null) {
         var1 = llIlI1I1Il1I.II1Il11l111II11IIl(lI11l1III11lll, Redirect.NORMAL);
         this.l1lI1l1llll11ll1IlIIl = var1;
      }

      return var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static String l1I1IlllIlI(String var0) {
      return null;
   }

   public String l1I1IlllIlI(byte[] var1, String var2) {
      String var3 = this.I1llIIIll1Il1l1lIlII1lIIl("/cosmetics/overrides");

      for (int var4 = 1; var4 <= 3; var4++) {
         try {
            HttpRequest var5 = HttpRequest.newBuilder(URI.create(var3))
               .timeout(Ill11IllI1)
               .header("User-Agent", "ZenithDLC")
               .header("Content-Type", "application/json; charset=utf-8")
               .header("freeLookClip-Zenith-Secret", var2 == null ? "" : var2)
               .POST(BodyPublishers.ofByteArray(var1))
               .build();
            HttpResponse var6 = this.lI1I11Ill1l().send(var5, BodyHandlers.ofString());
            if (var6.statusCode() == 200) {
               this.lastError = "";
               return (String)var6.body();
            }

            this.lastError = var3 + " — узел ответил " + var6.statusCode();
            IlIlIIl1ll11.warn("Косметика: публикация подгонки — {} {}", var6.statusCode(), var6.body());
            return null;
         } catch (InterruptedException var7) {
            Thread.currentThread().interrupt();
            this.lastError = "публикация прервана";
            return null;
         } catch (IOException | RuntimeException var8) {
            this.lastError = var3 + " — " + var8.getMessage();
            if (var4 >= 3) {
               IlIlIIl1ll11.warn("Косметика: публикация подгонки не дошла после {} попыток: {}", var4, var8.toString());
               return null;
            }

            IlIlIIl1ll11.warn("Косметика: публикация подгонки — попытка {} не дошла: {}", var4, var8.toString());
            II1Il11l111II11IIl(1500L * var4);
         }
      }

      return null;
   }

   public boolean II1Il11l111II11IIl(I1II1Il1I1ll11Il1I1llI11 var1) {
      return Files.isRegularFile(this.MojangApi(var1));
   }

   private Path MojangApi(I1II1Il1I1ll11Il1I1llI11 var1) {
      return this.l1ll1II111lI.resolve(var1.IIlIlIIIIlIII11lllI1IllIll1lII() + ".model");
   }

   public long l1lIII1l1I() {
      long var1 = 0L;

      try (Stream var3 = Files.list(this.l1ll1II111lI)) {
         for (Path var5 : var3.toList()) {
            var1 += Files.size(var5);
         }
      } catch (IOException | RuntimeException var8) {
      }

      return var1;
   }

   private static String Ill111IlI11l(byte[] var0) {
      try {
         byte[] var1 = MessageDigest.getInstance("SHA-256").digest(var0);
         StringBuilder var2 = new StringBuilder(var1.length * 2);

         for (byte var6 : var1) {
            var2.append(Character.forDigit(var6 >> 4 & 15, 16));
            var2.append(Character.forDigit(var6 & 15, 16));
         }

         return var2.toString();
      } catch (NoSuchAlgorithmException var7) {
         throw new IllegalStateException("SHA-256 недоступен", var7);
      }
   }

   public byte[] I1lIIII1III1lIlIl1l(I1II1Il1I1ll11Il1I1llI11 var1) throws IOException {
      if (this.llI1ll1l1l11lIIlIlI111 != null) {
         Path var2 = this.llI1ll1l1l11lIIlIlI111.resolve("blobs").resolve(var1.IIlIlIIIIlIII11lllI1IllIll1lII() + ".model");
         if (Files.isRegularFile(var2)) {
            byte[] var3 = Files.readAllBytes(var2);
            if (IllI1l1l1(var3, var1.IIlIlIIIIlIII11lllI1IllIll1lII())) {
               return var3;
            }

            IlIlIIl1ll11.warn("Косметика: {} в локальном паке не совпал с хешем — качаем с узла", var1.IIlIlIIIIlIII11lllI1IllIll1lII());
         }
      }

      Path var4 = this.MojangApi(var1);
      if (Files.isRegularFile(var4)) {
         byte[] var5 = Files.readAllBytes(var4);
         if (IllI1l1l1(var5, var1.IIlIlIIIIlIII11lllI1IllIll1lII())) {
            return var5;
         }

         IlIlIIl1ll11.warn("Косметика: {} в кеше битый — перекачиваем", var1.IIlIlIIIIlIII11lllI1IllIll1lII());
         Files.deleteIfExists(var4);
      }

      byte[] var6 = this.II1Il11l111II11IIl("/cosmetics/blobs/" + var1.IIlIlIIIIlIII11lllI1IllIll1lII() + ".model", II11l1IIll1I1lII1lIll1l);
      if (!IllI1l1l1(var6, var1.IIlIlIIIIlIII11lllI1IllIll1lII())) {
         throw new IOException("хеш скачанной модели не совпал: " + var1.IIlIlIIIIlIII11lllI1IllIll1lII());
      }

      l1I1IlllIlI(var4, var6);
      return var6;
   }

   private byte[] II1Il11l111II11IIl(String var1, Duration var2) throws IOException {
      List var3 = this.lII1lllIlllIllII();
      if (var3.isEmpty()) {
         return this.l1I1IlllIlI(var1, var2);
      }

      IOException var4 = null;

      for (String var6 : var3) {
         try {
            byte[] var7 = this.l1I1IlllIlI(var6 + var1, var2);
            this.IlIlIll111 = var6;
            return var7;
         } catch (IOException var8) {
            if (Thread.currentThread().isInterrupted()) {
               throw var8;
            }

            var4 = var8;
         }
      }

      throw var4;
   }

   public long lI1l1l1Il11I1ll() {
      long var1 = 0L;

      try (Stream var3 = Files.list(this.l1ll1II111lI)) {
         for (Path var5 : var3.toList()) {
            long var6 = Files.size(var5);
            if (Files.deleteIfExists(var5)) {
               var1 += var6;
            }
         }
      } catch (IOException | RuntimeException var10) {
         IlIlIIl1ll11.warn("Косметика: кеш стёрся не полностью: {}", var10.toString());
      }

      this.ll1l1IIlIII1111 = true;
      return var1;
   }
}
