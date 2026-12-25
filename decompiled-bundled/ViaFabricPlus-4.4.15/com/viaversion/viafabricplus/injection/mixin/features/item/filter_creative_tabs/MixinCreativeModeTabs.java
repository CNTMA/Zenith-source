package com.viaversion.viafabricplus.injection.mixin.features.item.filter_creative_tabs;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.settings.impl.GeneralSettings;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_7699;
import net.minecraft.class_7706;
import net.minecraft.class_1761.class_8128;
import net.minecraft.class_7225.class_7874;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_7706.class)
public abstract class MixinCreativeModeTabs {
   @Shadow
   @Nullable
   private static class_8128 field_42466;
   @Unique
   private static ProtocolVersion viaFabricPlus$version;
   @Unique
   private static int viaFabricPlus$state;

   @Shadow
   private static void method_47337(class_8128 displayContext) {
   }

   @Inject(method = "method_47330", at = @At("HEAD"), cancellable = true)
   private static void trackLastVersion(class_7699 enabledFeatures, boolean operatorEnabled, class_7874 lookup, CallbackInfoReturnable<Boolean> cir) {
      if (viaFabricPlus$version != ProtocolTranslator.getTargetVersion()
         || viaFabricPlus$state != GeneralSettings.INSTANCE.removeNotAvailableItemsFromCreativeTab.getIndex()) {
         viaFabricPlus$version = ProtocolTranslator.getTargetVersion();
         viaFabricPlus$state = GeneralSettings.INSTANCE.removeNotAvailableItemsFromCreativeTab.getIndex();
         field_42466 = new class_8128(enabledFeatures, operatorEnabled, lookup);
         method_47337(field_42466);
         cir.setReturnValue(true);
      }
   }
}
