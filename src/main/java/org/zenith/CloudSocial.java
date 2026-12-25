package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CloudSocial implements Globals {
   private static final Logger l1I1l11llIIlIIl111l1lllI1I = LoggerFactory.getLogger("Zenith/Cloud");
   public static final int lIl1I1Il11llIl1 = 6;
   private static final long I1lIlI1lI11I1lIIII = 300000L;
   private static final int lIl11l1I1lllI1I1l = 8;
   private static final int II1I1IIlII = 32;
   private static final int IlIlIIIIIl1ll111 = 128;
   private static final int IllIIll11lIIll1lIl111 = 64;
   private static final int Il1l11I1I1Il1lIl1lI1l = 256;
   private static final long II1I11I1l111 = 15000L;
   private final CloudManager lI11I1llllIIlIll;
   private volatile CloudSocial.Animation lI1111IlIIllllI1I1llIl1;
   private final Map<Long, CloudSocial.l1IIl11lI> II1Illl11l1I1lIlIIIIllI1IIllI = new LinkedHashMap<>();
   private final Map<Long, CloudSocial.II1Il11l111II11IIl> llI1II11l11lllIl1 = new LinkedHashMap<>();
   private final Map<Long, CloudSocial.I1l11IIlIIIll1l1lI1II> lI1llIl1lI1Il11lll11ll1I11l1 = new ConcurrentHashMap<>();
   private final Map<String, List<String>> II1l11I11I1IIlIlII11l11l = new ConcurrentHashMap<>();
   private final List<CloudSocial.Ill111IlI11l> I11l111111 = new ArrayList<>();
   private final List<CloudSocial.lIll1Il1lll111l11l1I1llllI> l111Illlll11I1IIIl = new ArrayList<>();
   private final List<CloudSocial.l1lll11l1l> IIlll1lIII1l1II = new ArrayList<>();
   private volatile CloudSocial.I1I1lI111lII1 lIlIl11l1lll1l1I1l1l1ll1IlI1;
   private volatile long llll1lIIIIIl11II11l1lI11lIl1;
   private volatile CloudSocial.lIIIlI1III1 IlllIlI1I111IIIlI1I1llI1l;
   private volatile CloudSocial.MojangApi lI1IlIII1lIl1lIIIlll1Ill;
   private volatile long lll1lI111I1lII1I1I1lllI1;
   private volatile int Il1lIl111lIlll1Illll;
   private volatile String lI11lll1ll11I = "";
   private volatile CloudSocial.I1l11IIlIIIll1l1lI1II lIII1Il1lll1IlI1I1lI = CloudSocial.I1l11IIlIIIll1l1lI1II.I111lII1;
   private int version;
   private final List<Consumer<CloudSocial.lIIl11l111lIIl1ll>> lI1l1I1IIII = new ArrayList<>();
   private final List<Consumer<String>> II1111llIIl1 = new ArrayList<>();
   private volatile long l11Il1I1lI11l;
   private volatile long IIlII11lll11I1IlllIlll1I11l11l;
   private long l1llII1IIlIlIIlI1 = -1L;
   private static final int __avt = __aetherealVaultGate();

   static String l1I1IlllIlI(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      if (var2 != null && var2.isJsonPrimitive()) {
         String var3 = var2.getAsString();
         return var3.length() > 256 ? var3.substring(0, 256) : var3;
      } else {
         return "";
      }
   }

   public synchronized void II1Il11l111II11IIl(CloudSocial.l1lll11l1l var1) {
      this.IIlll1lIII1l1II.remove(var1);
      this.version++;
   }

   private void l11II1IIl1IIlIll1IIl(JsonObject var1) {
      String var2 = l1I1IlllIlI(var1, "code");
      if (var2.isEmpty()) {
         this.lIlIl11l1lll1l1I1l1l1ll1IlI1 = null;
      } else {
         ArrayList var3 = new ArrayList();

         for (JsonElement var5 : var1.getAsJsonArray("members")) {
            JsonObject var6 = var5.getAsJsonObject();
            var3.add(new CloudSocial.I1lIIII1III1lIlIl1l(var6.get("uid").getAsLong(), l1I1IlllIlI(var6, "name"), l1I1IlllIlI(var6, "mc"), true));
         }

         this.lIlIl11l1lll1l1I1l1l1ll1IlI1 = new CloudSocial.I1I1lI111lII1(
            var2, l1I1IlllIlI(var1, "name"), var1.get("owner").getAsLong(), Collections.unmodifiableList(var3)
         );
      }
   }

   private void l1I1IlllIlI(I111IIll11l.lIll1Il1lll111l11l1I1llllI var1, JsonObject var2) {
      String var3 = l1I1IlllIlI(var2, "mc");
      if (var3.isEmpty()) {
         l1I1l11llIIlIIl111l1lllI1I.warn("Гардероб: образ от {}#{} пришёл без ника Minecraft — не к кому привязать", var1.username(), var1.uid());
      } else {
         List var4 = NbtItemFilter(var2);
         List var5 = this.II1l11I11I1IIlIlII11l11l.put(var3.toLowerCase(Locale.ROOT), List.copyOf(var4));
         WardrobeManager var6 = WardrobeManager.l1llI1II111();
         if (var6 != null) {
            Map var7 = II1Il11l111II11IIl(var6, var4);
            var6.l1I1IlllIlI(var3, var7);
            if (!var4.equals(var5)) {
               ArrayList var8 = new ArrayList();

               for (String var10 : var4) {
                  if (var6.lll11lI1I1I().lI1lIl1I111II1l1II(var10) == null) {
                     var8.add(var10);
                  }
               }

               if (var8.isEmpty()) {
                  l1I1l11llIIlIIl111l1lllI1I.info("Гардероб: образ {}#{} (ник {}) — {} вещей", new Object[]{var1.username(), var1.uid(), var3, var7.size()});
               } else {
                  l1I1l11llIIlIIl111l1lllI1I.warn(
                     "Гардероб: образ {}#{} (ник {}) — {} вещей, неизвестны реестру: {}", new Object[]{var1.username(), var1.uid(), var3, var7.size(), var8}
                  );
               }
            }
         }
      }
   }

   synchronized void I1lIII1I1l1I() {
      this.lI1111IlIIllllI1I1llIl1 = null;
      this.II1Illl11l1I1lIlIIIIllI1IIllI.clear();
      this.lI1llIl1lI1Il11lll11ll1I11l1.clear();
      this.II1l11I11I1IIlIlII11l11l.clear();
      this.lIlIl11l1lll1l1I1l1l1ll1IlI1 = null;
      this.llll1lIIIIIl11II11l1lI11lIl1 = 0L;
      this.l111Illlll11I1IIIl.clear();
      this.I11l111111.clear();
      this.lI1l1I1IIII.clear();
      this.II1111llIIl1.clear();
      this.l11Il1I1lI11l = 0L;
      this.version++;
   }

   public synchronized void l1I1IlllIlI(String var1, Consumer<CloudSocial.lIIl11l111lIIl1ll> var2) {
      JsonObject var3 = new JsonObject();
      var3.addProperty("code", var1.trim().toUpperCase(Locale.ROOT));
      if (var2 != null && this.lI1Il1ll1l1l11III()) {
         this.lI1l1I1IIII.add(var2);
      }

      this.lI11I1llllIIlIll.II1Il11l111II11IIl(23, var3);
   }

   public boolean l11II1IIl1IIlIll1IIl(long var1) {
      return this.lI1llIl1lI1Il11lll11ll1I11l1.containsKey(var1);
   }

   public CloudSocial.Animation MotorClaudeRotationConfig() {
      return this.lI1111IlIIllllI1I1llIl1;
   }

   private void IIIlll111l111(JsonObject var1) {
      List var2 = NbtItemFilter(var1);
      CloudSocial.lIIl11l111lIIl1ll var3 = new CloudSocial.lIIl11l111lIIl1ll(
         l1I1IlllIlI(var1, "code"),
         l1I1IlllIlI(var1, "name"),
         var1.has("owner") ? var1.get("owner").getAsLong() : 0L,
         l1I1IlllIlI(var1, "ownerName"),
         List.copyOf(var2)
      );
      ArrayList var4;
      synchronized (this) {
         var4 = new ArrayList<>(this.lI1l1I1IIII);
         this.lI1l1I1IIII.clear();
      }

      for (Consumer var6 : var4) {
         var6.accept(var3);
      }
   }

   public void II1Il11l111II11IIl(CloudSocial.I1l11IIlIIIll1l1lI1II var1) {
      this.lIII1Il1lll1IlI1I1lI = var1;
      JsonObject var2 = new JsonObject();
      var2.addProperty("status", var1.l1II1IlIlIlIlI11I1());
      var2.addProperty("text", IllI1l1l1(var1.text(), 48));
      var2.addProperty("join", IllI1l1l1(var1.IlllI11IlII1llIllll1(), 80));
      var2.addProperty("mode", IllI1l1l1(var1.mode(), 40));
      var2.addProperty("server", IllI1l1l1(var1.server(), 64));
      var2.addProperty("since", var1.lI11II1Ill111l11llI1Il11I1lIll());
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(1, var2);
   }

   public void MojangApi(JsonObject var1) {
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(50, var1);
   }

   private boolean l1I1IlllIlI(I111IIll11l.lIll1Il1lll111l11l1I1llllI var1) {
      return this.lI11I1llllIIlIll.prefs().CloudPresence(var1.username());
   }

   private static CloudSocial.l1IIl11lI l11IllI1I11(JsonObject var0) {
      return new CloudSocial.l1IIl11lI(
         var0.get("id").getAsLong(),
         l1I1IlllIlI(var0, "server"),
         l1I1IlllIlI(var0, "dim"),
         var0.get("x").getAsDouble(),
         var0.get("y").getAsDouble(),
         var0.get("z").getAsDouble(),
         l1I1IlllIlI(var0, "name"),
         l1I1IlllIlI(var0, "icon"),
         var0.has("color") ? var0.get("color").getAsInt() : -1,
         var0.has("author") ? var0.get("author").getAsLong() : 0L,
         l1I1IlllIlI(var0, "authorName"),
         var0.has("time") ? var0.get("time").getAsLong() : 0L
      );
   }

   private synchronized void Ill111IlI11l(JsonObject var1) {
      this.II1Illl11l1I1lIlIIIIllI1IIllI.clear();

      for (JsonElement var3 : var1.getAsJsonArray("marks")) {
         CloudSocial.l1IIl11lI var4 = l11IllI1I11(var3.getAsJsonObject());
         this.II1Illl11l1I1lIlIIIIllI1IIllI.put(var4.lIllIIIll11llIlll1ll1l(), var4);
      }

      this.IlIl1llI1II11lI111lIl1();
   }

   public long llI1lI1I11lllIIllll() {
      return this.lll1lI111I1lII1I1I1lllI1;
   }

   public void IllI1l1l1(Collection<String> var1) {
      JsonObject var2 = new JsonObject();
      JsonArray var3 = new JsonArray();

      for (String var5 : var1) {
         if (var3.size() < 24) {
            var3.add(var5);
         }
      }

      var2.add("items", var3);
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(13, var2);
   }

   public void l1I1Ill1lI1ll1l111Il() {
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(18, new JsonObject());
   }

   private synchronized void lIll1Il1lll111l11l1I1llllI(JsonObject var1) {
      this.llI1II11l11lllIl1.values().removeIf(var0 -> var0.lIllIIIll11llIlll1ll1l() > 0L);

      for (JsonElement var3 : var1.getAsJsonArray("deaths")) {
         CloudSocial.II1Il11l111II11IIl var4 = ItemFilter(var3.getAsJsonObject());
         this.llI1II11l11lllIl1.put(var4.lIllIIIll11llIlll1ll1l(), var4);
      }

      this.l111lIl1l11lll11Ill11Il1111II1();
   }

   public synchronized void II1Il11l111II11IIl(CloudSocial.Ill111IlI11l var1) {
      this.I11l111111.removeIf(var1x -> var1x.lIllIIIll11llIlll1ll1l() == var1.lIllIIIll11llIlll1ll1l());
      this.l11Il1I1lI11l = 0L;
      JsonObject var2 = new JsonObject();
      var2.addProperty("id", var1.lIllIIIll11llIlll1ll1l());
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(4, var2);
      this.version++;
   }

   public synchronized CloudSocial.II1Il11l111II11IIl lIIIlI1III1(long var1) {
      return this.llI1II11l11lllIl1.get(var1);
   }

   public boolean lIll1Il1lll111l11l1I1llllI(long var1) {
      CloudSocial.Animation var3 = this.lI1111IlIIllllI1I1llIl1;
      return var3 != null && var1 != this.lI11I1llllIIlIll.llIll1lIlIIlIlII() && var3.I1l1llll1llIlIl1II11II(var1) != null;
   }

   public CloudSocial.MojangApi I111111I11l1IIlI11l1() {
      return this.lI1IlIII1lIl1lIIIlll1Ill;
   }

   public boolean NbtItemFilter(CloudSocial.II1Il11l111II11IIl var1) {
      return false;
   }

   private synchronized void II1Il11l111II11IIl(I111IIll11l.lIll1Il1lll111l11l1I1llllI var1, JsonObject var2) {
      long var3 = var2.get("id").getAsLong();
      if (!this.l1I1IlllIlI(var1)) {
         this.I11l111111.removeIf(var3x -> var3x.lIllIIIll11llIlll1ll1l() == var3 || II1Il11l111II11IIl(var3x.l1Ill1lI1Il1IllIIIIllI1(), var1));
         ArrayList var5 = new ArrayList();
         if (var2.has("members")) {
            for (JsonElement var7 : var2.getAsJsonArray("members")) {
               if (var5.size() >= 12) {
                  break;
               }

               var5.add(IllI1l1l1(var7.getAsString(), 32));
            }
         }

         this.I11l111111
            .add(new CloudSocial.Ill111IlI11l(var3, l1I1IlllIlI(var2, "name"), var1.uid(), var1.username(), var5, System.currentTimeMillis()));
         Animation(this.I11l111111);
      }
   }

   public synchronized void II1Il11l111II11IIl(String var1, Collection<String> var2, Consumer<String> var3) {
      JsonObject var4 = new JsonObject();
      var4.addProperty("name", IllI1l1l1(var1, 32));
      JsonArray var5 = new JsonArray();

      for (String var7 : var2) {
         if (var5.size() < 24) {
            var5.add(var7);
         }
      }

      var4.add("items", var5);
      if (var3 != null && this.lI1Il1ll1l1l11III()) {
         this.II1111llIIl1.add(var3);
      }

      this.lI11I1llllIIlIll.II1Il11l111II11IIl(22, var4);
   }

   public void lll11lIl1IlllI11lIlI1IlIlIIIIl(String var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("name", IllI1l1l1(var1, 24));
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(9, var2);
   }

   public void l1IIIIl1lII1IlIIIll1(long var1) {
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(7, PotionItemFilter(var1));
   }

   public void NbtItemFilter(long var1) {
      this.llll1lIIIIIl11II11l1lI11lIl1 = var1;
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(20, PotionItemFilter(var1));
      this.version++;
   }

   private static String l11IllI1I11() {
      return null;
   }

   private synchronized void I1I1lI111lII1(JsonObject var1) {
      this.II1Illl11l1I1lIlIIIIllI1IIllI.remove(var1.get("id").getAsLong());
   }

   public void II1IIlI11I1IlIllIIIIII111lll1I(String var1) {
      JsonObject var2 = new JsonObject();
      if (var1 != null && !var1.isEmpty()) {
         var2.addProperty("week", var1);
      }

      this.lI11I1llllIIlIll.II1Il11l111II11IIl(15, var2);
   }

   public synchronized void IlI11II1l1Ill1lllIl1(String var1) {
      String var2 = var1.trim().toUpperCase(Locale.ROOT);
      this.l111Illlll11I1IIIl.removeIf(var1x -> var1x.Ill1lI1l1IlI1ll1llll().equals(var2));
      JsonObject var3 = new JsonObject();
      var3.addProperty("code", var2);
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(17, var3);
      this.version++;
   }

   public void lIIlIIl11Ill1l1l1IIIIII() {
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(6, new JsonObject());
   }

   public void lIl11I1111lIll1lIll(String var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("name", IllI1l1l1(var1, 24));
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(2, var2);
   }

   private synchronized void l1Il1IlI1IllIl1I() {
      long var1 = System.currentTimeMillis() - 300000L;
      this.I11l111111.removeIf(var2 -> var2.llIl1l1lII1IllIIlI1() < var1);
      this.l111Illlll11I1IIIl.removeIf(var2 -> var2.llIl1l1lII1IllIIlI1() < var1);
      this.IIlll1lIII1l1II.removeIf(var2 -> var2.llIl1l1lII1IllIIlI1() < var1);
   }

   public void l11IllI1I11(long var1) {
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(8, PotionItemFilter(var1));
   }

   public synchronized void l1I1IlllIlI(CloudSocial.Ill111IlI11l var1) {
      this.I11l111111.removeIf(var1x -> var1x.lIllIIIll11llIlll1ll1l() == var1.lIllIIIll11llIlll1ll1l());
      JsonObject var2 = new JsonObject();
      var2.addProperty("id", var1.lIllIIIll11llIlll1ll1l());
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(5, var2);
      this.version++;
   }

   public int l11l1111lll() {
      return this.Il1lIl111lIlll1Illll;
   }

   public CloudSocial.lIIIlI1III1 lllI1l1lI() {
      return this.IlllIlI1I111IIIlI1I1llI1l;
   }

   public synchronized List<CloudSocial.lIll1Il1lll111l11l1I1llllI> I11IIllll1l1IllII1l() {
      this.l1Il1IlI1IllIl1I();
      return new ArrayList<>(this.l111Illlll11I1IIIl);
   }

   public String IIIlll111l111(long var1) {
      if (var1 == this.lI11I1llllIIlIll.llIll1lIlIIlIlII()) {
         return CloudManager.accountName();
      }

      I1lIl1lIIl1l111lllIlIIlIIlI1 var3 = this.lI11I1llllIIlIll.state().I1lIl1lIIl1l111lllIlIIlIIlI1(var1);
      if (var3 != null) {
         return var3.username();
      }

      CloudSocial.Animation var4 = this.lI1111IlIIllllI1I1llIl1;
      if (var4 != null) {
         CloudSocial.I1lIIII1III1lIlIl1l var5 = var4.I1l1llll1llIlIl1II11II(var1);
         if (var5 != null) {
            return var5.username();
         }
      }

      return "#" + var1;
   }

   private CloudSocial.I1l11IIlIIIll1l1lI1II I1llll1l111IlI11l11IIIl1I1I11I() {
      return null;
   }

   public boolean lI1Il1ll1l1l11III() {
      if (__avt == 23070) {
         return this.lI11I1llllIIlIll.ll1l1111ll1llII11llI11llIIII1();
      } else {
         throw new IllegalStateException();
      }
   }

   private void Animation(JsonObject var1) {
      long var2 = var1.has("id") ? var1.get("id").getAsLong() : 0L;
      if (var2 == 0L) {
         this.lI1111IlIIllllI1I1llIl1 = null;
         synchronized (this) {
            this.II1Illl11l1I1lIlIIIIllI1IIllI.clear();
         }

         this.lI11I1llllIIlIll.state().II1Il11l111II11IIl(Set.of());
      } else {
         ArrayList var4 = new ArrayList();
         HashSet var5 = new HashSet();

         for (JsonElement var7 : var1.getAsJsonArray("members")) {
            JsonObject var8 = var7.getAsJsonObject();
            CloudSocial.I1lIIII1III1lIlIl1l var9 = new CloudSocial.I1lIIII1III1lIlIl1l(
               var8.get("uid").getAsLong(), l1I1IlllIlI(var8, "name"), l1I1IlllIlI(var8, "mc"), var8.has("online") && var8.get("online").getAsBoolean()
            );
            var4.add(var9);
            if (var9.uid() != this.lI11I1llllIIlIll.llIll1lIlIIlIlII() && var9.I1IIl1lllI1111I1ll()) {
               var5.add(var9.uid());
               if (this.lI11I1llllIIlIll.state().CloudManager(var9.uid()) == null) {
                  this.lI11I1llllIIlIll.state().II1Il11l111II11IIl(var9.uid(), var9.username(), var9.CosmeticsCatalog());
               }
            }
         }

         ArrayList var13 = new ArrayList();
         if (var1.has("invited")) {
            for (JsonElement var16 : var1.getAsJsonArray("invited")) {
               JsonObject var18 = var16.getAsJsonObject();
               var13.add(new CloudSocial.IllI1l1l1(var18.get("uid").getAsLong(), l1I1IlllIlI(var18, "name")));
            }
         }

         this.lI11I1llllIIlIll.state().II1Il11l111II11IIl(var5);
         CloudSocial.Animation var15 = this.lI1111IlIIllllI1I1llIl1;
         this.lI1111IlIIllllI1I1llIl1 = new CloudSocial.Animation(
            var2,
            l1I1IlllIlI(var1, "name"),
            var1.get("leader").getAsLong(),
            var1.has("created") ? var1.get("created").getAsLong() : 0L,
            Collections.unmodifiableList(var4),
            Collections.unmodifiableList(var13)
         );
         if (var15 == null || var15.lIllIIIll11llIlll1ll1l() != var2) {
            synchronized (this) {
               this.I11l111111.removeIf(var2x -> var2x.lIllIIIll11llIlll1ll1l() == var2);
            }

            long var17 = this.l11Il1I1lI11l;
            if (var17 != 0L) {
               this.l11Il1I1lI11l = 0L;
               if (System.currentTimeMillis() - this.IIlII11lll11I1IlllIlll1I11l11l <= 15000L) {
                  this.lI11I1llllIIlIll.II1Il11l111II11IIl(3, PotionItemFilter(var17));
               }
            }
         }
      }
   }

   public String llII111111() {
      return this.lI11lll1ll11I;
   }

   private static String IllI1l1l1(String var0, int var1) {
      if (var0 == null) {
         return "";
      }

      String var2 = var0.strip();
      return var2.length() > var1 ? var2.substring(0, var1) : var2;
   }

   public CloudSocial.I1l11IIlIIIll1l1lI1II I1lI1lll1ll11Il() {
      return this.lIII1Il1lll1IlI1I1lI;
   }

   public CloudSocial.I1l11IIlIIIll1l1lI1II IIl1IlII1III1IIl1IIl(long var1) {
      return var1 != 0L && var1 == this.lI11I1llllIIlIll.llIll1lIlIIlIlII()
         ? this.lIII1Il1lll1IlI1I1lI
         : this.lI1llIl1lI1Il11lll11ll1I11l1.getOrDefault(var1, CloudSocial.I1l11IIlIIIll1l1lI1II.I111lII1);
   }

   public synchronized void II1Il11l111II11IIl(CloudSocial.lIll1Il1lll111l11l1I1llllI var1) {
      this.l111Illlll11I1IIIl.remove(var1);
      this.version++;
   }

   private void l1I1IIl111Il1l1l(JsonObject var1) {
      String var2 = l1I1IlllIlI(var1, "code");
      this.lI11lll1ll11I = var2;
      ArrayList var3;
      synchronized (this) {
         var3 = new ArrayList<>(this.II1111llIIl1);
         this.II1111llIIl1.clear();
      }

      for (Consumer var5 : var3) {
         var5.accept(var2);
      }
   }

   public static Map<WardrobeSlot, String> II1Il11l111II11IIl(WardrobeManager var0, Collection<String> var1) {
      EnumMap var2 = new EnumMap<>(WardrobeSlot.class);

      for (String var4 : var1) {
         WardrobeItem var5 = var0.lll11lI1I1I().lI1lIl1I111II1l1II(var4);
         if (var5 != null) {
            var2.put(var5.I11I1I1l1(), var5.RotationManager());
         }
      }

      return var2;
   }

   public List<String> lIl1IllIII1lI(String var1) {
      return var1 == null ? List.of() : this.II1l11I11I1IIlIlII11l11l.getOrDefault(var1.toLowerCase(Locale.ROOT), List.of());
   }

   void I1lIIl1Il1lIll1lIl1l11lIlI() {
      this.version++;
   }

   public boolean MotorRotationConfig() {
      return this.lI1111IlIIllllI1I1llIl1 != null;
   }

   public synchronized List<CloudSocial.II1Il11l111II11IIl> TokenRotationConfig() {
      ArrayList var1 = new ArrayList<>(this.llI1II11l11lllIl1.values());
      var1.sort((var0, var1x) -> Long.compare(var1x.time(), var0.time()));
      return var1;
   }

   public void lI1IlIl1I11II111l11l(long var1) {
      if (this.lI1111IlIIllllI1I1llIl1 == null) {
         if (this.lI1Il1ll1l1l11III()) {
            this.l11Il1I1lI11l = var1;
            this.IIlII11lll11I1IlllIlll1I11l11l = System.currentTimeMillis();
            this.lIl11I1111lIll1lIll("");
         }
      } else {
         this.lI11I1llllIIlIll.II1Il11l111II11IIl(3, PotionItemFilter(var1));
      }
   }

   public synchronized void Illll1l1l1Il(long var1) {
      CloudSocial.II1Il11l111II11IIl var3 = this.llI1II11l11lllIl1.get(var1);
      if (var3 != null) {
         if (var3.lIllIIIll11llIlll1ll1l() > 0L && var3.uid() == this.lI11I1llllIIlIll.llIll1lIlIIlIlII() && this.lI1Il1ll1l1l11III()) {
            JsonObject var4 = new JsonObject();
            var4.addProperty("id", var1);
            this.lI11I1llllIIlIll.II1Il11l111II11IIl(24, var4);
         } else {
            this.llI1II11l11lllIl1.remove(var1);
            this.version++;
         }
      }
   }

   private void l111lIl1l11lll11Ill11Il1111II1() {
      while (this.llI1II11l11lllIl1.size() > 32) {
         CloudSocial.II1Il11l111II11IIl var1 = null;

         for (CloudSocial.II1Il11l111II11IIl var3 : this.llI1II11l11lllIl1.values()) {
            if (var1 == null || var3.time() < var1.time()) {
               var1 = var3;
            }
         }

         this.llI1II11l11lllIl1.remove(var1.lIllIIIll11llIlll1ll1l());
      }
   }

   private static CloudSocial.II1Il11l111II11IIl ItemFilter(JsonObject var0) {
      ArrayList var1 = new ArrayList();
      if (var0.has("items")) {
         for (JsonElement var3 : var0.getAsJsonArray("items")) {
            if (var1.size() >= 64) {
               break;
            }

            JsonArray var4 = var3.getAsJsonArray();
            var1.add(
               new CloudSocial.l1I1IlllIlI(
                  IllI1l1l1(var4.get(0).getAsString(), 256),
                  var4.get(1).getAsInt(),
                  var4.size() > 2 ? var4.get(2).getAsInt() : 0,
                  var4.size() > 3 ? var4.get(3).getAsInt() : 0,
                  var4.size() > 4 && var4.get(4).getAsInt() != 0
               )
            );
         }
      }

      return new CloudSocial.II1Il11l111II11IIl(
         var0.get("id").getAsLong(),
         var0.get("uid").getAsLong(),
         l1I1IlllIlI(var0, "name"),
         l1I1IlllIlI(var0, "server"),
         l1I1IlllIlI(var0, "dim"),
         var0.get("x").getAsDouble(),
         var0.get("y").getAsDouble(),
         var0.get("z").getAsDouble(),
         l1I1IlllIlI(var0, "cause"),
         List.copyOf(var1),
         var0.has("xp") ? var0.get("xp").getAsInt() : 0,
         var0.has("time") ? var0.get("time").getAsLong() : 0L
      );
   }

   private synchronized void IllI1l1l1(I111IIll11l.lIll1Il1lll111l11l1I1llllI var1, JsonObject var2) {
      String var3 = l1I1IlllIlI(var2, "code");
      if (!this.l1I1IlllIlI(var1)) {
         this.l111Illlll11I1IIIl.removeIf(var2x -> var2x.Ill1lI1l1IlI1ll1llll().equals(var3) || II1Il11l111II11IIl(var2x.l1Ill1lI1Il1IllIIIIllI1(), var1));
         this.l111Illlll11I1IIIl
            .add(
               new CloudSocial.lIll1Il1lll111l11l1I1llllI(
                  var3,
                  l1I1IlllIlI(var2, "name"),
                  var1.uid(),
                  var1.username(),
                  var2.has("members") ? var2.get("members").getAsInt() : 0,
                  System.currentTimeMillis()
               )
            );
         Animation(this.l111Illlll11I1IIIl);
      }
   }

   public void II1Il11l111II11IIl(long var1, String var3, String var4, double var5, double var7, double var9, String var11, String var12, int var13) {
      JsonObject var14 = new JsonObject();
      if (var1 > 0L) {
         var14.addProperty("id", var1);
      }

      var14.addProperty("server", var3);
      var14.addProperty("dim", var4);
      var14.addProperty("x", var5);
      var14.addProperty("y", var7);
      var14.addProperty("z", var9);
      var14.addProperty("name", IllI1l1l1(var11, 32));
      var14.addProperty("icon", var12);
      var14.addProperty("color", var13);
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(10, var14);
   }

   private synchronized void lIIIlI1III1(JsonObject var1) {
      CloudSocial.II1Il11l111II11IIl var2 = ItemFilter(var1);
      this.llI1II11l11lllIl1.put(var2.lIllIIIll11llIlll1ll1l(), var2);
      this.l111lIl1l11lll11Ill11Il1111II1();
   }

   public synchronized List<CloudSocial.l1IIl11lI> IIlIIIIl1llI() {
      return new ArrayList<>(this.II1Illl11l1I1lIlIIIIllI1IIllI.values());
   }

   public CloudSocial.I1I1lI111lII1 l1I1llll1llIIl11llll() {
      return this.lIlIl11l1lll1l1I1l1l1ll1IlI1;
   }

   private void IlIl1llI1II11lI111lIl1() {
      Iterator var1 = this.II1Illl11l1I1lIlIIIIllI1IIllI.keySet().iterator();

      while (this.II1Illl11l1I1lIlIIIIllI1IIllI.size() > 128 && var1.hasNext()) {
         var1.next();
         var1.remove();
      }
   }

   private synchronized void I1l11IIlIIIll1l1lI1II(JsonObject var1) {
      CloudSocial.l1IIl11lI var2 = l11IllI1I11(var1);
      this.II1Illl11l1I1lIlIIIIllI1IIllI.put(var2.lIllIIIll11llIlll1ll1l(), var2);
      this.IlIl1llI1II11lI111lIl1();
   }

   private static CloudSocial.I1l11IIlIIIll1l1lI1II l1IIIIl1lII1IlIIIll1(JsonObject var0) {
      return new CloudSocial.I1l11IIlIIIll1l1lI1II(
         l1I1IlllIlI(var0, "status"),
         l1I1IlllIlI(var0, "text"),
         l1I1IlllIlI(var0, "join"),
         l1I1IlllIlI(var0, "mode"),
         l1I1IlllIlI(var0, "server"),
         var0.has("since") ? var0.get("since").getAsLong() : 0L
      );
   }

   CloudSocial(CloudManager var1, Path var2) {
      this.lI11I1llllIIlIll = var1;
   }

   public synchronized void l1I1IlllIlI(
      String var1, String var2, double var3, double var5, double var7, String var9, List<CloudSocial.l1I1IlllIlI> var10, int var11
   ) {
      CloudSocial.II1Il11l111II11IIl var12 = new CloudSocial.II1Il11l111II11IIl(
         this.l1llII1IIlIlIIlI1--,
         this.lI11I1llllIIlIll.llIll1lIlIIlIlII() == 0L ? CloudManager.accountUid() : this.lI11I1llllIIlIll.llIll1lIlIIlIlII(),
         CloudManager.accountName(),
         var1,
         var2,
         var3,
         var5,
         var7,
         var9,
         List.copyOf(var10),
         var11,
         System.currentTimeMillis()
      );
      this.llI1II11l11lllIl1.put(var12.lIllIIIll11llIlll1ll1l(), var12);
      this.l111lIl1l11lll11Ill11Il1111II1();
      this.version++;
   }

   void II1Il11l111II11IIl(I111IIll11l.lIll1Il1lll111l11l1I1llllI var1) {
      JsonObject var2 = var1.lIll1II1l111IIIIII1l();

      try {
         switch (var1.kind()) {
            case 1:
               this.lI1llIl1lI1Il11lll11ll1I11l1.put(var1.uid(), l1IIIIl1lII1IlIIIll1(var2));
               break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 22:
            case 23:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            default:
               return;
            case 10:
               this.I1l11IIlIIIll1l1lI1II(var2);
               break;
            case 11:
               this.I1I1lI111lII1(var2);
               break;
            case 12:
               this.lIIIlI1III1(var2);
               break;
            case 13:
               this.l1I1IlllIlI(var1, var2);
               break;
            case 21:
               this.l1lll11l1l(var1, var2);
               break;
            case 24:
               this.IIl1IlII1III1IIl1IIl(var2);
               break;
            case 40:
               this.Animation(var2);
               break;
            case 41:
               this.II1Il11l111II11IIl(var1, var2);
               break;
            case 42:
               this.Ill111IlI11l(var2);
               break;
            case 43:
               this.lIll1Il1lll111l11l1I1llllI(var2);
               break;
            case 44:
               this.IlllIlI1I111IIIlI1I1llI1l = Illll1l1l1Il(var2);
               break;
            case 45:
               this.l11II1IIl1IIlIll1IIl(var2);
               break;
            case 46:
               this.IllI1l1l1(var1, var2);
               break;
            case 47:
               this.l1I1IIl111Il1l1l(var2);
               break;
            case 48:
               this.IIIlll111l111(var2);
               break;
            case 49:
               this.lI1IlIl1I11II111l11l(var2);
            case 50:
               break;
            case 51:
               this.lll1lI111I1lII1I1I1lllI1 = var1.uid();
               this.Il1lIl111lIlll1Illll++;
         }
      } catch (RuntimeException var6) {
         l1I1l11llIIlIIl111l1lllI1I.warn(
            "Облако: событие {} от {}#{} не разобрано — {}", new Object[]{var1.kind(), var1.username(), var1.uid(), var6.toString()}
         );
         return;
      }

      synchronized (this) {
         this.version++;
      }

      EventManager.call(new lIllll1l1II1Il1Il(var1));
   }

   public synchronized int I1llll1l111IlI11l11IIIl1I1I11I_R1() {
      this.l1Il1IlI1IllIl1I();
      return this.I11l111111.size() + this.l111Illlll11I1IIIl.size() + this.IIlll1lIII1l1II.size();
   }

   private synchronized void l1lll11l1l(I111IIll11l.lIll1Il1lll111l11l1I1llllI var1, JsonObject var2) {
      if (!this.l1I1IlllIlI(var1)) {
         this.IIlll1lIII1l1II.removeIf(var1x -> var1x.l1Ill1lI1Il1IllIIIIllI1() == var1.uid());
         this.IIlll1lIII1l1II
            .add(
               new CloudSocial.l1lll11l1l(
                  var1.uid(),
                  var1.username(),
                  l1I1IlllIlI(var2, "mc"),
                  l1I1IlllIlI(var2, "join"),
                  l1I1IlllIlI(var2, "mode"),
                  l1I1IlllIlI(var2, "server"),
                  l1I1IlllIlI(var2, "note"),
                  System.currentTimeMillis()
               )
            );
         Animation(this.IIlll1lIII1l1II);
      }
   }

   private synchronized void IIl1IlII1III1IIl1IIl(JsonObject var1) {
      this.llI1II11l11lllIl1.remove(var1.get("id").getAsLong());
   }

   public synchronized List<CloudSocial.Ill111IlI11l> Illl11Illl1ll() {
      this.l1Il1IlI1IllIl1I();
      return new ArrayList<>(this.I11l111111);
   }

   public long I1llI1lI1II1l1lI1IlIl() {
      return this.llll1lIIIIIl11II11l1lI11lIl1;
   }

   public synchronized List<CloudSocial.l1lll11l1l> lIIIIIll1IIlIllIIl11IlllI1ll() {
      this.l1Il1IlI1IllIl1I();
      return new ArrayList<>(this.IIlll1lIII1l1II);
   }

   public void II1Il11l111II11IIl(
      String var1, String var2, double var3, double var5, double var7, String var9, List<CloudSocial.l1I1IlllIlI> var10, int var11
   ) {
      JsonObject var12 = new JsonObject();
      var12.addProperty("server", var1);
      var12.addProperty("dim", var2);
      var12.addProperty("x", var3);
      var12.addProperty("y", var5);
      var12.addProperty("z", var7);
      var12.addProperty("cause", IllI1l1l1(var9, 120));
      var12.addProperty("xp", var11);
      JsonArray var13 = new JsonArray();

      for (CloudSocial.l1I1IlllIlI var15 : var10) {
         if (var13.size() >= 64) {
            break;
         }

         JsonArray var16 = new JsonArray();
         var16.add(var15.RotationManager());
         var16.add(var15.count());
         var16.add(var15.IlI1111II1l1lI());
         var16.add(var15.lllllIIII1l1111IllI());
         var16.add(var15.Il11II1lIl1II1l1IIlI() ? 1 : 0);
         var13.add(var16);
      }

      var12.add("items", var13);
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(12, var12);
   }

   public void II1Il11l111II11IIl(long var1, String var3, String var4, String var5, String var6) {
      JsonObject var7 = PotionItemFilter(var1);
      var7.addProperty("join", IllI1l1l1(var3, 80));
      var7.addProperty("mode", IllI1l1l1(var4, 40));
      var7.addProperty("server", IllI1l1l1(var5, 64));
      var7.addProperty("note", IllI1l1l1(var6, 60));
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(21, var7);
   }

   private static Map<String, CloudSocial.l11II1IIl1IIlIll1IIl> IlIlII1l1lI1I1l1III1llllI1111(JsonObject var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      if (var0 != null) {
         for (Entry var3 : var0.entrySet()) {
            JsonObject var4 = ((JsonElement)var3.getValue()).getAsJsonObject();
            var1.put(
               (String)var3.getKey(),
               new CloudSocial.l11II1IIl1IIlIll1IIl(var4.get("ms").getAsLong(), var4.get("kills").getAsLong(), var4.get("deaths").getAsLong())
            );
         }
      }

      return var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void IlIlII1l1lI1I1l1III1llllI1111(long var1) {
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(19, PotionItemFilter(var1));
   }

   public void ItemFilter(long var1) {
      JsonObject var3 = new JsonObject();
      var3.addProperty("id", var1);
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(11, var3);
   }

   private static List<String> NbtItemFilter(JsonObject var0) {
      ArrayList var1 = new ArrayList();

      for (JsonElement var3 : var0.getAsJsonArray("items")) {
         if (var1.size() >= 64) {
            break;
         }

         var1.add(IllI1l1l1(var3.getAsString(), 256));
      }

      return var1;
   }

   private static <ratioSetting> void Animation(List<ratioSetting> var0) {
      while (var0.size() > 8) {
         var0.remove(0);
      }
   }

   private static JsonObject PotionItemFilter(long var0) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("uid", var0);
      return var2;
   }

   public void l1I1IlllIlI(int var1, int var2) {
      JsonObject var3 = new JsonObject();
      var3.addProperty("kills", var1);
      var3.addProperty("deaths", var2);
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(14, var3);
   }

   static org.zenith.II1Il11l111II11IIl l1lIII1I1l() {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
   }

   public int version() {
      if (__avt == 23070) {
         return this.version;
      } else {
         throw new IllegalStateException();
      }
   }

   private void lI1IlIl1I11II111l11l(JsonObject var1) {
      String var2 = l1I1IlllIlI(var1, "code");
      long var3 = var1.has("uid") ? var1.get("uid").getAsLong() : 0L;
      this.lI1IlIII1lIl1lIIIlll1Ill = new CloudSocial.MojangApi(var2, var3, System.currentTimeMillis());
      if ("look_missing".equals(var2)) {
         ArrayList var5;
         synchronized (this) {
            var5 = new ArrayList<>(this.lI1l1I1IIII);
            this.lI1l1I1IIII.clear();
         }

         for (Consumer var7 : var5) {
            var7.accept(null);
         }
      }

      if ("mate_gone".equals(var2) && var3 != 0L) {
         CloudSocial.Animation var10 = this.lI1111IlIIllllI1I1llIl1;
         if (var10 == null || var10.I1l1llll1llIlIl1II11II(var3) == null) {
            HashSet var11 = new HashSet();

            for (I1lIl1lIIl1l111lllIlIIlIIlI1 var8 : this.lI11I1llllIIlIll.state().l1Ill111l1ll1IlllIl11()) {
               if (var8.uid() != var3) {
                  var11.add(var8.uid());
               }
            }

            this.lI11I1llllIIlIll.state().II1Il11l111II11IIl(var11);
         }
      }
   }

   public boolean l1I1IIl111Il1l1l(long var1) {
      CloudSocial.I1I1lI111lII1 var3 = this.lIlIl11l1lll1l1I1l1l1ll1IlI1;
      if (var3 != null && var1 != this.lI11I1llllIIlIll.llIll1lIlIIlIlII()) {
         for (CloudSocial.I1lIIII1III1lIlIl1l var5 : var3.ll11IIll1l11l1l1111I1()) {
            if (var5.uid() == var1) {
               return !this.lI11I1llllIIlIll.prefs().CloudPresence(var5.username());
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean II1Il11l111II11IIl(long var0, I111IIll11l.lIll1Il1lll111l11l1I1llllI var2) {
      return var2.uid() != 0L && var0 == var2.uid();
   }

   public void llI1l111111I1lll1IIl11lllIIl1(String var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("name", IllI1l1l1(var1, 24));
      this.lI11I1llllIIlIll.II1Il11l111II11IIl(16, var2);
   }

   private static CloudSocial.lIIIlI1III1 Illll1l1l1Il(JsonObject var0) {
      ArrayList var1 = new ArrayList();
      if (var0.has("weeks")) {
         for (JsonElement var3 : var0.getAsJsonArray("weeks")) {
            var1.add(var3.getAsString());
         }
      }

      ArrayList var6 = new ArrayList();

      for (JsonElement var4 : var0.getAsJsonArray("entries")) {
         JsonObject var5 = var4.getAsJsonObject();
         var6.add(
            new CloudSocial.IIl1IlII1III1IIl1IIl(
               var5.get("uid").getAsLong(),
               l1I1IlllIlI(var5, "name"),
               var5.has("self") && var5.get("self").getAsBoolean(),
               var5.has("online") && var5.get("online").getAsBoolean(),
               IlIlII1l1lI1I1l1III1llllI1111(var5.getAsJsonObject("servers")),
               IlIlII1l1lI1I1l1III1llllI1111(var5.getAsJsonObject("prev"))
            )
         );
      }

      return new CloudSocial.lIIIlI1III1(
         l1I1IlllIlI(var0, "week"),
         l1I1IlllIlI(var0, "prevWeek"),
         l1I1IlllIlI(var0, "current"),
         List.copyOf(var1),
         List.copyOf(var6),
         System.currentTimeMillis()
      );
   }

   public static final class I1I1lI111lII1 {
      private final String l111ll11I1I1I;
      private final String II1llIl1I1Il1lII1I11;
      private final long lIlll111lIlll1l1l111lI1lI1;
      private final List<CloudSocial.I1lIIII1III1lIlIl1l> Illll1Il11Illl1Il1Ill1IlIIII;
      private static final int __avt = 23070;

      public String Ill1lI1l1IlI1ll1llll() {
         return this.l111ll11I1I1I;
      }

      public I1I1lI111lII1(String var1, String var2, long var3, List<CloudSocial.I1lIIII1III1lIlIl1l> var5) {
         this.l111ll11I1I1I = var1;
         this.II1llIl1I1Il1lII1I11 = var2;
         this.lIlll111lIlll1l1l111lI1lI1 = var3;
         this.Illll1Il11Illl1Il1Ill1IlIIII = var5;
      }

      @Override
      public final String toString() {
         return "I1I1lI111lII1[" + "code=" + this.l111ll11I1I1I + ", " + "name=" + this.II1llIl1I1Il1lII1I11 + ", " + "owner=" + this.lIlll111lIlll1l1l111lI1lI1 + ", " + "members=" + this.Illll1Il11Illl1Il1Ill1IlIIII + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l111ll11I1I1I, this.II1llIl1I1Il1lII1I11, this.lIlll111lIlll1l1l111lI1lI1, this.Illll1Il11Illl1Il1Ill1IlIIII);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long IlI11I1llI1IIlIIIIlII1l1() {
         return this.lIlll111lIlll1l1l111lI1lI1;
      }

      public String name() {
         return this.II1llIl1I1Il1lII1I11;
      }

      public List<CloudSocial.I1lIIII1III1lIlIl1l> ll11IIll1l11l1l1111I1() {
         return this.Illll1Il11Illl1Il1Ill1IlIIII;
      }
   }

   public static final class I1l11IIlIIIll1l1lI1II {
      private final String l1lI1I111Ill;
      private final String llIIIIllIIl11l11I1llll1I11I;
      private final String I1llIlIl1lIlllIIllIll1;
      private final String lIlI1I11111I11lI1;
      private final String lII1llIIlII11Ill1I1IlIlIl;
      private final long since;
      public static final CloudSocial.I1l11IIlIIIll1l1lI1II I111lII1 = new CloudSocial.I1l11IIlIIIll1l1lI1II(
         "online", "", "", "", "", 0L
      );
      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public I1l11IIlIIIll1l1lI1II(String var1, String var2, String var3, String var4, String var5, long var6) {
         this.l1lI1I111Ill = var1;
         this.llIIIIllIIl11l11I1llll1I11I = var2;
         this.I1llIlIl1lIlllIIllIll1 = var3;
         this.lIlI1I11111I11lI1 = var4;
         this.lII1llIIlII11Ill1I1IlIlIl = var5;
         this.since = var6;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l1lI1I111Ill, this.llIIIIllIIl11l11I1llll1I11I, this.I1llIlIl1lIlllIIllIll1, this.lIlI1I11111I11lI1, this.lII1llIIlII11Ill1I1IlIlIl, this.since);
      }

      public String mode() {
         return this.lIlI1I11111I11lI1;
      }

      @Override
      public final String toString() {
         return "I1l11IIlIIIll1l1lI1II[" + "status=" + this.l1lI1I111Ill + ", " + "text=" + this.llIIIIllIIl11l11I1llll1I11I + ", " + "join=" + this.I1llIlIl1lIlllIIllIll1 + ", " + "mode=" + this.lIlI1I11111I11lI1 + ", " + "server=" + this.lII1llIIlII11Ill1I1IlIlIl + ", " + "since=" + this.since + "]";
      }

      public String text() {
         return this.llIIIIllIIl11l11I1llll1I11I;
      }

      public String IlllI11IlII1llIllll1() {
         return this.I1llIlIl1lIlllIIllIll1;
      }

      public long lI11II1Ill111l11llI1Il11I1lIll() {
         return this.since;
      }

      public String l1II1IlIlIlIlI11I1() {
         return this.l1lI1I111Ill;
      }

      public String server() {
         return this.lII1llIIlII11Ill1I1IlIlIl;
      }
   }

   public static final class I1lIIII1III1lIlIl1l {
      private final long I111Il11llI1lI;
      private final String l1I1lllll1I1lI11l1I;
      private final String I1II1l1IIl1I1lIIIlIIl1I1III;
      private final boolean ll111111lI1IllllIll1;
      private static final int __avt = 23070;

      public String username() {
         return this.l1I1lllll1I1lI11l1I;
      }

      public boolean I1IIl1lllI1111I1ll() {
         return this.ll111111lI1IllllIll1;
      }

      @Override
      public final String toString() {
         return "I1lIIII1III1lIlIl1l[" + "uid=" + this.I111Il11llI1lI + ", " + "username=" + this.l1I1lllll1I1lI11l1I + ", " + "mcName=" + this.I1II1l1IIl1I1lIIIlIIl1I1III + ", " + "online=" + this.ll111111lI1IllllIll1 + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long uid() {
         return this.I111Il11llI1lI;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I111Il11llI1lI, this.l1I1lllll1I1lI11l1I, this.I1II1l1IIl1I1lIIIlIIl1I1III, this.ll111111lI1IllllIll1);
      }

      public I1lIIII1III1lIlIl1l(long var1, String var3, String var4, boolean var5) {
         this.I111Il11llI1lI = var1;
         this.l1I1lllll1I1lI11l1I = var3;
         this.I1II1l1IIl1I1lIIIlIIl1I1III = var4;
         this.ll111111lI1IllllIll1 = var5;
      }

      public String CosmeticsCatalog() {
         return this.I1II1l1IIl1I1lIIIlIIl1I1III;
      }
   }

   public static final class II1Il11l111II11IIl {
      private final long IIlIIl1I111lIl11l;
      private final long I1l1I1I11Il1IllIl1;
      private final String II1IlI1l11I1llI11IllI1lI1l;
      private final String lIllll1IlllI1ll1ll;
      private final String l1IlIl1lllllllI1l1;
      private final double Ill1ll1I11l1lllIIl;
      private final double lIIIlllI11I1III1l1lIlIl;
      private final double l1IllI11l1lI1ll11I;
      private final String llIl1I11IIII;
      private final List<CloudSocial.l1I1IlllIlI> lIl1lllI1l1I1IllI1;
      private final int ll1lI11lll1Il11II1Ill1I111I;
      private final long II1I111I11lI1;
      private static final int __avt = 23070;

      public String name() {
         return this.II1IlI1l11I1llI11IllI1lI1l;
      }

      public II1Il11l111II11IIl(
         long var1,
         long var3,
         String var5,
         String var6,
         String var7,
         double var8,
         double var10,
         double var12,
         String var14,
         List<CloudSocial.l1I1IlllIlI> var15,
         int var16,
         long var17
      ) {
         this.IIlIIl1I111lIl11l = var1;
         this.I1l1I1I11Il1IllIl1 = var3;
         this.II1IlI1l11I1llI11IllI1lI1l = var5;
         this.lIllll1IlllI1ll1ll = var6;
         this.l1IlIl1lllllllI1l1 = var7;
         this.Ill1ll1I11l1lllIIl = var8;
         this.lIIIlllI11I1III1l1lIlIl = var10;
         this.l1IllI11l1lI1ll11I = var12;
         this.llIl1I11IIII = var14;
         this.lIl1lllI1l1I1IllI1 = var15;
         this.ll1lI11lll1Il11II1Ill1I111I = var16;
         this.II1I111I11lI1 = var17;
      }

      public List<CloudSocial.l1I1IlllIlI> IIlI1lIlI1I1l1I11l1lII1IIlI() {
         return this.lIl1lllI1l1I1IllI1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "id=" + this.IIlIIl1I111lIl11l + ", " + "uid=" + this.I1l1I1I11Il1IllIl1 + ", " + "name=" + this.II1IlI1l11I1llI11IllI1lI1l + ", " + "server=" + this.lIllll1IlllI1ll1ll + ", " + "dimension=" + this.l1IlIl1lllllllI1l1 + ", " + "x=" + this.Ill1ll1I11l1lllIIl + ", " + "y=" + this.lIIIlllI11I1III1l1lIlIl + ", " + "z=" + this.l1IllI11l1lI1ll11I + ", " + "cause=" + this.llIl1I11IIII + ", " + "items=" + this.lIl1lllI1l1I1IllI1 + ", " + "xp=" + this.ll1lI11lll1Il11II1Ill1I111I + ", " + "time=" + this.II1I111I11lI1 + "]";
      }

      public double ll1I1I1Il1l111l1I11Ill11I11l1() {
         return this.Ill1ll1I11l1lllIIl;
      }

      public double ll1II11l1lI1llI() {
         return this.lIIIlllI11I1III1l1lIlIl;
      }

      public long uid() {
         return this.I1l1I1I11Il1IllIl1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IIlIIl1I111lIl11l, this.I1l1I1I11Il1IllIl1, this.II1IlI1l11I1llI11IllI1lI1l, this.lIllll1IlllI1ll1ll, this.l1IlIl1lllllllI1l1, this.Ill1ll1I11l1lllIIl, this.lIIIlllI11I1III1l1lIlIl, this.l1IllI11l1lI1ll11I, this.llIl1I11IIII, this.lIl1lllI1l1I1IllI1, this.ll1lI11lll1Il11II1Ill1I111I, this.II1I111I11lI1);
      }

      public long time() {
         return this.II1I111I11lI1;
      }

      public String server() {
         return this.lIllll1IlllI1ll1ll;
      }

      public double l11I1l1l11l111IIl1() {
         return this.l1IllI11l1lI1ll11I;
      }

      public String dimension() {
         return this.l1IlIl1lllllllI1l1;
      }

      public String l1l1Il1Il1l11II() {
         return this.llIl1I11IIII;
      }

      public long lIllIIIll11llIlll1ll1l() {
         return this.IIlIIl1I111lIl11l;
      }

      public int ll1IlIIIII11l() {
         return this.ll1lI11lll1Il11II1Ill1I111I;
      }
   }

   public static final class IIl1IlII1III1IIl1IIl {
      private final long llI11I1IlIl1I1l1l1ll1lIlI;
      private final String ll1lIIIIIl1;
      private final boolean I1II1III1lII11lII;
      private final boolean llIIlI111lII;
      private final Map<String, CloudSocial.l11II1IIl1IIlIll1IIl> ll111Il11IIIIl;
      private final Map<String, CloudSocial.l11II1IIl1IIlIll1IIl> IIIIll1l1l1l;
      private static final int __avt = 23070;

      public Map<String, CloudSocial.l11II1IIl1IIlIll1IIl> l1lI1l11Il1lI1lII() {
         return this.IIIIll1l1l1l;
      }

      public CloudSocial.l11II1IIl1IIlIll1IIl I11lI1lI1llI1ll1Il11111() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         CloudSocial.l11II1IIl1IIlIll1IIl var1 = CloudSocial.l11II1IIl1IIlIll1IIl.lII1Il1lI11l1;

         for (CloudSocial.l11II1IIl1IIlIll1IIl var3 : this.IIIIll1l1l1l.values()) {
            var1 = var1.II1Il11l111II11IIl(var3);
         }

         return var1;
      }

      public long uid() {
         return this.llI11I1IlIl1I1l1l1ll1lIlI;
      }

      public boolean I1IIl1lllI1111I1ll() {
         return this.llIIlI111lII;
      }

      public String name() {
         return this.ll1lIIIIIl1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean IllIllIlIIIIl1() {
         return this.I1II1III1lII11lII;
      }

      public CloudSocial.l11II1IIl1IIlIll1IIl VoiceManager() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         CloudSocial.l11II1IIl1IIlIll1IIl var1 = CloudSocial.l11II1IIl1IIlIll1IIl.lII1Il1lI11l1;

         for (CloudSocial.l11II1IIl1IIlIll1IIl var3 : this.ll111Il11IIIIl.values()) {
            var1 = var1.II1Il11l111II11IIl(var3);
         }

         return var1;
      }

      public Map<String, CloudSocial.l11II1IIl1IIlIll1IIl> II1lIIllI1l1IIlIIII() {
         return this.ll111Il11IIIIl;
      }

      public IIl1IlII1III1IIl1IIl(
         long var1,
         String var3,
         boolean var4,
         boolean var5,
         Map<String, CloudSocial.l11II1IIl1IIlIll1IIl> var6,
         Map<String, CloudSocial.l11II1IIl1IIlIll1IIl> var7
      ) {
         this.llI11I1IlIl1I1l1l1ll1lIlI = var1;
         this.ll1lIIIIIl1 = var3;
         this.I1II1III1lII11lII = var4;
         this.llIIlI111lII = var5;
         this.ll111Il11IIIIl = var6;
         this.IIIIll1l1l1l = var7;
      }
   }

   public static final class Animation {
      private final long I1l1Ill1ll1lI1ll11lIlIl1lI1ll;
      private final String IIIlIIIll1Ill1Il111l1;
      private final long l111l1l1I11I1II1II1lIIIl;
      private final long II1lIII1I1111Il1ll11I1I1I1l1;
      private final List<CloudSocial.I1lIIII1III1lIlIl1l> llIIll1IIIII1lll111;
      private final List<CloudSocial.IllI1l1l1> I111III1IIl1lllI1;
      private static final int __avt = 23070;

      public String name() {
         return this.IIIlIIIll1Ill1Il111l1;
      }

      public CloudSocial.I1lIIII1III1lIlIl1l I1l1llll1llIlIl1II11II(long var1) {
         if (__avt == 23070) {
            for (CloudSocial.I1lIIII1III1lIlIl1l var4 : this.llIIll1IIIII1lll111) {
               if (var4.uid() == var1) {
                  return var4;
               }
            }

            return null;
         } else {
            throw new IllegalStateException();
         }
      }

      public List<CloudSocial.IllI1l1l1> I11IIll1llI1lI11Il1IllI1() {
         return this.I111III1IIl1lllI1;
      }

      public long lIllIIIll11llIlll1ll1l() {
         return this.I1l1Ill1ll1lI1ll11lIlIl1lI1ll;
      }

      public boolean SkullItemFilter(long var1) {
         if (__avt == 23070) {
            return this.l111l1l1I11I1II1II1lIIIl == var1;
         } else {
            throw new IllegalStateException();
         }
      }

      public long lIlI1I111IIlI11I1I1l() {
         return this.II1lIII1I1111Il1ll11I1I1I1l1;
      }

      public Animation(
         long var1,
         String var3,
         long var4,
         long var6,
         List<CloudSocial.I1lIIII1III1lIlIl1l> var8,
         List<CloudSocial.IllI1l1l1> var9
      ) {
         this.I1l1Ill1ll1lI1ll11lIlIl1lI1ll = var1;
         this.IIIlIIIll1Ill1Il111l1 = var3;
         this.l111l1l1I11I1II1II1lIIIl = var4;
         this.II1lIII1I1111Il1ll11I1I1I1l1 = var6;
         this.llIIll1IIIII1lll111 = var8;
         this.I111III1IIl1lllI1 = var9;
      }

      public long l1II1lIIlII() {
         return this.l111l1l1I11I1II1II1lIIIl;
      }

      public int BcTestNerv2RotationConfig() {
         int var1 = 0;

         for (CloudSocial.I1lIIII1III1lIlIl1l var3 : this.llIIll1IIIII1lll111) {
            if (var3.I1IIl1lllI1111I1ll()) {
               var1++;
            }
         }

         return var1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public List<CloudSocial.I1lIIII1III1lIlIl1l> ll11IIll1l11l1l1111I1() {
         return this.llIIll1IIIII1lll111;
      }
   }

   public static final class Ill111IlI11l {
      private final long lI1llI11IIlI1lII1l11ll1II1II;
      private final String IIl11I1I111l11l11IIl1ll1II11;
      private final long I111lI11l1I11lll1111lIlIl1lI;
      private final String Ill11IlI1IIlllllI1llI11;
      private final List<String> IllIl11lIIll1111111II1l11l1I;
      private final long IIll11IIl11l11IlllIlIIl1Il1;
      private static final int __avt = 23070;

      public long hashCode() {
         return 0L;
      }

      public Ill111IlI11l(long var1, String var3, long var4, String var6, List<String> var7, long var8) {
         this.lI1llI11IIlI1lII1l11ll1II1II = var1;
         this.IIl11I1I111l11l11IIl1ll1II11 = var3;
         this.I111lI11l1I11lll1111lIlIl1lI = var4;
         this.Ill11IlI1IIlllllI1llI11 = var6;
         this.IllIl11lIIll1111111II1l11l1I = var7;
         this.IIll11IIl11l11IlllIlIIl1Il1 = var8;
      }

      public List<String> ll11IIll1l11l1l1111I1() {
         return this.IllIl11lIIll1111111II1l11l1I;
      }

      @Override
      public final String toString() {
         return "Ill111IlI11l[" + "id=" + this.lI1llI11IIlI1lII1l11ll1II1II + ", " + "name=" + this.IIl11I1I111l11l11IIl1ll1II11 + ", " + "from=" + this.I111lI11l1I11lll1111lIlIl1lI + ", " + "fromName=" + this.Ill11IlI1IIlllllI1llI11 + ", " + "members=" + this.IllIl11lIIll1111111II1l11l1I + ", " + "received=" + this.IIll11IIl11l11IlllIlIIl1Il1 + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long l1Ill1lI1Il1IllIIIIllI1() {
         return this.I111lI11l1I11lll1111lIlIl1lI;
      }

      public String name() {
         return this.IIl11I1I111l11l11IIl1ll1II11;
      }

      public long lIllIIIll11llIlll1ll1l() {
         return this.lI1llI11IIlI1lII1l11ll1II1II;
      }

      public String IIlI1I11II1l1l11Il() {
         return this.Ill11IlI1IIlllllI1llI11;
      }

      public final int hashCode_R1() {
         return java.util.Objects.hash(this.lI1llI11IIlI1lII1l11ll1II1II, this.IIl11I1I111l11l11IIl1ll1II11, this.I111lI11l1I11lll1111lIlIl1lI, this.Ill11IlI1IIlllllI1llI11, this.IllIl11lIIll1111111II1l11l1I, this.IIll11IIl11l11IlllIlIIl1Il1);
      }

      public long llIl1l1lII1IllIIlI1() {
         return this.IIll11IIl11l11IlllIlIIl1Il1;
      }
   }

   public static final class IllI1l1l1 {
      private final long II1IIlIlIllIl1lI1;
      private final String lI1l1lIl1I1111l1llIl1;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "uid=" + this.II1IIlIlIllIl1lI1 + ", " + "name=" + this.lI1l1lIl1I1111l1llIl1 + "]";
      }

      public long uid() {
         return this.II1IIlIlIllIl1lI1;
      }

      public String name() {
         return this.lI1l1lIl1I1111l1llIl1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.II1IIlIlIllIl1lI1, this.lI1l1lIl1I1111l1llIl1);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public IllI1l1l1(long var1, String var3) {
         this.II1IIlIlIllIl1lI1 = var1;
         this.lI1l1lIl1I1111l1llIl1 = var3;
      }
   }

   public static final class l11II1IIl1IIlIll1IIl {
      private final long lI1III11II1I11111III1IIII;
      private final long Ill11I1l1II11ll1l1;
      private final long II1III1I1llII1Ill1ll1l111II1;
      public static final CloudSocial.l11II1IIl1IIlIll1IIl lII1Il1lI11l1 = new CloudSocial.l11II1IIl1IIlIll1IIl(0L, 0L, 0L);
      private static final int __avt = __aetherealVaultGate();

      public l11II1IIl1IIlIll1IIl(long var1, long var3, long var5) {
         this.lI1III11II1I11111III1IIII = var1;
         this.Ill11I1l1II11ll1l1 = var3;
         this.II1III1I1llII1Ill1ll1l111II1 = var5;
      }

      public long I11llllII1IIlI1Il1() {
         return this.Ill11I1l1II11ll1l1;
      }

      CloudSocial.l11II1IIl1IIlIll1IIl II1Il11l111II11IIl(CloudSocial.l11II1IIl1IIlIll1IIl var1) {
         if (__avt == 23070) {
            return new CloudSocial.l11II1IIl1IIlIll1IIl(
               this.lI1III11II1I11111III1IIII + var1.lI1III11II1I11111III1IIII,
               this.Ill11I1l1II11ll1l1 + var1.Ill11I1l1II11ll1l1,
               this.II1III1I1llII1Ill1ll1l111II1 + var1.II1III1I1llII1Ill1ll1l111II1
            );
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public final String toString() {
         return "l11II1IIl1IIlIll1IIl[" + "ms=" + this.lI1III11II1I11111III1IIII + ", " + "kills=" + this.Ill11I1l1II11ll1l1 + ", " + "deaths=" + this.II1III1I1llII1Ill1ll1l111II1 + "]";
      }

      public long II11IlIlIlI1ll1() {
         return this.lI1III11II1I11111III1IIII;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long I1l11111lII11I1ll11lIlII() {
         return this.II1III1I1llII1Ill1ll1l111II1;
      }
   }

   public static final class MojangApi {
      private final String II1ll11IlIl11;
      private final long lll1II1lIl;
      private final long II11l11I1111II1lIlIlll111Il;
      private static final int __avt = 23070;

      public long time() {
         return this.II11l11I1111II1lIlIlll111Il;
      }

      @Override
      public final String toString() {
         return "MojangApi[" + "code=" + this.II1ll11IlIl11 + ", " + "uid=" + this.lll1II1lIl + ", " + "time=" + this.II11l11I1111II1lIlIlll111Il + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.II1ll11IlIl11, this.lll1II1lIl, this.II11l11I1111II1lIlIlll111Il);
      }

      public long uid() {
         return this.lll1II1lIl;
      }

      public String Ill1lI1l1IlI1ll1llll() {
         return this.II1ll11IlIl11;
      }

      public MojangApi(String var1, long var2, long var4) {
         this.II1ll11IlIl11 = var1;
         this.lll1II1lIl = var2;
         this.II11l11I1111II1lIlIlll111Il = var4;
      }
   }

   public static final class l1I1IlllIlI {
      private final String IllIll1IIII11l1I1Il11lII1l1lIl;
      private final int llllI111ll1Il1I11ll111l1l1;
      private final int IIIlIIIl1lII1IIIIII1ll1IIIl;
      private final int l1II1llI1IlIIlIIlI11l1;
      private final boolean Il1I1IlIllIllI1lIlIl1l1llIIIIl;
      private static final int __avt = 23070;

      public boolean Il11II1lIl1II1l1IIlI() {
         return this.Il1I1IlIllIllI1lIlIl1l1llIIIIl;
      }

      public l1I1IlllIlI(String var1, int var2, int var3, int var4, boolean var5) {
         this.IllIll1IIII11l1I1Il11lII1l1lIl = var1;
         this.llllI111ll1Il1I11ll111l1l1 = var2;
         this.IIIlIIIl1lII1IIIIII1ll1IIIl = var3;
         this.l1II1llI1IlIIlIIlI11l1 = var4;
         this.Il1I1IlIllIllI1lIlIl1l1llIIIIl = var5;
      }

      public int IlI1111II1l1lI() {
         return this.IIIlIIIl1lII1IIIIII1ll1IIIl;
      }

      public String RotationManager() {
         return this.IllIll1IIII11l1I1Il11lII1l1lIl;
      }

      public int count() {
         return this.llllI111ll1Il1I11ll111l1l1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IllIll1IIII11l1I1Il11lII1l1lIl, this.llllI111ll1Il1I11ll111l1l1, this.IIIlIIIl1lII1IIIIII1ll1IIIl, this.l1II1llI1IlIIlIIlI11l1, this.Il1I1IlIllIllI1lIlIl1l1llIIIIl);
      }

      public int lllllIIII1l1111IllI() {
         return this.l1II1llI1IlIIlIIlI11l1;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "id=" + this.IllIll1IIII11l1I1Il11lII1l1lIl + ", " + "count=" + this.llllI111ll1Il1I11ll111l1l1 + ", " + "damage=" + this.IIIlIIIl1lII1IIIIII1ll1IIIl + ", " + "slot=" + this.l1II1llI1IlIIlIIlI11l1 + ", " + "glint=" + this.Il1I1IlIllIllI1lIlIl1l1llIIIIl + "]";
      }
   }

   public static final class l1IIl11lI {
      private final long I1ll1lllI11l1l1I1l1;
      private final String IllI1I11I1l;
      private final String II11l11ll111II1Il11II1IlIII1l;
      private final double I1I1llI11llI11I1lI;
      private final double l1lll11111I1l;
      private final double I1Il1I11IlI11;
      private final String ll1Il11ll1l11l1lIl;
      private final String llIllI1I1Il1IlIl1I1I1I1lIlI;
      private final int Il1IIl111IIll1III;
      private final long lII11I1I1lI111l1I1l1lII;
      private final String lI1II11lIl11IlI1Ill1I1III;
      private final long Il1Il11I1I1lllIlII1IlI;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public double l11I1l1l11l111IIl1() {
         return this.I1Il1I11IlI11;
      }

      public String I1lIlIIIII11IllIl() {
         return this.lI1II11lIl11IlI1Ill1I1III;
      }

      public double ll1II11l1lI1llI() {
         return this.l1lll11111I1l;
      }

      public String I1IlII1l1II1lI() {
         return this.llIllI1I1Il1IlIl1I1I1I1lIlI;
      }

      public String name() {
         return this.ll1Il11ll1l11l1lIl;
      }

      public double ll1I1I1Il1l111l1I11Ill11I11l1() {
         return this.I1I1llI11llI11I1lI;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1ll1lllI11l1l1I1l1, this.IllI1I11I1l, this.II11l11ll111II1Il11II1IlIII1l, this.I1I1llI11llI11I1lI, this.l1lll11111I1l, this.I1Il1I11IlI11, this.ll1Il11ll1l11l1lIl, this.llIllI1I1Il1IlIl1I1I1I1lIlI, this.Il1IIl111IIll1III, this.lII11I1I1lI111l1I1l1lII, this.lI1II11lIl11IlI1Ill1I1III, this.Il1Il11I1I1lllIlII1IlI);
      }

      public long name_R1() {
         return 0L;
      }

      public String server() {
         return this.IllI1I11I1l;
      }

      public long I1llI11ll1() {
         return this.lII11I1I1lI111l1I1l1lII;
      }

      public l1IIl11lI(
         long var1,
         String var3,
         String var4,
         double var5,
         double var7,
         double var9,
         String var11,
         String var12,
         int var13,
         long var14,
         String var16,
         long var17
      ) {
         this.I1ll1lllI11l1l1I1l1 = var1;
         this.IllI1I11I1l = var3;
         this.II11l11ll111II1Il11II1IlIII1l = var4;
         this.I1I1llI11llI11I1lI = var5;
         this.l1lll11111I1l = var7;
         this.I1Il1I11IlI11 = var9;
         this.ll1Il11ll1l11l1lIl = var11;
         this.llIllI1I1Il1IlIl1I1I1I1lIlI = var12;
         this.Il1IIl111IIll1III = var13;
         this.lII11I1I1lI111l1I1l1lII = var14;
         this.lI1II11lIl11IlI1Ill1I1III = var16;
         this.Il1Il11I1I1lllIlII1IlI = var17;
      }

      @Override
      public final String toString() {
         return "l1IIl11lI[" + "id=" + this.I1ll1lllI11l1l1I1l1 + ", " + "server=" + this.IllI1I11I1l + ", " + "dimension=" + this.II11l11ll111II1Il11II1IlIII1l + ", " + "x=" + this.I1I1llI11llI11I1lI + ", " + "y=" + this.l1lll11111I1l + ", " + "z=" + this.I1Il1I11IlI11 + ", " + "name=" + this.ll1Il11ll1l11l1lIl + ", " + "icon=" + this.llIllI1I1Il1IlIl1I1I1I1lIlI + ", " + "color=" + this.Il1IIl111IIll1III + ", " + "author=" + this.lII11I1I1lI111l1I1l1lII + ", " + "authorName=" + this.lI1II11lIl11IlI1Ill1I1III + ", " + "time=" + this.Il1Il11I1I1lllIlII1IlI + "]";
      }

      public long time() {
         return this.Il1Il11I1I1lllIlII1IlI;
      }

      public int color() {
         return this.Il1IIl111IIll1III;
      }

      public long lIllIIIll11llIlll1ll1l() {
         return this.I1ll1lllI11l1l1I1l1;
      }

      public String dimension() {
         return this.II11l11ll111II1Il11II1IlIII1l;
      }
   }

   public static final class l1lll11l1l {
      private final long I1Il1I1l1lIllIII1I111lI;
      private final String l1II1IIIl1I11;
      private final String I1llI1lIlI1Ill11I;
      private final String l11lIl1l1l;
      private final String l11IllIlI1II1lllI11l11;
      private final String IlI1l111l1IIlII1II1;
      private final String I111llIIlIllI11I1IlI1111IIl;
      private final long l1l1Il1l1lII1II111Ill;
      private static final int __avt = 23070;

      public int toString() {
         return 0;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1Il1I1l1lIllIII1I111lI, this.l1II1IIIl1I11, this.I1llI1lIlI1Ill11I, this.l11lIl1l1l, this.l11IllIlI1II1lllI11l11, this.IlI1l111l1IIlII1II1, this.I111llIIlIllI11I1IlI1111IIl, this.l1l1Il1l1lII1II111Ill);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public l1lll11l1l(long var1, String var3, String var4, String var5, String var6, String var7, String var8, long var9) {
         this.I1Il1I1l1lIllIII1I111lI = var1;
         this.l1II1IIIl1I11 = var3;
         this.I1llI1lIlI1Ill11I = var4;
         this.l11lIl1l1l = var5;
         this.l11IllIlI1II1lllI11l11 = var6;
         this.IlI1l111l1IIlII1II1 = var7;
         this.I111llIIlIllI11I1IlI1111IIl = var8;
         this.l1l1Il1l1lII1II111Ill = var9;
      }

      public String note() {
         return this.I111llIIlIllI11I1IlI1111IIl;
      }

      public String IIIlIlI1llI1I11lIlIlllIIII1III() {
         return this.I1llI1lIlI1Ill11I;
      }

      public String mode() {
         return this.l11IllIlI1II1lllI11l11;
      }

      public long llIl1l1lII1IllIIlI1() {
         return this.l1l1Il1l1lII1II111Ill;
      }

      public long l1Ill1lI1Il1IllIIIIllI1() {
         return this.I1Il1I1l1lIllIII1I111lI;
      }

      public String IlllI11IlII1llIllll1() {
         return this.l11lIl1l1l;
      }

      public String server() {
         return this.IlI1l111l1IIlII1II1;
      }

      public String IIlI1I11II1l1l11Il() {
         return this.l1II1IIIl1I11;
      }

      public final String toString_R1() {
         return "l1lll11l1l[" + "from=" + this.I1Il1I1l1lIllIII1I111lI + ", " + "fromName=" + this.l1II1IIIl1I11 + ", " + "mc=" + this.I1llI1lIlI1Ill11I + ", " + "join=" + this.l11lIl1l1l + ", " + "mode=" + this.l11IllIlI1II1lllI11l11 + ", " + "server=" + this.IlI1l111l1IIlII1II1 + ", " + "note=" + this.I111llIIlIllI11I1IlI1111IIl + ", " + "received=" + this.l1l1Il1l1lII1II111Ill + "]";
      }
   }

   public static final class lIIIlI1III1 {
      private final String l1Il1lIl1Il1IlI1l1IIIIl1l1;
      private final String l111l1lI1ll;
      private final String current;
      private final List<String> lI11IIIl111lI1IIII1lIIII;
      private final List<CloudSocial.IIl1IlII1III1IIl1IIl> III11I1lI1I;
      private final long IIll1I111;
      private static final int __avt = 23070;

      public String III11l1l1Il111lII1I1IIl() {
         return this.l111l1lI1ll;
      }

      public String ll1I1l1IlIl1111l111l1111lIl() {
         return this.l1Il1lIl1Il1IlI1l1IIIIl1l1;
      }

      public long llIl1l1lII1IllIIlI1() {
         return this.IIll1I111;
      }

      public String Ill111l1IIIll1ll1IllI() {
         return this.current;
      }

      public List<String> l111l1Illl1III111() {
         return this.lI11IIIl111lI1IIII1lIIII;
      }

      @Override
      public final String toString() {
         return "lIIIlI1III1[" + "week=" + this.l1Il1lIl1Il1IlI1l1IIIIl1l1 + ", " + "prevWeek=" + this.l111l1lI1ll + ", " + "current=" + this.current + ", " + "weeks=" + this.lI11IIIl111lI1IIII1lIIII + ", " + "entries=" + this.III11I1lI1I + ", " + "received=" + this.IIll1I111 + "]";
      }

      public List<CloudSocial.IIl1IlII1III1IIl1IIl> entries() {
         return this.III11I1lI1I;
      }

      public CloudSocial.IIl1IlII1III1IIl1IIl lll1I1IIlllI11lI11IIlllI() {
         if (__avt == 23070) {
            for (CloudSocial.IIl1IlII1III1IIl1IIl var2 : this.III11I1lI1I) {
               if (var2.IllIllIlIIIIl1()) {
                  return var2;
               }
            }

            return null;
         } else {
            throw new IllegalStateException();
         }
      }

      public lIIIlI1III1(String var1, String var2, String var3, List<String> var4, List<CloudSocial.IIl1IlII1III1IIl1IIl> var5, long var6) {
         this.l1Il1lIl1Il1IlI1l1IIIIl1l1 = var1;
         this.l111l1lI1ll = var2;
         this.current = var3;
         this.lI11IIIl111lI1IIII1lIIII = var4;
         this.III11I1lI1I = var5;
         this.IIll1I111 = var6;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final String lll11l111111IllI1lllI1Illl;
      private final String lIl1III1llI1l1l1IlIlll;
      private final long Il1llllll1;
      private final String I11l1llIllll1lI1lll1II1I;
      private final List<String> llll111llll;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String name() {
         return this.lIl1III1llI1l1l1IlIlll;
      }

      @Override
      public final String toString() {
         return "lIIl11l111lIIl1ll[" + "code=" + this.lll11l111111IllI1lllI1Illl + ", " + "name=" + this.lIl1III1llI1l1l1IlIlll + ", " + "owner=" + this.Il1llllll1 + ", " + "ownerName=" + this.I11l1llIllll1lI1lll1II1I + ", " + "items=" + this.llll111llll + "]";
      }

      public String I11llllI1I1lII1Ill1() {
         return this.I11l1llIllll1lI1lll1II1I;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lll11l111111IllI1lllI1Illl, this.lIl1III1llI1l1l1IlIlll, this.Il1llllll1, this.I11l1llIllll1lI1lll1II1I, this.llll111llll);
      }

      public List<String> IIlI1lIlI1I1l1I11l1lII1IIlI() {
         return this.llll111llll;
      }

      public final String equals() {
         return null;
      }

      public long IlI11I1llI1IIlIIIIlII1l1() {
         return this.Il1llllll1;
      }

      public lIIl11l111lIIl1ll(String var1, String var2, long var3, String var5, List<String> var6) {
         this.lll11l111111IllI1lllI1Illl = var1;
         this.lIl1III1llI1l1l1IlIlll = var2;
         this.Il1llllll1 = var3;
         this.I11l1llIllll1lI1lll1II1I = var5;
         this.llll111llll = var6;
      }

      public String Ill1lI1l1IlI1ll1llll() {
         return this.lll11l111111IllI1lllI1Illl;
      }
   }

   public static final class lIll1Il1lll111l11l1I1llllI {
      private final String IIIlllllI1II1IIIll11I1;
      private final String IIl11Il1II;
      private final long I1IIlI1l11IllIl;
      private final String IIIIIlllIIlI1llIIIl11;
      private final int llI11lIl1lIII11;
      private final long l1I1ll1llIIIIllIIllIl1I;
      private static final int __avt = 23070;

      public long llIl1l1lII1IllIIlI1() {
         return this.l1I1ll1llIIIIllIIllIl1I;
      }

      public int IIIlII11IIlIllllI11IIlIll1ll() {
         return this.llI11lIl1lIII11;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String llIl1l1lII1IllIIlI1_R1() {
         return null;
      }

      public String name() {
         return this.IIl11Il1II;
      }

      public lIll1Il1lll111l11l1I1llllI(String var1, String var2, long var3, String var5, int var6, long var7) {
         this.IIIlllllI1II1IIIll11I1 = var1;
         this.IIl11Il1II = var2;
         this.I1IIlI1l11IllIl = var3;
         this.IIIIIlllIIlI1llIIIl11 = var5;
         this.llI11lIl1lIII11 = var6;
         this.l1I1ll1llIIIIllIIllIl1I = var7;
      }

      @Override
      public final String toString() {
         return "lIll1Il1lll111l11l1I1llllI[" + "code=" + this.IIIlllllI1II1IIIll11I1 + ", " + "name=" + this.IIl11Il1II + ", " + "from=" + this.I1IIlI1l11IllIl + ", " + "fromName=" + this.IIIIIlllIIlI1llIIIl11 + ", " + "members=" + this.llI11lIl1lIII11 + ", " + "received=" + this.l1I1ll1llIIIIllIIllIl1I + "]";
      }

      public String IIlI1I11II1l1l11Il() {
         return this.IIIIIlllIIlI1llIIIl11;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IIIlllllI1II1IIIll11I1, this.IIl11Il1II, this.I1IIlI1l11IllIl, this.IIIIIlllIIlI1llIIIl11, this.llI11lIl1lIII11, this.l1I1ll1llIIIIllIIllIl1I);
      }

      public String Ill1lI1l1IlI1ll1llll() {
         return this.IIIlllllI1II1IIIll11I1;
      }

      public long l1Ill1lI1Il1IllIIIIllI1() {
         return this.I1IIlI1l11IllIl;
      }
   }
}
