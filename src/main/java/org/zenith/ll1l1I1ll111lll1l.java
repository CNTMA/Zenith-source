package org.zenith;

import java.lang.runtime.ObjectMethods;

public final class ll1l1I1ll111lll1l {
   private static final float ahA = (float) (Math.PI * 2);
   private static final float ahB = 0.55F;
   private static final float ahC = 0.06F;
   private static final float ahD = -0.38F;
   private static final float ahE = -0.06F;
   public final float ahF;
   public final float ahG;
   public final float ahH;
   public final float ahI;
   public final float ahJ;
   public final float ahK;
   public final float[] ahL;
   public final float[] ahM;
   public final float ahN;
   public final float ahO;
   public final float ahP;
   public final float ahQ;
   public final float ahR;
   public final float ahS;
   public final boolean ahT;
   public final float ahU;
   public final float ahV;
   public final float ahW;
   public final float ahX;
   public final float ahY;
   public static final float ahZ = (float)Math.toDegrees(Math.asin(Math.cos(0.55F)));
   private static final ll1l1I1ll111lll1l.II1Il11l111II11IIl[] aia = new ll1l1I1ll111lll1l.II1Il11l111II11IIl[]{
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(0.0F, 0.15F, 1.0F, 0.8F, 0.86F, 1.14F, 0.6F, 0.68F, 0.92F, 0.38F, 0.92F, 0.5F, 0.82F, 0.68F, 1.12F),
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(3.0F, 0.14F, 1.0F, 0.79F, 0.85F, 1.15F, 0.58F, 0.66F, 0.92F, 0.36F, 0.95F, 0.52F, 0.8F, 0.66F, 1.12F),
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(4.4F, 0.2F, 1.0F, 0.82F, 0.86F, 1.12F, 0.66F, 0.7F, 0.9F, 0.42F, 0.78F, 0.42F, 0.88F, 0.7F, 1.14F),
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(5.4F, 0.34F, 0.9F, 1.0F, 0.9F, 1.02F, 0.78F, 0.78F, 0.9F, 0.6F, 0.34F, 0.14F, 1.2F, 0.78F, 1.16F),
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(6.2F, 0.58F, 0.82F, 1.16F, 0.94F, 0.88F, 1.26F, 0.66F, 0.42F, 1.5F, 0.08F, 0.03F, 1.42F, 0.85F, 1.18F),
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(7.4F, 0.82F, 0.9F, 1.1F, 1.0F, 0.9F, 1.18F, 0.84F, 0.58F, 1.35F, 0.01F, 0.0F, 1.32F, 0.93F, 1.1F),
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(9.6F, 0.93F, 0.97F, 1.04F, 1.0F, 0.95F, 1.08F, 0.92F, 0.74F, 1.14F, 0.0F, 0.0F, 1.14F, 1.0F, 1.03F),
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(12.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.97F, 0.86F, 1.0F, 0.0F, 0.0F, 1.0F, 1.05F, 1.0F),
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(14.4F, 0.98F, 1.0F, 1.02F, 1.0F, 0.98F, 1.02F, 0.95F, 0.82F, 1.05F, 0.0F, 0.0F, 1.06F, 1.04F, 1.0F),
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(16.4F, 0.9F, 0.96F, 1.07F, 0.99F, 0.92F, 1.14F, 0.87F, 0.64F, 1.22F, 0.0F, 0.0F, 1.2F, 0.98F, 1.05F),
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(17.4F, 0.8F, 0.86F, 1.18F, 0.96F, 0.86F, 1.3F, 0.74F, 0.46F, 1.55F, 0.02F, 0.01F, 1.4F, 0.92F, 1.14F),
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(18.2F, 0.55F, 0.82F, 1.16F, 0.9F, 0.92F, 0.84F, 0.78F, 0.88F, 0.7F, 0.16F, 0.06F, 1.36F, 0.84F, 1.18F),
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(19.4F, 0.34F, 0.9F, 0.98F, 0.88F, 1.04F, 0.72F, 0.74F, 0.92F, 0.58F, 0.46F, 0.22F, 1.12F, 0.78F, 1.16F),
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(20.6F, 0.22F, 0.98F, 0.86F, 0.87F, 1.1F, 0.66F, 0.7F, 0.92F, 0.48F, 0.72F, 0.38F, 0.94F, 0.72F, 1.14F),
      new ll1l1I1ll111lll1l.II1Il11l111II11IIl(22.0F, 0.17F, 1.0F, 0.82F, 0.87F, 1.12F, 0.64F, 0.7F, 0.92F, 0.44F, 0.84F, 0.44F, 0.88F, 0.7F, 1.12F)
   };
   private static final int __avt = __aetherealVaultGate();

   private static float FriendPreferences(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private static ll1l1I1ll111lll1l II1Il11l111II11IIl(float var0, float var1, boolean var2) {
      float var3 = wrap(var0);
      ll1l1I1ll111lll1l.II1Il11l111II11IIl var4 = Il1ll1Il1I1IlII1(var3);
      float var5 = (var3 - 6.0F) / 24.0F * (float) (Math.PI * 2);
      float var6 = (float)Math.sin(var5);
      float var7 = (float)Math.cos(var5);
      float var8 = (float)Math.cos(var1);
      float var9 = (float)Math.sin(var1);
      float[] var10 = new float[]{var7, var6 * var8, var6 * var9};
      boolean var11 = var10[1] < 0.0F;
      float[] var12 = var11 ? new float[]{-var10[0], -var10[1], -var10[2]} : (float[])var10.clone();
      float var13 = Math.clamp(var12[1] / 0.06F, 0.0F, 1.0F);
      var13 = var13 * var13 * (3.0F - 2.0F * var13);
      float var14 = Math.clamp((var10[1] - -0.38F) / 0.32F, 0.0F, 1.0F);
      var14 = var14 * var14 * (3.0F - 2.0F * var14);
      return new ll1l1I1ll111lll1l(var3, var4, var12, var10, var14, var13, var11);
   }

   private static float wrap(float var0) {
      float var1 = var0 % 24.0F;
      return var1 < 0.0F ? var1 + 24.0F : var1;
   }

   private static float llI1lIII(float var0, float var1) {
      float var2 = var1 - var0;
      return var2 <= 0.0F ? var2 + 24.0F : var2;
   }

   private ll1l1I1ll111lll1l(float var1, ll1l1I1ll111lll1l.II1Il11l111II11IIl var2, float[] var3, float[] var4, float var5, float var6, boolean var7) {
      this.ahF = var1;
      this.ahG = var2.llIIlI1lIII111lllI1lIlIllll();
      this.ahH = var2.l1lI1lllIlIIII111l111IIIll1ll();
      this.ahI = var2.I11Il1l111I1IIlllllIII1I();
      this.ahJ = var2.IlI1111lI1IllIl();
      this.ahK = var2.Il11IIII11IlI1I1IIIl11l11();
      this.ahL = var3;
      this.ahM = var4;
      this.ahN = var5;
      this.ahO = var2.llI111ll1IlI1II();
      this.ahP = var2.lI11l1Ill11llIIl1l111IlI();
      this.ahQ = var2.l1lIl1Illl1IlI1II1();
      this.ahR = var2.IIlIllIll1I1IIlIl();
      this.ahS = var6;
      this.ahT = var7;
      this.ahU = var2.I1l1IIlllI1IlIl1IllI1I();
      this.ahV = var2.II1lllIllIllIl1ll111III();
      this.ahW = var2.ll11lII1l1();
      this.ahX = var2.l1l1l1111lll();
      this.ahY = var2.llIIIII11I1();
   }

   private static ll1l1I1ll111lll1l.II1Il11l111II11IIl Il1ll1Il1I1IlII1(float var0) {
      int var1 = 0;

      while (var1 < aia.length && aia[var1].I111I1I1II1I1lllll1I1IlI11() <= var0) {
         var1++;
      }

      ll1l1I1ll111lll1l.II1Il11l111II11IIl var2 = aia[var1 % aia.length];
      ll1l1I1ll111lll1l.II1Il11l111II11IIl var3 = aia[(var1 - 1 + aia.length) % aia.length];
      float var4 = llI1lIII(var3.I111I1I1II1I1lllll1I1IlI11(), var2.I111I1I1II1I1lllll1I1IlI11());
      float var5 = var4 <= 0.0F ? 0.0F : Math.clamp(llI1lIII(var3.I111I1I1II1I1lllll1I1IlI11(), var0) / var4, 0.0F, 1.0F);
      var5 = var5 * var5 * (3.0F - 2.0F * var5);
      return new ll1l1I1ll111lll1l.II1Il11l111II11IIl(
         var0,
         FriendPreferences(var3.llIIlI1lIII111lllI1lIlIllll(), var2.llIIlI1lIII111lllI1lIlIllll(), var5),
         FriendPreferences(var3.l1lI1lllIlIIII111l111IIIll1ll(), var2.l1lI1lllIlIIII111l111IIIll1ll(), var5),
         FriendPreferences(var3.I11Il1l111I1IIlllllIII1I(), var2.I11Il1l111I1IIlllllIII1I(), var5),
         FriendPreferences(var3.IlI1111lI1IllIl(), var2.IlI1111lI1IllIl(), var5),
         FriendPreferences(var3.Il11IIII11IlI1I1IIIl11l11(), var2.Il11IIII11IlI1I1IIIl11l11(), var5),
         FriendPreferences(var3.llI111ll1IlI1II(), var2.llI111ll1IlI1II(), var5),
         FriendPreferences(var3.lI11l1Ill11llIIl1l111IlI(), var2.lI11l1Ill11llIIl1l111IlI(), var5),
         FriendPreferences(var3.l1lIl1Illl1IlI1II1(), var2.l1lIl1Illl1IlI1II1(), var5),
         FriendPreferences(var3.IIlIllIll1I1IIlIl(), var2.IIlIllIll1I1IIlIl(), var5),
         FriendPreferences(var3.I1l1IIlllI1IlIl1IllI1I(), var2.I1l1IIlllI1IlIl1IllI1I(), var5),
         FriendPreferences(var3.II1lllIllIllIl1ll111III(), var2.II1lllIllIllIl1ll111III(), var5),
         FriendPreferences(var3.ll11lII1l1(), var2.ll11lII1l1(), var5),
         FriendPreferences(var3.l1l1l1111lll(), var2.l1l1l1111lll(), var5),
         FriendPreferences(var3.llIIIII11I1(), var2.llIIIII11I1(), var5)
      );
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static ll1l1I1ll111lll1l ll1111II11lIlIlI1l1ll1l11II1(float var0) {
      if (__avt == 23070) {
         return lllllll1II111IlII1(var0, ahZ);
      } else {
         throw new IllegalStateException();
      }
   }

   public static ll1l1I1ll111lll1l lllllll1II111IlII1(float var0, float var1) {
      if (__avt == 23070) {
         float var2 = (float)Math.toRadians(90.0 - Math.clamp(var1, 5.0F, 85.0F));
         return II1Il11l111II11IIl(var0, var2, true);
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      private final float aib;
      private final float aic;
      private final float aid;
      private final float aie;
      private final float aif;
      private final float aig;
      private final float aih;
      private final float aii;
      private final float aij;
      private final float aik;
      private final float ail;
      private final float aim;
      private final float ain;
      private final float aio;
      private final float aip;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.aib, this.aic, this.aid, this.aie, this.aif, this.aig, this.aih, this.aii, this.aij, this.aik, this.ail, this.aim, this.ain, this.aio, this.aip);
      }

      public float l1lIl1Illl1IlI1II1() {
         return this.aij;
      }

      public float Il11IIII11IlI1I1IIIl11l11() {
         return this.aig;
      }

      public float I1l1IIlllI1IlIl1IllI1I() {
         return this.ail;
      }

      private float equals() {
         return 0.0F;
      }

      public float lI11l1Ill11llIIl1l111IlI() {
         return this.aii;
      }

      public float I111I1I1II1I1lllll1I1IlI11() {
         return this.aib;
      }

      public float ll11lII1l1() {
         return this.ain;
      }

      public float llI111ll1IlI1II() {
         return this.aih;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float IlI1111lI1IllIl() {
         return this.aif;
      }

      public float IIlIllIll1I1IIlIl() {
         return this.aik;
      }

      public float II1lllIllIllIl1ll111III() {
         return this.aim;
      }

      public float l1lI1lllIlIIII111l111IIIll1ll() {
         return this.aid;
      }

      public float l1l1l1111lll() {
         return this.aio;
      }

      public float llIIlI1lIII111lllI1lIlIllll() {
         return this.aic;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "hour=" + this.aib + ", " + "skyScale=" + this.aic + ", " + "zenithScale=" + this.aid + ", " + "tintR=" + this.aie + ", " + "tintG=" + this.aif + ", " + "tintB=" + this.aig + ", " + "sunR=" + this.aih + ", " + "sunG=" + this.aii + ", " + "sunB=" + this.aij + ", " + "glare=" + this.aik + ", " + "star=" + this.ail + ", " + "band=" + this.aim + ", " + "haze=" + this.ain + ", " + "exposure=" + this.aio + ", " + "reflect=" + this.aip + "]";
      }

      public float I11Il1l111I1IIlllllIII1I() {
         return this.aie;
      }

      private II1Il11l111II11IIl(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         float var11,
         float var12,
         float var13,
         float var14,
         float var15
      ) {
         this.aib = var1;
         this.aic = var2;
         this.aid = var3;
         this.aie = var4;
         this.aif = var5;
         this.aig = var6;
         this.aih = var7;
         this.aii = var8;
         this.aij = var9;
         this.aik = var10;
         this.ail = var11;
         this.aim = var12;
         this.ain = var13;
         this.aio = var14;
         this.aip = var15;
      }

      public float llIIIII11I1() {
         return this.aip;
      }
   }
}
