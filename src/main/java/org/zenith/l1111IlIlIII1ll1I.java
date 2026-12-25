package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;
import org.zenith.base.bot.client.BotClient;
import org.zenith.base.bot.world.BotPlayer;
import org.zenith.base.bot.world.BotWorld;

public class l1111IlIlIII1ll1I implements Event {
   private final BotClient I1l1ll1I111IIl1lIl;
   private final BotWorld I1lIII1111II1I1lIIII111;
   private final BotPlayer player;
   private static final int __avt = 23070;

   @Generated
   public l1111IlIlIII1ll1I(BotClient var1, BotWorld var2, BotPlayer var3) {
      this.I1l1ll1I111IIl1lIl = var1;
      this.I1lIII1111II1I1lIIII111 = var2;
      this.player = var3;
   }

   public BotWorld gBtett() {
      return null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public BotClient getBot() {
      if (__avt == 23070) {
         return this.I1l1ll1I111IIl1lIl;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public BotPlayer getPlayer() {
      return this.player;
   }

   @Generated
   public BotWorld getWorld() {
      if (__avt == 23070) {
         return this.I1lIII1111II1I1lIIII111;
      } else {
         throw new IllegalStateException();
      }
   }
}
