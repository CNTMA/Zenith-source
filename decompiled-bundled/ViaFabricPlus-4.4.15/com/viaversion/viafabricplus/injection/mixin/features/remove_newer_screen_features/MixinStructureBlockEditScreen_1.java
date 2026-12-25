package com.viaversion.viafabricplus.injection.mixin.features.remove_newer_screen_features;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_11905;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_342;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net/minecraft/class_497$1")
public abstract class MixinStructureBlockEditScreen_1 extends class_342 {
   public MixinStructureBlockEditScreen_1(class_327 textRenderer, int x, int y, int width, int height, class_342 copyFrom, class_2561 text) {
      super(textRenderer, x, y, width, height, copyFrom, text);
   }

   @Inject(method = "method_25400", at = @At("HEAD"), cancellable = true)
   private void removeValidation(class_11905 input, CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(super.method_25400(input));
      }
   }
}
