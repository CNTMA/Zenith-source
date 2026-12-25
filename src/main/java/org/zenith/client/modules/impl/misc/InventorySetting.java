package org.zenith.client.modules.impl.misc;

import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.ModeSetting;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "InventorySetting", description = "module.inventorysetting.description", category = ModuleCategory.MISC)
@Allow2Generation(level = GenerationLevel.FAST)
public final class InventorySetting extends Module {
   private static final String llIlI111l1lIIl1lIl11l1ll = "ReallyWorld";
   private static final String I1l1IllIII1lI111l = "FunTime";
   private static final String IlI1l11lll1II1I1 = "HolyWorld";
   private static final String IIIIl1IlIIIl1Il11lIlI1 = "module.inventorySetting.mode.custom";
   private final ModeSetting mode = new ModeSetting(
      "module.inventorySetting.mode", "module.inventorySetting.mode.desc", "ReallyWorld", "FunTime", "HolyWorld", "module.inventorySetting.mode.custom"
   );
   private final BooleanSetting stoping = new BooleanSetting("module.inventorySetting.stoping", "module.inventorySetting.stoping.desc", true);
   private final BooleanSetting delayMoveItem = new BooleanSetting("module.inventorySetting.delayMoveItem", "module.inventorySetting.delayMoveItem.desc", true);
   private final BooleanSetting updateSlot = new BooleanSetting(
      "module.inventorySetting.updateSlot", "module.inventorySetting.updateSlot.desc", false
   );
   public static final InventorySetting lI11l1I1l = new InventorySetting();
   private static final int __avt = __aetherealVaultGate();

   public boolean lI11lIIII11I() {
      if (this.mode.lIl11IlII1Ill111llIll("ReallyWorld")) {
         return true;
      } else {
         return !this.mode.lIl11IlII1Ill111llIll("FunTime") && !this.mode.lIl11IlII1Ill111llIll("HolyWorld")
            ? !this.delayMoveItem.isEnabled()
            : false;
      }
   }

   private InventorySetting() {
      this.stoping.setVisible(() -> this.mode.lIl11IlII1Ill111llIll("module.inventorySetting.mode.custom"));
      this.delayMoveItem.setVisible(() -> this.mode.lIl11IlII1Ill111llIll("module.inventorySetting.mode.custom"));
      this.updateSlot.setVisible(() -> this.mode.lIl11IlII1Ill111llIll("module.inventorySetting.mode.custom"));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean lI1l1IlllIl() {
      return this.mode.lIl11IlII1Ill111llIll("module.inventorySetting.mode.custom") && this.updateSlot.isEnabled();
   }

   @Override
   public void onEnable() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }
   }

   @Override
   public boolean isEnabled() {
      if (__avt == 23070) {
         return true;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void onDisable() {
   }

   public boolean Ill1ll111IllIlI11ll1() {
      if (this.mode.lIl11IlII1Ill111llIll("ReallyWorld") || this.mode.lIl11IlII1Ill111llIll("FunTime")) {
         return true;
      } else {
         return this.mode.lIl11IlII1Ill111llIll("HolyWorld") ? false : this.stoping.isEnabled();
      }
   }
}
