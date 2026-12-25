package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;

public class EventDirection implements Event {
   private float Il11l1Il11;
   private float lllI1l1111l1IlIIl1I1lI;
   private static final int __avt = 23070;

   @Generated
   public void I1I1lI111lII1(float var1) {
      this.Il11l1Il11 = var1;
   }

   @Generated
   public EventDirection(float var1, float var2) {
      this.Il11l1Il11 = var1;
      this.lllI1l1111l1IlIIl1I1lI = var2;
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + Float.floatToIntBits(this.I1lIlI1lI11I1lIIII());
      return var2 * 59 + Float.floatToIntBits(this.lIl11l1I1lllI1I1l());
   }

   @Generated
   protected boolean II1Il11l111II11IIl(Object var1) {
      return var1 instanceof EventDirection;
   }

   @Generated
   @Override
   public String toString() {
      return "EventDirection(yaw=" + this.I1lIlI1lI11I1lIIII() + ", pitch=" + this.lIl11l1I1lllI1I1l() + ")";
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof EventDirection var2)) {
         return false;
      } else if (!var2.II1Il11l111II11IIl(this)) {
         return false;
      } else {
         return Float.compare(this.I1lIlI1lI11I1lIIII(), var2.I1lIlI1lI11I1lIIII()) != 0
            ? false
            : Float.compare(this.lIl11l1I1lllI1I1l(), var2.lIl11l1I1lllI1I1l()) == 0;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public void lIll1Il1lll111l11l1I1llllI(float var1) {
      this.lllI1l1111l1IlIIl1I1lI = var1;
   }

   @Generated
   public float I1lIlI1lI11I1lIIII() {
      if (__avt == 23070) {
         return this.Il11l1Il11;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public float lIl11l1I1lllI1I1l() {
      if (__avt == 23070) {
         return this.lllI1l1111l1IlIIl1I1lI;
      } else {
         throw new IllegalStateException();
      }
   }
}
