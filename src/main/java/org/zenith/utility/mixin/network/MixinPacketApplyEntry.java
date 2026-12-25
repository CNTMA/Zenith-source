package org.zenith.utility.mixin.network;

import com.darkmagician6.eventapi.EventManager;
import net.minecraft.network.packet.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.l111IlI1IIIl11I1II1l1l;

@Mixin(targets = "net/minecraft/network/PacketApplyBatcher$Entry")
public abstract class MixinPacketApplyEntry {
   @Shadow
   public abstract Packet<?> packet();

   @Inject(method = "apply()zoomSetting", at = @At("HEAD"), cancellable = true)
   private void zenith$beforeApply(CallbackInfo var1) {
      if (EventManager.hasListeners(l111IlI1IIIl11I1II1l1l.class)) {
         if (((l111IlI1IIIl11I1II1l1l)EventManager.call(new l111IlI1IIIl11I1II1l1l(this.packet()))).isCancelled()) {
            var1.cancel();
         }
      }
   }
}
