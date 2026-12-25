package org.zenith.base.rotation.mods;

import java.lang.runtime.ObjectMethods;
import java.util.Random;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1I111ll;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;
import org.zenith.l1I11III1lllIII1l;
import org.zenith.client.modules.impl.combat.Aura;

public final class IIIlll111l111 extends I1l1I1II1ll1ll1111 {
   private static final int lIlllI11lllIl11Il1Il1IIlIl = Integer.MIN_VALUE;
   private static final double l1II1lIIl1 = 0.15190947;
   private static final double l1lllIlI1IllllllI = 0.3;
   private static final double l1111ll1Ill1II1ll11IlllI111 = 1.8;
   private static double lI1I1I1llIIll1I1llll1II1IlI = 3.0;
   private static final double lIll1I111lI1lIIl1lI1IIlIll = 0.8;
   private static final double IlI11l111 = 0.0;
   private static final double lII1lIIllI1lll = 0.7;
   private static final double I11l1II1I1 = 1.6;
   private static final double Il11lI1IIII1Il11I1II1l111 = 4.2;
   private static final int lIll1lllllII1lll1IIllIl1ll11 = 2;
   private static final int l1IllIIllllI11l = 10;
   private static final double II11I1I1IIlIIIII1llll1 = 0.233125;
   private static final double IIIIl11I1IllII1IIlI = 0.424375;
   private static final double lll1llII1I11lll1I1lI11lI1 = 0.0;
   private static final double I1l111Ill11I1 = 2.125;
   private static final double l1lIIllIllIlIII1II11Ill1l = 0.446;
   private static final double llllI1IIl1lI111 = 0.0625;
   private static final double l111II1l1l1lll11II1lIl1lIlIl = 38.0;
   private static final IIIlll111l111.II1Il11l111II11IIl III1l1111lll1IIlllI1I = new IIIlll111l111.II1Il11l111II11IIl(
      0.2014583333,
      0.02,
      1.0,
      300.0,
      0.2,
      85.0,
      0.3975,
      0.77,
      0.685,
      800.0,
      0.85,
      0.685,
      0.4166875,
      0.77,
      0.05,
      0.75,
      0.31828125,
      0.281875,
      3.0,
      60.0,
      23.725,
      0.735,
      0.1353125,
      0.049921875,
      1.2,
      801.0,
      0.6,
      24
   );
   private static final IIIlll111l111.II1Il11l111II11IIl IllIlllI11IIlIl1l111I = new IIIlll111l111.II1Il11l111II11IIl(
      0.54953125,
      0.0105625,
      1.0,
      300.0,
      0.2,
      85.0,
      0.4275,
      0.425,
      0.561,
      300.0,
      0.125,
      0.561,
      0.88334375,
      0.43,
      0.5896875,
      0.75,
      0.1363541667,
      0.865,
      3.0,
      60.0,
      2.0,
      0.514609375,
      0.06859375,
      0.006953125,
      1.2,
      312.0,
      0.6,
      24
   );
   private final IIIlll111l111.l1I1IlllIlI l11l11lI1lIlIl11II111I1IIlII = new IIIlll111l111.l1I1IlllIlI(III1l1111lll1IIlllI1I, 11L);
   private final IIIlll111l111.l1I1IlllIlI IlIlIl11ll1III1lI1lIllI111II = new IIIlll111l111.l1I1IlllIlI(IllIlllI11IIlIl1l111I, 12L);
   private int lll1II1lI1II11IlIlI = Integer.MIN_VALUE;
   private int lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
   private int II11Il1lI1l11I1I = Integer.MIN_VALUE;
   private Rotation lI11IlIIllI111I1lllIlIl1l111;
   private Vec3d l11IlIII1Ill1l11lIl1I;
   private Vec3d l11l11llll11l1IlI1l;
   private double l1IIIIlIllIl = Double.NaN;
   private double lI1l11I11I1I11l1I1I1 = Double.NaN;
   private double IllIII1IlI11llIIIIllIlI1I1ll;
   private double lIII1lI1Il1llIIIl1lIIIIllI;
   private double llIII1lll1l1111;
   private double lI1lIll111l1llI1111IIl1II1;
   private boolean Il11IlIlllIIIl1;
   private boolean I11l1IIlIllll11I;
   private long I1ll111I1I11111I11llllIIlI1l1 = 1374496523L;
   private static final double l1llII1ll1lIlllI1IIIll11 = 1184.9162530815229;
   private static final int __avt = __aetherealVaultGate();

   private static double I1l11IIlIIIll1l1lI1II(double var0, double var2) {
      double var4 = 2369.8325061630458;
      double var6 = var2 - var4 * Math.floor((var2 + 1184.9162530815229) / var4);
      double var8 = Math.max(-900.0, Math.min(900.0, var6));
      return 0.6 * var0 + 0.4 * var8;
   }

   public boolean lll1I11l1111II111IlIlI1Il() {
      return true;
   }

   private static double Ill111IlI11l(double var0, double var2) {
      if (__avt == 23070) {
         double var4 = var0 * 0.7;
         return Math.copySign(Math.min(Math.abs(var4), var2), var0);
      } else {
         throw new IllegalStateException();
      }
   }

   private void lIll1Il1lll111l11l1I1llllI(int var1, int var2) {
      long var3 = Integer.toUnsignedLong(var1) * -7046029254386353131L ^ Integer.toUnsignedLong(var2);
      this.l11l11lI1lIlIl11II111I1IIlII.lIl1IllIII1lI(var3 * 2L + 1L);
      this.IlIlIl11ll1III1lI1lIllI111II.lIl1IllIII1lI(var3 * 2L + 2L);
      this.lll1II1lI1II11IlIlI = var1;
      this.lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
      this.II11Il1lI1l11I1I = Integer.MIN_VALUE;
      this.lI11IlIIllI111I1lllIlIl1l111 = null;
      this.l11IlIII1Ill1l11lIl1I = null;
      this.l11l11llll11l1IlI1l = null;
      this.l1IIIIlIllIl = Double.NaN;
      this.lI1l11I11I1I11l1I1I1 = Double.NaN;
      this.IllIII1IlI11llIIIIllIlI1I1ll = 0.0;
      this.lIII1lI1Il1llIIIl1lIIIIllI = 0.0;
      this.llIII1lll1l1111 = 0.0;
      this.lI1lIll111l1llI1111IIl1II1 = 0.0;
      this.Il11IlIlllIIIl1 = false;
      this.I11l1IIlIllll11I = false;
   }

   public void reset() {
      this.lIll1Il1lll111l11l1I1llllI(Integer.MIN_VALUE, 0);
   }

   private void II1Il11l111II11IIl(int var1, Rotation var2) {
      this.II11Il1lI1l11I1I = var1;
      this.lI11IlIIllI111I1lllIlIl1l111 = var2;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Rotation lIIIIl11l111IIIIl1lI1I11I() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Rotation var1 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
      LivingEntity var2 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
      if (GC.player != null && var2 != null && var2.isAlive()) {
         int var3 = GC.player.age;
         if (var3 == this.II11Il1lI1l11I1I && this.lI11IlIIllI111I1lllIlIl1l111 != null) {
            return this.lI11IlIIllI111I1lllIlIl1l111;
         }

         if (var2.getId() != this.lll1II1lI1II11IlIlI
            || this.lll11l1ll11I1I11I1III1l1l111 != Integer.MIN_VALUE && var3 != this.lll11l1ll11I1I11I1III1l1l111 + 1) {
            this.lIll1Il1lll111l11l1I1llllI(var2.getId(), var3);
         }

         this.lll11l1ll11I1I11I1III1l1l111 = var3;
         float var4 = Rotation.IllI11l1III();
         if (Float.isFinite(var4) && !(var4 <= 0.0F)) {
            Vec3d var5 = GC.player.getEyePos();
            Vec3d var6 = var2.getBoundingBox().getCenter();
            Vec3d var7 = var6;
            if (this.l11l11llll11l1IlI1l != null && lI1I1I1llIIll1I1llll1II1IlI > 0.0) {
               Vec3d var8 = var6.subtract(this.l11l11llll11l1IlI1l);
               double var9 = var8.length();
               if (var9 > 0.8) {
                  var8 = var8.multiply(0.8 / var9);
               }

               var7 = var6.add(var8.multiply(lI1I1I1llIIll1I1llll1II1IlI));
            }

            Rotation var31 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var7.subtract(var5));
            l1I11III1lllIII1l var32 = var1.CosmeticsConfig(var31);
            double var10 = var32.l1llI1lI1l1I1lIIl1lIll() / 0.15190947;
            double var12 = var32.l1llIlI1Il() / 0.15190947;
            double var14 = 0.0;
            double var16 = 0.0;
            if (this.l11IlIII1Ill1l11lIl1I != null) {
               Rotation var18 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var7.subtract(this.l11IlIII1Ill1l11lIl1I));
               l1I11III1lllIII1l var19 = var18.CosmeticsConfig(var31);
               var14 = var19.l1llI1lI1l1I1lIIl1lIll() / 0.15190947;
               var16 = var19.l1llIlI1Il() / 0.15190947;
            }

            if (Double.isFinite(this.l1IIIIlIllIl)) {
               this.llIII1lll1l1111 = I1l11IIlIIIll1l1lI1II(this.llIII1lll1l1111, var10 - this.l1IIIIlIllIl + this.IllIII1IlI11llIIIIllIlI1I1ll);
               this.lI1lIll111l1llI1111IIl1II1 = I1l11IIlIIIll1l1lI1II(
                  this.lI1lIll111l1llI1111IIl1II1, var12 - this.lI1l11I11I1I11l1I1I1 + this.lIII1lI1Il1llIIIl1lIIIIllI
               );
            }

            this.l1IIIIlIllIl = var10;
            this.lI1l11I11I1I11l1I1I1 = var12;
            this.l11IlIII1Ill1l11lIl1I = var5;
            this.l11l11llll11l1IlI1l = var6;
            double var33 = Math.max(0.5, var6.distanceTo(var5));
            double var20 = Math.toDegrees(Math.atan(0.3 / var33)) / 0.15190947;
            double var22 = Math.toDegrees(Math.atan(0.9 / var33)) / 0.15190947;
            if (Double.isFinite(var10) && Double.isFinite(var12) && Double.isFinite(var14) && Double.isFinite(var16)) {
               if (this.Il11IlIlllIIIl1) {
                  this.l11l11lI1lIlIl11II111I1IIlII.lIl1IllIII1lI(this.I1ll111I1I11111I11llllIIlI1l1++);
                  this.Il11IlIlllIIIl1 = false;
               }

               double var24 = this.l11l11lI1lIlIl11II111I1IIlII.II1Il11l111II11IIl(var10, this.llIII1lll1l1111, var20, var14, false);
               if (this.I11l1IIlIllll11I) {
                  this.IlIlIl11ll1III1lI1lIllI111II.lIl1IllIII1lI(this.I1ll111I1I11111I11llllIIlI1l1++);
                  this.I11l1IIlIllll11I = false;
               }

               double var26 = this.IlIlIl11ll1III1lI1lIllI111II.II1Il11l111II11IIl(var12, this.lI1lIll111l1llI1111IIl1II1, var22, var16, var24 == 0.0);
               this.IllIII1IlI11llIIIIllIlI1I1ll = var24;
               this.lIII1lI1Il1llIIIl1lIIIIllI = var26;
               int var28 = (int)Math.floor(var24 * 0.15190947 / var4 + 0.5);
               int var29 = (int)Math.floor(var26 * 0.15190947 / var4 + 0.5);
               if (var28 == 0 && var29 == 0) {
                  this.II1Il11l111II11IIl(var3, var1);
                  return var1;
               } else {
                  lI1I1I1llIIll1I1llll1II1IlI = 3.0;
                  Rotation var30 = var1.IlII1lII1lIIIll(var28 * var4, var29 * var4);
                  System.out.println("yawCounts=" + var24 + " yawErr=" + var10 + " yawDrift=" + this.llIII1lll1l1111 + " lead=" + lI1I1I1llIIll1I1llll1II1IlI);
                  this.II1Il11l111II11IIl(var3, var30);
                  return var30;
               }
            } else {
               this.lIll1Il1lll111l11l1I1llllI(var2.getId(), var3);
               this.II1Il11l111II11IIl(var3, var1);
               return var1;
            }
         } else {
            this.II1Il11l111II11IIl(var3, var1);
            return var1;
         }
      } else {
         this.reset();
         return var1;
      }
   }

   public static final class II1Il11l111II11IIl {
      private final double I1lIIl1I1ll1I1IIlI;
      private final double lIlIIIl11IlIIl;
      private final double I1llllI1I111IIllI1;
      private final double I1II1I1lI1lll11lllI1l;
      private final double l1l111I11lllIlll11111;
      private final double IlllIIlIIIIl1II11II11l11IIIIl;
      private final double l1l111I1ll11II1l1ll;
      private final double llIII1IIllIl;
      private final double IIIlII1I1lIll1II11l1I1I1l;
      private final double l1IlI1l11llI1lII1lIlII;
      private final double ll11IIII11lI1Il1llllI1lI;
      private final double ll1II1lIl11l1;
      private final double I1llIlIlll1lI;
      private final double l11l1l1Il1IIlllII;
      private final double l111lIIlll1ll111I11lllIIII1;
      private final double l1I1lI1llI1lI1lI111Il111;
      private final double Il1lII1I11IIIlll111IIIllll1l;
      private final double II11IlIIl1l1ll;
      private final double l1I1Il1l111II11I1I11l1IIll1ll;
      private final double IIl1I11I111;
      private final double lllIlIIll1I;
      private final double I11I11l11lI;
      private final double lllI11ll1IlII11l11l111I11l;
      private final double IllllI1IlI1;
      private final double lll1I1lI1l1Il111;
      private final double lI11IllI1I11Ill;
      private final double I1I1I1IIII1l11IIl1;
      private final int II1I1llIlIIlIlIIl1;
      private static final int __avt = 23070;

      public int l1l1l11lIII11IIlIIlIllllll() {
         return this.II1I1llIlIIlIlIIl1;
      }

      private II1Il11l111II11IIl(
         double var1,
         double var3,
         double var5,
         double var7,
         double var9,
         double var11,
         double var13,
         double var15,
         double var17,
         double var19,
         double var21,
         double var23,
         double var25,
         double var27,
         double var29,
         double var31,
         double var33,
         double var35,
         double var37,
         double var39,
         double var41,
         double var43,
         double var45,
         double var47,
         double var49,
         double var51,
         double var53,
         int var55
      ) {
         if (!(var27 > 0.0) || !(var27 <= 1.0)) {
            throw new IllegalArgumentException("slew must lie in (0, 1]");
         }

         if (!(var25 > 0.0) || !(var25 <= 1.0)) {
            throw new IllegalArgumentException("reviseProbability must lie in (0, 1]");
         }

         if (var47 > var45) {
            throw new IllegalArgumentException("resting must be likelier when settled than when there is work");
         }

         if (!(var51 <= 0.0) && !(var49 < 1.0)) {
            this.I1lIIl1I1ll1I1IIlI = var1;
            this.lIlIIIl11IlIIl = var3;
            this.I1llllI1I111IIllI1 = var5;
            this.I1II1I1lI1lll11lllI1l = var7;
            this.l1l111I11lllIlll11111 = var9;
            this.IlllIIlIIIIl1II11II11l11IIIIl = var11;
            this.l1l111I1ll11II1l1ll = var13;
            this.llIII1IIllIl = var15;
            this.IIIlII1I1lIll1II11l1I1I1l = var17;
            this.l1IlI1l11llI1lII1lIlII = var19;
            this.ll11IIII11lI1Il1llllI1lI = var21;
            this.ll1II1lIl11l1 = var23;
            this.I1llIlIlll1lI = var25;
            this.l11l1l1Il1IIlllII = var27;
            this.l111lIIlll1ll111I11lllIIII1 = var29;
            this.l1I1lI1llI1lI1lI111Il111 = var31;
            this.Il1lII1I11IIIlll111IIIllll1l = var33;
            this.II11IlIIl1l1ll = var35;
            this.l1I1Il1l111II11I1I11l1IIll1ll = var37;
            this.IIl1I11I111 = var39;
            this.lllIlIIll1I = var41;
            this.I11I11l11lI = var43;
            this.lllI11ll1IlII11l11l111I11l = var45;
            this.IllllI1IlI1 = var47;
            this.lll1I1lI1l1Il111 = var49;
            this.lI11IllI1I11Ill = var51;
            this.I1I1I1IIII1l11IIl1 = var53;
            this.II1I1llIlIIlIlIIl1 = var55;
         } else {
            throw new IllegalArgumentException("bad rate or hold duration");
         }
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "baseGain=" + this.I1lIIl1I1ll1I1IIlI + ", " + "driftGain=" + this.lIlIIIl11IlIIl + ", " + "maximumGain=" + this.I1llllI1I111IIllI1 + ", " + "abandonDrift=" + this.I1II1I1lI1lll11lllI1l + ", " + "abandonDecay=" + this.l1l111I11lllIlll11111 + ", " + "abandonAmplitude=" + this.IlllIIlIIIIl1II11II11l11IIIIl + ", " + "abandonHold=" + this.l1l111I1ll11II1l1ll + ", " + "flickClosure=" + this.llIII1IIllIl + ", " + "flickLead=" + this.IIIlII1I1lIll1II11l1I1I1l + ", " + "saturationCounts=" + this.l1IlI1l11llI1lII1lIlII + ", " + "selfMotionGain=" + this.ll11IIII11lI1Il1llllI1lI + ", " + "driftFeedforward=" + this.ll1II1lIl11l1 + ", " + "reviseProbability=" + this.I1llIlIlll1lI + ", " + "slew=" + this.l11l1l1Il1IIlllII + ", " + "noise=" + this.l111lIIlll1ll111I11lllIIII1 + ", " + "maximumNoise=" + this.l1I1lI1llI1lI1lI111Il111 + ", " + "overshoot=" + this.Il1lII1I11IIIlll111IIIllll1l + ", " + "deadZoneFraction=" + this.II11IlIIl1l1ll + ", " + "minimumDeadZone=" + this.l1I1Il1l111II11I1I11l1IIll1ll + ", " + "maximumDeadZone=" + this.IIl1I11I111 + ", " + "driftDeadZone=" + this.lllIlIIll1I + ", " + "holdCoupling=" + this.I11I11l11lI + ", " + "holdSettled=" + this.lllI11ll1IlII11l11l111I11l + ", " + "holdActive=" + this.IllllI1IlI1 + ", " + "holdDurationMean=" + this.lll1I1lI1l1Il111 + ", " + "maximumRate=" + this.lI11IllI1I11Ill + ", " + "stabilityMargin=" + this.I1I1I1IIII1l11IIl1 + ", " + "maximumRunTicks=" + this.II1I1llIlIIlIlIIl1 + "]";
      }

      public double lIlIlII111l1llIl1l1() {
         return this.I11I11l11lI;
      }

      public double IlIllIlI1l1111IIlllIl11lIIIll() {
         return this.lll1I1lI1l1Il111;
      }

      public double lI1lI11l11llIll1lI1l() {
         return this.IIIlII1I1lIll1II11l1I1I1l;
      }

      public double l1IlIllI11l() {
         return this.II11IlIIl1l1ll;
      }

      public double l1IIlI1ll1I1l1l1111l1() {
         return this.l1IlI1l11llI1lII1lIlII;
      }

      public double I11IIIII111IlI1lI1I1IIlll11() {
         return this.I1llllI1I111IIllI1;
      }

      public double I1lI11I1lIIIllIIl1l1() {
         return this.I1I1I1IIII1l11IIl1;
      }

      public double I1l1l1lll1lI1lII() {
         return this.Il1lII1I11IIIlll111IIIllll1l;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public double Il1lIlll1ll1I1() {
         return this.I1lIIl1I1ll1I1IIlI;
      }

      public double llI11ll1l1I1Il1ll1II1l11l1() {
         return this.lllI11ll1IlII11l11l111I11l;
      }

      public double lIlIIllI1I() {
         return this.ll1II1lIl11l1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1lIIl1I1ll1I1IIlI, this.lIlIIIl11IlIIl, this.I1llllI1I111IIllI1, this.I1II1I1lI1lll11lllI1l, this.l1l111I11lllIlll11111, this.IlllIIlIIIIl1II11II11l11IIIIl, this.l1l111I1ll11II1l1ll, this.llIII1IIllIl, this.IIIlII1I1lIll1II11l1I1I1l, this.l1IlI1l11llI1lII1lIlII, this.ll11IIII11lI1Il1llllI1lI, this.ll1II1lIl11l1, this.I1llIlIlll1lI, this.l11l1l1Il1IIlllII, this.l111lIIlll1ll111I11lllIIII1, this.l1I1lI1llI1lI1lI111Il111, this.Il1lII1I11IIIlll111IIIllll1l, this.II11IlIIl1l1ll, this.l1I1Il1l111II11I1I11l1IIll1ll, this.IIl1I11I111, this.lllIlIIll1I, this.I11I11l11lI, this.lllI11ll1IlII11l11l111I11l, this.IllllI1IlI1, this.lll1I1lI1l1Il111, this.lI11IllI1I11Ill, this.I1I1I1IIII1l11IIl1, this.II1I1llIlIIlIlIIl1);
      }

      public double IIII1II1IIll1I1l1l1111lII() {
         return this.I1llIlIlll1lI;
      }

      public double IIIll11lIlIIl1l11I1lIIII() {
         return this.IllllI1IlI1;
      }

      public double llIl11llIII1IIlI1() {
         return this.lI11IllI1I11Ill;
      }

      public double III11Ill11IlI11IlIllll11I() {
         return this.llIII1IIllIl;
      }

      public double I1I1lI111l1l1I() {
         return this.l1I1Il1l111II11I1I11l1IIll1ll;
      }

      public double l11Illl1III11() {
         return this.l111lIIlll1ll111I11lllIIII1;
      }

      public double llI1I11I11IIIl11lIlll() {
         return this.lIlIIIl11IlIIl;
      }

      public double II11Ill111() {
         return this.lllIlIIll1I;
      }

      public double IlIIl1lll1ll() {
         return this.l11l1l1Il1IIlllII;
      }

      public double IIl1lIl11Il1l1IIII1l1l1I11I() {
         return this.IlllIIlIIIIl1II11II11l11IIIIl;
      }

      public double lI1lII1lIl1I1I() {
         return this.IIl1I11I111;
      }

      public double lll11lIlI111111Ill1lll1Il() {
         return this.l1I1lI1llI1lI1lI111Il111;
      }

      public int I1llI1II1II1Il1lIIl11IIlll111() {
         return 0;
      }

      public double llI1Illl111I1II11II11I() {
         return this.ll11IIII11lI1Il1llllI1lI;
      }

      public double l1lIIIIIIl1II11I1l11Il() {
         return this.l1l111I11lllIlll11111;
      }

      public double I1llI1II1II1Il1lIIl11IIlll111_R1() {
         return this.I1II1I1lI1lll11lllI1l;
      }

      public double lllIIIIl1lI1l11llll1l1Il1I11() {
         return this.l1l111I1ll11II1l1ll;
      }
   }

   public static final class l1I1IlllIlI {
      private final IIIlll111l111.II1Il11l111II11IIl lI1I11l1IIIlIlIllI1;
      private Random random;
      private double[] ll1lII11Il111I1IIll1I = new double[0];
      private int lll1IIll111;
      private double lllllI1l1IIlIIIl1;
      private double IIIlllII11l11lII;
      private int II1lI1Il111IIIlI111IIlI;
      private int I1lIII11II1lII11;
      private int lIl1Il1Il1lI1llllIII;
      private Boolean ll1llllI111l1lI1lII;
      private static final int __avt = 23070;

      private double CloudManager(double var1) {
         double var3 = this.lI1I11l1IIIlIlIllI1.I1llI1II1II1Il1lIIl11IIlll111_R1();
         double var5 = Math.abs(var1);
         return !(var3 <= 0.0) && !(var5 <= var3) ? Math.pow(var3 / var5, this.lI1I11l1IIIlIlIllI1.l1lIIIIIIl1II11I1l11Il()) : 1.0;
      }

      private double IIl1IlII1III1IIl1IIl(double var1, double var3, double var5) {
         this.IIIlllII11l11lII = this.IIIlllII11l11lII + (var1 + this.lI1I11l1IIIlIlIllI1.llI1Illl111I1II11II11I() * var3);
         double var7 = this.lI1I11l1IIIlIlIllI1.llIl11llIII1IIlI1();
         double var9 = this.CloudManager(var5);
         if (var9 < 1.0) {
            var7 = Math.min(var7, this.lI1I11l1IIIlIlIllI1.IIl1lIl11Il1l1IIII1l1l1I11I() * var9);
         }

         double var11 = Math.max(-var7, Math.min(var7, this.IIIlllII11l11lII));
         double var13 = Math.floor(var11 + 0.5);
         if (var13 != 0.0 && this.I1lIII11II1lII11 >= this.lI1I11l1IIIlIlIllI1.l1l1l11lIII11IIlIIlIllllll()) {
            this.lllllI1l1IIlIIIl1 = 0.0;
            this.IIIlllII11l11lII = 0.0;
            this.I1lIII11II1lII11 = 0;
            this.lIl1Il1Il1lI1llllIII = 0;
            return 0.0;
         }

         if (var13 == 0.0) {
            this.I1lIII11II1lII11 = 0;
         } else if (this.lIl1Il1Il1lI1llllIII != 0 && var13 > 0.0 != this.lIl1Il1Il1lI1llllIII > 0) {
            this.I1lIII11II1lII11 = 1;
         } else {
            this.I1lIII11II1lII11++;
         }

         this.lIl1Il1Il1lI1llllIII = var13 > 0.0 ? 1 : (var13 < 0.0 ? -1 : 0);
         this.IIIlllII11l11lII -= var13;
         return var13;
      }

      private static double[] lIIl11l111lIIl1ll(double[] var0, double[] var1) {
         return new double[]{
            var0[0] * var1[0] + var0[1] * var1[2],
            var0[0] * var1[1] + var0[1] * var1[3],
            var0[2] * var1[0] + var0[3] * var1[2],
            var0[2] * var1[1] + var0[3] * var1[3]
         };
      }

      private l1I1IlllIlI(IIIlll111l111.II1Il11l111II11IIl var1, long var2) {
         this.lI1I11l1IIIlIlIllI1 = var1;
         this.lIl1IllIII1lI(var2);
      }

      private static double[] II1Il11l111II11IIl(double var0, int var2) {
         double[][] var3 = new double[var2 + 1][];
         var3[0] = new double[]{1.0, 0.0, 0.0, 1.0};

         for (int var4 = 1; var4 <= var2; var4++) {
            var3[var4] = new double[]{1.0, var4, 0.0, 1.0};
         }

         double[] var13 = new double[]{0.25, 0.5, 0.5, 1.0};
         double[][] var5 = new double[var2 + 1][];

         for (int var6 = 0; var6 <= var2; var6++) {
            double[] var7 = new double[]{0.0, 0.0, 0.0, 0.0};

            for (int var8 = 0; var8 < var6; var8++) {
               double[] var9 = var3[var2 - var6 + var8];
               double[] var10 = new double[]{var9[0], var9[2], var9[1], var9[3]};
               double[] var11 = lIIl11l111lIIl1ll(lIIl11l111lIIl1ll(var3[var8], var13), var10);

               for (int var12 = 0; var12 < 4; var12++) {
                  var7[var12] += var11[var12];
               }
            }

            var5[var6] = var7;
         }

         double[] var14 = var5[var2];
         double var15 = var14[0] * var14[3] - var14[1] * var14[2];
         if (Math.abs(var15) < 1.0E-12) {
            return new double[]{var0};
         }

         double[] var16 = new double[]{var14[3] / var15, -var14[1] / var15, -var14[2] / var15, var14[0] / var15};
         double[] var17 = new double[var2];

         for (int var18 = 1; var18 <= var2; var18++) {
            double[] var19 = lIIl11l111lIIl1ll(var5[var18], var16);
            var17[var18 - 1] = var19[2] * var0;
         }

         return var17;
      }

      private void lIIIlI1III1(double var1, double var3, double var5) {
         double var7 = var1 * this.lI1I11l1IIIlIlIllI1.III11Ill11IlI11IlIllll11I();
         int var9 = this.I1I1lI111lII1(var7, var3);
         double var10 = var7 + this.lI1I11l1IIIlIlIllI1.lI1lI11l11llIll1lI1l() * var5 * var9;
         double var12 = this.lI1I11l1IIIlIlIllI1.l1IIlI1ll1I1l1l1111l1();
         double var14 = this.CloudManager(var5);
         if (var14 < 1.0) {
            var12 = Math.min(var12, this.lI1I11l1IIIlIlIllI1.IIl1lIl11Il1l1IIII1l1l1I11I() * var14 * 2.0);
         }

         var10 = Math.copySign(Math.min(Math.abs(var10), var12), var10);
         double[] var16 = II1Il11l111II11IIl(var10 * 1.0, var9 + 1);
         this.ll1lII11Il111I1IIll1I = new double[var9];
         System.arraycopy(var16, 0, this.ll1lII11Il111I1IIll1I, 0, var9);
         this.lll1IIll111 = 0;
      }

      private void II1Il11l111II11IIl(long var1) {
      }

      private void lIl1IllIII1lI(long var1) {
         if (__avt == 23070) {
            this.random = new Random(var1);
            this.ll1lII11Il111I1IIll1I = new double[0];
            this.lll1IIll111 = 0;
            this.lllllI1l1IIlIIIl1 = 0.0;
            this.IIIlllII11l11lII = 0.0;
            this.II1lI1Il111IIIlI111IIlI = 0;
            this.I1lIII11II1lII11 = 0;
            this.lIl1Il1Il1lI1llllIII = 0;
            this.ll1llllI111l1lI1lII = null;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private double II1Il11l111II11IIl(double var1, double var3, double var5, double var7, boolean var9) {
         if (this.II1lI1Il111IIIlI111IIlI > 0) {
            this.II1lI1Il111IIIlI111IIlI--;
            this.lllllI1l1IIlIIIl1 = 0.0;
            this.IIIlllII11l11lII = 0.0;
            return 0.0;
         }

         if (this.lll1IIll111 < this.ll1lII11Il111I1IIll1I.length) {
            double var25 = this.ll1lII11Il111I1IIll1I[this.lll1IIll111++];
            double var27 = 0.233125 * this.random.nextGaussian();
            var27 = Math.max(-0.424375, Math.min(0.424375, var27));
            var25 *= 1.0 + var27;
            if (this.lll1IIll111 >= this.ll1lII11Il111I1IIll1I.length) {
               this.ll1llllI111l1lI1lII = Boolean.TRUE;
               if (Math.abs(var3) >= 38.0) {
                  this.lllllI1l1IIlIIIl1 = 0.0;
                  this.IIIlllII11l11lII = 0.0;
               }
            }

            return this.IIl1IlII1III1IIl1IIl(var25, var7, var3);
         } else {
            double var10 = this.IlllIlllllllIIlI1lI11I11lIll(var5);
            boolean var12 = Math.abs(var1) < var10 && Math.abs(var3) < this.lI1I11l1IIIlIlIllI1.II11Ill111();
            if (!var12 && this.random.nextDouble() < this.JsonFileUtils(var3)) {
               double var13 = var1 - Math.copySign(Math.min(Math.abs(var1), var10), var1);
               if (Math.abs(var13) >= 1.0) {
                  this.lIIIlI1III1(var1, var5, var3);
                  return this.II1Il11l111II11IIl(var1, var3, var5, var7, var9);
               }
            }

            this.ll1llllI111l1lI1lII = Boolean.FALSE;
            if (var12) {
               this.lllllI1l1IIlIIIl1 = this.lllllI1l1IIlIIIl1 * (1.0 - this.lI1I11l1IIIlIlIllI1.IlIIl1lll1ll());
            } else if (this.random.nextDouble() < Math.min(1.0, this.lI1I11l1IIIlIlIllI1.IIII1II1IIll1I1l1l1111lII())) {
               double var29 = Math.min(
                  this.l1l11l111IIl11lI1I1111lII1(),
                  this.lI1I11l1IIIlIlIllI1.Il1lIlll1ll1I1() + this.lI1I11l1IIIlIlIllI1.llI1I11I11IIIl11lIlll() * Math.abs(var3)
               );
               double var15 = var1 - Math.copySign(Math.min(Math.abs(var1), var10), var1);
               double var17 = var29 * var15 * (1.0 + this.lI1I11l1IIIlIlIllI1.I1l1l1lll1lI1lII());
               var17 += this.lI1I11l1IIIlIlIllI1.lIlIIllI1I() * var3;
               double var19 = this.lI1I11l1IIIlIlIllI1.l1IIlI1ll1I1l1l1111l1();
               double var21 = this.CloudManager(var3);
               if (var21 < 1.0) {
                  var19 = Math.min(var19, this.lI1I11l1IIIlIlIllI1.IIl1lIl11Il1l1IIII1l1l1I11I() * var21);
               }

               var17 = Math.copySign(Math.min(Math.abs(var17), var19), var17);
               if (this.lI1I11l1IIIlIlIllI1.l11Illl1III11() > 0.0) {
                  double var23 = this.lI1I11l1IIIlIlIllI1.l11Illl1III11() * this.random.nextGaussian();
                  var23 = Math.max(-this.lI1I11l1IIIlIlIllI1.lll11lIlI111111Ill1lll1Il(), Math.min(this.lI1I11l1IIIlIlIllI1.lll11lIlI111111Ill1lll1Il(), var23));
                  var17 *= 1.0 + var23;
               }

               var17 = Math.max(-this.lI1I11l1IIIlIlIllI1.llIl11llIII1IIlI1(), Math.min(this.lI1I11l1IIIlIlIllI1.llIl11llIII1IIlI1(), var17));
               this.lllllI1l1IIlIIIl1 = this.lllllI1l1IIlIIIl1 + this.lI1I11l1IIIlIlIllI1.IlIIl1lll1ll() * (var17 - this.lllllI1l1IIlIIIl1);
            }

            double var30 = var12 ? this.lI1I11l1IIIlIlIllI1.llI11ll1l1I1Il1ll1II1l11l1() : this.lI1I11l1IIIlIlIllI1.IIIll11lIlIIl1l11I1lIIII();
            if (var9) {
               var30 = Math.max(var30, this.lI1I11l1IIIlIlIllI1.lIlIlII111l1llIl1l1());
            }

            double var31 = this.CloudManager(var3);
            if (this.lI1I11l1IIIlIlIllI1.lllIIIIl1lI1l11llll1l1Il1I11() > var30) {
               var30 += (1.0 - var31) * (this.lI1I11l1IIIlIlIllI1.lllIIIIl1lI1l11llll1l1Il1I11() - var30);
            }

            if (var30 > 0.0 && this.random.nextDouble() < var30) {
               double var35 = Math.max(1.0, this.lI1I11l1IIIlIlIllI1.IlIllIlI1l1111IIlllIl11lIIIll());
               double var36 = -Math.log1p(-this.random.nextDouble()) * var35;
               this.II1lI1Il111IIIlI111IIlI = Math.max(1, (int)Math.round(var36));
               this.lllllI1l1IIlIIIl1 = 0.0;
               this.IIIlllII11l11lII = 0.0;
               return 0.0;
            } else {
               return this.IIl1IlII1III1IIl1IIl(this.lllllI1l1IIlIIIl1, var7, var3);
            }
         }
      }

      private double l1l11l111IIl11lI1I1111lII1() {
         if (__avt == 23070) {
            double var1 = Math.max(1.0E-9, this.lI1I11l1IIIlIlIllI1.IlIIl1lll1ll());
            double var3 = this.lI1I11l1IIIlIlIllI1.I1lI11I1lIIIllIIl1l1() * this.lI1I11l1IIIlIlIllI1.IIII1II1IIll1I1l1l1111lII() / var1;
            return Math.min(this.lI1I11l1IIIlIlIllI1.I11IIIII111IlI1lI1I1IIlll11(), var3);
         } else {
            throw new IllegalStateException();
         }
      }

      private int I1I1lI111lII1(double var1, double var3) {
         double var5 = Math.max(2.0 * Math.abs(var3), 1.0);
         double var7 = Math.log(Math.abs(var1) / var5 + 1.0) / Math.log(2.0);
         long var9 = Math.round(1.6 + 4.2 * var7);
         return (int)Math.max(2L, Math.min(10L, var9));
      }

      private double IlllIlllllllIIlI1lI11I11lIll(double var1) {
         return Double.isFinite(var1) && !(var1 <= 0.0)
            ? Math.min(
               this.lI1I11l1IIIlIlIllI1.lI1lII1lIl1I1I(), Math.max(this.lI1I11l1IIIlIlIllI1.I1I1lI111l1l1I(), this.lI1I11l1IIIlIlIllI1.l1IlIllI11l() * var1)
            )
            : this.lI1I11l1IIIlIlIllI1.I1I1lI111l1l1I();
      }

      private double JsonFileUtils(double var1) {
         double var3 = 2.125 - 0.446 * Math.log1p(Math.abs(var1));
         if (this.ll1llllI111l1lI1lII != null) {
            var3 += this.ll1llllI111l1lI1lII ? 0.0625 : -0.0625;
         }

         return 1.0 / (1.0 + Math.exp(-Math.max(-30.0, Math.min(30.0, var3))));
      }
   }
}
