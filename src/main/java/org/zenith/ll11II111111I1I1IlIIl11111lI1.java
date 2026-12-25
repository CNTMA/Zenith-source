package org.zenith;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.util.Window;
import org.jetbrains.annotations.Nullable;
import org.zenith.base.font.MsdfRenderer;

public final class ll11II111111I1I1IlIIl11111lI1 {
   private static final int __avt = 23070;

   public static void clear() {
      if (__avt == 23070) {
         MsdfRenderer.flushBatch();
         RenderSystem.disableScissorForRenderTypeDraws();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void II1Il11l111II11IIl(@Nullable ScreenRect var0) {
      if (__avt == 23070) {
         MsdfRenderer.flushBatch();
         if (var0 == null) {
            RenderSystem.disableScissorForRenderTypeDraws();
         } else {
            Window var1 = MinecraftClient.getInstance().getWindow();
            int var2 = var1.getScaleFactor();
            RenderSystem.enableScissorForRenderTypeDraws(
               var0.getLeft() * var2,
               var1.getFramebufferHeight() - var0.getBottom() * var2,
               Math.max(0, var0.width() * var2),
               Math.max(0, var0.height() * var2)
            );
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private ll11II111111I1I1IlIIl11111lI1() {
   }

   private void Insil1(ScreenRect var1) {
   }
}
