package org.zenith;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;

public class lI1lIIlIIll11llllll11 {
   private static final int Il11I1lllIl11 = 100;
   private final List<I1lIl1l1lllIlll1lIlI1l1lIl1I1> llllIl1I1I1IIll1IIIIII1 = new ArrayList<>();
   private static final int __avt = 23070;

   public void II1Il11l111II11IIl(ItemStack var1, String var2, int var3, long var4) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (var1 != null && !var1.isEmpty()) {
         if (var3 > 0) {
            ItemStack var6 = var1.copy();
            var6.setCount(var3);
            this.llllIl1I1I1IIll1IIIIII1.add(0, new I1lIl1l1lllIlll1lIlI1l1lIl1I1(var6, var2, var3, Math.max(0L, var4)));

            while (this.llllIl1I1I1IIll1IIIIII1.size() > 100) {
               this.llllIl1I1I1IIll1IIIIII1.removeLast();
            }
         }
      }
   }

   public List<I1lIl1l1lllIlll1lIlI1l1lIl1I1> I11I1111lIlllI1111ll11I() {
      if (__avt == 23070) {
         return List.copyOf(this.llllIl1I1I1IIll1IIIIII1);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
