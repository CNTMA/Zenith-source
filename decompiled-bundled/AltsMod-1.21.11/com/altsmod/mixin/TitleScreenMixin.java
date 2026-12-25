package com.altsmod.mixin;

import com.altsmod.gui.AltManagerScreen;
import net.minecraft.class_2561;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_442;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_442.class)
public abstract class TitleScreenMixin extends class_437 {
   protected TitleScreenMixin(class_2561 title) {
      super(title);
   }

   @Inject(method = "method_25426", at = @At("RETURN"))
   private void altsmod$addAltsButton(CallbackInfo ci) {
      this.method_37063(class_4185.method_46430(class_2561.method_43470("Alts"), btn -> {
         if (this.field_22787 != null) {
            this.field_22787.method_1507(new AltManagerScreen(this));
         }
      }).method_46434(this.field_22789 / 2 + 104, this.field_22790 / 4 + 48 + 24, 55, 20).method_46431());
   }
}
