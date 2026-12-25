package com.viaversion.viafabricplus.injection.mixin.features.item.attack_damage;

import com.viaversion.viafabricplus.injection.access.item.attack_damage.IDisplayDefault;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1320;
import net.minecraft.class_1657;
import net.minecraft.class_1887;
import net.minecraft.class_1893;
import net.minecraft.class_6880;
import net.minecraft.class_9304;
import net.minecraft.class_9285.class_11193.class_11194;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_11194.class)
public abstract class MixinItemAttributeModifiers_Display_Default implements IDisplayDefault {
   @Unique
   private class_9304 viaFabricPlus$itemEnchantments;

   @Redirect(method = "method_70731", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_45326(Lnet/minecraft/class_6880;)D", ordinal = 0))
   private double fixAttackDamageCalculation(class_1657 instance, class_6880<class_1320> registryEntry) {
      double value = 0.0;
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_5)) {
         for (class_6880<class_1887> enchantment : this.viaFabricPlus$itemEnchantments.method_57534()) {
            if (enchantment.method_40225(class_1893.field_9118)) {
               int level = this.viaFabricPlus$itemEnchantments.method_57536(enchantment);
               if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
                  value = level * 1.25F;
               } else {
                  value = 1.0F + Math.max(0, level - 1) * 0.5F;
               }
               break;
            }
         }
      }

      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) ? value : instance.method_45326(registryEntry) + value;
   }

   @Override
   public void viaFabricPlus$setItemEnchantments(class_9304 itemEnchantments) {
      this.viaFabricPlus$itemEnchantments = itemEnchantments;
   }
}
