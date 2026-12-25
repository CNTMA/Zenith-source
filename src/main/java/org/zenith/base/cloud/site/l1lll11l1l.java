package org.zenith.base.cloud.site;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.zenith.NetRegionManager;

public final class l1lll11l1l {
   private static final Logger llIl1II111I = LoggerFactory.getLogger("Zenith/Site");
   private static final long Il1IlllllI11llIIlIl1I11lII111 = 60000L;
   private static final l1lll11l1l Il11lI1lI1IIIII11I1 = new l1lll11l1l();
   private static final long Ill1IIlI1lIlIIIl111l = 3000L;
   private static final Pattern I11I1III1I1I11111lllII111l = Pattern.compile("_a([0-9]{1,3})x([0-9]{1,2})$");
   private static final Pattern II1Il1l1II1I111lIll1lI1l11I = Pattern.compile("[a-z0-9_-]{1,64}");
   private static final Object lIIlIll1l1llllll1III111l = new Object();
   private static final Map<String, Object> Ill111lI1lIII1l1 = new ConcurrentHashMap<>();
   private static final int lI1I111ll11lI1I = 1024;
   private final List<l1lll11l1l.II1Il11l111II11IIl> lllI1I1II11l1I = new CopyOnWriteArrayList<>();
   private volatile String I1IlIIlll1Il11lllI11Il = "";
   private volatile boolean loading;
   private volatile long llllIlI1llIIIlIII1I;
   private volatile int revision;
   private volatile l1lll11l1l.IllI1l1l1 l11ll11l1Il11l1IIII1II = new l1lll11l1l.IllI1l1l1("", new ConcurrentHashMap<>(), new AtomicInteger());
   private static final int __avt = __aetherealVaultGate();

   public static String IIl1IlII1III1IIl1IIl(String var0, String var1) {
      return lIIl11l111lIIl1ll.II1IIIII1ll1IIIl1lI1l1IIlI1I("st").l1I1IIl111Il1l1l("p", var0).l1I1IIl111Il1l1l("i", var1).toString();
   }

   private static String I1Il11lI11lIIll1l(String var0) {
      if (var0 != null && !var0.isBlank()) {
         try {
            URI var1 = URI.create(var0.strip());
            if ("https".equalsIgnoreCase(var1.getScheme())
               && var1.getRawUserInfo() == null
               && var1.getRawQuery() == null
               && var1.getRawFragment() == null
               && NetRegionManager.NetRegionManager(var1.getHost())) {
               String var2 = var1.toString();
               return var2.endsWith("/") ? var2 : var2 + "/";
            } else {
               llIl1II111I.warn("Стикеры: корень адресов с сайта отвергнут: {}", var0.length() > 200 ? var0.substring(0, 200) + "…" : var0);
               return "";
            }
         } catch (RuntimeException var3) {
            return "";
         }
      } else {
         return "";
      }
   }

   public boolean ModeSetting() {
      return !this.lllI1I1II11l1I.isEmpty();
   }

   public List<l1lll11l1l.II1Il11l111II11IIl> KeybindSetting() {
      return this.lllI1I1II11l1I;
   }

   public static l1lll11l1l Il111IlI1lI1I1IIIl11lll11l1I() {
      return Il11lI1lI1IIIII11I1;
   }

   private static l1lll11l1l.l1I1IlllIlI ll1lI11I11l1Il1II(String var0) {
      Matcher var1 = I11I1III1I1I11111lllII111l.matcher(var0);
      if (!var1.find()) {
         return null;
      }

      int var2 = Integer.parseInt(var1.group(1));
      int var3 = Integer.parseInt(var1.group(2));
      return var2 >= 2 && var3 >= 1 && var3 <= var2 ? new l1lll11l1l.l1I1IlllIlI(var2, var3, (var2 + var3 - 1) / var3) : null;
   }

   public String lIIIlI1III1(String var1, String var2) {
      String var3 = this.I1IlIIlll1Il11lllI11Il;
      if (!var3.isEmpty() && var1 != null && var2 != null) {
         l1lll11l1l.IllI1l1l1 var4 = this.l11ll11l1Il11l1IIII1II;
         if (var4.ListSetting() != var3 || var4.StringSetting().get() >= 4096) {
            var4 = new l1lll11l1l.IllI1l1l1(var3, new ConcurrentHashMap<>(), new AtomicInteger());
            this.l11ll11l1Il11l1IIII1II = var4;
         }

         Map var5 = var4.NumberSetting().get(var1);
         String var6 = var5 == null ? null : (String)var5.get(var2);
         if (var6 == null) {
            if (!lIllllII11IIIll11I(var1) || !lIllllII11IIIll11I(var2)) {
               return "";
            }

            if (var5 == null) {
               var5 = var4.NumberSetting().computeIfAbsent(var1, var0 -> new ConcurrentHashMap<>());
            }

            var6 = var3 + var1 + "/" + var2 + ".png";
            if (var5.putIfAbsent(var2, var6) == null) {
               var4.StringSetting().incrementAndGet();
            }
         }

         return var6;
      } else {
         return "";
      }
   }

   public static l1lll11l1l.l1I1IlllIlI lIllll1l1II1Il1Il(String var0) {
      if (__avt == 23070) {
         if (var0 == null) {
            return null;
         }

         Object var1 = Ill111lI1lIII1l1.get(var0);
         if (var1 == null) {
            if (Ill111lI1lIII1l1.size() >= 1024) {
               Ill111lI1lIII1l1.clear();
            }

            l1lll11l1l.l1I1IlllIlI var2 = ll1lI11I11l1Il1II(var0);
            var1 = var2 == null ? lIIlIll1l1llllll1III111l : var2;
            Ill111lI1lIII1l1.put(var0, var1);
         }

         return var1 == lIIlIll1l1llllll1III111l ? null : (l1lll11l1l.l1I1IlllIlI)var1;
      } else {
         throw new IllegalStateException();
      }
   }

   public int revision() {
      return this.revision;
   }

   private l1lll11l1l() {
   }

   static int lIllll1l1II1Il1Il() {
      return 0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void ll1IlIIl1l1lI11lI111l() {
      if (!this.loading && this.lllI1I1II11l1I.isEmpty()) {
         if (System.currentTimeMillis() - this.llllIlI1llIIIlIII1I >= 60000L) {
            this.loading = true;
            this.llllIlI1llIIIlIII1I = System.currentTimeMillis();
            l1IIl11lI.IllI1l1l1("/chat/stickers", new JsonObject())
               .whenComplete(
                  (var1, var2) -> {
                     this.loading = false;
                     if (var2 == null) {
                        this.I1IlIIlll1Il11lllI11Il = I1Il11lI11lIIll1l(l1IIl11lI.II1Il11l111II11IIl(var1, "base", ""));
                        ArrayList var3 = new ArrayList();
                        JsonArray var4 = l1IIl11lI.lIIl11l111lIIl1ll(var1, "packs");
                        if (var4 != null) {
                           for (JsonElement var6 : var4) {
                              if (var6.isJsonObject()) {
                                 JsonObject var7 = var6.getAsJsonObject();
                                 String var8 = l1IIl11lI.II1Il11l111II11IIl(var7, "id", "");
                                 if (lIllllII11IIIll11I(var8)) {
                                    ArrayList var9 = new ArrayList();
                                    JsonArray var10 = l1IIl11lI.lIIl11l111lIIl1ll(var7, "items");
                                    if (var10 != null) {
                                       for (JsonElement var12 : var10) {
                                          if (var12.isJsonPrimitive() && lIllllII11IIIll11I(var12.getAsString())) {
                                             var9.add(var12.getAsString());
                                          }
                                       }
                                    }

                                    if (!var9.isEmpty()) {
                                       String var13 = l1IIl11lI.II1Il11l111II11IIl(var7, "cover", (String)var9.get(0));
                                       var3.add(
                                          new l1lll11l1l.II1Il11l111II11IIl(
                                             var8,
                                             l1IIl11lI.II1Il11l111II11IIl(var7, "name", ""),
                                             lIllllII11IIIll11I(var13) ? var13 : (String)var9.get(0),
                                             List.copyOf(var9)
                                          )
                                       );
                                    }
                                 }
                              }
                           }
                        }

                        this.lllI1I1II11l1I.clear();
                        this.lllI1I1II11l1I.addAll(var3);
                        this.revision++;
                     }
                  }
               );
         }
      }
   }

   public static boolean lIllllII11IIIll11I(String var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var0 != null && II1Il1l1II1I111lIll1lI1l11I.matcher(var0).matches();
      }
   }

   public static final class II1Il11l111II11IIl {
      private final String I1Il1l1l111II11Illlll11lIIIIl;
      private final String l1IllII11IlIlI1I1l1IIl1I1ll1;
      private final String IlIlll1lIlllI;
      private final List<String> IlIllll11l1l1llIll;
      private static final int __avt = 23070;

      public List<String> IIlI1lIlI1I1l1I11l1lII1IIlI() {
         return this.IlIllll11l1l1llIll;
      }

      public II1Il11l111II11IIl(String var1, String var2, String var3, List<String> var4) {
         this.I1Il1l1l111II11Illlll11lIIIIl = var1;
         this.l1IllII11IlIlI1I1l1IIl1I1ll1 = var2;
         this.IlIlll1lIlllI = var3;
         this.IlIllll11l1l1llIll = var4;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1Il1l1l111II11Illlll11lIIIIl, this.l1IllII11IlIlI1I1l1IIl1I1ll1, this.IlIlll1lIlllI, this.IlIllll11l1l1llIll);
      }

      public String name() {
         return this.l1IllII11IlIlI1I1l1IIl1I1ll1;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "id=" + this.I1Il1l1l111II11Illlll11lIIIIl + ", " + "name=" + this.l1IllII11IlIlI1I1l1IIl1I1ll1 + ", " + "cover=" + this.IlIlll1lIlllI + ", " + "items=" + this.IlIllll11l1l1llIll + "]";
      }

      public String RotationManager() {
         return this.I1Il1l1l111II11Illlll11lIIIIl;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String l1l1I1Ill1ll() {
         return this.IlIlll1lIlllI;
      }
   }

   public static final class IllI1l1l1 {
      private final String IlllIl1l1I1II1ll11II;
      private final Map<String, Map<String, String>> I1IlI1I11I1;
      private final AtomicInteger II1II111lII11IlIl111IIII1II;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private IllI1l1l1(String var1, Map<String, Map<String, String>> var2, AtomicInteger var3) {
         this.IlllIl1l1I1II1ll11II = var1;
         this.I1IlI1I11I1 = var2;
         this.II1II111lII11IlIl111IIII1II = var3;
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "base=" + this.IlllIl1l1I1II1ll11II + ", " + "byPack=" + this.I1IlI1I11I1 + ", " + "size=" + this.II1II111lII11IlIl111IIII1II + "]";
      }

      public Map<String, Map<String, String>> NumberSetting() {
         return this.I1IlI1I11I1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IlllIl1l1I1II1ll11II, this.I1IlI1I11I1, this.II1II111lII11IlIl111IIII1II);
      }

      public AtomicInteger StringSetting() {
         return this.II1II111lII11IlIl111IIII1II;
      }

      public String ListSetting() {
         return this.IlllIl1l1I1II1ll11II;
      }
   }

   public static final class l1I1IlllIlI {
      private final int Il1I1lll1Il11IIl1;
      private final int columns;
      private final int I1Il1l1IIIlllI1;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "frames=" + this.Il1I1lll1Il11IIl1 + ", " + "columns=" + this.columns + ", " + "rows=" + this.I1Il1l1IIIlllI1 + "]";
      }

      public int CloudPresence(long var1) {
         if (__avt == 23070) {
            long var3 = Math.max(16L, 3000L / Math.max(1, this.Il1I1lll1Il11IIl1));
            return Math.floorMod(var1 / var3, this.Il1I1lll1Il11IIl1);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int rows() {
         return this.I1Il1l1IIIlllI1;
      }

      public int Il1Ill11IllII1() {
         return this.Il1I1lll1Il11IIl1;
      }

      public l1I1IlllIlI(int var1, int var2, int var3) {
         this.Il1I1lll1Il11IIl1 = var1;
         this.columns = var2;
         this.I1Il1l1IIIlllI1 = var3;
      }
   }
}
