package org.zenith;

import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import lombok.Generated;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec2f;
import org.joml.Matrix4f;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.client.modules.impl.render.Interface;

public final class IlI111l1l1IlllIIl111I1Il1IIl implements II1IIlIIll111 {
   public static final float VW = 0.8F;
   public static I1Ill1ll1IIlIIIllIIlI VX;
   public static I1Ill1ll1IIlIIIllIIlI VY;
   public static I1Ill1ll1IIlIIIllIIlI VZ;
   public static I1Ill1ll1IIlIIIllIIlI Wa;
   private static Il1l1II1lI1IIlII111 Wb;
   private static I1Ill1ll1IIlIIIllIIlI Wc;
   private static I1Ill1ll1IIlIIIllIIlI Wd;
   private static I1Ill1ll1IIlIIIllIIlI We;
   private static I1Ill1ll1IIlIIIllIIlI Wf;
   private static I1Ill1ll1IIlIIIllIIlI Wg;
   private static I1Ill1ll1IIlIIIllIIlI Wh;
   private static I1Ill1ll1IIlIIIllIIlI Wi;
   private static I1Ill1ll1IIlIIIllIIlI Wj;
   private static I1Ill1ll1IIlIIIllIIlI Wk;
   private static I1Ill1ll1IIlIIIllIIlI Wl;
   private static I1Ill1ll1IIlIIIllIIlI Wm;
   public static GpuTextureView Wn;
   public static boolean Wo = true;
   public static float[] Wp;
   private static final int __avt = __aetherealVaultGate();

   public static void IIl1l1ll1I11IIlII1lIllIl() {
      RenderState.lllllll1ll11I();
      RenderState.Il1IIlI1II1lIl11();
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7,
      boolean var8
   ) {
      var6 = new org.zenith.utility.render.display.base.II1Il11l111II11IIl(
         var6.I1I1IIIlllI() * var5 / 2.0F,
         var6.l11lII1I1II11I1111lIllII1IIIl() * var5 / 2.0F,
         var6.IIl11l1lll() * var5 / 2.0F,
         var6.llll1III1IIl() * var5 / 2.0F
      );
      II1Il11l111II11IIl(
         var0,
         var1,
         var2,
         var3,
         var4,
         var6,
         var7,
         var7.I1I111Il11l11lIlIll11I11l() / 255.0F,
         var4 == 240.0F ? 100.0F : 50.0F,
         var7.IlI11I1llI1IIlIIIIlII1l1(255),
         1.0F,
         true,
         0.0F,
         0.08F,
         var5
      );
   }

   public static void II1Il11l111II11IIl(Matrix4f var0, float var1, float var2, Color var3, Color var4, float var5) {
      MsdfRenderer.flushBatch();
      Wk.IIIIIlIl111I1lIl();
      Wk.lI11llll1I11II1("Resolution").l1I1IlllIlI(var1, var2);
      Wk.lI11llll1I11II1("Time").Illll1l1l1Il((float)(System.currentTimeMillis() % 3600000L) / 1000.0F);
      Wk.lI11llll1I11II1("Accent").l1I1lI1I11(var3.ll1Il1I111I1II11l1() / 255.0F, var3.I11l1III1l11l1llII() / 255.0F, var3.l111lIlll1l() / 255.0F);
      Wk.lI11llll1I11II1("Secondary").l1I1lI1I11(var4.ll1Il1I111I1II11l1() / 255.0F, var4.I11l1III1l11l1llII() / 255.0F, var4.l111lIlll1l() / 255.0F);
      Wk.lI11llll1I11II1("Intensity").Illll1l1l1Il(var5);
      IIl1l1ll1I11IIlII1lIllIl();
      BufferBuilder var6 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      int var7 = Color.Sa.II11IllIIll1Ill1llIIlllIlI();
      var6.vertex(var0, 0.0F, 0.0F, 0.0F).color(var7);
      var6.vertex(var0, 0.0F, var2, 0.0F).color(var7);
      var6.vertex(var0, var1, var2, 0.0F).color(var7);
      var6.vertex(var0, var1, 0.0F, 0.0F).color(var7);
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var6.end());
      III1l1I1I1IIlIlll111Il1();
   }

   public static void l1I1IlllIlI(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7,
      float var8
   ) {
      MsdfRenderer.flushBatch();
      Matrix4f var9 = var0;
      float var10 = 0.8F;
      float var11 = 1.0F;
      Wg.IIIIIlIl111I1lIl();
      Wg.lI11llll1I11II1("Size").l1I1IlllIlI(var3, var4);
      Wg.lI11llll1I11II1("Radius").I111IIll11l(var6.I1I1IIIlllI(), var6.llll1III1IIl(), var6.l11lII1I1II11I1111lIllII1IIIl(), var6.IIl11l1lll());
      Wg.lI11llll1I11II1("Smoothness").l1I1IlllIlI(var10, var11);
      Wg.lI11llll1I11II1("Thickness").Illll1l1l1Il(var5);
      Wg.lI11llll1I11II1("CornerIndex").Illll1l1l1Il(var8);
      IIl1l1ll1I11IIlII1lIllIl();
      float var12 = var1;
      float var13 = var2;
      float var14 = var3;
      float var15 = var4;
      BufferBuilder var16 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      var16.vertex(var9, var12, var13, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var16.vertex(var9, var12, var13 + var15, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var16.vertex(var9, var12 + var14, var13 + var15, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var16.vertex(var9, var12 + var14, var13, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var16.end());
      III1l1I1I1IIlIlll111Il1();
   }

   private static void IllI1l1l1(float var0, float var1, float var2, float var3, boolean var4) {
      if (__avt == 23070) {
         BufferBuilder var5 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
         byte var6 = -1;
         float var7 = var4 ? 0.0F : 1.0F;
         float var8 = var4 ? 1.0F : 0.0F;
         var5.vertex(var0, var1, 0.0F).texture(0.0F, var8).color(-1);
         var5.vertex(var0, var1 + var3, 0.0F).texture(0.0F, var7).color(-1);
         var5.vertex(var0 + var2, var1 + var3, 0.0F).texture(1.0F, var7).color(-1);
         var5.vertex(var0 + var2, var1, 0.0F).texture(1.0F, var8).color(-1);
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var5.end());
      } else {
         throw new IllegalStateException();
      }
   }

   public static void l11IIll11IIll() {
      if (__avt == 23070) {
         VX = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("rectangle/data"), VertexFormats.POSITION_COLOR);
         VY = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("batch_rectangle/data"), VertexFormats.POSITION_TEXTURE_COLOR);
         VZ = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("batch_shape/data"), Il111IllIIlIIIIIlIIl1Il.VP);
         Wa = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("batch_noise/data"), Il111IllIIlIIIIIlIIl1Il.VP);
         Wb = new Il1l1II1lI1IIlII111(II1Il11l111II11IIl.II1Il11l111II11IIl("drop_shadow/data"));
         Wc = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("squircle/data"), VertexFormats.POSITION_COLOR);
         We = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("squircle_texture/data"), VertexFormats.POSITION_TEXTURE_COLOR);
         Wd = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("texture/data"), VertexFormats.POSITION_TEXTURE_COLOR);
         Wf = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("border/data"), VertexFormats.POSITION_COLOR);
         Wg = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("corner/data"), VertexFormats.POSITION_COLOR);
         Wh = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("arc_border/data"), VertexFormats.POSITION_COLOR);
         Wj = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("loading/data"), VertexFormats.POSITION_COLOR);
         Wk = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("menu_background/data"), VertexFormats.POSITION_COLOR);
         Wl = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("media_background/data"), VertexFormats.POSITION_COLOR);
         Wm = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("gradient_rectangle/data"), VertexFormats.POSITION_COLOR);
         Wi = new I1Ill1ll1IIlIIIllIIlI(II1Il11l111II11IIl.II1Il11l111II11IIl("liquidglass/data"), VertexFormats.POSITION_TEXTURE_COLOR);
         IlI1IlI1lIIlll1.lll11I1Il();
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1Il11l111II11IIl(Matrix4f var0, float var1, float var2, Color[] var3, float var4, float var5, float var6) {
      MsdfRenderer.flushBatch();
      Wl.IIIIIlIl111I1lIl();
      Wl.lI11llll1I11II1("Resolution").l1I1IlllIlI(var1, var2);
      Wl.lI11llll1I11II1("Time").Illll1l1l1Il(var4);
      String[] var7 = new String[]{"ColorA", "ColorB", "ColorC", "ColorD"};

      for (int var8 = 0; var8 < var7.length; var8++) {
         Color var9 = var3[Math.min(var8, var3.length - 1)];
         Wl.lI11llll1I11II1(var7[var8]).l1I1lI1I11(var9.ll1Il1I111I1II11l1() / 255.0F, var9.I11l1III1l11l1llII() / 255.0F, var9.l111lIlll1l() / 255.0F);
      }

      Wl.lI11llll1I11II1("Energy").Illll1l1l1Il(var5);
      IIl1l1ll1I11IIlII1lIllIl();
      BufferBuilder var10 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      int var11 = Color.Sa.CosmeticsCatalog(var6).II11IllIIll1Ill1llIIlllIlI();
      var10.vertex(var0, 0.0F, 0.0F, 0.0F).color(var11);
      var10.vertex(var0, 0.0F, var2, 0.0F).color(var11);
      var10.vertex(var0, var1, var2, 0.0F).color(var11);
      var10.vertex(var0, var1, 0.0F, 0.0F).color(var11);
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var10.end());
      III1l1I1I1IIlIlll111Il1();
   }

   public final boolean l1I1IlllIlI(long var1, lIlll11l11l1l11lll111I1IllI.IllI1l1l1 var3) {
      return false;
   }

   public static void I1lIIII1III1lIlIl1l(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var5,
      Color var6
   ) {
      MsdfRenderer.flushBatch();
      Matrix4f var7 = var0;
      float var8 = 0.8F;
      VX.IIIIIlIl111I1lIl();
      VX.lI11llll1I11II1("Size").l1I1IlllIlI(var3, var4);
      VX.lI11llll1I11II1("Radius").I111IIll11l(var5.I1I1IIIlllI(), var5.llll1III1IIl(), var5.l11lII1I1II11I1111lIllII1IIIl(), var5.IIl11l1lll());
      VX.lI11llll1I11II1("Smoothness").Illll1l1l1Il(var8);
      II1Il11l111II11IIl(Wp, VX, var1, var2, 1.0F);
      IIl1l1ll1I11IIlII1lIllIl();
      float var9 = var1;
      float var10 = var2;
      float var11 = var3;
      float var12 = var4;
      BufferBuilder var13 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      var13.vertex(var7, var9, var10, 0.0F).color(var6.II11IllIIll1Ill1llIIlllIlI());
      var13.vertex(var7, var9, var10 + var12, 0.0F).color(var6.II11IllIIll1Ill1llIIlllIlI());
      var13.vertex(var7, var9 + var11, var10 + var12, 0.0F).color(var6.II11IllIIll1Ill1llIIlllIlI());
      var13.vertex(var7, var9 + var11, var10, 0.0F).color(var6.II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var13.end());
      III1l1I1I1IIlIlll111Il1();
   }

   private static float l1lll11l1l(float var0, float var1, float var2, float var3, float var4) {
      float var5 = 1.0F - var0;
      float var6 = var0 * var0;
      float var7 = var5 * var5;
      return var7 * var5 * var1 + 3.0F * var7 * var0 * var2 + 3.0F * var5 * var6 * var3 + var6 * var0 * var4;
   }

   public static void II1Il11l111II11IIl(Matrix4f var0, Vec2f var1, Vec2f var2, Color var3) {
      MsdfRenderer.flushBatch();

      try {
         Matrix4f var4 = var0;
         RenderState.lllllll1ll11I();
         RenderState.Il1IIlI1II1lIl11();
         RenderState.Il11l1Il11("core/position_color");
         RenderState.l11I11IIlIlI(1.0F);
         IIl1l1ll1I11IIlII1lIllIl();
         BufferBuilder var5 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
         var5.vertex(var4, var1.x, var1.y, 0.0F).color(var3.II11IllIIll1Ill1llIIlllIlI());
         var5.vertex(var4, var2.x, var2.y, 0.0F).color(var3.II11IllIIll1Ill1llIIlllIlI());
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var5.end());
         III1l1I1I1IIlIlll111Il1();
      } finally {
         RenderState.III11lIlI();
         RenderState.l11I11IIlIlI(1.0F);
      }
   }

   public static void lIIl11l111lIIl1ll(Matrix4f var0, float var1, float var2, float var3, float var4, Color var5) {
      MsdfRenderer.flushBatch();
      Matrix4f var6 = var0;
      RenderState.Il11l1Il11("core/position_color");
      IIl1l1ll1I11IIlII1lIllIl();
      BufferBuilder var7 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      var7.vertex(var6, var1, var2 + var4, 0.0F).color(var5.II11IllIIll1Ill1llIIlllIlI());
      var7.vertex(var6, var1 + var3, var2 + var4, 0.0F).color(var5.II11IllIIll1Ill1llIIlllIlI());
      var7.vertex(var6, var1 + var3, var2, 0.0F).color(var5.II11IllIIll1Ill1llIIlllIlI());
      var7.vertex(var6, var1, var2, 0.0F).color(var5.II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var7.end());
      III1l1I1I1IIlIlll111Il1();
   }

   public static void II1Il11l111II11IIl(Matrix4f var0, Identifier var1, float var2, float var3, float var4, float var5, Color var6) {
      MsdfRenderer.flushBatch();
      Matrix4f var7 = var0;
      RenderState.Il11l1Il11("core/position_tex_color");
      RenderState.II1Il11l111II11IIl(0, I111lIIlI1I1IIIl.l11II1IIl1IIlIll1IIl(var1), I111lIIlI1I1IIIl.IIl1IlII1III1IIl1IIl(var1));
      IIl1l1ll1I11IIlII1lIllIl();
      BufferBuilder var8 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
      var8.vertex(var7, var2, var3, 0.0F).texture(0.0F, 0.0F).color(var6.II11IllIIll1Ill1llIIlllIlI());
      var8.vertex(var7, var2, var3 + var5, 0.0F).texture(0.0F, 1.0F).color(var6.II11IllIIll1Ill1llIIlllIlI());
      var8.vertex(var7, var2 + var4, var3 + var5, 0.0F).texture(1.0F, 1.0F).color(var6.II11IllIIll1Ill1llIIlllIlI());
      var8.vertex(var7, var2 + var4, var3, 0.0F).texture(1.0F, 0.0F).color(var6.II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var8.end());
      III1l1I1I1IIlIlll111Il1();
      RenderState.II1Il11l111II11IIl(0, (GpuTextureView)null);
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var9,
      Color var10
   ) {
      float var11 = var3;
      float var12 = var4;
      if (!(var11 <= 0.0F) && !(var12 <= 0.0F) && var10.I1I111Il11l11lIlIll11I11l() != 0) {
         MsdfRenderer.flushBatch();

         try {
            float var13 = (float)Math.ceil(Math.max(0.0F, var7) * 1.5F + Math.max(0.0F, var8)) + 1.0F;
            float var14 = var1 + var5;
            float var15 = var2 + var6;
            float var16 = var14 - var13;
            float var17 = var15 - var13;
            float var18 = var11 + var13 * 2.0F;
            float var19 = var12 + var13 * 2.0F;
            Wb.IIIIIlIl111I1lIl();
            Wb.II1Il11l111II11IIl(var18, var19, var11, var12, var13, Math.max(0.0F, var7), var8, var9);
            IIl1l1ll1I11IIlII1lIllIl();
            BufferBuilder var20 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            var20.vertex(var0, var16, var17, 0.0F).color(var10.II11IllIIll1Ill1llIIlllIlI());
            var20.vertex(var0, var16, var17 + var19, 0.0F).color(var10.II11IllIIll1Ill1llIIlllIlI());
            var20.vertex(var0, var16 + var18, var17 + var19, 0.0F).color(var10.II11IllIIll1Ill1llIIlllIlI());
            var20.vertex(var0, var16 + var18, var17, 0.0F).color(var10.II11IllIIll1Ill1llIIlllIlI());
            l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var20.end());
         } finally {
            III1l1I1I1IIlIlll111Il1();
         }
      }
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var5,
      Color var6,
      boolean var7
   ) {
      if (II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getBlurPower() != 0.0F) {
         MsdfRenderer.flushBatch();
         if (var7) {
            II1Il11l111II11IIl(var0, var1, var2, var3, var4, 10.0F, 0.08F, var5, var6);
         } else {
            II1Il11l111II11IIl.l1I1IlllIlI().l1l1I1I1II1Il1l1lI().II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var6);
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void II1Il11l111II11IIl(float[] var0, I1Ill1ll1IIlIIIllIIlI var1, float var2, float var3, float var4) {
      if (var0 == null) {
         var1.lI11llll1I11II1("Tab").I111IIll11l(0.0F, 0.0F, 0.0F, 0.0F);
         var1.lI11llll1I11II1("TabRadius").Illll1l1l1Il(0.0F);
         var1.lI11llll1I11II1("MainHeight").Illll1l1l1Il(0.0F);
         var1.lI11llll1I11II1("Joint").Illll1l1l1Il(0.0F);
      } else {
         var1.lI11llll1I11II1("Tab").I111IIll11l(var0[0] - var2, var0[1] - var3, var0[2], var0[3]);
         var1.lI11llll1I11II1("TabRadius").Illll1l1l1Il(var0[4] * var4);
         var1.lI11llll1I11II1("MainHeight").Illll1l1l1Il(var0[5] - var3);
         var1.lI11llll1I11II1("Joint").Illll1l1l1Il(var0[6]);
      }
   }

   public static void l1I1IlllIlI(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      Color var7,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var8
   ) {
      if (Interface.hr.IllIl1Il1l()) {
         var1 -= 0.3F;
         var2 -= 0.3F;
         var3 += 0.6F;
         var4 += 0.6F;
         l1I1IlllIlI(var0, var1, var2, var6, var6, var5, var8, var7, 0.0F);
         l1I1IlllIlI(var0, var1 + var3 - var6, var2, var6, var6, var5, var8, var7, 1.0F);
         l1I1IlllIlI(var0, var1, var2 + var4 - var6, var6, var6, var5, var8, var7, 2.0F);
         l1I1IlllIlI(var0, var1 + var3 - var6, var2 + var4 - var6, var6, var6, var5, var8, var7, 3.0F);
      }
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0, Identifier var1, float var2, float var3, float var4, float var5, org.zenith.utility.render.display.base.lIIl11l111lIIl1ll var6
   ) {
      MsdfRenderer.flushBatch();
      RenderState.Il11l1Il11("core/position_tex_color");
      RenderState.II1Il11l111II11IIl(0, I111lIIlI1I1IIIl.l11II1IIl1IIlIll1IIl(var1), I111lIIlI1I1IIIl.IIl1IlII1III1IIl1IIl(var1));
      IIl1l1ll1I11IIlII1lIllIl();
      BufferBuilder var7 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
      var7.vertex(var0, var2, var3, 0.0F).texture(0.0F, 0.0F).color(var6.I1IIlIIIIIIll11llI1().II11IllIIll1Ill1llIIlllIlI());
      var7.vertex(var0, var2, var3 + var5, 0.0F).texture(0.0F, 1.0F).color(var6.lllIIlIIll1Il1II1l111().II11IllIIll1Ill1llIIlllIlI());
      var7.vertex(var0, var2 + var4, var3 + var5, 0.0F).texture(1.0F, 1.0F).color(var6.IIlIIl11I111IIl111l111IIl1I().II11IllIIll1Ill1llIIlllIlI());
      var7.vertex(var0, var2 + var4, var3, 0.0F).texture(1.0F, 0.0F).color(var6.l1l1IlI1I11I1ll().II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var7.end());
      III1l1I1I1IIlIlll111Il1();
      RenderState.II1Il11l111II11IIl(0, (GpuTextureView)null);
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var5,
      Color var6,
      Color var7,
      Color var8,
      Color var9
   ) {
      MsdfRenderer.flushBatch();
      Matrix4f var10 = var0;
      float var11 = 0.8F;
      Wm.IIIIIlIl111I1lIl();
      Wm.lI11llll1I11II1("Size").l1I1IlllIlI(var3, var4);
      Wm.lI11llll1I11II1("Radius").I111IIll11l(var5.I1I1IIIlllI(), var5.llll1III1IIl(), var5.l11lII1I1II11I1111lIllII1IIIl(), var5.IIl11l1lll());
      Wm.lI11llll1I11II1("Smoothness").Illll1l1l1Il(var11);
      Wm.lI11llll1I11II1("TopLeftColor")
         .I111IIll11l(
            var6.ll1Il1I111I1II11l1() / 255.0F, var6.I11l1III1l11l1llII() / 255.0F, var6.l111lIlll1l() / 255.0F, var6.I1I111Il11l11lIlIll11I11l() / 255.0F
         );
      Wm.lI11llll1I11II1("BottomLeftColor")
         .I111IIll11l(
            var7.ll1Il1I111I1II11l1() / 255.0F, var7.I11l1III1l11l1llII() / 255.0F, var7.l111lIlll1l() / 255.0F, var7.I1I111Il11l11lIlIll11I11l() / 255.0F
         );
      Wm.lI11llll1I11II1("BottomRightColor")
         .I111IIll11l(
            var8.ll1Il1I111I1II11l1() / 255.0F, var8.I11l1III1l11l1llII() / 255.0F, var8.l111lIlll1l() / 255.0F, var8.I1I111Il11l11lIlIll11I11l() / 255.0F
         );
      Wm.lI11llll1I11II1("TopRightColor")
         .I111IIll11l(
            var9.ll1Il1I111I1II11l1() / 255.0F, var9.I11l1III1l11l1llII() / 255.0F, var9.l111lIlll1l() / 255.0F, var9.I1I111Il11l11lIlIll11I11l() / 255.0F
         );
      IIl1l1ll1I11IIlII1lIllIl();
      float var12 = var1;
      float var13 = var2;
      float var14 = var3;
      float var15 = var4;
      BufferBuilder var16 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      var16.vertex(var10, var12, var13, 0.0F).color(var6.II11IllIIll1Ill1llIIlllIlI());
      var16.vertex(var10, var12, var13 + var15, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var16.vertex(var10, var12 + var14, var13 + var15, 0.0F).color(var8.II11IllIIll1Ill1llIIlllIlI());
      var16.vertex(var10, var12 + var14, var13, 0.0F).color(var9.II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var16.end());
      III1l1I1I1IIlIlll111Il1();
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var7,
      Color var8
   ) {
      var7 = new org.zenith.utility.render.display.base.II1Il11l111II11IIl(
         var7.I1I1IIIlllI() * var5 / 2.0F,
         var7.l11lII1I1II11I1111lIllII1IIIl() * var5 / 2.0F,
         var7.IIl11l1lll() * var5 / 2.0F,
         var7.llll1III1IIl() * var5 / 2.0F
      );
      float var9 = 1.5F;
      II1Il11l111II11IIl(
         var0,
         var1 - var9,
         var2 - var9,
         var3 + var9 * 2.0F,
         var4 + var9 * 2.0F,
         var7,
         var8,
         var8.I1I111Il11l11lIlIll11I11l() / 255.0F,
         var4 == 240.0F ? 100.0F : 50.0F,
         var8.IlI11I1llI1IIlIIIIlII1l1(255),
         1.0F,
         true,
         0.0F,
         var6,
         var5
      );
   }

   public static void l1lll11l1l(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7
   ) {
      l1I1IlllIlI(var0, var1, var2, var3, var4, var5, var6, var7, var7, var7, var7);
   }

   public static void III1l1I1I1IIlIlll111Il1() {
      RenderState.III11lIlI();
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      Identifier var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7,
      float var8,
      float var9,
      float var10,
      float var11
   ) {
      II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, false);
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      Color var8,
      Color var9,
      Color var10,
      Color var11
   ) {
      MsdfRenderer.flushBatch();
      Matrix4f var12 = var0;
      float var13 = 0.4F;
      float var14 = 0.4F;
      float var15 = Math.max(0.0F, Math.min(360.0F, var6));
      float var16 = Math.max(0.0F, Math.min(1.0F, var7));
      Wh.IIIIIlIl111I1lIl();
      Wh.lI11llll1I11II1("Size").l1I1IlllIlI(var3, var4);
      Wh.lI11llll1I11II1("Smoothness").l1I1IlllIlI(var13, var14);
      Wh.lI11llll1I11II1("Thickness").Illll1l1l1Il(var5);
      Wh.lI11llll1I11II1("ArcDegrees").Illll1l1l1Il(var15);
      Wh.lI11llll1I11II1("CapRoundness").Illll1l1l1Il(var16);
      IIl1l1ll1I11IIlII1lIllIl();
      float var17 = var1;
      float var18 = var2;
      float var19 = var3;
      float var20 = var4;
      BufferBuilder var21 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      var21.vertex(var12, var17, var18, 0.0F).color(var8.II11IllIIll1Ill1llIIlllIlI());
      var21.vertex(var12, var17, var18 + var20, 0.0F).color(var9.II11IllIIll1Ill1llIIlllIlI());
      var21.vertex(var12, var17 + var19, var18 + var20, 0.0F).color(var10.II11IllIIll1Ill1llIIlllIlI());
      var21.vertex(var12, var17 + var19, var18, 0.0F).color(var11.II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var21.end());
      III1l1I1I1IIlIlll111Il1();
   }

   public static void l1I1IlllIlI(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var5,
      org.zenith.utility.render.display.base.lIIl11l111lIIl1ll var6
   ) {
      II1Il11l111II11IIl(
         var0,
         var1,
         var2,
         var3,
         var4,
         var5,
         var6.I1IIlIIIIIIll11llI1(),
         var6.lllIIlIIll1Il1II1l111(),
         var6.IIlIIl11I111IIl111l111IIl1I(),
         var6.l1l1IlI1I11I1ll()
      );
   }

   public static void l1I1IlllIlI(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7,
      boolean var8,
      boolean var9
   ) {
      Matrix4f var10 = var0;
      if (var9 && Interface.hr.II11IIIlIIIlI()) {
         II1Il11l111II11IIl(
            var10,
            var1,
            var2,
            var3,
            var4,
            Interface.hr.III1lllIll(),
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(Interface.IlIll1l111II1I())
         );
      }

      if (var8) {
         II1Il11l111II11IIl(var10, var1, var2, var3, var4, var6, var7, Interface.hr.ll1lII11Il111I1IIll1I());
      }

      if (var9 && !Interface.hr.II11IIIlIIIlI()) {
         II1Il11l111II11IIl(
            var10,
            var1,
            var2,
            var3,
            var4,
            Interface.hr.III1lllIll(),
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(Interface.IlIll1l111II1I())
         );
      }
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      Color var7,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var8
   ) {
      var1 -= 0.3F;
      var2 -= 0.3F;
      var3 += 0.6F;
      var4 += 0.6F;
      l1I1IlllIlI(var0, var1, var2, var6, var6, var5, var8, var7, 0.0F);
      l1I1IlllIlI(var0, var1 + var3 - var6, var2, var6, var6, var5, var8, var7, 1.0F);
      l1I1IlllIlI(var0, var1, var2 + var4 - var6, var6, var6, var5, var8, var7, 2.0F);
      l1I1IlllIlI(var0, var1 + var3 - var6, var2 + var4 - var6, var6, var6, var5, var8, var7, 3.0F);
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      Identifier var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7
   ) {
      II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var6, var7, var7, var7, var7);
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0, float var1, float var2, float var3, float var4, int var5, org.zenith.utility.render.display.base.II1Il11l111II11IIl var6
   ) {
      Il11Il111I11lIl1I1I.II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var6, II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getGlowColor());
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      Identifier var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7,
      Color var8,
      Color var9,
      Color var10
   ) {
      MsdfRenderer.flushBatch();
      Matrix4f var11 = var0;
      float var12 = 0.8F;
      Wd.IIIIIlIl111I1lIl();
      RenderState.II1Il11l111II11IIl(0, I111lIIlI1I1IIIl.l11II1IIl1IIlIll1IIl(var1), I111lIIlI1I1IIIl.IIl1IlII1III1IIl1IIl(var1));
      Wd.lI11llll1I11II1("Size").l1I1IlllIlI(var4, var5);
      Wd.lI11llll1I11II1("Radius")
         .I111IIll11l(var6.I1I1IIIlllI() * 2.0F, var6.llll1III1IIl() * 2.0F, var6.l11lII1I1II11I1111lIllII1IIIl() * 2.0F, var6.IIl11l1lll() * 2.0F);
      Wd.lI11llll1I11II1("Smoothness").Illll1l1l1Il(var12);
      IIl1l1ll1I11IIlII1lIllIl();
      float var13 = var2;
      float var14 = var3;
      float var15 = var4;
      float var16 = var5;
      BufferBuilder var17 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
      var17.vertex(var11, var13, var14, 0.0F).texture(0.0F, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var17.vertex(var11, var13, var14 + var16, 0.0F).texture(0.0F, 1.0F).color(var8.II11IllIIll1Ill1llIIlllIlI());
      var17.vertex(var11, var13 + var15, var14 + var16, 0.0F).texture(1.0F, 1.0F).color(var9.II11IllIIll1Ill1llIIlllIlI());
      var17.vertex(var11, var13 + var15, var14, 0.0F).texture(1.0F, 0.0F).color(var10.II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var17.end());
      III1l1I1I1IIlIlll111Il1();
      RenderState.II1Il11l111II11IIl(0, (GpuTextureView)null);
   }

   public static void l1IIl11lI(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7
   ) {
      MsdfRenderer.flushBatch();
      Matrix4f var8 = var0;
      II1Il11l111II11IIl.l1I1IlllIlI().l1l1I1I1II1Il1l1lI().l1I1IlllIlI(var8, var1, var2, var3, var4, var6, var7);
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      org.zenith.utility.render.display.base.lIIl11l111lIIl1ll var7
   ) {
      l1I1IlllIlI(
         var0,
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7.I1IIlIIIIIIll11llI1(),
         var7.lllIIlIIll1Il1II1l111(),
         var7.IIlIIl11I111IIl111l111IIl1I(),
         var7.l1l1IlI1I11I1ll()
      );
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      org.zenith.utility.render.display.base.lIIl11l111lIIl1ll var8
   ) {
      II1Il11l111II11IIl(
         var0,
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8.I1IIlIIIIIIll11llI1(),
         var8.lllIIlIIll1Il1II1l111(),
         var8.IIlIIl11I111IIl111l111IIl1I(),
         var8.l1l1IlI1I11I1ll()
      );
   }

   public static void l1I1IlllIlI(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7,
      Color var8,
      Color var9,
      Color var10
   ) {
      MsdfRenderer.flushBatch();
      Matrix4f var11 = var0;
      float var12 = 0.4F;
      float var13 = 0.4F;
      if (var5 >= 0.15) {
         var12 = 0.6F;
         var13 = var12;
      }

      Wf.IIIIIlIl111I1lIl();
      Wf.lI11llll1I11II1("Size").l1I1IlllIlI(var3, var4);
      Wf.lI11llll1I11II1("Radius").I111IIll11l(var6.I1I1IIIlllI(), var6.llll1III1IIl(), var6.l11lII1I1II11I1111lIllII1IIIl(), var6.IIl11l1lll());
      Wf.lI11llll1I11II1("Smoothness").l1I1IlllIlI(var12, var13);
      Wf.lI11llll1I11II1("Thickness").Illll1l1l1Il(var5);
      IIl1l1ll1I11IIlII1lIllIl();
      float var14 = var1;
      float var15 = var2;
      float var16 = var3;
      float var17 = var4;
      BufferBuilder var18 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      var18.vertex(var11, var14, var15, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var18.vertex(var11, var14, var15 + var17, 0.0F).color(var8.II11IllIIll1Ill1llIIlllIlI());
      var18.vertex(var11, var14 + var16, var15 + var17, 0.0F).color(var9.II11IllIIll1Ill1llIIlllIlI());
      var18.vertex(var11, var14 + var16, var15, 0.0F).color(var10.II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var18.end());
      III1l1I1I1IIlIlll111Il1();
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      GpuTextureView var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7,
      float var8,
      float var9,
      float var10,
      float var11
   ) {
      MsdfRenderer.flushBatch();
      Matrix4f var12 = var0;
      float var13 = 0.8F;
      Wd.IIIIIlIl111I1lIl();
      RenderState.II1Il11l111II11IIl(0, var1);
      Wd.lI11llll1I11II1("Size").l1I1IlllIlI(var4, var5);
      Wd.lI11llll1I11II1("Radius").I111IIll11l(var6.I1I1IIIlllI(), var6.llll1III1IIl(), var6.l11lII1I1II11I1111lIllII1IIIl(), var6.IIl11l1lll());
      Wd.lI11llll1I11II1("Smoothness").Illll1l1l1Il(var13);
      IIl1l1ll1I11IIlII1lIllIl();
      float var14 = var2;
      float var15 = var3;
      float var16 = var4;
      float var17 = var5;
      BufferBuilder var18 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
      var18.vertex(var12, var14, var15, 0.0F).texture(var8, var9).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var18.vertex(var12, var14, var15 + var17, 0.0F).texture(var8, var11).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var18.vertex(var12, var14 + var16, var15 + var17, 0.0F).texture(var10, var11).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var18.vertex(var12, var14 + var16, var15, 0.0F).texture(var10, var9).color(var7.II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var18.end());
      III1l1I1I1IIlIlll111Il1();
      RenderState.II1Il11l111II11IIl(0, (GpuTextureView)null);
   }

   public static String IIl1l1ll1I11IIlII1lIllIl_R1() {
      return null;
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      Identifier var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      Color var10
   ) {
      MsdfRenderer.flushBatch();
      RenderState.lllllll1ll11I();
      RenderState.Il1IIlI1II1lIl11();
      int var11 = var10.II11IllIIll1Ill1llIIlllIlI();
      Matrix4f var12 = var0;
      float var13 = var2 + var4;
      float var14 = var3 + var5;
      RenderState.Il11l1Il11("core/position_tex_color");
      RenderState.II1Il11l111II11IIl(0, I111lIIlI1I1IIIl.l11II1IIl1IIlIll1IIl(var1), I111lIIlI1I1IIIl.IIl1IlII1III1IIl1IIl(var1));
      BufferBuilder var15 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
      var15.vertex(var12, var2, var3, 0.0F).texture(var6, var8).color(var11);
      var15.vertex(var12, var2, var14, 0.0F).texture(var6, var9).color(var11);
      var15.vertex(var12, var13, var14, 0.0F).texture(var7, var9).color(var11);
      var15.vertex(var12, var13, var3, 0.0F).texture(var7, var8).color(var11);
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var15.end());
      III1l1I1I1IIlIlll111Il1();
      RenderState.II1Il11l111II11IIl(0, (GpuTextureView)null);
      RenderState.III11lIlI();
   }

   private static void II1Il11l111II11IIl(
      Matrix4f var0,
      Identifier var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7,
      float var8,
      float var9,
      float var10,
      float var11,
      boolean var12
   ) {
      MsdfRenderer.flushBatch();
      Matrix4f var13 = var0;
      float var14 = 0.8F;
      Wd.IIIIIlIl111I1lIl();
      RenderState.II1Il11l111II11IIl(0, I111lIIlI1I1IIIl.l11II1IIl1IIlIll1IIl(var1), I111lIIlI1I1IIIl.IIl1IlII1III1IIl1IIl(var1));
      Wd.lI11llll1I11II1("Size").l1I1IlllIlI(var4, var5);
      Wd.lI11llll1I11II1("Radius").I111IIll11l(var6.I1I1IIIlllI(), var6.llll1III1IIl(), var6.l11lII1I1II11I1111lIllII1IIIl(), var6.IIl11l1lll());
      Wd.lI11llll1I11II1("Smoothness").Illll1l1l1Il(var14);
      IIl1l1ll1I11IIlII1lIllIl();
      if (var12) {
         RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ZERO, DestFactor.ONE);
      }

      float var15 = var2;
      float var16 = var3;
      float var17 = var4;
      float var18 = var5;
      BufferBuilder var19 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
      var19.vertex(var13, var15, var16, 0.0F).texture(var8, var9).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var19.vertex(var13, var15, var16 + var18, 0.0F).texture(var8, var11).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var19.vertex(var13, var15 + var17, var16 + var18, 0.0F).texture(var10, var11).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var19.vertex(var13, var15 + var17, var16, 0.0F).texture(var10, var9).color(var7.II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var19.end());
      if (var12) {
         RenderState.Il1IIlI1II1lIl11();
      }

      III1l1I1I1IIlIlll111Il1();
      RenderState.II1Il11l111II11IIl(0, (GpuTextureView)null);
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0, org.zenith.utility.render.display.base.l1lll11l1l var1, float var2, float var3, float var4, float var5, Color var6
   ) {
      II1Il11l111II11IIl(var0, var1.l1111l1lIIlIllIllII1l(), var2, var3, var4, var5, 0.0F, 1.0F, 0.0F, 1.0F, var6);
   }

   public static void II1Il11l111II11IIl(Matrix4f var0, Vec2f var1, Vec2f var2, Vec2f var3, Vec2f var4, Color var5, int var6) {
      MsdfRenderer.flushBatch();

      try {
         Matrix4f var7 = var0;
         RenderState.lllllll1ll11I();
         RenderState.Il1IIlI1II1lIl11();
         RenderState.Il11l1Il11("core/position_color");
         RenderState.l11I11IIlIlI(1.0F);
         IIl1l1ll1I11IIlII1lIllIl();
         BufferBuilder var8 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);

         for (int var9 = 0; var9 <= var6; var9++) {
            float var10 = (float)var9 / var6;
            float var11 = (float)lIlIIlI1IlllI11.l1lll11l1l(var10, var1.x, var2.x, var3.x, var4.x);
            float var12 = (float)lIlIIlI1IlllI11.l1lll11l1l(var10, var1.y, var2.y, var3.y, var4.y);
            var8.vertex(var7, var11, var12, 0.0F).color(var5.II11IllIIll1Ill1llIIlllIlI());
         }

         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var8.end());
         III1l1I1I1IIlIlll111Il1();
      } finally {
         RenderState.III11lIlI();
         RenderState.l11I11IIlIlI(1.0F);
      }
   }

   public static void lIIl11l111lIIl1ll(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7
   ) {
      l1I1IlllIlI(
         var0,
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         (Interface.hr.lIIl11111IIlI1lI1Il1I11lI1() || Interface.hr.ll1lII11Il111I1IIll1I()) && Wo,
         Interface.hr.lI11IIlII1l11IIll11lllI()
      );
   }

   public static void l1I1IlllIlI(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7
   ) {
      MsdfRenderer.flushBatch();
      Matrix4f var8 = var0;
      float var9 = 0.8F;
      Wc.IIIIIlIl111I1lIl();
      Wc.lI11llll1I11II1("Size").l1I1IlllIlI(var3, var4);
      Wc.lI11llll1I11II1("Radius")
         .I111IIll11l(
            var6.I1I1IIIlllI() * var5 / 2.0F,
            var6.llll1III1IIl() * var5 / 2.0F,
            var6.l11lII1I1II11I1111lIllII1IIIl() * var5 / 2.0F,
            var6.IIl11l1lll() * var5 / 2.0F
         );
      Wc.lI11llll1I11II1("Smoothness").Illll1l1l1Il(var9);
      Wc.lI11llll1I11II1("CornerSmoothness").Illll1l1l1Il(var5);
      IIl1l1ll1I11IIlII1lIllIl();
      float var10 = var1;
      float var11 = var2;
      float var12 = var3;
      float var13 = var4;
      BufferBuilder var14 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      var14.vertex(var8, var10, var11, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var14.vertex(var8, var10, var11 + var13, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var14.vertex(var8, var10 + var12, var11 + var13, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var14.vertex(var8, var10 + var12, var11, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var14.end());
      III1l1I1I1IIlIlll111Il1();
   }

   public static void IllI1l1l1(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7
   ) {
      MsdfRenderer.flushBatch();
      Matrix4f var8 = var0;
      float var9 = 0.8F;
      Wj.IIIIIlIl111I1lIl();
      Wj.lI11llll1I11II1("Size").l1I1IlllIlI(var3, var4);
      Wj.lI11llll1I11II1("Radius").I111IIll11l(var6.I1I1IIIlllI(), var6.llll1III1IIl(), var6.l11lII1I1II11I1111lIllII1IIIl(), var6.IIl11l1lll());
      Wj.lI11llll1I11II1("Smoothness").Illll1l1l1Il(var9);
      Wj.lI11llll1I11II1("Progress").Illll1l1l1Il(var5);
      Wj.lI11llll1I11II1("StripeWidth").Illll1l1l1Il(0.0F);
      Wj.lI11llll1I11II1("Fade").Illll1l1l1Il(0.5F);
      IIl1l1ll1I11IIlII1lIllIl();
      float var10 = var1;
      float var11 = var2;
      float var12 = var3;
      float var13 = var4;
      BufferBuilder var14 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      var14.vertex(var8, var10, var11, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var14.vertex(var8, var10, var11 + var13, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var14.vertex(var8, var10 + var12, var11 + var13, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var14.vertex(var8, var10 + var12, var11, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var14.end());
      III1l1I1I1IIlIlll111Il1();
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      Identifier var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      org.zenith.utility.render.display.base.lIIl11l111lIIl1ll var7
   ) {
      II1Il11l111II11IIl(
         var0,
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7.I1IIlIIIIIIll11llI1(),
         var7.lllIIlIIll1Il1II1l111(),
         var7.IIlIIl11I111IIl111l111IIl1I(),
         var7.l1l1IlI1I11I1ll()
      );
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var5,
      Color var6,
      float var7,
      float var8,
      Color var9,
      float var10,
      boolean var11,
      float var12,
      float var13,
      float var14
   ) {
      MsdfRenderer.flushBatch();
      IIl1l1ll1I11IIlII1lIllIl();
      RenderState.IlI1I1llIIlI();
      RenderState.l1I1IlllIlI(0, Wn != null ? Wn : II1Il11l111II11IIl.l1I1IlllIlI().l1l1I1I1II1Il1l1lI().lI1lIl1Il1II1().getColorAttachmentView());
      Wi.IIIIIlIl111I1lIl();
      Wi.lI11llll1I11II1("GlobalAlpha").Illll1l1l1Il(var7);
      Wi.lI11llll1I11II1("Size").l1I1IlllIlI(var3, var4);
      Wi.lI11llll1I11II1("Radius").I111IIll11l(var5.I1I1IIIlllI(), var5.llll1III1IIl(), var5.l11lII1I1II11I1111lIllII1IIIl(), var5.IIl11l1lll());
      Wi.lI11llll1I11II1("Smoothness").Illll1l1l1Il(1.0F);
      Wi.lI11llll1I11II1("FresnelPower").Illll1l1l1Il(var8);
      Wi.lI11llll1I11II1("FresnelColor").l1I1lI1I11(var9.ll1Il1I111I1II11l1() / 255.0F, var9.I11l1III1l11l1llII() / 255.0F, var9.l111lIlll1l() / 255.0F);
      Wi.lI11llll1I11II1("FresnelAlpha").Illll1l1l1Il(var9.I1I111Il11l11lIlIll11I11l() / 255.0F);
      Wi.lI11llll1I11II1("BaseAlpha").Illll1l1l1Il(var10);
      Wi.lI11llll1I11II1("FresnelInvert").set(var11 ? 1 : 0);
      Wi.lI11llll1I11II1("FresnelMix").Illll1l1l1Il(var12);
      Wi.lI11llll1I11II1("DistortStrength").Illll1l1l1Il(var13);
      Wi.lI11llll1I11II1("Time").Illll1l1l1Il((float)(System.currentTimeMillis() % 1000000L) / 1000.0F);
      Color var15 = Interface.hr.l11IIll1l1l1111IllllIlI();
      Wi.lI11llll1I11II1("GlareColor").l1I1lI1I11(var15.ll1Il1I111I1II11l1() / 255.0F, var15.I11l1III1l11l1llII() / 255.0F, var15.l111lIlll1l() / 255.0F);
      Wi.lI11llll1I11II1("GlareAlpha").Illll1l1l1Il(var15.I1I111Il11l11lIlIll11I11l() / 255.0F);
      Wi.lI11llll1I11II1("GlareSpeed").Illll1l1l1Il(Interface.hr.II1l1II11lIII11Il());
      Wi.lI11llll1I11II1("GlareMode").Illll1l1l1Il(Interface.hr.l1lllllll1lI1l1lIlIl());
      Wi.lI11llll1I11II1("GlareTexture").Illll1l1l1Il(Interface.hr.lIIIlIII11I1l());
      Wi.lI11llll1I11II1("CornerSmoothness").Illll1l1l1Il(var14);
      II1Il11l111II11IIl(Wp, Wi, var1, var2, var14 / 2.0F);
      int var16 = GD.getScaledWidth();
      int var17 = GD.getScaledHeight();
      float var18 = var1 / var16;
      float var19 = (var17 - var2 - var4) / var17;
      float var20 = var3 / var16;
      float var21 = var4 / var17;
      BufferBuilder var22 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
      var22.vertex(var0, var1, var2, 0.0F).texture(var18, var19 + var21).color(var6.II11IllIIll1Ill1llIIlllIlI());
      var22.vertex(var0, var1, var2 + var4, 0.0F).texture(var18, var19).color(var6.II11IllIIll1Ill1llIIlllIlI());
      var22.vertex(var0, var1 + var3, var2 + var4, 0.0F).texture(var18 + var20, var19).color(var6.II11IllIIll1Ill1llIIlllIlI());
      var22.vertex(var0, var1 + var3, var2, 0.0F).texture(var18 + var20, var19 + var21).color(var6.II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var22.end());
      RenderState.ll1lII1l1I1IlIl1II1(0, 0);
      RenderState.lIllllll1I11IIIlllI11Il11l1();
      III1l1I1I1IIlIlll111Il1();
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      Identifier var1,
      float var2,
      float var3,
      float var4,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var5,
      Color var6
   ) {
      II1Il11l111II11IIl(var0, var1, var2, var3, var4, var4, var5, var6, 0.125F, 0.125F, 0.25F, 0.25F);
   }

   public static void I1lIIII1III1lIlIl1l(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7
   ) {
      MsdfRenderer.flushBatch();
      Matrix4f var8 = var0;
      VX.IIIIIlIl111I1lIl();
      VX.lI11llll1I11II1("Size").l1I1IlllIlI(var3, var4);
      VX.lI11llll1I11II1("Radius")
         .I111IIll11l(var6.I1I1IIIlllI() * 3.0F, var6.llll1III1IIl() * 3.0F, var6.l11lII1I1II11I1111lIllII1IIIl() * 3.0F, var6.IIl11l1lll() * 3.0F);
      VX.lI11llll1I11II1("Smoothness").Illll1l1l1Il(var5);
      IIl1l1ll1I11IIlII1lIllIl();
      float var9 = -var5 / 2.0F + var5 * 2.0F;
      float var10 = var5 / 2.0F + var5;
      float var11 = var1 - var9 / 2.0F;
      float var12 = var2 - var10 / 2.0F;
      float var13 = var3 + var9;
      float var14 = var4 + var10;
      BufferBuilder var15 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      var15.vertex(var8, var11, var12, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var15.vertex(var8, var11, var12 + var14, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var15.vertex(var8, var11 + var13, var12 + var14, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      var15.vertex(var8, var11 + var13, var12, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var15.end());
      III1l1I1I1IIlIlll111Il1();
   }

   public static void l1I1IlllIlI(
      Matrix4f var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, Color var8
   ) {
      II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var6, var7, var8, var8, var8, var8);
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0, Identifier var1, float var2, float var3, float var4, float var5, org.zenith.utility.render.display.base.II1Il11l111II11IIl var6
   ) {
      II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var6, Color.Sa);
   }

   @Generated
   private IlI111l1l1IlllIIl111I1Il1IIl() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
