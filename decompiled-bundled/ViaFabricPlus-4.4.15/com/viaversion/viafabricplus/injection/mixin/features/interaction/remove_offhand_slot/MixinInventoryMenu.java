package com.viaversion.viafabricplus.injection.mixin.features.interaction.remove_offhand_slot;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_3917;
import net.minecraft.class_9884;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(class_1723.class)
public abstract class MixinInventoryMenu extends class_9884 {
   public MixinInventoryMenu(class_3917<?> type, int syncId, int width, int height) {
      super(type, syncId, width, height);
   }

   @Redirect(
      method = "<init>",
      slice = @Slice(
         from = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/class_1723$1;<init>(Lnet/minecraft/class_1723;Lnet/minecraft/class_1263;IIILnet/minecraft/class_1657;)V"
         )
      ),
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1723;method_7621(Lnet/minecraft/class_1735;)Lnet/minecraft/class_1735;", ordinal = 0)
   )
   private class_1735 removeOffhandSlot(class_1723 screenHandler, class_1735 slot) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) ? null : this.method_7621(slot);
   }
}
