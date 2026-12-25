package com.viaversion.viafabricplus.injection.mixin.features.remove_newer_screen_features;

import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import net.minecraft.class_477;
import net.minecraft.class_5676;
import net.minecraft.class_2593.class_2594;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_477.class)
public abstract class MixinCommandBlockEditScreen {
   @Shadow
   private class_5676<class_2594> field_2869;
   @Shadow
   private class_5676<Boolean> field_2871;
   @Shadow
   private class_5676<Boolean> field_2866;

   @Shadow
   public abstract void method_2457();

   @Inject(method = "method_25426", at = @At("TAIL"))
   private void removeWidgets(CallbackInfo ci) {
      if (DebugSettings.INSTANCE.hideModernCommandBlockScreenFeatures.isEnabled()) {
         this.field_2869.field_22764 = false;
         this.field_2871.field_22764 = false;
         this.field_2866.field_22764 = false;
         this.method_2457();
      }
   }
}
