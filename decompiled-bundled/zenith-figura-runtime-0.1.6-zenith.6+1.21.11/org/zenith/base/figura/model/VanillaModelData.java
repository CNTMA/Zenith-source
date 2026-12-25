package org.zenith.base.figura.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_583;
import net.minecraft.class_630;
import net.minecraft.class_922;
import org.zenith.base.figura.math.vector.FiguraVec3;

public class VanillaModelData {
   public final Map<ParentType, VanillaModelData.PartData> partMap = new HashMap<ParentType, VanillaModelData.PartData>() {
      {
         for (ParentType value : ParentType.values()) {
            if (value.provider != null) {
               this.put(value, new VanillaModelData.PartData());
            }
         }
      }
   };

   public void update(class_922<?, ?, ?> entityRenderer) {
      for (Entry<ParentType, VanillaModelData.PartData> entry : this.partMap.entrySet()) {
         ParentType parent = entry.getKey();
         class_583<?> vanillaModel = entityRenderer.method_4038();
         if (vanillaModel != null) {
            this.update(parent, vanillaModel);
         }
      }
   }

   public void update(ParentType parent, class_583<?> model) {
      class_630 part = parent.provider.func.apply(model);
      if (part != null) {
         this.update(parent, part);
      }
   }

   public void update(ParentType parent, class_630 part) {
      VanillaModelData.PartData data = this.partMap.get(parent);
      if (data != null) {
         data.updateFromPart(part);
      }
   }

   public static class PartData {
      public final FiguraVec3 pos = FiguraVec3.of();
      public final FiguraVec3 rot = FiguraVec3.of();
      public final FiguraVec3 scale = FiguraVec3.of();
      public Boolean visible = null;

      private void updateFromPart(class_630 model) {
         this.pos.set(model.field_3657, model.field_3656, -model.field_3655);
         this.rot.set(Math.toDegrees(-model.field_3654), Math.toDegrees(-model.field_3675), Math.toDegrees(model.field_3674));
         this.scale.set(model.field_37938, model.field_37939, model.field_37940);
         this.visible = model.field_3665;
      }
   }
}
