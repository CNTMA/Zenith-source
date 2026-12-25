package org.zenith;

import lombok.Generated;
import net.minecraft.network.packet.Packet;

public class lll111IIIlI1Il1l1Ill1Il1l extends CancellableEvent {
   private final Packet<?> lIl1lIIIll11I1l111IIl1I1I;
   private static final int __avt = 23070;

   @Generated
   public lll111IIIlI1Il1l1Ill1Il1l(Packet<?> var1) {
      this.lIl1lIIIll11I1l111IIl1I1I = var1;
   }

   @Generated
   public Packet<?> lII11l1II11lllI111I1l1I1l1() {
      if (__avt == 23070) {
         return this.lIl1lIIIll11I1l111IIl1I1I;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
