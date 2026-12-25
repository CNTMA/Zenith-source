package org.zenith.utility.render.display.base;

import lombok.Generated;
import org.zenith.lIlIIlI1IlllI11;

public class l1I1IlllIlI {
   float x;
   float y;
   float width;
   float height;
   private static final int __avt = 23070;

   @Generated
   public l1I1IlllIlI(float var1, float var2, float var3, float var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
   }

   @Generated
   public void setWidth(float var1) {
      this.width = var1;
   }

   @Generated
   public void setX(float var1) {
      this.x = var1;
   }

   @Generated
   public float getWidth() {
      return this.width;
   }

   protected boolean setWidth(Object var1) {
      return false;
   }

   @Generated
   public float getY() {
      return this.y;
   }

   public boolean contains(double var1, double var3) {
      if (__avt == 23070) {
         return lIlIIlI1IlllI11.l1I1IlllIlI(var1, var3, this.x, this.y, this.width, this.height);
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + Float.floatToIntBits(this.getX());
      var2 = var2 * 59 + Float.floatToIntBits(this.getY());
      var2 = var2 * 59 + Float.floatToIntBits(this.getWidth());
      return var2 * 59 + Float.floatToIntBits(this.getHeight());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public float getX() {
      if (__avt == 23070) {
         return this.x;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   protected boolean II1Il11l111II11IIl(Object var1) {
      return var1 instanceof l1I1IlllIlI;
   }

   @Generated
   public void setY(float var1) {
      this.y = var1;
   }

   @Generated
   @Override
   public String toString() {
      return "ChangeRect(x=" + this.getX() + ", y=" + this.getY() + ", width=" + this.getWidth() + ", height=" + this.getHeight() + ")";
   }

   @Generated
   public void setHeight(float var1) {
      this.height = var1;
   }

   @Generated
   public float getHeight() {
      return this.height;
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof l1I1IlllIlI var2)) {
         return false;
      } else if (!var2.II1Il11l111II11IIl(this)) {
         return false;
      } else if (Float.compare(this.getX(), var2.getX()) != 0) {
         return false;
      } else if (Float.compare(this.getY(), var2.getY()) != 0) {
         return false;
      } else {
         return Float.compare(this.getWidth(), var2.getWidth()) != 0 ? false : Float.compare(this.getHeight(), var2.getHeight()) == 0;
      }
   }
}
