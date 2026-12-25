package org.zenith;

import com.darkmagician6.eventapi.events.Cancellable;
import com.darkmagician6.eventapi.events.Event;

public abstract class CancellableEvent implements Cancellable, Event {
   private boolean cancelled;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   protected CancellableEvent() {
   }

   public void cancel() {
      this.cancelled = true;
   }

   @Override
   public boolean isCancelled() {
      if (__avt == 23070) {
         return this.cancelled;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void setCancelled(boolean var1) {
      if (__avt == 23070) {
         this.cancelled = var1;
      } else {
         throw new IllegalStateException();
      }
   }
}
