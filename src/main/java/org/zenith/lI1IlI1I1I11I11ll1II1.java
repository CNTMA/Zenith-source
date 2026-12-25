package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import org.joml.Matrix4f;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.base.font.ResourceProvider;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.modules.impl.render.Menu;

public class lI1IlI1I1I11I11ll1II1 implements Globals {
   private static final int Nq = 2;
   private static final float[] Nr = new float[]{0.5F, 1.0F, 1.5F, 2.0F, 2.5F, 3.0F};
   private SimpleFramebuffer fbo;
   private SimpleFramebuffer Ns;
   private SimpleFramebuffer tempFbo;
   private I1Ill1ll1IIlIIIllIIlI Nt;
   private I1Ill1ll1IIlIIIllIIlI Nu;
   private I1Ill1ll1IIlIIIllIIlI Nv;
   private I1Ill1ll1IIlIIIllIIlI Nw;
   private int Nx = 0;
   private int Ny = 0;
   private boolean Nz = true;
   private static final int __avt = __aetherealVaultGate();

   private void II1Il11l111II11IIl(
      Framebuffer var1,
      Matrix4f var2,
      float var3,
      float var4,
      float var5,
      float var6,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var7,
      Color var8
   ) {
      if (var1 != null) {
         if (this.Nu == null) {
            this.Nu = new I1Ill1ll1IIlIIIllIIlI(ResourceProvider.getShaderIdentifier("wtf/data"), VertexFormats.POSITION_COLOR);
         }

         if (this.isShaderReady(this.Nu)) {
            RenderState.lllllll1ll11I();
            RenderState.Il1IIlI1II1lIl11();
            RenderState.IlI1I1llIIlI();

            try {
               RenderState.l1I1IlllIlI(0, IlI1I11I1II111.lIIl11l111lIIl1ll(var1));
               I1Ill1ll1IIlIIIllIIlI var9 = this.Nu.IIIIIlIl111I1lIl();
               if (var9 != null) {
                  var9.lI11llll1I11II1("Size").l1I1IlllIlI(var5, var6);
                  var9.lI11llll1I11II1("Radius").I111IIll11l(var7.I1I1IIIlllI(), var7.llll1III1IIl(), var7.l11lII1I1II11I1111lIllII1IIIl(), var7.IIl11l1lll());
                  var9.lI11llll1I11II1("Smoothness").Illll1l1l1Il(0.01F);
                  BufferBuilder var10 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                  var10.vertex(var2, var3, var4, 0.0F).color(var8.II11IllIIll1Ill1llIIlllIlI());
                  var10.vertex(var2, var3, var4 + var6, 0.0F).color(var8.II11IllIIll1Ill1llIIlllIlI());
                  var10.vertex(var2, var3 + var5, var4 + var6, 0.0F).color(var8.II11IllIIll1Ill1llIIlllIlI());
                  var10.vertex(var2, var3 + var5, var4, 0.0F).color(var8.II11IllIIll1Ill1llIIlllIlI());
                  l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var10.end());
                  return;
               }
            } finally {
               RenderState.ll1I1l1IlIl1111l111l1111lIl(0);
               RenderState.lIllllll1I11IIIlllI11Il11l1();
               RenderState.III11lIlI();
            }
         }
      }
   }

   public lI1IlI1I1I11I11ll1II1() {
      EventManager.register(this);
   }

   private void downsample(Framebuffer var1, Framebuffer var2) {
      IlI1I11I1II111.II1Il11l111II11IIl(IlI1I11I1II111.lIIl11l111lIIl1ll(var1), var2);
   }

   private void II1Il11l111II11IIl(I1Ill1ll1IIlIIIllIIlI var1, lI1IlI1I1I11I11ll1II1.l1I1IlllIlI var2) {
      float[] var3 = var2.I11IIllIIIIl();
      if (var3 == null) {
         var1.lI11llll1I11II1("Tab").I111IIll11l(0.0F, 0.0F, 0.0F, 0.0F);
         var1.lI11llll1I11II1("TabRadius").Illll1l1l1Il(0.0F);
         var1.lI11llll1I11II1("MainHeight").Illll1l1l1Il(0.0F);
         var1.lI11llll1I11II1("Joint").Illll1l1l1Il(0.0F);
      } else {
         float var4 = var2.l1I11IlIIlI1I1();
         float var5 = var2.IIIIII1l11111I1I();
         float var6 = var2.lIIIIl1lIl11I1l1I1lIllIl_R1() / 2.0F;
         var1.lI11llll1I11II1("Tab").I111IIll11l(var3[0] - var4, var3[1] - var5, var3[2], var3[3]);
         var1.lI11llll1I11II1("TabRadius").Illll1l1l1Il(var3[4] * var6);
         var1.lI11llll1I11II1("MainHeight").Illll1l1l1Il(var3[5] - var5);
         var1.lI11llll1I11II1("Joint").Illll1l1l1Il(var3[6]);
      }
   }

   private void II1Il11l111II11IIl(Framebuffer var1, List<lI1IlI1I1I11I11ll1II1.II1Il11l111II11IIl> var2) {
      if (var1 != null && !var2.isEmpty()) {
         if (this.Nv == null) {
            this.Nv = new I1Ill1ll1IIlIIIllIIlI(ResourceProvider.getShaderIdentifier("batch_wtf/data"), VertexFormats.POSITION_TEXTURE_COLOR);
         }

         if (!this.isShaderReady(this.Nv)) {
            for (lI1IlI1I1I11I11ll1II1.II1Il11l111II11IIl var10 : var2) {
               this.II1Il11l111II11IIl(var1, var10.NA, var10.NB, var10.NC, var10.ND, var10.NF, var10.NG, var10.NH);
            }
         } else {
            RenderState.lllllll1ll11I();
            RenderState.Il1IIlI1II1lIl11();
            RenderState.IlI1I1llIIlI();
            RenderState.l1I1IlllIlI(0, IlI1I11I1II111.lIIl11l111lIIl1ll(var1));

            try {
               int var3 = 0;

               while (var3 < var2.size()) {
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl var4 = ((lI1IlI1I1I11I11ll1II1.II1Il11l111II11IIl)var2.get(var3)).NG;
                  int var5 = var3 + 1;

                  while (var5 < var2.size() && this.II1Il11l111II11IIl(var4, ((lI1IlI1I1I11I11ll1II1.II1Il11l111II11IIl)var2.get(var5)).NG)) {
                     var5++;
                  }

                  this.II1Il11l111II11IIl(var2, var3, var5, var4);
                  var3 = var5;
               }
            } finally {
               RenderState.ll1I1l1IlIl1111l111l1111lIl(0);
               RenderState.lIllllll1I11IIIlllI11Il11l1();
               RenderState.III11lIlI();
            }
         }
      }
   }

   public void II1Il11l111II11IIl(
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7
   ) {
      this.II1Il11l111II11IIl(this.fbo, var1, var2, var3, var4, var5, var6, var7);
   }

   private void II1Il11l111II11IIl(Framebuffer var1) {
      int var2 = this.ll1IlIIIII11l(var1.textureWidth);
      int var3 = this.ll1IlIIIII11l(var1.textureHeight);
      if (this.fbo == null) {
         this.fbo = this.IlI11II1l1Ill1lllIl1(var2, var3);
      }

      if (this.fbo.textureWidth != var2 || this.fbo.textureHeight != var3) {
         this.II1Il11l111II11IIl(this.fbo, var2, var3);
      }
   }

   private void II1Il11l111II11IIl(SimpleFramebuffer var1, int var2, int var3) {
      IlI1I11I1II111.II1Il11l111II11IIl(var1, var2, var3);
   }

   public void ll1lII1l1I1IlIl1II1(List<lI1IlI1I1I11I11ll1II1.II1Il11l111II11IIl> var1) {
      MsdfRenderer.flushBatch();
      this.II1Il11l111II11IIl(this.fbo, var1);
   }

   @EventTarget(0)
   public void onRenderScreen(RenderScreenEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (GC.getShaderLoader() != null
         && (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getBlurPower() != 0.0F || Interface.hr.ll1lII11Il111I1IIll1I())) {
         Framebuffer var2 = GC.getFramebuffer();
         this.II1Il11l111II11IIl(var2);
         if (this.Nx % 3 == 0) {
            float var3 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getBlurPower();
            if (var3 == 0.0F) {
               return;
            }

            this.II1Il11l111II11IIl(this.fbo, l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.II1IlI1l11I1llI11IllI1lI1l().getMatrices()), var3);
            this.Nx = 0;
         }
      }
   }

   public void IllI1l1l1(org.zenith.utility.render.display.base.Animation var1) {
      if (__avt == 23070) {
         if (GC.world == null && this.Nx == 0 && this.fbo != null && GC.getShaderLoader() != null) {
            float var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getBlurPower();
            if (var2 != 0.0F) {
               this.II1Il11l111II11IIl(this.fbo, l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()), var2);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(
      List<lI1IlI1I1I11I11ll1II1.II1Il11l111II11IIl> var1, int var2, int var3, org.zenith.utility.render.display.base.II1Il11l111II11IIl var4
   ) {
      I1Ill1ll1IIlIIIllIIlI var5 = this.Nv.IIIIIlIl111I1lIl();
      if (var5 != null) {
         var5.lI11llll1I11II1("Radius").I111IIll11l(var4.I1I1IIIlllI(), var4.llll1III1IIl(), var4.l11lII1I1II11I1111lIllII1IIIl(), var4.IIl11l1lll());
         var5.lI11llll1I11II1("Smoothness").Illll1l1l1Il(0.01F);
         BufferBuilder var6 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

         for (int var7 = var2; var7 < var3; var7++) {
            this.II1Il11l111II11IIl(var6, (lI1IlI1I1I11I11ll1II1.II1Il11l111II11IIl)var1.get(var7));
         }

         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var6.end());
      }
   }

   public void lll1II1IIII1111IIl111Il1II1I1() {
      this.Nx++;
      this.Ny++;
   }

   public void l1I1IlllIlI(
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7
   ) {
      this.Nz = true;
      Framebuffer var8 = GC.getFramebuffer();
      this.l1I1IlllIlI(var8);
      this.II1Il11l111II11IIl(this.Ns, var1, var2, var3, var4, var5, var6, var7);
   }

   public void llI1lIII(List<lI1IlI1I1I11I11ll1II1.l1I1IlllIlI> var1) {
      if (this.fbo != null && !var1.isEmpty()) {
         MsdfRenderer.flushBatch();
         if (this.Nw == null) {
            this.Nw = new I1Ill1ll1IIlIIIllIIlI(ResourceProvider.getShaderIdentifier("batch_glass/data"), VertexFormats.POSITION_TEXTURE_COLOR);
         }

         if (!this.isShaderReady(this.Nw)) {
            for (lI1IlI1I1I11I11ll1II1.l1I1IlllIlI var9 : var1) {
               IlI111l1l1IlllIIl111I1Il1IIl.Wp = var9.I11IIllIIIIl();
               IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(
                  var9.l1IllIIllIlI1111I(),
                  var9.WeatherRenderer(),
                  var9.WeatherPresets(),
                  var9.width(),
                  var9.height(),
                  var9.lIIIIl1lIl11I1l1I1lIllIl_R1(),
                  var9.IIl1l1IIlllII11I1lII111I11lIl1(),
                  var9.Il11llll1I1l1l1llI(),
                  var9.color()
               );
               IlI111l1l1IlllIIl111I1Il1IIl.Wp = null;
            }
         } else {
            RenderState.lllllll1ll11I();
            RenderState.Il1IIlI1II1lIl11();
            RenderState.IlI1I1llIIlI();
            RenderState.l1I1IlllIlI(0, IlI1I11I1II111.lIIl11l111lIIl1ll(this.fbo));

            try {
               int var2 = 0;

               while (var2 < var1.size()) {
                  lI1IlI1I1I11I11ll1II1.l1I1IlllIlI var3 = (lI1IlI1I1I11I11ll1II1.l1I1IlllIlI)var1.get(var2);
                  int var4 = var2 + 1;

                  while (var4 < var1.size() && this.II1Il11l111II11IIl(var3, (lI1IlI1I1I11I11ll1II1.l1I1IlllIlI)var1.get(var4))) {
                     var4++;
                  }

                  this.II1Il11l111II11IIl(var1, var2, var4, var3);
                  var2 = var4;
               }
            } finally {
               RenderState.ll1I1l1IlIl1111l111l1111lIl(0);
               RenderState.lIllllll1I11IIIlllI11Il11l1();
               RenderState.III11lIlI();
            }
         }
      }
   }

   private boolean lIlI11I1lIIlI1l() {
      return Menu.iH.lIIl11II11lIl1()
         && (
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().isClosing()
               || org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().isElementSwapBlurActive()
         );
   }

   private SimpleFramebuffer IlI11II1l1Ill1lllIl1(int var1, int var2) {
      return IlI1I11I1II111.II1Il11l111II11IIl("zenith blur", var1, var2, false);
   }

   private boolean isShaderReady(I1Ill1ll1IIlIIIllIIlI var1) {
      return var1 != null && var1.ZN == null;
   }

   private void II1Il11l111II11IIl(List<lI1IlI1I1I11I11ll1II1.l1I1IlllIlI> var1, int var2, int var3, lI1IlI1I1I11I11ll1II1.l1I1IlllIlI var4) {
      I1Ill1ll1IIlIIIllIIlI var5 = this.Nw.IIIIIlIl111I1lIl();
      if (var5 != null) {
         org.zenith.utility.render.display.base.II1Il11l111II11IIl var6 = var4.llllllIlIIlIll11ll11ll1llll1();
         var5.lI11llll1I11II1("Radius").I111IIll11l(var6.I1I1IIIlllI(), var6.llll1III1IIl(), var6.l11lII1I1II11I1111lIllII1IIIl(), var6.IIl11l1lll());
         var5.lI11llll1I11II1("Smoothness").Illll1l1l1Il(1.0F);
         var5.lI11llll1I11II1("CornerSmoothness").Illll1l1l1Il(var4.lIIIIl1lIl11I1l1I1lIllIl_R1());
         var5.lI11llll1I11II1("FresnelPower").Illll1l1l1Il(var4.I11l1lI1l111llII1111l1());
         var5.lI11llll1I11II1("FresnelAlpha").Illll1l1l1Il(1.0F);
         var5.lI11llll1I11II1("BaseAlpha").Illll1l1l1Il(1.0F);
         var5.lI11llll1I11II1("FresnelInvert").set(1);
         var5.lI11llll1I11II1("FresnelMix").Illll1l1l1Il(0.0F);
         var5.lI11llll1I11II1("DistortStrength").Illll1l1l1Il(var4.IIl1l1IIlllII11I1lII111I11lIl1());
         var5.lI11llll1I11II1("Time").Illll1l1l1Il((float)(System.currentTimeMillis() % 1000000L) / 1000.0F);
         Color var7 = Interface.hr.l11IIll1l1l1111IllllIlI();
         var5.lI11llll1I11II1("GlareColor").l1I1lI1I11(var7.ll1Il1I111I1II11l1() / 255.0F, var7.I11l1III1l11l1llII() / 255.0F, var7.l111lIlll1l() / 255.0F);
         var5.lI11llll1I11II1("GlareAlpha").Illll1l1l1Il(var7.I1I111Il11l11lIlIll11I11l() / 255.0F);
         var5.lI11llll1I11II1("GlareSpeed").Illll1l1l1Il(Interface.hr.II1l1II11lIII11Il());
         var5.lI11llll1I11II1("GlareMode").Illll1l1l1Il(Interface.hr.l1lllllll1lI1l1lIlIl());
         var5.lI11llll1I11II1("GlareTexture").Illll1l1l1Il(Interface.hr.lIIIlIII11I1l());
         this.II1Il11l111II11IIl(var5, var4);
         BufferBuilder var8 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

         for (int var9 = var2; var9 < var3; var9++) {
            lI1IlI1I1I11I11ll1II1.l1I1IlllIlI var10 = (lI1IlI1I1I11I11ll1II1.l1I1IlllIlI)var1.get(var9);
            int var11 = var10.color().II11IllIIll1Ill1llIIlllIlI();
            float var12 = var10.l1I11IlIIlI1I1();
            float var13 = var10.IIIIII1l11111I1I();
            float var14 = var10.Il1I11I1IlllIII1();
            float var15 = var10.lIIl1IIll111I();
            float var16 = var12 + var14;
            float var17 = var13 + var15;
            var8.vertex(var10.l1IllIIllIlI1111I(), var12, var13, 0.0F).texture(var14, var15).color(var11);
            var8.vertex(var10.l1IllIIllIlI1111I(), var12, var17, 0.0F).texture(var14, var15).color(var11);
            var8.vertex(var10.l1IllIIllIlI1111I(), var16, var17, 0.0F).texture(var14, var15).color(var11);
            var8.vertex(var10.l1IllIIllIlI1111I(), var16, var13, 0.0F).texture(var14, var15).color(var11);
         }

         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var8.end());
      }
   }

   private int ll1IlIIIII11l(int var1) {
      return Math.max(1, var1 / 2);
   }

   private boolean II1Il11l111II11IIl(
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var1, org.zenith.utility.render.display.base.II1Il11l111II11IIl var2
   ) {
      return var1.I1I1IIIlllI() == var2.I1I1IIIlllI()
         && var1.llll1III1IIl() == var2.llll1III1IIl()
         && var1.l11lII1I1II11I1111lIllII1IIIl() == var2.l11lII1I1II11I1111lIllII1IIIl()
         && var1.IIl11l1lll() == var2.IIl11l1lll();
   }

   @Generated
   public SimpleFramebuffer lI1lIl1Il1II1() {
      return this.fbo;
   }

   private void l1I1IlllIlI(Framebuffer var1) {
      int var2 = this.ll1IlIIIII11l(var1.textureWidth);
      int var3 = this.ll1IlIIIII11l(var1.textureHeight);
      if (this.Ns == null) {
         this.Ns = this.IlI11II1l1Ill1lllIl1(var2, var3);
      }

      if (this.Ns.textureWidth != var2 || this.Ns.textureHeight != var3) {
         this.II1Il11l111II11IIl(this.Ns, var2, var3);
      }
   }

   private boolean kawasePass(GpuTextureView var1, Framebuffer var2, Matrix4f var3, float var4, float var5, float var6) {
      l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(var2);
      RenderState.l1I1IlllIlI(0, var1);
      I1Ill1ll1IIlIIIllIIlI var7 = this.Nt.IIIIIlIl111I1lIl();
      if (var7 == null) {
         l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(null);
         RenderState.ll1I1l1IlIl1111l111l1111lIl(0);
         return false;
      } else {
         var7.lI11llll1I11II1("Resolution").l1I1IlllIlI(var4, var5);
         var7.lI11llll1I11II1("Offset").Illll1l1l1Il(var6);
         BufferBuilder var8 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
         Il11Il111I11lIl1I1I.II1Il11l111II11IIl(var3, var8, 0.0F, 0.0F, var2.textureWidth, var2.textureHeight, -1);
         l1I1IlIlI11III1l111IllI11llIll.IIIl1llll1lIIlI1lIlII1l1lI1III(var2.textureWidth, var2.textureHeight);
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var8.end());
         RenderState.ll1I1l1IlIl1111l111l1111lIl(0);
         return true;
      }
   }

   public void l1lll11l1l(org.zenith.utility.render.display.base.Animation var1) {
      if (GC.getShaderLoader() != null && org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().getBlurPower() != 0.0F && this.Nz) {
         Framebuffer var2 = GC.getFramebuffer();
         this.l1I1IlllIlI(var2);
         if (this.Ny % (this.lIlI11I1lIIlI1l() ? 2 : 10) == 0) {
            this.II1Il11l111II11IIl(this.Ns, l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()), 10.0F);
            this.Ny = 0;
         }
      }
   }

   private void II1Il11l111II11IIl(BufferBuilder var1, lI1IlI1I1I11I11ll1II1.II1Il11l111II11IIl var2) {
      int var3 = var2.NH.II11IllIIll1Ill1llIIlllIlI();
      float var4 = var2.NB + var2.ND;
      float var5 = var2.NC + var2.NF;
      var1.vertex(var2.NA, var2.NB, var2.NC, 0.0F).texture(var2.ND, var2.NF).color(var3);
      var1.vertex(var2.NA, var2.NB, var5, 0.0F).texture(var2.ND, var2.NF).color(var3);
      var1.vertex(var2.NA, var4, var5, 0.0F).texture(var2.ND, var2.NF).color(var3);
      var1.vertex(var2.NA, var4, var2.NC, 0.0F).texture(var2.ND, var2.NF).color(var3);
   }

   private boolean II1Il11l111II11IIl(lI1IlI1I1I11I11ll1II1.l1I1IlllIlI var1, lI1IlI1I1I11I11ll1II1.l1I1IlllIlI var2) {
      return var1.I11IIllIIIIl() == null
         && var2.I11IIllIIIIl() == null
         && this.II1Il11l111II11IIl(var1.llllllIlIIlIll11ll11ll1llll1(), var2.llllllIlIIlIll11ll11ll1llll1())
         && var1.I11l1lI1l111llII1111l1() == var2.I11l1lI1l111llII1111l1()
         && var1.lIIIIl1lIl11I1l1I1lIllIl_R1() == var2.lIIIIl1lIl11I1l1I1lIllIl_R1()
         && var1.IIl1l1IIlllII11I1lII111I11lIl1() == var2.IIl1l1IIlllII11I1lII111I11lIl1();
   }

   private void II1Il11l111II11IIl(Framebuffer var1, Matrix4f var2, float var3) {
      Framebuffer var4 = GC.getFramebuffer();
      this.IllI1l1l1(var4);
      if (this.Nt == null) {
         this.Nt = new I1Ill1ll1IIlIIIllIIlI(ResourceProvider.getShaderIdentifier("kawase_blur/data"), VertexFormats.POSITION_COLOR);
      }

      if (this.isShaderReady(this.Nt)) {
         float var5 = 1.0F / var1.textureWidth;
         float var6 = 1.0F / var1.textureHeight;
         RenderState.l1I1IlllIlI var7 = RenderState.IIl1Il11l1l11lllIl1IIl11();
         RenderState.III11lIlI();
         RenderState.IlI1I1llIIlI();

         try {
            this.downsample(var4, var1);
            Object var8 = var1;
            Object var9 = this.tempFbo;

            for (float var13 : Nr) {
               float var14 = var13 * var3 / 10.0F;
               if (!this.kawasePass(IlI1I11I1II111.lIIl11l111lIIl1ll((Framebuffer)var8), (Framebuffer)var9, var2, var5, var6, var14)) {
                  return;
               }

               Object var15 = var8;
               var8 = var9;
               var9 = var15;
            }
         } finally {
            RenderState.ll1I1l1IlIl1111l111l1111lIl(0);
            RenderState.l1I1IlllIlI(var7);
         }
      }
   }

   public void IllllII1llllII1l1() {
      this.Nx = 3;
      this.Ny = 10;
   }

   private void IllI1l1l1(Framebuffer var1) {
      int var2 = this.ll1IlIIIII11l(var1.textureWidth);
      int var3 = this.ll1IlIIIII11l(var1.textureHeight);
      if (this.tempFbo == null) {
         this.tempFbo = this.IlI11II1l1Ill1lllIl1(var2, var3);
      }

      if (this.tempFbo.textureWidth != var2 || this.tempFbo.textureHeight != var3) {
         this.II1Il11l111II11IIl(this.tempFbo, var2, var3);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static final class II1Il11l111II11IIl {
      private final Matrix4f NA;
      private final float NB;
      private final float NC;
      private final float ND;
      private final float NF;
      private final org.zenith.utility.render.display.base.II1Il11l111II11IIl NG;
      private final Color NH;
      private static final int __avt = 23070;

      public Matrix4f l1IllIIllIlI1111I() {
         return this.NA;
      }

      public II1Il11l111II11IIl(
         Matrix4f var1,
         float var2,
         float var3,
         float var4,
         float var5,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
         Color var7
      ) {
         this.NA = var1;
         this.NB = var2;
         this.NC = var3;
         this.ND = var4;
         this.NF = var5;
         this.NG = var6;
         this.NH = var7;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.NA, this.NB, this.NC, this.ND, this.NF, this.NG, this.NH);
      }

      public org.zenith.utility.render.display.base.II1Il11l111II11IIl Il11llll1I1l1l1llI() {
         return this.NG;
      }

      public float WeatherPresets() {
         return this.NC;
      }

      public Color color() {
         return this.NH;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "matrix=" + this.NA + ", " + "x=" + this.NB + ", " + "y=" + this.NC + ", " + "width=" + this.ND + ", " + "height=" + this.NF + ", " + "borderRadius=" + this.NG + ", " + "color=" + this.NH + "]";
      }

      public float WeatherRenderer() {
         return this.NB;
      }

      public float width() {
         return this.ND;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float height() {
         return this.NF;
      }
   }

   public static final class l1I1IlllIlI {
      private final Matrix4f NI;
      private final float NJ;
      private final float NK;
      private final float NM;
      private final float NN;
      private final org.zenith.utility.render.display.base.II1Il11l111II11IIl NP;
      private final Color NQ;
      private final float NR;
      private final float NS;
      private final float[] NT;
      private static final float NU = 1.5F;
      private static final int __avt = 23070;

      public float Il1I11I1IlllIII1() {
         return this.NM + 3.0F;
      }

      public float lIIl1IIll111I() {
         return this.NN + 3.0F;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float WeatherPresets() {
         return this.NK;
      }

      public Color lIIIIl1lIl11I1l1I1lIllIl() {
         return null;
      }

      public Matrix4f l1IllIIllIlI1111I() {
         return this.NI;
      }

      public org.zenith.utility.render.display.base.II1Il11l111II11IIl Il11llll1I1l1l1llI() {
         return this.NP;
      }

      public float height() {
         return this.NN;
      }

      public float WeatherRenderer() {
         return this.NJ;
      }

      public float lIIIIl1lIl11I1l1I1lIllIl_R1() {
         return this.NR;
      }

      public float I11l1lI1l111llII1111l1() {
         return this.NN == 240.0F ? 100.0F : 50.0F;
      }

      public float width() {
         return this.NM;
      }

      public float IIIIII1l11111I1I() {
         if (__avt == 23070) {
            return this.NK - 1.5F;
         } else {
            throw new IllegalStateException();
         }
      }

      public l1I1IlllIlI(
         Matrix4f var1,
         float var2,
         float var3,
         float var4,
         float var5,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
         Color var7,
         float var8,
         float var9,
         float[] var10
      ) {
         this.NI = var1;
         this.NJ = var2;
         this.NK = var3;
         this.NM = var4;
         this.NN = var5;
         this.NP = var6;
         this.NQ = var7;
         this.NR = var8;
         this.NS = var9;
         this.NT = var10;
      }

      public float[] I11IIllIIIIl() {
         return this.NT;
      }

      public org.zenith.utility.render.display.base.II1Il11l111II11IIl llllllIlIIlIll11ll11ll1llll1() {
         return new org.zenith.utility.render.display.base.II1Il11l111II11IIl(
            this.NP.I1I1IIIlllI() * this.NR / 2.0F,
            this.NP.l11lII1I1II11I1111lIllII1IIIl() * this.NR / 2.0F,
            this.NP.IIl11l1lll() * this.NR / 2.0F,
            this.NP.llll1III1IIl() * this.NR / 2.0F
         );
      }

      public float l1I11IlIIlI1I1() {
         if (__avt == 23070) {
            return this.NJ - 1.5F;
         } else {
            throw new IllegalStateException();
         }
      }

      public Color color() {
         return this.NQ;
      }

      public float IIl1l1IIlllII11I1lII111I11lIl1() {
         return this.NS;
      }
   }
}
