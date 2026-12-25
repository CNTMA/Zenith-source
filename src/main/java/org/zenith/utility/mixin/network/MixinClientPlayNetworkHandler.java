package org.zenith.utility.mixin.network;

import com.darkmagician6.eventapi.EventManager;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.II1ll11lIl1l1I1ll1lllI1l;
import org.zenith.Rotation;
import org.zenith.IIlIlIl11II1I;
import org.zenith.IlI11I1Il11;
import org.zenith.l111IlI1IIIl11I1II1l1l;
import org.zenith.lIlII1lIlIllI1lIIl1IIIIll1l;
import org.zenith.ChatReceiveEvent;
import org.zenith.base.comand.CommandManager;

@Mixin(ClientPlayNetworkHandler.class)
public class MixinClientPlayNetworkHandler {
   @Redirect(
      method = "onBundle(Lnet/minecraft/network/packet/s2c/play/BundleS2CPacket;)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/network/packet/Packet;apply(Lnet/minecraft/network/listener/PacketListener;)zoomSetting")
   )
   private void zenith$applyBundled(Packet<?> var1, PacketListener var2) {
      if (!EventManager.hasListeners(l111IlI1IIIl11I1II1l1l.class)
         || !((l111IlI1IIIl11I1II1l1l)EventManager.call(new l111IlI1IIIl11I1II1l1l(var1))).isCancelled()) {
         zenith$apply(var1, var2);
      }
   }

   private static <ratioSetting extends PacketListener> void zenith$apply(Packet<?> var0, PacketListener var1) {
      var0.apply(var1);
   }

   @Inject(method = "sendChatMessage(Ljava/lang/String;)zoomSetting", at = @At("HEAD"), cancellable = true)
   private void sendChatMessageHook(@NotNull String var1, CallbackInfo var2) {
      CommandManager var3 = II1Il11l111II11IIl.l1I1IlllIlI().CloudAvatarApi();
      String var4 = var3.getPrefix();
      if (var1.startsWith(var4)) {
         String var10 = var1.substring(var4.length());
         int var6 = var10.indexOf(32);
         String var7 = var6 < 0 ? var10 : var10.substring(0, var6);
         if (var3.getDispatcher().getRoot().getChild(var7) != null) {
            try {
               var3.getDispatcher().execute(var10, var3.getSource());
            } catch (CommandSyntaxException var9) {
            }
         } else {
            EventManager.call(
               new IIlIlIl11II1I(var1, IIlIlIl11II1I.II1Il11l111II11IIl.I11IIlIl1II111lIIIIlIIll, IIlIlIl11II1I.l1I1IlllIlI.IIIl1l1I111I1II1lllll111I1I)
            );
         }

         var2.cancel();
      } else {
         IIlIlIl11II1I var5 = new IIlIlIl11II1I(
            var1, IIlIlIl11II1I.II1Il11l111II11IIl.I11IIlIl1II111lIIIIlIIll, IIlIlIl11II1I.l1I1IlllIlI.IIIl1l1I111I1II1lllll111I1I
         );
         EventManager.call(var5);
         if (var5.isCancelled()) {
            var2.cancel();
         }
      }
   }

   @Inject(method = "sendChatMessage(Ljava/lang/String;)zoomSetting", at = @At("RETURN"))
   private void sendChatMessageHookPost(@NotNull String var1, CallbackInfo var2) {
      IIlIlIl11II1I var3 = new IIlIlIl11II1I(
         var1, IIlIlIl11II1I.II1Il11l111II11IIl.lllIllIII1I11II1lIIll1IIlIll, IIlIlIl11II1I.l1I1IlllIlI.IIIl1l1I111I1II1lllll111I1I
      );
      EventManager.call(var3);
   }

   @Inject(method = "sendChatCommand(Ljava/lang/String;)zoomSetting", at = @At("HEAD"), cancellable = true)
   private void sendChatCommandMessageHook(@NotNull String var1, CallbackInfo var2) {
      IIlIlIl11II1I var3 = new IIlIlIl11II1I(
         var1, IIlIlIl11II1I.II1Il11l111II11IIl.I11IIlIl1II111lIIIIlIIll, IIlIlIl11II1I.l1I1IlllIlI.Ill1lIIlII1llIl1lIlll1lI1
      );
      EventManager.call(var3);
      if (var3.isCancelled()) {
         var2.cancel();
      }
   }

   @Inject(method = "sendChatCommand(Ljava/lang/String;)zoomSetting", at = @At("RETURN"))
   private void sendChatCommandHookPost(@NotNull String var1, CallbackInfo var2) {
      IIlIlIl11II1I var3 = new IIlIlIl11II1I(
         var1, IIlIlIl11II1I.II1Il11l111II11IIl.lllIllIII1I11II1lIIll1IIlIll, IIlIlIl11II1I.l1I1IlllIlI.Ill1lIIlII1llIl1lIlll1lI1
      );
      EventManager.call(var3);
   }

   @Inject(
      method = "onGameMessage(Lnet/minecraft/network/packet/s2c/play/GameMessageS2CPacket;)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/message/MessageHandler;onGameMessage(Lnet/minecraft/text/Text;Z)zoomSetting"),
      cancellable = true
   )
   private void onGameMessage(GameMessageS2CPacket var1, CallbackInfo var2) {
      ChatReceiveEvent var3 = new ChatReceiveEvent(var1.content());
      EventManager.call(var3);
      if (var3.isCancelled()) {
         var2.cancel();
         if (var3.lIllll1IlllI1ll1ll()) {
            MinecraftClient.getInstance().getMessageHandler().onGameMessage(var3.I1I1111111I1l1lIll11(), var1.overlay());
         }
      }
   }

   @Inject(method = "onEntityStatus(Lnet/minecraft/network/packet/s2c/play/EntityStatusS2CPacket;)zoomSetting", at = @At("RETURN"))
   private void updateHealth(EntityStatusS2CPacket var1, CallbackInfo var2) {
      EventManager.call(new IlI11I1Il11(var1));
   }

   @Inject(method = "onHealthUpdate(Lnet/minecraft/network/packet/s2c/play/HealthUpdateS2CPacket;)zoomSetting", at = @At("RETURN"))
   private void updateHealth(HealthUpdateS2CPacket var1, CallbackInfo var2) {
      EventManager.call(new II1ll11lIl1l1I1ll1lllI1l());
   }

   @Inject(
      method = "onExplosion(Lnet/minecraft/network/packet/s2c/play/ExplosionS2CPacket;)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/network/PacketApplyBatcher;)zoomSetting",
         shift = Shift.AFTER
      )
   )
   private void zenith$explosionApplied(ExplosionS2CPacket var1, CallbackInfo var2) {
      EventManager.call(new lIlII1lIlIllI1lIIl1IIIIll1l(var1.center(), var1.radius()));
   }

   @ModifyExpressionValue(
      method = {
            "onPlayerPositionLook(Lnet/minecraft/network/packet/s2c/play/PlayerPositionLookS2CPacket;)zoomSetting",
            "onPlayerRotation(Lnet/minecraft/network/packet/s2c/play/PlayerRotationS2CPacket;)zoomSetting"
      },
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;getYaw()F")
   )
   private float hookSilentRotationYaw(float var1) {
      Rotation var2 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II();
      return var2 == null ? var1 : var2.I1lIlI1lI11I1lIIII();
   }

   @ModifyExpressionValue(
      method = {
            "onPlayerPositionLook(Lnet/minecraft/network/packet/s2c/play/PlayerPositionLookS2CPacket;)zoomSetting",
            "onPlayerRotation(Lnet/minecraft/network/packet/s2c/play/PlayerRotationS2CPacket;)zoomSetting"
      },
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;getPitch()F")
   )
   private float hookSilentRotationPitch(float var1) {
      Rotation var2 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II();
      return var2 == null ? var1 : var2.lIl11l1I1lllI1I1l();
   }
}
