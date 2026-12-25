package org.zenith;

import net.minecraft.item.Item;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

@Deprecated
public class I1lI1111lIIIIlIIlI1IIIlIII1I implements Globals {
   private static final int __avt = 23070;

   public static int lIlIl1I111ll111lI11l1l1(int var0) {
      return var0 >= 0 && var0 <= 8 ? 36 + var0 : var0;
   }

   public static void I1II1Il1I1ll11Il1I1llI11(int var0, int var1) {
      if (var0 != -1 && var1 != -1) {
         FriendPreferences(var0, var1);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static int l1IIIIl1lII1IlIIIll1(Item var0) {
      return II1Il11l111II11IIl(var0, 9, 35);
   }

   public static int lI1IlIl1I11II111l11l(Item var0) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl(var0, 0, 8);
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1Il11l111II11IIl(I1lI1111lIIIIlIIlI1IIIlIII1I.l1I1IlllIlI var0, int var1, int var2) {
      if (var1 != -1 && var2 != -1) {
         switch (var0) {
            case vM:
               GC.player.getInventory().setSelectedSlot(var1);
               break;
            case vN:
               GC.player.getInventory().setSelectedSlot(var1);
               IlII11Il1lIllI1II.sendPacket(new UpdateSelectedSlotC2SPacket(var1));
               break;
            case vO:
               Il1II11Ill1Il11l1llIl11lIIIIl(var1, var2);
         }
      }
   }

   public static void l1I1IlllIlI(I1lI1111lIIIIlIIlI1IIIlIII1I.l1I1IlllIlI var0, int var1, int var2) {
      if (var1 != -1 && var2 != -1) {
         switch (var0) {
            case vM:
               GC.player.getInventory().setSelectedSlot(var2);
               break;
            case vN:
               GC.player.getInventory().setSelectedSlot(var2);
               IlII11Il1lIllI1II.sendPacket(new UpdateSelectedSlotC2SPacket(var2));
               break;
            case vO:
               Il1II11Ill1Il11l1llIl11lIIIIl(var1, var2);
         }
      }
   }

   public static void Il1II11Ill1Il11l1llIl11lIIIIl(int var0, int var1) {
      if (var0 != -1 && var1 != -1) {
         GC.interactionManager.clickSlot(GC.player.playerScreenHandler.syncId, var0, 0, SlotActionType.PICKUP, GC.player);
         GC.interactionManager.clickSlot(GC.player.playerScreenHandler.syncId, var1, 0, SlotActionType.PICKUP, GC.player);
         GC.interactionManager.clickSlot(GC.player.playerScreenHandler.syncId, var0, 0, SlotActionType.PICKUP, GC.player);
      }
   }

   public static void FriendPreferences(int var0, int var1) {
      if (var0 != -1 && var1 != -1) {
         GC.interactionManager.clickSlot(GC.player.playerScreenHandler.syncId, lIlIl1I111ll111lI11l1l1(var0), 0, SlotActionType.PICKUP, GC.player);
         GC.interactionManager.clickSlot(GC.player.playerScreenHandler.syncId, lIlIl1I111ll111lI11l1l1(var1), 0, SlotActionType.PICKUP, GC.player);
         GC.interactionManager.clickSlot(GC.player.playerScreenHandler.syncId, lIlIl1I111ll111lI11l1l1(var0), 0, SlotActionType.PICKUP, GC.player);
      }
   }

   public static int l11Il1Il1IIl(int var0, int var1) {
      for (int var2 = var1; var2 >= var0; var2--) {
         if (GC.player.getInventory().getStack(var2).isEmpty()) {
            return var2;
         }
      }

      return -1;
   }

   public static int llll111Illll111ll_R1(int var0, int var1) {
      return 0;
   }

   public static void II1Il11l111II11IIl(I1lI1111lIIIIlIIlI1IIIlIII1I.II1Il11l111II11IIl var0) {
      switch (var0) {
         case vH:
            GC.player.swingHand(Hand.MAIN_HAND);
            break;
         case vI:
            GC.player.swingHand(Hand.OFF_HAND);
            break;
         case vJ:
            IlII11Il1lIllI1II.sendPacket(new HandSwingC2SPacket(Hand.MAIN_HAND));
      }
   }

   public static int II1Il11l111II11IIl(Item var0, int var1, int var2) {
      for (int var3 = var2; var3 >= var1; var3--) {
         if (GC.player.getInventory().getStack(var3).getItem() == var0) {
            return var3;
         }
      }

      return -1;
   }

   public static int IIIlll111l111(Item var0) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl(var0, 0, 35);
      } else {
         throw new IllegalStateException();
      }
   }

   public enum II1Il11l111II11IIl {
      vH,
      vI,
      vJ,
      vK;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public enum l1I1IlllIlI {
      vM,
      vN,
      vO,
      vP;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
