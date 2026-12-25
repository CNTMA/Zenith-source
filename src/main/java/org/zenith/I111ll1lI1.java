package org.zenith;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class I111ll1lI1 {
   private static final MinecraftClient I1I1llll1I111ll1Il = MinecraftClient.getInstance();
   static final double IlIIIIIIl1Il11I = 0.05;
   private static final int l1lIl11lll11I = 5;
   private static final double IllI1Ill1l11I11 = 0.08;
   private static final double Il1l1lII11I1Il1IIIlI11l1I = -0.6;
   final lIIIIIll1I1I1I.lIIl11l111lIIl1ll l1lll11I1II1ll;
   final double ll1lI11IIlIl1I1l1l1l1lIl11Il1;
   final double IIl1I1II1lIll11111l11llI1ll1;
   double I1IIl1l1I;
   double I11IlIIlI11l111lIIlIl1lIl;
   double lIlIlI1l11lI1ll1lIll1I;
   double l11I1lIll1III;
   double l1l1ll1IIlll1lIIl11I1II1lll;
   double l11I11lIII1I1;
   double l1lIll1l1III1I;
   double l1IlllIlI1IIIlll1llI11I1IIII;
   double IlI1l1Il1l1Ill1Ill1IlIIlll;
   float Il11l1Il11;
   float lI111llIlIlI1IIIlIl1l;
   float lII1lI1lII1l11IIllIllII;
   float IllII1111I1111;
   boolean IIIlIIllI1I1lI111I11lIl1lIIl;
   boolean l1lIll1lIII;
   boolean IIl1Il1ll;
   double Il1ll1lIl1I11III1l1I;
   double Il1I11Il11I1IIIlI111IlI1;
   double I1lll1lI111111llllI1IIl;
   private static final int __avt = __aetherealVaultGate();

   void begin() {
      this.l11I1lIll1III = this.I1IIl1l1I;
      this.l1l1ll1IIlll1lIIl11I1II1lll = this.I11IlIIlI11l111lIIlIl1lIl;
      this.l11I11lIII1I1 = this.lIlIlI1l11lI1ll1lIll1I;
      this.lI111llIlIlI1IIIlIl1l = this.Il11l1Il11;
      this.IllII1111I1111 = this.lII1lI1lII1l11IIllIllII;
      this.IIl1Il1ll = false;
   }

   float IlI1I11I1111I1I1Illl1lIIl1Il() {
      return (float)MathHelper.clamp(this.Il1ll1lIl1I11III1l1I / 0.05, 0.0, 1.0);
   }

   float lll11lIl1IlllI11lIlI1IlIlIIIIl(float var1) {
      return this.lI111llIlIlI1IIIlIl1l + MathHelper.wrapDegrees(this.Il11l1Il11 - this.lI111llIlIlI1IIIlIl1l) * var1;
   }

   float II1IIlI11I1IlIllIIIIII111lll1I(float var1) {
      return this.IllII1111I1111 + (this.lII1lI1lII1l11IIllIllII - this.IllII1111I1111) * var1;
   }

   boolean l1lllllII11I1I1III1II() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.l1lll11I1II1ll == lIIIIIll1I1I1I.lIIl11l111lIIl1ll.lIlI1III1I1IlI1llllI
            || this.l1lll11I1II1ll == lIIIIIll1I1I1I.lIIl11l111lIIl1ll.llI11III1llI1llI1I1IlII1;
      }
   }

   private void l1l1IIl11IIl1lIlI1Il1lIIl1I1l1() {
      this.l1IlllIlI1IIIlll1llI11I1IIII -= 0.08;
      this.l1IlllIlI1IIIlll1llI11I1IIII *= 0.98;
      if (this.l1IlllIlI1IIIlll1llI11I1IIII < -0.6) {
         this.l1IlllIlI1IIIlll1llI11I1IIII = -0.6;
      }
   }

   private void CloudSocial(boolean var1) {
      if (!(Math.abs(this.IlI1l1Il1l1Ill1Ill1IlIIlll) <= 1.0E-5)) {
         if (!this.IllI1l1l1(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl, this.lIlIlI1l11lI1ll1lIll1I + this.IlI1l1Il1l1Ill1Ill1IlIIlll)) {
            this.lIlIlI1l11lI1ll1lIll1I = this.lIlIlI1l11lI1ll1lIll1I + this.IlI1l1Il1l1Ill1Ill1IlIIlll;
         } else {
            for (double var2 = 0.1; var2 <= (var1 ? 0.6 : 1.2); var2 += 0.1) {
               if (!this.IllI1l1l1(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl + var2, this.lIlIlI1l11lI1ll1lIll1I + this.IlI1l1Il1l1Ill1Ill1IlIIlll)
                  && !this.IllI1l1l1(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl + var2, this.lIlIlI1l11lI1ll1lIll1I)) {
                  this.I11IlIIlI11l111lIIlIl1lIl += var2;
                  this.lIlIlI1l11lI1ll1lIll1I = this.lIlIlI1l11lI1ll1lIll1I + this.IlI1l1Il1l1Ill1Ill1IlIIlll;
                  return;
               }
            }

            if (var1
               && this.IIIlIIllI1I1lI111I11lIl1lIIl
               && !this.IllI1l1l1(
                  this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl + 1.1, this.lIlIlI1l11lI1ll1lIll1I + Math.signum(this.IlI1l1Il1l1Ill1Ill1IlIIlll) * 0.35
               )) {
               this.l1IlllIlI1IIIlll1llI11I1IIII = 0.52;
            }

            this.IlI1l1Il1l1Ill1Ill1IlIIlll = 0.0;
         }
      }
   }

   void IllI1l1l1(double var1, double var3, double var5, double var7, double var9) {
      double var11 = var1 - this.I1IIl1l1I;
      double var13 = var5 - this.lIlIlI1l11lI1ll1lIll1I;
      double var15 = Math.sqrt(var11 * var11 + var13 * var13);
      if (var15 > 0.05) {
         double var17 = Math.min(1.0, var15 / 2.0) * var7;
         double var19 = !this.l1lllllII11I1I1III1II() && !this.IIIlIIllI1I1lI111I11lIl1lIIl ? 0.25 : 1.0;
         double var21 = this.l1lllllII11I1I1III1II() ? 0.062 : 0.06;
         this.l1lIll1l1III1I += var11 / var15 * var17 * var21 * var19;
         this.IlI1l1Il1l1Ill1Ill1IlIIlll += var13 / var15 * var17 * var21 * var19;
      }

      if (this.l1lllllII11I1I1III1II()) {
         this.I1lll1lI111111llllI1IIl += 0.08;
         double var23 = var3
            + var9
            + Math.sin(this.I1lll1lI111111llllI1IIl) * (this.l1lll11I1II1ll == lIIIIIll1I1I1I.lIIl11l111lIIl1ll.llI11III1llI1llI1I1IlII1 ? 0.12 : 0.06);
         double var26 = MathHelper.clamp(var23 - this.I11IlIIlI11l111lIIlIl1lIl, -0.25, 0.25);

         while (this.IllI1l1l1(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl + var26, this.lIlIlI1l11lI1ll1lIll1I) && var26 < 1.0) {
            var26 += 0.1;
         }

         this.I11IlIIlI11l111lIIlIl1lIl += var26 * 0.25;
         this.l1IlllIlI1IIIlll1llI11I1IIII = 0.0;
         this.IIIlIIllI1I1lI111I11lIl1lIIl = false;
         this.IIlIlll11I1III1IIlIl111111ll(false);
         this.CloudSocial(false);
         this.l1lIll1l1III1I *= 0.85;
         this.IlI1l1Il1l1Ill1Ill1IlIIlll *= 0.85;
      } else {
         this.l1l1IIl11IIl1lIlI1Il1lIIl1I1l1();
         this.lIl1ll11llIIIIIlIIlII1Ill1l1();
         this.IIlIlll11I1III1IIlIl111111ll(true);
         this.CloudSocial(true);
         float var24 = this.IIIlIIllI1I1lI111I11lIl1lIIl ? 0.78F : 0.91F;
         this.l1lIll1l1III1I *= var24;
         this.IlI1l1Il1l1Ill1Ill1IlIIlll *= var24;
      }

      double var25 = this.I1IIl1l1I - this.l11I1lIll1III;
      double var27 = this.lIlIlI1l11lI1ll1lIll1I - this.l11I11lIII1I1;
      this.Il1I11Il11I1IIIlI111IlI1 = Math.sqrt(var25 * var25 + var27 * var27) / 0.05;
   }

   void II1Il11l111II11IIl(Vec3d var1) {
      this.I1IIl1l1I = this.l11I1lIll1III = var1.x;
      this.I11IlIIlI11l111lIIlIl1lIl = this.l1l1ll1IIlll1lIIl11I1II1lll = var1.y;
      this.lIlIlI1l11lI1ll1lIll1I = this.l11I11lIII1I1 = var1.z;
      this.l1lIll1l1III1I = this.l1IlllIlI1IIIlll1llI11I1IIII = this.IlI1l1Il1l1Ill1Ill1IlIIlll = 0.0;
      this.Il1ll1lIl1I11III1l1I = 0.0;
   }

   void IllI1l1l1(Vec3d var1) {
   }

   void lI11II1lI11llI1I1lIIl(double var1) {
      if (this.IIIlIIllI1I1lI111I11lIl1lIIl && this.l1IlllIlI1IIIlll1llI11I1IIII <= 0.0) {
         this.l1IlllIlI1IIIlll1llI11I1IIII = var1;
         this.IIIlIIllI1I1lI111I11lIl1lIIl = false;
      }
   }

   boolean IllI1l1l1(double var1, double var3, double var5) {
      return I1I1llll1I111ll1Il.world != null
         && !I1I1llll1I111ll1Il.world
            .isSpaceEmpty(
               new Box(
                  var1 - this.ll1lI11IIlIl1I1l1l1l1lIl11Il1,
                  var3,
                  var5 - this.ll1lI11IIlIl1I1l1l1l1lIl11Il1,
                  var1 + this.ll1lI11IIlIl1I1l1l1l1lIl11Il1,
                  var3 + this.IIl1I1II1lIll11111l11llI1ll1,
                  var5 + this.ll1lI11IIlIl1I1l1l1l1lIl11Il1
               )
            );
   }

   int StoreManager(double var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      this.Il1ll1lIl1I11III1l1I = Math.min(this.Il1ll1lIl1I11III1l1I + Math.max(0.0, var1), 0.25);

      int var3;
      for (var3 = 0; this.Il1ll1lIl1I11III1l1I >= 0.05 && var3 < 5; var3++) {
         this.Il1ll1lIl1I11III1l1I -= 0.05;
      }

      return var3;
   }

   private void IIlIlll11I1III1IIlIl111111ll(boolean var1) {
      if (!(Math.abs(this.l1lIll1l1III1I) <= 1.0E-5)) {
         if (!this.IllI1l1l1(this.I1IIl1l1I + this.l1lIll1l1III1I, this.I11IlIIlI11l111lIIlIl1lIl, this.lIlIlI1l11lI1ll1lIll1I)) {
            this.I1IIl1l1I = this.I1IIl1l1I + this.l1lIll1l1III1I;
         } else {
            for (double var2 = 0.1; var2 <= (var1 ? 0.6 : 1.2); var2 += 0.1) {
               if (!this.IllI1l1l1(this.I1IIl1l1I + this.l1lIll1l1III1I, this.I11IlIIlI11l111lIIlIl1lIl + var2, this.lIlIlI1l11lI1ll1lIll1I)
                  && !this.IllI1l1l1(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl + var2, this.lIlIlI1l11lI1ll1lIll1I)) {
                  this.I11IlIIlI11l111lIIlIl1lIl += var2;
                  this.I1IIl1l1I = this.I1IIl1l1I + this.l1lIll1l1III1I;
                  return;
               }
            }

            if (var1
               && this.IIIlIIllI1I1lI111I11lIl1lIIl
               && !this.IllI1l1l1(this.I1IIl1l1I + Math.signum(this.l1lIll1l1III1I) * 0.35, this.I11IlIIlI11l111lIIlIl1lIl + 1.1, this.lIlIlI1l11lI1ll1lIll1I)) {
               this.l1IlllIlI1IIIlll1llI11I1IIII = 0.52;
            }

            this.l1lIll1l1III1I = 0.0;
         }
      }
   }

   void II1Il11l111II11IIl(double var1, double var3, float var5) {
      float var6 = (float)Math.toDegrees(Math.atan2(var3 - this.lIlIlI1l11lI1ll1lIll1I, var1 - this.I1IIl1l1I)) - 90.0F;
      float var7 = MathHelper.wrapDegrees(var6 - this.Il11l1Il11);
      this.Il11l1Il11 = this.Il11l1Il11 + MathHelper.clamp(var7 * 0.28F, -var5, var5);
   }

   private void lIl1ll11llIIIIIlIIlII1Ill1l1() {
      boolean var1 = this.IIIlIIllI1I1lI111I11lIl1lIIl;
      this.IIIlIIllI1I1lI111I11lIl1lIIl = false;
      if (!this.IllI1l1l1(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl + this.l1IlllIlI1IIIlll1llI11I1IIII, this.lIlIlI1l11lI1ll1lIll1I)) {
         this.I11IlIIlI11l111lIIlIl1lIl = this.I11IlIIlI11l111lIIlIl1lIl + this.l1IlllIlI1IIIlll1llI11I1IIII;
      } else {
         if (this.l1IlllIlI1IIIlll1llI11I1IIII < 0.0) {
            double var2 = this.I11IlIIlI11l111lIIlIl1lIl + this.l1IlllIlI1IIIlll1llI11I1IIII;
            double var4 = this.I11IlIIlI11l111lIIlIl1lIl;

            for (int var6 = 0; var6 < 8; var6++) {
               double var7 = (var2 + var4) * 0.5;
               if (this.IllI1l1l1(this.I1IIl1l1I, var7, this.lIlIlI1l11lI1ll1lIll1I)) {
                  var2 = var7;
               } else {
                  var4 = var7;
               }
            }

            this.I11IlIIlI11l111lIIlIl1lIl = var4;
            this.IIIlIIllI1I1lI111I11lIl1lIIl = true;
         }

         this.l1IlllIlI1IIIlll1llI11I1IIII = 0.0;
      }

      if (!this.IIIlIIllI1I1lI111I11lIl1lIIl && this.IllI1l1l1(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl - 0.02, this.lIlIlI1l11lI1ll1lIll1I)) {
         this.IIIlIIllI1I1lI111I11lIl1lIIl = true;
      }

      this.IIl1Il1ll = this.IIIlIIllI1I1lI111I11lIl1lIIl && !var1;
   }

   I111ll1lI1(lIIIIIll1I1I1I.lIIl11l111lIIl1ll var1, double var2, double var4) {
      this.l1lll11I1II1ll = var1;
      this.ll1lI11IIlIl1I1l1l1l1lIl11Il1 = var2;
      this.IIl1I1II1lIll11111l11llI1ll1 = var4;
   }

   Vec3d lIl11I1111lIll1lIll(float var1) {
      return new Vec3d(
         MathHelper.lerp(var1, this.l11I1lIll1III, this.I1IIl1l1I),
         MathHelper.lerp(var1, this.l1l1ll1IIlll1lIIl11I1II1lll, this.I11IlIIlI11l111lIIlIl1lIl),
         MathHelper.lerp(var1, this.l11I11lIII1I1, this.lIlIlI1l11lI1ll1lIll1I)
      );
   }

   void l11II1IIl1IIlIll1IIl(double var1, double var3) {
      float var5 = (float)Math.toDegrees(Math.atan2(var3 - this.lIlIlI1l11lI1ll1lIll1I, var1 - this.I1IIl1l1I)) - 90.0F;
      float var6 = MathHelper.clamp(MathHelper.wrapDegrees(var5 - this.Il11l1Il11), -55.0F, 55.0F);
      this.lII1lI1lII1l11IIllIllII = this.lII1lI1lII1l11IIllIllII + (var6 - this.lII1lI1lII1l11IIllIllII) * 0.2F;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
