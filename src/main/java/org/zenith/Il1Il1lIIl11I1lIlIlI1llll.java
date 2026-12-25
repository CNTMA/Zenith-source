package org.zenith;

import com.sun.jna.platform.win32.Crypt32Util;
import java.io.File;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Base64;
import java.util.Locale;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
public final class Il1Il1lIIl11I1lIlIlI1llll {
   private static final long Hf = 604800000L;
   private static volatile byte[] Hg;
   private static volatile boolean Hh;
   private static final int __avt = 23070;

   private static void SkullItemFilter(byte[] var0) {
      if (l1II1IllllIl1lI1lII()) {
         File var1 = file();
         if (var1 != null) {
            try {
               byte[] var2 = new byte[8 + var0.length];
               long var3 = System.currentTimeMillis();

               for (int var5 = 0; var5 < 8; var5++) {
                  var2[var5] = (byte)(var3 >>> 8 * (7 - var5));
               }

               System.arraycopy(var0, 0, var2, 8, var0.length);
               byte[] var7 = Crypt32Util.cryptProtectData(var2);
               Files.write(var1.toPath(), var7);
               Arrays.fill(var2, (byte)0);
            } catch (Throwable var6) {
            }
         }
      }
   }

   public static byte[] I1ll1lII11() {
      if (__avt == 23070) {
         byte[] var0 = Hg;
         if (var0 != null) {
            return var0;
         }

         if (!Hh) {
            synchronized (Il1Il1lIIl11I1lIlIlI1llll.class) {
               if (!Hh) {
                  Hh = true;
                  byte[] var2 = I1I1I11lllIl1l();
                  if (var2 != null) {
                     Hg = var2;
                  }
               }
            }
         }

         return Hg;
      } else {
         throw new IllegalStateException();
      }
   }

   private static byte[] I1I1I11lllIl1l() {
      if (!l1II1IllllIl1lI1lII()) {
         return null;
      }

      File var0 = file();
      if (var0 != null && var0.isFile()) {
         try {
            byte[] var1 = Files.readAllBytes(var0.toPath());
            byte[] var2 = Crypt32Util.cryptUnprotectData(var1);
            if (var2.length <= 8) {
               return null;
            }

            long var3 = 0L;

            for (int var5 = 0; var5 < 8; var5++) {
               var3 = var3 << 8 | var2[var5] & 255L;
            }

            if (System.currentTimeMillis() - var3 > 604800000L) {
               return null;
            }

            byte[] var7 = Arrays.copyOfRange(var2, 8, var2.length);
            Arrays.fill(var2, (byte)0);
            return var7.length != 16 && var7.length != 24 && var7.length != 32 ? null : var7;
         } catch (Throwable var6) {
            return null;
         }
      } else {
         return null;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void ModuleInfo(String var0) {
      if (__avt == 23070) {
         if (var0 != null && !var0.isBlank()) {
            byte[] var1 = l1l111I11I1I(var0);
            if (var1 != null) {
               Hg = var1;
               SkullItemFilter(var1);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static File file() {
      File var0 = II1Il11l111II11IIl.lIIl11l111lIIl1ll;
      return var0 == null ? null : new File(var0, "mk.bin");
   }

   private static byte[] l1l111I11I1I(String var0) {
      try {
         byte[] var1 = Base64.getDecoder().decode(var0.trim());
         return var1.length != 16 && var1.length != 24 && var1.length != 32 ? null : var1;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   private static boolean l1II1IllllIl1lI1lII() {
      return System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win");
   }

   private Il1Il1lIIl11I1lIlIlI1llll() {
   }
}
