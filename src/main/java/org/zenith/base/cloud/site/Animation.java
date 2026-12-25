package org.zenith.base.cloud.site;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Animation {
   private static final Logger IlIIl1lll1ll = LoggerFactory.getLogger("Zenith/Site");
   public static final int l11Illl1III11 = 1;
   public static final int lll11lIlI111111Ill1lll1Il = 2;
   public static final int I1l1l1lll1lI1lII = 3;
   public static final int l1IlIllI11l = 4;
   public static final int I1I1lI111l1l1I = 9;
   private static final long lI1lII1lIl1I1I = 1800000L;
   private static final long II11Ill111 = 300000L;
   private static final long lIlIlII111l1llIl1l1 = 60L;
   private static final AtomicBoolean llI11ll1l1I1Il1ll1II1l11l1 = new AtomicBoolean();
   private static final AtomicBoolean IIIll11lIlIIl1l11I1lIIII = new AtomicBoolean();
   private static volatile long Ill1IlII1111l1l1lIIllI1lI;
   private static volatile long l1Il1IIl11ll1l1lI1I1I1I;
   private static volatile List<Animation.II1Il11l111II11IIl> IlIllIlI1l1111IIlllIl11lIIIll = List.of();
   private static volatile String llIl11llIII1IIlI1 = "";
   private static final int __avt = __aetherealVaultGate();

   private static void tick() {
      try {
         long var0 = System.currentTimeMillis();
         String var2 = Ill111IlI11l.l111IlI1l1lII1III1Il();
         if (IIIll11lIlIIl1l11I1lIIII.get() || var2.isEmpty()) {
            return;
         }

         if (!var2.equals(llIl11llIII1IIlI1)) {
            Ill1IlII1111l1l1lIIllI1lI = 0L;
            l1Il1IIl11ll1l1lI1I1I1I = 0L;
         }

         if (Ill1IlII1111l1l1lIIllI1lI != 0L && var0 - Ill1IlII1111l1l1lIIllI1lI < 1800000L) {
            return;
         }

         if (l1Il1IIl11ll1l1lI1I1I1I != 0L && var0 - l1Il1IIl11ll1l1lI1I1I1I < 300000L) {
            return;
         }

         if (!IIIll11lIlIIl1l11I1lIIII.compareAndSet(false, true)) {
            return;
         }

         llIl11llIII1IIlI1 = var2;
         lIIl1IIllI1llll1llIlII().whenComplete((var0x, var1) -> IIIll11lIlIIl1l11I1lIIII.set(false));
      } catch (Throwable var3) {
         IIIll11lIlIIl1l11I1lIIII.set(false);
         IlIIl1lll1ll.debug("Лицензии сайта: {}", var3.toString());
      }
   }

   private static org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2 lIIIlI1III1(int var0) {
      return switch (var0) {
         case 4 -> org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2.II1IIlI11I1IlIllIIIIII111lll1I;
         case 9 -> org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2.llI1l111111I1lll1IIl11lllIIl1;
         default -> org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2.IllI1l1l1(null);
      };
   }

   public static void IllI1l1llIll1lIl11(List var0, boolean var1) {
   }

   public static void lI111l1I1IlI111111ll1IIII1() {
      l1Il1IIl11ll1l1lI1I1I1I = 0L;
      Ill1IlII1111l1l1lIIllI1lI = 0L;
      tick();
   }

   private static CompletableFuture<Void> lIIl1IIllI1llll1llIlII() {
      CompletableFuture var0 = l1IIl11lI.l1I1IlllIlI("/license/get_all_working", new JsonObject()).thenApply(Animation::l1IIl11lI);
      CompletableFuture var1 = l1IIl11lI.l1I1IlllIlI("/user/login_token", new JsonObject())
         .thenApply(var0x -> "admin".equalsIgnoreCase(l1IIl11lI.II1Il11l111II11IIl(var0x, "role", "").trim()))
         .exceptionally(var0x -> false);
      return var0.<Boolean, Void>thenCombine(var1, (var0x, var1x) -> {
         II1Il11l111II11IIl((List<Animation.II1Il11l111II11IIl>)var0x, var1x.booleanValue());
         return (Void)null;
      }).whenComplete((var0x, var1x) -> {
         if (var1x != null) {
            l1Il1IIl11ll1l1lI1I1I1I = System.currentTimeMillis();
            IlIIl1lll1ll.info("Лицензии сайта не пришли: {}", l1IIl11lI.l1lll11l1l(var1x));
         }
      });
   }

   public static void start() {
      if (__avt == 23070) {
         if (llI11ll1l1I1Il1ll1II1l11l1.compareAndSet(false, true)) {
            ScheduledExecutorService var0 = Executors.newSingleThreadScheduledExecutor(var0x -> {
               Thread var1 = new Thread(var0x, "zenith-site-licenses");
               var1.setDaemon(true);
               return var1;
            });
            var0.scheduleWithFixedDelay(Animation::tick, 0L, 60L, TimeUnit.SECONDS);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static int lIll1Il1lll111l11l1I1llllI(int var0) {
      return switch (var0) {
         case 1, 2, 3 -> 1;
         case 4 -> 3;
         default -> 0;
         case 9 -> 2;
      };
   }

   public static List<Animation.II1Il11l111II11IIl> IllI1l1llIll1lIl11() {
      if (__avt == 23070) {
         return IlIllIlI1l1111IIlllIl11lIIIll;
      } else {
         throw new IllegalStateException();
      }
   }

   private static String IIl1IlII1III1IIl1IIl(List<Animation.II1Il11l111II11IIl> var0) {
      if (var0.isEmpty()) {
         return "[]";
      }

      StringBuilder var1 = new StringBuilder("[");

      for (Animation.II1Il11l111II11IIl var3 : var0) {
         if (var1.length() > 1) {
            var1.append(", ");
         }

         var1.append(var3.IIl11IIll1Il1l1llIlll1l1I1I1())
            .append(':')
            .append(var3.name().toLowerCase(Locale.ROOT))
            .append('/')
            .append(var3.l1l1II11lllll())
            .append('range');
      }

      return var1.append(']').toString();
   }

   private static List<Animation.II1Il11l111II11IIl> l1IIl11lI(JsonObject var0) {
      JsonElement var1 = var0 == null ? null : var0.get("current_licenses");
      if (var1 != null && var1.isJsonArray()) {
         JsonArray var2 = var1.getAsJsonArray();
         ArrayList var3 = new ArrayList(var2.size());

         for (JsonElement var5 : var2) {
            if (var5.isJsonObject()) {
               JsonObject var6 = var5.getAsJsonObject();
               int var7 = l1IIl11lI.II1Il11l111II11IIl(var6, "id", 0);
               if (var7 > 0) {
                  var3.add(
                     new Animation.II1Il11l111II11IIl(
                        var7, l1IIl11lI.II1Il11l111II11IIl(var6, "name", ""), Math.max(0, l1IIl11lI.II1Il11l111II11IIl(var6, "days", 0))
                     )
                  );
               }
            }
         }

         return List.copyOf(var3);
      } else {
         return List.of();
      }
   }

   private Animation() {
   }

   private static void II1Il11l111II11IIl(List<Animation.II1Il11l111II11IIl> var0, boolean var1) {
      IlIllIlI1l1111IIlllIl11lIIIll = var0;
      Ill1IlII1111l1l1lIIllI1lI = System.currentTimeMillis();
      l1Il1IIl11ll1l1lI1I1I1I = 0L;
      Animation.II1Il11l111II11IIl var2 = null;

      for (Animation.II1Il11l111II11IIl var4 : var0) {
         int var5 = lIll1Il1lll111l11l1I1llllI(var4.IIl11IIll1Il1l1llIlll1l1I1I1());
         if (var5 > 0
            && (
               var2 == null
                  || var5 > lIll1Il1lll111l11l1I1llllI(var2.IIl11IIll1Il1l1llIlll1l1I1I1())
                  || var5 == lIll1Il1lll111l11l1I1llllI(var2.IIl11IIll1Il1l1llIlll1l1I1I1()) && var4.l1l1II11lllll() > var2.l1l1II11lllll()
            )) {
            var2 = var4;
         }
      }

      org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2 var7 = var2 == null ? null : lIIIlI1III1(var2.IIl11IIll1Il1l1llIlll1l1I1I1());
      long var8 = var2 == null ? -1L : var2.l1l1II11lllll();
      org.zenith.II1Il11l111II11IIl var6 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
      if (var6 != null && var6.lI11II1lI11llI1I1lIIl() != null) {
         var6.lI11II1lI11llI1I1lIIl().II1Il11l111II11IIl(var7, var8, var1);
      }

      IlIIl1lll1ll.info(
         "Лицензии сайта: {} → {}{}",
         new Object[]{IIl1IlII1III1IIl1IIl(var0), var7 == null ? "нет лицензии этой сборки" : var7.getName(), var1 ? " (админ)" : ""}
      );
   }

   public static final class II1Il11l111II11IIl {
      private final int I1lI11I1lIIIllIIl1l1;
      private final String l1l1l11lIII11IIlIIlIllllll;
      private final int l1l11l111IIl11lI1I1111lII1;
      private static final int __avt = 23070;

      public II1Il11l111II11IIl(int var1, String var2, int var3) {
         this.I1lI11I1lIIIllIIl1l1 = var1;
         this.l1l1l11lIII11IIlIIlIllllll = var2;
         this.l1l11l111IIl11lI1I1111lII1 = var3;
      }

      public int l1l1II11lllll() {
         return this.l1l11l111IIl11lI1I1111lII1;
      }

      public String name() {
         return this.l1l1l11lIII11IIlIIlIllllll;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1lI11I1lIIIllIIl1l1, this.l1l1l11lIII11IIlIIlIllllll, this.l1l11l111IIl11lI1I1111lII1);
      }

      public int IIl11IIll1Il1l1llIlll1l1I1I1() {
         return this.I1lI11I1lIIIllIIl1l1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "id=" + this.I1lI11I1lIIIllIIl1l1 + ", " + "name=" + this.l1l1l11lIII11IIlIIlIllllll + ", " + "days=" + this.l1l11l111IIl11lI1I1111lII1 + "]";
      }
   }
}
