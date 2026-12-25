package com.viaversion.viafabricplus.injection.mixin.features.entity.riding_offset;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1496;
import net.minecraft.class_1937;
import net.minecraft.class_3532;
import net.minecraft.class_7689;
import net.minecraft.class_1297.class_4738;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(class_7689.class)
public abstract class MixinCamel extends class_1496 {
   public MixinCamel(class_1299<? extends class_1496> entityType, class_1937 world) {
      super(entityType, world);
   }

   public void method_5644(class_1297 passenger) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20) && this.method_5642() != passenger) {
         this.viaFabricPlus$clampPassengerYaw1_20_1(passenger);
      }
   }

   protected void method_5865(class_1297 passenger, class_4738 positionUpdater) {
      super.method_5865(passenger, positionUpdater);
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20)) {
         this.viaFabricPlus$clampPassengerYaw1_20_1(passenger);
      }
   }

   @Unique
   private void viaFabricPlus$clampPassengerYaw1_20_1(class_1297 passenger) {
      passenger.method_5636(this.method_36454());
      float passengerYaw = passenger.method_36454();
      float deltaDegrees = class_3532.method_15393(passengerYaw - this.method_36454());
      float clampedDelta = class_3532.method_15363(deltaDegrees, -160.0F, 160.0F);
      passenger.field_5982 += clampedDelta - deltaDegrees;
      float newYaw = passengerYaw + clampedDelta - deltaDegrees;
      passenger.method_36456(newYaw);
      passenger.method_5847(newYaw);
   }
}
