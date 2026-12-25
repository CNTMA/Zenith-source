package org.zenith;

import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.zenith.client.modules.impl.render.EntityESP;

public final class l1l1IIlI11l11I1l1l implements Globals {
   private static final List<l1l1IIlI11l11I1l1l.lIIl11l111lIIl1ll> WK = new ArrayList<>();
   private static final List<l1l1IIlI11l11I1l1l.l1lll11l1l> WL = new ArrayList<>();
   private static final l1l1IIlI11l11I1l1l.l1I1IlllIlI WM = new l1l1IIlI11l11I1l1l.l1I1IlllIlI();
   private static final l1l1IIlI11l11I1l1l.l1I1IlllIlI WN = new l1l1IIlI11l11I1l1l.l1I1IlllIlI();
   private static final l1l1IIlI11l11I1l1l.IllI1l1l1 WO = new l1l1IIlI11l11I1l1l.IllI1l1l1();
   private static final l1l1IIlI11l11I1l1l.IllI1l1l1 WP = new l1l1IIlI11l11I1l1l.IllI1l1l1();
   private static Tessellator WQ = Tessellator.getInstance();
   private static final int WR = 262144;
   private static final int WS = 262144;
   private static Matrix4f WT = new Matrix4f();
   private static Matrix4f WU = new Matrix4f();
   private static Matrix4f WV = new Matrix4f();
   public static final Identifier WW = org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("textures/glow.png");
   private static float[] WX = new float[8];
   private static int[][] WY = new int[8][];
   private static int[] WZ = new int[8];
   private static int Xa = 0;
   private static final int __avt = __aetherealVaultGate();

   @Generated
   public static Matrix4f IIIlllIIIlIlIl() {
      return WU;
   }

   public static void II1Il11l111II11IIl(Box var0, int var1, int var2, float var3, boolean var4, boolean var5, boolean var6) {
      var0 = var0.expand(0.001);
      if (ll1IIIII1I11l11.NbtItemFilter(var0)) {
         double var7 = var0.minX;
         double var9 = var0.minY;
         double var11 = var0.minZ;
         double var13 = var0.maxX;
         double var15 = var0.maxY;
         double var17 = var0.maxZ;
         boolean var19 = EntityESP.dm.lIIII11l11Il1I();
         int var20 = var19
            ? l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var1, 0.9F)
            : l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var1, 0.1F);
         int var21 = var19 ? l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var2, 0.1F) : var20;
         int var22 = var19 ? l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var1, 0.5F) : var1;
         int var23 = var19 ? l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var2, 1.0F) : var1;
         Vec3d var24 = GC.getEntityRenderDispatcher().camera.getCameraPos();
         float var25 = (float)(var7 - var24.x);
         float var26 = (float)(var9 - var24.y);
         float var27 = (float)(var11 - var24.z);
         float var28 = (float)(var13 - var24.x);
         float var29 = (float)(var15 - var24.y);
         float var30 = (float)(var17 - var24.z);
         if (var5) {
            l1l1IIlI11l11I1l1l.IllI1l1l1 var31 = var6 ? WO : WP;
            var31.II1Il11l111II11IIl(var25, var26, var27, var28, var26, var27, var28, var26, var30, var25, var26, var30, var20, var20, var20, var20);
            var31.II1Il11l111II11IIl(var25, var26, var27, var25, var29, var27, var28, var29, var27, var28, var26, var27, var20, var21, var21, var20);
            var31.II1Il11l111II11IIl(var28, var26, var27, var28, var29, var27, var28, var29, var30, var28, var26, var30, var20, var21, var21, var20);
            var31.II1Il11l111II11IIl(var25, var26, var30, var28, var26, var30, var28, var29, var30, var25, var29, var30, var20, var20, var21, var21);
            var31.II1Il11l111II11IIl(var25, var26, var27, var25, var26, var30, var25, var29, var30, var25, var29, var27, var20, var20, var21, var21);
            var31.II1Il11l111II11IIl(var25, var29, var27, var25, var29, var30, var28, var29, var30, var28, var29, var27, var21, var21, var21, var21);
         }

         if (var4) {
            l1l1IIlI11l11I1l1l.l1I1IlllIlI var33 = var6 ? WM : WN;
            var33.II1Il11l111II11IIl(var25, var26, var27, var28, var26, var27, var22, var22, var3);
            var33.II1Il11l111II11IIl(var28, var26, var27, var28, var26, var30, var22, var22, var3);
            var33.II1Il11l111II11IIl(var28, var26, var30, var25, var26, var30, var22, var22, var3);
            var33.II1Il11l111II11IIl(var25, var26, var30, var25, var26, var27, var22, var22, var3);
            var33.II1Il11l111II11IIl(var25, var26, var30, var25, var29, var30, var22, var23, var3);
            var33.II1Il11l111II11IIl(var25, var26, var27, var25, var29, var27, var22, var23, var3);
            var33.II1Il11l111II11IIl(var28, var26, var30, var28, var29, var30, var22, var23, var3);
            var33.II1Il11l111II11IIl(var28, var26, var27, var28, var29, var27, var22, var23, var3);
            var33.II1Il11l111II11IIl(var25, var29, var27, var28, var29, var27, var23, var23, var3);
            var33.II1Il11l111II11IIl(var28, var29, var27, var28, var29, var30, var23, var23, var3);
            var33.II1Il11l111II11IIl(var28, var29, var30, var25, var29, var30, var23, var23, var3);
            var33.II1Il11l111II11IIl(var25, var29, var30, var25, var29, var27, var23, var23, var3);
         }
      }
   }

   private static void II1Il11l111II11IIl(Entry var0, l1l1IIlI11l11I1l1l.IllI1l1l1 var1) {
      float[] var2 = var1.Xh;
      int[] var3 = var1.uh;
      int var4 = 0;

      for (int var5 = var1.size; var4 < var5; var4 += 262144) {
         int var6 = Math.min(var5, var4 + 262144);
         RenderState.Il11l1Il11("core/position_color");
         BufferBuilder var7 = WQ.begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);

         for (int var8 = var4; var8 < var6; var8++) {
            int var9 = var8 * 12;
            int var10 = var8 * 4;
            var7.vertex(var0, var2[var9], var2[var9 + 1], var2[var9 + 2]).color(var3[var10]);
            var7.vertex(var0, var2[var9 + 3], var2[var9 + 4], var2[var9 + 5]).color(var3[var10 + 1]);
            var7.vertex(var0, var2[var9 + 6], var2[var9 + 7], var2[var9 + 8]).color(var3[var10 + 2]);
            var7.vertex(var0, var2[var9 + 9], var2[var9 + 10], var2[var9 + 11]).color(var3[var10 + 3]);
         }

         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var7.end());
      }

      var1.size = 0;
   }

   public static void II1Il11l111II11IIl(Matrix4f var0) {
   }

   static Matrix4f l1I1IlllIlI() {
      return null;
   }

   @Generated
   private l1l1IIlI11l11I1l1l() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void II1Il11l111II11IIl(@NotNull Entry var0, @NotNull VertexConsumer var1, Vec3d var2, Vec3d var3, Vec3d var4, Vec3d var5, int var6) {
      II1Il11l111II11IIl(var0, var1, var2.toVector3f(), var3.toVector3f(), var4.toVector3f(), var5.toVector3f(), var6, var6, var6, var6);
   }

   @Generated
   public static Matrix4f II1I111I1() {
      return WT;
   }

   public static void II1Il11l111II11IIl(@NotNull MatrixStack var0, @NotNull VertexConsumer var1, Vec3d var2, Vec3d var3, int var4, int var5) {
      II1Il11l111II11IIl(var0, var1, var2.toVector3f(), var3.toVector3f(), var4, var5);
   }

   public static void II1Il11l111II11IIl(Vec3d var0, Vec3d var1, int var2, int var3, float var4, boolean var5) {
      II1Il11l111II11IIl(var0.x, var0.y, var0.z, var1.x, var1.y, var1.z, var2, var3, var4, var5);
   }

   public static void II1Il11l111II11IIl(@NotNull MatrixStack var0, @NotNull VertexConsumer var1, Vec3d var2, Vec3d var3, int var4) {
      II1Il11l111II11IIl(var0, var1, var2.toVector3f(), var3.toVector3f(), var4, var4);
   }

   public static void II1Il11l111II11IIl(Box var0, int var1, float var2, boolean var3, boolean var4, boolean var5) {
      II1Il11l111II11IIl(var0, var1, var1, var2, var3, var4, var5);
   }

   @Generated
   public static void l1lll11l1l(Matrix4f var0) {
      WU = var0;
   }

   private static void II1Il11l111II11IIl(
      Entry var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9
   ) {
      float var10 = var5 - var2;
      float var11 = var6 - var3;
      float var12 = var7 - var4;
      float var13 = MathHelper.sqrt(var10 * var10 + var11 * var11 + var12 * var12);
      float var14 = var10 / var13;
      float var15 = var11 / var13;
      float var16 = var12 / var13;
      float var17 = RenderState.l1I1IlIIIIIIlI1II1I1l1l1lI1l();
      var1.vertex(var0, var2, var3, var4).color(var8).normal(var0, var14, var15, var16).lineWidth(var17);
      var1.vertex(var0, var5, var6, var7).color(var9).normal(var0, var14, var15, var16).lineWidth(var17);
   }

   private static void II1Il11l111II11IIl(MatrixStack var0, l1l1IIlI11l11I1l1l.l1I1IlllIlI var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Entry var2 = var0.peek();
      float[] var3 = var1.Xh;
      int[] var4 = var1.uh;

      for (int var5 = 0; var5 < Xa; var5++) {
         RenderState.l11I11IIlIlI(WX[var5]);
         int[] var6 = WY[var5];
         int var7 = WZ[var5];

         for (int var8 = 0; var8 < var7; var8 += 262144) {
            int var9 = Math.min(var7, var8 + 262144);
            RenderState.Il11l1Il11("core/rendertype_lines");
            BufferBuilder var10 = WQ.begin(DrawMode.LINES, VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH);

            for (int var11 = var8; var11 < var9; var11++) {
               int var12 = var6[var11];
               int var13 = var12 * 6;
               II1Il11l111II11IIl(
                  var2,
                  var10,
                  var3[var13],
                  var3[var13 + 1],
                  var3[var13 + 2],
                  var3[var13 + 3],
                  var3[var13 + 4],
                  var3[var13 + 5],
                  var4[var12 * 2],
                  var4[var12 * 2 + 1]
               );
            }

            l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var10.end());
         }
      }

      var1.size = 0;
   }

   public static void II1Il11l111II11IIl(Box var0, int var1, int var2, float var3) {
      II1Il11l111II11IIl(var0, var1, var2, var3, true, true, false);
   }

   public static void II1Il11l111II11IIl(
      @NotNull Entry var0, @NotNull VertexConsumer var1, Vector3f var2, Vector3f var3, Vector3f var4, Vector3f var5, int var6, int var7, int var8, int var9
   ) {
      var1.vertex(var0, var2).color(var6);
      var1.vertex(var0, var3).color(var7);
      var1.vertex(var0, var4).color(var8);
      var1.vertex(var0, var5).color(var9);
   }

   public static void lIIl11l111lIIl1ll(MatrixStack var0) {
      boolean var1 = false;

      try {
         l1IIl11lI(var0);
         var1 = true;
      } finally {
         WP.clear();
         WN.clear();
         WM.clear();
         WO.clear();
         if (!var1) {
            WQ.clear();
            RenderState.Il11l1Il11(null);
            RenderState.I11ll1111lIl11I(true);
            RenderState.II1Il1ll1I1I11I1IIl1I();
            RenderState.lIllllll1I11IIIlllI11Il11l1();
            RenderState.III11lIlI();
            RenderState.Il1IIlI1II1lIl11();
         }
      }
   }

   public static void II1Il11l111II11IIl(Box var0, int var1, float var2) {
      II1Il11l111II11IIl(var0, var1, var1, var2);
   }

   public static void II1Il11l111II11IIl(@NotNull MatrixStack var0, @NotNull VertexConsumer var1, Vector3f var2, Vector3f var3, int var4, int var5) {
      II1Il11l111II11IIl(var0.peek(), var1, var2.x, var2.y, var2.z, var3.x, var3.y, var3.z, var4, var5);
   }

   public static void II1Il11l111II11IIl(BlockPos var0, VoxelShape var1, int var2, float var3, boolean var4, boolean var5) {
      if (ll1IIIII1I11l11.NbtItemFilter(var1.getBoundingBox().offset(var0))) {
         WL.stream()
            .filter(var1x -> var1x.Xk.equals(var1))
            .findFirst()
            .ifPresentOrElse(
               var5x -> var5x.Xl.forEach(var5xx -> II1Il11l111II11IIl(var5xx.offset(var0), var2, var3, true, var4, var5)),
               () -> WL.add(new l1l1IIlI11l11I1l1l.l1lll11l1l(var1, var1.getBoundingBoxes()))
            );
      }
   }

   public static float getTickDelta() {
      return GC.getRenderTickCounter().getTickProgress(false);
   }

   @Generated
   public static Matrix4f IlllI1llI() {
      return WV;
   }

   public static void II1Il11l111II11IIl(
      @NotNull Entry var0, @NotNull VertexConsumer var1, Vector3f var2, Vector3f var3, Vector3f var4, Vector3f var5, int var6
   ) {
      II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var6, var6, var6, var6);
   }

   public static void II1Il11l111II11IIl(Vec3d var0, Vec3d var1, Vec3d var2, Vec3d var3, int var4, boolean var5) {
      II1Il11l111II11IIl(var0, var1, var2, var3, var4, var4, var4, var4, var5);
   }

   private static void II1Il11l111II11IIl(l1l1IIlI11l11I1l1l.l1I1IlllIlI var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Xa = 0;
      float[] var1 = var0.Xi;
      int var2 = 0;

      for (int var3 = var0.size; var2 < var3; var2++) {
         float var4 = var1[var2];
         int var5 = -1;

         for (int var6 = 0; var6 < Xa; var6++) {
            if (WX[var6] == var4) {
               var5 = var6;
               break;
            }
         }

         if (var5 < 0) {
            if (Xa == WX.length) {
               WX = Arrays.copyOf(WX, Xa * 2);
               WY = Arrays.copyOf(WY, Xa * 2);
               WZ = Arrays.copyOf(WZ, Xa * 2);
            }

            var5 = Xa;
            WX[var5] = var4;
            WZ[var5] = 0;
            if (WY[var5] == null) {
               WY[var5] = new int[64];
            }

            Xa++;
         }

         int[] var8 = WY[var5];
         int var7 = WZ[var5];
         if (var7 == var8.length) {
            var8 = Arrays.copyOf(var8, var7 * 2);
            WY[var5] = var8;
         }

         var8[var7] = var2;
         WZ[var5] = var7 + 1;
      }
   }

   public static void II1Il11l111II11IIl(double var0, double var2, double var4, double var6, double var8, double var10, int var12, float var13, boolean var14) {
      II1Il11l111II11IIl(var0, var2, var4, var6, var8, var10, var12, var12, var13, var14);
   }

   public static void II1Il11l111II11IIl(Vec3d var0, Vec3d var1, int var2, float var3, boolean var4) {
      II1Il11l111II11IIl(var0.x, var0.y, var0.z, var1.x, var1.y, var1.z, var2, var2, var3, var4);
   }

   @NotNull
   public static Vector3f IllI1l1l1(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = var3 - var0;
      float var7 = var4 - var1;
      float var8 = var5 - var2;
      float var9 = MathHelper.sqrt(var6 * var6 + var7 * var7 + var8 * var8);
      return new Vector3f(var6 / var9, var7 / var9, var8 / var9);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void II1Il11l111II11IIl(
      @NotNull Entry var0, @NotNull VertexConsumer var1, Vec3d var2, Vec3d var3, Vec3d var4, Vec3d var5, int var6, int var7, int var8, int var9
   ) {
      II1Il11l111II11IIl(var0, var1, var2.toVector3f(), var3.toVector3f(), var4.toVector3f(), var5.toVector3f(), var6, var7, var8, var9);
   }

   @Generated
   public static void IllI1l1l1(Matrix4f var0) {
      WT = var0;
   }

   public static void II1Il11l111II11IIl(Vec3d var0, Vec3d var1, Vec3d var2, Vec3d var3, int var4, int var5, int var6, int var7, boolean var8) {
      Vec3d var9 = GC.getEntityRenderDispatcher().camera.getCameraPos();
      double var10 = var9.x;
      double var12 = var9.y;
      double var14 = var9.z;
      (var8 ? WO : WP)
         .II1Il11l111II11IIl(
            (float)(var0.x - var10),
            (float)(var0.y - var12),
            (float)(var0.z - var14),
            (float)(var1.x - var10),
            (float)(var1.y - var12),
            (float)(var1.z - var14),
            (float)(var2.x - var10),
            (float)(var2.y - var12),
            (float)(var2.z - var14),
            (float)(var3.x - var10),
            (float)(var3.y - var12),
            (float)(var3.z - var14),
            var4,
            var5,
            var6,
            var7
         );
   }

   private static void l1IIl11lI(MatrixStack var0) {
      Entry var1 = var0.peek();
      if (!WP.isEmpty()) {
         RenderState.lllllll1ll11I();
         RenderState.IlI1I1llIIlI();
         RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
         RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_CONSTANT_ALPHA);
         II1Il11l111II11IIl(var1, WP);
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.lIllllll1I11IIIlllI11Il11l1();
         RenderState.III11lIlI();
         RenderState.Il1IIlI1II1lIl11();
         WP.clear();
      }

      if (!WN.isEmpty()) {
         II1Il11l111II11IIl(WN);
         RenderState.lllllll1ll11I();
         RenderState.IlI1I1llIIlI();
         RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
         RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_CONSTANT_ALPHA);
         II1Il11l111II11IIl(var0, WN);
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.lIllllll1I11IIIlllI11Il11l1();
         RenderState.III11lIlI();
         RenderState.Il1IIlI1II1lIl11();
         WN.clear();
      }

      if (!WM.isEmpty()) {
         II1Il11l111II11IIl(WM);
         RenderState.lllllll1ll11I();
         RenderState.IlI1I1llIIlI();
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.I11ll1111lIl11I(false);
         RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_CONSTANT_ALPHA);
         II1Il11l111II11IIl(var0, WM);
         RenderState.I11ll1111lIl11I(true);
         RenderState.lIllllll1I11IIIlllI11Il11l1();
         RenderState.III11lIlI();
         RenderState.Il1IIlI1II1lIl11();
         WM.clear();
      }

      if (!WO.isEmpty()) {
         RenderState.lllllll1ll11I();
         RenderState.IlI1I1llIIlI();
         RenderState.II1Il1ll1I1I11I1IIl1I();
         RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_CONSTANT_ALPHA);
         II1Il11l111II11IIl(var1, WO);
         RenderState.lIllllll1I11IIIlllI11Il11l1();
         RenderState.III11lIlI();
         RenderState.Il1IIlI1II1lIl11();
         WO.clear();
      }
   }

   public static void II1Il11l111II11IIl(float var0, float var1, float var2, float var3, Runnable var4) {
      RenderState.IIlIlll11I1III1IIlIl111111ll(
         MathHelper.clamp(var0, 0.0F, 1.0F), MathHelper.clamp(var1, 0.0F, 1.0F), MathHelper.clamp(var2, 0.0F, 1.0F), MathHelper.clamp(var3, 0.0F, 1.0F)
      );
      var4.run();
      RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void II1Il11l111II11IIl(
      double var0, double var2, double var4, double var6, double var8, double var10, int var12, int var13, float var14, boolean var15
   ) {
      Vec3d var16 = GC.getEntityRenderDispatcher().camera.getCameraPos();
      (var15 ? WM : WN)
         .II1Il11l111II11IIl(
            (float)(var0 - var16.x),
            (float)(var2 - var16.y),
            (float)(var4 - var16.z),
            (float)(var6 - var16.x),
            (float)(var8 - var16.y),
            (float)(var10 - var16.z),
            var12,
            var13,
            var14
         );
   }

   public static void l1I1IlllIlI(BlockPos var0, VoxelShape var1, int var2, float var3, boolean var4, boolean var5) {
      Vec3d var6 = Vec3d.of(var0);
      if (ll1IIIII1I11l11.NbtItemFilter(var1.getBoundingBox().offset(var6))) {
         List var7 = var1.getBoundingBoxes();
         WK.stream()
            .filter(var1x -> var1x.Xo.equals(var7))
            .findFirst()
            .ifPresentOrElse(
               var5x -> {
                  var5x.Xo.forEach(var5xx -> II1Il11l111II11IIl(var5xx.offset(var6), var2, var3, false, var4, var5));
                  var5x.Xn.forEach(var4xx -> II1Il11l111II11IIl(var4xx.Xb.add(var6), var4xx.Xc.add(var6), var2, var3, var5));
               },
               () -> {
                  ArrayList var1x = new ArrayList();
                  var1.forEachEdge(
                     (var1xx, var3x, var5x, var7x, var9, var11) -> var1x.add(
                        new l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Vec3d(var1xx, var3x, var5x), new Vec3d(var7x, var9, var11), 0, 0, 0.0F)
                     )
                  );
                  WK.add(new l1l1IIlI11l11I1l1l.lIIl11l111lIIl1ll(var1, var1x, var1.getBoundingBoxes()));
               }
            );
      }
   }

   public static void II1Il11l111II11IIl(BlockPos var0, VoxelShape var1, int var2, float var3) {
      II1Il11l111II11IIl(var0, var1, var2, var3, true, false);
   }

   @Generated
   public static void lIIl11l111lIIl1ll(Matrix4f var0) {
      WV = var0;
   }

   public static final class II1Il11l111II11IIl {
      private final Vec3d Xb;
      private final Vec3d Xc;
      private final int Xd;
      private final int Xe;
      private final float Xf;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "start=" + this.Xb + ", " + "end=" + this.Xc + ", " + "colorStart=" + this.Xd + ", " + "colorEnd=" + this.Xe + ", " + "width=" + this.Xf + "]";
      }

      public Vec3d ll1Ill1lll1lllIIlIlII1II1() {
         return this.Xb;
      }

      public II1Il11l111II11IIl(Vec3d var1, Vec3d var2, int var3, int var4, float var5) {
         this.Xb = var1;
         this.Xc = var2;
         this.Xd = var3;
         this.Xe = var4;
         this.Xf = var5;
      }

      public int IllIIll1lI1() {
         return this.Xe;
      }

      public int l11lI111lIlIlllllI1111lIlIl1I() {
         return this.Xd;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Xb, this.Xc, this.Xd, this.Xe, this.Xf);
      }

      public float width() {
         return this.Xf;
      }

      public Vec3d lI1l1l1l1l1lllI1lI1() {
         return this.Xc;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class IllI1l1l1 {
      private static final int Xj = 1048576;
      private float[] Xh = new float[3072];
      private int[] uh = new int[1024];
      private int size;
      private static final int __avt = 23070;

      private void clear() {
         this.size = 0;
      }

      private boolean isEmpty() {
         if (__avt == 23070) {
            return this.size == 0;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private void II1Il11l111II11IIl(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         float var11,
         float var12,
         int var13,
         int var14,
         int var15,
         int var16
      ) {
         if (__avt == 23070) {
            if (this.size < 1048576) {
               if (this.size * 4 == this.uh.length) {
                  int var17 = this.size * 2;
                  this.Xh = Arrays.copyOf(this.Xh, var17 * 12);
                  this.uh = Arrays.copyOf(this.uh, var17 * 4);
               }

               int var19 = this.size * 12;
               this.Xh[var19] = var1;
               this.Xh[var19 + 1] = var2;
               this.Xh[var19 + 2] = var3;
               this.Xh[var19 + 3] = var4;
               this.Xh[var19 + 4] = var5;
               this.Xh[var19 + 5] = var6;
               this.Xh[var19 + 6] = var7;
               this.Xh[var19 + 7] = var8;
               this.Xh[var19 + 8] = var9;
               this.Xh[var19 + 9] = var10;
               this.Xh[var19 + 10] = var11;
               this.Xh[var19 + 11] = var12;
               int var18 = this.size * 4;
               this.uh[var18] = var13;
               this.uh[var18 + 1] = var14;
               this.uh[var18 + 2] = var15;
               this.uh[var18 + 3] = var16;
               this.size++;
            }
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class l1I1IlllIlI {
      private static final int Xg = 2097152;
      private float[] Xh = new float[1536];
      private int[] uh = new int[512];
      private float[] Xi = new float[256];
      private int size;
      private static final int __avt = 23070;

      private void II1Il11l111II11IIl(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9) {
         if (__avt == 23070) {
            if (this.size < 2097152) {
               if (this.size == this.Xi.length) {
                  int var10 = this.size * 2;
                  this.Xh = Arrays.copyOf(this.Xh, var10 * 6);
                  this.uh = Arrays.copyOf(this.uh, var10 * 2);
                  this.Xi = Arrays.copyOf(this.Xi, var10);
               }

               int var11 = this.size * 6;
               this.Xh[var11] = var1;
               this.Xh[var11 + 1] = var2;
               this.Xh[var11 + 2] = var3;
               this.Xh[var11 + 3] = var4;
               this.Xh[var11 + 4] = var5;
               this.Xh[var11 + 5] = var6;
               this.uh[this.size * 2] = var7;
               this.uh[this.size * 2 + 1] = var8;
               this.Xi[this.size] = var9;
               this.size++;
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private boolean isEmpty() {
         if (__avt == 23070) {
            return this.size == 0;
         } else {
            throw new IllegalStateException();
         }
      }

      private void clear() {
         this.size = 0;
      }
   }

   public static final class l1lll11l1l {
      private final VoxelShape Xk;
      private final List<Box> Xl;
      private static final int __avt = 23070;

      public VoxelShape II1111lIlllII1I111I() {
         return this.Xk;
      }

      public List<Box> I1Il1I1II1I11111l() {
         return this.Xl;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Xk, this.Xl);
      }

      public l1lll11l1l(VoxelShape var1, List<Box> var2) {
         this.Xk = var1;
         this.Xl = var2;
      }

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "shape=" + this.Xk + ", " + "boxes=" + this.Xl + "]";
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final VoxelShape Xm;
      private final List<l1l1IIlI11l11I1l1l.II1Il11l111II11IIl> Xn;
      private final List<Box> Xo;
      private static final int __avt = 23070;

      public lIIl11l111lIIl1ll(VoxelShape var1, List<l1l1IIlI11l11I1l1l.II1Il11l111II11IIl> var2, List<Box> var3) {
         this.Xm = var1;
         this.Xn = var2;
         this.Xo = var3;
      }

      public VoxelShape II1111lIlllII1I111I() {
         return this.Xm;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "lIIl11l111lIIl1ll[" + "shape=" + this.Xm + ", " + "lines=" + this.Xn + ", " + "boxes=" + this.Xo + "]";
      }

      public List<l1l1IIlI11l11I1l1l.II1Il11l111II11IIl> lines() {
         return this.Xn;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Xm, this.Xn, this.Xo);
      }

      public List<Box> I1Il1I1II1I11111l() {
         return this.Xo;
      }
   }
}
