package org.zenith.utility.mixin.optimization;

import texture2.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.client.texture.MapTextureManager;
import net.minecraft.client.texture.TextureManager;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.I1III1llIIlII11;
import org.zenith.I1IIl1l1I;

@Mixin(MapTextureManager.class)
public abstract class MixinOptMapTextureManager implements I1III1llIIlII11.II1Il11l111II11IIl {
   @Shadow
   @Final
   private Int2ObjectMap<?> texturesByMapId;
   @Shadow
   @Final
   TextureManager textureManager;
   @Unique
   private I1IIl1l1I zenith$atlasPool;

   @Override
   public I1IIl1l1I zenith$getAtlasPool() {
      if (this.zenith$atlasPool == null) {
         this.zenith$atlasPool = new I1IIl1l1I();
      }

      return this.zenith$atlasPool;
   }

   @Override
   public TextureManager zenith$getTextureManager() {
      return this.textureManager;
   }

   @Nullable
   @Override
   public I1IIl1l1I.II1Il11l111II11IIl zenith$getAtlasSlot(int var1) {
      if (this.zenith$atlasPool != null && !this.zenith$atlasPool.isEmpty()) {
         return this.texturesByMapId.get(var1) instanceof I1III1llIIlII11.IllI1l1l1 var3 ? var3.zenith$getAtlasSlot() : null;
      } else {
         return null;
      }
   }

   @Inject(method = "clear()zoomSetting", at = @At("RETURN"))
   private void zenith$clearMapAtlas(CallbackInfo var1) {
      if (this.zenith$atlasPool != null) {
         this.zenith$atlasPool.IllI1l1l1(this.textureManager);
      }
   }
}
