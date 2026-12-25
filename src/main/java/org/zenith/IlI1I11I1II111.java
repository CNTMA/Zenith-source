package org.zenith;

import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public final class IlI1I11I1II111 {
   private static final int __avt = 23070;

   public static void l1lll11l1l(@Nullable Framebuffer var0) {
      if (__avt == 23070) {
         if (var0 != null) {
            var0.delete();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1Il11l111II11IIl(@Nullable Framebuffer var0, int var1, int var2) {
      if (var0 != null) {
         var0.resize(Math.max(1, var1), Math.max(1, var2));
         II1Il11l111II11IIl(var0, 0);
      }
   }

   @Nullable
   public static GpuTextureView lIIl11l111lIIl1ll(@Nullable Framebuffer var0) {
      return var0 == null ? null : var0.getColorAttachmentView();
   }

   public static boolean lIlIl11lI1l1IIl1l1l1() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 != null && var0.getShaderLoader() != null
         ? var0.getShaderLoader().getSource(Identifier.ofVanilla("core/screenquad"), ShaderType.VERTEX) != null
            && var0.getShaderLoader().getSource(Identifier.ofVanilla("core/blit_screen"), ShaderType.FRAGMENT) != null
         : false;
   }

   public static void II1Il11l111II11IIl(@Nullable Framebuffer var0, int var1) {
      if (var0 != null && var0.getColorAttachment() != null) {
         if (var0.useDepthAttachment && var0.getDepthAttachment() != null) {
            RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(var0.getColorAttachment(), var1, var0.getDepthAttachment(), 1.0);
         } else {
            RenderSystem.getDevice().createCommandEncoder().clearColorTexture(var0.getColorAttachment(), var1);
         }
      }
   }

   public static void II1Il11l111II11IIl(@Nullable GpuTextureView var0, @Nullable Framebuffer var1) {
      if (var0 != null && var1 != null && var1.getColorAttachmentView() != null && lIlIl11lI1l1IIl1l1l1()) {
         RenderPass var2 = RenderSystem.getDevice()
            .createCommandEncoder()
            .createRenderPass(() -> "Zenith blit", var1.getColorAttachmentView(), OptionalInt.empty());

         try {
            var2.setPipeline(RenderPipelines.TRACY_BLIT);
            RenderSystem.bindDefaultUniforms(var2);
            var2.bindTexture("InSampler", var0, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
            var2.draw(0, 3);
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

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Nullable
   public static GpuTextureView l1IIl11lI(@Nullable Framebuffer var0) {
      return var0 != null && var0.useDepthAttachment ? var0.getDepthAttachmentView() : null;
   }

   public static SimpleFramebuffer II1Il11l111II11IIl(String var0, int var1, int var2, boolean var3) {
      if (__avt == 23070) {
         SimpleFramebuffer var4 = new SimpleFramebuffer(var0, Math.max(1, var1), Math.max(1, var2), var3);
         II1Il11l111II11IIl(var4, 0);
         return var4;
      } else {
         throw new IllegalStateException();
      }
   }

   public static Framebuffer llI11lIII11Ill1I1lI11() {
      return MinecraftClient.getInstance().getFramebuffer();
   }

   private IlI1I11I1II111() {
   }

   public static void II1Il11l111II11IIl(@Nullable Framebuffer var0, @Nullable Framebuffer var1) {
      if (var0 != null && var1 != null) {
         GpuTexture var2 = var0.getColorAttachment();
         GpuTexture var3 = var1.getColorAttachment();
         if (var2 != null && var3 != null) {
            if ((var0.textureWidth != var1.textureWidth || var0.textureHeight != var1.textureHeight) && lIlIl11lI1l1IIl1l1l1()) {
               II1Il11l111II11IIl(var0.getColorAttachmentView(), var1);
            } else {
               RenderSystem.getDevice()
                  .createCommandEncoder()
                  .copyTextureToTexture(
                     var2, var3, 0, 0, 0, 0, 0, Math.min(var0.textureWidth, var1.textureWidth), Math.min(var0.textureHeight, var1.textureHeight)
                  );
            }
         }
      }
   }
}
