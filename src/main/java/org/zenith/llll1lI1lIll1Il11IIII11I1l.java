package org.zenith;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.item.ItemStack;

public final class llll1lI1lIll1Il11IIII11I1l {
   private final Map<String, llll1lI1lIll1Il11IIII11I1l.II1Il11l111II11IIl> lIll1III1Il = new LinkedHashMap<>();
   private static final int __avt = 23070;

   public int II1Il11l111II11IIl(lI11ll1II111 var1, int var2) {
      int var3 = 0;

      for (llll1lI1lIll1Il11IIII11I1l.II1Il11l111II11IIl var5 : this.lIll1III1Il.values()) {
         if (var3 >= var2) {
            break;
         }

         if (var5.count > 0 && var1.l1I1IlllIlI(var5.l1IlIIll1IIl)) {
            int var6 = Math.min(var5.count, var2 - var3);
            var5.count -= var6;
            var3 += var6;
         }
      }

      return var3;
   }

   public void I111lIlIIll1III1IIII1(ItemStack var1) {
      if (__avt == 23070) {
         if (var1 != null && !var1.isEmpty()) {
            this.II1Il11l111II11IIl(var1, l1III1lI11IlIl11lI1.II1Il11l111II11IIl.ll1IlIIl1l1lI11lI111l(var1), var1.getCount());
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Collection<llll1lI1lIll1Il11IIII11I1l.II1Il11l111II11IIl> lIllllllIIl1IIIIIll1lIl1l() {
      return this.lIll1III1Il.values();
   }

   public llll1lI1lIll1Il11IIII11I1l ll1lI1IIllIlIl() {
      llll1lI1lIll1Il11IIII11I1l var1 = new llll1lI1lIll1Il11IIII11I1l();

      for (Entry var3 : this.lIll1III1Il.entrySet()) {
         llll1lI1lIll1Il11IIII11I1l.II1Il11l111II11IIl var4 = (llll1lI1lIll1Il11IIII11I1l.II1Il11l111II11IIl)var3.getValue();
         var1.lIll1III1Il
            .put((String)var3.getKey(), new llll1lI1lIll1Il11IIII11I1l.II1Il11l111II11IIl(var4.ll111lll1lIIIIIl11I1l1l11, var4.l1IlIIll1IIl, var4.count));
      }

      return var1;
   }

   public void lIllllllIIl1IIIIIll1lIl1l(ItemStack var1, l1III1lI11IlIl11lI1.II1Il11l111II11IIl var2, int var3) {
   }

   public void II1Il11l111II11IIl(ItemStack var1, l1III1lI11IlIl11lI1.II1Il11l111II11IIl var2, int var3) {
      if (__avt == 23070) {
         if (var3 > 0) {
            llll1lI1lIll1Il11IIII11I1l.II1Il11l111II11IIl var4 = this.lIll1III1Il.get(var2.key());
            if (var4 == null) {
               this.lIll1III1Il.put(var2.key(), new llll1lI1lIll1Il11IIII11I1l.II1Il11l111II11IIl(var1.copyWithCount(1), var2, var3));
            } else {
               var4.count += var3;
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public int l1I1IlllIlI(lI11ll1II111 var1) {
      int var2 = 0;

      for (llll1lI1lIll1Il11IIII11I1l.II1Il11l111II11IIl var4 : this.lIll1III1Il.values()) {
         if (var4.count > 0 && var1.l1I1IlllIlI(var4.l1IlIIll1IIl)) {
            var2 += var4.count;
         }
      }

      return var2;
   }

   public boolean isEmpty() {
      for (llll1lI1lIll1Il11IIII11I1l.II1Il11l111II11IIl var2 : this.lIll1III1Il.values()) {
         if (var2.count > 0) {
            return false;
         }
      }

      return true;
   }

   public static final class II1Il11l111II11IIl {
      private final ItemStack ll111lll1lIIIIIl11I1l1l11;
      private final l1III1lI11IlIl11lI1.II1Il11l111II11IIl l1IlIIll1IIl;
      private int count;
      private static final int __avt = 23070;

      public ItemStack lIIII1I1ll11lllII11ll1l11l() {
         if (__avt == 23070) {
            return this.ll111lll1lIIIIIl11I1l1l11;
         } else {
            throw new IllegalStateException();
         }
      }

      public int count() {
         return this.count;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public l1III1lI11IlIl11lI1.II1Il11l111II11IIl IlIIl11II11l1() {
         if (__avt == 23070) {
            return this.l1IlIIll1IIl;
         } else {
            throw new IllegalStateException();
         }
      }

      II1Il11l111II11IIl(ItemStack var1, l1III1lI11IlIl11lI1.II1Il11l111II11IIl var2, int var3) {
         this.ll111lll1lIIIIIl11I1l1l11 = var1;
         this.l1IlIIll1IIl = var2;
         this.count = var3;
      }

      private static void count(ItemStack var0, l1III1lI11IlIl11lI1.II1Il11l111II11IIl var1, int var2) {
      }
   }
}
