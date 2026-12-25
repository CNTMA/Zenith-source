package com.viaversion.viafabricplus.injection.mixin.base.ui;

import com.viaversion.viafabricplus.screen.impl.ProtocolSelectionScreen;
import com.viaversion.viafabricplus.settings.impl.GeneralSettings;
import net.minecraft.class_2561;
import net.minecraft.class_4185;
import net.minecraft.class_420;
import net.minecraft.class_437;
import net.minecraft.class_4185.class_7840;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_420.class)
public abstract class MixinDirectJoinServerScreen extends class_437 {
   public MixinDirectJoinServerScreen(class_2561 title) {
      super(title);
   }

   @Inject(method = "method_25426", at = @At("RETURN"))
   private void addProtocolSelectionButton(CallbackInfo ci) {
      int buttonPosition = GeneralSettings.INSTANCE.directConnectScreenButtonOrientation.getIndex();
      if (buttonPosition != 0) {
         class_7840 builder = class_4185.method_46430(class_2561.method_30163("ViaFabricPlus"), button -> ProtocolSelectionScreen.INSTANCE.open(this))
            .method_46437(98, 20);
         GeneralSettings.setOrientation(builder::method_46433, buttonPosition, this.field_22789, this.field_22790);
         this.method_37063(builder.method_46431());
      }
   }
}
