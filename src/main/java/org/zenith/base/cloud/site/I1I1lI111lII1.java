package org.zenith.base.cloud.site;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.text.Text;
import org.zenith.Il1II1lIlll11II1111II1;
import org.zenith.Module;

public final class I1I1lI111lII1 {
   public static final int I1llIl1Il1lIII = 4000;
   public static final int I1llIl1IlIlII = 15;
   public static final int IIIllIlIIIll11lll = 4000;
   private static final long IIlI1IIlllllI1IIl = 4L;
   private static final long lllII1IIllIIllIII1l1IIIIl1ll1 = 3000L;
   private static final long IlI1I111lIIll11 = 30000L;
   private static final long l11IIIIII111 = 8000L;
   private static final long lll1IlllI1lIIllll = 60000L;
   private static final long I1IlI1l1I111Ill = 180000L;
   private static final long lIIlllll1l1I11l1l11I1lII = 30000L;
   private static final int lllI11l11l11lIl111lII111 = 150;
   private static final I1I1lI111lII1 l1l1IIllI1IlIIlIII1l = new I1I1lI111lII1();
   private static final AtomicBoolean l111IllllI1ll1llI1ll = new AtomicBoolean();
   private static final Gson I1lIIlllIlI11ll = new Gson();
   private volatile List<I1I1lI111lII1.lIIl11l111lIIl1ll> I1II1llllIl1l1I1 = List.of();
   private volatile boolean III1Il1llIlIl11l1IlllI1Il;
   private volatile long l1Il1l11l1lII11l1l1I111I;
   private volatile long lII1I1llIlIlllII1lIlll1IlII;
   private final AtomicBoolean Illll1lIIllI1l11llI1Il11 = new AtomicBoolean();
   private volatile long ll11llllll11lI11l1II1l1;
   private volatile String lI1II1111I = "";
   private volatile List<I1I1lI111lII1.IllI1l1l1> lIlI11l1II1I1I11llIlIl111l1I = List.of();
   private volatile boolean Il1lIll11l1Il;
   private volatile long I111Il1Il1I1Il11111;
   private final AtomicBoolean l1IIlIIl1III11I = new AtomicBoolean();
   private volatile I1I1lI111lII1.l1lll11l1l ll11lllIIl11II11;
   private volatile long l1llI11ll11IlIlI1l1l1llI;
   private volatile long l1111I1l1l11l1l1l1II111l;
   private final AtomicBoolean I1II1I1I1111l1lI11 = new AtomicBoolean();
   private volatile String error = "";
   private volatile String IIIll1l1Illl11111Il1lI1lIII = "";
   private volatile String Il1lIIl11111IlI1IlII1 = "";
   private final AtomicInteger lI1l1I1l1l1Il = new AtomicInteger();
   private volatile long l11lIllllIIll111III11IIl;
   private volatile String owner = "";
   private volatile int l1lIlIl1llIl11IIllllIII111I1l1;
   private volatile boolean Illl1ll11lI1I;
   private volatile int IIllIIll11II1llI1II1l1lIlI1;
   private volatile int IIIl1IIIIIlIl;
   private volatile boolean II1I1IlI1I1I1;
   private final Map<Long, String> IIllllIIlll = new ConcurrentHashMap<>();
   private final Map<Long, Integer> l11II1l111lII1lI1I11l1III = new ConcurrentHashMap<>();
   private final Map<Long, Integer> l1111IIIllI1l1 = new ConcurrentHashMap<>();
   private volatile boolean IllIl1IIllIIIIl1I1I1l1I111;
   private final Object IlIlIII1IIl111l = new Object();
   private final Map<org.zenith.base.cloud.site.II1Il11l111II11IIl.l1I1IlllIlI, JsonObject> I1I1l1111IIIIlIII = Collections.synchronizedMap(
      new IdentityHashMap<>()
   );
   private static final int __avt = __aetherealVaultGate();

   public String ll1111Il1l1l1lII111() {
      return this.Il1lIIl11111IlI1IlII1;
   }

   private void IIIlI11IllIIlIllII1l1() {
      try {
         Path var1 = this.IIlIl1Il1IIIl();
         if (Files.isRegularFile(var1)) {
            Map var2 = (Map)I1lIIlllIlI11ll.fromJson(Files.readString(var1, StandardCharsets.UTF_8), (new TypeToken<Map<String, Integer>>() {
               private static final int __avt = 0;

               private static int __aetherealVaultGate() {
                  return 0;
               }
            }).getType());
            if (var2 != null) {
               var2.forEach((var1x, var2x) -> {
                  try {
                     this.l1111IIIllI1l1.put(Long.parseLong(var1x), var2x);
                  } catch (NumberFormatException var4) {
                  }
               });
            }
         }
      } catch (Exception var3) {
      }
   }

   private void ll11II1I1l1(String var1) {
      this.owner = var1;
      this.l1lIlIl1llIl11IIllllIII111I1l1++;
      this.I1II1llllIl1l1I1 = List.of();
      this.III1Il1llIlIl11l1IlllI1Il = false;
      this.l1Il1l11l1lII11l1l1I111I = 0L;
      this.lIlI11l1II1I1I11llIlIl111l1I = List.of();
      this.ll11llllll11lI11l1II1l1 = 0L;
      this.Il1lIll11l1Il = false;
      this.ll11lllIIl11II11 = null;
      this.l1llI11ll11IlIlI1l1l1llI = 0L;
      this.IIllllIIlll.clear();
      this.l11II1l111lII1lI1I11l1III.clear();
      this.I1I1l1111IIIIlIII.clear();
      org.zenith.base.cloud.site.II1Il11l111II11IIl.lI1Il1I111IIIlllIIlII();
      this.lI1l1I1l1l1Il.incrementAndGet();
   }

   public I1I1lI111lII1.l1lll11l1l lIIl11l111lIIl1ll(JsonObject var1) {
      return null;
   }

   public boolean lI1111l111111ll() {
      I1I1lI111lII1.lIIl11l111lIIl1ll var1 = this.ConfigManager(this.ll11llllll11lI11l1II1l1);
      return "CLOSED".equals(this.lI1II1111I) || var1 != null && var1.Globals();
   }

   public I1I1lI111lII1.lIIl11l111lIIl1ll ConfigManager(long var1) {
      for (I1I1lI111lII1.lIIl11l111lIIl1ll var4 : this.I1II1llllIl1l1I1) {
         if (var4.II1IIlIIll111() == var1) {
            return var4;
         }
      }

      return null;
   }

   private static String I1lIIII1III1lIlIl1l(Throwable var0) {
      Throwable var1 = var0;

      while (var1.getCause() != null && var1.getCause() != var1 && !(var1 instanceof org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI)) {
         var1 = var1.getCause();
      }

      String var2 = var1 instanceof org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI
         ? var1.getMessage()
         : org.zenith.base.cloud.site.l1IIl11lI.l1lll11l1l(var0);
      return var2 != null && !var2.isBlank() ? var2 : t("gui.support.error.network");
   }

   public void Il11I1lI1llll1I1111ll(long var1) {
      if (this.ll11llllll11lI11l1II1l1 != var1) {
         this.ll11llllll11lI11l1II1l1 = var1;
         this.lIlI11l1II1I1I11llIlIl111l1I = List.of();
         this.lI1II1111I = "";
         this.Il1lIll11l1Il = false;
         this.lI1l1I1l1l1Il.incrementAndGet();
      }

      this.I111Il1Il1I1Il11111 = 0L;
      if (var1 != 0L) {
         Thread.ofVirtual().start(() -> this.l11Il1Il1IIl(var1));
      }
   }

   public void IlIll11I1lll1II1llI1I1II() {
      this.l1Il1l11l1lII11l1l1I111I = 0L;
      this.l1llI11ll11IlIlI1l1l1llI = 0L;
      this.I111Il1Il1I1Il11111 = 0L;
      this.lII1I1llIlIlllII1lIlll1IlII = 0L;
      this.l1111I1l1l11l1l1l1II111l = 0L;
      Thread.ofVirtual().start(this::tick);
   }

   private void I1IlIlIlllI1III1l1l1I1l1IlI111() {
      if (!this.IllIl1IIllIIIIl1I1I1l1I111) {
         synchronized (this.IlIlIII1IIl111l) {
            if (!this.IllIl1IIllIIIIl1I1I1l1I111) {
               this.IIIlI11IllIIlIllII1l1();
               this.IllIl1IIllIIIIl1I1I1l1I111 = true;
            }
         }
      }
   }

   private static I1I1lI111lII1.l1lll11l1l l1l1I1I1II1Il1l1lI(JsonObject var0) {
      if (var0 == null) {
         return null;
      }

      LinkedHashMap var1 = new LinkedHashMap();
      JsonObject var2 = org.zenith.base.cloud.site.l1IIl11lI.l1lll11l1l(var0, "rates");
      if (var2 != null) {
         for (Entry var4 : var2.entrySet()) {
            var1.put((String)var4.getKey(), org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var2, (String)var4.getKey(), 0));
         }
      }

      JsonObject var10 = org.zenith.base.cloud.site.l1IIl11lI.l1lll11l1l(var0, "stats");
      I1I1lI111lII1.l1IIl11lI var11 = new I1I1lI111lII1.l1IIl11lI(
         org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var10, "pending", 0),
         org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var10, "accepted", 0),
         org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var10, "rejected", 0),
         org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var10, "duplicate", 0),
         org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var10, "total", 0)
      );
      ArrayList var5 = new ArrayList();
      JsonArray var6 = org.zenith.base.cloud.site.l1IIl11lI.lIIl11l111lIIl1ll(var0, "levels");
      if (var6 != null) {
         for (JsonElement var8 : var6) {
            if (var8.isJsonObject()) {
               JsonObject var9 = var8.getAsJsonObject();
               var5.add(
                  new I1I1lI111lII1.l1I1IlllIlI(
                     org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var9, "level", 0),
                     org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var9, "need", 0),
                     org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var9, "kind", "case"),
                     org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var9, "amount", 0),
                     org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var9, "label", ""),
                     org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var9, "milestone", false),
                     org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var9, "claimed", false),
                     org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var9, "claimable", false)
                  )
               );
            }
         }
      }

      return new I1I1lI111lII1.l1lll11l1l(
         org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var0, "season", 1),
         org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var0, "season_name", ""),
         org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var0, "coins", 0),
         org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var0, "level", 0),
         org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var0, "max_level", var5.size()),
         org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var0, "next_need", -1),
         Map.copyOf(var1),
         org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var0, "days_target", null),
         org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var0, "days_as_cases", false),
         org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var0, "days_per_case", 3),
         var11,
         List.copyOf(var5)
      );
   }

   public CompletableFuture<Void> l1I1IlllIlI(long var1, String var3, List<org.zenith.base.cloud.site.II1Il11l111II11IIl.l1I1IlllIlI> var4) {
      if (this.Illl1ll11lI1I) {
         return CompletableFuture.failedFuture(new org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI(t("gui.support.error.busy")));
      }

      this.Illl1ll11lI1I = true;
      this.error = "";
      this.lI1l1I1l1l1Il.incrementAndGet();
      return this.l11II1IIl1IIlIll1IIl(var4).thenCompose(var3x -> {
         JsonObject var4x = new JsonObject();
         var4x.addProperty("id", var1);
         var4x.addProperty("body", var3);
         var4x.add("attachments", var3x);
         return org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI("/ticket/reply", var4x);
      }).thenApply(var0 -> null).whenComplete((var4x, var5) -> {
         this.Illl1ll11lI1I = false;
         if (var5 != null) {
            this.error = I1lIIII1III1lIlIl1l(var5);
         } else {
            var4.forEach(this.I1I1l1111IIIIlIII::remove);
            this.I111Il1Il1I1Il11111 = 0L;
            Thread.ofVirtual().start(() -> this.l11Il1Il1IIl(var1));
            this.l1Il1l11l1lII11l1l1I111I = 0L;
         }

         this.lI1l1I1l1l1Il.incrementAndGet();
      });
   }

   public boolean II1Il11l111II11IIl(I1I1lI111lII1.lIIl11l111lIIl1ll var1) {
      if (var1 != null && var1.II1lI1l1llIl1II11() != null && !"user".equals(var1.II1lI1l1llIl1II11())) {
         this.I1IlIlIlllI1III1l1l1I1l1IlI111();
         Integer var2 = this.l1111IIIllI1l1.get(var1.II1IIlIIll111());
         return var2 == null ? var1.ll1IIIII1I11l11() > 1 : var1.ll1IIIII1I11l11() > var2;
      } else {
         return false;
      }
   }

   private void tick() {
      try {
         String var1 = Ill111IlI11l.l111IlI1l1lII1III1Il();
         if (var1.isEmpty()) {
            return;
         }

         if (!var1.equals(this.owner)) {
            this.ll11II1I1l1(var1);
         }

         long var2 = System.currentTimeMillis();
         boolean var4 = this.IlIl1llIlI11IllI11IIIII11l111I();
         boolean var5 = this.I1II1llllIl1l1I1.stream().anyMatch(I1I1lI111lII1.lIIl11l111lIIl1ll::pending);
         long var6 = var4 ? 30000L : 180000L;
         boolean var8 = !this.III1Il1llIlIl11l1IlllI1Il || var2 - this.l1Il1l11l1lII11l1l1I111I > var6;
         boolean var9 = var4 || !this.III1Il1llIlIl11l1IlllI1Il || var5;
         if (var8 && var9 && var2 - this.lII1I1llIlIlllII1lIlll1IlII > 30000L) {
            this.Il1Il1llIIl1lIlII11l11ll();
         }

         if (var4 && this.ll11llllll11lI11l1II1l1 != 0L && var2 - this.I111Il1Il1I1Il11111 > 8000L) {
            this.l11Il1Il1IIl(this.ll11llllll11lI11l1II1l1);
         }

         if (var4 && (this.ll11lllIIl11II11 == null || var2 - this.l1llI11ll11IlIlI1l1l1llI > 60000L) && var2 - this.l1111I1l1l11l1l1l1II111l > 30000L) {
            this.IllIlII1l1IIII11lllll1III1();
         }
      } catch (Throwable var10) {
      }
   }

   private Path IIlIl1Il1IIIl() {
      return org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().resolve("support-seen.json");
   }

   public int lllll1l1I11I1Il1111IIl1I111I() {
      return this.IIIl1IIIIIlIl;
   }

   public void I111Ill1lIllIIIl() {
      if (!this.Il1lIIl11111IlI1IlII1.isEmpty()) {
         this.Il1lIIl11111IlI1IlII1 = "";
         this.lI1l1I1l1l1Il.incrementAndGet();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static List<I1I1lI111lII1.IllI1l1l1> lIIl11l111lIIl1ll(JsonArray var0) {
      ArrayList var1 = new ArrayList();
      if (var0 == null) {
         return var1;
      }

      for (JsonElement var3 : var0) {
         if (var3.isJsonObject()) {
            JsonObject var4 = var3.getAsJsonObject();
            ArrayList var5 = new ArrayList();
            JsonArray var6 = org.zenith.base.cloud.site.l1IIl11lI.lIIl11l111lIIl1ll(var4, "attachments");
            if (var6 != null) {
               for (JsonElement var8 : var6) {
                  if (var8.isJsonObject()) {
                     JsonObject var9 = var8.getAsJsonObject();
                     var5.add(
                        new I1I1lI111lII1.II1Il11l111II11IIl(
                           org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var9, "filename", "file"),
                           org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var9, "mime", ""),
                           org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var9, "size", 0),
                           org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var9, "stored_path", "")
                        )
                     );
                  }
               }
            }

            var1.add(
               new I1I1lI111lII1.IllI1l1l1(
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "id", 0),
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "seq_id", 0),
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "kind", "user"),
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "author_name", ""),
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "body", ""),
                  List.copyOf(var5),
                  org.zenith.base.cloud.site.l1IIl11lI.I111lIlIIll1III1IIII1(org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "created_at", ""))
               )
            );
         }
      }

      return var1;
   }

   public boolean I1lI1111lIIIIlIIlI1IIIlIII1I() {
      return this.Il1lIll11l1Il;
   }

   public List<I1I1lI111lII1.IllI1l1l1> II1IlllIIl11l() {
      return this.lIlI11l1II1I1I11llIlIl111l1I;
   }

   public String error() {
      return this.error;
   }

   public static I1I1lI111lII1 l11IlII1111I1IlIll11llll11lI1() {
      if (__avt == 23070) {
         return l1l1IIllI1IlIIlIII1l;
      } else {
         throw new IllegalStateException();
      }
   }

   private void l11Il1Il1IIl(long var1) {
      if (this.l1IIlIIl1III11I.compareAndSet(false, true)) {
         int var3 = this.l1lIlIl1llIl11IIllllIII111I1l1;
         JsonObject var4 = new JsonObject();
         var4.addProperty("id", var1);
         org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI("/ticket/get", var4).whenComplete((var4x, var5) -> {
            this.l1IIlIIl1III11I.set(false);
            this.I111Il1Il1I1Il11111 = System.currentTimeMillis();
            long var6 = this.ll11llllll11lI11l1II1l1;
            if (var3 == this.l1lIlIl1llIl11IIllllIII111I1l1 && var6 != 0L && var6 != var1) {
               Thread.ofVirtual().start(() -> this.l11Il1Il1IIl(var6));
            } else if (var3 == this.l1lIlIl1llIl11IIllllIII111I1l1 && this.ll11llllll11lI11l1II1l1 == var1) {
               if (var5 != null) {
                  if (!this.Il1lIll11l1Il) {
                     this.error = I1lIIII1III1lIlIl1l(var5);
                     this.lI1l1I1l1l1Il.incrementAndGet();
                  }
               } else {
                  JsonObject var8 = org.zenith.base.cloud.site.l1IIl11lI.l1lll11l1l(var4x, "ticket");
                  List var9 = lIIl11l111lIIl1ll(org.zenith.base.cloud.site.l1IIl11lI.lIIl11l111lIIl1ll(var8, "messages"));
                  String var10 = org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var8, "state", "");
                  boolean var11 = var9.size() != this.lIlI11l1II1I1I11llIlIl111l1I.size() || !this.Il1lIll11l1Il || !var10.equals(this.lI1II1111I);
                  I1I1lI111lII1.lIIl11l111lIIl1ll var12 = this.ConfigManager(var1);
                  if ("CLOSED".equals(var10) && var12 != null && !var12.Globals()) {
                     this.l1Il1l11l1lII11l1l1I111I = 0L;
                  }

                  this.lI1II1111I = var10;
                  this.lIlI11l1II1I1I11llIlIl111l1I = List.copyOf(var9);
                  this.Il1lIll11l1Il = true;
                  if (!var9.isEmpty()) {
                     this.l1I1IlllIlI(var1, ((I1I1lI111lII1.IllI1l1l1)var9.get(var9.size() - 1)).BcCamera2RotationConfig());
                  }

                  if (var11) {
                     this.lI1l1I1l1l1Il.incrementAndGet();
                  }
               }
            }
         });
      }
   }

   public static void start() {
      if (__avt == 23070) {
         if (l111IllllI1ll1llI1ll.compareAndSet(false, true)) {
            ScheduledExecutorService var0 = Executors.newSingleThreadScheduledExecutor(var0x -> {
               Thread var1 = new Thread(var0x, "zenith-site-support");
               var1.setDaemon(true);
               return var1;
            });
            var0.scheduleWithFixedDelay(l1l1IIllI1IlIIlIII1l::tick, 2L, 4L, TimeUnit.SECONDS);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void Il1Il1llIIl1lIlII11l11ll() {
      if (this.Illll1lIIllI1l11llI1Il11.compareAndSet(false, true)) {
         int var1 = this.l1lIlIl1llIl11IIllllIII111I1l1;
         org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI("/bugreport/list", new JsonObject()).whenComplete((var2, var3) -> {
            this.Illll1lIIllI1l11llI1Il11.set(false);
            if (var1 == this.l1lIlIl1llIl11IIllllIII111I1l1) {
               if (var3 != null) {
                  this.lII1I1llIlIlllII1lIlll1IlII = System.currentTimeMillis();
                  if (!this.III1Il1llIlIl11l1IlllI1Il) {
                     this.IIIll1l1Illl11111Il1lI1lIII = I1lIIII1III1lIlIl1l(var3);
                     this.lI1l1I1l1l1Il.incrementAndGet();
                  }
               } else {
                  this.IIIll1l1Illl11111Il1lI1lIII = "";
                  List var4 = l1lll11l1l(org.zenith.base.cloud.site.l1IIl11lI.lIIl11l111lIIl1ll(var2, "reports"));
                  boolean var5 = !this.III1Il1llIlIl11l1IlllI1Il;
                  this.I1II1llllIl1l1I1 = List.copyOf(var4);
                  this.III1Il1llIlIl11l1IlllI1Il = true;
                  this.l1Il1l11l1lII11l1l1I111I = System.currentTimeMillis();
                  this.lII1I1llIlIlllII1lIlll1IlII = 0L;
                  this.l1I1IlllIlI(var4, var5);
                  this.lI1l1I1l1l1Il.incrementAndGet();
               }
            }
         });
      }
   }

   public static JsonObject l1lII1IllIII() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      JsonObject var1 = new JsonObject();
      var1.addProperty("version", "Zenith 3.5");
      var1.addProperty("mc", var0.getGameVersion());
      ServerInfo var2 = var0.getCurrentServerEntry();
      var1.addProperty("server", var2 != null ? var2.address : (var0.isInSingleplayer() ? "singleplayer" : (var0.world != null ? "world" : "menu")));
      var1.addProperty("os", System.getProperty("os.name", "") + " " + System.getProperty("os.version", ""));
      var1.addProperty("java", System.getProperty("java.version", ""));

      try {
         var1.addProperty("gpu", RenderSystem.getDevice().getRenderer());
      } catch (Throwable var10) {
      }

      Runtime var3 = Runtime.getRuntime();
      long var4 = var3.totalMemory() - var3.freeMemory() >> 20;
      var1.addProperty("memory", var4 + " / " + (var3.maxMemory() >> 20) + " MB");
      var1.addProperty("fps", var0.getCurrentFps());
      org.zenith.II1Il11l111II11IIl var6 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
      if (var6 != null && var6.lIIl11l111lIIl1ll() != null) {
         String var7 = var6.lIIl11l111lIIl1ll().I1IIlI1l11IllIl();
         if (var7 != null) {
            var1.addProperty("lang", var7);
         }
      }

      JsonArray var11 = new JsonArray();
      if (var6 != null && var6.l1IIl11lI() != null) {
         for (Module var9 : var6.l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1()) {
            if (var9.isEnabled() && var11.size() < 150) {
               var11.add(var9.getName());
            }
         }
      }

      var1.add("modules", var11);
      return var1;
   }

   private static String t(String var0) {
      org.zenith.II1Il11l111II11IIl var1 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
      return var1 != null && var1.lIIl11l111lIIl1ll() != null ? var1.lIIl11l111lIIl1ll().translate(var0) : var0;
   }

   public boolean ll11lIllIlI1IlI1I111111IlIlIll() {
      return Ill111IlI11l.llIII11l1lllIl();
   }

   public I1I1lI111lII1.l1lll11l1l I11IlIlI1II111IIIlIIlI1l() {
      return this.ll11lllIIl11II11;
   }

   public CompletableFuture<String> II1Il11l111II11IIl(Integer var1) {
      if (this.II1I1IlI1I1I1) {
         return CompletableFuture.failedFuture(new org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI(t("gui.support.error.busy")));
      }

      this.II1I1IlI1I1I1 = true;
      this.lI1l1I1l1l1Il.incrementAndGet();
      JsonObject var2 = new JsonObject();
      if (var1 != null) {
         var2.addProperty("level", var1);
      }

      return org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI("/bugreport/pass/claim", var2).thenApply(var1x -> {
         I1I1lI111lII1.l1lll11l1l var2x = l1l1I1I1II1Il1l1lI(org.zenith.base.cloud.site.l1IIl11lI.l1lll11l1l(var1x, "data"));
         if (var2x != null) {
            this.ll11lllIIl11II11 = var2x;
            this.l1llI11ll11IlIlI1l1l1llI = System.currentTimeMillis();
         }

         JsonArray var3 = org.zenith.base.cloud.site.l1IIl11lI.lIIl11l111lIIl1ll(var1x, "granted");
         if (var3 != null) {
            for (JsonElement var5 : var3) {
               if (var5.isJsonObject() && "days".equals(org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var5.getAsJsonObject(), "kind", ""))) {
                  Animation.lI111l1I1IlI111111ll1IIII1();
                  break;
               }
            }
         }

         return org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var1x, "message", "");
      }).whenComplete((var1x, var2x) -> {
         this.II1I1IlI1I1I1 = false;
         if (var2x != null) {
            this.Il1lIIl11111IlI1IlII1 = I1lIIII1III1lIlIl1l(var2x);
            this.l1llI11ll11IlIlI1l1l1llI = 0L;
         } else {
            this.Il1lIIl11111IlI1IlII1 = "";
         }

         this.lI1l1I1l1l1Il.incrementAndGet();
      });
   }

   private boolean IlIl1llIlI11IllI11IIIII11l111I() {
      return System.currentTimeMillis() - this.l11lIllllIIll111III11IIl < 3000L;
   }

   public void ll1ll1l11l1lllIIIIl1() {
      this.ll11llllll11lI11l1II1l1 = 0L;
      this.lI1II1111I = "";
      this.lIlI11l1II1I1I11llIlIl111l1I = List.of();
      this.Il1lIll11l1Il = false;
      this.lI1l1I1l1l1Il.incrementAndGet();
   }

   public int I1lII1l11IIIlI() {
      return this.IIllIIll11II1llI1II1l1lIlI1;
   }

   public void lIIIl1IllIlIIll1II() {
      long var1 = System.currentTimeMillis();
      boolean var3 = var1 - this.l11lIllllIIll111III11IIl > 3000L;
      this.l11lIllllIIll111III11IIl = var1;
      if (var3) {
         this.l1Il1l11l1lII11l1l1I111I = 0L;
         this.l1llI11ll11IlIlI1l1l1llI = 0L;
         this.I111Il1Il1I1Il11111 = 0L;
         Thread.ofVirtual().start(this::tick);
      }
   }

   private I1I1lI111lII1() {
   }

   public boolean I1lIIIll1lIIl1IllllIlIll11() {
      return this.Illl1ll11lI1I;
   }

   public int revision() {
      return this.lI1l1I1l1l1Il.get();
   }

   private static List<I1I1lI111lII1.lIIl11l111lIIl1ll> l1lll11l1l(JsonArray var0) {
      ArrayList var1 = new ArrayList();
      if (var0 == null) {
         return var1;
      }

      for (JsonElement var3 : var0) {
         if (var3.isJsonObject()) {
            JsonObject var4 = var3.getAsJsonObject();
            var1.add(
               new I1I1lI111lII1.lIIl11l111lIIl1ll(
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "id", 0),
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "ticket_id", 0),
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "module", "?"),
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "subject", ""),
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "status", "pending"),
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "severity", null),
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "coins", 0),
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "review_note", null),
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "ticket_state", "OPEN"),
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "last_seq", 0),
                  org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "last_kind", null),
                  org.zenith.base.cloud.site.l1IIl11lI.I111lIlIIll1III1IIII1(org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "created_at", "")),
                  org.zenith.base.cloud.site.l1IIl11lI.I111lIlIIll1III1IIII1(org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "reviewed_at", "")),
                  org.zenith.base.cloud.site.l1IIl11lI.I111lIlIIll1III1IIII1(
                     org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var4, "last_message_at", "")
                  )
               )
            );
         }
      }

      return var1;
   }

   public boolean l1II1Illll1() {
      return this.III1Il1llIlIl11l1IlllI1Il;
   }

   public CompletableFuture<Long> II1Il11l111II11IIl(
      String var1, String var2, List<org.zenith.base.cloud.site.II1Il11l111II11IIl.l1I1IlllIlI> var3, JsonObject var4
   ) {
      if (this.Illl1ll11lI1I) {
         return CompletableFuture.failedFuture(new org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI(t("gui.support.error.busy")));
      }

      this.Illl1ll11lI1I = true;
      this.error = "";
      this.lI1l1I1l1l1Il.incrementAndGet();
      String var5 = UUID.randomUUID().toString();
      return org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI("/bugreport/precheck", new JsonObject())
         .thenCompose(var2x -> this.l11II1IIl1IIlIll1IIl(var3))
         .thenCompose(var4x -> {
            JsonObject var5x = new JsonObject();
            var5x.addProperty("module", var1);
            var5x.addProperty("body", var2);
            var5x.add("context", var4);
            var5x.add("attachments", var4x);
            var5x.addProperty("request_id", var5);
            return org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI("/bugreport/create", var5x);
         })
         .thenApply(var0 -> (long)org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var0, "ticket_id", 0))
         .whenComplete((var2x, var3x) -> {
            this.Illl1ll11lI1I = false;
            if (var3x != null) {
               this.error = I1lIIII1III1lIlIl1l(var3x);
            } else if (var2x != null && var2x > 0L) {
               var3.forEach(this.I1I1l1111IIIIlIII::remove);
               this.IIllllIIlll.put(var2x, "pending");
               this.l11II1l111lII1lI1I11l1III.put(var2x, 1);
               this.l1I1IlllIlI(var2x, 1);
               this.Il11I1lI1llll1I1111ll(var2x);
               this.l1Il1l11l1lII11l1l1I111I = 0L;
               this.l1llI11ll11IlIlI1l1l1llI = 0L;
               Thread.ofVirtual().start(this::Il1Il1llIIl1lIlII11l11ll);
            }

            this.lI1l1I1l1l1Il.incrementAndGet();
         });
   }

   private void l1I1IlllIlI(long var1, int var3) {
      this.I1IlIlIlllI1III1l1l1I1l1IlI111();
      synchronized (this.IlIlIII1IIl111l) {
         Integer var5 = this.l1111IIIllI1l1.get(var1);
         if (var5 != null && var5 >= var3) {
            return;
         }

         this.l1111IIIllI1l1.put(var1, var3);
         HashMap var6 = new HashMap();
         this.l1111IIIllI1l1.forEach((var1x, var2) -> var6.put(String.valueOf(var1x), var2));

         try {
            Files.createDirectories(this.IIlIl1Il1IIIl().getParent());
            Files.writeString(this.IIlIl1Il1IIIl(), I1lIIlllIlI11ll.toJson(var6), StandardCharsets.UTF_8);
         } catch (Exception var9) {
         }
      }

      this.lI1l1I1l1l1Il.incrementAndGet();
   }

   private void IllIlII1l1IIII11lllll1III1() {
      if (this.I1II1I1I1111l1lI11.compareAndSet(false, true)) {
         int var1 = this.l1lIlIl1llIl11IIllllIII111I1l1;
         org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI("/bugreport/pass", new JsonObject()).whenComplete((var2, var3) -> {
            this.I1II1I1I1111l1lI11.set(false);
            if (var1 == this.l1lIlIl1llIl11IIllllIII111I1l1) {
               if (var3 != null) {
                  this.l1111I1l1l11l1l1l1II111l = System.currentTimeMillis();
                  if (this.ll11lllIIl11II11 == null) {
                     this.Il1lIIl11111IlI1IlII1 = I1lIIII1III1lIlIl1l(var3);
                     this.lI1l1I1l1l1Il.incrementAndGet();
                  }
               } else {
                  I1I1lI111lII1.l1lll11l1l var4 = l1l1I1I1II1Il1l1lI(org.zenith.base.cloud.site.l1IIl11lI.l1lll11l1l(var2, "data"));
                  if (var4 != null) {
                     this.ll11lllIIl11II11 = var4;
                     this.Il1lIIl11111IlI1IlII1 = "";
                  }

                  this.l1llI11ll11IlIlI1l1l1llI = System.currentTimeMillis();
                  this.l1111I1l1l11l1l1l1II111l = 0L;
                  this.lI1l1I1l1l1Il.incrementAndGet();
               }
            }
         });
      }
   }

   private CompletableFuture<JsonArray> l11II1IIl1IIlIll1IIl(List<org.zenith.base.cloud.site.II1Il11l111II11IIl.l1I1IlllIlI> var1) {
      List var2 = List.copyOf(var1);
      this.IIIl1IIIIIlIl = var2.size();
      this.IIllIIll11II1llI1II1l1lIlI1 = 0;
      CompletableFuture var3 = CompletableFuture.completedFuture(new JsonArray());

      for (org.zenith.base.cloud.site.II1Il11l111II11IIl.l1I1IlllIlI var5 : var2) {
         var3 = var3.thenCompose(
            var2x -> {
               JsonObject var3x = this.I1I1l1111IIIIlIII.get(var5);
               if (var3x != null) {
                  var2x.add(var3x);
                  this.IIllIIll11II1llI1II1l1lIlI1++;
                  return CompletableFuture.completedFuture(var2x);
               } else {
                  return org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(
                        "/ticket/upload", var5.name(), var5.Module(), var5.ModuleInfo()
                     )
                     .thenApply(var3xx -> {
                        JsonObject var4 = org.zenith.base.cloud.site.l1IIl11lI.l1lll11l1l(var3xx, "attachment");
                        if (var4 == null) {
                           throw new org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI(t("gui.support.error.upload"));
                        }

                        this.I1I1l1111IIIIlIII.put(var5, var4);
                        var2x.add(var4);
                        this.IIllIIll11II1llI1II1l1lIlI1++;
                        this.lI1l1I1l1l1Il.incrementAndGet();
                        return (JsonArray)var2x;
                     });
               }
            }
         );
      }

      return var3;
   }

   public void l11l1IIlIlIl1l1llIl1Illl1() {
      if (!this.error.isEmpty()) {
         this.error = "";
         this.lI1l1I1l1l1Il.incrementAndGet();
      }
   }

   public String IlII11Il1lIllI1II() {
      return this.IIIll1l1Illl11111Il1lI1lIII;
   }

   public int I1lllI1I1IIl1l1() {
      int var1 = 0;

      for (I1I1lI111lII1.lIIl11l111lIIl1ll var3 : this.I1II1llllIl1l1I1) {
         if (this.II1Il11l111II11IIl(var3)) {
            var1++;
         }
      }

      return var1;
   }

   private void l1I1IlllIlI(List<I1I1lI111lII1.lIIl11l111lIIl1ll> var1, boolean var2) {
      ArrayList var3 = new ArrayList();

      for (I1I1lI111lII1.lIIl11l111lIIl1ll var5 : var1) {
         String var6 = this.IIllllIIlll.put(var5.II1IIlIIll111(), var5.l1II1IlIlIlIlI11I1());
         Integer var7 = this.l11II1l111lII1lI1I11l1III.put(var5.II1IIlIIll111(), var5.ll1IIIII1I11l11());
         if (!var2) {
            if ("pending".equals(var6) && !var5.pending()) {
               var3.add(
                  switch (var5.l1II1IlIlIlIlI11I1()) {
                     case "accepted" -> t("gui.support.notify.accepted")
                        .replace("{id}", String.valueOf(var5.II1IIlIIll111()))
                        .replace("{coins}", String.valueOf(var5.IIl1Ill1lIII1I11lIl1l1IIIl()));
                     case "duplicate" -> t("gui.support.notify.duplicate").replace("{id}", String.valueOf(var5.II1IIlIIll111()));
                     default -> t("gui.support.notify.rejected").replace("{id}", String.valueOf(var5.II1IIlIIll111()));
                  }
               );
               if ("accepted".equals(var5.l1II1IlIlIlIlI11I1())) {
                  this.l1llI11ll11IlIlI1l1l1llI = 0L;
               }
            } else if (var7 != null
               && var5.ll1IIIII1I11l11() > var7
               && "staff".equals(var5.II1lI1l1llIl1II11())
               && (!this.IlIl1llIlI11IllI11IIIII11l111I() || this.ll11llllll11lI11l1II1l1 != var5.II1IIlIIll111())) {
               var3.add(t("gui.support.notify.reply").replace("{id}", String.valueOf(var5.II1IIlIIll111())));
            }
         }
      }

      if (!var3.isEmpty()) {
         MinecraftClient.getInstance().execute(() -> {
            for (String var2x : var3) {
               Il1II1lIlll11II1111II1.l1IllIIlIIl11l1I1IlI1IIl11Il1l().II1Il11l111II11IIl("i", Text.literal(var2x), 5000L);
            }

            org.zenith.II1Il11l111II11IIl var3x = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
            if (var3x != null && var3x.Animation() != null) {
               var3x.Animation().IlIlIIl1ll11();
            }
         });
      }
   }

   public List<I1I1lI111lII1.lIIl11l111lIIl1ll> IIl1III1I1IlllI1IlIllII1l1lIll() {
      return this.I1II1llllIl1l1I1;
   }

   public boolean l1l1I1I1lIIlIl() {
      return this.II1I1IlI1I1I1;
   }

   public long l1l11l1I1l1II1llII1I11() {
      return this.ll11llllll11lI11l1II1l1;
   }

   public static final class II1Il11l111II11IIl {
      private final String l1ll1llI1ll1Il11l111ll111l1111;
      private final String l11l1ll111;
      private final long lIl1llI11IlII1Il;
      private final String lllIl11IIIlIIlI1;
      private static final int __avt = 23070;

      public II1Il11l111II11IIl(String var1, String var2, long var3, String var5) {
         this.l1ll1llI1ll1Il11l111ll111l1111 = var1;
         this.l11l1ll111 = var2;
         this.lIl1llI11IlII1Il = var3;
         this.lllIl11IIIlIIlI1 = var5;
      }

      public boolean Setting() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.l11l1ll111 != null && this.l11l1ll111.startsWith("image/");
         }
      }

      public String lI1Il11l1I11lI1lI111I() {
         return this.lllIl11IIIlIIlI1;
      }

      public String Module() {
         return this.l11l1ll111;
      }

      public String lIIII11lIIl1() {
         return this.l1ll1llI1ll1Il11l111ll111l1111;
      }

      public long size() {
         return this.lIl1llI11IlII1Il;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "filename=" + this.l1ll1llI1ll1Il11l111ll111l1111 + ", " + "mime=" + this.l11l1ll111 + ", " + "size=" + this.lIl1llI11IlII1Il + ", " + "storedPath=" + this.lllIl11IIIlIIlI1 + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class IllI1l1l1 {
      private final long l1l1Il111I1;
      private final int l1I11I1Il1IIll1IlllIllIl11l;
      private final String Ill1I1I11IlI11lI11l;
      private final String lI1l11Il111IIllIII1l1;
      private final String I1l1Illl1l11;
      private final List<I1I1lI111lII1.II1Il11l111II11IIl> ll1Il11I1I1IlIl;
      private final long l1lllI1lIIII1l;
      private static final int __avt = 23070;

      public long lIllIIIll11llIlll1ll1l() {
         return this.l1l1Il111I1;
      }

      public long Ill11lI1lIlllIl() {
         return this.l1lllI1lIIII1l;
      }

      public IllI1l1l1(long var1, int var3, String var4, String var5, String var6, List<I1I1lI111lII1.II1Il11l111II11IIl> var7, long var8) {
         this.l1l1Il111I1 = var1;
         this.l1I11I1Il1IIll1IlllIllIl11l = var3;
         this.Ill1I1I11IlI11lI11l = var4;
         this.lI1l11Il111IIllIII1l1 = var5;
         this.I1l1Illl1l11 = var6;
         this.ll1Il11I1I1IlIl = var7;
         this.l1lllI1lIIII1l = var8;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int BcCamera2RotationConfig() {
         return this.l1I11I1Il1IIll1IlllIllIl11l;
      }

      public String author() {
         return this.lI1l11Il111IIllIII1l1;
      }

      public List<I1I1lI111lII1.II1Il11l111II11IIl> I1I111ll() {
         return this.ll1Il11I1I1IlIl;
      }

      public boolean l1I11III1lllIII1l() {
         if (__avt == 23070) {
            return "system".equals(this.Ill1I1I11IlI11lI11l);
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean IlIl1I1IIllI11lIlIl_R1() {
         return false;
      }

      public String body() {
         return this.I1l1Illl1l11;
      }

      public boolean mine() {
         if (__avt == 23070) {
            return "user".equals(this.Ill1I1I11IlI11lI11l);
         } else {
            throw new IllegalStateException();
         }
      }

      public String kind() {
         return this.Ill1I1I11IlI11lI11l;
      }
   }

   public static final class l1I1IlllIlI {
      private final int lI1lI1II1l;
      private final int III1III1l;
      private final String III1IIII111l;
      private final int IlI1ll1l11IlllI111lIlIll111llI;
      private final String I1II1IlI1I1ll1l1I11I1ll1;
      private final boolean lllII1l1IlI1l;
      private final boolean ll1II1l1lII11IlII1;
      private final boolean l11l111lIlIl1llI1Il1I1Il;
      private static final int __avt = 23070;

      public boolean I1111lII1IIl1Il1I1lIIIlI11llI() {
         return this.lllII1l1IlI1l;
      }

      public l1I1IlllIlI(int var1, int var2, String var3, int var4, String var5, boolean var6, boolean var7, boolean var8) {
         this.lI1lI1II1l = var1;
         this.III1III1l = var2;
         this.III1IIII111l = var3;
         this.IlI1ll1l11IlllI111lIlIll111llI = var4;
         this.I1II1IlI1I1ll1l1I11I1ll1 = var5;
         this.lllII1l1IlI1l = var6;
         this.ll1II1l1lII11IlII1 = var7;
         this.l11l111lIlIl1llI1Il1I1Il = var8;
      }

      public String kind() {
         return this.III1IIII111l;
      }

      public int I1l1I1IIIIl111I1Ill1ll1lI111I() {
         return this.IlI1ll1l11IlllI111lIlIll111llI;
      }

      public boolean Rotation() {
         return this.l11l111lIlIl1llI1Il1I1Il;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String label() {
         return this.I1II1IlI1I1ll1l1I11I1ll1;
      }

      public int SimulatedPlayerInput() {
         return this.III1III1l;
      }

      public boolean IIlI1lI1lI1Il1l111lIl111IIlll() {
         return this.ll1II1l1lII11IlII1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lI1lI1II1l, this.III1III1l, this.III1IIII111l, this.IlI1ll1l11IlllI111lIlIll111llI, this.I1II1IlI1I1ll1l1I11I1ll1, this.lllII1l1IlI1l, this.ll1II1l1lII11IlII1, this.l11l111lIlIl1llI1Il1I1Il);
      }

      private void toString() {
      }

      public final String toString_R1() {
         return "l1I1IlllIlI[" + "level=" + this.lI1lI1II1l + ", " + "need=" + this.III1III1l + ", " + "kind=" + this.III1IIII111l + ", " + "amount=" + this.IlI1ll1l11IlllI111lIlIll111llI + ", " + "label=" + this.I1II1IlI1I1ll1l1I11I1ll1 + ", " + "milestone=" + this.lllII1l1IlI1l + ", " + "claimed=" + this.ll1II1l1lII11IlII1 + ", " + "claimable=" + this.l11l111lIlIl1llI1Il1I1Il + "]";
      }

      public int IIl11I11lI1lI() {
         return this.lI1lI1II1l;
      }
   }

   public static final class l1IIl11lI {
      private final int Il1111l11l11I11lIIl1I11;
      private final int I1l1l1I1I11llII11l;
      private final int l1IIl1IIl1lIlll;
      private final int I1I1IIII1I1II1lll11l1l1lIIlI1;
      private final int I1IllI1l1lIIII;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int llIIII1Il1IIIIlI111ll1lIIlll() {
         return this.Il1111l11l11I11lIIl1I11;
      }

      @Override
      public final String toString() {
         return "l1IIl11lI[" + "pending=" + this.Il1111l11l11I11lIIl1I11 + ", " + "accepted=" + this.I1l1l1I1I11llII11l + ", " + "rejected=" + this.l1IIl1IIl1lIlll + ", " + "duplicate=" + this.I1I1IIII1I1II1lll11l1l1lIIlI1 + ", " + "total=" + this.I1IllI1l1lIIII + "]";
      }

      public int IllI1I1IIIllllI() {
         return this.I1IllI1l1lIIII;
      }

      public l1IIl11lI(int var1, int var2, int var3, int var4, int var5) {
         this.Il1111l11l11I11lIIl1I11 = var1;
         this.I1l1l1I1I11llII11l = var2;
         this.l1IIl1IIl1lIlll = var3;
         this.I1I1IIII1I1II1lll11l1l1lIIlI1 = var4;
         this.I1IllI1l1lIIII = var5;
      }

      public int Il1Il1lIIl11I1lIlIlI1llll() {
         return this.l1IIl1IIl1lIlll;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Il1111l11l11I11lIIl1I11, this.I1l1l1I1I11llII11l, this.l1IIl1IIl1lIlll, this.I1I1IIII1I1II1lll11l1l1lIIlI1, this.I1IllI1l1lIIII);
      }

      public int IIIll1lIIllllIl11I1lllI1I1l() {
         return this.I1l1l1I1I11llII11l;
      }

      public int l1l11lll1IIIlll11I1IIlI() {
         return this.I1I1IIII1I1II1lll11l1l1lIIlI1;
      }
   }

   public static final class l1lll11l1l {
      private final int I1lllI1I1II11I;
      private final String Ill1I11IIIlllIIllII1lIl;
      private final int II1ll1I11l1lIl11111IlII;
      private final int II1I1I1lIIl1l1IllI1111l1lII;
      private final int I11I1llll11IIl1IIl1I1ll1I1I1l1;
      private final int lIl1l1l11ll1lI1I1I;
      private final Map<String, Integer> l1IlI1llIllIIII11III11I1llI1I;
      private final String IlIl1I1lII1IllllllIIlIIIll11;
      private final boolean lll1I1lIlIlIl1I1lllllII11lI;
      private final int l1IlI1Ill1IlIIl1l1111l1lII1111;
      private final I1I1lI111lII1.l1IIl11lI lII111l1lIIIl;
      private final List<I1I1lI111lII1.l1I1IlllIlI> lI111IlI11;
      private static final int __avt = 23070;

      public l1lll11l1l(
         int var1,
         String var2,
         int var3,
         int var4,
         int var5,
         int var6,
         Map<String, Integer> var7,
         String var8,
         boolean var9,
         int var10,
         I1I1lI111lII1.l1IIl11lI var11,
         List<I1I1lI111lII1.l1I1IlllIlI> var12
      ) {
         this.I1lllI1I1II11I = var1;
         this.Ill1I11IIIlllIIllII1lIl = var2;
         this.II1ll1I11l1lIl11111IlII = var3;
         this.II1I1I1lIIl1l1IllI1111l1lII = var4;
         this.I11I1llll11IIl1IIl1I1ll1I1I1l1 = var5;
         this.lIl1l1l11ll1lI1I1I = var6;
         this.l1IlI1llIllIIII11III11I1llI1I = var7;
         this.IlIl1I1lII1IllllllIIlIIIll11 = var8;
         this.lll1I1lIlIlIl1I1lllllII11lI = var9;
         this.l1IlI1Ill1IlIIl1l1111l1lII1111 = var10;
         this.lII111l1lIIIl = var11;
         this.lI111IlI11 = var12;
      }

      public int IIl1Ill1lIII1I11lIl1l1IIIl() {
         return this.II1ll1I11l1lIl11111IlII;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int IIIIIIlIll1I1II1lIlI() {
         return this.l1IlI1Ill1IlIIl1l1111l1lII1111;
      }

      public int IlIl11llIl1l11l111IIlllllI() {
         return this.I1lllI1I1II11I;
      }

      public Map<String, Integer> l1l1IIIIlI11llI() {
         return this.l1IlI1llIllIIII11III11I1llI1I;
      }

      public int Il11lII1II1I() {
         return this.I11I1llll11IIl1IIl1I1ll1I1I1l1;
      }

      public List<I1I1lI111lII1.l1I1IlllIlI> IIIlIl1l1IlIl() {
         return this.lI111IlI11;
      }

      public I1I1lI111lII1.l1IIl11lI l1IIIllI1Ill11111l11l1I() {
         return this.lII111l1lIIIl;
      }

      public int lIIlIllIIll1() {
         if (__avt == 23070) {
            int var1 = 0;

            for (I1I1lI111lII1.l1I1IlllIlI var3 : this.lI111IlI11) {
               if (var3.Rotation()) {
                  var1++;
               }
            }

            return var1;
         } else {
            throw new IllegalStateException();
         }
      }

      public String IIlI11l1lll1l1II1() {
         return this.Ill1I11IIIlllIIllII1lIl;
      }

      public String llI11lIll1I11ll1lII() {
         return this.IlIl1I1lII1IllllllIIlIIIll11;
      }

      public boolean AutoWardenManager() {
         return this.lll1I1lIlIlIl1I1lllllII11lI;
      }

      public int IIlIIllIIlIIlIIIl() {
         if (__avt == 23070) {
            int var1 = 0;

            for (I1I1lI111lII1.l1I1IlllIlI var3 : this.lI111IlI11) {
               if (var3.SimulatedPlayerInput() <= this.II1ll1I11l1lIl11111IlII) {
                  var1 = var3.SimulatedPlayerInput();
               }
            }

            return var1;
         } else {
            throw new IllegalStateException();
         }
      }

      public String equals() {
         return null;
      }

      public int IIl11I11lI1lI() {
         return this.II1I1I1lIIl1l1IllI1111l1lII;
      }

      public int lIlll11l11l1l11lll111I1IllI() {
         return this.lIl1l1l11ll1lI1I1I;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final long III1lI1l1lIl;
      private final long l1I111I111l1;
      private final String module;
      private final String l1l1l11IllIIl1l1I1llI1l;
      private final String l1Il111lIlI;
      private final String lI1lI1llIlll1Il1lII1I1l;
      private final int ll1IlIIll11II11II1111;
      private final String l11Il1IlllIllI;
      private final String l11l1I1II11I1I1ll1l111II11I;
      private final int I1IIIlI11Il1;
      private final String lastKind;
      private final long I1l11I1lllI1I1l1I1Ill1I1Il;
      private final long IlIlI1llII1IIlII1IIlIlIllIII;
      private final long IllllllIl1Il;
      private static final int __avt = 23070;

      public String l1II1IlIlIlIlI11I1() {
         return this.l1Il111lIlI;
      }

      public long IlI11lIIlIl1Il1I1lI() {
         return this.IllllllIl1Il;
      }

      public long lIllIIIll11llIlll1ll1l() {
         return this.III1lI1l1lIl;
      }

      public String I11lI1Il11IllIlIl11I() {
         return this.l1l1l11IllIIl1l1I1llI1l;
      }

      public long II1IIlIIll111() {
         return this.l1I111I111l1;
      }

      public int IIl1Ill1lIII1I11lIl1l1IIIl() {
         return this.ll1IlIIll11II11II1111;
      }

      public boolean Globals() {
         if (__avt == 23070) {
            return "CLOSED".equals(this.l11l1I1II11I1I1ll1l111II11I);
         } else {
            throw new IllegalStateException();
         }
      }

      public lIIl11l111lIIl1ll(
         long var1,
         long var3,
         String var5,
         String var6,
         String var7,
         String var8,
         int var9,
         String var10,
         String var11,
         int var12,
         String var13,
         long var14,
         long var16,
         long var18
      ) {
         this.III1lI1l1lIl = var1;
         this.l1I111I111l1 = var3;
         this.module = var5;
         this.l1l1l11IllIIl1l1I1llI1l = var6;
         this.l1Il111lIlI = var7;
         this.lI1lI1llIlll1Il1lII1I1l = var8;
         this.ll1IlIIll11II11II1111 = var9;
         this.l11Il1IlllIllI = var10;
         this.l11l1I1II11I1I1ll1l111II11I = var11;
         this.I1IIIlI11Il1 = var12;
         this.lastKind = var13;
         this.I1l11I1lllI1I1l1I1Ill1I1Il = var14;
         this.IlIlI1llII1IIlII1IIlIlIllIII = var16;
         this.IllllllIl1Il = var18;
      }

      public long Ill11lI1lIlllIl() {
         return this.I1l11I1lllI1I1l1I1Ill1I1Il;
      }

      public String II1lI1l1llIl1II11() {
         return this.lastKind;
      }

      public String l11I11IIIlIlIlIlll1I1II1I11() {
         return this.l11Il1IlllIllI;
      }

      public int ll1IIIII1I11l11() {
         return this.I1IIIlI11Il1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String lIlIIlI1IlllI11() {
         return this.l11l1I1II11I1I1ll1l111II11I;
      }

      public String I111lIlIllIl11Il11l() {
         return this.module;
      }

      public String l1l111I11I1I() {
         return this.lI1lI1llIlll1Il1lII1I1l;
      }

      public long I111llllI1I1lllI() {
         return this.IlIlI1llII1IIlII1IIlIlIllIII;
      }

      public boolean pending() {
         if (__avt == 23070) {
            return "pending".equals(this.l1Il111lIlI);
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
