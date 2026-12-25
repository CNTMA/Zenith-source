package com.viaversion.vialoader.commands;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.command.ViaCommandSender;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.UUID;

public class UserCommandSender implements ViaCommandSender {
   private final UserConnection connection;

   public UserCommandSender(UserConnection var1) {
      this.connection = var1;
   }

   public boolean hasPermission(String var1) {
      return true;
   }

   public void sendMessage(String var1) {
      Via.getPlatform().sendMessage(this.connection, var1);
   }

   public UUID getUUID() {
      return this.connection.getProtocolInfo().getUuid();
   }

   public String getName() {
      return this.connection.getProtocolInfo().getUsername();
   }
}
