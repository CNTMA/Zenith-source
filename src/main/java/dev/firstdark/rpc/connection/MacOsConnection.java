package dev.firstdark.rpc.connection;

import dev.firstdark.rpc.DiscordRpc;
import java.io.FileWriter;

class MacOsConnection extends UnixConnection {
   MacOsConnection(DiscordRpc var1) {
      super(var1);
   }

   @Override
   public void register(String var1, String var2) {
      try {
         if (var2 != null) {
            this.registerCommand(var1, var2);
         }
      } catch (Exception var4) {
         throw new RuntimeException("Failed to register command", var4);
      }
   }

   @Override
   public void registerSteamGame(String var1, String var2) {
      this.register(var1, "steam://rungameid/" + var2);
   }

   private void registerCommand(String var1, String var2) {
      String var3 = System.getenv("HOME");
      if (var3 == null) {
         throw new RuntimeException("Unable to find user HOME directory");
      }

      String var4 = var3 + "/Library/Application Support/discord";
      if (!this.mkdir(var4)) {
         throw new RuntimeException("Failed to create directory '" + var4 + "'");
      }

      var4 = var4 + "/games";
      if (!this.mkdir(var4)) {
         throw new RuntimeException("Failed to create directory '" + var4 + "'");
      }

      var4 = var4 + "/" + var1 + ".json";

      try (FileWriter var5 = new FileWriter(var4)) {
         var5.write("{\"command\": \"" + var2 + "\"}");
      } catch (Exception var10) {
         throw new RuntimeException("Failed to write fame info into '" + var4 + "'");
      }
   }
}
