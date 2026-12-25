package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;

public class I1I1lll1lIII1Il1llll1 {
   private static final Logger llIlIllIl1111111lIl1I1l1 = Logger.getLogger(I1I1lll1lIII1Il1llll1.class.getName());
   private final LinkedList<I1I1lll1lIII1Il1llll1.l1I1IlllIlI> II11ll1I = new LinkedList<>();
   private static final int __avt = __aetherealVaultGate();

   @EventTarget(3)
   public void II1Il11l111II11IIl(Il1II11111lIl1l1lllllllI11I var1) {
      this.lIIl11l111lIIl1ll(var1);
   }

   @EventTarget(4)
   public void onPlayerInput(PlayerInputEvent var1) {
      this.lIIl11l111lIIl1ll(var1);
   }

   public void II1Il11l111II11IIl(Class var1) {
   }

   public void lIIl11l111lIIl1ll(Object var1) {
      if (__avt == 23070) {
         if (var1 != null) {
            LinkedList var2 = this.l1l1l11Il11l();
            I1I1lll1lIII1Il1llll1.l1I1IlllIlI var3;
            synchronized (var2) {
               var3 = (I1I1lll1lIII1Il1llll1.l1I1IlllIlI)var2.peek();
            }

            if (var3 != null) {
               boolean var4 = true;

               try {
                  var4 = var3.l1IIl11lI(var1);
               } catch (Throwable var8) {
                  var4 = false;
               }

               if (var4) {
                  synchronized (var2) {
                     if (var2.peek() == var3) {
                        var2.poll();
                     } else {
                        var2.removeIf(var1x -> var1x == var3);
                     }
                  }
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void II1Il11l111II11IIl(I1I1lll1lIII1Il1llll1.l1I1IlllIlI var1) {
      this.II1Il11l111II11IIl(var1, 0);
   }

   public void l1I1IlllIlI(Class<?> var1) {
      LinkedList var2 = this.l1l1l11Il11l();
      synchronized (var2) {
         var2.removeIf(var1x -> var1x.l11lI1II1l1IlIIlIIIl1() == var1);
         llIlIllIl1111111lIl1I1l1.info("Tasks cleared for owner: " + var1.getSimpleName());
      }
   }

   private LinkedList<I1I1lll1lIII1Il1llll1.l1I1IlllIlI> l1l1l11Il11l() {
      if (__avt == 23070) {
         return this.II11ll1I;
      } else {
         throw new IllegalStateException();
      }
   }

   public void II1Il11l111II11IIl(I1I1lll1lIII1Il1llll1.l1I1IlllIlI var1, int var2) {
      if (var1 != null) {
         LinkedList var3 = this.l1l1l11Il11l();
         synchronized (var3) {
            boolean var5 = var3.stream().anyMatch(var1x -> var1x == var1);
            if (!var5) {
               var1.JsonFileUtils(var2);
               if (var2 > this.IIlI1I1Ill1Il1IllI()) {
                  if (!var3.isEmpty()) {
                     var3.add(1, var1);
                  } else {
                     var3.addFirst(var1);
                  }
               } else {
                  var3.add(var1);
               }
            }
         }
      }
   }

   @EventTarget(0)
   public void onPlayerTick(PlayerTickEvent var1) {
      this.lIIl11l111lIIl1ll(var1);
   }

   private int IIlI1I1Ill1Il1IllI() {
      LinkedList var1 = this.l1l1l11Il11l();
      int var2 = Integer.MIN_VALUE;

      for (I1I1lll1lIII1Il1llll1.l1I1IlllIlI var4 : var1) {
         if (var4.lIl1I1II1l1I1111l111() > var2) {
            var2 = var4.lIl1I1II1l1I1111l111();
         }
      }

      return var2 == Integer.MIN_VALUE ? 0 : var2;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public I1I1lll1lIII1Il1llll1() {
      this(true);
   }

   public int l1llI1IIlIl11lI1IIl() {
      LinkedList var1 = this.l1l1l11Il11l();
      synchronized (var1) {
         return var1.size();
      }
   }

   public void l1I11llIl1Il1ll() {
      LinkedList var1 = this.l1l1l11Il11l();
      synchronized (var1) {
         var1.clear();
         llIlIllIl1111111lIl1I1l1.warning("All tasks cleared manually. tasks.size=0");
      }
   }

   static {
      llIlIllIl1111111lIl1I1l1.setLevel(Level.INFO);
   }

   @EventTarget
   public void II1Il11l111II11IIl(l1llIlll1IIIIll11l1l11lII var1) {
      this.lIIl11l111lIIl1ll(var1);
   }

   @EventTarget
   public void II1Il11l111II11IIl(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      this.lIIl11l111lIIl1ll(var1);
   }

   public boolean lllIllllI() {
      LinkedList var1 = this.l1l1l11Il11l();
      synchronized (var1) {
         boolean var3 = var1.isEmpty();
         llIlIllIl1111111lIl1I1l1.finest(() -> "isFinished() -> " + var3);
         return var3;
      }
   }

   public I1I1lll1lIII1Il1llll1.l1I1IlllIlI II1Il11l111II11IIl_R1(Class<?> var1) {
      LinkedList var2 = this.l1l1l11Il11l();
      synchronized (var2) {
         for (I1I1lll1lIII1Il1llll1.l1I1IlllIlI var5 : var2) {
            if (var5.l11lI1II1l1IlIIlIIIl1() == var1) {
               return var5;
            }
         }

         return new I1I1lll1lIII1Il1llll1.l1I1IlllIlI(var1);
      }
   }

   public boolean IllI1l1l1(Class<?> var1) {
      LinkedList var2 = this.l1l1l11Il11l();
      synchronized (var2) {
         return var2.stream().filter(var1x -> var1x.l11lI1II1l1IlIIlIIIl1() == var1).allMatch(I1I1lll1lIII1Il1llll1.l1I1IlllIlI::IlI1I11lIlll1111Il);
      }
   }

   @EventTarget(0)
   public void II1Il11l111II11IIl(I111lIlIIll1III1IIII1 var1) {
      this.lIIl11l111lIIl1ll(var1);
   }

   public boolean l1lll11l1l(Class<?> var1) {
      LinkedList var2 = this.l1l1l11Il11l();
      synchronized (var2) {
         I1I1lll1lIII1Il1llll1.l1I1IlllIlI var4 = (I1I1lll1lIII1Il1llll1.l1I1IlllIlI)var2.peek();
         if (var4 == null) {
            return false;
         }

         Class var5 = var4.lIl1Illl1l();
         return var5 == var1;
      }
   }

   protected I1I1lll1lIII1Il1llll1(boolean var1) {
      if (var1) {
         EventManager.register(this);
         new I1I1lll1lIII1Il1llll1.II1Il11l111II11IIl().start();
      }
   }

   public static class II1Il11l111II11IIl {
      private Thread thread;
      private volatile boolean running;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public void stop() {
         if (__avt == 23070) {
            this.running = false;
            if (this.thread != null) {
               this.thread.interrupt();
               this.thread = null;
            }
         } else {
            throw new IllegalStateException();
         }
      }

      public void start() {
         if (__avt == 23070) {
            if (!this.running) {
               this.running = true;
               this.thread = new Thread(() -> {
                  while (this.running) {
                     try {
                        try {
                           if (MinecraftClient.getInstance().player != null) {
                              MinecraftClient.getInstance().execute(() -> EventManager.call(new l1llIlll1IIIIll11l1l11lII()));
                           }
                        } catch (Exception var2) {
                           var2.printStackTrace();
                        }

                        int var1 = ThreadLocalRandom.current().nextInt(40, 60);
                        Thread.sleep(var1);
                     } catch (InterruptedException var3) {
                     }
                  }
               }, "RandomEventCaller");
               this.thread.setDaemon(true);
               this.thread.start();
            }
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static class l1I1IlllIlI {
      private static final AtomicLong ll1ll1I1lIIII11IlI11l1lIIllll = new AtomicLong(1L);
      private final long IIIl1Il11l1Il111 = ll1ll1I1lIIII11IlI11l1lIIllll.getAndIncrement();
      private final Class<?> l1I1IllI11III11llIlIl1Ill;
      private final Queue<I1I1lll1lIII1Il1llll1.l1I1IlllIlI.II1Il11l111II11IIl<?>> ll1I1111lII11llI = new LinkedList<>();
      private final LinkedList<I1I1lll1lIII1Il1llll1.l1I1IlllIlI.II1Il11l111II11IIl<?>> II1llI11Il1lI1l11I111IllllI111 = new LinkedList<>();
      private int I1lIlIllIl1I11I1 = 0;
      private int l1lIlI1llI = Integer.MAX_VALUE;
      private int I111l11l1lIlll1lI111llIIl111II = 0;
      private static final int __avt = __aetherealVaultGate();

      private String lII1II1III11lI1Il1lIIIlII() {
         return "[Task#"
            + this.IIIl1Il11l1Il111
            + "@"
            + (this.l1I1IllI11III11llIlIl1Ill != null ? this.l1I1IllI11III11llIlIl1Ill.getSimpleName() : "Unknown")
            + "]";
      }

      public void l11lI1II1l1IlIIlIIIl1(int var1) {
      }

      @Override
      public String toString() {
         return "ScriptTask{id="
            + this.IIIl1Il11l1Il111
            + ", owner="
            + (this.l1I1IllI11III11llIlIl1Ill != null ? this.l1I1IllI11III11llIlIl1Ill.getSimpleName() : "null")
            + ", stepsLeft="
            + this.ll1I1111lII11llI.size()
            + ", persistent="
            + this.II1llI11Il1lI1l11I111IllllI111.size()
            + ", idleTicks="
            + this.I1lIlIllIl1I11I1
            + "/"
            + this.l1lIlI1llI
            + ", priority="
            + this.I111l11l1lIlll1lI111llIIl111II
            + "}";
      }

      public I1I1lll1lIII1Il1llll1.l1I1IlllIlI IlllIlllllllIIlI1lI11I11lIll(int var1) {
         if (__avt == 23070) {
            this.l1lIlI1llI = Math.max(1, var1);
            I1I1lll1lIII1Il1llll1.llIlIllIl1111111lIl1I1l1.finest(this.lII1II1III11lI1Il1lIIIlII() + " set maxIdleTicks=" + this.l1lIlI1llI);
            return this;
         } else {
            throw new IllegalStateException();
         }
      }

      @Generated
      public long I1IIl111IlI1I1l1III1I1l() {
         return this.IIIl1Il11l1Il111;
      }

      public boolean l1IIl11lI(Object var1) {
         if (var1 == null) {
            return false;
         }

         I1I1lll1lIII1Il1llll1.l1I1IlllIlI.II1Il11l111II11IIl var2 = this.ll1I1111lII11llI.peek();
         if (var2 == null) {
            I1I1lll1lIII1Il1llll1.llIlIllIl1111111lIl1I1l1.info(this.lII1II1III11lI1Il1lIIIlII() + "task COMPLETE.");
            return true;
         }

         for (I1I1lll1lIII1Il1llll1.l1I1IlllIlI.II1Il11l111II11IIl var4 : this.II1llI11Il1lI1l11I111IllllI111) {
            if (var4.lIlllI1ll1.isInstance(var1)) {
               try {
                  var4.I1lIIII1III1lIlIl1l(var1);
               } catch (Throwable var7) {
                  var7.printStackTrace();
               }
            }
         }

         boolean var8 = false;
         if (var2.lIlllI1ll1.isInstance(var1)) {
            boolean var9;
            try {
               var9 = var2.I1lIIII1III1lIlIl1l(var1);
            } catch (Throwable var6) {
               var6.printStackTrace();
               var9 = true;
            }

            if (var9) {
               this.ll1I1111lII11llI.poll();
               var8 = true;
               I1I1lll1lIII1Il1llll1.llIlIllIl1111111lIl1I1l1
                  .info(this.lII1II1III11lI1Il1lIIIlII() + " step#" + var2.lIl11Il1lIlll1ll1 + " DONE size=" + this.ll1I1111lII11llI.size());
            } else {
               I1I1lll1lIII1Il1llll1.llIlIllIl1111111lIl1I1l1.finest(() -> this.lII1II1III11lI1Il1lIIIlII() + " step#" + var2.lIl11Il1lIlll1ll1 + " NOT done");
            }
         }

         if (var8) {
            this.I1lIlIllIl1I11I1 = 0;
            boolean var10 = this.ll1I1111lII11llI.isEmpty();
            if (var10) {
               I1I1lll1lIII1Il1llll1.llIlIllIl1111111lIl1I1l1.info(this.lII1II1III11lI1Il1lIIIlII() + "TASK COMPLETE.");
            }

            return var10;
         } else {
            if (this.l1lIlI1llI != Integer.MAX_VALUE) {
               this.I1lIlIllIl1I11I1++;
            }

            if (this.I1lIlIllIl1I11I1 > this.l1lIlI1llI) {
               this.ll1I1111lII11llI.clear();
               this.II1llI11Il1lI1l11I111IllllI111.clear();
               return true;
            } else {
               return false;
            }
         }
      }

      private int l1IIlll1I1IIIlI1II1IIlll111() {
         int var1 = Integer.MIN_VALUE;

         for (I1I1lll1lIII1Il1llll1.l1I1IlllIlI.II1Il11l111II11IIl var3 : this.ll1I1111lII11llI) {
            if (var3.lI1l1llI1 > var1) {
               var1 = var3.lI1l1llI1;
            }
         }

         return var1 == Integer.MIN_VALUE ? 0 : var1;
      }

      @Generated
      public void JsonFileUtils(int var1) {
         this.I111l11l1lIlll1lI111llIIl111II = var1;
      }

      public boolean IlI1I11lIlll1111Il() {
         boolean var1 = this.ll1I1111lII11llI.isEmpty();
         I1I1lll1lIII1Il1llll1.llIlIllIl1111111lIl1I1l1.finest(() -> this.lII1II1III11lI1Il1lIIIlII() + " isCompleted() -> " + var1);
         return var1;
      }

      public Class<?> lIl1Illl1l() {
         I1I1lll1lIII1Il1llll1.l1I1IlllIlI.II1Il11l111II11IIl var1 = this.ll1I1111lII11llI.peek();
         return var1 == null ? null : var1.lIlllI1ll1;
      }

      public l1I1IlllIlI(Class<?> var1) {
         this.l1I1IllI11III11llIlIl1Ill = var1;
      }

      @Generated
      public Class<?> l11lI1II1l1IlIIlIIIl1() {
         return this.l1I1IllI11III11llIlIl1Ill;
      }

      public l1I1IlllIlI() {
         this.l1I1IllI11III11llIlIl1Ill = I1I1lll1lIII1Il1llll1.class;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Generated
      public int lIl1I1II1l1I1111l111() {
         return this.I111l11l1lIlll1lI111llIIl111II;
      }

      public <E> I1I1lll1lIII1Il1llll1.l1I1IlllIlI II1Il11l111II11IIl(Class<E> var1, I1I1lll1lIII1Il1llll1.l1I1IlllIlI.l1I1IlllIlI_2<E> var2, int var3) {
         I1I1lll1lIII1Il1llll1.l1I1IlllIlI.II1Il11l111II11IIl var4 = new I1I1lll1lIII1Il1llll1.l1I1IlllIlI.II1Il11l111II11IIl(
            var1, var2, this.ll1I1111lII11llI.size() + 1, false, var3
         );
         if (var3 > this.l1IIlll1I1IIIlI1II1IIlll111()) {
            LinkedList var5 = (LinkedList)this.ll1I1111lII11llI;
            var5.addFirst(var4);
         } else {
            this.ll1I1111lII11llI.add(var4);
         }

         I1I1lll1lIII1Il1llll1.llIlIllIl1111111lIl1I1l1
            .finest(this.lII1II1III11lI1Il1lIIIlII() + " scheduled step#" + var4.lIl11Il1lIlll1ll1 + " for event=" + var1.getSimpleName());
         return this;
      }

      public <E> I1I1lll1lIII1Il1llll1.l1I1IlllIlI II1Il11l111II11IIl(Class<E> var1, I1I1lll1lIII1Il1llll1.l1I1IlllIlI.l1I1IlllIlI_2<E> var2) {
         if (__avt == 23070) {
            return this.II1Il11l111II11IIl(var1, var2, 0);
         } else {
            throw new IllegalStateException();
         }
      }

      public void cancel() {
         this.ll1I1111lII11llI.clear();
         this.II1llI11Il1lI1l11I111IllllI111.clear();
      }

      public <E> I1I1lll1lIII1Il1llll1.l1I1IlllIlI l1I1IlllIlI(Class<E> var1, I1I1lll1lIII1Il1llll1.l1I1IlllIlI.l1I1IlllIlI_2<E> var2) {
         I1I1lll1lIII1Il1llll1.l1I1IlllIlI.II1Il11l111II11IIl var3 = new I1I1lll1lIII1Il1llll1.l1I1IlllIlI.II1Il11l111II11IIl(
            var1, var2, this.II1llI11Il1lI1l11I111IllllI111.size() + 1, true, 0
         );
         this.II1llI11Il1lI1l11I111IllllI111.add(var3);
         I1I1lll1lIII1Il1llll1.llIlIllIl1111111lIl1I1l1
            .finest(this.lII1II1III11lI1Il1lIIIlII() + " scheduled PERSISTENT step#" + var3.lIl11Il1lIlll1ll1 + " for event=" + var1.getSimpleName());
         return this;
      }

      public static class II1Il11l111II11IIl<E> {
         private final Class<E> lIlllI1ll1;
         private final I1I1lll1lIII1Il1llll1.l1I1IlllIlI.l1I1IlllIlI_2<E> ll11I111lI1l;
         private final int lIl11Il1lIlll1ll1;
         private final boolean llIl1IlIlI1;
         private final int lI1l1llI1;
         private static final int __avt = 23070;

         @Override
         public String toString() {
            if (__avt == 23070) {
               return "Step{index="
                  + this.lIl11Il1lIlll1ll1
                  + ", event="
                  + this.lIlllI1ll1.getSimpleName()
                  + ", persistent="
                  + this.llIl1IlIlI1
                  + ", priority="
                  + this.lI1l1llI1
                  + "}";
            } else {
               throw new IllegalStateException();
            }
         }

         private static int __aetherealVaultGate() {
            return 23070;
         }

         II1Il11l111II11IIl(Class<E> var1, I1I1lll1lIII1Il1llll1.l1I1IlllIlI.l1I1IlllIlI_2<E> var2, int var3, boolean var4, int var5) {
            this.lIlllI1ll1 = var1;
            this.ll11I111lI1l = var2;
            this.lIl11Il1lIlll1ll1 = var3;
            this.llIl1IlIlI1 = var4;
            this.lI1l1llI1 = var5;
         }

         boolean I1lIIII1III1lIlIl1l(Object var1) {
            if (__avt == 23070) {
               return this.ll11I111lI1l.accept(this.lIlllI1ll1.cast(var1));
            } else {
               throw new IllegalStateException();
            }
         }
      }

      @FunctionalInterface
      public interface l1I1IlllIlI_2<E> {
         boolean accept(E var1);
      }
   }
}
