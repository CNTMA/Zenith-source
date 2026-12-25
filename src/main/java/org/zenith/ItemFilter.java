package org.zenith;

import lombok.Generated;
import net.minecraft.item.ItemStack;

public class ItemFilter implements IIIlIl1l1IlIl {
   protected ItemStack WardrobeRepository;
   protected final String II111I1llI1l1;
   protected final String WardrobeSlot;
   protected final ItemFilter.II1Il11l111II11IIl I1IIIIlI1I1l11IlIIII11Il1l;
   private static final int __avt = 23070;

   @Generated
   public ItemFilter.II1Il11l111II11IIl lll1IIll1Il1lIIIIIllI11I1l1l1() {
      return this.I1IIIIlI1I1l11IlIIII11Il1l;
   }

   @Generated
   public String l1llIlll1IIIIll11l1l11lII() {
      return this.WardrobeSlot;
   }

   public ItemFilter(ItemStack var1, String var2, String var3, ItemFilter.II1Il11l111II11IIl var4) {
      this.WardrobeRepository = var1;
      this.II111I1llI1l1 = var2;
      this.WardrobeSlot = var3;
      this.I1IIIIlI1I1l11IlIIII11Il1l = var4;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public String PreRenderTickEvent() {
      return this.II111I1llI1l1;
   }

   public boolean IllI1l1l1(ItemStack var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var1 != null && var1.getItem() == this.WardrobeRepository.getItem();
      }
   }

   public ItemFilter(ItemStack var1, String var2, ItemFilter.II1Il11l111II11IIl var3) {
      this.WardrobeRepository = var1;
      this.II111I1llI1l1 = var2;
      this.WardrobeSlot = var2;
      this.I1IIIIlI1I1l11IlIIII11Il1l = var3;
   }

   @Generated
   public ItemStack ClientTickEvent() {
      if (__avt == 23070) {
         return this.WardrobeRepository;
      } else {
         throw new IllegalStateException();
      }
   }

   public enum II1Il11l111II11IIl {
      lII1llI1Ill1lllIlll11ll11I1l,
      lIl1ll1IIIl11IIll1Il1lll1I1,
      Il11I1III1l;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
