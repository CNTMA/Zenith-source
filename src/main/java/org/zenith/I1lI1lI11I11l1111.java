package org.zenith;

public final class I1lI1lI11I11l1111 {
   public static final String[] uR = new String[]{
      "crosshair.preset.cross",
      "crosshair.preset.dot",
      "crosshair.preset.crossDot",
      "crosshair.preset.tshape",
      "crosshair.preset.circle",
      "crosshair.preset.diamond",
      "crosshair.preset.brackets",
      "crosshair.preset.chevron"
   };
   private static final int uS = -1;
   private static final int uT = 15;
   private static final int __avt = __aetherealVaultGate();

   private static void IllI1l1l1(int[] var0, int var1, int var2) {
      for (int var3 = var1; var3 < var1 + var2; var3++) {
         l1I1IlllIlI(var0, 15, 15 - var3);
         l1I1IlllIlI(var0, 15, 15 + var3);
         l1I1IlllIlI(var0, 15 - var3, 15);
         l1I1IlllIlI(var0, 15 + var3, 15);
      }
   }

   private static void l1lll11l1l(int[] var0, int var1, int var2) {
      for (int var3 = 0; var3 < var2; var3++) {
         l1I1IlllIlI(var0, 15 - var1 + var3, 15 - var1);
         l1I1IlllIlI(var0, 15 - var1, 15 - var1 + var3);
         l1I1IlllIlI(var0, 15 + var1 - var3, 15 - var1);
         l1I1IlllIlI(var0, 15 + var1, 15 - var1 + var3);
         l1I1IlllIlI(var0, 15 - var1 + var3, 15 + var1);
         l1I1IlllIlI(var0, 15 - var1, 15 + var1 - var3);
         l1I1IlllIlI(var0, 15 + var1 - var3, 15 + var1);
         l1I1IlllIlI(var0, 15 + var1, 15 + var1 - var3);
      }
   }

   private I1lI1lI11I11l1111() {
   }

   private static void lIIl11l111lIIl1ll(int[] var0) {
      for (int var1 = 3; var1 < 8; var1++) {
         l1I1IlllIlI(var0, 15 - var1, 15);
         l1I1IlllIlI(var0, 15 + var1, 15);
         l1I1IlllIlI(var0, 15, 15 + var1);
      }
   }

   public static int[] l1lI1IIlI1lI1l11I11IlII111(int var0) {
      if (__avt == 23070) {
         int[] var1 = new int[961];
         switch (var0) {
            case 1:
               l1lll11l1l(var1);
               break;
            case 2:
               IllI1l1l1(var1, 3, 5);
               l1lll11l1l(var1);
               break;
            case 3:
               lIIl11l111lIIl1ll(var1);
               break;
            case 4:
               l1I1IlllIlI(var1, 6);
               break;
            case 5:
               IllI1l1l1(var1, 6);
               break;
            case 6:
               l1lll11l1l(var1, 7, 3);
               break;
            case 7:
               l1IIl11lI(var1);
               break;
            default:
               IllI1l1l1(var1, 3, 5);
         }

         return var1;
      } else {
         throw new IllegalStateException();
      }
   }

   private static void l1IIl11lI(int[] var0) {
      for (int var1 = 0; var1 <= 6; var1++) {
         l1I1IlllIlI(var0, 15 - var1, 15 + var1 - 3);
         l1I1IlllIlI(var0, 15 + var1, 15 + var1 - 3);
      }
   }

   private static void l1lll11l1l(int[] var0) {
      l1I1IlllIlI(var0, 15, 15);
   }

   private static void l1I1IlllIlI(int[] var0, int var1, int var2) {
      if (__avt == 23070) {
         if (var1 >= 0 && var2 >= 0 && var1 < 31 && var2 < 31) {
            var0[var2 * 31 + var1] = -1;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void IllI1l1l1(int[] var0, int var1) {
      for (int var2 = 0; var2 < var1; var2++) {
         int var3 = var1 - var2;
         l1I1IlllIlI(var0, 15 + var2, 15 + var3);
         l1I1IlllIlI(var0, 15 + var2, 15 - var3);
         l1I1IlllIlI(var0, 15 - var2, 15 + var3);
         l1I1IlllIlI(var0, 15 - var2, 15 - var3);
      }
   }

   private static void l1I1IlllIlI(int[] var0, int var1) {
      int var2 = var1;
      int var3 = 0;
      int var4 = 1 - var1;

      while (var2 >= var3) {
         l1I1IlllIlI(var0, 15 + var2, 15 + var3);
         l1I1IlllIlI(var0, 15 + var3, 15 + var2);
         l1I1IlllIlI(var0, 15 - var3, 15 + var2);
         l1I1IlllIlI(var0, 15 - var2, 15 + var3);
         l1I1IlllIlI(var0, 15 - var2, 15 - var3);
         l1I1IlllIlI(var0, 15 - var3, 15 - var2);
         l1I1IlllIlI(var0, 15 + var3, 15 - var2);
         l1I1IlllIlI(var0, 15 + var2, 15 - var3);
         var3++;
         if (var4 < 0) {
            var4 += 2 * var3 + 1;
         } else {
            var2--;
            var4 += 2 * (var3 - var2) + 1;
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
