package org.zenith;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Frustum;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.Identifier;
import org.joml.Vector4f;

public final class IlI1IllI111lllllIIlllIll {
   private static final Identifier adn = II1Il11l111II11IIl.II1Il11l111II11IIl("visuals/weather/drop.png");
   private static final Identifier ado = II1Il11l111II11IIl.II1Il11l111II11IIl("visuals/weather/flake.png");
   private static final long adp = 374227287185L;
   private static final int adq = 22;
   private static final float adr = 7.0F;
   private static final float ads = 11.0F;
   private static final float adt = 5.0F;
   private static final float adu = 6.0F;
   private static final Identifier adv = II1Il11l111II11IIl.II1Il11l111II11IIl("visuals/weather/ripple.png");
   private static final float adw = 0.075F;
   private static final float adx = 1.4F;
   private static final float ady = 0.42F;
   private static final float adz = 9.5F;
   private static final float adA = 1.5F;
   private static final float adB = 3.2F;
   private static final float adC = 3.2F;
   private static final float adD = 1.6F;
   private static final float adE = 1.1F;
   private static final float adF = 0.5F;
   private static final int adG = 3;
   private static final int adH = 3;
   private static final float adI = 0.085F;
   private static final float adJ = 0.17F;
   private static final float adK = 0.032F;
   private static final float adL = 0.046F;
   private static final float adM = 2.5F;
   private static final double adN = Math.toRadians(18.0);
   private static final double adO = 0.25;
   private static final double adP = Math.cos(Math.toRadians(1.0));
   private static boolean adQ;
   private static double adR;
   private static double adS;
   private static final double adT = 0.55;
   private static final float adU = 0.16F;
   private static final float adV = 0.3F;
   private static final double adW = 0.03125;
   private static float[] adX = new float[0];
   private static int adY;
   private static double adZ;
   private static double aea;
   private static double aeb;
   private static double aec;
   private static double aed;
   private static double aee;
   private static final float aef = 1.0F;
   private static final float aeg = 0.74F;
   private static final float aeh = 0.46F;
   private static final int __avt = __aetherealVaultGate();

   public static void II1Il11l111II11IIl(
      JumpCircleRenderer var0, II1IIll1IlI1llII1lIlI1I1 var1, l1111IIIII1l var2, float var3, double var4, double var6, double var8, double var10
   ) {
      if (__avt == 23070) {
         l1I1IlllIlI(var0);
         if (var2.ajm == 2) {
            var3 *= 1.0F - Math.clamp(var2.ajE, 0.0F, 1.0F);
         }

         II1Il11l111II11IIl(var0, var1, var2, var3, var4, var6, var8, var10, 11.0F, 5.0F, 6.0F, 22, 7.0F);
      } else {
         throw new IllegalStateException();
      }
   }

   private static void IllI1l1l1(JumpCircleRenderer var0) {
      double var1 = var0.l1ll1ll1l11lI();
      double var3 = var0.ll1ll1l1llIll();
      double var5 = var0.ll1Il1l11Il1IIllll1l11IIlII();
      double var7 = Math.sqrt(var1 * var1 + var5 * var5);
      double var9 = var7 < 1.0E-4 ? 1.0 : var5 / var7;
      double var11 = var7 < 1.0E-4 ? 0.0 : -var1 / var7;
      aea = var9;
      aeb = var11;
      aec = -var11 * var3;
      aed = var11 * var1 - var9 * var5;
      aee = var9 * var3;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static long lllI1l1lllIl1l1(int var0, int var1) {
      return 374227287185L ^ var0 * -7046029254386353131L ^ var1 * -4417276706812531889L;
   }

   private static double IIlIlIl11II1I(double var0) {
      return 0.72 * var0 - 0.5283018867924528 * Math.cos(var0 * 0.53) - 0.13740458015267173 * Math.cos(var0 * 1.31 + 2.1);
   }

   private static void l1I1IlllIlI(JumpCircleRenderer var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      adQ = false;
      MinecraftClient var1 = MinecraftClient.getInstance();
      Frustum var2 = IlIlllI1I1lI1lI1.Il11lIl1111lI();
      ClientPlayerEntity var3 = var1.player;
      if (var2 != null && var3 != null) {
         if (!(var3.nauseaIntensity > 0.0F) && !(var3.lastNauseaIntensity > 0.0F) && !var3.hasStatusEffect(StatusEffects.NAUSEA)) {
            double var4 = var0.l1ll1ll1l11lI();
            double var6 = var0.ll1ll1l1llIll();
            double var8 = var0.ll1Il1l11Il1IIllll1l11IIlII();
            double var10 = 1.0;
            double var12 = 0.0;
            double var14 = 0.0;
            double var16 = 0.0;

            for (Vector4f var21 : var2.getBoundaryPoints()) {
               double var22 = Math.sqrt(var21.x * var21.x + var21.y * var21.y + var21.z * var21.z);
               if (!(var22 > 1.0E-6) || !Double.isFinite(var22)) {
                  return;
               }

               double var24 = var21.x / var22;
               double var26 = var21.y / var22;
               double var28 = var21.z / var22;
               var10 = Math.min(var10, var24 * var4 + var26 * var6 + var28 * var8);
               var12 += var24;
               var14 += var26;
               var16 += var28;
            }

            double var30 = Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
            if (!(var30 < 1.0E-6) && !((var12 * var4 + var14 * var6 + var16 * var8) / var30 < adP)) {
               double var31 = Math.acos(Math.clamp(var10, -1.0, 1.0));
               double var34 = lII1lllIlllIllII.lIllII1llIlIIlll();
               double var35 = (double)var1.getWindow().getFramebufferWidth() / Math.max(1, var1.getWindow().getFramebufferHeight());
               var31 = Math.max(var31, Math.atan(var34 * Math.sqrt(1.0 + var35 * var35)));
               var31 += adN;
               if (var31 < 1.5607963267948965) {
                  adR = Math.cos(var31);
                  adS = Math.sin(var31);
                  adQ = true;
               }
            }
         }
      }
   }

   private static boolean II1Il11l111II11IIl(JumpCircleRenderer var0, double var1, double var3, double var5, double var7) {
      if (!adQ) {
         return false;
      }

      double var9 = var1 - var0.ll1I1I1lll111llI1lIl1l1l();
      double var11 = var3 - var0.lIlll1111lIIlllllllII1l1();
      double var13 = var5 - var0.lIlll1IIl1l1llI1ll11I1I1lIIl();
      double var15 = var9 * var0.l1ll1ll1l11lI() + var11 * var0.ll1ll1l1llIll() + var13 * var0.ll1Il1l11Il1IIllll1l11IIlII();
      double var17 = var7 + 0.25 + var15 * adS;
      if (var17 < 0.0) {
         return true;
      }

      double var19 = var9 * var9 + var11 * var11 + var13 * var13 - var15 * var15;
      return var19 * adR * adR > var17 * var17;
   }

   private static void II1Il11l111II11IIl(
      JumpCircleRenderer var0, II1IIll1IlI1llII1lIlI1I1 var1, l1111IIIII1l var2, float var3, double var4, double var6, double var8, double var10, int var12
   ) {
      float var13 = var2.ajs * var2.ajn * var3;
      if (!(var13 <= 0.02F)) {
         var0.MojangApi(adv);
         var0.llllII1lIII1I1ll1lIIIl(0.0F);
         int var14 = (int)Math.floor(var6);
         int var15 = (int)Math.floor(var10);
         int var16 = Math.min(9, Math.min(var12, var1.llI1lIllIl1Il1l1I1lIIl1Il()));

         for (int var17 = -var16; var17 <= var16; var17++) {
            for (int var18 = -var16; var18 <= var16; var18++) {
               int var19 = var14 + var17;
               int var20 = var15 + var18;
               double var21 = var1.II1IIIII1ll1IIIl1lI1l1IIlI1I(var19, var20);
               if (var21 != Double.NEGATIVE_INFINITY && !(Math.abs(var21 - var8) > 8.0)) {
                  float var23 = (float)Math.sqrt(var17 * var17 + var18 * var18);
                  if (!(var23 > var16) && !II1Il11l111II11IIl(var0, var17, var18, var23)) {
                     float var24 = (1.0F - smoothstep(var16 - 3.0F, var16, var23)) * Math.min(1.0F, var23 / 1.5F);
                     if (!(var24 <= 0.02F)) {
                        long var25 = lllI1l1lllIl1l1(var19, var20) ^ 93L;
                        int var27 = var13 > 0.6F ? 2 : 1;

                        for (int var28 = 0; var28 < var27; var28++) {
                           float var29 = 0.9F + 0.7F * JumpCircleRenderer.II1Il11l111II11IIl(var25, var28, 1);
                           float var30 = (float)mod(var4 + JumpCircleRenderer.II1Il11l111II11IIl(var25, var28, 2) * var29, var29);
                           if (!(var30 > 0.42F)) {
                              float var31 = var30 / 0.42F;
                              float var32 = 0.06F + 0.2F * (float)Math.sqrt(var31);
                              int var33 = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var2.ajr, var13 * var24 * (1.0F - var31) * 0.55F);
                              if (var33 >>> 24 != 0) {
                                 double var34 = var19 + JumpCircleRenderer.II1Il11l111II11IIl(var25, var28, 3);
                                 double var36 = var20 + JumpCircleRenderer.II1Il11l111II11IIl(var25, var28, 4);
                                 if (!II1Il11l111II11IIl(var0, var34, var21 + 0.02, var36, var32 * 1.42F)) {
                                    var0.II1Il11l111II11IIl(var34, var21 + 0.02, var36, 1.0, 0.0, var32, var32, 0.0F, 0.0F, 1.0F, 1.0F, var33);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         var0.MojangApi(adn);
      }
   }

   private static void II1Il11l111II11IIl(
      JumpCircleRenderer var0,
      II1IIll1IlI1llII1lIlI1I1 var1,
      l1111IIIII1l var2,
      float var3,
      double var4,
      double var6,
      double var8,
      double var10,
      float var12,
      float var13,
      float var14,
      int var15,
      float var16
   ) {
      if (var2.ajm != 0) {
         float var17 = var2.ajn * var3;
         if (!(var17 <= 0.01F)) {
            boolean var18 = var2.ajm == 2;
            var0.llllII1lIII1I1ll1lIIIl(0.0F);
            float var19 = 2.0F * lII1lllIlllIllII.lIllII1llIlIIlll() / Math.max(1, MinecraftClient.getInstance().getWindow().getFramebufferHeight());
            int var20 = (int)Math.floor(var6);
            int var21 = (int)Math.floor(var10);
            float var22 = (var18 ? 3.2F : 3.2F) * var17;
            float var23 = (var18 ? 1.5F : 9.5F) * Math.max(0.05F, var2.ajo);
            float var24 = (float)I1lllII11Il(var4);
            float var25 = var2.ajp * var24;
            float var26 = var2.ajq * var24;
            float var27 = (float)Math.sqrt(var25 * var25 + var26 * var26);
            IIlIlll11I1III1IIlIl111111ll(var4, var18 ? 48.0 : 8.0);
            var0.MojangApi(var18 ? ado : adn);
            if (var18) {
               IllI1l1l1(var0);
            }

            float var28 = var18 ? IllllI1lIIIIl1I1lll111(var2.ajl) : 1.0F;
            float var29 = var18 ? var13 * 1.6F : var13 * 1.8F;
            float var30 = var18 ? var14 : var14 * 1.35F;
            float var31 = var29 + var30;
            double var32 = var8 - var30;
            double var34 = var8 + var29;
            float var36 = var18 ? 1.1F : 1.6F;
            float var37 = var31 / var12;
            int var38 = Math.min(var15, var1.llI1lIllIl1Il1l1I1lIIl1Il());
            int var39 = var38 * var38;

            for (int var40 = -var38; var40 <= var38; var40++) {
               for (int var41 = -var38; var41 <= var38; var41++) {
                  int var42 = var40 * var40 + var41 * var41;
                  if (var42 <= var39) {
                     int var43 = var20 + var40;
                     int var44 = var21 + var41;
                     double var45 = var43 + 0.5 - var6;
                     double var47 = var44 + 0.5 - var10;
                     float var49 = (float)Math.sqrt(var45 * var45 + var47 * var47);
                     if (!II1Il11l111II11IIl(var0, var45, var47, var49)) {
                        double var50 = var1.ll1l1II1ll1lI1Il(var43, var44);
                        if (var50 != Double.NEGATIVE_INFINITY && !(var50 > var34)) {
                           float var52 = Math.min(1.0F, var49 / var36);
                           float var53 = 1.0F - smoothstep(var38 - 4.0F, var38, var49);
                           float var54 = var52 * var53;
                           if (!(var54 <= 0.02F)) {
                              long var55 = lllI1l1lllIl1l1(var43, var44);
                              float var57 = var22 * var37 / (1.0F + var49 / var16);
                              int var58 = (int)var57;
                              if (JumpCircleRenderer.II1Il11l111II11IIl(var55, 0, 7) < var57 - var58) {
                                 var58++;
                              }

                              float var59 = var18 ? ll1lII1l1I1IlIl1II1(var1.ll1lI11I11l1Il1II(var43, var44), var2.ajl) : 0.0F;

                              for (int var60 = 0; var60 < var58; var60++) {
                                 if (var18) {
                                    II1Il11l111II11IIl(
                                       var0,
                                       var2,
                                       var55,
                                       var60,
                                       var50,
                                       var4,
                                       var23,
                                       var3 * var54,
                                       var43,
                                       var44,
                                       var25,
                                       var26,
                                       var27,
                                       var31,
                                       var32,
                                       var34,
                                       var28,
                                       var59
                                    );
                                 } else {
                                    II1Il11l111II11IIl(
                                       var0,
                                       var2,
                                       var55,
                                       var60,
                                       var50,
                                       var4,
                                       var23,
                                       var3 * var54,
                                       var43,
                                       var44,
                                       var25,
                                       var26,
                                       var31,
                                       var32,
                                       var34,
                                       var19,
                                       var49
                                    );
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            if (!var18) {
               II1Il11l111II11IIl(var0, var1, var2, var3, var4, var6, var8, var10, var15);
            }
         }
      }
   }

   private static void II1Il11l111II11IIl(
      JumpCircleRenderer var0,
      l1111IIIII1l var1,
      long var2,
      int var4,
      double var5,
      double var7,
      float var9,
      float var10,
      int var11,
      int var12,
      float var13,
      float var14,
      float var15,
      float var16,
      double var17,
      double var19,
      float var21,
      float var22
   ) {
      float var23 = JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 0);
      float var24 = JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 1);
      float var25 = JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 2);
      boolean var26 = JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 9) < 0.34F;
      float var27 = JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 5);
      float var28 = var27 * var27;
      float var29 = var26 ? var9 * (2.1F + 0.7F * var28) : var9 * (1.25F - 0.5F * var28);
      double var30 = mod(var7 * var29 + var25 * var16, var16);
      double var32 = II1Il11l111II11IIl(-var30, var16, var17);
      if (!(var32 > var19)) {
         double var34 = Math.max(0.0, var32 - var5);
         float var36 = var26 ? 0.0F : (0.55F + 0.45F * var28) * 0.22F;
         var32 += Math.sin(var7 * 0.83 + var25 * 6.283F) * var36;
         double var37 = var32 - var5;
         if (!(var37 < 0.0)) {
            float var39 = var26 ? 0.032F + 0.046F * var28 : 0.085F + 0.17F * var28;
            float var40 = (0.2F + 0.5F * var15) * (0.55F + 0.75F * var28) * (var26 ? 0.35F : 1.0F);
            double var41 = 0.55 * var29 * l1II1IlIlIlIlI11I1(var34 / var29);
            double var43 = var11 + var23 - var1.ajp * var41;
            double var45 = var12 + var24 - var1.ajq * var41;
            float var47 = smoothstep(0.16F, 0.3F, var15);
            float var48 = var40 * 1.3F + var39 * 1.42F;
            if (var47 > 0.0F) {
               var48 += 1.1F;
            }

            if (!II1Il11l111II11IIl(var0, var43, var32, var45, var48)) {
               double var49 = var25 * 6.283F + var7 * (0.55F + 0.45F * JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 4));
               double var51 = var43 + Math.sin(var49) * var40;
               double var53 = var45 + Math.cos(var49 * 0.73F) * var40 * 0.8;
               double var55 = var25 * 6.283F + var7 * (1.1F + 2.3F * JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 10));
               float var57 = var26 ? 1.0F : (float)Math.abs(Math.sin(var55));
               float var58 = var26 ? 1.0F : 0.58F + 0.42F * var57;
               float var59 = Math.min(1.0F, (float)var37 / 0.35F);
               float var60 = Math.min(1.0F, (float)(var19 - var32) / 2.5F);
               float var61 = var10
                  * var59
                  * var60
                  * var58
                  * (var26 ? 0.62F + 0.28F * var28 : 0.74F + 0.26F * JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 6));
               int var62 = lIIl11l111lIIl1ll(var1.ajr, var21, var22);
               int var63 = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var62, var61);
               int var64 = var26 ? 3 : (int)(JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 13) * 3.0F) % 3;
               float var65 = var64 % 2 * 0.5F;
               float var66 = var64 / 2 * 0.5F;
               double var67;
               double var69;
               double var71;
               if (var26) {
                  double var73 = Math.sin(var49 * 0.6) * 0.45;
                  var67 = -var13 * 0.3 + var73;
                  var69 = 1.0;
                  var71 = -var14 * 0.3 + var73 * 0.6;
               } else {
                  double var80 = var55 * 0.53;
                  double var75 = Math.cos(var80);
                  double var77 = Math.sin(var80);
                  var67 = aec * var75 + aea * var77;
                  var69 = aed * var75;
                  var71 = aee * var75 + aeb * var77;
               }

               var0.II1Il11l111II11IIl(var51, var32, var53, var67, var69, var71, var39, var39 * var58, var65, var66, var65 + 0.5F, var66 + 0.5F, var63);
               if (!(var47 <= 0.0F) && !(JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 8) > 0.3F * var47)) {
                  float var81 = (0.3F + 0.45F * JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 7)) * (0.6F + 0.8F * var47);
                  double var74 = var13 / Math.max(var15, 1.0E-4F);
                  double var76 = var14 / Math.max(var15, 1.0E-4F);
                  var0.II1Il11l111II11IIl(
                     var51,
                     var32,
                     var53,
                     var51 + var74 * var81,
                     var32 + var81 * 0.08,
                     var53 + var76 * var81,
                     l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var62, var61 * 0.35F * var47)
                  );
               }
            }
         }
      }
   }

   public static double II1IIIII1ll1IIIl1lI1l1IIlI1I(double var0) {
      return I1lllII11Il(var0);
   }

   private static void II1Il11l111II11IIl(
      JumpCircleRenderer var0,
      l1111IIIII1l var1,
      long var2,
      int var4,
      double var5,
      double var7,
      float var9,
      float var10,
      int var11,
      int var12,
      float var13,
      float var14,
      float var15,
      double var16,
      double var18,
      float var20,
      float var21
   ) {
      float var22 = JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 0);
      float var23 = JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 1);
      float var24 = JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 2);
      float var25 = JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 4);
      float var26 = var9 * (0.8F + 0.45F * var25);
      double var27 = mod(var7 * var26 + var24 * var15, var15);
      double var29 = II1Il11l111II11IIl(-var27, var15, var16);
      if (!(var29 > var18)) {
         double var31 = var29 - var5;
         if (!(var31 < 0.0)) {
            float var33 = var26 * 0.075F * (0.62F + 0.76F * JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 11));
            float var34 = var33 * 0.5F;
            float var35 = Math.max(0.014F + 0.016F * var25, var20 * var21 * 1.4F);
            float var36 = 0.05F + 0.04F * JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 6);
            double var37 = 0.55 * var26 * l1II1IlIlIlIlI11I1(var31 / var26);
            double var39 = var11 + var22 - var1.ajp * var37;
            double var41 = var12 + var23 - var1.ajq * var37;
            if (!II1Il11l111II11IIl(var0, var39, var29, var41, var36 * 1.17F + var33 + var35)) {
               double var43 = Math.sin(var29 * 1.7 + var24 * 6.283) * var36;
               double var45 = var39 + var43;
               double var47 = var41 + var43 * 0.6;
               float var49 = Math.min(1.0F, (float)var31 / 0.45F);
               float var50 = Math.min(1.0F, (float)(var18 - var29) / 2.5F);
               float var51 = Math.min(1.0F, var21 / 3.2F);
               float var52 = var10 * var49 * var50 * var51 * (0.36F + 0.48F * var25 * var25);
               int var53 = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var1.ajr, var52);
               float var54 = (JumpCircleRenderer.II1Il11l111II11IIl(var2, var4, 12) - 0.5F) * 0.11F;
               double var55 = -var13 * 0.55 + var54;
               double var57 = -var14 * 0.55 + var54 * 0.6;
               double var59 = Math.sqrt(var55 * var55 + 1.0 + var57 * var57);
               var0.II1Il11l111II11IIl(
                  var45 + var55 / var59 * var34,
                  var29 + var34 / var59,
                  var47 + var57 / var59 * var34,
                  var55,
                  1.0,
                  var57,
                  var34,
                  var35,
                  0.0F,
                  0.0F,
                  1.0F,
                  1.0F,
                  var53
               );
            }
         }
      }
   }

   private static double mod(double var0, double var2) {
      double var4 = var0 - Math.floor(var0 / var2) * var2;
      if (var4 >= var2) {
         var4 -= var2;
      } else if (var4 < 0.0) {
         var4 += var2;
      }

      return var4;
   }

   private static double l1II1IlIlIlIlI11I1(double var0) {
      if (!(var0 > 0.0)) {
         return 0.0;
      }

      double var2 = var0 / 0.03125;
      int var4 = (int)var2;
      if (var4 >= adY - 1) {
         return IIlIlIl11II1I(adZ + var0) - IIlIlIl11II1I(adZ);
      }

      float var5 = adX[var4];
      return var5 + (adX[var4 + 1] - var5) * (var2 - var4);
   }

   private IlI1IllI111lllllIIlllIll() {
   }

   private static void IIlIlll11I1III1IIlIl111111ll(double var0, double var2) {
      int var4 = (int)Math.ceil(var2 / 0.03125) + 2;
      if (adX.length < var4) {
         adX = new float[var4];
      }

      double var5 = IIlIlIl11II1I(var0);

      for (int var7 = 0; var7 < var4; var7++) {
         adX[var7] = (float)(IIlIlIl11II1I(var0 + var7 * 0.03125) - var5);
      }

      adY = var4;
      adZ = var0;
   }

   private static float ll1lII1l1I1IlIl1II1(float var0, float var1) {
      float var2 = var0 * var0;
      return var2 * (1.0F - Math.clamp(var1, 0.0F, 1.0F) * 0.85F);
   }

   private static float IllllI1lIIIIl1I1lll111(float var0) {
      float var1 = (float)Math.sqrt(Math.clamp(var0, 0.0F, 1.0F));
      return Math.max(0.16F, var1) / Math.max(0.88F, var1);
   }

   static double I1lllII11Il(double var0) {
      return 0.72 + 0.28 * Math.sin(var0 * 0.53) + 0.18 * Math.sin(var0 * 1.31 + 2.1);
   }

   private static double II1Il11l111II11IIl(double var0, float var2, double var3) {
      return var3 + mod(var0 - var3, var2);
   }

   private static boolean II1Il11l111II11IIl(JumpCircleRenderer var0, double var1, double var3, float var5) {
      return var5 < 3.0F ? false : var1 * var0.l1ll1ll1l11lI() + var3 * var0.ll1Il1l11Il1IIllll1l11IIlII() < -0.25 * var5;
   }

   private static int lIIl11l111lIIl1ll(int var0, float var1, float var2) {
      if (var1 >= 0.999F && var2 <= 0.001F) {
         return var0;
      }

      float var3 = (var0 >> 16 & 0xFF) / 255.0F;
      float var4 = (var0 >> 8 & 0xFF) / 255.0F;
      float var5 = (var0 & 0xFF) / 255.0F;
      var3 = var3 * var1 + 1.0F * var2;
      var4 = var4 * var1 + 0.74F * var2;
      var5 = var5 * var1 + 0.46F * var2;
      return var0 & 0xFF000000
         | Math.clamp((int)(var3 * 255.0F + 0.5F), 0, 255) << 16
         | Math.clamp((int)(var4 * 255.0F + 0.5F), 0, 255) << 8
         | Math.clamp((int)(var5 * 255.0F + 0.5F), 0, 255);
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / Math.max(var1 - var0, 1.0E-4F), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }
}
