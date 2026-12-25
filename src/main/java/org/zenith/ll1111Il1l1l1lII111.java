package org.zenith;

import java.util.List;
import lombok.Generated;

public enum ll1111Il1l1l1lII111 {
   vZ(0),
   wa(1),
   wb(2),
   wc(3),
   wd(4),
   we(5),
   wf(6);

   private final int wg;
   private static final int __avt = __aetherealVaultGate();

   public static List II11llI1lllIII11llIIllIIIIl(String var0, I1lIl1lIIl1l111lllIlIIlIIlI1 var1) {
      return null;
   }

   public static ll1111Il1l1l1lII111 llIl1I1l1Il1IlIlI(int var0) {
      for (ll1111Il1l1l1lII111 var4 : values()) {
         if (var4.II11llI1lllIII11llIIllIIIIl() == var0) {
            return var4;
         }
      }

      return vZ;
   }

   @Generated
   ll1111Il1l1l1lII111(int var3) {
      this.wg = var3;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public int II11llI1lllIII11llIIllIIIIl() {
      return this.wg;
   }
}
