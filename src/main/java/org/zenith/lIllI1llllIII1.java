package org.zenith;

import lombok.Generated;
import net.minecraft.network.packet.Packet;

public class lIllI1llllIII1 extends CancellableEvent {
   private Packet<?> llI1Il11;
   private static final int __avt = 23070;

   @Generated
   public void II1Il11l111II11IIl(Packet<?> var1) {
      if (__avt == 23070) {
         this.llI1Il11 = var1;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public Packet<?> lII11l1II11lllI111I1l1I1l1() {
      if (__avt == 23070) {
         return this.llI1Il11;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public lIllI1llllIII1(Packet<?> var1) {
      this.llI1Il11 = var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
