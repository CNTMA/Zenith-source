package org.zenith.client.screens.override.main;

import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.ShaderLoader;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import org.joml.Matrix4f;
import org.zenith.Color;
import org.zenith.I1Ill1ll1IIlIIIllIIlI;
import org.zenith.RenderState;
import org.zenith.Il11Il111I11lIl1I1I;
import org.zenith.IlI1I11I1II111;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.Globals;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.base.font.ResourceProvider;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.Animation;

public final class MainMenuBlurRenderer implements Globals {
   private static final int DOWNSAMPLE_FACTOR = 2;
   private static final float[] KAWASE_OFFSETS = new float[]{0.5F, 1.0F, 1.5F, 2.0F, 2.5F, 3.0F};
   private SimpleFramebuffer backgroundFbo;
   private SimpleFramebuffer tempFbo;
   private I1Ill1ll1IIlIIIllIIlI kawaseShaderKey;
   private I1Ill1ll1IIlIIIllIIlI maskShaderKey;
   private static final int __avt = __aetherealVaultGate();

   private SimpleFramebuffer ensureFramebuffer(SimpleFramebuffer var1, int var2, int var3) {
      if (var1 == null) {
         var1 = IlI1I11I1II111.II1Il11l111II11IIl("zenith menu blur", var2, var3, false);
      } else if (var1.textureWidth != var2 || var1.textureHeight != var3) {
         IlI1I11I1II111.II1Il11l111II11IIl(var1, var2, var3);
      }

      return var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public GpuTextureView texture() {
      if (__avt == 23070) {
         return this.backgroundFbo == null ? null : this.backgroundFbo.getColorAttachmentView();
      } else {
         throw new IllegalStateException();
      }
   }

   public void capture(Animation var1, float var2) {
      if (__avt == 23070) {
         if (GC.getShaderLoader() != null && !(var2 <= 0.0F)) {
            MsdfRenderer.flushBatch();
            Framebuffer var3 = GC.getFramebuffer();
            this.ensureFramebuffers(var3);
            this.blurCurrentFramebuffer(var3, l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()), var2);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void downsample(Framebuffer var1, Framebuffer var2) {
      IlI1I11I1II111.II1Il11l111II11IIl(IlI1I11I1II111.lIIl11l111lIIl1ll(var1), var2);
   }

   private void blurCurrentFramebuffer(Framebuffer var1, Matrix4f var2, float var3) {
      if (this.kawaseShaderKey == null) {
         this.kawaseShaderKey = new I1Ill1ll1IIlIIIllIIlI(ResourceProvider.getShaderIdentifier("kawase_blur/data"), VertexFormats.POSITION_COLOR);
      }

      if (this.isShaderReady(this.kawaseShaderKey)) {
         float var4 = 1.0F / this.backgroundFbo.textureWidth;
         float var5 = 1.0F / this.backgroundFbo.textureHeight;
         RenderState.l1I1IlllIlI var6 = RenderState.IIl1Il11l1l11lllIl1IIl11();
         RenderState.III11lIlI();
         RenderState.IlI1I1llIIlI();

         try {
            this.downsample(var1, this.backgroundFbo);
            SimpleFramebuffer var7 = this.backgroundFbo;
            SimpleFramebuffer var8 = this.tempFbo;

            for (float var12 : KAWASE_OFFSETS) {
               float var13 = var12 * var3 / 10.0F;
               if (!this.kawasePass(IlI1I11I1II111.lIIl11l111lIIl1ll(var7), var8, var2, var4, var5, var13)) {
                  return;
               }

               SimpleFramebuffer var14 = var7;
               var7 = var8;
               var8 = var14;
            }
         } finally {
            RenderState.ll1I1l1IlIl1111l111l1111lIl(0);
            RenderState.l1I1IlllIlI(var6);
         }
      }
   }

   public void render(Matrix4f var1, float var2, float var3, float var4, float var5, II1Il11l111II11IIl var6, Color var7) {
      if (this.backgroundFbo != null && GC.getShaderLoader() != null) {
         if (this.maskShaderKey == null) {
            this.maskShaderKey = new I1Ill1ll1IIlIIIllIIlI(ResourceProvider.getShaderIdentifier("wtf/data"), VertexFormats.POSITION_COLOR);
         }

         if (this.isShaderReady(this.maskShaderKey)) {
            MsdfRenderer.flushBatch();
            RenderState.lllllll1ll11I();
            RenderState.Il1IIlI1II1lIl11();
            RenderState.IlI1I1llIIlI();

            try {
               RenderState.l1I1IlllIlI(0, this.backgroundFbo.getColorAttachmentView());
               I1Ill1ll1IIlIIIllIIlI var8 = this.maskShaderKey.IIIIIlIl111I1lIl();
               if (var8 != null) {
                  var8.lI11llll1I11II1("Size").l1I1IlllIlI(var4, var5);
                  var8.lI11llll1I11II1("Radius").I111IIll11l(var6.I1I1IIIlllI(), var6.llll1III1IIl(), var6.l11lII1I1II11I1111lIllII1IIIl(), var6.IIl11l1lll());
                  var8.lI11llll1I11II1("Smoothness").Illll1l1l1Il(0.01F);
                  BufferBuilder var9 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                  var9.vertex(var1, var2, var3, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
                  var9.vertex(var1, var2, var3 + var5, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
                  var9.vertex(var1, var2 + var4, var3 + var5, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
                  var9.vertex(var1, var2 + var4, var3, 0.0F).color(var7.II11IllIIll1Ill1llIIlllIlI());
                  l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var9.end());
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

   private boolean isShaderReady(I1Ill1ll1IIlIIIllIIlI var1) {
      ShaderLoader var2 = GC.getShaderLoader();
      return var2 == null ? false : var2.getSource(var1.llIl1Ill1IIII(), ShaderType.FRAGMENT) != null;
   }

   private boolean kawasePass(GpuTextureView var1, Framebuffer var2, Matrix4f var3, float var4, float var5, float var6) {
      l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(var2);
      RenderState.l1I1IlllIlI(0, var1);
      I1Ill1ll1IIlIIIllIIlI var7 = this.kawaseShaderKey.IIIIIlIl111I1lIl();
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

   private void ensureFramebuffers(Framebuffer var1) {
      int var2 = Math.max(1, var1.textureWidth / 2);
      int var3 = Math.max(1, var1.textureHeight / 2);
      this.backgroundFbo = this.ensureFramebuffer(this.backgroundFbo, var2, var3);
      this.tempFbo = this.ensureFramebuffer(this.tempFbo, var2, var3);
   }

   public void close() {
      if (this.backgroundFbo != null) {
         this.backgroundFbo.delete();
         this.backgroundFbo = null;
      }

      if (this.tempFbo != null) {
         this.tempFbo.delete();
         this.tempFbo = null;
      }
   }
}
