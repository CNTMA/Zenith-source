package org.zenith;

import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.concurrent.locks.LockSupport;
import org.lwjgl.openal.AL;
import org.lwjgl.openal.AL10;
import org.lwjgl.openal.ALC;
import org.lwjgl.openal.ALC10;
import org.lwjgl.openal.ALCCapabilities;
import org.lwjgl.openal.EXTThreadLocalContext;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class I1l11111lII11I1ll11lIlII implements Runnable {
   private static final Logger l1I11IlI11I1IIIlI1III = LoggerFactory.getLogger("Zenith/Voice");
   private static final int Il1lllllIIII11l = 2;
   private static final int l111IllIl1l1II1111lII1II111I = 100;
   private static final int l1111l1IllIl1 = 6;
   private static final long lI111111I111llIl1l11II11l = 3000L;
   private static final long I11l11lIIII1Il1Illl = 3000L;
   private static final long ll111ll1l11ll1lIl111 = 30000L;
   private final II1lIIllI1l1IIlIIII IIIl1l111;
   private final Thread I1lllI1lIl;
   private volatile boolean running = true;
   private volatile boolean l11l1IIlllll111;
   private long I1111l11ll1I11IIII1ll;
   private long II1I1l11l1l1ll1I1IIll11;
   private ShortBuffer IIIIl1I1l1I11I1l11II11ll1l1;
   private long Illl1I111lI1I111I111IllI1ll;
   private String lI1l1lII11lIIllI1Il1Il1Il;
   private boolean IIll1III11Il;
   private static final int __avt = __aetherealVaultGate();

   void l11l1I1ll1I11l1ll1l11lI1l1l() {
      this.l11l1IIlllll111 = true;
   }

   private void lllIl1lIl111() {
      long var1 = System.currentTimeMillis();
      II1lIIllI1l1IIlIIII.II1Il11l111II11IIl var3 = this.IIIl1l111.ll1I1Ill1I();
      if (this.II1I1l11l1l1ll1I1IIll11 != 0L
         && (this.l11l1IIlllll111 || !var3.lIIll1lI1Il11lllIll().equals(this.lI1l1lII11lIIllI1Il1Il1Il) || var3.l1lII1lI11IlI1I1lIl1lII() != this.IIll1III11Il)
         )
       {
         this.l11l1IIlllll111 = false;
         this.close();
      }

      if (this.II1I1l11l1l1ll1I1IIll11 != 0L
         || var1 >= this.Illl1I111lI1I111I111IllI1ll && this.I1lIIII1III1lIlIl1l(var3.lIIll1lI1Il11lllIll(), var3.l1lII1lI11IlI1I1lIl1lII())) {
         if (ALC10.alcGetInteger(this.I1111l11ll1I11IIII1ll, 787) == 0) {
            l1I11IlI11I1IIIlI1III.info("Голос: устройство вывода отключено");
            this.IIIl1l111.I11lI1lI1llI1ll1Il11111("устройство вывода отключено");
            this.close();
            this.Illl1I111lI1I111I111IllI1ll = var1 + 3000L;
         } else {
            for (III1II11I111 var5 : this.IIIl1l111.l1II111l111l11llIlll()) {
               this.II1Il11l111II11IIl(var5, var1);
            }

            this.IIIl1l111.l1I1IlllIlI(var1, 30000L);
            LockSupport.parkNanos(2000000L);
         }
      } else {
         this.IIIl1l111.llI1lIII(var1);
         LockSupport.parkNanos(20000000L);
      }
   }

   void start() {
      if (__avt == 23070) {
         this.I1lllI1lIl.start();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void run() {
      try {
         while (this.running) {
            this.lllIl1lIl111();
         }
      } catch (Throwable var5) {
         l1I11IlI11I1IIIlI1III.error("Голос: поток вывода упал", var5);
         this.IIIl1l111.I11lI1lI1llI1ll1Il11111("сбой вывода: " + var5);
      } finally {
         this.close();
      }
   }

   private boolean l1I1IlllIlI(III1II11I111 var1) {
      AL10.alGetError();
      int var2 = AL10.alGenSources();
      if (AL10.alGetError() == 0 && var2 != 0) {
         int[] var3 = new int[6];
         AL10.alGenBuffers(var3);
         if (AL10.alGetError() != 0) {
            AL10.alDeleteSources(var2);
            return false;
         }

         AL10.alSourcei(var2, 514, 1);
         AL10.alSourcef(var2, 4129, 0.0F);
         AL10.alSourcef(var2, 4110, 4.0F);
         AL10.alSourcef(var2, 4106, 0.0F);
         var1.IIlIlI11llll1l1IlIl = var2;
         var1.l1l1lIIIIIIll1lllI11I1l1I = var3;
         var1.I1l111111llI1IlI111ll1l1Ill.clear();

         for (int var7 : var3) {
            var1.I1l111111llI1IlI111ll1l1Ill.addLast(var7);
         }

         return true;
      } else {
         return false;
      }
   }

   void stop() {
      if (__avt == 23070) {
         this.running = false;
         LockSupport.unpark(this.I1lllI1lIl);

         try {
            this.I1lllI1lIl.join(2000L);
         } catch (InterruptedException var2) {
            Thread.currentThread().interrupt();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void close() {
      if (this.II1I1l11l1l1ll1I1IIll11 != 0L) {
         for (III1II11I111 var2 : this.IIIl1l111.l1II111l111l11llIlll()) {
            this.IllI1l1l1(var2);
         }

         EXTThreadLocalContext.alcSetThreadContext(0L);
         AL.setCurrentThread(null);
         ALC10.alcDestroyContext(this.II1I1l11l1l1ll1I1IIll11);
         this.II1I1l11l1l1ll1I1IIll11 = 0L;
      }

      if (this.I1111l11ll1I11IIII1ll != 0L) {
         ALC10.alcCloseDevice(this.I1111l11ll1I11IIII1ll);
         this.I1111l11ll1I11IIII1ll = 0L;
      }

      this.IIIl1l111.II1lIIllI1l1IIlIIII("");
      if (this.IIIIl1I1l1I11I1l11II11ll1l1 != null) {
         MemoryUtil.memFree(this.IIIIl1I1l1I11I1l11II11ll1l1);
         this.IIIIl1I1l1I11I1l11II11ll1l1 = null;
      }

      this.lI1l1lII11lIIllI1Il1Il1Il = null;
   }

   private void IllI1l1l1(III1II11I111 var1) {
      if (var1.IIlIlI11llll1l1IlIl != 0) {
         AL10.alSourceStop(var1.IIlIlI11llll1l1IlIl);
         AL10.alSourcei(var1.IIlIlI11llll1l1IlIl, 4105, 0);
         AL10.alDeleteSources(var1.IIlIlI11llll1l1IlIl);
         AL10.alDeleteBuffers(var1.l1l1lIIIIIIll1lllI11I1l1I);
         var1.IIlIlI11llll1l1IlIl = 0;
         var1.l1l1lIIIIIIll1lllI11I1l1I = new int[0];
         var1.I1l111111llI1IlI111ll1l1Ill.clear();
      }
   }

   private boolean I1lIIII1III1lIlIl1l(String var1, boolean var2) {
      long var3 = ALC10.alcOpenDevice(var1.isEmpty() ? null : var1);
      if (var3 == 0L && !var1.isEmpty()) {
         l1I11IlI11I1IIIlI1III.info("Голос: вывод «{}» недоступен, беру системный", var1);
         var3 = ALC10.alcOpenDevice((CharSequence)null);
      }

      if (var3 == 0L) {
         this.IIIl1l111.I11lI1lI1llI1ll1Il11111("устройство вывода не открывается");
         this.Illl1I111lI1I111I111IllI1ll = System.currentTimeMillis() + 3000L;
         return false;
      }

      ALCCapabilities var5 = ALC.createCapabilities(var3);
      if (!var5.ALC_EXT_thread_local_context) {
         ALC10.alcCloseDevice(var3);
         this.IIIl1l111.I11lI1lI1llI1ll1Il11111("OpenAL без thread-local контекста");
         this.Illl1I111lI1I111I111IllI1ll = Long.MAX_VALUE;
         return false;
      }

      MemoryStack var8 = MemoryStack.stackPush();

      long var6;
      try {
         IntBuffer var9 = var8.mallocInt(7);
         var9.put(4103).put(48000);
         var9.put(4104).put(100);
         if (var5.ALC_SOFT_HRTF) {
            var9.put(6546).put(var2 ? 1 : 0);
         }

         var9.put(0).flip();
         var6 = ALC10.alcCreateContext(var3, var9);
      } catch (Throwable var12) {
         if (var8 != null) {
            try {
               var8.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (var8 != null) {
         var8.close();
      }

      if (var6 != 0L && EXTThreadLocalContext.alcSetThreadContext(var6)) {
         AL.setCurrentThread(AL.createCapabilities(var5));
         AL10.alDistanceModel(0);
         AL10.alListenerf(4106, 1.0F);
         this.I1111l11ll1I11IIII1ll = var3;
         this.II1I1l11l1l1ll1I1IIll11 = var6;
         this.lI1l1lII11lIIllI1Il1Il1Il = var1;
         this.IIll1III11Il = var2;
         this.IIIIl1I1l1I11I1l11II11ll1l1 = MemoryUtil.memAllocShort(960);
         this.IIIl1l111.I11lI1lI1llI1ll1Il11111("");
         String var13 = var5.ALC_ENUMERATE_ALL_EXT
            ? ALC10.alcGetString(this.I1111l11ll1I11IIII1ll, 4115)
            : ALC10.alcGetString(this.I1111l11ll1I11IIII1ll, 4101);
         this.IIIl1l111.II1lIIllI1l1IIlIIII(var13);
         l1I11IlI11I1IIIlI1III.info("Голос: вывод открыт — {}{}", var13, var5.ALC_SOFT_HRTF && var2 ? " (HRTF)" : "");
         return true;
      }

      if (var6 != 0L) {
         ALC10.alcDestroyContext(var6);
      }

      ALC10.alcCloseDevice(var3);
      this.IIIl1l111.I11lI1lI1llI1ll1Il11111("контекст OpenAL не создан");
      this.Illl1I111lI1I111I111IllI1ll = System.currentTimeMillis() + 3000L;
      return false;
   }

   private void II1Il11l111II11IIl(III1II11I111 var1, long var2) {
      if (var1.IIlIlI11llll1l1IlIl != 0 || var1.IlIlII1ll1lII1I.active() && this.l1I1IlllIlI(var1)) {
         int var4 = var1.IIlIlI11llll1l1IlIl;
         int var5 = AL10.alGetSourcei(var4, 4118);

         while (var5-- > 0) {
            var1.I1l111111llI1IlI111ll1l1Ill.addLast(AL10.alSourceUnqueueBuffers(var4));
         }

         int var6 = AL10.alGetSourcei(var4, 4117);
         II1lIIllI1l1IIlIIII.l1I1IlllIlI var7 = this.IIIl1l111.II1Il11l111II11IIl(var1);
         int var8 = 0;

         while (var6 < 2 && !var1.I1l111111llI1IlI111ll1l1Ill.isEmpty() && var8++ < 6) {
            l111l1Illl1III111.II1Il11l111II11IIl var9 = var1.IlIlII1ll1lII1I.lll11lIl1IlllI11lIlI1IlIlIIIIl(var2);
            if (var9.IlI1ll111l() == l111l1Illl1III111.l1I1IlllIlI.I1Il11I11ll) {
               break;
            }

            if (var9.IlI1ll111l() == l111l1Illl1III111.l1I1IlllIlI.llIlII1lllI11II1I) {
               var1.IIl1l11l1lI11l11IIl1l11II();
               break;
            }

            int var10 = var1.II1Il11l111II11IIl(var9);
            if (var10 > 0) {
               float var11 = IllIllIlIIIIl1.II1Il11l111II11IIl(var1.l11lI11Il, var10);
               var1.lll111Il1IIIl = var11;
               if (var9.IlI1ll111l() != l111l1Illl1III111.l1I1IlllIlI.I1IlIl1ll && var11 > -55.0F) {
                  var1.I11l11IlIIl11lIIII = var2;
               }

               var1.l1lll11l1l(var10, var7.l1I111lII1I1());
               int var12 = var1.I1l111111llI1IlI111ll1l1Ill.pollFirst();
               this.IIIIl1I1l1I11I1l11II11ll1l1.clear();
               this.IIIIl1I1l1I11I1l11II11ll1l1.put(var1.l11lI11Il, 0, var10).flip();
               AL10.alBufferData(var12, 4353, this.IIIIl1I1l1I11I1l11II11ll1l1, 48000);
               AL10.alSourceQueueBuffers(var4, var12);
               var6++;
            }
         }

         AL10.alSource3f(var4, 4100, var7.WeatherRenderer(), var7.WeatherPresets(), var7.lIl111lll1llIlI());
         AL10.alSourcef(var4, 4106, var7.Ill1ll1lII1ll1lll());
         int var13 = AL10.alGetSourcei(var4, 4112);
         if (var6 > 0 && var13 != 4114) {
            AL10.alSourcePlay(var4);
         }

         if (var6 == 0 && !var1.IlIlII1ll1lII1I.active() && var2 - var1.lI1lll1IllI > 3000L) {
            this.IllI1l1l1(var1);
         }
      }
   }

   I1l11111lII11I1ll11lIlII(II1lIIllI1l1IIlIIII var1) {
      this.IIIl1l111 = var1;
      this.I1lllI1lIl = new Thread(this, "Zenith Voice Playback");
      this.I1lllI1lIl.setDaemon(true);
      this.I1lllI1lIl.setPriority(7);
   }
}
