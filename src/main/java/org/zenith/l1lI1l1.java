package org.zenith;

import java.util.Arrays;
import java.util.Random;

public final class l1lI1l1 {
   private static final float lllI1lI1l1 = -8.0F;
   private static final float ll1111I111I = 4.0F;
   private final IlI1111II1l1lI lI111I1I1l1I;
   private final Random III1lIll1lIl1I1lll = new Random();
   private final float[] IlllI111l1lIIll1I;
   private final float[] lII111I1IIII;
   private final float[] lI1l11l1l1lll1I1I1l11IlI1I11;
   private final float[] l1Il1ll1ll1I;
   private final float[] I1IIlIl1;
   private final float[] I1IIll11I;
   private final float[] lI1I1Illl1lIl1IllIIl1l11l;
   private final float[] IIl11l11lI1I11IIIl111l;
   private final float[] ll1lI1l1l;
   private final float[] l1lIIlI1lII111lll1IIlll1lIIll;
   private final float[] ll1l11l11Il;
   private final float[] I1lIl1I1llI111lllI1l;
   private final float[] lI1l1lIIIIl1l1IIIIl1111lIIl;
   private final double[] I1111I1lIIIl1IIlllI1lII11IIII;
   private final int[] l1I1lI1II11I11l1Il11l11l;
   private final float[] IlIlIIlIll;
   private final float[] IllIIIl1ll;
   private final float[] IIlII1l1I1II1llI;
   private final float[] II1l111II1I;
   private final float[] II1IIllI11lIlII1ll1lI1Il;
   private boolean lIIIlIl1Il11111I;
   private int ll1IIl1l1l1II1III11lIl1ll1;
   private int IIll11IlII1ll1ll1II11I;
   private static final int __avt = 23070;

   private void MojangApi(float[] var1) {
      for (int var2 = 0; var2 < this.lI111I1I1l1I.IIlllII1IIl11l1lIl1ll1Il1111I.length; var2++) {
         IlI1111II1l1lI.II1Il11l111II11IIl var3 = this.lI111I1I1l1I.IIlllII1IIl11l1lIl1ll1Il1111I[var2];
         double var4 = var1[var3.Il1llII1llII1I11IlIlI1lIIlII];
         if (var3.Ill1lll1II1I1lII11l1lllIl) {
            var4 = Math.signum(var4) * Math.log1p(Math.abs(var4) / var3.IIIIll1lllIlll1lllIll11llI1lI);
         }

         this.l1Il1ll1ll1I[var2] = (float)((var4 - var3.Illl11lll111lII1) / var3.lll1llIlIl1IIIIl1l1Illl);
      }
   }

   public float lllIllI11lIIl1lIl1I1lIIIll() {
      return this.IlIlIIlIll[0];
   }

   private static void Ill111IlI11l(float[] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = (float)Math.tanh(var0[var1]);
      }
   }

   public void reset() {
      if (__avt == 23070) {
         Arrays.fill(this.IlllI111l1lIIll1I, 0.0F);
         Arrays.fill(this.lII111I1IIII, 0.0F);
         Arrays.fill(this.lI1l11l1l1lll1I1I1l11IlI1I11, 0.0F);
         Arrays.fill(this.IllIIIl1ll, 0.0F);
         this.lIIIlIl1Il11111I = false;
         this.ll1IIl1l1l1II1III11lIl1ll1 = this.lI111I1I1l1I.I111111ll1;
         this.IIll11IlII1ll1ll1II11I = this.lI111I1I1l1I.I1l1IllI1IIIlII1;
      } else {
         throw new IllegalStateException();
      }
   }

   public int[][] l1IIl11lI(float[] var1) {
      if (__avt == 23070) {
         return this.II1Il11l111II11IIl(var1, false);
      } else {
         throw new IllegalStateException();
      }
   }

   public double lIIIl1IllIlI1() {
      return Animation(this.IllIIIl1ll);
   }

   public int[][] I1lIIII1III1lIlIl1l(float[] var1) {
      return this.II1Il11l111II11IIl(var1, true);
   }

   public int[][] l11lIlIIll1III1_R1(float[] var1) {
      return null;
   }

   private void l1IIIIIlllIlIlI1111l1llIl1II() {
      II1Il11l111II11IIl(this.lI111I1I1l1I.I1IllllII11I1IIlIl1IlllI1I1lI, this.l1Il1ll1ll1I, this.lI111I1I1l1I.lIIlI11ll, this.I1IIll11I);
      II1Il11l111II11IIl(
         this.lI111I1I1l1I.IlIII1I1IIl1I1lIlII1I, this.IlllI111l1lIIll1I, this.lI111I1I1l1I.III1I1Il1I11I1l1IllII, this.lI1I1Illl1lIl1IllIIl1l11l
      );
      int var1 = this.lI111I1I1l1I.II1l1l1ll1IlIllI1I1III1lll11l;

      for (int var2 = 0; var2 < var1; var2++) {
         double var3 = I1l11IIlIIIll1l1lI1II(this.I1IIll11I[var2] + this.lI1I1Illl1lIl1IllIIl1l11l[var2]);
         double var5 = I1l11IIlIIIll1l1lI1II(this.I1IIll11I[var1 + var2] + this.lI1I1Illl1lIl1IllIIl1l11l[var1 + var2]);
         double var7 = Math.tanh(this.I1IIll11I[2 * var1 + var2] + this.lI1I1Illl1lIl1IllIIl1l11l[2 * var1 + var2]);
         double var9 = I1l11IIlIIIll1l1lI1II(this.I1IIll11I[3 * var1 + var2] + this.lI1I1Illl1lIl1IllIIl1l11l[3 * var1 + var2]);
         double var11 = var5 * this.lII111I1IIII[var2] + var3 * var7;
         this.lII111I1IIII[var2] = (float)var11;
         this.IlllI111l1lIIll1I[var2] = (float)(var9 * Math.tanh(var11));
      }
   }

   public boolean ll11I11lIIl11ll11I() {
      return this.lIIIlIl1Il11111I;
   }

   private int l1I1IlllIlI(float[] var1, int var2) {
      double var3 = Math.max(this.lI111I1I1l1I.l1l1l1Il11Il1llIIlIl1IIlIIl, 1.0E-6);
      double var5 = Double.NEGATIVE_INFINITY;

      for (int var7 = 0; var7 < var2; var7++) {
         var5 = Math.max(var5, var1[var7] / var3);
      }

      double var14 = 0.0;

      for (int var9 = 0; var9 < var2; var9++) {
         this.I1111I1lIIIl1IIlllI1lII11IIII[var9] = Math.exp(var1[var9] / var3 - var5);
         var14 += this.I1111I1lIIIl1IIlllI1lII11IIII[var9];
      }

      for (int var15 = 0; var15 < var2; var15++) {
         this.I1111I1lIIIl1IIlllI1lII11IIII[var15] = this.I1111I1lIIIl1IIlllI1lII11IIII[var15] / var14;
      }

      if (this.lI111I1I1l1I.l1lIIlllll1llIIIIll1 < 1.0F) {
         this.CloudManager(var2);
      }

      double var16 = this.III1lIll1lIl1I1lll.nextDouble();
      double var11 = 0.0;

      for (int var13 = 0; var13 < var2; var13++) {
         var11 += this.I1111I1lIIIl1IIlllI1lII11IIII[var13];
         if (var16 <= var11) {
            return var13;
         }
      }

      return var2 - 1;
   }

   private int[][] II1Il11l111II11IIl(float[] var1, boolean var2) {
      this.MojangApi(var1);
      this.l1IIIIIlllIlIlI1111l1llIl1II();
      II1Il11l111II11IIl(this.lI111I1I1l1I.lIl1l1lll1Il111l11lIIllll111, this.IlllI111l1lIIll1I, this.lI111I1I1l1I.IIIIlIIIll111lll, this.I1IIlIl1);
      Ill111IlI11l(this.I1IIlIl1);
      int[][] var3 = new int[this.lI111I1I1l1I.Il11lll1l1lIII1I1l111llIlI][2];

      for (int var4 = 0; var4 < this.lI111I1I1l1I.Il11lll1l1lIII1I1l111llIlI; var4++) {
         int var5 = 0;
         System.arraycopy(this.I1IIlIl1, 0, this.IIl11l11lI1I11IIIl111l, var5, this.I1IIlIl1.length);
         var5 += this.I1IIlIl1.length;
         System.arraycopy(
            this.lI111I1I1l1I.llIllIl11llll11l11I11l[this.ll1IIl1l1l1II1III11lIl1ll1], 0, this.IIl11l11lI1I11IIIl111l, var5, this.lI111I1I1l1I.Il1II111II
         );
         var5 += this.lI111I1I1l1I.Il1II111II;
         System.arraycopy(
            this.lI111I1I1l1I.lll1lIllIlllI1l11IIlIIll[this.IIll11IlII1ll1ll1II11I], 0, this.IIl11l11lI1I11IIIl111l, var5, this.lI111I1I1l1I.Il1II111II
         );
         var5 += this.lI111I1I1l1I.Il1II111II;
         System.arraycopy(this.IllIIIl1ll, 0, this.IIl11l11lI1I11IIIl111l, var5, this.lI111I1I1l1I.II1I11IIl1ll1I1lIlllIIlllIl);
         this.l111llI111I1I();
         II1Il11l111II11IIl(
            this.lI111I1I1l1I.l111I1llI11lIlI, this.lI1l11l1l1lll1I1I1l11IlI1I11, this.lI111I1I1l1I.IIl1l1l1ll1IIllII11I, this.lI1l1lIIIIl1l1IIIIl1111lIIl
         );
         int var6 = var2
            ? II1Il11l111II11IIl(this.lI1l1lIIIIl1l1IIIIl1111lIIl, this.lI111I1I1l1I.Illll1IIIIIl)
            : this.l1I1IlllIlI(this.lI1l1lIIIIl1l1IIIIl1111lIIl, this.lI111I1I1l1I.Illll1IIIIIl);
         int var7 = 2 * var4;
         this.l1I1lI1II11I11l1Il11l11l[var7] = var6;
         this.IlIlIIlIll[var7] = this.lI1l1lIIIIl1l1IIIIl1111lIIl[var6];
         System.arraycopy(this.lI1l11l1l1lll1I1I1l11IlI1I11, 0, this.ll1l11l11Il, 0, this.lI111I1I1l1I.llI1IlllIlII11l1I1111II11l);
         System.arraycopy(
            this.lI111I1I1l1I.llIllIl11llll11l11I11l[var6], 0, this.ll1l11l11Il, this.lI111I1I1l1I.llI1IlllIlII11l1I1111II11l, this.lI111I1I1l1I.Il1II111II
         );
         II1Il11l111II11IIl(this.lI111I1I1l1I.I1I11I1llII, this.ll1l11l11Il, this.lI111I1I1l1I.Il11l1lI111IIIIlll1lIl, this.I1lIl1I1llI111lllI1l);
         Ill111IlI11l(this.I1lIl1I1llI111lllI1l);
         II1Il11l111II11IIl(
            this.lI111I1I1l1I.ll1l1l1I1111IlIIlIIllI, this.I1lIl1I1llI111lllI1l, this.lI111I1I1l1I.lIlIlIII11IIllll1l1lIlI, this.lI1l1lIIIIl1l1IIIIl1111lIIl
         );
         int var8 = var2
            ? II1Il11l111II11IIl(this.lI1l1lIIIIl1l1IIIIl1111lIIl, this.lI111I1I1l1I.l1Il1Il1lIIIII1IIlII)
            : this.l1I1IlllIlI(this.lI1l1lIIIIl1l1IIIIl1111lIIl, this.lI111I1I1l1I.l1Il1Il1lIIIII1IIlII);
         this.l1I1lI1II11I11l1Il11l11l[var7 + 1] = var8;
         this.IlIlIIlIll[var7 + 1] = this.lI1l1lIIIIl1l1IIIIl1111lIIl[var8];
         var3[var4][0] = var2 ? this.MojangApi(0, var6) : this.I1lIIII1III1lIlIl1l(0, var6);
         var3[var4][1] = var2 ? this.MojangApi(1, var8) : this.I1lIIII1III1lIlIl1l(1, var8);
         this.ll1IIl1l1l1II1III11lIl1ll1 = var6;
         this.IIll11IlII1ll1ll1II11I = var8;
         boolean var9 = var6 == this.lI111I1I1l1I.I111111ll1 && var8 == this.lI111I1I1l1I.I1l1IllI1IIIlII1;
         if (this.lIIIlIl1Il11111I && var9) {
            this.lIIIlIl1Il11111I = false;
            Arrays.fill(this.IllIIIl1ll, 0.0F);
         } else if (!this.lIIIlIl1Il11111I && !var9) {
            this.lIIIlIl1Il11111I = true;
            this.II1Il11l111II11IIl(var6, var8, var2);
         }
      }

      return var3;
   }

   public double IlI1I111111llIII1I11l111() {
      return Animation(this.lI1l11l1l1lll1I1I1l11IlI1I11);
   }

   private static int II1Il11l111II11IIl(float[] var0, int var1) {
      int var2 = 0;

      for (int var3 = 1; var3 < var1; var3++) {
         if (var0[var3] > var0[var2]) {
            var2 = var3;
         }
      }

      return var2;
   }

   public l1lI1l1(IlI1111II1l1lI var1) {
      this.lI111I1I1l1I = var1;
      int var2 = Math.max(this.lI111I1I1l1I.Illll1IIIIIl, this.lI111I1I1l1I.l1Il1Il1lIIIII1IIlII);
      this.IlllI111l1lIIll1I = new float[this.lI111I1I1l1I.II1l1l1ll1IlIllI1I1III1lll11l];
      this.lII111I1IIII = new float[this.lI111I1I1l1I.II1l1l1ll1IlIllI1I1III1lll11l];
      this.lI1l11l1l1lll1I1I1l11IlI1I11 = new float[this.lI111I1I1l1I.llI1IlllIlII11l1I1111II11l];
      this.l1Il1ll1ll1I = new float[this.lI111I1I1l1I.Il1lIll111111ll1l1l1lI1l1I1];
      this.I1IIlIl1 = new float[this.lI111I1I1l1I.llI1IlllIlII11l1I1111II11l];
      this.I1IIll11I = new float[4 * this.lI111I1I1l1I.II1l1l1ll1IlIllI1I1III1lll11l];
      this.lI1I1Illl1lIl1IllIIl1l11l = new float[4 * this.lI111I1I1l1I.II1l1l1ll1IlIllI1I1III1lll11l];
      this.IIl11l11lI1I11IIIl111l = new float[this.lI111I1I1l1I.llI1IlllIlII11l1I1111II11l
         + 2 * this.lI111I1I1l1I.Il1II111II
         + this.lI111I1I1l1I.II1I11IIl1ll1I1lIlllIIlllIl];
      this.ll1lI1l1l = new float[3 * this.lI111I1I1l1I.llI1IlllIlII11l1I1111II11l];
      this.l1lIIlI1lII111lll1IIlll1lIIll = new float[3 * this.lI111I1I1l1I.llI1IlllIlII11l1I1111II11l];
      this.ll1l11l11Il = new float[this.lI111I1I1l1I.llI1IlllIlII11l1I1111II11l + this.lI111I1I1l1I.Il1II111II];
      this.I1lIl1I1llI111lllI1l = new float[this.lI111I1I1l1I.llI1IlllIlII11l1I1111II11l];
      this.lI1l1lIIIIl1l1IIIIl1111lIIl = new float[var2];
      this.I1111I1lIIIl1IIlllI1lII11IIII = new double[var2];
      this.l1I1lI1II11I11l1Il11l11l = new int[2 * this.lI111I1I1l1I.Il11lll1l1lIII1I1l111llIlI];
      this.IlIlIIlIll = new float[this.l1I1lI1II11I11l1Il11l11l.length];
      this.IllIIIl1ll = new float[this.lI111I1I1l1I.II1I11IIl1ll1I1lIlllIIlllIl];
      this.IIlII1l1I1II1llI = new float[this.lI111I1I1l1I.llI1IlllIlII11l1I1111II11l + 2 * this.lI111I1I1l1I.Il1II111II];
      this.II1l111II1I = new float[this.lI111I1I1l1I.lIIIII111l1IlIl1lIlllll];
      this.II1IIllI11lIlII1ll1lI1Il = new float[2 * this.lI111I1I1l1I.II1I11IIl1ll1I1lIlllIIlllIl];
      this.reset();
   }

   public double II1IIlI11() {
      return Animation(this.IlllI111l1lIIll1I);
   }

   private void l111llI111I1I() {
      II1Il11l111II11IIl(
         this.lI111I1I1l1I.lllllllII1lI11I11Ill1I11, this.IIl11l11lI1I11IIIl111l, this.lI111I1I1l1I.Il1I11lIll1l1I11l1Ill1llI1I1I1, this.ll1lI1l1l
      );
      II1Il11l111II11IIl(this.lI111I1I1l1I.IIIIIIlIII1, this.lI1l11l1l1lll1I1I1l11IlI1I11, this.lI111I1I1l1I.l1I11I11III, this.l1lIIlI1lII111lll1IIlll1lIIll);
      int var1 = this.lI111I1I1l1I.llI1IlllIlII11l1I1111II11l;

      for (int var2 = 0; var2 < var1; var2++) {
         double var3 = I1l11IIlIIIll1l1lI1II(this.ll1lI1l1l[var2] + this.l1lIIlI1lII111lll1IIlll1lIIll[var2]);
         double var5 = I1l11IIlIIIll1l1lI1II(this.ll1lI1l1l[var1 + var2] + this.l1lIIlI1lII111lll1IIlll1lIIll[var1 + var2]);
         double var7 = Math.tanh(this.ll1lI1l1l[2 * var1 + var2] + var3 * this.l1lIIlI1lII111lll1IIlll1lIIll[2 * var1 + var2]);
         this.lI1l11l1l1lll1I1I1l11IlI1I11[var2] = (float)((1.0 - var5) * var7 + var5 * this.lI1l11l1l1lll1I1I1l11IlI1I11[var2]);
      }
   }

   private void II1Il11l111II11IIl(int var1, int var2, boolean var3) {
      int var4 = 0;
      System.arraycopy(this.I1IIlIl1, 0, this.IIlII1l1I1II1llI, var4, this.I1IIlIl1.length);
      var4 += this.I1IIlIl1.length;
      System.arraycopy(this.lI111I1I1l1I.llIllIl11llll11l11I11l[var1], 0, this.IIlII1l1I1II1llI, var4, this.lI111I1I1l1I.Il1II111II);
      var4 += this.lI111I1I1l1I.Il1II111II;
      System.arraycopy(this.lI111I1I1l1I.lll1lIllIlllI1l11IIlIIll[var2], 0, this.IIlII1l1I1II1llI, var4, this.lI111I1I1l1I.Il1II111II);
      II1Il11l111II11IIl(this.lI111I1I1l1I.IIIlII1l1IllII1, this.IIlII1l1I1II1llI, this.lI111I1I1l1I.I1IlII1lI1I1lIl1I, this.II1l111II1I);
      Ill111IlI11l(this.II1l111II1I);
      II1Il11l111II11IIl(this.lI111I1I1l1I.l1llIlIl11llII1l, this.II1l111II1I, this.lI111I1I1l1I.IlIlIII11lIIII, this.II1IIllI11lIlII1ll1lI1Il);

      for (int var5 = 0; var5 < this.lI111I1I1l1I.II1I11IIl1ll1I1lIlllIIlllIl; var5++) {
         if (var3) {
            this.IllIIIl1ll[var5] = this.II1IIllI11lIlII1ll1lI1Il[var5];
         } else {
            float var6 = Math.max(-8.0F, Math.min(4.0F, this.II1IIllI11lIlII1ll1lI1Il[this.lI111I1I1l1I.II1I11IIl1ll1I1lIlllIIlllIl + var5]));
            this.IllIIIl1ll[var5] = this.II1IIllI11lIlII1ll1lI1Il[var5] + (float)(Math.exp(0.5 * var6) * this.III1lIll1lIl1I1lll.nextGaussian());
         }
      }
   }

   private static double I1l11IIlIIIll1l1lI1II(double var0) {
      return 1.0 / (1.0 + Math.exp(-var0));
   }

   private void CloudManager(int var1) {
      Integer[] var2 = new Integer[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = var3;
      }

      Arrays.sort(var2, (var1x, var2x) -> Double.compare(this.I1111I1lIIIl1IIlllI1lII11IIII[var2x], this.I1111I1lIIIl1IIlllI1lII11IIII[var1x]));
      double var10 = 0.0;
      boolean var5 = false;
      Integer[] var6 = var2;
      int var7 = var6.length;

      for (int var8 = 0; var8 < var7; var8++) {
         int var9 = var6[var8];
         if (var5) {
            this.I1111I1lIIIl1IIlllI1lII11IIII[var9] = 0.0;
         } else {
            var10 += this.I1111I1lIIIl1IIlllI1lII11IIII[var9];
            if (var10 >= this.lI111I1I1l1I.l1lIIlllll1llIIIIll1) {
               var5 = true;
            }
         }
      }

      for (int var11 = 0; var11 < var1; var11++) {
         this.I1111I1lIIIl1IIlllI1lII11IIII[var11] = this.I1111I1lIIIl1IIlllI1lII11IIII[var11] / var10;
      }
   }

   private int MojangApi(int var1, int var2) {
      int var3 = this.lI111I1I1l1I.ll1l111I11IIlll1lIlI1[var1][var2];
      int var4 = this.lI111I1I1l1I.l1llI11l11I1l11IllIII1Il1[var1][var2];
      if (var3 == var4) {
         return var3;
      }

      int var5 = Math.min(Math.abs(var3), Math.abs(var4));
      int var6 = Math.max(Math.abs(var3), Math.abs(var4));
      int var7 = Math.max(var5, Math.min(var6, (int)Math.round(Math.sqrt((double)var5 * var6))));
      return var3 > 0 ? var7 : -var7;
   }

   private int I1lIIII1III1lIlIl1l(int var1, int var2) {
      int var3 = this.lI111I1I1l1I.ll1l111I11IIlll1lIlI1[var1][var2];
      int var4 = this.lI111I1I1l1I.l1llI11l11I1l11IllIII1Il1[var1][var2];
      if (var3 == var4) {
         return var3;
      }

      int var5 = Math.min(Math.abs(var3), Math.abs(var4));
      int var6 = Math.max(Math.abs(var3), Math.abs(var4));
      double var7 = Math.log(var5) + this.III1lIll1lIl1I1lll.nextDouble() * (Math.log(var6 + 1.0) - Math.log(var5));
      int var9 = Math.max(var5, Math.min(var6, (int)Math.exp(var7)));
      return var3 > 0 ? var9 : -var9;
   }

   private static void II1Il11l111II11IIl(float[][] var0, float[] var1, float[] var2, float[] var3) {
      for (int var4 = 0; var4 < var0.length; var4++) {
         double var5 = var2[var4];

         for (int var7 = 0; var7 < var0[var4].length; var7++) {
            var5 += var0[var4][var7] * var1[var7];
         }

         var3[var4] = (float)var5;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static double Animation(float[] var0) {
      double var1 = 0.0;

      for (float var6 : var0) {
         var1 += (double)var6 * var6;
      }

      return Math.sqrt(var1);
   }

   public int[] IllllII1l1IIIl1Il1lII() {
      return (int[])this.l1I1lI1II11I11l1Il11l11l.clone();
   }
}
