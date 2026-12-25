package org.zenith;

import net.minecraft.util.math.Vec2f;

public class l1I11III1lllIII1l {
   private final float zU;
   private final float zV;
   private static final int __avt = 23070;

   public float lll1lI1llll1IIllIIIII1lll() {
      if (__avt == 23070) {
         return (float)Math.sqrt(this.zU * this.zU + this.zV * this.zV);
      } else {
         throw new IllegalStateException();
      }
   }

   public l1I11III1lllIII1l(float var1, float var2) {
      this.zU = var1;
      this.zV = var2;
   }

   public Vec2f l1lllIIll1llI11llII1I1IIIII() {
      return new Vec2f(this.zU, this.zV);
   }

   public boolean IIIII1111111I11l1l1I1l1I1lI1l(float var1) {
      return this.IIIl1lIl1I1111llIlI1IIlIlI(var1, var1);
   }

   public float l1llI1lI1l1I1lIIl1lIll() {
      if (__avt == 23070) {
         return this.zU;
      } else {
         throw new IllegalStateException();
      }
   }

   public float l1llIlI1Il() {
      return this.zV;
   }

   public boolean IIIl1lIl1I1111llIlI1IIlIlI(float var1, float var2) {
      return Math.abs(this.zU) <= var1 && Math.abs(this.zV) <= var2;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
