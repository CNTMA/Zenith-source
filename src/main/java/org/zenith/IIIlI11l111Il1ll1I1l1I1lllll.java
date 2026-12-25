package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import com.darkmagician6.eventapi.events.Typed;

public abstract class IIIlI11l111Il1ll1I1l1I1lllll implements Event, Typed {
   private final byte type;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   protected IIIlI11l111Il1ll1I1l1I1lllll(byte var1) {
      this.type = var1;
   }

   @Override
   public byte getType() {
      if (__avt == 23070) {
         return this.type;
      } else {
         throw new IllegalStateException();
      }
   }
}
