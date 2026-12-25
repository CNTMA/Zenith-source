package org.zenith;

public final class IIIIII11l1IIl1l11lI1l1ll {
   private static final float[] abm = new float[]{0.42F, 0.84F, 0.34F};
   private static boolean visible;
   private static final lI1I1lIl1llIIIII abn = new lI1I1lIl1llIIIII();
   private static int IlIlIIlIll1lllIll1I11;
   private static int l1lIlII11l11llIIl;
   private static int I1Il11lllIIll1llI;
   private static final int __avt = __aetherealVaultGate();

   public static void setVisible(boolean var0) {
      visible = var0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void II1Il11l111II11IIl(boolean var0) {
   }

   public static lI1I1lIl1llIIIII lIlIlll1I1111llI11llIII() {
      return abn;
   }

   private IIIIII11l1IIl1l11lI1l1ll() {
   }

   private static int lIIll1llIll11I11Il(float var0, float var1, float var2) {
      float var3 = Math.max(0.0F, var0 * abm[0] + var1 * abm[1] + var2 * abm[2]);
      float var4 = 0.42F + 0.58F * var3;
      int var5 = Math.clamp((int)(var4 * 255.0F + 0.5F), 0, 255);
      return 0xFF000000 | var5 << 16 | var5 << 8 | Math.min(255, var5 + 8);
   }

   public static boolean isEnabled() {
      if (__avt == 23070) {
         return visible;
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean isVisible() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return visible && !abn.isEmpty();
      }
   }

   public static void II1Il11l111II11IIl(JumpCircleRenderer var0) {
      if (isVisible()) {
         var0.llllII1lIII1I1ll1lIIIl(0.0F);
         float var1 = 0.25F;

         for (int var2 = 0; var2 < abn.Il1IIlI11IIIIIlIl1lIIIIlI1Il(); var2++) {
            int var3 = lIIll1llIll11I11Il(abn.I1I1lI1Illl1I1Il(var2, 0), abn.EmoteManager(var2, 0), abn.I1lIl1II11ll111l1lI1Il(var2, 0));
            int var4 = lIIll1llIll11I11Il(abn.I1I1lI1Illl1I1Il(var2, 1), abn.EmoteManager(var2, 1), abn.I1lIl1II11ll111l1lI1Il(var2, 1));
            int var5 = lIIll1llIll11I11Il(abn.I1I1lI1Illl1I1Il(var2, 2), abn.EmoteManager(var2, 2), abn.I1lIl1II11ll111l1lI1Il(var2, 2));
            int var6 = lIIll1llIll11I11Il(abn.I1I1lI1Illl1I1Il(var2, 3), abn.EmoteManager(var2, 3), abn.I1lIl1II11ll111l1lI1Il(var2, 3));
            var0.II1Il11l111II11IIl(
               abn.lllIlIIIII1l(var2, 0) * var1,
               abn.I1IIIlll11l1llIl1ll(var2, 0) * var1,
               abn.lI1ll11IlIl1II1lIlll1I(var2, 0) * var1,
               abn.lllIlIIIII1l(var2, 1) * var1,
               abn.I1IIIlll11l1llIl1ll(var2, 1) * var1,
               abn.lI1ll11IlIl1II1lIlll1I(var2, 1) * var1,
               abn.lllIlIIIII1l(var2, 2) * var1,
               abn.I1IIIlll11l1llIl1ll(var2, 2) * var1,
               abn.lI1ll11IlIl1II1lIlll1I(var2, 2) * var1,
               abn.lllIlIIIII1l(var2, 3) * var1,
               abn.I1IIIlll11l1llIl1ll(var2, 3) * var1,
               abn.lI1ll11IlIl1II1lIlll1I(var2, 3) * var1,
               var3,
               var4,
               var5,
               var6
            );
         }
      }
   }

   public static void ItemFilter(int var0, int var1, int var2) {
      IlIlIIlIll1lllIll1I11 = var0;
      l1lIlII11l11llIIl = var1;
      I1Il11lllIIll1llI = var2;
   }
}
