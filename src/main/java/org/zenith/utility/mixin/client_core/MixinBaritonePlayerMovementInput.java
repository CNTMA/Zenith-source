package org.zenith.utility.mixin.client_core;

import com.darkmagician6.eventapi.EventManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.IlIll11I1lll1II1llI1I1II;
import org.zenith.PlayerInputEvent;
import org.zenith.client.modules.impl.player.AutoWarden;
import org.zenith.client.modules.impl.player.EndLooter;

@Mixin(targets = "baritone/utils/PlayerMovementInput", remap = false)
public abstract class MixinBaritonePlayerMovementInput extends Input {
   @Inject(method = {"method_3129()zoomSetting", "method_3129"}, at = @At("TAIL"), require = 0)
   private void zenith$moveInput(CallbackInfo var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null
         && var2.player.input == this
         && (AutoWarden.l1Il11l1III1I1l11lIl1lI11IIIl.isEnabled() || EndLooter.IlIlIIl1IllllIlIIllI1.isEnabled())) {
         PlayerInputEvent var3 = new PlayerInputEvent(this.playerInput);
         EventManager.call(var3);
         PlayerInput var4 = var3.Il1l11I1I1Il1lIl1lI1l();
         if (var4 != null) {
            this.playerInput = new PlayerInput(var4.forward(), var4.backward(), var4.left(), var4.right(), var4.jump(), var4.sneak(), var4.sprint());
            this.movementVector = IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(
               new Vec2f(zenith$multiplier(var4.left(), var4.right()), zenith$multiplier(var4.forward(), var4.backward()))
            );
         }
      }
   }

   @Unique
   private static float zenith$multiplier(boolean var0, boolean var1) {
      if (var0 == var1) {
         return 0.0F;
      } else {
         return var0 ? 1.0F : -1.0F;
      }
   }
}
