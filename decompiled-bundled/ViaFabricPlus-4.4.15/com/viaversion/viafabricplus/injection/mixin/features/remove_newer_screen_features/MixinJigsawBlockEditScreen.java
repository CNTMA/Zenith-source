package com.viaversion.viafabricplus.injection.mixin.features.remove_newer_screen_features;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_342;
import net.minecraft.class_3742;
import net.minecraft.class_437;
import net.minecraft.class_5676;
import net.minecraft.class_3751.class_4991;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_3742.class)
public abstract class MixinJigsawBlockEditScreen extends class_437 {
   @Shadow
   private class_342 field_23348;
   @Shadow
   private class_5676<class_4991> field_23351;
   @Shadow
   private class_342 field_23349;
   @Shadow
   private class_342 field_47123;
   @Shadow
   private class_342 field_47124;

   public MixinJigsawBlockEditScreen(class_2561 title) {
      super(title);
   }

   @Inject(method = "method_25426", at = @At("RETURN"))
   private void disableWidgets(CallbackInfo ci) {
      if ((Boolean)DebugSettings.INSTANCE.hideModernJigsawScreenFeatures.getValue()) {
         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_2)) {
            this.field_47123.field_22763 = false;
            this.field_47124.field_22763 = false;
         }

         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2)) {
            this.field_23348.field_22763 = false;
            this.field_23351.field_22763 = false;
            int index = this.method_25396().indexOf(this.field_23351);
            ((class_339)this.method_25396().get(index + 1)).field_22763 = false;
            ((class_339)this.method_25396().get(index + 2)).field_22763 = false;
            ((class_339)this.method_25396().get(index + 3)).field_22763 = false;
         }
      }
   }

   @Inject(method = "method_25394", at = @At("HEAD"))
   private void copyText(class_332 context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
      if ((Boolean)DebugSettings.INSTANCE.hideModernJigsawScreenFeatures.getValue()
         && ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2)) {
         this.field_23348.method_1852(this.field_23349.method_1882());
      }
   }
}
