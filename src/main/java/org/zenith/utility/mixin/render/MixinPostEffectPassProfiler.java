package org.zenith.utility.mixin.render;

import net.minecraft.client.gl.PostEffectPass;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.zenith.WProf;

@Mixin(PostEffectPass.class)
public abstract class MixinPostEffectPassProfiler {
   @ModifyArg(
      method = "render(Lnet/minecraft/client/render/FrameGraphBuilder;Ljava/util/Map;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/FramePass;setRenderer(Ljava/lang/Runnable;)zoomSetting")
   )
   private Runnable zenith$profileWeatherPass(Runnable var1) {
      return WProf.Illll1l1l1Il(var1);
   }
}
