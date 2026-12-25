package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.runtime.ObjectMethods;
import java.net.InetAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.style.ZenithStyle;

public final class IIIlIlI1llI1I11lIlIlllIIII1III {
   private static final HttpClient IlIIl1lI11Il = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).followRedirects(Redirect.NEVER).build();
   private static final long llIIIl11lIl1III1IIl1 = 2097152L;
   private static final int IllI11Il1ll1Il = 30;
   private static final int ll1l111ll1II11lI1IlI = 120;
   private static final int I1lIIIII1I1 = 2048;
   private static final Map<org.zenith.base.scripting.IllI1l1l1, Deque<Long>> l11111IlI = new ConcurrentHashMap<>();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, Deque<Long>> l1IIllIIlI111IlllIllI = new ConcurrentHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   static Scriptable MojangApi(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1);
      var2.II1Il11l111II11IIl(
         "send",
         var1x -> {
            MinecraftClient var2x = MinecraftClient.getInstance();
            if (var2x.player != null && var2x.getNetworkHandler() != null) {
               ClientPlayNetworkHandler var3 = var2x.getNetworkHandler();
               String var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "").toLowerCase(Locale.ROOT);
               if (var4.equals("chat") || var4.equals("command")) {
                  org.zenith.base.scripting.l1IIl11lI.lIll1Il1lll111l11l1I1llllI(var0, "chat");
                  String var5 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, "");
                  if (var5.isBlank() || var5.length() > 256) {
                     return false;
                  }

                  IIlI1lIlI1I1l1I11l1lII1IIlI.FriendPreferences(var0);
               }

               switch (var4) {
                  case "swing":
                     var3.sendPacket(
                        new HandSwingC2SPacket(
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, "main").equals("off") ? Hand.OFF_HAND : Hand.MAIN_HAND
                        )
                     );
                     break;
                  case "slot":
                     var3.sendPacket(
                        new UpdateSelectedSlotC2SPacket(Math.max(0, Math.min(8, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0))))
                     );
                     break;
                  case "sprint":
                     var3.sendPacket(
                        new ClientCommandC2SPacket(
                           var2x.player, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, true) ? Mode.START_SPRINTING : Mode.STOP_SPRINTING
                        )
                     );
                     break;
                  case "look":
                     var3.sendPacket(
                        new LookAndOnGround(
                           (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, var2x.player.getYaw()),
                           (float)Math.max(-90.0, Math.min(90.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, var2x.player.getPitch()))),
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, var2x.player.isOnGround()),
                           var2x.player.horizontalCollision
                        )
                     );
                     break;
                  case "ground":
                     var3.sendPacket(
                        new OnGroundOnly(
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, var2x.player.isOnGround()), var2x.player.horizontalCollision
                        )
                     );
                     break;
                  case "swap_hands":
                     var3.sendPacket(new PlayerActionC2SPacket(Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN));
                     break;
                  case "drop":
                     var3.sendPacket(
                        new PlayerActionC2SPacket(
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, false) ? Action.DROP_ALL_ITEMS : Action.DROP_ITEM,
                           BlockPos.ORIGIN,
                           Direction.DOWN
                        )
                     );
                     break;
                  case "release_use":
                     var3.sendPacket(new PlayerActionC2SPacket(Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, Direction.DOWN));
                     break;
                  case "close":
                     var3.sendPacket(new CloseHandledScreenC2SPacket(var2x.player.currentScreenHandler.syncId));
                     break;
                  case "chat":
                     var3.sendChatMessage(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, ""));
                     break;
                  case "command":
                     var3.sendChatCommand(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, "").replaceFirst("^/", ""));
                     break;
                  default:
                     throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI(
                        "packets.send: swing, slot, sprint, look, ground, swap_hands, drop, release_use, close, chat, command"
                     );
               }

               return true;
            } else {
               return false;
            }
         }
      );
      var2.II1Il11l111II11IIl(
         "names",
         var1x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(
            var1, List.of("swing", "slot", "sprint", "look", "ground", "swap_hands", "drop", "release_use", "close", "chat", "command")
         )
      );
      return var2.ll11Il1II1III1lIll11ll11lIIl();
   }

   static Scriptable Animation(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1);
      var2.II1Il11l111II11IIl(
         "list",
         var1x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(
            var1, new ArrayList<>(org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().getItems())
         )
      );
      var2.II1Il11l111II11IIl(
         "is",
         var0x -> org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
            .l1IIIIl1lII1IlIIIll1()
            .l1l1I1I1II1Il1l1lI(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, ""))
      );
      var2.II1Il11l111II11IIl("add", var1x -> {
         org.zenith.base.scripting.l1IIl11lI.lIll1Il1lll111l11l1I1llllI(var0, "friends");
         String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "").strip();
         if (!var2x.matches("[A-Za-z0-9_]{2,16}")) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("ник: 2-16 символов, латиница, цифры и _");
         }

         IIIIlIllI1111I1lIl var3 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1();
         if (!var3.l1l1I1I1II1Il1l1lI(var2x)) {
            var3.add(var2x);
            var3.save();
         }

         return null;
      });
      var2.II1Il11l111II11IIl(
         "remove",
         var1x -> {
            org.zenith.base.scripting.l1IIl11lI.lIll1Il1lll111l11l1I1llllI(var0, "friends");
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
               .l1IIIIl1lII1IlIIIll1()
               .llI11Il1II1ll1I1IIIII11(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, ""));
            return null;
         }
      );
      return var2.ll11Il1II1III1lIll11ll11lIIl();
   }

   static Scriptable I1l11IIlIIIll1l1lI1II(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2) {
      ConcurrentHashMap var3 = new ConcurrentHashMap();
      String var4 = Il1lI1l1I1II1I1IIIllI(var0);
      Runnable var5 = EventManager.main()
         .subscribe(
            lIllll1l1II1Il1Il.class,
            (byte)2,
            (var5x, var6x) -> {
               I111IIll11l.lIll1Il1lll111l11l1I1llllI var7 = ((lIllll1l1II1Il1Il)var6x).lllIII1IIl111l111lI();
               if (var7.kind() == 50 && var0.isRunning()) {
                  JsonObject var8 = var7.lIll1II1l111IIIIII1l();
                  String var9 = var8.has("s") ? var8.get("s").getAsString() : "";
                  String var10 = var8.has("c") ? var8.get("c").getAsString() : "";
                  if (var9.equals(var4)) {
                     List var11 = (List)var3.get(var10);
                     if (var11 != null && !var11.isEmpty()) {
                        String var12 = var8.has("range") ? var8.get("range").getAsString() : "null";
                        MinecraftClient.getInstance()
                           .execute(
                              () -> {
                                 Object var6xx;
                                 try {
                                    var6xx = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, JsonParser.parseString(var12));
                                 } catch (RuntimeException var10x) {
                                    var6xx = var12;
                                 }

                                 ScriptableObject var7x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
                                    .l1I1IlllIlI("uid", (double)var7.uid())
                                    .l1I1IlllIlI("name", var7.username())
                                    .ll11Il1II1III1lIll11ll11lIIl();

                                 for (Function var9x : var11) {
                                    var1.II1Il11l111II11IIl(var0, var9x, var6xx, var7x);
                                 }
                              }
                           );
                     }
                  }
               }
            }
         );
      var0.II1Il11l111II11IIl(var5::run);
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var6 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var6.II1Il11l111II11IIl(
         "on",
         var2x -> {
            Function var3x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var2x, 1);
            String var4x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, "default");
            if (var4x.length() > 64) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("имя канала длиннее 64 символов");
            }

            List var5x = var3.computeIfAbsent(var4x, var0xx -> new CopyOnWriteArrayList());
            if (var5x.size() >= 32) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("больше 32 обработчиков на канал");
            }

            var5x.add(var3x);
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
               .II1Il11l111II11IIl("off", var2xx -> var5x.remove(var3x))
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      var6.II1Il11l111II11IIl("off", var1x -> {
         List var2x = (List)var3.remove(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "default"));
         return var2x != null;
      });
      var6.II1Il11l111II11IIl("send", var2x -> {
         CloudManager var3x = cloud();
         if (var3x == null || !var3x.ll1l1111ll1llII11llI11llIIII1()) {
            return false;
         }

         if (!II1Il11l111II11IIl(l1IIllIIlI111IlllIllI, var0, 120)) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("больше 120 сообщений в минуту");
         }

         String var4x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(org.zenith.base.scripting.l1I1IlllIlI.arg(var2x, 1), 0).toString();
         if (var4x.length() > 2048) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("сообщение больше 2048 символов");
         }

         JsonObject var5x = new JsonObject();
         String var6x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, "default");
         if (var6x.length() > 64) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("имя канала длиннее 64 символов");
         }

         var5x.addProperty("s", var4);
         var5x.addProperty("c", var6x);
         var5x.addProperty("range", var4x);
         Object var7 = org.zenith.base.scripting.l1I1IlllIlI.arg(var2x, 2);
         if (org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var7)) {
            var5x.addProperty("to", "party");
         } else if (var7 instanceof Number var8) {
            var5x.addProperty("to", String.valueOf(var8.longValue()));
         } else {
            var5x.addProperty("to", org.zenith.base.scripting.l1I1IlllIlI.Animation(var7));
         }

         var3x.social().MojangApi(var5x);
         return true;
      });
      var6.II1Il11l111II11IIl("online", var0x -> {
         CloudManager var1x = cloud();
         return var1x != null && var1x.ll1l1111ll1llII11llI11llIIII1();
      });
      var6.II1Il11l111II11IIl(
         "reset",
         var1x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
            .l1I1IlllIlI("uid", (double)CloudManager.accountUid())
            .l1I1IlllIlI("name", CloudManager.accountName())
            .ll11Il1II1III1lIll11ll11lIIl()
      );
      return var6.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static boolean II1Il11l111II11IIl(Map<org.zenith.base.scripting.IllI1l1l1, Deque<Long>> var0, org.zenith.base.scripting.IllI1l1l1 var1, int var2) {
      if (__avt == 23070) {
         Deque var3 = var0.computeIfAbsent(var1, var0x -> new ArrayDeque());
         long var4 = System.currentTimeMillis();
         synchronized (var3) {
            while (!var3.isEmpty() && var4 - var3.peekFirst() > 60000L) {
               var3.pollFirst();
            }

            if (var3.size() >= var2) {
               return false;
            }

            var3.addLast(var4);
            return true;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   static Scriptable Ill111IlI11l(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1);
      var2.II1Il11l111II11IIl("list", var1x -> {
         ArrayList var2x = new ArrayList();
         File var3 = ConfigManager.I1lIIl1I1l11l1IlIIII11lIlIll1;
         File[] var4 = var3 == null ? null : var3.listFiles();
         if (var4 != null) {
            for (File var8 : var4) {
               String var9 = var8.getName();
               int var10 = var9.lastIndexOf(46);
               if (var8.isFile() && var10 > 0) {
                  var2x.add(var9.substring(0, var10));
               }
            }
         }

         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2x);
      });
      var2.II1Il11l111II11IIl("load", var1x -> {
         org.zenith.base.scripting.l1IIl11lI.lIll1Il1lll111l11l1I1llllI(var0, "configs");
         String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "");
         if (var2x.matches("[\\p{L}\\p{N} _.-]{1,64}") && !var2x.contains("..")) {
            return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().lII11l11I1lIl11II11II1Il1lll(var2x);
         } else {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("неверное имя конфига");
         }
      });
      return var2.ll11Il1II1III1lIll11ll11lIIl();
   }

   static void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, String var1, long var2, BiConsumer<byte[], String> var4) {
      II1Il11l111II11IIl(var0, "GET", var1, null, Map.of(), var2, (var1x, var2x) -> {
         if (var2x != null) {
            var4.accept(null, var2x);
         } else if (var1x.ll1I1IllIII111l1lllIIll() / 100 != 2) {
            var4.accept(null, "сервер ответил " + var1x.ll1I1IllIII111l1lllIIll());
         } else {
            var4.accept(var1x.l1lI1IIllIIl(), null);
         }
      });
   }

   static boolean II1Il11l111II11IIl(InetAddress var0) {
      if (!var0.isLoopbackAddress() && !var0.isSiteLocalAddress() && !var0.isLinkLocalAddress() && !var0.isAnyLocalAddress() && !var0.isMulticastAddress()) {
         byte[] var1 = var0.getAddress();
         if (var1.length == 16) {
            boolean var2 = true;

            for (int var3 = 0; var3 < 10; var3++) {
               if (var1[var3] != 0) {
                  var2 = false;
               }
            }

            if (var2 && (var1[10] & 255) == 255 && (var1[11] & 255) == 255) {
               var1 = new byte[]{var1[12], var1[13], var1[14], var1[15]};
            } else {
               int var5 = var1[0] & 255;
               if ((var5 & 254) == 252) {
                  return true;
               }

               if (var5 == 32 && (var1[1] & 255) == 1 && (var1[2] & 255) == 13 && (var1[3] & 255) == 184) {
                  return true;
               }

               if (var5 != 0 || (var1[1] & 255) != 100 || (var1[2] & 255) != 255 || (var1[3] & 255) != 155) {
                  return false;
               }

               var1 = new byte[]{var1[12], var1[13], var1[14], var1[15]};
            }
         }

         int var4 = var1[0] & 255;
         int var6 = var1[1] & 255;
         return var4 == 0
            || var4 == 10
            || var4 == 127
            || var4 >= 224
            || var4 == 100 && (var6 & 192) == 64
            || var4 == 169 && var6 == 254
            || var4 == 172 && (var6 & 240) == 16
            || var4 == 192 && var6 == 168
            || var4 == 192 && var6 == 0 && (var1[2] & 255) == 0
            || var4 == 198 && (var6 & 254) == 18;
      } else {
         return true;
      }
   }

   private static Scriptable II1Il11l111II11IIl(Scriptable var0, IIIlIlI1llI1I11lIlIlllIIII1III.II1Il11l111II11IIl var1) {
      String var2 = new String(var1.l1lI1IIllIIl(), StandardCharsets.UTF_8);
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      var1.llI11II11lI1IllIllIIIIIlI1l1l().forEach((var1x, var2x) -> {
         if (var1x != null && !var2x.isEmpty()) {
            var3.l1I1IlllIlI(var1x.toLowerCase(Locale.ROOT), var2x.get(0));
         }
      });
      return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
         .l1I1IlllIlI("status", (double)var1.ll1I1IllIII111l1lllIIll())
         .l1I1IlllIlI("ok", var1.ll1I1IllIII111l1lllIIll() / 100 == 2)
         .l1I1IlllIlI("body", var2)
         .l1I1IlllIlI("headers", var3.ll11Il1II1III1lIll11ll11lIIl())
         .II1Il11l111II11IIl("json", var2x -> {
            try {
               return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, JsonParser.parseString(var2));
            } catch (RuntimeException var4) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("ответ не JSON");
            }
         })
         .ll11Il1II1III1lIll11ll11lIIl();
   }

   static void II1Il11l111II11IIl(
      org.zenith.base.scripting.IllI1l1l1 var0,
      String var1,
      String var2,
      byte[] var3,
      Map<String, String> var4,
      long var5,
      BiConsumer<IIIlIlI1llI1I11lIlIlllIIII1III.II1Il11l111II11IIl, String> var7
   ) {
      URI var8 = l1I1IIl111Il1l1l(var0, var2);
      if (!II1Il11l111II11IIl(l11111IlI, var0, 30)) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("больше 30 запросов в минуту");
      }

      Thread.ofPlatform()
         .daemon(true)
         .name("zenith-script-http")
         .start(
            () -> {
               try {
                  II1Il11l111II11IIl(var8);
                  Builder var8x = HttpRequest.newBuilder(var8).timeout(Duration.ofSeconds(15L)).header("User-Agent", "ZenithScript/" + var0.getId());
                  int var9 = 0;

                  for (Entry var11 : var4.entrySet()) {
                     String var12 = ((String)var11.getKey()).toLowerCase(Locale.ROOT);
                     if (!var12.equals("host")
                        && !var12.equals("cookie")
                        && !var12.startsWith("proxy")
                        && !var12.equals("connection")
                        && !var12.startsWith("x-forwarded")
                        && !var12.equals("forwarded")
                        && !var12.equals("x-real-ip")) {
                        var9++;
                        if (var9 <= 32 && ((String)var11.getKey()).length() <= 64 && ((String)var11.getValue()).length() <= 4096) {
                           try {
                              var8x.header((String)var11.getKey(), (String)var11.getValue());
                           } catch (IllegalArgumentException var16) {
                           }
                        }
                     }
                  }

                  var8x.method(var1, var3 == null ? BodyPublishers.noBody() : BodyPublishers.ofByteArray(var3));
                  HttpResponse var19 = IlIIl1lI11Il.send(var8x.build(), BodyHandlers.ofInputStream());

                  byte[] var20;
                  try (InputStream var21 = (InputStream)var19.body()) {
                     var20 = var21.readNBytes((int)var5 + 1);
                  }

                  if (var20.length > var5) {
                     var7.accept(null, "ответ больше " + var5 / 1024L + " КБ");
                     return;
                  }

                  var7.accept(new IIIlIlI1llI1I11lIlIlllIIII1III.II1Il11l111II11IIl(var19.statusCode(), var20, var19.headers().map()), null);
               } catch (Exception var18) {
                  var7.accept(null, var18.getMessage() == null ? var18.getClass().getSimpleName() : var18.getMessage());
               }
            }
         );
   }

   static Scriptable Ill111IlI11l(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      BiFunction var4 = (var3x, var4x) -> {
         String var5 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, 0, "");
         byte var6 = 1;
         byte[] var7 = null;
         HashMap var8 = new HashMap();
         if (!var3x.equals("GET") && !var3x.equals("DELETE")) {
            Object var9 = org.zenith.base.scripting.l1I1IlllIlI.arg(var4x, 1);
            if (var9 instanceof Scriptable var10 && !(var9 instanceof Function)) {
               var7 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var10, 0).toString().getBytes(StandardCharsets.UTF_8);
               var8.put("Content-Type", "application/json");
            } else if (!org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var9)) {
               var7 = org.zenith.base.scripting.l1I1IlllIlI.Animation(var9).getBytes(StandardCharsets.UTF_8);
            }

            var6 = 2;
         }

         Function var20;
         if (org.zenith.base.scripting.l1I1IlllIlI.arg(var4x, var6) instanceof Function var11) {
            var20 = var11;
         } else {
            Scriptable var12 = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var4x, var6);
            if (var12 != null && org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var12, "headers") instanceof Scriptable var14) {
               for (Object var18 : var14.getIds()) {
                  var8.put(String.valueOf(var18), org.zenith.base.scripting.l1I1IlllIlI.Animation(var14.get(String.valueOf(var18), var14)));
               }
            }

            var20 = org.zenith.base.scripting.l1I1IlllIlI.IllI1l1l1(var4x, var6 + 1);
         }

         Function var21 = var20;
         II1Il11l111II11IIl(var0, var3x, var5, var7, var8, 2097152L, (var4xx, var5x) -> MinecraftClient.getInstance().execute(() -> {
            if (var0.isRunning() && var21 != null) {
               if (var5x != null) {
                  var1.II1Il11l111II11IIl(var0, var21, null, var5x);
               } else {
                  var1.II1Il11l111II11IIl(var0, var21, II1Il11l111II11IIl(var2, var4xx), null);
               }
            }
         }));
         return null;
      };
      var3.II1Il11l111II11IIl("get", var1x -> var4.apply("GET", var1x));
      var3.II1Il11l111II11IIl("post", var1x -> var4.apply("POST", var1x));
      var3.II1Il11l111II11IIl("put", var1x -> var4.apply("PUT", var1x));
      var3.II1Il11l111II11IIl("delete", var1x -> var4.apply("DELETE", var1x));
      var3.II1Il11l111II11IIl(
         "domains", var2x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, new ArrayList<>(var0.I1II1Il1l1ll11IlIII1IIl1IlIlI()))
      );
      var3.II1Il11l111II11IIl(
         "webhook",
         var2x -> {
            String var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, "");
            JsonObject var4x = new JsonObject();
            var4x.addProperty("content", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 1, ""));
            var4x.addProperty("username", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 2, "Zenith"));
            II1Il11l111II11IIl(
               var0,
               "POST",
               var3x,
               var4x.toString().getBytes(StandardCharsets.UTF_8),
               Map.of("Content-Type", "application/json"),
               65536L,
               (var2xx, var3xx) -> {
                  if (var3xx != null) {
                     MinecraftClient.getInstance().execute(() -> var1.II1Il11l111II11IIl(var0, "warn", "webhook: " + var3xx));
                  }
               }
            );
            return null;
         }
      );
      return var3.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void II1Il11l111II11IIl(URI var0) throws IOException {
      String var1 = var0.getHost().toLowerCase(Locale.ROOT);
      if (!var1.equals("localhost") && !var1.endsWith(".localhost") && !var1.endsWith(".local") && !var1.endsWith(".internal")) {
         InetAddress[] var2 = InetAddress.getAllByName(var1);
         if (var2.length == 0) {
            throw new IOException("адрес не найден");
         }

         for (InetAddress var6 : var2) {
            if (II1Il11l111II11IIl(var6)) {
               throw new IOException("запросы в локальную сеть запрещены");
            }
         }
      } else {
         throw new IOException("запросы в локальную сеть запрещены");
      }
   }

   static String Il1lI1l1I1II1I1IIIllI(org.zenith.base.scripting.IllI1l1l1 var0) {
      lIlI1I111IIlI11I1I1l.IllI1l1l1 var1 = lIlI1I111IIlI11I1I1l.lIl11I1111lIll1lIll(var0);
      return var1 != null ? "m:" + var1.llIllll1I1I11IIII1II11Il() : "tracers:" + var0.getId();
   }

   private static org.zenith.utility.render.display.base.MojangApi II1Il11l111II11IIl(
      org.zenith.utility.render.display.base.Animation var0,
      int var1,
      int var2,
      String var3,
      String var4,
      MenuGlyph var5,
      TextBox var6,
      String var7,
      MenuGlyph var8,
      Runnable var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      ZenithStyle var15
   ) {
      return null;
   }

   static URI l1I1IIl111Il1l1l(org.zenith.base.scripting.IllI1l1l1 var0, String var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      URI var2;
      try {
         var2 = URI.create(var1.strip());
      } catch (IllegalArgumentException var8) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("неверный адрес: " + var1);
      }

      String var3 = var2.getScheme() == null ? "" : var2.getScheme().toLowerCase(Locale.ROOT);
      if (!var3.equals("https") && !var3.equals("http")) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("разрешены только http и https");
      }

      String var4 = var2.getHost() == null ? "" : var2.getHost().toLowerCase(Locale.ROOT);
      if (var4.isEmpty()) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("в адресе нет хоста");
      }

      boolean var5 = false;

      for (String var7 : var0.I1II1Il1l1ll11IlIII1IIl1IlIlI()) {
         if (var4.equals(var7) || var4.endsWith("." + var7)) {
            var5 = true;
            break;
         }
      }

      if (!var5) {
         if (!var0.l1lIl1IIlII11lIlII11IlII().isEmpty()) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI(
               "в // @net есть недопустимые записи "
                  + var0.l1lIl1IIlII11lIlII11IlII()
                  + " — укажи полный домен сайта, например api.example.com, а не зону вроде com"
            );
         } else {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("домен " + var4 + " не объявлен: добавь в шапку скрипта строку // @net " + var4);
         }
      } else if (var2.getUserInfo() != null) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("логин и пароль в адресе запрещены");
      } else {
         return var2;
      }
   }

   private static CloudManager cloud() {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI() == null ? null : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().FriendPreferences();
   }

   private IIIlIlI1llI1I11lIlIlllIIII1III() {
   }

   public static final class II1Il11l111II11IIl {
      private final int IlIll1l1lI111Il11;
      private final byte[] llIlIIl11ll1Illll11;
      private final Map<String, List<String>> Illl1lI1Il11IIlI11lIl11l1ll;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IlIll1l1lI111Il11, this.llIlIIl11ll1Illll11, this.Illl1lI1Il11IIlI11lIl11l1ll);
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "status=" + this.IlIll1l1lI111Il11 + ", " + "body=" + this.llIlIIl11ll1Illll11 + ", " + "headers=" + this.Illl1lI1Il11IIlI11lIl11l1ll + "]";
      }

      public Map<String, List<String>> llI11II11lI1IllIllIIIIIlI1l1l() {
         return this.Illl1lI1Il11IIlI11lIl11l1ll;
      }

      public int ll1I1IllIII111l1lllIIll() {
         return this.IlIll1l1lI111Il11;
      }

      II1Il11l111II11IIl(int var1, byte[] var2, Map<String, List<String>> var3) {
         this.IlIll1l1lI111Il11 = var1;
         this.llIlIIl11ll1Illll11 = var2;
         this.Illl1lI1Il11IIlI11lIl11l1ll = var3;
      }

      public byte[] l1lI1IIllIIl() {
         return this.llIlIIl11ll1Illll11;
      }
   }
}
