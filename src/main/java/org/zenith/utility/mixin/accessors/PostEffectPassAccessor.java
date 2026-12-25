package org.zenith.utility.mixin.accessors;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.Map;
import net.minecraft.client.gl.PostEffectPass;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PostEffectPass.class)
public interface PostEffectPassAccessor {
   @Accessor("uniformBuffers")
   Map<String, GpuBuffer> zenith$uniformBuffers();

   @Accessor("pipeline")
   RenderPipeline zenith$pipeline();
}
