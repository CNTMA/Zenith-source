package org.zenith.utility.mixin.network;

import com.darkmagician6.eventapi.EventManager;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.Globals;
import org.zenith.lIllI1llllIII1;
import org.zenith.lll111IIIlI1Il1l1Ill1Il1l;
import org.zenith.PacketEvent;

@Mixin(ClientConnection.class)
public abstract class MixinClientConnection implements Globals {
   @Unique
   private boolean stackOverflowFix;
   @Shadow
   private PacketListener packetListener;

   @Shadow
   public abstract void send(Packet<?> var1);

   @Inject(
      method = "handlePacket(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;)zoomSetting",
      at = @At("HEAD"),
      cancellable = true
   )
   private static <ratioSetting extends PacketListener> void triggerReceivePacketEvent(Packet<ratioSetting> var0, PacketListener var1, CallbackInfo var2) {
      if (EventManager.hasListeners(PacketEvent.class)) {
         PacketEvent var3 = new PacketEvent(PacketEvent.II1Il11l111II11IIl.lI111l1II111l1I, var0, var1);
         EventManager.call(var3);
         if (var3.isCancelled()) {
            var2.cancel();
         }
      }
   }

   @Inject(method = "send(Lnet/minecraft/network/packet/Packet;)zoomSetting", at = @At("HEAD"), cancellable = true)
   public void triggerSendPacketEvent(Packet<?> var1, CallbackInfo var2) {
      if (!this.stackOverflowFix) {
         if (EventManager.hasListeners(lll111IIIlI1Il1l1Ill1Il1l.class)) {
            lll111IIIlI1Il1l1Ill1Il1l var3 = new lll111IIIlI1Il1l1Ill1Il1l(var1);
            EventManager.call(var3);
            if (var3.isCancelled()) {
               var2.cancel();
               return;
            }
         }

         Packet var8 = var1;
         if (EventManager.hasListeners(PacketEvent.class)) {
            PacketEvent var4 = new PacketEvent(PacketEvent.II1Il11l111II11IIl.Ill1llI1IIl11I1, var1);
            EventManager.call(var4);
            if (var4.isCancelled()) {
               var2.cancel();
               return;
            }

            var8 = var4.lII11l1II11lllI111I1l1I1l1();
            if (var8 != var1) {
               var2.cancel();

               try {
                  this.stackOverflowFix = true;
                  this.send(var8);
               } finally {
                  this.stackOverflowFix = false;
               }
            }
         }

         if (EventManager.hasListeners(lIllI1llllIII1.class)) {
            EventManager.call(new lIllI1llllIII1(var8));
         }
      }
   }
}
