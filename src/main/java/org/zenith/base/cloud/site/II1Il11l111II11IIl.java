package org.zenith.base.cloud.site;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.runtime.ObjectMethods;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Pattern;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.MemoryCacheImageOutputStream;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.zenith.Color;
import org.zenith.I111lIIlI1I1IIIl;

public final class II1Il11l111II11IIl {
   public static final int l111I1II = 4;
   private static final int lllI1l1lIl11llI1ll1llIllllIl = 2560;
   private static final int I1IIIII1IIlIIllIlI1I1l1l1lIII = 360;
   private static final int lIIIlI11IIll1I1l = 1280;
   private static final long II1lllll1Il1Il11II = 33554432L;
   private static final long lll11I1llI1I1111I1l = 2097152L;
   private static final int IlIIlIl1II1I1l11lII1I1l11 = 6291456;
   private static final int I1l1llI1IlI1 = 25165824;
   private static final int Il11I11l1IIlIlll11ll1lIllI11Il = 24;
   private static final int l111llI1I1lI1IlIlII1IIl1lI = 400;
   private static final long I1IllIIlI1lI1111IllI = 262144L;
   private static final long lI1l1I111l1l1II11l11IllIlII = 15000L;
   private static final long I1IllI1I1l11l = 3000000L;
   private static final Pattern IIlI1lIII11lIIIllll1l1IlIII = Pattern.compile("(?i)(bearer\\s+)[^\\s\"',;]+");
   private static final Pattern Ill1111IIl = Pattern.compile(
      "(?i)(access[_-]?token|token|session|password|passwd|secret|authorization|cookie)([\"'\\s:=]+)([^\\s\"',;]+)"
   );
   private static final Map<String, II1Il11l111II11IIl.IllI1l1l1> lIIIllI1II1 = new LinkedHashMap<>(16, 0.75F, true);
   private static volatile String I111Illl11I11II1lIll1lll1llI = "";
   private static volatile long lIl1I11IlI1I;
   private static final int __avt = __aetherealVaultGate();

   public static boolean I1lIIII1III1lIlIl1l(Path var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      String var1 = var0.getFileName().toString().toLowerCase(Locale.ROOT);
      return CancellableEvent(var1) || IIIlI11l111Il1ll1I1l1I1lllll(var1);
   }

   public static void lI1Il1I111IIIlllIIlII() {
      I111Illl11I11II1lIll1lll1llI = "";
      lIl1I11IlI1I = 0L;
      MinecraftClient.getInstance().execute(() -> {
         for (II1Il11l111II11IIl.IllI1l1l1 var1 : lIIIllI1II1.values()) {
            if (var1.l111llI111I1I != null) {
               MinecraftClient.getInstance().getTextureManager().destroyTexture(var1.l111llI111I1I);
            }
         }

         lIIIllI1II1.clear();
      });
   }

   private static boolean IIIlI11l111Il1ll1I1l1I1lllll(String var0) {
      return var0.endsWith(".log") || var0.endsWith(".txt");
   }

   public static II1Il11l111II11IIl.l1I1IlllIlI II1Il11l111II11IIl(byte[] var0, String var1) throws IOException {
      BufferedImage var2 = ImageIO.read(new ByteArrayInputStream(var0));
      if (var2 == null) {
         throw new IOException("картинка в буфере испорчена");
      } else {
         return l1I1IlllIlI(var2, var1);
      }
   }

   public static boolean I11l11lllllI11I111Il1() {
      return WinClipboard.lI1Il1ll1l1l11III();
   }

   public static boolean I1111lIlll1lI11IIl() {
      return WinClipboard.llIlI1I1Il1I();
   }

   public static II1Il11l111II11IIl.l1I1IlllIlI II1Il11l111II11IIl(NativeImage var0, String var1) throws IOException {
      int var2 = var0.getWidth();
      int var3 = var0.getHeight();
      BufferedImage var4 = new BufferedImage(var2, var3, 1);
      int[] var5 = new int[var2];

      for (int var6 = 0; var6 < var3; var6++) {
         for (int var7 = 0; var7 < var2; var7++) {
            var5[var7] = var0.getColorArgb(var7, var6) & 16777215;
         }

         var4.setRGB(0, var6, var2, 1, var5, 0, var2);
      }

      return l1I1IlllIlI(var4, var1);
   }

   private static String l1lll1lllI1I11(String var0) {
      int var1 = var0.lastIndexOf(46);
      String var2 = var1 > 0 ? var0.substring(0, var1) : var0;
      var2 = var2.replaceAll("[^\\p{L}\\p{N}._-]+", "_");
      return var2.isEmpty() ? "screenshot" : var2.substring(0, Math.min(60, var2.length()));
   }

   private static byte[] II1Il11l111II11IIl(BufferedImage var0, float var1) throws IOException {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      ImageWriter var3 = ImageIO.getImageWritersByFormatName("jpg").next();

      try (MemoryCacheImageOutputStream var4 = new MemoryCacheImageOutputStream(var2)) {
         var3.setOutput(var4);
         ImageWriteParam var5 = var3.getDefaultWriteParam();
         var5.setCompressionMode(2);
         var5.setCompressionQuality(var1);
         var3.write(null, new IIOImage(var0, null, null), var5);
      } finally {
         var3.dispose();
      }

      return var2.toByteArray();
   }

   private static byte[] l1I1IlllIlI(BufferedImage var0) throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      if (!ImageIO.write(var0, "png", var1)) {
         throw new IOException("не удалось сохранить картинку");
      } else {
         return var1.toByteArray();
      }
   }

   private static String safeName(String var0) {
      String var1 = var0.replaceAll("[^\\p{L}\\p{N}._-]+", "_");
      return var1.substring(0, Math.min(80, var1.length()));
   }

   public static void l1I1IlllIlI(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7,
      Color var8,
      Color var9,
      Color var10
   ) {
   }

   private static void IIllll1I1I() {
      while (lIIIllI1II1.size() > 24) {
         Entry var0 = lIIIllI1II1.entrySet().iterator().next();
         lIIIllI1II1.remove(var0.getKey());
         Identifier var1 = ((II1Il11l111II11IIl.IllI1l1l1)var0.getValue()).l111llI111I1I;
         if (var1 != null) {
            MinecraftClient.getInstance().getTextureManager().destroyTexture(var1);
         }
      }
   }

   private static NativeImage l1IIl11lI(byte[] var0) {
      try {
         BufferedImage var1 = ImageIO.read(new ByteArrayInputStream(var0));
         return var1 == null ? null : NativeImage.read(l1I1IlllIlI(II1Il11l111II11IIl(var1, 1280)));
      } catch (IOException | RuntimeException var2) {
         return null;
      }
   }

   private static boolean CancellableEvent(String var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var0.endsWith(".png") || var0.endsWith(".jpg") || var0.endsWith(".jpeg") || var0.endsWith(".bmp") || var0.endsWith(".gif");
      }
   }

   private II1Il11l111II11IIl() {
   }

   private static BufferedImage II1Il11l111II11IIl(BufferedImage var0, int var1) {
      int var2 = var0.getWidth();
      int var3 = var0.getHeight();
      double var4 = Math.min(1.0, (double)var1 / Math.max(var2, var3));
      int var6 = Math.max(1, (int)Math.round(var2 * var4));
      int var7 = Math.max(1, (int)Math.round(var3 * var4));
      if (var4 >= 1.0 && var0.getType() == 1) {
         return var0;
      }

      BufferedImage var8 = new BufferedImage(var6, var7, 1);
      Graphics2D var9 = var8.createGraphics();
      var9.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
      var9.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
      var9.setColor(Color.BLACK);
      var9.fillRect(0, 0, var6, var7);
      var9.drawImage(var0, 0, 0, var6, var7, null);
      var9.dispose();
      return var8;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static II1Il11l111II11IIl.l1I1IlllIlI II1Il11l111II11IIl(BufferedImage var0, String var1) throws IOException {
      return l1I1IlllIlI(var0, var1);
   }

   public static II1Il11l111II11IIl.II1Il11l111II11IIl_1 Ill111IlI11l(int var0) {
      WinClipboard.II1Il11l111II11IIl var1 = WinClipboard.Ill1IIlll1IIl1III1l1I11I1();
      if (!var1.isEmpty() && var0 > 0) {
         try {
            if (var1.lI11llll1I11II1() != null) {
               return new II1Il11l111II11IIl.II1Il11l111II11IIl_1(List.of(II1Il11l111II11IIl(var1.lI11llll1I11II1(), "clipboard")), null);
            }

            if (var1.image() != null) {
               return new II1Il11l111II11IIl.II1Il11l111II11IIl_1(List.of(II1Il11l111II11IIl(var1.image(), "clipboard")), null);
            }

            ArrayList var2 = new ArrayList();
            String var3 = null;

            for (Path var5 : var1.IlllIl1IIII()) {
               if (var2.size() >= var0) {
                  break;
               }

               if (!I1lIIII1III1lIlIl1l(var5)) {
                  var3 = "не поддерживается: " + var5.getFileName();
               } else {
                  try {
                     var2.add(MojangApi(var5));
                  } catch (IOException var7) {
                     var3 = var7.getMessage();
                  }
               }
            }

            return new II1Il11l111II11IIl.II1Il11l111II11IIl_1(var2, var2.isEmpty() ? var3 : null);
         } catch (IOException var8) {
            return new II1Il11l111II11IIl.II1Il11l111II11IIl_1(List.of(), var8.getMessage());
         }
      } else {
         return new II1Il11l111II11IIl.II1Il11l111II11IIl_1(List.of(), null);
      }
   }

   private static CompletableFuture<String> l1IIlllI1II11l() {
      String var0 = I111Illl11I11II1lIll1lll1llI;
      return !var0.isEmpty() && System.currentTimeMillis() - lIl1I11IlI1I < 3000000L
         ? CompletableFuture.completedFuture(var0)
         : l1IIl11lI.II1Il11l111II11IIl("/ticket/file_token", Map.of()).thenApply(var0x -> {
            String var1 = l1IIl11lI.II1Il11l111II11IIl(var0x, "dl", "");
            if (var1.isEmpty()) {
               throw new l1IIl11lI.l1I1IlllIlI("сайт не выдал ключ скачивания");
            }

            I111Illl11I11II1lIll1lll1llI = var1;
            lIl1I11IlI1I = System.currentTimeMillis();
            return var1;
         });
   }

   public static II1Il11l111II11IIl.l1I1IlllIlI ll1ll1l1I1lI() {
      try {
         Path var0 = MinecraftClient.getInstance().runDirectory.toPath().resolve("logs").resolve("latest.log");
         if (!Files.isRegularFile(var0)) {
            return null;
         }

         byte[] var1;
         try (RandomAccessFile var2 = new RandomAccessFile(var0.toFile(), "r")) {
            long var3 = var2.length();
            long var5 = Math.max(0L, var3 - 262144L);
            var1 = new byte[(int)(var3 - var5)];
            var2.seek(var5);
            var2.readFully(var1);
         }

         String[] var11 = new String(var1, StandardCharsets.UTF_8).split("\r?\n");
         ArrayDeque var12 = new ArrayDeque(400);

         for (int var4 = var11.length > 1 ? 1 : 0; var4 < var11.length; var4++) {
            if (var12.size() == 400) {
               var12.removeFirst();
            }

            var12.addLast(var11[var4]);
         }

         StringBuilder var13 = new StringBuilder();

         for (String var6 : var12) {
            String var7 = IIlI1lIII11lIIIllll1l1IlIII.matcher(var6).replaceAll("$1***");
            var13.append(Ill1111IIl.matcher(var7).replaceAll("$1$2***")).append('\n');
         }

         byte[] var15 = var13.toString().replace('\u0000', ' ').getBytes(StandardCharsets.UTF_8);
         return new II1Il11l111II11IIl.l1I1IlllIlI("latest.log", "text/plain", var15, 0, 0, null);
      } catch (IOException | RuntimeException var10) {
         return null;
      }
   }

   private static II1Il11l111II11IIl.l1I1IlllIlI l1I1IlllIlI(BufferedImage var0, String var1) throws IOException {
      BufferedImage var2 = II1Il11l111II11IIl(var0, 2560);
      byte[] var3 = l1I1IlllIlI(var2);
      String var4 = var1 + ".png";
      String var5 = "image/png";
      if (var3.length > 6291456) {
         var3 = II1Il11l111II11IIl(var2, 0.9F);
         var4 = var1 + ".jpg";
         var5 = "image/jpeg";
      }

      return new II1Il11l111II11IIl.l1I1IlllIlI(var4, var5, var3, var2.getWidth(), var2.getHeight(), l1I1IlllIlI(II1Il11l111II11IIl(var2, 360)));
   }

   public static II1Il11l111II11IIl.IllI1l1l1 I11ll1111lIl11I(String var0) {
      II1Il11l111II11IIl.IllI1l1l1 var1 = lIIIllI1II1.get(var0);
      if (var1 != null && var1.failed && System.currentTimeMillis() - var1.l1Il1IIl11ll1l1lI1I1I1I > 15000L) {
         lIIIllI1II1.remove(var0);
         var1 = null;
      }

      if (var1 != null) {
         return var1;
      }

      II1Il11l111II11IIl.IllI1l1l1 var2 = new II1Il11l111II11IIl.IllI1l1l1();
      lIIIllI1II1.put(var0, var2);
      IIllll1I1I();
      l1IIlllI1II11l()
         .thenCompose(
            var1x -> l1IIl11lI.MojangApi(
               "/ticket/file?dl=" + URLEncoder.encode(var1x, StandardCharsets.UTF_8) + "&path=" + URLEncoder.encode(var0, StandardCharsets.UTF_8), 25165824
            )
         )
         .thenApply(II1Il11l111II11IIl::l1IIl11lI)
         .whenComplete((var2x, var3) -> MinecraftClient.getInstance().execute(() -> {
            if (var3 == null && var2x != null) {
               if (lIIIllI1II1.get(var0) != var2) {
                  var2x.close();
               } else {
                  try {
                     Identifier var7 = Identifier.of("zenith", "bug_remote/" + Integer.toHexString(var0.hashCode()) + Long.toHexString(System.nanoTime()));
                     var2.width = var2x.getWidth();
                     var2.height = var2x.getHeight();
                     MinecraftClient.getInstance().getTextureManager().registerTexture(var7, new NativeImageBackedTexture(() -> "zenith-bug", var2x));
                     I111lIIlI1I1IIIl.smooth(var7);
                     var2.l111llI111I1I = var7;
                  } catch (Throwable var6) {
                     var2x.close();
                     var2.l1Il1IIl11ll1l1lI1I1I1I = System.currentTimeMillis();
                     var2.failed = true;
                  }
               }
            } else {
               var2.l1Il1IIl11ll1l1lI1I1I1I = System.currentTimeMillis();
               var2.failed = true;
               if (var3 != null && var3.getCause() instanceof l1IIl11lI.l1I1IlllIlI var4 && var4.I1II1lIIl11ll1() == 403) {
                  I111Illl11I11II1lIll1lll1llI = "";
               }
            }
         }));
      return var2;
   }

   public static II1Il11l111II11IIl.l1I1IlllIlI MojangApi(Path var0) throws IOException {
      String var1 = var0.getFileName().toString();
      String var2 = var1.toLowerCase(Locale.ROOT);
      if (IIIlI11l111Il1ll1I1l1I1lllll(var2)) {
         if (Files.size(var0) > 2097152L) {
            throw new IOException("файл больше 2 МБ: " + var1);
         }

         byte[] var10 = Files.readAllBytes(var0);

         for (byte var7 : var10) {
            if (var7 == 0) {
               throw new IOException("это не текстовый файл: " + var1);
            }
         }

         return new II1Il11l111II11IIl.l1I1IlllIlI(safeName(var1), "text/plain", var10, 0, 0, null);
      } else {
         if (!CancellableEvent(var2)) {
            throw new IOException("поддерживаются png, jpg, bmp, gif, txt и log");
         }

         if (Files.size(var0) > 33554432L) {
            throw new IOException("картинка больше 32 МБ: " + var1);
         }

         BufferedImage var3;
         try (InputStream var4 = Files.newInputStream(var0)) {
            var3 = ImageIO.read(var4);
         }

         if (var3 == null) {
            throw new IOException("не удалось прочитать " + var1);
         } else {
            return l1I1IlllIlI(var3, l1lll1lllI1I11(var1));
         }
      }
   }

   public static final class II1Il11l111II11IIl_1 {
      private final List<II1Il11l111II11IIl.l1I1IlllIlI> IIl11II1lII1ll11lIIl1;
      private final String lIlll1llIl;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public List<II1Il11l111II11IIl.l1I1IlllIlI> IlllIl1IIII() {
         return this.IIl11II1lII1ll11lIIl1;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl_1[" + "files=" + this.IIl11II1lII1ll11lIIl1 + ", " + "error=" + this.lIlll1llIl + "]";
      }

      public II1Il11l111II11IIl_1(List<II1Il11l111II11IIl.l1I1IlllIlI> var1, String var2) {
         this.IIl11II1lII1ll11lIIl1 = var1;
         this.lIlll1llIl = var2;
      }

      public boolean ModuleCategory() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return !this.IIl11II1lII1ll11lIIl1.isEmpty() || this.lIlll1llIl != null;
         }
      }

      public String error() {
         return this.lIlll1llIl;
      }
   }

   public static final class IllI1l1l1 {
      private volatile Identifier l111llI111I1I;
      private volatile boolean failed;
      private volatile long l1Il1IIl11ll1l1lI1I1I1I;
      private volatile int width = 1;
      private volatile int height = 1;
      private static final int __avt = 23070;

      public Identifier texture() {
         if (__avt == 23070) {
            return this.l111llI111I1I;
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean ButtonSetting() {
         if (__avt == 23070) {
            return this.failed;
         } else {
            throw new IllegalStateException();
         }
      }

      private static boolean IItIlI() {
         return false;
      }

      public boolean I111I1III11111IIIlIllll11ll() {
         return this.l111llI111I1I == null && !this.failed;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float ColorSetting() {
         return (float)this.width / Math.max(1, this.height);
      }
   }

   public static final class l1I1IlllIlI {
      private final String Il1llI1l11lIIIII1l1II;
      private final String I1ll1Ill1l1I1;
      private final byte[] IIlIl1llll11IIll;
      private final int width;
      private final int height;
      private final byte[] l1IIIIIlllIlIlI1111l1llIl1II;
      private Identifier l111llI111I1I;
      private boolean IllllII1l1IIIl1Il1lII;
      private static final int __avt = 23070;

      l1I1IlllIlI(String var1, String var2, byte[] var3, int var4, int var5, byte[] var6) {
         this.Il1llI1l11lIIIII1l1II = var1;
         this.I1ll1Ill1l1I1 = var2;
         this.IIlIl1llll11IIll = var3;
         this.width = var4;
         this.height = var5;
         this.l1IIIIIlllIlIlI1111l1llIl1II = var6;
      }

      public int width() {
         return this.width;
      }

      public byte[] ModuleInfo() {
         return this.IIlIl1llll11IIll;
      }

      public Identifier texture() {
         if (this.l1IIIIIlllIlIlI1111l1llIl1II != null && !this.IllllII1l1IIIl1Il1lII) {
            if (this.l111llI111I1I == null) {
               try {
                  NativeImage var1 = NativeImage.read(this.l1IIIIIlllIlIlI1111l1llIl1II);
                  Identifier var2 = Identifier.of(
                     "zenith", "bug_pending/" + Integer.toHexString(System.identityHashCode(this)) + Long.toHexString(System.nanoTime())
                  );
                  MinecraftClient.getInstance().getTextureManager().registerTexture(var2, new NativeImageBackedTexture(() -> "zenith-bug", var1));
                  I111lIIlI1I1IIIl.smooth(var2);
                  this.l111llI111I1I = var2;
               } catch (Throwable var3) {
                  this.IllllII1l1IIIl1Il1lII = true;
               }
            }

            return this.l111llI111I1I;
         } else {
            return null;
         }
      }

      public void release() {
         if (this.l111llI111I1I != null) {
            MinecraftClient.getInstance().getTextureManager().destroyTexture(this.l111llI111I1I);
            this.l111llI111I1I = null;
         }
      }

      public int height() {
         return this.height;
      }

      public String name() {
         if (__avt == 23070) {
            return this.Il1llI1l11lIIIII1l1II;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean Setting() {
         return this.l1IIIIIlllIlIlI1111l1llIl1II != null;
      }

      public String Module() {
         if (__avt == 23070) {
            return this.I1ll1Ill1l1I1;
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
