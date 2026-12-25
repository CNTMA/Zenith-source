package org.zenith.base.cloud.site;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.WebSocket;
import java.net.http.WebSocket.Listener;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;
import org.zenith.NetRegionManager;
import org.zenith.llIlI1I1Il1I;

public final class I1l11IIlIIIll1l1lI1II {
   private static final Duration IIlII1II1lI = Duration.ofSeconds(8L);
   private static final long l11l111IllI1lIlIIl1 = 2000L;
   private static final long IIl1IlI1l11Il = 30000L;
   private static final long llI11IIIl1llII1ll1I1I = 70000L;
   private static final long Il1I1l1llI1l1lIIIlIlII1II11I1 = 25000L;
   private static final int ll1ll11lIlll11I1I = 1048576;
   private final String lIll11III1IllI;
   private final Consumer<JsonObject> l1I1lI1llIlIlI;
   private final StringBuilder l1I1lIIIll1I1Ill11II = new StringBuilder();
   private boolean l1II111ll1;
   private volatile HttpClient l1lI1l1llll11ll1IlIIl;
   private volatile long IllI1IIIlII11;
   private volatile WebSocket ll1III;
   private volatile boolean IIII1111111II;
   private volatile boolean Il1IllI11IlI11l1II11ll1Il1;
   private volatile long Illl1I111lI1I111I111IllI1ll;
   private volatile long lllI1l11lI1 = 2000L;
   private volatile long IIl1l1II1I11IllI1I111Ill1;
   private volatile long l11l11lII11lIl1l;
   private volatile String lIl11I11I1llIIl11llIlI1Il = "";
   private volatile String host;
   private volatile int IIlI11l1lll1l1II1;
   private static final int IllllII1ll1111IlIIII = 2;
   private volatile int IlIlIIIIIlllIl11Ill;
   private volatile long openedAt;
   private static final long l1IllIlllIIIlllI1I11ll = 30000L;
   private static final int __avt = __aetherealVaultGate();

   private void Il1lI1l1I1II1I1IIIllI(long var1) {
      if (var1 == this.IllI1IIIlII11) {
         this.ll1III = null;
         long var3 = this.openedAt;
         this.openedAt = 0L;
         if (var3 != 0L && System.currentTimeMillis() - var3 >= 30000L) {
            this.lllI1l11lI1 = 2000L;
         }

         long var5 = this.lllI1l11lI1;
         this.Illl1I111lI1I111I111IllI1ll = System.currentTimeMillis() + Math.round(var5 * (0.8 + ThreadLocalRandom.current().nextDouble() * 0.4));
         this.lllI1l11lI1 = Math.min(30000L, var5 * 2L);
      }
   }

   private void lllIl11lIl1l1l1l1(String var1) {
      if (++this.IIlI11l1lll1l1II1 >= 2) {
         this.IIlI11l1lll1l1II1 = 0;
         List var2 = NetRegionManager.lIlIlI1l1IIl();
         int var3 = var2.indexOf(var1);
         this.host = (String)var2.get(var3 < 0 ? 0 : (var3 + 1) % var2.size());
         if (++this.IlIlIIIIIlllIl11Ill < var2.size()) {
            this.lllI1l11lI1 = 2000L;
         }
      }
   }

   public void release() {
      this.IIII1111111II = false;
      this.close();
   }

   public boolean isLive() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      WebSocket var1 = this.ll1III;
      return var1 != null && !var1.isOutputClosed() && System.currentTimeMillis() - this.IIl1l1II1I11IllI1I111Ill1 < 70000L;
   }

   private void close() {
      this.IllI1IIIlII11++;
      WebSocket var1 = this.ll1III;
      this.ll1III = null;
      this.lIl11I11I1llIIl11llIlI1Il = "";
      synchronized (this.l1I1lIIIll1I1Ill11II) {
         this.l1I1lIIIll1I1Ill11II.setLength(0);
         this.l1II111ll1 = false;
      }

      if (var1 != null) {
         try {
            var1.abort();
         } catch (RuntimeException var4) {
         }
      }

      this.l1lI1l1llll11ll1IlIIl = null;
   }

   public I1l11IIlIIIll1l1lI1II(String var1, Consumer<JsonObject> var2) {
      this.lIll11III1IllI = var1;
      this.l1I1lI1llIlIlI = var2;
   }

   private void II1Il11l111II11IIl(WebSocket var1, String var2) {
      try {
         this.l11l11lII11lIl1l = System.currentTimeMillis();
         var1.sendText(var2, true);
      } catch (RuntimeException var4) {
         this.Il1lI1l1I1II1I1IIIllI(this.IllI1IIIlII11);
      }
   }

   public void llll1lI1lIll1Il11IIII11I1l() {
      if (__avt == 23070) {
         this.IIII1111111II = true;
         String var1 = Ill111IlI11l.l111IlI1l1lII1III1Il();
         if (var1.isEmpty()) {
            this.close();
         } else {
            if (!var1.equals(this.lIl11I11I1llIIl11llIlI1Il) && this.ll1III != null) {
               this.close();
            }

            WebSocket var2 = this.ll1III;
            long var3 = System.currentTimeMillis();
            if (var2 != null && !var2.isOutputClosed()) {
               if (var3 - this.IIl1l1II1I11IllI1I111Ill1 >= 70000L) {
                  this.close();
                  this.Il1lI1l1I1II1I1IIIllI(this.IllI1IIIlII11);
                  return;
               }

               if (var3 - this.l11l11lII11lIl1l >= 25000L) {
                  this.II1Il11l111II11IIl(var2, "{\"type\":\"ping\"}");
               }
            }

            if (!this.Il1IllI11IlI11l1II11ll1Il1 && !this.isLive() && var3 >= this.Illl1I111lI1I111I111IllI1ll) {
               this.open(var1);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void l1I1IlllIlI(WebSocket var1, String var2) {
      JsonObject var3;
      try {
         var3 = JsonParser.parseString(var2).getAsJsonObject();
      } catch (RuntimeException var7) {
         return;
      }

      String var4 = l1IIl11lI.II1Il11l111II11IIl(var3, "type", "");
      if (var4.equals("ping")) {
         this.II1Il11l111II11IIl(var1, "{\"type\":\"pong\"}");
      } else if (!var4.equals("pong")) {
         try {
            this.l1I1lI1llIlIlI.accept(var3);
         } catch (RuntimeException var6) {
         }
      }
   }

   private void open(String var1) {
      this.Il1IllI11IlI11l1II11ll1Il1 = true;
      this.lIl11I11I1llIIl11llIlI1Il = var1;
      long var2 = ++this.IllI1IIIlII11;
      HttpClient var4 = llIlI1I1Il1I.II1Il11l111II11IIl(IIlII1II1lI);
      this.l1lI1l1llll11ll1IlIIl = var4;
      String var6 = this.l1Il1l1l11l();

      CompletableFuture var5;
      try {
         URI var7 = URI.create(var6.replaceFirst("^http", "ws") + this.lIll11III1IllI);
         var5 = var4.newWebSocketBuilder().connectTimeout(IIlII1II1lI).buildAsync(var7, new I1l11IIlIIIll1l1lI1II.II1Il11l111II11IIl(var2, var1));
      } catch (RuntimeException var8) {
         this.Il1IllI11IlI11l1II11ll1Il1 = false;
         this.lllIl11lIl1l1l1l1(var6);
         this.Il1lI1l1I1II1I1IIIllI(var2);
         return;
      }

      var5.whenComplete((var4x, var5x) -> {
         this.Il1IllI11IlI11l1II11ll1Il1 = false;
         if (var5x != null) {
            this.lllIl11lIl1l1l1l1(var6);
            this.Il1lI1l1I1II1I1IIIllI(var2);
         } else {
            this.host = var6;
            this.IIlI11l1lll1l1II1 = 0;
            this.IlIlIIIIIlllIl11Ill = 0;
            if (var2 != this.IllI1IIIlII11) {
               var4x.abort();
            } else {
               this.IIl1l1II1I11IllI1I111Ill1 = System.currentTimeMillis();
               this.openedAt = this.IIl1l1II1I11IllI1I111Ill1;
               this.ll1III = var4x;
            }
         }
      });
   }

   private String l1Il1l1l11l() {
      String var1 = this.host;
      return var1 != null && NetRegionManager.lIlIlI1l1IIl().contains(var1) ? var1 : l1IIl11lI.l1Il1l1l11l();
   }

   final class II1Il11l111II11IIl implements Listener {
      private final long l11l111lIl1II11IIllI11lI1;
      private final String IIIl1IIllI1I1lllII;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      String onClose() {
         return null;
      }

      @Override
      public CompletionStage<?> onPing(WebSocket var1, ByteBuffer var2) {
         if (this.l11l111lIl1II11IIllI11lI1 == I1l11IIlIIIll1l1lI1II.this.IllI1IIIlII11) {
            I1l11IIlIIIll1l1lI1II.this.IIl1l1II1I11IllI1I111Ill1 = System.currentTimeMillis();
         }

         var1.request(1L);
         return null;
      }

      @Override
      public void onOpen(WebSocket var1) {
         if (__avt == 23070) {
            I1l11IIlIIIll1l1lI1II.this.IIl1l1II1I11IllI1I111Ill1 = System.currentTimeMillis();
            JsonObject var2 = new JsonObject();
            var2.addProperty("type", "auth");
            var2.addProperty("token", this.IIIl1IIllI1I1lllII);
            I1l11IIlIIIll1l1lI1II.this.II1Il11l111II11IIl(var1, var2.toString());
            var1.request(1L);
         } else {
            throw new IllegalStateException();
         }
      }

      private void done() {
         if (this.l11l111lIl1II11IIllI11lI1 == I1l11IIlIIIll1l1lI1II.this.IllI1IIIlII11) {
            if (I1l11IIlIIIll1l1lI1II.this.IIII1111111II) {
               I1l11IIlIIIll1l1lI1II.this.Il1lI1l1I1II1I1IIIllI(this.l11l111lIl1II11IIllI11lI1);
            } else {
               I1l11IIlIIIll1l1lI1II.this.ll1III = null;
            }
         }
      }

      @Override
      public CompletionStage<?> onText(WebSocket var1, CharSequence var2, boolean var3) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         if (this.l11l111lIl1II11IIllI11lI1 != I1l11IIlIIIll1l1lI1II.this.IllI1IIIlII11) {
            return null;
         }

         I1l11IIlIIIll1l1lI1II.this.IIl1l1II1I11IllI1I111Ill1 = System.currentTimeMillis();
         String var4 = null;
         synchronized (I1l11IIlIIIll1l1lI1II.this.l1I1lIIIll1I1Ill11II) {
            if (!I1l11IIlIIIll1l1lI1II.this.l1II111ll1 && I1l11IIlIIIll1l1lI1II.this.l1I1lIIIll1I1Ill11II.length() + var2.length() > 1048576) {
               I1l11IIlIIIll1l1lI1II.this.l1I1lIIIll1I1Ill11II.setLength(0);
               I1l11IIlIIIll1l1lI1II.this.l1II111ll1 = true;
            }

            if (!I1l11IIlIIIll1l1lI1II.this.l1II111ll1) {
               I1l11IIlIIIll1l1lI1II.this.l1I1lIIIll1I1Ill11II.append(var2);
            }

            if (var3) {
               if (!I1l11IIlIIIll1l1lI1II.this.l1II111ll1) {
                  var4 = I1l11IIlIIIll1l1lI1II.this.l1I1lIIIll1I1Ill11II.toString();
               }

               I1l11IIlIIIll1l1lI1II.this.l1I1lIIIll1I1Ill11II.setLength(0);
               I1l11IIlIIIll1l1lI1II.this.l1II111ll1 = false;
            }
         }

         var1.request(1L);
         if (var4 != null) {
            I1l11IIlIIIll1l1lI1II.this.l1I1IlllIlI(var1, var4);
         }

         return null;
      }

      @Override
      public void onError(WebSocket var1, Throwable var2) {
         this.done();
      }

      II1Il11l111II11IIl(long var2, String var4) {
         this.l11l111lIl1II11IIllI11lI1 = var2;
         this.IIIl1IIllI1I1lllII = var4;
      }

      @Override
      public CompletionStage<?> onClose(WebSocket var1, int var2, String var3) {
         this.done();
         return null;
      }

      @Override
      public CompletionStage<?> onPong(WebSocket var1, ByteBuffer var2) {
         if (this.l11l111lIl1II11IIllI11lI1 == I1l11IIlIIIll1l1lI1II.this.IllI1IIIlII11) {
            I1l11IIlIIIll1l1lI1II.this.IIl1l1II1I11IllI1I111Ill1 = System.currentTimeMillis();
         }

         var1.request(1L);
         return null;
      }
   }
}
