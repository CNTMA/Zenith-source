package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.WebSocket;
import java.net.http.WebSocket.Listener;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;

final class I1lll11Il1l1lIllIll {
   private static final int II1lIIlll1llII1lI1II1Illl1l = 256;
   static final int l1I1IllIIIlI11 = -1;
   private static final int l1ll1111lllI1l = 8;
   private static final int I1111lI1lIIIl111I1l11l = 1048576;
   private static final HttpClient I1IlllIl11I1l = llIlI1I1Il1I.II1Il11l111II11IIl(Duration.ofSeconds(8L));
   private final URI IIII1l1ll1lll1l;
   private final BiConsumer<I1lll11Il1l1lIllIll, ByteBuffer> lI1lIl1l11ll111Il11Il;
   private final Runnable ll11llll111Il1IIII;
   private final BiConsumer<I1lll11Il1l1lIllIll, String> IIl1I1lIIl1IIIIIII;
   private final ArrayDeque<I1lll11Il1l1lIllIll.l1I1IlllIlI> lIII1l1I1lIllI1llIIlIlll = new ArrayDeque<>();
   private boolean Illl1ll11lI1I;
   private volatile WebSocket ll1III;
   private volatile boolean closed;
   private volatile long IIl1l1II1I11IllI1I111Ill1 = System.currentTimeMillis();
   private volatile long l11l11lII11lIl1l = System.currentTimeMillis();
   private volatile long II11l111l1IllII;
   private final AtomicBoolean l1I1111ll11lI1lllI1 = new AtomicBoolean();
   private volatile long Il1llIII1l1I11;
   private volatile int I1III1I11l = -1;
   private ByteBuffer lIIlIllIl11ll;
   private static final int __avt = __aetherealVaultGate();

   I1lll11Il1l1lIllIll(URI var1, BiConsumer<I1lll11Il1l1lIllIll, ByteBuffer> var2, Runnable var3, BiConsumer<I1lll11Il1l1lIllIll, String> var4) {
      this.IIII1l1ll1lll1l = var1;
      this.lI1lIl1l11ll111Il11Il = var2;
      this.ll11llll111Il1IIII = var3;
      this.IIl1I1lIIl1IIIIIII = var4;
   }

   void llI1lIII(String var1) {
      if (this.I111ll1lI1()) {
         WebSocket var2 = this.ll1III;
         this.ll1III = null;
         if (var2 != null) {
            var2.sendClose(1000, var1).orTimeout(3L, TimeUnit.SECONDS).whenComplete((var1x, var2x) -> var2.abort());
         }

         synchronized (this.lIII1l1I1lIllI1llIIlIlll) {
            this.lIII1l1I1lIllI1llIIlIlll.clear();
            this.Illl1ll11lI1I = false;
         }
      }
   }

   long lIl1ll1IIIl11IIll1Il1lll1I1() {
      return System.currentTimeMillis() - this.IIl1l1II1I11IllI1I111Ill1;
   }

   void ping() {
      WebSocket var1 = this.ll1III;
      if (var1 != null && !this.closed && this.l1I1111ll11lI1lllI1.compareAndSet(false, true)) {
         this.l11l11lII11lIl1l = System.currentTimeMillis();
         this.II11l111l1IllII = this.l11l11lII11lIl1l;
         this.Il1llIII1l1I11 = System.nanoTime();
         var1.sendPing(ByteBuffer.allocate(0)).whenComplete((var1x, var2) -> {
            this.l1I1111ll11lI1lllI1.set(false);
            if (var2 != null) {
               this.llII1lI1I1l("ping не прошёл: " + l1lll11l1l(var2));
            }
         });
      }
   }

   private void lII1llI1Ill1lllIlll11ll11I1l() {
      if (__avt == 23070) {
         boolean var1;
         synchronized (this.lIII1l1I1lIllI1llIIlIlll) {
            var1 = !this.Illl1ll11lI1I && !this.lIII1l1I1lIllI1llIIlIlll.isEmpty() && this.ll1III != null;
            if (var1) {
               this.Illl1ll11lI1I = true;
            }
         }

         if (var1) {
            this.IIllIl1Il11Il11lIII1IlllI();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   void connect() {
      if (__avt == 23070) {
         I1IlllIl11I1l.newWebSocketBuilder()
            .connectTimeout(Duration.ofSeconds(8L))
            .buildAsync(this.IIII1l1ll1lll1l, new I1lll11Il1l1lIllIll.II1Il11l111II11IIl())
            .whenComplete((var1, var2) -> {
               if (var2 != null) {
                  this.llII1lI1I1l("не удалось подключиться: " + l1lll11l1l(var2));
               } else if (this.closed) {
                  var1.abort();
               } else {
                  this.ll1III = var1;
                  if (this.closed) {
                     this.ll1III = null;
                     var1.abort();
                  } else {
                     this.lII1llI1Ill1lllIlll11ll11I1l();
                     this.ll11llll111Il1IIII.run();
                  }
               }
            });
      } else {
         throw new IllegalStateException();
      }
   }

   boolean isOpen() {
      WebSocket var1 = this.ll1III;
      return var1 != null && !this.closed && !var1.isOutputClosed();
   }

   private synchronized boolean I111ll1lI1() {
      if (this.closed) {
         return false;
      }

      this.closed = true;
      return true;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static void llII1lI1I1l(IIIII1111111I11l1l1I1l1I1lI1l var0) {
   }

   int lIIIIIll1I1I1I() {
      return this.I1III1I11l;
   }

   long I1I11llIlIIl1I1Illl1l1llI() {
      return System.currentTimeMillis() - this.II11l111l1IllII;
   }

   private void IIllIl1Il11Il11lIII1IlllI() {
      WebSocket var1 = this.ll1III;
      I1lll11Il1l1lIllIll.l1I1IlllIlI var2;
      synchronized (this.lIII1l1I1lIllI1llIIlIlll) {
         var2 = this.lIII1l1I1lIllI1llIIlIlll.pollFirst();
         if (var2 == null || var1 == null || this.closed) {
            this.Illl1ll11lI1I = false;
            return;
         }
      }

      this.l11l11lII11lIl1l = System.currentTimeMillis();
      var1.sendBinary(var2.l11II11I1111I1l1IllII1l, true).whenComplete((var1x, var2x) -> {
         if (var2x != null) {
            this.llII1lI1I1l("отправка не прошла: " + l1lll11l1l(var2x));
         } else {
            this.IIllIl1Il11Il11lIII1IlllI();
         }
      });
   }

   private void llII1lI1I1l(String var1) {
      if (this.I111ll1lI1()) {
         WebSocket var2 = this.ll1III;
         this.ll1III = null;
         if (var2 != null) {
            var2.abort();
         }

         synchronized (this.lIII1l1I1lIllI1llIIlIlll) {
            this.lIII1l1I1lIllI1llIIlIlll.clear();
            this.Illl1ll11lI1I = false;
         }

         this.IIl1I1lIIl1IIIIIII.accept(this, var1);
      }
   }

   void II1Il11l111II11IIl(ByteBuffer var1, int var2) {
      if (!this.closed) {
         boolean var3;
         synchronized (this.lIII1l1I1lIllI1llIIlIlll) {
            if (var2 != -1) {
               if (var2 != 0) {
                  Iterator var11 = this.lIII1l1I1lIllI1llIIlIlll.iterator();

                  while (var11.hasNext()) {
                     if (((I1lll11Il1l1lIllIll.l1I1IlllIlI)var11.next()).IlIlI1lIl11I1IlII1Il11lII1l == var2) {
                        var11.remove();
                        break;
                     }
                  }
               } else if (this.lIII1l1I1lIllI1llIIlIlll.size() >= 256) {
                  this.lIII1l1I1lIllI1llIIlIlll.pollFirst();
               }
            } else {
               int var5 = 0;
               I1lll11Il1l1lIllIll.l1I1IlllIlI var6 = null;

               for (I1lll11Il1l1lIllIll.l1I1IlllIlI var8 : this.lIII1l1I1lIllI1llIIlIlll) {
                  if (var8.IlIlI1lIl11I1IlII1Il11lII1l == -1) {
                     if (var6 == null) {
                        var6 = var8;
                     }

                     var5++;
                  }
               }

               if (var5 >= 8) {
                  this.lIII1l1I1lIllI1llIIlIlll.remove(var6);
               }
            }

            this.lIII1l1I1lIllI1llIIlIlll.addLast(new I1lll11Il1l1lIllIll.l1I1IlllIlI(var1, var2));
            var3 = !this.Illl1ll11lI1I && this.ll1III != null;
            if (var3) {
               this.Illl1ll11lI1I = true;
            }
         }

         if (var3) {
            this.IIllIl1Il11Il11lIII1IlllI();
         }
      }
   }

   long Il11I1III1l() {
      return System.currentTimeMillis() - this.l11l11lII11lIl1l;
   }

   static String l1lll11l1l(Throwable var0) {
      Throwable var1 = var0;

      while (var1.getCause() != null) {
         var1 = var1.getCause();
      }

      String var2 = var1.getMessage();
      return var2 != null && !var2.isBlank() ? var2 : var1.getClass().getSimpleName();
   }

   void ll1lII1l1I1IlIl1II1(String var1) {
      this.llII1lI1I1l(var1);
   }

   final class II1Il11l111II11IIl implements Listener {
      private static final int __avt = 23070;

      @Override
      public CompletionStage<?> onBinary(WebSocket var1, ByteBuffer var2, boolean var3) {
         if (__avt == 23070) {
            I1lll11Il1l1lIllIll.this.IIl1l1II1I11IllI1I111Ill1 = System.currentTimeMillis();
            ByteBuffer var4 = this.II1Il11l111II11IIl(var2, var3);
            if (var4 != null) {
               try {
                  I1lll11Il1l1lIllIll.this.lI1lIl1l11ll111Il11Il.accept(I1lll11Il1l1lIllIll.this, var4);
               } catch (Throwable var6) {
                  I1lll11Il1l1lIllIll.this.llII1lI1I1l("разбор кадра: " + I1lll11Il1l1lIllIll.l1lll11l1l(var6));
                  return null;
               }
            }

            var1.request(1L);
            return null;
         } else {
            throw new IllegalStateException();
         }
      }

      private ByteBuffer II1Il11l111II11IIl(ByteBuffer var1, boolean var2) {
         if (var2 && I1lll11Il1l1lIllIll.this.lIIlIllIl11ll == null) {
            return var1;
         }

         if ((I1lll11Il1l1lIllIll.this.lIIlIllIl11ll == null ? 0 : I1lll11Il1l1lIllIll.this.lIIlIllIl11ll.position()) + var1.remaining() > 1048576) {
            I1lll11Il1l1lIllIll.this.lIIlIllIl11ll = null;
            I1lll11Il1l1lIllIll.this.llII1lI1I1l("кадр больше допустимого");
            return null;
         }

         if (I1lll11Il1l1lIllIll.this.lIIlIllIl11ll == null) {
            I1lll11Il1l1lIllIll.this.lIIlIllIl11ll = ByteBuffer.allocate(var1.remaining()).put(var1);
         } else {
            ByteBuffer var3 = ByteBuffer.allocate(I1lll11Il1l1lIllIll.this.lIIlIllIl11ll.position() + var1.remaining());
            I1lll11Il1l1lIllIll.this.lIIlIllIl11ll.flip();
            var3.put(I1lll11Il1l1lIllIll.this.lIIlIllIl11ll).put(var1);
            I1lll11Il1l1lIllIll.this.lIIlIllIl11ll = var3;
         }

         if (!var2) {
            return null;
         }

         ByteBuffer var4 = I1lll11Il1l1lIllIll.this.lIIlIllIl11ll.flip();
         I1lll11Il1l1lIllIll.this.lIIlIllIl11ll = null;
         return var4;
      }

      @Override
      public CompletionStage<?> onText(WebSocket var1, CharSequence var2, boolean var3) {
         var1.request(1L);
         return null;
      }

      @Override
      public CompletionStage<?> onClose(WebSocket var1, int var2, String var3) {
         I1lll11Il1l1lIllIll.this.llII1lI1I1l("соединение закрыто (" + var2 + (var3 != null && !var3.isBlank() ? ", " + var3 : "") + ")");
         return null;
      }

      @Override
      public CompletionStage<?> onPing(WebSocket var1, ByteBuffer var2) {
         I1lll11Il1l1lIllIll.this.IIl1l1II1I11IllI1I111Ill1 = System.currentTimeMillis();
         var1.request(1L);
         return null;
      }

      @Override
      public void onError(WebSocket var1, Throwable var2) {
         I1lll11Il1l1lIllIll.this.llII1lI1I1l("обрыв: " + I1lll11Il1l1lIllIll.l1lll11l1l(var2));
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public void onOpen(WebSocket var1) {
         if (__avt == 23070) {
            I1lll11Il1l1lIllIll.this.IIl1l1II1I11IllI1I111Ill1 = System.currentTimeMillis();
            var1.request(1L);
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public CompletionStage<?> onPong(WebSocket var1, ByteBuffer var2) {
         I1lll11Il1l1lIllIll.this.IIl1l1II1I11IllI1I111Ill1 = System.currentTimeMillis();
         long var3 = I1lll11Il1l1lIllIll.this.Il1llIII1l1I11;
         if (var3 != 0L) {
            I1lll11Il1l1lIllIll.this.Il1llIII1l1I11 = 0L;
            I1lll11Il1l1lIllIll.this.I1III1I11l = (int)Math.min(9999L, (System.nanoTime() - var3) / 1000000L);
         }

         var1.request(1L);
         return null;
      }
   }

   public static final class l1I1IlllIlI {
      private final ByteBuffer l11II11I1111I1l1IllII1l;
      private final int IlIlI1lIl11I1IlII1Il11lII1l;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "frame=" + this.l11II11I1111I1l1IllII1l + ", " + "coalesceKey=" + this.IlIlI1lIl11I1IlII1Il11lII1l + "]";
      }

      public ByteBuffer I1I11lllIlIIII1IlIII1l11l() {
         return this.l11II11I1111I1l1IllII1l;
      }

      public int llllII11l1111IlI1l() {
         return this.IlIlI1lIl11I1IlII1Il11lII1l;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l11II11I1111I1l1IllII1l, this.IlIlI1lIl11I1IlII1Il11lII1l);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private l1I1IlllIlI(ByteBuffer var1, int var2) {
         this.l11II11I1111I1l1IllII1l = var1;
         this.IlIlI1lIl11I1IlII1Il11lII1l = var2;
      }
   }
}
