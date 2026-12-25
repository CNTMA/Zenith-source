package org.zenith;

import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;

public final class ll1l1l1I1I extends AbstractTexture {
   public static final Identifier ait = Identifier.of("zenith", "weather_terrain_depth");
   private static final Identifier aiu = ait.withPath(var0 -> "textures/effect/" + var0 + ".png");
   private static final ll1l1l1I1I aiv = new ll1l1l1I1I();
   private static boolean IIIl1Il11lII11I;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void close() {
   }

   public static void I1111lII1l1III1l() {
      if (__avt == 23070) {
         if (!IIIl1Il11lII11I) {
            MinecraftClient var0 = MinecraftClient.getInstance();
            if (var0 != null && var0.getTextureManager() != null) {
               var0.getTextureManager().registerTexture(aiu, aiv);
               IIIl1Il11lII11I = true;
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private ll1l1l1I1I() {
   }

   public GpuTextureView getGlTextureView() {
      if (__avt == 23070) {
         GpuTextureView var1 = l1l11l1llIIllIIII1lIl.l1II11I1IIIIlIIIIl();
         return var1 != null ? var1 : MinecraftClient.getInstance().getFramebuffer().getDepthAttachmentView();
      } else {
         throw new IllegalStateException();
      }
   }
}
