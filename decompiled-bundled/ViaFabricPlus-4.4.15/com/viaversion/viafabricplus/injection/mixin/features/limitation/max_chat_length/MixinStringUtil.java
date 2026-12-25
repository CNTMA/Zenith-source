package com.viaversion.viafabricplus.injection.mixin.features.limitation.max_chat_length;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.viaversion.viafabricplus.features.limitation.max_chat_length.MaxChatLength;
import net.minecraft.class_3544;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_3544.class)
public abstract class MixinStringUtil {
   @ModifyExpressionValue(method = "method_43681", at = @At(value = "CONSTANT", args = "intValue=256"))
   private static int modifyMaxChatLength(int constant) {
      return MaxChatLength.getChatLength();
   }
}
