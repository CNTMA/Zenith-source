package com.viaversion.viafabricplus.features.entity.r1_8_boat;

import com.viaversion.viafabricplus.injection.access.entity.r1_8_boat.IAbstractBoat;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_10255;
import net.minecraft.class_10584;
import net.minecraft.class_243;

public final class PositionInterpolator1_8 extends class_10584 {
   private final class_10255 boatEntity;

   public PositionInterpolator1_8(class_10255 entity) {
      super(entity);
      this.boatEntity = entity;
   }

   public void method_66267(class_243 pos, float yaw, float pitch) {
      IAbstractBoat mixinBoatEntity = (IAbstractBoat)this.boatEntity;
      if (this.boatEntity.method_5782() && ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_7_6)) {
         this.boatEntity.field_6014 = pos.field_1352;
         this.boatEntity.field_6036 = pos.field_1351;
         this.boatEntity.field_5969 = pos.field_1350;
         mixinBoatEntity.viaFabricPlus$setBoatInterpolationSteps(0);
         this.boatEntity.method_33574(pos);
         this.boatEntity.method_5710(yaw, pitch);
         this.boatEntity.method_18799(class_243.field_1353);
         mixinBoatEntity.viaFabricPlus$setBoatVelocity(class_243.field_1353);
      } else {
         if (!this.boatEntity.method_5782()) {
            mixinBoatEntity.viaFabricPlus$setBoatInterpolationSteps(8);
         } else {
            if (this.boatEntity.method_5649(pos.field_1352, pos.field_1351, pos.field_1350) <= 1.0) {
               return;
            }

            mixinBoatEntity.viaFabricPlus$setBoatInterpolationSteps(3);
         }

         this.field_55666.field_55671 = pos;
         this.field_55666.field_55672 = yaw;
         this.field_55666.field_55673 = pitch;
         this.boatEntity.method_18799(mixinBoatEntity.viaFabricPlus$getBoatVelocity());
      }
   }

   public void method_66271() {
   }
}
