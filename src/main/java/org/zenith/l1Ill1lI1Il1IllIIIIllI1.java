package org.zenith;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.stream.ImageInputStream;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.tinyfd.TinyFileDialogs;
import org.mozilla.javascript.Scriptable;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public final class l1Ill1lI1Il1IllIIIIllI1 {
   static final int lll1I1I1I11l11 = 2048;
   static final int lll1IllIIl11lIIIlIllI1Il1llI = 64;
   static final long lIllI1l1lll1l1lI1II1l11Ill = 25165824L;
   static final int l1I1lIIII1l111Il1l11IIl1l1lI = 120;
   private static final AtomicInteger lllII1lllIIII1II1 = new AtomicInteger();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, List<l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl>> I1lIl111II = new HashMap<>();
   private static final AtomicInteger I111Il1Ill1l11II = new AtomicInteger();
   private static final Map<Integer, l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl> I1IIl1l1l1lIIl = new ConcurrentHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   static Scriptable Animation(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2) {
      HashMap var3 = new HashMap();
      ArrayList var4 = new ArrayList();
      var0.II1Il11l111II11IIl(() -> {
         for (I11llllI1I1lII1Ill1.l1I1IlllIlI var2x : var4) {
            var2x.stopped = true;
         }
      });
      Function var5 = var2x -> var3.computeIfAbsent(var2x, var1xx -> {
         try {
            return I11llllI1I1lII1Ill1.ConfigManager(IIl1IlII1III1IIl1IIl(var0, var1xx));
         } catch (IOException var3x) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI(var1xx + ": " + var3x.getMessage());
         }
      });
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var6 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      BiFunction var7 = (var3x, var4x) -> {
         String var5x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, "");
         float var6x = (float)Math.max(0.0, Math.min(4.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, var4x ? 4 : 1, 1.0)));
         float var7x = (float)Math.max(0.25, Math.min(4.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, var4x ? 5 : 2, 1.0)));
         String var8 = var5x.toLowerCase(Locale.ROOT);
         if (!var8.endsWith(".ogg") && !var8.endsWith(".wav")) {
            Identifier var13 = Identifier.tryParse(var5x.contains(":") ? var5x : "minecraft:" + var5x);
            if (var13 == null) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("неверный id звука: " + var5x);
            }

            SoundEvent var14 = Registries.SOUND_EVENT.containsId(var13) ? (SoundEvent)Registries.SOUND_EVENT.get(var13) : SoundEvent.of(var13);
            MinecraftClient var11 = MinecraftClient.getInstance();
            PositionedSoundInstance var12 = var4x
               ? new PositionedSoundInstance(
                  var14,
                  SoundCategory.MASTER,
                  var6x,
                  var7x,
                  Random.create(),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 1, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 2, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 3, 0.0)
               )
               : PositionedSoundInstance.ui(var14, var7x, var6x);
            var11.getSoundManager().play(var12);
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2).II1Il11l111II11IIl("stop", var2xx -> {
               var11.getSoundManager().stop(var12);
               return null;
            }).II1Il11l111II11IIl("playing", var2xx -> var11.getSoundManager().isPlaying(var12)).ll11Il1II1III1lIll11ll11lIIl();
         } else {
            I11llllI1I1lII1Ill1.II1Il11l111II11IIl var9 = (I11llllI1I1lII1Ill1.II1Il11l111II11IIl)var5.apply(var5x);
            I11llllI1I1lII1Ill1.l1I1IlllIlI var10 = I11llllI1I1lII1Ill1.II1Il11l111II11IIl(var9, var6x, var7x, false);
            if (var4x) {
               var10.I1IIl1l1I = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 1, 0.0);
               var10.I11IlIIlI11l111lIIlIl1lIl = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 2, 0.0);
               var10.lIlIlI1l11lI1ll1lIll1I = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 3, 0.0);
            }

            var4.removeIf(var0xx -> !I11llllI1I1lII1Ill1.Illl111llI11I11l.containsKey(var0xx.II1II11lllI));
            var4.add(var10);
            return II1Il11l111II11IIl(var2, var10);
         }
      };
      var6.II1Il11l111II11IIl("play", var1x -> var7.apply(var1x, false));
      var6.II1Il11l111II11IIl("play3d", var1x -> var7.apply(var1x, true));
      var6.II1Il11l111II11IIl(
         "loop",
         var3x -> {
            I11llllI1I1lII1Ill1.l1I1IlllIlI var4x = I11llllI1I1lII1Ill1.II1Il11l111II11IIl(
               (I11llllI1I1lII1Ill1.II1Il11l111II11IIl)var5.apply(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, "")),
               (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 1, 1.0),
               (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 2, 1.0),
               true
            );
            var4.removeIf(var0xx -> !I11llllI1I1lII1Ill1.Illl111llI11I11l.containsKey(var0xx.II1II11lllI));
            var4.add(var4x);
            return II1Il11l111II11IIl(var2, var4x);
         }
      );
      var6.II1Il11l111II11IIl(
         "load",
         var2x -> {
            I11llllI1I1lII1Ill1.II1Il11l111II11IIl var3x = (I11llllI1I1lII1Ill1.II1Il11l111II11IIl)var5.apply(
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, "")
            );
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
               .l1I1IlllIlI("duration", var3x.IIlI111l1llIIl111())
               .l1I1IlllIlI("channels", (double)var3x.IlII11l1l111ll1l1l1l1I11IIlI())
               .l1I1IlllIlI("rate", (double)var3x.IllIlIl1I1())
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      var6.II1Il11l111II11IIl("stopAll", var1x -> {
         for (I11llllI1I1lII1Ill1.l1I1IlllIlI var3x : var4) {
            var3x.stopped = true;
         }

         var4.clear();
         return null;
      });
      var6.II1Il11l111II11IIl("ids", var1x -> {
         String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "").toLowerCase(Locale.ROOT);
         ArrayList var3x = new ArrayList();

         for (Identifier var5x : Registries.SOUND_EVENT.getIds()) {
            String var6x = var5x.toString();
            if (var2x.isEmpty() || var6x.contains(var2x)) {
               var3x.add(var6x);
            }

            if (var3x.size() >= 300) {
               break;
            }
         }

         var3x.sort(null);
         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var3x);
      });
      var6.II1Il11l111II11IIl("files", var2x -> {
         ArrayList var3x = new ArrayList();
         if (var0.l1I1l1lIlIl1l1IlI1l11l() == null) {
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var3x);
         }

         try (Stream var4x = Files.walk(var0.l1I1l1lIlIl1l1IlI1l11l(), 3)) {
            var4x.filter(var0xx -> Files.isRegularFile(var0xx)).forEach(var2xx -> {
               String var3xx = var2xx.getFileName().toString().toLowerCase(Locale.ROOT);
               if (var3xx.endsWith(".ogg") || var3xx.endsWith(".wav")) {
                  var3x.add(var0.l1I1l1lIlIl1l1IlI1l11l().relativize(var2xx).toString().replace('\\', '/'));
               }
            });
         } catch (IOException var9) {
         }

         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var3x);
      });
      return var6.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static int[] II1Il11l111II11IIl(int[] var0, int var1, int var2, int var3, boolean var4) {
      int[] var5 = new int[var0.length];
      int var6 = var4 ? var2 : var1;
      int var7 = var4 ? var1 : var2;
      int var8 = var3 * 2 + 1;

      for (int var9 = 0; var9 < var6; var9++) {
         long var10 = 0L;
         long var12 = 0L;
         long var14 = 0L;
         long var16 = 0L;

         for (int var18 = -var3; var18 <= var3; var18++) {
            int var19 = var0[II1Il11l111II11IIl(var9, Math.max(0, Math.min(var7 - 1, var18)), var1, var4)];
            var10 += var19 >>> 24;
            var12 += var19 >> 16 & 0xFF;
            var14 += var19 >> 8 & 0xFF;
            var16 += var19 & 0xFF;
         }

         for (int var21 = 0; var21 < var7; var21++) {
            var5[II1Il11l111II11IIl(var9, var21, var1, var4)] = (int)(var10 / var8) << 24
               | (int)(var12 / var8) << 16
               | (int)(var14 / var8) << 8
               | (int)(var16 / var8);
            int var22 = var0[II1Il11l111II11IIl(var9, Math.max(0, var21 - var3), var1, var4)];
            int var20 = var0[II1Il11l111II11IIl(var9, Math.min(var7 - 1, var21 + var3 + 1), var1, var4)];
            var10 += (var20 >>> 24) - (var22 >>> 24);
            var12 += (var20 >> 16 & 0xFF) - (var22 >> 16 & 0xFF);
            var14 += (var20 >> 8 & 0xFF) - (var22 >> 8 & 0xFF);
            var16 += (var20 & 0xFF) - (var22 & 0xFF);
         }
      }

      return var5;
   }

   private static int l1I1IlllIlI(int var0, int var1, double var2) {
      return I1lll11Il1l1lIllIll(var0 + (var1 - var0) * Math.max(0.0, Math.min(1.0, var2)));
   }

   private static void II1Il11l111II11IIl(l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var0, String var1, double var2) {
      NativeImage var4 = var0.IIIlII1I1I();
      int var5 = var4.getWidth();
      int var6 = var4.getHeight();
      if (var1.equals("blur")) {
         int var19 = (int)Math.max(1.0, Math.min(16.0, var2));
         int[] var20 = new int[var5 * var6];

         for (int var23 = 0; var23 < var6; var23++) {
            for (int var25 = 0; var25 < var5; var25++) {
               var20[var23 * var5 + var25] = var4.getColorArgb(var25, var23);
            }
         }

         var20 = II1Il11l111II11IIl(var20, var5, var6, var19, true);
         var20 = II1Il11l111II11IIl(var20, var5, var6, var19, false);

         for (int var24 = 0; var24 < var6; var24++) {
            for (int var26 = 0; var26 < var5; var26++) {
               var4.setColorArgb(var26, var24, var20[var24 * var5 + var26]);
            }
         }
      } else {
         for (int var7 = 0; var7 < var6; var7++) {
            for (int var8 = 0; var8 < var5; var8++) {
               int var9 = var4.getColorArgb(var8, var7);
               int var10 = var9 >>> 24;
               int var11 = var9 >> 16 & 0xFF;
               int var12 = var9 >> 8 & 0xFF;
               int var13 = var9 & 0xFF;
               switch (var1) {
                  case "grayscale":
                  case "gray":
                     int var29 = (int)(var11 * 0.299 + var12 * 0.587 + var13 * 0.114);
                     var11 = l1I1IlllIlI(var11, var29, var2);
                     var12 = l1I1IlllIlI(var12, var29, var2);
                     var13 = l1I1IlllIlI(var13, var29, var2);
                     break;
                  case "invert":
                     var11 = l1I1IlllIlI(var11, 255 - var11, var2);
                     var12 = l1I1IlllIlI(var12, 255 - var12, var2);
                     var13 = l1I1IlllIlI(var13, 255 - var13, var2);
                     break;
                  case "sepia":
                     int var28 = (int)Math.min(255.0, var11 * 0.393 + var12 * 0.769 + var13 * 0.189);
                     int var30 = (int)Math.min(255.0, var11 * 0.349 + var12 * 0.686 + var13 * 0.168);
                     int var18 = (int)Math.min(255.0, var11 * 0.272 + var12 * 0.534 + var13 * 0.131);
                     var11 = l1I1IlllIlI(var11, var28, var2);
                     var12 = l1I1IlllIlI(var12, var30, var2);
                     var13 = l1I1IlllIlI(var13, var18, var2);
                     break;
                  case "brightness":
                     var11 = I1lll11Il1l1lIllIll(var11 * var2);
                     var12 = I1lll11Il1l1lIllIll(var12 * var2);
                     var13 = I1lll11Il1l1lIllIll(var13 * var2);
                     break;
                  case "contrast":
                     var11 = I1lll11Il1l1lIllIll((var11 - 128) * var2 + 128.0);
                     var12 = I1lll11Il1l1lIllIll((var12 - 128) * var2 + 128.0);
                     var13 = I1lll11Il1l1lIllIll((var13 - 128) * var2 + 128.0);
                     break;
                  case "threshold":
                     int var27 = (var11 + var12 + var13) / 3 >= var2 * 255.0 ? 255 : 0;
                     var11 = var27;
                     var12 = var27;
                     var13 = var27;
                     break;
                  case "opacity":
                     var10 = I1lll11Il1l1lIllIll(var10 * var2);
                     break;
                  case "pixelate":
                     int var16 = (int)Math.max(2.0, Math.min(64.0, var2));
                     int var17 = var4.getColorArgb(var8 - var8 % var16, var7 - var7 % var16);
                     var10 = var17 >>> 24;
                     var11 = var17 >> 16 & 0xFF;
                     var12 = var17 >> 8 & 0xFF;
                     var13 = var17 & 0xFF;
                     break;
                  default:
                     throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI(
                        "фильтры: grayscale, invert, sepia, brightness, contrast, threshold, opacity, blur, pixelate"
                     );
               }

               var4.setColorArgb(var8, var7, var10 << 24 | var11 << 16 | var12 << 8 | var13);
            }
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static synchronized List<l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl> II1Il11I11lIlII1I1l11lIlIIl1l(org.zenith.base.scripting.IllI1l1l1 var0) {
      if (__avt == 23070) {
         return I1lIl111II.computeIfAbsent(var0, var0x -> new ArrayList<>());
      } else {
         throw new IllegalStateException();
      }
   }

   private static int I1lll11Il1l1lIllIll(double var0) {
      return (int)Math.max(0L, Math.min(255L, Math.round(var0)));
   }

   private l1Ill1lI1Il1IllIIIIllI1() {
   }

   private static Scriptable II1Il11l111II11IIl(Scriptable var0, I11llllI1I1lII1Ill1.l1I1IlllIlI var1) {
      return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
         .II1Il11l111II11IIl("stop", var1x -> {
            var1.stopped = true;
            return null;
         })
         .II1Il11l111II11IIl("playing", var1x -> I11llllI1I1lII1Ill1.Illl111llI11I11l.containsKey(var1.II1II11lllI))
         .II1Il11l111II11IIl(
            "volume",
            var1x -> {
               var1.IlllI111lllIII1Il1IllIll1Ill = (float)Math.max(
                  0.0, Math.min(4.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, var1.IlllI111lllIII1Il1IllIll1Ill))
               );
               return null;
            }
         )
         .II1Il11l111II11IIl("pitch", var1x -> (double)var1.lllI1l1111l1IlIIl1I1lI)
         .II1Il11l111II11IIl("progress", var1x -> var1.llI1l11Il1I1l11IlIlllI1lllllIl)
         .II1Il11l111II11IIl("duration", var1x -> var1.Il11l11II111l1II1I.IIlI111l1llIIl111())
         .II1Il11l111II11IIl("move", var1x -> {
            var1.I1IIl1l1I = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0);
            var1.I11IlIIlI11l111lIIlIl1lIl = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0);
            var1.lIlIlI1l11lI1ll1lIll1I = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0);
            return null;
         })
         .II1Il11l111II11IIl("range", var1x -> {
            var1.IIIIlI1llII1llllIIllII1lllI = Math.max(1.0, Math.min(256.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 32.0)));
            return null;
         })
         .ll11Il1II1III1lIll11ll11lIIl();
   }

   private static void l1I1IlllIlI(org.zenith.base.scripting.IllI1l1l1 var0, long var1) {
      List var3 = II1Il11I11lIlII1I1l11lIlIIl1l(var0);
      if (var3.size() >= 64) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("у скрипта больше 64 картинок — освободи лишние через img.release()");
      }

      long var4 = 0L;

      for (l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var7 : var3) {
         var4 += var7.l1lIIII11lI1Il1111IllII1II1lI();
      }

      if (var4 + var1 > 25165824L) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("картинки скрипта занимают слишком много памяти");
      }
   }

   static void StoreManager(org.zenith.base.scripting.IllI1l1l1 var0) {
      List var1;
      synchronized (l1Ill1lI1Il1IllIIIIllI1.class) {
         var1 = I1lIl111II.remove(var0);
      }

      if (var1 != null) {
         for (l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var3 : new ArrayList(var1)) {
            I1IIl1l1l1lIIl.remove(var3.IlIlIIIl1l1lIIIl1II11l1);
            MinecraftClient var4 = MinecraftClient.getInstance();

            for (Identifier var6 : var3.I1IlIIIl11ll1I11) {
               try {
                  var4.getTextureManager().destroyTexture(var6);
               } catch (RuntimeException var8) {
               }
            }

            if (var3.l11I1IlIII11l1I.isEmpty()) {
               for (NativeImage var12 : var3.l1lIIIIII1l1) {
                  var12.close();
               }
            }

            var3.IIIIIlIl111I1lIl = true;
         }
      }
   }

   static Scriptable MojangApi(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2) {
      var0.II1Il11l111II11IIl(() -> StoreManager(var0));
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var3.II1Il11l111II11IIl("load", var3x -> {
         String var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, "");
         Path var5 = IIl1IlII1III1IIl1IIl(var0, var4);
         if (!Files.isRegularFile(var5)) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("нет файла " + var4);
         }

         try {
            if (Files.size(var5) > 16777216L) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("картинка больше 16 МБ");
            } else {
               return II1Il11l111II11IIl(var2, var1, II1Il11l111II11IIl(var0, Files.readAllBytes(var5), var5.getFileName().toString()));
            }
         } catch (IOException var7) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI(var7.getMessage());
         }
      });
      var3.II1Il11l111II11IIl("create", var3x -> {
         int var4 = Math.max(1, Math.min(2048, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, 64)));
         int var5 = Math.max(1, Math.min(2048, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 1, 64)));
         NativeImage var6 = new NativeImage(var4, var5, false);
         int var7 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var3x, 2, 0);

         for (int var8 = 0; var8 < var5; var8++) {
            for (int var9 = 0; var9 < var4; var9++) {
               var6.setColorArgb(var9, var8, var7);
            }
         }

         return II1Il11l111II11IIl(var2, var1, II1Il11l111II11IIl(var0, List.of(var6), List.of(0)));
      });
      var3.II1Il11l111II11IIl("list", var2x -> {
         ArrayList var3x = new ArrayList();
         if (var0.l1I1l1lIlIl1l1IlI1l11l() == null) {
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var3x);
         }

         try (Stream var4 = Files.walk(var0.l1I1l1lIlIl1l1IlI1l11l(), 3)) {
            var4.filter(var0xx -> Files.isRegularFile(var0xx)).forEach(var2xx -> {
               String var3xx = var2xx.getFileName().toString().toLowerCase(Locale.ROOT);
               if (var3xx.endsWith(".png") || var3xx.endsWith(".jpg") || var3xx.endsWith(".jpeg") || var3xx.endsWith(".gif") || var3xx.endsWith(".bmp")) {
                  var3x.add(var0.l1I1l1lIlIl1l1IlI1l11l().relativize(var2xx).toString().replace('\\', '/'));
               }
            });
         } catch (IOException var9) {
         }

         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var3x);
      });
      var3.II1Il11l111II11IIl("screenshot", var3x -> {
         org.zenith.base.scripting.l1IIl11lI.lIll1Il1lll111l11l1I1llllI(var0, "screenshot");
         org.mozilla.javascript.Function var4 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var3x, 0);
         int var5 = Math.max(1, Math.min(8, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 1, 2)));
         MinecraftClient var6 = MinecraftClient.getInstance();
         ScreenshotRecorder.takeScreenshot(var6.getFramebuffer(), var5, var5x -> var6.execute(() -> {
            if (!var0.isRunning()) {
               var5x.close();
            } else {
               try {
                  l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var5xx = II1Il11l111II11IIl(var0, List.of(var5x), List.of(0));
                  var1.II1Il11l111II11IIl(var0, var4, II1Il11l111II11IIl(var2, var1, var5xx));
               } catch (RuntimeException var6x) {
                  var1.II1Il11l111II11IIl(var0, "error", "screenshot: " + var6x.getMessage());
               }
            }
         }));
         return null;
      });
      var3.II1Il11l111II11IIl("pick", var3x -> {
         org.mozilla.javascript.Function var4 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var3x, 0);
         if (var0.l1I1l1lIlIl1l1IlI1l11l() == null) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("image.pick доступен только скриптам-папкам");
         }

         Thread.ofPlatform().daemon(true).name("zenith-image-pick").start(() -> {
            MemoryStack var5 = MemoryStack.stackPush();

            String var4x;
            try {
               PointerBuffer var6 = var5.mallocPointer(5);

               for (String var10 : new String[]{"*.png", "*.jpg", "*.jpeg", "*.gif", "*.bmp"}) {
                  var6.put(var5.UTF8(var10));
               }

               var6.flip();
               var4x = TinyFileDialogs.tinyfd_openFileDialog("Выбери картинку", "", var6, "Картинки", false);
            } catch (Throwable var13) {
               if (var5 != null) {
                  try {
                     var5.close();
                  } catch (Throwable var11) {
                     var13.addSuppressed(var11);
                  }
               }

               throw var13;
            }

            if (var5 != null) {
               var5.close();
            }

            if (var4x == null) {
               II1Il11l111II11IIl(var1, var0, var4, () -> new Object[]{null});
            } else {
               try {
                  Path var14 = Path.of(var4x);
                  if (Files.size(var14) > 16777216L) {
                     throw new IOException("картинка больше 16 МБ");
                  }

                  byte[] var15 = Files.readAllBytes(var14);
                  Path var16 = IIl1IlII1III1IIl1IIl(var0, "images");
                  Files.createDirectories(var16);
                  String var17 = var14.getFileName().toString().replaceAll("[^\\p{L}\\p{N}_.-]", "_");
                  Files.copy(var14, var16.resolve(var17), StandardCopyOption.REPLACE_EXISTING);
                  MinecraftClient.getInstance().execute(() -> {
                     if (var0.isRunning()) {
                        try {
                           l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var6x = II1Il11l111II11IIl(var0, var15, var17);
                           var1.II1Il11l111II11IIl(var0, var4, II1Il11l111II11IIl(var2, var1, var6x));
                        } catch (Exception var7) {
                           var1.II1Il11l111II11IIl(var0, "error", "image.pick: " + var7.getMessage());
                        }
                     }
                  });
               } catch (IOException var12) {
                  var1.II1Il11l111II11IIl(var0, "error", "image.pick: " + var12.getMessage());
               }
            }
         });
         return null;
      });
      var3.II1Il11l111II11IIl("fromUrl", var3x -> {
         String var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, "");
         org.mozilla.javascript.Function var5 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var3x, 1);
         IIIlIlI1llI1I11lIlIlllIIII1III.II1Il11l111II11IIl(var0, var4, 16777216L, (var5x, var6) -> MinecraftClient.getInstance().execute(() -> {
            if (var0.isRunning()) {
               if (var6 != null) {
                  var1.II1Il11l111II11IIl(var0, var5, null, var6);
               } else {
                  try {
                     String var7 = var4.toLowerCase(Locale.ROOT).contains(".gif") ? "remote.gif" : "remote.png";
                     var1.II1Il11l111II11IIl(var0, var5, II1Il11l111II11IIl(var2, var1, II1Il11l111II11IIl(var0, var5x, var7)), null);
                  } catch (Exception var8) {
                     var1.II1Il11l111II11IIl(var0, var5, null, var8.getMessage());
                  }
               }
            }
         }));
         return null;
      });
      return var3.ll11Il1II1III1lIll11ll11lIIl();
   }

   static List<Object[]> l1lll11l1l(byte[] var0, String var1) throws IOException {
      ArrayList var2 = new ArrayList();
      if (var1.toLowerCase(Locale.ROOT).endsWith(".gif")) {
         try (ImageInputStream var34 = ImageIO.createImageInputStream(new ByteArrayInputStream(var0))) {
            Iterator var4 = ImageIO.getImageReadersByFormatName("gif");
            if (!var4.hasNext()) {
               throw new IOException("gif не поддерживается");
            }

            ImageReader var5 = (ImageReader)var4.next();

            try {
               var5.setInput(var34, false, false);
               int var6 = var5.getWidth(0);
               int var7 = var5.getHeight(0);
               IIOMetadata var8 = var5.getStreamMetadata();
               if (var8 != null) {
                  Node var9 = var8.getAsTree("javax_imageio_gif_stream_1.0");

                  for (Node var10 = var9.getFirstChild(); var10 != null; var10 = var10.getNextSibling()) {
                     if ("LogicalScreenDescriptor".equals(var10.getNodeName())) {
                        NamedNodeMap var11 = var10.getAttributes();
                        var6 = Math.max(1, Integer.parseInt(var11.getNamedItem("logicalScreenWidth").getNodeValue()));
                        var7 = Math.max(1, Integer.parseInt(var11.getNamedItem("logicalScreenHeight").getNodeValue()));
                     }
                  }
               }

               org.zenith.base.scripting.II1Il11l111II11IIl.lIIIlI1III1(var6, var7);
               int var35 = Math.min(2048, var6);
               int var36 = Math.min(2048, var7);
               long var37 = (long)var35 * var36;
               int var13 = (int)Math.max(1L, Math.min(120L, 25165824L / Math.max(1L, var37)));
               BufferedImage var14 = new BufferedImage(var35, var36, 2);

               for (int var15 = 0; var15 < var13; var15++) {
                  int var16;
                  int var17;
                  try {
                     var16 = var5.getWidth(var15);
                     var17 = var5.getHeight(var15);
                  } catch (IndexOutOfBoundsException var31) {
                     break;
                  }

                  org.zenith.base.scripting.II1Il11l111II11IIl.lIIIlI1III1(var16, var17);
                  if (var16 > var6 * 2 || var17 > var7 * 2) {
                     throw new IOException("повреждённый gif");
                  }

                  int var18 = 0;
                  int var19 = 0;
                  int var20 = 100;
                  IIOMetadata var21 = var5.getImageMetadata(var15);
                  Node var22 = var21.getAsTree("javax_imageio_gif_image_1.0");

                  for (Node var23 = var22.getFirstChild(); var23 != null; var23 = var23.getNextSibling()) {
                     NamedNodeMap var24 = var23.getAttributes();
                     if ("ImageDescriptor".equals(var23.getNodeName())) {
                        var18 = Integer.parseInt(var24.getNamedItem("imageLeftPosition").getNodeValue());
                        var19 = Integer.parseInt(var24.getNamedItem("imageTopPosition").getNodeValue());
                     } else if ("GraphicControlExtension".equals(var23.getNodeName())) {
                        var20 = Math.max(20, Integer.parseInt(var24.getNamedItem("delayTime").getNodeValue()) * 10);
                     }
                  }

                  BufferedImage var38 = var5.read(var15);
                  Graphics2D var39 = var14.createGraphics();
                  var39.drawImage(var38, var18, var19, null);
                  var39.dispose();
                  var2.add(new Object[]{l1IIl11lI(var14), var20});
               }
            } finally {
               var5.dispose();
            }
         }

         if (var2.isEmpty()) {
            throw new IOException("пустой gif");
         }
      } else {
         BufferedImage var3 = org.zenith.base.scripting.II1Il11l111II11IIl.l1I1IlllIlI(var0, 2048);
         var2.add(new Object[]{l1IIl11lI(var3), 0});
      }

      return var2;
   }

   static l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, List<NativeImage> var1, List<Integer> var2) {
      long var3 = 0L;

      for (NativeImage var6 : var1) {
         var3 += (long)var6.getWidth() * var6.getHeight();
      }

      try {
         l1I1IlllIlI(var0, var3);
      } catch (RuntimeException var8) {
         for (NativeImage var7 : var1) {
            var7.close();
         }

         throw var8;
      }

      l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var9 = new l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl(var0);
      var9.l1lIIIIII1l1.addAll(var1);
      var9.I1Il1IIlII1I1lll.addAll(var2);
      II1Il11I11lIlII1I1l11lIlIIl1l(var0).add(var9);
      I1IIl1l1l1lIIl.put(var9.IlIlIIIl1l1lIIIl1II11l1, var9);
      return var9;
   }

   static void II1Il11l111II11IIl(
      org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1, org.mozilla.javascript.Function var2, Object... var3
   ) {
      MinecraftClient.getInstance().execute(() -> {
         if (var1.isRunning()) {
            var0.II1Il11l111II11IIl(var1, var2, var3);
         }
      });
   }

   static Path IIl1IlII1III1IIl1IIl(org.zenith.base.scripting.IllI1l1l1 var0, String var1) {
      if (var0.l1I1l1lIlIl1l1IlI1l11l() == null) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("файлы доступны только скриптам-папкам");
      } else {
         Path var2 = var0.l1I1l1lIlIl1l1IlI1l11l().toAbsolutePath().normalize();
         Path var3 = var2.resolve(var1).toAbsolutePath().normalize();
         if (!var3.startsWith(var2)) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("путь вне папки скрипта");
         } else {
            return var3;
         }
      }
   }

   static l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl IIl1IlII1III1IIl1IIl(Object var0) {
      if (__avt == 23070) {
         if (var0 instanceof Scriptable var1 && var1.get("__img", var1) instanceof Number var3) {
            l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var4 = I1IIl1l1l1lIIl.get(var3.intValue());
            if (var4 != null && !var4.IIIIIlIl111I1lIl) {
               return var4;
            } else {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("картинка уже освобождена");
            }
         } else {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("ожидалась картинка (объект из image.load / image.create)");
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void II1Il11l111II11IIl(l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var0, int var1, int var2, int var3, int var4, int var5) {
      for (int var6 = Math.max(0, var2); var6 < Math.min(var0.height(), var2 + var4); var6++) {
         for (int var7 = Math.max(0, var1); var7 < Math.min(var0.width(), var1 + var3); var7++) {
            var0.IIIlII1I1I().setColorArgb(var7, var6, var5);
         }
      }

      var0.dirty = true;
   }

   static Scriptable II1Il11l111II11IIl(Scriptable var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var2) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      var3.l1I1IlllIlI("__img", (double)var2.IlIlIIIl1l1lIIIl1II11l1);
      var3.II1Il11l111II11IIl("width", var1x -> (double)var2.width());
      var3.II1Il11l111II11IIl("height", var1x -> (double)var2.height());
      var3.II1Il11l111II11IIl("frames", var1x -> (double)var2.l1lIIIIII1l1.size());
      var3.II1Il11l111II11IIl("animated", var1x -> var2.l1lIIIIII1l1.size() > 1);
      var3.II1Il11l111II11IIl("get", var1x -> {
         int var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0);
         int var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0);
         return var2x >= 0 && var3x >= 0 && var2x < var2.width() && var3x < var2.height() ? (double)var2.IIIlII1I1I().getColorArgb(var2x, var3x) : 0.0;
      });
      var3.II1Il11l111II11IIl("set", var1x -> {
         int var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0);
         int var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0);
         if (var2x >= 0 && var3x >= 0 && var2x < var2.width() && var3x < var2.height()) {
            var2.IIIlII1I1I().setColorArgb(var2x, var3x, org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 2, -1));
            var2.dirty = true;
         }

         return null;
      });
      var3.II1Il11l111II11IIl("fill", var1x -> {
         int var2x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 0, 0);
         II1Il11l111II11IIl(var2, 0, 0, var2.width(), var2.height(), var2x);
         return null;
      });
      var3.II1Il11l111II11IIl(
         "rect",
         var1x -> {
            II1Il11l111II11IIl(
               var2,
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 0),
               org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 4, -1)
            );
            return null;
         }
      );
      var3.II1Il11l111II11IIl("circle", var1x -> {
         int var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0);
         int var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0);
         int var4 = Math.max(0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 1));
         int var5 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 3, -1);

         for (int var6 = Math.max(0, var3x - var4); var6 <= Math.min(var2.height() - 1, var3x + var4); var6++) {
            for (int var7 = Math.max(0, var2x - var4); var7 <= Math.min(var2.width() - 1, var2x + var4); var7++) {
               if ((var7 - var2x) * (var7 - var2x) + (var6 - var3x) * (var6 - var3x) <= var4 * var4) {
                  II1Il11l111II11IIl(var2.IIIlII1I1I(), var7, var6, var5);
               }
            }
         }

         var2.dirty = true;
         return null;
      });
      var3.II1Il11l111II11IIl("line", var1x -> {
         int var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0);
         int var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0);
         int var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0);
         int var5 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 0);
         int var6 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 4, -1);
         int var7 = Math.abs(var4 - var2x);
         int var8 = -Math.abs(var5 - var3x);
         int var9 = var2x < var4 ? 1 : -1;
         int var10 = var3x < var5 ? 1 : -1;
         int var11 = var7 + var8;

         for (int var12 = 0; var12 < 8192; var12++) {
            if (var2x >= 0 && var3x >= 0 && var2x < var2.width() && var3x < var2.height()) {
               II1Il11l111II11IIl(var2.IIIlII1I1I(), var2x, var3x, var6);
            }

            if (var2x == var4 && var3x == var5) {
               break;
            }

            int var13 = 2 * var11;
            if (var13 >= var8) {
               var11 += var8;
               var2x += var9;
            }

            if (var13 <= var7) {
               var11 += var7;
               var3x += var10;
            }
         }

         var2.dirty = true;
         return null;
      });
      var3.II1Il11l111II11IIl("draw", var1x -> {
         l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var2x = IIl1IlII1III1IIl1IIl(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0));
         int var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0);
         int var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0);
         int var5 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, var2x.width());
         int var6 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 4, var2x.height());

         for (int var7 = 0; var7 < var6; var7++) {
            for (int var8 = 0; var8 < var5; var8++) {
               int var9 = var3x + var8;
               int var10 = var4 + var7;
               if (var9 >= 0 && var10 >= 0 && var9 < var2.width() && var10 < var2.height()) {
                  int var11 = var8 * var2x.width() / Math.max(1, var5);
                  int var12 = var7 * var2x.height() / Math.max(1, var6);
                  II1Il11l111II11IIl(var2.IIIlII1I1I(), var9, var10, var2x.IIIlII1I1I().getColorArgb(var11, var12));
               }
            }
         }

         var2.dirty = true;
         return null;
      });
      var3.II1Il11l111II11IIl(
         "filter",
         var1x -> {
            II1Il11l111II11IIl(
               var2,
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "grayscale").toLowerCase(Locale.ROOT),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 1.0)
            );
            var2.dirty = true;
            return null;
         }
      );
      var3.II1Il11l111II11IIl("crop", var3x -> {
         int var4 = Math.max(0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, 0));
         int var5 = Math.max(0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 1, 0));
         int var6 = Math.max(1, Math.min(var2.width() - var4, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 2, var2.width())));
         int var7 = Math.max(1, Math.min(var2.height() - var5, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 3, var2.height())));
         NativeImage var8 = new NativeImage(var6, var7, false);

         for (int var9 = 0; var9 < var7; var9++) {
            for (int var10 = 0; var10 < var6; var10++) {
               var8.setColorArgb(var10, var9, var2.IIIlII1I1I().getColorArgb(var4 + var10, var5 + var9));
            }
         }

         return II1Il11l111II11IIl(var0, var1, II1Il11l111II11IIl(var2.IlllI1IlI1IIII1llI, List.of(var8), List.of(0)));
      });
      var3.II1Il11l111II11IIl("resize", var3x -> {
         int var4 = Math.max(1, Math.min(2048, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, var2.width())));
         int var5 = Math.max(1, Math.min(2048, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 1, var2.height())));
         NativeImage var6 = new NativeImage(var4, var5, false);

         for (int var7 = 0; var7 < var5; var7++) {
            for (int var8 = 0; var8 < var4; var8++) {
               var6.setColorArgb(var8, var7, var2.IIIlII1I1I().getColorArgb(var8 * var2.width() / var4, var7 * var2.height() / var5));
            }
         }

         return II1Il11l111II11IIl(var0, var1, II1Il11l111II11IIl(var2.IlllI1IlI1IIII1llI, List.of(var6), List.of(0)));
      });
      var3.II1Il11l111II11IIl("copy", var3x -> {
         NativeImage var4 = new NativeImage(var2.width(), var2.height(), false);
         var4.copyFrom(var2.IIIlII1I1I());
         return II1Il11l111II11IIl(var0, var1, II1Il11l111II11IIl(var2.IlllI1IlI1IIII1llI, List.of(var4), List.of(0)));
      });
      var3.II1Il11l111II11IIl(
         "flip",
         var1x -> {
            boolean var2x = !org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0)
               || org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, true);
            NativeImage var3x = var2.IIIlII1I1I();
            int var4 = var3x.getWidth();
            int var5 = var3x.getHeight();

            for (int var6 = 0; var6 < (var2x ? var5 : var5 / 2); var6++) {
               for (int var7 = 0; var7 < (var2x ? var4 / 2 : var4); var7++) {
                  int var8 = var2x ? var4 - 1 - var7 : var7;
                  int var9 = var2x ? var6 : var5 - 1 - var6;
                  int var10 = var3x.getColorArgb(var7, var6);
                  int var11 = var3x.getColorArgb(var8, var9);
                  var3x.setColorArgb(var7, var6, var11);
                  var3x.setColorArgb(var8, var9, var10);
               }
            }

            var2.dirty = true;
            return null;
         }
      );
      var3.II1Il11l111II11IIl("rotate", var3x -> {
         int var4 = (org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, 90) / 90 % 4 + 4) % 4;
         NativeImage var5 = var2.IIIlII1I1I();
         int var6 = var5.getWidth();
         int var7 = var5.getHeight();
         boolean var8 = var4 % 2 == 1;
         NativeImage var9 = new NativeImage(var8 ? var7 : var6, var8 ? var6 : var7, false);

         for (int var10 = 0; var10 < var7; var10++) {
            for (int var11 = 0; var11 < var6; var11++) {
               int var12 = var5.getColorArgb(var11, var10);
               switch (var4) {
                  case 1:
                     var9.setColorArgb(var7 - 1 - var10, var11, var12);
                     break;
                  case 2:
                     var9.setColorArgb(var6 - 1 - var11, var7 - 1 - var10, var12);
                     break;
                  case 3:
                     var9.setColorArgb(var10, var6 - 1 - var11, var12);
                     break;
                  default:
                     var9.setColorArgb(var11, var10, var12);
               }
            }
         }

         return II1Il11l111II11IIl(var0, var1, II1Il11l111II11IIl(var2.IlllI1IlI1IIII1llI, List.of(var9), List.of(0)));
      });
      var3.II1Il11l111II11IIl("average", var1x -> {
         long var2x = 0L;
         long var4 = 0L;
         long var6 = 0L;
         long var8 = 0L;
         NativeImage var10 = var2.IIIlII1I1I();
         int var11 = Math.max(1, var10.getWidth() * var10.getHeight() / 40000);

         for (int var12 = 0; var12 < var10.getWidth() * var10.getHeight(); var12 += var11) {
            int var13 = var10.getColorArgb(var12 % var10.getWidth(), var12 / var10.getWidth());
            if (var13 >>> 24 >= 16) {
               var2x += var13 >> 16 & 0xFF;
               var4 += var13 >> 8 & 0xFF;
               var6 += var13 & 0xFF;
               var8++;
            }
         }

         return var8 == 0L ? 0.0 : (double)(0xFF000000 | (int)(var2x / var8) << 16 | (int)(var4 / var8) << 8 | (int)(var6 / var8));
      });
      var3.II1Il11l111II11IIl("save", var1x -> {
         String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "image.png");
         if (!var2x.toLowerCase(Locale.ROOT).endsWith(".png")) {
            var2x = var2x + ".png";
         }

         Path var3x = IIl1IlII1III1IIl1IIl(var2.IlllI1IlI1IIII1llI, var2x.contains("/") ? var2x : "images/" + var2x);

         try {
            Files.createDirectories(var3x.getParent());
            var2.IIIlII1I1I().writeTo(var3x);
         } catch (IOException var5) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("не удалось сохранить: " + var5.getMessage());
         }

         return var2.IlllI1IlI1IIII1llI.l1I1l1lIlIl1l1IlI1l11l().relativize(var3x).toString().replace('\\', '/');
      });
      var3.II1Il11l111II11IIl("release", var1x -> {
         var2.release();
         return null;
      });
      var2.l1III11I11l1 = var3.ll11Il1II1III1lIll11ll11lIIl();
      return var2.l1III11I11l1;
   }

   private static void II1Il11l111II11IIl(
      org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1, org.mozilla.javascript.Function var2, Supplier<Object[]> var3
   ) {
      MinecraftClient.getInstance().execute(() -> {
         if (var1.isRunning() && var2 != null) {
            Scriptable var4 = IIlI1lIlI1I1l1I11l1lII1IIlI.UserSearchApi(var1);
            if (var4 != null) {
               var0.II1Il11l111II11IIl(var1, var2, (Object[])var3.get());
            }
         }
      });
   }

   private static void II1Il11l111II11IIl(NativeImage var0, int var1, int var2, int var3) {
      int var4 = var3 >>> 24;
      if (var4 == 255) {
         var0.setColorArgb(var1, var2, var3);
      } else if (var4 != 0) {
         int var5 = var0.getColorArgb(var1, var2);
         float var6 = var4 / 255.0F;
         int var7 = Math.round((var5 >> 16 & 0xFF) * (1.0F - var6) + (var3 >> 16 & 0xFF) * var6);
         int var8 = Math.round((var5 >> 8 & 0xFF) * (1.0F - var6) + (var3 >> 8 & 0xFF) * var6);
         int var9 = Math.round((var5 & 0xFF) * (1.0F - var6) + (var3 & 0xFF) * var6);
         int var10 = Math.min(255, (var5 >>> 24) + var4);
         var0.setColorArgb(var1, var2, var10 << 24 | var7 << 16 | var8 << 8 | var9);
      }
   }

   static Object lIIl11l111lIIl1ll(MinecraftClient var0, PositionedSoundInstance var1, Object[] var2) {
      return null;
   }

   private static NativeImage l1IIl11lI(BufferedImage var0) {
      int var1 = Math.min(2048, var0.getWidth());
      int var2 = Math.min(2048, var0.getHeight());
      int[] var3 = new int[var1];
      NativeImage var4 = new NativeImage(var1, var2, false);

      for (int var5 = 0; var5 < var2; var5++) {
         var0.getRGB(0, var5, var1, 1, var3, 0, var1);

         for (int var6 = 0; var6 < var1; var6++) {
            var4.setColorArgb(var6, var5, var3[var6]);
         }
      }

      return var4;
   }

   static l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, byte[] var1, String var2) throws IOException {
      List var3 = l1lll11l1l(var1, var2);
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();

      for (Object[] var7 : var3) {
         var4.add((NativeImage)var7[0]);
         var5.add((Integer)var7[1]);
      }

      return II1Il11l111II11IIl(var0, var4, var5);
   }

   private static int II1Il11l111II11IIl(int var0, int var1, int var2, boolean var3) {
      return var3 ? var0 * var2 + var1 : var1 * var2 + var0;
   }

   public static final class II1Il11l111II11IIl {
      final org.zenith.base.scripting.IllI1l1l1 IlllI1IlI1IIII1llI;
      final int IlIlIIIl1l1lIIIl1II11l1 = l1Ill1lI1Il1IllIIIIllI1.I111Il1Ill1l11II.incrementAndGet();
      final List<NativeImage> l1lIIIIII1l1 = new ArrayList<>();
      final List<Integer> I1Il1IIlII1I1lll = new ArrayList<>();
      final List<Identifier> I1IlIIIl11ll1I11 = new ArrayList<>();
      final List<NativeImageBackedTexture> l11I1IlIII11l1I = new ArrayList<>();
      final long lllllIlII1lI = System.currentTimeMillis();
      boolean dirty = true;
      boolean IIIIIlIl111I1lIl;
      Scriptable l1III11I11l1;
      private static final int __avt = 23070;

      II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1) {
         this.IlllI1IlI1IIII1llI = var1;
      }

      int height() {
         return this.IIIlII1I1I().getHeight();
      }

      long l1lIIII11lI1Il1111IllII1II1lI() {
         long var1 = 0L;

         for (NativeImage var4 : this.l1lIIIIII1l1) {
            var1 += (long)var4.getWidth() * var4.getHeight();
         }

         return var1;
      }

      void release() {
         if (!this.IIIIIlIl111I1lIl) {
            this.IIIIIlIl111I1lIl = true;
            MinecraftClient var1 = MinecraftClient.getInstance();

            for (Identifier var3 : this.I1IlIIIl11ll1I11) {
               try {
                  var1.getTextureManager().destroyTexture(var3);
               } catch (RuntimeException var5) {
               }
            }

            if (this.l11I1IlIII11l1I.isEmpty()) {
               for (NativeImage var7 : this.l1lIIIIII1l1) {
                  var7.close();
               }
            }

            this.I1IlIIIl11ll1I11.clear();
            this.l11I1IlIII11l1I.clear();
            l1Ill1lI1Il1IllIIIIllI1.I1IIl1l1l1lIIl.remove(this.IlIlIIIl1l1lIIIl1II11l1);
            l1Ill1lI1Il1IllIIIIllI1.II1Il11I11lIlII1I1l11lIlIIl1l(this.IlllI1IlI1IIII1llI).remove(this);
         }
      }

      Identifier texture() {
         if (this.IIIIIlIl111I1lIl) {
            return null;
         }

         MinecraftClient var1 = MinecraftClient.getInstance();
         if (this.l11I1IlIII11l1I.isEmpty()) {
            for (NativeImage var3 : this.l1lIIIIII1l1) {
               Identifier var4 = Identifier.of("zenith", "script_image/" + l1Ill1lI1Il1IllIIIIllI1.lllII1lllIIII1II1.incrementAndGet());
               NativeImageBackedTexture var5 = new NativeImageBackedTexture(() -> "zenith-script", var3);
               var1.getTextureManager().registerTexture(var4, var5);
               this.I1IlIIIl11ll1I11.add(var4);
               this.l11I1IlIII11l1I.add(var5);
            }

            this.dirty = false;
         } else if (this.dirty) {
            this.l11I1IlIII11l1I.get(0).upload();
            this.dirty = false;
         }

         if (this.l1lIIIIII1l1.size() == 1) {
            return this.I1IlIIIl11ll1I11.get(0);
         }

         long var7 = 0L;

         for (int var10 : this.I1Il1IIlII1I1lll) {
            var7 += var10;
         }

         long var9 = (System.currentTimeMillis() - this.lllllIlII1lI) % Math.max(1L, var7);

         for (int var6 = 0; var6 < this.I1Il1IIlII1I1lll.size(); var6++) {
            var9 -= this.I1Il1IIlII1I1lll.get(var6).intValue();
            if (var9 < 0L) {
               return this.I1IlIIIl11ll1I11.get(var6);
            }
         }

         return this.I1IlIIIl11ll1I11.get(0);
      }

      NativeImage IIIlII1I1I() {
         if (__avt == 23070) {
            return this.l1lIIIIII1l1.get(0);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      int width() {
         if (__avt == 23070) {
            return this.IIIlII1I1I().getWidth();
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
