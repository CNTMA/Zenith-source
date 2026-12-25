package org.zenith;

import java.nio.file.Path;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public final class lIll1l111l1l11II11I1II11II1 {
   private static final String lIlIIlllIl11l111l1I1I11l = "zenith";
   private static final String IlII11IIl1Ill11I1Ill1ll = "assets/zenith/cosmetics";
   public static final String I1l11I11IIIIl1I11l1llIIllII = "builtin/";
   private static volatile Path Il1I11Il11lII11II111IllI;
   private static volatile boolean l11llll1ll1;
   private static final int __avt = 23070;

   public static boolean lIIIlI1III1(Path var0) {
      Path var1 = lIl1lllI1l1I1IllI1();
      return var1 != null && var0 != null ? var0.toAbsolutePath().normalize().startsWith(var1) : false;
   }

   public static Path lIl1lllI1l1I1IllI1() {
      if (__avt == 23070) {
         if (!l11llll1ll1) {
            synchronized (lIll1l111l1l11II11I1II11II1.class) {
               if (!l11llll1ll1) {
                  Il1I11Il11lII11II111IllI = ll1lI11lll1Il11II1Ill1I111I();
                  l11llll1ll1 = true;
               }
            }
         }

         return Il1I11Il11lII11II111IllI;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static Path IIIIlIllI1111I1lIl(String var0) {
      Path var1 = lIl1lllI1l1I1IllI1();
      if (var1 != null && var0 != null) {
         if (!var0.toLowerCase(Locale.ROOT).startsWith("builtin/")) {
            return null;
         }

         String var2 = var0.substring("builtin/".length());
         if (var2.isBlank()) {
            return null;
         }

         try {
            Path var3 = var1.resolve(var2).normalize();
            return var3.startsWith(var1) ? var3 : null;
         } catch (Exception var4) {
            return null;
         }
      } else {
         return null;
      }
   }

   private lIll1l111l1l11II11I1II11II1() {
   }

   private static Path ll1lI11lll1Il11II1Ill1I111I() {
      if (__avt == 23070) {
         try {
            return FabricLoader.getInstance()
               .getModContainer("zenith")
               .flatMap(var0 -> var0.findPath("assets/zenith/cosmetics"))
               .map(var0 -> var0.toAbsolutePath().normalize())
               .orElse(null);
         } catch (Exception var1) {
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static String IIl1IlII1III1IIl1IIl(Path var0) {
      Path var1 = lIl1lllI1l1I1IllI1();
      if (var1 != null && var0 != null) {
         Path var2 = var0.toAbsolutePath().normalize();
         return !var2.startsWith(var1) ? "" : "builtin/" + var1.relativize(var2).toString().replace('\\', '/');
      } else {
         return "";
      }
   }
}
