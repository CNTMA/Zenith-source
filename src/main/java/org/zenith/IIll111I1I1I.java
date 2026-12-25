package org.zenith;

import java.security.CodeSource;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
public final class IIll111I1I1I {
   private static final int[] Hv = new int[]{
      84,
      91,
      81,
      26,
      86,
      74,
      84,
      28,
      79,
      81,
      74,
      89,
      73,
      73,
      81,
      93,
      75,
      74,
      11,
      65,
      91,
      71,
      13,
      80,
      88,
      93,
      69,
      2,
      78,
      82,
      76,
      4,
      84,
      89,
      91,
      92,
      92,
      65,
      69,
      30,
      90,
      70,
      88,
      16,
      89,
      91,
      74,
      80,
      9,
      67,
      93,
      65,
      15,
      81,
      73,
      14,
      74,
      86,
      72,
      0,
      92,
      94,
      7,
      77,
      79,
      83
   };
   private static final int[] Hw = new int[]{77, 83, 91, 93, 71, 90, 31, 92, 94, 75, 83, 95, 83};
   private static final int[] Hx = new int[]{77, 83, 91, 93, 71, 90};
   private static volatile boolean lI111ll1lI1l1IIlI1I11Ill;
   private static final int __avt = __aetherealVaultGate();

   private static String lIIll1III1Il11IIIIlIl() {
      if (__avt == 23070) {
         try {
            return ProcessHandle.current().parent().flatMap(var0 -> var0.info().command()).orElse(null);
         } catch (Throwable var1) {
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static String IIIIIIIIIl1IIlIIllllI1l1II11I(int[] var0) {
      return null;
   }

   private static boolean l11I11IIIlIlIlIlll1I1II1I11(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT).replace('\\', '/');
      int var2 = var1.lastIndexOf(47);
      String var3 = var2 < 0 ? var1 : var1.substring(var2 + 1);

      for (String var7 : I1lIIII1III1lIlIl1l(Hv).split(",")) {
         if (var3.equals(var7)) {
            return true;
         }
      }

      return false;
   }

   private IIll111I1I1I() {
   }

   @Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
   public static void lI1IIl11l11l11() {
      if (__avt == 23070) {
         if (!II1Il11l111II11IIl.II1Il11l111II11IIl() && !lI111ll1lI1l1IIlI1I11Ill) {
            lI111ll1lI1l1IIlI1I11Ill = true;
            if (System.getProperty(I1lIIII1III1lIlIl1l(Hw), "").isBlank()) {
               String var0 = lIIll1III1Il11IIIIlIl();
               if (var0 != null && l11I11IIIlIlIlIlll1I1II1I11(var0)) {
                  llIIII1Il1IIIIlI111ll1lIIlll.MotorRotationConfig(75);
               } else {
                  if (IIIIIIIIIl1IIlIIllllI1l1II11I()) {
                     llIIII1Il1IIIIlI111ll1lIIlll.IllIl1lIll1llll11(30000);
                  }

                  if (l1IlII1lI11II1IIIIllI1I1l111()) {
                     llIIII1Il1IIIIlI111ll1lIIlll.IllIl1lIll1llll11(22000);
                  }

                  if (!llIIII11I1()) {
                     llIIII1Il1IIIIlI111ll1lIIlll.IllIl1lIll1llll11(12000);
                  }
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean l1IlII1lI11II1IIIIllI1I1l111() {
      try {
         return !FabricLoader.getInstance().isModLoaded(I1lIIII1III1lIlIl1l(Hx));
      } catch (Throwable var1) {
         return false;
      }
   }

   private static boolean llIIII11I1() {
      try {
         MinecraftClient var0 = MinecraftClient.getInstance();
         return var0 != null && var0.runDirectory != null && var0.runDirectory.isDirectory();
      } catch (Throwable var1) {
         return true;
      }
   }

   private static boolean IIIIIIIIIl1IIlIIllllI1l1II11I() {
      try {
         CodeSource var0 = IIll111I1I1I.class.getProtectionDomain().getCodeSource();
         if (var0 != null && var0.getLocation() != null) {
            String var1 = var0.getLocation().toString().toLowerCase(Locale.ROOT);
            return !var1.endsWith(".jar") && !var1.contains("!");
         } else {
            return false;
         }
      } catch (Throwable var2) {
         return false;
      }
   }

   private static String I1lIIII1III1lIlIl1l(int[] var0) {
      char[] var1 = new char[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = (char)(var0[var2] ^ 55 ^ var2 & 31);
      }

      return new String(var1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
