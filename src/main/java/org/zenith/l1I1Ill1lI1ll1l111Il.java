package org.zenith;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.MemoryCacheImageOutputStream;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;

public final class l1I1Ill1lI1ll1l111Il {
   public static final int l1I1IlIIIIIIlI1II1I1l1l1lI1l = 1568;
   public static final long Illl1II1llI11IIl = 25165824L;
   private static final Map<String, Identifier> I1I1Il1III1IlI1ll1IlIIl = new ConcurrentHashMap<>();
   private static final Map<String, int[]> IIl1Il11l1l11lllIl1IIl11 = new ConcurrentHashMap<>();
   private static final Set<String> lI1l111I1IIIlll = ConcurrentHashMap.newKeySet();
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static Identifier l1l1Il1Il1l11II(String var0) {
      Identifier var1 = I1I1Il1III1IlI1ll1IlIIl.get(var0);
      if (var1 != null) {
         return var1;
      }

      if (lI1l111I1IIIlll.contains(var0)) {
         return null;
      }

      Path var2 = IIIll1I1lI1lllIIIIl1lI().resolve(var0);
      if (!Files.isRegularFile(var2)) {
         lI1l111I1IIIlll.add(var0);
         return null;
      }

      NativeImage var3 = null;

      try (InputStream var4 = Files.newInputStream(var2)) {
         var3 = NativeImage.read(var4);
         int var5 = var3.getWidth();
         int var6 = var3.getHeight();
         Identifier var7 = Identifier.of("zenith", "ai_image/" + var0.replace(".png", "").toLowerCase(Locale.ROOT));
         MinecraftClient.getInstance().getTextureManager().registerTexture(var7, new NativeImageBackedTexture(() -> "zenith-ai", var3));
         var3 = null;
         IIl1Il11l1l11lllIl1IIl11.put(var0, new int[]{var5, var6});
         I1I1Il1III1IlI1ll1IlIIl.put(var0, var7);
         return var7;
      } catch (Exception var11) {
         if (var3 != null) {
            var3.close();
         }

         lI1l111I1IIIlll.add(var0);
         return null;
      }
   }

   private static String lIIl11l111lIIl1ll(BufferedImage var0) throws IOException {
      BufferedImage var1 = II1Il11l111II11IIl(var0, 1568, 2);
      Files.createDirectories(IIIll1I1lI1lllIIIIl1lI());
      String var2 = UUID.randomUUID().toString().substring(0, 12) + ".png";
      ImageIO.write(var1, "png", IIIll1I1lI1lllIIIIl1lI().resolve(var2).toFile());
      return var2;
   }

   private l1I1Ill1lI1ll1l111Il() {
   }

   public static boolean I1lIIII1III1lIlIl1l(Path var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      String var1 = var0.getFileName().toString().toLowerCase(Locale.ROOT);
      return var1.endsWith(".png")
         || var1.endsWith(".jpg")
         || var1.endsWith(".jpeg")
         || var1.endsWith(".gif")
         || var1.endsWith(".bmp")
         || var1.endsWith(".webp");
   }

   public static String IllI1l1l1(NativeImage var0) throws IOException {
      BufferedImage var1 = new BufferedImage(var0.getWidth(), var0.getHeight(), 2);

      for (int var2 = 0; var2 < var0.getHeight(); var2++) {
         for (int var3 = 0; var3 < var0.getWidth(); var3++) {
            var1.setRGB(var3, var2, var0.getColorArgb(var3, var2));
         }
      }

      return lIIl11l111lIIl1ll(var1);
   }

   public static int[] l1lIII1I1l(String var0) {
      return IIl1Il11l1l11lllIl1IIl11.getOrDefault(var0, new int[]{1, 1});
   }

   public static String StoreManager(Path var0) throws IOException {
      if (Files.size(var0) > 25165824L) {
         throw new IOException("картинка больше 24 МБ");
      }

      BufferedImage var1;
      try (InputStream var2 = Files.newInputStream(var0)) {
         var1 = ImageIO.read(var2);
      }

      if (var1 == null) {
         throw new IOException("не удалось прочитать " + var0.getFileName() + " (png, jpg, gif, bmp)");
      } else {
         return lIIl11l111lIIl1ll(var1);
      }
   }

   public static Path l1Il1IlI1IllIl1I(String var0) {
      return IIIll1I1lI1lllIIIIl1lI().resolve(var0);
   }

   public static lIIlIIl11Ill1l1l1IIIIII.l1I1IlllIlI l111lIl1l11lll11Ill11Il1111II1(String var0) throws IOException {
      Path var1 = IIIll1I1lI1lllIIIIl1lI().resolve(var0);
      BufferedImage var2 = ImageIO.read(var1.toFile());
      if (var2 == null) {
         throw new IOException("картинка " + var0 + " испорчена");
      }

      BufferedImage var3 = II1Il11l111II11IIl(var2, 1568, 1);
      ByteArrayOutputStream var4 = new ByteArrayOutputStream();
      ImageWriter var5 = ImageIO.getImageWritersByFormatName("jpg").next();

      try (MemoryCacheImageOutputStream var6 = new MemoryCacheImageOutputStream(var4)) {
         var5.setOutput(var6);
         ImageWriteParam var7 = var5.getDefaultWriteParam();
         var7.setCompressionMode(2);
         var7.setCompressionQuality(0.85F);
         var5.write(null, new IIOImage(var3, null, null), var7);
      } finally {
         var5.dispose();
      }

      return new lIIlIIl11Ill1l1l1IIIIII.l1I1IlllIlI("image/jpeg", Base64.getEncoder().encodeToString(var4.toByteArray()));
   }

   public static Path IIIll1I1lI1lllIIIIl1lI() {
      if (__avt == 23070) {
         return II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().resolve("ai-chats").resolve("images");
      } else {
         throw new IllegalStateException();
      }
   }

   public static void lIIl11l111lIIl1ll(Collection<String> var0) {
      if (!var0.isEmpty()) {
         List var1 = List.copyOf(var0);
         MinecraftClient var2 = MinecraftClient.getInstance();
         var2.execute(() -> {
            for (String var3 : var1) {
               Identifier var4 = I1I1Il1III1IlI1ll1IlIIl.remove(var3);
               IIl1Il11l1l11lllIl1IIl11.remove(var3);
               lI1l111I1IIIlll.remove(var3);
               if (var4 != null) {
                  var2.getTextureManager().destroyTexture(var4);
               }
            }
         });
      }
   }

   public static String l1l1Il1Il1l11II(BufferedImage var0) {
      return null;
   }

   private static BufferedImage II1Il11l111II11IIl(BufferedImage var0, int var1, int var2) {
      int var3 = var0.getWidth();
      int var4 = var0.getHeight();
      double var5 = Math.min(1.0, (double)var1 / Math.max(var3, var4));
      int var7 = Math.max(1, (int)Math.round(var3 * var5));
      int var8 = Math.max(1, (int)Math.round(var4 * var5));
      BufferedImage var9 = new BufferedImage(var7, var8, var2);
      Graphics2D var10 = var9.createGraphics();
      var10.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
      var10.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
      if (var2 == 1) {
         var10.setColor(Color.BLACK);
         var10.fillRect(0, 0, var7, var8);
      }

      var10.drawImage(var0, 0, 0, var7, var8, null);
      var10.dispose();
      return var9;
   }
}
