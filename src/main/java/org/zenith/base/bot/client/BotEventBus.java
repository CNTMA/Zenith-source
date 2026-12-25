package org.zenith.base.bot.client;

import com.darkmagician6.eventapi.EventBus;
import com.darkmagician6.eventapi.events.Event;

public final class BotEventBus {
   private final EventBus bus = new EventBus();
   private static final int __avt = 23070;

   public void register(Object var1, Class<? extends Event> var2) {
      if (__avt == 23070) {
         this.bus.register(var1, var2);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Event call(Event var1) {
      return this.bus.call(var1);
   }

   public void register(Object var1) {
      if (__avt == 23070) {
         this.bus.register(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   public void unregister(Object var1) {
      this.bus.unregister(var1);
   }
}
