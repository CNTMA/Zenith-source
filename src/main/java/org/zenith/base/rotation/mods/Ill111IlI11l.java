package org.zenith.base.rotation.mods;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.math.MathHelper;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;

public final class Ill111IlI11l extends I1l1I1II1ll1ll1111 {
   private static final float lIIlIl1lIIIIl11I = 0.05F;
   private static final float I11I1II1II1l11I1 = 0.045F;
   private static final float IIllI1lI1IIIII11l1l1l1llll1 = 0.06F;
   private static final float l1I11llllI11lIl = 3.5F;
   private static final float lIllIl111I1ll1I1l1I1lIl = 1.5F;
   private static final float II111II1III1 = 2.5F;
   private static final long I1II1lllI11lIlIIllllI1lI = 250000000L;
   private static final long l11I1ll1IlIIlI11l = 400000000L;
   private static final float lI1llIIl1llIIl = 8.0F;
   private final float III11IIl1l1l1lI;
   private final int IIIll1l11I;
   private final int l1IlIII1IlI1I1ll1lII11llIlll;
   private boolean active;
   private float lI1111lI1IlI1lIllIl1Illl;
   private float lIl111I1llll1IlIlllIlI1I;
   private float IIlIll1I11llIII11lII11l1111Ill;
   private float Ill11lIl1lll111llll1II11;
   private float l1I1III1lI;
   private float l1lll1ll1II11IIIIIl1IIlII;
   private float IIlIlll111l;
   private float lIllIIlllIllIIIll;
   private float l1l1II1lI1lI11Il11lII1llI1Ill;
   private float l1IIII1l11ll1lIIll;
   private float IlI11I1ll1lI1I11IlI1Il1;
   private int lIIll1IIl1IIII1111l11Illl1l1ll;
   private float I1111Il11l111lIIlII1lI1 = 1.0F;
   private final float ll1II11lII11IIlII1l1I1II11 = ThreadLocalRandom.current().nextBoolean() ? 1.0F : -1.0F;
   private float IllI11I;
   private float IllI1IIll11IIIll1lIIl1Ill1IIl;
   private long II1l1l1l11111ll1ll1l;
   private long llll11ll1Ill1llIIlI1III1I;
   private static final int __avt = 23070;

   private static void ceilIt() {
   }

   public Ill111IlI11l() {
      this(1.0F, 0, 0);
   }

   public Rotation l1lll11l1l(Rotation var1) {
      if (__avt == 23070) {
         Rotation var2 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
         float var3 = var2.I1lIlI1lI11I1lIIII();
         float var4 = var2.lIl11l1I1lllI1I1l();
         float var5 = var3 + MathHelper.wrapDegrees(var1.I1lIlI1lI11I1lIIII() - var3);
         float var6 = MathHelper.clamp(var1.lIl11l1I1lllI1I1l(), -90.0F, 90.0F);
         long var7 = System.nanoTime();
         if (var7 - this.II1l1l1l11111ll1ll1l > 250000000L) {
            this.active = false;
            this.lIIll1IIl1IIII1111l11Illl1l1ll = 0;
         }

         this.II1l1l1l11111ll1ll1l = var7;
         if (this.active) {
            this.Ill111IlI11l(var3, var5, var6);
         }

         if (!this.active) {
            float var9 = (float)Math.hypot(var5 - var3, var6 - var4);
            if (var9 <= this.I1111Il11l111lIIlII1lI1) {
               return var2;
            }

            this.II1Il11l111II11IIl(var3, var4, var5, var6, var9, var7);
         }

         if (this.lIIll1IIl1IIII1111l11Illl1l1ll > 0) {
            this.lIIll1IIl1IIII1111l11Illl1l1ll--;
            return var2;
         }

         float var19 = this.IIlIlll11I1III1IIlIl111111ll(this.l1IIII1l11ll1lIIll / this.l1l1II1lI1lI11Il11lII1llI1Ill);
         this.l1IIII1l11ll1lIIll = Math.min(this.l1IIII1l11ll1lIIll + 1.0F, this.l1l1II1lI1lI11Il11lII1llI1Ill);
         float var10 = this.l1IIII1l11ll1lIIll / this.l1l1II1lI1lI11Il11lII1llI1Ill;
         float var11 = this.IIlIlll11I1III1IIlIl111111ll(var10);
         float var12 = CaptchaLogger(this.lI1111lI1IlI1lIllIl1Illl, this.IIlIll1I11llIII11lII11l1111Ill, this.l1I1III1lI, var11);
         float var13 = CaptchaLogger(this.lIl111I1llll1IlIlllIlI1I, this.Ill11lIl1lll111llll1II11, this.l1lll1ll1II11IIIIIl1IIlII, var11);
         float var14 = (float)Math.hypot(this.l1I1III1lI - this.lI1111lI1IlI1lIllIl1Illl, this.l1lll1ll1II11IIIIIl1IIlII - this.lIl111I1llll1IlIlllIlI1I);
         float var15 = (var11 - var19) * var14;
         ThreadLocalRandom var16 = ThreadLocalRandom.current();
         float var17 = 0.035F * var15 + 0.015F;
         this.IllI11I = this.IllI11I * 0.55F + (float)var16.nextGaussian() * var17;
         this.IllI1IIll11IIIll1lIIl1Ill1IIl = this.IllI1IIll11IIIll1lIIl1Ill1IIl * 0.55F + (float)var16.nextGaussian() * var17 * 0.8F;
         float var18 = 1.0F - var10;
         var12 += this.IllI11I * var18;
         var13 += this.IllI1IIll11IIIll1lIIl1Ill1IIl * var18;
         if (var10 >= 1.0F) {
            this.active = false;
            this.llll11ll1Ill1llIIlI1III1I = var7;
         }

         var12 = var3 + MathHelper.wrapDegrees(var12 - var3);
         return new Rotation(var12, MathHelper.clamp(var13, -90.0F, 90.0F));
      } else {
         throw new IllegalStateException();
      }
   }

   private static float CaptchaLogger(float var0, float var1, float var2, float var3) {
      float var4 = 1.0F - var3;
      return var4 * var4 * var0 + 2.0F * var4 * var3 * var1 + var3 * var3 * var2;
   }

   private void Ill111IlI11l(float var1, float var2, float var3) {
      if (__avt == 23070) {
         float var4 = var1 + MathHelper.wrapDegrees(this.IIlIlll111l - var1);
         float var5 = var2 - var4;
         float var6 = var3 - this.lIllIIlllIllIIIll;
         float var7 = (float)Math.hypot(var5, var6);
         if (!(var7 <= 1.0E-4F)) {
            float var8 = (float)Math.hypot(this.l1I1III1lI - this.lI1111lI1IlI1lIllIl1Illl, this.l1lll1ll1II11IIIIIl1IIlII - this.lIl111I1llll1IlIlllIlI1I);
            if (var7 > Math.max(2.5F, var8 * 0.35F)) {
               this.active = false;
            } else {
               this.l1I1III1lI += var5;
               this.l1lll1ll1II11IIIIIl1IIlII = MathHelper.clamp(this.l1lll1ll1II11IIIIIl1IIlII + var6, -90.0F, 90.0F);
               this.IIlIll1I11llIII11lII11l1111Ill += var5 * 0.5F;
               this.Ill11lIl1lll111llll1II11 += var6 * 0.5F;
               this.IIlIlll111l = var2;
               this.lIllIIlllIllIIIll = var3;
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private float IIlIlll11I1III1IIlIl111111ll(float var1) {
      float var2 = (float)Math.pow(MathHelper.clamp(var1, 0.0F, 1.0F), this.IlI11I1ll1lI1I11IlI1Il1);
      return var2 * var2 * var2 * (10.0F - 15.0F * var2 + 6.0F * var2 * var2);
   }

   private void II1Il11l111II11IIl(float var1, float var2, float var3, float var4, float var5, long var6) {
      ThreadLocalRandom var8 = ThreadLocalRandom.current();
      boolean var9 = var5 < 8.0F && var6 - this.llll11ll1Ill1llIIlI1III1I < 400000000L;
      float var10 = var9 ? 1.5F : 3.5F;
      float var11 = 0.045F + 0.06F * (float)(Math.log(var5 / var10 + 1.0F) / Math.log(2.0));
      var11 *= (float)Math.exp(var8.nextGaussian() * 0.12) * this.III11IIl1l1l1lI;
      this.l1l1II1lI1lI11Il11lII1llI1Ill = Math.max(1.6F, var11 / 0.05F);
      this.l1IIII1l11ll1lIIll = 0.0F;
      float var12 = (var3 - var1) / var5;
      float var13 = (var4 - var2) / var5;
      float var14 = -var13;
      float var15 = var12;
      float var16;
      float var17;
      if (!var9 && !(var5 < 3.0F)) {
         var16 = II1Il11l111II11IIl(var8, 0.95F, 0.035F, 0.85F, 1.04F);
         var17 = (float)var8.nextGaussian() * 0.03F * var5;
      } else {
         var16 = II1Il11l111II11IIl(var8, 0.99F, 0.03F, 0.9F, 1.04F);
         var17 = (float)var8.nextGaussian() * 0.015F * var5;
      }

      this.lI1111lI1IlI1lIllIl1Illl = var1;
      this.lIl111I1llll1IlIlllIlI1I = var2;
      this.l1I1III1lI = var1 + (var3 - var1) * var16 + var14 * var17;
      this.l1lll1ll1II11IIIIIl1IIlII = MathHelper.clamp(var2 + (var4 - var2) * var16 + var15 * var17, -90.0F, 90.0F);
      float var18 = var8.nextFloat() < 0.7F ? this.ll1II11lII11IIlII1l1I1II11 : -this.ll1II11lII11IIlII1l1I1II11;
      float var19 = var18 * Math.abs((float)var8.nextGaussian()) * 0.07F * var5;
      this.IIlIll1I11llIII11lII11l1111Ill = (this.lI1111lI1IlI1lIllIl1Illl + this.l1I1III1lI) * 0.5F + var14 * var19;
      this.Ill11lIl1lll111llll1II11 = MathHelper.clamp((this.lIl111I1llll1IlIlllIlI1I + this.l1lll1ll1II11IIIIIl1IIlII) * 0.5F + var15 * var19, -90.0F, 90.0F);
      this.IlI11I1ll1lI1I11IlI1Il1 = 0.8F + var8.nextFloat() * 0.15F;
      if (var9) {
         this.lIIll1IIl1IIII1111l11Illl1l1ll = 0;
      } else if (this.l1IlIII1IlI1I1ll1lII11llIlll > 0) {
         this.lIIll1IIl1IIII1111l11Illl1l1ll = this.IIIll1l11I + var8.nextInt(this.l1IlIII1IlI1I1ll1lII11llIlll - this.IIIll1l11I + 1);
      } else {
         this.lIIll1IIl1IIII1111l11Illl1l1ll = var5 > 25.0F && var8.nextFloat() < 0.5F ? 1 : 0;
      }

      this.I1111Il11l111lIIlII1lI1 = 0.6F + var8.nextFloat() * 0.7F;
      this.IIlIlll111l = var3;
      this.lIllIIlllIllIIIll = var4;
      this.active = true;
   }

   private static float II1Il11l111II11IIl(ThreadLocalRandom var0, float var1, float var2, float var3, float var4) {
      return MathHelper.clamp(var1 + (float)var0.nextGaussian() * var2, var3, var4);
   }

   public Ill111IlI11l(float var1, int var2, int var3) {
      this.III11IIl1l1l1lI = var1;
      this.IIIll1l11I = var2;
      this.l1IlIII1IlI1I1ll1lII11llIlll = Math.max(var2, var3);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
