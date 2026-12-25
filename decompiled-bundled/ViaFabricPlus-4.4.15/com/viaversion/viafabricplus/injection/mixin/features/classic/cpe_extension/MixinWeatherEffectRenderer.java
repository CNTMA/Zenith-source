package com.viaversion.viafabricplus.injection.mixin.features.classic.cpe_extension;

import com.viaversion.viafabricplus.features.classic.cpe_extension.CPEAdditions;
import java.util.List;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_9976;
import net.minecraft.class_1959.class_1963;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_9976.class)
public abstract class MixinWeatherEffectRenderer {
   @Redirect(method = "method_62320", at = @At(value = "INVOKE", target = "Ljava/util/List;isEmpty()Z"))
   private boolean forceSnow(List<?> instance) {
      return CPEAdditions.isSnowing() ? false : instance.isEmpty();
   }

   @Inject(method = "method_62317", at = @At("HEAD"), cancellable = true)
   private void forceSnow(class_1937 world, class_2338 pos, CallbackInfoReturnable<class_1963> cir) {
      if (CPEAdditions.isSnowing()) {
         cir.setReturnValue(class_1963.field_9383);
      }
   }
}
