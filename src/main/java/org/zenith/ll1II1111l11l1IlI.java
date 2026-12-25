package org.zenith;

import net.minecraft.util.math.MathHelper;

public final class ll1II1111l11l1IlI {
   public static final int MD = 0;
   public static final int ME = 1;
   public static final int MF = 2;
   private static final float MG = (float) (Math.PI * 2);
   private static final int MH = 3;
   private static final int __avt = 23070;

   public static void l1I1IlllIlI(JumpCircleRenderer var0, lIII1Il1l1I1l1111l1IllIl var1, float var2, int var3, float var4, float var5) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      float var6 = JumpCircleRenderer.NbtItemFilter(var2, 0.08F, 0.5F);
      if (!(var6 < 0.01F)) {
         int var7 = 28 + (int)(var5 * 0.3F);
         double var8 = (var1.LL * 0.9 + 0.25) * var4;
         double var10 = var1.LM + 0.6;

         for (int var12 = 0; var12 < 3; var12++) {
            float var13 = var12 * 0.14F;
            if (!(var2 <= var13)) {
               float var14 = (var2 - var13) / (1.0F - var13);
               if (!(var14 >= 1.0F)) {
                  float var15 = var6 * (1.0F - var14) * (var12 == 0 ? 1.0F : 0.7F);
                  if (!(var15 < 0.02F)) {
                     int var16 = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var3, var15);
                     double var17 = var1.LN + JumpCircleRenderer.easeOut(var14) * var10;
                     double var19 = var8 * (0.4 + 0.9 * JumpCircleRenderer.easeOut(var14));
                     float var21 = var2 * 2.2F + var12 * 1.3F + var1.Lu;
                     double var22 = 0.0;
                     double var24 = 0.0;

                     for (int var26 = 0; var26 <= var7; var26++) {
                        float var27 = (float)var26 / var7 * (float) (Math.PI * 2) + var21;
                        double var28 = var19 * (1.0F + 0.06F * MathHelper.sin(var27 * 4.0F + var12 + var1.Lu));
                        double var30 = var1.Lv + MathHelper.cos(var27) * var28;
                        double var32 = var1.Lx + MathHelper.sin(var27) * var28;
                        if (var26 > 0) {
                           var0.II1Il11l111II11IIl(var22, var17, var24, var30, var17, var32, var16);
                        }

                        if (var26 % 6 == 0) {
                           var0.II1Il11l111II11IIl(var30, var17, var32, 0.1F * var4, var3, var15 * 0.5F);
                        }

                        var22 = var30;
                        var24 = var32;
                     }
                  }
               }
            }
         }

         int var34 = Math.max(6, (int)(var5 * 0.3F));

         for (int var35 = 0; var35 < var34; var35++) {
            float var36 = JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, var35, 0);
            float var37 = MathHelper.clamp(var2 * 1.5F + var36 * 0.4F, 0.0F, 1.0F);
            float var38 = var36 * (float) (Math.PI * 2) + var2 * 5.5F * (JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, var35, 1) > 0.5F ? 1.0F : -1.0F);
            double var39 = var8 * (0.55 + 0.5 * JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, var35, 2)) * (0.5 + 0.5 * var37);
            double var40 = var1.Lv + MathHelper.cos(var38) * var39;
            double var41 = var1.Lx + MathHelper.sin(var38) * var39;
            double var23 = var1.LN + var37 * var10 * (0.6 + 0.5 * JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, var35, 3));
            var0.II1Il11l111II11IIl(var40, var23, var41, 0.09F * var4, var3, var6 * 0.7F);
         }
      }
   }

   private ll1II1111l11l1IlI() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void IllI1l1l1(JumpCircleRenderer var0, lIII1Il1l1I1l1111l1IllIl var1, float var2, int var3, float var4, float var5, float var6) {
      if (__avt == 23070) {
         int var7 = Math.max(8, (int)(var5 * 0.6F));
         float var8 = var2 * var1.Lr / 1000.0F;
         float var9 = JumpCircleRenderer.l1lI1l1111II111I11l(var2);
         if (!(var9 < 0.01F)) {
            double var10 = var1.LN + var1.LM * 0.5;

            for (int var12 = 0; var12 < var7; var12++) {
               float var13 = JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, var12, 0) * (float) (Math.PI * 2);
               float var14 = -0.25F + JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, var12, 1) * 1.45F;
               float var15 = MathHelper.cos(var14);
               double var16 = MathHelper.cos(var13) * var15;
               double var18 = MathHelper.sin(var14);
               double var20 = MathHelper.sin(var13) * var15;
               float var22 = (1.6F + JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, var12, 2) * 3.2F) * var6;
               float var23 = var22 * (1.0F - (float)Math.exp(-2.8F * var8)) / 2.8F;
               double var24 = var1.Lv + var16 * var23;
               double var26 = var10 + var18 * var23 - 1.4 * var8 * var8;
               double var28 = var1.Lx + var20 * var23;
               float var30 = (0.14F + JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, var12, 3) * 0.2F) * var4;
               float var31 = var30 * 0.3F;
               double var32 = var24 - var0.ll1I1I1lll111llI1lIl1l1l();
               double var34 = var26 - var0.lIlll1111lIIlllllllII1l1();
               double var36 = var28 - var0.lIlll1IIl1l1llI1ll11I1I1lIIl();
               double var38 = var18 * var36 - var20 * var34;
               double var40 = var20 * var32 - var16 * var36;
               double var42 = var16 * var34 - var18 * var32;
               double var44 = Math.sqrt(var38 * var38 + var40 * var40 + var42 * var42);
               if (var44 < 1.0E-6) {
                  var38 = var0.l1llIll111l1lllI1I();
                  var40 = var0.IIII111Ill1I1IIl11ll1l1Ill();
                  var42 = var0.Ill1IlIIIllll11l1();
                  var44 = 1.0;
               }

               var38 = var38 / var44 * var31;
               var40 = var40 / var44 * var31;
               var42 = var42 / var44 * var31;
               float var46 = var9 * (0.55F + 0.45F * JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, var12, 4));
               int var47 = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var3, var46);
               double var48 = var24 + var16 * var30 * 0.6;
               double var50 = var26 + var18 * var30 * 0.6;
               double var52 = var28 + var20 * var30 * 0.6;
               double var54 = var24 - var16 * var30 * 0.4;
               double var56 = var26 - var18 * var30 * 0.4;
               double var58 = var28 - var20 * var30 * 0.4;
               var0.II1Il11l111II11IIl(var48, var50, var52, var24 + var38, var26 + var40, var28 + var42, var47);
               var0.II1Il11l111II11IIl(var24 + var38, var26 + var40, var28 + var42, var54, var56, var58, var47);
               var0.II1Il11l111II11IIl(var54, var56, var58, var24 - var38, var26 - var40, var28 - var42, var47);
               var0.II1Il11l111II11IIl(var24 - var38, var26 - var40, var28 - var42, var48, var50, var52, var47);
               var0.II1Il11l111II11IIl(var24, var26, var28, var30 * 2.0F, var3, var46 * 0.5F);
            }

            float var60 = 1.0F - Math.min(1.0F, var2 * 2.6F);
            if (var60 > 0.01F) {
               var0.II1Il11l111II11IIl(var1.Lv, var10, var1.Lx, 0.6F * var4 * (0.4F + var60), var3, var60 * 0.8F);
               var0.II1Il11l111II11IIl(var1.Lv, var10, var1.Lx, 1.5F * var4 * (0.5F + var60), var3, var60 * 0.28F);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static void l1lll11l1l(JumpCircleRenderer var0, lIII1Il1l1I1l1111l1IllIl var1, float var2, int var3, float var4, float var5, float var6) {
      int var7 = Math.max(8, (int)(var5 * 0.6F));
      float var8 = var2 * var1.Lr / 1000.0F;
      float var9 = JumpCircleRenderer.NbtItemFilter(var2, 0.08F, 0.5F);
      if (!(var9 < 0.01F)) {
         float var10 = JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, 0, 77) > 0.5F ? 1.0F : -1.0F;
         double var11 = var1.LM + 0.9;
         double var13 = (var1.LL * 0.55 + 0.18) * var4;

         for (int var15 = 0; var15 < var7; var15++) {
            float var16 = JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, var15, 0) * (float) (Math.PI * 2);
            float var17 = JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, var15, 1);
            float var18 = JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, var15, 2) * 0.35F;
            float var19 = MathHelper.clamp((var2 - var18) / Math.max(0.15F, 0.75F - var18 * 0.5F), 0.0F, 1.0F);
            if (!(var19 <= 0.0F)) {
               double var20 = var13 * (0.35 + JumpCircleRenderer.easeOut(var19) * (0.9 + var17 * 2.4));
               double var22 = var10 * var6 * 5.4 / (0.6 + var20);
               double var24 = var16 + var22 * var8;
               double var26 = var1.LN + var11 * (0.08 + JumpCircleRenderer.easeOut(var19) * (0.35 + var17 * 0.85));
               double var28 = Math.cos(var24);
               double var30 = Math.sin(var24);
               double var32 = var1.Lv + var28 * var20;
               double var34 = var1.Lx + var30 * var20;
               float var36 = var9 * var19 * (0.55F + 0.45F * JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, var15, 3));
               if (!(var36 < 0.02F)) {
                  int var37 = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var3, var36);
                  double var38 = -var30 * var10 + var28 * 0.45;
                  double var40 = var28 * var10 + var30 * 0.45;
                  double var42 = 0.5 + var17;
                  double var44 = Math.sqrt(var38 * var38 + var42 * var42 + var40 * var40);
                  var38 /= var44;
                  var42 /= var44;
                  var40 /= var44;
                  float var46 = (0.14F + JumpCircleRenderer.II1Il11l111II11IIl(var1.Lt, var15, 4) * 0.2F) * var4;
                  float var47 = var46 * 0.3F;
                  double var48 = var32 - var0.ll1I1I1lll111llI1lIl1l1l();
                  double var50 = var26 - var0.lIlll1111lIIlllllllII1l1();
                  double var52 = var34 - var0.lIlll1IIl1l1llI1ll11I1I1lIIl();
                  double var54 = var42 * var52 - var40 * var50;
                  double var56 = var40 * var48 - var38 * var52;
                  double var58 = var38 * var50 - var42 * var48;
                  double var60 = Math.sqrt(var54 * var54 + var56 * var56 + var58 * var58);
                  if (var60 < 1.0E-6) {
                     var54 = var0.l1llIll111l1lllI1I();
                     var56 = var0.IIII111Ill1I1IIl11ll1l1Ill();
                     var58 = var0.Ill1IlIIIllll11l1();
                     var60 = 1.0;
                  }

                  var54 = var54 / var60 * var47;
                  var56 = var56 / var60 * var47;
                  var58 = var58 / var60 * var47;
                  double var62 = var32 + var38 * var46 * 0.6;
                  double var64 = var26 + var42 * var46 * 0.6;
                  double var66 = var34 + var40 * var46 * 0.6;
                  double var68 = var32 - var38 * var46 * 0.4;
                  double var70 = var26 - var42 * var46 * 0.4;
                  double var72 = var34 - var40 * var46 * 0.4;
                  var0.II1Il11l111II11IIl(var62, var64, var66, var32 + var54, var26 + var56, var34 + var58, var37);
                  var0.II1Il11l111II11IIl(var32 + var54, var26 + var56, var34 + var58, var68, var70, var72, var37);
                  var0.II1Il11l111II11IIl(var68, var70, var72, var32 - var54, var26 - var56, var34 - var58, var37);
                  var0.II1Il11l111II11IIl(var32 - var54, var26 - var56, var34 - var58, var62, var64, var66, var37);
                  var0.II1Il11l111II11IIl(var32, var26, var34, var46 * 2.0F, var3, var36 * 0.5F);
                  double var74 = var32;
                  double var76 = var26;
                  double var78 = var34;

                  for (int var80 = 1; var80 <= 3; var80++) {
                     double var81 = var24 - var22 * 0.055 * var80;
                     double var83 = var1.Lv + Math.cos(var81) * var20;
                     double var85 = var1.Lx + Math.sin(var81) * var20;
                     double var87 = var26 - var11 * 0.012 * var80;
                     float var89 = var36 * (1.0F - var80 / 4.0F) * 0.6F;
                     var0.II1Il11l111II11IIl(var74, var76, var78, var83, var87, var85, l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var3, var89));
                     var74 = var83;
                     var76 = var87;
                     var78 = var85;
                  }
               }
            }
         }
      }
   }
}
