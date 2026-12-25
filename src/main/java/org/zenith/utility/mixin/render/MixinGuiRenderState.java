package org.zenith.utility.mixin.render;

import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.render.state.ItemGuiElementRenderState;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.gui.render.state.special.SpecialGuiElementRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.Il1III11llIlIlIl1l1IlI1IIlI;
import org.zenith.IllIlIll11lIlI1;

@Mixin(GuiRenderState.class)
public class MixinGuiRenderState implements Il1III11llIlIlIl1l1IlI1IIlI.II1Il11l111II11IIl {
   @Unique
   private boolean zenith$pending;

   @Inject(
      method = {
            "addItem(Lnet/minecraft/client/gui/render/state/ItemGuiElementRenderState;)zoomSetting",
            "addText(Lnet/minecraft/client/gui/render/state/TextGuiElementRenderState;)zoomSetting",
            "addSpecialElement(Lnet/minecraft/client/gui/render/state/special/SpecialGuiElementRenderState;)zoomSetting",
            "addSimpleElement(Lnet/minecraft/client/gui/render/state/SimpleGuiElementRenderState;)zoomSetting",
            "addSimpleElementToCurrentLayer(Lnet/minecraft/client/gui/render/state/TexturedQuadGuiElementRenderState;)zoomSetting",
            "addPreparedTextElement(Lnet/minecraft/client/gui/render/state/SimpleGuiElementRenderState;)zoomSetting"
      },
      at = @At("HEAD")
   )
   private void zenith$markPending(CallbackInfo var1) {
      this.zenith$pending = true;
   }

   @Inject(method = "clear()zoomSetting", at = @At("HEAD"))
   private void zenith$clearPending(CallbackInfo var1) {
      this.zenith$pending = false;
      IllIlIll11lIlI1.clear();
   }

   @ModifyVariable(method = "addSimpleElement(Lnet/minecraft/client/gui/render/state/SimpleGuiElementRenderState;)zoomSetting", at = @At("HEAD"), argsOnly = true)
   private SimpleGuiElementRenderState zenith$tintSimple(SimpleGuiElementRenderState var1) {
      return IllIlIll11lIlI1.II1Il11l111II11IIl(var1);
   }

   @Inject(method = "addItem(Lnet/minecraft/client/gui/render/state/ItemGuiElementRenderState;)zoomSetting", at = @At("HEAD"))
   private void zenith$tintItem(ItemGuiElementRenderState var1, CallbackInfo var2) {
      IllIlIll11lIlI1.SkullItemFilter(var1);
   }

   @Inject(method = "addSpecialElement(Lnet/minecraft/client/gui/render/state/special/SpecialGuiElementRenderState;)zoomSetting", at = @At("HEAD"))
   private void zenith$tintSpecial(SpecialGuiElementRenderState var1, CallbackInfo var2) {
      IllIlIll11lIlI1.SkullItemFilter(var1);
   }

   @Override
   public boolean zenith$pending() {
      return this.zenith$pending;
   }
}
