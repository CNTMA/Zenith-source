package com.viaversion.viafabricplus.injection.mixin.features.item.negative_item_count;

import com.viaversion.viafabricplus.features.item.negative_item_count.NegativeItemUtil;
import net.minecraft.class_124;
import net.minecraft.class_1799;
import net.minecraft.class_332;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_332.class)
public abstract class MixinGuiGraphics {
   @Redirect(method = "method_64859", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1799;method_7947()I"))
   private int handleNegativeItemCount(class_1799 instance) {
      return NegativeItemUtil.getCount(instance);
   }

   @Redirect(method = "method_64859", at = @At(value = "INVOKE", target = "Ljava/lang/String;valueOf(I)Ljava/lang/String;", remap = false))
   private String makeTextRed(int count) {
      return count <= 0 ? class_124.field_1061.toString() + count : String.valueOf(count);
   }
}
