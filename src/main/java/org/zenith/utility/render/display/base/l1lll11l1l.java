package org.zenith.utility.render.display.base;

import lombok.Generated;
import net.minecraft.util.Identifier;

public class l1lll11l1l {
   private final Identifier RQ;
   private static final int __avt = 23070;

   @Generated
   public Identifier l1111l1lIIlIllIllII1l() {
      if (__avt == 23070) {
         return this.RQ;
      } else {
         throw new IllegalStateException();
      }
   }

   public l1lll11l1l(String var1) {
      if (var1.contains(":")) {
         this.RQ = Identifier.of(var1);
      } else if (var1.contains("/")) {
         this.RQ = org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl(var1);
      } else {
         this.RQ = org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("icons/category/" + var1);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
