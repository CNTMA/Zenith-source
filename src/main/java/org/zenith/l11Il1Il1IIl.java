package org.zenith;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class l11Il1Il1IIl {
   private final String lIlI11IlI1I1I11II111;
   private final String I1lllI1IlllIl11Ill1lIl1;
   private final String llIl1111llIl1llIIIIIll;
   private final int l11l11II11I;
   private final long lII1I1l1I11111l1llI1;
   private final List<Il1II11Ill1Il11l1llIl11lIIIIl> IIlII1lII1;
   public static final String lIl1IIl11I1Il1llIII1 = "PUBLIC";
   public static final String I11II1Il1IIIl = "FRIENDS";
   public static final String II11IIlIl1ll11IIIIl1I1lIlI = "PRIVATE";
   private static final int __avt = 23070;

   public String userId() {
      return this.lIlI11IlI1I1I11II111;
   }

   public String name() {
      return this.I1lllI1IlllIl11Ill1lIl1;
   }

   public l11Il1Il1IIl(String var1, String var2, String var3, int var4, long var5, List<Il1II11Ill1Il11l1llIl11lIIIIl> var7) {
      Objects.requireNonNull(var1, "userId");
      var3 = var3 != null && !var3.isBlank() ? var3 : "PUBLIC";
      var7 = var7 == null ? List.of() : List.copyOf(var7);
      this.lIlI11IlI1I1I11II111 = var1;
      this.I1lllI1IlllIl11Ill1lIl1 = var2;
      this.llIl1111llIl1llIIIIIll = var3;
      this.l11l11II11I = var4;
      this.lII1I1l1I11111l1llI1 = var5;
      this.IIlII1lII1 = var7;
   }

   public List<Il1II11Ill1Il11l1llIl11lIIIIl> llI1I11I1I1l11Il1I111I1lllIII1() {
      return this.IIlII1lII1;
   }

   public String ll1I1lI1l11ll() {
      return this.llIl1111llIl1llIIIIIll;
   }

   public long Il11lIII1l1lI() {
      return this.lII1I1l1I11111l1llI1;
   }

   public boolean isEmpty() {
      if (__avt == 23070) {
         return this.IIlII1lII1.isEmpty();
      } else {
         throw new IllegalStateException();
      }
   }

   public int version() {
      return this.l11l11II11I;
   }

   public boolean II1Il11l111II11IIl(l11Il1Il1IIl var1) {
      if (var1 == null) {
         return true;
      } else {
         return this.l11l11II11I != var1.l11l11II11I ? this.l11l11II11I > var1.l11l11II11I : this.lII1I1l1I11111l1llI1 > var1.lII1I1l1I11111l1llI1;
      }
   }

   public List<String> l1IllI1lII1111II1III1lllII() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      ArrayList var1 = new ArrayList(this.IIlII1lII1.size());

      for (Il1II11Ill1Il11l1llIl11lIIIIl var3 : this.IIlII1lII1) {
         var1.add(var3.RotationManager());
      }

      return var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
