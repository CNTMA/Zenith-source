package org.zenith.utility.mixin.optimization;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.I11IlIIlI11l111lIIlIl1lIl;
import org.zenith.Ill1IIlll1IIl1III1l1I11I1;

@Mixin(MinecraftClient.class)
public class MixinOptMinecraftClientBlocks {
   @Inject(method = "tick()zoomSetting", at = @At("HEAD"))
   private void zenith$optTick(CallbackInfo var1) {
      Ill1IIlll1IIl1III1l1I11I1.l1111111lIIIIII1llIlIll();
   }

   @ModifyReturnValue(method = "isAmbientOcclusionEnabled()Z", at = @At("RETURN"))
   private static boolean zenith$flatMovingBlock(boolean var0) {
      return var0 && (!I11IlIIlI11l111lIIlIl1lIl.Iq || !Ill1IIlll1IIl1III1l1I11I1.II11I1l1IlIIlllI1lllll1ll());
   }
}
