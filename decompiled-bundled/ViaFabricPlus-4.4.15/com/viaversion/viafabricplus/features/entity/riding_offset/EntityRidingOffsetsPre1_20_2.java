package com.viaversion.viafabricplus.features.entity.riding_offset;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_10255;
import net.minecraft.class_10256;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1428;
import net.minecraft.class_1429;
import net.minecraft.class_1492;
import net.minecraft.class_1496;
import net.minecraft.class_1501;
import net.minecraft.class_1506;
import net.minecraft.class_1510;
import net.minecraft.class_1531;
import net.minecraft.class_1547;
import net.minecraft.class_1559;
import net.minecraft.class_1584;
import net.minecraft.class_1590;
import net.minecraft.class_1593;
import net.minecraft.class_1606;
import net.minecraft.class_1614;
import net.minecraft.class_1628;
import net.minecraft.class_1634;
import net.minecraft.class_1642;
import net.minecraft.class_1657;
import net.minecraft.class_1688;
import net.minecraft.class_1690;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3732;
import net.minecraft.class_4048;
import net.minecraft.class_4050;
import net.minecraft.class_4760;
import net.minecraft.class_4836;
import net.minecraft.class_4985;
import net.minecraft.class_5136;
import net.minecraft.class_5418;
import net.minecraft.class_7298;
import net.minecraft.class_7689;
import net.minecraft.class_8153;

public final class EntityRidingOffsetsPre1_20_2 {
   public static class_243 getMountedHeightOffset(class_1297 entity, class_1297 passenger) {
      double yOffset = entity.method_17682() * 0.75F;
      if (!(entity instanceof class_10255 abstractBoatEntity)) {
         if (entity instanceof class_7689 camelEntity) {
            if (!camelEntity.method_5626(passenger)) {
               return class_243.field_1353;
            }

            boolean firstPassenger = camelEntity.method_5685().indexOf(passenger) == 0;
            yOffset = camelEntity.method_18377(camelEntity.method_45350() ? class_4050.field_40118 : class_4050.field_18076).comp_2186()
               - (camelEntity.method_6109() ? 0.35F : 0.6F);
            if (camelEntity.method_31481()) {
               yOffset = 0.01F;
            } else {
               yOffset = camelEntity.method_45346(
                  firstPassenger, 0.0F, class_4048.method_18385(0.0F, (float)(0.375F * camelEntity.method_17825() + yOffset)), camelEntity.method_17825()
               );
            }

            double zOffset = 0.5;
            if (camelEntity.method_5685().size() > 1) {
               if (!firstPassenger) {
                  zOffset = -0.7F;
               }

               if (passenger instanceof class_1429) {
                  zOffset += 0.2F;
               }
            }

            return new class_243(0.0, yOffset, zOffset);
         } else if (entity instanceof class_1428 chickenEntity) {
            return new class_243(0.0, chickenEntity.method_23323(0.5) - chickenEntity.method_23318(), -0.1F);
         } else {
            if (entity instanceof class_1510 enderDragonEntity) {
               yOffset = enderDragonEntity.field_7023.method_17682();
            } else if (entity instanceof class_4760 hoglinEntity) {
               yOffset = hoglinEntity.method_17682() - (hoglinEntity.method_6109() ? 0.2F : 0.15F);
            } else {
               if (entity instanceof class_1501) {
                  return new class_243(0.0, entity.method_17682() * 0.6F, -0.3F);
               }

               if (entity instanceof class_1593) {
                  yOffset = entity.method_5751();
               } else if (entity instanceof class_4836) {
                  yOffset = entity.method_17682() * 0.92F;
               } else if (entity instanceof class_1584) {
                  yOffset = 2.1F;
               } else if (entity instanceof class_1506) {
                  yOffset -= 0.1875;
               } else if (entity instanceof class_8153) {
                  yOffset = 1.8F;
               } else if (entity instanceof class_1628) {
                  yOffset = entity.method_17682() * 0.5F;
               } else if (entity instanceof class_4985 striderEntity) {
                  float speed = Math.min(0.25F, striderEntity.field_42108.method_48566());
                  float animationProgress = striderEntity.field_42108.method_48569();
                  yOffset = striderEntity.method_17682() - 0.19F + 0.12F * class_3532.method_15362(animationProgress * 1.5F) * 2.0F * speed;
               } else if (entity instanceof class_5136 zoglinEntity) {
                  yOffset = zoglinEntity.method_17682() - (zoglinEntity.method_6109() ? 0.2F : 0.15F);
               } else if (entity instanceof class_1492) {
                  yOffset -= 0.25;
               } else if (entity instanceof class_1688) {
                  yOffset = 0.0;
               }
            }

            return entity instanceof class_1496 abstractHorseEntity && abstractHorseEntity.field_6963 > 0.0F
               ? new class_243(0.0, yOffset + 0.15F * abstractHorseEntity.field_6963, -0.7F * abstractHorseEntity.field_6963)
               : new class_243(0.0, yOffset, 0.0);
         }
      } else {
         if (!abstractBoatEntity.method_5626(passenger)) {
            return class_243.field_1353;
         }

         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
            yOffset = -0.3F;
            double xOffset = class_3532.method_15362(abstractBoatEntity.method_36454() * (float) Math.PI / 180.0F);
            double zOffset = class_3532.method_15374(abstractBoatEntity.method_36454() * (float) Math.PI / 180.0F);
            return new class_243(0.4F * xOffset, yOffset, 0.4F * zOffset);
         }

         if (abstractBoatEntity.method_31481()) {
            yOffset = 0.01F;
         } else {
            yOffset = abstractBoatEntity.method_5864() != class_1299.field_54419 && abstractBoatEntity.method_5864() != class_1299.field_54418 ? -0.1F : 0.25;
         }

         double xOffset = abstractBoatEntity instanceof class_10256 ? 0.15F : 0.0;
         if (abstractBoatEntity.method_5685().size() > 1) {
            int idx = abstractBoatEntity.method_5685().indexOf(passenger);
            if (idx == 0) {
               xOffset = 0.2F;
            } else {
               xOffset = -0.6F;
            }

            if (passenger instanceof class_1429) {
               xOffset += 0.2F;
            }
         }

         return new class_243(xOffset, yOffset, 0.0).method_1024((float) (-Math.PI / 2));
      }
   }

   public static double getHeightOffset(class_1297 entity) {
      if (entity instanceof class_7298 || entity instanceof class_1634) {
         return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_1) ? 0.0 : 0.4;
      } else if (entity instanceof class_1531 armorStandEntity) {
         return armorStandEntity.method_6912() ? 0.0 : 0.1;
      } else if (entity instanceof class_1559) {
         return 0.1;
      } else if (entity instanceof class_1606 shulkerEntity) {
         class_1299<?> vehicleType = shulkerEntity.method_5854().method_5864();
         return !(shulkerEntity.method_5854() instanceof class_1690) && vehicleType != class_1299.field_6096
            ? 0.0
            : 0.1875 - getMountedHeightOffset(shulkerEntity.method_5854(), null).field_1351;
      } else if (entity instanceof class_1614) {
         return 0.1;
      } else if (entity instanceof class_1590 zombifiedPiglinEntity) {
         return zombifiedPiglinEntity.method_6109() ? -0.05 : -0.45;
      } else if (entity instanceof class_1642 zombieEntity) {
         return zombieEntity.method_6109() ? 0.0 : -0.45;
      } else if (entity instanceof class_1429) {
         return 0.14;
      } else if (entity instanceof class_3732) {
         return -0.45;
      } else if (entity instanceof class_1657) {
         return -0.35;
      } else if (entity instanceof class_5418 abstractPiglinEntity) {
         return abstractPiglinEntity.method_6109() ? -0.05 : -0.45;
      } else {
         return entity instanceof class_1547 ? -0.6 : 0.0;
      }
   }
}
