package org.zenith;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.NativeImage.Format;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CloudAvatarApi {
   private static final String ll1I1lI1l11ll = "zenith";
   private static final String lI11lIlllIIlIIl1IlIll1II1 = "cloud_avatar/";
   private static final String Il11lIII1l1lI = "/user/avatar/";
   private static final int lIl11IlII1Ill111llIll = 8388608;
   private static final int Il11llII1l1 = 256;
   private static final long lIl1I1I1l1Il = 12582912L;
   private static final long l1IIl1III = 2000L;
   private static final LinkedHashMap<String, CloudAvatarApi.II1Il11l111II11IIl> lII1l1lll1 = new LinkedHashMap<>(32, 0.75F, true);
   private static long l1Illl11lI1l11I1lI1llII1l11I1;
   private static final Set<String> lII1l1IlI11Ill1l1 = ConcurrentHashMap.newKeySet();
   private static final Map<String, Long> I11lIIl1I1 = new ConcurrentHashMap<>();
   private static final long lI111l1l1I1l1 = 600000L;
   private static final Map<String, Long> ll1I1IllIII111l1lllIIll = new ConcurrentHashMap<>();
   private static final long IlI1IlIl1l1llll1IIIIIlll1Il = 30000L;
   private static final long l111llIIl1IlIll1l1I11lI = 120L;
   private static long ll1ll1l1I1lI;
   private static final Map<String, String> I11l11lllllI11I111Il1 = new ConcurrentHashMap<>();
   private static final Map<String, String> I1111lIlll1lI11IIl = new ConcurrentHashMap<>();
   private static final Set<String> lI1Il1I111IIIlllIIlII = ConcurrentHashMap.newKeySet();
   private static final Logger IIllll1I1I = LoggerFactory.getLogger("Zenith/Cloud");
   private static final String[] l1IIlllI1II11l = new String[]{
      "zenithdlc.com", "zenithdlc.org", "t.reset", "telegram.org", "telesco.pe", "cdn.discordapp.com", "media.discordapp.net"
   };
   private static final Pattern ll1lIl1II1IIl1l = Pattern.compile("[A-Za-z0-9._~%/-]{1,256}");
   private static final ThreadPoolExecutor I111I11Illl1lllI11I1I11lI11111 = new ThreadPoolExecutor(
      1, 1, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue<>(64), var0 -> {
         Thread var1 = new Thread(var0, "cloud-avatar-loader");
         var1.setDaemon(true);
         return var1;
      }
   );
   private static final long ModuleCategory = 86400000L;
   private static final Pattern Module = Pattern.compile("[A-Za-z0-9_-]{1,64}");
   private static final long ModuleInfo = 10000L;
   private static volatile long Setting;
   private static final int __avt = __aetherealVaultGate();

   private static NativeImage l1I1IlllIlI(byte[] var0) throws Exception {
      try (ByteArrayInputStream var1 = new ByteArrayInputStream(var0)) {
         return NativeImage.read(var1);
      } catch (Exception var6) {
         return IllI1l1l1(var0);
      }
   }

   private static NativeImage II1Il11l111II11IIl(BufferedImage var0) {
      if (var0 == null) {
         throw new IllegalStateException("формат аватара не распознан");
      }

      int var1 = var0.getWidth();
      int var2 = var0.getHeight();
      NativeImage var3 = new NativeImage(Format.RGBA, var1, var2, false);

      for (int var4 = 0; var4 < var2; var4++) {
         for (int var5 = 0; var5 < var1; var5++) {
            var3.setColorArgb(var5, var4, var0.getRGB(var5, var4));
         }
      }

      return var3;
   }

   private static void IlIlII1l1lI1I1l1III1llllI1111(String var0) {
      if (I11lIIl1I1.size() > 4096) {
         I11lIIl1I1.clear();
      }

      I11lIIl1I1.put(var0, System.currentTimeMillis() + 600000L);
   }

   private static NativeImage II1Il11l111II11IIl(byte[] var0) {
      try {
         int[] var1 = org.zenith.base.scripting.II1Il11l111II11IIl.lI1IlIl1I11II111l11l(var0);
         org.zenith.base.scripting.II1Il11l111II11IIl.lIIIlI1III1(var1[0], var1[1]);
         NativeImage var2 = Math.max(var1[0], var1[1]) <= 512
            ? l1I1IlllIlI(var0)
            : II1Il11l111II11IIl(org.zenith.base.scripting.II1Il11l111II11IIl.l1I1IlllIlI(var0, 512));
         return II1Il11l111II11IIl(var2);
      } catch (Exception var3) {
         return null;
      }
   }

   public static Identifier l1I1IlllIlI(String var0, String var1, String var2) {
      if (__avt == 23070) {
         if (var0 != null && !var0.isBlank()) {
            if (var2 != null && !var2.isBlank()) {
               I1111lIlll1lI11IIl.putIfAbsent(var0, var2);
            }

            if (var1 != null && !var1.isBlank()) {
               String var3 = var1.strip();
               String var4 = I11l11lllllI11I111Il1.put(var0, var3);
               if (var4 != null && !var4.equals(var3)) {
                  Illll1l1l1Il(var0);
               }
            }
         }

         return get(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   private static byte[] l1I1IlllIlI(Path var0) {
      try {
         if (Files.isRegularFile(var0)) {
            byte[] var1 = Files.readAllBytes(var0);
            return var1.length > 0 ? var1 : null;
         }
      } catch (Exception var2) {
      }

      return null;
   }

   private static void lllll1i1(Path var0) {
   }

   private static NativeImage IllI1l1l1(byte[] var0) throws Exception {
      BufferedImage var1;
      try (ByteArrayInputStream var2 = new ByteArrayInputStream(var0)) {
         var1 = ImageIO.read(var2);
      }

      return II1Il11l111II11IIl(var1);
   }

   private CloudAvatarApi() {
   }

   private static void l1lll11l1l(Path var0) {
      try {
         Files.deleteIfExists(var0);
      } catch (Exception var2) {
      }
   }

   private static byte[] download(String var0) throws Exception {
      HttpURLConnection var1 = (HttpURLConnection)new URL(var0).openConnection();
      var1.setConnectTimeout(5000);
      var1.setReadTimeout(5000);
      var1.setRequestProperty("User-Agent", "ZenithDLC");
      var1.setRequestProperty("Accept", "image/*");

      try {
         int var2 = var1.getResponseCode();
         if (var2 == 404) {
            throw new CloudAvatarApi.l1I1IlllIlI();
         }

         if (var2 != 200) {
            throw new IllegalStateException("avatar http " + var2);
         }

         String var3 = var1.getContentType();
         if (var3 != null && !var3.toLowerCase(Locale.ROOT).startsWith("image/")) {
            return null;
         }

         try (InputStream var4 = var1.getInputStream()) {
            return var4.readNBytes(8388608);
         }
      } finally {
         var1.disconnect();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static Path cacheDir() {
      return org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().resolve("avatars");
   }

   private static void load(String var0) {
      if (!Module.matcher(var0).matches()) {
         IlIlII1l1lI1I1l1III1llllI1111(var0);
         lII1l1IlI11Ill1l1.remove(var0);
      } else {
         Path var1 = cacheDir().resolve(var0 + ".img");
         byte[] var2 = l1I1IlllIlI(var1);
         boolean var3 = var2 != null && IllI1l1l1(var1);
         if (var2 != null && var3) {
            NativeImage var4 = II1Il11l111II11IIl(var2);
            if (var4 != null) {
               MinecraftClient.getInstance().execute(() -> II1Il11l111II11IIl(var0, var4));
               return;
            }

            l1lll11l1l(var1);
            var2 = null;
         }

         try {
            byte[] var10 = NbtItemFilter(var0);
            if (var10 == null || var10.length == 0) {
               IlIlII1l1lI1I1l1III1llllI1111(var0);
               lII1l1IlI11Ill1l1.remove(var0);
               return;
            }

            NativeImage var12 = II1Il11l111II11IIl(var10);
            if (var12 == null) {
               IllI1l1l1(var0, "картинка не разбирается (" + var10.length + " байт)");
               IlIlII1l1lI1I1l1III1llllI1111(var0);
               lII1l1IlI11Ill1l1.remove(var0);
               return;
            }

            II1Il11l111II11IIl(var1, var10);
            MinecraftClient.getInstance().execute(() -> II1Il11l111II11IIl(var0, var12));
         } catch (CloudAvatarApi.l1I1IlllIlI var8) {
            l1lll11l1l(var1);
            NativeImage var11 = null;
            byte[] var6 = PotionItemFilter(var0);
            if (var6 != null) {
               var11 = II1Il11l111II11IIl(var6);
               if (var11 != null) {
                  II1Il11l111II11IIl(var1, var6);
               } else {
                  IllI1l1l1(var0, "по пути «" + I11l11lllllI11I111Il1.get(var0) + "» пришла не картинка");
               }
            }

            if (var11 != null) {
               NativeImage var13 = var11;
               MinecraftClient.getInstance().execute(() -> II1Il11l111II11IIl(var0, var13));
               return;
            }

            if (var6 == null) {
               String var7 = I11l11lllllI11I111Il1.get(var0);
               IllI1l1l1(var0, var7 == null ? "аватара на сайте нет" : "аватара нет ни по uid, ни по пути «" + var7 + "»");
            }

            IlIlII1l1lI1I1l1III1llllI1111(var0);
            lII1l1IlI11Ill1l1.remove(var0);
         } catch (Throwable var9) {
            NativeImage var5 = var2 == null ? null : II1Il11l111II11IIl(var2);
            if (var5 != null) {
               MinecraftClient.getInstance().execute(() -> II1Il11l111II11IIl(var0, var5));
               return;
            }

            if (ll1I1IllIII111l1lllIIll.size() > 4096) {
               ll1I1IllIII111l1lllIIll.clear();
            }

            ll1I1IllIII111l1lllIIll.put(var0, System.currentTimeMillis() + 30000L);
            lII1l1IlI11Ill1l1.remove(var0);
         }
      }
   }

   private static byte[] NbtItemFilter(String var0) throws Exception {
      if (System.currentTimeMillis() < Setting) {
         throw new IllegalStateException("avatar site backoff");
      }

      RenderTickEvent();
      byte[] var1 = null;
      Exception var2 = null;

      for (String var4 : NetRegionManager.lIlIlI1l1IIl()) {
         try {
            var1 = download(var4 + "/user/avatar/" + var0);
            var2 = null;
            break;
         } catch (CloudAvatarApi.l1I1IlllIlI var6) {
            throw var6;
         } catch (Exception var7) {
            var2 = var7;
         }
      }

      if (var2 != null) {
         Setting = System.currentTimeMillis() + 10000L;
         throw var2;
      } else {
         return var1;
      }
   }

   private static void II1Il11l111II11IIl(String var0, NativeImage var1) {
      NativeImageBackedTexture var2 = null;
      boolean var3 = false;

      try {
         Identifier var4 = Identifier.of("zenith", "cloud_avatar/" + var0.toLowerCase(Locale.ROOT));
         long var5 = (long)var1.getWidth() * var1.getHeight() * 4L;
         var2 = new NativeImageBackedTexture(() -> "zenith", var1);
         MinecraftClient.getInstance().getTextureManager().registerTexture(var4, var2);
         var3 = true;
         II1Il11l111II11IIl(var0, var4, var5);
      } catch (Throwable var10) {
      } finally {
         if (!var3) {
            if (var2 != null) {
               var2.close();
            } else {
               var1.close();
            }
         }

         lII1l1IlI11Ill1l1.remove(var0);
      }
   }

   private static void Illll1l1l1Il(String var0) {
      if (__avt == 23070) {
         I11lIIl1I1.remove(var0);
         ll1I1IllIII111l1lllIIll.remove(var0);
         lI1Il1I111IIIlllIIlII.remove(var0);
         Identifier var1 = null;
         synchronized (lII1l1lll1) {
            CloudAvatarApi.II1Il11l111II11IIl var3 = lII1l1lll1.remove(var0);
            if (var3 != null) {
               l1Illl11lI1l11I1lI1llII1l11I1 = l1Illl11lI1l11I1lI1llII1l11I1 - var3.bytes();
               var1 = var3.id();
            }
         }

         l1lll11l1l(cacheDir().resolve(var0 + ".img"));
         if (var1 != null) {
            Identifier var6 = var1;
            MinecraftClient.getInstance().execute(() -> MinecraftClient.getInstance().getTextureManager().destroyTexture(var6));
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void IllI1l1l1(String var0, String var1) {
      if (lI1Il1I111IIIlllIIlII.size() > 4096) {
         lI1Il1I111IIIlllIIlII.clear();
      }

      if (lI1Il1I111IIIlllIIlII.add(var0)) {
         String var2 = I1111lIlll1lI11IIl.get(var0);
         IIllll1I1I.info("Аватар {}: {}", var2 == null ? "uid " + var0 : var2 + " (uid " + var0 + ")", var1);
      }
   }

   private static byte[] PotionItemFilter(String var0) {
      String var1 = I11l11lllllI11I111Il1.get(var0);
      if (var1 != null && !var1.isBlank()) {
         for (String var3 : SkullItemFilter(var1)) {
            try {
               RenderTickEvent();
               byte[] var4 = download(var3);
               if (var4 != null && var4.length > 0) {
                  return var4;
               }
            } catch (CloudAvatarApi.l1I1IlllIlI var5) {
            } catch (Exception var6) {
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static void II1Il11l111II11IIl(String var0, Identifier var1, long var2) {
      ArrayList var4 = new ArrayList();
      long var5 = System.currentTimeMillis();
      synchronized (lII1l1lll1) {
         CloudAvatarApi.II1Il11l111II11IIl var8 = lII1l1lll1.put(var0, new CloudAvatarApi.II1Il11l111II11IIl(var1, var2, var5));
         l1Illl11lI1l11I1lI1llII1l11I1 = l1Illl11lI1l11I1lI1llII1l11I1 + (var2 - (var8 == null ? 0L : var8.bytes()));
         Iterator var9 = lII1l1lll1.entrySet().iterator();

         while (l1Illl11lI1l11I1lI1llII1l11I1 > 12582912L && lII1l1lll1.size() > 1 && var9.hasNext()) {
            Entry var10 = (Entry)var9.next();
            if (!((String)var10.getKey()).equals(var0)
               && var5 - ((CloudAvatarApi.II1Il11l111II11IIl)var10.getValue()).I111I1III11111IIIlIllll11ll >= 2000L) {
               l1Illl11lI1l11I1lI1llII1l11I1 = l1Illl11lI1l11I1lI1llII1l11I1 - ((CloudAvatarApi.II1Il11l111II11IIl)var10.getValue()).bytes();
               var4.add(((CloudAvatarApi.II1Il11l111II11IIl)var10.getValue()).id());
               var9.remove();
            }
         }
      }

      for (Identifier var14 : var4) {
         MinecraftClient.getInstance().getTextureManager().destroyTexture(var14);
      }
   }

   private static NativeImage II1Il11l111II11IIl(NativeImage var0) {
      int var1 = var0.getWidth();
      int var2 = var0.getHeight();
      int var3 = Math.max(var1, var2);
      if (var3 <= 256) {
         return var0;
      }

      float var4 = 256.0F / var3;
      NativeImage var5 = new NativeImage(var0.getFormat(), Math.max(1, Math.round(var1 * var4)), Math.max(1, Math.round(var2 * var4)), false);

      try {
         var0.resizeSubRectTo(0, 0, var1, var2, var5);
      } catch (RuntimeException var7) {
         var5.close();
         return var0;
      }

      var0.close();
      return var5;
   }

   private static void II1Il11l111II11IIl(Path var0, byte[] var1) {
      try {
         Files.createDirectories(var0.getParent());
         Path var2 = var0.resolveSibling(var0.getFileName() + ".tmp");
         Files.write(var2, var1);

         try {
            Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var4) {
            Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
         }
      } catch (Exception var5) {
      }
   }

   private static List<String> SkullItemFilter(String var0) {
      ArrayList var1 = new ArrayList();
      if (var0.startsWith("https://")) {
         if (I1l1llll1llIlIl1II11II(var0)) {
            var1.add(var0);
         }

         return var1;
      } else if (!var0.contains("://") && ll1lIl1II1IIl1l.matcher(var0).matches() && !var0.contains("..")) {
         String var2 = var0.startsWith("/") ? var0 : "/" + var0;

         for (String var4 : NetRegionManager.lIlIlI1l1IIl()) {
            var1.add(var4 + var2);
         }

         for (String var6 : NetRegionManager.IllIlll1II11l1I1l()) {
            var1.add(var6 + var2);
         }

         return var1;
      } else {
         return var1;
      }
   }

   private static boolean I1l1llll1llIlIl1II11II(String var0) {
      try {
         String var1 = URI.create(var0).getHost();
         if (var1 == null) {
            return false;
         }

         var1 = var1.toLowerCase(Locale.ROOT);

         for (String var5 : l1IIlllI1II11l) {
            if (var1.equals(var5) || var1.endsWith("." + var5)) {
               return true;
            }
         }
      } catch (Exception var6) {
      }

      return false;
   }

   public static Identifier get(String var0) {
      if (var0 != null && !var0.isBlank()) {
         synchronized (lII1l1lll1) {
            CloudAvatarApi.II1Il11l111II11IIl var2 = lII1l1lll1.get(var0);
            if (var2 != null) {
               var2.I111I1III11111IIIlIllll11ll = System.currentTimeMillis();
               return var2.id();
            }
         }

         Long var6 = I11lIIl1I1.get(var0);
         if (var6 != null) {
            if (System.currentTimeMillis() < var6) {
               return null;
            }

            I11lIIl1I1.remove(var0);
         }

         Long var7 = ll1I1IllIII111l1lllIIll.get(var0);
         if (var7 != null && System.currentTimeMillis() < var7) {
            return null;
         }

         if (!lII1l1IlI11Ill1l1.add(var0)) {
            return null;
         }

         try {
            I111I11Illl1lllI11I1I11lI11111.execute(() -> load(var0));
         } catch (RejectedExecutionException var4) {
            lII1l1IlI11Ill1l1.remove(var0);
         }

         return null;
      } else {
         return null;
      }
   }

   private static void RenderTickEvent() throws InterruptedException {
      long var0 = System.currentTimeMillis();
      long var2;
      synchronized (CloudAvatarApi.class) {
         var2 = Math.max(0L, ll1ll1l1I1lI - var0);
         ll1ll1l1I1lI = Math.max(var0, ll1ll1l1I1lI) + 120L;
      }

      if (var2 > 0L) {
         Thread.sleep(var2);
      }
   }

   private static boolean IllI1l1l1(Path var0) {
      try {
         return System.currentTimeMillis() - Files.getLastModifiedTime(var0).toMillis() < 86400000L;
      } catch (Exception var2) {
         return false;
      }
   }

   public static final class II1Il11l111II11IIl {
      private final Identifier BooleanSetting;
      private final long ButtonSetting;
      private long I111I1III11111IIIlIllll11ll;
      private static final int __avt = 23070;

      private II1Il11l111II11IIl(Identifier var1, long var2, long var4) {
         this.BooleanSetting = var1;
         this.ButtonSetting = var2;
         this.I111I1III11111IIIlIllll11ll = var4;
      }

      long bytes() {
         if (__avt == 23070) {
            return this.ButtonSetting;
         } else {
            throw new IllegalStateException();
         }
      }

      Identifier id() {
         if (__avt == 23070) {
            return this.BooleanSetting;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IlllIlI extends Exception {
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
