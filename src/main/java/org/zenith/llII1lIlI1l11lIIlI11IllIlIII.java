package org.zenith;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.ShapeIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.BuiltBuffer.DrawParameters;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class llII1lIlI1l11lIIlI11IllIlIII implements AutoCloseable {
   private static final Vector3f YL = new Vector3f();
   private static final Matrix4f YM = new Matrix4f();
   private static final Vector4f YN = new Vector4f();
   private final String YO;
   @Nullable
   private GpuBuffer YP;
   private int YQ;
   private DrawMode YR = DrawMode.QUADS;
   private static final int __avt = __aetherealVaultGate();

   public static void II1Il11l111II11IIl(
      List<llII1lIlI1l11lIIlI11IllIlIII> var0,
      GpuBufferSlice[] var1,
      RenderPipeline var2,
      Framebuffer var3,
      GpuTextureView var4,
      GpuSampler var5,
      GpuTextureView var6
   ) {
      int var7 = 0;

      for (llII1lIlI1l11lIIlI11IllIlIII var9 : var0) {
         if (!var9.isEmpty()) {
            var7 = Math.max(var7, var9.YQ);
         }
      }

      if (var7 != 0) {
         ShapeIndexBuffer var17 = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
         GpuBuffer var18 = var17.getIndexBuffer(var7);
         GpuTextureView var10 = var3.getColorAttachmentView();
         GpuTextureView var11 = var3.useDepthAttachment ? var3.getDepthAttachmentView() : null;
         RenderPass var12 = RenderSystem.getDevice()
            .createCommandEncoder()
            .createRenderPass(() -> "Zenith sections", var10, OptionalInt.empty(), var11, OptionalDouble.empty());

         try {
            var12.setPipeline(var2);
            RenderSystem.bindDefaultUniforms(var12);
            var12.bindTexture("Sampler0", var4, var5);
            var12.bindTexture("Sampler2", var6, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
            var12.setIndexBuffer(var18, var17.getIndexType());

            for (int var13 = 0; var13 < var0.size(); var13++) {
               llII1lIlI1l11lIIlI11IllIlIII var14 = (llII1lIlI1l11lIIlI11IllIlIII)var0.get(var13);
               if (!var14.isEmpty() && var14.YR == DrawMode.QUADS) {
                  var12.setUniform("ChunkSection", var1[var13]);
                  var12.setVertexBuffer(0, var14.YP);
                  var12.drawIndexed(0, 0, var14.YQ, 1);
               }
            }
         } catch (Throwable var16) {
            if (var12 != null) {
               try {
                  var12.close();
               } catch (Throwable var15) {
                  var16.addSuppressed(var15);
               }
            }

            throw var16;
         }

         if (var12 != null) {
            var12.close();
         }
      }
   }

   public void II1Il11l111II11IIl(RenderPipeline var1, Matrix4f var2) {
      this.II1Il11l111II11IIl(var1, var2, null, null);
   }

   public void II1Il11l111II11IIl(IllIIlIlIl1I1I111111IIlI11 var1, VertexFormat var2, Matrix4f var3, @Nullable Framebuffer var4) {
      this.II1Il11l111II11IIl(var1.II1Il11l111II11IIl(var2, this.YR, RenderState.IIl1Il11l1l11lllIl1IIl11()), var3, var4, var1.ll11IllllI1I1I1I1IIIlIl1Il());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void II1Il11l111II11IIl(RenderPipeline var1, Matrix4f var2, @Nullable Framebuffer var3, @Nullable GpuBufferSlice var4) {
      II1Il11l111II11IIl(List.of(this), var1, var2, var3, var4);
   }

   public void l1I1IlllIlI(@Nullable BuiltBuffer var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (var1 != null) {
         BuiltBuffer var2 = var1;

         try {
            DrawParameters var3 = var1.getDrawParameters();
            ByteBuffer var4 = var1.getBuffer();
            if (this.YP != null && !this.YP.isClosed() && this.YP.size() >= var4.remaining()) {
               RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.YP.slice(0L, var4.remaining()), var4);
            } else {
               this.close();
               this.YP = RenderSystem.getDevice().createBuffer(() -> this.YO, 40, var4);
            }

            this.YQ = var3.indexCount();
            this.YR = var3.mode();
         } catch (Throwable var6) {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var5) {
                  var6.addSuppressed(var5);
               }
            }

            throw var6;
         }

         if (var2 != null) {
            var2.close();
         }
      }
   }

   @Override
   public void close() {
      if (this.YP != null) {
         this.YP.close();
         this.YP = null;
      }

      this.YQ = 0;
   }

   public static void II1Il11l111II11IIl(
      List<llII1lIlI1l11lIIlI11IllIlIII> var0, RenderPipeline var1, Matrix4f var2, @Nullable Framebuffer var3, @Nullable GpuBufferSlice var4
   ) {
      int var5 = 0;
      DrawMode var6 = null;

      for (llII1lIlI1l11lIIlI11IllIlIII var8 : var0) {
         if (!var8.isEmpty()) {
            var5 = Math.max(var5, var8.YQ);
            var6 = var8.YR;
         }
      }

      if (var6 != null) {
         ShapeIndexBuffer var19 = RenderSystem.getSequentialBuffer(var6);
         GpuBuffer var20 = var19.getIndexBuffer(var5);
         GpuBufferSlice var9 = RenderSystem.getDynamicUniforms()
            .write(
               var2,
               YN.set(
                  RenderState.I1lll1IIII11IllllIlll(),
                  RenderState.IIllIII1I1I11I(),
                  RenderState.II111llI1ll1Ill1Ill1ll1(),
                  RenderState.IllllIIllI111l1lI111IIllI()
               ),
               YL,
               YM
            );
         Framebuffer var10 = var3 != null ? var3 : IlI1I11I1II111.llI11lIII11Ill1I1lI11();
         GpuTextureView var11 = var10.getColorAttachmentView();
         GpuTextureView var12 = var10.useDepthAttachment ? var10.getDepthAttachmentView() : null;
         RenderPass var13 = RenderSystem.getDevice()
            .createCommandEncoder()
            .createRenderPass(() -> "Zenith mesh", var11, OptionalInt.empty(), var12, OptionalDouble.empty());

         try {
            var13.setPipeline(var1);
            RenderSystem.bindDefaultUniforms(var13);
            var13.setUniform("DynamicTransforms", var9);
            if (var4 != null) {
               var13.setUniform("ZenithData", var4);
            }

            for (int var14 = 0; var14 < 8; var14++) {
               GpuTextureView var15 = RenderState.III11l1l1Il111lII1I1IIl(var14);
               if (var15 != null) {
                  String var16 = l1lllII11IIIlll1I1IIII1I11.Zb[var14];
                  if (var1.getSamplers().contains(var16)) {
                     var13.bindTexture(var16, var15, RenderState.l111l1Illl1III111(var14));
                  }
               }
            }

            var13.setIndexBuffer(var20, var19.getIndexType());

            for (llII1lIlI1l11lIIlI11IllIlIII var22 : var0) {
               if (!var22.isEmpty() && var22.YR == var6) {
                  var13.setVertexBuffer(0, var22.YP);
                  var13.drawIndexed(0, 0, var22.YQ, 1);
               }
            }
         } catch (Throwable var18) {
            if (var13 != null) {
               try {
                  var13.close();
               } catch (Throwable var17) {
                  var18.addSuppressed(var17);
               }
            }

            throw var18;
         }

         if (var13 != null) {
            var13.close();
         }
      }
   }

   public llII1lIlI1l11lIIlI11IllIlIII(String var1) {
      this.YO = var1;
   }

   public boolean isEmpty() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.YP == null || this.YQ == 0;
      }
   }

   public void II1Il11l111II11IIl(RenderPipeline var1, Matrix4f var2, @Nullable Framebuffer var3) {
      this.II1Il11l111II11IIl(var1, var2, var3, null);
   }
}
