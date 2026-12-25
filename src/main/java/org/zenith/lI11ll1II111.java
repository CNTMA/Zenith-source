package org.zenith;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.item.ItemStack;

public final class lI11ll1II111 {
   private final List<ItemStack> l1lll1lIlIll1IIIIl1l1l1l;
   private final List<l1III1lI11IlIl11lI1.II1Il11l111II11IIl> I1l11lIIIl1111lIlII1;
   private final Set<String> I1l1111lIIIllIll11l1IIII11l11;
   private final String lIIIl11Il1lI1;
   private final int IlIlIIllI;
   private final boolean IllI11IIl1lII1lI1;
   private static final int __avt = 23070;

   public boolean lII1I1l1I11111l1llI1() {
      return this.IllI11IIl1lII1lI1;
   }

   public String key() {
      return this.lIIIl11Il1lI1;
   }

   public List<ItemStack> I11IlIlIlIllI11lIIlll() {
      return this.l1lll1lIlIll1IIIIl1l1l1l;
   }

   static String Il11I1lI1llll1I1111ll(List<l1III1lI11IlIl11lI1.II1Il11l111II11IIl> var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      ArrayList var1 = new ArrayList(var0.size());

      for (l1III1lI11IlIl11lI1.II1Il11l111II11IIl var3 : var0) {
         var1.add(var3.key());
      }

      Collections.sort(var1);
      return String.join(",", var1);
   }

   public ItemStack icon() {
      if (this.l1lll1lIlIll1IIIIl1l1l1l.size() == 1) {
         return this.l1lll1lIlIll1IIIIl1l1l1l.getFirst();
      }

      int var1 = (int)(System.currentTimeMillis() / 1000L % this.l1lll1lIlIll1IIIIl1l1l1l.size());
      return this.l1lll1lIlIll1IIIIl1l1l1l.get(var1);
   }

   public String label() {
      String var1 = l1III1lI11IlIl11lI1.lllIl11lIl1l1l1l1(this.l1lll1lIlIll1IIIIl1l1l1l.getFirst());
      return this.l1lll1lIlIll1IIIIl1l1l1l.size() > 1 ? var1 + " (или " + (this.l1lll1lIlIll1IIIIl1l1l1l.size() - 1) + " др.)" : var1;
   }

   public int maxStack() {
      int var1 = 64;

      for (ItemStack var3 : this.l1lll1lIlIll1IIIIl1l1l1l) {
         var1 = Math.min(var1, Math.max(1, var3.getMaxCount()));
      }

      return var1;
   }

   public ItemStack Render3DEvent() {
      return null;
   }

   @Override
   public String toString() {
      return this.label() + " x" + this.IlIlIIllI;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   lI11ll1II111(List<ItemStack> var1, int var2) {
      ArrayList var3 = new ArrayList(var1.size());
      ArrayList var4 = new ArrayList(var1.size());
      HashSet var5 = new HashSet();
      boolean var6 = false;

      for (ItemStack var8 : var1) {
         ItemStack var9 = var8.copyWithCount(1);
         var3.add(var9);
         l1III1lI11IlIl11lI1.II1Il11l111II11IIl var10 = l1III1lI11IlIl11lI1.II1Il11l111II11IIl.ll1IlIIl1l1lI11lI111l(var9);
         var4.add(var10);
         var5.add(var10.IllIIl111lllIIIll1IIl11I1I1());
         var6 |= l1III1lI11IlIl11lI1.ll11II1I1l1(var9);
      }

      this.l1lll1lIlIll1IIIIl1l1l1l = Collections.unmodifiableList(var3);
      this.I1l11lIIIl1111lIlII1 = Collections.unmodifiableList(var4);
      this.I1l1111lIIIllIll11l1IIII11l11 = Collections.unmodifiableSet(var5);
      this.lIIIl11Il1lI1 = Il11I1lI1llll1I1111ll(var4);
      this.IlIlIIllI = var2;
      this.IllI11IIl1lII1lI1 = var6;
   }

   public boolean l1I1IlllIlI(l1III1lI11IlIl11lI1.II1Il11l111II11IIl var1) {
      if (!this.I1l1111lIIIllIll11l1IIII11l11.contains(var1.IllIIl111lllIIIll1IIl11I1I1())) {
         return false;
      }

      for (l1III1lI11IlIl11lI1.II1Il11l111II11IIl var3 : this.I1l11lIIIl1111lIlII1) {
         if (var3.II1Il11l111II11IIl(var1)) {
            return true;
         }
      }

      return false;
   }

   public int count() {
      return this.IlIlIIllI;
   }

   lI11ll1II111 Render3DEvent(int var1) {
      if (__avt == 23070) {
         return new lI11ll1II111(this.l1lll1lIlIll1IIIIl1l1l1l, var1);
      } else {
         throw new IllegalStateException();
      }
   }

   public Set<String> Il11IIlllIIII11ll1lI1I1II() {
      return this.I1l1111lIIIllIll11l1IIII11l11;
   }

   public boolean matches(ItemStack var1) {
      return var1 != null && !var1.isEmpty() ? this.l1I1IlllIlI(l1III1lI11IlIl11lI1.II1Il11l111II11IIl.ll1IlIIl1l1lI11lI111l(var1)) : false;
   }
}
