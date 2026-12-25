package com.viaversion.viafabricplus.injection.mixin.features.entity.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1496;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1496.class)
public abstract class MixinAbstractHorse {
   @Shadow
   protected abstract boolean method_6742(class_1657 var1, class_1799 var2);

   @Redirect(
      method = "method_30009",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1496;method_6742(Lnet/minecraft/class_1657;Lnet/minecraft/class_1799;)Z")
   )
   private boolean decrementFoodItemClientside(class_1496 instance, class_1657 player, class_1799 item) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_2) || this.method_6742(player, item);
   }
}
