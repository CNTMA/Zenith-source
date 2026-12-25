package org.zenith;

final class IllIllIlIIIIl1 {
   private static final float lllII1l1Il11I111IIIIllI11l = -100.0F;
   private final float IlIl111lI1ll;
   private final float IIIl1lIlII1lIIIIlIllIIlIl;
   private final float lIIlIl11IlIII1l;
   private final float l1111I11I11111ll1lII1lI1l1;
   private final float Ill1l111Il1;
   private float I1Il11l11II;
   private float l1lIlI11IlIIIIllI1l1Il11lI1;
   private float I1llIII1I1;
   private float I1IllIl1l11Ill;
   private float IIlIlI1lllI1l1l1111IIll1lI = -60.0F;
   private float I11IIIl11ll11l111l111ll1I = 1.0F;
   private final float[] IlIlI1I1I1l1IIIIlII1111lI1I = new float[960];
   private static final int __avt = 23070;

   static float II1Il11l111II11IIl(short[] var0, int var1) {
      double var2 = 0.0;

      for (int var4 = 0; var4 < var1; var4++) {
         float var5 = var0[var4] / 32768.0F;
         var2 += var5 * var5;
      }

      return II1Il11I11lIlII1I1l11lIlIIl1l(Math.sqrt(var2 / Math.max(1, var1)));
   }

   IllIllIlIIIIl1() {
      double var1 = 0.010471975511965976;
      double var3 = Math.sin(var1) / 1.4142;
      double var5 = Math.cos(var1);
      double var7 = 1.0 + var3;
      this.IlIl111lI1ll = (float)((1.0 + var5) / 2.0 / var7);
      this.IIIl1lIlII1lIIIIlIllIIlIl = (float)(-(1.0 + var5) / var7);
      this.lIIlIl11IlIII1l = (float)((1.0 + var5) / 2.0 / var7);
      this.l1111I11I11111ll1lII1lI1l1 = (float)(-2.0 * var5 / var7);
      this.Ill1l111Il1 = (float)((1.0 - var3) / var7);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   void reset() {
      if (__avt == 23070) {
         this.I1Il11l11II = this.l1lIlI11IlIIIIllI1l1Il11lI1 = this.I1llIII1I1 = this.I1IllIl1l11Ill = 0.0F;
         this.IIlIlI1lllI1l1l1111IIll1lI = -60.0F;
         this.I11IIIl11ll11l111l111ll1I = 1.0F;
      } else {
         throw new IllegalStateException();
      }
   }

   private static float CosmeticsLoader(float var0) {
      float var1 = Math.abs(var0);
      if (var1 <= 0.6F) {
         return var0;
      }

      float var2 = (var1 - 0.6F) / 0.4F;
      float var3 = 0.6F + 0.4F * (float)Math.tanh(var2);
      return Math.copySign(Math.min(var3, 1.0F), var0);
   }

   float II1Il11l111II11IIl(short[] var1, float var2, boolean var3) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      double var4 = 0.0;

      for (int var6 = 0; var6 < var1.length; var6++) {
         float var7 = var1[var6] / 32768.0F;
         float var8 = this.IlIl111lI1ll * var7
            + this.IIIl1lIlII1lIIIIlIllIIlIl * this.I1Il11l11II
            + this.lIIlIl11IlIII1l * this.l1lIlI11IlIIIIllI1l1Il11lI1
            - this.l1111I11I11111ll1lII1lI1l1 * this.I1llIII1I1
            - this.Ill1l111Il1 * this.I1IllIl1l11Ill;
         this.l1lIlI11IlIIIIllI1l1Il11lI1 = this.I1Il11l11II;
         this.I1Il11l11II = var7;
         this.I1IllIl1l11Ill = this.I1llIII1I1;
         this.I1llIII1I1 = Math.abs(var8) < 1.0E-20F ? 0.0F : var8;
         float var9 = CosmeticsLoader(var8 * var2);
         this.IlIlI1I1I1l1IIIIlII1111lI1I[var6] = var9;
         var4 += var9 * var9;
      }

      float var11 = II1Il11I11lIlII1I1l11lIlIIl1l(Math.sqrt(var4 / var1.length));
      float var12 = 1.0F;
      if (var3) {
         this.IIlIlI1lllI1l1l1111IIll1lI = var11 < this.IIlIlI1lllI1l1l1111IIll1lI ? var11 : Math.min(-20.0F, this.IIlIlI1lllI1l1l1111IIll1lI + 0.05F);
         float var13 = var11 - this.IIlIlI1lllI1l1l1111IIll1lI;
         float var15 = IllIllIlIIIIl1.II1Il11l111II11IIl.clamp((var13 - 6.0F) / 6.0F, 0.0F, 1.0F);
         var12 = 0.18F + 0.82F * var15;
      }

      float var14 = var12 > this.I11IIIl11ll11l111l111ll1I ? var12 : this.I11IIIl11ll11l111l111ll1I + (var12 - this.I11IIIl11ll11l111l111ll1I) * 0.13F;
      float var16 = (var14 - this.I11IIIl11ll11l111l111ll1I) / var1.length;

      for (int var10 = 0; var10 < var1.length; var10++) {
         this.I11IIIl11ll11l111l111ll1I += var16;
         var1[var10] = (short)Math.round(this.IlIlI1I1I1l1IIIIlII1111lI1I[var10] * this.I11IIIl11ll11l111l111ll1I * 32767.0F);
      }

      this.I11IIIl11ll11l111l111ll1I = var14;
      return var11;
   }

   static float II1Il11I11lIlII1I1l11lIlIIl1l(double var0) {
      return var0 <= 1.0E-5 ? -100.0F : (float)Math.max(-100.0, 20.0 * Math.log10(var0));
   }

   public static final class II1Il11l111II11IIl {
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      static float clamp(float var0, float var1, float var2) {
         if (__avt == 23070) {
            return var0 < var1 ? var1 : Math.min(var0, var2);
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
