package org.zenith;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.sound.sampled.AudioFormat.Encoding;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundCategory;
import org.lwjgl.stb.STBVorbis;
import org.lwjgl.stb.STBVorbisInfo;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

final class I11llllI1I1lII1Ill1 {
   static final long l1lIIlIIlIIll1llI1lll = 8388608L;
   static final int ll11Illl1I = 10584000;
   static final int lIIll111I11IlI1I111lI = 24;
   private static final AtomicInteger IIIl1ll1llll = new AtomicInteger();
   static final Map<Integer, I11llllI1I1lII1Ill1.l1I1IlllIlI> Illl111llI11I11l = new ConcurrentHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   private static float IlI1l1lIIIlllI() {
      try {
         return MinecraftClient.getInstance().options.getSoundVolume(SoundCategory.MASTER);
      } catch (RuntimeException var1) {
         return 1.0F;
      }
   }

   private static I11llllI1I1lII1Ill1.II1Il11l111II11IIl Il11I1lI1llll1I1111ll(Path var0) throws IOException {
      try (
         BufferedInputStream var1 = new BufferedInputStream(Files.newInputStream(var0));
         AudioInputStream var2 = AudioSystem.getAudioInputStream(var1);
      ) {
         AudioFormat var3 = var2.getFormat();
         int var4 = Math.max(1, Math.min(2, var3.getChannels()));
         AudioFormat var5 = new AudioFormat(Encoding.PCM_SIGNED, var3.getSampleRate(), 16, var4, var4 * 2, var3.getSampleRate(), false);

         try (AudioInputStream var6 = AudioSystem.getAudioInputStream(var5, var2)) {
            byte[] var7 = var6.readNBytes(21168000);
            short[] var8 = new short[var7.length / 2];

            for (int var9 = 0; var9 < var8.length; var9++) {
               var8[var9] = (short)(var7[var9 * 2] & 0xFF | var7[var9 * 2 + 1] << 8);
            }

            return new I11llllI1I1lII1Ill1.II1Il11l111II11IIl(var8, var4, (int)var3.getSampleRate());
         }
      } catch (UnsupportedAudioFileException var16) {
         throw new IOException("неподдерживаемый wav");
      }
   }

   private static I11llllI1I1lII1Ill1.II1Il11l111II11IIl IlIlII1l1lI1I1l1III1llllI1111(byte[] var0) throws IOException {
      if (__avt == 23070) {
         ByteBuffer var1 = MemoryUtil.memAlloc(var0.length);

         I11llllI1I1lII1Ill1.II1Il11l111II11IIl var41;
         try {
            MemoryStack var2 = MemoryStack.stackPush();

            try {
               var1.put(var0).flip();
               IntBuffer var3 = var2.mallocInt(1);
               IntBuffer var4 = var2.mallocInt(1);
               IntBuffer var5 = var2.mallocInt(1);
               long var6 = STBVorbis.stb_vorbis_open_memory(var1, var5, null);
               if (var6 == 0L) {
                  throw new IOException("не удалось разобрать ogg");
               }

               try {
                  STBVorbisInfo var8 = STBVorbisInfo.malloc(var2);
                  STBVorbis.stb_vorbis_get_info(var6, var8);
                  int var9 = Math.max(1, Math.min(2, var8.channels()));
                  int var10 = Math.max(8000, Math.min(192000, var8.sample_rate()));
                  int var11 = 10584000 - 10584000 % var9;
                  int var12 = STBVorbis.stb_vorbis_stream_length_in_samples(var6);
                  short[] var13 = new short[var12 > 0 ? (int)Math.min((long)var12 * var9, var11) : var11];
                  ShortBuffer var14 = MemoryUtil.memAllocShort(4096 * var9);

                  try {
                     int var15 = 0;

                     while (var15 < var11) {
                        var14.clear();
                        int var16 = STBVorbis.stb_vorbis_get_samples_short_interleaved(var6, var9, var14);
                        if (var16 <= 0) {
                           break;
                        }

                        int var17 = Math.min(var16 * var9, var11 - var15);
                        if (var15 + var17 > var13.length) {
                           var13 = Arrays.copyOf(var13, (int)Math.min(var11, Math.max(var13.length * 2L, var15 + var17)));
                        }

                        var14.get(var13, var15, var17);
                        var15 += var17;
                     }

                     if (var15 == 0) {
                        throw new IOException("пустой ogg");
                     }

                     var41 = new I11llllI1I1lII1Ill1.II1Il11l111II11IIl(var15 == var13.length ? var13 : Arrays.copyOf(var13, var15), var9, var10);
                  } finally {
                     MemoryUtil.memFree(var14);
                  }
               } finally {
                  STBVorbis.stb_vorbis_close(var6);
               }
            } catch (Throwable var39) {
               if (var2 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var36) {
                     var39.addSuppressed(var36);
                  }
               }

               throw var39;
            }

            if (var2 != null) {
               var2.close();
            }
         } finally {
            MemoryUtil.memFree(var1);
         }

         return var41;
      } else {
         throw new IllegalStateException();
      }
   }

   static String II1Il11l111II11IIl(long var0) {
      return null;
   }

   static I11llllI1I1lII1Ill1.l1I1IlllIlI II1Il11l111II11IIl(I11llllI1I1lII1Ill1.II1Il11l111II11IIl var0, float var1, float var2, boolean var3) {
      if (Illl111llI11I11l.size() >= 24) {
         throw new IllegalStateException("одновременно играет больше 24 звуков");
      }

      I11llllI1I1lII1Ill1.l1I1IlllIlI var4 = new I11llllI1I1lII1Ill1.l1I1IlllIlI(IIIl1ll1llll.incrementAndGet(), var0, var1, var2);
      var4.l11l1IlI1IIl1I1l11111l1llI1I = var3;
      Illl111llI11I11l.put(var4.II1II11lllI, var4);
      Thread.ofPlatform().daemon(true).name("zenith-script-sound").start(() -> l1lll11l1l(var4));
      return var4;
   }

   static I11llllI1I1lII1Ill1.II1Il11l111II11IIl ConfigManager(Path var0) throws IOException {
      if (__avt == 23070) {
         long var1 = Files.size(var0);
         if (var1 > 8388608L) {
            throw new IOException("звук больше 8 МБ");
         } else {
            String var3 = var0.getFileName().toString().toLowerCase(Locale.ROOT);
            if (var3.endsWith(".ogg")) {
               return IlIlII1l1lI1I1l1III1llllI1111(Files.readAllBytes(var0));
            } else if (var3.endsWith(".wav")) {
               return Il11I1lI1llll1I1111ll(var0);
            } else {
               throw new IOException("поддерживаются .ogg и .wav");
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static float[] IllI1l1l1(I11llllI1I1lII1Ill1.l1I1IlllIlI var0) {
      float var1 = var0.IlllI111lllIII1Il1IllIll1Ill * IlI1l1lIIIlllI();
      if (Double.isNaN(var0.I1IIl1l1I)) {
         return new float[]{var1, var1};
      }

      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player == null) {
         return new float[]{0.0F, 0.0F};
      }

      double var3 = var0.I1IIl1l1I - var2.player.getX();
      double var5 = var0.I11IlIIlI11l111lIIlIl1lIl - var2.player.getEyeY();
      double var7 = var0.lIlIlI1l11lI1ll1lIll1I - var2.player.getZ();
      double var9 = Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
      float var11 = (float)Math.max(0.0, 1.0 - var9 / Math.max(1.0, var0.IIIIlI1llII1llllIIllII1lllI));
      double var12 = Math.toDegrees(Math.atan2(var7, var3)) - 90.0 - var2.player.getYaw();
      double var14 = var9 < 0.5 ? 0.0 : -Math.sin(Math.toRadians(var12));
      float var16 = (float)Math.min(1.0, 1.0 - var14) * 0.5F + 0.5F * (float)(1.0 - Math.abs(var14));
      float var17 = (float)Math.min(1.0, 1.0 + var14) * 0.5F + 0.5F * (float)(1.0 - Math.abs(var14));
      return new float[]{var1 * var11 * var16, var1 * var11 * var17};
   }

   static void lIllI1I1I1() {
      for (I11llllI1I1lII1Ill1.l1I1IlllIlI var1 : Illl111llI11I11l.values()) {
         var1.stopped = true;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private I11llllI1I1lII1Ill1() {
   }

   private static void l1lll11l1l(I11llllI1I1lII1Ill1.l1I1IlllIlI var0) {
      I11llllI1I1lII1Ill1.II1Il11l111II11IIl var1 = var0.Il11l11II111l1II1I;
      int var2 = Math.max(4000, Math.min(192000, Math.round(var1.IllIlIl1I1() * Math.max(0.25F, Math.min(4.0F, var0.lllI1l1111l1IlIIl1I1lI)))));
      AudioFormat var3 = new AudioFormat(var2, 16, 2, true, false);

      try (SourceDataLine var4 = AudioSystem.getSourceDataLine(var3)) {
         var4.open(var3, 8192);
         var4.start();
         int var5 = var1.Il11ll1lllll1l().length / var1.IlII11l1l111ll1l1l1l1I11IIlI();
         short var6 = 1024;
         byte[] var7 = new byte[var6 * 4];

         for (int var8 = 0; !var0.stopped; var0.llI1l11Il1I1l11IlIlllI1lllllIl = (double)var8 / var5) {
            if (var8 >= var5) {
               if (!var0.l11l1IlI1IIl1I1l11111l1llI1I) {
                  break;
               }

               var8 = 0;
            }

            float[] var9 = IllI1l1l1(var0);
            int var10 = Math.min(var6, var5 - var8);

            for (int var11 = 0; var11 < var10; var11++) {
               int var12 = (var8 + var11) * var1.IlII11l1l111ll1l1l1l1I11IIlI();
               short var13 = var1.Il11ll1lllll1l()[var12];
               short var14 = var1.IlII11l1l111ll1l1l1l1I11IIlI() > 1 ? var1.Il11ll1lllll1l()[var12 + 1] : var13;
               int var15 = Math.max(-32768, Math.min(32767, Math.round(var13 * var9[0])));
               int var16 = Math.max(-32768, Math.min(32767, Math.round(var14 * var9[1])));
               var7[var11 * 4] = (byte)var15;
               var7[var11 * 4 + 1] = (byte)(var15 >> 8);
               var7[var11 * 4 + 2] = (byte)var16;
               var7[var11 * 4 + 3] = (byte)(var16 >> 8);
            }

            var4.write(var7, 0, var10 * 4);
            var8 += var10;
         }

         if (!var0.stopped) {
            var4.drain();
         }

         var4.stop();
      } catch (Exception var24) {
      } finally {
         Illl111llI11I11l.remove(var0.II1II11lllI);
      }
   }

   public static final class II1Il11l111II11IIl {
      private final short[] ll1ll1l1I11Il1111Il1IIll;
      private final int IlllII1lIlIIl1l;
      private final int Il11I1I11llI1I1I11lI;
      private static final int __avt = 23070;

      double IIlI111l1llIIl111() {
         if (__avt == 23070) {
            return (double)this.ll1ll1l1I11Il1111Il1IIll.length / this.IlllII1lIlIIl1l / this.Il11I1I11llI1I1I11lI;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "samples=" + this.ll1ll1l1I11Il1111Il1IIll + ", " + "channels=" + this.IlllII1lIlIIl1l + ", " + "rate=" + this.Il11I1I11llI1I1I11lI + "]";
      }

      II1Il11l111II11IIl(short[] var1, int var2, int var3) {
         this.ll1ll1l1I11Il1111Il1IIll = var1;
         this.IlllII1lIlIIl1l = var2;
         this.Il11I1I11llI1I1I11lI = var3;
      }

      public short[] Il11ll1lllll1l() {
         return this.ll1ll1l1I11Il1111Il1IIll;
      }

      public int IllIlIl1I1() {
         return this.Il11I1I11llI1I1I11lI;
      }

      public int IlII11l1l111ll1l1l1l1I11IIlI() {
         return this.IlllII1lIlIIl1l;
      }
   }

   public static final class l1I1IlllIlI {
      final int II1II11lllI;
      final I11llllI1I1lII1Ill1.II1Il11l111II11IIl Il11l11II111l1II1I;
      volatile float IlllI111lllIII1Il1IllIll1Ill;
      volatile float lllI1l1111l1IlIIl1I1lI;
      volatile boolean l11l1IlI1IIl1I1l11111l1llI1I;
      volatile boolean stopped;
      volatile double I1IIl1l1I = Double.NaN;
      volatile double I11IlIIlI11l111lIIlIl1lIl;
      volatile double lIlIlI1l11lI1ll1lIll1I;
      volatile double IIIIlI1llII1llllIIllII1lllI = 32.0;
      volatile double llI1l11Il1I1l11IlIlllI1lllllIl;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      l1I1IlllIlI(int var1, I11llllI1I1lII1Ill1.II1Il11l111II11IIl var2, float var3, float var4) {
         this.II1II11lllI = var1;
         this.Il11l11II111l1II1I = var2;
         this.IlllI111lllIII1Il1IllIll1Ill = var3;
         this.lllI1l1111l1IlIIl1I1lI = var4;
      }
   }
}
