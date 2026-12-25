package com.viaversion.viafabricplus.injection.mixin.features.scoreboard;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_268;
import net.minecraft.class_5250;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_268.class)
public abstract class MixinPlayerTeam {
   @Shadow
   private class_2561 field_1418;
   @Shadow
   private class_2561 field_1419;

   @Inject(method = "method_1198(Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;", at = @At("HEAD"), cancellable = true)
   private void decorateName1_12_2(class_2561 name, CallbackInfoReturnable<class_5250> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         class_2583 prefixStyle = this.viaFabricPlus$getLastStyle(this.field_1418);
         class_2561 nameWithStyle = this.viaFabricPlus$fillStyle(name, prefixStyle);
         class_2583 nameStyle = this.viaFabricPlus$getLastStyle(nameWithStyle);
         cir.setReturnValue(
            class_2561.method_43473()
               .method_10852(this.field_1418)
               .method_10852(nameWithStyle)
               .method_10852(this.viaFabricPlus$fillStyle(this.field_1419, nameStyle))
         );
      }
   }

   @Unique
   private class_2583 viaFabricPlus$getLastStyle(class_2561 text) {
      for (int i = text.method_10855().size() - 1; i >= 0; i--) {
         class_2561 sibling = (class_2561)text.method_10855().get(i);
         if (sibling.method_10866() != class_2583.field_24360) {
            return sibling.method_10866();
         }
      }

      return text.method_10866();
   }

   @Unique
   private class_2561 viaFabricPlus$fillStyle(class_2561 text, class_2583 style) {
      return (class_2561)(text.method_10866() != class_2583.field_24360 ? text : text.method_27661().method_27696(style));
   }
}
