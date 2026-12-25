package org.zenith.base.figura.render;

import net.minecraft.class_4587;
import net.minecraft.class_563;
import net.minecraft.class_630;
import org.zenith.base.figura.mixin.render.layers.elytra.ElytraModelAccessor;

public final class FiguraWings {
   private FiguraWings() {
   }

   public static FiguraModelEdits.Edit single(class_563 model, boolean left) {
      final ElytraModelAccessor accessor = (ElytraModelAccessor)model;
      return new FiguraModelEdits.Edit() {
         @Override
         public void apply() {
            accessor.getLeftWing().field_3665 = left;
            accessor.getRightWing().field_3665 = !left;
         }

         @Override
         public void restore() {
            class_630 leftWing = accessor.getLeftWing();
            class_630 rightWing = accessor.getRightWing();
            leftWing.field_3665 = true;
            rightWing.field_3665 = true;
         }
      };
   }

   public interface Submit {
      void submit(class_4587 var1);
   }
}
