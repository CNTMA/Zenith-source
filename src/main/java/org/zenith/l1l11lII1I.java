package org.zenith;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;

public final class l1l11lII1I {
   private List<ItemStack> llI11IllI1111Il = List.of();
   private List<l1III1lI11IlIl11lI1.II1Il11l111II11IIl> I1l11lIIIl1111lIlII1 = List.of();
   private boolean l1111IllII1IlII11ll1l1Il1Il1;
   private long lIIlI1ll11I;
   private static final int __avt = 23070;

   public long II1IIIIIII1lIlIl1() {
      return this.lIIlI1ll11I;
   }

   public int lIlI1Il11lIl() {
      int var1 = 0;

      for (ItemStack var3 : this.llI11IllI1111Il) {
         if (var3.isEmpty()) {
            var1++;
         }
      }

      return var1;
   }

   public List<ItemStack> ll1l1111ll1llII11llI11llIIII1(int var1) {
      LinkedHashMap var2 = new LinkedHashMap();

      for (int var3 = 0; var3 < this.llI11IllI1111Il.size(); var3++) {
         l1III1lI11IlIl11lI1.II1Il11l111II11IIl var4 = this.I1l11lIIIl1111lIlII1.get(var3);
         if (var4 != null) {
            ItemStack var5 = this.llI11IllI1111Il.get(var3);
            ItemStack var6 = (ItemStack)var2.get(var4.key());
            if (var6 == null) {
               var2.put(var4.key(), var5.copy());
            } else {
               var6.setCount(var6.getCount() + var5.getCount());
            }
         }
      }

      ArrayList var7 = new ArrayList(var2.values());
      var7.sort((var0, var1x) -> Integer.compare(var1x.getCount(), var0.getCount()));
      return var7.size() > var1 ? var7.subList(0, var1) : var7;
   }

   public boolean lI11IIIl111lI1IIII1lIIII() {
      return this.l1111IllII1IlII11ll1l1Il1Il1;
   }

   public void l1lll11l1l(ScreenHandler var1, int var2) {
      if (__avt == 23070) {
         ArrayList var3 = new ArrayList(var2);
         ArrayList var4 = new ArrayList(var2);

         for (int var5 = 0; var5 < var2; var5++) {
            ItemStack var6 = var1.getSlot(var5).getStack().copy();
            var3.add(var6);
            var4.add(var6.isEmpty() ? null : l1III1lI11IlIl11lI1.II1Il11l111II11IIl.ll1IlIIl1l1lI11lI111l(var6));
         }

         this.llI11IllI1111Il = Collections.unmodifiableList(var3);
         this.I1l11lIIIl1111lIlII1 = var4;
         this.l1111IllII1IlII11ll1l1Il1Il1 = true;
         this.lIIlI1ll11I = System.currentTimeMillis();
      } else {
         throw new IllegalStateException();
      }
   }

   public int lII1llllIIIl111IllIlI(ItemStack var1) {
      int var2 = 0;
      int var3 = Math.max(1, var1.getMaxCount());

      for (ItemStack var5 : this.llI11IllI1111Il) {
         if (var5.isEmpty()) {
            var2 += var3;
         } else if (ItemStack.areItemsAndComponentsEqual(var5, var1)) {
            var2 += Math.max(0, var5.getMaxCount() - var5.getCount());
         }
      }

      return var2;
   }

   public boolean lIlII1lIlIllI1lIIl1IIIIll1l(ItemStack var1) {
      for (ItemStack var3 : this.llI11IllI1111Il) {
         if (!var3.isEmpty() && ItemStack.areItemsAndComponentsEqual(var3, var1)) {
            return true;
         }
      }

      return false;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void l1I1IlllIlI(llll1lI1lIll1Il11IIII11I1l var1) {
      for (int var2 = 0; var2 < this.llI11IllI1111Il.size(); var2++) {
         l1III1lI11IlIl11lI1.II1Il11l111II11IIl var3 = this.I1l11lIIIl1111lIlII1.get(var2);
         if (var3 != null) {
            ItemStack var4 = this.llI11IllI1111Il.get(var2);
            var1.II1Il11l111II11IIl(var4, var3, var4.getCount());
         }
      }
   }

   public int size() {
      return this.llI11IllI1111Il.size();
   }

   public int lII1llllIIIl111IllIlI(ItemStack var1, ItemStack var2) {
      return 0;
   }

   public String ll1l1II1II1Il() {
      if (!this.l1111IllII1IlII11ll1l1Il1Il1) {
         return "не открывал";
      }

      TreeMap var1 = new TreeMap();

      for (int var2 = 0; var2 < this.llI11IllI1111Il.size(); var2++) {
         l1III1lI11IlIl11lI1.II1Il11l111II11IIl var3 = this.I1l11lIIIl1111lIlII1.get(var2);
         if (var3 != null) {
            ItemStack var4 = this.llI11IllI1111Il.get(var2);
            String var5 = l1III1lI11IlIl11lI1.EventSetScreen(var4);
            var1.merge(var3.IllIIl111lllIIIll1IIl11I1I1() + (var5.isEmpty() ? "" : " '" + var5 + "'"), var4.getCount(), Integer::sum);
         }
      }

      return "empty=" + this.lIlI1Il11lIl() + "/" + this.size() + " " + var1;
   }

   public void ll1lI1l111lllllI1() {
      if (__avt == 23070) {
         this.l1111IllII1IlII11ll1l1Il1Il1 = false;
      } else {
         throw new IllegalStateException();
      }
   }

   public int l1I1IlllIlI(lI11ll1II111 var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < this.llI11IllI1111Il.size(); var3++) {
         l1III1lI11IlIl11lI1.II1Il11l111II11IIl var4 = this.I1l11lIIIl1111lIlII1.get(var3);
         if (var4 != null && var1.l1I1IlllIlI(var4)) {
            var2 += this.llI11IllI1111Il.get(var3).getCount();
         }
      }

      return var2;
   }
}
