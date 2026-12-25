package com.viaversion.viafabricplus.injection.mixin.features.entity.riding_offset;

import com.viaversion.viafabricplus.features.entity.riding_offset.EntityRidingOffsetsPre1_20_2;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_10255;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_8836;
import net.minecraft.class_1297.class_4738;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_10255.class)
public abstract class MixinAbstractBoat extends class_8836 {
   public MixinAbstractBoat(class_1299<?> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Inject(method = "method_5865", at = @At("HEAD"), cancellable = true)
   private void updatePassengerPosition1_8(class_1297 passenger, class_4738 positionUpdater, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         class_243 newPosition = EntityRidingOffsetsPre1_20_2.getMountedHeightOffset(this, passenger).method_1019(this.method_73189());
         positionUpdater.accept(
            passenger, newPosition.field_1352, newPosition.field_1351 + EntityRidingOffsetsPre1_20_2.getHeightOffset(passenger), newPosition.field_1350
         );
         ci.cancel();
      }
   }
}
