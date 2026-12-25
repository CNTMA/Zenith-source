package com.viaversion.viafabricplus.injection.mixin.base.integration.bedrock;

import com.viaversion.viafabricplus.injection.access.base.bedrock.IConfirmScreen;
import net.minecraft.class_2561;
import net.minecraft.class_364;
import net.minecraft.class_410;
import net.minecraft.class_437;
import net.minecraft.class_7940;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(class_410.class)
public abstract class MixinConfirmScreen extends class_437 implements IConfirmScreen {
   public MixinConfirmScreen(class_2561 title) {
      super(title);
   }

   @Override
   public void viaFabricPlus$updateMessage(class_2561 message) {
      for (class_364 element : this.method_25396()) {
         if (element instanceof class_7940 textWidget) {
            textWidget.method_25355(message);
            this.method_48640();
         }
      }
   }
}
