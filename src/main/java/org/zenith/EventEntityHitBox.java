package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;
import net.minecraft.entity.Entity;

public class EventEntityHitBox implements Event {
   private Entity I11llI1Ill;
   private float size;
   private static final int __avt = 23070;

   @Generated
   public Entity lII111IlIl1l1l() {
      if (__avt == 23070) {
         return this.I11llI1Ill;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public void lIIIlI1III1(float var1) {
      this.size = var1;
   }

   @Generated
   public void II1Il11l111II11IIl(Entity var1) {
      this.I11llI1Ill = var1;
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + Float.floatToIntBits(this.getSize());
      Entity var3 = this.lII111IlIl1l1l();
      return var2 * 59 + (var3 == null ? 43 : var3.hashCode());
   }

   @Generated
   protected boolean II1Il11l111II11IIl(Object var1) {
      return var1 instanceof EventEntityHitBox;
   }

   @Generated
   public float getSize() {
      if (__avt == 23070) {
         return this.size;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   @Override
   public String toString() {
      return "EventEntityHitBox(entity=" + this.lII111IlIl1l1l() + ", size=" + this.getSize() + ")";
   }

   @Generated
   public EventEntityHitBox(Entity var1, float var2) {
      this.I11llI1Ill = var1;
      this.size = var2;
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof EventEntityHitBox var2)) {
         return false;
      } else {
         if (!var2.II1Il11l111II11IIl(this)) {
            return false;
         }

         if (Float.compare(this.getSize(), var2.getSize()) != 0) {
            return false;
         }

         Entity var3 = this.lII111IlIl1l1l();
         Entity var4 = var2.lII111IlIl1l1l();
         return var3 == null ? var4 == null : var3.equals(var4);
      }
   }
}
