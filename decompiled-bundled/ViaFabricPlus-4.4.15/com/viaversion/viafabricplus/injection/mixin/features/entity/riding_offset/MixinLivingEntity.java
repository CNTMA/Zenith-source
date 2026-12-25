package com.viaversion.viafabricplus.injection.mixin.features.entity.riding_offset;

import com.viaversion.viafabricplus.features.entity.riding_offset.EntityRidingOffsetsPre1_20_2;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_4048;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1309.class)
public abstract class MixinLivingEntity extends class_1297 {
   public MixinLivingEntity(class_1299<?> type, class_1937 world) {
      super(type, world);
   }

   @Redirect(
      method = "method_52538",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1309;method_52533(Lnet/minecraft/class_1297;Lnet/minecraft/class_4048;F)Lnet/minecraft/class_243;"
      )
   )
   private class_243 getPassengerRidingPos1_20_1(class_1309 instance, class_1297 entity, class_4048 entityDimensions, float v) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20)
         ? EntityRidingOffsetsPre1_20_2.getMountedHeightOffset(instance, entity).method_1024(-instance.method_36454() * (float) (Math.PI / 180.0))
         : this.method_52533(entity, entityDimensions, v);
   }
}
