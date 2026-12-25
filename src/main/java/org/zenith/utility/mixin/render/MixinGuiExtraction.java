package org.zenith.utility.mixin.render;

import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.ll11II111111I1I1IlIIl11111lI1;
import org.zenith.base.font.MsdfRenderer;

@Mixin(GameRenderer.class)
public class MixinGuiExtraction {
   @Inject(
      method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/state/GuiRenderState;clear()zoomSetting", shift = Shift.AFTER)
   )
   private void zenith$beginGui(RenderTickCounter var1, boolean var2, CallbackInfo var3) {
      l1I1IlIlI11III1l111IllI11llIll.l1l11II1II11();
   }

   @Inject(
      method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)zoomSetting")
   )
   private void zenith$endGui(RenderTickCounter var1, boolean var2, CallbackInfo var3) {
      MsdfRenderer.flushBatch();
      l1I1IlIlI11III1l111IllI11llIll.Il11I1llI1IlI1Ill1I11l1lII1II();
      ll11II111111I1I1IlIIl11111lI1.clear();
   }
}
