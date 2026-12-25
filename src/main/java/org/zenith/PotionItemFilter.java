package org.zenith;

import java.util.List;
import java.util.Optional;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class PotionItemFilter extends ItemFilter {
   private final RegistryEntry<Potion> lIll1l1lllIlIlIl1I;
   private static final int __avt = 23070;

   private static String IIIlll111l111(String var0) {
      if (var0.startsWith("long_")) {
         return var0.substring("long_".length());
      } else {
         return var0.startsWith("strong_") ? var0.substring("strong_".length()) : var0;
      }
   }

   public PotionItemFilter(Item var1, RegistryEntry<Potion> var2, String var3, ItemFilter.II1Il11l111II11IIl var4) {
      super(var1.getDefaultStack(), var3, var4);
      this.lIll1l1lllIlIlIl1I = var2;
      this.WardrobeRepository
         .set(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Optional.of(var2), Optional.empty(), List.of(), Optional.empty()));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean II1Il11l111II11IIl(RegistryEntry<Potion> var1) {
      if (__avt == 23070) {
         if (var1.equals(this.lIll1l1lllIlIlIl1I)) {
            return true;
         }

         Identifier var2 = Registries.POTION.getId((Potion)this.lIll1l1lllIlIlIl1I.value());
         Identifier var3 = Registries.POTION.getId((Potion)var1.value());
         return var2 != null && var3 != null
            ? var2.getNamespace().equals(var3.getNamespace()) && IIIlll111l111(var2.getPath()).equals(IIIlll111l111(var3.getPath()))
            : false;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public boolean IllI1l1l1(ItemStack var1) {
      if (__avt == 23070) {
         if (!super.IllI1l1l1(var1)) {
            return false;
         }

         PotionContentsComponent var2 = (PotionContentsComponent)var1.get(DataComponentTypes.POTION_CONTENTS);
         if (var2 == null) {
            return false;
         }

         Optional var3 = var2.potion();
         return var3.isEmpty() ? false : this.II1Il11l111II11IIl((RegistryEntry<Potion>)var3.get());
      } else {
         throw new IllegalStateException();
      }
   }
}
