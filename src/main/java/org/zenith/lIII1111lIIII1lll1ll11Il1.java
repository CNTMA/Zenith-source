package org.zenith;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public final class lIII1111lIIII1lll1ll11Il1 {
   private static final int __avt = 23070;

   public static Collection<I1I1lI1Illl1I1Il> ll1I11ll1l11l11IlI1l1I() {
      if (__avt == 23070) {
         I1lIl1II11ll111l1lI1Il var0 = l1IlI1lIlI11I1I1I();
         return var0 == null ? List.of() : var0.lIlII1II11II().all().stream().filter(var0x -> lIll1l1lllIlIlIl1I(var0x.RotationManager())).toList();
      } else {
         throw new IllegalStateException();
      }
   }

   public static Optional<I1I1lI1Illl1I1Il> llllII11l1111IlI1l(String var0) {
      I1lIl1II11ll111l1lI1Il var1 = l1IlI1lIlI11I1I1I();
      return var1 != null && lIll1l1lllIlIlIl1I(var0) ? var1.lIlII1II11II().lIllI1llllIII1(var0) : Optional.empty();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static boolean lIll1l1lllIlIlIl1I(String var0) {
      return var0 != null && !var0.isBlank();
   }

   public static List<String> lIl1111Il1I1lIl1IIIIl1IlIIII() {
      if (__avt == 23070) {
         I1lIl1II11ll111l1lI1Il var0 = l1IlI1lIlI11I1I1I();
         return var0 == null
            ? List.of()
            : var0.lIlII1II11II().l1IllI1lII1111II1III1lllII().stream().filter(lIII1111lIIII1lll1ll11Il1::lIll1l1lllIlIlIl1I).toList();
      } else {
         throw new IllegalStateException();
      }
   }

   private lIII1111lIIII1lll1ll11Il1() {
   }

   public static boolean II1Il11l111II11IIl(UUID var0, String var1, int var2) {
      I1lIl1II11ll111l1lI1Il var3 = l1IlI1lIlI11I1I1I();
      return var3 != null && var3.II1Il11l111II11IIl(var0, var1, var2, I1lIl1II11ll111l1lI1Il.IllI1l1l1.I1l1l1I1l11Il11IlI1);
   }

   private static I1lIl1II11ll111l1lI1Il l1IlI1lIlI11I1I1I() {
      II1Il11l111II11IIl var0 = II1Il11l111II11IIl.l1I1IlllIlI();
      return var0 == null ? null : var0.I1l11IIlIIIll1l1lI1II();
   }

   public static boolean IllIl1Illl1Il(String var0) {
      I1lIl1II11ll111l1lI1Il var1 = l1IlI1lIlI11I1I1I();
      return var1 != null && var1.lIlII1II11II().lIllI1llllIII1(var0).isPresent();
   }

   public static boolean I1lllIIlIlll(String var0) {
      I1lIl1II11ll111l1lI1Il var1 = l1IlI1lIlI11I1I1I();
      return var1 != null && lIll1l1lllIlIlIl1I(var0) && var1.I1lllIIlIlll(var0);
   }

   public static boolean I1I1lI111lII1(UUID var0) {
      I1lIl1II11ll111l1lI1Il var1 = l1IlI1lIlI11I1I1I();
      return var1 != null && var1.I1I1lI111lII1(var0);
   }

   public static void I1l11IIlIIIll1l1lI1II(UUID var0) {
      I1lIl1II11ll111l1lI1Il var1 = l1IlI1lIlI11I1I1I();
      if (var1 != null) {
         var1.I1l11IIlIIIll1l1lI1II(var0);
      }
   }
}
