package org.zenith;

import lombok.Generated;
import net.minecraft.item.ItemStack;

public abstract class l11II1IIl1IIlIll1IIl {
   protected final String name;
   protected final String I11llllII1IIlI1Il1;
   protected int I1l11111lII11I1ll11lIlII;
   private static final int __avt = 23070;

   public abstract boolean II1Il11l111II11IIl(ItemStack var1);

   @Generated
   public String I1I11lIII111lIll1() {
      return this.I11llllII1IIlI1Il1;
   }

   @Generated
   public String getName() {
      if (__avt == 23070) {
         return this.name;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public String toString() {
      if (__avt == 23070) {
         return this.getClass().getSimpleName() + " [checked=" + this.I11llllII1IIlI1Il1 + ", level=" + this.I1l11111lII11I1ll11lIlII + "]";
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public void l1I1IlllIlI(int var1) {
      this.I1l11111lII11I1ll11lIlII = var1;
   }

   public void getName(String var1, String var2, int var3) {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public l11II1IIl1IIlIll1IIl(String var1, String var2, int var3) {
      this.name = var1;
      this.I11llllII1IIlI1Il1 = var2;
      this.I1l11111lII11I1ll11lIlII = var3;
   }

   @Generated
   public int IlllI1llllII1II111IlI() {
      return this.I1l11111lII11I1ll11lIlII;
   }
}
