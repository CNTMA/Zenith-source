package org.zenith;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import org.zenith.base.scripting.ScriptModule;

final class I11IIll1llI1lI11Il1IllI1 {
   private static final Gson I1I1l1llII1ll = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   private static final int __avt = __aetherealVaultGate();

   private I11IIll1llI1lI11Il1IllI1() {
   }

   private static JsonObject IllI1l1l1(org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("id", var1.getId());
      var2.addProperty("name", var1.PreRenderTickEvent());
      var2.addProperty("version", var1.IllIIlIl11llIIlIIl1());
      var2.addProperty("state", var1.Ill111IlIll1l1l1l1l1l().name().toLowerCase());
      var2.addProperty("enabled", var0.II1Il11l111II11IIl(var1));
      var2.addProperty("error", var1.IlIl1lIIIlIlI1ll1II1l11l1l());
      JsonArray var3 = new JsonArray();

      for (ScriptModule var5 : var1.lll11III11l1lIl1I11lII11Il().values()) {
         JsonObject var6 = new JsonObject();
         var6.addProperty("name", var5.getName());
         var6.addProperty("enabled", var5.isEnabled());
         var6.addProperty("settings", var5.getSettings().size());
         var3.add(var6);
      }

      var2.add("modules", var3);
      JsonArray var8 = new JsonArray();
      Path var9 = var1.l1I1l1lIlIl1l1IlI1l11l() == null ? var0.IlI1I1l1l1llIl1l1l1l1ll() : var1.l1I1l1lIlIl1l1IlI1l11l();

      for (Path var7 : var0.I1l11IIlIIIll1l1lI1II(var1)) {
         var8.add(var9.relativize(var7).toString().replace('\\', '/'));
      }

      var2.add("files", var8);
      return var2;
   }

   static String I1lIIII1III1lIlIl1l(String var0, JsonObject var1) throws Exception {
      org.zenith.base.scripting.lIIl11l111lIIl1ll var2 = host();
      switch (var0) {
         case "get_api_docs":
            return Files.readString(var2.IlI1I1l1l1llIl1l1l1l1ll().resolve("API.sizeList"), StandardCharsets.UTF_8);
         case "list_scripts":
            JsonArray var21 = new JsonArray();

            for (org.zenith.base.scripting.IllI1l1l1 var28 : var2.IIlIIll11ll1l11Il1l1I()) {
               var21.add(IllI1l1l1(var2, var28));
            }

            return I1I1l1llII1ll.toJson(var21);
         case "read_file":
            org.zenith.base.scripting.IllI1l1l1 var20 = ll11IIll1l11l1l1111I1.II1Il11l111II11IIl(var2, var1);
            Path var25 = var2.MojangApi(var20, l1I1IlllIlI(var1, "path"));
            return var2.CloudPresence(var25);
         case "write_file":
            org.zenith.base.scripting.IllI1l1l1 var19 = ll11IIll1l11l1l1111I1.II1Il11l111II11IIl(var2, var1);
            Path var24 = var2.MojangApi(var19, l1I1IlllIlI(var1, "path"));
            String var27 = var24.getFileName().toString().toLowerCase();
            if (!var27.endsWith(".deathMinutes") && !var27.endsWith(".json") && !var27.endsWith(".sizeList") && !var27.endsWith(".txt")) {
               throw new IllegalArgumentException("можно писать только .deathMinutes, .json, .sizeList и .txt");
            }

            var2.II1Il11l111II11IIl(var19, var24, l1I1IlllIlI(var1, "content"));
            var2.l1I1IlllIlI(var19);
            return I1I1l1llII1ll.toJson(IllI1l1l1(var2, var19));
         case "create_script":
            org.zenith.base.scripting.IllI1l1l1 var18 = var2.IIlIlll11I1III1IIlIl111111ll(
               l1I1IlllIlI(var1, "name"), var1.has("template") ? var1.get("template").getAsString() : "empty"
            );
            var2.II1Il11l111II11IIl(var18, true);
            return I1I1l1llII1ll.toJson(IllI1l1l1(var2, var18));
         case "delete_file":
            org.zenith.base.scripting.IllI1l1l1 var17 = ll11IIll1l11l1l1111I1.II1Il11l111II11IIl(var2, var1);
            Path var23 = var2.MojangApi(var17, l1I1IlllIlI(var1, "path"));
            if (var23.equals(var17.I1lllI11lI1I11Il1Il11I11().toAbsolutePath().normalize())) {
               throw new IllegalArgumentException("main.deathMinutes удалить нельзя");
            }

            Files.deleteIfExists(var23);
            var2.l1I1IlllIlI(var17);
            return "удалён";
         case "reload_script":
            org.zenith.base.scripting.IllI1l1l1 var16 = ll11IIll1l11l1l1111I1.II1Il11l111II11IIl(var2, var1);
            var2.l1I1IlllIlI(var16);
            return I1I1l1llII1ll.toJson(IllI1l1l1(var2, var16));
         case "set_script_enabled":
            org.zenith.base.scripting.IllI1l1l1 var15 = ll11IIll1l11l1l1111I1.II1Il11l111II11IIl(var2, var1);
            var2.II1Il11l111II11IIl(var15, var1.has("enabled") && var1.get("enabled").getAsBoolean());
            return I1I1l1llII1ll.toJson(IllI1l1l1(var2, var15));
         case "check_syntax":
            try {
               var2.llII111111(l1I1IlllIlI(var1, "code"));
               return "ok";
            } catch (Exception var11) {
               return "ошибка: " + org.zenith.base.scripting.lIIl11l111lIIl1ll.Ill111IlI11l(var11);
            }
         case "get_logs":
            org.zenith.base.scripting.IllI1l1l1 var14 = var1.has("script") ? var2.I1lIIl1Il1lIll1lIl1l11lIlI(var1.get("script").getAsString()) : null;
            int var22 = var1.has("limit") ? Math.max(1, Math.min(300, var1.get("limit").getAsInt())) : 60;
            List var7 = var2.I1I1lI111lII1(var14);
            StringBuilder var8 = new StringBuilder();

            for (int var9 = Math.max(0, var7.size() - var22); var9 < var7.size(); var9++) {
               org.zenith.base.scripting.lIIl11l111lIIl1ll.l1I1IlllIlI var10 = (org.zenith.base.scripting.lIIl11l111lIIl1ll.l1I1IlllIlI)var7.get(var9);
               var8.append('[')
                  .append(var10.llIIIII1Il11llIllI1I1l1ll1lll())
                  .append("] ")
                  .append(var10.II1I11IIl())
                  .append(": ")
                  .append(var10.text())
                  .append('\n');
            }

            return var8.isEmpty() ? "пусто" : var8.toString();
         case "run_js":
            org.zenith.base.scripting.IllI1l1l1 var13 = var1.has("script") ? var2.I1lIIl1Il1lIll1lIl1l11lIlI(var1.get("script").getAsString()) : null;

            try {
               return String.valueOf(var2.I1lIIII1III1lIlIl1l(var13 != null && var13.isRunning() ? var13 : null, l1I1IlllIlI(var1, "code")));
            } catch (Throwable var12) {
               return "ошибка: " + org.zenith.base.scripting.lIIl11l111lIIl1ll.Ill111IlI11l(var12);
            }
         case "game_state":
            MinecraftClient var5 = MinecraftClient.getInstance();
            JsonObject var6 = new JsonObject();
            var6.addProperty("inGame", var5.world != null && var5.player != null);
            var6.addProperty("server", var5.getCurrentServerEntry() == null ? "" : var5.getCurrentServerEntry().address);
            var6.addProperty("fps", var5.getCurrentFps());
            var6.addProperty("screen", var5.currentScreen == null ? "" : var5.currentScreen.getClass().getSimpleName());
            if (var5.player != null) {
               var6.addProperty("x", var5.player.getX());
               var6.addProperty("y", var5.player.getY());
               var6.addProperty("z", var5.player.getZ());
               var6.addProperty("health", var5.player.getHealth());
               var6.addProperty("dimension", var5.world.getRegistryKey().getValue().toString());
            }

            return I1I1l1llII1ll.toJson(var6);
         default:
            throw new IllegalArgumentException("неизвестный инструмент: " + var0);
      }
   }

   private static String l1I1IlllIlI(JsonObject var0, String var1) {
      if (var0.has(var1) && !var0.get(var1).isJsonNull()) {
         return var0.get(var1).getAsString();
      } else {
         throw new IllegalArgumentException("нет параметра " + var1);
      }
   }

   private static org.zenith.base.scripting.lIIl11l111lIIl1ll host() {
      org.zenith.base.scripting.lIIl11l111lIIl1ll var0 = II1Il11l111II11IIl.l1I1IlllIlI().IIIlll111l111();
      if (var0 == null) {
         throw new IllegalStateException("скриптовый движок не запущен");
      } else {
         return var0;
      }
   }

   private static void II1Il11l111II11IIl(JsonArray var0, String var1, String var2, String... var3) {
      if (__avt == 23070) {
         JsonObject var4 = new JsonObject();
         var4.addProperty("name", var1);
         var4.addProperty("description", var2);
         JsonObject var5 = new JsonObject();
         var5.addProperty("type", "object");
         JsonObject var6 = new JsonObject();
         JsonArray var7 = new JsonArray();

         for (String var11 : var3) {
            boolean var12 = var11.endsWith("?");
            String[] var13 = (var12 ? var11.substring(0, var11.length() - 1) : var11).split(":");
            JsonObject var14 = new JsonObject();
            var14.addProperty("type", var13[1]);
            var14.addProperty("description", var13.length > 2 ? var13[2] : var13[0]);
            var6.add(var13[0], var14);
            if (!var12) {
               var7.add(var13[0]);
            }
         }

         var5.add("properties", var6);
         var5.add("required", var7);
         var4.add("inputSchema", var5);
         var0.add(var4);
      } else {
         throw new IllegalStateException();
      }
   }

   static JsonArray I1I1lllII11ll111I() {
      if (__avt == 23070) {
         JsonArray var0 = new JsonArray();
         II1Il11l111II11IIl(var0, "get_api_docs", "Полная справка по JS API скриптов Zenith. Начни с неё.");
         II1Il11l111II11IIl(var0, "list_scripts", "Все скрипты: состояние, включён ли, ошибка, модули, файлы.");
         II1Il11l111II11IIl(var0, "read_file", "Прочитать файл скрипта.", "script:string:id скрипта", "path:string:путь внутри папки скрипта, например main.deathMinutes");
         II1Il11l111II11IIl(
            var0,
            "write_file",
            "Записать файл скрипта. Скрипт сразу перезагружается, в ответе — его состояние и ошибка.",
            "script:string:id скрипта",
            "path:string:путь внутри папки скрипта",
            "content:string:новое содержимое"
         );
         II1Il11l111II11IIl(
            var0,
            "create_script",
            "Создать скрипт-папку из шаблона (" + ll11IIll1l11l1l1111I1.I1II1IlI1l1ll1l1l1l() + ") и включить его.",
            "name:string:имя скрипта",
            "template:string:шаблон?"
         );
         II1Il11l111II11IIl(var0, "delete_file", "Удалить файл скрипта (кроме main.deathMinutes).", "script:string:id скрипта", "path:string:путь внутри папки скрипта");
         II1Il11l111II11IIl(var0, "reload_script", "Перезагрузить скрипт.", "script:string:id скрипта");
         II1Il11l111II11IIl(var0, "set_script_enabled", "Включить или выключить скрипт.", "script:string:id скрипта", "enabled:boolean:включить?");
         II1Il11l111II11IIl(var0, "check_syntax", "Проверить синтаксис JS без записи.", "code:string:код");
         II1Il11l111II11IIl(var0, "get_logs", "Последние строки консоли скриптов.", "script:string:id скрипта?", "limit:number:сколько строк, до 300?");
         II1Il11l111II11IIl(
            var0,
            "run_js",
            "Выполнить JS в живом окружении скрипта (или в общей консоли). Возвращает результат.",
            "code:string:код",
            "script:string:id скрипта?"
         );
         II1Il11l111II11IIl(var0, "game_state", "Состояние игры: мир, сервер, позиция и здоровье игрока, FPS, экран.");
         return var0;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
