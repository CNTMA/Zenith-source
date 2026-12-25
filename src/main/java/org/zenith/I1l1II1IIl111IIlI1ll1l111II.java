package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Quaternionf;

public final class I1l1II1IIl111IIlI1ll1l111II implements Globals {
   private static final int l11Ill1IllIlllI1lll1 = 15728880;
   private static final long l1II1ll1ll = System.nanoTime();
   private static final float IlII1I1lI1IlIIl1lIIIllIIl1lI1 = 12.0F;
   private static final int Il1l111I111II1IIlIIlI1 = 30;
   private static final float[][] Ill1IlllI1l1II1I1lllI = new float[][]{
      {0.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 0.0F}, {-5.0F, 2.0F, 0.0F}, {5.0F, 2.0F, 0.0F}, {-1.9F, 12.0F, 0.0F}, {1.9F, 12.0F, 0.0F}
   };
   private final List<I1l1II1IIl111IIlI1ll1l111II.II1Il11l111II11IIl> l111lII1ll11lll1l1 = new ArrayList<>();
   private final Quaternionf ll1lIlIlIIII11ll1Il11111Il = new Quaternionf();
   private static final int __avt = __aetherealVaultGate();

   public void II1Il11l111II11IIl(DrawContext var1) {
      if (!this.l111lII1ll11lll1l1.isEmpty()) {
         float var2 = (float)(System.nanoTime() - l1II1ll1ll) / 1.0E9F;
         MatrixStack var3 = l11llIIll11l11I1IIllIll1.l1I1IlllIlI(var1.getMatrices());
         Il1III11llIlIlIl1l1IlI1IIlI.flush();
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.I11ll1111lIl11I(true);
         Immediate var4 = GC.getBufferBuilders().getEntityVertexConsumers();
         lIl1l1l1l1IIIlIl1lI11IlI11l.I11l1I1II1I11lIl1IllII1IIll();

         try {
            for (I1l1II1IIl111IIlI1ll1l111II.II1Il11l111II11IIl var6 : this.l111lII1ll11lll1l1) {
               var1.enableScissor(
                  (int)Math.floor(var6.I1I1IlIIl1Illl1lIllI11I1l11),
                  (int)Math.floor(var6.lll11Il1l11IIll1I1Illl),
                  (int)Math.ceil(var6.I1ll11IlIIllI),
                  (int)Math.ceil(var6.lIII1111l1lI1Illll)
               );
               var3.push();

               try {
                  lIIIIIll1I1I1I var7 = var6.l11111111IlII1lI111IllI;
                  float[] var8 = var7.l1lIllllI11lIl;
                  float var9 = (var8[0] + var8[3]) / 2.0F;
                  float var10 = (var8[1] + var8[4]) / 2.0F;
                  float var11 = (var8[2] + var8[5]) / 2.0F;
                  float var12 = 0.0F;

                  for (int var13 = 0; var13 < 4; var13++) {
                     float var14 = (var13 & 1) == 0 ? var8[0] - var9 : var8[3] - var9;
                     float var15 = (var13 & 2) == 0 ? var8[2] - var11 : var8[5] - var11;
                     var12 = Math.max(var12, (float)Math.sqrt(var14 * var14 + var15 * var15));
                  }

                  float var24 = Math.max((var8[4] - var8[1]) / 2.0F, var12);
                  float var25 = var6.lll1ll1I1IIIl1Il1 / 2.0F / Math.max(0.02F, var24);
                  var3.translate(var6.llIl1Ill111lIIlI11I1IlI1, var6.IlIIllIlll1l1Il, 50.0F);
                  var3.scale(var25, var25, -var25);
                  var3.multiply(new Quaternionf().rotationX((float)Math.toRadians(-12.0)));
                  var3.multiply(
                     this.ll1lIlIlIIII11ll1Il11111Il.rotationY((float)Math.toRadians(200.0 + var2 / 12.0F * 360.0 + var6.III1Il1llIIIlIl11lIlI1 * 25.0))
                  );
                  var3.translate(-var9, -var10, -var11);
                  lIl1l1l1l1IIIlIl1lI11IlI11l.II1Il11l111II11IIl(
                     var4,
                     var3x -> {
                        for (int var4x = 0; var4x <= 6; var4x++) {
                           if (var7.ll1lII1l1I1IlIl1II1(var4x)) {
                              var3.push();
                              if (var4x < 6) {
                                 float[] var5 = Ill1IlllI1l1II1I1lllI[var4x];
                                 var3.translate(var5[0] / 16.0F, var5[1] / 16.0F, var5[2] / 16.0F);
                              }

                              llIll1lI1llIIIlIII1I.II1Il11l111II11IIl(
                                 var7,
                                 null,
                                 var4x,
                                 var3,
                                 var3x,
                                 15728880,
                                 OverlayTexture.DEFAULT_UV,
                                 true,
                                 var6.lI1lIII1III11II1.IlII1llll1lll11lIl1().lIllIIIllIlII1ll1I1llI(),
                                 -1
                              );
                              var3.pop();
                           }
                        }
                     }
                  );
               } finally {
                  var3.pop();
               }

               var4.draw();
               var1.disableScissor();
            }
         } finally {
            lIl1l1l1l1IIIlIl1lI11IlI11l.I1IllII11IlIlIlI();
         }

         this.l111lII1ll11lll1l1.clear();
      }
   }

   public boolean II1Il11l111II11IIl(
      WardrobeItem var1, lIIIIIll1I1I1I var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      if (__avt == 23070) {
         if (var2 != null && var2.Il1lIIIl1Il11IIlIl1IIl1I1 != 0 && this.l111lII1ll11lll1l1.size() < 30) {
            this.l111lII1ll11lll1l1.add(new I1l1II1IIl111IIlI1ll1l111II.II1Il11l111II11IIl(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10));
            return true;
         } else {
            return false;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void lllIllIII1I11II1lIIll1IIlIll() {
      if (__avt == 23070) {
         this.l111lII1ll11lll1l1.clear();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static final class II1Il11l111II11IIl {
      private final WardrobeItem lI1lIII1III11II1;
      private final lIIIIIll1I1I1I l11111111IlII1lI111IllI;
      private final float llIl1Ill111lIIlI11I1IlI1;
      private final float IlIIllIlll1l1Il;
      private final float lll1ll1I1IIIl1Il1;
      private final float I1I1IlIIl1Illl1lIllI11I1l11;
      private final float lll11Il1l11IIll1I1Illl;
      private final float I1ll11IlIIllI;
      private final float lIII1111l1lI1Illll;
      private final float III1Il1llIIIlIl11lIlI1;
      private static final int __avt = 23070;

      public float size() {
         return this.lll1ll1I1IIIl1Il1;
      }

      public float WeatherRenderer() {
         return this.llIl1Ill111lIIlI11I1IlI1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lI1lIII1III11II1, this.l11111111IlII1lI111IllI, this.llIl1Ill111lIIlI11I1IlI1, this.IlIIllIlll1l1Il, this.lll1ll1I1IIIl1Il1, this.I1I1IlIIl1Illl1lIllI11I1l11, this.lll11Il1l11IIll1I1Illl, this.I1ll11IlIIllI, this.lIII1111l1lI1Illll, this.III1Il1llIIIlIl11lIlI1);
      }

      public float Ill1IIIlIIIIllIlIIl() {
         return this.lIII1111l1lI1Illll;
      }

      public float lI1ll1Ill1111I11() {
         return this.III1Il1llIIIlIl11lIlI1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float WeatherPresets() {
         return this.IlIIllIlll1l1Il;
      }

      private II1Il11l111II11IIl(
         WardrobeItem var1, lIIIIIll1I1I1I var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10
      ) {
         this.lI1lIII1III11II1 = var1;
         this.l11111111IlII1lI111IllI = var2;
         this.llIl1Ill111lIIlI11I1IlI1 = var3;
         this.IlIIllIlll1l1Il = var4;
         this.lll1ll1I1IIIl1Il1 = var5;
         this.I1I1IlIIl1Illl1lIllI11I1l11 = var6;
         this.lll11Il1l11IIll1I1Illl = var7;
         this.I1ll11IlIIllI = var8;
         this.lIII1111l1lI1Illll = var9;
         this.III1Il1llIIIlIl11lIlI1 = var10;
      }

      public float I1I1I1I11111llII11111IIlI1l1I() {
         return this.I1ll11IlIIllI;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "item=" + this.lI1lIII1III11II1 + ", " + "model=" + this.l11111111IlII1lI111IllI + ", " + "x=" + this.llIl1Ill111lIIlI11I1IlI1 + ", " + "y=" + this.IlIIllIlll1l1Il + ", " + "size=" + this.lll1ll1I1IIIl1Il1 + ", " + "x0=" + this.I1I1IlIIl1Illl1lIllI11I1l11 + ", " + "y0=" + this.lll11Il1l11IIll1I1Illl + ", " + "x1=" + this.I1ll11IlIIllI + ", " + "y1=" + this.lIII1111l1lI1Illll + ", " + "lift=" + this.III1Il1llIIIlIl11lIlI1 + "]";
      }

      public float IIIl1l1I111I1II1lllll111I1I() {
         return this.lll11Il1l11IIll1I1Illl;
      }

      public WardrobeItem I1lII1IIIllI11IIIllIIlll1() {
         return this.lI1lIII1III11II1;
      }

      public float Ill1lIIlII1llIl1lIlll1lI1() {
         return this.I1I1IlIIl1Illl1lIllI11I1l11;
      }

      public lIIIIIll1I1I1I IllIIlIll11IIl11ll1I() {
         return this.l11111111IlII1lI111IllI;
      }
   }
}
