package org.zenith;

import java.util.List;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.jetbrains.annotations.Nullable;

public interface llII1lI1I1l {
   void zenith$setProfileName(@Nullable String var1);

   @Nullable
   static String II1Il11l111II11IIl(PlayerEntityRenderState var0) {
      return ((llII1lI1I1l)var0).zenith$profileName();
   }

   void zenith$setWardrobeLoadout(@Nullable List<WardrobeItem> var1);

   @Nullable
   List<WardrobeItem> zenith$wardrobeLoadout();

   @Nullable
   String zenith$profileName();
}
