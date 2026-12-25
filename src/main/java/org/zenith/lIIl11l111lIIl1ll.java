package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import java.util.UUID;

public final class lIIl11l111lIIl1ll {
   private final String KeyEvent;
   private final UUID I111lIlIIll1III1IIII1;
   private final Path IllIl11l111Il11IlI1Il;
   private final String lllll1l1IlIIIIIIIlIlII11;
   private static final int __avt = 23070;

   @Override
   public final String toString() {
      return "lIIl11l111lIIl1ll[" + "name=" + this.KeyEvent + ", " + "uuid=" + this.I111lIlIIll1III1IIII1 + ", " + "path=" + this.IllIl11l111Il11IlI1Il + ", " + "credential=" + this.lllll1l1IlIIIIIIIlIlII11 + "]";
   }

   public String name() {
      return this.KeyEvent;
   }

   public Path IllIIlIlllIIIIl1lIIl() {
      return this.IllIl11l111Il11IlI1Il;
   }

   public UUID uuid() {
      return this.I111lIlIIll1III1IIII1;
   }

   public String l1111IlIlIII1ll1I() {
      if (__avt == 23070) {
         return this.KeyEvent;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public lIIl11l111lIIl1ll(String var1, UUID var2, Path var3, String var4) {
      this.KeyEvent = var1;
      this.I111lIlIIll1III1IIII1 = var2;
      this.IllIl11l111Il11IlI1Il = var3;
      this.lllll1l1IlIIIIIIIlIlII11 = var4;
   }

   public String l1lIIl1IlI1IIII1llIII1l1lI() {
      return this.lllll1l1IlIIIIIIIlIlII11;
   }
}
