package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.Locale;
import java.util.Objects;

public final class Il1II11Ill1Il11l1llIl11lIIIIl {
   private final String lIl1I111II11;
   private final String IlIIII1l1IIIll11IIllI11ll;
   private final int l1l11lIIIllIll1;
   public static final int IIIlIllI1l1Il111IIII = -1;
   private static final int __avt = 23070;

   public String III1Illl11III1II11IlIll1III() {
      return this.IlIIII1l1IIIll11IIllI11ll;
   }

   public static Il1II11Ill1Il11l1llIl11lIIIIl ItemFilter(String var0, String var1) {
      if (__avt == 23070) {
         return new Il1II11Ill1Il11l1llIl11lIIIIl(var0, var1, -1);
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public final String toString() {
      return "Il1II11Ill1Il11l1llIl11lIIIIl[" + "id=" + this.lIl1I111II11 + ", " + "type=" + this.IlIIII1l1IIIll11IIllI11ll + ", " + "argb=" + this.l1l11lIIIllIll1 + "]";
   }

   public Il1II11Ill1Il11l1llIl11lIIIIl(String var1, String var2, int var3) {
      Objects.requireNonNull(var1, "id");
      var2 = var2 != null && !var2.isBlank() ? var2.trim().toUpperCase(Locale.ROOT) : "UNKNOWN";
      this.lIl1I111II11 = var1;
      this.IlIIII1l1IIIll11IIllI11ll = var2;
      this.l1l11lIIIllIll1 = var3;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public int I1lll11l() {
      return this.l1l11lIIIllIll1;
   }

   public String RotationManager() {
      return this.lIl1I111II11;
   }
}
