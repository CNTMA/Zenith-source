package org.zenith;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.util.Util;

public final class FriendPreferences {
   private static final String lI111l1I1IlI111111ll1IIII1 = "nexus-friends-prefs.json";
   private final Path lIIl1IIllI1llll1llIlII;
   private final Map<String, FriendPreferences.II1Il11l111II11IIl> IIl11IIll1Il1l1llIlll1l1I1I1 = new ConcurrentHashMap<>();
   private volatile boolean dirty;
   private volatile boolean l1l1II11lllll;
   private final Object l111IlI1l1lII1III1Il = new Object();
   private long llIII11l1lllIl;
   private long ll1111llIII1IIIlll111II1I11;
   private static final int __avt = 23070;

   public void flush() {
      if (this.dirty && !this.l1l1II11lllll) {
         this.dirty = false;
         this.l1l1II11lllll = true;
         long var1 = ++this.llIII11l1lllIl;
         JsonObject var3 = this.II1l11Il1I1I();
         Util.getIoWorkerExecutor().execute(() -> {
            try {
               this.II1Il11l111II11IIl(var1, var3);
            } finally {
               this.l1l1II11lllll = false;
            }
         });
      }
   }

   public long I111IIll11l(String var1) {
      FriendPreferences.II1Il11l111II11IIl var2 = this.IIl11IIll1Il1l1llIlll1l1I1I1.get(key(var1));
      return var2 == null ? 0L : var2.lI1IlllIll;
   }

   public void l1I1IlllIlI(String var1, boolean var2) {
      FriendPreferences.II1Il11l111II11IIl var3 = this.FriendPreferences(var1);
      var3.IIII1IlIlI1l1l1lIllI1lIlIII = var2;
      if (var2) {
         var3.lI1Il11I1IIlII1IIIlI111lI11 = true;
      }

      this.save();
   }

   public boolean CloudSocial(String var1) {
      FriendPreferences.II1Il11l111II11IIl var2 = this.IIl11IIll1Il1l1llIlll1l1I1I1.get(key(var1));
      return var2 != null && var2.lI1Il11I1IIlII1IIIlI111lI11;
   }

   public long I1lIl1lIIl1l111lllIlIIlIIlI1(String var1) {
      FriendPreferences.II1Il11l111II11IIl var2 = this.IIl11IIll1Il1l1llIlll1l1I1I1.get(key(var1));
      return var2 == null ? 0L : var2.I1lI1lI11I11l1111;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void llllII1lIII1I1ll1lIIIl() {
      for (FriendPreferences.II1Il11l111II11IIl var2 : this.IIl11IIll1Il1l1llIlll1l1I1I1.values()) {
         var2.llIlIl1lllI1III1I = 0L;
      }
   }

   public void JsonFileUtils(String var1) {
      FriendPreferences.II1Il11l111II11IIl var2 = this.FriendPreferences(var1);
      var2.I1lI1lI11I11l1111 = System.currentTimeMillis();
      var2.llIlIl1lllI1III1I = 0L;
   }

   public boolean II1Il11I11lIlII1I1l11lIlIIl1l(String var1) {
      FriendPreferences.II1Il11l111II11IIl var2 = this.IIl11IIll1Il1l1llIlll1l1I1I1.get(key(var1));
      return var2 != null && (var2.l11IlII1111I1IlIll11llll11lI1 || var2.IIII1IlIlI1l1l1lIllI1lIlIII);
   }

   public int StoreManager(String var1) {
      FriendPreferences.II1Il11l111II11IIl var2 = this.IIl11IIll1Il1l1llIlll1l1I1I1.get(key(var1));
      return var2 == null ? 100 : var2.IIl1III1I1IlllI1IlIllII1l1lIll;
   }

   public FriendPreferences(Path var1) {
      this.lIIl1IIllI1llll1llIlII = var1.resolve("nexus-friends-prefs.json");
      this.load();
   }

   private static FriendPreferences.II1Il11l111II11IIl I1lIIII1III1lIlIl1l(JsonObject var0) {
      FriendPreferences.II1Il11l111II11IIl var1 = new FriendPreferences.II1Il11l111II11IIl();
      var1.I1lI1lI11I11l1111 = var0.has("lastSeen") ? var0.get("lastSeen").getAsLong() : 0L;
      var1.lI1Il11I1IIlII1IIIlI111lI11 = var0.has("muted") && var0.get("muted").getAsBoolean();
      var1.IIII1IlIlI1l1l1lIllI1lIlIII = var0.has("blocked") && var0.get("blocked").getAsBoolean();
      var1.lI1IlllIll = var0.has("uid") ? var0.get("uid").getAsLong() : 0L;
      var1.Il1IlIIllI1l1IIll = var0.has("mcName") ? var0.get("mcName").getAsString() : "";
      var1.l11IlII1111I1IlIll11llll11lI1 = var0.has("voiceMuted") && var0.get("voiceMuted").getAsBoolean();
      var1.IIl1III1I1IlllI1IlIllII1l1lIll = var0.has("voiceVolume") ? Math.max(0, Math.min(200, var0.get("voiceVolume").getAsInt())) : 100;
      var1.l1II1Illll1 = var0.has("favorite") && var0.get("favorite").getAsBoolean();
      return var1;
   }

   public void IllI1l1l1(String var1, boolean var2) {
      this.FriendPreferences(var1).l1II1Illll1 = var2;
      this.save();
   }

   public void l1I1IlllIlI(String var1, int var2) {
      int var3 = Math.max(0, Math.min(200, var2));
      FriendPreferences.II1Il11l111II11IIl var4 = this.FriendPreferences(var1);
      if (var4.IIl1III1I1IlllI1IlIllII1l1lIll != var3) {
         var4.IIl1III1I1IlllI1IlIllII1l1lIll = var3;
         this.save();
      }
   }

   private void load() {
      JsonObject var1 = JsonFileUtils.l1IIl11lI(this.lIIl1IIllI1llll1llIlII);
      if (var1 != null) {
         var1.entrySet().forEach(var1x -> {
            if (((JsonElement)var1x.getValue()).isJsonObject()) {
               JsonObject var2 = ((JsonElement)var1x.getValue()).getAsJsonObject();

               try {
                  this.IIl11IIll1Il1l1llIlll1l1I1I1.put((String)var1x.getKey(), I1lIIII1III1lIlIl1l(var2));
               } catch (RuntimeException var4) {
               }
            }
         });
      }
   }

   public void lIIl11l111lIIl1ll(String var1, String var2) {
      if (var2 != null && !var2.isBlank()) {
         FriendPreferences.II1Il11l111II11IIl var3 = this.FriendPreferences(var1);
         if (!var2.equals(var3.Il1IlIIllI1l1IIll)) {
            var3.Il1IlIIllI1l1IIll = var2;
            this.save();
         }
      }
   }

   private JsonObject II1l11Il1I1I() {
      JsonObject var1 = new JsonObject();
      this.IIl11IIll1Il1l1llIlll1l1I1I1
         .forEach(
            (var1x, var2) -> {
               if (var2.I1lI1lI11I11l1111 != 0L
                  || var2.lI1Il11I1IIlII1IIIlI111lI11
                  || var2.IIII1IlIlI1l1l1lIllI1lIlIII
                  || var2.lI1IlllIll != 0L
                  || var2.Il1IlIIllI1l1IIll != null && !var2.Il1IlIIllI1l1IIll.isEmpty()
                  || var2.l11IlII1111I1IlIll11llll11lI1
                  || var2.IIl1III1I1IlllI1IlIllII1l1lIll != 100
                  || var2.l1II1Illll1) {
                  JsonObject var3 = new JsonObject();
                  var3.addProperty("lastSeen", var2.I1lI1lI11I11l1111);
                  if (var2.lI1IlllIll > 0L) {
                     var3.addProperty("uid", var2.lI1IlllIll);
                  }

                  if (var2.Il1IlIIllI1l1IIll != null && !var2.Il1IlIIllI1l1IIll.isEmpty()) {
                     var3.addProperty("mcName", var2.Il1IlIIllI1l1IIll);
                  }

                  if (var2.lI1Il11I1IIlII1IIIlI111lI11) {
                     var3.addProperty("muted", true);
                  }

                  if (var2.IIII1IlIlI1l1l1lIllI1lIlIII) {
                     var3.addProperty("blocked", true);
                  }

                  if (var2.l11IlII1111I1IlIll11llll11lI1) {
                     var3.addProperty("voiceMuted", true);
                  }

                  if (var2.IIl1III1I1IlllI1IlIllII1l1lIll != 100) {
                     var3.addProperty("voiceVolume", var2.IIl1III1I1IlllI1IlIllII1l1lIll);
                  }

                  if (var2.l1II1Illll1) {
                     var3.addProperty("favorite", true);
                  }

                  var1.add(var1x, var3);
               }
            }
         );
      return var1;
   }

   public boolean I1lll11Il1l1lIllIll(String var1) {
      FriendPreferences.II1Il11l111II11IIl var2 = this.IIl11IIll1Il1l1llIlll1l1I1I1.get(key(var1));
      return var2 != null && var2.l1II1Illll1;
   }

   public void l1lI1l1111II111I11l() {
      this.dirty = false;
      this.II1Il11l111II11IIl(++this.llIII11l1lllIl, this.II1l11Il1I1I());
   }

   private FriendPreferences.II1Il11l111II11IIl FriendPreferences(String var1) {
      if (__avt == 23070) {
         return this.IIl11IIll1Il1l1llIlll1l1I1I1.computeIfAbsent(key(var1), var0 -> new FriendPreferences.II1Il11l111II11IIl());
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(long var1, JsonObject var3) {
      synchronized (this.l111IlI1l1lII1III1Il) {
         if (var1 > this.ll1111llIII1IIIlll111II1I11) {
            if (JsonFileUtils.II1Il11l111II11IIl(this.lIIl1IIllI1llll1llIlII, var3)) {
               this.ll1111llIII1IIIlll111II1I11 = var1;
            }
         }
      }
   }

   public boolean CloudPresence(String var1) {
      FriendPreferences.II1Il11l111II11IIl var2 = this.IIl11IIll1Il1l1llIlll1l1I1I1.get(key(var1));
      return var2 != null && var2.IIII1IlIlI1l1l1lIllI1lIlIII;
   }

   public void l1lll11l1l(String var1, boolean var2) {
      this.FriendPreferences(var1).l11IlII1111I1IlIll11llll11lI1 = var2;
      this.save();
   }

   public void II1Il11l111II11IIl(String var1, boolean var2) {
      this.FriendPreferences(var1).lI1Il11I1IIlII1IIIlI111lI11 = var2;
      this.save();
   }

   public String IIlIlll11I1III1IIlIl111111ll(String var1) {
      FriendPreferences.II1Il11l111II11IIl var2 = this.IIl11IIll1Il1l1llIlll1l1I1I1.get(key(var1));
      return var2 != null && var2.Il1IlIIllI1l1IIll != null ? var2.Il1IlIIllI1l1IIll : "";
   }

   private static String key(String var0) {
      if (__avt == 23070) {
         return var0 == null ? "" : var0.toLowerCase(Locale.ROOT);
      } else {
         throw new IllegalStateException();
      }
   }

   public void save() {
      this.dirty = true;
   }

   public void IlllIlllllllIIlI1lI11I11lIll(String var1) {
      FriendPreferences.II1Il11l111II11IIl var2 = this.FriendPreferences(var1);
      if (var2.llIlIl1lllI1III1I == 0L) {
         var2.llIlIl1lllI1III1I = System.currentTimeMillis();
      }

      var2.I1lI1lI11I11l1111 = System.currentTimeMillis();
   }

   public long CloudManager(String var1) {
      FriendPreferences.II1Il11l111II11IIl var2 = this.IIl11IIll1Il1l1llIlll1l1I1I1.get(key(var1));
      return var2 != null && var2.llIlIl1lllI1III1I != 0L ? System.currentTimeMillis() - var2.llIlIl1lllI1III1I : 0L;
   }

   public void II1Il11l111II11IIl(String var1, long var2) {
      if (var2 > 0L) {
         FriendPreferences.II1Il11l111II11IIl var4 = this.FriendPreferences(var1);
         if (var4.lI1IlllIll != var2) {
            var4.lI1IlllIll = var2;
            this.save();
         }
      }
   }

   private void IlllIlllllllIIlI1lI11I11lIll() {
   }

   public static final class II1Il11l111II11IIl {
      long I1lI1lI11I11l1111;
      long llIlIl1lllI1III1I;
      boolean lI1Il11I1IIlII1IIIlI111lI11;
      volatile boolean IIII1IlIlI1l1l1lIllI1lIlIII;
      long lI1IlllIll;
      String Il1IlIIllI1l1IIll = "";
      volatile boolean l11IlII1111I1IlIll11llll11lI1;
      volatile int IIl1III1I1IlllI1IlIllII1l1lIll = 100;
      boolean l1II1Illll1;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
