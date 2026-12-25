package org.zenith.base.scripting;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;

public final class II1Il11l111II11IIl {
   public static final int IllIII1lIlIlI = 16384;
   public static final long l1ll1ll1l11lI = 41943040L;
   private static final int __avt = 23070;

   public static BufferedImage l1I1IlllIlI(byte[] var0, int var1) throws IOException {
      try (ImageInputStream var2 = ImageIO.createImageInputStream(new ByteArrayInputStream(var0))) {
         if (var2 == null) {
            throw new IOException("не удалось прочитать картинку");
         }

         Iterator var3 = ImageIO.getImageReaders(var2);
         if (!var3.hasNext()) {
            throw new IOException("неизвестный формат картинки (png, jpg, gif, bmp)");
         }

         ImageReader var4 = (ImageReader)var3.next();

         try {
            var4.setInput(var2, true, true);
            int var5 = var4.getWidth(0);
            int var6 = var4.getHeight(0);
            lIIIlI1III1(var5, var6);
            ImageReadParam var7 = var4.getDefaultReadParam();
            int var8 = Math.max(1, (int)Math.ceil((double)Math.max(var5, var6) / var1));
            if (var8 > 1) {
               var7.setSourceSubsampling(var8, var8, 0, 0);
            }

            BufferedImage var9 = var4.read(0, var7);
            if (var9 == null) {
               throw new IOException("не удалось прочитать картинку");
            } else {
               return var9;
            }
         } finally {
            var4.dispose();
         }
      }
   }

   public static int[] lI1IlIl1I11II111l11l(byte[] var0) throws IOException {
      if (__avt == 23070) {
         try (ImageInputStream var1 = ImageIO.createImageInputStream(new ByteArrayInputStream(var0))) {
            if (var1 == null) {
               throw new IOException("не удалось прочитать картинку");
            }

            Iterator var2 = ImageIO.getImageReaders(var1);
            if (!var2.hasNext()) {
               throw new IOException("неизвестный формат картинки (png, jpg, gif, bmp)");
            }

            ImageReader var3 = (ImageReader)var2.next();

            try {
               var3.setInput(var1, true, true);
               return new int[]{var3.getWidth(0), var3.getHeight(0)};
            } finally {
               var3.dispose();
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static void l1IIIIl1lII1IlIIIll1(byte[] var0) throws IOException {
      if (__avt == 23070) {
         int[] var1 = lI1IlIl1I11II111l11l(var0);
         lIIIlI1III1(var1[0], var1[1]);
      } else {
         throw new IllegalStateException();
      }
   }

   public static void lIIIlI1III1(int var0, int var1) throws IOException {
      if (var0 <= 0 || var1 <= 0 || var0 > 16384 || var1 > 16384 || (long)var0 * var1 > 41943040L) {
         throw new IOException("картинка слишком большая: " + var0 + "×" + var1 + " (до 16384 по стороне и 40 Мпикс)");
      }
   }

   private II1Il11l111II11IIl() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
