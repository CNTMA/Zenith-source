package org.zenith.utility.mixin.render;

import net.minecraft.client.gui.render.state.TextGuiElementRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.IllIlIll11lIlI1;

@Mixin(TextGuiElementRenderState.class)
public class MixinTextGuiElementTint {
   @Shadow
   @Final
   @Mutable
   public int color;
   @Shadow
   @Final
   @Mutable
   public int backgroundColor;

   @Inject(
      method = "<init>(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/OrderedText;Lorg/joml/Matrix3x2fc;IIIIZZLnet/minecraft/client/gui/ScreenRect;)zoomSetting",
      at = @At("RETURN")
   )
   private void zenith$tint(CallbackInfo var1) {
      float[] var2 = IllIlIll11lIlI1.III1lI1lIll11I11I1I1llll();
      if (var2 != null) {
         this.color = IllIlIll11lIlI1.II1Il11l111II11IIl(this.color, var2, false);
         this.backgroundColor = IllIlIll11lIlI1.II1Il11l111II11IIl(this.backgroundColor, var2, false);
      }
   }
}
