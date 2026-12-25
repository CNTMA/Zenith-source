package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.SetPlayerInventoryS2CPacket;
import net.minecraft.util.Hand;

public final class Il1Il1llIIl1lIlII11l11ll implements Globals {
   private static final int yb = Integer.MIN_VALUE;
   private final Map<Long, Il1Il1llIIl1lIlII11l11ll.II1Il11l111II11IIl> yc = new HashMap<>();
   private final Queue<Integer> yd = new ConcurrentLinkedQueue<>();
   private static final int __avt = 23070;

   private void II1Il11l111II11IIl(Il1Il1llIIl1lIlII11l11ll.II1Il11l111II11IIl var1) {
      if (GC.player != null) {
         PlayerInventory var2 = GC.player.getInventory();
         ItemStack var3 = var2.getStack(var1.lllllIIII1l1111IllI());
         if (var3.isEmpty()) {
            var2.setStack(var1.lllllIIII1l1111IllI(), new ItemStack(var1.l1llIlII1llI1l1llllll1llII1l1()));
         } else if (var3.isOf(var1.l1llIlII1llI1l1llllll1llII1l1()) && var3.getCount() < var3.getMaxCount()) {
            var3.increment(1);
         }
      }
   }

   public void FriendPreferences(int var1) {
      Integer var2;
      while ((var2 = this.yd.poll()) != null) {
         if (var2 == Integer.MIN_VALUE) {
            this.yc.clear();
         } else {
            int var3 = var2;
            this.yc.values().removeIf(var1x -> var1x.lllllIIII1l1111IllI() == var3);
         }
      }

      Iterator var5 = this.yc.values().iterator();

      while (var5.hasNext()) {
         Il1Il1llIIl1lIlII11l11ll.II1Il11l111II11IIl var4 = (Il1Il1llIIl1lIlII11l11ll.II1Il11l111II11IIl)var5.next();
         if (var4.IlIII1lI1IIIll1IllI1IIIl() < var1) {
            var5.remove();
            this.II1Il11l111II11IIl(var4);
         }
      }
   }

   public void l1I1IlllIlI(Packet<?> var1) {
      if (var1 instanceof ScreenHandlerSlotUpdateS2CPacket var2) {
         if (var2.getSyncId() == 0) {
            int var5 = BcCamera2RotationConfig(var2.getSlot());
            if (var5 >= 0) {
               this.yd.add(var5);
            }
         } else if (var2.getSyncId() == -2) {
            this.yd.add(var2.getSlot());
         }
      } else if (var1 instanceof SetPlayerInventoryS2CPacket var3) {
         this.yd.add(var3.slot());
      } else if (var1 instanceof InventoryS2CPacket var4 && var4.syncId() == 0) {
         this.yd.add(Integer.MIN_VALUE);
      }
   }

   public boolean I1l11I(int var1, Il1Il1llIIl1lIlII11l11ll.II1Il11l111II11IIl var2) {
      return false;
   }

   public void clear() {
      this.yc.clear();
      this.yd.clear();
   }

   public void PlayerTickEvent(long var1) {
      Il1Il1llIIl1lIlII11l11ll.II1Il11l111II11IIl var3 = this.yc.remove(var1);
      if (var3 != null) {
         this.II1Il11l111II11IIl(var3);
      }
   }

   public void II1Il11l111II11IIl(long var1, int var3, Item var4, int var5) {
      if (__avt == 23070) {
         if (GC.player != null && !GC.player.isCreative()) {
            Il1Il1llIIl1lIlII11l11ll.II1Il11l111II11IIl var6 = this.yc.put(var1, new Il1Il1llIIl1lIlII11l11ll.II1Il11l111II11IIl(var3, var4, var5));
            if (var6 != null) {
               this.II1Il11l111II11IIl(var6);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static int l1I1IlllIlI(Hand var0) {
      if (__avt == 23070) {
         return var0 == Hand.OFF_HAND ? 40 : GC.player.getInventory().getSelectedSlot();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static int BcCamera2RotationConfig(int var0) {
      if (var0 >= 36 && var0 <= 44) {
         return var0 - 36;
      } else if (var0 >= 9 && var0 <= 35) {
         return var0;
      } else {
         return var0 == 45 ? 40 : -1;
      }
   }

   public void ll1IlIIl1l1lI11lI111l(long var1) {
      this.yc.remove(var1);
   }

   public static final class II1Il11l111II11IIl {
      private final int ye;
      private final Item yf;
      private final int yg;
      private static final int __avt = 23070;

      public Item l1llIlII1llI1l1llllll1llII1l1() {
         return this.yf;
      }

      public int lllllIIII1l1111IllI() {
         return this.ye;
      }

      private II1Il11l111II11IIl(int var1, Item var2, int var3) {
         this.ye = var1;
         this.yf = var2;
         this.yg = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int IlIII1lI1IIIll1IllI1IIIl() {
         return this.yg;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.ye, this.yf, this.yg);
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "slot=" + this.ye + ", " + "item=" + this.yf + ", " + "expires=" + this.yg + "]";
      }
   }
}
