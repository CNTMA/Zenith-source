package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class IlIl1llI1II11lI111lIl1 {
   private static IlIl1llI1II11lI111lIl1 lll11I1Il;
   private static final ExecutorService II1I1IIl1I11I11Il1ll111 = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "zenith-ai-settings");
      var1.setDaemon(true);
      return var1;
   });
   private String Il1IIlIIll1IlI1ll1;
   private boolean l1l1II11lllll;
   private final File lI11lI111III1ll1I1111llII1l1I = new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, "ai.zenith");
   private final Map<l11l1111lll, String> I11IlIlIII11 = new HashMap<>();
   private final Map<l11l1111lll, String> III11l1Il = new HashMap<>();
   private final Map<l11l1111lll, String> I1Il1I1II1ll1l11lIIl1lIllIII = new HashMap<>();
   private l11l1111lll l1IlllIIllllI1II11l1 = l11l1111lll.II11llIllIIll1111111lII1l1Il;
   private boolean ll1l11I111llIIIlII1 = true;
   private boolean l11111II11III11IlIlIlIllIll1 = true;
   private static final int __avt = __aetherealVaultGate();

   public static String clean(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = var0.strip();

      while (!var1.isEmpty() && "`'\".,;:".indexOf(var1.charAt(0)) >= 0) {
         var1 = var1.substring(1).strip();
      }

      while (!var1.isEmpty() && "`'\".,;:".indexOf(var1.charAt(var1.length() - 1)) >= 0) {
         var1 = var1.substring(0, var1.length() - 1).strip();
      }

      return var1;
   }

   public synchronized boolean I1I11l1l11() {
      return this.ll1l11I111llIIIlII1;
   }

   public synchronized void l1I1IlllIlI(l11l1111lll var1, String var2) {
      if (var2 != null && !var2.isBlank()) {
         this.III11l1Il.put(var1, clean(var2));
      } else {
         this.III11l1Il.remove(var1);
      }

      this.save();
   }

   public synchronized String l1lll11l1l(l11l1111lll var1) {
      return this.I11IlIlIII11.getOrDefault(var1, "");
   }

   public synchronized boolean lIIl11l111lIIl1ll(l11l1111lll var1) {
      return !var1.llIl1111llIl1llIIIIIll() || !this.l1lll11l1l(var1).isEmpty();
   }

   private void flush() {
      while (true) {
         String var1;
         synchronized (this) {
            var1 = this.Il1IIlIIll1IlI1ll1;
            this.Il1IIlIIll1IlI1ll1 = null;
            if (var1 == null) {
               this.l1l1II11lllll = false;
               return;
            }
         }

         try {
            Files.write(this.lI11lI111III1ll1I1111llII1l1I.toPath(), llIlIl1lllI1III1I.I1lIIII1III1lIlIl1l(var1.getBytes(StandardCharsets.UTF_8), password()));
         } catch (Exception var4) {
         }
      }
   }

   public synchronized l11l1111lll l1I1IlllIlI(String var1, String var2, String var3, String var4) {
      String var5 = "c_" + Long.toString(System.currentTimeMillis(), 36);
      l11l1111lll var6 = l11l1111lll.II1Il11l111II11IIl(var5, var1.strip(), clean(var2), clean(var4));
      l11l1111lll.II1Il11l111II11IIl(var6);
      if (var3 != null && !var3.isBlank()) {
         this.I11IlIlIII11.put(var6, clean(var3));
      }

      if (var4 != null && !var4.isBlank()) {
         this.III11l1Il.put(var6, clean(var4));
      }

      this.l1IlllIIllllI1II11l1 = var6;
      this.save();
      return var6;
   }

   private static String password() {
      if (__avt == 23070) {
         return "zenith-ai:" + System.getProperty("user.name", "") + ":" + System.getProperty("os.name", "");
      } else {
         throw new IllegalStateException();
      }
   }

   public synchronized void IllI1l1l1(l11l1111lll var1) {
      if (!this.l1IlllIIllllI1II11l1.equals(var1)) {
         this.l1IlllIIllllI1II11l1 = var1;
         this.save();
      }
   }

   public synchronized void Illll1l1l1Il(boolean var1) {
      this.ll1l11I111llIIIlII1 = var1;
      this.save();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public synchronized void II1Il11l111II11IIl(l11l1111lll var1, String var2) {
      if (var2 != null && !var2.isBlank()) {
         this.I11IlIlIII11.put(var1, clean(var2));
      } else {
         this.I11IlIlIII11.remove(var1);
      }

      this.save();
   }

   public static String IlllI11IlII1llIllll1(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         return var0.length() <= 10 ? "••••" : var0.substring(0, 5) + "••••" + var0.substring(var0.length() - 4);
      } else {
         return "";
      }
   }

   public synchronized void IllI1l1l1(l11l1111lll var1, String var2) {
      if (var2 != null && !var2.isBlank() && !var2.strip().equals(var1.lIlI11IlI1I1I11II111())) {
         this.I1Il1I1II1ll1l11lIIl1lIllIII.put(var1, clean(var2));
      } else {
         this.I1Il1I1II1ll1l11lIIl1lIllIII.remove(var1);
      }

      this.save();
   }

   public synchronized void MojangApi(l11l1111lll var1) {
      if (var1 != null && var1.lII1I1l1I11111l1llI1()) {
         l11l1111lll.l1I1IlllIlI(var1);
         this.I11IlIlIII11.remove(var1);
         this.III11l1Il.remove(var1);
         this.I1Il1I1II1ll1l11lIIl1lIllIII.remove(var1);
         if (this.l1IlllIIllllI1II11l1.equals(var1)) {
            this.l1IlllIIllllI1II11l1 = l11l1111lll.II11llIllIIll1111111lII1l1Il;
         }

         this.save();
      }
   }

   public synchronized void IlIlII1l1lI1I1l1III1llllI1111(boolean var1) {
      this.l11111II11III11IlIlIlIllIll1 = var1;
      this.save();
   }

   public static synchronized IlIl1llI1II11lI111lIl1 llI1lII1lllI1l() {
      if (__avt == 23070) {
         if (lll11I1Il == null) {
            lll11I1Il = new IlIl1llI1II11lI111lIl1();
            lll11I1Il.load();
         }

         return lll11I1Il;
      } else {
         throw new IllegalStateException();
      }
   }

   public synchronized boolean IIlIIIl1lI1l() {
      return this.l11111II11III11IlIlIlIllIll1;
   }

   public synchronized String l1IIl11lI(l11l1111lll var1) {
      String var2 = this.III11l1Il.get(var1);
      return var2 != null && !var2.isBlank() ? var2 : var1.I1lllI1IlllIl11Ill1lIl1().get(0);
   }

   public synchronized void save() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("provider", this.l1IlllIIllllI1II11l1.RotationManager());
      var1.addProperty("autoApply", this.ll1l11I111llIIIlII1);
      var1.addProperty("autoFix", this.l11111II11III11IlIlIlIllIll1);
      JsonArray var2 = new JsonArray();

      for (l11l1111lll var4 : l11l1111lll.llll1I11IllIl1llII1IIlll1ll()) {
         JsonObject var5 = new JsonObject();
         var5.addProperty("id", var4.RotationManager());
         var5.addProperty("title", var4.title());
         var5.addProperty("endpoint", var4.lIlI11IlI1I1I11II111());
         var5.addProperty("model", var4.I1lllI1IlllIl11Ill1lIl1().get(0));
         var2.add(var5);
      }

      var1.add("customProviders", var2);

      for (l11l1111lll var6 : l11l1111lll.I1l1lII1l111()) {
         JsonObject var7 = new JsonObject();
         if (!this.l1lll11l1l(var6).isEmpty()) {
            var7.addProperty("key", this.l1lll11l1l(var6));
         }

         if (this.III11l1Il.containsKey(var6)) {
            var7.addProperty("model", this.III11l1Il.get(var6));
         }

         if (this.I1Il1I1II1ll1l11lIIl1lIllIII.containsKey(var6)) {
            var7.addProperty("endpoint", this.I1Il1I1II1ll1l11lIIl1lIllIII.get(var6));
         }

         if (var7.size() > 0) {
            var1.add(var6.RotationManager(), var7);
         }
      }

      this.Il1IIlIIll1IlI1ll1 = var1.toString();
      if (!this.l1l1II11lllll) {
         this.l1l1II11lllll = true;
         II1I1IIl1I11I11Il1ll111.execute(this::flush);
      }
   }

   private void load() {
      if (this.lI11lI111III1ll1I1111llII1l1I.isFile()) {
         try {
            byte[] var1 = llIlIl1lllI1III1I.MojangApi(Files.readAllBytes(this.lI11lI111III1ll1I1111llII1l1I.toPath()), password());
            JsonObject var2 = JsonParser.parseString(new String(var1, StandardCharsets.UTF_8)).getAsJsonObject();
            if (var2.has("customProviders")) {
               for (JsonElement var4 : var2.getAsJsonArray("customProviders")) {
                  JsonObject var5 = var4.getAsJsonObject();
                  l11l1111lll.II1Il11l111II11IIl(
                     l11l1111lll.II1Il11l111II11IIl(
                        var5.get("id").getAsString(),
                        var5.get("title").getAsString(),
                        clean(var5.get("endpoint").getAsString()),
                        var5.has("model") ? clean(var5.get("model").getAsString()) : ""
                     )
                  );
               }
            }

            if (var2.has("provider")) {
               this.l1IlllIIllllI1II11l1 = l11l1111lll.IIlI1lIlI1I1l1I11l1lII1IIlI(var2.get("provider").getAsString());
            }

            if (var2.has("autoApply")) {
               this.ll1l11I111llIIIlII1 = var2.get("autoApply").getAsBoolean();
            }

            if (var2.has("autoFix")) {
               this.l11111II11III11IlIlIlIllIll1 = var2.get("autoFix").getAsBoolean();
            }

            for (l11l1111lll var6 : l11l1111lll.I1l1lII1l111()) {
               if (var2.has(var6.RotationManager())) {
                  JsonObject var7 = var2.getAsJsonObject(var6.RotationManager());
                  if (var7.has("key")) {
                     this.I11IlIlIII11.put(var6, clean(var7.get("key").getAsString()));
                  }

                  if (var7.has("model")) {
                     this.III11l1Il.put(var6, clean(var7.get("model").getAsString()));
                  }

                  if (var7.has("endpoint")) {
                     this.I1Il1I1II1ll1l11lIIl1lIllIII.put(var6, clean(var7.get("endpoint").getAsString()));
                  }
               }
            }

            if (var2.has("velorai") && l11l1111lll.llll1I11IllIl1llII1IIlll1ll().isEmpty()) {
               JsonObject var10 = var2.getAsJsonObject("velorai");
               if (var10.has("key")) {
                  String var12 = var10.has("endpoint") ? var10.get("endpoint").getAsString() : "https://velorai.lol/v1";
                  String var14 = var10.has("model") ? var10.get("model").getAsString() : "z-ai/glm-5.3-uncensored";
                  String var15 = URI.create(var12).getHost();
                  l11l1111lll var16 = l11l1111lll.II1Il11l111II11IIl("c_legacy", var15 == null ? "API" : var15, var12, var14);
                  l11l1111lll.II1Il11l111II11IIl(var16);
                  this.I11IlIlIII11.put(var16, var10.get("key").getAsString());
                  this.III11l1Il.put(var16, var14);
                  if ("velorai".equals(var2.has("provider") ? var2.get("provider").getAsString() : "")) {
                     this.l1IlllIIllllI1II11l1 = var16;
                  }

                  this.save();
               }
            }
         } catch (Exception var8) {
         }
      }
   }

   public Vec3d MojangApi(Box var1) {
      return null;
   }

   public synchronized String I1lIIII1III1lIlIl1l(l11l1111lll var1) {
      String var2 = this.I1Il1I1II1ll1l11lIIl1lIllIII.get(var1);
      return var2 != null && !var2.isBlank() ? var2 : var1.lIlI11IlI1I1I11II111();
   }

   public synchronized l11l1111lll lll11l11111l1l1() {
      return this.l1IlllIIllllI1II11l1;
   }
}
