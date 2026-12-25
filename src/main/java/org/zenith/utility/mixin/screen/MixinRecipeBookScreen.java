package org.zenith.utility.mixin.screen;

import com.darkmagician6.eventapi.EventManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.RecipeBookScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.AbstractRecipeScreenHandler;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.l1IIIllI1Ill11111l11l1I;
import org.zenith.l1lI1l1111II111I11l;

@Mixin(RecipeBookScreen.class)
public abstract class MixinRecipeBookScreen<ratioSetting extends AbstractRecipeScreenHandler> extends HandledScreen<ratioSetting> {
   public MixinRecipeBookScreen(ratioSetting var1, PlayerInventory var2, Text var3) {
      super(var1, var2, var3);
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)zoomSetting", at = @At("RETURN"))
   private void zenith$finishRender(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      EventManager.call(new l1lI1l1111II111I11l(var1, this.focusedSlot, this.backgroundWidth, this.backgroundHeight));
      l1IIIllI1Ill11111l11l1I var6 = (l1IIIllI1Ill11111l11l1I)this;
      var6.zenith$betterMinecraft$popScaleIfNeeded(var1);
      var6.zenith$betterMinecraft$finishClosingAnimation();
   }
}
