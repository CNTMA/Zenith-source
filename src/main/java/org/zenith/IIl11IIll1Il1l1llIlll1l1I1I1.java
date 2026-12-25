package org.zenith;

import java.lang.management.ManagementFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

public final class IIl11IIll1Il1l1llIlll1l1I1I1 {
   private static final int __avt = 23070;

   static boolean l1I1IlllIlI(String var0, String var1, int var2) {
      if (__avt == 23070) {
         if (var0 == null) {
            return false;
         }

         Path var3 = Path.of(var0);
         if (!Files.isDirectory(var3)) {
            return false;
         }

         String var4 = var1.toLowerCase(Locale.ROOT);

         try (Stream var5 = Files.walk(var3, var2)) {
            return var5.anyMatch(var1x -> var1x.getFileName() != null && var1x.getFileName().toString().toLowerCase(Locale.ROOT).contains(var4));
         } catch (Throwable var10) {
            return false;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean I1l11IIlIIIll1l1lI1II(lIIl1IIllI1llll1llIlII var0) {
      return IlIll11I1lll1II1llI1I1II("qiling") || IlIll11I1lll1II1llI1I1II("angr") || IlIll11I1lll1II1llI1I1II("triton");
   }

   public static boolean l1IIIIl1lII1IlIIIll1(lIIl1IIllI1llll1llIlII var0) {
      return false;
   }

   public static boolean lI1IlIl1I11II111l11l(lIIl1IIllI1llll1llIlII var0) {
      try {
         ProcessHandle var1 = ProcessHandle.current().parent().orElse(null);
         if (var1 == null) {
            return false;
         }

         String var2 = var1.info().command().orElse("").toLowerCase(Locale.ROOT);
         return var2.isEmpty()
            ? false
            : !var2.contains("zenith") && !var2.contains("launcher") && !var2.contains("wrunner") && !var2.contains("javaw") && !var2.endsWith("java.exe");
      } catch (Throwable var3) {
         return false;
      }
   }

   public static boolean Ill111IlI11l(lIIl1IIllI1llll1llIlII var0) {
      return IlIll11I1lll1II1llI1I1II("keystone");
   }

   public static boolean IllI1l1l1(lIIl1IIllI1llll1llIlII var0) {
      return false;
   }

   static boolean IlIll11I1lll1II1llI1I1II(String var0) {
      String var1 = IlIl1llIlI11IllI11IIIII11l111I("LOCALAPPDATA");
      String var2 = IlIl1llIlI11IllI11IIIII11l111I("USERPROFILE");
      String var3 = IlIl1llIlI11IllI11IIIII11l111I("APPDATA");
      String[] var4 = new String[]{
         var1 == null ? null : var1 + "\\Programs\\Python",
         var2 == null ? null : var2 + "\\.local\\lib",
         var3 == null ? null : var3 + "\\Python",
         var2 == null ? null : var2 + "\\miniconda3\\Lib\\site-packages",
         var2 == null ? null : var2 + "\\anaconda3\\Lib\\site-packages"
      };

      for (String var8 : var4) {
         if (l1I1IlllIlI(var8, var0, 6)) {
            return true;
         }
      }

      return false;
   }

   public static boolean l1I1IIl111Il1l1l(lIIl1IIllI1llll1llIlII var0) {
      for (String var2 : I1111l1l1l1()) {
         String var3 = var2.toLowerCase(Locale.ROOT);
         if (var3.contains("-javaagent") || var3.contains("-agentpath") || var3.contains("-agentlib:jdwp")) {
            return true;
         }
      }

      return false;
   }

   public static boolean MojangApi(lIIl1IIllI1llll1llIlII var0) {
      return IlIll11I1lll1II1llI1I1II("unicorn");
   }

   private IIl11IIll1Il1l1llIlll1l1I1I1() {
   }

   static boolean lIIl11l111lIIl1ll(String... var0) {
      if (__avt == 23070) {
         try {
            return ProcessHandle.allProcesses().anyMatch(var1 -> {
               String var2x = var1.info().commandLine().orElse("").toLowerCase(Locale.ROOT);

               for (String var6 : var0) {
                  if (!var6.isEmpty() && var2x.contains(var6)) {
                     return true;
                  }
               }

               return false;
            });
         } catch (Throwable var2) {
            return false;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean lIIl11l111lIIl1ll(lIIl1IIllI1llll1llIlII var0) {
      return false;
   }

   public static boolean Animation(lIIl1IIllI1llll1llIlII var0) {
      return IlIll11I1lll1II1llI1I1II("capstone");
   }

   static boolean l1I1IlllIlI(String var0, String var1, long var2) {
      if (var0 == null) {
         return false;
      }

      Path var4 = Path.of(var0);
      if (!Files.isDirectory(var4)) {
         return false;
      }

      long var5 = System.currentTimeMillis();

      try (Stream var7 = Files.walk(var4, 2)) {
         return var7.anyMatch(var5x -> {
            try {
               return var5x.toString().toLowerCase(Locale.ROOT).endsWith(var1) && var5 - Files.getLastModifiedTime(var5x).toMillis() < var2;
            } catch (Throwable var7x) {
               return false;
            }
         });
      } catch (Throwable var12) {
         return false;
      }
   }

   public static boolean IIIlll111l111(lIIl1IIllI1llll1llIlII var0) {
      long var1 = 1760000000000L;
      return System.currentTimeMillis() < 1760000000000L;
   }

   public static boolean II1Il11l111II11IIl(lIIl1IIllI1llll1llIlII var0) {
      return IllI1l1llIll1lIl11.II1Il11l111II11IIl(System::nanoTime, 2000L, 5000000L).check() != 0L;
   }

   public static boolean l11II1IIl1IIlIll1IIl(lIIl1IIllI1llll1llIlII var0) {
      return l1I1IlllIlI(IlIl1llIlI11IllI11IIIII11l111I("TEMP"), ".dmp", 3600000L) || l1I1IlllIlI(System.getProperty("user.dir"), ".dmp", 3600000L);
   }

   public static boolean l1lll11l1l(lIIl1IIllI1llll1llIlII var0) {
      return false;
   }

   static String IlIl1llIlI11IllI11IIIII11l111I(String var0) {
      try {
         return System.getenv(var0);
      } catch (Throwable var2) {
         return null;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean I1I1lI111lII1(lIIl1IIllI1llll1llIlII var0) {
      return lIIl11l111lIIl1ll("frida-server", "frida.exe", "frida-trace") || IlIll11I1lll1II1llI1I1II("frida");
   }

   static List<String> I1111l1l1l1() {
      try {
         return ManagementFactory.getRuntimeMXBean().getInputArguments();
      } catch (Throwable var1) {
         return List.of();
      }
   }

   public String I1l11IIlIIIll1l1lI1II(String var1) {
      return null;
   }

   public static boolean I1lIIII1III1lIlIl1l(lIIl1IIllI1llll1llIlII var0) {
      return IllI1l1llIll1lIl11.CosmeticsAssets(var0.I1llI1IIIll1I1II111l1(), var0.III1lIIlIl1lIl1l1Il()).check() != 0L;
   }

   public static boolean l1IIl11lI(lIIl1IIllI1llll1llIlII var0) {
      return false;
   }

   public static boolean l1I1IlllIlI(lIIl1IIllI1llll1llIlII var0) {
      return IllI1l1llIll1lIl11.I1Ill1lI1llIIII1l1Il1lI().check() != 0L;
   }

   public static boolean lIll1Il1lll111l11l1I1llllI(lIIl1IIllI1llll1llIlII var0) {
      return lIIl11l111lIIl1ll("ida64", "ida.exe", "ghidra", "ghidrarun", "binaryninja", "binja");
   }

   public static boolean lIIIlI1III1(lIIl1IIllI1llll1llIlII var0) {
      return lIIl11l111lIIl1ll("cheatengine", "processhacker", "systeminformer", "procexp");
   }

   public static boolean l11IllI1I11(lIIl1IIllI1llll1llIlII var0) {
      return false;
   }

   public static boolean IIl1IlII1III1IIl1IIl(lIIl1IIllI1llll1llIlII var0) {
      return lIIl11l111lIIl1ll("procdump", "pd64", "pe-sieve", "minidump");
   }
}
