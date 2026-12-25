package org.zenith.base.bot.net;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.world.GameMode;

final class BotPlayerListEntry extends PlayerListEntry {
   private static final int __avt = 23070;

   BotPlayerListEntry(GameProfile var1, boolean var2) {
      super(var1, var2);
   }

   void resetBotSession(boolean var1) {
      if (__avt == 23070) {
         super.resetSession(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   void setBotGameMode(GameMode var1) {
      if (__avt == 23070) {
         super.setGameMode(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   void setBotLatency(int var1) {
      super.setLatency(var1);
   }
}
