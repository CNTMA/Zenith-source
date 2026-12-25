package org.zenith.utility.mixin.network;

import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Rotation;

@Mixin(PlayerInteractItemC2SPacket.class)
public class MixinPlayerInteractItemC2SPacket {
   @Shadow
   public float yaw;
   @Shadow
   public float pitch;

   @Inject(method = "<init>(Lnet/minecraft/util/Hand;IFF)zoomSetting", at = @At("RETURN"))
   private void modifyRotation(Hand var1, int var2, float var3, float var4, CallbackInfo var5) {
      if (II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II() != null) {
         Rotation var6 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II();
         this.yaw = var6.I1lIlI1lI11I1lIIII();
         this.pitch = var6.lIl11l1I1lllI1I1l();
      }
   }
}
