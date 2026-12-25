package org.zenith;

import java.util.Random;

public final class l1lI1IIlI1lI1l11I11IlII111 {
   private static final double IlI1IIlII = 0.35;
   private static final int II1IlI1II11l111111ll = 16;
   private static final double ll1l1lII11ll11III11lIlI = 0.7;
   private static final double I1I111I1IIl1ll1l1I11lII1IlII = 1.0;
   private static final double lIIIIIlIII = 0.0;
   private static final double l1lII11lII = 0.0;
   private static final double lI1lllIl1IIIl1l1IlIlIl = 1.0;
   private static final double l11IIIlllIlI1l = 1.0;
   private static final double l1l1lII1lIllI11llll11 = 1.0;
   private static final int Ill1IlIll1ll1l1IIII1l1lllll = 40;
   private static final double l111lI1II = 1.0;
   private static final double lll11lI1llllllIII1I1Il1 = 1.0;
   private static final double I1l11ll1I11 = 0.6;
   private static final double I1lIll11l11I11IIllllI = 0.4;
   private static final double l11Il111lI1111l = 0.5;
   private static final double lI11lIllI1I11lI = 40.0;
   private static final int lIIIlI1111lll11lI = 2;
   private static final double I1llIIll1l111lll11 = 1.25;
   private static final double IlIIlIIl1I1lIl1l111IIl = 25.0;
   private static final double IlI1I1lIIlllI1ll = 30.0;
   private static final double I1IlIlI1lII1II11IlI111 = 15.0;
   private final lIlIl1I111ll111lI11l1l1 lIIl1lIIl11ll1I1lIll1;
   private final lIll1II1l111IIIIII1l Il1Il11I111;
   private final Random I111l11I1IlII1l1lll1llI1I1111;
   private lIll1II1l111IIIIII1l.l1I1IlllIlI IIIIl1l11lllIlI11IIlI1IIIII1Il;
   private int lllIl11II111Illll1IlIll;
   private double ll1llIlIII1I1I;
   private boolean I11I1Il11lIlIl;
   private int lIll1Il1IIl11IlllIII;
   private boolean IIlIIl11llll1;
   private int lI1IlI111II111llI1l111;
   private int l1lIIIl11IIllI1;
   private int IlII1IlI1lIIIII1;
   private int I1I1IIl11ll = -1;
   private String ll1I11I11I1lll = "idle";
   private static final int __avt = 23070;

   private static double I1l11IIlIIIll1l1lI1II(double var0) {
      return 1.0 / (1.0 + Math.exp(-var0));
   }

   public int[] II1Il11l111II11IIl(l1lI1IIlI1lI1l11I11IlII111.II1Il11l111II11IIl var1) {
      if (this.IIIIl1l11lllIlI11IIlI1IIIII1Il != null && this.l1I1IlllIlI(var1)) {
         this.IIIIl1l11lllIlI11IIlI1IIIII1Il = null;
         this.lllIl11II111Illll1IlIll = 0;
      }

      if (this.IIIIl1l11lllIlI11IIlI1IIIII1Il != null) {
         int var13 = this.IIIIl1l11lllIlI11IIlI1IIIII1Il.IlIIllIllIl1lllII1lIl1I1Il[this.lllIl11II111Illll1IlIll];
         int var14 = this.IIIIl1l11lllIlI11IIlI1IIIII1Il.IlI111lIl1Il1II1111Il[this.lllIl11II111Illll1IlIll];
         this.lllIl11II111Illll1IlIll++;
         this.ll1I11I11I1lll = "replay:"
            + lIll1II1l111IIIIII1l.I11Il11lllllllI1IlllI[this.IIIIl1l11lllIlI11IIlI1IIIII1Il.lII1llIII1l1IllIl]
            + " "
            + this.lllIl11II111Illll1IlIll
            + "/"
            + this.IIIIl1l11lllIlI11IIlI1IIIII1Il.length();
         if (this.lllIl11II111Illll1IlIll >= this.IIIIl1l11lllIlI11IIlI1IIIII1Il.length()) {
            this.IIIIl1l11lllIlI11IIlI1IIIII1Il = null;
            this.lllIl11II111Illll1IlIll = 0;
         }

         this.Animation(var13, var14);
         return new int[]{var13, var14};
      } else if (this.lIll1Il1IIl11IlllIII > 0) {
         this.lIll1Il1IIl11IlllIII--;
         if (this.lIll1Il1IIl11IlllIII <= 0) {
            this.IIlIIl11llll1 = true;
         }

         this.ll1I11I11I1lll = "rest:" + this.lIll1Il1IIl11IlllIII + " left";
         this.Animation(0, 0);
         return new int[]{0, 0};
      } else {
         lIlIl1I111ll111lI11l1l1.II1Il11l111II11IIl var2 = this.lIIl1lIIl11ll1I1lIll1.I1I1lI111lII1(this.IllI1l1l1(var1));
         double var3 = I1l11IIlIIIll1l1lI1II((var2.II1IlII11I1I1I1Il11Il1 + 0.0) / 1.0);
         boolean var5 = this.IIlIIl11llll1 || this.I111l11I1IlII1l1lll1llI1I1111.nextDouble() < var3;
         this.IIlIIl11llll1 = false;
         if (!var5) {
            int var15 = 1;
            if (var1.I1lIIlI1lIllIII111lIIIII >= 0.5) {
               var15 = this.II1Il11l111II11IIl(var2.I1l11IlIlI1111lIlIlllI11IlIIl1);
               if (var15 > 1) {
                  this.lIll1Il1IIl11IlllIII = var15 - 1;
               } else {
                  this.IIlIIl11llll1 = true;
               }
            }

            this.ll1I11I11I1lll = "wait dwell=" + var15;
            this.Animation(0, 0);
            return new int[]{0, 0};
         } else {
            int var6 = this.II1Il11l111II11IIl(var2.I1IIlI1lIIllI11I1III, 0.7);
            double[] var7 = this.l1I1IlllIlI(var2.l1IlllI[var6]);
            double[] var8 = this.II1Il11l111II11IIl(var7, var1);
            lIll1II1l111IIIIII1l.IllI1l1l1 var9 = new lIll1II1l111IIIIII1l.IllI1l1l1();
            var9.I1Illl1Il111IIIl = var1.llllIIlIlI1llIlIlIlIIllII1;
            var9.l11Il1llIl11l11IIlII1I = var1.llll111IIIIlI111IlI1llIl;
            var9.llIl1I11111IIIIII11II111I = var1.llIII1lll1l1111;
            var9.llIlIl1lII1II1ll11 = var1.lI1lIll111l1llI1111IIl1II1;
            var9.I1111I1lIlIll = (var1.I1lI1Ill11llIlI111l - var1.lI1I111lII1lI1Il) * 0.5;
            var9.Illl11l1IllllIl11II11IllII1 = (var1.I1I1II1I1II11lII1ll - var1.lIII11I1lI1ll1llI1111l1ll) * 0.5;
            var9.lI1IlI111II111llI1l111 = this.lI1IlI111II111llI1l111;
            var9.l1lIIIl11IIllI1 = this.l1lIIIl11IIllI1;
            lIll1II1l111IIIIII1l.l1I1IlllIlI var10 = this.Il1Il11I111
               .II1Il11l111II11IIl(var6, var8, var9, this.I111l11I1IlII1l1lll1llI1I1111, 16, 0.35, this.I1I1IIl11ll, 1.0, 1.0, 0.6, 0.4, 0.5, 40.0);
            this.I1I1IIl11ll = var10.l1I1IIIlII11llIII;
            this.IIIIl1l11lllIlI11IIlI1IIIII1Il = var10;
            this.lllIl11II111Illll1IlIll = 0;
            this.ll1llIlIII1I1I = Math.hypot(var1.llllIIlIlI1llIlIlIlIIllII1, var1.llll111IIIIlI111IlI1llIl);
            this.I11I1Il11lIlIl = var1.I1lIIlI1lIllIII111lIIIII >= 0.5;
            int var11 = var10.IlIIllIllIl1lllII1lIl1I1Il[0];
            int var12 = var10.IlI111lIl1Il1II1111Il[0];
            this.lllIl11II111Illll1IlIll = 1;
            this.ll1I11I11I1lll = "start:" + lIll1II1l111IIIIII1l.I11Il11lllllllI1IlllI[var6] + " #" + var10.l1I1IIIlII11llIII + " len=" + var10.length();
            if (this.lllIl11II111Illll1IlIll >= var10.length()) {
               this.IIIIl1l11lllIlI11IIlI1IIIII1Il = null;
               this.lllIl11II111Illll1IlIll = 0;
            }

            this.Animation(var11, var12);
            return new int[]{var11, var12};
         }
      }
   }

   private boolean l1I1IlllIlI(l1lI1IIlI1lI1l11I11IlII111.II1Il11l111II11IIl var1) {
      if (this.lllIl11II111Illll1IlIll < 2) {
         return false;
      }

      double var2 = Math.hypot(var1.llllIIlIlI1llIlIlIlIIllII1, var1.llll111IIIIlI111IlI1llIl);
      boolean var4 = var2 > this.ll1llIlIII1I1I * 1.25 && var2 > this.ll1llIlIII1I1I + 25.0;
      double var5 = 0.0;
      double var7 = 0.0;

      for (int var9 = this.lllIl11II111Illll1IlIll; var9 < this.IIIIl1l11lllIlI11IIlI1IIIII1Il.length(); var9++) {
         var5 += this.IIIIl1l11lllIlI11IIlI1IIIII1Il.IlIIllIllIl1lllII1lIl1I1Il[var9];
         var7 += this.IIIIl1l11lllIlI11IIlI1IIIII1Il.IlI111lIl1Il1II1111Il[var9];
      }

      double var13 = Math.hypot(var5, var7);
      boolean var11 = var2 >= 30.0 && var13 >= 15.0 && var5 * var1.llllIIlIlI1llIlIlIlIIllII1 + var7 * var1.llll111IIIIlI111IlI1llIl < 0.0;
      boolean var12 = this.I11I1Il11lIlIl && var1.I1lIIlI1lIllIII111lIIIII < 0.5;
      return var4 || var11 || var12;
   }

   public l1lI1IIlI1lI1l11I11IlII111(lIlIl1I111ll111lI11l1l1 var1, lIll1II1l111IIIIII1l var2) {
      this.lIIl1lIIl11ll1I1lIll1 = var1;
      this.Il1Il11I111 = var2;
      this.I111l11I1IlII1l1lll1llI1I1111 = new Random();
      this.reset();
   }

   public String lIl1I11IlI1I() {
      if (__avt == 23070) {
         return this.ll1I11I11I1lll;
      } else {
         throw new IllegalStateException();
      }
   }

   private float[] IllI1l1l1(l1lI1IIlI1lI1l11I11IlII111.II1Il11l111II11IIl var1) {
      float[] var2 = new float[this.lIIl1lIIl11ll1I1lIll1.I1I11l1III];

      for (int var3 = 0; var3 < this.lIIl1lIIl11ll1I1lIll1.I1I11l1III; var3++) {
         var2[var3] = (float)(switch (this.lIIl1lIIl11ll1I1lIll1.IIlIll1I1I1l1[var3]) {
            case "center_yaw" -> var1.llllIIlIlI1llIlIlIlIIllII1;
            case "center_pitch" -> var1.llll111IIIIlI111IlI1llIl;
            case "box_min_yaw" -> var1.lI1I111lII1lI1Il;
            case "box_max_yaw" -> var1.I1lI1Ill11llIlI111l;
            case "box_min_pitch" -> var1.lIII11I1lI1ll1llI1111l1ll;
            case "box_max_pitch" -> var1.I1I1II1I1II11lII1ll;
            case "center_yaw_change" -> var1.ll1ll1llIlIlI1I1;
            case "center_pitch_change" -> var1.IlllII1IlIl1lI1lIIIl11IIlI;
            case "yaw_drift" -> var1.llIII1lll1l1111;
            case "pitch_drift" -> var1.lI1lIll111l1llI1111IIl1II1;
            case "sim_2t_yaw" -> var1.I11lII1Il1I1IlIIIl1IlIl;
            case "sim_2t_pitch" -> var1.l11I1lll111IIIll1IIIIl1llI11l;
            case "inside" -> var1.I1lIIlI1lIllIII111lIIIII;
            case "distance" -> var1.IllI1IIllIII1lIlIIII11l11;
            case "target_motion_x" -> var1.II111l1ll;
            case "target_motion_y" -> var1.IIIl11lI;
            case "target_motion_z" -> var1.III1I1Il1l;
            case "player_motion_x" -> var1.I11llllIlllIlIll1l11;
            case "player_motion_y" -> var1.lI1lllllII11II1llIIIl1I1;
            case "player_motion_z" -> var1.I1l1I1111I;
            case "prev_cmd_yaw" -> this.lI1IlI111II111llI1l111;
            case "prev_cmd_pitch" -> this.l1lIIIl11IIllI1;
            case "rest_run_so_far_log" -> this.IlII1IlI1lIIIII1;
            case "in_gesture" -> this.lI1IlI111II111llI1l111 == 0 && this.l1lIIIl11IIllI1 == 0 ? 0.0 : 1.0;
            default -> throw new IllegalStateException("unknown selector input " + this.lIIl1lIIl11ll1I1lIll1.IIlIll1I1I1l1[var3]);
         });
      }

      return var2;
   }

   private int II1Il11l111II11IIl(float[][] var1) {
      float[] var2 = new float[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = var1[var3][0];
      }

      int var8 = this.II1Il11l111II11IIl(var2, 1.0);
      double var4 = var1[var8][1];
      double var6 = I1lIIII1III1lIlIl1l(var1[var8][2], -2.5, 0.7F);
      var4 += Math.exp(var6) * 1.0 * this.I111l11I1IlII1l1lll1llI1I1111.nextGaussian();
      int var10 = (int)Math.round(Math.expm1(Math.max(var4, 0.0)));
      return Math.max(1, Math.min(var10, 40));
   }

   private double[] l1I1IlllIlI(float[][] var1) {
      float[] var2 = new float[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = var1[var3][0];
      }

      int var6 = this.II1Il11l111II11IIl(var2, 1.0);
      double[] var4 = new double[4];

      for (int var5 = 0; var5 < var4.length; var5++) {
         var4[var5] = var1[var6][1 + var5];
      }

      return var4;
   }

   private int II1Il11l111II11IIl(float[] var1, double var2) {
      double var4 = Double.NEGATIVE_INFINITY;

      for (float var9 : var1) {
         var4 = Math.max(var4, var9);
      }

      double[] var14 = new double[var1.length];
      double var15 = 0.0;

      for (int var16 = 0; var16 < var1.length; var16++) {
         var14[var16] = Math.exp((var1[var16] - var4) / var2);
         var15 += var14[var16];
      }

      double var17 = this.I111l11I1IlII1l1lll1llI1I1111.nextDouble() * var15;
      double var11 = 0.0;

      for (int var13 = 0; var13 < var1.length; var13++) {
         var11 += var14[var13];
         if (var17 <= var11) {
            return var13;
         }
      }

      return var1.length - 1;
   }

   private static double I1lIIII1III1lIlIl1l(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void Animation(int var1, int var2) {
      this.lI1IlI111II111llI1l111 = var1;
      this.l1lIIIl11IIllI1 = var2;
      this.IlII1IlI1lIIIII1 = var1 == 0 && var2 == 0 ? this.IlII1IlI1lIIIII1 + 1 : 0;
   }

   private static int I1l11IIlIIIll1l1lI1II(float[] var0) {
      int var1 = 0;

      for (int var2 = 1; var2 < var0.length; var2++) {
         if (var0[var2] > var0[var1]) {
            var1 = var2;
         }
      }

      return var1;
   }

   private String l1I1IlllIlI() {
      return null;
   }

   public void reset() {
      if (__avt == 23070) {
         this.IIIIl1l11lllIlI11IIlI1IIIII1Il = null;
         this.lllIl11II111Illll1IlIll = 0;
         this.ll1llIlIII1I1I = 0.0;
         this.I11I1Il11lIlIl = false;
         this.lIll1Il1IIl11IlllIII = 0;
         this.IIlIIl11llll1 = false;
         this.lI1IlI111II111llI1l111 = 0;
         this.l1lIIIl11IIllI1 = 0;
         this.IlII1IlI1lIIIII1 = 0;
         this.I1I1IIl11ll = -1;
         this.ll1I11I11I1lll = "idle";
      } else {
         throw new IllegalStateException();
      }
   }

   private double[] II1Il11l111II11IIl(double[] var1, l1lI1IIlI1lI1l11I11IlII111.II1Il11l111II11IIl var2) {
      double var3 = Math.max(Math.expm1(var1[2]), 1.0);
      double var5 = Math.max(var3 - 2.0, 0.0);
      double var7 = var2.I11lII1Il1I1IlIIIl1IlIl + var2.llIII1lll1l1111 * var5;
      double var9 = var2.l11I1lll111IIIll1IIIIl1llI11l + var2.lI1lIll111l1llI1111IIl1II1 * var5;
      return new double[]{
         var1[0] + lIlIl1I111ll111lI11l1l1.I1l1llll1llIlIl1II11II((float)var7),
         var1[1] + lIlIl1I111ll111lI11l1l1.I1l1llll1llIlIl1II11II((float)var9),
         var1[2],
         var1[3],
         0.0,
         0.0,
         lIlIl1I111ll111lI11l1l1.I1l1llll1llIlIl1II11II((float)(var2.llIII1lll1l1111 * var3)),
         lIlIl1I111ll111lI11l1l1.I1l1llll1llIlIl1II11II((float)(var2.lI1lIll111l1llI1111IIl1II1 * var3))
      };
   }

   public static final class II1Il11l111II11IIl {
      public double llllIIlIlI1llIlIlIlIIllII1;
      public double llll111IIIIlI111IlI1llIl;
      public double lI1I111lII1lI1Il;
      public double I1lI1Ill11llIlI111l;
      public double lIII11I1lI1ll1llI1111l1ll;
      public double I1I1II1I1II11lII1ll;
      public double ll1ll1llIlIlI1I1;
      public double IlllII1IlIl1lI1lIIIl11IIlI;
      public double llIII1lll1l1111;
      public double lI1lIll111l1llI1111IIl1II1;
      public double I11lII1Il1I1IlIIIl1IlIl;
      public double l11I1lll111IIIll1IIIIl1llI11l;
      public double I1lIIlI1lIllIII111lIIIII;
      public double IllI1IIllIII1lIlIIII11l11;
      public double II111l1ll;
      public double IIIl11lI;
      public double III1I1Il1l;
      public double I11llllIlllIlIll1l11;
      public double lI1lllllII11II1llIIIl1I1;
      public double I1l1I1111I;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
