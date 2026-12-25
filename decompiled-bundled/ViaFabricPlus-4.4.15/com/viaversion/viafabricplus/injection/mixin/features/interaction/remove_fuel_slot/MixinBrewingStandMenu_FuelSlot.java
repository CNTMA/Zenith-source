package com.viaversion.viafabricplus.injection.mixin.features.interaction.remove_fuel_slot;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1263;
import net.minecraft.class_1735;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net/minecraft/class_1708$class_1709")
public abstract class MixinBrewingStandMenu_FuelSlot extends class_1735 {
   public MixinBrewingStandMenu_FuelSlot(class_1263 inventory, int index, int x, int y) {
      super(inventory, index, x, y);
   }

   @Inject(method = "method_7630(Lnet/minecraft/class_1799;)Z", at = @At("HEAD"), cancellable = true)
   private static void removeFuelSlot(CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         cir.setReturnValue(false);
      }
   }

   public boolean method_7682() {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_8);
   }
}
