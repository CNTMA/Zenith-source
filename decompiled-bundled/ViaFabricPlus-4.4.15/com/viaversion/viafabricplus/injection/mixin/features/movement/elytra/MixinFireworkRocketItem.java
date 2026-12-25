package com.viaversion.viafabricplus.injection.mixin.features.movement.elytra;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1657;
import net.minecraft.class_1781;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1781.class)
public abstract class MixinFireworkRocketItem {
   @Redirect(method = "method_7836", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_6128()Z", ordinal = 0))
   private boolean disableFireworkElytraBoost(class_1657 player) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_11) && player.method_6128();
   }
}
