package org.zenith;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.RenderSetup.Builder;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public final class lII111IIl1lI1I11lIIlIl1III1I {
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private lII111IIl1lI1I11lIIlIl1III1I() {
   }

   @Nullable
   public static RenderLayer II1Il11l111II11IIl(String var0, @Nullable RenderPipeline var1, @Nullable Identifier var2, boolean var3, boolean var4, boolean var5) {
      if (__avt == 23070) {
         if (var1 == null) {
            return null;
         }

         Builder var6 = RenderSetup.builder(var1);
         if (var2 != null) {
            var6.texture("Sampler0", var2);
         }

         if (var3) {
            var6.useLightmap();
         }

         if (var4) {
            var6.useOverlay();
         }

         if (var5) {
            var6.translucent();
         }

         return RenderLayer.of(var0, var6.build());
      } else {
         throw new IllegalStateException();
      }
   }

   public static RenderPipeline II1Il11l111II11IIl(RenderLayer var0) {
      if (__avt == 23070) {
         return var0.renderSetup.pipeline;
      } else {
         throw new IllegalStateException();
      }
   }
}
