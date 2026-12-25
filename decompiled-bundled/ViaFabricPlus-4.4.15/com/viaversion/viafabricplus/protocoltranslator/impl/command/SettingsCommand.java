package com.viaversion.viafabricplus.protocoltranslator.impl.command;

import com.viaversion.viafabricplus.screen.impl.SettingsScreen;
import com.viaversion.viaversion.api.command.ViaCommandSender;

public final class SettingsCommand implements VFPSubCommand {
   public String name() {
      return "settings";
   }

   public String description() {
      return "Opens ViaFabricPlus's configuration/options screen";
   }

   public boolean execute(ViaCommandSender sender, String[] args) {
      SettingsScreen.INSTANCE.open(null);
      return true;
   }
}
