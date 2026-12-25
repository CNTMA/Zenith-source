package org.zenith.utility.mixin.screen;

import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.l1Illl11lI1l11I1lI1llII1l11I1;
import org.zenith.Globals;

@Mixin(ChatScreen.class)
public class MixinChatScreen extends Screen implements Globals {
   protected MixinChatScreen(Text var1) {
      super(var1);
   }

   @Inject(method = "sendMessage(Ljava/lang/String;Z)zoomSetting", at = @At("HEAD"), cancellable = false)
   private void onSendMessage(String var1, boolean var2, CallbackInfo var3) {
   }

   @Inject(method = "mouseScrolled(DDDD)Z", at = @At("HEAD"), cancellable = true)
   private void zenith$musicVolume(double var1, double var3, double var5, double var7, CallbackInfoReturnable<Boolean> var9) {
      if (var7 != 0.0 && l1Illl11lI1l11I1lI1llII1l11I1.l1l1I1I1II1Il1l1lI(var7)) {
         var9.setReturnValue(true);
      }
   }
}
