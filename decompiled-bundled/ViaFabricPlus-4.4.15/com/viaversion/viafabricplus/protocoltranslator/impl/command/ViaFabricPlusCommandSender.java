package com.viaversion.viafabricplus.protocoltranslator.impl.command;

import com.viaversion.viaversion.api.command.ViaCommandSender;
import java.util.UUID;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.class_2172;
import net.minecraft.class_2561;

public final class ViaFabricPlusCommandSender implements ViaCommandSender {
   private final class_2172 source;

   public ViaFabricPlusCommandSender(class_2172 source) {
      this.source = source;
   }

   public boolean hasPermission(String s) {
      return true;
   }

   public void sendMessage(String s) {
      ((FabricClientCommandSource)this.source).sendFeedback(class_2561.method_30163(s.replace("/viaversion", "/viafabricplus")));
   }

   public UUID getUUID() {
      return ((FabricClientCommandSource)this.source).getPlayer().method_5667();
   }

   public String getName() {
      return ((FabricClientCommandSource)this.source).getPlayer().method_5477().getString();
   }
}
