package org.zenith.utility.mixin.render;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.state.ItemGuiElementRenderState;
import net.minecraft.client.gui.render.state.TexturedQuadGuiElementRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.Il1III11llIlIlIl1l1IlI1IIlI;
import org.zenith.IllIlIll11lIlI1;

@Mixin(GuiRenderer.class)
public class MixinGuiRendererTint {
   @Inject(method = "render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)zoomSetting", at = @At("HEAD"))
   private void zenith$enter(CallbackInfo var1) {
      IllIlIll11lIlI1.I1IIII11IIlIII();
   }

   @Inject(method = "render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)zoomSetting", at = @At("RETURN"))
   private void zenith$exit(CallbackInfo var1) {
      IllIlIll11lIlI1.I1lll1lI11I111lIllllIll();
   }

   @Inject(method = "clearOversizedItems()zoomSetting", at = @At("HEAD"), cancellable = true)
   private void zenith$keepOversizedMidFrame(CallbackInfo var1) {
      if (Il1III11llIlIlIl1l1IlI1IIlI.lIIl1IIIII111lI11IIl()) {
         var1.cancel();
      }
   }

   @ModifyArg(
      method = "prepareItem(Lnet/minecraft/client/gui/render/state/ItemGuiElementRenderState;FFII)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/state/GuiRenderState;addSimpleElementToCurrentLayer(Lnet/minecraft/client/gui/render/state/TexturedQuadGuiElementRenderState;)zoomSetting"
      )
   )
   private TexturedQuadGuiElementRenderState zenith$itemColor(TexturedQuadGuiElementRenderState var1, @Local(argsOnly = true) ItemGuiElementRenderState var2) {
      return IllIlIll11lIlI1.II1Il11l111II11IIl(var1, var2);
   }
}
