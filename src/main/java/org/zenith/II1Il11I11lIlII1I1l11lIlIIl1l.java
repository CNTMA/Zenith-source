package org.zenith;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class II1Il11I11lIlII1I1l11lIlIIl1l {
   private static final int lIII11lI1lI111I = 200;
   private static final int I11I1II1llI1l = 100;
   private static final int l1lIIII1IIIIl1lI1I1II1l1l11II1 = 4096;
   private volatile II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl llllII11IllIIl1IIllIIl1I = II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.I1ll111l11l1I1;
   private volatile String lastError = "";
   private volatile String I111llIIlIllI11I1IlI1111IIl = "";
   private volatile int Il1IIlI11I;
   private final Map<Long, I1lIl1lIIl1l111lllIlIIlIIlI1> III11llI111I = new ConcurrentHashMap<>();
   private final Map<Long, I1lIl1lIIl1l111lllIlIIlIIlI1> l1llIlllIl11 = new ConcurrentHashMap<>();
   private final ArrayDeque<I111IIll11l.l1I1IlllIlI> l111l11I1II1IIlllI1Il1 = new ArrayDeque<>();
   private final Map<String, I111IIll11l.Ill111IlI11l> ll1I11ll1I111lI = new LinkedHashMap<>();
   private final Set<String> llIlI111II1lI = new HashSet<>();
   private final Map<String, List<I111IIll11l.IllI1l1l1>> I1IlIIlIIllI1l1IlI111lI1IlII = new ConcurrentHashMap<>();
   private final Map<Long, String> IIlllllIllIIllIlll1l1l1l1 = new ConcurrentHashMap<>();
   private final Map<String, Long> Il11I111Il11llIII = new ConcurrentHashMap<>();
   private final Map<String, Long> Il11IlIII1I1I1Il = new ConcurrentHashMap<>();
   private static final int __avt = 23070;

   void Ill111IlI11l(List<I111IIll11l.l1I1IlllIlI> var1) {
      if (!var1.isEmpty()) {
         ArrayList var2 = new ArrayList(var1.size() + this.l111l11I1II1IIlllI1Il1.size());
         HashSet var3 = new HashSet();
         HashSet var4 = new HashSet();

         for (I111IIll11l.l1I1IlllIlI var6 : var1) {
            II1Il11l111II11IIl(var2, var3, var4, var6);
         }

         for (I111IIll11l.l1I1IlllIlI var9 : this.l111l11I1II1IIlllI1Il1) {
            II1Il11l111II11IIl(var2, var3, var4, var9);
         }

         var2.sort(Comparator.comparingLong(I111IIll11l.l1I1IlllIlI::time).thenComparingLong(I111IIll11l.l1I1IlllIlI::lIllIIIll11llIlll1ll1l));
         this.l111l11I1II1IIlllI1Il1.clear();

         for (I111IIll11l.l1I1IlllIlI var10 : var2.subList(Math.max(0, var2.size() - 200), var2.size())) {
            this.l111l11I1II1IIlllI1Il1.addLast(var10);
         }
      }
   }

   void IIlIlll11I1III1IIlIl111111ll(long var1) {
      this.l111l11I1II1IIlllI1Il1.removeIf(var2 -> var2.lIllIIIll11llIlll1ll1l() == var1);
   }

   public I1lIl1lIIl1l111lllIlIIlIIlI1 CloudManager(long var1) {
      return this.III11llI111I.get(var1);
   }

   public int l1II111lII11lIlIllI11Illl() {
      return this.llIlI111II1lI.size();
   }

   public Collection<I1lIl1lIIl1l111lllIlIIlIIlI1> l1Ill111l1ll1IlllIl11() {
      return this.l1llIlllIl11.values();
   }

   public ArrayDeque<I111IIll11l.l1I1IlllIlI> l1II1IIlII1I11lIll1lll() {
      return this.l111l11I1II1IIlllI1Il1;
   }

   public long uidOf(String var1) {
      if (var1 == null) {
         return 0L;
      }

      Long var2 = this.Il11IlIII1I1I1Il.get(var1.toLowerCase(Locale.ROOT));
      return var2 == null ? 0L : var2;
   }

   public String lIll1l1lllIlIlIl1I() {
      return this.lastError;
   }

   I1lIl1lIIl1l111lllIlIIlIIlI1 l1lll11l1l(I111IIll11l.Ill111IlI11l var1) {
      this.Il11IlIII1I1I1Il.put(var1.username().toLowerCase(Locale.ROOT), var1.uid());
      I1lIl1lIIl1l111lllIlIIlIIlI1 var2 = this.III11llI111I.get(var1.uid());
      if (var2 != null
         && var2.CosmeticsCatalog().equalsIgnoreCase(var1.CosmeticsCatalog())
         && var2.username().equalsIgnoreCase(var1.username())) {
         return var2;
      }

      I1lIl1lIIl1l111lllIlIIlIIlI1 var3 = new I1lIl1lIIl1l111lllIlIIlIIlI1(var1.uid(), var1.username(), var1.CosmeticsCatalog());
      this.III11llI111I.put(var1.uid(), var3);
      return var3;
   }

   void lllI1l1lllIl1l1(String var1) {
      this.I111llIIlIllI11I1IlI1111IIl = var1 == null ? "" : var1;
   }

   public boolean lllIlIlI1lI1111l() {
      return !this.ll1I11ll1I111lI.isEmpty();
   }

   void I1l11IIlIIIll1l1lI1II(List<I111IIll11l.l1IIl11lI> var1) {
      this.llIlI111II1lI.clear();

      for (I111IIll11l.l1IIl11lI var3 : var1) {
         if (!var3.l1lI1l1()) {
            this.llIlI111II1lI.add(var3.username().toLowerCase(Locale.ROOT));
         }
      }
   }

   I1lIl1lIIl1l111lllIlIIlIIlI1 II1Il11l111II11IIl(long var1, String var3, String var4) {
      I1lIl1lIIl1l111lllIlIIlIIlI1 var5 = this.l1llIlllIl11.get(var1);
      if (var5 != null && var5.CosmeticsCatalog().equalsIgnoreCase(var4) && var5.username().equalsIgnoreCase(var3)) {
         return var5;
      }

      I1lIl1lIIl1l111lllIlIIlIIlI1 var6 = new I1lIl1lIIl1l111lllIlIIlIIlI1(var1, var3, var4);
      this.l1llIlllIl11.put(var1, var6);
      return var6;
   }

   public int BcTestNerv2RotationConfig() {
      return this.Il1IIlI11I;
   }

   private static void IllIl1Illl1Il(String var0) {
   }

   boolean lIIl11l111lIIl1ll(I111IIll11l.Ill111IlI11l var1) {
      String var2 = var1.username().toLowerCase(Locale.ROOT);
      return !this.ll1I11ll1I111lI.containsKey(var2) && this.ll1I11ll1I111lI.size() >= 100 ? false : this.ll1I11ll1I111lI.put(var2, var1) == null;
   }

   public I1lIl1lIIl1l111lllIlIIlIIlI1 lllIlIIIII1l(String var1) {
      if (var1 != null && !this.III11llI111I.isEmpty()) {
         for (I1lIl1lIIl1l111lllIlIIlIIlI1 var3 : this.III11llI111I.values()) {
            if (var3.username().equalsIgnoreCase(var1)) {
               return var3;
            }
         }

         for (I1lIl1lIIl1l111lllIlIIlIIlI1 var5 : this.III11llI111I.values()) {
            if (var5.CosmeticsCatalog().equalsIgnoreCase(var1)) {
               return var5;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static void II1Il11l111II11IIl(List<I111IIll11l.l1I1IlllIlI> var0, Set<Long> var1, Set<String> var2, I111IIll11l.l1I1IlllIlI var3) {
      if (var3.lIllIIIll11llIlll1ll1l() <= 0L || var1.add(var3.lIllIIIll11llIlll1ll1l())) {
         if (var2.add(IllI1l1l1(var3))) {
            var0.add(var3);
         }
      }
   }

   public List<I111IIll11l.IllI1l1l1> I1IIIlll11l1llIl1ll(String var1) {
      return var1 != null && !this.I1IlIIlIIllI1l1IlI111lI1IlII.isEmpty()
         ? this.I1IlIIlIIllI1l1IlI111lI1IlII.getOrDefault(var1.toLowerCase(Locale.ROOT), List.of())
         : List.of();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Collection<I111IIll11l.Ill111IlI11l> I1l1II1IIl111IIlI1ll1l111II() {
      return this.ll1I11ll1I111lI.values();
   }

   void I1lIII1I1l1I() {
      this.III11llI111I.clear();
      this.l1llIlllIl11.clear();
      this.I1IlIIlIIllI1l1IlI111lI1IlII.clear();
      this.IIlllllIllIIllIlll1l1l1l1.clear();
      this.Il11I111Il11llIII.clear();
      this.Il1IIlI11I = 0;
   }

   public List<I111IIll11l.l1I1IlllIlI> llIll1lI1llIIIlIII1I() {
      return new ArrayList<>(this.l111l11I1II1IIlllI1Il1);
   }

   public boolean RenderScreenEvent() {
      return this.llllII11IllIIl1IIllIIl1I == II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.IlI1lI1llIlIIlI1l1l1I1I1III1;
   }

   public int l1111l1llIlllllllIllI1I() {
      return this.III11llI111I.size();
   }

   public I1lIl1lIIl1l111lllIlIIlIIlI1 I1lIl1lIIl1l111lllIlIIlIIlI1(long var1) {
      I1lIl1lIIl1l111lllIlIIlIIlI1 var3 = this.III11llI111I.get(var1);
      return var3 != null ? var3 : this.l1llIlllIl11.get(var1);
   }

   void I1l1I11I1111l11IIl1II() {
      this.III11llI111I.clear();
   }

   void I1lIIII1III1lIlIl1l(int var1) {
      this.Il1IIlI11I = var1;
   }

   I1lIl1lIIl1l111lllIlIIlIIlI1 I111IIll11l(long var1) {
      return this.III11llI111I.remove(var1);
   }

   void II1Il11l111II11IIl(long var1, String var3, List<I111IIll11l.IllI1l1l1> var4) {
      if (var3 != null && !var3.isBlank()) {
         String var5 = var3.toLowerCase(Locale.ROOT);
         String var6 = this.IIlllllIllIIllIlll1l1l1l1.put(var1, var5);
         if (var6 != null && !var6.equals(var5) && this.Il11I111Il11llIII.remove(var6, var1)) {
            this.I1IlIIlIIllI1l1IlI111lI1IlII.remove(var6);
         }

         if (this.I1IlIIlIIllI1l1IlI111lI1IlII.containsKey(var5) || this.I1IlIIlIIllI1l1IlI111lI1IlII.size() < 4096) {
            this.Il11I111Il11llIII.put(var5, var1);
            this.I1IlIIlIIllI1l1IlI111lI1IlII.put(var5, var4);
         }
      }
   }

   void lllllll1II111IlII1(String var1) {
      this.lastError = var1 == null ? "" : var1;
   }

   private static String IllI1l1l1(I111IIll11l.l1I1IlllIlI var0) {
      return var0.uid() + "@" + var0.time() + "@" + var0.text();
   }

   public II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl IllIl1Illl1Il() {
      if (__avt == 23070) {
         return this.llllII11IllIIl1IIllIIl1I;
      } else {
         throw new IllegalStateException();
      }
   }

   public Collection<I1lIl1lIIl1l111lllIlIIlIIlI1> l111lIIIIIll11lI1l1lI1llIII() {
      return this.III11llI111I.values();
   }

   public boolean I1I1lI1Illl1I1Il(String var1) {
      return var1 != null && this.llIlI111II1lI.contains(var1.toLowerCase(Locale.ROOT));
   }

   public String note() {
      return this.I111llIIlIllI11I1IlI1111IIl;
   }

   void l1I1IlllIlI(I111IIll11l.l1I1IlllIlI var1) {
      if (this.l111l11I1II1IIlllI1Il1.size() >= 200) {
         this.l111l11I1II1IIlllI1Il1.pollFirst();
      }

      this.l111l11I1II1IIlllI1Il1.addLast(var1);
   }

   void II1Il11l111II11IIl(Set<Long> var1) {
      this.l1llIlllIl11.keySet().retainAll(var1);
   }

   void lI1ll11IlIl1II1lIlll1I(String var1) {
      this.ll1I11ll1I111lI.remove(var1.toLowerCase(Locale.ROOT));
   }

   void l1I1IlllIlI(II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl var1) {
      if (__avt == 23070) {
         this.llllII11IllIIl1IIllIIl1I = var1;
      } else {
         throw new IllegalStateException();
      }
   }

   public enum II1Il11l111II11IIl {
      I1ll111l11l1I1("gui.cloud.state.offline"),
      lIIll1l1IlIlII1Il("gui.cloud.state.connecting"),
      IlI1lI1llIlIIlI1l1l1I1I1III1("gui.cloud.state.online"),
      IIlllIlIIlIIIlllll1llII1III11I("gui.cloud.state.failed");

      private final String I11lII11lI11I1I1IIIl;
      private static final int __avt = __aetherealVaultGate();

      public String label() {
         return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(this.I11lII11lI11I1I1IIIl);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      II1Il11l111II11IIl(String var3) {
         this.I11lII11lI11I1I1IIIl = var3;
      }
   }
}
