package org.zenith;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public class Illll1l1l1Il extends ItemFilter {
   private final String lIIIIIll1I1I1I;
   private final String IIllIl1Il11Il11lIII1IlllI;
   private static final int __avt = 23070;

   public Illll1l1l1Il(Item var1, String var2, ItemFilter.II1Il11l111II11IIl var3, String var4) {
      this(var1, var2, var3, var4, null);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Illll1l1l1Il(Item var1, String var2, ItemFilter.II1Il11l111II11IIl var3, String var4, String var5) {
      super(var1.getDefaultStack(), var2, var3);
      this.lIIIIIll1I1I1I = var4;
      this.IIllIl1Il11Il11lIII1IlllI = var5;
   }

   @Override
   public boolean IllI1l1l1(ItemStack var1) {
      if (__avt == 23070) {
         if (!super.IllI1l1l1(var1)) {
            return false;
         }

         LoreComponent var2 = (LoreComponent)var1.get(DataComponentTypes.LORE);
         if (var2 == null) {
            return false;
         }

         boolean var3 = false;

         for (Text var5 : var2.lines()) {
            String var6 = var5.getString();
            if (this.IIllIl1Il11Il11lIII1IlllI != null && var6.contains(this.IIllIl1Il11Il11lIII1IlllI)) {
               return false;
            }

            if (var6.contains(this.lIIIIIll1I1I1I)) {
               var3 = true;
            }
         }

         return var3;
      } else {
         throw new IllegalStateException();
      }
   }
}
