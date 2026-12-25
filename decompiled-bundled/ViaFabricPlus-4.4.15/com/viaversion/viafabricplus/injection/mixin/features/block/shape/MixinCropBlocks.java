package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import net.minecraft.class_2248;
import net.minecraft.class_2271;
import net.minecraft.class_2302;
import net.minecraft.class_2439;
import net.minecraft.class_265;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_2302.class, class_2271.class, class_2439.class})
public abstract class MixinCropBlocks {
   @Unique
   private static final class_265 viaFabricPlus$shape_r1_8_x = class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 4.0, 16.0);

   @Inject(method = "method_9530", at = @At("HEAD"), cancellable = true)
   private void changeOutlineShape(CallbackInfoReturnable<class_265> cir) {
      if (DebugSettings.INSTANCE.legacyCropOutlines.isEnabled()) {
         cir.setReturnValue(viaFabricPlus$shape_r1_8_x);
      }
   }
}
