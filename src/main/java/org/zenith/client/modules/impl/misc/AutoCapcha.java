package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import javax.imageio.ImageIO;
import net.minecraft.block.MapColor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.EntityPosition;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker.SerializedEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.item.map.MapState.UpdateData;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityTrackerUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.MapUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.OverlayMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.network.packet.s2c.play.ProfilelessChatMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.SubtitleS2CPacket;
import net.minecraft.network.packet.s2c.play.TitleS2CPacket;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.CloudManager;
import org.zenith.CaptchaLogger;
import org.zenith.Module;
import org.zenith.StoreManager;
import org.zenith.PacketEvent;
import org.zenith.utility.mixin.accessors.ItemFrameEntityAccessor;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AutoCapcha", category = ModuleCategory.MISC, description = "module.autocapcha.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class AutoCapcha extends Module {
   public static final AutoCapcha lllI1III11lI1IIl1 = new AutoCapcha();
   private static final int Il1I11lI1l1lIlllIll1IIll = 128;
   private static final int lI111IlI111111 = 250;
   private static final int II1lIIIIl1I1Ill1II1ll = 150;
   private static final int IIIlI1lIIllII1ll = 3;
   private static final long I1l1llIll11lI1lll = 15000L;
   private static final long IIIl111IIll = 10000L;
   private static final long ll1l111III11I11l11 = 700L;
   private static final long Ill1IllI1I11lIII111II = 5000L;
   private static final long llllIl1I1lII1IIIllll1IlI = 6000L;
   private static final String[] II1Illll1IlllIl111IlII1 = new String[]{
      "капч", "captcha", "введите код", "введи код", "код с карты", "введите номер", "номер с картин", "с картинки", "картинке", "введите число"
   };
   private static final String[] lllIl1IIlllI1II11I1llIl1 = new String[]{"успеш", "passed", "verified"};
   private static final ExecutorService II1lll1IIIllIll = Executors.newCachedThreadPool(var0 -> {
      Thread var1 = new Thread(var0, "auto-capcha");
      var1.setDaemon(true);
      return var1;
   });
   private final Map<Integer, int[]> IlI11Ill1IIllI11I1lll1l = new ConcurrentHashMap<>();
   private final Map<Integer, double[]> I1l11I1lIlIllII1IIlI1lllllll = new ConcurrentHashMap<>();
   private final Map<Integer, Integer> l1I11llI1I11I11 = new ConcurrentHashMap<>();
   private final Map<Integer, Integer> I11llIlIlI = new ConcurrentHashMap<>();
   private final AtomicBoolean IIll1II1I111 = new AtomicBoolean();
   private final AtomicBoolean llII11IlIIIII1l1 = new AtomicBoolean();
   private final AtomicLong I11l1lI1llIl1II1l1I1llII = new AtomicLong();
   private final Object lIl1lll1II1ll11Il111 = new Object();
   private volatile double[] look;
   private volatile long joinTime;
   private volatile long keywordTime;
   private volatile long lastTileTime;
   private volatile long lastAttemptTime;
   private volatile int lastMapId = -1;
   private volatile int lastAttemptHash;
   private static final int __avt = __aetherealVaultGate();

   private static BufferedImage resizeForApi(BufferedImage var0) {
      if (var0.getWidth() == 250 && var0.getHeight() == 150) {
         return var0;
      }

      BufferedImage var1 = new BufferedImage(250, 150, 1);
      Graphics2D var2 = var1.createGraphics();
      var2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
      var2.drawImage(var0, 0, 0, 250, 150, null);
      var2.dispose();
      return var1;
   }

   private AutoCapcha.l1I1IlllIlI IlIll1111I1l1I1lII1() {
      HashMap var1 = new HashMap();

      for (Entry var3 : this.l1I11llI1I11I11.entrySet()) {
         double[] var4 = this.I1l11I1lIlIllII1IIlI1lllllll.get(var3.getKey());
         if (var4 != null && this.IlI11Ill1IIllI11I1lll1l.containsKey(var3.getValue())) {
            int var5 = (int)var4[3];
            if (var5 >= 2 && var5 <= 5) {
               double var6 = var5 >= 4 ? var4[0] : var4[2];
               long var8 = (long)var5 << 40 ^ Math.round(var6 * 4.0) & 1099511627775L;
               var1.computeIfAbsent(var8, var0 -> new ArrayList<>()).add(new int[]{(Integer)var3.getKey(), (Integer)var3.getValue()});
            }
         }
      }

      List var29 = this.choosePlane(var1);
      if (var29 != null && !var29.isEmpty()) {
         double[] var30 = this.I1l11I1lIlIllII1IIlI1lllllll.get(((int[])var29.getFirst())[0]);
         if (var30 == null) {
            return null;
         }

         int var31 = (int)var30[3];
         boolean var32 = var31 >= 4;
         double var33 = Double.MAX_VALUE;
         double var34 = -Double.MAX_VALUE;
         double var10 = Double.MAX_VALUE;
         double var12 = -Double.MAX_VALUE;

         for (int[] var15 : var29) {
            double[] var16 = this.I1l11I1lIlIllII1IIlI1lllllll.get(var15[0]);
            if (var16 != null) {
               double var17 = var32 ? var16[2] : var16[0];
               var33 = Math.min(var33, var17);
               var34 = Math.max(var34, var17);
               var10 = Math.min(var10, var16[1]);
               var12 = Math.max(var12, var16[1]);
            }
         }

         int var35 = (int)Math.round(var34 - var33) + 1;
         int var36 = (int)Math.round(var12 - var10) + 1;
         if (var35 >= 1 && var36 >= 1 && var35 <= 8 && var36 <= 8 && var35 * var36 >= 2) {
            BufferedImage var37 = new BufferedImage(var35 * 128, var36 * 128, 1);
            Graphics2D var38 = var37.createGraphics();
            var38.setColor(Color.WHITE);
            var38.fillRect(0, 0, var37.getWidth(), var37.getHeight());
            int var18 = 1;
            int var19 = 0;

            for (int[] var21 : var29) {
               int[] var22 = this.cloneBuffer(var21[1]);
               double[] var23 = this.I1l11I1lIlIllII1IIlI1lllllll.get(var21[0]);
               if (var22 != null && var23 != null) {
                  int var24 = this.I11llIlIlI.getOrDefault(var21[0], 0) & 3;
                  var22 = rotateClockwise(var22, var24);
                  double var25 = var32 ? var23[2] : var23[0];

                  int var27 = switch (var31) {
                     case 3, 4 -> (int)Math.round(var25 - var33);
                     default -> (int)Math.round(var34 - var25);
                  };
                  int var28 = (int)Math.round(var12 - var23[1]);
                  if (var27 >= 0 && var27 < var35 && var28 >= 0 && var28 < var36) {
                     var38.drawImage(render(var22), var27 * 128, var28 * 128, null);
                     var18 = var18 * 31 + var21[1];
                     var18 = var18 * 31 + Arrays.hashCode(var22);
                     var18 = var18 * 31 + var27 * 17 + var28;
                     var19++;
                  }
               }
            }

            var38.dispose();
            return var19 == 0 ? null : new AutoCapcha.l1I1IlllIlI(var37, var18, var35, var36, var19);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static String packetText(Packet<?> var0) {
      if (var0 instanceof GameMessageS2CPacket var6) {
         return var6.content().getString();
      } else if (var0 instanceof ProfilelessChatMessageS2CPacket var5) {
         return var5.message().getString();
      } else if (var0 instanceof ChatMessageS2CPacket var4) {
         return var4.unsignedContent() == null ? var4.body().content() : var4.unsignedContent().getString();
      } else if (var0 instanceof OverlayMessageS2CPacket var3) {
         return var3.text().getString();
      } else if (var0 instanceof SubtitleS2CPacket var2) {
         return var2.text().getString();
      } else {
         return var0 instanceof TitleS2CPacket var1 ? var1.text().getString() : null;
      }
   }

   private static void l1I1IlllIlI(AutoCapcha.II1Il11l111II11IIl var0, String var1) {
      CaptchaLogger.log("[" + var0.label() + "] " + var1);
   }

   private int l1I1IlllIlI(AutoCapcha.II1Il11l111II11IIl var1) {
      ClientPlayNetworkHandler var2 = var1.lll1II1lI1II11IlIlI();
      return var2 != null && var2.getServerInfo() != null && var2.getServerInfo().address.toLowerCase(Locale.ROOT).contains("funtime.su") ? 5 : 0;
   }

   private void II1Il11l111II11IIl(EntityTrackerUpdateS2CPacket var1, AutoCapcha.II1Il11l111II11IIl var2) {
      for (SerializedEntry var4 : var1.trackedValues()) {
         if (var4.value() instanceof ItemStack var5) {
            MapIdComponent var8 = (MapIdComponent)var5.get(DataComponentTypes.MAP_ID);
            if (var8 != null) {
               this.l1I11llI1I11I11.put(var1.id(), var8.id());
               this.lastTileTime = System.currentTimeMillis();
               this.II1Il11l111II11IIl(var2);
            }
         } else if (var4.id() == ItemFrameEntityAccessor.getRotationData().id() && var4.value() instanceof Integer var6) {
            this.I11llIlIlI.put(var1.id(), var6);
            this.lastTileTime = System.currentTimeMillis();
         }
      }
   }

   private static boolean isSafeAnswer(String var0) {
      if (var0 == null) {
         return false;
      }

      String var1 = var0.trim();
      return !var1.isEmpty() && var1.length() <= 64
         ? var1.codePoints().allMatch(var0x -> Character.isLetterOrDigit(var0x) || var0x == 95 || var0x == 45)
         : false;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         this.resetState(true);
         this.log("enabled and armed");
      } else {
         throw new IllegalStateException();
      }
   }

   private static BufferedImage render(int[] var0) {
      BufferedImage var1 = new BufferedImage(128, 128, 1);

      for (int var2 = 0; var2 < 128; var2++) {
         for (int var3 = 0; var3 < 128; var3++) {
            int var4 = MapColor.getRenderColor(var0[var3 + var2 * 128]);
            if (var4 >>> 24 == 0) {
               var4 = 16777215;
            }

            var1.setRGB(var3, var2, var4 & 16777215);
         }
      }

      return var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static String rootMessage(Throwable var0) {
      Throwable var1 = var0;

      while (var1.getCause() != null && var1.getCause() != var1) {
         var1 = var1.getCause();
      }

      String var2 = var1.getMessage();
      return var2 != null && !var2.isBlank() ? var2 : var1.getClass().getSimpleName();
   }

   private void II1Il11l111II11IIl(BufferedImage var1, AutoCapcha.II1Il11l111II11IIl var2, long var3) {
      String var5 = null;

      try {
         int var6 = 1;

         while (true) {
            label192: {
               label161:
               if (var6 <= 3) {
                  if (var3 != this.I11l1lI1llIl1II1l1I1llII.get() || !this.isEnabledRaw() || !var2.isConnected_R1()) {
                     return;
                  }

                  StoreManager var7 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudManager();
                  if (var7 == null || CloudManager.accountUid() <= 0L) {
                     var5 = "Cloud account is not ready";
                     l1I1IlllIlI(var2, var5);
                     I1l11IIlIIIll1l1lI1II(var2.label() + ": облако ещё не готово для решения капчи", true);
                     return;
                  }

                  try {
                     l1I1IlllIlI(var2, "Cloud captcha attempt " + var6 + "/3");
                     int var8 = this.l1I1IlllIlI(var2);
                     byte[] var9 = encodePng(var1);
                     String var10 = var7.II1Il11l111II11IIl(var9, var8, var8).join();
                     if (isSafeAnswer(var10)) {
                        String var11 = var10.trim();
                        if (var8 > 0 && var11.length() != var8) {
                           var5 = "answer length " + var11.length() + " != " + var8;
                           l1I1IlllIlI(var2, var5 + ": " + CaptchaLogger.trim(var11));
                           Thread.sleep(1000L * var6);
                           break label192;
                        }

                        if (this.II1Il11l111II11IIl(var2, var11)) {
                           l1I1IlllIlI(var2, "answer sent: " + var11);
                           I1l11IIlIIIll1l1lI1II(var2.label() + ": капча решена -> " + var11, false);
                           this.resetState(false);
                        } else {
                           I1l11IIlIIIll1l1lI1II(var2.label() + ": не удалось отправить ответ капчи", true);
                        }
                        break;
                     }

                     if (var10 != null && !var10.isBlank()) {
                        var5 = "Cloud returned an unsafe answer";
                        l1I1IlllIlI(var2, var5 + ": " + CaptchaLogger.trim(var10));
                        break label161;
                     }

                     l1I1IlllIlI(var2, "Cloud returned no answer on attempt " + var6);
                  } catch (InterruptedException var17) {
                     Thread.currentThread().interrupt();
                     return;
                  } catch (Exception var18) {
                     var5 = rootMessage(var18);
                     l1I1IlllIlI(var2, "Cloud attempt " + var6 + " failed: " + var5);
                     if (isFinalFailure(var18)) {
                        break label161;
                     }
                  }

                  Thread.sleep(1000L * var6);
                  break label192;
               }

               I1l11IIlIIIll1l1lI1II(var2.label() + ": капча не решена" + (var5 == null ? "" : " (" + var5 + ")"), true);
               return;
            }

            var6++;
         }
      } catch (InterruptedException var19) {
         Thread.currentThread().interrupt();
         return;
      } finally {
         this.lastAttemptTime = System.currentTimeMillis();
         this.llII11IlIIIII1l1.set(false);
      }
   }

   private boolean II1Il11l111II11IIl(AutoCapcha.II1Il11l111II11IIl var1, String var2) {
      ClientPlayNetworkHandler var3 = var1.lll1II1lI1II11IlIlI();
      if (var3 == null) {
         return false;
      }

      MinecraftClient.getInstance().execute(() -> {
         if (var2.startsWith("/")) {
            var3.sendChatCommand(var2.substring(1));
         } else {
            var3.sendChatMessage(var2);
         }

         System.out.println(var2);
      });
      return true;
   }

   private void II1Il11l111II11IIl(AutoCapcha.II1Il11l111II11IIl var1, long var2) {
      if (var2 == this.I11l1lI1llIl1II1l1I1llII.get() && this.isEnabledRaw() && this.llII11IlIIIII1l1.compareAndSet(false, true)) {
         AutoCapcha.l1I1IlllIlI var6 = this.IlIll1111I1l1I1lII1();
         BufferedImage var4;
         int var5;
         if (var6 != null) {
            var4 = var6.image();
            var5 = var6.hash();
            l1I1IlllIlI(var1, "prepared wall " + var6.cols() + "x" + var6.rows() + " tiles=" + var6.tiles());
         } else {
            int[] var7 = this.cloneBuffer(this.lastMapId);
            if (var7 == null || isUniform(var7)) {
               this.llII11IlIIIII1l1.set(false);
               return;
            }

            var4 = render(var7);
            var5 = Arrays.hashCode(var7);
            l1I1IlllIlI(var1, "prepared map " + this.lastMapId);
         }

         long var10 = System.currentTimeMillis();
         if (var5 == this.lastAttemptHash && var10 - this.lastAttemptTime < 6000L) {
            this.llII11IlIIIII1l1.set(false);
         } else {
            this.lastAttemptHash = var5;
            BufferedImage var9 = resizeForApi(var4);
            II1lll1IIIllIll.submit(() -> this.II1Il11l111II11IIl(var9, var1, var2));
         }
      }
   }

   private void II1Il11l111II11IIl(AutoCapcha.II1Il11l111II11IIl var1) {
      if (var1 != null && (this.lastMapId >= 0 || !this.l1I11llI1I11I11.isEmpty())) {
         long var2 = System.currentTimeMillis();
         boolean var4 = this.joinTime != 0L && var2 - this.joinTime <= 15000L;
         boolean var5 = this.keywordTime != 0L && var2 - this.keywordTime <= 10000L;
         if (var4 || var5) {
            if (this.IIll1II1I111.compareAndSet(false, true)) {
               long var6 = this.I11l1lI1llIl1II1l1I1llII.get();
               II1lll1IIIllIll.submit(() -> {
                  try {
                     while (true) {
                        long var4x;
                        if (var6 == this.I11l1lI1llIl1II1l1I1llII.get() && (var4x = System.currentTimeMillis() - this.lastTileTime) < 700L) {
                           Thread.sleep(700L - var4x);
                        } else {
                           if (var6 == this.I11l1lI1llIl1II1l1I1llII.get()) {
                              this.awaitFullWall(var6);
                              this.II1Il11l111II11IIl(var1, var6);
                              return;
                           }

                           return;
                        }
                     }
                  } catch (InterruptedException var9) {
                     Thread.currentThread().interrupt();
                  } finally {
                     this.IIll1II1I111.set(false);
                  }
               });
            }
         }
      }
   }

   private void II1Il11l111II11IIl(String var1, AutoCapcha.II1Il11l111II11IIl var2) {
      if (!var1.isBlank()) {
         String var3 = var1.toLowerCase(Locale.ROOT);

         for (String var7 : II1Illll1IlllIl111IlII1) {
            if (var3.contains(var7)) {
               this.keywordTime = System.currentTimeMillis();
               this.log("captcha prompt: " + CaptchaLogger.trim(var1));
               this.II1Il11l111II11IIl(var2);
               return;
            }
         }

         for (String var11 : lllIl1IIlllI1II11I1llIl1) {
            if (var3.contains(var11)) {
               this.log("captcha accepted: " + CaptchaLogger.trim(var1));
               this.resetState(false);
               return;
            }
         }
      }
   }

   private void resetState(boolean var1) {
      this.I11l1lI1llIl1II1l1I1llII.incrementAndGet();
      synchronized (this.lIl1lll1II1ll11Il111) {
         this.IlI11Ill1IIllI11I1lll1l.clear();
      }

      this.I1l11I1lIlIllII1IIlI1lllllll.clear();
      this.l1I11llI1I11I11.clear();
      this.I11llIlIlI.clear();
      this.IIll1II1I111.set(false);
      this.llII11IlIIIII1l1.set(false);
      this.look = null;
      this.lastMapId = -1;
      this.lastAttemptHash = 0;
      this.lastAttemptTime = 0L;
      this.lastTileTime = System.currentTimeMillis();
      this.keywordTime = 0L;
      this.joinTime = var1 ? System.currentTimeMillis() : 0L;
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.resetState(false);
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private List<int[]> choosePlane(Map<Long, List<int[]>> var1) {
      if (var1.isEmpty()) {
         return null;
      }

      List var2 = null;
      double var3 = -1.0;
      double[] var5 = this.look;
      if (var5 != null) {
         double var6 = Math.toRadians(var5[3]);
         double var8 = -Math.sin(var6);
         double var10 = Math.cos(var6);

         for (List var13 : var1.values()) {
            double var14 = 0.0;
            double var16 = 0.0;
            int var18 = 0;

            for (int[] var20 : var13) {
               double[] var21 = this.I1l11I1lIlIllII1IIlI1lllllll.get(var20[0]);
               if (var21 != null) {
                  var14 += var21[0];
                  var16 += var21[2];
                  var18++;
               }
            }

            if (var18 != 0) {
               var14 /= var18;
               var16 /= var18;
               double var32 = var14 - var5[0];
               double var33 = var16 - var5[2];
               double var23 = Math.sqrt(var32 * var32 + var33 * var33);
               if (!(var23 < 0.01) && !(var23 > 32.0)) {
                  double var25 = var32 / var23 * var8 + var33 / var23 * var10;
                  double var27 = var25 < 0.2 ? -1.0 : var25 * 100.0 / (1.0 + var23);
                  if (var27 > var3) {
                     var3 = var27;
                     var2 = var13;
                  }
               }
            }
         }
      }

      if (var2 == null) {
         for (List var7 : var1.values()) {
            if (var2 == null || var7.size() > var2.size()) {
               var2 = var7;
            }
         }
      }

      return var2;
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl()) {
         Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
         AutoCapcha.II1Il11l111II11IIl var3 = this.lIllIl1I11III1lI();
         if (var2 instanceof GameJoinS2CPacket || var2 instanceof PlayerRespawnS2CPacket) {
            this.resetState(true);
            this.log("join detected, armed");
         } else if (var2 instanceof PlayerPositionLookS2CPacket var9) {
            EntityPosition var5 = var9.change();
            this.look = new double[]{var5.position().x, var5.position().y, var5.position().z, var5.yaw()};
         } else if (var2 instanceof EntitySpawnS2CPacket var4
            && (var4.getEntityType() == EntityType.ITEM_FRAME || var4.getEntityType() == EntityType.GLOW_ITEM_FRAME)) {
            this.I1l11I1lIlIllII1IIlI1lllllll.put(var4.getEntityId(), new double[]{var4.getX(), var4.getY(), var4.getZ(), var4.getEntityData()});
         } else if (var2 instanceof EntityTrackerUpdateS2CPacket var8) {
            this.II1Il11l111II11IIl(var8, var3);
         } else if (var2 instanceof MapUpdateS2CPacket var7) {
            this.II1Il11l111II11IIl(var7.mapId().id(), (UpdateData)var7.updateData().orElse(null), var3);
         } else {
            String var6 = packetText(var2);
            if (var6 != null) {
               this.II1Il11l111II11IIl(var6, var3);
            }
         }
      }
   }

   private void II1Il11l111II11IIl(int var1, UpdateData var2, AutoCapcha.II1Il11l111II11IIl var3) {
      if (var2 != null && var2.width() > 0 && var2.height() > 0) {
         byte[] var4 = var2.colors();
         int var5 = var2.width();
         int var6 = var2.height();
         if (var4.length >= var5 * var6) {
            synchronized (this.lIl1lll1II1ll11Il111) {
               int[] var8 = this.IlI11Ill1IIllI11I1lll1l.computeIfAbsent(var1, var0 -> new int[16384]);

               for (int var9 = 0; var9 < var6; var9++) {
                  int var10 = var2.startZ() + var9;
                  if (var10 >= 0 && var10 < 128) {
                     for (int var11 = 0; var11 < var5; var11++) {
                        int var12 = var2.startX() + var11;
                        if (var12 >= 0 && var12 < 128) {
                           var8[var12 + var10 * 128] = var4[var11 + var9 * var5] & 255;
                        }
                     }
                  }
               }
            }

            this.lastMapId = var1;
            this.lastTileTime = System.currentTimeMillis();
            this.II1Il11l111II11IIl(var3);
         }
      }
   }

   private AutoCapcha() {
   }

   private static void I1l11IIlIIIll1l1lI1II(String var0, boolean var1) {
      MinecraftClient.getInstance().execute(() -> {
         if (var1) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(var0);
         } else {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(var0);
         }
      });
   }

   private static int[] rotateClockwise(int[] var0, int var1) {
      int[] var2 = var0;

      for (int var3 = 0; var3 < var1; var3++) {
         int[] var4 = new int[16384];

         for (int var5 = 0; var5 < 128; var5++) {
            for (int var6 = 0; var6 < 128; var6++) {
               var4[var6 + var5 * 128] = var2[var5 + (127 - var6) * 128];
            }
         }

         var2 = var4;
      }

      return var2;
   }

   private void log(String var1) {
      CaptchaLogger.log("[main] " + var1);
   }

   private static boolean isFinalFailure(Throwable var0) {
      Throwable var1 = var0;

      while (var1.getCause() != null && var1.getCause() != var1) {
         var1 = var1.getCause();
      }

      if (!(var1 instanceof StoreManager.I1lIIII1III1lIlIl1l var2)) {
         return false;
      } else {
         int var3 = var2.ll1I1IllIII111l1lllIIll();
         return var3 == 503 || var3 >= 400 && var3 < 500 && var3 != 429;
      }
   }

   private static byte[] encodePng(BufferedImage var0) throws Exception {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      if (!ImageIO.write(var0, "png", var1)) {
         throw new IllegalStateException("PNG encoder is unavailable");
      } else {
         return var1.toByteArray();
      }
   }

   private void awaitFullWall(long var1) throws InterruptedException {
      long var3 = System.currentTimeMillis() + 5000L;

      while (var1 == this.I11l1lI1llIl1II1l1I1llII.get() && System.currentTimeMillis() < var3) {
         AutoCapcha.l1I1IlllIlI var5 = this.IlIll1111I1l1I1lII1();
         if (var5 == null || var5.tiles() >= var5.cols() * var5.rows()) {
            return;
         }

         Thread.sleep(250L);
      }
   }

   private int[] cloneBuffer(int var1) {
      synchronized (this.lIl1lll1II1ll11Il111) {
         int[] var3 = this.IlI11Ill1IIllI11I1lll1l.get(var1);
         return var3 == null ? null : (int[])var3.clone();
      }
   }

   private static boolean isUniform(int[] var0) {
      int var1 = var0[0];

      for (int var5 : var0) {
         if (var5 != var1) {
            return false;
         }
      }

      return true;
   }

   private AutoCapcha.II1Il11l111II11IIl lIllIl1I11III1lI() {
      ClientPlayNetworkHandler var1 = MinecraftClient.getInstance().getNetworkHandler();
      return var1 == null ? null : new AutoCapcha.II1Il11l111II11IIl(var1, "main");
   }

   public static final class II1Il11l111II11IIl {
      private final ClientPlayNetworkHandler lIII11l1IIllIl11l1l1l11l1lI;
      private final String IlIIl1lI;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private float isConnected() {
         return 0.0F;
      }

      public String label() {
         return this.IlIIl1lI;
      }

      private II1Il11l111II11IIl(ClientPlayNetworkHandler var1, String var2) {
         this.lIII11l1IIllIl11l1l1l11l1lI = var1;
         this.IlIIl1lI = var2;
      }

      private boolean isConnected_R1() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.lIII11l1IIllIl11l1l1l11l1lI != null && this.lIII11l1IIllIl11l1l1l11l1lI.getConnection().isOpen();
         }
      }

      public ClientPlayNetworkHandler lll1II1lI1II11IlIlI() {
         return this.lIII11l1IIllIl11l1l1l11l1lI;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "mainHandler=" + this.lIII11l1IIllIl11l1l1l11l1lI + ", " + "label=" + this.IlIIl1lI + "]";
      }
   }

   public static final class l1I1IlllIlI {
      private final BufferedImage II1llI1l1IllII1lI111l1111I;
      private final int lllIl1lIII1lI1l;
      private final int lIl1l1lIllI1IIlll11l1;
      private final int lllI1Il11lIlIl11l11lI111I1;
      private final int l11IIIl;
      private static final int __avt = 23070;

      public BufferedImage image() {
         return this.II1llI1l1IllII1lI111l1111I;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "image=" + this.II1llI1l1IllII1lI111l1111I + ", " + "hash=" + this.lllIl1lIII1lI1l + ", " + "cols=" + this.lIl1l1lIllI1IIlll11l1 + ", " + "rows=" + this.lllI1Il11lIlIl11l11lI111I1 + ", " + "tiles=" + this.l11IIIl + "]";
      }

      public int hash() {
         return this.lllIl1lIII1lI1l;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private l1I1IlllIlI(BufferedImage var1, int var2, int var3, int var4, int var5) {
         this.II1llI1l1IllII1lI111l1111I = var1;
         this.lllIl1lIII1lI1l = var2;
         this.lIl1l1lIllI1IIlll11l1 = var3;
         this.lllI1Il11lIlIl11l11lI111I1 = var4;
         this.l11IIIl = var5;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.II1llI1l1IllII1lI111l1111I, this.lllIl1lIII1lI1l, this.lIl1l1lIllI1IIlll11l1, this.lllI1Il11lIlIl11l11lI111I1, this.l11IIIl);
      }

      public int cols() {
         return this.lIl1l1lIllI1IIlll11l1;
      }

      public int tiles() {
         return this.l11IIIl;
      }

      public int rows() {
         return this.lllI1Il11lIlIl11l11lI111I1;
      }

      public final void hg1hdr() {
      }
   }
}
