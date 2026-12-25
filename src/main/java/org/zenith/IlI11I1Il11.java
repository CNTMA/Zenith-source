package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;

public class IlI11I1Il11 implements Event {
   private final EntityStatusS2CPacket l1llI1IIIIl1;
   private static final int __avt = 23070;

   @Generated
   public EntityStatusS2CPacket II1I1IIlII() {
      if (__avt == 23070) {
         return this.l1llI1IIIIl1;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public IlI11I1Il11(EntityStatusS2CPacket var1) {
      this.l1llI1IIIIl1 = var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
