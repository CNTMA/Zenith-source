package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class HookManager<C> {
   public static final int II1ll1IlllIIIlI1lII1lI1l = -100;
   public static final int I11l1IIIllIIll = 0;
   public static final int Il1llIl1lI1 = 100;
   private static final Logger I11l11111 = LoggerFactory.getLogger("Zenith/Hook");
   private static final long lII1l1I11llIlIlI1I = 1000L;
   private static final Map<String, Long> Ill1lII1l1ll1I1lIl1lIl = new ConcurrentHashMap<>();
   private final String I11ll111IlllIll1I1I1l1llll1;
   private final String lI1III1IIlIl1;
   private final Class<C> IIlIlIll1I1I1l1I;
   private volatile HookManager.II1Il11l111II11IIl<C>[] II11IlllIl1l = Il1Il11I1I1lllIlII1IlI();
   private long lll11Il11IlI1l1I1;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Class<C> l1I1lllll1I1lI11l1I() {
      return this.IIlIlIll1I1I1l1I;
   }

   public synchronized Runnable II1Il11l111II11IIl(int var1, HookManager.l1I1IlllIlI<C> var2) {
      HookManager.II1Il11l111II11IIl var3 = new HookManager.II1Il11l111II11IIl(var1, this.lll11Il11IlI1l1I1++, var2);
      ArrayList var4 = new ArrayList<>(Arrays.asList(this.II11IlllIl1l));
      var4.add(var3);
      var4.sort(
         Comparator.comparingInt(HookManager.II1Il11l111II11IIl::I1II1l1IIl1I1lIIIlIIl1I1III)
            .thenComparingLong(HookManager.II1Il11l111II11IIl::ll111111lI1IllllIll1)
      );
      this.II11IlllIl1l = var4.toArray(new HookManager.II1Il11l111II11IIl[0]);
      return () -> this.II1Il11l111II11IIl(var3);
   }

   HookManager(String var1, Class<C> var2, String var3) {
      this.I11ll111IlllIll1I1I1l1llll1 = var1;
      this.IIlIlIll1I1I1l1I = var2;
      this.lI1III1IIlIl1 = var3;
   }

   public String I111Il11llI1lI() {
      return this.lI1III1IIlIl1;
   }

   private static <C> HookManager.II1Il11l111II11IIl<C>[] Il1Il11I1I1lllIlII1IlI() {
      if (__avt == 23070) {
         return new HookManager.II1Il11l111II11IIl[0];
      } else {
         throw new IllegalStateException();
      }
   }

   private synchronized void II1Il11l111II11IIl(HookManager.II1Il11l111II11IIl<C> var1) {
      ArrayList var2 = new ArrayList<>(Arrays.asList(this.II11IlllIl1l));
      if (var2.remove(var1)) {
         this.II11IlllIl1l = var2.toArray(new HookManager.II1Il11l111II11IIl[0]);
      }
   }

   private void II1Il11l111II11IIl(HookManager.l1I1IlllIlI<C> var1, Throwable var2) {
      String var3 = this.I11ll111IlllIll1I1I1l1llll1 + "|" + var1.getClass().getName();
      long var4 = System.currentTimeMillis();
      Long var6 = Ill1lII1l1ll1I1lIl1lIl.get(var3);
      if (var6 == null || var4 - var6 >= 1000L) {
         Ill1lII1l1ll1I1lIl1lIl.put(var3, var4);
         I11l11111.error("Ошибка в обработчике хука {} ({})", new Object[]{this.I11ll111IlllIll1I1I1l1llll1, var1.getClass().getName(), var2});
      }
   }

   public C l1I1IlllIlI(C var1) {
      for (HookManager.II1Il11l111II11IIl var5 : this.II11IlllIl1l) {
         try {
            var5.IlIl1lIl1lllIl1lIl1111lI1lI111.handle((C)var1);
         } catch (Throwable var7) {
            this.II1Il11l111II11IIl(var5.IlIl1lIl1lllIl1lIl1111lI1lI111, var7);
         }
      }

      return (C)var1;
   }

   public boolean active() {
      return this.II11IlllIl1l.length != 0;
   }

   public String name() {
      if (__avt == 23070) {
         return this.I11ll111IlllIll1I1I1l1llll1;
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl<C> {
      private final int I111l11l1lIlll1lI111llIIl111II;
      private final long lI1llll1;
      private final HookManager.l1I1IlllIlI<C> IlIl1lIl1lllIl1lIl1111lI1lI111;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "priority=" + this.I111l11l1lIlll1lI111llIIl111II + ", " + "order=" + this.lI1llll1 + ", " + "handler=" + this.IlIl1lIl1lllIl1lIl1111lI1lI111 + "]";
      }

      public HookManager.l1I1IlllIlI<C> II1ll11IlIl11() {
         return this.IlIl1lIl1lllIl1lIl1111lI1lI111;
      }

      private II1Il11l111II11IIl(int var1, long var2, HookManager.l1I1IlllIlI<C> var4) {
         this.I111l11l1lIlll1lI111llIIl111II = var1;
         this.lI1llll1 = var2;
         this.IlIl1lIl1lllIl1lIl1111lI1lI111 = var4;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I111l11l1lIlll1lI111llIIl111II, this.lI1llll1, this.IlIl1lIl1lllIl1lIl1111lI1lI111);
      }

      public int I1II1l1IIl1I1lIIIlIIl1I1III() {
         return this.I111l11l1lIlll1lI111llIIl111II;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long ll111111lI1IllllIll1() {
         return this.lI1llll1;
      }
   }

   @FunctionalInterface
   public interface l1I1IlllIlI<C> {
      void handle(C var1);
   }
}
