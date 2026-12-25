package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Locale;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class IIl1Ill1lIII1I11lIl1l1IIIl {
   public static final double BF = 1.0;
   private static final double BG = 3.0;
   private static final double BH = 5.0;
   private static final double BI = 1.5;
   public static final double BJ = 3.0;
   private static final int __avt = 23070;

   public static String l1I1IlllIlI(IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI var0) {
      StringBuilder var1 = new StringBuilder(
         String.format(
            Locale.ROOT,
            "U=%.2f/с, ценн %.2f, путь %.1f с, риск %.2f (p=%.2f)",
            var0.I1lllllI1IlII1II(),
            var0.value(),
            var0.l1I1I1lI1lII1llIll1(),
            var0.IllI111lI11I1l11Il11I1(),
            var0.I1I1IIIIl1I1I1lI1I()
         )
      );
      IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl var2 = var0.llI11IlII1IlllI1IIlIIl1IIllll();
      if (var2.Illl111Ill() != null && var2.Il1l111ll1() > 0.02) {
         var1.append(
            String.format(Locale.ROOT, " — %s в %range бл. через %.1f с", var2.Illl111Ill(), (int)var2.lII1l1lII1IlllI1l(), var2.I1I1I11lI1I1l11IIlI1111())
         );
      }

      IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl var3 = var0.lllI1I1Ill1lI11llIIl();
      if (var3.Illl111Ill() != null && var3.Il1l111ll1() > 0.02) {
         var1.append(String.format(Locale.ROOT, ", у цели %s в %range бл.", var3.Illl111Ill(), (int)var3.lII1l1lII1IlllI1l()));
      }

      if (var0.I11lII1lI1lllI11lI1l11IIIlI1I() != null) {
         var1.append(" | нельзя: ").append(var0.I11lII1lI1lllI11lI1l11IIIlI1I());
      }

      return var1.toString();
   }

   public static double lllllll1II111IlII1(double var0) {
      if (__avt == 23070) {
         if (var0 <= 3.0) {
            return 1.0;
         } else {
            return var0 >= 25.0 ? 0.0 : Math.exp(-(var0 - 3.0) / 5.0);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static double lllI1l1lllIl1l1(double var0) {
      return 1.0 - Math.exp(-1.0 * var0);
   }

   private static void II1Il11l111II11IIl(
      List<lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI> var0,
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      IIl1Ill1lIII1I11lIl1l1IIIl.IllI1l1l1 var11
   ) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      double var12 = 0.0;
      double var14 = 0.0;
      var11.BL = null;
      var11.BM = 99.0;
      var11.BO = 99.0;
      var11.BP = null;

      for (int var16 = 0; var16 < var0.size(); var16++) {
         lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI var17 = (lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI)var0.get(var16);
         double var18 = var1 - var17.I1IIIlll11l1llIl1ll(var7);
         double var20 = var5 - var17.lI1ll11IlIl1II1lIlll1I(var7);
         double var22 = Math.max(0.0, Math.abs(var3 - var17.ll1II11l1lI1llI()) - 2.0) * 0.6;
         double var24 = Math.sqrt(var18 * var18 + var20 * var20);
         double var26 = Math.sqrt(var18 * var18 + var20 * var20 + var22 * var22);
         double var28 = Math.max(0.0, var26 - var17.I1I1lI1Illl1I1Il(var7));
         double var30 = var17.lIllIIl1lIl1lI() != lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.De && !(var26 < 5.0) ? var9 : 1.0;
         double var32 = var17.III1I1IIIlI11IlI11() * var17.EmoteManager(var7) * lllllll1II111IlII1(var28) * var30;
         var14 += var32;
         if (var32 > var12) {
            var12 = var32;
            var11.BL = var17.label();
            var11.BM = var26;
         }

         double var34 = var17.lIllIIl1lIl1lI() == lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.De && var17.I11ll1IIll1l11() <= 10.0
            ? 4.0 + var17.II1I11l1I1111IIIlll11Il1l() * (var7 + 0.3)
            : (var17.I11ll1IIll1l11() <= 1.5 && !var17.llIlll1l1I111Il11llI1I() ? (var17.III1I1IIIlI11IlI11() >= 1.2 ? 6.0 : 3.0) : -1.0);
         if (var34 > 0.0) {
            double var36 = var24 - var34;
            if (var36 < var11.BO) {
               var11.BO = var36;
               var11.BP = var17.label();
            }
         }
      }

      var11.BK = var12 + 0.25 * (var14 - var12);
   }

   public static IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI II1Il11l111II11IIl(
      BlockPos var0,
      int var1,
      double var2,
      double var4,
      double var6,
      double var8,
      List<Vec3d> var10,
      Vec3d var11,
      List<lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI> var12,
      IIl1Ill1lIII1I11lIl1l1IIIl.l1lll11l1l var13
   ) {
      double var14 = var2 * IllI1l1l1(var12, var11, var6);
      double var16 = llI1l111111I1lll1IIl11lllIIl1(var10);
      IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl var18 = II1Il11l111II11IIl(
         var10, 0.0, var4 <= 0.05 ? var13.I11IlllI11Ill11I1IlII11() : var16 / var4, var12, var13.ll111IIl111II1ll()
      );
      IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl var19 = II1Il11l111II11IIl(var11, var4, var6 + var8, var12, var13.ll111IIl111II1ll());
      double var20 = (var18.Il1l111ll1() + var13.I1Il1l1I111Il() * var19.Il1l111ll1()) * var13.lI1Il1lI1l1lIlIIIIl1l();
      double var22 = var6 + var8;
      double var24 = l1IIl11lI(var14, var22, var20, var13.IIlIllIllIll1IIl1l1l());
      String var26 = null;
      if (var18.Il1IIlIII1l() <= 0.0) {
         var26 = "по дороге " + var18.ll1ll1l1Ill1l();
      } else if (var19.Il1IIlIII1l() <= 3.0) {
         var26 = "у цели " + var19.ll1ll1l1Ill1l();
      }

      boolean var27 = var26 != null || var24 <= 0.0 && var14 > 0.0 && var20 > 0.0;
      return new IIl1Ill1lIII1I11lIl1l1IIIl.l1I1IlllIlI(var0, var1, var14, var4, var6, var8, var18, var19, var20, lllI1l1lllIl1l1(var20), var24, var26, var27);
   }

   public static IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl II1Il11l111II11IIl(
      Vec3d var0, double var1, double var3, List<lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI> var5, double var6
   ) {
      if (var5.isEmpty()) {
         return IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl.BQ;
      }

      IIl1Ill1lIII1I11lIl1l1IIIl.IllI1l1l1 var8 = new IIl1Ill1lIII1I11lIl1l1IIIl.IllI1l1l1();
      double var9 = 0.0;
      String var11 = null;
      double var12 = 99.0;
      double var14 = var1;
      double var16 = 99.0;
      String var18 = null;

      for (double var22 : new double[]{var1, (var1 + var3) * 0.5, var3}) {
         II1Il11l111II11IIl(var5, var0.x, var0.y, var0.z, var22, var6, var8);
         if (var8.BK > var9) {
            var9 = var8.BK;
            var11 = var8.BL;
            var12 = var8.BM;
            var14 = var22;
         }

         if (var8.BO < var16) {
            var16 = var8.BO;
            var18 = var8.BP;
         }
      }

      return new IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl(var9, var11, var12, var14, var16, var18);
   }

   public static double llI1l111111I1lll1IIl11lllIIl1(List<Vec3d> var0) {
      double var1 = 0.0;

      for (int var3 = 1; var3 < var0.size(); var3++) {
         var1 += ((Vec3d)var0.get(var3 - 1)).distanceTo((Vec3d)var0.get(var3));
      }

      return var1;
   }

   private IIl1Ill1lIII1I11lIl1l1IIIl() {
   }

   public static double IllI1l1l1(List<lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI> var0, Vec3d var1, double var2) {
      double var4 = 1.0;

      for (lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI var7 : var0) {
         if (!(var7.I11ll1IIll1l11() > 3.0) && var7.lIllIIl1lIl1lI() != lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.De && !var7.llIlll1l1I111Il11llI1I()) {
            double var8 = var1.x - var7.ll1I1I1Il1l111l1I11Ill11I11l1();
            double var10 = var1.z - var7.l11I1l1l11l111IIl1();
            double var12 = Math.sqrt(var8 * var8 + var10 * var10);
            double var14 = Math.hypot(var7.lIIIIIIIlI(), var7.lll11l11llllI1ll());
            double var16 = !(var14 < 0.001) && !(var12 < 0.001) ? (var8 * var7.lIIIIIIIlI() + var10 * var7.lll11l11llllI1ll()) / (var12 * var14) : 0.0;
            if (var12 <= 3.5) {
               var4 = Math.min(var4, 0.2);
            } else if (var14 > 1.5 && var16 > 0.85 && var12 < 20.0 && var12 / 4.3 < var2 - 0.5) {
               var4 = Math.min(var4, 0.35);
            }
         }
      }

      return var4;
   }

   public static IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl II1Il11l111II11IIl(
      List<Vec3d> var0, double var1, double var3, List<lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI> var5, double var6
   ) {
      if (!var5.isEmpty() && !var0.isEmpty()) {
         IIl1Ill1lIII1I11lIl1l1IIIl.IllI1l1l1 var8 = new IIl1Ill1lIII1I11lIl1l1IIIl.IllI1l1l1();
         double var9 = 0.0;
         String var11 = null;
         double var12 = 99.0;
         double var14 = 0.0;
         double var16 = 99.0;
         String var18 = null;
         double var19 = Math.max(0.5, var3);
         double var21 = var1;

         for (int var23 = 0; var23 < var0.size(); var23++) {
            Vec3d var24 = (Vec3d)var0.get(var23);
            Vec3d var25 = var23 == 0 ? var24 : (Vec3d)var0.get(var23 - 1);
            double var26 = var25.distanceTo(var24);
            int var28 = var23 == 0 ? 1 : Math.max(1, (int)Math.ceil(var26 / 1.5));

            for (int var29 = 1; var29 <= var28; var29++) {
               double var30 = var23 == 0 ? 1.0 : (double)var29 / var28;
               double var32 = var21 + var26 * var30 / var19;
               II1Il11l111II11IIl(
                  var5, var25.x + (var24.x - var25.x) * var30, var25.y + (var24.y - var25.y) * var30, var25.z + (var24.z - var25.z) * var30, var32, var6, var8
               );
               if (var8.BK > var9) {
                  var9 = var8.BK;
                  var11 = var8.BL;
                  var12 = var8.BM;
                  var14 = var32;
               }

               if (var8.BO < var16) {
                  var16 = var8.BO;
                  var18 = var8.BP;
               }
            }

            var21 += var26 / var19;
         }

         return new IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl(var9, var11, var12, var14, var16, var18);
      } else {
         return IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl.BQ;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static double l1IIl11lI(double var0, double var2, double var4, double var6) {
      double var8 = lllI1l1lllIl1l1(var4);
      return (var0 * (1.0 - var8) - var8 * var6) / Math.max(0.5, var2);
   }

   public static final class II1Il11l111II11IIl {
      private final double BK;
      private final String BL;
      private final double BM;
      private final double BN;
      private final double BO;
      private final String BP;
      public static final IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl BQ = new IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl(0.0, null, 99.0, 0.0, 99.0, null);
      private static final int __avt = __aetherealVaultGate();

      public double Il1l111ll1() {
         return this.BK;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.BK, this.BL, this.BM, this.BN, this.BO, this.BP);
      }

      public String Illl111Ill() {
         return this.BL;
      }

      public double lII1l1lII1IlllI1l() {
         return this.BM;
      }

      public String ll1ll1l1Ill1l() {
         return this.BP;
      }

      public II1Il11l111II11IIl(double var1, String var3, double var4, double var6, double var8, String var10) {
         this.BK = var1;
         this.BL = var3;
         this.BM = var4;
         this.BN = var6;
         this.BO = var8;
         this.BP = var10;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "risk=" + this.BK + ", " + "who=" + this.BL + ", " + "gap=" + this.BM + ", " + "at=" + this.BN + ", " + "veto=" + this.BO + ", " + "vetoWho=" + this.BP + "]";
      }

      public double I1I1I11lI1I1l11IIlI1111() {
         return this.BN;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public double Il1IIlIII1l() {
         return this.BO;
      }
   }

   public static final class IllI1l1l1 {
      double BK;
      String BL;
      double BM = 99.0;
      double BO = 99.0;
      String BP;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1I1IlllIlI {
      private final BlockPos BR;
      private final int BS;
      private final double BT;
      private final double BU;
      private final double BV;
      private final double BW;
      private final IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl BX;
      private final IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl BY;
      private final double BZ;
      private final double Ca;
      private final double Cb;
      private final String Cc;
      private final boolean Cd;
      private static final int __avt = 23070;

      public boolean l1l1lIIII111Il1II1Il1ll() {
         return this.Cd;
      }

      public double l11I1II1l11lI1I1() {
         return this.BV;
      }

      public double l1I1I1lI1lII1llIll1() {
         return this.BU;
      }

      public double I1I1IIIIl1I1I1lI1I() {
         return this.Ca;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String I11lII1lI1lllI11lI1l11IIIlI1I() {
         return this.Cc;
      }

      public l1I1IlllIlI(
         BlockPos var1,
         int var2,
         double var3,
         double var5,
         double var7,
         double var9,
         IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl var11,
         IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl var12,
         double var13,
         double var15,
         double var17,
         String var19,
         boolean var20
      ) {
         this.BR = var1;
         this.BS = var2;
         this.BT = var3;
         this.BU = var5;
         this.BV = var7;
         this.BW = var9;
         this.BX = var11;
         this.BY = var12;
         this.BZ = var13;
         this.Ca = var15;
         this.Cb = var17;
         this.Cc = var19;
         this.Cd = var20;
      }

      public double I1lllllI1IlII1II() {
         return this.Cb;
      }

      public double value() {
         return this.BT;
      }

      public double IllI111lI11I1l11Il11I1() {
         return this.BZ;
      }

      public IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl lllI1I1Ill1lI11llIIl() {
         return this.BY;
      }

      public IIl1Ill1lIII1I11lIl1l1IIIl.II1Il11l111II11IIl llI11IlII1IlllI1IIlIIl1IIllll() {
         return this.BX;
      }

      public double lllllllI1Il111II1Ill1I1II() {
         return this.BW;
      }

      public boolean IlII11lI11IIII11I111II1lI() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.Cc == null && this.Cb > 0.0;
         }
      }

      public int IIll1lIII1I11I1I1l() {
         return this.BS;
      }

      public BlockPos pos() {
         return this.BR;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "pos=" + this.BR + ", " + "itemId=" + this.BS + ", " + "value=" + this.BT + ", " + "travel=" + this.BU + ", " + "readyS=" + this.BV + ", " + "dwell=" + this.BW + ", " + "path=" + this.BX + ", " + "stay=" + this.BY + ", " + "rho=" + this.BZ + ", " + "p=" + this.Ca + ", " + "utility=" + this.Cb + ", " + "veto=" + this.Cc + ", " + "byPlayers=" + this.Cd + "]";
      }
   }

   public static final class l1lll11l1l {
      private final double Ce;
      private final double Cf;
      private final double Cg;
      private final double Ch;
      private final double Ci;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Ce, this.Cf, this.Cg, this.Ch, this.Ci);
      }

      public double I11IlllI11Ill11I1IlII11() {
         return this.Ce;
      }

      public double I1Il1l1I111Il() {
         return this.Ch;
      }

      public l1lll11l1l(double var1, double var3, double var5, double var7, double var9) {
         this.Ce = var1;
         this.Cf = var3;
         this.Cg = var5;
         this.Ch = var7;
         this.Ci = var9;
      }

      public double IIlIllIllIll1IIl1l1l() {
         return this.Cg;
      }

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "speed=" + this.Ce + ", " + "invisMul=" + this.Cf + ", " + "loss=" + this.Cg + ", " + "dwellMul=" + this.Ch + ", " + "glowMul=" + this.Ci + "]";
      }

      public double lI1Il1lI1l1lIlIIIIl1l() {
         return this.Ci;
      }

      public double ll111IIl111II1ll() {
         return this.Cf;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
