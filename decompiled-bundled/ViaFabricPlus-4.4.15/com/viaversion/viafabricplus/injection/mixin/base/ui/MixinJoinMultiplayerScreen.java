package com.viaversion.viafabricplus.injection.mixin.base.ui;

import com.viaversion.viafabricplus.screen.impl.ProtocolSelectionScreen;
import com.viaversion.viafabricplus.settings.impl.GeneralSettings;
import net.minecraft.class_2561;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_500;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_500.class)
public abstract class MixinJoinMultiplayerScreen extends class_437 {
   @Unique
   private class_4185 viaFabricPlus$button;

   public MixinJoinMultiplayerScreen(class_2561 title) {
      super(title);
   }

   @Inject(method = "method_48640", at = @At("RETURN"))
   private void addProtocolSelectionButton(CallbackInfo ci) {
      int buttonPosition = GeneralSettings.INSTANCE.multiplayerScreenButtonOrientation.getIndex();
      if (buttonPosition != 0) {
         if (this.viaFabricPlus$button == null) {
            this.viaFabricPlus$button = class_4185.method_46430(class_2561.method_30163("ViaFabricPlus"), button -> ProtocolSelectionScreen.INSTANCE.open(this))
               .method_46437(98, 20)
               .method_46431();
            this.method_37063(this.viaFabricPlus$button);
         }

         GeneralSettings.setOrientation(this.viaFabricPlus$button::method_48229, buttonPosition, this.field_22789, this.field_22790);
      }
   }
}
