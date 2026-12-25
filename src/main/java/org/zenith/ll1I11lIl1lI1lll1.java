package org.zenith;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class ll1I11lIl1lI1lll1 {
   private static final int __avt = 23070;

   private static void lI1ll11IlIl1II1lIlll1I(List<String> var0) {
      I11ll11IlIllI1II1Il11 var1 = new I11ll11IlIllI1II1Il11();

      try {
         if (var1.l11IllI1I11(1000000, -1000, 999999) != -127) {
            var0.add("пустое пространство отдаёт не воздух");
         }

         var1.set(5, 5, 5, (byte)-127);
         if (var1.lII1I1llll11lI1I1l() != 0) {
            var0.add("запись воздуха создала чанк");
         }
      } catch (RuntimeException var3) {
         var0.add("выход за границы бросает исключение: " + var3);
      }
   }

   private static void I1IIIlll11l1llIl1ll(List<String> var0) {
      I11ll11IlIllI1II1Il11 var1 = new I11ll11IlIllI1II1Il11();
      Random var2 = new Random(20260911L);

      for (int var3 = 0; var3 < 4000; var3++) {
         int var4 = var2.nextInt(4096) - 2048;
         int var5 = var2.nextInt(512) - 256;
         int var6 = var2.nextInt(4096) - 2048;
         byte var7 = (byte)(var2.nextInt(255) - 127);
         var1.set(var4, var5, var6, var7);
         byte var8 = var1.l11IllI1I11(var4, var5, var6);
         if (var8 != var7) {
            var0.add("запись не читается: " + var4 + " " + var5 + " " + var6 + " записано " + var7 + ", прочитано " + var8);
            return;
         }
      }
   }

   private static void II1Il11l111II11IIl(I11ll11IlIllI1II1Il11 var0, List<String> var1) {
      if (var0 != null && var0.lII1I1llll11lI1I1l() != 0) {
         long var2 = var0.lIl11IlI11l1l11l1lI1I111lIl1I();
         if (var2 == 0L) {
            var1.add("чанки есть, а заполненных вокселей нет");
         }

         long var4 = var0.I1IIlI1IIl11lllIllIl1l();
         long var6 = var0.lII1I1llll11lI1I1l() * 64L * 64L * 64L;
         if (var4 > var6 + var0.lII1I1llll11lI1I1l() * 16L) {
            var1.add("память больше плотного хранения: " + var4 + " > " + var6);
         }
      }
   }

   private static void I1lIl1II11ll111l1lI1Il(List<String> var0) {
      I11ll11IlIllI1II1Il11 var1 = new I11ll11IlIllI1II1Il11();
      var1.set(3, 3, 3, (byte)127);
      var1.set(3, 3, 3, (byte)-127);
      long var2 = var1.I1IIlI1IIl11lllIllIl1l();
      var1.IlIlIl1lll();
      long var4 = var1.I1IIlI1IIl11lllIllIl1l();
      if (var1.lII1I1llll11lI1I1l() != 0) {
         var0.add("пустой чанк не убран при сжатии");
      }

      if (var4 > var2) {
         var0.add("сжатие увеличило память: " + var2 + " -> " + var4);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void I1I1lI1Illl1I1Il(List<String> var0) {
      I11ll11IlIllI1II1Il11 var1 = new I11ll11IlIllI1II1Il11();
      byte var2 = 64;
      var1.set(var2 - 1, var2 - 1, var2 - 1, (byte)40);
      var1.set(var2, var2, var2, (byte)-40);
      if (var1.l11IllI1I11(var2 - 1, var2 - 1, var2 - 1) != 40 || var1.l11IllI1I11(var2, var2, var2) != -40) {
         var0.add("соседние чанки перетирают друг друга на границе");
      }

      if (var1.lII1I1llll11lI1I1l() != 2) {
         var0.add("на границе чанков создано " + var1.lII1I1llll11lI1I1l() + " вместо 2");
      }
   }

   private ll1I11lIl1lI1lll1() {
   }

   private static void EmoteManager(List<String> var0) {
      I11ll11IlIllI1II1Il11 var1 = new I11ll11IlIllI1II1Il11();
      var1.set(-1, -1, -1, (byte)77);
      if (var1.l11IllI1I11(-1, -1, -1) != 77) {
         var0.add("отрицательные координаты читаются неверно");
      }

      if (var1.l11IllI1I11(-65, -1, -1) != -127) {
         var0.add("отрицательные координаты заворачиваются в чужой чанк");
      }
   }

   private static void lllIlIIIII1l(List<String> var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      I11ll11IlIllI1II1Il11 var1 = new I11ll11IlIllI1II1Il11();
      byte var2 = 24;
      int var3 = var2 / 2;
      float var4 = 7.0F;

      for (int var5 = 0; var5 < var2; var5++) {
         for (int var6 = 0; var6 < var2; var6++) {
            for (int var7 = 0; var7 < var2; var7++) {
               float var8 = var5 - var3;
               float var9 = var6 - var3;
               float var10 = var7 - var3;
               float var11 = (float)Math.sqrt(var8 * var8 + var9 * var9 + var10 * var10);
               float var12 = (var4 - var11) / var4 * 127.0F;
               var1.set(var5, var6, var7, (byte)Math.clamp(Math.round(var12), -127, 127));
            }
         }
      }

      lI1I1lIl1llIIIII var16 = new lI1I1lIl1llIIIII();
      lllIl1Ill1lll1llllIlII.II1Il11l111II11IIl var17 = lllIl1Ill1lll1llllIlII.II1Il11l111II11IIl(var1, var16, 0, 0, 0, var2, var2, var2);
      if (var16.isEmpty()) {
         var0.add("сетка пустая на заведомо непустом поле");
      } else {
         if (var17.abx == 0) {
            var0.add("вершин ноль при непустой сетке");
         }

         for (int var18 = 0; var18 < var16.Il1IIlI11IIIIIlIl1lIIIIlI1Il(); var18++) {
            int var20 = 0;

            while (var20 < 4) {
               float var22 = var16.lllIlIIIII1l(var18, var20);
               float var23 = var16.I1IIIlll11l1llIl1ll(var18, var20);
               float var24 = var16.lI1ll11IlIl1II1lIlll1I(var18, var20);
               if (!Float.isNaN(var22) && !Float.isNaN(var23) && !Float.isNaN(var24)) {
                  if (!(var22 < -1.0F) && !(var23 < -1.0F) && !(var24 < -1.0F) && !(var22 > var2 + 1.0F) && !(var23 > var2 + 1.0F) && !(var24 > var2 + 1.0F)) {
                     float var25 = var16.I1I1lI1Illl1I1Il(var18, var20);
                     float var13 = var16.EmoteManager(var18, var20);
                     float var14 = var16.I1lIl1II11ll111l1lI1Il(var18, var20);
                     float var15 = (float)Math.sqrt(var25 * var25 + var13 * var13 + var14 * var14);
                     if (Math.abs(var15 - 1.0F) > 0.01F) {
                        var0.add("нормаль не единичная: длина " + var15);
                        return;
                     }

                     var20++;
                     continue;
                  }

                  var0.add("вершина вне области: " + var22 + " " + var23 + " " + var24);
                  return;
               }

               var0.add("в сетке NaN на квадрате " + var18);
               return;
            }
         }

         I11ll11IlIllI1II1Il11 var19 = new I11ll11IlIllI1II1Il11();
         lI1I1lIl1llIIIII var21 = new lI1I1lIl1llIIIII();
         lllIl1Ill1lll1llllIlII.II1Il11l111II11IIl(var19, var21, 0, 0, 0, var2, var2, var2);
         if (!var21.isEmpty()) {
            var0.add("на пустом поле построилась сетка");
         }
      }
   }

   public static List<String> II1Il11l111II11IIl(I11ll11IlIllI1II1Il11 var0) {
      if (__avt == 23070) {
         ArrayList var1 = new ArrayList();
         I1IIIlll11l1llIl1ll(var1);
         lI1ll11IlIl1II1lIlll1I(var1);
         I1I1lI1Illl1I1Il(var1);
         EmoteManager(var1);
         I1lIl1II11ll111l1lI1Il(var1);
         II1Il11l111II11IIl(var0, var1);
         lllIlIIIII1l(var1);
         return var1;
      } else {
         throw new IllegalStateException();
      }
   }

   private static void II1Il11l111II11IIl(List var0) {
   }
}
