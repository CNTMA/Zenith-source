package org.zenith;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public final class llI1lIII {
   private static final MinecraftClient l11IllII1IIlI = MinecraftClient.getInstance();
   private static final double lIllIlllll1I1llllI = 0.05;
   private static final int I1I11lIIlIlII = 5;
   private static final double Il1llI1I = 0.12;
   private static final double lI111l1I111 = 0.72;
   private static final double I11I1I1l1 = 0.08;
   private static final double IlII1llll1lll11lIl1 = 0.98;
   private static final double llIIIl1llll1IlllIlll1II1 = -0.5;
   private static final float I1l11l1IIIl1llIlI11II = 0.6F;
   private static final float l1lIIIIl1I = 0.91F;
   private static final double l1llI1II111 = 0.52;
   private static final double lll11lI1I1I = 0.45;
   private static final double I1lI11ll1111II1111Il1IlIlII1 = 2.0;
   private static final double l1IIIIlIIIl1llI11lI11ll = 10.0;
   private static final double IIl1lI1111I1lIIll = 1.1;
   private double I1IIl1l1I;
   private double I11IlIIlI11l111lIIlIl1lIl;
   private double lIlIlI1l11lI1ll1lIll1I;
   private double l11I1lIll1III;
   private double l1l1ll1IIlll1lIIl11I1II1lll;
   private double l11I11lIII1I1;
   private double l1lIll1l1III1I;
   private double l1IlllIlI1IIIlll1llI11I1IIII;
   private double IlI1l1Il1l1Ill1Ill1IlIIlll;
   private float Il11l1Il11;
   private float lI111llIlIlI1IIIlIl1l;
   private boolean IIIlIIllI1I1lI111I11lIl1lIIl;
   private boolean l1lIll1lIII;
   private double Il1ll1lIl1I11III1l1I;
   private long lll11llll1l;
   private int ticks;
   private int lIIIlIlllII1I1Il1I1IlI = ThreadLocalRandom.current().nextBoolean() ? 1 : -1;
   private int III1l1llIlll1l1II1Il1l1lIlllI;
   private boolean llI1111lI1l1IIlllII1I11l1II;
   private double Il1I11Il11I1IIIlI111IlI1;
   private static final int __avt = __aetherealVaultGate();

   public Vec3d Il1II11IIIl1I1Il1Il1I1Illl11() {
      float var1 = (float)MathHelper.clamp(this.Il1ll1lIl1I11III1l1I / 0.05, 0.0, 1.0);
      return new Vec3d(
         MathHelper.lerp(var1, this.l11I1lIll1III, this.I1IIl1l1I),
         MathHelper.lerp(var1, this.l1l1ll1IIlll1lIIl11I1II1lll, this.I11IlIIlI11l111lIIlIl1lIl),
         MathHelper.lerp(var1, this.l11I11lIII1I1, this.lIlIlI1l11lI1ll1lIll1I)
      );
   }

   private void l1l11lIIlIlll1llI() {
      this.IIIlIIllI1I1lI111I11lIl1lIIl = false;
      if (!IllI1l1l1(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl + this.l1IlllIlI1IIIlll1llI11I1IIII, this.lIlIlI1l11lI1ll1lIll1I)) {
         this.I11IlIIlI11l111lIIlIl1lIl = this.I11IlIIlI11l111lIIlIl1lIl + this.l1IlllIlI1IIIlll1llI11I1IIII;
      } else {
         if (this.l1IlllIlI1IIIlll1llI11I1IIII < 0.0) {
            double var1 = this.I11IlIIlI11l111lIIlIl1lIl + this.l1IlllIlI1IIIlll1llI11I1IIII;
            double var3 = this.I11IlIIlI11l111lIIlIl1lIl;

            for (int var5 = 0; var5 < 8; var5++) {
               double var6 = (var1 + var3) * 0.5;
               if (IllI1l1l1(this.I1IIl1l1I, var6, this.lIlIlI1l11lI1ll1lIll1I)) {
                  var1 = var6;
               } else {
                  var3 = var6;
               }
            }

            this.I11IlIIlI11l111lIIlIl1lIl = var3;
            this.IIIlIIllI1I1lI111I11lIl1lIIl = true;
         }

         this.l1IlllIlI1IIIlll1llI11I1IIII = 0.0;
      }

      if (!this.IIIlIIllI1I1lI111I11lIl1lIIl && IllI1l1l1(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl - 0.02, this.lIlIlI1l11lI1ll1lIll1I)) {
         this.IIIlIIllI1I1lI111I11lIl1lIIl = true;
      }
   }

   private void l1l1IIl11IIl1lIlI1Il1lIIl1I1l1() {
      this.l1IlllIlI1IIIlll1llI11I1IIII -= 0.08;
      this.l1IlllIlI1IIIlll1llI11I1IIII *= 0.98;
      if (this.l1IlllIlI1IIIlll1llI11I1IIII < -0.5) {
         this.l1IlllIlI1IIIlll1llI11I1IIII = -0.5;
      }
   }

   public void I1Il11IlI(long var1) {
      if (__avt == 23070) {
         this.lll11llll1l = var1;
      } else {
         throw new IllegalStateException();
      }
   }

   public float lI11I111IlIIIlII11l11I1II1() {
      float var1 = (float)MathHelper.clamp(this.Il1ll1lIl1I11III1l1I / 0.05, 0.0, 1.0);
      return this.lI111llIlIlI1IIIlIl1l + MathHelper.wrapDegrees(this.Il11l1Il11 - this.lI111llIlIlI1IIIlIl1l) * var1;
   }

   public long II1lIllIlI1ll1I1I1Illl1I() {
      if (__avt == 23070) {
         return this.lll11llll1l;
      } else {
         throw new IllegalStateException();
      }
   }

   public void II1Il11l111II11IIl(Vec3d var1, float var2, boolean var3, boolean var4, LivingEntity var5, double var6) {
      if (!this.l1lIll1lIII) {
         this.II1Il11l111II11IIl(var1);
         this.l1lIll1lIII = true;
      }

      this.Il1ll1lIl1I11III1l1I = Math.min(this.Il1ll1lIl1I11III1l1I + Math.max(0.0, var6), 0.25);
      int var8 = 0;

      while (this.Il1ll1lIl1I11III1l1I >= 0.05 && var8 < 5) {
         this.Il1ll1lIl1I11III1l1I -= 0.05;
         var8++;
         this.II1Il11l111II11IIl(var1, var2, var3, var4, var5);
      }
   }

   private void II1Il11l111II11IIl(Vec3d var1, LivingEntity var2, boolean var3) {
      double var4 = !this.IIIlIIllI1I1lI111I11lIl1lIIl && var3 ? 0.2 : 1.0;
      if (var2 != null && var2.isAlive()) {
         this.II1Il11l111II11IIl(var1, var2);
      } else {
         this.III1l1llIlll1l1II1Il1l1lIlllI = 0;
         double var6 = l1I1IlllIlI(this.I1IIl1l1I, this.lIlIlI1l11lI1ll1lIll1I, var1.x, var1.z);
         if (var6 > 2.0) {
            double var8 = Math.min(1.0, (var6 - 2.0) / 3.0) * var4;
            double var10 = (var1.x - this.I1IIl1l1I) / var6;
            double var12 = (var1.z - this.lIlIlI1l11lI1ll1lIll1I) / var6;
            this.l1lIll1l1III1I += var10 * var8;
            this.IlI1l1Il1l1Ill1Ill1IlIIlll += var12 * var8;
         } else if (var6 < 0.1) {
            double var15 = ThreadLocalRandom.current().nextDouble() * Math.PI * 2.0;
            this.l1lIll1l1III1I = this.l1lIll1l1III1I + -Math.sin(var15) * 0.1;
            this.IlI1l1Il1l1Ill1Ill1IlIIlll = this.IlI1l1Il1l1Ill1Ill1IlIIlll + Math.cos(var15) * 0.1;
         }
      }

      if (var3) {
         this.l11ll1l1I1I1I1lIl1ll11IlI1IlI();
         this.lI1IIllII11I();
      } else {
         this.I1IIl1l1I = this.I1IIl1l1I + this.l1lIll1l1III1I;
         this.lIlIlI1l11lI1ll1lIll1I = this.lIlIlI1l11lI1ll1lIll1I + this.IlI1l1Il1l1Ill1Ill1IlIIlll;
      }

      float var14 = !this.IIIlIIllI1I1lI111I11lIl1lIIl && var3 ? 0.91F : 0.6F;
      this.l1lIll1l1III1I *= var14;
      this.IlI1l1Il1l1Ill1Ill1IlIIlll *= var14;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean l1l1IIl11IIl1lIlI1Il1lIIl1I1l1_R1() {
      return false;
   }

   private void l11ll1l1I1I1I1lIl1ll11IlI1IlI() {
      if (!(Math.abs(this.l1lIll1l1III1I) <= 1.0E-5)) {
         if (!IllI1l1l1(this.I1IIl1l1I + this.l1lIll1l1III1I, this.I11IlIIlI11l111lIIlIl1lIl, this.lIlIlI1l11lI1ll1lIll1I)) {
            this.I1IIl1l1I = this.I1IIl1l1I + this.l1lIll1l1III1I;
         } else {
            for (double var1 = 0.1; var1 <= 0.6; var1 += 0.1) {
               if (!IllI1l1l1(this.I1IIl1l1I + this.l1lIll1l1III1I, this.I11IlIIlI11l111lIIlIl1lIl + var1, this.lIlIlI1l11lI1ll1lIll1I)
                  && !IllI1l1l1(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl + var1, this.lIlIlI1l11lI1ll1lIll1I)) {
                  this.I11IlIIlI11l111lIIlIl1lIl += var1;
                  this.I1IIl1l1I = this.I1IIl1l1I + this.l1lIll1l1III1I;
                  return;
               }
            }

            if (this.IIIlIIllI1I1lI111I11lIl1lIIl
               && this.l1IlllIlI1IIIlll1llI11I1IIII <= 0.0
               && !IllI1l1l1(this.I1IIl1l1I + Math.signum(this.l1lIll1l1III1I) * 0.35, this.I11IlIIlI11l111lIIlIl1lIl + 1.0, this.lIlIlI1l11lI1ll1lIll1I)) {
               this.l1IlllIlI1IIIlll1llI11I1IIII = 0.52;
            }

            this.l1lIll1l1III1I = 0.0;
         }
      }
   }

   private void II1Il11l111II11IIl(Vec3d var1, LivingEntity var2) {
      Box var3 = var2.getBoundingBox().expand(0.1);
      double var4 = (var3.minX + var3.maxX) * 0.5;
      double var6 = (var3.minZ + var3.maxZ) * 0.5;
      double var8 = Math.max((var3.maxX - var3.minX) * 0.5, (var3.maxZ - var3.minZ) * 0.5) + 0.6;
      double var10 = var2.getY();
      if ((!(Math.abs(this.I11IlIIlI11l111lIIlIl1lIl - var10) > 1.0) || !this.IIIlIIllI1I1lI111I11lIl1lIIl)
         && !(l1I1IlllIlI(this.I1IIl1l1I, this.lIlIlI1l11lI1ll1lIll1I, var4, var6) > 4.0)) {
         double var28 = Math.atan2(this.lIlIlI1l11lI1ll1lIll1I - var6, this.I1IIl1l1I - var4);
         double var14 = var28 + 0.3 * this.lIIIlIlllII1I1Il1I1IlI;
         double var16 = Math.atan2(var1.z - var6, var1.x - var4);
         double var18 = MathHelper.wrapDegrees(Math.toDegrees(var14 - var16)) / 180.0 * Math.PI;
         if (var18 > Math.PI / 2) {
            var18 = Math.PI / 2;
            this.lIIIlIlllII1I1Il1I1IlI = -this.lIIIlIlllII1I1Il1I1IlI;
         } else if (var18 < -Math.PI / 2) {
            var18 = -Math.PI / 2;
            this.lIIIlIlllII1I1Il1I1IlI = -this.lIIIlIlllII1I1Il1I1IlI;
         }

         var14 = var16 + var18;
         double var20 = var4 + Math.cos(var14) * var8;
         double var22 = var6 + Math.sin(var14) * var8;
         double var24 = MathHelper.lerp(0.35, this.I1IIl1l1I, var20);
         double var26 = MathHelper.lerp(0.35, this.lIlIlI1l11lI1ll1lIll1I, var22);
         if (!IllI1l1l1(var24, this.I11IlIIlI11l111lIIlIl1lIl, this.lIlIlI1l11lI1ll1lIll1I)
            && l1lll11l1l(var24, this.I11IlIIlI11l111lIIlIl1lIl, this.lIlIlI1l11lI1ll1lIll1I)) {
            this.I1IIl1l1I = var24;
         }

         if (!IllI1l1l1(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl, var26) && l1lll11l1l(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl, var26)) {
            this.lIlIlI1l11lI1ll1lIll1I = var26;
         }

         this.l1lIll1l1III1I = 0.0;
         this.IlI1l1Il1l1Ill1Ill1IlIIlll = 0.0;
         if (this.ticks % 40 == 0) {
            this.lIIIlIlllII1I1Il1I1IlI = -this.lIIIlIlllII1I1Il1I1IlI;
         }

         if (this.IIIlIIllI1I1lI111I11lIl1lIIl) {
            if (++this.III1l1llIlll1l1II1Il1l1lIlllI >= 3) {
               this.l1IlllIlI1IIIlll1llI11I1IIII = 0.45;
               this.III1l1llIlll1l1II1Il1l1lIlllI = 0;
            }
         } else {
            this.III1l1llIlll1l1II1Il1l1lIlllI = 0;
         }
      } else {
         double var12 = Math.atan2(var1.z - var6, var1.x - var4);
         this.I1IIl1l1I = var4 + Math.cos(var12) * var8;
         this.lIlIlI1l11lI1ll1lIll1I = var6 + Math.sin(var12) * var8;
         this.I11IlIIlI11l111lIIlIl1lIl = var10;
         this.l11I1lIll1III = this.I1IIl1l1I;
         this.l1l1ll1IIlll1lIIl11I1II1lll = this.I11IlIIlI11l111lIIlIl1lIl;
         this.l11I11lIII1I1 = this.lIlIlI1l11lI1ll1lIll1I;
         this.l1lIll1l1III1I = this.l1IlllIlI1IIIlll1llI11I1IIII = this.IlI1l1Il1l1Ill1Ill1IlIIlll = 0.0;
         this.III1l1llIlll1l1II1Il1l1lIlllI = 0;
      }
   }

   private void II1Il11l111II11IIl(Vec3d var1) {
      this.I1IIl1l1I = this.l11I1lIll1III = var1.x;
      this.I11IlIIlI11l111lIIlIl1lIl = this.l1l1ll1IIlll1lIIl11I1II1lll = var1.y;
      this.lIlIlI1l11lI1ll1lIll1I = this.l11I11lIII1I1 = var1.z;
      this.Il11l1Il11 = this.lI111llIlIlI1IIIlIl1l = 0.0F;
      this.l1lIll1l1III1I = this.l1IlllIlI1IIIlll1llI11I1IIII = this.IlI1l1Il1l1Ill1Ill1IlIIlll = 0.0;
      this.Il1ll1lIl1I11III1l1I = 0.0;
   }

   public boolean l1II11IllIl1IIII1l1lIllI1l1() {
      return this.llI1111lI1l1IIlllII1I11l1II;
   }

   private void l1I1IlllIlI(Vec3d var1, LivingEntity var2) {
      Vec3d var3 = var2 != null && var2.isAlive() ? var2.getEntityPos() : var1;
      this.Il11l1Il11 = (float)Math.toDegrees(Math.atan2(var3.z - this.lIlIlI1l11lI1ll1lIll1I, var3.x - this.I1IIl1l1I)) - 90.0F;
   }

   private static double l1I1IlllIlI(double var0, double var2, double var4, double var6) {
      double var8 = var0 - var4;
      double var10 = var2 - var6;
      return Math.sqrt(var8 * var8 + var10 * var10);
   }

   private void II1Il11l111II11IIl(Vec3d var1, float var2, boolean var3, boolean var4, LivingEntity var5) {
      this.l11I1lIll1III = this.I1IIl1l1I;
      this.l1l1ll1IIlll1lIIl11I1II1lll = this.I11IlIIlI11l111lIIlIl1lIl;
      this.l11I11lIII1I1 = this.lIlIlI1l11lI1ll1lIll1I;
      this.lI111llIlIlI1IIIlIl1l = this.Il11l1Il11;
      this.ticks++;
      if (!(l1I1IlllIlI(this.I1IIl1l1I, this.lIlIlI1l11lI1ll1lIll1I, var1.x, var1.z) > 10.0) && !(Math.abs(this.I11IlIIlI11l111lIIlIl1lIl - var1.y) > 10.0)) {
         if (!var4 && !var3) {
            this.l1l1IIl11IIl1lIlI1Il1lIIl1I1l1();
            this.l1l11lIIlIlll1llI();
            this.II1Il11l111II11IIl(var1, var5, true);
         } else {
            double var6 = var4 ? Math.sin(this.ticks * 0.08) * 0.08 : 0.0;
            double var8 = var1.y + (var4 ? 1.1 : 0.0) + var6;
            this.I11IlIIlI11l111lIIlIl1lIl = this.I11IlIIlI11l111lIIlIl1lIl + (var8 - this.I11IlIIlI11l111lIIlIl1lIl) * 0.2;
            this.l1IlllIlI1IIIlll1llI11I1IIII = 0.0;
            this.IIIlIIllI1I1lI111I11lIl1lIIl = false;
            this.II1Il11l111II11IIl(var1, var5, false);
         }

         this.l1I1IlllIlI(var1, var5);
         double var10 = this.I1IIl1l1I - this.l11I1lIll1III;
         double var11 = this.lIlIlI1l11lI1ll1lIll1I - this.l11I11lIII1I1;
         this.Il1I11Il11I1IIIlI111IlI1 = Math.sqrt(var10 * var10 + var11 * var11) / 0.05;
         this.llI1111lI1l1IIlllII1I11l1II = this.Il1I11Il11I1IIIlI111IlI1 > (this.llI1111lI1l1IIlllII1I11l1II ? 0.5 : 0.9);
      } else {
         this.II1Il11l111II11IIl(var1);
      }
   }

   private static Box l1I1IlllIlI(double var0, double var2, double var4) {
      return new Box(var0 - 0.12, var2, var4 - 0.12, var0 + 0.12, var2 + 0.72, var4 + 0.12);
   }

   private static boolean IllI1l1l1(double var0, double var2, double var4) {
      return l11IllII1IIlI.world != null && !l11IllII1IIlI.world.isSpaceEmpty(l1I1IlllIlI(var0, var2, var4));
   }

   private void lI1IIllII11I() {
      if (!(Math.abs(this.IlI1l1Il1l1Ill1Ill1IlIIlll) <= 1.0E-5)) {
         if (!IllI1l1l1(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl, this.lIlIlI1l11lI1ll1lIll1I + this.IlI1l1Il1l1Ill1Ill1IlIIlll)) {
            this.lIlIlI1l11lI1ll1lIll1I = this.lIlIlI1l11lI1ll1lIll1I + this.IlI1l1Il1l1Ill1Ill1IlIIlll;
         } else {
            for (double var1 = 0.1; var1 <= 0.6; var1 += 0.1) {
               if (!IllI1l1l1(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl + var1, this.lIlIlI1l11lI1ll1lIll1I + this.IlI1l1Il1l1Ill1Ill1IlIIlll)
                  && !IllI1l1l1(this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl + var1, this.lIlIlI1l11lI1ll1lIll1I)) {
                  this.I11IlIIlI11l111lIIlIl1lIl += var1;
                  this.lIlIlI1l11lI1ll1lIll1I = this.lIlIlI1l11lI1ll1lIll1I + this.IlI1l1Il1l1Ill1Ill1IlIIlll;
                  return;
               }
            }

            if (this.IIIlIIllI1I1lI111I11lIl1lIIl
               && this.l1IlllIlI1IIIlll1llI11I1IIII <= 0.0
               && !IllI1l1l1(
                  this.I1IIl1l1I, this.I11IlIIlI11l111lIIlIl1lIl + 1.0, this.lIlIlI1l11lI1ll1lIll1I + Math.signum(this.IlI1l1Il1l1Ill1Ill1IlIIlll) * 0.35
               )) {
               this.l1IlllIlI1IIIlll1llI11I1IIII = 0.52;
            }

            this.IlI1l1Il1l1Ill1Ill1IlIIlll = 0.0;
         }
      }
   }

   private static boolean l1lll11l1l(double var0, double var2, double var4) {
      if (l11IllII1IIlI.world == null) {
         return true;
      }

      for (double var6 = 0.01; var6 <= 1.5; var6 += 0.25) {
         if (!l11IllII1IIlI.world.isSpaceEmpty(l1I1IlllIlI(var0, var2 - var6, var4))) {
            return true;
         }
      }

      return false;
   }
}
