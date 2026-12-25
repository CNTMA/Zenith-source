package org.zenith.utility.mixin.scripting;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.I1IlII1l1II1lI;

@Mixin(AbstractClientPlayerEntity.class)
public abstract class MixinScriptSkin {
   @Inject(method = "getSkin()Lnet/minecraft/entity/player/SkinTextures;", at = @At("RETURN"), cancellable = true)
   private void zenith$scriptSkin(CallbackInfoReturnable<SkinTextures> var1) {
      if (I1IlII1l1II1lI.l1Il1I1II1IllIl1lIll1111l1lll()) {
         if (this == MinecraftClient.getInstance().player) {
            SkinTextures var2 = (SkinTextures)var1.getReturnValue();
            if (var2 != null) {
               var1.setReturnValue(I1IlII1l1II1lI.II1Il11l111II11IIl(var2));
            }
         }
      }
   }
}
