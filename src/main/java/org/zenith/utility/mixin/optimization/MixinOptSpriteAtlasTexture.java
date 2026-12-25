package org.zenith.utility.mixin.optimization;

import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.texture.SpriteLoader.StitchResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.Ill1IIlll1IIl1III1l1I11I1;

@Mixin(SpriteAtlasTexture.class)
public class MixinOptSpriteAtlasTexture {
   @Inject(method = "create(Lnet/minecraft/client/texture/SpriteLoader$StitchResult;)zoomSetting", at = @At("RETURN"))
   private void zenith$onCreate(StitchResult var1, CallbackInfo var2) {
      Ill1IIlll1IIl1III1l1I11I1.I1l1IIllI111IIllI1llIIll1();
   }

   @Inject(method = "clear()zoomSetting", at = @At("RETURN"))
   private void zenith$onClear(CallbackInfo var1) {
      Ill1IIlll1IIl1III1l1I11I1.I1l1IIllI111IIllI1llIIll1();
   }
}
