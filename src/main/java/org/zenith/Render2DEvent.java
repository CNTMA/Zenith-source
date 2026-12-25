package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class Render2DEvent implements Event {
   private final CustomDrawContext III1111l11l1lIIl1I1II;
   private final float tickDelta;
   private static final int __avt = 23070;

   @Generated
   public Render2DEvent(CustomDrawContext var1, float var2) {
      this.III1111l11l1lIIl1I1II = var1;
      this.tickDelta = var2;
   }

   @Generated
   public float getTickDelta() {
      if (__avt == 23070) {
         return this.tickDelta;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public CustomDrawContext l1llII1IIlIlIIlI1() {
      if (__avt == 23070) {
         return this.III1111l11l1lIIl1I1II;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
