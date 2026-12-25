package org.zenith;

import com.mojang.blaze3d.opengl.GlConst;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.nio.FloatBuffer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GlBackend;
import net.minecraft.client.gl.GlSampler;
import net.minecraft.client.gl.ScissorState;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.texture.GlTextureView;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL33;
import org.lwjgl.system.MemoryStack;
import org.zenith.utility.mixin.accessors.GlCommandEncoderAccessor;

public final class lI1l1l1Il11I1ll {
   private static final int Ww = 8;
   private static int Wx;
   private static int Wy;
   private static final int __avt = 23070;

   public static void II1Il11l111II11IIl(int var0, @Nullable Framebuffer var1, float var2, float var3, float var4, float var5) {
      RenderSystem.assertOnRenderThread();
      Framebuffer var6 = var1 != null ? var1 : MinecraftClient.getInstance().getFramebuffer();
      GpuTextureView var7 = var6.getColorAttachmentView();
      if (var7 != null) {
         GpuTexture var8 = var6.useDepthAttachment ? var6.getDepthAttachment() : null;
         GlBackend var9 = (GlBackend)RenderSystem.getDevice();
         int var10 = ((GlTextureView)var7).getOrCreateFramebuffer(var9.getBufferManager(), var8);
         GlStateManager._glBindFramebuffer(36160, var10);
         GlStateManager._viewport(0, 0, var6.textureWidth, var6.textureHeight);
         GlStateManager._glUseProgram(var0);
         II1Il11l111II11IIl(RenderState.IIl1Il11l1l11lllIl1IIl11());
         I1I111I1111I1IlI1I11ll1ll11();
         l111I1I1l11Il1llI1lI1lII();
         lIIIIIlII111111111();
         GlStateManager._glBindVertexArray(Wx);
         GlStateManager._glBindBuffer(34962, Wy);
         MemoryStack var11 = MemoryStack.stackPush();

         try {
            FloatBuffer var12 = var11.floats(new float[]{var2, var3, 0.0F, var4, var3, 0.0F, var2, var5, 0.0F, var4, var5, 0.0F});
            GL15.glBufferSubData(34962, 0L, var12);
         } catch (Throwable var15) {
            if (var11 != null) {
               try {
                  var11.close();
               } catch (Throwable var14) {
                  var15.addSuppressed(var14);
               }
            }

            throw var15;
         }

         if (var11 != null) {
            var11.close();
         }

         GL11.glDrawArrays(5, 0, 4);
         GlStateManager._glBindBuffer(34962, 0);
         GlStateManager._glBindVertexArray(0);
         GlStateManager._glBindFramebuffer(36160, 0);
         IIllI1111llI1lll11I1Ill();
      }
   }

   static void II1Il11l111II11IIl() {
   }

   private static void II1Il11l111II11IIl(RenderState.l1I1IlllIlI var0) {
      if (var0.l1l11II1ll111I11I1lIl1I11()) {
         GlStateManager._enableBlend();
         GlStateManager._blendFuncSeparate(
            GlConst.toGl(var0.llIl1lIl11I11I1Il1lIII()),
            GlConst.toGl(var0.IlIl1II1II()),
            GlConst.toGl(var0.IIII1l11l11ll()),
            GlConst.toGl(var0.lllll1lIl1II11lI1lIIlIlII())
         );
      } else {
         GlStateManager._disableBlend();
      }

      if (var0.lll11l11I11llIII1lllI1l111lll()) {
         GlStateManager._enableCull();
      } else {
         GlStateManager._disableCull();
      }

      if (var0.I1IIlIl11II1ll11() != DepthTestFunction.NO_DEPTH_TEST) {
         GlStateManager._enableDepthTest();
         GlStateManager._depthFunc(GlConst.toGl(var0.I1IIlIl11II1ll11()));
      } else {
         GlStateManager._disableDepthTest();
      }

      GlStateManager._depthMask(var0.llII111IIII1l1lII1l1IllI1Ill1());
      boolean var1 = RenderState.Illl1II1llI11IIl();
      GlStateManager._colorMask(var1, var1, var1, RenderState.I1I1Il1III1IlI1ll1IlIIl());
      GlStateManager._disablePolygonOffset();
      GlStateManager._disableColorLogicOp();
   }

   public static void IIllI1111llI1lll11I1Ill() {
      if (__avt == 23070) {
         GlCommandEncoderAccessor var0 = (GlCommandEncoderAccessor)RenderSystem.getDevice().createCommandEncoder();
         var0.zenith$setCurrentProgram(null);
         var0.zenith$setCurrentPipeline(null);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void lIIIIIlII111111111() {
      if (Wx == 0) {
         Wx = GlStateManager._glGenVertexArrays();
         Wy = GlStateManager._glGenBuffers();
         GlStateManager._glBindVertexArray(Wx);
         GlStateManager._glBindBuffer(34962, Wy);
         GL15.glBufferData(34962, 48L, 35048);
         GL20.glEnableVertexAttribArray(0);
         GL20.glVertexAttribPointer(0, 3, 5126, false, 12, 0L);
         GlStateManager._glBindVertexArray(0);
         GlStateManager._glBindBuffer(34962, 0);
      }
   }

   public static void II1Il11l111II11IIl(int var0, @Nullable Framebuffer var1) {
      if (__avt == 23070) {
         II1Il11l111II11IIl(var0, var1, -1.0F, -1.0F, 1.0F, 1.0F);
      } else {
         throw new IllegalStateException();
      }
   }

   private static void I1I111I1111I1IlI1I11ll1ll11() {
      ScissorState var0 = RenderSystem.getScissorStateForRenderTypeDraws();
      if (var0.isEnabled()) {
         GlStateManager._enableScissorTest();
         GlStateManager._scissorBox(var0.getX(), var0.getY(), var0.getWidth(), var0.getHeight());
      } else {
         GlStateManager._disableScissorTest();
      }
   }

   private lI1l1l1Il11I1ll() {
   }

   private static void l111I1I1l11Il1llI1lI1lII() {
      for (int var0 = 0; var0 < 8; var0++) {
         GpuTextureView var1 = RenderState.III11l1l1Il111lII1I1IIl(var0);
         if (var1 != null) {
            GlStateManager._activeTexture(33984 + var0);
            GlStateManager._bindTexture(((GlTexture)var1.texture()).getGlId());
            GlSampler var2 = (GlSampler)RenderState.l111l1Illl1III111(var0);
            GL33.glBindSampler(var0, var2.getSamplerId());
         }
      }

      GlStateManager._activeTexture(33984);
   }
}
