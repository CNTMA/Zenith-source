package org.zenith;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import org.jetbrains.annotations.Nullable;

public final class l1l11l1llIIllIIII1lIl {
   public static final int aiq = 8;
   private static SimpleFramebuffer air;
   private static boolean ais;
   private static final int __avt = 23070;

   @Nullable
   public static GpuTextureView l1II11I1IIIIlIIIIl() {
      return ais && air != null ? air.getDepthAttachmentView() : null;
   }

   public static void I1IIllll1111I11l() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      ais = false;
      Framebuffer var0 = MinecraftClient.getInstance().getFramebuffer();
      if (var0 != null && var0.useDepthAttachment) {
         int var1 = var0.textureWidth;
         int var2 = var0.textureHeight;
         if (var1 > 0 && var2 > 0) {
            if (air == null) {
               air = IlI1I11I1II111.II1Il11l111II11IIl("zenith weather depth", var1, var2, true);
            } else if (air.textureWidth != var1 || air.textureHeight != var2) {
               air.resize(var1, var2);
            }

            GpuTexture var3 = var0.getDepthAttachment();
            GpuTexture var4 = air.getDepthAttachment();
            if (var3 != null && var4 != null) {
               RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(var3, var4, 0, 0, 0, 0, 0, var1, var2);
               ais = true;
            }
         }
      }
   }

   public static void l1IIllI1I11IIll1ll11II() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }
   }

   public static boolean lllIlI1lIllIIIlIIl11ll() {
      return ais && air != null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private l1l11l1llIIllIIII1lIl() {
   }
}
