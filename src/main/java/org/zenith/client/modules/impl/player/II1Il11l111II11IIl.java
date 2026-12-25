package org.zenith.client.modules.impl.player;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.math.BlockPos;

final class II1Il11l111II11IIl {
   private final Map<BlockPos, II1Il11l111II11IIl.l1I1IlllIlI> I11ll1lIlIIll = new HashMap<>();
   private String I11I111II1l11lIlII = "";
   private static final int __avt = 23070;

   II1Il11l111II11IIl.l1I1IlllIlI lIllI1IlIlIlII1I1(BlockPos var1) {
      return this.I11ll1lIlIIll.get(var1);
   }

   II1Il11l111II11IIl.l1I1IlllIlI II1Il11l111II11IIl(BlockPos var1, BlockPos var2, HandledScreen<?> var3, PlayerInventory var4) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      ArrayList var5 = new ArrayList();
      int var6 = 0;
      int var7 = 0;

      for (Slot var9 : var3.getScreenHandler().slots) {
         if (var9.inventory != var4) {
            var6++;
            ItemStack var10 = var9.getStack();
            if (var10.isEmpty()) {
               var7++;
            } else {
               int var11 = var10.getMaxCount() - var10.getCount();
               boolean var12 = false;
               int var13 = 0;

               while (true) {
                  if (var13 < var5.size()) {
                     II1Il11l111II11IIl.II1Il11l111II11IIl_1 var14 = (II1Il11l111II11IIl.II1Il11l111II11IIl_1)var5.get(var13);
                     if (!ItemStack.areItemsAndComponentsEqual(var14.lIIII1I1ll11lllII11ll1l11l(), var10)) {
                        var13++;
                        continue;
                     }

                     var5.set(
                        var13,
                        new II1Il11l111II11IIl.II1Il11l111II11IIl_1(
                           var14.lIIII1I1ll11lllII11ll1l11l(), var14.count() + var10.getCount(), var14.lllIlIlIl1I11IIlIl1ll1Il1I1() + var11
                        )
                     );
                     var12 = true;
                  }

                  if (!var12) {
                     var5.add(new II1Il11l111II11IIl.II1Il11l111II11IIl_1(var10.copyWithCount(1), var10.getCount(), var11));
                  }
                  break;
               }
            }
         }
      }

      II1Il11l111II11IIl.l1I1IlllIlI var15 = new II1Il11l111II11IIl.l1I1IlllIlI(System.currentTimeMillis(), var6, var7, Collections.unmodifiableList(var5));
      this.I11ll1lIlIIll.put(var1, var15);
      if (var2 != null) {
         this.I11ll1lIlIIll.put(var2, var15);
      }

      return var15;
   }

   void l111IlI1l1lII1III1Il(String var1) {
      if (__avt == 23070) {
         if (!var1.equals(this.I11I111II1l11lIlII)) {
            this.I11I111II1l11lIlII = var1;
            this.I11ll1lIlIIll.clear();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   int size() {
      return this.I11ll1lIlIIll.size();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   void clear() {
      this.I11ll1lIlIIll.clear();
   }

   public static final class II1Il11l111II11IIl_1 {
      private final ItemStack l1I111lIl1I1lII1l1I1Il11l;
      private final int lI1IlI11l1II1l;
      private final int I11lI1IlII11Il1;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l1I111lIl1I1lII1l1I1Il11l, this.lI1IlI11l1II1l, this.I11lI1IlII11Il1);
      }

      public int count() {
         return this.lI1IlI11l1II1l;
      }

      public int lllIlIlIl1I11IIlIl1ll1Il1I1() {
         return this.I11lI1IlII11Il1;
      }

      public ItemStack lIIII1I1ll11lllII11ll1l11l() {
         return this.l1I111lIl1I1lII1l1I1Il11l;
      }

      II1Il11l111II11IIl_1(ItemStack var1, int var2, int var3) {
         this.l1I111lIl1I1lII1l1I1Il11l = var1;
         this.lI1IlI11l1II1l = var2;
         this.I11lI1IlII11Il1 = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl_1[" + "sample=" + this.l1I111lIl1I1lII1l1I1Il11l + ", " + "count=" + this.lI1IlI11l1II1l + ", " + "room=" + this.I11lI1IlII11Il1 + "]";
      }
   }

   public static final class l1I1IlllIlI {
      private final long IIl1lllI11;
      private final int lI11l111I1I11lllll1ll;
      private final int lllIl1IIlIlIllllI1;
      private final List<II1Il11l111II11IIl.II1Il11l111II11IIl_1> II111IIlIllI1I1IlIll1Il;
      private static final int __avt = 23070;

      public int size() {
         return this.lI11l111I1I11lllll1ll;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public List<II1Il11l111II11IIl.II1Il11l111II11IIl_1> IIlI1lIlI1I1l1I11l1lII1IIlI() {
         return this.II111IIlIllI1I1IlIll1Il;
      }

      int IllI1I1IIIllllI() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         int var1 = 0;

         for (II1Il11l111II11IIl.II1Il11l111II11IIl_1 var3 : this.II111IIlIllI1I1IlIll1Il) {
            var1 += var3.count();
         }

         return var1;
      }

      public int l1llII11lIIIll11Ill111IlIl() {
         return this.lllIl1IIlIlIllllI1;
      }

      String I1l11l1lI1l1I(int var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         ArrayList var2 = new ArrayList<>(this.II111IIlIllI1I1IlIll1Il);
         var2.sort((var0, var1x) -> Integer.compare(var1x.count(), var0.count()));
         StringBuilder var3 = new StringBuilder();

         for (int var4 = 0; var4 < var2.size() && var4 < var1; var4++) {
            if (var4 > 0) {
               var3.append(", ");
            }

            var3.append(((II1Il11l111II11IIl.II1Il11l111II11IIl_1)var2.get(var4)).lIIII1I1ll11lllII11ll1l11l().getName().getString())
               .append(" x")
               .append(((II1Il11l111II11IIl.II1Il11l111II11IIl_1)var2.get(var4)).count());
         }

         if (var2.size() > var1) {
            var3.append(" и ещё ").append(var2.size() - var1);
         }

         if (var2.isEmpty()) {
            var3.append("пусто");
         }

         return var3.append(" (пусто ").append(this.lllIl1IIlIlIllllI1).append('/').append(this.lI11l111I1I11lllll1ll).append(')').toString();
      }

      l1I1IlllIlI(long var1, int var3, int var4, List<II1Il11l111II11IIl.II1Il11l111II11IIl_1> var5) {
         this.IIl1lllI11 = var1;
         this.lI11l111I1I11lllll1ll = var3;
         this.lllIl1IIlIlIllllI1 = var4;
         this.II111IIlIllI1I1IlIll1Il = var5;
      }

      public long seenAt() {
         return this.IIl1lllI11;
      }
   }
}
