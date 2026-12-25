package org.zenith;

import java.io.File;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.atomic.AtomicInteger;

public final class Il1lI1l1I1II1I1IIIllI {
   private static final Il1lI1l1I1II1I1IIIllI l1lIl1IIlII11lIlII11IlII = new Il1lI1l1I1II1I1IIIllI();
   private static final long lIIIlll11ll1l = 1200L;
   private static final long IlII1I1llIllIl1IIl = 30000L;
   private static final String lllIll1IlIIII11llll = "current_config";
   private final ScheduledExecutorService llIIII11l1lllI1l = Executors.newSingleThreadScheduledExecutor(var0 -> {
      Thread var1 = new Thread(var0, "zenith-config-sync");
      var1.setDaemon(true);
      return var1;
   });
   private final Map<String, Il1lI1l1I1II1I1IIIllI.II1Il11l111II11IIl> l111lI11I1 = new ConcurrentHashMap<>();
   private final Set<String> I11lII1l1l11IlIl1I1l1I1 = ConcurrentHashMap.newKeySet();
   private volatile List<StoreManager.IllI1l1l1> Ill111IlIll1l1l1l1l1l = List.of();
   private volatile Map<String, StoreManager.IllI1l1l1> lll11III11l1lIl1I11lII11Il = Map.of();
   private final Object I11I11II1I111llIIII11llIIl1l1l = new Object();
   private final Map<UUID, Il1lI1l1I1II1I1IIIllI.l1I1IlllIlI> I1lI1IlIIllllll1l11IIIII = new ConcurrentHashMap<>();
   private static final long Il11lIlllI111I1l1111 = 120000L;
   private final AtomicInteger I1II11l1I11Illl11IIl1l1lIl1II = new AtomicInteger();
   private volatile ScheduledFuture<?> II1lIl1l1llI11II;
   private volatile boolean ll111111lI1IllllIll1;
   private volatile long l111111I1IIIll11lI1;
   private volatile String lastError = "";
   private static final int __avt = __aetherealVaultGate();

   private void bump() {
      this.I1II11l1I11Illl11IIl1l1lIl1II.incrementAndGet();
   }

   private static String key(String var0) {
      return var0 == null ? "" : var0.strip().toLowerCase(Locale.ROOT);
   }

   private void run() {
      this.l111111I1IIIll11lI1 = System.currentTimeMillis();
      StoreManager var1 = store();
      if (var1 == null) {
         this.ll111111lI1IllllIll1 = false;
         this.bump();
      } else {
         List var2;
         try {
            var2 = var1.EmoteManager("config").get(15L, TimeUnit.SECONDS);
         } catch (Exception var18) {
            this.ll111111lI1IllllIll1 = false;
            this.lastError = MojangApi(var18);
            this.bump();
            return;
         }

         this.ll111111lI1IllllIll1 = true;
         this.lastError = "";
         HashSet var3 = new HashSet();

         for (StoreManager.IllI1l1l1 var5 : var2) {
            var3.add(var5.llIllll1I1I11IIII1II11Il());
         }

         long var19 = System.currentTimeMillis();
         this.I1lI1IlIIllllll1l11IIIII.entrySet().removeIf(var3x -> !var3.contains(var3x.getKey()) || var19 - var3x.getValue().at() > 120000L);
         ArrayList var6 = new ArrayList();

         for (StoreManager.IllI1l1l1 var8 : var2) {
            if (var8.mine_R1() && "config".equalsIgnoreCase(var8.kind())) {
               Il1lI1l1I1II1I1IIIllI.l1I1IlllIlI var9 = this.I1lI1IlIIllllll1l11IIIII.get(var8.llIllll1I1I11IIII1II11Il());
               if (var9 != null) {
                  if (var9.lIllIl11I1l1IlIllI1l1l11Il().isEmpty() || !var9.lIllIl11I1l1IlIllI1l1l11Il().equals(key(var8.name()))) {
                     continue;
                  }

                  this.I1lI1IlIIllllll1l11IIIII.remove(var8.llIllll1I1I11IIII1II11Il());
               }

               var6.add(var8);
            }
         }

         synchronized (this.I11I11II1I111llIIII11llIIl1l1l) {
            this.lI1IlIl1I11II111l11l(var6);
         }

         File var21 = ConfigManager.I1lIIl1I1l11l1IlIIII11lIlIll1;
         String var22 = "." + "Zenith".toLowerCase(Locale.ROOT);
         File[] var23 = var21 == null ? null : var21.listFiles();
         KeySetView var10 = ConcurrentHashMap.newKeySet();
         if (var23 != null) {
            for (File var14 : var23) {
               String var15 = var14.getName();
               if (var14.isFile() && var15.toLowerCase(Locale.ROOT).endsWith(var22)) {
                  String var16 = var15.substring(0, var15.length() - var22.length());
                  if (!var16.equalsIgnoreCase("current_config")) {
                     var10.add(key(var16));
                     if (!this.lIlII1lIlIllI1lIIl1IIIIll1l(key(var16))) {
                        this.II1Il11l111II11IIl(var1, var14, var16);
                     }
                  }
               }
            }
         }

         for (StoreManager.IllI1l1l1 var25 : this.Ill111IlIll1l1l1l1l1l) {
            if (!this.I1lI1IlIIllllll1l11IIIII.containsKey(var25.llIllll1I1I11IIII1II11Il())
               && !var10.contains(key(var25.name()))
               && !var10.contains(key(IlII1111lllIlllIlllII(var25.name())))
               && !key(var25.name()).equals("current_config")) {
               this.II1Il11l111II11IIl(var1, var25, new File(var21, IlII1111lllIlllIlllII(var25.name()) + var22));
            }
         }

         this.bump();
      }
   }

   public void l1IIIIl1lII1IlIIIll1(String var1, String var2) {
      StoreManager.IllI1l1l1 var3 = this.ll1IlIIl1l1lI11lI111l(var1);
      StoreManager var4 = store();
      this.l111lI11I1.remove(key(var1));
      if (var3 != null && var4 != null) {
         this.I11lII1l1l11IlIl1I1l1I1.add(key(var2));
         this.I1lI1IlIIllllll1l11IIIII.put(var3.llIllll1I1I11IIII1II11Il(), new Il1lI1l1I1II1I1IIIllI.l1I1IlllIlI(key(var2)));
         var4.II1Il11l111II11IIl(var3.llIllll1I1I11IIII1II11Il(), var2, null, null).whenComplete((var3x, var4x) -> {
            this.I11lII1l1l11IlIl1I1l1I1.remove(key(var2));
            if (var4x != null) {
               this.I1lI1IlIIllllll1l11IIIII.remove(var3.llIllll1I1I11IIII1II11Il());
               this.lastError = MojangApi(var4x);
            } else {
               this.I1lI1IlIIllllll1l11IIIII.put(var3x.llIllll1I1I11IIII1II11Il(), new Il1lI1l1I1II1I1IIIllI.l1I1IlllIlI(key(var3x.name())));
               this.II1Il11l111II11IIl(var3x.llIllll1I1I11IIII1II11Il(), var3x);
            }

            this.bump();
            this.lIlIlI1l11lI1ll1lIll1I();
         });
      } else {
         this.lIlIlI1l11lI1ll1lIll1I();
      }
   }

   private void lI1IlIl1I11II111l11l(List<StoreManager.IllI1l1l1> var1) {
      HashMap var2 = new HashMap();

      for (StoreManager.IllI1l1l1 var4 : var1) {
         var2.putIfAbsent(key(var4.name()), var4);
      }

      this.Ill111IlIll1l1l1l1l1l = List.copyOf(var1);
      this.lll11III11l1lIl1I11lII11Il = var2;
   }

   public boolean ll1I1l1ll111111lllI1lI() {
      return !this.I11lII1l1l11IlIl1I1l1I1.isEmpty() || this.II1lIl1l1llI11II != null && !this.II1lIl1l1llI11II.isDone();
   }

   public org.zenith.base.cloud.site.lIIl11l111lIIl1ll.II1Il11l111II11IIl II1Il11l111II11IIl(String var1) {
      return null;
   }

   private Il1lI1l1I1II1I1IIIllI() {
   }

   private void II1Il11l111II11IIl(
      StoreManager var1, String var2, String var3, String var4, byte[] var5, UUID var6, long var7, String var9, String var10
   ) {
      this.I11lII1l1l11IlIl1I1l1I1.add(var2);
      this.l111lI11I1.put(var2, Il1lI1l1I1II1I1IIIllI.II1Il11l111II11IIl.llIl1I11II1l);
      this.bump();

      try {
         StoreManager.IllI1l1l1 var11 = var1.II1Il11l111II11IIl("config", var3, var4, var10, var9, var5, var6, var7)
            .get(30L, TimeUnit.SECONDS);
         this.II1Il11l111II11IIl(var11.llIllll1I1I11IIII1II11Il(), var11);
         this.l111lI11I1.put(var2, Il1lI1l1I1II1I1IIIllI.II1Il11l111II11IIl.lllIII11IIlll1IllIIl1lIl1II);
      } catch (Exception var15) {
         this.l111lI11I1.put(var2, Il1lI1l1I1II1I1IIIllI.II1Il11l111II11IIl.IIlIIll11ll1l11Il1l1I);
         this.lastError = MojangApi(var15);
      } finally {
         this.I11lII1l1l11IlIl1I1l1I1.remove(var2);
         this.bump();
      }
   }

   public void Il11l1Il11() {
      if (System.currentTimeMillis() - this.l111111I1IIIll11lI1 > 30000L && (this.II1lIl1l1llI11II == null || this.II1lIl1l1llI11II.isDone())) {
         this.II1lIl1l1llI11II = this.llIIII11l1lllI1l.schedule(this::run, 0L, TimeUnit.MILLISECONDS);
      }
   }

   public void lII1llllIIIl111IllIlI(String var1) {
      StoreManager.IllI1l1l1 var2 = this.ll1IlIIl1l1lI11lI111l(var1);
      this.l111lI11I1.remove(key(var1));
      if (var2 != null) {
         synchronized (this.I11I11II1I111llIIII11llIIl1l1l) {
            ArrayList var4 = new ArrayList<>(this.Ill111IlIll1l1l1l1l1l);
            var4.remove(var2);
            this.lI1IlIl1I11II111l11l(var4);
         }

         StoreManager var7 = store();
         if (var7 != null) {
            this.I1lI1IlIIllllll1l11IIIII.put(var2.llIllll1I1I11IIII1II11Il(), new Il1lI1l1I1II1I1IIIllI.l1I1IlllIlI(""));
            var7.l1IIl11lI(var2.llIllll1I1I11IIII1II11Il()).whenComplete((var2x, var3) -> {
               if (var3 != null) {
                  this.I1lI1IlIIllllll1l11IIIII.remove(var2.llIllll1I1I11IIII1II11Il());
                  this.lastError = MojangApi(var3);
               }

               this.bump();
            });
         }
      }
   }

   public StoreManager.IllI1l1l1 ll1IlIIl1l1lI11lI111l(String var1) {
      return this.lll11III11l1lIl1I11lII11Il.get(key(var1));
   }

   public static Il1lI1l1I1II1I1IIIllI I1III1llIIlII11() {
      if (__avt == 23070) {
         return l1lIl1IIlII11lIlII11IlII;
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(UUID var1, StoreManager.IllI1l1l1 var2) {
      synchronized (this.I11I11II1I111llIIII11llIIl1l1l) {
         ArrayList var4 = new ArrayList<>(this.Ill111IlIll1l1l1l1l1l);
         var4.removeIf(var1x -> var1x.llIllll1I1I11IIII1II11Il().equals(var1));
         if (var2 != null) {
            var4.add(var2);
         }

         this.lI1IlIl1I11II111l11l(var4);
      }
   }

   public String lIll1l1lllIlIlIl1I() {
      return this.lastError;
   }

   public List<StoreManager.IllI1l1l1> I11IlIIlI11l111lIIlIl1lIl() {
      return this.Ill111IlIll1l1l1l1l1l;
   }

   public void lIlIlI1l11lI1ll1lIll1I() {
      ScheduledFuture var1 = this.II1lIl1l1llI11II;
      if (var1 != null) {
         var1.cancel(false);
      }

      this.II1lIl1l1llI11II = this.llIIII11l1lllI1l.schedule(this::run, 1200L, TimeUnit.MILLISECONDS);
   }

   private static String Ill111IlI11l(byte[] var0) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0));
      } catch (Exception var2) {
         return "";
      }
   }

   public void II1Il11l111II11IIl(StoreManager.IllI1l1l1 var1) {
      this.II1Il11l111II11IIl(var1.llIllll1I1I11IIII1II11Il(), var1.mine_R1() ? var1 : null);
      this.bump();
   }

   private static String MojangApi(Throwable var0) {
      Throwable var1 = var0;

      while (var1.getCause() != null && var1.getCause() != var1) {
         var1 = var1.getCause();
      }

      String var2 = var1.getMessage();
      return var2 != null && !var2.isBlank() ? var2 : var1.getClass().getSimpleName();
   }

   private static String IlII1111lllIlllIlllII(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (char var5 : (var0 == null ? "config" : var0.strip()).toCharArray()) {
         var1.append(var5 >= ' ' && "\\/:*?\"<>|".indexOf(var5) < 0 ? var5 : '_');
      }

      String var6 = var1.toString().strip();
      return var6.isEmpty() ? "config" : var6;
   }

   private boolean lIlII1lIlIllI1lIIl1IIIIll1l(String var1) {
      for (Il1lI1l1I1II1I1IIIllI.l1I1IlllIlI var3 : this.I1lI1IlIIllllll1l11IIIII.values()) {
         if (!var3.lIllIl11I1l1IlIllI1l1l11Il().isEmpty() && var3.lIllIl11I1l1IlIllI1l1l11Il().equals(var1)) {
            return true;
         }
      }

      return false;
   }

   public void Ill111IlI11l(UUID var1) {
      this.II1Il11l111II11IIl(var1, null);
      this.bump();
   }

   public boolean RenderScreenEvent() {
      return this.ll111111lI1IllllIll1;
   }

   private static StoreManager store() {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI() == null ? null : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudManager();
   }

   public Il1lI1l1I1II1I1IIIllI.II1Il11l111II11IIl lIllI1IlIlIlII1I1(String var1) {
      return this.l111lI11I1
         .getOrDefault(
            key(var1),
            this.ll111111lI1IllllIll1
               ? Il1lI1l1I1II1I1IIIllI.II1Il11l111II11IIl.lllIII11IIlll1IllIIl1lIl1II
               : Il1lI1l1I1II1I1IIIllI.II1Il11l111II11IIl.l1llII1lll1I1II
         );
   }

   public long I1IIl1l1I() {
      return this.l111111I1IIIll11lI1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void II1Il11l111II11IIl(StoreManager var1, File var2, String var3) {
      String var4 = key(var3);
      if (!this.I11lII1l1l11IlIl1I1l1I1.contains(var4)) {
         byte[] var5;
         try {
            var5 = Files.readAllBytes(var2.toPath());
         } catch (Exception var7) {
            this.l111lI11I1.put(var4, Il1lI1l1I1II1I1IIIllI.II1Il11l111II11IIl.IIlIIll11ll1l11Il1l1I);
            return;
         }

         StoreManager.IllI1l1l1 var6 = this.ll1IlIIl1l1lI11lI111l(var3);
         if (var6 == null) {
            this.II1Il11l111II11IIl(var1, var4, var3, var2.getName(), var5, null, 0L, "PRIVATE", "");
         } else if (Ill111IlI11l(var5).equalsIgnoreCase(var6.lIllIlIIlIlIl1I())) {
            this.l111lI11I1.put(var4, Il1lI1l1I1II1I1IIIllI.II1Il11l111II11IIl.lllIII11IIlll1IllIIl1lIl1II);
         } else {
            if (var2.lastModified() >= var6.Il11lIII1l1lI()) {
               this.II1Il11l111II11IIl(
                  var1,
                  var4,
                  var3,
                  var6.fileName(),
                  var5,
                  var6.llIllll1I1I11IIII1II11Il(),
                  var6.lI11lIlllIIlIIl1IlIll1II1(),
                  var6.ll1I1lI1l11ll(),
                  var6.description()
               );
            } else {
               this.II1Il11l111II11IIl(var1, var6, var2);
            }
         }
      }
   }

   private void II1Il11l111II11IIl(StoreManager var1, StoreManager.IllI1l1l1 var2, File var3) {
      String var4 = key(var2.name());
      if (this.I11lII1l1l11IlIl1I1l1I1.add(var4)) {
         this.l111lI11I1.put(var4, Il1lI1l1I1II1I1IIIllI.II1Il11l111II11IIl.IlI1I1l1l1llIl1l1l1l1ll);
         this.bump();

         try {
            byte[] var5 = var1.l1lll11l1l(var2.llIllll1I1I11IIII1II11Il()).get(30L, TimeUnit.SECONDS);
            var3.getParentFile().mkdirs();
            Files.write(var3.toPath(), var5);
            var3.setLastModified(Math.max(var2.Il11lIII1l1lI(), 0L));
            this.l111lI11I1.put(var4, Il1lI1l1I1II1I1IIIllI.II1Il11l111II11IIl.lllIII11IIlll1IllIIl1lIl1II);
         } catch (Exception var9) {
            this.l111lI11I1.put(var4, Il1lI1l1I1II1I1IIIllI.II1Il11l111II11IIl.IIlIIll11ll1l11Il1l1I);
            this.lastError = MojangApi(var9);
         } finally {
            this.I11lII1l1l11IlIl1I1l1I1.remove(var4);
            this.bump();
         }
      }
   }

   public int revision() {
      if (__avt == 23070) {
         return this.I1II11l1I11Illl11IIl1l1lIl1II.get();
      } else {
         throw new IllegalStateException();
      }
   }

   public enum II1Il11l111II11IIl {
      lllIII11IIlll1IllIIl1lIl1II,
      llIl1I11II1l,
      IlI1I1l1l1llIl1l1l1l1ll,
      IIlIIll11ll1l11Il1l1I,
      l1llII1lll1I1II;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IlllIlI {
      private final String lIlIIIl1Il1l1l;
      private final long Il1IIl1II1I1Il11l1lIIll11;
      private static final int __avt = 23070;

      public String lIllIl11I1l1IlIllI1l1l11Il() {
         return this.lIlIIIl1Il1l1l;
      }

      public long at() {
         return this.Il1IIl1II1I1Il11l1lIIll11;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "expected=" + this.lIlIIIl1Il1l1l + ", " + "at=" + this.Il1IIl1II1I1Il11l1lIIll11 + "]";
      }

      private l1I1IlllIlI(String var1, long var2) {
         this.lIlIIIl1Il1l1l = var1;
         this.Il1IIl1II1I1Il11l1lIIll11 = var2;
      }

      l1I1IlllIlI(String var1) {
         this(var1, System.currentTimeMillis());
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lIlIIIl1Il1l1l, this.Il1IIl1II1I1Il11l1lIIll11);
      }
   }
}
