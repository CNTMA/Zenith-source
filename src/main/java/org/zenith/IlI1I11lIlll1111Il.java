package org.zenith;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class IlI1I11lIlll1111Il {
   private static final Logger MX = LoggerFactory.getLogger("Zenith/Render");
   private static final long MY = 10000L;
   private static final int MZ = 64;
   private static final Map<String, IlI1I11lIlll1111Il.II1Il11l111II11IIl> Na = new HashMap<>();
   private static final int __avt = __aetherealVaultGate();

   public static void IllI1l1l1(String var0, Throwable var1) {
      if (__avt == 23070) {
         StackTraceElement[] var2 = var1.getStackTrace();
         String var3 = var0 + "|" + var1.getClass().getName() + (var2.length > 0 ? "@" + var2[0] : "");
         long var4 = System.currentTimeMillis();
         IlI1I11lIlll1111Il.II1Il11l111II11IIl var6 = Na.get(var3);
         if (var6 == null) {
            if (Na.size() >= 64) {
               Na.clear();
            }

            var6 = new IlI1I11lIlll1111Il.II1Il11l111II11IIl();
            Na.put(var3, var6);
         } else if (var4 - var6.Nb < 10000L) {
            var6.Nc++;
            return;
         }

         if (var6.Nc > 0) {
            MX.error("{}: ошибка отрисовки (повторилась ещё {} раз)", new Object[]{var0, var6.Nc, var1});
         } else {
            MX.error("{}: ошибка отрисовки", var0, var1);
         }

         var6.Nb = var4;
         var6.Nc = 0;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private IlI1I11lIlll1111Il() {
   }

   public static final class II1Il11l111II11IIl {
      long Nb;
      int Nc;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
