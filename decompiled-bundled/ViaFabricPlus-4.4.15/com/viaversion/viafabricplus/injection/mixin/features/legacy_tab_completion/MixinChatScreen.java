package com.viaversion.viafabricplus.injection.mixin.features.legacy_tab_completion;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import net.minecraft.class_342;
import net.minecraft.class_408;
import net.minecraft.class_4717;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_408.class)
public abstract class MixinChatScreen {
   @Shadow
   protected class_342 field_2382;
   @Shadow
   protected String field_18973;
   @Shadow
   class_4717 field_21616;

   @WrapWithCondition(method = "method_25426", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_342;method_1852(Ljava/lang/String;)V"))
   public boolean moveSetTextDown(class_342 instance, String text) {
      return !DebugSettings.INSTANCE.legacyTabCompletions.isEnabled();
   }

   @Inject(method = "method_25426", at = @At("RETURN"))
   private void moveSetTextDown(CallbackInfo ci) {
      if (DebugSettings.INSTANCE.legacyTabCompletions.isEnabled()) {
         this.field_2382.method_1852(this.field_18973);
         this.field_21616.method_23934();
      }
   }

   @ModifyArg(method = "method_23945", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4717;method_23933(Z)V"), index = 0)
   private boolean fixCommandKey(boolean windowActive) {
      String instance = this.field_2382.method_1882();
      return this.viaFabricPlus$keepTabComplete() ? true : !instance.isEmpty();
   }

   @WrapWithCondition(method = "method_23945", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4717;method_23934()V"))
   private boolean disableAutoTabComplete(class_4717 instance) {
      return this.viaFabricPlus$keepTabComplete();
   }

   @Unique
   private boolean viaFabricPlus$keepTabComplete() {
      return !DebugSettings.INSTANCE.legacyTabCompletions.isEnabled() || !this.field_2382.method_1882().startsWith("/");
   }
}
