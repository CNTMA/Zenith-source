package org.zenith.utility.render.display.base;

import org.zenith.lIlIIlI1IlllI11;

public final class MojangApi {
   private final float RW;
   private final float RX;
   private final float RY;
   private final float RZ;
   private static final int __avt = 23070;

   public boolean contains(double var1, double var3) {
      if (__avt == 23070) {
         return lIlIIlI1IlllI11.l1I1IlllIlI(var1, var3, this.RW, this.RX, this.RY, this.RZ);
      } else {
         throw new IllegalStateException();
      }
   }

   public float WeatherPresets() {
      return this.RX;
   }

   public boolean II1Il11l111II11IIl(MojangApi var1) {
      return this.RW < var1.WeatherRenderer() + var1.width()
         && this.RW + this.RY > var1.WeatherRenderer()
         && this.RX < var1.WeatherPresets() + var1.height()
         && this.RX + this.RZ > var1.WeatherPresets();
   }

   public boolean l1I1IlllIlI(double var1, double var3, float var5) {
      if (__avt == 23070) {
         return lIlIIlI1IlllI11.l1I1IlllIlI(var1, var3, this.RW - var5, this.RX - var5, this.RY + var5 * 2.0F, this.RZ + var5 * 2.0F);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public float WeatherRenderer() {
      return this.RW;
   }

   public MojangApi(float var1, float var2, float var3, float var4) {
      this.RW = var1;
      this.RX = var2;
      this.RY = var3;
      this.RZ = var4;
   }

   public float width() {
      return this.RY;
   }

   public float height() {
      return this.RZ;
   }
}
