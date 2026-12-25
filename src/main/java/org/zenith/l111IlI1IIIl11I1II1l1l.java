package org.zenith;

import lombok.Generated;
import net.minecraft.network.packet.Packet;

public final class l111IlI1IIIl11I1II1l1l extends CancellableEvent {
   private final Packet<?> l1IIllIIII1I1lll1lIl1IIIl;
   private static final int __avt = 23070;

   public l111IlI1IIIl11I1II1l1l(Packet<?> var1) {
      this.l1IIllIIII1I1lll1lIl1IIIl = var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public Packet<?> lII11l1II11lllI111I1l1I1l1() {
      if (__avt == 23070) {
         return this.l1IIllIIII1I1lll1lIl1IIIl;
      } else {
         throw new IllegalStateException();
      }
   }
}
