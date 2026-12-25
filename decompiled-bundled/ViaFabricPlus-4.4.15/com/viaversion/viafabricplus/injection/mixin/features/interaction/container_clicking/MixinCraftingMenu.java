package com.viaversion.viafabricplus.injection.mixin.features.interaction.container_clicking;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1714;
import net.minecraft.class_1799;
import net.minecraft.class_3917;
import net.minecraft.class_9884;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1714.class)
public abstract class MixinCraftingMenu extends class_9884 {
   public MixinCraftingMenu(class_3917<?> type, int syncId, int width, int height) {
      super(type, syncId, width, height);
   }

   @Redirect(method = "method_7601", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1714;method_7616(Lnet/minecraft/class_1799;IIZ)Z", ordinal = 1))
   private boolean noShiftClickMoveIntoCraftingTable(class_1714 instance, class_1799 itemStack, int startIndex, int endIndex, boolean fromLast) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_14_4) && this.method_7616(itemStack, startIndex, endIndex, fromLast);
   }
}
