package org.zenith;

import net.minecraft.util.math.MathHelper;

public final class lll1llIl1lIIl11111l111lI1l1l {
   public static final lll1llIl1lIIl11111l111lI1l1l.II1Il11l111II11IIl LS = (var0, var2, var4) -> false;
   private static lll1llIl1lIIl11111l111lI1l1l.II1Il11l111II11IIl LU = LS;
   private static final float LV = 0.008333334F;
   private static final int LW = 900;
   private static final float LX = (float) (Math.PI * 2);
   public final int LY;
   public final int LZ;
   public final float Ma;
   private final double Mb;
   private final double Mc;
   private final double Md;
   private final float Me;
   private final float Mf;
   private final float Mg;
   private final float Mh;
   private final float Mi;
   private final float Mj;
   private final float[] Mk;
   private final float[] Ml;
   private final float[] Mm;
   private final float[] Mn;
   private final float[] Mo;
   private final float[] Mp;
   private final float[] Mq;
   private final float[] Mr;
   private final float[] Ms;
   private final float[] Mt;
   private final float[] Mu;
   private final float[] Mv;
   private final float[] Mw;
   private final float[] Mx;
   private final boolean[] My;
   private float time;
   private static final int __avt = __aetherealVaultGate();

   public double I111111I11l1IIlI11l1(int var1) {
      return this.Md + this.Mm[var1];
   }

   public boolean l1l1Il1Il1l11II(int var1) {
      return this.My[var1];
   }

   public float IlIl1llI1II11lI111lIl1(int var1) {
      return this.Mr[var1];
   }

   public float l11l1111lll(int var1) {
      return this.Mv[var1];
   }

   public float llII111111(int var1) {
      return this.My[var1] ? 0.0F : this.Mn[var1];
   }

   private boolean PotionItemFilter(float var1, float var2, float var3) {
      return LU.solid(this.Mb + var1, this.Mc + var2, this.Md + var3);
   }

   public float I1lIII1I1l1I(int var1) {
      return this.My[var1] ? 0.0F : this.Mp[var1];
   }

   public float l1lIII1I1l(int var1) {
      return this.Mx[var1];
   }

   public float I1lIIl1Il1lIll1lIl1l11lIlI(int var1) {
      return this.My[var1] ? 0.0F : this.Mo[var1] + this.Mq[var1];
   }

   public float l1Il1IlI1IllIl1I(int var1) {
      return this.Mt[var1];
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public float lIIlIIl11Ill1l1l1IIIIII(int var1) {
      float var2 = this.llII111111(var1);
      float var3 = this.I1lIIl1Il1lIll1lIl1l11lIlI(var1);
      float var4 = this.I1lIII1I1l1I(var1);
      return MathHelper.sqrt(var2 * var2 + var3 * var3 + var4 * var4);
   }

   public void CosmeticsAssets(float var1) {
      if (!(var1 <= this.time)) {
         int var2;
         for (var2 = 0; this.time < var1 && var2 < 900; var2++) {
            this.l1IIIIIl1Il1I();
            this.time += 0.008333334F;
         }

         if (var2 >= 900) {
            this.time = var1;
         }
      }
   }

   private lll1llIl1lIIl11111l111lI1l1l(int var1, lIII1Il1l1I1l1111l1IllIl var2, int var3, float var4) {
      this.LY = var1;
      this.LZ = Math.max(1, var3);
      this.Ma = var4;
      this.Mb = var2.Lv;
      this.Mc = var2.Lw;
      this.Md = var2.Lx;
      boolean var5 = var1 == 2;
      this.Me = var5 ? 4.2F : 3.4F;
      this.Mf = var5 ? 4.4F : 3.2F;
      this.Mg = var5 ? 0.42F : 0.28F;
      this.Mh = var5 ? 0.74F : 0.55F;
      this.Mi = var5 ? 0.35F : 0.45F;
      this.Mj = var5 ? 14.0F : 10.0F;
      int var6 = this.LZ;
      this.Mk = new float[var6];
      this.Ml = new float[var6];
      this.Mm = new float[var6];
      this.Mn = new float[var6];
      this.Mo = new float[var6];
      this.Mp = new float[var6];
      this.Mr = new float[var6];
      this.Ms = new float[var6];
      this.Mt = new float[var6];
      this.Mu = new float[var6];
      this.Mv = new float[var6];
      this.Mw = new float[var6];
      this.Mq = new float[var6];
      this.Mx = new float[var6];
      this.My = new boolean[var6];
      long var7 = var2.Lt;

      for (int var9 = 0; var9 < var6; var9++) {
         float var10 = (var9 + JumpCircleRenderer.II1Il11l111II11IIl(var7, var9, 3) * 0.8F) / var6 * (float) (Math.PI * 2);
         double var11 = MathHelper.cos(var10);
         double var13 = MathHelper.sin(var10);
         double var15 = -var13;
         double var17 = var11;
         float var19 = JumpCircleRenderer.II1Il11l111II11IIl(var7, var9, 0) * (float) (Math.PI * 2);
         float var20 = var5
            ? 0.15F + JumpCircleRenderer.II1Il11l111II11IIl(var7, var9, 1) * 1.55F
            : 0.22F + JumpCircleRenderer.II1Il11l111II11IIl(var7, var9, 1) * 1.15F;
         float var21 = MathHelper.sin(var20);
         float var22 = MathHelper.cos(var20);
         float var23 = MathHelper.cos(var19);
         float var24 = MathHelper.sin(var19);
         double var25 = var11 * var22 + var15 * var23 * var21;
         double var27 = var24 * var21 + (var5 ? 0.35 : 0.0);
         double var29 = var13 * var22 + var17 * var23 * var21;
         float var31 = var5
            ? (2.0F + JumpCircleRenderer.II1Il11l111II11IIl(var7, var9, 2) * 4.5F) * var4
            : (1.4F + JumpCircleRenderer.II1Il11l111II11IIl(var7, var9, 2) * 2.6F) * var4;
         this.Mn[var9] = (float)(var25 * var31);
         this.Mo[var9] = (float)(var27 * var31);
         this.Mp[var9] = (float)(var29 * var31);
         double var32 = Math.sqrt(var25 * var25 + var27 * var27 + var29 * var29);
         if (var32 < 1.0E-6) {
            var25 = 0.0;
            var27 = 1.0;
            var29 = 0.0;
            var32 = 1.0;
         }

         this.Mr[var9] = (float)(var25 / var32);
         this.Ms[var9] = (float)(var27 / var32);
         this.Mt[var9] = (float)(var29 / var32);
         this.Mu[var9] = this.Mr[var9];
         this.Mv[var9] = this.Ms[var9];
         this.Mw[var9] = this.Mt[var9];
      }
   }

   public float l1I1Ill1lI1ll1l111Il(int var1) {
      return this.Mu[var1];
   }

   public boolean l1IIl11lI(int var1, int var2, float var3) {
      return this.LY == var1 && this.LZ == var2 && Math.abs(this.Ma - var3) < 1.0E-4F;
   }

   public float l111lIl1l11lll11Ill11Il1111II1(int var1) {
      return this.Ms[var1];
   }

   public double lllI1l1lI(int var1) {
      return this.Mc + this.Ml[var1];
   }

   public static void II1Il11l111II11IIl(lll1llIl1lIIl11111l111lI1l1l.II1Il11l111II11IIl var0) {
      if (__avt == 23070) {
         LU = var0 == null ? LS : var0;
      } else {
         throw new IllegalStateException();
      }
   }

   public double I1llI1lI1II1l1lI1IlIl(int var1) {
      return this.Mb + this.Mk[var1];
   }

   public float llI1lI1I11lllIIllll(int var1) {
      return this.Mw[var1];
   }

   public static lll1llIl1lIIl11111l111lI1l1l II1Il11l111II11IIl(int var0, lIII1Il1l1I1l1111l1IllIl var1, int var2, float var3) {
      if (__avt == 23070) {
         return new lll1llIl1lIIl11111l111lI1l1l(var0, var1, var2, var3);
      } else {
         throw new IllegalStateException();
      }
   }

   public float l1IIIIIl1Il1I(int var1) {
      return 0.0F;
   }

   private void l1IIIIIl1Il1I() {
      float var1 = Math.max(0.0F, 1.0F - this.Me * 0.008333334F);

      for (int var2 = 0; var2 < this.LZ; var2++) {
         if (this.Mx[var2] > 0.0F) {
            this.Mx[var2] = Math.max(0.0F, this.Mx[var2] - 0.045833334F);
         }

         if (!this.My[var2]) {
            this.Mn[var2] = this.Mn[var2] * var1;
            this.Mo[var2] = this.Mo[var2] * var1;
            this.Mp[var2] = this.Mp[var2] * var1;
            this.Mq[var2] = Math.max(-this.Mj, this.Mq[var2] - this.Mf * 0.008333334F);
            float var3 = this.Mn[var2];
            float var4 = this.Mo[var2] + this.Mq[var2];
            float var5 = this.Mp[var2];
            float var6 = this.Mk[var2];
            float var7 = this.Ml[var2];
            float var8 = this.Mm[var2];
            float var9 = var6 + var3 * 0.008333334F;
            float var10 = var7 + var4 * 0.008333334F;
            float var11 = var8 + var5 * 0.008333334F;
            boolean var12 = false;
            boolean var13 = false;
            if (this.PotionItemFilter(var9, var7, var8)) {
               var3 = -var3 * this.Mg;
               var9 = var6;
               var12 = true;
            }

            if (this.PotionItemFilter(var9, var10, var8)) {
               if (var4 < 0.0F) {
                  var13 = true;
               }

               var4 = -var4 * this.Mg;
               var10 = var7;
               var3 *= this.Mh;
               var5 *= this.Mh;
               var12 = true;
            }

            if (this.PotionItemFilter(var9, var10, var11)) {
               var5 = -var5 * this.Mg;
               var11 = var8;
               var12 = true;
            }

            this.Mk[var2] = var9;
            this.Ml[var2] = var10;
            this.Mm[var2] = var11;
            float var14 = var3 * var3 + var4 * var4 + var5 * var5;
            if (var14 > 1.0E-8F) {
               float var15 = 1.0F / MathHelper.sqrt(var14);
               this.Mr[var2] = var3 * var15;
               this.Ms[var2] = var4 * var15;
               this.Mt[var2] = var5 * var15;
            }

            if (var12) {
               this.Mn[var2] = var3;
               this.Mo[var2] = var4;
               this.Mp[var2] = var5;
               this.Mq[var2] = 0.0F;
               this.Mx[var2] = 1.0F;
               if (var13 && var14 < this.Mi * this.Mi) {
                  this.My[var2] = true;
                  this.Mn[var2] = 0.0F;
                  this.Mo[var2] = 0.0F;
                  this.Mp[var2] = 0.0F;
                  this.Mq[var2] = 0.0F;
               }
            }
         }
      }
   }

   public interface II1Il11l111II11IIl {
      boolean solid(double var1, double var3, double var5);
   }
}
