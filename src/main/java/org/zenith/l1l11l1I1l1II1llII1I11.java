package org.zenith;

import java.util.List;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;

public final class l1l11l1I1l1II1llII1I11 {
   public static final EquipmentSlot[] vF = new EquipmentSlot[]{EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD};
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private l1l11l1I1l1II1llII1I11() {
   }

   public static List<ItemStack> lIIll1llIll11I11Il(LivingEntity var0) {
      if (__avt == 23070) {
         return List.of(
            var0.getEquippedStack(EquipmentSlot.FEET),
            var0.getEquippedStack(EquipmentSlot.LEGS),
            var0.getEquippedStack(EquipmentSlot.CHEST),
            var0.getEquippedStack(EquipmentSlot.HEAD)
         );
      } else {
         throw new IllegalStateException();
      }
   }

   public static List<ItemStack> UserSearchApi(LivingEntity var0) {
      if (__avt == 23070) {
         return List.of(var0.getEquippedStack(EquipmentSlot.MAINHAND), var0.getEquippedStack(EquipmentSlot.OFFHAND));
      } else {
         throw new IllegalStateException();
      }
   }
}
