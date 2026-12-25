package org.zenith;

import java.util.Arrays;
import net.minecraft.util.Identifier;
import org.zenith.client.modules.impl.render.WorldSeasons;

public final class WeatherRenderer {
   private static final Identifier aay = II1Il11l111II11IIl.II1Il11l111II11IIl("visuals/weather/leaves.png");
   private static final Identifier aaz = II1Il11l111II11IIl.II1Il11l111II11IIl("visuals/weather/flake.png");
   private static final float aaA = 0.5F;
   private static final int aaB = 3;
   private static final int aaC = 22;
   private static final int aaD = 22;
   private static final int aaE = 2;
   private static final long aaF = 25406011921L;
   private static II1IIll1IlI1llII1lIlI1I1 aaG;
   private static long aaH = Long.MIN_VALUE;
   private static int aaI = Integer.MIN_VALUE;
   private static int aaJ = Integer.MIN_VALUE;
   private static int aaK;
   private static int aaL;
   private static float[] aaM = new float[0];
   private static byte[] aaN = new byte[0];
   private static final int __avt = __aetherealVaultGate();

   private static void II1Il11l111II11IIl(
      JumpCircleRenderer var0, II1IIll1IlI1llII1lIlI1I1 var1, float var2, double var3, double var5, double var7, double var9, float var11
   ) {
      byte var12 = 16;
      int var13 = (int)Math.floor(var5);
      int var14 = (int)Math.floor(var9);
      var0.llllII1lIII1I1ll1lIIIl(1.0F);
      float var15 = Math.min(0.6F, 0.07F * var11);

      for (int var16 = -16; var16 <= 16; var16++) {
         for (int var17 = -16; var17 <= 16; var17++) {
            if (var16 * var16 + var17 * var17 <= 256) {
               int var18 = var13 + var16;
               int var19 = var14 + var17;
               long var20 = lllI1l1lllIl1l1(var18, var19) ^ 61937L;
               if (!(IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var20, 0) > var15)) {
                  int var22 = var18 - var1.l1I1I1I1l11();
                  int var23 = var19 - var1.I1l1l1l1llI();
                  double var24 = var1.lI1II1ll1IIlI1l1lIl1(var22, var23);
                  if (var24 != Double.NEGATIVE_INFINITY
                     && !var1.I1IlII1l1l1lll(var22, var23)
                     && var1.lIllllII11IIIll11I(var22, var23)
                     && !(Math.abs(var24 - var7) > 12.0)
                     && !(var1.ll1l1II1ll1lI1Il(var18, var19) > var24 + 3.0)) {
                     float var26 = IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var20, 1) * 6.2831F;
                     double var27 = var18 + 0.5 + Math.sin(var3 * 0.31 + var26) * 0.9;
                     double var29 = var19 + 0.5 + Math.cos(var3 * 0.27 + var26 * 1.7) * 0.9;
                     double var31 = var24 + 0.4 + IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var20, 2) * 1.5 + Math.sin(var3 * 0.6 + var26) * 0.25;
                     double var33 = 2.5 + 4.0 * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var20, 3);
                     double var35 = mod(var3 + IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var20, 4) * var33, var33);
                     float var37 = (float)Math.exp(-Math.pow((var35 - 0.5) / 0.32, 2.0));
                     if (!(var37 < 0.02F)) {
                        var0.II1Il11l111II11IIl(var27, var31, var29, 0.1F, -3735726, var2 * var37);
                     }
                  }
               }
            }
         }
      }

      var0.llllII1lIII1I1ll1lIIIl(0.0F);
   }

   private static void II1Il11l111II11IIl(
      JumpCircleRenderer var0,
      II1IIll1IlI1llII1lIlI1I1 var1,
      III1l1lIl1lI1Il11l1 var2,
      long var3,
      int var5,
      int var6,
      double var7,
      float var9,
      double var10,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      boolean var17
   ) {
      double var18 = var7 - 0.4 - IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var3, 0) * 1.8;
      double var20 = var18 - var9;
      if (!(var20 < 0.5)) {
         float var22 = (var17 ? 0.38F : 0.55F) + 0.35F * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var3, 1);
         double var23 = var20 / var22;
         double var25 = 8.0 + 26.0 * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var3, 2);
         double var27 = var23 + var14 + var25;
         double var29 = mod(var10 + IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var3, 3) * var27, var27);
         if (!(var29 > var23 + var14)) {
            double var31 = var5 + 0.15 + 0.7 * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var3, 4);
            double var33 = var6 + 0.15 + 0.7 * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var3, 5);
            float var35 = IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var3, 6) * 6.2831F;
            float var36 = (var17 ? 0.45F : 0.32F) + 0.25F * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var3, 7);
            double var37 = Math.min(var29, var23);
            double var39 = Math.sin(var37 * 1.9 + var35) * var36;
            double var41 = var31 + var12 * var37 * 0.35 + var39 * Math.cos(var35);
            double var43 = var33 + var13 * var37 * 0.35 + var39 * Math.sin(var35);
            int var45 = var17 ? 3 : (int)(IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var3, 8) * 3.0F) % 3;
            float var46 = var45 % 2 * 0.5F;
            float var47 = var45 / 2 * 0.5F;
            float var48 = var17
               ? 0.045F + 0.03F * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var3, 9)
               : 0.09F + 0.06F * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var3, 9);
            int var49 = IIIlI1lI11l1111IlIl11.II1Il11l111II11IIl(var2, var31, var33, var3) | 0xFF000000;
            if (var29 < var23) {
               double var63 = var18 - var22 * var29 + Math.cos(var37 * 3.8 + var35) * 0.06;
               float var64 = (float)Math.min(1.0, var29 / 0.6);
               double var53 = var37 * (1.6 + 2.2 * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var3, 10)) + var35;
               float var65 = 0.25F + 0.75F * (float)Math.abs(Math.cos(var53 * 0.7));
               double var66 = Math.cos(var53);
               double var58 = 0.55 + 0.45 * Math.sin(var53 * 1.3);
               double var60 = Math.sin(var53);
               int var62 = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(shade(var49, var16 * (0.82F + 0.18F * var65)), var15 * var64);
               var0.II1Il11l111II11IIl(var41, var63, var43, var66, var58, var60, var48, var48 * var65, var46, var47, var46 + 0.5F, var47 + 0.5F, var62);
            } else {
               int var50 = (int)Math.floor(var41) - var1.l1I1I1I1l11();
               int var51 = (int)Math.floor(var43) - var1.I1l1l1l1llI();
               double var52 = var1.lI1II1ll1IIlI1l1lIl1(var50, var51);
               if (var52 == Double.NEGATIVE_INFINITY || var1.I1IlII1l1l1lll(var50, var51) || Math.abs(var52 - var9) > 3.0) {
                  var52 = var9;
               }

               float var54 = (float)((var29 - var23) / var14);
               float var55 = 1.0F - NetRegionManager(0.7F, 1.0F, var54);
               float var56 = var35 * 2.3F;
               int var57 = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(shade(var49, var16 * 0.85F), var15 * var55);
               var0.II1Il11l111II11IIl(
                  var41, var52 + 0.016, var43, Math.cos(var56), Math.sin(var56), var48, var48, var46, var47, var46 + 0.5F, var47 + 0.5F, var57
               );
            }
         }
      }
   }

   private static void II1Il11l111II11IIl(
      JumpCircleRenderer var0,
      II1IIll1IlI1llII1lIlI1I1 var1,
      l1111IIIII1l var2,
      III1l1lIl1lI1Il11l1 var3,
      float var4,
      float var5,
      double var6,
      double var8,
      double var10,
      double var12,
      float var14,
      boolean var15
   ) {
      int var16 = Math.min(22, aaK);
      int var17 = var16 * var16;
      float var18 = var2.ajp * 3.2F;
      float var19 = var2.ajq * 3.2F;
      float var20 = var15 ? 6.0F : 20.0F;

      for (int var21 = -var16; var21 <= var16; var21++) {
         for (int var22 = -var16; var22 <= var16; var22++) {
            int var23 = var21 * var21 + var22 * var22;
            if (var23 <= var17) {
               int var24 = lllllll1II111IlII1(var21, var22);
               float var25 = aaM[var24];
               if (!Float.isNaN(var25)) {
                  int var26 = aaI + var21;
                  int var27 = aaJ + var22;
                  double var28 = var1.lI1II1ll1IIlI1l1lIl1(var26 - var1.l1I1I1I1l11(), var27 - var1.I1l1l1l1llI());
                  if (var28 != Double.NEGATIVE_INFINITY && !(Math.abs(var28 - var10) > 32.0)) {
                     long var30 = lllI1l1lllIl1l1(var26, var27) ^ (var15 ? 40503L : 0L);
                     if (!var15 || !(IIIlI1lI11l1111IlIl11.I111IIll11l(var26 / 11.0 + 5.0, var27 / 11.0 - 3.0) < 0.48F)) {
                        float var32 = (float)Math.sqrt(var23);
                        float var33 = 1.0F - NetRegionManager(var16 - 5.0F, var16, var32);
                        if (!(var33 <= 0.02F) && !II1Il11l111II11IIl(var0, var26 + 0.5 - var8, var27 + 0.5 - var12, var32)) {
                           float var34 = (var15 ? 0.9F : 0.7F) * var14;
                           int var35 = (int)var34;
                           if (IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var30, 11) < var34 - var35) {
                              var35++;
                           }

                           for (int var36 = 0; var36 < var35; var36++) {
                              II1Il11l111II11IIl(
                                 var0, var1, var3, var30 * 37L + var36, var26, var27, var28, var25, var6, var18, var19, var20, var4 * var33, var5, var15
                              );
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static float IllllI1lIIIIl1I1lll111(float var0) {
      return Math.max(0.12F, (float)Math.sqrt(Math.clamp(var0, 0.0F, 1.0F)));
   }

   private static long lllI1l1lllIl1l1(int var0, int var1) {
      return 25406011921L ^ var0 * -7046029254386353131L ^ var1 * -4417276706812531889L;
   }

   private static void II1Il11l111II11IIl(II1IIll1IlI1llII1lIlI1I1 var0, double var1, double var3) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      int var5 = (int)Math.floor(var1);
      int var6 = (int)Math.floor(var3);
      if (var0 != aaG || var0.lI11lIlllIIlIIl1IlIll1II1() != aaH || var5 != aaI || var6 != aaJ) {
         aaG = var0;
         aaH = var0.lI11lIlllIIlIIl1IlIll1II1();
         aaI = var5;
         aaJ = var6;
         int var7 = Math.min(Math.max(22, 22) + 2 + 1, var0.llI1lIllIl1Il1l1I1lIIl1Il());
         aaK = var7;
         aaL = var7 * 2 + 1;
         int var8 = aaL * aaL;
         if (aaM.length < var8) {
            aaM = new float[var8];
            aaN = new byte[var8];
         }

         Arrays.fill(aaN, 0, var8, (byte)127);

         for (int var9 = -var7; var9 <= var7; var9++) {
            for (int var10 = -var7; var10 <= var7; var10++) {
               int var11 = lllllll1II111IlII1(var9, var10);
               aaM[var11] = Float.NaN;
               if (II1Il11l111II11IIl(var0, var5 + var9, var6 + var10)) {
                  float var12 = Float.NaN;

                  for (int var13 = -3; var13 <= 3; var13++) {
                     for (int var14 = -3; var14 <= 3; var14++) {
                        int var15 = var5 + var9 + var13 - var0.l1I1I1I1l11();
                        int var16 = var6 + var10 + var14 - var0.I1l1l1l1llI();
                        double var17 = var0.lI1II1ll1IIlI1l1lIl1(var15, var16);
                        if (var17 != Double.NEGATIVE_INFINITY && !var0.I1IlII1l1l1lll(var15, var16) && (Float.isNaN(var12) || var17 < var12)) {
                           var12 = (float)var17;
                        }
                     }
                  }

                  aaM[var11] = var12;

                  for (int var19 = -2; var19 <= 2; var19++) {
                     for (int var20 = -2; var20 <= 2; var20++) {
                        int var21 = var9 + var19;
                        int var22 = var10 + var20;
                        if (Math.abs(var21) <= var7 && Math.abs(var22) <= var7) {
                           int var23 = lllllll1II111IlII1(var21, var22);
                           byte var18 = (byte)Math.max(Math.abs(var19), Math.abs(var20));
                           if (var18 < aaN[var23]) {
                              aaN[var23] = var18;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static float II1Il11l111II11IIl(float var0, float var1, float var2) {
      return 0.0F;
   }

   private static int shade(int var0, float var1) {
      int var2 = Math.clamp(Math.round((var0 >> 16 & 0xFF) * var1), 0, 255);
      int var3 = Math.clamp(Math.round((var0 >> 8 & 0xFF) * var1), 0, 255);
      int var4 = Math.clamp(Math.round((var0 & 0xFF) * var1), 0, 255);
      return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   private static int lllllll1II111IlII1(int var0, int var1) {
      return (var0 + aaK) * aaL + var1 + aaK;
   }

   private WeatherRenderer() {
   }

   private static float NetRegionManager(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / Math.max(var1 - var0, 1.0E-4F), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static boolean II1Il11l111II11IIl(II1IIll1IlI1llII1lIlI1I1 var0, int var1, int var2) {
      int var3 = var1 - var0.l1I1I1I1l11();
      int var4 = var2 - var0.I1l1l1l1llI();
      return var0.lI1II1ll1IIlI1l1lIl1(var3, var4) != Double.NEGATIVE_INFINITY && var0.I1IlII1l1l1lll(var3, var4);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void II1Il11l111II11IIl(
      JumpCircleRenderer var0,
      II1IIll1IlI1llII1lIlI1I1 var1,
      III1l1lIl1lI1Il11l1 var2,
      float var3,
      float var4,
      double var5,
      double var7,
      double var9,
      float var11
   ) {
      int var12 = Math.min(22, aaK);
      int var13 = var12 * var12;

      for (int var14 = -var12; var14 <= var12; var14++) {
         for (int var15 = -var12; var15 <= var12; var15++) {
            int var16 = var14 * var14 + var15 * var15;
            if (var16 <= var13) {
               byte var17 = aaN[lllllll1II111IlII1(var14, var15)];
               if (var17 <= 2) {
                  int var18 = aaI + var14;
                  int var19 = aaJ + var15;
                  int var20 = var18 - var1.l1I1I1I1l11();
                  int var21 = var19 - var1.I1l1l1l1llI();
                  double var22 = var1.lI1II1ll1IIlI1l1lIl1(var20, var21);
                  if (var22 != Double.NEGATIVE_INFINITY
                     && !var1.I1IlII1l1l1lll(var20, var21)
                     && var1.lIllllII11IIIll11I(var20, var21)
                     && !(Math.abs(var22 - var7) > 24.0)
                     && !(var1.ll1l1II1ll1lI1Il(var18, var19) > var22 + 0.5)) {
                     float var24 = (float)Math.sqrt(var16);
                     float var25 = 1.0F - NetRegionManager(var12 - 5.0F, var12, var24);
                     if (!(var25 <= 0.02F) && !II1Il11l111II11IIl(var0, var18 + 0.5 - var5, var19 + 0.5 - var9, var24)) {
                        long var26 = lllI1l1lllIl1l1(var18, var19);
                        float var28 = var17 == 0 ? 1.0F : (var17 == 1 ? 0.65F : 0.3F);
                        float var29 = (2.0F + 4.0F * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var26, 9)) * var28 * var11;
                        var29 /= 1.0F + var24 / 14.0F;
                        int var30 = (int)var29;
                        if (IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var26, 10) < var29 - var30) {
                           var30++;
                        }

                        for (int var31 = 0; var31 < Math.min(var30, 10); var31++) {
                           long var32 = var26 * 31L + var31;
                           double var34 = var18 + IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var32, 0);
                           double var36 = var19 + IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var32, 1);
                           float var38 = IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var32, 2) * 6.2831F;
                           float var39 = 0.1F + 0.07F * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var32, 3);
                           int var40 = (int)(IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var32, 4) * 3.0F) % 3;
                           int var41 = shade(
                              IIIlI1lI11l1111IlIl11.II1Il11l111II11IIl(var2, var34, var36, var32),
                              var4 * (0.78F + 0.22F * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var32, 5))
                           );
                           var41 = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var41 | 0xFF000000, var3 * var25 * 0.96F);
                           double var42 = var22 + 0.012 + var31 * 0.0015;
                           float var44 = var40 % 2 * 0.5F;
                           float var45 = var40 / 2 * 0.5F;
                           var0.II1Il11l111II11IIl(
                              var34, var42, var36, Math.cos(var38), Math.sin(var38), var39, var39, var44, var45, var44 + 0.5F, var45 + 0.5F, var41
                           );
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static double mod(double var0, double var2) {
      double var4 = var0 - Math.floor(var0 / var2) * var2;
      return var4 < 0.0 ? var4 + var2 : var4;
   }

   public static void II1Il11l111II11IIl(
      JumpCircleRenderer var0,
      II1IIll1IlI1llII1lIlI1I1 var1,
      l1111IIIII1l var2,
      III1l1lIl1lI1Il11l1 var3,
      float var4,
      double var5,
      double var7,
      double var9,
      double var11
   ) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      WorldSeasons var13 = WorldSeasons.mf;
      if (var3 != null && !(var4 <= 0.01F) && var1 != null) {
         float var14 = var13.I1l1IlII1l();
         float var15 = IllllI1lIIIIl1I1lll111(var2.ajl);
         II1Il11l111II11IIl(var1, var7, var11);
         var0.llllII1lIII1I1ll1lIIIl(0.0F);
         var0.MojangApi(aay);
         if (var3 == III1l1lIl1lI1Il11l1.aag) {
            if (var13.IIll1II11Il1ll()) {
               II1Il11l111II11IIl(var0, var1, var3, var4, var15, var7, var9, var11, var14);
            }

            if (var13.lllII1IIIlI11Il1llIll1I11()) {
               II1Il11l111II11IIl(var0, var1, var2, var3, var4, var15, var5, var7, var9, var11, var14, false);
            }
         } else if (var3 == III1l1lIl1lI1Il11l1.aae && var13.lllII1IIIlI11Il1llIll1I11()) {
            II1Il11l111II11IIl(var0, var1, var2, var3, var4, var15, var5, var7, var9, var11, var14 * 0.8F, true);
         }

         var0.MojangApi(aaz);
         boolean var16 = var2.ajl > 0.45F;
         if (var13.IlI11lI11ll1Il1lI() && var16 && var2.ajm == 0 && (var3 == III1l1lIl1lI1Il11l1.aae || var3 == III1l1lIl1lI1Il11l1.aaf)) {
            II1Il11l111II11IIl(var0, var2, var3, var4 * NetRegionManager(0.45F, 0.75F, var2.ajl), var5, var7, var9, var11, var14);
         }

         if (var13.I111I1llI1I1l1lIIl1() && var3 == III1l1lIl1lI1Il11l1.aaf && var2.ajm == 0) {
            float var17 = 1.0F - NetRegionManager(0.22F, 0.42F, var2.ajl);
            if (var17 > 0.01F) {
               II1Il11l111II11IIl(var0, var1, var4 * var17, var5, var7, var9, var11, var14);
            }
         }

         var0.llllII1lIII1I1ll1lIIIl(0.0F);
      }
   }

   private static void II1Il11l111II11IIl(
      JumpCircleRenderer var0, l1111IIIII1l var1, III1l1lIl1lI1Il11l1 var2, float var3, double var4, double var6, double var8, double var10, float var12
   ) {
      if (!(var3 <= 0.01F)) {
         float var13 = 2.6F;
         byte var14 = 6;
         boolean var15 = var2 == III1l1lIl1lI1Il11l1.aaf;
         double var16 = var1.ajp * 2.4 * var4 + var4 * 0.05;
         double var18 = var1.ajq * 2.4 * var4;
         double var20 = var6 - var16;
         double var22 = var10 - var18;
         int var24 = (int)Math.floor(var20 / 2.6F);
         int var25 = (int)Math.floor((var8 - 1.0) / 2.6F);
         int var26 = (int)Math.floor(var22 / 2.6F);
         float var27 = Math.min(0.95F, (var15 ? 0.32F : 0.42F) * var12);

         for (int var28 = -6; var28 <= 6; var28++) {
            for (int var29 = -1; var29 <= 2; var29++) {
               for (int var30 = -6; var30 <= 6; var30++) {
                  long var31 = lllI1l1lllIl1l1(var24 + var28, var26 + var30) * 131L + (var25 + var29);
                  if (!(IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var31, 0) > var27)) {
                     double var33 = (var24 + var28 + IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var31, 1)) * 2.6F + var16;
                     double var35 = (var25 + var29 + IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var31, 2)) * 2.6F
                        + Math.sin(var4 * 0.6 + IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var31, 3) * 6.28) * 0.35;
                     double var37 = (var26 + var30 + IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var31, 4)) * 2.6F + var18;
                     float var39 = IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var31, 6) * 6.2831F;
                     var33 += Math.sin(var4 * 0.9 + var39) * 0.25;
                     var37 += Math.cos(var4 * 0.7 + var39 * 1.3) * 0.25;
                     double var40 = var33 - var6;
                     double var42 = var37 - var10;
                     double var44 = Math.sqrt(var40 * var40 + var42 * var42);
                     float var46 = 1.0F - NetRegionManager(10.139999F, 15.599999F, (float)var44);
                     float var47 = NetRegionManager(0.6F, 1.6F, (float)Math.sqrt(var44 * var44 + (var35 - var8) * (var35 - var8)));
                     if (!(var46 * var47 <= 0.02F)) {
                        float var48 = var15
                           ? 0.035F + 0.03F * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var31, 5)
                           : 0.012F + 0.012F * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(var31, 5);
                        int var49 = var15 ? -1 : -3408;
                        int var50 = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var49, var3 * var46 * var47 * (var15 ? 0.75F : 0.65F));
                        var0.II1Il11l111II11IIl(var33, var35, var37, 0.0, 1.0, 0.0, var48, var48, 0.5F, 0.5F, 1.0F, 1.0F, var50);
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean II1Il11l111II11IIl(JumpCircleRenderer var0, double var1, double var3, float var5) {
      return var5 > 3.0F && var1 * var0.l1ll1ll1l11lI() + var3 * var0.ll1Il1l11Il1IIllll1l11IIlII() < -0.25 * var5;
   }
}
