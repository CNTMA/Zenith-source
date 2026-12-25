package org.zenith.base.figura.render;

import net.minecraft.class_10444;
import net.minecraft.class_804;
import org.zenith.base.figura.math.vector.FiguraVec3;
import org.zenith.base.figura.mixin.render.ItemRenderStateAccessor;
import org.zenith.base.figura.mixin.render.LayerRenderStateAccessor;

public final class FiguraItemTransforms {
   private FiguraItemTransforms() {
   }

   public static class_804 of(class_10444 state) {
      ItemRenderStateAccessor accessor = (ItemRenderStateAccessor)state;
      return accessor.figura$getLayerCount() <= 0 ? class_804.field_4284 : ((LayerRenderStateAccessor)accessor.figura$getLayers()[0]).figura$getTransform();
   }

   public static FiguraVec3 pos(class_804 transform) {
      return FiguraVec3.of(transform.comp_3748().x(), transform.comp_3748().y(), transform.comp_3748().z());
   }

   public static FiguraVec3 rot(class_804 transform) {
      return FiguraVec3.of(transform.comp_3747().z(), transform.comp_3747().y(), transform.comp_3747().x());
   }

   public static FiguraVec3 scale(class_804 transform) {
      return FiguraVec3.of(transform.comp_3749().x(), transform.comp_3749().y(), transform.comp_3749().z());
   }
}
