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
import net.minecraft.client.MinecraftClient;
import org.zenith.CloudManager;
import org.zenith.CloudPresence;
import org.zenith.l1I1lI1I11;
import org.zenith.client.screens.nlgui.NLMenuScreen;

public final class I1lIIII1III1lIlIl1l {
   public static final int lllI1lIIII11l11l1 = 1000;
   private static final int I1IIIlI111IlI11Ill = 100;
   private static final long ll1I111lllIIlIl1I1l1Il1l1 = 20000L;
   private static final long III1II1Il1 = 30000L;
   private static final I1lIIII1III1lIlIl1l IlllIl1lIIlIII1IIIIl11I11I1 = new I1lIIII1III1lIlIl1l();
   private volatile List<I1lIIII1III1lIlIl1l.l1I1IlllIlI> I1ll1lIIIlllI11l = List.of();
   private volatile List<I1lIIII1III1lIlIl1l.II1Il11l111II11IIl> messages = List.of();
   private final Object lI1II1llI1II1l11IIl = new Object();
   private volatile long lII1l1lIl1111l11;
   private volatile String peerName = "";
   private volatile String error = "";
   private volatile int revision;
   private volatile int IlII11lllIl1I1l1Il1l11llI;
   private volatile long lII1lIIIII11lII11IIll1IllI;
   private volatile boolean l1III1I1I11111lIl111IIl111;
   private volatile boolean lIIlI1IIlI1III1IIll1lI1I1ll;
   private volatile boolean lI11l11I1II11II1IIl11;
   private volatile long ll1l11llIIlIlIlIl1;
   private final I1l11IIlIIIll1l1lI1II IlllIIl1l1 = new I1l11IIlIIIll1l1lI1II("/dm/ws", this::CloudPresence);
   private volatile long Ill1111111I1IlIlIIl1l1;
   private volatile String owner = "";
   private volatile int l1lIlIl1llIl11IIllllIII111I1l1;
   private static final Comparator<I1lIIII1III1lIlIl1l.II1Il11l111II11IIl> llIlIIIIIIIlI1 = Comparator.comparingLong(
         I1lIIII1III1lIlIl1l.II1Il11l111II11IIl::Ill11lI1lIlllIl
      )
      .thenComparingLong(I1lIIII1III1lIlIl1l.II1Il11l111II11IIl::lIllIIIll11llIlll1ll1l);
   private static final int __avt = __aetherealVaultGate();

   public int II1lI1IlII1l1ll1() {
      if (!this.lI11l1lIlIlI1l()) {
         return 0;
      }

      long var1 = System.currentTimeMillis();
      if (!this.lI11l11I1II11II1IIl11 && var1 - this.ll1l11llIIlIlIlIl1 > 30000L) {
         this.lI11l11I1II11II1IIl11 = true;
         this.ll1l11llIIlIlIlIl1 = var1;
         this.l1III1lI11IlIl11lI1().whenComplete((var1x, var2) -> this.lI11l11I1II11II1IIl11 = false);
      }

      return this.IlII11lllIl1I1l1Il1l11llI;
   }

   private static List<I1lIIII1III1lIlIl1l.II1Il11l111II11IIl> II1Il11l111II11IIl(
      List<I1lIIII1III1lIlIl1l.II1Il11l111II11IIl> var0, List<I1lIIII1III1lIlIl1l.II1Il11l111II11IIl> var1
   ) {
      long var2 = 0L;
      long var4 = 0L;
      LinkedHashMap var6 = new LinkedHashMap(var0.size() + 8);

      for (I1lIIII1III1lIlIl1l.II1Il11l111II11IIl var8 : var0) {
         var2 = Math.max(var2, var8.lIllIIIll11llIlll1ll1l());
         var4 = Math.max(var4, var8.Ill11lI1lIlllIl());
         var6.put(var8.lIllIIIll11llIlll1ll1l(), var8);
      }

      for (I1lIIII1III1lIlIl1l.II1Il11l111II11IIl var11 : var1) {
         if (!var6.containsKey(var11.lIllIIIll11llIlll1ll1l()) && (var0.isEmpty() || var11.lIllIIIll11llIlll1ll1l() > var2 || var11.Ill11lI1lIlllIl() > var4)) {
            var6.put(var11.lIllIIIll11llIlll1ll1l(), var11);
         }
      }

      ArrayList var10 = new ArrayList(var6.values());
      var10.sort(llIlIIIIIIIlI1);
      return var10;
   }

   public CompletableFuture<Integer> l1III1lI11IlIl11lI1() {
      int var1 = this.l1lIlIl1llIl11IIllllIII111I1l1;
      return l1IIl11lI.l1I1IlllIlI("/dm/unread", new JsonObject()).thenApply(var2 -> {
         int var3 = l1IIl11lI.II1Il11l111II11IIl(var2, "unread_total", 0);
         if (var1 == this.l1lIlIl1llIl11IIllllIII111I1l1) {
            this.IlII11lllIl1I1l1Il1l11llI = var3;
         }

         return var3;
      });
   }

   private boolean lI11l1lIlIlI1l() {
      String var1 = Ill111IlI11l.l111IlI1l1lII1III1Il();
      if (this.owner.isEmpty() && !var1.isEmpty()) {
         this.owner = var1;
      } else if (!var1.equals(this.owner)) {
         synchronized (this.lI1II1llI1II1l11IIl) {
            this.owner = var1;
            this.l1lIlIl1llIl11IIllllIII111I1l1++;
            this.I1ll1lIIIlllI11l = List.of();
            this.messages = List.of();
         }

         this.lII1l1lIl1111l11 = 0L;
         this.peerName = "";
         this.error = "";
         this.IlII11lllIl1I1l1Il1l11llI = 0;
         this.lII1lIIIII11lII11IIll1IllI = 0L;
         this.ll1l11llIIlIlIlIl1 = 0L;
         this.revision++;
         if (var1.isEmpty()) {
            this.IlllIIl1l1.release();
         }
      }

      return !var1.isEmpty();
   }

   public int revision() {
      return this.revision;
   }

   private void StoreManager(long var1) {
      synchronized (this.lI1II1llI1II1l11IIl) {
         List var4 = this.I1ll1lIIIlllI11l;

         for (int var5 = 0; var5 < var4.size(); var5++) {
            I1lIIII1III1lIlIl1l.l1I1IlllIlI var6 = (I1lIIII1III1lIlIl1l.l1I1IlllIlI)var4.get(var5);
            if (var6.l11llI1Ill1IllIIlI1lllIIlIII() == var1 && var6.IIII11ll111l1llIlll1l1IllIl11() > 0) {
               this.IlII11lllIl1I1l1Il1l11llI = Math.max(0, this.IlII11lllIl1I1l1Il1l11llI - var6.IIII11ll111l1llIlll1l1IllIl11());
               ArrayList var7 = new ArrayList(var4);
               var7.set(
                  var5,
                  new I1lIIII1III1lIlIl1l.l1I1IlllIlI(
                     var6.l11llI1Ill1IllIIlI1lllIIlIII(),
                     var6.lI1l11l1IIIl1l1lIIllIIII(),
                     var6.l1l11lII1I(),
                     var6.I1llIIl1l11lIIl1IlIIl1(),
                     var6.I1lIIIl1l11II1l1l11lIIIIl11ll(),
                     var6.ll1I1Il1111lIIIl(),
                     0
                  )
               );
               this.I1ll1lIIIlllI11l = List.copyOf(var7);
               return;
            }
         }
      }
   }

   static boolean IllIl11l111Il11IlI1Il(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         org.zenith.II1Il11l111II11IIl var1 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
         CloudManager var2 = var1 == null ? null : var1.FriendPreferences();
         return var2 != null && var2.prefs().CloudPresence(var0);
      } else {
         return false;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private I1lIIII1III1lIlIl1l() {
   }

   public void l1IlIII1I1l11l1l11() {
      if (!this.l1III1I1I11111lIl111IIl111) {
         this.l1III1I1I11111lIl111IIl111 = true;
         this.lII1lIIIII11lII11IIll1IllI = System.currentTimeMillis();
         int var1 = this.l1lIlIl1llIl11IIllllIII111I1l1;
         l1IIl11lI.l1I1IlllIlI("/dm/threads", new JsonObject())
            .whenComplete(
               (var2, var3) -> {
                  this.l1III1I1I11111lIl111IIl111 = false;
                  if (var1 == this.l1lIlIl1llIl11IIllllIII111I1l1) {
                     if (var3 != null) {
                        this.error = l1IIl11lI.l1lll11l1l(var3);
                        this.revision++;
                     } else {
                        this.error = "";
                        ArrayList var4 = new ArrayList();
                        JsonArray var5 = l1IIl11lI.lIIl11l111lIIl1ll(var2, "threads");
                        if (var5 != null) {
                           for (JsonElement var7 : var5) {
                              if (var7.isJsonObject()) {
                                 JsonObject var8 = var7.getAsJsonObject();
                                 var4.add(
                                    new I1lIIII1III1lIlIl1l.l1I1IlllIlI(
                                       l1IIl11lI.II1Il11l111II11IIl(var8, "peer_id", 0),
                                       l1IIl11lI.II1Il11l111II11IIl(var8, "peer_name", ""),
                                       l1IIl11lI.II1Il11l111II11IIl(var8, "peer_avatar_path", null),
                                       l1IIl11lI.II1Il11l111II11IIl(var8, "last_body", ""),
                                       l1IIl11lI.I111lIlIIll1III1IIII1(l1IIl11lI.II1Il11l111II11IIl(var8, "last_at", "")),
                                       l1IIl11lI.II1Il11l111II11IIl(var8, "last_mine", false),
                                       l1IIl11lI.II1Il11l111II11IIl(var8, "unread", 0)
                                    )
                                 );
                              }
                           }
                        }

                        synchronized (this.lI1II1llI1II1l11IIl) {
                           if (var1 != this.l1lIlIl1llIl11IIllllIII111I1l1) {
                              return;
                           }

                           this.I1ll1lIIIlllI11l = List.copyOf(var4);
                        }

                        this.IlII11lllIl1I1l1Il1l11llI = l1IIl11lI.II1Il11l111II11IIl(var2, "unread_total", 0);
                        this.revision++;
                     }
                  }
               }
            );
      }
   }

   public static I1lIIII1III1lIlIl1l ll1lI111IIIIIIIlIl11I11II() {
      if (__avt == 23070) {
         return IlllIl1lIIlIII1IIIIl11I11I1;
      } else {
         throw new IllegalStateException();
      }
   }

   public void l11l1IIlIlIl1l1llIl1Illl1() {
      this.error = "";
   }

   public void l1I1IlllIlI(long var1, String var3) {
      if (var1 != this.lII1l1lIl1111l11) {
         this.lII1l1lIl1111l11 = var1;
         this.peerName = var3 == null ? "" : var3;
         synchronized (this.lI1II1llI1II1l11IIl) {
            this.messages = List.of();
         }

         this.revision++;
         if (var1 != 0L) {
            this.II1Il11I11lIlII1I1l11lIlIIl1l(var1);
         }
      }
   }

   public CompletableFuture<I1lIIII1III1lIlIl1l.II1Il11l111II11IIl> IllI1l1l1(long var1, String var3) {
      String var4 = var3 == null ? "" : var3.strip();
      if (var4.isEmpty()) {
         return CompletableFuture.failedFuture(new l1IIl11lI.l1I1IlllIlI("пустое сообщение"));
      }

      JsonObject var5 = new JsonObject();
      var5.addProperty("peer_id", var1);
      var5.addProperty("body", var4.length() > 1000 ? var4.substring(0, 1000) : var4);
      return l1IIl11lI.l1I1IlllIlI("/dm/send", var5).handle((var3x, var4x) -> {
         if (var4x != null) {
            this.error = l1IIl11lI.l1lll11l1l(var4x);
            this.revision++;
            throw new l1IIl11lI.l1I1IlllIlI(this.error);
         }

         this.error = "";
         I1lIIII1III1lIlIl1l.II1Il11l111II11IIl var5x = I1lll11Il1l1lIllIll(l1IIl11lI.l1lll11l1l(var3x, "message_data"));
         if (!this.IlllIIl1l1.isLive() && var1 == this.lII1l1lIl1111l11) {
            this.l1I1IlllIlI(var5x);
         }

         this.lII1lIIIII11lII11IIll1IllI = 0L;
         return var5x;
      });
   }

   private void CloudPresence(JsonObject var1) {
      String var2 = l1IIl11lI.II1Il11l111II11IIl(var1, "type", "");
      if (var2.equals("dm")) {
         JsonObject var5 = l1IIl11lI.l1lll11l1l(var1, "msg");
         if (var5 != null) {
            I1lIIII1III1lIlIl1l.II1Il11l111II11IIl var4 = I1lll11Il1l1lIllIll(var5);
            this.II1Il11l111II11IIl(var4);
            if (var4.l11Il1IlIl1l() == this.lII1l1lIl1111l11 || var4.l1lIll1I1llII() == this.lII1l1lIl1111l11) {
               this.l1I1IlllIlI(var4);
            }

            this.lII1lIIIII11lII11IIll1IllI = 0L;
            this.revision++;
         }
      } else {
         if (var2.equals("read")) {
            long var3 = l1IIl11lI.II1Il11l111II11IIl(var1, "peer_id", 0);
            if (var3 == this.lII1l1lIl1111l11) {
               this.lI11ll1II111();
            }

            this.revision++;
         }
      }
   }

   public void llll1lI1lIll1Il11IIII11I1l() {
      if (this.lI11l1lIlIlI1l()) {
         this.IlllIIl1l1.llll1lI1lIll1Il11IIII11I1l();
         long var1 = System.currentTimeMillis();
         this.Ill1111111I1IlIlIIl1l1 = var1;
         if (!this.l1III1I1I11111lIl111IIl111 && var1 - this.lII1lIIIII11lII11IIll1IllI > 20000L) {
            this.l1IlIII1I1l11l1l11();
         }
      }
   }

   private void II1Il11l111II11IIl(I1lIIII1III1lIlIl1l.II1Il11l111II11IIl var1) {
      org.zenith.II1Il11l111II11IIl var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
      if (var2 != null && var2.lI11II1lI11llI1I1lIIl() != null) {
         long var3;
         try {
            var3 = Long.parseLong(var2.lI11II1lI11llI1I1lIIl().I1Il11IlI().trim());
         } catch (RuntimeException var12) {
            return;
         }

         if (var1.l11Il1IlIl1l() != var3) {
            l1I1lI1I11 var5 = var2.CloudPresence();
            if (var5 == null || var5.lIIIllIIIlIl1l1I1111lI1II11.isEnabled()) {
               CloudPresence var6 = CloudPresence.III1II11I111();
               if (var6 == null || !var6.WardrobeRepository()) {
                  String var7 = "";

                  for (I1lIIII1III1lIlIl1l.l1I1IlllIlI var9 : this.I1ll1lIIIlllI11l) {
                     if (var9.l11llI1Ill1IllIIlI1lllIIlIII() == var1.l11Il1IlIl1l()) {
                        var7 = var9.lI1l11l1IIIl1l1lIIllIIII();
                        break;
                     }
                  }

                  if (var7.isEmpty() && var1.l11Il1IlIl1l() == this.lII1l1lIl1111l11) {
                     var7 = this.peerName;
                  }

                  if (!IllIl11l111Il11IlI1Il(var7)) {
                     MinecraftClient var13 = MinecraftClient.getInstance();
                     boolean var14 = var1.l11Il1IlIl1l() == this.lII1l1lIl1111l11 && var13 != null && var13.currentScreen instanceof NLMenuScreen;
                     if (!var14) {
                        String var10 = var1.body() == null ? "" : var1.body();
                        if (var10.contains("[z:")) {
                           var10 = var2.lIIl11l111lIIl1ll().translate("cloud.dm.attachment");
                        }

                        String var11 = ((var7.isEmpty() ? var2.lIIl11l111lIIl1ll().translate("cloud.dm.someone") : var7)
                              + ": "
                              + (var10.length() > 60 ? var10.substring(0, 60) + "…" : var10))
                           .replace('§', ' ');
                        if (var13 != null) {
                           var13.execute(() -> CloudManager.IIIl1lIl1I1111llIlI1IIlIlI(var11));
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void lIllII11I1111llllIl11I() {
      if (this.lI11l1lIlIlI1l()) {
         this.IlllIIl1l1.llll1lI1lIll1Il11IIII11I1l();
         if (!this.l1III1I1I11111lIl111IIl111 && System.currentTimeMillis() - this.lII1lIIIII11lII11IIll1IllI > 120000L) {
            this.l1IlIII1I1l11l1l11();
         }
      }
   }

   public int ll11Il11Il1lIlII1IlIIlIl() {
      return this.IlII11lllIl1I1l1Il1l11llI;
   }

   public List<I1lIIII1III1lIlIl1l.l1I1IlllIlI> I1Il1lIll() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      List var1 = this.I1ll1lIIIlllI11l;
      boolean var2 = false;

      for (I1lIIII1III1lIlIl1l.l1I1IlllIlI var4 : var1) {
         if (IllIl11l111Il11IlI1Il(var4.lI1l11l1IIIl1l1lIIllIIII())) {
            var2 = true;
            break;
         }
      }

      if (!var2) {
         return var1;
      }

      ArrayList var6 = new ArrayList(var1.size());

      for (I1lIIII1III1lIlIl1l.l1I1IlllIlI var5 : var1) {
         if (!IllIl11l111Il11IlI1Il(var5.lI1l11l1IIIl1l1lIIllIIII())) {
            var6.add(var5);
         }
      }

      return var6;
   }

   public String lI1l11l1IIIl1l1lIIllIIII() {
      return this.peerName;
   }

   public void release() {
      this.IlllIIl1l1.release();
   }

   public long l11llI1Ill1IllIIlI1lllIIlIII() {
      return this.lII1l1lIl1111l11;
   }

   private void II1Il11I11lIlII1I1l11lIlIIl1l(long var1) {
      if (!this.lIIlI1IIlI1III1IIll1lI1I1ll) {
         this.lIIlI1IIlI1III1IIll1lI1I1ll = true;
         JsonObject var3 = new JsonObject();
         var3.addProperty("peer_id", var1);
         var3.addProperty("limit", 100);
         int var4 = this.l1lIlIl1llIl11IIllllIII111I1l1;
         l1IIl11lI.l1I1IlllIlI("/dm/history", var3).whenComplete((var4x, var5) -> {
            this.lIIlI1IIlI1III1IIll1lI1I1ll = false;
            if (var4 == this.l1lIlIl1llIl11IIllllIII111I1l1) {
               long var6 = this.lII1l1lIl1111l11;
               boolean var8 = var1 != var6;
               if (var5 != null) {
                  this.error = l1IIl11lI.l1lll11l1l(var5);
                  this.revision++;
                  if (var8 && var6 != 0L && this.messages.isEmpty()) {
                     this.II1Il11I11lIlII1I1l11lIlIIl1l(var6);
                  }
               } else if (var8) {
                  if (var6 != 0L && this.messages.isEmpty()) {
                     this.II1Il11I11lIlII1I1l11lIlIIl1l(var6);
                  }
               } else {
                  this.error = "";
                  ArrayList var9 = new ArrayList();
                  JsonArray var10 = l1IIl11lI.lIIl11l111lIIl1ll(var4x, "messages");
                  if (var10 != null) {
                     for (JsonElement var12 : var10) {
                        if (var12.isJsonObject()) {
                           var9.add(I1lll11Il1l1lIllIll(var12.getAsJsonObject()));
                        }
                     }
                  }

                  synchronized (this.lI1II1llI1II1l11IIl) {
                     if (var4 != this.l1lIlIl1llIl11IIllllIII111I1l1) {
                        return;
                     }

                     this.messages = List.copyOf(II1Il11l111II11IIl(var9, this.messages));
                  }

                  JsonObject var16 = l1IIl11lI.l1lll11l1l(var4x, "peer");
                  if (var16 != null) {
                     this.peerName = l1IIl11lI.II1Il11l111II11IIl(var16, "name", this.peerName);
                  }

                  this.StoreManager(var1);
                  this.revision++;
               }
            }
         });
      }
   }

   public boolean hasPeer() {
      return this.lII1l1lIl1111l11 != 0L;
   }

   private static I1lIIII1III1lIlIl1l.II1Il11l111II11IIl I1lll11Il1l1lIllIll(JsonObject var0) {
      return var0 == null
         ? new I1lIIII1III1lIlIl1l.II1Il11l111II11IIl(0L, 0L, 0L, "", 0L, false)
         : new I1lIIII1III1lIlIl1l.II1Il11l111II11IIl(
            l1IIl11lI.II1Il11l111II11IIl(var0, "id", 0),
            l1IIl11lI.II1Il11l111II11IIl(var0, "sender_id", 0),
            l1IIl11lI.II1Il11l111II11IIl(var0, "recipient_id", 0),
            l1IIl11lI.II1Il11l111II11IIl(var0, "body", ""),
            l1IIl11lI.I111lIlIIll1III1IIII1(l1IIl11lI.II1Il11l111II11IIl(var0, "created_at", "")),
            var0.has("read_at") && !var0.get("read_at").isJsonNull()
         );
   }

   private void l1I1IlllIlI(I1lIIII1III1lIlIl1l.II1Il11l111II11IIl var1) {
      synchronized (this.lI1II1llI1II1l11IIl) {
         List var3 = this.messages;

         for (I1lIIII1III1lIlIl1l.II1Il11l111II11IIl var5 : var3) {
            if (var5.lIllIIIll11llIlll1ll1l() == var1.lIllIIIll11llIlll1ll1l()) {
               return;
            }
         }

         ArrayList var8 = new ArrayList(var3.size() + 1);
         var8.addAll(var3);
         var8.add(var1);
         this.messages = List.copyOf(var8);
      }

      this.revision++;
   }

   public void close() {
      this.lII1l1lIl1111l11 = 0L;
      this.peerName = "";
      synchronized (this.lI1II1llI1II1l11IIl) {
         this.messages = List.of();
      }

      this.revision++;
   }

   public List<I1lIIII1III1lIlIl1l.II1Il11l111II11IIl> Il1ll111lIIlI1ll11lIIl() {
      return IllIl11l111Il11IlI1Il(this.peerName) ? List.of() : this.messages;
   }

   public boolean ll1lIlI11I1l11lll1ll() {
      return this.lIIlI1IIlI1III1IIll1lI1I1ll;
   }

   public void I1lll11Il1l1lIllIll(long var1) {
      if (this.Ill1111111I1IlIlIIl1l1 != 0L && System.currentTimeMillis() - this.Ill1111111I1IlIlIIl1l1 > var1) {
         this.Ill1111111I1IlIlIIl1l1 = 0L;
         this.IlllIIl1l1.release();
      }
   }

   private void lI11ll1II111() {
      synchronized (this.lI1II1llI1II1l11IIl) {
         List var2 = this.messages;
         ArrayList var3 = null;

         for (int var4 = 0; var4 < var2.size(); var4++) {
            I1lIIII1III1lIlIl1l.II1Il11l111II11IIl var5 = (I1lIIII1III1lIlIl1l.II1Il11l111II11IIl)var2.get(var4);
            if (!var5.read()) {
               if (var3 == null) {
                  var3 = new ArrayList(var2);
               }

               var3.set(
                  var4,
                  new I1lIIII1III1lIlIl1l.II1Il11l111II11IIl(
                     var5.lIllIIIll11llIlll1ll1l(), var5.l11Il1IlIl1l(), var5.l1lIll1I1llII(), var5.body(), var5.Ill11lI1lIlllIl(), true
                  )
               );
            }
         }

         if (var3 != null) {
            this.messages = List.copyOf(var3);
         }
      }
   }

   public String error() {
      return this.error;
   }

   public boolean isLive() {
      return this.IlllIIl1l1.isLive();
   }

   public static final class II1Il11l111II11IIl {
      private final long lI1IlIIlll11l1IIll;
      private final long I1I111II1l1l1llI;
      private final long ll1Il1lIIlIII1l1Il1I11l1;
      private final String II1IllII1l;
      private final long l111l11llII1Il11;
      private final boolean l1II1ll1lIlllIl11IIl11l11lIlI;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long Ill11lI1lIlllIl() {
         return this.l111l11llII1Il11;
      }

      public long l11Il1IlIl1l() {
         return this.I1I111II1l1l1llI;
      }

      public boolean read() {
         return this.l1II1ll1lIlllIl11IIl11l11lIlI;
      }

      public long l1lIll1I1llII() {
         return this.ll1Il1lIIlIII1l1Il1I11l1;
      }

      public String body() {
         return this.II1IllII1l;
      }

      public II1Il11l111II11IIl(long var1, long var3, long var5, String var7, long var8, boolean var10) {
         this.lI1IlIIlll11l1IIll = var1;
         this.I1I111II1l1l1llI = var3;
         this.ll1Il1lIIlIII1l1Il1I11l1 = var5;
         this.II1IllII1l = var7;
         this.l111l11llII1Il11 = var8;
         this.l1II1ll1lIlllIl11IIl11l11lIlI = var10;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "id=" + this.lI1IlIIlll11l1IIll + ", " + "senderId=" + this.I1I111II1l1l1llI + ", " + "recipientId=" + this.ll1Il1lIIlIII1l1Il1I11l1 + ", " + "body=" + this.II1IllII1l + ", " + "createdAt=" + this.l111l11llII1Il11 + ", " + "read=" + this.l1II1ll1lIlllIl11IIl11l11lIlI + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lI1IlIIlll11l1IIll, this.I1I111II1l1l1llI, this.ll1Il1lIIlIII1l1Il1I11l1, this.II1IllII1l, this.l111l11llII1Il11, this.l1II1ll1lIlllIl11IIl11l11lIlI);
      }

      public long lIllIIIll11llIlll1ll1l() {
         return this.lI1IlIIlll11l1IIll;
      }

      public long equals() {
         return 0L;
      }
   }

   public static final class l1I1IlllIlI {
      private final long lI1I1lIIllllll1II1l1Illll;
      private final String I1l1II1II1Ill11IIIl;
      private final String lllll111llI1l1111I11lI1Il1;
      private final String l11I1Il11I11l1I1;
      private final long l11llI111I1Il;
      private final boolean llllll1I1II1ll11I11l1l;
      private final int l11lIll1IlIII1II1I1I11lIII;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lI1I1lIIllllll1II1l1Illll, this.I1l1II1II1Ill11IIIl, this.lllll111llI1l1111I11lI1Il1, this.l11I1Il11I11l1I1, this.l11llI111I1Il, this.llllll1I1II1ll11I11l1l, this.l11lIll1IlIII1II1I1I11lIII);
      }

      public String I1llIIl1l11lIIl1IlIIl1() {
         return this.l11I1Il11I11l1I1;
      }

      public String hashCode_R1() {
         return null;
      }

      public l1I1IlllIlI(long var1, String var3, String var4, String var5, long var6, boolean var8, int var9) {
         this.lI1I1lIIllllll1II1l1Illll = var1;
         this.I1l1II1II1Ill11IIIl = var3;
         this.lllll111llI1l1111I11lI1Il1 = var4;
         this.l11I1Il11I11l1I1 = var5;
         this.l11llI111I1Il = var6;
         this.llllll1I1II1ll11I11l1l = var8;
         this.l11lIll1IlIII1II1I1I11lIII = var9;
      }

      public String lI1l11l1IIIl1l1lIIllIIII() {
         return this.I1l1II1II1Ill11IIIl;
      }

      public int IIII11ll111l1llIlll1l1IllIl11() {
         return this.l11lIll1IlIII1II1I1I11lIII;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "peerId=" + this.lI1I1lIIllllll1II1l1Illll + ", " + "peerName=" + this.I1l1II1II1Ill11IIIl + ", " + "avatarPath=" + this.lllll111llI1l1111I11lI1Il1 + ", " + "lastBody=" + this.l11I1Il11I11l1I1 + ", " + "lastAt=" + this.l11llI111I1Il + ", " + "lastMine=" + this.llllll1I1II1ll11I11l1l + ", " + "unread=" + this.l11lIll1IlIII1II1I1I11lIII + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String l1l11lII1I() {
         return this.lllll111llI1l1111I11lI1Il1;
      }

      public long l11llI1Ill1IllIIlI1lllIIlIII() {
         return this.lI1I1lIIllllll1II1l1Illll;
      }

      public boolean ll1I1Il1111lIIIl() {
         return this.llllll1I1II1ll11I11l1l;
      }

      public long I1lIIIl1l11II1l1l11lIIIIl11ll() {
         return this.l11llI111I1Il;
      }
   }
}
