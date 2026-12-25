package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import lombok.Generated;

public class ConfigManager implements Globals {
   public static final File I1lIIl1I1l11l1IlIIII11lIlIll1 = new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "configs");
   private static final ScheduledExecutorService lIlI1ll1I1lIIII1 = Executors.newSingleThreadScheduledExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Config-AutoSave");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static final ExecutorService Il1I1111Illll1IIII = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Config-IO");
      var1.setDaemon(true);
      var1.setPriority(4);
      return var1;
   });
   private final AtomicInteger IIIlII1Il1l111lI1 = new AtomicInteger();
   private final Set<String> l1IIlIIlI11lII1 = ConcurrentHashMap.newKeySet();
   private final String lIlIlIII1I11l11II11ll1 = "siMunids";
   private static final long II1I11IIl = 400L;
   private final AtomicBoolean llIIIII1Il11llIllI1I1l1ll1lll = new AtomicBoolean();
   private static final Object lll1I1lIl1l1III11l1IIII = new Object();
   private final AtomicLong l111l1IlI11llll11II = new AtomicLong();
   private final Map<String, Long> IIl1llI1Il111I11I111II = new HashMap<>();
   private final Map<String, Object[]> I1l111ll1I = new HashMap<>();
   private final AtomicInteger IlIIl1llI1lI1 = new AtomicInteger();
   private static final long IllllIll11lIlI1Il11lllII1IlI1 = 15L;
   private final Map<String, Object[]> lIllI1lI1Ill1I = new ConcurrentHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   @Generated
   public Map<String, Long> lIII1Il1l1I1l1111l1IllIl() {
      return this.IIl1llI1Il111I11I111II;
   }

   public boolean II1Il11l111II11IIl(String var1, ConfigManager.II1Il11l111II11IIl var2) {
      try {
         if (var1 == null) {
            return false;
         }

         l1l1I1I1II1Il1l1lI var3 = this.PostRenderTickEvent(var1);
         if (var3 == null) {
            return false;
         }

         try (BufferedReader var4 = new BufferedReader(new FileReader(var3.getFile()))) {
            String var5 = var4.readLine();
            return var5 == null || var5.isBlank() ? false : this.II1Il11l111II11IIl(this.ll1l11l11l1llI1(var5), var2, var3);
         } catch (Throwable var9) {
            l1l1I1I1II1Il1l1lI.rethrowFatal(var9);
            var9.printStackTrace();
            return false;
         }
      } catch (Throwable var10) {
         l1l1I1I1II1Il1l1lI.rethrowFatal(var10);
         return false;
      }
   }

   private JsonObject ll1l11l11l1llI1(String var1) throws Exception {
      byte[] var2 = Base64.getDecoder().decode(var1);
      byte[] var3 = llIlIl1lllI1III1I.MojangApi(var2, "siMunids");
      String var4 = new String(var3, StandardCharsets.UTF_8);
      return JsonParser.parseString(var4).getAsJsonObject();
   }

   public ConfigManager() {
      I1lIIl1I1l11l1IlIIII11lIlIll1.mkdirs();
      this.lII11l11I1lIl11II11II1Il1lll("current_config");
      EventManager.register(this);
      lIlI1ll1I1lIIII1.scheduleAtFixedRate(() -> {
         try {
            this.l1lIlI11ll11l111();
         } catch (Throwable var2) {
            l1l1I1I1II1Il1l1lI.rethrowFatal(var2);
         }
      }, 15L, 15L, TimeUnit.SECONDS);
   }

   public CompletableFuture<Boolean> II1Il11l111II11IIl(byte[] var1, ConfigManager.II1Il11l111II11IIl var2) {
      return CompletableFuture.<JsonObject>supplyAsync(() -> {
         if (var1 != null && var1.length != 0) {
            try (BufferedReader var2x = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(var1), StandardCharsets.UTF_8))) {
               String var3 = var2x.readLine();
               return var3 != null && !var3.isBlank() ? this.ll1l11l11l1llI1(var3) : null;
            } catch (Exception var7) {
               return null;
            }
         } else {
            return null;
         }
      }, Il1I1111Illll1IIII).thenApplyAsync(var2x -> var2x != null && this.II1Il11l111II11IIl(var2x, var2, null), GC);
   }

   public synchronized boolean l11IllI1I11(String var1, String var2) {
      if (var1 != null && var2 != null) {
         String var3 = var1.replace("." + "Zenith".toLowerCase(), "").trim();
         String var4 = var2.replace("." + "Zenith".toLowerCase(), "").trim();
         if (var3.isEmpty() || var4.isEmpty()) {
            return false;
         }

         if (var3.equalsIgnoreCase(var4)) {
            return true;
         }

         l1l1I1I1II1Il1l1lI var5 = this.PostRenderTickEvent(var3);
         if (var5 != null && this.PostRenderTickEvent(var4) == null) {
            try {
               l1l1I1I1II1Il1l1lI var6 = new l1l1I1I1II1Il1l1lI(var4);
               Files.copy(var5.getFile().toPath(), var6.getFile().toPath(), StandardCopyOption.REPLACE_EXISTING);
               if (!var5.getFile().delete()) {
                  var6.getFile().delete();
                  return false;
               } else {
                  Il1lI1l1I1II1I1IIIllI.I1III1llIIlII11().l1IIIIl1lII1IlIIIll1(var3, var4);
                  return true;
               }
            } catch (Exception var7) {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void l1I1IlllIlI(JsonObject var1, ConfigManager.II1Il11l111II11IIl var2, l1l1I1I1II1Il1l1lI var3) {
      if (var2 == ConfigManager.II1Il11l111II11IIl.I1II1II1IIIIl1lI1llIll1) {
         JsonObject var10 = new JsonObject();
         if (var1.has("Styles")) {
            var10.add("Styles", var1.get("Styles"));
         }

         this.II1Il11l111II11IIl(var3, var10);
      } else {
         HashMap var4 = new HashMap();
         IdentityHashMap var5 = new IdentityHashMap();

         for (Module var7 : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1()) {
            var4.put(var7.getId(), new int[]{var7.getKeyCode(), var7.getKeyModifiers()});
            if (var2 == ConfigManager.II1Il11l111II11IIl.IlI111l11II1) {
               for (KeybindSetting var9 : var7.getBindSettings()) {
                  var5.put(var9, new int[]{var9.getKeyCode(), var9.getModifiers()});
               }
            }
         }

         this.II1Il11l111II11IIl(var3, var1);
         var5.forEach((var0, var1x) -> var0.setBind(var1x[0], var1x[1]));
         JsonObject var11 = var1.has("Modules") && var1.get("Modules").isJsonObject() ? var1.getAsJsonObject("Modules") : null;

         for (Module var13 : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1()) {
            int[] var14 = (int[])var4.get(var13.getId());
            if (var14 != null) {
               if (var2 == ConfigManager.II1Il11l111II11IIl.IlI111l11II1) {
                  var13.setKeyCode(var14[0]);
                  var13.setKeyModifiers(var14[1]);
               } else if (II1Il11l111II11IIl(var11, var13)) {
                  var13.setKeyModifiers(var14[1]);
               }
            }
         }
      }
   }

   public ConfigManager.l1I1IlllIlI Ill1I111I1l1(String var1) {
      l1l1I1I1II1Il1l1lI var2 = this.PostRenderTickEvent(var1);
      if (var2 == null) {
         this.lIllI1lI1Ill1I
            .put(Il1II11111lIl1l1lllllllI11I(var1).getAbsolutePath(), new Object[]{0L, ConfigManager.l1I1IlllIlI.llll1I11IllIl1llII1IIlll1ll});
         return ConfigManager.l1I1IlllIlI.llll1I11IllIl1llII1IIlll1ll;
      }

      File var3 = var2.getFile();
      String var4 = var3.getAbsolutePath();
      Object[] var5 = this.lIllI1lI1Ill1I.get(var4);
      if (var5 != null && (Long)var5[0] == var3.lastModified()) {
         return (ConfigManager.l1I1IlllIlI)var5[1];
      }

      ConfigManager.l1I1IlllIlI var6 = ConfigManager.l1I1IlllIlI.llll1I11IllIl1llII1IIlll1ll;

      try (BufferedReader var7 = new BufferedReader(new FileReader(var3))) {
         String var8 = var7.readLine();
         if (var8 != null && !var8.isBlank()) {
            JsonObject var9 = this.ll1l11l11l1llI1(var8);
            HashSet var10 = new HashSet();
            int var11 = 0;
            if (var9.has("Modules") && var9.get("Modules").isJsonObject()) {
               for (Entry var13 : var9.getAsJsonObject("Modules").entrySet()) {
                  if (((JsonElement)var13.getValue()).isJsonObject()) {
                     JsonObject var14 = ((JsonElement)var13.getValue()).getAsJsonObject();
                     if (var14.has("enabled") && var14.get("enabled").getAsBoolean()) {
                        var10.add((String)var13.getKey());
                     }

                     if (var14.has("keyCode") && var14.get("keyCode").getAsInt() > 0) {
                        var11++;
                     }
                  }
               }
            }

            var6 = new ConfigManager.l1I1IlllIlI(Set.copyOf(var10), var11, var9.has("Styles"));
         }
      } catch (Exception var17) {
      }

      this.lIllI1lI1Ill1I.put(var4, new Object[]{var3.lastModified(), var6});
      return var6;
   }

   public List<String> IlIl1II1ll11() {
      File[] var1 = I1lIIl1I1l11l1IlIIII11lIlIll1.listFiles();
      ArrayList var2 = new ArrayList();
      if (var1 != null) {
         for (File var6 : var1) {
            var2.add(var6.getName());
         }
      }

      return var2;
   }

   public CompletableFuture<Boolean> l1I1IlllIlI(String var1, ConfigManager.II1Il11l111II11IIl var2) {
      return CompletableFuture.<Object[]>supplyAsync(() -> {
         l1l1I1I1II1Il1l1lI var2x = this.PostRenderTickEvent(var1);
         if (var2x == null) {
            return null;
         }

         try (BufferedReader var3 = new BufferedReader(new FileReader(var2x.getFile()))) {
            String var4 = var3.readLine();
            return var4 == null || var4.isBlank() ? null : new Object[]{var2x, this.ll1l11l11l1llI1(var4)};
         } catch (Exception var8) {
            return null;
         }
      }, Il1I1111Illll1IIII).thenApplyAsync(var2x -> {
         if (var2x == null) {
            return false;
         }

         try {
            return this.II1Il11l111II11IIl((JsonObject)var2x[1], var2, (l1l1I1I1II1Il1l1lI)var2x[0]);
         } catch (Throwable var4) {
            l1l1I1I1II1Il1l1lI.rethrowFatal(var4);
            var4.printStackTrace();
            return false;
         }
      }, GC);
   }

   private boolean II1Il11l111II11IIl(JsonObject var1, ConfigManager.II1Il11l111II11IIl var2, l1l1I1I1II1Il1l1lI var3) {
      this.IlIIl1llI1lI1.incrementAndGet();

      try {
         this.l1I1IlllIlI(var1, var2, var3);
      } finally {
         this.IlIIl1llI1lI1.decrementAndGet();
      }

      if (var3 == null || !MovementPacketEvent(var3.getName())) {
         this.llI1llllIllIlll1l1lI11lIIIl();
      }

      this.l11I11lIII1I1();
      return true;
   }

   @Generated
   public AtomicInteger IllIIlIIl11111Il1I1l1I11l1() {
      return this.IlIIl1llI1lI1;
   }

   public boolean Illl1IlIlI1Il11ll11(String var1) {
      return this.II1Il11l111II11IIl(var1, true, true, true);
   }

   public void Illl1IlIlI1Il11ll11(JsonObject var1, ConfigManager.II1Il11l111II11IIl var2, l1l1I1I1II1Il1l1lI var3) {
   }

   public void save() {
      Il1lI1l1I1II1I1IIIllI.I1III1llIIlII11().Il11l1Il11();
      this.Illl1IlIlI1Il11ll11("current_config");
   }

   private static boolean II1Il11l111II11IIl(JsonObject var0, Module var1) {
      if (var0 == null) {
         return false;
      }

      JsonElement var2 = var0.get(var1.getId());
      if ((var2 == null || !var2.isJsonObject()) && var1.getId().startsWith("zenith:")) {
         var2 = var0.get(var1.getName());
      }

      return var2 != null && var2.isJsonObject() && !var2.getAsJsonObject().has("keyCode");
   }

   public AtomicInteger I1l11IIlIIIll1l1lI1II() {
      return null;
   }

   @Generated
   public AtomicInteger Illl1llIIIl1lI11Ill() {
      return this.IIIlII1Il1l111lI1;
   }

   public void l11I1lIll1III() {
      if (__avt == 23070) {
         if (this.IlIIl1llI1lI1.get() == 0) {
            this.llI1llllIllIlll1l1lI11lIIIl();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public AtomicLong JumpCircleRenderer() {
      return this.l111l1IlI11llll11II;
   }

   public boolean I1I11lIII111lIll1(String var1) {
      if (var1 == null) {
         return false;
      }

      l1l1I1I1II1Il1l1lI var2 = this.PostRenderTickEvent(var1);
      if (var2 == null) {
         return false;
      }

      File var3 = var2.getFile();
      boolean var4 = var3.exists() && var3.delete();
      if (var4) {
         Il1lI1l1I1II1I1IIIllI.I1III1llIIlII11().lII1llllIIIl111IllIlI(var1.replace("." + "Zenith".toLowerCase(), ""));
      }

      return var4;
   }

   public int l1l1ll1IIlll1lIIl11I1II1lll() {
      return this.IIIlII1Il1l111lI1.get();
   }

   public boolean l1I1IlllIlI(byte[] var1, ConfigManager.II1Il11l111II11IIl var2) {
      if (var1 != null && var1.length != 0) {
         try (BufferedReader var3 = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(var1), StandardCharsets.UTF_8))) {
            String var4 = var3.readLine();
            return var4 == null || var4.isBlank() ? false : this.II1Il11l111II11IIl(this.ll1l11l11l1llI1(var4), var2, null);
         } catch (Throwable var8) {
            l1l1I1I1II1Il1l1lI.rethrowFatal(var8);
            return false;
         }
      } else {
         return false;
      }
   }

   public ConfigManager.l1I1IlllIlI l1IlI1lll(String var1) {
      File var2 = Il1II11111lIl1l1lllllllI11I(var1);
      Object[] var3 = this.lIllI1lI1Ill1I.get(var2.getAbsolutePath());
      if (var3 != null && (Long)var3[0] == var2.lastModified()) {
         return (ConfigManager.l1I1IlllIlI)var3[1];
      }

      if (this.l1IIlIIlI11lII1.add(var2.getAbsolutePath())) {
         Il1I1111Illll1IIII.execute(() -> {
            try {
               this.Ill1I111I1l1(var1);
            } finally {
               this.l1IIlIIlI11lII1.remove(var2.getAbsolutePath());
               this.IIIlII1Il1l111lI1.incrementAndGet();
            }
         });
      }

      return var3 == null ? null : (ConfigManager.l1I1IlllIlI)var3[1];
   }

   private void II1Il11l111II11IIl(String var1, l1l1I1I1II1Il1l1lI var2, JsonObject var3, long var4) throws Exception {
      String var6 = new GsonBuilder().setPrettyPrinting().create().toJson(var3);
      Path var7 = var2.getFile().toPath().toAbsolutePath();
      Path var8 = org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().toAbsolutePath().resolve(var7.getFileName() + ".tmp");
      String var9 = var7.toString();
      synchronized (lll1I1lIl1l1III11l1IIII) {
         Long var11 = this.IIl1llI1Il111I11I111II.get(var9);
         if (var11 != null && var11 >= var4) {
            return;
         }

         Object[] var12 = this.I1l111ll1I.get(var9);
         File var13 = var7.toFile();
         if (var12 != null && var6.equals(var12[0]) && var13.isFile() && (Long)var12[1] == var13.lastModified()) {
            this.IIl1llI1Il111I11I111II.put(var9, var4);
            return;
         }

         String var14 = Base64.getEncoder().encodeToString(llIlIl1lllI1III1I.I1lIIII1III1lIlIl1l(var6.getBytes(StandardCharsets.UTF_8), "siMunids"));
         byte[] var15 = var14.getBytes(StandardCharsets.US_ASCII);
         Files.write(var8, var15);

         try {
            Files.move(var8, var7, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (IOException var18) {
            Files.write(var7, var15);
            Files.deleteIfExists(var8);
         }

         this.IIl1llI1Il111I11I111II.put(var9, var4);
         this.I1l111ll1I.put(var9, new Object[]{var6, var13.lastModified()});
      }

      if (!var1.replace("." + "Zenith".toLowerCase(), "").equalsIgnoreCase("current_config")) {
         Il1lI1l1I1II1I1IIIllI.I1III1llIIlII11().lIlIlI1l11lI1ll1lIll1I();
      }
   }

   @Generated
   public Map<String, Object[]> lll1llIl1lIIl11111l111lI1l1l() {
      return this.lIllI1lI1Ill1I;
   }

   public void llI1llllIllIlll1l1lI11lIIIl() {
      if (this.llIIIII1Il11llIllI1I1l1ll1lll.compareAndSet(false, true)) {
         lIlI1ll1I1lIIII1.schedule(() -> {
            this.llIIIII1Il11llIllI1I1l1ll1lll.set(false);

            try {
               this.l1lIlI11ll11l111();
            } catch (Throwable var2) {
               l1l1I1I1II1Il1l1lI.rethrowFatal(var2);
            }
         }, 400L, TimeUnit.MILLISECONDS);
      }
   }

   public boolean I1ll1l11ll1IIlllII() {
      return this.llIIIII1Il11llIllI1I1l1ll1lll.get();
   }

   private static File Il1II11111lIl1l1lllllllI11I(String var0) {
      String var1 = var0 == null ? "" : var0.replace("." + "Zenith".toLowerCase(), "");
      return new File(I1lIIl1I1l11l1IlIIII11lIlIll1, var1 + "." + "Zenith".toLowerCase());
   }

   @Generated
   public Map<String, Object[]> lI1II1lII1IlIIIlll1Ill1() {
      return this.I1l111ll1I;
   }

   public boolean II1Il11l111II11IIl(String var1, boolean var2, boolean var3, boolean var4) {
      try {
         if (var1 == null) {
            return false;
         }

         l1l1I1I1II1Il1l1lI var5 = this.PostRenderTickEvent(var1);
         if (var5 == null) {
            var5 = new l1l1I1I1II1Il1l1lI(var1);
         }

         long var6 = this.l111l1IlI11llll11II.incrementAndGet();
         JsonObject var8 = var5.save();
         if (var8 == null) {
            return false;
         }

         this.II1Il11l111II11IIl(var8, var2, var3, var4);
         this.II1Il11l111II11IIl(var1, var5, var8, var6);
         return true;
      } catch (Exception var9) {
         return false;
      }
   }

   @Generated
   public String l1I11IIIl11lIIllI1II1lI1I1() {
      return "siMunids";
   }

   private static boolean MovementPacketEvent(String var0) {
      return var0 != null && var0.replace("." + "Zenith".toLowerCase(), "").equalsIgnoreCase("current_config");
   }

   @Generated
   public Set<String> Il11I1IIII1l1lIlI1() {
      return this.l1IIlIIlI11lII1;
   }

   @Generated
   public AtomicBoolean llIl11llIllllIl11ll11I1I1lI1() {
      return this.llIIIII1Il11llIllI1I1l1ll1lll;
   }

   private void II1Il11l111II11IIl(l1l1I1I1II1Il1l1lI var1, JsonObject var2) {
      if (var1 == null) {
         l1l1I1I1II1Il1l1lI.loadState(var2);
      } else {
         var1.load(var2);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean lII11l11I1lIl11II11II1Il1lll(String var1) {
      if (__avt == 23070) {
         return this.II1Il11l111II11IIl(var1, ConfigManager.II1Il11l111II11IIl.IlI1Il111lIlIl11I);
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(JsonObject var1, boolean var2, boolean var3, boolean var4) {
      if (!var2) {
         var1.remove("Styles");
         var1.remove("FiguraData");
         var1.remove("PetData");
         var1.remove("Wardrobe");
         var1.remove("Language");
         var1.remove("Interface");
      }

      if (!var3) {
         var1.remove("BotData");
      }

      JsonObject var5 = var1.has("Modules") && var1.get("Modules").isJsonObject() ? var1.getAsJsonObject("Modules") : null;
      if (var5 != null) {
         HashMap var6 = new HashMap();

         for (Module var8 : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1()) {
            var6.put(var8.getId(), var8);
         }

         for (String var17 : new ArrayList(var5.keySet())) {
            Module var9 = (Module)var6.get(var17);
            ModuleCategory var10 = var9 == null ? ModuleCategory.MISC : var9.getCategory();
            boolean var11 = var10 == ModuleCategory.RENDER || var10 == ModuleCategory.THEMES;
            if (var11 && !var2 || !var11 && !var3) {
               var5.remove(var17);
            } else if (!var4 && var5.get(var17).isJsonObject()) {
               JsonObject var12 = var5.getAsJsonObject(var17);
               var12.remove("keyCode");
               var12.remove("keyModifiers");
               if (var9 != null && var12.has("Settings") && var12.get("Settings").isJsonObject()) {
                  JsonObject var13 = var12.getAsJsonObject("Settings");

                  for (KeybindSetting var15 : var9.getBindSettings()) {
                     var13.remove(var15.getKey());
                     var13.remove(var15.getKey() + "_mods");
                  }
               }
            }
         }
      }
   }

   private void l1lIlI11ll11l111() {
      Il1lI1l1I1II1I1IIIllI.I1III1llIIlII11().Il11l1Il11();
      GC.execute(() -> {
         try {
            l1l1I1I1II1Il1l1lI var1 = this.PostRenderTickEvent("current_config");
            if (var1 == null) {
               var1 = new l1l1I1I1II1Il1l1lI("current_config");
            }

            long var2 = this.l111l1IlI11llll11II.incrementAndGet();
            JsonObject var4 = var1.save();
            if (var4 == null) {
               return;
            }

            l1l1I1I1II1Il1l1lI var5 = var1;
            Il1I1111Illll1IIII.execute(() -> {
               try {
                  this.II1Il11l111II11IIl("current_config", var5, var4, var2);
               } catch (Throwable var6x) {
                  l1l1I1I1II1Il1l1lI.rethrowFatal(var6x);
               }
            });
         } catch (Throwable var6) {
            l1l1I1I1II1Il1l1lI.rethrowFatal(var6);
         }
      });
   }

   private void l11I11lIII1I1() {
      if (GC.player != null && org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudAvatarApi() != null) {
         try {
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
               .CloudAvatarApi()
               .getDispatcher()
               .execute("binds list", org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudAvatarApi().getSource());
         } catch (Exception var2) {
         }
      }
   }

   public l1l1I1I1II1Il1l1lI PostRenderTickEvent(String var1) {
      if (var1 == null) {
         return null;
      }

      var1 = var1.replace("." + "Zenith".toLowerCase(), "");
      File var2 = new File(I1lIIl1I1l11l1IlIIII11lIlIll1, var1 + "." + "Zenith".toLowerCase());
      return var2.exists() ? new l1l1I1I1II1Il1l1lI(var1) : null;
   }

   public enum II1Il11l111II11IIl {
      IlI1Il111lIlIl11I,
      IlI111l11II1,
      I1II1II1IIIIl1lI1llIll1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IlllIlI {
      private final Set<String> I1lIIlI1I11I1ll1l11II1llI1lIl1;
      private final int Ill1I11IIIlII1;
      private final boolean IIIll1I1lI1lllIIIIl1lI;
      public static final ConfigManager.l1I1IlllIlI llll1I11IllIl1llII1IIlll1ll = new ConfigManager.l1I1IlllIlI(Set.of(), 0, false);
      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1lIIlI1I11I1ll1l11II1llI1lIl1, this.Ill1I11IIIlII1, this.IIIll1I1lI1lllIIIIl1lI);
      }

      public Set<String> l1IllIl1l1llIlI11I11Il1l1l1lI1() {
         return this.I1lIIlI1I11I1ll1l11II1llI1lIl1;
      }

      public boolean lIl1llIlIlllIl111() {
         return this.IIIll1I1lI1lllIIIIl1lI;
      }

      public l1I1IlllIlI(Set<String> var1, int var2, boolean var3) {
         this.I1lIIlI1I11I1ll1l11II1llI1lIl1 = var1;
         this.Ill1I11IIIlII1 = var2;
         this.IIIll1I1lI1lllIIIIl1lI = var3;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "enabled=" + this.I1lIIlI1I11I1ll1l11II1llI1lIl1 + ", " + "binds=" + this.Ill1I11IIIlII1 + ", " + "themes=" + this.IIIll1I1lI1lllIIIIl1lI + "]";
      }

      public int l11II1lIlIIIlll11lIII() {
         return this.Ill1I11IIIlII1;
      }
   }
}
