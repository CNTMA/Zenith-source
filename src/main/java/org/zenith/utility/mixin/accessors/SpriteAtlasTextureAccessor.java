package org.zenith.utility.mixin.accessors;

import java.util.List;
import java.util.Map;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(SpriteAtlasTexture.class)
public interface SpriteAtlasTextureAccessor {
   @Accessor("sprites")
   Map<Identifier, Sprite> zenith$sprites();

   @Accessor("spritesToLoad")
   List<Sprite> zenith$spritesToLoad();

   @Accessor("spritesToLoad")
   void zenith$setSpritesToLoad(List<Sprite> var1);

   @Accessor("mipLevel")
   int zenith$mipLevel();

   @Invoker("upload")
   void zenith$upload();
}
