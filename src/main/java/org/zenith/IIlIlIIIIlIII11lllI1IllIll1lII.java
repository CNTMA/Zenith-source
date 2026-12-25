package org.zenith;

import net.minecraft.util.Identifier;

public class IIlIlIIIIlIII11lllI1IllIll1lII {
   final Identifier RJ;
   private static final int __avt = 23070;

   public Identifier I1l1ll1II11llIlI1ll1lIl() {
      if (__avt == 23070) {
         return this.RJ;
      } else {
         throw new IllegalStateException();
      }
   }

   public IIlIlIIIIlIII11lllI1IllIll1lII(Identifier var1) {
      this.RJ = Identifier.of(var1.getNamespace(), var1.getPath());
   }

   String IllI1I1IIIllllI(String var1) {
      if (__avt == 23070) {
         if (Identifier.isPathValid(var1)) {
            return var1;
         }

         StringBuilder var2 = new StringBuilder();

         for (char var6 : var1.toLowerCase().toCharArray()) {
            if (Identifier.isPathCharacterValid(var6)) {
               var2.append(var6);
            }
         }

         return var2.toString();
      } else {
         throw new IllegalStateException();
      }
   }

   public IIlIlIIIIlIII11lllI1IllIll1lII(String var1) {
      this.RJ = II1Il11l111II11IIl.II1Il11l111II11IIl(this.IllI1I1IIIllllI(var1));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
