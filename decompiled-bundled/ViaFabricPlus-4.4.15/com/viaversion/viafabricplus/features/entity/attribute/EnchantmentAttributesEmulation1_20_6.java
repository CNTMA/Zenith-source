package com.viaversion.viafabricplus.features.entity.attribute;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartWorldTick;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1320;
import net.minecraft.class_1324;
import net.minecraft.class_1657;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_3481;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_6880;

public final class EnchantmentAttributesEmulation1_20_6 {
   public static void init() {
      ClientTickEvents.START_WORLD_TICK.register((StartWorldTick)world -> {
         if (!ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_20_5)) {
            for (class_1297 entity : world.method_18112()) {
               if (entity.method_66247() && entity instanceof class_1309 livingEntity) {
                  setAttribute(livingEntity, class_5134.field_51578, getEquipmentLevel(class_1893.field_9128, livingEntity) / 3.0);
                  setGenericMovementEfficiencyAttribute(livingEntity);
               }
            }

            for (class_1657 player : world.method_18456()) {
               if (player.method_66247()) {
                  int efficiencyLevel = getEquipmentLevel(class_1893.field_9131, player);
                  setAttribute(player, class_5134.field_51581, efficiencyLevel > 0 ? efficiencyLevel * efficiencyLevel + 1.0 : 0.0);
                  setAttribute(player, class_5134.field_51584, 0.3 + getEquipmentLevel(class_1893.field_38223, player) * 0.15);
                  setAttribute(player, class_5134.field_51576, getEquipmentLevel(class_1893.field_9105, player) <= 0 ? 0.2 : 1.0);
                  setAttribute(player, class_5134.field_23722, getEquipmentLevel(class_1893.field_9121, player));
               }
            }
         }
      });
   }

   public static void setGenericMovementEfficiencyAttribute(class_1309 entity) {
      boolean isOnSoulSpeedBlock = entity.method_73183().method_8320(entity.method_23314()).method_26164(class_3481.field_23063);
      setAttribute(entity, class_5134.field_51582, isOnSoulSpeedBlock && getEquipmentLevel(class_1893.field_23071, entity) > 0 ? 1.0 : 0.0);
   }

   private static int getEquipmentLevel(class_5321<class_1887> enchantment, class_1309 livingEntity) {
      return class_1890.method_8203(livingEntity.method_73183().method_30349().method_66874(enchantment), livingEntity);
   }

   private static void setAttribute(class_1309 entity, class_6880<class_1320> attribute, double value) {
      class_1324 attributeInstance = entity.method_5996(attribute);
      attributeInstance.method_6203();
      attributeInstance.method_6192(value);
   }
}
