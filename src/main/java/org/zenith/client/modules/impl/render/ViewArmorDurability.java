package org.zenith.client.modules.impl.render;

import net.minecraft.item.ItemStack;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1IlllIIl11l;
import org.zenith.IIlIIllIIlIIlIIIl;
import org.zenith.Module;
import org.zenith.BooleanSetting;

@ModuleInfo(name = "View Armor Durability", category = ModuleCategory.RENDER, description = "module.viewarmordurability.description")
public class ViewArmorDurability extends Module {
   public static final ViewArmorDurability lW = new ViewArmorDurability();
   private final BooleanSetting naSebe = new BooleanSetting("module.viewArmorDurability.naSebe", true);
   private final BooleanSetting naEnemies = new BooleanSetting("module.viewArmorDurability.naEnemies", true);
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean IllI1l1l1(ItemStack var1, boolean var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else if (var1 == null || var1.isEmpty()) {
         return false;
      } else if (!II1IlllIIl11l.Ill11II1IlIl1lIIlI1IlIIl(var1)) {
         return false;
      } else if (var2 && !this.naSebe.isEnabled()) {
         return false;
      } else {
         return !var2 && IIlIIllIIlIIlIIIl.l1I1lllll1I1Il11() ? false : var2 || this.naEnemies.isEnabled();
      }
   }

   public int l11I1l1l11l111IIl1(ItemStack var1) {
      if (__avt == 23070) {
         return var1.getItemBarColor();
      } else {
         throw new IllegalStateException();
      }
   }

   private ViewArmorDurability() {
   }
}
