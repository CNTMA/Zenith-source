package org.zenith;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.math.Vec3d;

public class Il11I1IIII1l1lIlI1 extends l11I11lIII1I1 {
   private static final String JM = "particle.texture.spaceStar";
   private final double JN;
   private final double JO;
   private final double JP;
   private final double JQ;
   private final double JR;
   private final double JS;
   private final double JT;
   private final double JU;
   private final double JV;
   private final float JW;
   private final float JX;
   private final float JY;
   private double JZ;
   private float Ka = 1.0F;
   private static final int __avt = 23070;

   private Il11I1IIII1l1lIlI1(
      Vec3d var1,
      int var2,
      float var3,
      Color var4,
      float var5,
      float var6,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      float var25,
      float var26,
      float var27
   ) {
      super(var1, Vec3d.ZERO, var2, var3, var4, "particle.texture.spaceStar", var5, var6);
      this.JN = var7;
      this.JO = var9;
      this.JP = var11;
      this.JQ = var13;
      this.JR = var15;
      this.JS = var17;
      this.JT = var19;
      this.JU = var21;
      this.JV = var23;
      this.JW = var25;
      this.JX = var26;
      this.JY = var27;
   }

   public static Il11I1IIII1l1lIlI1 II1Il11l111II11IIl(Vec3d var0, float var1, int var2, float var3, Color var4) {
      if (__avt == 23070) {
         ThreadLocalRandom var5 = ThreadLocalRandom.current();
         double var6 = Math.pow(var5.nextDouble(0.08, 1.0), 0.72);
         double var8 = Math.max(6.0, var1 * var6);
         double var10 = var5.nextDouble(-var1 * 0.34, var1 * 0.42);
         double var12 = var5.nextDouble(Math.PI * 2);
         double var14 = var5.nextInt(4) * (Math.PI / 2);
         double var16 = var5.nextDouble(0.0015, 0.0075) * (var5.nextBoolean() ? 1.0 : -1.0);
         double var18 = var5.nextDouble(Math.PI * 2);
         double var20 = var5.nextDouble(0.015, 0.035);
         double var22 = var5.nextDouble(1.2, 4.8);
         double var24 = var5.nextDouble(0.8, 3.6);
         float var26 = var3 * var5.nextFloat(0.55F, 1.65F);
         float var27 = var5.nextFloat(0.0F, 360.0F);
         float var28 = var5.nextFloat(-0.7F, 0.7F);
         float var29 = var5.nextFloat(0.65F, 1.35F);
         float var30 = var5.nextFloat(0.05F, 0.12F);
         float var31 = var5.nextFloat(0.0F, (float) (Math.PI * 2));
         Il11I1IIII1l1lIlI1 var32 = new Il11I1IIII1l1lIlI1(
            var0, var2, var26, var4, var27, var28, var8, var10, var12, var14, var16, var18, var20, var22, var24, var29, var30, var31
         );
         var32.JZ = var5.nextDouble(0.0, 260.0);
         var32.l11lll1lllI1l1I = var5.nextInt(Math.max(2, var2 / 3), var2);
         var32.IV = var32.l11lll1lllI1l1I;
         var32.lIl11lIIIlI1lI1llll = var32.I1lIl1II11ll111l1lI1Il(var0);
         var32.IlIl11IIlIl = var32.lIl11lIIIlI1lI1llll;
         return var32;
      } else {
         throw new IllegalStateException();
      }
   }

   public float l1I1lII1llI1Il1I11lII1lll(float var1) {
      return this.IX * (4.0F + this.PlayerTickEndEvent(var1) * 2.5F) * this.JW;
   }

   @Override
   public float IlllIl1IIII(float var1) {
      float var2 = this.I1llIIIll1Il1l1lIlII1lIIl(var1);
      float var3 = Math.min(var2 / 0.12F, 1.0F);
      float var4 = var2 > 0.82F ? 1.0F - (var2 - 0.82F) / 0.18F : 1.0F;
      float var5 = 0.62F + 0.38F * this.PlayerTickEndEvent(var1);
      return Math.max(0.0F, var3 * var4 * var5);
   }

   public float I1I11llII1ll11lII1ll1IllIl111(float var1) {
      return Math.min(10.0F, (float)this.lIlI1Il11.length() * 18.0F * var1);
   }

   public void lIIl11l111lIIl1ll(Vec3d var1, float var2) {
      if (__avt == 23070) {
         this.IV = this.l11lll1lllI1l1I;
         this.IlIl11IIlIl = this.lIl11lIIIlI1lI1llll;
         this.l11lll1lllI1l1I--;
         if (this.l11lll1lllI1l1I > 0) {
            this.Ka = Math.max(0.05F, var2);
            this.JZ = this.JZ + this.Ka;
            this.lIl11lIIIlI1lI1llll = this.I1lIl1II11ll111l1lI1Il(var1);
            this.lIlI1Il11 = this.lIl11lIIIlI1lI1llll.subtract(this.IlIl11IIlIl);
            this.I11lllIlI();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private Vec3d I1lIl1II11ll111l1lI1Il(Vec3d var1) {
      double var2 = this.JZ;
      double var4 = this.JN * 0.055;
      double var6 = this.JP + this.JQ + var4 + var2 * this.JR;
      double var8 = this.JN + Math.sin(var2 * this.JT + this.JS) * this.JU;
      double var10 = Math.cos(var6) * var8;
      double var12 = Math.sin(var6) * var8;
      double var14 = 4.5 + this.JO + Math.sin(var2 * this.JT * 1.7 + this.JS) * this.JV + Math.sin(var6 * 2.0 + this.JS) * 0.85;
      return var1.add(var10, var14, var12);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public float getAlpha() {
      return this.IlllIl1IIII(1.0F);
   }

   public float I1IIlll1lIlI11lll11l11lI1l(float var1) {
      return this.IX * (0.65F + this.PlayerTickEndEvent(var1) * 0.35F);
   }

   public float ll1lI1l111lllllI1(float var1) {
      return this.IX * (1.35F + this.PlayerTickEndEvent(var1) * 0.45F);
   }

   public float PlayerTickEndEvent(float var1) {
      return (float)((Math.sin((this.JZ + var1 * this.Ka) * this.JX + this.JY) + 1.0) * 0.5);
   }
}
