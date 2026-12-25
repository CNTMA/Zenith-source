package com.viaversion.viafabricplus.injection.mixin.features.entity.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_10255;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1299;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_8836;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_10255.class)
public abstract class MixinAbstractBoat extends class_8836 {
   public MixinAbstractBoat(class_1299<?> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Redirect(
      method = "method_5688",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_8836;method_5688(Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"
      )
   )
   private class_1269 makeNotLeashable(class_8836 instance, class_1657 player, class_1268 hand) {
      return (class_1269)(ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_5)
         ? class_1269.field_5811
         : super.method_5688(player, hand));
   }
}
