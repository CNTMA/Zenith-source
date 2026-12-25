package org.zenith;

import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;

public final class KeyEvent implements Event {
   private final int lIlIl1111lI1I11llIl1;
   private final int keyCode;
   private final int modifiers;
   private static final int __avt = 23070;

   public boolean II1Il11l111II11IIl(int var1, boolean var2) {
      return this.keyCode == var1 && this.lIlIl1111lI1I11llIl1 == 1 && var2;
   }

   @Generated
   public KeyEvent(int var1, int var2, int var3) {
      this.lIlIl1111lI1I11llIl1 = var1;
      this.keyCode = var2;
      this.modifiers = var3;
   }

   public boolean l1IIIIl1lII1IlIIIll1(int var1) {
      if (__avt == 23070) {
         return this.II1Il11l111II11IIl(var1, Globals.GC.currentScreen == null);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public int getModifiers() {
      return this.modifiers;
   }

   @Generated
   public int getKeyCode() {
      return this.keyCode;
   }

   public boolean lI1IlIl1I11II111l11l(int var1) {
      if (__avt == 23070) {
         return var1 == this.keyCode;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public int I1IlllII1ll1() {
      return this.lIlIl1111lI1I11llIl1;
   }

   public boolean l1I1IlllIlI(int var1, boolean var2) {
      return this.keyCode == var1 && this.lIlIl1111lI1I11llIl1 == 0 && var2;
   }

   public boolean l11IllI1I11(int var1) {
      return this.l1I1IlllIlI(var1, Globals.GC.currentScreen == null);
   }
}
