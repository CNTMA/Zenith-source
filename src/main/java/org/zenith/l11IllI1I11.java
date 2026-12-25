package org.zenith;

import java.util.ArrayList;
import java.util.Set;
import net.minecraft.item.ItemStack;

public class l11IllI1I11 extends ItemFilter {
   protected final ArrayList<l11II1IIl1IIlIll1IIl> Il1lll1IlI11III1 = new ArrayList<>();
   private static final int __avt = 23070;

   @Override
   public boolean IllI1l1l1(ItemStack var1) {
      if (__avt == 23070) {
         if (!super.IllI1l1l1(var1)) {
            return false;
         }

         for (l11II1IIl1IIlIll1IIl var3 : this.Il1lll1IlI11III1) {
            if (!var3.II1Il11l111II11IIl(var1)) {
               return false;
            }
         }

         return true;
      } else {
         throw new IllegalStateException();
      }
   }

   public l11IllI1I11(ItemStack var1, String var2, ItemFilter.II1Il11l111II11IIl var3) {
      super(var1, var2, var3);
   }

   public l11IllI1I11(ItemStack var1, String var2, String var3, ItemFilter.II1Il11l111II11IIl var4) {
      super(var1, var2, var3, var4);
   }

   public ArrayList<l11II1IIl1IIlIll1IIl> ll1I1II1Il() {
      return this.Il1lll1IlI11III1;
   }

   public boolean II1Il11l111II11IIl(ItemStack var1, Set<String> var2) {
      if (__avt == 23070) {
         if (!super.IllI1l1l1(var1)) {
            return false;
         }

         for (l11II1IIl1IIlIll1IIl var4 : this.Il1lll1IlI11III1) {
            if (!var2.contains(var4.I1I11lIII111lIll1()) && !var4.II1Il11l111II11IIl(var1)) {
               return false;
            }
         }

         return true;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void II1Il11l111II11IIl(l11II1IIl1IIlIll1IIl var1) {
      this.Il1lll1IlI11III1.add(var1);
   }
}
