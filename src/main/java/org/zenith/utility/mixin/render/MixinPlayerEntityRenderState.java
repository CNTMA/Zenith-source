package org.zenith.utility.mixin.render;

import java.util.List;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.zenith.WardrobeItem;
import org.zenith.llII1lI1I1l;

@Mixin(PlayerEntityRenderState.class)
public class MixinPlayerEntityRenderState implements llII1lI1I1l {
   @Unique
   private String zenith$profileName;
   @Unique
   private List<WardrobeItem> zenith$wardrobeLoadout;

   @Override
   public String zenith$profileName() {
      return this.zenith$profileName;
   }

   @Override
   public void zenith$setProfileName(String var1) {
      this.zenith$profileName = var1;
   }

   @Override
   public List<WardrobeItem> zenith$wardrobeLoadout() {
      return this.zenith$wardrobeLoadout;
   }

   @Override
   public void zenith$setWardrobeLoadout(List<WardrobeItem> var1) {
      this.zenith$wardrobeLoadout = var1;
   }
}
