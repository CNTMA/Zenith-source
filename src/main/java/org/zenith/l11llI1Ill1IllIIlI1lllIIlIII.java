package org.zenith;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class l11llI1Ill1IllIIlI1lllIIlIII {
   public static final int I1I1lIIII1lI1 = 3;
   private static final int lIIII1llI = 5;
   private static final double IllIII1lllIll11ll = 0.75;
   private static final Gson l1lIIlIIlIl = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   private final File lIIllIlIll = new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "autobuy/prices.json");
   private final Map<String, l11llI1Ill1IllIIlI1lllIIlIII.II1Il11l111II11IIl> IIIIllI1lIlII1l1l111l1II1I1l1 = new ConcurrentHashMap<>();
   private volatile boolean loaded;
   private static final int __avt = __aetherealVaultGate();

   private synchronized void load() {
      if (!this.loaded) {
         this.loaded = true;
         if (this.lIIllIlIll.isFile()) {
            try (BufferedReader var1 = Files.newBufferedReader(this.lIIllIlIll.toPath(), StandardCharsets.UTF_8)) {
               Map var2 = (Map)l1lIIlIIlIl.fromJson(var1, (new TypeToken<LinkedHashMap<String, l11llI1Ill1IllIIlI1lllIIlIII.II1Il11l111II11IIl>>() {
                  private static final int __avt = 0;

                  private static int __aetherealVaultGate() {
                     return 0;
                  }
               }).getType());
               if (var2 != null) {
                  var2.forEach((var1x, var2x) -> {
                     if (lll111ll1I1l11l1.lIllII11I1111llllIl11I(var1x) != null && var2x != null) {
                        this.IIIIllI1lIlII1l1l111l1II1I1l1.put(var1x, var2x);
                     }
                  });
               }
            } catch (Exception var6) {
            }
         }
      }
   }

   public void II1Il11l111II11IIl(lI11l1lIlIlI1l var1, List<l11llI1Ill1IllIIlI1lllIIlIII.l1I1IlllIlI> var2) {
      this.load();
      if (var2.size() < 3) {
         this.IIIIllI1lIlII1l1l111l1II1I1l1.remove(var1.RotationManager());
      } else {
         ArrayList var3 = new ArrayList();
         ArrayList var4 = new ArrayList();
         int var5 = 0;

         for (l11llI1Ill1IllIIlI1lllIIlIII.l1I1IlllIlI var7 : var2) {
            var3.add(var7.IIIlIllllI1IlIll());
            if (var7.l1l111ll1I1111l1l1() >= 0) {
               var4.add(var7.l1l111ll1I1111l1l1());
               if (var7.l1l111ll1I1111l1l1() <= 60) {
                  var5++;
               }
            }
         }

         var4.sort(Integer::compare);
         List var8 = I1lIl1lIIl1l111lllIlIIlIIlI1(var3);
         this.IIIIllI1lIlII1l1l111l1II1I1l1
            .put(
               var1.RotationManager(),
               new l11llI1Ill1IllIIlI1lllIIlIII.II1Il11l111II11IIl(
                  var1.name(),
                  CloudManager(var3),
                  (Long)var8.getFirst(),
                  var2.size(),
                  var5,
                  var4.isEmpty() ? -1 : (Integer)var4.get(var4.size() / 2),
                  System.currentTimeMillis()
               )
            );
      }
   }

   private static List<Long> I1lIl1lIIl1l111lllIlIIlIIlI1(List<Long> var0) {
      ArrayList var1 = new ArrayList(var0);
      var1.sort(Long::compare);
      if (var1.size() >= 3) {
         long var2 = (Long)var1.get(2);
         var1.removeIf(var2x -> var2x.longValue() < var2 * 0.75);
      }

      return var1;
   }

   public int size() {
      if (__avt == 23070) {
         this.load();
         return this.IIIIllI1lIlII1l1l111l1II1I1l1.size();
      } else {
         throw new IllegalStateException();
      }
   }

   public l11llI1Ill1IllIIlI1lllIIlIII.II1Il11l111II11IIl I1llIIl1l11lIIl1IlIIl1(String var1) {
      if (__avt == 23070) {
         this.load();
         return this.IIIIllI1lIlII1l1l111l1II1I1l1.get(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   public synchronized void save() {
      try {
         Files.createDirectories(this.lIIllIlIll.getParentFile().toPath());

         try (BufferedWriter var1 = Files.newBufferedWriter(this.lIIllIlIll.toPath(), StandardCharsets.UTF_8)) {
            l1lIIlIIlIl.toJson(new LinkedHashMap<>(this.IIIIllI1lIlII1l1l111l1II1I1l1), var1);
         }
      } catch (IOException var6) {
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static long CloudManager(List<Long> var0) {
      List var1 = I1lIl1lIIl1l111lllIlIIlIIlI1(var0);
      int var2 = Math.min(5, var1.size());
      return (Long)var1.get(var2 / 2);
   }

   public void remove(String var1) {
      this.load();
      this.IIIIllI1lIlII1l1l111l1II1I1l1.remove(var1);
      this.save();
   }

   public static final class II1Il11l111II11IIl {
      private final String I1llll1lII1I11I;
      private final long IIllll1l1l1Il11ll1I;
      private final long IlIIIlIIll1ll1lI;
      private final int lllI1llIIII1ll1l1IIIIll1;
      private final int l1lII1llll1l11IllI1Il;
      private final int II1II1l1ll11l1III1lIl;
      private final long l1111111lII1II;
      private static final int __avt = 23070;

      public long IIIlIllllI1IlIll() {
         return this.IIllll1l1l1Il11ll1I;
      }

      public int IIIIllII11l1111IIllI1Ill() {
         return this.l1lII1llll1l11IllI1Il;
      }

      public int ll11I111111l111I11lIIl() {
         return this.II1II1l1ll11l1III1lIl;
      }

      public long Il1II11lI11I11IIllI1llI() {
         return this.l1111111lII1II;
      }

      public long lllIlI1II() {
         return this.IlIIIlIIll1ll1lI;
      }

      public int llII1lllIll1l11() {
         return this.lllI1llIIII1ll1l1IIIIll1;
      }

      public II1Il11l111II11IIl(String var1, long var2, long var4, int var6, int var7, int var8, long var9) {
         this.I1llll1lII1I11I = var1;
         this.IIllll1l1l1Il11ll1I = var2;
         this.IlIIIlIIll1ll1lI = var4;
         this.lllI1llIIII1ll1l1IIIIll1 = var6;
         this.l1lII1llll1l11IllI1Il = var7;
         this.II1II1l1ll11l1III1lIl = var8;
         this.l1111111lII1II = var9;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "name=" + this.I1llll1lII1I11I + ", " + "unitPrice=" + this.IIllll1l1l1Il11ll1I + ", " + "minPrice=" + this.IlIIIlIIll1ll1lI + ", " + "samples=" + this.lllI1llIIII1ll1l1IIIIll1 + ", " + "fresh=" + this.l1lII1llll1l11IllI1Il + ", " + "medianAge=" + this.II1II1l1ll11l1III1lIl + ", " + "updated=" + this.l1111111lII1II + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1llll1lII1I11I, this.IIllll1l1l1Il11ll1I, this.IlIIIlIIll1ll1lI, this.lllI1llIIII1ll1l1IIIIll1, this.l1lII1llll1l11IllI1Il, this.II1II1l1ll11l1III1lIl, this.l1111111lII1II);
      }

      public String name() {
         return this.I1llll1lII1I11I;
      }
   }

   public static final class l1I1IlllIlI {
      private final long Il1l1l1111lI;
      private final int l1II1I1ll11;
      private static final int __avt = 23070;

      public int l1l111ll1I1111l1l1() {
         return this.l1II1I1ll11;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "unitPrice=" + this.Il1l1l1111lI + ", " + "ageMinutes=" + this.l1II1I1ll11 + "]";
      }

      public l1I1IlllIlI(long var1, int var3) {
         this.Il1l1l1111lI = var1;
         this.l1II1I1ll11 = var3;
      }

      public long IIIlIllllI1IlIll() {
         return this.Il1l1l1111lI;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Il1l1l1111lI, this.l1II1I1ll11);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
