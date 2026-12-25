package com.viaversion.viafabricplus.injection.mixin.features.run_command_action;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_634;
import net.minecraft.class_634.class_11503;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_634.class)
public abstract class MixinClientPacketListener {
   @Shadow
   protected abstract class_11503 method_71929(String var1);

   @Redirect(
      method = "method_71927",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_634;method_71929(Ljava/lang/String;)Lnet/minecraft/class_634$class_11503;")
   )
   private class_11503 dontOpenConfirmationScreens(class_634 instance, String string) {
      if (!ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_5)) {
         return this.method_71929(string);
      }

      class_11503 result = this.method_71929(string);
      return result != class_11503.field_60787 && result != class_11503.field_60789 ? result : class_11503.field_60786;
   }
}
