package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class lll11lIl1IlllI11lIlI1IlIlIIIIl {
   private final lll11lIl1IlllI11lIlI1IlIlIIIIl.II1Il11l111II11IIl[] IlI1ll111l;
   private final String[] IIII1lIlIllIIIIlIIllII;
   private final float[] IlIlII1ll1II1I1l11lI1l;
   private final float[] lllIl1lIl111;
   private final float[] l11lllIII11l1l1I11II11;
   private final int[] I1l1IIlllllI11l11IIl1Il;
   private final int[] ll1ll1I1l1I1II1l1111l;
   private static final int __avt = 23070;

   public int Il1IIlI11IIIIIlIl1lIIIIlI1Il() {
      return this.I1l1IIlllllI11l11IIl1Il.length;
   }

   public float II1Il11l111II11IIl(int var1, int var2, int var3) {
      return this.IlIlII1ll1II1I1l11lI1l[var1 * 12 + var2 * 3 + var3];
   }

   public float lIIl11l111lIIl1ll(int var1, int var2) {
      return this.lllIl1lIl111[var1 * 8 + var2 * 2 + 1];
   }

   public float l1IIl11lI(int var1, int var2) {
      return this.l11lllIII11l1l1I11II11[var1 * 3 + var2];
   }

   public int l11II1IIl1IIlIll1IIl(int var1) {
      return this.ll1ll1I1l1I1II1l1111l[var1];
   }

   private lll11lIl1IlllI11lIlI1IlIlIIIIl(
      lll11lIl1IlllI11lIlI1IlIlIIIIl.II1Il11l111II11IIl[] var1, String[] var2, float[] var3, float[] var4, float[] var5, int[] var6, int[] var7
   ) {
      this.IlI1ll111l = var1;
      this.IIII1lIlIllIIIIlIIllII = var2;
      this.IlIlII1ll1II1I1l11lI1l = var3;
      this.lllIl1lIl111 = var4;
      this.l11lllIII11l1l1I11II11 = var5;
      this.I1l1IIlllllI11l11IIl1Il = var6;
      this.ll1ll1I1l1I1II1l1111l = var7;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public int IIl1IlII1III1IIl1IIl(int var1) {
      return this.I1l1IIlllllI11l11IIl1Il[var1];
   }

   public lll11lIl1IlllI11lIlI1IlIlIIIIl.II1Il11l111II11IIl[] IllI1lIlllll11I11l() {
      if (__avt == 23070) {
         return this.IlI1ll111l;
      } else {
         throw new IllegalStateException();
      }
   }

   public float l1lll11l1l(int var1, int var2) {
      return this.lllIl1lIl111[var1 * 8 + var2 * 2];
   }

   public String[] III111Il11l1I1l1II11l() {
      if (__avt == 23070) {
         return this.IIII1lIlIllIIIIlIIllII;
      } else {
         throw new IllegalStateException();
      }
   }

   public float[] Illl1IIIIlIIIll1lllIlI() {
      if (this.IlIlII1ll1II1I1l11lI1l.length == 0) {
         return new float[6];
      }

      float[] var1 = new float[]{Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE};

      for (byte var2 = 0; var2 < this.IlIlII1ll1II1I1l11lI1l.length; var2 += 3) {
         for (int var3 = 0; var3 < 3; var3++) {
            float var4 = this.IlIlII1ll1II1I1l11lI1l[var2 + var3];
            var1[var3] = Math.min(var1[var3], var4);
            var1[var3 + 3] = Math.max(var1[var3 + 3], var4);
         }
      }

      return var1;
   }

   public static final class II1Il11l111II11IIl {
      private final String Il1Il1lI1l1llI11l1;
      private final int l1lIIlI1IIlI1l;
      private final float l11ll11IllllI1lIlll;
      private final float l1lllI11l1Ill111I1llllI1ll1l1;
      private final float ll1I1Ill1I;
      private final float rotationX;
      private final float rotationY;
      private final float l1l1l11lllII1l1IlII1ll;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "name=" + this.Il1Il1lI1l1llI11l1 + ", " + "parent=" + this.l1lIIlI1IIlI1l + ", " + "pivotX=" + this.l11ll11IllllI1lIlll + ", " + "pivotY=" + this.l1lllI11l1Ill111I1llllI1ll1l1 + ", " + "pivotZ=" + this.ll1I1Ill1I + ", " + "rotationX=" + this.rotationX + ", " + "rotationY=" + this.rotationY + ", " + "rotationZ=" + this.l1l1l11lllII1l1IlII1ll + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float l1l1lI111l1II1Illl111l1l1ll1l() {
         return this.l11ll11IllllI1lIlll;
      }

      public float l1ll1I1lll11l1llIlIlIIIlI11I() {
         return this.l1lllI11l1Ill111I1llllI1ll1l1;
      }

      public II1Il11l111II11IIl(String var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         this.Il1Il1lI1l1llI11l1 = var1;
         this.l1lIIlI1IIlI1l = var2;
         this.l11ll11IllllI1lIlll = var3;
         this.l1lllI11l1Ill111I1llllI1ll1l1 = var4;
         this.ll1I1Ill1I = var5;
         this.rotationX = var6;
         this.rotationY = var7;
         this.l1l1l11lllII1l1IlII1ll = var8;
      }

      public int l11l1lII() {
         return this.l1lIIlI1IIlI1l;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Il1Il1lI1l1llI11l1, this.l1lIIlI1IIlI1l, this.l11ll11IllllI1lIlll, this.l1lllI11l1Ill111I1llllI1ll1l1, this.ll1I1Ill1I, this.rotationX, this.rotationY, this.l1l1l11lllII1l1IlII1ll);
      }

      public float IlI1I1II1lI() {
         return this.l1l1l11lllII1l1IlII1ll;
      }

      public float lII111I11I1Il111l() {
         return this.rotationY;
      }

      public float llIl1II1l1ll11() {
         return this.rotationX;
      }

      public float llI1lll1lIllII11I1111Illl() {
         return this.ll1I1Ill1I;
      }

      public String name() {
         return this.Il1Il1lI1l1llI11l1;
      }
   }

   public static final class l1I1IlllIlI {
      private final List<lll11lIl1IlllI11lIlI1IlIlIIIIl.II1Il11l111II11IIl> lI1IlI111IIlIIIIlIlI1lIl = new ArrayList<>();
      private final List<String> Ill11ll11lll1Il11lIllll1lI1l1 = new ArrayList<>();
      private final List<lll11lIl1IlllI11lIlI1IlIlIIIIl.l1I1IlllIlI.II1Il11l111II11IIl> I1II1IIIl1lll1l = new ArrayList<>();
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int II1Il11l111II11IIl(String var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         if (__avt == 23070) {
            this.lI1IlI111IIlIIIIlIlI1lIl.add(new lll11lIl1IlllI11lIlI1IlIlIIIIl.II1Il11l111II11IIl(var1, var2, var3, var4, var5, var6, var7, var8));
            return this.lI1IlI111IIlIIIIlIlI1lIl.size() - 1;
         } else {
            throw new IllegalStateException();
         }
      }

      private static float[] l1I1IlllIlI(float[] var0) {
         float var1 = var0[3] - var0[0];
         float var2 = var0[4] - var0[1];
         float var3 = var0[5] - var0[2];
         float var4 = var0[6] - var0[0];
         float var5 = var0[7] - var0[1];
         float var6 = var0[8] - var0[2];
         float var7 = var2 * var6 - var3 * var5;
         float var8 = var3 * var4 - var1 * var6;
         float var9 = var1 * var5 - var2 * var4;
         float var10 = (float)Math.sqrt(var7 * var7 + var8 * var8 + var9 * var9);
         return var10 < 1.0E-6F ? new float[]{0.0F, 1.0F, 0.0F} : new float[]{var7 / var10, var8 / var10, var9 / var10};
      }

      public lll11lIl1IlllI11lIlI1IlIlIIIIl ll1I1IlIIIIII() {
         if (this.lI1IlI111IIlIIIIlIlI1lIl.isEmpty()) {
            this.lI1IlI111IIlIIIIlIlI1lIl.add(new lll11lIl1IlllI11lIlI1IlIlIIIIl.II1Il11l111II11IIl("root", -1, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
         }

         if (this.Ill11ll11lll1Il11lIllll1lI1l1.isEmpty()) {
            this.Ill11ll11lll1Il11lIllll1lI1l1.add("");
         }

         this.I1II1IIIl1lll1l
            .sort(
               Comparator.comparingInt(lll11lIl1IlllI11lIlI1IlIlIIIIl.l1I1IlllIlI.II1Il11l111II11IIl::IIl111lI11I1Il1l1ll1l1111II11)
                  .thenComparingInt(lll11lIl1IlllI11lIlI1IlIlIIIIl.l1I1IlllIlI.II1Il11l111II11IIl::l1l1II1I1ll11l1IlI1lI11l1)
            );
         int var1 = this.I1II1IIIl1lll1l.size();
         float[] var2 = new float[var1 * 12];
         float[] var3 = new float[var1 * 8];
         float[] var4 = new float[var1 * 3];
         int[] var5 = new int[var1];
         int[] var6 = new int[var1];

         for (int var7 = 0; var7 < var1; var7++) {
            lll11lIl1IlllI11lIlI1IlIlIIIIl.l1I1IlllIlI.II1Il11l111II11IIl var8 = this.I1II1IIIl1lll1l.get(var7);
            System.arraycopy(var8.IIIIll111IlI1I1I1I11I, 0, var2, var7 * 12, 12);
            System.arraycopy(var8.lIl11l11l11l1ll1l1IIIIl1llllII, 0, var3, var7 * 8, 8);
            System.arraycopy(var8.II11llII1l11lllIIl1I1l1, 0, var4, var7 * 3, 3);
            var5[var7] = var8.lII1III1IlIl1l1lI1l11I;
            var6[var7] = var8.lIII1I11Il1IlIIlll11llIIlll1l;
         }

         return new lll11lIl1IlllI11lIlI1IlIlIIIIl(
            this.lI1IlI111IIlIIIIlIlI1lIl.toArray(new lll11lIl1IlllI11lIlI1IlIlIIIIl.II1Il11l111II11IIl[0]),
            this.Ill11ll11lll1Il11lIllll1lI1l1.toArray(new String[0]),
            var2,
            var3,
            var4,
            var5,
            var6
         );
      }

      public void II1Il11l111II11IIl(int var1, int var2, float[] var3, float[] var4, float[] var5) {
         this.I1II1IIIl1lll1l
            .add(new lll11lIl1IlllI11lIlI1IlIlIIIIl.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2, var3, var4, var5 == null ? l1I1IlllIlI(var3) : var5));
      }

      public int Il1IIlI11IIIIIlIl1lIIIIlI1Il() {
         return this.I1II1IIIl1lll1l.size();
      }

      public int l1I1lII1llI1Il1I11lII1lll(String var1) {
         if (__avt == 23070) {
            int var2 = this.Ill11ll11lll1Il11lIllll1lI1l1.indexOf(var1);
            if (var2 >= 0) {
               return var2;
            }

            this.Ill11ll11lll1Il11lIllll1lI1l1.add(var1);
            return this.Ill11ll11lll1Il11lIllll1lI1l1.size() - 1;
         } else {
            throw new IllegalStateException();
         }
      }

      public int llllIII11IIl1ll1llI1lII1I() {
         return this.lI1IlI111IIlIIIIlIlI1lIl.size();
      }

      public static final class II1Il11l111II11IIl {
         private final int lII1III1IlIl1l1lI1l11I;
         private final int lIII1I11Il1IlIIlll11llIIlll1l;
         private final float[] IIIIll111IlI1I1I1I11I;
         private final float[] lIl11l11l11l1ll1l1IIIIl1llllII;
         private final float[] II11llII1l11lllIIl1I1l1;
         private static final int __avt = 23070;

         @Override
         public final String toString() {
            return "II1Il11l111II11IIl[" + "bone=" + this.lII1III1IlIl1l1lI1l11I + ", " + "texture=" + this.lIII1I11Il1IlIIlll11llIIlll1l + ", " + "position=" + this.IIIIll111IlI1I1I1I11I + ", " + "uv=" + this.lIl11l11l11l1ll1l1IIIIl1llllII + ", " + "normal=" + this.II11llII1l11lllIIl1I1l1 + "]";
         }

         @Override
         public final int hashCode() {
            return java.util.Objects.hash(this.lII1III1IlIl1l1lI1l11I, this.lIII1I11Il1IlIIlll11llIIlll1l, this.IIIIll111IlI1I1I1I11I, this.lIl11l11l11l1ll1l1IIIIl1llllII, this.II11llII1l11lllIIl1I1l1);
         }

         private II1Il11l111II11IIl(int var1, int var2, float[] var3, float[] var4, float[] var5) {
            this.lII1III1IlIl1l1lI1l11I = var1;
            this.lIII1I11Il1IlIIlll11llIIlll1l = var2;
            this.IIIIll111IlI1I1I1I11I = var3;
            this.lIl11l11l11l1ll1l1IIIIl1llllII = var4;
            this.II11llII1l11lllIIl1I1l1 = var5;
         }

         public float[] llI1llI1lI1l1() {
            return this.II11llII1l11lllIIl1I1l1;
         }

         public float[] I1l11l1IlI1I11ll11I1I1() {
            return this.lIl11l11l11l1ll1l1IIIIl1llllII;
         }

         private static int __aetherealVaultGate() {
            return 23070;
         }

         public int IIl111lI11I1Il1l1ll1l1111II11() {
            return this.lIII1I11Il1IlIIlll11llIIlll1l;
         }

         public float[] II11II1lIlIl1IIIlII1I1() {
            return this.IIIIll111IlI1I1I1I11I;
         }

         public int l1l1II1I1ll11l1IlI1lI11l1() {
            return this.lII1III1IlIl1l1lI1l11I;
         }
      }
   }
}
