package org.zenith.base.cloud.site;

import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.WString;
import java.awt.image.BufferedImage;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

final class WinClipboard {
   private static final int I11llllI1I1lIl1Ill1ll1IIII1 = 8;
   private static final int IIlIl1I1IIII1I = 15;
   private static final int ll11Il1II1III1lIll11ll11lIIl = 17;
   private static final long l11llI1l1l11I1I11I = 67108864L;
   private static final int l1I1l1lIlIl1l1IlI1l11l = 16384;
   static final WinClipboard.II1Il11l111II11IIl I1lllI11lI1I11Il1Il11I11 = new WinClipboard.II1Il11l111II11IIl(null, null, List.of());
   private static volatile boolean loaded;
   private static WinClipboard.User32 III1ll11Il;
   private static WinClipboard.Kernel32 IllIIlIl11llIIlIIl1;
   private static WinClipboard.Shell32 lIll1l1II1I1Il11111lII;
   private static final int __avt = __aetherealVaultGate();

   private static synchronized boolean IIll111I1I1I() {
      if (__avt == 23070) {
         if (loaded) {
            return III1ll11Il != null;
         }

         loaded = true;

         try {
            III1ll11Il = (WinClipboard.User32)Native.load("user32", WinClipboard.User32.class);
            IllIIlIl11llIIlIIl1 = (WinClipboard.Kernel32)Native.load("kernel32", WinClipboard.Kernel32.class);
            lIll1l1II1I1Il11111lII = (WinClipboard.Shell32)Native.load("shell32", WinClipboard.Shell32.class);
         } catch (Throwable var1) {
            III1ll11Il = null;
         }

         return III1ll11Il != null;
      } else {
         throw new IllegalStateException();
      }
   }

   static WinClipboard.II1Il11l111II11IIl Ill1IIlll1IIl1III1l1I11I1() {
      if (!lI1Il1ll1l1l11III()) {
         return I1lllI11lI1I11Il1Il11I11;
      }

      boolean var0 = false;

      for (int var1 = 0; var1 < 5 && !(var0 = III1ll11Il.OpenClipboard(null)); var1++) {
         try {
            Thread.sleep(15L);
         } catch (InterruptedException var11) {
            Thread.currentThread().interrupt();
            return I1lllI11lI1I11Il1Il11I11;
         }
      }

      if (!var0) {
         return I1lllI11lI1I11Il1Il11I11;
      }

      try {
         if (III1ll11Il.IsClipboardFormatAvailable(15)) {
            List var12 = II1Il11l111II11IIl(III1ll11Il.GetClipboardData(15));
            if (!var12.isEmpty()) {
               return new WinClipboard.II1Il11l111II11IIl(null, null, var12);
            }
         }

         int var13 = III1ll11Il.RegisterClipboardFormatW(new WString("PNG"));
         if (var13 != 0 && III1ll11Il.IsClipboardFormatAvailable(var13)) {
            byte[] var2 = l1I1IlllIlI(III1ll11Il.GetClipboardData(var13));
            if (var2 != null && var2.length > 8 && (var2[0] & 255) == 137 && var2[1] == 80) {
               return new WinClipboard.II1Il11l111II11IIl(var2, null, List.of());
            }
         }

         int var14 = III1ll11Il.IsClipboardFormatAvailable(17) ? 17 : (III1ll11Il.IsClipboardFormatAvailable(8) ? 8 : 0);
         if (var14 != 0) {
            BufferedImage var3 = Animation(l1I1IlllIlI(III1ll11Il.GetClipboardData(var14)));
            if (var3 != null) {
               return new WinClipboard.II1Il11l111II11IIl(null, var3, List.of());
            }
         }

         return I1lllI11lI1I11Il1Il11I11;
      } catch (Throwable var9) {
         return I1lllI11lI1I11Il1Il11I11;
      } finally {
         III1ll11Il.CloseClipboard();
      }
   }

   private static int IllI1l1l1(int var0, int var1) {
      if (var1 == 0) {
         return 0;
      }

      int var2 = Integer.numberOfTrailingZeros(var1);
      int var3 = Integer.bitCount(var1);
      int var4 = (var0 & var1) >>> var2;
      return var3 >= 8 ? var4 >>> var3 - 8 : var4 * 255 / ((1 << var3) - 1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static boolean lI1Il1ll1l1l11III() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win") && IIll111I1I1I();
      }
   }

   static boolean llIlI1I1Il1I() {
      if (lI1Il1ll1l1l11III() && III1ll11Il.OpenClipboard(null)) {
         try {
            if (!III1ll11Il.IsClipboardFormatAvailable(15) && !III1ll11Il.IsClipboardFormatAvailable(17) && !III1ll11Il.IsClipboardFormatAvailable(8)) {
               int var0 = III1ll11Il.RegisterClipboardFormatW(new WString("PNG"));
               return var0 != 0 && III1ll11Il.IsClipboardFormatAvailable(var0);
            } else {
               return true;
            }
         } catch (Throwable var5) {
            return false;
         } finally {
            III1ll11Il.CloseClipboard();
         }
      } else {
         return false;
      }
   }

   static BufferedImage Animation(byte[] var0) {
      if (var0 != null && var0.length >= 40) {
         ByteBuffer var1 = ByteBuffer.wrap(var0).order(ByteOrder.LITTLE_ENDIAN);
         int var2 = var1.getInt(0);
         int var3 = var1.getInt(4);
         int var4 = var1.getInt(8);
         int var5 = var1.getShort(14) & '\uffff';
         int var6 = var1.getInt(16);
         int var7 = var1.getInt(32);
         int var8 = Math.abs(var4);
         if (var2 >= 40 && var3 > 0 && var8 > 0 && var3 <= 16384 && var8 <= 16384 && (var5 == 24 || var5 == 32) && (var6 == 0 || var6 == 3)) {
            int var9 = 16711680;
            int var10 = 65280;
            int var11 = 255;
            long var12 = var2;
            if (var6 == 3) {
               if (var2 == 40) {
                  if (var0.length < 52) {
                     return null;
                  }

                  var12 += 12L;
               }

               var9 = var1.getInt(40);
               var10 = var1.getInt(44);
               var11 = var1.getInt(48);
            }

            var12 += Math.max(0, var7) * 4L;
            long var14 = ((long)var3 * var5 + 31L) / 32L * 4L;
            if (var12 + var14 * var8 > var0.length) {
               return null;
            }

            boolean var16 = var4 > 0;
            BufferedImage var17 = new BufferedImage(var3, var8, 1);
            int[] var18 = new int[var3];

            for (int var19 = 0; var19 < var8; var19++) {
               int var20 = var16 ? var8 - 1 - var19 : var19;
               int var21 = (int)(var12 + var14 * var20);

               for (int var22 = 0; var22 < var3; var22++) {
                  if (var5 == 24) {
                     int var23 = var21 + var22 * 3;
                     var18[var22] = (var0[var23 + 2] & 255) << 16 | (var0[var23 + 1] & 255) << 8 | var0[var23] & 255;
                  } else {
                     int var25 = var1.getInt(var21 + var22 * 4);
                     var18[var22] = IllI1l1l1(var25, var9) << 16 | IllI1l1l1(var25, var10) << 8 | IllI1l1l1(var25, var11);
                  }
               }

               var17.setRGB(0, var19, var3, 1, var18, 0, var3);
            }

            return var17;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static byte[] l1I1IlllIlI(Pointer var0) {
      if (var0 == null) {
         return null;
      }

      long var1 = IllIIlIl11llIIlIIl1.GlobalSize(var0);
      if (var1 > 0L && var1 <= 67108864L) {
         Pointer var3 = IllIIlIl11llIIlIIl1.GlobalLock(var0);
         if (var3 == null) {
            return null;
         }

         try {
            return var3.getByteArray(0L, (int)var1);
         } finally {
            IllIIlIl11llIIlIIl1.GlobalUnlock(var0);
         }
      } else {
         return null;
      }
   }

   private WinClipboard() {
   }

   private static List<Path> II1Il11l111II11IIl(Pointer var0) {
      if (var0 == null) {
         return List.of();
      }

      int var1 = lIll1l1II1I1Il11111lII.DragQueryFileW(var0, -1, null, 0);
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < Math.min(var1, 16); var3++) {
         int var4 = lIll1l1II1I1Il11111lII.DragQueryFileW(var0, var3, null, 0);
         if (var4 > 0 && var4 <= 32767) {
            char[] var5 = new char[var4 + 1];
            lIll1l1II1I1Il11111lII.DragQueryFileW(var0, var3, var5, var5.length);

            try {
               var2.add(Path.of(new String(var5, 0, var4)));
            } catch (RuntimeException var7) {
            }
         }
      }

      return var2;
   }

   public static final class II1Il11l111II11IIl {
      private final byte[] lII111IlII1I11llIl1;
      private final BufferedImage lII111I1lIlIIIl;
      private final List<Path> I11ll1llII11Il11I1I;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      boolean isEmpty() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.lII111IlII1I11llIl1 == null && this.lII111I1lIlIIIl == null && this.I11ll1llII11Il11I1I.isEmpty();
         }
      }

      public byte[] lI11llll1I11II1() {
         return this.lII111IlII1I11llIl1;
      }

      public List<Path> IlllIl1IIII() {
         return this.I11ll1llII11Il11I1I;
      }

      public BufferedImage image() {
         return this.lII111I1lIlIIIl;
      }

      II1Il11l111II11IIl(byte[] var1, BufferedImage var2, List<Path> var3) {
         this.lII111IlII1I11llIl1 = var1;
         this.lII111I1lIlIIIl = var2;
         this.I11ll1llII11Il11I1I = var3;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "png=" + this.lII111IlII1I11llIl1 + ", " + "image=" + this.lII111I1lIlIIIl + ", " + "files=" + this.I11ll1llII11Il11I1I + "]";
      }
   }

   interface Kernel32 extends Library {
      Pointer GlobalLock(Pointer var1);

      boolean GlobalUnlock(Pointer var1);

      long GlobalSize(Pointer var1);
   }

   interface Shell32 extends Library {
      int DragQueryFileW(Pointer var1, int var2, char[] var3, int var4);
   }

   interface User32 extends Library {
      boolean OpenClipboard(Pointer var1);

      boolean CloseClipboard();

      boolean IsClipboardFormatAvailable(int var1);

      Pointer GetClipboardData(int var1);

      int RegisterClipboardFormatW(WString var1);
   }
}
