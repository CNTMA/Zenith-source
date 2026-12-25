package com.viaversion.viafabricplus.injection.mixin.features.interaction.container_clicking;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_1720;
import net.minecraft.class_1799;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1720.class)
public abstract class MixinAbstractFurnaceMenu {
   @Shadow
   protected abstract boolean method_7640(class_1799 var1);

   @Shadow
   protected abstract boolean method_16945(class_1799 var1);

   @Redirect(method = "method_7601", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1720;method_7640(Lnet/minecraft/class_1799;)Z"))
   private boolean disableShiftClickSmeltingSlot(class_1720 instance, class_1799 itemStack) {
      return this.method_7640(itemStack) && ProtocolTranslator.getTargetVersion().newerThan(LegacyProtocolVersion.r1_2_1tor1_2_3);
   }

   @Redirect(method = "method_7601", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1720;method_16945(Lnet/minecraft/class_1799;)Z"))
   private boolean disableShiftClickFuelSlot(class_1720 instance, class_1799 itemStack) {
      return this.method_16945(itemStack) && ProtocolTranslator.getTargetVersion().newerThan(LegacyProtocolVersion.r1_2_1tor1_2_3);
   }
}
