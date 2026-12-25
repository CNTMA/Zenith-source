package com.viaversion.viafabricplus.injection.mixin.features.entity.riding_offset;

import com.viaversion.viafabricplus.features.entity.riding_offset.EntityRidingOffsetsPre1_20_2;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_4048;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1297.class)
public abstract class MixinEntity {
   @Shadow
   protected abstract class_243 method_52533(class_1297 var1, class_4048 var2, float var3);

   @Redirect(
      method = "method_5865(Lnet/minecraft/class_1297;Lnet/minecraft/class_1297$class_4738;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1297;method_55668(Lnet/minecraft/class_1297;)Lnet/minecraft/class_243;")
   )
   private class_243 use1_20_1RidingOffset(class_1297 instance, class_1297 vehicle) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20)
         ? new class_243(0.0, -EntityRidingOffsetsPre1_20_2.getHeightOffset(instance), 0.0)
         : instance.method_55668(vehicle);
   }

   @Redirect(
      method = "method_52538",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1297;method_52533(Lnet/minecraft/class_1297;Lnet/minecraft/class_4048;F)Lnet/minecraft/class_243;"
      )
   )
   private class_243 getPassengerRidingPos1_20_1(class_1297 instance, class_1297 passenger, class_4048 dimensions, float scaleFactor) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20)
         ? EntityRidingOffsetsPre1_20_2.getMountedHeightOffset(instance, passenger).method_1024(-instance.method_36454() * (float) (Math.PI / 180.0))
         : this.method_52533(passenger, dimensions, scaleFactor);
   }
}
