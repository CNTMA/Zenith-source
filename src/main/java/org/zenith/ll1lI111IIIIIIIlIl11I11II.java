package org.zenith;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public final class ll1lI111IIIIIIIlIl11I11II {
   private static final Gson IIIll1lIl1I = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   private final File I1l1Il1IlI1ll11111I1IllI = new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "autobuy/items.json");
   private final File l1lIIII1lIIIll11lII1I1I = new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "autobuy/sellers.json");
   private final File l111IIIII11111II1lll1IllI1I = new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "autobuy/configs");
   private final Map<String, ll1lI111IIIIIIIlIl11I11II.l1I1IlllIlI> l11IlII1IIIlIl11IIII1ll1ll1 = new LinkedHashMap<>();
   private final Map<String, String> I11IlI1I11II1l1I = new TreeMap<>();
   private boolean loaded;
   private static final int __avt = __aetherealVaultGate();

   private void load() {
      if (!this.loaded) {
         this.loaded = true;
         if (this.I1l1Il1IlI1ll11111I1IllI.isFile()) {
            try (BufferedReader var1 = Files.newBufferedReader(this.I1l1Il1IlI1ll11111I1IllI.toPath(), StandardCharsets.UTF_8)) {
               Map var2 = (Map)IIIll1lIl1I.fromJson(var1, (new TypeToken<LinkedHashMap<String, ll1lI111IIIIIIIlIl11I11II.l1I1IlllIlI>>() {
                  private static final int __avt = 0;

                  private static int __aetherealVaultGate() {
                     return 0;
                  }
               }).getType());
               if (var2 != null) {
                  this.l11IlII1IIIlIl11IIII1ll1ll1.putAll(var2);
               }
            } catch (Exception var9) {
            }
         }

         if (this.l1lIIII1lIIIll11lII1I1I.isFile()) {
            try (BufferedReader var10 = Files.newBufferedReader(this.l1lIIII1lIIIll11lII1I1I.toPath(), StandardCharsets.UTF_8)) {
               List var11 = (List)IIIll1lIl1I.fromJson(var10, (new TypeToken<List<String>>() {
                  private static final int __avt = 0;

                  private static int __aetherealVaultGate() {
                     return 0;
                  }
               }).getType());
               if (var11 != null) {
                  var11.forEach(var1x -> this.I11IlI1I11II1l1I.put(var1x.toLowerCase(Locale.ROOT), var1x));
               }
            } catch (Exception var7) {
            }
         }
      }
   }

   public synchronized void l11l1IIlIlIl1l1llIl1Illl1(String var1) {
      this.load();
      String var2 = var1 == null ? "" : var1.trim();
      if (!var2.isEmpty()) {
         this.I11IlI1I11II1l1I.put(var2.toLowerCase(Locale.ROOT), var2);
         this.l11lI1ll1IIl();
      }
   }

   public synchronized void save() {
      try {
         Files.createDirectories(this.I1l1Il1IlI1ll11111I1IllI.getParentFile().toPath());

         try (BufferedWriter var1 = Files.newBufferedWriter(this.I1l1Il1IlI1ll11111I1IllI.toPath(), StandardCharsets.UTF_8)) {
            IIIll1lIl1I.toJson(this.l11IlII1IIIlIl11IIII1ll1ll1, var1);
         }
      } catch (IOException var6) {
      }
   }

   public synchronized boolean I1Il1IlIl1llIlIl1Il1l1IlllI() {
      this.load();
      return !this.I11IlI1I11II1l1I.isEmpty();
   }

   public synchronized boolean ll1lIlI11I1l11lll1ll(String var1) {
      this.load();
      return var1 != null && this.I11IlI1I11II1l1I.containsKey(var1.toLowerCase(Locale.ROOT));
   }

   public synchronized void lI11ll1II111(String var1) {
      try {
         Files.deleteIfExists(new File(this.l111IIIII11111II1lll1IllI1I, l1IlIII1I1l11l1l11(var1) + ".json").toPath());
      } catch (IOException var3) {
      }
   }

   public synchronized void II1Il11l111II11IIl(lI11l1lIlIlI1l var1, int var2, int var3) {
      ll1lI111IIIIIIIlIl11I11II.l1I1IlllIlI var4 = this.l1lll11l1l(var1);
      var4.llIlI111l1llIlI1l1III1I1II1llI = Math.clamp(var3, 0, 100);
      var4.IllII11Il = Math.clamp(var2, 0, var4.llIlI111l1llIlI1l1III1I1II1llI);
      this.save();
   }

   public synchronized void II1Il11l111II11IIl(lI11l1lIlIlI1l var1, boolean var2) {
      this.l1lll11l1l(var1).ll1Ill1Ill = var2;
      this.save();
   }

   public synchronized void II1Il11l111II11IIl(I1Il1lIll var1, boolean var2) {
      for (lI11l1lIlIlI1l var4 : lll111ll1I1l11l1.IIlI1lIlI1I1l1I11l1lII1IIlI()) {
         if (var4.Il1lllIII1l111lIIll() == var1) {
            this.l1lll11l1l(var4).ll1Ill1Ill = var2;
         }
      }

      this.save();
   }

   public synchronized long l1IIl11lI(lI11l1lIlIlI1l var1) {
      return this.l1lll11l1l(var1).ll11Il1111IIIIIl1I1l1I;
   }

   public synchronized List<String> IIll111111I1lIIIl1III11l() {
      this.load();
      return new ArrayList<>(this.I11IlI1I11II1l1I.values());
   }

   public synchronized ll1lI111IIIIIIIlIl11I11II.l1I1IlllIlI l1lll11l1l(lI11l1lIlIlI1l var1) {
      if (__avt == 23070) {
         this.load();
         return this.l11IlII1IIIlIl11IIII1ll1ll1.computeIfAbsent(var1.RotationManager(), var0 -> new ll1lI111IIIIIIIlIl11I11II.l1I1IlllIlI());
      } else {
         throw new IllegalStateException();
      }
   }

   public synchronized void II1Il11l111II11IIl(lI11l1lIlIlI1l var1, long var2) {
      this.l1lll11l1l(var1).ll11Il1111IIIIIl1I1l1I = Math.max(0L, var2);
      this.save();
   }

   public synchronized boolean l1III1lI11IlIl11lI1(String var1) {
      this.load();
      String var2 = l1IlIII1I1l11l1l11(var1);
      if (var2.isEmpty()) {
         return false;
      }

      ll1lI111IIIIIIIlIl11I11II.II1Il11l111II11IIl var3 = new ll1lI111IIIIIIIlIl11I11II.II1Il11l111II11IIl();
      var3.IllIIIIlIllIII11111lll1III1I = this.l11IlII1IIIlIl11IIII1ll1ll1;
      var3.sellers = new ArrayList<>(this.I11IlI1I11II1l1I.values());

      try {
         Files.createDirectories(this.l111IIIII11111II1lll1IllI1I.toPath());

         try (BufferedWriter var4 = Files.newBufferedWriter(new File(this.l111IIIII11111II1lll1IllI1I, var2 + ".json").toPath(), StandardCharsets.UTF_8)) {
            IIIll1lIl1I.toJson(var3, var4);
         }

         return true;
      } catch (IOException var9) {
         return false;
      }
   }

   public static String l1IlIII1I1l11l1l11(String var0) {
      return var0 == null ? "" : var0.replaceAll("[\\\\/:*?\"<>|.]", "").trim();
   }

   public synchronized List<String> IIIIl1lI1l1Il1IIllI1I1lllII() {
      ArrayList var1 = new ArrayList();
      File[] var2 = this.l111IIIII11111II1lll1IllI1I.listFiles((var0, var1x) -> var1x.endsWith(".json"));
      if (var2 != null) {
         for (File var6 : var2) {
            var1.add(var6.getName().substring(0, var6.getName().length() - 5));
         }
      }

      var1.sort(String.CASE_INSENSITIVE_ORDER);
      return var1;
   }

   public synchronized boolean II1lI1IlII1l1ll1(String var1) {
      this.load();
      File var2 = new File(this.l111IIIII11111II1lll1IllI1I, l1IlIII1I1l11l1l11(var1) + ".json");

      try (BufferedReader var3 = Files.newBufferedReader(var2.toPath(), StandardCharsets.UTF_8)) {
         ll1lI111IIIIIIIlIl11I11II.II1Il11l111II11IIl var4 = (ll1lI111IIIIIIIlIl11I11II.II1Il11l111II11IIl)IIIll1lIl1I.fromJson(
            var3, ll1lI111IIIIIIIlIl11I11II.II1Il11l111II11IIl.class
         );
         if (var4 == null || var4.IllIIIIlIllIII11111lll1III1I == null) {
            return false;
         }

         this.l11IlII1IIIlIl11IIII1ll1ll1.clear();
         this.l11IlII1IIIlIl11IIII1ll1ll1.putAll(var4.IllIIIIlIllIII11111lll1III1I);
         this.I11IlI1I11II1l1I.clear();
         if (var4.sellers != null) {
            var4.sellers.forEach(var1x -> this.I11IlI1I11II1l1I.put(var1x.toLowerCase(Locale.ROOT), var1x));
         }
      } catch (Exception var8) {
         return false;
      }

      this.save();
      this.l11lI1ll1IIl();
      return true;
   }

   public String lI11ll1II111_R1(String var1) {
      return null;
   }

   public synchronized void II1Il11l111II11IIl(lI11l1lIlIlI1l var1, String var2, boolean var3) {
      ll1lI111IIIIIIIlIl11I11II.l1I1IlllIlI var4 = this.l1lll11l1l(var1);
      HashSet var5 = new HashSet<>(var4.IlIl1ll11ll1II1l1ll);
      if (var3) {
         var5.remove(var2);
      } else {
         var5.add(var2);
      }

      var4.IlIl1ll11ll1II1l1ll = Set.copyOf(var5);
      this.save();
   }

   public synchronized void l1I1IlllIlI(lI11l1lIlIlI1l var1, boolean var2) {
      this.l1lll11l1l(var1).l1I1II1Il111llll1IlI1I1 = var2;
      this.save();
   }

   private void l11lI1ll1IIl() {
      try {
         Files.createDirectories(this.l1lIIII1lIIIll11lII1I1I.getParentFile().toPath());

         try (BufferedWriter var1 = Files.newBufferedWriter(this.l1lIIII1lIIIll11lII1I1I.toPath(), StandardCharsets.UTF_8)) {
            IIIll1lIl1I.toJson(this.I11IlI1I11II1l1I.values(), var1);
         }
      } catch (IOException var6) {
      }
   }

   public synchronized Set<String> I1lIIII1III1lIlIl1l(lI11l1lIlIlI1l var1) {
      return this.l1lll11l1l(var1).IlIl1ll11ll1II1l1ll;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public synchronized void IllI1l1l1(lI11l1lIlIlI1l var1, boolean var2) {
      this.l1lll11l1l(var1).lIlIlIIlIlII11l = var2;
      this.save();
   }

   public synchronized void l1lll11l1l(lI11l1lIlIlI1l var1, boolean var2) {
      this.l1lll11l1l(var1).l1IllIIlll11IIIIlIIlI1Il = var2;
      this.save();
   }

   public synchronized boolean lIIl11l111lIIl1ll(lI11l1lIlIlI1l var1) {
      if (__avt == 23070) {
         ll1lI111IIIIIIIlIl11I11II.l1I1IlllIlI var2 = this.l1lll11l1l(var1);
         return var2.ll1Ill1Ill == null ? var1.IlIIll1l1lllll1I() : var2.ll1Ill1Ill;
      } else {
         throw new IllegalStateException();
      }
   }

   public synchronized void llll1lI1lIll1Il11IIII11I1l(String var1) {
      this.load();
      if (this.I11IlI1I11II1l1I.remove(var1.toLowerCase(Locale.ROOT)) != null) {
         this.l11lI1ll1IIl();
      }
   }

   public static final class II1Il11l111II11IIl {
      Map<String, ll1lI111IIIIIIIlIl11I11II.l1I1IlllIlI> IllIIIIlIllIII11111lll1III1I;
      List<String> sellers;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1I1IlllIlI {
      public Boolean ll1Ill1Ill;
      public long ll11Il1111IIIIIl1I1l1I;
      public boolean l1I1II1Il111llll1IlI1I1 = true;
      public boolean lIlIlIIlIlII11l;
      public boolean l1IllIIlll11IIIIlIIlI1Il;
      public int IllII11Il = 90;
      public int llIlI111l1llIlI1l1III1I1II1llI = 100;
      public Set<String> IlIl1ll11ll1II1l1ll = Set.of();
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
