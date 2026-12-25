package org.zenith;

import java.util.List;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.CustomModelDataComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class IlIlII1l1lI1I1l1III1llllI1111 extends ItemFilter {
   private final float I111ll1lI1;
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

         CustomModelDataComponent var2 = (CustomModelDataComponent)var1.get(DataComponentTypes.CUSTOM_MODEL_DATA);
         return var2 != null && !var2.floats().isEmpty() && (Float)var2.floats().getFirst() == this.I111ll1lI1;
      } else {
         throw new IllegalStateException();
      }
   }

   public IlIlII1l1lI1I1l1III1llllI1111(Item var1, String var2, ItemFilter.II1Il11l111II11IIl var3, float var4) {
      super(var1.getDefaultStack(), var2, var3);
      this.I111ll1lI1 = var4;
      this.WardrobeRepository.set(DataComponentTypes.CUSTOM_MODEL_DATA, new CustomModelDataComponent(List.of(var4), List.of(), List.of(), List.of()));
      this.WardrobeRepository.set(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true);
   }
}
