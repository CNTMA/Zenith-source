package org.zenith;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.slot.SlotActionType;

public final class I1IlIlIlllI1III1l1l1I1l1IlI111 implements Globals {
   private static final int __avt = 23070;

   public static boolean l1I1IlllIlI(ItemStack var0, RegistryEntry<StatusEffect> var1) {
      if (__avt == 23070) {
         for (StatusEffectInstance var3 : llI1I11I1I1l11Il1I111I1lllIII1(var0)) {
            if (var3.getEffectType().equals(var1)) {
               return true;
            }
         }

         return false;
      } else {
         throw new IllegalStateException();
      }
   }

   public static int l11IllI1I11(Predicate<ItemStack> var0) {
      int var1 = ItemFilter(var0);
      if (var1 != -1) {
         return var1;
      }

      for (int var2 = 9; var2 < 36; var2++) {
         if (var0.test(GC.player.getInventory().getStack(var2))) {
            return var2;
         }
      }

      return -1;
   }

   public static void selectSlot(int var0) {
      if (GC.player.getInventory().getSelectedSlot() != var0) {
         GC.player.getInventory().setSelectedSlot(var0);
      }

      GC.interactionManager.syncSelectedSlot();
   }

   public static int llI11Il1II1ll1I1IIIII11(int var0) {
      return var0 < 9 ? 36 + var0 : var0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void lllI1IIllI1II1(int var0, int var1) {
      GC.interactionManager.clickSlot(GC.player.playerScreenHandler.syncId, llI11Il1II1ll1I1IIIII11(var0), var1, SlotActionType.SWAP, GC.player);
      l1lII1IllIII.closeScreen();
   }

   static void IlI11I1111I(int var0) {
   }

   private I1IlIlIlllI1III1l1l1I1l1IlI111() {
   }

   public static boolean IlI11I1111I(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && var0.isOf(Items.SPLASH_POTION);
   }

   public static int ItemFilter(Predicate<ItemStack> var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         if (var0.test(GC.player.getInventory().getStack(var1))) {
            return var1;
         }
      }

      return -1;
   }

   public static List<StatusEffectInstance> llI1I11I1I1l11Il1I111I1lllIII1(ItemStack var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      ArrayList var1 = new ArrayList();
      if (var0 != null && !var0.isEmpty()) {
         PotionContentsComponent var2 = (PotionContentsComponent)var0.get(DataComponentTypes.POTION_CONTENTS);
         if (var2 == null) {
            return var1;
         }

         for (StatusEffectInstance var4 : var2.getEffects()) {
            var1.add(var4);
         }

         return var1;
      } else {
         return var1;
      }
   }

   public static boolean l1lI1l1(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && var0.isOf(Items.POTION);
   }
}
