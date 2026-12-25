package com.viaversion.viafabricplus.injection.mixin.features.item.filter_creative_tabs;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.features.item.filter_creative_tabs.VersionedRegistries;
import com.viaversion.viafabricplus.settings.impl.GeneralSettings;
import net.minecraft.class_1761;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_7699;
import net.minecraft.class_7923;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net/minecraft/class_1761$class_7703")
public abstract class MixinCreativeModeTab_ItemDisplayBuilder {
   @Shadow
   @Final
   private class_1761 field_40189;

   @WrapOperation(method = "method_45417", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1792;method_45382(Lnet/minecraft/class_7699;)Z"))
   private boolean removeUnknownItems(class_1792 instance, class_7699 featureSet, Operation<Boolean> original, @Local(argsOnly = true) class_1799 stack) {
      boolean originalValue = (Boolean)original.call(new Object[]{instance, featureSet});
      int index = GeneralSettings.INSTANCE.removeNotAvailableItemsFromCreativeTab.getIndex();
      if (index != 2 && !class_310.method_1551().method_1542()) {
         return index == 1 && !class_7923.field_44687.method_10221(this.field_40189).method_12836().equals("minecraft")
            ? originalValue
            : VersionedRegistries.keepItem(stack) && originalValue;
      } else {
         return originalValue;
      }
   }
}
