package org.zenith;

import io.github.jaredmdobson.concentus.OpusApplication;
import io.github.jaredmdobson.concentus.OpusEncoder;
import io.github.jaredmdobson.concentus.OpusException;
import io.github.jaredmdobson.concentus.OpusSignal;
import java.util.concurrent.locks.LockSupport;
import org.lwjgl.openal.ALC10;
import org.lwjgl.openal.ALC11;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class VoiceManager implements Runnable {
   private static final Logger I1I111l1l1lIll11l11l = LoggerFactory.getLogger("Zenith/Voice");
   private static final int I1lII111lI11I = 24000;
   private static final long Il1lIIIIl1I1III1IlIIIl11lIll = 3000L;
   private static final long IIlIII1I = 300L;
   private static final int Il11I1lIII = 3;
   private static final int l1IIII1l1Il1II1llI11II1I = 20;
   private static final int ll1l1Il1llII = 2;
   private final II1lIIllI1l1IIlIIII IlIllIIl1II1IlllI1l1;
   private volatile boolean running = true;
   private final Thread ll1lllII1lIII;
   private long I1111l11ll1I11IIII1ll;
   private String lI1l1lII11lIIllI1Il1Il1Il;
   private boolean I1llI111lI11Ill1I;
   private long Illl1I111lI1I111I111IllI1ll;
   private final IllIllIlIIIIl1 lIII1II1ll1IlII1ll1l1ll1Il = new IllIllIlIIIIl1();
   private final I11llllII1IIlI1Il1 IIl111lI1II1 = new I11llllII1IIlI1Il1();
   private OpusEncoder IlIII1IIl1111Illl1IlIlIIllI11;
   private int lI1l1111l111Illl11I1l1lIl;
   private final short[] l1l1l11lllIII1I11111lI1 = new short[960];
   private final byte[] l1ll1I111l1l11ll = new byte[1275];
   private final short[][] ll1ll1lII11lII1IIIll1II = new short[2][960];
   private int l11lII1lIl1l1I1llIII;
   private int I1lII1ll1;
   private int IIl111I1I11Il;
   private boolean Illl1ll11lI1I;
   private int l1II111Ill11l11IIIIlIllIIlI;
   private int lIl1llIlII1I11ll1;
   private int lI111llll11;
   private static final int __avt = __aetherealVaultGate();

   void start() {
      if (__avt == 23070) {
         this.ll1lllII1lIII.start();
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(II1lIIllI1l1IIlIIII.II1Il11l111II11IIl var1) {
      for (int var2 = 0; var2 < this.l11lII1lIl1l1I1llIII; var2++) {
         int var3 = (this.I1lII1ll1 - this.l11lII1lIl1l1I1llIII + var2 + 2) % 2;
         this.II1Il11l111II11IIl(this.ll1ll1lII11lII1IIIll1II[var3], var1, 0);
      }

      this.l11lII1lIl1l1I1llIII = 0;
   }

   private void II1Il11l111II11IIl(short[] var1, II1lIIllI1l1IIlIIII.II1Il11l111II11IIl var2, int var3) {
      int var4 = this.l1I1IlllIlI(var1);
      if (var4 > 0) {
         int var5 = this.l1II111Ill11l11IIIIlIllIIlI | var3;
         this.IlIllIIl1II1IlllI1l1.IllI1l1l1(var5, var2.AgentRotationConfig(), this.IIl111I1I11Il, this.l1ll1I111l1l11ll, var4);
         this.IIl111I1I11Il = this.IIl111I1I11Il + 1 & 65535;
      }
   }

   private boolean l111l1Illl1III111() {
      return false;
   }

   private void II1Il11l111II11IIl(short[] var1, II1lIIllI1l1IIlIIII.II1Il11l111II11IIl var2) {
      boolean var3 = var2.I11llIlIIl111() && var2.IIII1II1I1l11I() && this.IIl111lI1II1.l1I1IlllIlI(var1, var1.length);
      float var4 = this.lIII1II1ll1IlII1ll1l1ll1Il.II1Il11l111II11IIl(var1, var2.l1lI1l1IIIIlI11lllllll11I1l(), var2.I11llIlIIl111() && !var3);
      this.IlIllIIl1II1IlllI1l1.lllI1IIllI1II1(var4);
      this.IlI11II1l1Ill1lllIl1(var2.llIIlII1l());
      if (this.IlIII1IIl1111Illl1IlIlIIllI11 != null) {
         if (this.IlIllIIl1II1IlllI1l1.I1II1IIIl1lll1l()) {
            this.l11lllIII11l1l1I11II11();
            int var11 = this.l1I1IlllIlI(var1);
            if (var11 > 0) {
               this.IlIllIIl1II1IlllI1l1.II1Il11l111II11IIl(this.IIl111I1I11Il, this.l1ll1I111l1l11ll, var11);
               this.IIl111I1I11Il = this.IIl111I1I11Il + 1 & 65535;
            }

            this.IlIllIIl1II1IlllI1l1.CloudManager(false);
         } else {
            boolean var5 = this.IlIllIIl1II1IlllI1l1.I1I111llI11lIIl11Il1l();
            int var6 = this.IlIllIIl1II1IlllI1l1.l1l1l11lllII1l1IlII1ll();
            boolean var7 = var6 != 0;
            boolean var8;
            if (var2.IIII1Il1lIllIII11()) {
               if (var5 || var7) {
                  this.lIl1llIlII1I11ll1 = 3;
               }

               var8 = this.lIl1llIlII1I11ll1 > 0;
               if (this.lIl1llIlII1I11ll1 > 0 && !var5 && !var7) {
                  this.lIl1llIlII1I11ll1--;
               }
            } else {
               if (var7 || var4 > var2.II11IlllI1111Ill11II()) {
                  this.lI111llll11 = 20;
               }

               var8 = this.lI111llll11 > 0;
               if (this.lI111llll11 > 0) {
                  this.lI111llll11--;
               }
            }

            int var9 = var2.llIIIIIlIll11IlI1lIll11II() & 29;
            int var10 = var7 ? var6 : (this.Illl1ll11lI1I && this.l1II111Ill11l11IIIIlIllIIlI != var9 && !var5 ? this.l1II111Ill11l11IIIIlIllIIlI : var9);
            if (!this.IlIllIIl1II1IlllI1l1.IlIIlI1l1IlII1lI1l()) {
               var8 = false;
            }

            if (var8 && this.Illl1ll11lI1I && var10 != this.l1II111Ill11l11IIIIlIllIIlI) {
               this.l11lllIII11l1l1I11II11();
            }

            if (var8 && !this.Illl1ll11lI1I) {
               this.Illl1ll11lI1I = true;
               this.l1II111Ill11l11IIIIlIllIIlI = var10;
               this.IlIII1IIl1111Illl1IlIlIIllI11.resetState();
               if (!var2.IIII1Il1lIllIII11()) {
                  this.II1Il11l111II11IIl(var2);
               }
            }

            if (var8) {
               this.II1Il11l111II11IIl(var1, var2, 0);
            } else {
               this.l11lllIII11l1l1I11II11();
            }

            this.II1Il11l111II11IIl(var1);
            this.IlIllIIl1II1IlllI1l1.CloudManager(this.Illl1ll11lI1I);
         }
      }
   }

   private boolean l111l1Illl1III111(String var1) {
      long var2 = ALC11.alcCaptureOpenDevice(var1.isEmpty() ? null : var1, 48000, 4353, 24000);
      if (var2 == 0L && !var1.isEmpty()) {
         I1I111l1l1lIll11l11l.info("Голос: микрофон «{}» недоступен, беру системный", var1);
         var2 = ALC11.alcCaptureOpenDevice((CharSequence)null, 48000, 4353, 24000);
      }

      if (var2 == 0L) {
         this.IlIllIIl1II1IlllI1l1.VoiceManager("микрофон не открывается");
         this.Illl1I111lI1I111I111IllI1ll = System.currentTimeMillis() + 3000L;
         return false;
      } else {
         this.I1111l11ll1I11IIII1ll = var2;
         this.lI1l1lII11lIIllI1Il1Il1Il = var1;
         this.I1llI111lI11Ill1I = false;
         this.IlIllIIl1II1IlllI1l1.VoiceManager("");
         String var4 = ALC10.alcGetString(this.I1111l11ll1I11IIII1ll, 784);
         this.IlIllIIl1II1IlllI1l1.IllIllIlIIIIl1(var4);
         I1I111l1l1lIll11l11l.info("Голос: микрофон открыт — {}", var4);
         return true;
      }
   }

   private void lllIl1lIl111() {
      II1lIIllI1l1IIlIIII.II1Il11l111II11IIl var1 = this.IlIllIIl1II1IlllI1l1.ll1I1Ill1I();
      long var2 = System.currentTimeMillis();
      if (!this.IlIllIIl1II1IlllI1l1.IllI1l1l1(var2, 300L)) {
         this.l11lllIII11l1l1I11II11();
         if (this.I1llI111lI11Ill1I) {
            ALC11.alcCaptureStop(this.I1111l11ll1I11IIII1ll);
            this.I1llI111lI11Ill1I = false;
         }

         this.IlIllIIl1II1IlllI1l1.lllI1IIllI1II1(-100.0F);
         LockSupport.parkNanos(10000000L);
      } else {
         String var4 = var1.IlllllIIll1l1I1I11I();
         if (this.I1111l11ll1I11IIII1ll != 0L && !var4.equals(this.lI1l1lII11lIIllI1Il1Il1Il)) {
            this.I1l1IIlllllI11l11IIl1Il();
         }

         if (this.I1111l11ll1I11IIII1ll != 0L || var2 >= this.Illl1I111lI1I111I111IllI1ll && this.l111l1Illl1III111(var4)) {
            if (!this.I1llI111lI11Ill1I) {
               ALC11.alcCaptureStart(this.I1111l11ll1I11IIII1ll);
               this.I1llI111lI11Ill1I = true;
               this.lIII1II1ll1IlII1ll1l1ll1Il.reset();
               this.IIllIl1Il11Il11lIII1IlllI();
            }

            if (ALC10.alcGetInteger(this.I1111l11ll1I11IIII1ll, 787) == 0) {
               I1I111l1l1lIll11l11l.info("Голос: микрофон отключён");
               this.IlIllIIl1II1IlllI1l1.VoiceManager("микрофон отключён");
               this.I1l1IIlllllI11l11IIl1Il();
               this.Illl1I111lI1I111I111IllI1ll = var2 + 3000L;
            } else {
               int var5 = ALC10.alcGetInteger(this.I1111l11ll1I11IIII1ll, 786);
               if (var5 < 960) {
                  LockSupport.parkNanos(2000000L);
               } else {
                  ALC11.alcCaptureSamples(this.I1111l11ll1I11IIII1ll, this.l1l1l11lllIII1I11111lI1, 960);
                  this.II1Il11l111II11IIl(this.l1l1l11lllIII1I11111lI1, var1);
               }
            }
         } else {
            LockSupport.parkNanos(20000000L);
         }
      }
   }

   @Override
   public void run() {
      try {
         while (this.running) {
            this.lllIl1lIl111();
         }
      } catch (Throwable var5) {
         I1I111l1l1lIll11l11l.error("Голос: поток микрофона упал", var5);
         this.IlIllIIl1II1IlllI1l1.VoiceManager("сбой захвата: " + var5);
      } finally {
         this.l11lllIII11l1l1I11II11();
         this.I1l1IIlllllI11l11IIl1Il();
         this.IIl111lI1II1.close();
      }
   }

   private void IlI11II1l1Ill1lllIl1(int var1) {
      try {
         if (this.IlIII1IIl1111Illl1IlIlIIllI11 == null) {
            this.IlIII1IIl1111Illl1IlIlIIllI11 = new OpusEncoder(48000, 1, OpusApplication.OPUS_APPLICATION_VOIP);
            this.IlIII1IIl1111Illl1IlIlIIllI11.setSignalType(OpusSignal.OPUS_SIGNAL_VOICE);
            this.IlIII1IIl1111Illl1IlIlIIllI11.setComplexity(8);
            this.IlIII1IIl1111Illl1IlIlIIllI11.setUseVBR(true);
            this.IlIII1IIl1111Illl1IlIlIIllI11.setUseInbandFEC(true);
            this.IlIII1IIl1111Illl1IlIlIIllI11.setPacketLossPercent(3);
            this.IlIII1IIl1111Illl1IlIlIIllI11.setUseDTX(false);
            this.lI1l1111l111Illl11I1l1lIl = 0;
         }

         if (this.lI1l1111l111Illl11I1l1lIl != var1) {
            this.IlIII1IIl1111Illl1IlIlIIllI11.setBitrate(var1);
            this.lI1l1111l111Illl11I1l1lIl = var1;
         }
      } catch (OpusException var3) {
         I1I111l1l1lIll11l11l.error("Голос: кодер Opus не создан: {}", var3.toString());
         this.IlIllIIl1II1IlllI1l1.VoiceManager("кодек недоступен");
         this.IlIII1IIl1111Illl1IlIlIIllI11 = null;
      }
   }

   void stop() {
      if (__avt == 23070) {
         this.running = false;
         LockSupport.unpark(this.ll1lllII1lIII);

         try {
            this.ll1lllII1lIII.join(2000L);
         } catch (InterruptedException var2) {
            Thread.currentThread().interrupt();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void I1l1IIlllllI11l11IIl1Il() {
      if (this.I1111l11ll1I11IIII1ll != 0L) {
         if (this.I1llI111lI11Ill1I) {
            ALC11.alcCaptureStop(this.I1111l11ll1I11IIII1ll);
            this.I1llI111lI11Ill1I = false;
         }

         ALC11.alcCaptureCloseDevice(this.I1111l11ll1I11IIII1ll);
         this.I1111l11ll1I11IIII1ll = 0L;
         this.lI1l1lII11lIIllI1Il1Il1Il = null;
         this.IlIllIIl1II1IlllI1l1.IllIllIlIIIIl1("");
      }
   }

   private void IIllIl1Il11Il11lIII1IlllI() {
      for (int var1 = ALC10.alcGetInteger(this.I1111l11ll1I11IIII1ll, 786); var1 >= 960; var1 -= 960) {
         ALC11.alcCaptureSamples(this.I1111l11ll1I11IIII1ll, this.l1l1l11lllIII1I11111lI1, 960);
      }
   }

   private int l1I1IlllIlI(short[] var1) {
      try {
         return this.IlIII1IIl1111Illl1IlIlIIllI11.encode(var1, 0, 960, this.l1ll1I111l1l11ll, 0, this.l1ll1I111l1l11ll.length);
      } catch (OpusException | RuntimeException var3) {
         I1I111l1l1lIll11l11l.debug("Голос: кадр не закодирован: {}", var3.toString());
         this.IlIII1IIl1111Illl1IlIlIIllI11.resetState();
         return 0;
      }
   }

   VoiceManager(II1lIIllI1l1IIlIIII var1) {
      this.IlIllIIl1II1IlllI1l1 = var1;
      this.ll1lllII1lIII = new Thread(this, "Zenith Voice Capture");
      this.ll1lllII1lIII.setDaemon(true);
      this.ll1lllII1lIII.setPriority(7);
   }

   private void II1Il11l111II11IIl(short[] var1) {
      System.arraycopy(var1, 0, this.ll1ll1lII11lII1IIIll1II[this.I1lII1ll1], 0, var1.length);
      this.I1lII1ll1 = (this.I1lII1ll1 + 1) % 2;
      this.l11lII1lIl1l1I1llIII = Math.min(2, this.l11lII1lIl1l1I1llIII + 1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void l11lllIII11l1l1I11II11() {
      if (this.Illl1ll11lI1I) {
         this.Illl1ll11lI1I = false;
         this.lIl1llIlII1I11ll1 = 0;
         this.lI111llll11 = 0;
         int var1 = 2 | this.l1II111Ill11l11IIIIlIllIIlI;
         this.IlIllIIl1II1IlllI1l1
            .IllI1l1l1(var1, this.IlIllIIl1II1IlllI1l1.ll1I1Ill1I().AgentRotationConfig(), this.IIl111I1I11Il, this.l1ll1I111l1l11ll, 0);
         this.IIl111I1I11Il = this.IIl111I1I11Il + 1 & 65535;
         this.IlIllIIl1II1IlllI1l1.CloudManager(false);
      }
   }
}
