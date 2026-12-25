package com.viaversion.viafabricplus.injection.mixin.features.limitation.book_edit;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_473;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(class_473.class)
public abstract class MixinBookEditScreen {
   @ModifyConstant(method = "method_25426", constant = @Constant(intValue = 1024))
   private int modifyPageLength(int constant) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2) ? 256 : constant;
   }

   @ModifyConstant(method = "method_2436", constant = @Constant(intValue = 100))
   private int modifyPageCount(int constant) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2) ? 50 : constant;
   }
}
