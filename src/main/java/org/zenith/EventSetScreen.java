package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;
import net.minecraft.client.gui.screen.Screen;

public class EventSetScreen implements Event {
   private Screen I1Il1l1l1I1I1lIlII1III1lIIl;
   private static final int __avt = 23070;

   @Generated
   public EventSetScreen(Screen var1) {
      this.I1Il1l1l1I1I1lIlII1III1lIIl = var1;
   }

   @Generated
   @Override
   public String toString() {
      return "EventSetScreen(screen=" + this.l111l1IllIlI1l1() + ")";
   }

   @Generated
   protected boolean II1Il11l111II11IIl(Object var1) {
      return var1 instanceof EventSetScreen;
   }

   @Generated
   public void II1Il11l111II11IIl(Screen var1) {
      if (__avt == 23070) {
         this.I1Il1l1l1I1I1lIlII1III1lIIl = var1;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof EventSetScreen var2)) {
         return false;
      } else {
         if (!var2.II1Il11l111II11IIl(this)) {
            return false;
         }

         Screen var3 = this.l111l1IllIlI1l1();
         Screen var4 = var2.l111l1IllIlI1l1();
         return var3 == null ? var4 == null : var3.equals(var4);
      }
   }

   @Generated
   public Screen l111l1IllIlI1l1() {
      if (__avt == 23070) {
         return this.I1Il1l1l1I1I1lIlII1III1lIIl;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      byte var2 = 1;
      Screen var3 = this.l111l1IllIlI1l1();
      return var2 * 59 + (var3 == null ? 43 : var3.hashCode());
   }
}
