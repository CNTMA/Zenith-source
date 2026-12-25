package org.zenith;

import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;

public final class II1IlllIIl11l {
   private static final int __avt = 23070;

   public static boolean lIllIIIll11llIlll1ll1l(ItemStack var0) {
      return var0.isIn(ItemTags.HEAD_ARMOR);
   }

   public static boolean PacketEvent(ItemStack var0) {
      if (__avt == 23070) {
         return var0.isIn(ItemTags.PICKAXES);
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean II1lllIl11I1(ItemStack var0) {
      return var0.isIn(ItemTags.AXES);
   }

   public static boolean RotationManager(ItemStack var0) {
      return var0.isIn(ItemTags.FOOT_ARMOR);
   }

   private II1IlllIIl11l() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean I1I1lll1lIII1Il1llll1(ItemStack var0) {
      return var0.isIn(ItemTags.CHEST_ARMOR);
   }

   public static boolean lllIIlI1l1II11I1lII1(ItemStack var0) {
      if (__avt == 23070) {
         return var0.isIn(ItemTags.SWORDS);
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean Ill11II1IlIl1lIIlI1IlIIl(ItemStack var0) {
      return lIllIIIll11llIlll1ll1l(var0) || I1I1lll1lIII1Il1llll1(var0) || I1ll1lllIII11l1(var0) || RotationManager(var0);
   }

   public static boolean l1ll111IIIl(ItemStack var0) {
      return var0.isIn(ItemTags.SHOVELS);
   }

   public static boolean I1ll1lllIII11l1(ItemStack var0) {
      return var0.isIn(ItemTags.LEG_ARMOR);
   }
}
