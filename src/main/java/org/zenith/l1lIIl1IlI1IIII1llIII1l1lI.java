package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;
import org.zenith.base.bot.client.BotClient;
import org.zenith.base.bot.world.BotPlayer;
import org.zenith.base.bot.world.BotWorld;

public class l1lIIl1IlI1IIII1llIII1l1lI implements Event {
   private final BotClient llll1l1I1IllIIIlI1Il1I1l;
   private final BotWorld IlI11lIl11l1Il1Il1lll1llll;
   private final BotPlayer player;
   private static final int __avt = 23070;

   @Generated
   public BotClient getBot() {
      if (__avt == 23070) {
         return this.llll1l1I1IllIIIlI1Il1I1l;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public BotWorld getWorld() {
      if (__avt == 23070) {
         return this.IlI11lIl11l1Il1Il1lll1llll;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public l1lIIl1IlI1IIII1llIII1l1lI(BotClient var1, BotWorld var2, BotPlayer var3) {
      this.llll1l1I1IllIIIlI1Il1I1l = var1;
      this.IlI11lIl11l1Il1Il1lll1llll = var2;
      this.player = var3;
   }

   @Generated
   public BotPlayer getPlayer() {
      return this.player;
   }
}
