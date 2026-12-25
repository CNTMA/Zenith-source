package org.zenith.base.cloud.site;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public final class MojangApi {
   private static final int l1I1lIIIl1l1IlIIII11 = 200;
   private static final int l1111111llII1lI = 100;
   public static final int ll1IlI1 = 500;
   private static final long I1l11IIl11IllIl11I11II11l1II1l = 60000L;
   private static final long Il1I1IIIllIll1 = 5000L;
   private static final MojangApi IlllllIIl1lIIl1lI = new MojangApi();
   private volatile List<MojangApi.l1I1IlllIlI> messages = List.of();
   private volatile List<MojangApi.II1Il11l111II11IIl> online = List.of();
   private final Object lII11IlIl1l1I1IIl11II1llI = new Object();
   private volatile MojangApi.IllI1l1l1 l1lII1I11 = new MojangApi.IllI1l1l1(0, 0, 0, 0);
   private volatile MojangApi.l1I1IlllIlI I1I1l1llIl1lI;
   private volatile long l11111IllI11llI1I1l;
   private volatile String ll11lIl1l1IlI11llI1I1I1llI1I1 = "";
   private volatile boolean lIIII1l11III11ll;
   private volatile String error = "";
   private volatile int revision;
   private volatile long Ill1IlII1111l1l1lIIllI1lI;
   private volatile long llllIlI1llIIIlIII1I;
   private volatile boolean loading;
   private final I1l11IIlIIIll1l1lI1II I1IlIllllI1Il1II1I1ll = new I1l11IIlIIIll1l1lI1II("/chat/ws", this::CloudPresence);
   private volatile long Ill1111111I1IlIlIIl1l1;
   private volatile String owner = "";
   private static final Comparator<MojangApi.l1I1IlllIlI> Il1I1lllIl1 = Comparator.comparingLong(MojangApi.l1I1IlllIlI::Ill11lI1lIlllIl)
      .thenComparingLong(MojangApi.l1I1IlllIlI::lIllIIIll11llIlll1ll1l);
   private static final int __avt = __aetherealVaultGate();

   public boolean ModeSetting() {
      return this.Ill1IlII1111l1l1lIIllI1lI != 0L;
   }

   public MojangApi.l1I1IlllIlI I1lIl1l1lllIlll1lIlI1l1lIl1I1() {
      return this.I1I1l1llIl1lI;
   }

   public String error() {
      return this.error;
   }

   public List II1Il11l111II11IIl(List var1) {
      return null;
   }

   private void CloudPresence(JsonObject var1) {
      String var2 = l1IIl11lI.II1Il11l111II11IIl(var1, "type", "");
      switch (var2) {
         case "message":
            JsonObject var16 = l1IIl11lI.l1lll11l1l(var1, "msg");
            if (var16 != null) {
               this.II1Il11l111II11IIl(II1Il11I11lIlII1I1l11lIlIIl1l(var16));
            }
            break;
         case "delete":
            long var15 = l1IIl11lI.II1Il11l111II11IIl(var1, "message_id", 0);
            this.l1l1I1I1II1Il1l1lI(var15);
            MojangApi.l1I1IlllIlI var18 = this.I1I1l1llIl1lI;
            if (var18 != null && var18.lIllIIIll11llIlll1ll1l() == var15) {
               this.I1I1l1llIl1lI = null;
            }

            this.revision++;
            break;
         case "pin":
            JsonObject var14 = l1IIl11lI.l1lll11l1l(var1, "pinned");
            this.I1I1l1llIl1lI = var14 == null ? null : II1Il11I11lIlII1I1l11lIlIIl1l(var14);
            this.revision++;
            break;
         case "join":
            JsonObject var13 = l1IIl11lI.l1lll11l1l(var1, "member");
            if (var13 != null) {
               MojangApi.II1Il11l111II11IIl var6 = StoreManager(var13);
               synchronized (this.lII11IlIl1l1I1IIl11II1llI) {
                  ArrayList var19 = new ArrayList<>(this.online);
                  var19.removeIf(var1x -> var1x.Il1111IIl1I1lll1I11IlI() == var6.Il1111IIl1I1lll1I11IlI());
                  var19.add(var6);
                  this.online = List.copyOf(var19);
               }

               this.revision++;
            }
            break;
         case "leave":
            long var5 = l1IIl11lI.II1Il11l111II11IIl(var1, "user_id", 0);
            synchronized (this.lII11IlIl1l1I1IIl11II1llI) {
               ArrayList var8 = new ArrayList<>(this.online);
               if (var8.removeIf(var2x -> var2x.Il1111IIl1I1lll1I11IlI() == var5)) {
                  this.online = List.copyOf(var8);
               }
            }

            this.revision++;
      }
   }

   public List<MojangApi.l1I1IlllIlI> Il1ll111lIIlI1ll11lIIl() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      List var1 = this.messages;
      boolean var2 = false;

      for (MojangApi.l1I1IlllIlI var4 : var1) {
         if (I1lIIII1III1lIlIl1l.IllIl11l111Il11IlI1Il(var4.name())) {
            var2 = true;
            break;
         }
      }

      if (!var2) {
         return var1;
      }

      ArrayList var6 = new ArrayList(var1.size());

      for (MojangApi.l1I1IlllIlI var5 : var1) {
         if (!I1lIIII1III1lIlIl1l.IllIl11l111Il11IlI1Il(var5.name())) {
            var6.add(var5);
         }
      }

      return var6;
   }

   public long lI1lIIlIIll11llllll11() {
      return this.l11111IllI11llI1I1l;
   }

   static List<MojangApi.l1I1IlllIlI> II1Il11l111II11IIl(List<MojangApi.l1I1IlllIlI> var0, List<MojangApi.l1I1IlllIlI> var1) {
      long var2 = 0L;
      long var4 = 0L;
      LinkedHashMap var6 = new LinkedHashMap(var0.size() + 8);

      for (MojangApi.l1I1IlllIlI var8 : var0) {
         var2 = Math.max(var2, var8.lIllIIIll11llIlll1ll1l());
         var4 = Math.max(var4, var8.Ill11lI1lIlllIl());
         var6.put(var8.lIllIIIll11llIlll1ll1l(), var8);
      }

      for (MojangApi.l1I1IlllIlI var11 : var1) {
         if (!var6.containsKey(var11.lIllIIIll11llIlll1ll1l()) && (var0.isEmpty() || var11.lIllIIIll11llIlll1ll1l() > var2 || var11.Ill11lI1lIlllIl() > var4)) {
            var6.put(var11.lIllIIIll11llIlll1ll1l(), var11);
         }
      }

      ArrayList var10 = new ArrayList(var6.values());
      var10.sort(Il1I1lllIl1);
      return var10;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean I1lIl1llIIllI1llI1l() {
      return this.lIIII1l11III11ll;
   }

   private void l1l1I1I1II1Il1l1lI(long var1) {
      synchronized (this.lII11IlIl1l1I1IIl11II1llI) {
         ArrayList var4 = new ArrayList<>(this.messages);
         if (var4.removeIf(var2 -> var2.lIllIIIll11llIlll1ll1l() == var1)) {
            this.messages = List.copyOf(var4);
         }
      }
   }

   public static MojangApi lll11I11I1IIIlIIIlI1IlIl() {
      if (__avt == 23070) {
         return IlllllIIl1lIIl1lI;
      } else {
         throw new IllegalStateException();
      }
   }

   private static List<MojangApi.l1I1IlllIlI> lIIIlI1III1(List<MojangApi.l1I1IlllIlI> var0) {
      int var1 = var0.size();
      return List.copyOf(var1 > 200 ? var0.subList(var1 - 200, var1) : var0);
   }

   public String IlIIl1l1Ill1() {
      return this.ll11lIl1l1IlI11llI1I1I1llI1I1;
   }

   public boolean isLive() {
      return this.I1IlIllllI1Il1II1I1ll.isLive();
   }

   public void I1lll11Il1l1lIllIll(long var1) {
      if (this.Ill1111111I1IlIlIIl1l1 != 0L && System.currentTimeMillis() - this.Ill1111111I1IlIlIIl1l1 > var1) {
         this.Ill1111111I1IlIlIIl1l1 = 0L;
         this.I1IlIllllI1Il1II1I1ll.release();
      }
   }

   public void llll1lI1lIll1Il11IIII11I1l() {
      String var1 = Ill111IlI11l.l111IlI1l1lII1III1Il();
      if (!var1.equals(this.owner)) {
         this.owner = var1;
         this.l11111IllI11llI1I1l = 0L;
         this.ll11lIl1l1IlI11llI1I1I1llI1I1 = "";
         this.lIIII1l11III11ll = false;
         this.llllIlI1llIIIlIII1I = 0L;
         this.revision++;
         if (var1.isEmpty()) {
            this.I1IlIllllI1Il1II1I1ll.release();
         }
      }

      if (!var1.isEmpty()) {
         this.I1IlIllllI1Il1II1I1ll.llll1lI1lIll1Il11IIII11I1l();
         long var2 = System.currentTimeMillis();
         this.Ill1111111I1IlIlIIl1l1 = var2;
         if (!this.loading && var2 - this.llllIlI1llIIIlIII1I > (this.Ill1IlII1111l1l1lIIllI1lI == 0L ? 5000L : 60000L)) {
            this.refresh();
         }
      }
   }

   public CompletableFuture<Void> EventSetScreen(String var1) {
      String var2 = var1 == null ? "" : var1.strip();
      if (var2.isEmpty()) {
         return CompletableFuture.completedFuture(null);
      }

      JsonObject var3 = new JsonObject();
      var3.addProperty("body", var2.length() > 500 ? var2.substring(0, 500) : var2);
      return l1IIl11lI.l1I1IlllIlI("/chat/send", var3).handle((var1x, var2x) -> {
         if (var2x != null) {
            this.error = l1IIl11lI.l1lll11l1l(var2x);
            this.revision++;
            throw new l1IIl11lI.l1I1IlllIlI(this.error);
         }

         this.error = "";
         if (!this.I1IlIllllI1Il1II1I1ll.isLive()) {
            JsonObject var3x = l1IIl11lI.l1lll11l1l(var1x, "message_data");
            if (var3x != null) {
               this.II1Il11l111II11IIl(II1Il11I11lIlII1I1l11lIlIIl1l(var3x));
            }
         }

         return null;
      });
   }

   public CompletableFuture<Void> lI11II1lI11llI1I1lIIl(long var1) {
      if (var1 <= 0L) {
         return CompletableFuture.completedFuture(null);
      }

      JsonObject var3 = new JsonObject();
      var3.addProperty("message_id", var1);
      return l1IIl11lI.l1I1IlllIlI("/chat/delete", var3).handle((var3x, var4) -> {
         if (var4 != null) {
            this.error = l1IIl11lI.l1lll11l1l(var4);
            this.revision++;
            throw new l1IIl11lI.l1I1IlllIlI(this.error);
         }

         this.error = "";
         if (!this.I1IlIllllI1Il1II1I1ll.isLive()) {
            this.l1l1I1I1II1Il1l1lI(var1);
            MojangApi.l1I1IlllIlI var5 = this.I1I1l1llIl1lI;
            if (var5 != null && var5.lIllIIIll11llIlll1ll1l() == var1) {
               this.I1I1l1llIl1lI = null;
            }

            this.revision++;
         }

         return null;
      });
   }

   public void release() {
      this.I1IlIllllI1Il1II1I1ll.release();
   }

   public void refresh() {
      if (!this.loading) {
         this.loading = true;
         this.llllIlI1llIIIlIII1I = System.currentTimeMillis();
         JsonObject var1 = new JsonObject();
         var1.addProperty("limit", 100);
         l1IIl11lI.l1I1IlllIlI("/chat/history", var1)
            .whenComplete(
               (var1x, var2) -> {
                  this.loading = false;
                  if (var2 != null) {
                     this.error = l1IIl11lI.l1lll11l1l(var2);
                     this.revision++;
                  } else {
                     this.Ill1IlII1111l1l1lIIllI1lI = System.currentTimeMillis();
                     this.error = "";
                     ArrayList var3 = new ArrayList();
                     JsonArray var4 = l1IIl11lI.lIIl11l111lIIl1ll(var1x, "messages");
                     if (var4 != null) {
                        for (JsonElement var6 : var4) {
                           if (var6.isJsonObject()) {
                              var3.add(II1Il11I11lIlII1I1l11lIlIIl1l(var6.getAsJsonObject()));
                           }
                        }
                     }

                     synchronized (this.lII11IlIl1l1I1IIl11II1llI) {
                        this.messages = lIIIlI1III1(II1Il11l111II11IIl(var3, this.messages));
                     }

                     ArrayList var13 = new ArrayList();
                     JsonArray var14 = l1IIl11lI.lIIl11l111lIIl1ll(var1x, "online");
                     if (var14 != null) {
                        for (JsonElement var8 : var14) {
                           if (var8.isJsonObject()) {
                              var13.add(StoreManager(var8.getAsJsonObject()));
                           }
                        }
                     }

                     synchronized (this.lII11IlIl1l1I1IIl11II1llI) {
                        this.online = List.copyOf(var13);
                     }

                     JsonObject var16 = l1IIl11lI.l1lll11l1l(var1x, "stats");
                     if (var16 != null) {
                        this.l1lII1I11 = new MojangApi.IllI1l1l1(
                           l1IIl11lI.II1Il11l111II11IIl(var16, "messages_total", 0),
                           l1IIl11lI.II1Il11l111II11IIl(var16, "messages_today", 0),
                           l1IIl11lI.II1Il11l111II11IIl(var16, "users_total", 0),
                           l1IIl11lI.II1Il11l111II11IIl(var16, "users_today", 0)
                        );
                     }

                     JsonObject var17 = l1IIl11lI.l1lll11l1l(var1x, "pinned");
                     this.I1I1l1llIl1lI = var17 == null ? null : II1Il11I11lIlII1I1l11lIlIIl1l(var17);
                     JsonObject var9 = l1IIl11lI.l1lll11l1l(var1x, "reset");
                     if (var9 != null) {
                        this.l11111IllI11llI1I1l = l1IIl11lI.II1Il11l111II11IIl(var9, "id", 0);
                        this.ll11lIl1l1IlI11llI1I1I1llI1I1 = l1IIl11lI.II1Il11l111II11IIl(var9, "role_label", "");
                        this.lIIII1l11III11ll = l1IIl11lI.II1Il11l111II11IIl(var9, "is_staff", false);
                     }

                     this.revision++;
                  }
               }
            );
      }
   }

   public int revision() {
      return this.revision;
   }

   private static MojangApi.l1I1IlllIlI II1Il11I11lIlII1I1l11lIlIIl1l(JsonObject var0) {
      return new MojangApi.l1I1IlllIlI(
         l1IIl11lI.II1Il11l111II11IIl(var0, "id", 0),
         l1IIl11lI.II1Il11l111II11IIl(var0, "user_id", 0),
         l1IIl11lI.II1Il11l111II11IIl(var0, "name", "—"),
         l1IIl11lI.II1Il11l111II11IIl(var0, "role", "User"),
         l1IIl11lI.II1Il11l111II11IIl(var0, "avatar_path", null),
         l1IIl11lI.II1Il11l111II11IIl(var0, "body", ""),
         l1IIl11lI.I111lIlIIll1III1IIII1(l1IIl11lI.II1Il11l111II11IIl(var0, "created_at", "")),
         l1IIl11lI.II1Il11l111II11IIl(var0, "pinned", false),
         l1IIl11lI.II1Il11l111II11IIl(var0, "title", "")
      );
   }

   public MojangApi.IllI1l1l1 I11I11lIIIl11l() {
      return this.l1lII1I11;
   }

   public List<MojangApi.II1Il11l111II11IIl> IlIIlI1llIII1I1Il1IIlIl1lIl1lI() {
      return this.online;
   }

   private MojangApi() {
   }

   private void II1Il11l111II11IIl(MojangApi.l1I1IlllIlI var1) {
      synchronized (this.lII11IlIl1l1I1IIl11II1llI) {
         List var3 = this.messages;

         for (MojangApi.l1I1IlllIlI var5 : var3) {
            if (var5.lIllIIIll11llIlll1ll1l() == var1.lIllIIIll11llIlll1ll1l()) {
               return;
            }
         }

         ArrayList var8 = new ArrayList(var3.size() + 1);
         var8.addAll(var3);
         var8.add(var1);
         this.messages = lIIIlI1III1(var8);
      }

      this.revision++;
   }

   private static MojangApi.II1Il11l111II11IIl StoreManager(JsonObject var0) {
      return new MojangApi.II1Il11l111II11IIl(
         l1IIl11lI.II1Il11l111II11IIl(var0, "user_id", 0),
         l1IIl11lI.II1Il11l111II11IIl(var0, "name", "—"),
         l1IIl11lI.II1Il11l111II11IIl(var0, "role", "User"),
         l1IIl11lI.II1Il11l111II11IIl(var0, "avatar_path", null)
      );
   }

   public static final class II1Il11l111II11IIl {
      private final long Il1II111I1I11lI;
      private final String l111I111IlII1;
      private final String IlIII1lII1Il111IlI11llllIl111;
      private final String IIII1lIllIIIIlI1l11lllIllI1lIl;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "userId=" + this.Il1II111I1I11lI + ", " + "name=" + this.l111I111IlII1 + ", " + "role=" + this.IlIII1lII1Il111IlI11llllIl111 + ", " + "avatarPath=" + this.IIII1lIllIIIIlI1l11lllIllI1lIl + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String l1l11lII1I() {
         return this.IIII1lIllIIIIlI1l11lllIllI1lIl;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Il1II111I1I11lI, this.l111I111IlII1, this.IlIII1lII1Il111IlI11llllIl111, this.IIII1lIllIIIIlI1l11lllIllI1lIl);
      }

      public long Il1111IIl1I1lll1I11IlI() {
         return this.Il1II111I1I11lI;
      }

      public String name() {
         return this.l111I111IlII1;
      }

      public II1Il11l111II11IIl(long var1, String var3, String var4, String var5) {
         this.Il1II111I1I11lI = var1;
         this.l111I111IlII1 = var3;
         this.IlIII1lII1Il111IlI11llllIl111 = var4;
         this.IIII1lIllIIIIlI1l11lllIllI1lIl = var5;
      }

      public String role() {
         return this.IlIII1lII1Il111IlI11llllIl111;
      }
   }

   public static final class IllI1l1l1 {
      private final int l1IIlI1ll1I1l1l1111l1;
      private final int llI1Illl111I1II11II11I;
      private final int lIlIIllI1I;
      private final int IIII1II1IIll1I1l1l1111lII;
      private static final int __avt = 23070;

      public int lI1IlllIll() {
         return this.IIII1II1IIll1I1l1l1111lII;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int lllIIIll111lI() {
         return this.llI1Illl111I1II11II11I;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l1IIlI1ll1I1l1l1111l1, this.llI1Illl111I1II11II11I, this.lIlIIllI1I, this.IIII1II1IIll1I1l1l1111lII);
      }

      public int I11lIIII1I11l11l11Il() {
         return this.lIlIIllI1I;
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "messagesTotal=" + this.l1IIlI1ll1I1l1l1111l1 + ", " + "messagesToday=" + this.llI1Illl111I1II11II11I + ", " + "usersTotal=" + this.lIlIIllI1I + ", " + "usersToday=" + this.IIII1II1IIll1I1l1l1111lII + "]";
      }

      public int I11l1l11ll1I1lIll1I1l11Il() {
         return this.l1IIlI1ll1I1l1l1111l1;
      }

      public IllI1l1l1(int var1, int var2, int var3, int var4) {
         this.l1IIlI1ll1I1l1l1111l1 = var1;
         this.llI1Illl111I1II11II11I = var2;
         this.lIlIIllI1I = var3;
         this.IIII1II1IIll1I1l1l1111lII = var4;
      }
   }

   public static final class l1I1IlllIlI {
      private final long Il1lIlll1ll1I1;
      private final long llI1I11I11IIIl11lIlll;
      private final String I11IIIII111IlI1lI1I1IIlll11;
      private final String I1llI1II1II1Il1lIIl11IIlll111;
      private final String l1lIIIIIIl1II11I1l11Il;
      private final String IIl1lIl11Il1l1IIII1l1l1I11I;
      private final long lllIIIIl1lI1l11llll1l1Il1I11;
      private final boolean III11Ill11IlI11IlIllll11I;
      private final String lI1lI11l11llIll1lI1l;
      private static final int __avt = 23070;

      public String role() {
         return this.I1llI1II1II1Il1lIIl11IIlll111;
      }

      public String name() {
         return this.I11IIIII111IlI1lI1I1IIlll11;
      }

      public long Il1111IIl1I1lll1I11IlI() {
         return this.llI1I11I11IIIl11lIlll;
      }

      public String title() {
         return this.lI1lI11l11llIll1lI1l;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "id=" + this.Il1lIlll1ll1I1 + ", " + "userId=" + this.llI1I11I11IIIl11lIlll + ", " + "name=" + this.I11IIIII111IlI1lI1I1IIlll11 + ", " + "role=" + this.I1llI1II1II1Il1lIIl11IIlll111 + ", " + "avatarPath=" + this.l1lIIIIIIl1II11I1l11Il + ", " + "body=" + this.IIl1lIl11Il1l1IIII1l1l1I11I + ", " + "createdAt=" + this.lllIIIIl1lI1l11llll1l1Il1I11 + ", " + "pinned=" + this.III11Ill11IlI11IlIllll11I + ", " + "title=" + this.lI1lI11l11llIll1lI1l + "]";
      }

      public boolean I11II1lllIIlllII1I1() {
         return this.III11Ill11IlI11IlIllll11I;
      }

      public long Ill11lI1lIlllIl() {
         return this.lllIIIIl1lI1l11llll1l1Il1I11;
      }

      public l1I1IlllIlI(long var1, long var3, String var5, String var6, String var7, String var8, long var9, boolean var11, String var12) {
         this.Il1lIlll1ll1I1 = var1;
         this.llI1I11I11IIIl11lIlll = var3;
         this.I11IIIII111IlI1lI1I1IIlll11 = var5;
         this.I1llI1II1II1Il1lIIl11IIlll111 = var6;
         this.l1lIIIIIIl1II11I1l11Il = var7;
         this.IIl1lIl11Il1l1IIII1l1l1I11I = var8;
         this.lllIIIIl1lI1l11llll1l1Il1I11 = var9;
         this.III11Ill11IlI11IlIllll11I = var11;
         this.lI1lI11l11llIll1lI1l = var12;
      }

      public long lIllIIIll11llIlll1ll1l() {
         return this.Il1lIlll1ll1I1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Il1lIlll1ll1I1, this.llI1I11I11IIIl11lIlll, this.I11IIIII111IlI1lI1I1IIlll11, this.I1llI1II1II1Il1lIIl11IIlll111, this.l1lIIIIIIl1II11I1l11Il, this.IIl1lIl11Il1l1IIII1l1l1I11I, this.lllIIIIl1lI1l11llll1l1Il1I11, this.III11Ill11IlI11IlIllll11I, this.lI1lI11l11llIll1lI1l);
      }

      public String body() {
         return this.IIl1lIl11Il1l1IIII1l1l1I11I;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String l1l11lII1I() {
         return this.l1lIIIIIIl1II11I1l11Il;
      }
   }
}
