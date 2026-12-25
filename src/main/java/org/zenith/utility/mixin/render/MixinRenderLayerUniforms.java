package org.zenith.utility.mixin.render;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderPass;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import org.joml.Vector4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.IllIlIll11lIlI1;
import org.zenith.l1I1ll1IIl1l1;

@Mixin(RenderLayer.class)
public abstract class MixinRenderLayerUniforms {
   @Shadow
   @Final
   public RenderSetup renderSetup;

   @Inject(
      method = "draw(Lnet/minecraft/client/render/BuiltBuffer;)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;bindDefaultUniforms(Lcom/mojang/blaze3d/systems/RenderPass;)zoomSetting",
         shift = Shift.AFTER
      )
   )
   private void zenith$bindLayerUniforms(BuiltBuffer var1, CallbackInfo var2, @Local RenderPass var3) {
      l1I1ll1IIl1l1.l1I1IlllIlI(var3, this.renderSetup.pipeline);
   }

   @ModifyArg(
      method = "draw(Lnet/minecraft/client/render/BuiltBuffer;)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gl/DynamicUniforms;write(Lorg/joml/Matrix4fc;Lorg/joml/Vector4fc;Lorg/joml/Vector3fc;Lorg/joml/Matrix4fc;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"
      ),
      index = 1
   )
   private Vector4fc zenith$shaderColor(Vector4fc var1) {
      return IllIlIll11lIlI1.II1Il11l111II11IIl(var1);
   }
}
