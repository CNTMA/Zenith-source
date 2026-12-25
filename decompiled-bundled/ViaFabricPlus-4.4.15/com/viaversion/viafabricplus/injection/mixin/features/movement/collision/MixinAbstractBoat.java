package com.viaversion.viafabricplus.injection.mixin.features.movement.collision;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_10255;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_10255.class)
public abstract class MixinAbstractBoat {
   @Redirect(
      method = "method_64481",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1937;method_8587(Lnet/minecraft/class_1297;Lnet/minecraft/class_238;)Z")
   )
   private boolean alwaysUpdatePosition(class_1937 instance, class_1297 entity, class_238 box) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_5) ? true : instance.method_8587(entity, box);
   }
}
