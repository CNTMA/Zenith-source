package org.zenith.base.figura.mixin.render.command;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.class_11793;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_630;
import net.minecraft.class_11661.class_11789;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.zenith.base.figura.render.FiguraModelEdits;

@Mixin(class_11793.class)
public abstract class ModelPartCommandRendererMixin {
   @WrapOperation(
      method = "method_73543(Lnet/minecraft/class_11788;Lnet/minecraft/class_4597$class_4598;Lnet/minecraft/class_4618;Lnet/minecraft/class_4597$class_4598;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_630;method_22699(Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;III)V")
   )
   private void figura$renderWithEdit(
      class_630 part, class_4587 matrices, class_4588 consumer, int light, int overlay, int color, Operation<Void> original, @Local class_11789 command
   ) {
      FiguraModelEdits.Edit edit = FiguraModelEdits.get(command);
      if (edit == null) {
         original.call(new Object[]{part, matrices, consumer, light, overlay, color});
      } else {
         edit.apply();

         try {
            original.call(new Object[]{part, matrices, consumer, light, overlay, color});
         } finally {
            edit.restore();
         }
      }
   }
}
