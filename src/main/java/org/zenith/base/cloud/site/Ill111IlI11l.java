package org.zenith.base.cloud.site;

import com.sun.jna.platform.win32.Crypt32Util;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Ill111IlI11l {
   private static final String IlIllI1lI11Ill11llII1111l = "zenith.site.token";
   private static final String lII1II11IIIII1 = "ZENITH_SITE_TOKEN";
   private static final int l1IlIIllIIl1I1IlII1ll1III1I11 = 8;
   private static final int llI1I11llIIl1lIII1I11IlllI = 4096;
   private static final long lllll1I1l1lIIIllII1IIIl11I = 10000L;
   private static final Logger lII1IlIll11 = LoggerFactory.getLogger("Zenith/Site");
   private static volatile String lIll1Il1111l1ll1l1Il = "";
   private static volatile long ll1lII11I1II1Il;
   private static volatile Path ll11llIlIIlIIll111l111l;
   private static volatile long l1Il1I1I1lIlI1I1I1l1l11;
   private static final Set<String> l1III111I1II1I = ConcurrentHashMap.newKeySet();
   private static volatile Method[] Il111lI1lllIIIIll11Il1IIlI;
   private static final int __avt = __aetherealVaultGate();

   private static Path Il1IlIIllI1l1IIll() {
      String var0 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);

      try {
         if (var0.contains("win")) {
            String var4 = System.getenv("LOCALAPPDATA");
            return var4 != null && !var4.isBlank() ? Path.of(var4) : null;
         } else {
            String var1 = System.getProperty("user.home", "");
            if (var1.isBlank()) {
               return null;
            } else if (!var0.contains("mac") && !var0.contains("darwin")) {
               String var2 = System.getenv("XDG_DATA_HOME");
               return var2 != null && !var2.isBlank() ? Path.of(var2) : Path.of(var1, ".local", "share");
            } else {
               return Path.of(var1, "Library", "Application Support");
            }
         }
      } catch (RuntimeException var3) {
         return null;
      }
   }

   private static String Ill111IlI11l(Path var0) {
      if (!System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win")) {
         return "";
      }

      try {
         if (Files.isReadable(var0) && Files.size(var0) <= 16384L) {
            long var1 = Files.getLastModifiedTime(var0).toMillis();
            byte[] var3 = Crypt32Util.cryptUnprotectData(Files.readAllBytes(var0), null, 1, null);
            String var4 = IIIlll111l111(new String(var3, StandardCharsets.UTF_8), var0.getFileName().toString());
            Arrays.fill(var3, (byte)0);
            if (!var4.isEmpty()) {
               ll11llIlIIlIIll111l111l = var0;
               l1Il1I1I1lIlI1I1I1l1l11 = var1;
            }

            return var4;
         } else {
            return "";
         }
      } catch (Throwable var5) {
         if (l1III111I1II1I.add("session.bin:error")) {
            lII1IlIll11.warn("Сайт: session.bin лаунчера не расшифровался ({})", var5.getClass().getSimpleName());
         }

         return "";
      }
   }

   public static void ll1lI1l111lllllI1() {
      synchronized (Ill111IlI11l.class) {
         lIll1Il1111l1ll1l1Il = "";
         ll1lII11I1II1Il = 0L;
         ll11llIlIIlIIll111l111l = null;
         l1Il1I1I1lIlI1I1I1l1l11 = 0L;
      }
   }

   private static long Animation(Path var0) {
      if (__avt == 23070) {
         try {
            return Files.isRegularFile(var0) ? Files.getLastModifiedTime(var0).toMillis() : -1L;
         } catch (Exception var2) {
            return -1L;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static String I1lI1lI11I11l1111() {
      try {
         File var0 = org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll;
         return var0 == null ? "" : I1l11IIlIIIll1l1lI1II(var0.toPath().resolve("site-token.txt"));
      } catch (Throwable var1) {
         return "";
      }
   }

   private static String llIlIl1lllI1III1I() {
      for (Method var3 : lI1Il11I1IIlII1IIIlI111lI11()) {
         try {
            Object var4 = var3.invoke(null);
            String var5 = IIIlll111l111(var4 == null ? "" : var4.toString(), "protection");
            if (!var5.isEmpty()) {
               return var5;
            }
         } catch (ReflectiveOperationException | RuntimeException var6) {
         }
      }

      return "";
   }

   private Ill111IlI11l() {
   }

   public static String l111IlI1l1lII1III1Il() {
      if (__avt == 23070) {
         String var0 = lIll1Il1111l1ll1l1Il;
         long var1 = System.currentTimeMillis();
         if (!var0.isEmpty()) {
            if (ll11llIlIIlIIll111l111l != null && var1 - ll1lII11I1II1Il >= 10000L) {
               synchronized (Ill111IlI11l.class) {
                  if (System.currentTimeMillis() - ll1lII11I1II1Il < 10000L) {
                     return lIll1Il1111l1ll1l1Il;
                  }

                  ll1lII11I1II1Il = System.currentTimeMillis();
                  Path var4 = ll11llIlIIlIIll111l111l;
                  if (var4 != null && Animation(var4) != l1Il1I1I1lIlI1I1I1l1l11) {
                     lIll1Il1111l1ll1l1Il = ll1111llIII1IIIlll111II1I11();
                  }

                  return lIll1Il1111l1ll1l1Il;
               }
            } else {
               return var0;
            }
         } else {
            if (var1 - ll1lII11I1II1Il < 10000L) {
               return "";
            }

            synchronized (Ill111IlI11l.class) {
               if (!lIll1Il1111l1ll1l1Il.isEmpty()) {
                  return lIll1Il1111l1ll1l1Il;
               }

               ll1lII11I1II1Il = System.currentTimeMillis();
               lIll1Il1111l1ll1l1Il = ll1111llIII1IIIlll111II1I11();
               return lIll1Il1111l1ll1l1Il;
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static String I1l11IIlIIIll1l1lI1II(Path var0) {
      try {
         if (!Files.isReadable(var0)) {
            return "";
         }

         if (Files.size(var0) > 4160L) {
            lI1IlIl1I11II111l11l(var0.getFileName().toString(), "файл " + Files.size(var0) + " байт");
            return "";
         }

         long var1 = Files.getLastModifiedTime(var0).toMillis();
         String var3 = IIIlll111l111(new String(Files.readAllBytes(var0), StandardCharsets.UTF_8), var0.getFileName().toString());
         if (!var3.isEmpty()) {
            ll11llIlIIlIIll111l111l = var0;
            l1Il1I1I1lIlI1I1I1l1l11 = var1;
         }

         return var3;
      } catch (Exception var4) {
         return "";
      }
   }

   private static String IIIlll111l111(String var0, String var1) {
      if (var0 == null) {
         return "";
      }

      String var2 = var0.strip();
      if (var2.isEmpty()) {
         return "";
      }

      if (var2.length() >= 8 && var2.length() <= 4096) {
         for (int var3 = 0; var3 < var2.length(); var3++) {
            char var4 = var2.charAt(var3);
            if (var4 <= ' ' || var4 > '~') {
               lI1IlIl1I11II111l11l(var1, "непечатаемый символ, длина " + var2.length());
               return "";
            }
         }

         return var2;
      } else {
         lI1IlIl1I11II111l11l(var1, "длина " + var2.length());
         return "";
      }
   }

   private static Method[] lI1Il11I1IIlII1IIIlI111lI11() {
      Method[] var0 = Il111lI1lllIIIIll11Il1IIlI;
      if (var0 != null) {
         return var0;
      }

      ArrayList var1 = new ArrayList();

      try {
         Class var2 = Class.forName("project.weye.Session");

         for (String var6 : new String[]{"getToken", "getSessionToken", "token"}) {
            try {
               var1.add(var2.getMethod(var6));
            } catch (ReflectiveOperationException | RuntimeException var8) {
            }
         }
      } catch (ReflectiveOperationException | RuntimeException var9) {
      }

      var0 = var1.toArray(new Method[0]);
      Il111lI1lllIIIIll11Il1IIlI = var0;
      return var0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean llIII11l1lllIl() {
      return l111IlI1l1lII1III1Il().length() >= 8;
   }

   private static void lI1IlIl1I11II111l11l(String var0, String var1) {
      if (l1III111I1II1I.add(var0)) {
         lII1IlIll11.warn("Сайт: токен сессии из {} отвергнут ({})", var0, var1);
      }
   }

   private static String ll1111llIII1IIIlll111II1I11() {
      ll11llIlIIlIIll111l111l = null;
      l1Il1I1I1lIlI1I1I1l1l11 = 0L;
      String var0 = IIIlll111l111(System.getProperty("zenith.site.token", ""), "property");
      if (!var0.isEmpty()) {
         return var0;
      }

      var0 = IIIlll111l111(System.getenv("ZENITH_SITE_TOKEN"), "environment");
      if (!var0.isEmpty()) {
         return var0;
      }

      var0 = llIlIl1lllI1III1I();
      if (!var0.isEmpty()) {
         return var0;
      }

      var0 = IIII1IlIlI1l1l1lIllI1lIlIII();
      return !var0.isEmpty() ? var0 : I1lI1lI11I11l1111();
   }

   private static String IIII1IlIlI1l1l1lIllI1lIlIII() {
      Path var0 = Il1IlIIllI1l1IIll();
      if (var0 == null) {
         return "";
      }

      Path var1 = var0.resolve("Zenith-Launcher");
      String var2 = I1l11IIlIIIll1l1lI1II(var1.resolve("session.token"));
      return !var2.isEmpty() ? var2 : Ill111IlI11l(var1.resolve("session.bin"));
   }
}
