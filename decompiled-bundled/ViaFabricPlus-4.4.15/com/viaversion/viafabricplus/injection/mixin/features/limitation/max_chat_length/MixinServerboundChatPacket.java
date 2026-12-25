package com.viaversion.viafabricplus.injection.mixin.features.limitation.max_chat_length;

import com.viaversion.viafabricplus.features.limitation.max_chat_length.MaxChatLength;
import net.minecraft.class_2797;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(class_2797.class)
public abstract class MixinServerboundChatPacket {
   @ModifyConstant(method = "method_55965", constant = @Constant(intValue = 256))
   private int modifyChatLength(int maxLength) {
      return MaxChatLength.getChatLength();
   }
}
