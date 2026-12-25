package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;
import org.zenith.base.bot.client.BotClient;
import org.zenith.base.bot.world.BotPlayer;
import org.zenith.base.bot.world.BotWorld;

public class l1Il1I1I1I1I1l1l1llI111I implements Event {
   private final BotClient I1lI11l1I1II;
   private final BotWorld I11II1ll1I1lll1l;
   private final BotPlayer player;
   private static final int __avt = 23070;

   @Generated
   public l1Il1I1I1I1I1l1l1llI111I(BotClient var1, BotWorld var2, BotPlayer var3) {
      this.I1lI11l1I1II = var1;
      this.I11II1ll1I1lll1l = var2;
      this.player = var3;
   }

   @Generated
   public BotPlayer getPlayer() {
      return this.player;
   }

   @Generated
   public BotClient getBot() {
      if (__avt == 23070) {
         return this.I1lI11l1I1II;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public BotWorld getWorld() {
      if (__avt == 23070) {
         return this.I11II1ll1I1lll1l;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
