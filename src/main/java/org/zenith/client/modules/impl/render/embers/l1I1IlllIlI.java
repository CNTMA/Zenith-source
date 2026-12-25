package org.zenith.client.modules.impl.render.embers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

final class l1I1IlllIlI {
   private static final int qD = 5;
   private static final int qE = 12;
   private final l1I1IlllIlI.II1Il11l111II11IIl[] qF;
   private final long qG = System.currentTimeMillis();
   private final Random qH = new Random();
   private float qI;
   private float qJ;
   private float qK;
   private static final int __avt = 23070;

   private static double Ill1lI1III11I111IlIIl(double var0) {
      return var0 * var0;
   }

   void II1Il11l111II11IIl(org.zenith.client.modules.impl.render.embers.II1Il11l111II11IIl var1, float var2, float var3) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (!(var3 <= 0.0F)) {
         float var4 = this.qK > 1.0E-4F ? 1.0F / this.qK : 0.0F;

         for (l1I1IlllIlI.II1Il11l111II11IIl var8 : this.qF) {
            var8.rd = var8.rd + var2 * 9.0F * var3 * this.qI;

            while (var8.rd >= 1.0F) {
               var8.rd--;
               int var9 = 3 + this.qH.nextInt(9);
               double var10 = var8.ll1lI11IIlIl1I1l1l1l1lIl11Il1;
               double var12 = Animation((var8.qW[var9] - var8.qZ[var9]) * var4) * 0.25 + this.qH.nextGaussian() * 0.25;
               double var14 = Animation((var8.qX[var9] - var8.ra[var9]) * var4) * 0.25 + 0.35 + this.qH.nextDouble() * 0.3;
               double var16 = Animation((var8.qY[var9] - var8.rc[var9]) * var4) * 0.25 + this.qH.nextGaussian() * 0.25;
               var1.II1Il11l111II11IIl(
                  var8.qW[var9] + this.qH.nextGaussian() * var10,
                  var8.qX[var9] + this.qH.nextGaussian() * var10,
                  var8.qY[var9] + this.qH.nextGaussian() * var10,
                  var12,
                  var14,
                  var16,
                  0.016F + this.qH.nextFloat() * 0.03F
               );
            }
         }
      }
   }

   private static double Animation(double var0) {
      return Math.max(-20.0, Math.min(20.0, var0));
   }

   boolean II1Il11l111II11IIl(org.zenith.client.modules.impl.render.embers.II1Il11l111II11IIl var1, LivingEntity var2, int var3, float var4) {
      if (this.qI < 0.6F) {
         return false;
      }

      ArrayList var5 = new ArrayList<>(List.of(this.qF));
      Collections.shuffle(var5, this.qH);
      int var6 = Math.min(var5.size(), 2 + var3 * 2);

      for (int var7 = 0; var7 < var6; var7++) {
         l1I1IlllIlI.II1Il11l111II11IIl var8 = (l1I1IlllIlI.II1Il11l111II11IIl)var5.get(var7);
         var1.II1Il11l111II11IIl(var8.qW[11], var8.qX[11], var8.qY[11], var2, var7 * 0.045F, var4);
      }

      this.qJ = 1.0F;
      return true;
   }

   l1I1IlllIlI() {
      ArrayList var1 = new ArrayList();

      for (byte var2 = -1; var2 <= 1; var2 += 2) {
         for (int var3 = 0; var3 < 5; var3++) {
            float var4 = var3 / 4.0F;
            double var5 = -0.15 + var4 * 1.45;
            l1I1IlllIlI.II1Il11l111II11IIl var7 = new l1I1IlllIlI.II1Il11l111II11IIl();
            var7.qL = 1.36 - var4 * 0.05;
            var7.qM = 0.15;
            var7.qN = var2 * 0.12;
            var7.qO = 0.55;
            var7.qP = var2 * (Math.sin(var5) * 1.15 + 0.25);
            var7.qQ = Math.cos(var5) * 0.95;
            var7.qR = -0.45 - var4 * 0.25;
            var7.qS = 2.15 - var4 * 0.45;
            var7.ll1lI11IIlIl1I1l1l1l1lIl11Il1 = 0.085 - var4 * 0.01;
            var7.qT = 0.16;
            var7.qU = 0.1;
            var7.qV = 2.6;
            var7.II1II1ll1I1II11l1lll1 = var2 * 1.7F + var3 * 0.9F;
            var1.add(var7);
         }
      }

      this.qF = var1.toArray(new l1I1IlllIlI.II1Il11l111II11IIl[0]);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   void II1Il11l111II11IIl(PlayerEntity var1, float var2, float var3, double var4, float var6) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Vec3d var7 = var1.getLerpedPos(var2);
      float var8 = MathHelper.lerpAngleDegrees(var2, var1.lastBodyYaw, var1.bodyYaw);
      double var9 = Math.toRadians(var8);
      double var11 = -Math.sin(var9);
      double var13 = Math.cos(var9);
      double var15 = -Math.cos(var9);
      double var17 = -Math.sin(var9);
      double var19 = var1.isInSneakingPose() ? -0.3 : 0.0;
      float var21 = (float)(System.currentTimeMillis() - this.qG) / 1000.0F;
      this.qI = MathHelper.clamp(var21 / 0.6F, 0.0F, 1.0F);
      this.qJ = Math.max(0.0F, this.qJ - var3 * 1.4F);
      this.qK = var3;

      for (l1I1IlllIlI.II1Il11l111II11IIl var25 : this.qF) {
         System.arraycopy(var25.qW, 0, var25.qZ, 0, 12);
         System.arraycopy(var25.qX, 0, var25.ra, 0, 12);
         System.arraycopy(var25.qY, 0, var25.rc, 0, 12);
         double var26 = var7.x - var11 * var25.qM + var15 * var25.qN;
         double var28 = var7.y + var25.qL + var19;
         double var30 = var7.z - var13 * var25.qM + var17 * var25.qN;
         double var32 = var25.qP * (1.0 + 0.4 * this.qJ);
         double var34 = -var11 * var25.qO + var15 * var32;
         double var36 = var25.qQ + 0.25 * this.qJ;
         double var38 = -var13 * var25.qO + var17 * var32;
         double var40 = Math.sqrt(var34 * var34 + var36 * var36 + var38 * var38);
         var34 /= var40;
         var36 /= var40;
         var38 /= var40;
         double var42 = -var38;
         double var44 = var34;
         double var46 = Math.sqrt(var42 * var42 + var44 * var44);
         if (var46 < 1.0E-5) {
            var42 = var15;
            var44 = var17;
         } else {
            var42 /= var46;
            var44 /= var46;
         }

         double var48 = var25.qS * var6 * this.qI / 11.0;
         double var50 = var26;
         double var52 = var28;
         double var54 = var30;
         var25.qW[0] = var50;
         var25.qX[0] = var52;
         var25.qY[0] = var54;

         for (int var56 = 1; var56 < 12; var56++) {
            double var57 = var56 / 11.0;
            double var59 = Math.pow(var57, 1.15);
            double var61 = var25.qT * Math.sin(var57 * 5.2 - var4 * 2.1 * var25.qV + var25.II1II1ll1I1II11l1lll1) * var59;
            double var63 = var25.qU * Math.sin(var57 * 4.1 - var4 * 1.6 * var25.qV + var25.II1II1ll1I1II11l1lll1 * 1.9) * var59;
            double var65 = var25.qR * Math.pow(var57, 1.3) + var61;
            double var67 = Math.cos(var65);
            double var69 = Math.sin(var65);
            double var71 = var34 * var67 + -var44 * var36 * var69;
            double var73 = var36 * var67 + (var44 * var34 - var42 * var38) * var69;
            double var75 = var38 * var67 + var42 * var36 * var69;
            double var77 = Math.cos(var63);
            double var79 = Math.sin(var63);
            double var81 = var71 * var77 + var75 * var79;
            double var83 = -var71 * var79 + var75 * var77;
            var50 += var81 * var48;
            var52 += var73 * var48;
            var54 += var83 * var48;
            var25.qW[var56] = var50;
            var25.qX[var56] = var52;
            var25.qY[var56] = var54;
         }

         double var90 = Ill1lI1III11I111IlIIl(var25.qW[0] - var25.qZ[0])
            + Ill1lI1III11I111IlIIl(var25.qX[0] - var25.ra[0])
            + Ill1lI1III11I111IlIIl(var25.qY[0] - var25.rc[0]);
         if (!var25.initialized || var90 > 9.0) {
            System.arraycopy(var25.qW, 0, var25.qZ, 0, 12);
            System.arraycopy(var25.qX, 0, var25.ra, 0, 12);
            System.arraycopy(var25.qY, 0, var25.rc, 0, 12);
            var25.initialized = true;
         }
      }
   }

   public static final class II1Il11l111II11IIl {
      double qL;
      double qM;
      double qN;
      double qO;
      double qP;
      double qQ;
      double qR;
      double qS;
      double ll1lI11IIlIl1I1l1l1l1lIl11Il1;
      double qT;
      double qU;
      double qV;
      float II1II1ll1I1II11l1lll1;
      final double[] qW = new double[12];
      final double[] qX = new double[12];
      final double[] qY = new double[12];
      final double[] qZ = new double[12];
      final double[] ra = new double[12];
      final double[] rc = new double[12];
      boolean initialized;
      float rd;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
