package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;

public class ll1l11l11l1llI1 implements Event {
   private final Module module;
   private final boolean enabled;
   private static final int __avt = 23070;

   @Generated
   public ll1l11l11l1llI1(Module var1, boolean var2) {
      this.module = var1;
      this.enabled = var2;
   }

   @Generated
   public boolean isEnabled() {
      if (__avt == 23070) {
         return this.enabled;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public Module getModule() {
      if (__avt == 23070) {
         return this.module;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
