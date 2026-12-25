package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;
import net.minecraft.entity.Entity;

public class ll1I1II1Il implements Event {
   private Entity I11llI1Ill;
   private static final int __avt = 23070;

   @Generated
   public ll1I1II1Il(Entity var1) {
      this.I11llI1Ill = var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public Entity lII111IlIl1l1l() {
      if (__avt == 23070) {
         return this.I11llI1Ill;
      } else {
         throw new IllegalStateException();
      }
   }
}
