package org.zenith;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.ScissorState;
import net.minecraft.client.render.fog.FogRenderer.FogType;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.utility.mixin.accessors.GameRendererAccessor;

public final class Il1III11llIlIlIl1l1IlI1IIlI {
   private static int Yg;
   private static final int __avt = 23070;

   private Il1III11llIlIlIl1l1IlI1IIlI() {
   }

   public static void flush() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null && var0.gameRenderer != null) {
         MsdfRenderer.flushBatch();
         GameRendererAccessor var1 = (GameRendererAccessor)var0.gameRenderer;
         if (((Il1III11llIlIlIl1l1IlI1IIlI.II1Il11l111II11IIl)var1.zenith$guiState()).zenith$pending()) {
            ScissorState var2 = RenderSystem.getScissorStateForRenderTypeDraws();
            boolean var3 = var2.isEnabled();
            int var4 = var2.getX();
            int var5 = var2.getY();
            int var6 = var2.getWidth();
            int var7 = var2.getHeight();
            RenderState.I11lllI1IIl();
            RenderState.I1l11lllI1IIlI1IIIIl1llIIIll();
            Yg++;

            try {
               var1.zenith$guiRenderer().render(var1.zenith$fogRenderer().getFogBuffer(FogType.NONE));
            } finally {
               Yg--;
               if (var3) {
                  RenderState.Animation(var4, var5, var6, var7);
               }
            }
         }
      }
   }

   public static boolean lIIl1IIIII111lI11IIl() {
      if (__avt == 23070) {
         return Yg > 0;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public interface II1Il11l111II11IIl {
      boolean zenith$pending();
   }
}
