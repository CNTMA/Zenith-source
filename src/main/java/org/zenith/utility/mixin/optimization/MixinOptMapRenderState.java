package org.zenith.utility.mixin.optimization;

import net.minecraft.client.render.MapRenderState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.zenith.I1III1llIIlII11;
import org.zenith.I1IIl1l1I;

@Mixin(MapRenderState.class)
public abstract class MixinOptMapRenderState implements I1III1llIIlII11.l1I1IlllIlI {
   @Unique
   private I1IIl1l1I.II1Il11l111II11IIl zenith$atlasSlot;

   @Override
   public void zenith$setAtlasSlot(@Nullable I1IIl1l1I.II1Il11l111II11IIl var1) {
      this.zenith$atlasSlot = var1;
   }

   @Nullable
   @Override
   public I1IIl1l1I.II1Il11l111II11IIl zenith$getAtlasSlot() {
      return this.zenith$atlasSlot;
   }
}
