package com.viaversion.viafabricplus.injection.mixin.features.item.tooltip;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.viaversion.viafabricplus.features.item.r1_14_4_enchantment_tooltip.Enchantments1_14_4;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.util.ItemUtil;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.protocols.v1_21_4to1_21_5.Protocol1_21_4To1_21_5;
import java.util.Optional;
import java.util.function.Consumer;
import net.minecraft.class_10712;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1836;
import net.minecraft.class_1887;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2520;
import net.minecraft.class_2561;
import net.minecraft.class_3532;
import net.minecraft.class_5321;
import net.minecraft.class_7924;
import net.minecraft.class_9299;
import net.minecraft.class_9331;
import net.minecraft.class_9334;
import net.minecraft.class_1792.class_9635;
import net.minecraft.class_6880.class_6883;
import net.minecraft.class_7225.class_7874;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1799.class)
public abstract class MixinItemStack {
   @Shadow
   public abstract class_1792 method_7909();

   @WrapWithCondition(
      method = "method_67194",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1792;method_67187(Lnet/minecraft/class_1799;Lnet/minecraft/class_1792$class_9635;Lnet/minecraft/class_10712;Ljava/util/function/Consumer;Lnet/minecraft/class_1836;)V"
      )
   )
   private boolean hideAdditionalTooltip(
      class_1792 instance, class_1799 stack, class_9635 context, class_10712 displayComponent, Consumer<class_2561> textConsumer, class_1836 type
   ) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
         class_2487 tag = ItemUtil.getTagOrNull((class_1799)this);
         class_2487 backup = tag == null ? null : tag.method_68568(ItemUtil.vvNbtName(Protocol1_21_4To1_21_5.class, "backup"));
         return backup == null || !backup.method_10545("hide_additional_tooltip");
      } else {
         return true;
      }
   }

   @Inject(method = "method_57369", at = @At("HEAD"), cancellable = true)
   private <T extends class_9299> void replaceEnchantmentTooltip(
      class_9331<T> componentType, class_9635 context, class_10712 displayComponent, Consumer<class_2561> textConsumer, class_1836 type, CallbackInfo ci
   ) {
      if (!ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_14_4)) {
         class_2487 tag = ItemUtil.getTagOrNull((class_1799)this);
         if (tag != null) {
            if (componentType == class_9334.field_49633) {
               this.viaFabricPlus$appendEnchantments1_14_4("Enchantments", tag, context, textConsumer);
               ci.cancel();
            } else if (componentType == class_9334.field_49643) {
               this.viaFabricPlus$appendEnchantments1_14_4("StoredEnchantments", tag, context, textConsumer);
               ci.cancel();
            }
         }
      }
   }

   @Unique
   private void viaFabricPlus$appendEnchantments1_14_4(String name, class_2487 nbt, class_9635 context, Consumer<class_2561> tooltip) {
      class_7874 registryLookup = context.method_59527();
      class_2499 enchantments = (class_2499)nbt.method_10554(name).orElse(null);
      if (enchantments != null) {
         for (class_2520 element : enchantments) {
            class_2487 enchantment = (class_2487)element;
            String id = enchantment.method_68564("id", "");
            Optional<class_5321<class_1887>> value = Enchantments1_14_4.getOrEmpty(id);
            value.ifPresent(
               e -> {
                  int lvl = enchantment.method_68083("lvl", 0);
                  if (registryLookup != null) {
                     Optional<class_6883<class_1887>> v = registryLookup.method_46762(class_7924.field_41265).method_46746(e);
                     v.ifPresent(
                        enchantmentReference -> tooltip.accept(class_1887.method_8179(enchantmentReference, class_3532.method_15340(lvl, -32768, 32767)))
                     );
                  }
               }
            );
         }
      }
   }
}
