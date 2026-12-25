package org.zenith.base.cloud.site;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.imageio.ImageIO;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.NativeImage.Format;
import net.minecraft.util.Identifier;
import org.zenith.I111lIIlI1I1IIIl;
import org.zenith.NetRegionManager;

public final class l1I1IlllIlI {
   private static final String lllIllI11lIIl1lIl1I1lIIIll = "zenith";
   private static final String II1IIlI11 = "chat_image/";
   private static final int IlI1I111111llIII1I11l111 = 1048576;
   private static final long lIIIl1IllIlI1 = 30000L;
   private static final long ll11I11lIIl11ll11I = 60L;
   private static final long I1I11IIlll11lIl1ll1ll1IllII1 = 100663296L;
   private static final long l1IIllIIll1Il1II = 201326592L;
   private static final long I1llIl1I1llIlIl = 10000L;
   private static final LinkedHashMap<String, l1I1IlllIlI.II1Il11l111II11IIl> I1I1l1ll1l1II1l11llI1ll11l = new LinkedHashMap<>(32, 0.75F, true);
   private static final Set<String> l1I11l11IIlIII1l1lI1lIl1I1l1I = ConcurrentHashMap.newKeySet();
   private static final Set<String> Ill111ll1Il11llllIIl1 = ConcurrentHashMap.newKeySet();
   private static final Map<String, Long> I1I1I1lI1II1llIll1lIlI11l = new ConcurrentHashMap<>();
   private static final Map<Identifier, Long> IlIlIl11IlI1l11llI1lII11I1I1 = new ConcurrentHashMap<>();
   private static long l1Illl11lI1l11I1lI1llII1l11I1;
   private static long ll1ll1l1I1lI;
   private static final ThreadPoolExecutor Il1ll1llllIl = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue<>(128), var0 -> {
      Thread var1 = new Thread(var0, "zenith-chat-image");
      var1.setDaemon(true);
      return var1;
   });
   private static final int I111IIlI1Ill1IIlll = 2048;
   private static final int __avt = __aetherealVaultGate();

   private l1I1IlllIlI() {
   }

   private static boolean IllIIlIlllIIIIl1lIIl(String var0) {
      try {
         Files.deleteIfExists(lIIlIlll1IlIl1().resolve(l1lIIl1IlI1IIII1llIII1l1lI(var0) + ".img"));
         return true;
      } catch (Exception var2) {
         return false;
      }
   }

   private static NativeImage IllI1l1l1(byte[] var0) throws Exception {
      ByteArrayInputStream var2 = new ByteArrayInputStream(var0);

      BufferedImage var1;
      try {
         var1 = ImageIO.read(var2);
      } catch (Throwable var8) {
         try {
            var2.close();
         } catch (Throwable var7) {
            var8.addSuppressed(var7);
         }

         throw var8;
      }

      var2.close();
      if (var1 == null) {
         throw new IllegalStateException("формат картинки не распознан");
      }

      int var9 = var1.getWidth();
      int var3 = var1.getHeight();
      NativeImage var4 = new NativeImage(Format.RGBA, var9, var3, false);

      for (int var5 = 0; var5 < var3; var5++) {
         for (int var6 = 0; var6 < var9; var6++) {
            var4.setColorArgb(var6, var5, var1.getRGB(var6, var5));
         }
      }

      return var4;
   }

   private static byte[] l1111IlIlIII1ll1I(String var0) {
      try {
         Path var1 = lIIlIlll1IlIl1().resolve(l1lIIl1IlI1IIII1llIII1l1lI(var0) + ".img");
         if (Files.isRegularFile(var1)) {
            byte[] var2 = Files.readAllBytes(var1);
            return var2.length == 0 ? null : var2;
         }
      } catch (Exception var3) {
      }

      return null;
   }

   private static void II1Il11l111II11IIl(String var0, byte[] var1) {
      try {
         Path var2 = lIIlIlll1IlIl1();
         Files.createDirectories(var2);
         String var3 = l1lIIl1IlI1IIII1llIII1l1lI(var0) + ".img";
         Path var4 = var2.resolve(var3);
         Path var5 = var2.resolve(var3 + ".tmp");
         Files.write(var5, var1);

         try {
            Files.move(var5, var4, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var7) {
            Files.move(var5, var4, StandardCopyOption.REPLACE_EXISTING);
         }
      } catch (Exception var8) {
      }
   }

   public static int l1I1IlllIlI(Identifier var0) {
      Long var1 = var0 == null ? null : IlIlIl11IlI1l11llI1lII11I1I1.get(var0);
      return var1 == null ? 0 : (int)(var1 >>> 32);
   }

   private static void load(String var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (Ill111ll1Il11llllIIl1.size() > 4096) {
         Ill111ll1Il11llllIIl1.clear();
      }

      try {
         byte[] var1 = l1111IlIlIII1ll1I(var0);
         boolean var2 = var1 != null;
         if (var1 == null) {
            RenderTickEvent();
            var1 = NbtItemFilter(var0);
         }

         if (var1 == null || var1.length == 0) {
            Ill111ll1Il11llllIIl1.add(var0);
            l1I11l11IIlIII1l1lI1lIl1I1l1I.remove(var0);
            return;
         }

         if (var1.length >= 1048576) {
            Ill111ll1Il11llllIIl1.add(var0);
            l1I11l11IIlIII1l1lI1lIl1I1l1I.remove(var0);
            return;
         }

         if (!I1lIIII1III1lIlIl1l(var1)) {
            if (var2) {
               IllIIlIlllIIIIl1lIIl(var0);
            }

            Ill111ll1Il11llllIIl1.add(var0);
            l1I11l11IIlIII1l1lI1lIl1I1l1I.remove(var0);
            return;
         }

         NativeImage var3;
         try {
            var3 = l1I1IlllIlI(var1);
         } catch (Exception var5) {
            if (var2 && IllIIlIlllIIIIl1lIIl(var0)) {
               l1I11l11IIlIII1l1lI1lIl1I1l1I.remove(var0);
               return;
            }

            throw var5;
         }

         if (!var2) {
            II1Il11l111II11IIl(var0, var1);
         }

         MinecraftClient.getInstance().execute(() -> II1Il11l111II11IIl(var0, var3));
      } catch (Throwable var6) {
         if (I1I1I1lI1II1llIll1lIlI11l.size() > 4096) {
            I1I1I1lI1II1llIll1lIlI11l.clear();
         }

         I1I1I1lI1II1llIll1lIlI11l.put(var0, System.currentTimeMillis() + 30000L);
         l1I11l11IIlIII1l1lI1lIl1I1l1I.remove(var0);
      }
   }

   private static void II1Il11l111II11IIl(String var0, NativeImage var1) {
      NativeImageBackedTexture var2 = null;
      boolean var3 = false;

      try {
         Identifier var4 = Identifier.of("zenith", "chat_image/" + l1lIIl1IlI1IIII1llIII1l1lI(var0));
         long var5 = (long)var1.getWidth() * var1.getHeight() * 4L;
         int var7 = var1.getWidth();
         int var8 = var1.getHeight();
         var2 = new NativeImageBackedTexture(() -> "zenith", var1);
         MinecraftClient.getInstance().getTextureManager().registerTexture(var4, var2);
         var3 = true;
         I111lIIlI1I1IIIl.smooth(var4);
         IlIlIl11IlI1l11llI1lII11I1I1.put(var4, (long)var7 << 32 | var8 & 4294967295L);
         II1Il11l111II11IIl(var0, var4, var5);
      } catch (Throwable var12) {
      } finally {
         if (!var3) {
            if (var2 != null) {
               var2.close();
            } else {
               var1.close();
            }
         }

         l1I11l11IIlIII1l1lI1lIl1I1l1I.remove(var0);
      }
   }

   public static int IllI1l1l1(Identifier var0) {
      Long var1 = var0 == null ? null : IlIlIl11IlI1l11llI1lII11I1I1.get(var0);
      return var1 == null ? 0 : (int)(var1 & 4294967295L);
   }

   private static void RenderTickEvent() throws InterruptedException {
      long var0 = System.currentTimeMillis();
      long var2;
      synchronized (l1I1IlllIlI.class) {
         var2 = Math.max(0L, ll1ll1l1I1lI - var0);
         ll1ll1l1I1lI = Math.max(var0, ll1ll1l1I1lI) + 60L;
      }

      if (var2 > 0L) {
         Thread.sleep(var2);
      }
   }

   private static NativeImage l1I1IlllIlI(byte[] var0) throws Exception {
      try (ByteArrayInputStream var1 = new ByteArrayInputStream(var0)) {
         return NativeImage.read(var1);
      } catch (Exception var6) {
         return IllI1l1l1(var0);
      }
   }

   public static Identifier get(String var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (var0 != null && !var0.isBlank() && var0.startsWith("https://")) {
         synchronized (I1I1l1ll1l1II1l11llI1ll11l) {
            l1I1IlllIlI.II1Il11l111II11IIl var2 = I1I1l1ll1l1II1l11llI1ll11l.get(var0);
            if (var2 != null) {
               var2.ll1lIllIIIl1I1 = System.currentTimeMillis();
               return var2.id();
            }
         }

         if (Ill111ll1Il11llllIIl1.contains(var0)) {
            return null;
         }

         Long var6 = I1I1I1lI1II1llIll1lIlI11l.get(var0);
         if (var6 != null && System.currentTimeMillis() < var6) {
            return null;
         }

         if (!l1I11l11IIlIII1l1lI1lIl1I1l1I.add(var0)) {
            return null;
         }

         try {
            Il1ll1llllIl.execute(() -> load(var0));
         } catch (RejectedExecutionException var4) {
            l1I11l11IIlIII1l1lI1lIl1I1l1I.remove(var0);
         }

         return null;
      } else {
         return null;
      }
   }

   private static String l1lIIl1IlI1IIII1llIII1l1lI(String var0) {
      try {
         MessageDigest var1 = MessageDigest.getInstance("SHA-256");
         byte[] var2 = var1.digest(var0.getBytes(StandardCharsets.UTF_8));
         byte[] var3 = new byte[8];
         System.arraycopy(var2, 0, var3, 0, 8);
         return HexFormat.of().formatHex(var3).toLowerCase(Locale.ROOT);
      } catch (Exception var4) {
         return Integer.toHexString(var0.hashCode());
      }
   }

   private static boolean I1lIIII1III1lIlIl1l(byte[] var0) {
      try {
         int[] var1 = org.zenith.base.scripting.II1Il11l111II11IIl.lI1IlIl1I11II111l11l(var0);
         return var1[0] > 0 && var1[1] > 0 && var1[0] <= 2048 && var1[1] <= 2048;
      } catch (Exception var2) {
         return false;
      }
   }

   private static void II1Il11l111II11IIl(String var0, Identifier var1, long var2) {
      ArrayList var4 = new ArrayList();
      long var5 = System.currentTimeMillis();
      synchronized (I1I1l1ll1l1II1l11llI1ll11l) {
         l1I1IlllIlI.II1Il11l111II11IIl var8 = I1I1l1ll1l1II1l11llI1ll11l.put(var0, new l1I1IlllIlI.II1Il11l111II11IIl(var1, var2));
         l1Illl11lI1l11I1lI1llII1l11I1 = l1Illl11lI1l11I1lI1llII1l11I1 + (var2 - (var8 == null ? 0L : var8.bytes()));
         Iterator var9 = I1I1l1ll1l1II1l11llI1ll11l.entrySet().iterator();

         while (l1Illl11lI1l11I1lI1llII1l11I1 > 100663296L && I1I1l1ll1l1II1l11llI1ll11l.size() > 1 && var9.hasNext()) {
            Entry var10 = (Entry)var9.next();
            if (!((String)var10.getKey()).equals(var0)
               && (var5 - ((l1I1IlllIlI.II1Il11l111II11IIl)var10.getValue()).ll1lIllIIIl1I1 >= 10000L || l1Illl11lI1l11I1lI1llII1l11I1 > 201326592L)) {
               l1Illl11lI1l11I1lI1llII1l11I1 = l1Illl11lI1l11I1lI1llII1l11I1 - ((l1I1IlllIlI.II1Il11l111II11IIl)var10.getValue()).bytes();
               var4.add(((l1I1IlllIlI.II1Il11l111II11IIl)var10.getValue()).id());
               var9.remove();
            }
         }
      }

      for (Identifier var14 : var4) {
         IlIlIl11IlI1l11llI1lII11I1I1.remove(var14);
         MinecraftClient.getInstance().getTextureManager().destroyTexture(var14);
      }
   }

   private static byte[] NbtItemFilter(String var0) throws Exception {
      URL var1 = new URL(var0);
      if ("https".equalsIgnoreCase(var1.getProtocol()) && NetRegionManager.NetRegionManager(var1.getHost())) {
         HttpURLConnection var2 = (HttpURLConnection)var1.openConnection();
         var2.setInstanceFollowRedirects(false);
         var2.setConnectTimeout(6000);
         var2.setReadTimeout(10000);
         var2.setRequestProperty("User-Agent", "Zenith");

         try {
            int var3 = var2.getResponseCode();
            if (var3 == 404 || var3 == 410) {
               return null;
            }

            if (var3 != 200) {
               throw new IllegalStateException("сайт ответил " + var3);
            }

            try (InputStream var4 = var2.getInputStream()) {
               return var4.readNBytes(1048576);
            }
         } finally {
            var2.disconnect();
         }
      } else {
         return null;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static Path lIIlIlll1IlIl1() {
      return org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().resolve("chat-images");
   }

   public static final class II1Il11l111II11IIl {
      private final Identifier IIllIlII1I1;
      private final long lIII1l11II1II1IlIlII1lIlI1I;
      private volatile long ll1lIllIIIl1I1 = System.currentTimeMillis();
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private Identifier id() {
         if (__avt == 23070) {
            return this.IIllIlII1I1;
         } else {
            throw new IllegalStateException();
         }
      }

      private long bytes() {
         if (__avt == 23070) {
            return this.lIII1l11II1II1IlIlII1lIlI1I;
         } else {
            throw new IllegalStateException();
         }
      }

      private II1Il11l111II11IIl(Identifier var1, long var2) {
         this.IIllIlII1I1 = var1;
         this.lIII1l11II1II1IlIlII1lIlI1I = var2;
      }
   }
}
