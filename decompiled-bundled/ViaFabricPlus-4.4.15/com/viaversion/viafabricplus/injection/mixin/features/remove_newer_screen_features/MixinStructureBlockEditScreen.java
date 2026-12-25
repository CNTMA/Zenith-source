package com.viaversion.viafabricplus.injection.mixin.features.remove_newer_screen_features;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_2561;
import net.minecraft.class_2776;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_497;
import net.minecraft.class_5676;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_497.class)
public abstract class MixinStructureBlockEditScreen {
   @Shadow
   private class_5676<Boolean> field_55862;
   @Shadow
   @Final
   private static class_2561 field_55863;
   @Shadow
   private class_342 field_3005;

   @Inject(method = "method_32650", at = @At("RETURN"))
   private void hideStrictButton(class_2776 mode, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
         this.field_55862.field_22764 = false;
      }
   }

   @WrapWithCondition(
      method = "method_25394",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_332;method_27535(Lnet/minecraft/class_327;Lnet/minecraft/class_2561;III)V")
   )
   private boolean hideStrictText(class_332 instance, class_327 textRenderer, class_2561 text, int x, int y, int color) {
      return text == field_55863 ? ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_21_4) : true;
   }

   @Inject(method = "method_25426", at = @At("TAIL"))
   private void changeInputNameMaxLength(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_18_2)) {
         this.field_3005.method_1880(64);
      }
   }
}
