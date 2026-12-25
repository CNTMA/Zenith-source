package org.zenith;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class Il11lIIlI111Il {
   private static Matrix4f[] lIlll11I1I1I = new Matrix4f[0];
   private static Matrix3f[] IlIIllll1ll11IIlIl1lI1111II1 = new Matrix3f[0];
   private static final float[] lllI1I1I1llIIlll = new float[9];
   private static final Quaternionf l11l1I1ll1I11l1ll1l11lI1l1l = new Quaternionf();
   private static final Vector3f IIl1l11l1lI11l11IIl1l11II = new Vector3f();
   private static final Vector3f lII1lI1IIlIl1II1Il1 = new Vector3f();
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void l1I1IIl111Il1l1l(int var0) {
      if (lIlll11I1I1I.length < var0) {
         Matrix4f[] var1 = new Matrix4f[var0];
         Matrix3f[] var2 = new Matrix3f[var0];
         System.arraycopy(lIlll11I1I1I, 0, var1, 0, lIlll11I1I1I.length);
         System.arraycopy(IlIIllll1ll11IIlIl1lI1111II1, 0, var2, 0, IlIIllll1ll11IIlIl1lI1111II1.length);

         for (int var3 = lIlll11I1I1I.length; var3 < var0; var3++) {
            var1[var3] = new Matrix4f();
            var2[var3] = new Matrix3f();
         }

         lIlll11I1I1I = var1;
         IlIIllll1ll11IIlIl1lI1111II1 = var2;
      }
   }

   private static void II1Il11l111II11IIl(
      lll11lIl1IlllI11lIlI1IlIlIIIIl var0,
      lll11lIl1IlllI11lIlI1IlIlIIIIl.II1Il11l111II11IIl[] var1,
      Entry var2,
      float var3,
      IIIl1llll1lIIlI1lIlII1l1lI1III var4,
      boolean var5
   ) {
      for (int var6 = 0; var6 < var1.length; var6++) {
         lll11lIl1IlllI11lIlI1IlIlIIIIl.II1Il11l111II11IIl var7 = var1[var6];
         Matrix4f var8 = lIlll11I1I1I[var6];
         Matrix3f var9 = IlIIllll1ll11IIlIl1lI1111II1[var6];
         int var10 = var7.l11l1lII();
         if (var10 >= 0 && var10 < var6) {
            var8.set(lIlll11I1I1I[var10]);
            var9.set(IlIIllll1ll11IIlIl1lI1111II1[var10]);
         } else {
            var8.set(var2.getPositionMatrix());
            var9.set(var2.getNormalMatrix());
         }

         float var11 = var7.llIl1II1l1ll11();
         float var12 = var7.lII111I11I1Il111l();
         float var13 = var7.IlI1I1II1lI();
         float var14 = 0.0F;
         float var15 = 0.0F;
         float var16 = 0.0F;
         float var17 = 1.0F;
         float var18 = 1.0F;
         float var19 = 1.0F;
         if (var4 != null && var4.II1Il11l111II11IIl(var7.name(), var3, var5, lllI1I1I1llIIlll)) {
            var11 += lllI1I1I1llIIlll[0];
            var12 += lllI1I1I1llIIlll[1];
            var13 += lllI1I1I1llIIlll[2];
            var14 = lllI1I1I1llIIlll[3];
            var15 = lllI1I1I1llIIlll[4];
            var16 = lllI1I1I1llIIlll[5];
            var17 = lllI1I1I1llIIlll[6];
            var18 = lllI1I1I1llIIlll[7];
            var19 = lllI1I1I1llIIlll[8];
         }

         var8.translate(var7.l1l1lI111l1II1Illl111l1l1ll1l() + var14, var7.l1ll1I1lll11l1llIlIlIIIlI11I() + var15, var7.llI1lll1lIllII11I1111Illl() + var16);
         if (var11 != 0.0F || var12 != 0.0F || var13 != 0.0F) {
            l11l1I1ll1I11l1ll1l11lI1l1l.rotationXYZ((float)Math.toRadians(-var11), (float)Math.toRadians(var12), (float)Math.toRadians(-var13));
            var8.rotate(l11l1I1ll1I11l1ll1l11lI1l1l);
            var9.rotate(l11l1I1ll1I11l1ll1l11lI1l1l);
         }

         if (var17 != 1.0F || var18 != 1.0F || var19 != 1.0F) {
            var8.scale(var17, var18, var19);
         }

         var8.translate(-var7.l1l1lI111l1II1Illl111l1l1ll1l(), -var7.l1ll1I1lll11l1llIlIlIIIlI11I(), -var7.llI1lll1lIllII11I1111Illl());
      }
   }

   private static void II1Il11l111II11IIl(
      lll11lIl1IlllI11lIlI1IlIlIIIIl var0,
      lll11lIl1IlllI11lIlI1IlIlIIIIl.II1Il11l111II11IIl[] var1,
      Entry var2,
      VertexConsumer var3,
      int var4,
      int var5,
      int var6,
      int var7,
      float var8,
      IIIl1llll1lIIlI1lIlII1l1lI1III var9,
      boolean var10
   ) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      l1I1IIl111Il1l1l(var1.length);
      II1Il11l111II11IIl(var0, var1, var2, var8, var9, var10);
      int var11 = -1;
      Matrix4f var12 = lIlll11I1I1I[0];
      Matrix3f var13 = IlIIllll1ll11IIlIl1lI1111II1[0];
      int var14 = var0.Il1IIlI11IIIIIlIl1lIIIIlI1Il();

      for (int var15 = 0; var15 < var14; var15++) {
         if (var0.l11II1IIl1IIlIll1IIl(var15) == var4) {
            int var16 = var0.IIl1IlII1III1IIl1IIl(var15);
            if (var16 != var11) {
               var11 = var16;
               int var17 = var16 >= 0 && var16 < var1.length ? var16 : 0;
               var12 = lIlll11I1I1I[var17];
               var13 = IlIIllll1ll11IIlIl1lI1111II1[var17];
            }

            lII1lI1IIlIl1II1Il1.set(var0.l1IIl11lI(var15, 0), var0.l1IIl11lI(var15, 1), var0.l1IIl11lI(var15, 2));
            var13.transform(lII1lI1IIlIl1II1Il1);
            if (lII1lI1IIlIl1II1Il1.lengthSquared() > 1.0E-8F) {
               lII1lI1IIlIl1II1Il1.normalize();
            } else {
               lII1lI1IIlIl1II1Il1.set(0.0F, 1.0F, 0.0F);
            }

            for (int var18 = 0; var18 < 4; var18++) {
               IIl1l11l1lI11l11IIl1l11II.set(
                  var0.II1Il11l111II11IIl(var15, var18, 0), var0.II1Il11l111II11IIl(var15, var18, 1), var0.II1Il11l111II11IIl(var15, var18, 2)
               );
               var12.transformPosition(IIl1l11l1lI11l11IIl1l11II);
               var3.vertex(
                  IIl1l11l1lI11l11IIl1l11II.x,
                  IIl1l11l1lI11l11IIl1l11II.y,
                  IIl1l11l1lI11l11IIl1l11II.z,
                  var7,
                  var0.l1lll11l1l(var15, var18),
                  var0.lIIl11l111lIIl1ll(var15, var18),
                  var6,
                  var5,
                  lII1lI1IIlIl1II1Il1.x,
                  lII1lI1IIlIl1II1Il1.y,
                  lII1lI1IIlIl1II1Il1.z
               );
            }
         }
      }
   }

   public static void II1Il11l111II11IIl(
      lll11lIl1IlllI11lIlI1IlIlIIIIl var0,
      Identifier[] var1,
      MatrixStack var2,
      OrderedRenderCommandQueue var3,
      int var4,
      int var5,
      int var6,
      float var7,
      IIIl1llll1lIIlI1lIlII1l1lI1III var8,
      boolean var9
   ) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (var0 != null && var1 != null && var1.length != 0 && var1[0] != null && var3 != null && var0.Il1IIlI11IIIIIlIl1lIIIIlI1Il() != 0) {
         lll11lIl1IlllI11lIlI1IlIlIIIIl.II1Il11l111II11IIl[] var10 = var0.IllI1lIlllll11I11l();
         if (var10.length != 0) {
            boolean var11 = var6 >>> 24 < 255;
            int var12 = var0.Il1IIlI11IIIIIlIl1lIIIIlI1Il();
            int var13 = Integer.MIN_VALUE;

            for (int var14 = 0; var14 < var12; var14++) {
               int var15 = var0.l11II1IIl1IIlIll1IIl(var14);
               if (var15 != var13) {
                  var13 = var15;
                  Identifier var16 = var1[var13 >= 0 && var13 < var1.length ? var13 : 0];
                  if (var16 == null) {
                     var16 = var1[0];
                  }

                  RenderLayer var17 = var11 ? RenderLayers.entityTranslucent(var16) : RenderLayers.entityCutoutNoCull(var16);
                  int var18 = var13;
                  var3.submitCustom(var2, var17, (var9x, var10x) -> II1Il11l111II11IIl(var0, var10, var9x, var10x, var18, var4, var5, var6, var7, var8, var9));
               }
            }
         }
      }
   }

   private Il11lIIlI111Il() {
   }
}
