package org.zenith.base.bot.modules;

import java.util.List;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Module;
import org.zenith.Setting;
import org.zenith.base.bot.client.HeadlessBots;
import org.zenith.base.bot.modules.api.BotModule;

@ModuleInfo(name = "BotModuleUiAdapter", category = ModuleCategory.PLAYER, description = "", ll111IlI111lllIIIlIl = true)
public final class BotModuleUiAdapter extends Module {
   private final String botName;
   private final BotModule module;
   private static final int __avt = 23070;

   @Override
   public List<Setting> getSettings() {
      return this.module.getUiSettings();
   }

   @Override
   public int hashCode() {
      return System.identityHashCode(this.module);
   }

   @Override
   public void setToggled(boolean var1) {
      if (var1 != this.module.isEnabled()) {
         this.toggle();
      }
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof BotModuleUiAdapter var2 && var2.module == this.module;
   }

   public BotModuleUiAdapter(String var1, BotModule var2) {
      this.botName = var1;
      this.module = var2;
      this.setName(var2.getName());
   }

   @Override
   public void toggle() {
      HeadlessBots.setModuleEnabled(this.botName, this.module.getName(), !this.module.isEnabled());
   }

   @Override
   public boolean isEnabled() {
      if (__avt == 23070) {
         return this.module.isEnabled();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public boolean isEnabledRaw() {
      if (__avt == 23070) {
         return this.module.isEnabled();
      } else {
         throw new IllegalStateException();
      }
   }
}
