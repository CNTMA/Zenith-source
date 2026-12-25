package org.zenith;

import lombok.Generated;

public class IIlI1l1IllIIII1I1ll1l1l implements Globals {
   private double QW;
   private double value = 0.0;
   private double QX = 0.0;
   private double yL = 8.0;
   private static final double QY = 0.4;
   public static final double QZ = 1.0;
   private static final int __avt = 23070;

   @Generated
   public double Il1I1lI1l111ll11() {
      return this.QW;
   }

   @Generated
   public double l1ll1lIl1llIl() {
      return this.yL;
   }

   @Generated
   public double lIIlIllII11l1IlI1lll() {
      return this.QX;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void update() {
      if (__avt == 23070) {
         this.QX = Math.max(Math.min(this.QX, 0.0), -this.QW);
         double var1 = this.QX - this.value;
         this.value += var1 * 0.4;
         if (Math.abs(var1) < 0.1) {
            this.value = this.QX;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public void ll1lI11I11l1Il1II(double var1) {
      this.yL = var1;
   }

   @Generated
   public void lIllll1l1II1Il1Il(double var1) {
      this.QX = var1;
   }

   @Generated
   public void lIllllII11IIIll11I(double var1) {
      this.value = var1;
   }

   @Generated
   public void I1IlII1l1l1lll(double var1) {
      this.QW = var1;
   }

   public double lIIIllI1lIIIl11l1ll11I1I() {
      if (__avt == 23070) {
         return -this.value;
      } else {
         throw new IllegalStateException();
      }
   }

   public void lI1II1ll1IIlI1l1lIl1(double var1) {
      this.QX = this.QX + var1 * this.yL;
   }
}
