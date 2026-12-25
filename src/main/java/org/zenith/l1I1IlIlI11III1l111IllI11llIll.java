package org.zenith;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.ShapeIndexBuffer;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.IndexType;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.ScissorState;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.ProjectionMatrix2;
import net.minecraft.client.render.BuiltBuffer.DrawParameters;
import net.minecraft.client.util.Window;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class l1I1IlIlI11III1l111IllI11llIll {
   private static final Matrix4f Yo = new Matrix4f();
   private static final Vector3f Yp = new Vector3f();
   private static final Vector4f Yq = new Vector4f();
   @Nullable
   private static IllIIlIlIl1I1I111111IIlI11 Yr;
   @Nullable
   private static Framebuffer Ys;
   private static int Yt;
   @Nullable
   private static ProjectionMatrix2 Yu;
   private static l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl Yv = l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl.YB;
   private static float Yw;
   private static float Yx;
   @Nullable
   private static l1l1Il1l1lIIl1lI Yy;
   @Nullable
   private static ProjectionMatrix2 Yz;
   static final Matrix4f YA = new Matrix4f().setTranslation(0.0F, 0.0F, -11000.0F);
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void l1l11II1II11() {
      if (__avt == 23070) {
         Yt++;
         RenderState.I1l11lllI1IIlI1IIIIl1llIIIll();
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1II1IlI1l111l1IIIlIIllI11I() {
      Yt = 0;
      Yv = l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl.YB;
      ll11II111111I1I1IlIIl11111lI1.clear();
   }

   public static void VoiceManager(int var0) {
      Yt = var0;
   }

   public static void I1lIIII1III1lIlIl1l(@Nullable Framebuffer var0) {
      Ys = var0;
   }

   public static void Il11I1llI1IlI1Ill1I11l1lII1II() {
      if (__avt == 23070) {
         if (Yt > 0) {
            Yt--;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean llI11l1I11l1IlI1lI() {
      return Yt > 0;
   }

   private static GpuBufferSlice Il11lIl1l1I() {
      if (Yy == null) {
         Yy = new l1l1Il1l1lIIl1lI("zenith ndc");
      }

      return Yy.I1lIIII1III1lIlIl1l(Yo);
   }

   private l1I1IlIlI11III1l111IllI11llIll() {
   }

   @Nullable
   public static Framebuffer IIlllIll111lI1lIlIIll11ll() {
      Framebuffer var0 = Ys;
      Ys = null;
      return var0;
   }

   private static void II1Il11l111II11IIl(RenderPass var0, RenderPipeline var1) {
      for (int var2 = 0; var2 < 8; var2++) {
         GpuTextureView var3 = RenderState.III11l1l1Il111lII1I1IIl(var2);
         if (var3 != null) {
            String var4 = l1lllII11IIIlll1I1IIII1I11.Zb[var2];
            if (var1.getSamplers().contains(var4)) {
               var0.bindTexture(var4, var3, RenderState.l111l1Illl1III111(var2));
            }
         }
      }
   }

   public static void II1Il11l111II11IIl(@Nullable IllIIlIlIl1I1I111111IIlI11 var0) {
      Yr = var0;
   }

   static GpuBufferSlice ll1l1l111I11IlI1lI11I111l() {
      if (Yu == null) {
         Yu = new ProjectionMatrix2("zenith gui", 1000.0F, 21000.0F, true);
      }

      Window var0 = MinecraftClient.getInstance().getWindow();
      return Yu.set((float)var0.getFramebufferWidth() / var0.getScaleFactor(), (float)var0.getFramebufferHeight() / var0.getScaleFactor());
   }

   public static void l11l11I1I1l1I() {
      Yv = l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl.YD;
   }

   public static int I1lIllI1lI1II11() {
      int var0 = Yt;
      Yt = 0;
      return var0;
   }

   public static void ItemFilter(Runnable var0) {
      if (Yt <= 0) {
         var0.run();
      } else {
         RenderSystem.backupProjectionMatrix();
         RenderSystem.setProjectionMatrix(ll1l1l111I11IlI1lI11I111l(), ProjectionType.ORTHOGRAPHIC);
         RenderSystem.getModelViewStack().pushMatrix().set(YA);

         try {
            var0.run();
         } finally {
            RenderSystem.getModelViewStack().popMatrix();
            RenderSystem.restoreProjectionMatrix();
         }
      }
   }

   @Nullable
   public static IllIIlIlIl1I1I111111IIlI11 I1I1II1IIl1l1l1l1() {
      return Yr;
   }

   public static void II1Il11l111II11IIl(BuiltBuffer var0) {
      if (var0 != null) {
         if (!RenderSystem.isOnRenderThread()) {
            var0.close();
         } else {
            IllIIlIlIl1I1I111111IIlI11 var1 = Yr;
            Yr = null;
            l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl var2 = Yv;
            Yv = l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl.YB;
            Framebuffer var3 = Ys;
            Ys = null;
            String var4 = RenderState.ll111Il1Il();
            RenderState.l1lIlIlIl1I1II1l11lI1I111I1I1I();
            BuiltBuffer var5 = var0;

            label295: {
               label296: {
                  try {
                     DrawParameters var6 = var0.getDrawParameters();
                     if (var6.indexCount() == 0) {
                        break label295;
                     }

                     boolean var7 = var2 != l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl.YB || Yt > 0;
                     Framebuffer var8 = var3 != null ? var3 : MinecraftClient.getInstance().getFramebuffer();
                     RenderState.l1I1IlllIlI var9 = RenderState.IIl1Il11l1l11lllIl1IIl11();
                     if (var7) {
                        boolean var10 = var2 == l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl.YB
                           && RenderState.IIIl11ll1IIll11lllI11IlI11()
                           && var8.useDepthAttachment;
                        var9 = var10 ? var9.l1lI1III1I1l11I11111IIlll() : var9.llIlIl111Illll11Ill();
                     }

                     RenderPipeline var34 = var1 != null
                        ? var1.II1Il11l111II11IIl(var6.format(), var6.mode(), var9)
                        : l1lllII11IIIlll1I1IIII1I11.II1Il11l111II11IIl(
                           var4 != null ? var4 : l1lllII11IIIlll1I1IIII1I11.II1Il11l111II11IIl(var6.format(), var6.mode()), var6.format(), var6.mode(), var9
                        );
                     if (var34 == null) {
                        break label296;
                     }

                     GpuBuffer var11 = var34.getVertexFormat().uploadImmediateVertexBuffer(var0.getBuffer());
                     GpuBuffer var12;
                     IndexType var13;
                     if (var0.getSortedBuffer() == null) {
                        ShapeIndexBuffer var14 = RenderSystem.getSequentialBuffer(var6.mode());
                        var12 = var14.getIndexBuffer(var6.indexCount());
                        var13 = var14.getIndexType();
                     } else {
                        var12 = var34.getVertexFormat().uploadImmediateIndexBuffer(var0.getSortedBuffer());
                        var13 = var6.indexType();
                     }
                     Matrix4f var35 = switch (var2) {
                        case YB -> Yt > 0 ? YA : RenderSystem.getModelViewMatrix();
                        case YC -> YA;
                        case YD -> Yo;
                     };
                     GpuBufferSlice var15 = RenderSystem.getDynamicUniforms()
                        .write(
                           var35,
                           Yq.set(
                              RenderState.I1lll1IIII11IllllIlll(),
                              RenderState.IIllIII1I1I11I(),
                              RenderState.II111llI1ll1Ill1Ill1ll1(),
                              RenderState.IllllIIllI111l1lI111IIllI()
                           ),
                           Yp,
                           Yo
                        );
                     GpuTextureView var16 = RenderSystem.outputColorTextureOverride != null
                        ? RenderSystem.outputColorTextureOverride
                        : var8.getColorAttachmentView();
                     GpuTextureView var17 = var8.useDepthAttachment
                        ? (RenderSystem.outputDepthTextureOverride != null ? RenderSystem.outputDepthTextureOverride : var8.getDepthAttachmentView())
                        : null;
                     if (var7) {
                        RenderSystem.backupProjectionMatrix();
                        RenderSystem.setProjectionMatrix(II1Il11l111II11IIl(var2), ProjectionType.ORTHOGRAPHIC);
                     }

                     GpuBufferSlice var18 = var1 != null ? var1.ll11IllllI1I1I1I1IIIlIl1Il() : null;
                     CommandEncoder var19 = RenderSystem.getDevice().createCommandEncoder();

                     try {
                        RenderPass var20 = var19.createRenderPass(() -> "Zenith immediate", var16, OptionalInt.empty(), var17, OptionalDouble.empty());

                        try {
                           var20.setPipeline(var34);
                           ScissorState var21 = RenderSystem.getScissorStateForRenderTypeDraws();
                           if (var21.isEnabled()) {
                              var20.enableScissor(var21.getX(), var21.getY(), var21.getWidth(), var21.getHeight());
                           }

                           RenderSystem.bindDefaultUniforms(var20);
                           var20.setUniform("DynamicTransforms", var15);
                           if (var1 != null) {
                              var1.II1Il11l111II11IIl(var20, var18);
                           }

                           II1Il11l111II11IIl(var20, var34);
                           var20.setVertexBuffer(0, var11);
                           var20.setIndexBuffer(var12, var13);
                           var20.drawIndexed(0, 0, var6.indexCount(), 1);
                        } catch (Throwable var31) {
                           if (var20 != null) {
                              try {
                                 var20.close();
                              } catch (Throwable var30) {
                                 var31.addSuppressed(var30);
                              }
                           }

                           throw var31;
                        }

                        if (var20 != null) {
                           var20.close();
                        }
                     } finally {
                        if (var7) {
                           RenderSystem.restoreProjectionMatrix();
                        }
                     }
                  } catch (Throwable var33) {
                     if (var5 != null) {
                        try {
                           var5.close();
                        } catch (Throwable var29) {
                           var33.addSuppressed(var29);
                        }
                     }

                     throw var33;
                  }

                  if (var5 != null) {
                     var5.close();
                  }

                  return;
               }

               if (var5 != null) {
                  var5.close();
               }

               return;
            }

            if (var5 != null) {
               var5.close();
            }
         }
      }
   }

   public static void IIIl1llll1lIIlI1lIlII1l1lI1III(float var0, float var1) {
      Yv = l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl.YC;
      Yw = Math.max(1.0F, var0);
      Yx = Math.max(1.0F, var1);
   }

   private static GpuBufferSlice II1Il11l111II11IIl(l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl var0) {
      return switch (var0) {
         case YB -> ll1l1l111I11IlI1lI11I111l();
         case YC -> lI1lIIlIIll1(Yw, Yx);
         case YD -> Il11lIl1l1I();
      };
   }

   private static GpuBufferSlice lI1lIIlIIll1(float var0, float var1) {
      if (Yz == null) {
         Yz = new ProjectionMatrix2("zenith pixel", 1000.0F, 21000.0F, true);
      }

      return Yz.set(var0, var1);
   }

   enum II1Il11l111II11IIl {
      YB,
      YC,
      YD;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
