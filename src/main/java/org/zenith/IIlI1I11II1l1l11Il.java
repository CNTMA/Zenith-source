package org.zenith;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.TargetDataLine;
import javax.sound.sampled.AudioFileFormat.Type;
import net.minecraft.block.MapColor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.text.Text;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

final class IIlI1I11II1l1l11Il {
   private static final AtomicBoolean lllllI11I11II1I = new AtomicBoolean();
   private static final AtomicBoolean IlIlI111lI111lll11II = new AtomicBoolean();
   private static int[] ll1lI1l11l1I11l11;
   private static final int __avt = __aetherealVaultGate();

   static void l1I1IlllIlI(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2, ScriptableObject var3) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var3);
      var4.II1Il11l111II11IIl("qr", var3x -> {
         String var4x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, "");
         if (var4x.isEmpty()) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("image.qr: пустой текст");
         }

         Scriptable var5 = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var3x, 1);
         int var6 = var5 == null ? 4 : (int)Math.max(1.0, Math.min(16.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var5, "scale", 4.0)));
         int var7 = var5 == null ? 4 : (int)Math.max(0.0, Math.min(8.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var5, "margin", 4.0)));
         int var8 = var5 == null ? -16777216 : (int)((long)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var5, "color", 4.27819E9F));
         int var9 = var5 == null ? -1 : (int)((long)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var5, "background", 4.294967295E9));

         boolean[][] var10;
         try {
            var10 = llIl1l1lII1IllIIlI1.l11IllI1I11(var4x.getBytes(StandardCharsets.UTF_8));
         } catch (IllegalArgumentException var18) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI(var18.getMessage());
         }

         int var11 = (var10.length + var7 * 2) * var6;
         NativeImage var12 = new NativeImage(var11, var11, false);

         for (int var13 = 0; var13 < var11; var13++) {
            for (int var14 = 0; var14 < var11; var14++) {
               int var15 = var14 / var6 - var7;
               int var16 = var13 / var6 - var7;
               boolean var17 = var15 >= 0 && var16 >= 0 && var15 < var10.length && var16 < var10.length && var10[var16][var15];
               var12.setColorArgb(var14, var13, var17 ? var8 : var9);
            }
         }

         return l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl(var2, var1, l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl(var0, List.of(var12), List.of(0)));
      });
      var4.II1Il11l111II11IIl("text", var3x -> {
         String var4x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, "");
         if (!var4x.isEmpty() && var4x.length() <= 2000) {
            Scriptable var5 = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var3x, 1);
            int var6 = var5 == null ? 32 : (int)Math.max(6.0, Math.min(160.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var5, "size", 32.0)));
            int var7 = var5 == null ? -1 : (int)((long)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var5, "color", 4.294967295E9));
            int var8 = var5 == null ? 0 : (int)((long)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var5, "background", 0.0));
            int var9 = var5 == null ? 4 : (int)Math.max(0.0, Math.min(64.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var5, "padding", 4.0)));
            boolean var10 = var5 != null && org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var5, "bold", false);
            String var10000;
            if (var5 == null) {
               var10000 = "SansSerif";
            } else {
               switch (org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var5, "font", "sans").toLowerCase(Locale.ROOT)) {
                  case "serif":
                     var10000 = "Serif";
                     break;
                  case "mono":
                  case "monospace":
                     var10000 = "Monospaced";
                     break;
                  default:
                     var10000 = "SansSerif";
               }
            }

            String var11 = var10000;
            Font var22 = new Font(var11, var10 ? 1 : 0, var6);
            BufferedImage var23 = new BufferedImage(1, 1, 2);
            Graphics2D var14 = var23.createGraphics();
            var14.setFont(var22);
            FontMetrics var15 = var14.getFontMetrics();
            String[] var16 = var4x.split("\n");
            int var17 = 1;

            for (String var21 : var16) {
               var17 = Math.max(var17, var15.stringWidth(var21));
            }

            int var25 = var15.getHeight() * var16.length;
            var14.dispose();
            var17 = Math.min(2048, var17 + var9 * 2);
            var25 = Math.min(2048, var25 + var9 * 2);
            BufferedImage var27 = new BufferedImage(var17, var25, 2);
            Graphics2D var28 = var27.createGraphics();
            var28.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            var28.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (var8 >>> 24 != 0) {
               var28.setColor(new Color(var8, true));
               var28.fillRect(0, 0, var17, var25);
            }

            var28.setFont(var22);
            var28.setColor(new Color(var7, true));

            for (int var29 = 0; var29 < var16.length; var29++) {
               var28.drawString(var16[var29], var9, var9 + var15.getAscent() + var29 * var15.getHeight());
            }

            var28.dispose();
            return II1Il11l111II11IIl(var0, var1, var2, var27);
         } else {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("image.text: от 1 до 2000 символов");
         }
      });
      var4.II1Il11l111II11IIl("mapArt", var3x -> {
         l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var4x = l1Ill1lI1Il1IllIIIIllI1.IIl1IlII1III1IIl1IIl(org.zenith.base.scripting.l1I1IlllIlI.arg(var3x, 0));
         NativeImage var5 = var4x.IIIlII1I1I();
         int[] var6 = IlIlI1lIllIl1l1I1IIIlllI11();
         NativeImage var7 = new NativeImage(128, 128, false);

         for (int var8 = 0; var8 < 128; var8++) {
            for (int var9 = 0; var9 < 128; var9++) {
               int var10 = Math.min(var5.getWidth() - 1, var9 * var5.getWidth() / 128);
               int var11 = Math.min(var5.getHeight() - 1, var8 * var5.getHeight() / 128);
               int var12 = var5.getColorArgb(var10, var11);
               if (var12 >>> 24 < 128) {
                  var7.setColorArgb(var9, var8, 0);
               } else {
                  int var13 = var6[0];
                  long var14 = Long.MAX_VALUE;

                  for (int var19 : var6) {
                     int var20 = (var12 >> 16 & 0xFF) - (var19 >> 16 & 0xFF);
                     int var21 = (var12 >> 8 & 0xFF) - (var19 >> 8 & 0xFF);
                     int var22 = (var12 & 0xFF) - (var19 & 0xFF);
                     long var23 = 3L * var20 * var20 + 4L * var21 * var21 + 2L * var22 * var22;
                     if (var23 < var14) {
                        var14 = var23;
                        var13 = var19;
                     }
                  }

                  var7.setColorArgb(var9, var8, var13 | 0xFF000000);
               }
            }
         }

         return l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl(var2, var1, l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl(var0, List.of(var7), List.of(0)));
      });
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Object I1lll11Il1l1lIllIll(Scriptable var1, org.zenith.base.scripting.lIIl11l111lIIl1ll var2, org.zenith.base.scripting.IllI1l1l1 var3, Object[] var4) {
      return null;
   }

   static void IllI1l1l1(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2, ScriptableObject var3) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var3);
      var4.II1Il11l111II11IIl(
         "tts",
         var2x -> {
            org.zenith.base.scripting.l1IIl11lI.lIll1Il1lll111l11l1I1llllI(var0, "tts");
            String var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, "").replaceAll("[\\p{Cntrl}]", " ").strip();
            if (var3x.isEmpty() || var3x.length() > 500) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("sound.tts: от 1 до 500 символов");
            }

            if (!System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win")) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("озвучка работает только на Windows");
            }

            if (!lllllI11I11II1I.compareAndSet(false, true)) {
               return false;
            }

            Scriptable var4x = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var2x, 1);
            int var5 = var4x == null ? 0 : (int)Math.max(-10.0, Math.min(10.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "rate", 0.0)));
            int var6 = var4x == null
               ? 100
               : (int)Math.max(0.0, Math.min(100.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "volume", 100.0)));
            Function var7 = var4x == null
               ? null
               : (org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "onDone") instanceof Function var8 ? var8 : null);
            Thread.ofPlatform()
               .daemon(true)
               .name("zenith-script-tts")
               .start(
                  () -> {
                     try {
                        ProcessBuilder var6x = new ProcessBuilder(
                           "powershell",
                           "-NoProfile",
                           "-NonInteractive",
                           "-ExecutionPolicy",
                           "Bypass",
                           "-Command",
                           "Add-Type -AssemblyName System.Speech; $s = New-Object System.Speech.Synthesis.SpeechSynthesizer; $s.Rate = "
                              + var5
                              + "; $s.Volume = "
                              + var6
                              + "; $s.Speak($env:ZENITH_TTS_TEXT)"
                        );
                        var6x.environment().put("ZENITH_TTS_TEXT", var3x);
                        var6x.redirectErrorStream(true);
                        Process var7x = var6x.start();
                        var7x.getInputStream().readAllBytes();
                        if (!var7x.waitFor(60L, TimeUnit.SECONDS)) {
                           var7x.destroyForcibly();
                        }
                     } catch (Exception var11) {
                     } finally {
                        lllllI11I11II1I.set(false);
                        if (var7 != null) {
                           l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl(var1, var0, var7);
                        }
                     }
                  }
               );
            return true;
         }
      );
      var4.II1Il11l111II11IIl("speaking", var0x -> lllllI11I11II1I.get());
      var4.II1Il11l111II11IIl(
         "record",
         var2x -> {
            org.zenith.base.scripting.l1IIl11lI.lIll1Il1lll111l11l1I1llllI(var0, "microphone");
            if (var0.l1I1l1lIlIl1l1IlI1l11l() == null) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("запись доступна только скриптам-папкам");
            }

            long var3x = (long)Math.max(200.0, Math.min(30000.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, 3000.0)));
            Function var5 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var2x, 1);
            if (!IlIlI111lI111lll11II.compareAndSet(false, true)) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("уже идёт запись");
            }

            Il1II1lIlll11II1111II1.l1IllIIlIIl11l1I1IlI1IIl11Il1l()
               .II1Il11l111II11IIl("range", Text.literal(var0.PreRenderTickEvent() + ": запись микрофона " + var3x / 1000.0 + " с"), Math.max(1500L, var3x));
            Thread.ofPlatform().daemon(true).name("zenith-script-record").start(() -> {
               String var5x = null;
               String var6 = null;
               AudioFormat var7 = new AudioFormat(44100.0F, 16, 1, true, false);

               try (TargetDataLine var8 = AudioSystem.getTargetDataLine(var7)) {
                  var8.open(var7);
                  var8.start();
                  ByteArrayOutputStream var9 = new ByteArrayOutputStream();
                  byte[] var10 = new byte[4096];
                  long var11 = System.currentTimeMillis() + var3x;

                  while (System.currentTimeMillis() < var11 && var0.isRunning()) {
                     int var13 = var8.read(var10, 0, var10.length);
                     if (var13 > 0) {
                        var9.write(var10, 0, var13);
                     }
                  }

                  var8.stop();
                  byte[] var34 = var9.toByteArray();
                  Path var14 = var0.l1I1l1lIlIl1l1IlI1l11l().resolve("sounds");
                  Files.createDirectories(var14);
                  String var15 = "rec-" + System.currentTimeMillis() + ".wav";

                  try (AudioInputStream var16 = new AudioInputStream(new ByteArrayInputStream(var34), var7, var34.length / var7.getFrameSize())) {
                     AudioSystem.write(var16, Type.WAVE, var14.resolve(var15).toFile());
                  }

                  var6 = "sounds/" + var15;
               } catch (Exception var30) {
                  var5x = var30.getMessage() == null ? var30.getClass().getSimpleName() : var30.getMessage();
               } finally {
                  IlIlI111lI111lll11II.set(false);
               }

               String var32 = var6;
               String var33 = var5x;
               MinecraftClient.getInstance().execute(() -> {
                  if (var0.isRunning()) {
                     var1.II1Il11l111II11IIl(var0, var5, var32, var33);
                  }
               });
            });
            return null;
         }
      );
      var4.II1Il11l111II11IIl("recording", var0x -> IlIlI111lI111lll11II.get());
   }

   private IIlI1I11II1l1l11Il() {
   }

   private static synchronized int[] IlIlI1lIllIl1l1I1IIIlllI11() {
      if (ll1lI1l11l1I11l11 != null) {
         return ll1lI1l11l1I11l11;
      }

      ArrayList var0 = new ArrayList();

      for (int var1 = 1; var1 < 64; var1++) {
         MapColor var2 = MapColor.get(var1);
         if (var2 != null && var2.color != 0 && var2.id == var1) {
            for (int var3 = 0; var3 < 4; var3++) {
               var0.add(MapColor.getRenderColor(var1 * 4 + var3));
            }
         }
      }

      ll1lI1l11l1I11l11 = var0.stream().mapToInt(Integer::intValue).toArray();
      return ll1lI1l11l1I11l11;
   }

   static Scriptable I1I1lI111lII1(Scriptable var0) {
      if (__avt == 23070) {
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var1 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
         var1.II1Il11l111II11IIl(
            "current",
            var1x -> {
               ll1I1I1Il1l111l1I11Ill11I11l1 var2 = ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII();
               return !var2.active()
                  ? null
                  : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
                     .l1I1IlllIlI("title", var2.title())
                     .l1I1IlllIlI("artist", var2.IIIIIlllIIlI1llIIIl11())
                     .l1I1IlllIlI("playing", var2.II1III1I1llII1Ill1ll1l111II1())
                     .l1I1IlllIlI("position", var2.lII1Il1lI11l1())
                     .l1I1IlllIlI("duration", var2.IlII1111lllIlllIlllII())
                     .ll11Il1II1III1lIll11ll11lIIl();
            }
         );
         var1.II1Il11l111II11IIl(
            "playing",
            var0x -> ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII().active()
               && ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII().II1III1I1llII1Ill1ll1l111II1()
         );
         var1.II1Il11l111II11IIl("toggle", var0x -> {
            ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII().playPause();
            return null;
         });
         var1.II1Il11l111II11IIl("next", var0x -> {
            ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII().next();
            return null;
         });
         var1.II1Il11l111II11IIl("previous", var0x -> {
            ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII().previous();
            return null;
         });
         var1.II1Il11l111II11IIl(
            "seek",
            var0x -> {
               ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII()
                  .Ill111IlI11l(Math.max(0.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0)));
               return null;
            }
         );
         return var1.ll11Il1II1III1lIll11ll11lIIl();
      } else {
         throw new IllegalStateException();
      }
   }

   private static Scriptable II1Il11l111II11IIl(
      org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2, BufferedImage var3
   ) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      int var4 = Math.min(2048, var3.getWidth());
      int var5 = Math.min(2048, var3.getHeight());
      NativeImage var6 = new NativeImage(var4, var5, false);
      int[] var7 = new int[var4];

      for (int var8 = 0; var8 < var5; var8++) {
         var3.getRGB(0, var8, var4, 1, var7, 0, var4);

         for (int var9 = 0; var9 < var4; var9++) {
            var6.setColorArgb(var9, var8, var7[var9]);
         }
      }

      return l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl(var2, var1, l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl(var0, List.of(var6), List.of(0)));
   }
}
