package org.zenith;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.command.RenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.Identifier;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class llIll1lI1llIIIlIII1I {
   private static final int IIlI1Il1lI = 15728880;
   private static final int IlIIIII1I1lI111IIlII = -1;
   private static Matrix4f[] lIlll11I1I1I = new Matrix4f[0];
   private static Matrix3f[] IlIIllll1ll11IIlIl1lI1111II1 = new Matrix3f[0];
   private static final Quaternionf IlI1111Il1l11lIIII1II1l = new Quaternionf();
   private static final Vector3f I111lII1l1Il1IIl1III1I = new Vector3f();
   private static final Vector3f I11I11I = new Vector3f();
   private static final int lIII111111I1111I11I1lll11Illl = 88;
   private static final int lIlIIIIIIl1IIl1llll111 = 4;
   private static final int II111lll1I1Il1lllI111I11l11I1l = 4;
   private static final float I11lIl1lI1l = 8.0E-4F;
   private static final Vector3f IIl1II11IIllIIlIIlI1I1III = new Vector3f(-0.35F, 0.78F, 0.52F).normalize();
   private static final Vector3f IIlI1IIII1l1 = new Vector3f(0.55F, 0.35F, 0.76F).normalize();
   private static final Vector3f[] II1lIl1l1I1IIIIll11I1I11lIlII = new Vector3f[]{new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f()};
   private static final float[] lll1IIllIlIIlllIIII1I1IlllII = new float[8];
   private static final Vector3f Il1Il1lIIIII1lIllIlI1lIllII1I = new Vector3f();
   private static final Vector3f I1IllllIll11I1llIl = new Vector3f();
   private static final Vector3f Il11lI1I11l111111I1111 = new Vector3f();
   private static final Vector3f IIIl1I1IIIlI1llIlllI1Il1Il = new Vector3f();
   private static final Vector3f I1ll1lllI1111l1ll1I1l1 = new Vector3f();
   private static final Map<Identifier, RenderLayer> l1l1lIlIIlII1IIlIIIlII = new HashMap<>();
   private static final int l1l1II1l1I1I1Il = 25;
   private static final float[] I1IlII11lI1IIIIllI111I11111II = new float[25];
   private static final float[] lI1Il11l11IIlIIIIlIl = new float[25];
   private static final float[] I1Il1IIl1Il1llllIlIllI11I1I = new float[25];
   private static final float[] I1IlI111l1lI = new float[25];
   private static final float[] IlI1IIllIIl11I1llIl1I1l1I = new float[25];
   private static final int[] IlI1IIIlII11l1Il1lIl1lIl = new int[25];
   private static final int __avt = __aetherealVaultGate();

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

   private static float II1Il11l111II11IIl(Vector3f var0, Vector3f var1, Vector3f var2, float var3) {
      IIIl1I1IIIlI1llIlllI1Il1Il.set(var1).add(var2);
      if (IIIl1I1IIIlI1llIlllI1Il1Il.lengthSquared() < 1.0E-8F) {
         return 0.0F;
      }

      IIIl1I1IIIlI1llIlllI1Il1Il.normalize();
      return II1Il11l111II11IIl(Math.max(0.0F, var0.dot(IIIl1I1IIIlI1llIlllI1Il1Il)), (int)var3);
   }

   private static void II1Il11l111II11IIl(VertexConsumer var0, boolean var1, int var2, int var3, int var4) {
      lIl111IIIIllIlIIIlI();
      float var5 = Math.max(
         II1lIl1l1I1IIIIll11I1I11lIlII[0].distance(II1lIl1l1I1IIIIll11I1I11lIlII[1]),
         II1lIl1l1I1IIIIll11I1I11lIlII[1].distance(II1lIl1l1I1IIIIll11I1I11lIlII[2])
      );
      int var6 = Math.max(1, Math.min(4, (int)Math.ceil(var5 / 0.06F)));
      float var7 = (var4 >>> 24 & 0xFF) / 255.0F;
      float var8 = lllIlIIIII1l(var3);
      int var9 = var6 + 1;

      for (int var10 = 0; var10 <= var6; var10++) {
         for (int var11 = 0; var11 <= var6; var11++) {
            float var12 = (float)var11 / var6;
            float var13 = (float)var10 / var6;
            II1Il11l111II11IIl(var12, var13, I1ll1lllI1111l1ll1I1l1);
            II1Il11l111II11IIl(I1ll1lllI1111l1ll1I1l1, Il11lI1I11l111111I1111);
            float var14 = Math.abs(Il1Il1lIIIII1lIllIlI1lIllII1I.dot(Il11lI1I11l111111I1111));
            float var15 = II1Il11l111II11IIl(1.0F - var14, 5);
            int var16 = var10 * var9 + var11;
            I1IlII11lI1IIIIllI111I11111II[var16] = I1ll1lllI1111l1ll1I1l1.x;
            lI1Il11l11IIlIIIIlIl[var16] = I1ll1lllI1111l1ll1I1l1.y;
            I1Il1IIl1Il1llllIlIllI11I1I[var16] = I1ll1lllI1111l1ll1I1l1.z;
            I1IlI111l1lI[var16] = l1I1IlllIlI(lll1IIllIlIIlllIIII1I1IlllII, 0, var12, var13);
            IlI1IIllIIl11I1llIl1I1l1I[var16] = l1I1IlllIlI(lll1IIllIlIIlllIIII1I1IlllII, 1, var12, var13);
            if (var1) {
               IIIl1I1IIIlI1llIlllI1Il1Il.set(IIl1II11IIllIIlIIlI1I1III).add(Il11lI1I11l111111I1111);
               float var17;
               if (IIIl1I1IIIlI1llIlllI1Il1Il.lengthSquared() < 1.0E-8F) {
                  var17 = 0.0F;
               } else {
                  IIIl1I1IIIlI1llIlllI1Il1Il.normalize();
                  float var18 = Math.max(0.0F, Il1Il1lIIIII1lIllIlI1lIllII1I.dot(IIIl1I1IIIlI1llIlllI1Il1Il));
                  var17 = II1Il11l111II11IIl(var18, 60) * 0.85F + II1Il11l111II11IIl(var18, 10) * 0.12F;
               }

               float var27 = II1Il11l111II11IIl(Il1Il1lIIIII1lIllIlI1lIllII1I, IIlI1IIII1l1, Il11lI1I11l111111I1111, 40.0F) * 0.35F;
               float var19 = Math.min(1.0F, (var17 + var27 + var15 * 0.15F) * var7 * var8);
               int var20 = (int)(var19 * 255.0F);
               IlI1IIIlII11l1Il1lIl1lIl[var16] = 0xFF000000 | var20 << 16 | var20 << 8 | var20;
            } else {
               float var26 = Math.min(1.0F, 0.05F + var15 * 0.2F) * var7;
               IlI1IIIlII11l1Il1lIl1lIl[var16] = (int)(var26 * 255.0F) << 24 | 16777215;
            }
         }
      }

      int var21 = var1 ? 15728880 : var3;

      for (int var22 = 0; var22 < var6; var22++) {
         for (int var23 = 0; var23 < var6; var23++) {
            for (int var24 = 0; var24 < 4; var24++) {
               int var25 = (var22 + (var24 >= 2 ? 1 : 0)) * var9 + var23 + (var24 != 1 && var24 != 2 ? 0 : 1);
               var0.vertex(
                  I1IlII11lI1IIIIllI111I11111II[var25],
                  lI1Il11l11IIlIIIIlIl[var25],
                  I1Il1IIl1Il1llllIlIllI11I1I[var25],
                  IlI1IIIlII11l1Il1lIl1lIl[var25],
                  I1IlI111l1lI[var25],
                  IlI1IIllIIl11I1llIl1I1l1I[var25],
                  var2,
                  var21,
                  I11I11I.x,
                  I11I11I.y,
                  I11I11I.z
               );
            }
         }
      }
   }

   private static float IIIIlll1lll1IlIlIl() {
      return (float)(System.nanoTime() % 3600000000000L) / 1.0E9F;
   }

   private static void II1Il11l111II11IIl(
      lIIIIIll1I1I1I var0,
      float[] var1,
      int var2,
      Entry var3,
      VertexConsumer var4,
      int var5,
      int var6,
      boolean var7,
      llIll1lI1llIIIlIII1I.II1Il11l111II11IIl var8,
      int var9
   ) {
      II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, false);
   }

   public static void II1Il11l111II11IIl(lIIIIIll1I1I1I var0, float[] var1, int var2, Matrix4f var3) {
      int[] var4 = new int[var0.llllIII11IIl1ll1llI1lII1I()];
      int var5 = 0;

      for (int var6 = var2; var6 >= 0 && var5 < var4.length; var6 = var0.IIlll1l1I1I1lIlI[var6]) {
         var4[var5++] = var6;
      }

      for (int var19 = var5 - 1; var19 >= 0; var19--) {
         int var7 = var4[var19];
         int var8 = var7 * 9;
         boolean var9 = var0.IIlll1l1I1I1lIlI[var7] < 0 && var0.Il1IIl1IIIll1lIl11IlIIll1l11I1[var7] >= 0;
         float var10 = var9 ? 0.0F : var0.I1l1l1l1Il1IllI1Il[var7 * 3];
         float var11 = var9 ? 0.0F : var0.I1l1l1l1Il1IllI1Il[var7 * 3 + 1];
         float var12 = var9 ? 0.0F : var0.I1l1l1l1Il1IllI1Il[var7 * 3 + 2];
         float var13 = var1 == null ? 0.0F : var1[var8 + 3];
         float var14 = var1 == null ? 0.0F : var1[var8 + 4];
         float var15 = var1 == null ? 0.0F : var1[var8 + 5];
         var3.translate((var10 + var13) / 16.0F, (var11 + var14) / 16.0F, (var12 + var15) / 16.0F);
         float var16 = var1 == null ? var0.III111I11I1IlllIl1IIIllI[var7 * 3] : var1[var8];
         float var17 = var1 == null ? var0.III111I11I1IlllIl1IIIllI[var7 * 3 + 1] : var1[var8 + 1];
         float var18 = var1 == null ? var0.III111I11I1IlllIl1IIIllI[var7 * 3 + 2] : var1[var8 + 2];
         var3.rotateZYX(var18, var17, var16);
         if (var1 != null) {
            var3.scale(var1[var8 + 6], var1[var8 + 7], var1[var8 + 8]);
         }
      }
   }

   private static boolean IllI1l1l1(lIIIIIll1I1I1I var0) {
      return var0.llI1lIII(8) || var0.llI1lIII(16) || var0.llI1lIII(64);
   }

   private static RenderCommandQueue II1Il11l111II11IIl(OrderedRenderCommandQueue var0, llIll1lI1llIIIlIII1I.II1Il11l111II11IIl var1) {
      return (RenderCommandQueue)(switch (var1) {
         case lIllII11II11l1II1I1lllIIl -> var0.getBatchingQueue(1);
         case ll1II1IllIll1I11I11II11Illl -> var0.getBatchingQueue(2);
         default -> var0;
      });
   }

   public static void II1Il11l111II11IIl(
      lIIIIIll1I1I1I var0, float[] var1, int var2, MatrixStack var3, VertexConsumerProvider var4, int var5, int var6, boolean var7, boolean var8, int var9
   ) {
      if (var0 != null && var0.Il1lIIIl1Il11IIlIl1IIl1I1 != 0 && var4 != null && var0.llI1IIIII11IIlll1 != null && var0.ll1lII1l1I1IlIl1II1(var2)) {
         Entry var10 = var3.peek();
         II1Il11l111II11IIl(
            var0,
            var1,
            var2,
            var10,
            var4.getBuffer(II1Il11l111II11IIl(var0, llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.IIIIl1ll1I1lII1lIIIIlIl1lIlll, var9)),
            var5,
            var6,
            var7,
            llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.IIIIl1ll1I1lII1lIIIIlIl1lIlll,
            var9
         );
         if (var0.llI1lIII(2)) {
            II1Il11l111II11IIl(
               var0,
               var1,
               var2,
               var10,
               var4.getBuffer(II1Il11l111II11IIl(var0, llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.lIllII11II11l1II1I1lllIIl, var9)),
               var5,
               var6,
               var7,
               llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.lIllII11II11l1II1I1lllIIl,
               var9
            );
         }

         if (var8 && var0.llI1lIII(1)) {
            II1Il11l111II11IIl(
               var0,
               var1,
               var2,
               var10,
               var4.getBuffer(II1Il11l111II11IIl(var0, llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.IllI1ll11111l, var9)),
               var5,
               var6,
               var7,
               llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.IllI1ll11111l,
               var9
            );
         }

         if (IllI1l1l1(var0)) {
            II1Il11l111II11IIl(
               var0,
               var1,
               var2,
               var10,
               var4.getBuffer(II1Il11l111II11IIl(var0, llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.ll1II1IllIll1I11I11II11Illl, var9)),
               var5,
               var6,
               var7,
               llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.ll1II1IllIll1I11I11II11Illl,
               var9
            );
         }
      }
   }

   private static void II1Il11l111II11IIl(Vector3f var0, Vector3f var1) {
      var1.set(var0).negate();
      if (var1.lengthSquared() > 1.0E-8F) {
         var1.normalize();
      } else {
         var1.set(0.0F, 0.0F, 1.0F);
      }
   }

   private static void II1Il11l111II11IIl(VertexConsumer var0, int var1, int var2, int var3) {
      lIl111IIIIllIlIIIlI();
      float var4 = (var3 >>> 24 & 0xFF) / 255.0F * lllIlIIIII1l(var2);
      if (!(var4 < 0.02F)) {
         float var5 = Math.max(
            II1lIl1l1I1IIIIll11I1I11lIlII[0].distance(II1lIl1l1I1IIIIll11I1I11lIlII[1]),
            II1lIl1l1I1IIIIll11I1I11lIlII[1].distance(II1lIl1l1I1IIIIll11I1I11lIlII[2])
         );
         int var6 = Math.max(1, Math.min(4, (int)Math.ceil(var5 / 0.06F)));
         int var7 = var6 + 1;
         float var8 = 0.0F;

         for (int var9 = 0; var9 <= var6; var9++) {
            for (int var10 = 0; var10 <= var6; var10++) {
               float var11 = (float)var10 / var6;
               float var12 = (float)var9 / var6;
               II1Il11l111II11IIl(var11, var12, I1ll1lllI1111l1ll1I1l1);
               II1Il11l111II11IIl(I1ll1lllI1111l1ll1I1l1, Il11lI1I11l111111I1111);
               float var13 = 0.0F;
               IIIl1I1IIIlI1llIlllI1Il1Il.set(IIl1II11IIllIIlIIlI1I1III).add(Il11lI1I11l111111I1111);
               if (IIIl1I1IIIlI1llIlllI1Il1Il.lengthSquared() > 1.0E-8F) {
                  IIIl1I1IIIlI1llIlllI1Il1Il.normalize();
                  float var14 = Math.max(0.0F, Il1Il1lIIIII1lIllIlI1lIllII1I.dot(IIIl1I1IIIlI1llIlllI1Il1Il));
                  var13 = II1Il11l111II11IIl(var14, 14) * 0.9F + II1Il11l111II11IIl(var14, 4) * 0.26F;
               }

               float var23 = II1Il11l111II11IIl(Il1Il1lIIIII1lIllIlI1lIllII1I, IIlI1IIII1l1, Il11lI1I11l111111I1111, 10.0F) * 0.32F;
               float var15 = II1Il11l111II11IIl(1.0F - Math.abs(Il1Il1lIIIII1lIllIlI1lIllII1I.dot(Il11lI1I11l111111I1111)), 4) * 0.16F;
               float var16 = Math.min(1.0F, (var13 + var23 + var15) * var4);
               var8 = Math.max(var8, var16);
               int var17 = var9 * var7 + var10;
               I1IlII11lI1IIIIllI111I11111II[var17] = I1ll1lllI1111l1ll1I1l1.x + I11I11I.x * 8.0E-4F;
               lI1Il11l11IIlIIIIlIl[var17] = I1ll1lllI1111l1ll1I1l1.y + I11I11I.y * 8.0E-4F;
               I1Il1IIl1Il1llllIlIllI11I1I[var17] = I1ll1lllI1111l1ll1I1l1.z + I11I11I.z * 8.0E-4F;
               I1IlI111l1lI[var17] = l1I1IlllIlI(lll1IIllIlIIlllIIII1I1IlllII, 0, var11, var12);
               IlI1IIllIIl11I1llIl1I1l1I[var17] = l1I1IlllIlI(lll1IIllIlIIlllIIII1I1IlllII, 1, var11, var12);
               int var18 = (int)(var16 * 255.0F);
               IlI1IIIlII11l1Il1lIl1lIl[var17] = 0xFF000000 | var18 << 16 | var18 << 8 | var18;
            }
         }

         if (!(var8 < 0.03F)) {
            for (int var19 = 0; var19 < var6; var19++) {
               for (int var20 = 0; var20 < var6; var20++) {
                  for (int var21 = 0; var21 < 4; var21++) {
                     int var22 = (var19 + (var21 >= 2 ? 1 : 0)) * var7 + var20 + (var21 != 1 && var21 != 2 ? 0 : 1);
                     var0.vertex(
                        I1IlII11lI1IIIIllI111I11111II[var22],
                        lI1Il11l11IIlIIIIlIl[var22],
                        I1Il1IIl1Il1llllIlIllI11I1I[var22],
                        IlI1IIIlII11l1Il1lIl1lIl[var22],
                        I1IlI111l1lI[var22],
                        IlI1IIllIIl11I1llIl1I1l1I[var22],
                        var1,
                        15728880,
                        I11I11I.x,
                        I11I11I.y,
                        I11I11I.z
                     );
                  }
               }
            }
         }
      }
   }

   private static RenderLayer II1Il11l111II11IIl(lIIIIIll1I1I1I var0, llIll1lI1llIIIlIII1I.II1Il11l111II11IIl var1, int var2) {
      return switch (var1) {
         case IIIIl1ll1I1lII1lIIIIlIl1lIlll -> var2 >>> 24 < 255
            ? RenderLayers.entityTranslucent(var0.llI1IIIII11IIlll1)
            : RenderLayers.entityCutoutNoCull(var0.llI1IIIII11IIlll1);
         case lIllII11II11l1II1I1lllIIl -> RenderLayers.entityTranslucent(var0.llI1IIIII11IIlll1);
         case IllI1ll11111l -> RenderLayers.eyes(var0.llI1IIIII11IIlll1);
         case ll1II1IllIll1I11I11II11Illl -> (RenderLayer)l1l1lIlIIlII1IIlIIIlII.computeIfAbsent(
            var0.llI1IIIII11IIlll1, var0x -> RenderLayers.energySwirl(var0x, 0.0F, 0.0F)
         );
      };
   }

   public static void l1I1IlllIlI(
      lIIIIIll1I1I1I var0, float[] var1, int var2, MatrixStack var3, OrderedRenderCommandQueue var4, int var5, int var6, boolean var7, boolean var8, int var9
   ) {
      if (__avt == 23070) {
         if (var0 != null && var0.Il1lIIIl1Il11IIlIl1IIl1I1 != 0 && var4 != null && var0.llI1IIIII11IIlll1 != null) {
            if (var0.ll1lII1l1I1IlIl1II1(var2)) {
               II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var6, var7, llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.IIIIl1ll1I1lII1lIIIIlIl1lIlll, var9);
               if (var0.llI1lIII(2)) {
                  II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var6, var7, llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.lIllII11II11l1II1I1lllIIl, var9);
               }

               if (var8 && var0.llI1lIII(1)) {
                  II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var6, var7, llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.IllI1ll11111l, var9);
               }

               if (IllI1l1l1(var0)) {
                  II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var6, var7, llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.ll1II1IllIll1I11I11II11Illl, var9);
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void II1Il11l111II11IIl(VertexConsumer var0, int var1, int var2, int var3, int var4) {
      lIl111IIIIllIlIIIlI();
      int var5 = var1 * -1640531535;
      var5 ^= var5 >>> 15;
      var5 *= -2048144777;
      var5 ^= var5 >>> 13;
      float var6 = ((var5 & 0xFF) / 255.0F - 0.5F) * 0.9F;
      float var7 = ((var5 >>> 8 & 0xFF) / 255.0F - 0.5F) * 0.9F;
      float var8 = ((var5 >>> 16 & 0xFF) / 255.0F - 0.5F) * 0.9F;
      I1IllllIll11I1llIl.set(Il1Il1lIIIII1lIllIlI1lIllII1I).add(var6, var7, var8);
      if (!(I1IllllIll11I1llIl.lengthSquared() < 1.0E-8F)) {
         I1IllllIll11I1llIl.normalize();
         I1ll1lllI1111l1ll1I1l1.set(II1lIl1l1I1IIIIll11I1I11lIlII[0])
            .add(II1lIl1l1I1IIIIll11I1I11lIlII[1])
            .add(II1lIl1l1I1IIIIll11I1I11lIlII[2])
            .add(II1lIl1l1I1IIIIll11I1I11lIlII[3])
            .mul(0.25F);
         II1Il11l111II11IIl(I1ll1lllI1111l1ll1I1l1, Il11lI1I11l111111I1111);
         float var9 = II1Il11l111II11IIl(I1IllllIll11I1llIl, IIl1II11IIllIIlIIlI1I1III, Il11lI1I11l111111I1111, 12.0F) * 1.1F
            + II1Il11l111II11IIl(I1IllllIll11I1llIl, IIlI1IIII1l1, Il11lI1I11l111111I1111, 12.0F) * 0.6F;
         float var10 = II1Il11l111II11IIl(I1IllllIll11I1llIl, IIl1II11IIllIIlIIlI1I1III, Il11lI1I11l111111I1111, 60.0F) * 2.2F;
         float var11 = (var5 >>> 4 & 4095) / 4096.0F * 6.2832F;
         float var12 = 1.3F + (var5 >>> 16 & 0xFF) / 255.0F * 1.7F;
         float var13 = (float)Math.sin(IIIIlll1lll1IlIlIl() * var12 + var11);
         var10 += var13 > 0.0F ? II1Il11l111II11IIl(var13, 24) * 1.4F : 0.0F;
         float var14 = (var2 >>> 24 & 0xFF) / 255.0F;
         float var15 = Math.min(1.0F, (var9 + var10) * var14 * lllIlIIIII1l(var4));
         if (!(var15 < 0.02F)) {
            float var16 = Math.min(1.0F, var10 * 0.7F);
            float var17 = (var5 >>> 24 & 0xFF) / 255.0F + I1IllllIll11I1llIl.dot(Il11lI1I11l111111I1111) * 2.5F;
            float var18 = var17 * (float) (Math.PI * 2);
            int var19 = (int)(var15 * 255.0F * (1.0F - var16 * 0.45F + var16 * 0.45F * (float)Math.cos(var18)));
            int var20 = (int)(var15 * 255.0F * (1.0F - var16 * 0.45F + var16 * 0.45F * (float)Math.cos(var18 - 2.0944F)));
            int var21 = (int)(var15 * 255.0F * (1.0F - var16 * 0.45F + var16 * 0.45F * (float)Math.cos(var18 + 2.0944F)));
            int var22 = 0xFF000000 | Math.max(0, var19) << 16 | Math.max(0, var20) << 8 | Math.max(0, var21);
            float var23 = 0.0012F;

            for (int var24 = 0; var24 < 4; var24++) {
               Vector3f var25 = II1lIl1l1I1IIIIll11I1I11lIlII[var24];
               float var26 = I1ll1lllI1111l1ll1I1l1.x + (var25.x - I1ll1lllI1111l1ll1I1l1.x) * 1.12F + I11I11I.x * var23;
               float var27 = I1ll1lllI1111l1ll1I1l1.y + (var25.y - I1ll1lllI1111l1ll1I1l1.y) * 1.12F + I11I11I.y * var23;
               float var28 = I1ll1lllI1111l1ll1I1l1.z + (var25.z - I1ll1lllI1111l1ll1I1l1.z) * 1.12F + I11I11I.z * var23;
               var0.vertex(
                  var26,
                  var27,
                  var28,
                  var22,
                  lll1IIllIlIIlllIIII1I1IlllII[var24 * 2],
                  lll1IIllIlIIlllIIII1I1IlllII[var24 * 2 + 1],
                  var3,
                  15728880,
                  I11I11I.x,
                  I11I11I.y,
                  I11I11I.z
               );
            }
         }
      }
   }

   private static void lIl111IIIIllIlIIIlI() {
      Il1Il1lIIIII1lIllIlI1lIllII1I.set(I11I11I);
   }

   public static void II1Il11l111II11IIl(
      lIIIIIll1I1I1I var0, float[] var1, int var2, MatrixStack var3, OrderedRenderCommandQueue var4, int var5, int var6, boolean var7, boolean var8, int var9
   ) {
      if (__avt == 23070) {
         if (var0 != null && var0.Il1lIIIl1Il11IIlIl1IIl1I1 != 0 && var4 != null && var0.llI1IIIII11IIlll1 != null) {
            if (var0.ll1lII1l1I1IlIl1II1(var2)) {
               l1I1IlllIlI(var0, var1 == null ? null : (float[])var1.clone(), var2, var3, var4, var5, var6, var7, var8, var9);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void II1Il11l111II11IIl(float var0, float var1, Vector3f var2) {
      float var3 = II1lIl1l1I1IIIIll11I1I11lIlII[0].x + (II1lIl1l1I1IIIIll11I1I11lIlII[1].x - II1lIl1l1I1IIIIll11I1I11lIlII[0].x) * var0;
      float var4 = II1lIl1l1I1IIIIll11I1I11lIlII[0].y + (II1lIl1l1I1IIIIll11I1I11lIlII[1].y - II1lIl1l1I1IIIIll11I1I11lIlII[0].y) * var0;
      float var5 = II1lIl1l1I1IIIIll11I1I11lIlII[0].z + (II1lIl1l1I1IIIIll11I1I11lIlII[1].z - II1lIl1l1I1IIIIll11I1I11lIlII[0].z) * var0;
      float var6 = II1lIl1l1I1IIIIll11I1I11lIlII[3].x + (II1lIl1l1I1IIIIll11I1I11lIlII[2].x - II1lIl1l1I1IIIIll11I1I11lIlII[3].x) * var0;
      float var7 = II1lIl1l1I1IIIIll11I1I11lIlII[3].y + (II1lIl1l1I1IIIIll11I1I11lIlII[2].y - II1lIl1l1I1IIIIll11I1I11lIlII[3].y) * var0;
      float var8 = II1lIl1l1I1IIIIll11I1I11lIlII[3].z + (II1lIl1l1I1IIIIll11I1I11lIlII[2].z - II1lIl1l1I1IIIIll11I1I11lIlII[3].z) * var0;
      var2.set(var3 + (var6 - var3) * var1, var4 + (var7 - var4) * var1, var5 + (var8 - var5) * var1);
   }

   private static void II1Il11l111II11IIl(
      lIIIIIll1I1I1I var0,
      float[] var1,
      int var2,
      MatrixStack var3,
      OrderedRenderCommandQueue var4,
      int var5,
      int var6,
      llIll1lI1llIIIlIII1I.II1Il11l111II11IIl var7,
      ModelPart var8,
      Consumer<MatrixStack> var9,
      boolean var10
   ) {
      II1Il11l111II11IIl(var4, var7).submitCustom(var3, II1Il11l111II11IIl(var0, var7, -1), (var9x, var10x) -> {
         MatrixStack var11 = new MatrixStack();
         var11.peek().getPositionMatrix().set(var9x.getPositionMatrix());
         var11.peek().getNormalMatrix().set(var9x.getNormalMatrix());
         var8.applyTransform(var11);
         if (var9 != null) {
            var9.accept(var11);
         }

         II1Il11l111II11IIl(var0, var1, var2, var11.peek(), var10x, var5, var6, true, var7, -1, var10);
      });
   }

   private static void II1Il11l111II11IIl(
      lIIIIIll1I1I1I var0,
      float[] var1,
      int var2,
      MatrixStack var3,
      OrderedRenderCommandQueue var4,
      int var5,
      int var6,
      boolean var7,
      llIll1lI1llIIIlIII1I.II1Il11l111II11IIl var8,
      int var9
   ) {
      RenderLayer var10 = II1Il11l111II11IIl(var0, var8, var9);
      II1Il11l111II11IIl(var4, var8)
         .submitCustom(var3, var10, (var8x, var9x) -> II1Il11l111II11IIl(var0, var1, var2, var8x, var9x, var5, var6, var7, var8, var9));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static float lllIlIIIII1l(int var0) {
      if (var0 == 15728880) {
         return 1.0F;
      }

      float var1 = (var0 >> 4 & 15) / 15.0F;
      float var2 = (var0 >> 20 & 15) / 15.0F;
      ClientWorld var3 = MinecraftClient.getInstance().world;
      if (var3 != null) {
         var2 *= 1.0F - var3.getAmbientDarkness() / 11.0F * 0.75F;
      }

      return Math.max(0.15F, Math.min(1.0F, Math.max(var1, var2)));
   }

   public static void II1Il11l111II11IIl(
      lIIIIIll1I1I1I var0,
      float[] var1,
      int var2,
      MatrixStack var3,
      OrderedRenderCommandQueue var4,
      int var5,
      int var6,
      boolean var7,
      ModelPart var8,
      Consumer<MatrixStack> var9
   ) {
      II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, false);
   }

   public static void II1Il11l111II11IIl(
      lIIIIIll1I1I1I var0,
      float[] var1,
      int var2,
      MatrixStack var3,
      OrderedRenderCommandQueue var4,
      int var5,
      int var6,
      boolean var7,
      ModelPart var8,
      Consumer<MatrixStack> var9,
      boolean var10
   ) {
      if (var0 != null && var0.Il1lIIIl1Il11IIlIl1IIl1I1 != 0 && var4 != null && var0.llI1IIIII11IIlll1 != null && var0.ll1lII1l1I1IlIl1II1(var2)) {
         float[] var11 = var1 == null ? null : (float[])var1.clone();
         II1Il11l111II11IIl(var0, var11, var2, var3, var4, var5, var6, llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.IIIIl1ll1I1lII1lIIIIlIl1lIlll, var8, var9, var10);
         if (var0.llI1lIII(2)) {
            II1Il11l111II11IIl(var0, var11, var2, var3, var4, var5, var6, llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.lIllII11II11l1II1I1lllIIl, var8, var9, var10);
         }

         if (var7 && var0.llI1lIII(1)) {
            II1Il11l111II11IIl(var0, var11, var2, var3, var4, var5, var6, llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.IllI1ll11111l, var8, var9, var10);
         }

         if (IllI1l1l1(var0)) {
            II1Il11l111II11IIl(
               var0, var11, var2, var3, var4, var5, var6, llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.ll1II1IllIll1I11I11II11Illl, var8, var9, var10
            );
         }
      }
   }

   private llIll1lI1llIIIlIII1I() {
   }

   private static void II1Il11l111II11IIl(
      lIIIIIll1I1I1I var0,
      float[] var1,
      int var2,
      Entry var3,
      VertexConsumer var4,
      int var5,
      int var6,
      boolean var7,
      llIll1lI1llIIIlIII1I.II1Il11l111II11IIl var8,
      int var9,
      boolean var10
   ) {
      int var11 = var0.llllIII11IIl1ll1llI1lII1I();
      l1I1IIl111Il1l1l(var11);

      for (int var12 = 0; var12 < var11; var12++) {
         if (var0.lII1lI1l1I1I1IIIl111lI1lII1ll1[var12] == var2) {
            Matrix4f var13 = lIlll11I1I1I[var12];
            Matrix3f var14 = IlIIllll1ll11IIlIl1lI1111II1[var12];
            int var15 = var0.IIlll1l1I1I1lIlI[var12];
            if (var15 >= 0) {
               var13.set(lIlll11I1I1I[var15]);
               var14.set(IlIIllll1ll11IIlIl1lI1111II1[var15]);
            } else {
               var13.set(var3.getPositionMatrix());
               var14.set(var3.getNormalMatrix());
            }

            int var16 = var12 * 9;
            float var17 = var1 == null ? var0.III111I11I1IlllIl1IIIllI[var12 * 3] : var1[var16];
            float var18 = var1 == null ? var0.III111I11I1IlllIl1IIIllI[var12 * 3 + 1] : var1[var16 + 1];
            float var19 = var1 == null ? var0.III111I11I1IlllIl1IIIllI[var12 * 3 + 2] : var1[var16 + 2];
            float var20 = var1 == null ? 0.0F : var1[var16 + 3];
            float var21 = var1 == null ? 0.0F : var1[var16 + 4];
            float var22 = var1 == null ? 0.0F : var1[var16 + 5];
            float var23 = var1 == null ? 1.0F : var1[var16 + 6];
            float var24 = var1 == null ? 1.0F : var1[var16 + 7];
            float var25 = var1 == null ? 1.0F : var1[var16 + 8];
            boolean var26 = var15 < 0 && var0.Il1IIl1IIIll1lIl11IlIIll1l11I1[var12] >= 0;
            float var27 = var26 ? 0.0F : var0.I1l1l1l1Il1IllI1Il[var12 * 3];
            float var28 = var26 ? 0.0F : var0.I1l1l1l1Il1IllI1Il[var12 * 3 + 1];
            float var29 = var26 ? 0.0F : var0.I1l1l1l1Il1IllI1Il[var12 * 3 + 2];
            var13.translate((var27 + var20) / 16.0F, (var28 + var21) / 16.0F, (var29 + var22) / 16.0F);
            if (var17 != 0.0F || var18 != 0.0F || var19 != 0.0F) {
               IlI1111Il1l11lIIII1II1l.rotationZYX(var19, var18, var17);
               var13.rotate(IlI1111Il1l11lIIII1II1l);
               var14.rotate(IlI1111Il1l11lIIII1II1l);
            }

            if (var23 != 1.0F || var24 != 1.0F || var25 != 1.0F) {
               var13.scale(var23, var24, var25);
            }
         }
      }

      int var30 = var0.lI1lIIlIIll1(var2);

      for (int var31 = var0.Il11lIIlI111Il(var2); var30 < var31; var30++) {
         int var32 = var0.Ill1II1lI11IIl1lIl[var30];
         if (var0.lII1lI1l1I1I1IIIl111lI1lII1ll1[var32] == var2 && (!var10 || var0.IIlll1l1I1I1lIlI[var32] < 0)) {
            int var33 = var0.IlII11Il1l11IlI111IlII1I1I[var30];
            if (var7 || (var33 & 4) == 0) {
               boolean var34 = (var33 & 2) != 0;
               boolean var35 = (var33 & 1) != 0;
               switch (var8) {
                  case IIIIl1ll1I1lII1lIIIIlIl1lIlll:
                     if (var34) {
                        continue;
                     }
                     break;
                  case lIllII11II11l1II1I1lllIIl:
                     if (!var34) {
                        continue;
                     }
                     break;
                  case IllI1ll11111l:
                     if (!var35) {
                        continue;
                     }
                     break;
                  case ll1II1IllIll1I11I11II11Illl:
                     if ((var33 & 88) == 0 || !var7 && (var33 & 88) == 64) {
                        continue;
                     }
               }

               if (var1 == null || var1[var32 * 9 + 6] != 0.0F || var1[var32 * 9 + 7] != 0.0F) {
                  Matrix4f var36 = lIlll11I1I1I[var32];
                  Matrix3f var37 = IlIIllll1ll11IIlIl1lI1111II1[var32];
                  I11I11I.set(var0.l11l1Il111[var30 * 3], var0.l11l1Il111[var30 * 3 + 1], var0.l11l1Il111[var30 * 3 + 2]);
                  var37.transform(I11I11I);
                  if (I11I11I.lengthSquared() > 1.0E-8F) {
                     I11I11I.normalize();
                  } else {
                     I11I11I.set(0.0F, 1.0F, 0.0F);
                  }

                  int var38 = !var35 && var8 != llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.IllI1ll11111l ? var5 : 15728880;
                  int var39 = var8 == llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.IllI1ll11111l ? -1 : var9;
                  boolean var40 = (var33 & 8) != 0;
                  if (var8 == llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.ll1II1IllIll1I11I11II11Illl
                     || var8 == llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.lIllII11II11l1II1I1lllIIl && var40) {
                     for (int var42 = 0; var42 < 4; var42++) {
                        int var44 = var30 * 12 + var42 * 3;
                        II1lIl1l1I1IIIIll11I1I11lIlII[var42]
                           .set(var0.llII11I1lIll1lII111II11l1I[var44], var0.llII11I1lIll1lII111II11l1I[var44 + 1], var0.llII11I1lIll1lII111II11l1I[var44 + 2]);
                        var36.transformPosition(II1lIl1l1I1IIIIll11I1I11lIlII[var42]);
                        lll1IIllIlIIlllIIII1I1IlllII[var42 * 2] = var0.I11lIll1I[var30 * 8 + var42 * 2];
                        lll1IIllIlIIlllIIII1I1IlllII[var42 * 2 + 1] = var0.I11lIll1I[var30 * 8 + var42 * 2 + 1];
                     }

                     if (var8 == llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.ll1II1IllIll1I11I11II11Illl && !var40 && (var33 & 16) == 0) {
                        II1Il11l111II11IIl(var4, var6, var5, var9);
                     } else if (var8 == llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.ll1II1IllIll1I11I11II11Illl && !var40) {
                        II1Il11l111II11IIl(var4, var30, var9, var6, var5);
                     } else {
                        II1Il11l111II11IIl(var4, var8 == llIll1lI1llIIIlIII1I.II1Il11l111II11IIl.ll1II1IllIll1I11I11II11Illl, var6, var38, var9);
                     }
                  } else {
                     for (int var41 = 0; var41 < 4; var41++) {
                        int var43 = var30 * 12 + var41 * 3;
                        I111lII1l1Il1IIl1III1I.set(
                           var0.llII11I1lIll1lII111II11l1I[var43], var0.llII11I1lIll1lII111II11l1I[var43 + 1], var0.llII11I1lIll1lII111II11l1I[var43 + 2]
                        );
                        var36.transformPosition(I111lII1l1Il1IIl1III1I);
                        var4.vertex(
                           I111lII1l1Il1IIl1III1I.x,
                           I111lII1l1Il1IIl1III1I.y,
                           I111lII1l1Il1IIl1III1I.z,
                           var39,
                           var0.I11lIll1I[var30 * 8 + var41 * 2],
                           var0.I11lIll1I[var30 * 8 + var41 * 2 + 1],
                           var6,
                           var38,
                           I11I11I.x,
                           I11I11I.y,
                           I11I11I.z
                        );
                     }
                  }
               }
            }
         }
      }
   }

   private static float l1I1IlllIlI(float[] var0, int var1, float var2, float var3) {
      float var4 = var0[var1] + (var0[2 + var1] - var0[var1]) * var2;
      float var5 = var0[6 + var1] + (var0[4 + var1] - var0[6 + var1]) * var2;
      return var4 + (var5 - var4) * var3;
   }

   private static float II1Il11l111II11IIl(float var0, int var1) {
      float var2 = 1.0F;
      float var3 = var0;

      while (var1 > 0) {
         if ((var1 & 1) != 0) {
            var2 *= var3;
         }

         var3 *= var3;
         var1 >>= 1;
      }

      return var2;
   }

   enum II1Il11l111II11IIl {
      IIIIl1ll1I1lII1lIIIIlIl1lIlll,
      lIllII11II11l1II1I1lllIIl,
      IllI1ll11111l,
      ll1II1IllIll1I11I11II11Illl;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
