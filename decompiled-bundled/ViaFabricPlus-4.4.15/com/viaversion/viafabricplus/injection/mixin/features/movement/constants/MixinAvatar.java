package com.viaversion.viafabricplus.injection.mixin.features.movement.constants;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_11890;
import net.minecraft.class_1657;
import net.minecraft.class_4048;
import net.minecraft.class_4050;
import net.minecraft.class_9064;
import net.minecraft.class_9066;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_11890.class)
public abstract class MixinAvatar {
   @Unique
   private static final class_4048 viaFabricPlus$sneaking_dimensions_v1_13_2 = class_4048.method_18384(0.6F, 1.65F)
      .method_55685(1.54F)
      .method_55684(class_9066.method_55673().method_55683(class_9064.field_47744, class_1657.field_62512));
   @Unique
   private static final class_4048 viaFabricPlus$sneaking_dimensions_v1_8 = class_4048.method_18384(0.6F, 1.8F)
      .method_55685(1.54F)
      .method_55684(class_9066.method_55673().method_55683(class_9064.field_47744, class_1657.field_62512));

   @Inject(method = "method_55694", at = @At("HEAD"), cancellable = true)
   private void modifyDimensions(class_4050 pose, CallbackInfoReturnable<class_4048> cir) {
      if (pose == class_4050.field_18081) {
         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
            cir.setReturnValue(viaFabricPlus$sneaking_dimensions_v1_8);
         } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2)) {
            cir.setReturnValue(viaFabricPlus$sneaking_dimensions_v1_13_2);
         }
      }
   }
}
