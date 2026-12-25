package org.zenith.base.rotation.mods;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.math.MathHelper;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;

public final class l11IllI1I11 extends I1l1I1II1ll1ll1111 {
   private static final long II1lll1lIIIIlll11l111IlI11II11 = 250000000L;
   private static final int lIlIIll1lI = 3;
   private static final float Il11I1Il111ll1lII1lIllII1 = 0.45F;
   private static final float l111I1I11lI1II111l = 0.3F;
   private static final float lllI1II1IIIIl1lllII1llI11l11l = 0.82F;
   private static final float lI11I11Il1I11Il11IIIl1I = 0.85F;
   private static final float lIll1l1llIl1lIl1I = 38.0F;
   private static final float ll11Il1lI1Il1llI1l1I = 11.0F;
   private final float[] I1IIII11IIIl1lIl1I1l1l = new float[4];
   private final float[] l1lIIll1l1l1lIIlI1lIIl1IlllI1 = new float[4];
   private int lI1111I111I1l11lIIII1III;
   private int lIIll1IIl1IIII1111l11Illl1l1ll = 1;
   private float lIl11llllI1II;
   private float I111II1lll1l11ll1;
   private float llIIIIIlII1l1II1lll1llllIl;
   private float IlIlI1ll1IIII;
   private float IllI11I;
   private float IllI1IIll11IIIll1lIIl1Ill1IIl;
   private float IIIIIl1l1l1II = Float.NaN;
   private float Illll1llIl1llIl1;
   private boolean ll11III1l1l1lI;
   private float Il1l1Illll1IIII1l1lIlII1lIlll = 1.8F;
   private float lllII1IIIlI11Il1llIll1I11 = 14.0F;
   private float IIll1II11Il1ll = 14.0F;
   private float I111I1llI1I1l1lIIl1 = 1.0F;
   private long II1l1l1l11111ll1ll1l;
   private static final int __avt = 23070;

   public Rotation II1Il11l111II11IIl(Rotation var1, boolean var2) {
      if (__avt == 23070) {
         Rotation var3 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
         float var4 = var3.I1lIlI1lI11I1lIIII();
         float var5 = var3.lIl11l1I1lllI1I1l();
         ThreadLocalRandom var6 = ThreadLocalRandom.current();
         long var7 = System.nanoTime();
         if (var7 - this.II1l1l1l11111ll1ll1l > 250000000L) {
            this.II1Il11l111II11IIl(var5, var6);
         }

         this.II1l1l1l11111ll1ll1l = var7;
         if (var6.nextFloat() < 0.01F) {
            this.IIll1II11Il1ll = 8.0F + var6.nextFloat() * 14.0F;
         }

         this.lllII1IIIlI11Il1llIll1I11 = this.lllII1IIIlI11Il1llIll1I11 + (this.IIll1II11Il1ll - this.lllII1IIIlI11Il1llIll1I11) * 0.03F;
         float var9 = var2
            ? MathHelper.clamp(var1.lIl11l1I1lllI1I1l(), -60.0F, 70.0F)
            : this.lllII1IIIlI11Il1llIll1I11 + MathHelper.clamp(var1.lIl11l1I1lllI1I1l() - this.lllII1IIIlI11Il1llIll1I11, -6.0F, 6.0F) * 0.3F;
         float var10 = var4 + MathHelper.wrapDegrees(var1.I1lIlI1lI11I1lIIII() - var4);
         this.Illll1l1l1Il(var10, var9);
         int var11 = Math.min(this.lIIll1IIl1IIII1111l11Illl1l1ll, this.lI1111I111I1l11lIIII1III - 1);
         float var12 = var4 + MathHelper.wrapDegrees(this.I1IIII11IIIl1lIl1I1l1l[var11] - var4);
         float var13 = this.l1lIIll1l1l1lIIlI1lIIl1IlllI1[var11];
         float var14 = Float.isNaN(this.IIIIIl1l1l1II) ? 0.0F : MathHelper.wrapDegrees(var12 - this.IIIIIl1l1l1II);
         float var15 = Float.isNaN(this.IIIIIl1l1l1II) ? 0.0F : var13 - this.Illll1llIl1llIl1;
         if (Math.abs(var14) > 6.0F) {
            var14 = 0.0F;
         }

         if (Math.abs(var15) > 6.0F) {
            var15 = 0.0F;
         }

         this.IIIIIl1l1l1II = var12;
         this.Illll1llIl1llIl1 = var13;
         float var16 = var12 - var4;
         float var17 = var13 - var5;
         float var18 = (float)Math.hypot(var16, var17);
         boolean var19 = Math.abs(var14) > 0.4F;
         if (!this.ll11III1l1l1lI && (var18 > this.Il1l1Illll1IIII1l1lIlII1lIlll || var19)) {
            this.ll11III1l1l1lI = true;
         }

         if (this.ll11III1l1l1lI && var18 < 0.5F && !var19 && Math.abs(this.lIl11llllI1II) + Math.abs(this.I111II1lll1l11ll1) < 0.4F) {
            this.ll11III1l1l1lI = false;
            this.lIl11llllI1II = this.I111II1lll1l11ll1 = 0.0F;
            this.Il1l1Illll1IIII1l1lIlII1lIlll = 1.2F + var6.nextFloat() * 1.6F;
         }

         if (!this.ll11III1l1l1lI) {
            return var3;
         }

         float var20 = 0.45F * this.I111I1llI1I1l1lIIl1;
         float var21 = 0.3F * this.I111I1llI1I1l1lIIl1;
         float var22 = var20 * var20 * var16 - 1.64F * var20 * (this.lIl11llllI1II - var14 * 0.85F);
         float var23 = var21 * var21 * var17 - 1.64F * var21 * (this.I111II1lll1l11ll1 - var15 * 0.85F);
         float var24 = 11.0F * this.I111I1llI1I1l1lIIl1;
         this.lIl11llllI1II = this.lIl11llllI1II + MathHelper.clamp(var22, -var24, var24);
         this.I111II1lll1l11ll1 = this.I111II1lll1l11ll1 + MathHelper.clamp(var23, -var24 * 0.6F, var24 * 0.6F);
         float var25 = 38.0F * this.I111I1llI1I1l1lIIl1;
         this.lIl11llllI1II = MathHelper.clamp(this.lIl11llllI1II, -var25, var25);
         this.I111II1lll1l11ll1 = MathHelper.clamp(this.I111II1lll1l11ll1, -var25 * 0.5F, var25 * 0.5F);
         float var26 = Math.abs(this.lIl11llllI1II) + Math.abs(this.I111II1lll1l11ll1);
         float var27 = 0.015F + var26 * 0.012F;
         this.IllI11I = this.IllI11I * 0.6F + (float)var6.nextGaussian() * var27;
         this.IllI1IIll11IIIll1lIIl1Ill1IIl = this.IllI1IIll11IIIll1lIIl1Ill1IIl * 0.6F + (float)var6.nextGaussian() * var27 * 0.7F;
         float var28 = this.lIl11llllI1II + this.IllI11I + this.llIIIIIlII1l1II1lll1llllIl;
         float var29 = this.I111II1lll1l11ll1 + this.IllI1IIll11IIIll1lIIl1Ill1IIl + this.IlIlI1ll1IIII;
         float var30 = Rotation.IllI11l1III();
         if (!(var30 > 0.0F) || Float.isInfinite(var30)) {
            var30 = 0.15F;
         }

         float var31 = Math.round(var28 / var30) * var30;
         float var32 = Math.round(var29 / var30) * var30;
         this.llIIIIIlII1l1II1lll1llllIl = var28 - var31;
         this.IlIlI1ll1IIII = var29 - var32;
         float var33 = MathHelper.clamp(var5 + var32, -90.0F, 90.0F);
         return new Rotation(var4 + var31, var33, true);
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(float var1, ThreadLocalRandom var2) {
      this.lIl11llllI1II = this.I111II1lll1l11ll1 = 0.0F;
      this.llIIIIIlII1l1II1lll1llllIl = this.IlIlI1ll1IIII = 0.0F;
      this.IllI11I = this.IllI1IIll11IIIll1lIIl1Ill1IIl = 0.0F;
      this.IIIIIl1l1l1II = Float.NaN;
      this.lI1111I111I1l11lIIII1III = 0;
      this.lIIll1IIl1IIII1111l11Illl1l1ll = 1 + var2.nextInt(2);
      this.ll11III1l1l1lI = false;
      this.Il1l1Illll1IIII1l1lIlII1lIlll = 1.2F + var2.nextFloat() * 1.6F;
      this.lllII1IIIlI11Il1llIll1I11 = MathHelper.clamp(var1, 4.0F, 26.0F);
      this.IIll1II11Il1ll = 8.0F + var2.nextFloat() * 14.0F;
   }

   public void CloudPresence(float var1) {
      if (__avt == 23070) {
         this.I111I1llI1I1l1lIIl1 = MathHelper.clamp(var1, 0.3F, 1.5F);
      } else {
         throw new IllegalStateException();
      }
   }

   private void Illll1l1l1Il(float var1, float var2) {
      for (int var3 = 3; var3 > 0; var3--) {
         this.I1IIII11IIIl1lIl1I1l1l[var3] = this.I1IIII11IIIl1lIl1I1l1l[var3 - 1];
         this.l1lIIll1l1l1lIIlI1lIIl1IlllI1[var3] = this.l1lIIll1l1l1lIIlI1lIIl1IlllI1[var3 - 1];
      }

      this.I1IIII11IIIl1lIl1I1l1l[0] = var1;
      this.l1lIIll1l1l1lIIlI1lIIl1IlllI1[0] = var2;
      if (this.lI1111I111I1l11lIIII1III < 4) {
         this.lI1111I111I1l11lIIII1III++;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
