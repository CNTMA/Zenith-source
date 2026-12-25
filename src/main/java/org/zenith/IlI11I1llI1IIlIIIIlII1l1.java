package org.zenith;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerArray;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.text.Text;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.zenith.base.scripting.ScriptModule;

public final class IlI11I1llI1IIlIIIIlII1l1 {
   public static final String[] l1IllIlIII1IIl11ll1Illl1llll = new String[]{
      "Module",
      "events",
      "settings",
      "player",
      "world",
      "client",
      "mc",
      "input",
      "rotation",
      "render",
      "render3d",
      "Color",
      "storage",
      "console",
      "print",
      "chat",
      "include",
      "setTimeout",
      "setInterval",
      "clearTimeout",
      "clearInterval",
      "Timer",
      "script",
      "keys",
      "commands",
      "hooks",
      "requireApi",
      "sound",
      "image",
      "particles",
      "waypoints",
      "ui",
      "pathfind",
      "camera",
      "http",
      "cloud",
      "packets",
      "exports",
      "require",
      "i18n",
      "anim",
      "util",
      "ai",
      "server",
      "combat",
      "containers",
      "schematic",
      "crosshair",
      "music",
      "debug",
      "profile",
      "test",
      "assert"
   };
   private static final AtomicIntegerArray IIl11l11lll1I = new AtomicIntegerArray(org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.values().length);
   private static final int __avt = __aetherealVaultGate();

   private static ModuleCategory I1IIl1lllI1111I1ll(String var0) {
      return switch (var0.toLowerCase(Locale.ROOT)) {
         case "combat" -> ModuleCategory.COMBAT;
         case "movement" -> ModuleCategory.MOVEMENT;
         case "render", "visuals", "visual" -> ModuleCategory.RENDER;
         case "player", "pve" -> ModuleCategory.PLAYER;
         default -> ModuleCategory.MISC;
      };
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static boolean IllI1l1l1(org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1 var0) {
      if (__avt == 23070) {
         return IIl11l11lll1I.get(var0.ordinal()) > 0;
      } else {
         throw new IllegalStateException();
      }
   }

   public static Map<String, Setting> Il11I1lI1llll1I1111ll(org.zenith.base.scripting.IllI1l1l1 var0) {
      return var0.I11I11II1I111llIIII11llIIl1l1l();
   }

   private static void II1Il11l111II11IIl(
      org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1, Scriptable var2, String var3, Set<String> var4
   ) {
      if (var1.l1I1l1lIlIl1l1IlI1l11l() == null) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("include доступен только скриптам-папкам");
      }

      if (!var3.toLowerCase(Locale.ROOT).endsWith(".deathMinutes")) {
         var3 = var3 + ".deathMinutes";
      }

      Path var5 = var1.I1lllI11lI1I11Il1Il11I11().getParent().toAbsolutePath().normalize();
      Path var6 = var5.resolve(var3).toAbsolutePath().normalize();
      Path var7 = var1.l1I1l1lIlIl1l1IlI1l11l().toAbsolutePath().normalize();
      if (var6.startsWith(var7) && Files.isRegularFile(var6)) {
         String var8 = var6.toString();
         if (var4.add(var8)) {
            if (var4.size() > 64) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("больше 64 подключённых файлов");
            }

            String var9;
            try {
               var9 = var0.CloudPresence(var6);
            } catch (Exception var12) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("не удалось прочитать " + var3);
            }

            String var10 = var1.getId() + "/" + var7.relativize(var6).toString().replace('\\', '/');
            Context var11 = Context.getCurrentContext();
            var11.compileString(var9, var10, 1, null).exec(var11, var2);
         }
      } else {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("файл не найден: " + var3);
      }
   }

   public static void II1Il11l111II11IIl(org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1, ScriptableObject var2) {
      IIlI1lIlI1I1l1I11l1lII1IIlI.IllI1l1l1(var1, var2);
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var2);
      var3.l1I1IlllIlI("events", l1l1Il1Il1l11II.II1Il11l111II11IIl(var0, var1, var2));
      var3.l1I1IlllIlI("player", IIlI1lIlI1I1l1I11l1lII1IIlI.l1lll11l1l(var1, var2));
      var3.l1I1IlllIlI("world", IIlI1lIlI1I1l1I11l1lII1IIlI.l1IIl11lI(var2));
      var3.l1I1IlllIlI("client", IIlI1lIlI1I1l1I11l1lII1IIlI.l1lll11l1l(var1, var0, var2));
      var3.l1I1IlllIlI("mc", IIlI1lIlI1I1l1I11l1lII1IIlI.I1lIIII1III1lIlIl1l(var2));
      var3.l1I1IlllIlI("input", IIlI1lIlI1I1l1I11l1lII1IIlI.lIIl11l111lIIl1ll(var1, var2));
      var3.l1I1IlllIlI("rotation", IIlI1lIlI1I1l1I11l1lII1IIlI.l1IIl11lI(var1, var2));
      var3.l1I1IlllIlI("render", Ill1lI1l1IlI1ll1llll.I1I1lI111lII1(var1, var0, var2));
      var3.l1I1IlllIlI("render3d", Ill1lI1l1IlI1ll1llll.lIll1Il1lll111l11l1I1llllI(var2));
      var3.l1I1IlllIlI("Color", Ill1lI1l1IlI1ll1llll.lIIIlI1III1(var2));
      var3.l1I1IlllIlI("hooks", Il11II1lIl1II1l1IIlI.II1Il11l111II11IIl(var0, var1, var2));
      I1IIl1lllI1111I1ll.l1IIl11lI(var1, var2, (ScriptableObject)var2.get("world", var2));
      I1IIl1lllI1111I1ll.lIIl11l111lIIl1ll(var2, (ScriptableObject)var2.get("player", var2));
      l1lIII1I1l.II1Il11l111II11IIl(var1, var0, var2, (ScriptableObject)var2.get("render", var2));
      l1lIII1I1l.l1I1IlllIlI(var2, (ScriptableObject)var2.get("render3d", var2));
      org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, (ScriptableObject)var2.get("client", var2))
         .l1I1IlllIlI("friends", IIIlIlI1llI1I11lIlIlllIIII1III.Animation(var1, var2))
         .l1I1IlllIlI("configs", IIIlIlI1llI1I11lIlIlllIIII1III.Ill111IlI11l(var1, var2));
      var3.l1I1IlllIlI("sound", l1Ill1lI1Il1IllIIIIllI1.Animation(var1, var0, var2));
      var3.l1I1IlllIlI("image", l1Ill1lI1Il1IllIIIIllI1.MojangApi(var1, var0, var2));
      var3.l1I1IlllIlI("particles", l1lIII1I1l.l1I1IlllIlI(var1, var0, var2));
      var3.l1I1IlllIlI("waypoints", l1lIII1I1l.l1I1IlllIlI(var1, var2));
      var3.l1I1IlllIlI("ui", l1lIII1I1l.IllI1l1l1(var1, var0, var2));
      var3.l1I1IlllIlI("pathfind", I1IIl1lllI1111I1ll.I1l11IIlIIIll1l1lI1II(var1, var2));
      var3.l1I1IlllIlI("camera", I1IIl1lllI1111I1ll.I1I1lI111lII1(var1, var2));
      var3.l1I1IlllIlI("http", IIIlIlI1llI1I11lIlIlllIIII1III.Ill111IlI11l(var1, var0, var2));
      var3.l1I1IlllIlI("cloud", IIIlIlI1llI1I11lIlIlllIIII1III.I1l11IIlIIIll1l1lI1II(var1, var0, var2));
      var3.l1I1IlllIlI("packets", IIIlIlI1llI1I11lIlIlllIIII1III.MojangApi(var1, var2));
      ll1IlIIIII11l.IllI1l1l1(var2, (ScriptableObject)var2.get("world", var2));
      ll1IlIIIII11l.l1I1IlllIlI(var1, var2, (ScriptableObject)var2.get("player", var2));
      ll1IlIIIII11l.IllI1l1l1(var1, var2, (ScriptableObject)((ScriptableObject)var2.get("player", var2)).get("inventory", var2));
      ll1IlIIIII11l.II1Il11l111II11IIl(var1, var2, (ScriptableObject)var2.get("pathfind", var2));
      var3.l1I1IlllIlI("server", ll1IlIIIII11l.MojangApi(var2));
      var3.l1I1IlllIlI("combat", ll1IlIIIII11l.Animation(var2));
      var3.l1I1IlllIlI("containers", ll1IlIIIII11l.l1IIl11lI(var1, var0, var2));
      var3.l1I1IlllIlI("schematic", ll1IlIIIII11l.I1lIIII1III1lIlIl1l(var1, var0, var2));
      I1lIlIIIII11IllIl.l1lll11l1l(var1, var0, var2, (ScriptableObject)var2.get("ui", var2));
      I1lIlIIIII11IllIl.l1lll11l1l(var1, var2, (ScriptableObject)var2.get("render3d", var2));
      I1lIlIIIII11IllIl.l1lll11l1l(var2, (ScriptableObject)var2.get("render", var2));
      I1lIlIIIII11IllIl.lIIl11l111lIIl1ll(var1, var2, (ScriptableObject)var2.get("player", var2));
      l111lIl1l11lll11Ill11Il1111II1.II1Il11l111II11IIl(var0, var1, var2);
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      JsonObject var5 = var0.I1lIIII1III1lIlIl1l(var1);
      I1llI11ll1.II1Il11l111II11IIl(var4, var1, var0, var2, I1llI11ll1.II1Il11l111II11IIl(var1, var5));
      var3.l1I1IlllIlI("settings", var4.ll11Il1II1III1lIll11ll11lIIl());
      var3.II1Il11l111II11IIl("Module", var3x -> l1I1IlllIlI(var0, var1, (Scriptable)var2, var3x));
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var6 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var6.II1Il11l111II11IIl("log", var2x -> {
         var0.II1Il11l111II11IIl(var1, "info", IIIlIIllI1I1lI111I11lIl1lIIl(var2x));
         return null;
      });
      var6.II1Il11l111II11IIl("info", var2x -> {
         var0.II1Il11l111II11IIl(var1, "info", IIIlIIllI1I1lI111I11lIl1lIIl(var2x));
         return null;
      });
      var6.II1Il11l111II11IIl("warn", var2x -> {
         var0.II1Il11l111II11IIl(var1, "warn", IIIlIIllI1I1lI111I11lIl1lIIl(var2x));
         return null;
      });
      var6.II1Il11l111II11IIl("error", var2x -> {
         var0.II1Il11l111II11IIl(var1, "error", IIIlIIllI1I1lI111I11lIl1lIIl(var2x));
         return null;
      });
      var3.l1I1IlllIlI("console", var6.ll11Il1II1III1lIll11ll11lIIl());
      var3.II1Il11l111II11IIl("print", var2x -> {
         var0.II1Il11l111II11IIl(var1, "info", IIIlIIllI1I1lI111I11lIl1lIIl(var2x));
         return null;
      });
      var3.II1Il11l111II11IIl("chat", var0x -> {
         if (l1II1lIIlII.mc().player != null) {
            l1II1lIIlII.mc().player.sendMessage(Text.literal(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "")), false);
         }

         return null;
      });
      ScriptableObject var7 = (ScriptableObject)ll1IlIIIII11l.lIIl11l111lIIl1ll(var1, var0, var2);
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var8 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(
         var2, (ScriptableObject)var2.get("chat", var2)
      );

      for (Object var12 : var7.getAllIds()) {
         var8.l1I1IlllIlI(String.valueOf(var12), var7.get(String.valueOf(var12), var7));
      }

      var3.II1Il11l111II11IIl(
         "setTimeout",
         var2x -> (double)var0.II1Il11l111II11IIl(
            var1,
            org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var2x, 0),
            (long)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 1, 0.0),
            false
         )
      );
      var3.II1Il11l111II11IIl(
         "setInterval",
         var2x -> (double)var0.II1Il11l111II11IIl(
            var1,
            org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var2x, 0),
            (long)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 1, 50.0),
            true
         )
      );
      var3.II1Il11l111II11IIl("clearTimeout", var2x -> {
         var0.II1Il11l111II11IIl(var1, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, -1));
         return null;
      });
      var3.II1Il11l111II11IIl("clearInterval", var2x -> {
         var0.II1Il11l111II11IIl(var1, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, -1));
         return null;
      });
      var3.II1Il11l111II11IIl("Timer", var1x -> IIl1IlII1III1IIl1IIl(var2));
      var3.II1Il11l111II11IIl("requireApi", var0x -> {
         int var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 1);
         if (var1x > 3) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("скрипту нужна версия API " + var1x + ", у клиента 3");
         } else {
            return 3.0;
         }
      });
      HashSet var13 = new HashSet();
      var3.II1Il11l111II11IIl("include", var4x -> {
         II1Il11l111II11IIl(var0, var1, var2, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, 0, ""), var13);
         return null;
      });
      var3.l1I1IlllIlI(
         "script",
         org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
            .l1I1IlllIlI("id", var1.getId())
            .l1I1IlllIlI("name", var1.PreRenderTickEvent())
            .l1I1IlllIlI("version", var1.IllIIlIl11llIIlIIl1())
            .l1I1IlllIlI("author", var1.III1ll11Il())
            .l1I1IlllIlI("api", 3.0)
            .ll11Il1II1III1lIll11ll11lIIl()
      );
      l111lIl1l11lll11Ill11Il1111II1.II1Il11l111II11IIl(var0, var1, var2, (ScriptableObject)var2.get("script", var2));
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var14 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var14.II1Il11l111II11IIl(
         "get",
         var2x -> {
            JsonElement var3x = var1.I1II11l1I11Illl11IIl1l1lIl1II()
               .IlIl1llI1II11lI111lIl1(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, ""));
            return var3x == null ? org.zenith.base.scripting.l1I1IlllIlI.arg(var2x, 1) : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var3x);
         }
      );
      var14.II1Il11l111II11IIl(
         "set",
         var1x -> {
            var1.I1II11l1I11Illl11IIl1l1lIl1II()
               .II1Il11l111II11IIl(
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, ""),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 1), 0)
               );
            return null;
         }
      );
      var14.II1Il11l111II11IIl("remove", var1x -> {
         var1.I1II11l1I11Illl11IIl1l1lIl1II().II1Il11l111II11IIl(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, ""), null);
         return null;
      });
      var14.II1Il11l111II11IIl(
         "keys", var2x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, new ArrayList<>(var1.I1II11l1I11Illl11IIl1l1lIl1II().IlI111l11II1()))
      );
      var14.II1Il11l111II11IIl("size", var1x -> (double)var1.I1II11l1I11Illl11IIl1l1lIl1II().size());
      var3.l1I1IlllIlI("storage", var14.ll11Il1II1III1lIll11ll11lIIl());
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var15 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var15.II1Il11l111II11IIl(
         "register",
         var2x -> {
            String var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, "").toLowerCase(Locale.ROOT).trim();
            if (!var3x.matches("[a-z0-9а-яё_-]{1,24}")) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("имя команды: 1-24 символа, буквы, цифры, _ и -");
            }

            if (!List.of("deathMinutes", "friend", "config", "bind", "binds", "macro", "help").contains(var3x)
               && !II1Il11l111II11IIl.l1I1IlllIlI().CloudAvatarApi().commandNames().contains(var3x)) {
               for (org.zenith.base.scripting.IllI1l1l1 var5x : var0.IIlIIll11ll1l11Il1l1I()) {
                  if (var5x != var1 && var5x.isRunning() && var5x.Il11lIlllI111I1l1111().containsKey(var3x)) {
                     throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("команда ." + var3x + " уже занята скриптом «" + var5x.PreRenderTickEvent() + "»");
                  }
               }

               if (var1.Il11lIlllI111I1l1111().size() >= 32 && !var1.Il11lIlllI111I1l1111().containsKey(var3x)) {
                  throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("у скрипта больше 32 команд");
               }

               var1.Il11lIlllI111I1l1111().put(var3x, org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var2x, 1));
               return null;
            } else {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("команда ." + var3x + " занята клиентом");
            }
         }
      );
      var3.l1I1IlllIlI("commands", var15.ll11Il1II1III1lIll11ll11lIIl());
      var3.l1I1IlllIlI("music", IIlI1I11II1l1l11Il.I1I1lI111lII1(var2));
      IIlI1I11II1l1l11Il.l1I1IlllIlI(var1, var0, var2, (ScriptableObject)var2.get("image", var2));
      IIlI1I11II1l1l11Il.IllI1l1l1(var1, var0, var2, (ScriptableObject)var2.get("sound", var2));
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var16 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var16.II1Il11l111II11IIl("code", var0x -> {
         String var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "").toLowerCase(Locale.ROOT);

         try {
            return (double)InputUtil.fromTranslationKey("key.keyboard." + var1x).getCode();
         } catch (RuntimeException var3x) {
            return -1.0;
         }
      });
      var16.II1Il11l111II11IIl("name", var0x -> {
         int var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, -1);
         return var1x < 0 ? "" : Type.KEYSYM.createFromCode(var1x).getLocalizedText().getString();
      });
      var3.l1I1IlllIlI("keys", var16.ll11Il1II1III1lIll11ll11lIIl());
      l1Il1IlI1IllIl1I.II1Il11l111II11IIl(var0, var1, var2);
   }

   private static Object l1I1IlllIlI(org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1, Scriptable var2, Object[] var3) {
      String var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3, 0, "").trim();
      if (!var4.isEmpty() && var4.length() <= 40) {
         Scriptable var5 = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var3, 1);
         ScriptModule var6 = var1.I1lI1IlIIllllll1l11IIIII().get(var4);
         if (var6 != null) {
            return II1Il11l111II11IIl(var0, var1, var2, var6);
         }

         if (var1.I1lI1IlIIllllll1l11IIIII().size() >= 32) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("у скрипта больше 32 модулей");
         }

         ModuleCategory var7 = I1IIl1lllI1111I1ll(
            var5 == null
               ? org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3, 1, "misc")
               : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var5, "category", "misc")
         );
         String var8 = var5 == null ? "" : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var5, "description", "");
         String var9 = ScriptModule.I1l11IIlIIIll1l1lI1II(var1, var4);

         for (Module var11 : II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1()) {
            if (var11.getId().equals(var9) || var11.getName().equalsIgnoreCase(var4) && !(var11 instanceof ScriptModule)) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("модуль «" + var4 + "» уже есть в клиенте");
            }
         }

         ScriptModule var12 = ScriptModule.II1Il11l111II11IIl(var1, var4, var8, var7);
         var12.ItemFilter(var5 != null && org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var5, "enabled", false));
         var1.I1lI1IlIIllllll1l11IIIII().put(var4, var12);
         II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l1I1IlllIlI(var12);
         return II1Il11l111II11IIl(var0, var1, var2, var12);
      } else {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("имя модуля: от 1 до 40 символов");
      }
   }

   private static Scriptable IIl1IlII1III1IIl1IIl(Scriptable var0) {
      long[] var1 = new long[]{System.currentTimeMillis()};
      return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
         .II1Il11l111II11IIl("passed", var1x -> System.currentTimeMillis() - var1[0] >= org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0))
         .II1Il11l111II11IIl("reset", var1x -> {
            var1[0] = System.currentTimeMillis();
            return null;
         })
         .II1Il11l111II11IIl("elapsed", var1x -> (double)(System.currentTimeMillis() - var1[0]))
         .ll11Il1II1III1lIll11ll11lIIl();
   }

   public static void l1I1IlllIlI(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1 var1, Function var2) {
      if (__avt == 23070) {
         var0.II1Il11l111II11IIl(var1, var2);
         IIl11l11lll1I.incrementAndGet(var1.ordinal());
         var0.II1Il11l111II11IIl(() -> IIl11l11lll1I.decrementAndGet(var1.ordinal()));
      } else {
         throw new IllegalStateException();
      }
   }

   private static String IIIlIIllI1I1lI111I11lIl1lIIl(Object[] var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < var0.length && var1.length() < 4000; var2++) {
         if (var2 > 0) {
            var1.append(' ');
         }

         Object var3 = var0[var2];
         if (var3 instanceof Scriptable var4 && !(var3 instanceof Function)) {
            try {
               var1.append(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4, 0));
               continue;
            } catch (RuntimeException var6) {
            }
         }

         var1.append(org.zenith.base.scripting.l1I1IlllIlI.Animation(var3));
      }

      return var1.toString();
   }

   private static Scriptable II1Il11l111II11IIl(
      org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1, Scriptable var2, ScriptModule var3
   ) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var4.l1I1IlllIlI("name", var3.getName());
      var4.II1Il11l111II11IIl("enabled", var1x -> var3.isEnabled());
      var4.II1Il11l111II11IIl("toggle", var1x -> {
         var3.toggle();
         return var3.isEnabled();
      });
      var4.II1Il11l111II11IIl("setEnabled", var1x -> {
         var3.setToggled(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, true));
         return null;
      });
      var4.II1Il11l111II11IIl("key", var1x -> (double)var3.getKeyCode());
      var4.II1Il11l111II11IIl("setKey", var1x -> {
         var3.setKeyCode(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, -1));
         return null;
      });
      Scriptable[] var5 = new Scriptable[]{null};
      var4.II1Il11l111II11IIl("onEnable", var2x -> {
         var3.II1Il11l111II11IIl(org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var2x, 0));
         return var5[0];
      });
      var4.II1Il11l111II11IIl("onDisable", var2x -> {
         var3.l1I1IlllIlI(org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var2x, 0));
         return var5[0];
      });
      JsonObject var6 = var0.IllI1l1l1(var1, var3.getName());
      JsonObject var7 = var6 != null && var6.has("Settings") && var6.get("Settings").isJsonObject() ? var6.getAsJsonObject("Settings") : null;
      ArrayList var8 = new ArrayList<>(var3.getSettings());
      I1llI11ll1.II1Il11l111II11IIl(var4, var1, var0, var2, I1llI11ll1.II1Il11l111II11IIl(var8, var7, var3::II1Il11l111II11IIl));
      var5[0] = var4.ll11Il1II1III1lIll11ll11lIIl();
      return var5[0];
   }

   private IlI11I1llI1IIlIIIIlII1l1() {
   }

   public static Module IIIlll111l111(org.zenith.base.scripting.IllI1l1l1 var0, String var1) {
      ScriptModule var2 = ScriptModule.Ill111IlI11l(var0, var1);
      if (!var2.isEnabledRaw()) {
         var2.toggle();
      }

      var0.II1Il11l111II11IIl(() -> {
         if (var2.isEnabledRaw()) {
            var2.toggle();
         }
      });
      return var2;
   }
}
