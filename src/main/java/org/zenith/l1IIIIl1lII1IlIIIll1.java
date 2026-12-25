package org.zenith;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class l1IIIIl1lII1IlIIIll1 extends ItemFilter {
   private final int color;
   private final Map<String, Integer> WardrobeManager = new HashMap<>();
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public boolean IllI1l1l1(ItemStack var1) {
      if (__avt == 23070) {
         if (!super.IllI1l1l1(var1)) {
            return false;
         }

         PotionContentsComponent var2 = (PotionContentsComponent)var1.get(DataComponentTypes.POTION_CONTENTS);
         if (var2 != null && !var2.customColor().isEmpty() && (Integer)var2.customColor().get() == this.color) {
            List var3 = var2.customEffects();
            if (var3.size() != this.WardrobeManager.size()) {
               return false;
            }

            for (StatusEffectInstance var5 : var3) {
               Integer var6 = this.WardrobeManager.get(var5.getEffectType().getIdAsString());
               if (var6 == null || var5.getAmplifier() < var6) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public l1IIIIl1lII1IlIIIll1(Item var1, String var2, ItemFilter.II1Il11l111II11IIl var3, int var4, String... var5) {
      super(var1.getDefaultStack(), var2, var3);
      this.color = var4;

      for (String var9 : var5) {
         int var10 = var9.indexOf(64);
         this.WardrobeManager.put(var10 < 0 ? var9 : var9.substring(0, var10), var10 < 0 ? 0 : Integer.parseInt(var9.substring(var10 + 1)));
      }

      this.WardrobeRepository
         .set(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Optional.empty(), Optional.of(var4), List.of(), Optional.empty()));
   }
}
