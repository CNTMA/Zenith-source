package com.viaversion.viafabricplus.injection.mixin.features.legacy_tab_completion;

import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import java.util.List;
import net.minecraft.class_11908;
import net.minecraft.class_2583;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_4717;
import net.minecraft.class_5481;
import net.minecraft.class_4717.class_464;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_4717.class)
public abstract class MixinCommandSuggestions {
   @Shadow
   @Nullable
   private class_464/* @Nullable */ field_21612;
   @Shadow
   @Final
   class_342 field_21599;
   @Shadow
   @Final
   private List<class_5481> field_21607;

   @Shadow
   public abstract void method_23934();

   @Inject(method = "method_23931", at = @At("HEAD"), cancellable = true)
   private void disableTextFieldColors(String original, int firstCharacterIndex, CallbackInfoReturnable<class_5481> cir) {
      if (this.viaFabricPlus$cancelTabComplete()) {
         cir.setReturnValue(class_5481.method_30747(original, class_2583.field_24360));
      }
   }

   @Inject(method = "method_23924", at = @At("HEAD"), cancellable = true)
   private void handle1_12_2KeyPressed(class_11908 input, CallbackInfoReturnable<Boolean> cir) {
      if (this.viaFabricPlus$cancelTabComplete()) {
         if (input.comp_4795() == 258 && this.field_21612 == null) {
            this.method_23934();
         } else if (this.field_21612 != null) {
            if (this.field_21612.method_2377(input)) {
               cir.setReturnValue(true);
               return;
            }

            this.field_21599.method_1887(null);
            this.field_21612 = null;
         }
      }
   }

   @Inject(method = "method_23923", at = @At("HEAD"))
   private void clearMessages(class_332 drawContext, int mouseX, int mouseY, CallbackInfo ci) {
      if (this.viaFabricPlus$cancelTabComplete()) {
         this.field_21607.clear();
      }
   }

   @Unique
   private boolean viaFabricPlus$cancelTabComplete() {
      return DebugSettings.INSTANCE.legacyTabCompletions.isEnabled() && this.field_21599.method_1882().startsWith("/");
   }
}
