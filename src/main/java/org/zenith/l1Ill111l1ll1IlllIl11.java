package org.zenith;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.particle.ParticleEffect;
import org.zenith.client.screens.builder.PlayerPreview3D;

public final class l1Ill111l1ll1IlllIl11 extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> implements Globals {
   private static final int I1IlIlI1I1II1I1lI1I1l11l11Il1I = -1;
   private static final Map<String, String> Il11l111lII1l = new HashMap<>();
   private static final Map<String, Object> lIlIIlI1111lIII = new HashMap<>();
   private static final Object l1ll1lII1lI1I1 = new Object();
   private static final int __avt = __aetherealVaultGate();

   public void II1Il11l111II11IIl(MatrixStack var1, OrderedRenderCommandQueue var2, int var3, PlayerEntityRenderState var4, float var5, float var6) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      WardrobeManager var7 = WardrobeManager.l1llI1II111();
      if (var7 != null && !var4.invisible) {
         List var8 = l1IIl11lI(var4);
         if (!var8.isEmpty()) {
            PlayerEntityModel var9 = (PlayerEntityModel)this.getContextModel();
            int var10 = LivingEntityRenderer.getOverlay(var4, 0.0F);
            WardrobeItem var11 = var7.II1Il11l111II11IIl(var8, WardrobeSlot.I1l111llll);
            II111I1llI1l1 var12 = var11 == null ? var7.CaptchaLogger(var8) : null;
            l1111l1llIlllllllIllI1I.l1I1IlllIlI var13 = null;
            long var14 = System.nanoTime();

            for (WardrobeItem var17 : var8) {
               if (var17.I1I11lIIlIlII() != lI1lIl1I111II1l1II.I11Il1l11l11lII
                  && !var17.I11I1I1l1().I11Ill1lI1lllIllllIll1Il11Il()
                  && (var11 == null || var17 == var11 || var17.I1I11lIIlIlII() == lI1lIl1I111II1l1II.lI1Il1l1Ill1l11)) {
                  lIIIIIll1I1I1I var18 = var7.lll11lI1I1I().lIIl11l111lIIl1ll(var17);
                  if (var18 != null) {
                     I1l1I11I1111l11IIl1II.II1Il11l111II11IIl var19 = I1l1I11I1111l11IIl1II.II1Il11l111II11IIl(var4.id, var17, var7.IIl1lI1111I1lIIll());
                     float var20 = var19.lllI1l1lllIl1l1(var14);
                     float[] var21 = II1Il11l111II11IIl(var18, var19, var4, var9, var20);
                     if (var17 == var11 && !var19.l1l1IlII1lI11IIlII1llIIl1I1l.II1I1l1IlIIII1I111I1II()) {
                        var19.l1IIIIlII1111IIIIllllI1IIlII.II1Il11l111II11IIl(var18);
                     }

                     boolean var22 = var4.squaredDistanceToCamera < var18.l1Il1I1l11llIII1111 * var18.l1Il1I1l11llIII1111;
                     boolean var23 = var17.IlII1llll1lll11lIl1().lIllIIIllIlII1ll1I1llI();
                     float[] var24 = null;

                     for (int var25 = 0; var25 < 6; var25++) {
                        if (var18.ll1lII1l1I1IlIl1II1(var25)) {
                           if (var24 == null && var21 != null) {
                              var24 = (float[])var21.clone();
                           }

                           ModelPart var26 = l111lIIIIIll11lI1l1lI1llIII.II1Il11l111II11IIl(var9, var25);
                           var1.push();

                           try {
                              var9.getRootPart().applyTransform(var1);
                              var26.applyTransform(var1);
                              if (var17 != var11) {
                                 if (var13 == null) {
                                    var13 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(var4, var7, var8, var11);
                                 }

                                 var13.II1Il11l111II11IIl(var1, var17, var25);
                              }

                              llIll1lI1llIIIlIII1I.l1I1IlllIlI(var18, var24, var25, var1, var2, var3, var10, var22, var23, -1);
                           } finally {
                              var1.pop();
                           }
                        }
                     }

                     l111lIIIIIll11lI1l1lI1llIII.II1Il11l111II11IIl(
                        var18,
                        var19,
                        var4,
                        var9,
                        var21,
                        var20,
                        var19.ll1III1I1l1III1IIlllI111l1lIlI.llI1111lI1l1IIlllII1I11l1II,
                        var19.ll1III1I1l1III1IIlllI111l1lIlI.Il1llll1llIl,
                        var12,
                        var18.Ill1lllIl1I
                     );
                  }
               }
            }

            if (var12 != null) {
               I1l1I11I1111l11IIl1II.II1Il11l111II11IIl var30 = I1l1I11I1111l11IIl1II.II1Il11l111II11IIl(var4.id, l1I1IlllIlI(var12), var7.IIl1lI1111I1lIIll());
               l111lIIIIIll11lI1l1lI1llIII.II1Il11l111II11IIl(var12, var4, var30, var30.lllI1l1lllIl1l1(var14), IllI1l1l1(var12));
            }
         }
      }
   }

   public static WardrobeItem I1lIIII1III1lIlIl1l(PlayerEntityRenderState var0) {
      WardrobeManager var1 = WardrobeManager.l1llI1II111();
      return var1 == null ? null : var1.II1Il11l111II11IIl(l1IIl11lI(var0), WardrobeSlot.I1l111llll);
   }

   public static void MojangApi(PlayerEntityRenderState var0) {
      ((llII1lI1I1l)var0).zenith$setWardrobeLoadout(null);
      WardrobeManager var1 = WardrobeManager.l1llI1II111();
      if (var1 != null) {
         List var2 = l1IIl11lI(var0);
         ((llII1lI1I1l)var0).zenith$setWardrobeLoadout(var2);
         if (!var2.isEmpty()) {
            if (var1.II1Il11l111II11IIl(var2, WardrobeSlot.I1l111llll) != null) {
               var0.capeVisible = false;
            } else {
               for (WardrobeItem var4 : var2) {
                  if (var4.I1I11lIIlIlII() == lI1lIl1I111II1l1II.I1l11IlIl1Ill11111I
                     || var4.I1I11lIIlIlII() == lI1lIl1I111II1l1II.Illl11IIIllI1111l1lII
                     || var4.I1I11lIIlIlII() == lI1lIl1I111II1l1II.lI1Il1l1Ill1l11) {
                     lIIIIIll1I1I1I var5 = var1.lll11lI1I1I().lIIl11l111lIIl1ll(var4);
                     if (var5 != null) {
                        int var6 = var5.IlIl1lIl11Il1II1lI1ll1;
                        if ((var6 & 1) != 0) {
                           var0.hatVisible = false;
                        }

                        if ((var6 & 2) != 0) {
                           var0.jacketVisible = false;
                        }

                        if ((var6 & 4) != 0) {
                           var0.leftSleeveVisible = false;
                           var0.rightSleeveVisible = false;
                        }

                        if ((var6 & 8) != 0) {
                           var0.leftPantsLegVisible = false;
                           var0.rightPantsLegVisible = false;
                        }

                        if ((var6 & 16) != 0
                           || var4.I11I1I1l1() == WardrobeSlot.IlIl111lll1IIIIlll1llll
                           || var4.I11I1I1l1() == WardrobeSlot.l1I11IlIl1l11llII1II11ll11) {
                           var0.capeVisible = false;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static boolean lIIl11l111lIIl1ll(PlayerEntityRenderState var0) {
      return GC.player != null && var0.id == GC.player.getId();
   }

   private static boolean l1lll11l1l(PlayerEntityRenderState var0) {
      if (var0.isGliding) {
         return true;
      } else if (GC.world != null && !PlayerPreview3D.isRendering()) {
         Entity var1 = GC.world.getEntityById(var0.id);
         return var1 != null && !var1.isOnGround() && !var1.hasVehicle() && !var1.isTouchingWater();
      } else {
         return false;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static String l1I1IlllIlI(II111I1llI1l1 var0) {
      if (__avt == 23070) {
         return Il11l111lII1l.computeIfAbsent(var0.RotationManager(), var0x -> "set:" + var0x);
      } else {
         throw new IllegalStateException();
      }
   }

   public static List<WardrobeItem> l1IIl11lI(PlayerEntityRenderState var0) {
      List var1 = ((llII1lI1I1l)var0).zenith$wardrobeLoadout();
      if (var1 != null) {
         return var1;
      }

      WardrobeManager var2 = WardrobeManager.l1llI1II111();
      if (var2 == null) {
         return List.of();
      }

      boolean var3 = lIIl11l111lIIl1ll(var0);
      return (var3 ? var2.showSelf.isEnabled() : var2.showOthers.isEnabled())
         ? List.copyOf(var2.MojangApi(llII1lI1I1l.II1Il11l111II11IIl(var0), var3))
         : List.of();
   }

   private static float[] II1Il11l111II11IIl(
      lIIIIIll1I1I1I var0, I1l1I11I1111l11IIl1II.II1Il11l111II11IIl var1, PlayerEntityRenderState var2, PlayerEntityModel var3, float var4
   ) {
      Il11I1III1l var5 = var1.ll1III1I1l1III1IIlllI111l1lIlI;
      var5.II111l1lllllI1IlI1II11I111lI = var2.field_53536;
      var5.l11I1l1lIII = var2.field_53537;
      var5.llI1ll111l1I11IllI = var2.field_53538;
      var5.II1I1I1I1II1I = var3.leftLeg.pitch;
      var5.ll11III1l1lI1111IlIl11 = var3.rightLeg.pitch;
      var5.I1l1II111II1lIIll1lIIlII = var2.limbSwingAmplitude;
      var5.l1lll1Ill1I1IlllIIIIIIIII = var4;
      var5.lll1lIl11l = var2.isInSneakingPose;
      var5.llI1111lI1l1IIlllII1I11l1II = var2.limbSwingAmplitude > 0.15F;
      var5.Il1llll1llIl = l1lll11l1l(var2);
      float var6 = var2.bodyYaw;
      if (!Float.isNaN(var1.I1II1lIl1I1Il1) && !(var4 <= 0.0F)) {
         float var7 = var6 - var1.I1II1lIl1I1Il1;

         while (var7 > 180.0F) {
            var7 -= 360.0F;
         }

         while (var7 < -180.0F) {
            var7 += 360.0F;
         }

         var5.llllI1ll111I1l1lI1Ill11 = var7 / var4;
      } else {
         var5.llllI1ll111I1l1lI1Ill11 = 0.0F;
      }

      var1.I1II1lIl1I1Il1 = var6;
      float var9 = var2.age / 20.0F;
      String var8 = var2.isGliding
         ? "glide"
         : (
            var5.Il1llll1llIl
               ? "fly"
               : (var2.isInSneakingPose ? "sneak" : (var2.limbSwingAmplitude > 0.6F ? "run" : (var5.llI1111lI1l1IIlllII1I11l1II ? "walk" : "idle")))
         );
      var1.l1l1IlII1lI11IIlII1llIIl1I1l.II1Il11l111II11IIl(var0, var8, var9);
      var1.l1l1IlII1lI11IIlII1llIIl1I1l
         .IIIl1lIl1I1111llIlI1IIlIlI(!var8.equals("walk") && !var8.equals("run") ? 1.0F : 0.6F + Math.min(1.2F, var2.limbSwingAmplitude));
      return var1.l1IIIIlII1111IIIIllllI1IIlII.II1Il11l111II11IIl(var0, var1.l1l1IlII1lI11IIlII1llIIl1I1l, var9, var5);
   }

   private static ParticleEffect IllI1l1l1(II111I1llI1l1 var0) {
      String var1 = var0.IIlIllII11IIlI1I1IIIlII1();
      if (var1 == null) {
         return null;
      }

      Object var2 = lIlIIlI1111lIII.computeIfAbsent(var1, var0x -> {
         ParticleEffect var1x = IIllIl1Il11Il11lIII1IlllI.I1I11llIlIIl1I1Illl1l1llI(var0x);
         return var1x == null ? l1ll1lII1lI1I1 : var1x;
      });
      return var2 == l1ll1lII1lI1I1 ? null : (ParticleEffect)var2;
   }

   public l1Ill111l1ll1IlllIl11(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> var1) {
      super(var1);
   }
}
