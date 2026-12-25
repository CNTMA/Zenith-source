package org.zenith.utility.mixin.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.BossBarHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.l1IIlllI1II11l;

@Mixin(BossBarHud.class)
public class MixinBossBarHud {
   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;)zoomSetting", at = @At("HEAD"), cancellable = true)
   private void zenith$islandTakesOver(DrawContext var1, CallbackInfo var2) {
      if (l1IIlllI1II11l.ll11lII1()) {
         var2.cancel();
      }
   }
}
