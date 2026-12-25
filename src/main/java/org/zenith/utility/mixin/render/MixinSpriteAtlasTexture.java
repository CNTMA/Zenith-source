package org.zenith.utility.mixin.render;

import net.minecraft.client.texture.SpriteAtlasTexture;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.RenderManager;
import org.zenith.l1IllI1lII1111II1III1lllII;

@Mixin(SpriteAtlasTexture.class)
public class MixinSpriteAtlasTexture {
   @Inject(method = "upload()zoomSetting", at = @At("TAIL"))
   private void zenith$applyAnisotropy(CallbackInfo var1) {
      RenderManager.II1Il11l111II11IIl((SpriteAtlasTexture)this);
      LoggerFactory.getLogger("Zenith/Render").info("snow foliage painted: {} sprites", l1IllI1lII1111II1III1lllII.Nj);
   }
}
