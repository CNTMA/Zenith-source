package org.zenith;

import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
public final class IIIll1lIIllllIl11I1lllI1I1l {
   private static final int[] Ha = new int[]{58, 92, 113, 158, 196};
   private static final long Hb = 1200L;
   private static final int Hc = 40000;
   private static final long[] Hd = new long[Ha.length];
   private static final boolean[] He = new boolean[Ha.length];
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
   public static void TokenRotationConfig(int var0) {
      if (__avt == 23070) {
         int var1 = indexOf(var0);
         if (var1 >= 0) {
            Hd[var1] = IllI1I1IIIllllI.llll1lIl1I1lI1ll();
            He[var1] = true;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int indexOf(int var0) {
      for (int var1 = 0; var1 < Ha.length; var1++) {
         if (Ha[var1] == var0) {
            return var1;
         }
      }

      return -1;
   }

   private IIIll1lIIllllIl11I1lllI1I1l() {
   }

   @Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
   public static void II1lII1lI11I() {
      if (__avt == 23070) {
         long var0 = IllI1I1IIIllllI.llll1lIl1I1lI1ll();

         for (int var2 = 0; var2 < Ha.length; var2++) {
            if (He[var2] && var0 - Hd[var2] > 1200L) {
               llIIII1Il1IIIIlI111ll1lIIlll.IllIl1lIll1llll11(40000);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
