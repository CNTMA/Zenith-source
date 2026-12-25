package org.zenith;

import lombok.Generated;
import net.minecraft.item.ItemStack;

public class I1lIl1l1lllIlll1lIlI1l1lIl1I1 {
   private final ItemStack I11111l11I1lIllIIIl111II111;
   private final String I1lIIl111IIll1l1lI11llIl11l;
   private final int ll111IlI1IlI1llllI1Il1II;
   private final long llI1IlIl1I1lI1I1I111;
   private final long I111lIlI1II1Illl1lIl1l1;
   private static final int __avt = 23070;

   @Generated
   public ItemStack ClientTickEvent() {
      if (__avt == 23070) {
         return this.I11111l11I1lIllIIIl111II111;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public long IlllIIlI1111lII1I1lI() {
      return this.I111lIlI1II1Illl1lIl1l1;
   }

   @Generated
   public int I1IlI1ll1I() {
      return this.ll111IlI1IlI1llllI1Il1II;
   }

   @Generated
   public String llllI11l1lI1IlIIllI11I() {
      if (__avt == 23070) {
         return this.I1lIIl111IIll1l1lI11llIl11l;
      } else {
         throw new IllegalStateException();
      }
   }

   public I1lIl1l1lllIlll1lIlI1l1lIl1I1(ItemStack var1, String var2, int var3, long var4) {
      this.I11111l11I1lIllIIIl111II111 = var1 == null ? ItemStack.EMPTY : var1.copy();
      this.I1lIIl111IIll1l1lI11llIl11l = var2 == null ? "" : var2;
      this.ll111IlI1IlI1llllI1Il1II = var3;
      this.llI1IlIl1I1lI1I1I111 = var4;
      this.I111lIlI1II1Illl1lIl1l1 = System.currentTimeMillis();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public long I11llIllllIlI1Ill1lI1IlIl1l() {
      return this.llI1IlIl1I1lI1I1I111;
   }
}
