package org.zenith;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

final class I1IIIIlI1I1l11IlIIII11Il1l {
   private static final byte[] ll1lI1l111llllll = new byte[]{90, 87, 66, 49};
   private static final long llllIlIlII1I1111l = TimeUnit.SECONDS.toNanos(20L);
   private static final Duration lII111II1lll = Duration.ofSeconds(30L);
   private final Path ll11IIIl1I11I111ll11lII11I1l;
   private final Path I1lI11l11ll1lIIIIl;
   private final HttpClient IlIIII11l1111IIl1 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).followRedirects(Redirect.NORMAL).build();
   private final Map<String, byte[]> llI11I1l11l1l1lII11Il = new ConcurrentHashMap<>();
   private volatile Map<String, String> llIl11llllIllIIll1lll1I1l;
   private volatile long I1ll1IlI1lI11lllII1IlIIl1Ill;
   private volatile boolean lI1IIIIll1IIllI1l1I1I1IIIII11I;
   private volatile long I11l1IllIlIIII1I1;
   private static final int __avt = __aetherealVaultGate();

   private byte[] IllI1l1l1(String var1, Map<String, String> var2) throws Exception {
      byte[] var3 = this.llI11I1l11l1l1lII11Il.get(var1);
      if (var3 != null) {
         return var3;
      }

      synchronized (this.llI11I1l11l1l1lII11Il) {
         var3 = this.llI11I1l11l1l1lII11Il.get(var1);
         if (var3 != null) {
            return var3;
         }

         if (System.nanoTime() < this.I11l1IllIlIIII1I1) {
            throw new I1IIIIlI1I1l11IlIIII11Il1l.l1I1IlllIlI("ключи гардероба ещё не получены");
         }

         StoreManager var5 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI() == null
            ? null
            : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudManager();

         try {
            if (var5 == null) {
               throw new IOException("облако не готово");
            }

            this.llI11I1l11l1l1lII11Il.putAll(var5.I1I1lI111lII1(new ArrayList<>(var2.keySet())).get(lII111II1lll.toSeconds(), TimeUnit.SECONDS));
         } catch (Exception var8) {
            this.I11l1IllIlIIII1I1 = System.nanoTime() + llllIlIlII1I1111l;
            throw new I1IIIIlI1I1l11IlIIII11Il1l.l1I1IlllIlI("ключи гардероба не получены: " + var8.getMessage());
         }

         var3 = this.llI11I1l11l1l1lII11Il.get(var1);
         if (var3 == null) {
            throw new IOException("узел не выдал ключ модели " + var1);
         } else {
            return var3;
         }
      }
   }

   private Map<String, String> III1IIIIIl1Il1Illlll() throws Exception {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Map var1 = this.llIl11llllIllIIll1lll1I1l;
      if (var1 != null) {
         return var1;
      }

      synchronized (this) {
         if (this.llIl11llllIllIIll1lll1I1l != null) {
            return this.llIl11llllIllIIll1lll1I1l;
         }

         if (System.nanoTime() < this.I1ll1IlI1lI11lllII1IlIIl1Ill) {
            throw new I1IIIIlI1I1l11IlIIII11Il1l.l1I1IlllIlI("индекс гардероба недоступен");
         }

         Path var3 = this.I1lI11l11ll1lIIIIl.resolve("index.json");
         boolean var5 = false;

         byte[] var4;
         try {
            var4 = this.I1IIIIlI1I1l11IlIIII11Il1l(IIlIlllIIIIIlI1() + "/wardrobe/index.json");
            Files.createDirectories(this.I1lI11l11ll1lIIIIl);
            Files.write(var3, var4);
         } catch (Exception var11) {
            if (!Files.isRegularFile(var3)) {
               this.I1ll1IlI1lI11lllII1IlIIl1Ill = System.nanoTime() + llllIlIlII1I1111l;
               throw new I1IIIIlI1I1l11IlIIII11Il1l.l1I1IlllIlI("индекс гардероба не скачан: " + var11.getMessage());
            }

            var4 = Files.readAllBytes(var3);
            var5 = true;
         }

         JsonObject var6 = JsonParser.parseString(new String(var4, StandardCharsets.UTF_8)).getAsJsonObject().getAsJsonObject("models");
         HashMap var7 = new HashMap();

         for (Entry var9 : var6.entrySet()) {
            var7.put((String)var9.getKey(), ((JsonElement)var9.getValue()).getAsJsonObject().get("hash").getAsString());
         }

         this.lI1IIIIll1IIllI1l1I1I1IIIII11I = var5;
         if (var5) {
            this.I1ll1IlI1lI11lllII1IlIIl1Ill = System.nanoTime() + llllIlIlII1I1111l;
         }

         this.llIl11llllIllIIll1lll1I1l = var7;
         return var7;
      }
   }

   private static String IIlIlllIIIIIlI1() throws IOException {
      StoreManager var0 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI() == null
         ? null
         : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudManager();
      if (var0 == null) {
         throw new IOException("облако не готово");
      } else {
         return var0.ll1ll1l1lll1Il11I1I();
      }
   }

   private static String Ill111IlI11l(byte[] var0) throws Exception {
      return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0));
   }

   I1IIIIlI1I1l11IlIIII11Il1l() {
      String var1 = System.getProperty("zenith.wardrobe.src");
      Path var2 = var1 != null && !var1.isBlank() && !Boolean.getBoolean("zenith.wardrobe.remote") ? Path.of(var1) : null;
      this.ll11IIIl1I11I111ll11lII11I1l = var2 != null && Files.isDirectory(var2.resolve("models")) ? var2 : null;
      this.I1lI11l11ll1lIIIIl = org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().resolve("wardrobe").resolve("cache");
   }

   private byte[] WardrobeSlot(String var1) throws Exception {
      Path var2 = this.I1lI11l11ll1lIIIIl.resolve(var1 + ".zwm");
      if (Files.isRegularFile(var2)) {
         byte[] var3 = Files.readAllBytes(var2);
         if (var1.equals(Ill111IlI11l(var3))) {
            return var3;
         }

         Files.deleteIfExists(var2);
      }

      byte[] var6;
      try {
         var6 = this.I1IIIIlI1I1l11IlIIII11Il1l(IIlIlllIIIIIlI1() + "/wardrobe/blobs/" + var1 + ".zwm");
      } catch (Exception var5) {
         throw new I1IIIIlI1I1l11IlIIII11Il1l.l1I1IlllIlI("модель гардероба не скачана: " + var5.getMessage());
      }

      if (!var1.equals(Ill111IlI11l(var6))) {
         throw new IOException("хеш модели гардероба не совпал: " + var1);
      }

      Files.createDirectories(this.I1lI11l11ll1lIIIIl);
      Path var4 = this.I1lI11l11ll1lIIIIl.resolve(var1 + ".part");
      Files.write(var4, var6);
      Files.move(var4, var2, StandardCopyOption.REPLACE_EXISTING);
      return var6;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private byte[] I1IIIIlI1I1l11IlIIII11Il1l(String var1) throws Exception {
      HttpResponse var2 = this.IlIIII11l1111IIl1.send(HttpRequest.newBuilder(URI.create(var1)).timeout(lII111II1lll).GET().build(), BodyHandlers.ofByteArray());
      if (var2.statusCode() != 200) {
         throw new IOException("узел ответил " + var2.statusCode());
      } else {
         return (byte[])var2.body();
      }
   }

   private void tIllIc1u() {
   }

   I1IIIIlI1I1l11IlIIII11Il1l.II1Il11l111II11IIl II111I1llI1l1(String var1) throws Exception {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (this.ll11IIIl1I11I111ll11lII11I1l != null) {
         return new I1IIIIlI1I1l11IlIIII11Il1l.II1Il11l111II11IIl(
            Files.readAllBytes(this.ll11IIIl1I11I111ll11lII11I1l.resolve("models").resolve(var1 + ".json")),
            Files.readAllBytes(this.ll11IIIl1I11I111ll11lII11I1l.resolve("textures").resolve(var1 + ".png"))
         );
      }

      Map var2 = this.III1IIIIIl1Il1Illlll();
      String var3 = (String)var2.get(var1);
      if (var3 != null) {
         byte[] var4 = this.IllI1l1l1(var1, var2);
         return II1Il11l111II11IIl(var1, var4, this.WardrobeSlot(var3));
      }

      if (this.lI1IIIIll1IIllI1l1I1I1IIIII11I) {
         synchronized (this) {
            if (this.llIl11llllIllIIll1lll1I1l == var2 && System.nanoTime() >= this.I1ll1IlI1lI11lllII1IlIIl1Ill) {
               this.llIl11llllIllIIll1lll1I1l = null;
            }
         }

         throw new I1IIIIlI1I1l11IlIIII11Il1l.l1I1IlllIlI("модели нет в кэшированном индексе: " + var1);
      } else {
         throw new IOException("модели нет в индексе: " + var1);
      }
   }

   private static I1IIIIlI1I1l11IlIIII11Il1l.II1Il11l111II11IIl II1Il11l111II11IIl(String var0, byte[] var1, byte[] var2) throws Exception {
      if (var2.length >= 32
         && var2[0] == ll1lI1l111llllll[0]
         && var2[1] == ll1lI1l111llllll[1]
         && var2[2] == ll1lI1l111llllll[2]
         && var2[3] == ll1lI1l111llllll[3]) {
         Cipher var3 = Cipher.getInstance("AES/GCM/NoPadding");
         var3.init(2, new SecretKeySpec(var1, "AES"), new GCMParameterSpec(128, var2, 4, 12));
         var3.updateAAD(var0.getBytes(StandardCharsets.UTF_8));
         byte[] var4 = var3.doFinal(var2, 16, var2.length - 16);
         ByteBuffer var5 = ByteBuffer.wrap(NbtItemFilter(var4));
         byte[] var6 = new byte[var5.getInt()];
         var5.get(var6);
         byte[] var7 = new byte[var5.getInt()];
         var5.get(var7);
         return new I1IIIIlI1I1l11IlIIII11Il1l.II1Il11l111II11IIl(var6, var7);
      } else {
         throw new IOException("неизвестный формат модели гардероба");
      }
   }

   private static byte[] NbtItemFilter(byte[] var0) throws Exception {
      Inflater var1 = new Inflater();

      try {
         var1.setInput(var0);
         ByteArrayOutputStream var2 = new ByteArrayOutputStream(var0.length * 3);
         byte[] var3 = new byte[16384];

         while (!var1.finished()) {
            int var4 = var1.inflate(var3);
            if (var4 == 0 && (var1.needsInput() || var1.needsDictionary())) {
               throw new IOException("модель гардероба повреждена");
            }

            var2.write(var3, 0, var4);
         }

         return var2.toByteArray();
      } finally {
         var1.end();
      }
   }

   public static final class II1Il11l111II11IIl {
      private final byte[] lIlI1l11l1ll1;
      private final byte[] l1ll1Il1lI111l1l1111lIlII11llI;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public byte[] llIl11II1l() {
         return this.lIlI1l11l1ll1;
      }

      II1Il11l111II11IIl(byte[] var1, byte[] var2) {
         this.lIlI1l11l1ll1 = var1;
         this.l1ll1Il1lI111l1l1111lIlII11llI = var2;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lIlI1l11l1ll1, this.l1ll1Il1lI111l1l1111lIlII11llI);
      }

      public byte[] lI1111IlllI1I11llIl() {
         return this.l1ll1Il1lI111l1l1111lIlII11llI;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "json=" + this.lIlI1l11l1ll1 + ", " + "texture=" + this.l1ll1Il1lI111l1l1111lIlII11llI + "]";
      }
   }

   public static final class l1I1IlllIlI extends Exception {
      private static final int __avt = 0;

      l1I1IlllIlI(String var1) {
         super(var1, null, false, false);
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
