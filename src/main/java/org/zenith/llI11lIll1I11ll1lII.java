package org.zenith;

import java.util.ArrayDeque;
import java.util.Arrays;

public final class llI11lIll1I11ll1lII {
   private static final double El = 5.0E7;
   private static final double Em = 5.0E7;
   private static final double En = 1.0E9;
   private static final double Eo = 2.0E7;
   private static final double Ep = 5.0E9;
   private static final double Eq = 0.2;
   private static final double Er = 0.2;
   private static final double Es = 0.2;
   private static final double Et = 2.0;
   private static final int Eu = 9;
   private final ArrayDeque<Double> Ev = new ArrayDeque<>(9);
   private double Ew = 5.0E7;
   private double Ex;
   private double Ey;
   private double Ez;
   private long EA;
   private long EB;
   private long llllIIIl11IIlllll111llI11I11Il = Long.MIN_VALUE;
   private boolean EC;
   private static final int __avt = 23070;

   public synchronized float I11IIlIllIllll1IIllllIlI1l() {
      return (float)Math.min(20.0, 1.0E9 / this.Ew);
   }

   public synchronized long NetRegionManager(double var1, double var3) {
      if (this.EC && !(var1 <= 0.0)) {
         double var5 = var1 - this.Render3DEvent(System.nanoTime()) - Math.max(0.0, var3);
         if (var5 <= 0.0) {
            return 0L;
         }

         double var7 = var5 * this.Ew;
         return var7 >= 9.223372E18F ? Long.MAX_VALUE : (long)Math.ceil(var7);
      } else {
         return 0L;
      }
   }

   private void lIIl1llIlI1I11Il1I1Illll(double var1) {
      if (this.Ev.size() >= 9) {
         this.Ev.removeFirst();
      }

      this.Ev.addLast(var1);
   }

   public synchronized void I1l11IIlIIIll1l1lI1II(long var1, long var3) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      this.ll1l1111ll1llII11llI11llIIII1(var3);
      if (this.EB != 0L && var1 > this.llllIIIl11IIlllll111llI11I11Il) {
         long var5 = var3 - this.EB;
         long var7 = var1 - this.llllIIIl11IIlllll111llI11I11Il;
         double var9 = (double)var5 / var7;
         if (var5 > 0L && Double.isFinite(var9) && var9 >= 2.0E7 && var9 <= 5.0E9) {
            this.lIIl1llIlI1I11Il1I1Illll(var9);
            double var11 = this.llIlI1IlIlllIIl11I1l11I1();
            this.Ex = this.Ex + (Math.abs(var9 - var11) - this.Ex) * 0.2;
            double var13 = I1lIIII1III1lIlIl1l(var11, 5.0E7, 1.0E9);
            double var15 = I1lIIII1III1lIlIl1l(Math.max(var13, var9 - this.Ex), 5.0E7, 1.0E9);
            if (var15 > this.Ew) {
               this.Ew = var15;
            } else {
               this.Ew = this.Ew + (var13 - this.Ew) * 0.2;
            }
         }
      } else if (this.llllIIIl11IIlllll111llI11I11Il != Long.MIN_VALUE && var1 <= this.llllIIIl11IIlllll111llI11I11Il) {
         this.Ev.clear();
         this.Ex = 0.0;
      }

      this.llllIIIl11IIlllll111llI11I11Il = var1;
      this.EB = var3;
   }

   private double llIlI1IlIlllIIl11I1l11I1() {
      double[] var1 = new double[this.Ev.size()];
      int var2 = 0;

      for (double var4 : this.Ev) {
         var1[var2++] = var4;
      }

      Arrays.sort(var1);
      int var6 = var1.length / 2;
      return var1.length % 2 == 0 ? (var1[var6 - 1] + var1[var6]) * 0.5 : var1[var6];
   }

   public synchronized double llII1l1I11l1Il1l1I11lIIIl() {
      if (!this.EC) {
         return Double.POSITIVE_INFINITY;
      }

      this.ll1l1111ll1llII11llI11llIIII1(System.nanoTime());
      return Math.max(0.0, this.Ey - this.Ez);
   }

   private double Render3DEvent(long var1) {
      this.ll1l1111ll1llII11llI11llIIII1(var1);
      double var3 = Math.max(0.0, this.Ey - this.Ez);
      double var5 = 0.2 + this.Ex / this.Ew;
      return Math.max(0.0, var3 - I1lIIII1III1lIlIl1l(var5, 0.2, 2.0));
   }

   private void ll1l1111ll1llII11llI11llIIII1(long var1) {
      if (this.EA != 0L && var1 > this.EA) {
         this.Ey = this.Ey + (var1 - this.EA) / this.Ew;
      }

      this.EA = var1;
   }

   public synchronized void Render2DEvent(long var1) {
      if (__avt == 23070) {
         this.ll1l1111ll1llII11llI11llIIII1(var1);
         this.Ez = this.Ey;
         this.EC = true;
      } else {
         throw new IllegalStateException();
      }
   }

   public synchronized double lll1III111IIlIl1I1lI() {
      return !this.EC ? Double.POSITIVE_INFINITY : this.Render3DEvent(System.nanoTime());
   }

   public synchronized void reset() {
      this.Ev.clear();
      this.Ew = 5.0E7;
      this.Ex = 0.0;
      this.Ey = 0.0;
      this.EC = false;
      this.Ez = 0.0;
      this.EA = 0L;
      this.EB = 0L;
      this.llllIIIl11IIlllll111llI11I11Il = Long.MIN_VALUE;
   }

   public synchronized double l111l111ll() {
      return this.Ew;
   }

   public synchronized boolean l1I1lI1I11(double var1, double var3) {
      return this.EC && !(var1 <= 0.0) ? this.Render3DEvent(System.nanoTime()) + Math.max(0.0, var3) >= var1 : true;
   }

   private static double I1lIIII1III1lIlIl1l(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
