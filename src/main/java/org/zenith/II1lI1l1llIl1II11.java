package org.zenith;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public final class II1lI1l1llIl1II11 {
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private II1lI1l1llIl1II11() {
   }

   public static <ratioSetting> List<ratioSetting> IlI11II1l1Ill1lllIl1(List<ratioSetting> var0) {
      ArrayList var1 = new ArrayList(var0);
      Collections.shuffle(var1, ThreadLocalRandom.current());
      return var1;
   }

   public static boolean lIl1IllIII1lI(int var0, int var1) {
      int var2 = CosmeticsAssets(var0, var1);
      return var2 > ThreadLocalRandom.current().nextInt(100);
   }

   public static int Ill1lI1III11I111IlIIl(int var0, int var1) {
      if (__avt == 23070) {
         return CosmeticsAssets(var0, var1);
      } else {
         throw new IllegalStateException();
      }
   }

   public static int CosmeticsAssets(int var0, int var1) {
      if (__avt == 23070) {
         if (var0 > var1) {
            throw new IllegalArgumentException("min > max");
         } else {
            return ThreadLocalRandom.current().nextInt(var0, var1 + 1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static <ratioSetting> void IIIl1llll1lIIlI1lIlII1l1lI1III(List<ratioSetting> var0) {
      Collections.shuffle(var0, ThreadLocalRandom.current());
   }
}
