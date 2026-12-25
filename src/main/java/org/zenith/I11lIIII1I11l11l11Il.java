package org.zenith;

import java.lang.runtime.ObjectMethods;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class I11lIIII1I11l11l11Il {
   public static final Identifier oU = org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("textures/cigarette/atlas.png");
   public static final float oV = 0.115F;
   public static final float oW = 0.165F;
   public static final float oX = 0.05F;
   public static final float oY = 0.04F;
   public static final float oZ = 0.0078F;
   public static final float pa = 0.034F;
   public static final float pb = 0.118F;
   public static final float pd = 0.006F;
   public static final float pe = 0.05F;
   public static final float pf = 0.058F;
   public static final float pg = 0.022F;
   public static final float ph = 0.026F;
   public static final float pj = 0.107999995F;
   private static final int pk = -1;
   private static final I11lIIII1I11l11l11Il.II1Il11l111II11IIl pl = l1I1IlllIlI(0, 32, 16, 8);
   private static final I11lIIII1I11l11l11Il.II1Il11l111II11IIl pm = l1I1IlllIlI(16, 32, 8, 8);
   private static final I11lIIII1I11l11l11Il.II1Il11l111II11IIl pn = l1I1IlllIlI(24, 32, 8, 8);
   private static final I11lIIII1I11l11l11Il.II1Il11l111II11IIl po = l1I1IlllIlI(32, 32, 8, 8);
   private static final I11lIIII1I11l11l11Il.II1Il11l111II11IIl pp = l1I1IlllIlI(40, 32, 8, 8);
   private static final I11lIIII1I11l11l11Il.II1Il11l111II11IIl pq = l1I1IlllIlI(48, 32, 8, 8);
   private static final I11lIIII1I11l11l11Il.II1Il11l111II11IIl pr = l1I1IlllIlI(56, 32, 8, 8);
   private static final I11lIIII1I11l11l11Il.II1Il11l111II11IIl pt = l1I1IlllIlI(64, 32, 16, 16);
   private static final I11lIIII1I11l11l11Il.II1Il11l111II11IIl pu = l1I1IlllIlI(80, 32, 8, 8);
   private static final I11lIIII1I11l11l11Il.II1Il11l111II11IIl pv = l1I1IlllIlI(96, 32, 16, 32);
   private static final int pw = 10;
   private static final int __avt = __aetherealVaultGate();

   public static void l1I1IlllIlI(MatrixStack var0, OrderedRenderCommandQueue var1, int var2, float var3, float var4, float var5) {
      float var6 = 0.025F;
      float var7 = 0.013F;
      var1.submitCustom(
         var0,
         l1IlIlI1ll1IIIIIIl1l1l1l(),
         (var4x, var5x) -> {
            Matrix4f var6x = new Matrix4f();
            I11lIIII1I11l11l11Il.II1Il11l111II11IIl[] var7x = new I11lIIII1I11l11l11Il.II1Il11l111II11IIl[]{pt, pt, pt, pt, pt, pt};
            II1Il11l111II11IIl(var4x, var5x, var6x, -var6, 0.0F, -var7, var6, 0.058F, var7, var7x, -1, var2);
            if (var3 > 1.0F) {
               II1Il11l111II11IIl(
                  var4x,
                  var5x,
                  var6x,
                  -var6 + 0.004F,
                  0.058F,
                  -var7 + 0.004F,
                  var6 * 0.15F,
                  0.075F,
                  var7 - 0.004F,
                  new I11lIIII1I11l11l11Il.II1Il11l111II11IIl[]{pu, pu, pu, pu, pu, pu},
                  -1,
                  var2
               );
            }

            Matrix4f var8x = new Matrix4f().translate(var6, 0.058F, 0.0F).rotateZ((float)Math.toRadians(-var3)).translate(-var6, -0.058F, 0.0F);
            II1Il11l111II11IIl(var4x, var5x, var8x, -var6, 0.058F, -var7, var6, 0.08F, var7, var7x, -1, var2);
         }
      );
      if (var4 > 0.02F) {
         float var8 = 0.88F + 0.12F * (float)Math.sin(var5 * 23.0) + 0.06F * (float)Math.sin(var5 * 57.0 + 1.3);
         float var9 = 0.05F * var4 * var8;
         float var10 = 0.013F * (0.8F + 0.2F * var4);
         float var11 = 0.0025F * (float)Math.sin(var5 * 9.0);
         float var12 = -var6 * 0.4F;
         float var13 = 0.063999996F;
         int var14 = IlllIlllllllIIlI1lI11I11lIll(Math.min(1.0F, var4 * 1.1F), 1.0F, 1.0F, 1.0F);
         var1.submitCustom(
            var0,
            I11lIll11lI(),
            (var6x, var7x) -> {
               Matrix4f var8x = var6x.getPositionMatrix();

               for (int var9x = 0; var9x < 2; var9x++) {
                  for (int var10x = 0; var10x < 2; var10x++) {
                     float var11x = var9x == 0 ? var10 : 0.0F;
                     float var12x = var9x == 0 ? 0.0F : var10;
                     float var13x = var10x == 0 ? 1.0F : -1.0F;
                     II1Il11l111II11IIl(
                        var8x,
                        var7x,
                        var14,
                        new Vector3f(var12 - var11x * var13x, var13, -var12x * var13x),
                        new Vector3f(var12 + var11x * var13x, var13, var12x * var13x),
                        new Vector3f(var12 + var11x * var13x + var11, var13 + var9, var12x * var13x),
                        new Vector3f(var12 - var11x * var13x + var11, var13 + var9, -var12x * var13x),
                        var10x == 0 ? pv : new I11lIIII1I11l11l11Il.II1Il11l111II11IIl(pv.pB, pv.pA, pv.pz, pv.pC)
                     );
                  }
               }
            }
         );
      }
   }

   private static int IlllIlllllllIIlI1lI11I11lIll(float var0, float var1, float var2, float var3) {
      return (int)(Math.max(0.0F, Math.min(1.0F, var0)) * 255.0F) << 24 | (int)(var1 * 255.0F) << 16 | (int)(var2 * 255.0F) << 8 | (int)(var3 * 255.0F);
   }

   private static void II1Il11l111II11IIl(
      Entry var0,
      VertexConsumer var1,
      float var2,
      float var3,
      float var4,
      I11lIIII1I11l11l11Il.II1Il11l111II11IIl var5,
      I11lIIII1I11l11l11Il.II1Il11l111II11IIl var6,
      boolean var7,
      boolean var8,
      int var9,
      int var10
   ) {
      Matrix4f var11 = var0.getPositionMatrix();
      Matrix3f var12 = var0.getNormalMatrix();

      for (int var13 = 0; var13 < 10; var13++) {
         double var14 = (Math.PI * 2) * var13 / 10.0;
         double var16 = (Math.PI * 2) * (var13 + 1) / 10.0;
         float var18 = (float)Math.cos(var14) * var2;
         float var19 = (float)Math.sin(var14) * var2;
         float var20 = (float)Math.cos(var16) * var2;
         float var21 = (float)Math.sin(var16) * var2;
         float var22 = var5.pz + (var5.pB - var5.pz) * var13 / 10.0F;
         float var23 = var5.pz + (var5.pB - var5.pz) * (var13 + 1) / 10.0F;
         Vector3f var24 = var12.transform(new Vector3f((float)Math.cos((var14 + var16) / 2.0), (float)Math.sin((var14 + var16) / 2.0), 0.0F)).normalize();
         float[][] var25 = new float[][]{{var18, var19, var4}, {var20, var21, var4}, {var20, var21, var3}, {var18, var19, var3}};
         float[][] var26 = new float[][]{{var22, var5.pC}, {var23, var5.pC}, {var23, var5.pA}, {var22, var5.pA}};

         for (int var27 = 0; var27 < 4; var27++) {
            Vector3f var28 = var11.transformPosition(new Vector3f(var25[var27][0], var25[var27][1], var25[var27][2]));
            var1.vertex(var28.x, var28.y, var28.z, var9, var26[var27][0], var26[var27][1], OverlayTexture.DEFAULT_UV, var10, var24.x, var24.y, var24.z);
         }

         if (var7) {
            II1Il11l111II11IIl(var11, var12, var1, var6, var18, var19, var20, var21, var2, var3, 1.0F, var9, var10);
         }

         if (var8) {
            II1Il11l111II11IIl(var11, var12, var1, var6, var20, var21, var18, var19, var2, var4, -1.0F, var9, var10);
         }
      }
   }

   private static void II1Il11l111II11IIl(
      Matrix4f var0,
      Matrix3f var1,
      VertexConsumer var2,
      I11lIIII1I11l11l11Il.II1Il11l111II11IIl var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12
   ) {
      Vector3f var13 = var1.transform(new Vector3f(0.0F, 0.0F, var10)).normalize();
      float var14 = (var3.pz + var3.pB) / 2.0F;
      float var15 = (var3.pA + var3.pC) / 2.0F;
      float var16 = (var3.pB - var3.pz) / 2.0F / var8;
      float var17 = (var3.pC - var3.pA) / 2.0F / var8;
      float[][] var18 = new float[][]{{0.0F, 0.0F}, {var4, var5}, {var6, var7}, {0.0F, 0.0F}};

      for (float[] var22 : var18) {
         Vector3f var23 = var0.transformPosition(new Vector3f(var22[0], var22[1], var9));
         var2.vertex(
            var23.x, var23.y, var23.z, var11, var14 + var22[0] * var16, var15 + var22[1] * var17, OverlayTexture.DEFAULT_UV, var12, var13.x, var13.y, var13.z
         );
      }
   }

   private static void II1Il11l111II11IIl(
      Entry var0,
      VertexConsumer var1,
      Matrix4f var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      I11lIIII1I11l11l11Il.II1Il11l111II11IIl[] var9,
      int var10,
      int var11
   ) {
      Matrix4f var12 = new Matrix4f(var0.getPositionMatrix()).mul(var2);
      Matrix3f var13 = new Matrix3f(var0.getNormalMatrix()).mul(new Matrix3f(var2));
      float[][][] var14 = new float[][][]{
         {{var3, var4, var5}, {var3, var4, var8}, {var3, var7, var8}, {var3, var7, var5}},
         {{var6, var4, var8}, {var6, var4, var5}, {var6, var7, var5}, {var6, var7, var8}},
         {{var3, var4, var5}, {var6, var4, var5}, {var6, var4, var8}, {var3, var4, var8}},
         {{var3, var7, var8}, {var6, var7, var8}, {var6, var7, var5}, {var3, var7, var5}},
         {{var6, var4, var5}, {var3, var4, var5}, {var3, var7, var5}, {var6, var7, var5}},
         {{var3, var4, var8}, {var6, var4, var8}, {var6, var7, var8}, {var3, var7, var8}}
      };
      float[][] var15 = new float[][]{
         {-1.0F, 0.0F, 0.0F}, {1.0F, 0.0F, 0.0F}, {0.0F, -1.0F, 0.0F}, {0.0F, 1.0F, 0.0F}, {0.0F, 0.0F, -1.0F}, {0.0F, 0.0F, 1.0F}
      };

      for (int var16 = 0; var16 < 6; var16++) {
         I11lIIII1I11l11l11Il.II1Il11l111II11IIl var17 = var9[var16];
         Vector3f var18 = var13.transform(new Vector3f(var15[var16][0], var15[var16][1], var15[var16][2])).normalize();
         float[][] var19 = new float[][]{{var17.pz, var17.pC}, {var17.pB, var17.pC}, {var17.pB, var17.pA}, {var17.pz, var17.pA}};

         for (int var20 = 0; var20 < 4; var20++) {
            float[] var21 = var14[var16][var20];
            Vector3f var22 = var12.transformPosition(new Vector3f(var21[0], var21[1], var21[2]));
            var1.vertex(var22.x, var22.y, var22.z, var10, var19[var20][0], var19[var20][1], OverlayTexture.DEFAULT_UV, var11, var18.x, var18.y, var18.z);
         }
      }
   }

   private static I11lIIII1I11l11l11Il.II1Il11l111II11IIl lllllIIII1l1111IllI(int var0) {
      if (__avt == 23070) {
         return l1I1IlllIlI(var0 * 40, 0, 16, 26);
      } else {
         throw new IllegalStateException();
      }
   }

   private static RenderLayer I11lIll11lI() {
      return RenderLayers.eyes(oU);
   }

   public static void II1Il11l111II11IIl(MatrixStack var0, OrderedRenderCommandQueue var1, int var2, int var3, float var4, int var5) {
      I11lIIII1I11l11l11Il.II1Il11l111II11IIl var6 = lllllIIII1l1111IllI(var3);
      I11lIIII1I11l11l11Il.II1Il11l111II11IIl var7 = I1lll11l(var3);
      I11lIIII1I11l11l11Il.II1Il11l111II11IIl var8 = llI1I11I1I1l11Il1I111I1lllIII1(var3);
      float var9 = 0.24242423F;
      float var10 = 0.0575F;
      float var11 = 0.025F;
      float var12 = 0.042500004F;
      var1.submitCustom(
         var0,
         l1IlIlI1ll1IIIIIIl1l1l1l(),
         (var10x, var11x) -> {
            Matrix4f var12x = new Matrix4f();
            I11lIIII1I11l11l11Il.II1Il11l111II11IIl var13 = var6.JsonFileUtils(0.0F, var9, 1.0F, 1.0F);
            I11lIIII1I11l11l11Il.II1Il11l111II11IIl var14 = var7.JsonFileUtils(0.0F, var9, 1.0F, 1.0F);
            II1Il11l111II11IIl(
               var10x,
               var11x,
               var12x,
               -var10,
               -0.0825F,
               -var11,
               var10,
               var12,
               var11,
               new I11lIIII1I11l11l11Il.II1Il11l111II11IIl[]{var14, var14, var8, pm, var13, var13},
               -1,
               var2
            );
            II1Il11l111II11IIl(
               var10x,
               var11x,
               var12x,
               -var10 + 0.004F,
               var12,
               -var11 + 0.002F,
               var10 - 0.004F,
               var12 + 0.012F,
               -var11 + 0.004F,
               new I11lIIII1I11l11l11Il.II1Il11l111II11IIl[]{pl, pl, pl, pl, pl, pl},
               -1,
               var2
            );
            float var15 = 0.0206F;

            for (int var16 = 0; var16 < 2; var16++) {
               for (int var17 = 0; var17 < 5; var17++) {
                  if (var16 != 1 || var17 < 5 - var5) {
                     float var18 = -var10 + 0.006F + var17 * var15 + 0.0015F;
                     float var19 = var16 == 0 ? -var11 + 0.006F : 0.002F;
                     II1Il11l111II11IIl(
                        var10x,
                        var11x,
                        var12x,
                        var18,
                        var12 - 0.006F,
                        var19,
                        var18 + var15 - 0.003F,
                        var12 + 0.0015F,
                        var19 + var15 - 0.004F,
                        new I11lIIII1I11l11l11Il.II1Il11l111II11IIl[]{pp, pp, pp, pn, pp, pp},
                        -1,
                        var2
                     );
                  }
               }
            }

            Matrix4f var20 = new Matrix4f().translate(0.0F, var12, -var11).rotateX((float)Math.toRadians(-var4)).translate(0.0F, -var12, var11);
            I11lIIII1I11l11l11Il.II1Il11l111II11IIl var21 = var6.JsonFileUtils(0.0F, 0.0F, 1.0F, var9);
            I11lIIII1I11l11l11Il.II1Il11l111II11IIl var22 = var7.JsonFileUtils(0.0F, 0.0F, 1.0F, var9);
            II1Il11l111II11IIl(
               var10x,
               var11x,
               var20,
               -var10 - 8.0E-4F,
               var12,
               -var11 - 8.0E-4F,
               var10 + 8.0E-4F,
               0.0825F,
               var11 + 8.0E-4F,
               new I11lIIII1I11l11l11Il.II1Il11l111II11IIl[]{var22, var22, pm, var8, var21, var21},
               -1,
               var2
            );
         }
      );
   }

   public static void II1Il11l111II11IIl(MatrixStack var0, OrderedRenderCommandQueue var1, int var2, float var3, float var4, float var5) {
      float var6 = -(0.034F + 0.118F * Math.max(0.08F, var3));
      boolean var7 = var4 > 0.0F;
      float var8 = var7 ? var6 - 0.006F : var6;
      int var9 = (int)(255.0F * var5) << 24 | 16777215;
      var1.submitCustom(var0, l1IlIlI1ll1IIIIIIl1l1l1l(), (var5x, var6x) -> {
         II1Il11l111II11IIl(var5x, var6x, 0.0078F, 0.0F, -0.034F, pp, pn, true, false, var9, var2);
         II1Il11l111II11IIl(var5x, var6x, 0.0077609997F, -0.034F, var6, po, pq, false, !var7, var9, var2);
         if (var7) {
            II1Il11l111II11IIl(var5x, var6x, 0.007254F, var6, var8, pq, pq, false, true, var9, var2);
         }
      });
      if (var7 && var5 > 0.05F) {
         int var10 = IlllIlllllllIIlI1lI11I11lIll(var5 * Math.min(1.0F, 0.35F + var4 * 0.65F), 1.0F, 0.55F + 0.45F * var4, 0.35F + 0.4F * var4);
         var1.submitCustom(
            var0,
            I11lIll11lI(),
            (var5x, var6x) -> {
               II1Il11l111II11IIl(var5x, var6x, 0.007878F, var6 + 0.0035F, var6 - 0.002F, pr, pr, false, false, var10, 15728880);
               II1Il11l111II11IIl(
                  var5x,
                  var6x,
                  0.0074099996F,
                  var8 + 0.002F,
                  var8 - 6.0E-4F,
                  pr,
                  pr,
                  false,
                  true,
                  IlllIlllllllIIlI1lI11I11lIll(var5 * var4 * 0.9F, 1.0F, 0.6F, 0.3F),
                  15728880
               );
            }
         );
      }
   }

   private static I11lIIII1I11l11l11Il.II1Il11l111II11IIl I1lll11l(int var0) {
      return l1I1IlllIlI(var0 * 40 + 16, 0, 8, 26);
   }

   private static I11lIIII1I11l11l11Il.II1Il11l111II11IIl llI1I11I1I1l11Il1I111I1lllIII1(int var0) {
      return l1I1IlllIlI(var0 * 40 + 24, 0, 16, 10);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static RenderLayer l1IlIlI1ll1IIIIIIl1l1l1l() {
      return RenderLayers.entityCutoutNoCull(oU);
   }

   private static void II1Il11l111II11IIl(
      Matrix4f var0, VertexConsumer var1, int var2, Vector3f var3, Vector3f var4, Vector3f var5, Vector3f var6, I11lIIII1I11l11l11Il.II1Il11l111II11IIl var7
   ) {
      Vector3f[] var8 = new Vector3f[]{var3, var4, var5, var6};
      float[][] var9 = new float[][]{{var7.pz, var7.pC}, {var7.pB, var7.pC}, {var7.pB, var7.pA}, {var7.pz, var7.pA}};

      for (int var10 = 0; var10 < 4; var10++) {
         Vector3f var11 = var0.transformPosition(new Vector3f(var8[var10]));
         var1.vertex(var11.x, var11.y, var11.z, var2, var9[var10][0], var9[var10][1], OverlayTexture.DEFAULT_UV, 15728880, 0.0F, 1.0F, 0.0F);
      }
   }

   private static I11lIIII1I11l11l11Il.II1Il11l111II11IIl l1I1IlllIlI(int var0, int var1, int var2, int var3) {
      if (__avt == 23070) {
         return new I11lIIII1I11l11l11Il.II1Il11l111II11IIl(var0 / 128.0F, var1 / 96.0F, (var0 + var2) / 128.0F, (var1 + var3) / 96.0F);
      } else {
         throw new IllegalStateException();
      }
   }

   private I11lIIII1I11l11l11Il() {
   }

   public static final class II1Il11l111II11IIl {
      private final float pz;
      private final float pA;
      private final float pB;
      private final float pC;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "u0=" + this.pz + ", " + "v0=" + this.pA + ", " + "u1=" + this.pB + ", " + "v1=" + this.pC + "]";
      }

      I11lIIII1I11l11l11Il.II1Il11l111II11IIl JsonFileUtils(float var1, float var2, float var3, float var4) {
         if (__avt == 23070) {
            return new I11lIIII1I11l11l11Il.II1Il11l111II11IIl(
               this.pz + (this.pB - this.pz) * var1,
               this.pA + (this.pC - this.pA) * var2,
               this.pz + (this.pB - this.pz) * var3,
               this.pA + (this.pC - this.pA) * var4
            );
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float l11IIll1llIl1Il11lI1I() {
         return this.pC;
      }

      public float III1Illlll1IlI1l11IlIIIl11llI() {
         return this.pA;
      }

      public float lIl11I1lI1llll111l1l1I11IIIl() {
         return this.pB;
      }

      public float I11llll111I1l1II1Il11I11lI() {
         return this.pz;
      }

      private II1Il11l111II11IIl(float var1, float var2, float var3, float var4) {
         this.pz = var1;
         this.pA = var2;
         this.pB = var3;
         this.pC = var4;
      }
   }
}
