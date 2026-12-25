package org.zenith.base.figura.mixin.input;

import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_309;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.FiguraMod;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.lua.api.keybind.FiguraKeybind;

@Mixin(class_309.class)
public class KeyboardMixin {
   @Shadow
   @Final
   private class_310 field_1678;

   @Inject(method = "method_1466(JILnet/minecraft/class_11908;)V", at = @At("HEAD"), cancellable = true)
   private void figura$onKey(long window, int action, class_11908 input, CallbackInfo ci) {
      if (window == this.field_1678.method_22683().method_4490()) {
         Avatar avatar = AvatarManager.getAvatarForPlayer(FiguraMod.getLocalPlayerUUID());
         if (avatar != null && avatar.luaRuntime != null && avatar.luaRuntime.keybinds != null) {
            if (!avatar.keyPressEvent(input.comp_4795(), action, input.comp_4797())
               || !this.field_1678.field_1729.method_1613() && this.field_1678.field_1755 != null) {
               if (avatar.luaRuntime != null
                  && FiguraKeybind.set(avatar.luaRuntime.keybinds.keyBindings, class_3675.method_15985(input), action != 0, input.comp_4797())) {
                  ci.cancel();
               }
            } else {
               ci.cancel();
            }
         }
      }
   }

   @Inject(method = "method_1457(JLnet/minecraft/class_11905;)V", at = @At("HEAD"))
   private void figura$onChar(long window, class_11905 input, CallbackInfo ci) {
      Avatar avatar = AvatarManager.getAvatarForPlayer(FiguraMod.getLocalPlayerUUID());
      if (avatar != null) {
         avatar.charTypedEvent(Character.toString(input.comp_4793()), input.comp_4794(), input.comp_4793());
      }
   }
}
