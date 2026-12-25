package org.zenith.utility.mixin.render;

import net.minecraft.client.gui.DrawContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.ll11II111111I1I1IlIIl11111lI1;

@Mixin(DrawContext.class)
public abstract class MixinDrawContextScissor {
   @Inject(method = "enableScissor(IIII)zoomSetting", at = @At("TAIL"))
   private void zenith$pushScissor(int var1, int var2, int var3, int var4, CallbackInfo var5) {
      ll11II111111I1I1IlIIl11111lI1.II1Il11l111II11IIl(((DrawContext)this).scissorStack.peekLast());
   }

   @Inject(method = "disableScissor()zoomSetting", at = @At("TAIL"))
   private void zenith$popScissor(CallbackInfo var1) {
      ll11II111111I1I1IlIIl11111lI1.II1Il11l111II11IIl(((DrawContext)this).scissorStack.peekLast());
   }
}
