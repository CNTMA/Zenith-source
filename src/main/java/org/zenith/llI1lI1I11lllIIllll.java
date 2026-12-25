package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.util.Hand;

public final class llI1lI1I11lllIIllll {
   private static final llI1lI1I11lllIIllll Il11I1llI1IlI1Ill1I11l1lII1II = new llI1lI1I11lllIIllll();
   private static final Pattern llI11l1I11l1IlI1lI = Pattern.compile(
      "```[a-zA-Z]*[ \\t]*(?:file|path|title)[ \\t]*[:=][ \\t]*\"?([^\\n`\"]+)\"?[ \\t]*\\n(.*?)```", 32
   );
   private static final Pattern I1lIllI1lI1II11 = Pattern.compile("//\\s*@name\\s+(.+)");
   private static final Pattern II1II1IlI1l111l1IIIlIIllI11I = Pattern.compile("```[\\s\\S]*?(```|$)");
   private static final int l11l11I1I1l1I = 40;
   private static final int IIlllIll111lI1lIlIIll11ll = 160000;
   private static final int I1I1II1IIl1l1l1l1 = 24;
   private static final int Il11lIl1l1I = 2;
   private static final int ll1l1l111I11IlI1lI11I111l = 80;
   private static final ExecutorService IllI11l1lllll11 = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "zenith-ai-chats");
      var1.setDaemon(true);
      return var1;
   });
   private final List<llI1lI1I11lllIIllll.II1Il11l111II11IIl> ll11IllIl1I = new CopyOnWriteArrayList<>();
   private volatile llI1lI1I11lllIIllll.II1Il11l111II11IIl l111Illl1I11I1I11ll1ll1I;
   private volatile llI1lI1I11lllIIllll.II1Il11l111II11IIl I1lI11IIlllI;
   private volatile boolean busy;
   private volatile boolean ll1ll11ll1I11l1;
   private volatile int revision;
   private volatile boolean loaded;
   private final Path II1Il11l1lIlIIlIIl = org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().resolve("ai-chats");
   private static final int __avt = __aetherealVaultGate();

   public void lllI1l1lllIl1l1(String var1) {
      llI1lI1I11lllIIllll.IllI1l1l1 var2 = new llI1lI1I11lllIIllll.IllI1l1l1(false, var1, System.currentTimeMillis());
      var2.lI1I1II11I111l1 = true;
      this.l111Illl1I11I1I11ll1ll1I.I1l1IIlI11I1I111111I1.add(var2);
      this.IllI1l1l1(this.l111Illl1I11I1I11ll1ll1I);
      this.l1lll11l1l(this.l111Illl1I11I1I11ll1ll1I);
      this.revision++;
   }

   public void Illll1l1l1Il(org.zenith.base.scripting.IllI1l1l1 var1) {
      String var2 = var1 == null ? null : var1.getId();

      for (llI1lI1I11lllIIllll.II1Il11l111II11IIl var4 : this.II11IIlIl1ll11IIIIl1I1lIlI()) {
         if (var2 != null && var2.equals(var4.Illll111l1llll1l1IIl1111I1I)) {
            this.II1Il11l111II11IIl(var4);
            return;
         }
      }

      this.Il11II1lIl1II1l1IIlI(var2);
   }

   public boolean l1l11lIIIllIll1() {
      return this.busy && this.I1lI11IIlllI == this.l111Illl1I11I1I11ll1ll1I;
   }

   public void stop() {
      this.ll1ll11ll1I11l1 = true;
   }

   public String IIIlIllI1l1Il111IIII() {
      return this.l111Illl1I11I1I11ll1ll1I.Illll111l1llll1l1IIl1111I1I;
   }

   public List<llI1lI1I11lllIIllll.IllI1l1l1> Il1ll111lIIlI1ll11lIIl() {
      return this.l111Illl1I11I1I11ll1ll1I.I1l1IIlI11I1I111111I1;
   }

   public static llI1lI1I11lllIIllll lIl1IIl11I1Il1llIII1() {
      if (__avt == 23070) {
         Il11I1llI1IlI1Ill1I11l1lII1II.ll1IlIIl1l1lI11lI111l();
         return Il11I1llI1IlI1Ill1I11l1lII1II;
      } else {
         throw new IllegalStateException();
      }
   }

   private static String l1Ill1lI1Il1IllIIIIllI1(String var0) {
      String var1 = var0.replace('\n', ' ').strip();
      if (var1.length() > 42) {
         int var2 = var1.lastIndexOf(32, 42);
         var1 = var1.substring(0, var2 > 20 ? var2 : 42) + "…";
      }

      return var1.isEmpty() ? "Новый чат" : Character.toUpperCase(var1.charAt(0)) + var1.substring(1);
   }

   public int revision() {
      return this.revision;
   }

   public synchronized void l1I1IlllIlI(llI1lI1I11lllIIllll.II1Il11l111II11IIl var1) {
      if (var1 != null) {
         var1.deleted = true;
         if (this.I1lI11IIlllI == var1) {
            this.ll1ll11ll1I11l1 = true;
         }

         this.ll11IllIl1I.remove(var1);
         IllI11l1lllll11.execute(() -> {
            try {
               Files.deleteIfExists(this.II1Il11l1lIlIIlIIl.resolve(var1.l1I11l1l + ".json"));
            } catch (IOException var3) {
            }
         });
         ArrayList var2 = new ArrayList();

         for (llI1lI1I11lllIIllll.IllI1l1l1 var4 : var1.I1l1IIlI11I1I111111I1) {
            var2.addAll(var4.I1llllI111ll11IllIII11);
         }

         l1I1Ill1lI1ll1l111Il.lIIl11l111lIIl1ll(var2);
         if (this.l111Illl1I11I1I11ll1ll1I == var1) {
            this.l111Illl1I11I1I11ll1ll1I = new llI1lI1I11lllIIllll.II1Il11l111II11IIl(I11II1Il1IIIl(), System.currentTimeMillis());
         }

         this.revision++;
      }
   }

   public void Il11II1lIl1II1l1IIlI(String var1) {
      if (this.l111Illl1I11I1I11ll1ll1I.empty()) {
         this.l111Illl1I11I1I11ll1ll1I.Illll111l1llll1l1IIl1111I1I = var1;
      } else {
         this.l111Illl1I11I1I11ll1ll1I = new llI1lI1I11lllIIllll.II1Il11l111II11IIl(I11II1Il1IIIl(), System.currentTimeMillis());
         this.l111Illl1I11I1I11ll1ll1I.Illll111l1llll1l1IIl1111I1I = var1;
      }

      this.revision++;
   }

   private static String II1Il11l111II11IIl(llI1lI1I11lllIIllll.lIIl11l111lIIl1ll var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(
         "Ты — встроенный помощник Zenith Client по JS-скриптам для Minecraft. Общайся как друг: просто, на «ты», без канцелярита.\nИгрок описывает, что хочет, — ты делаешь рабочий скрипт. Если просьба шуточная или странная — всё равно делай, если это можно сделать API.\nОтвечай по-русски и коротко: одна-две фразы, что сделал и КАК ВКЛЮЧИТЬ (в какой категории меню лежит модуль, какой бинд), потом файлы.\nЕсли чего-то в API нет — честно скажи и предложи ближайший вариант. Уточняющий вопрос задавай, только если без него никак.\n\nИгрок может прикладывать картинки (скриншоты игры, рисунки, фото): внимательно посмотри на них и учитывай —\nнапример, «построй как на скрине» значит повторить форму с картинки блок в блок.\n\nКак устроено:\n- Переключатель скрипта в Scripts только запускает скрипт. Модуль из Module(...) появляется в меню клиента в своей категории\n  (combat/movement/render/player/misc) и включается там отдельно или биндом. Если игрок хочет «сразу работало» — enabled: true.\n- Движок Rhino (ES6) в песочнице: нет Java, import, fetch, DOM, Promise-API браузера. Есть setTimeout/setInterval, include(),\n  require(\"id\") для чужих exports и все объекты из справочника ниже. Используй var/let/const, стрелочные функции можно.\n\nПравила кода:\n- Каждый изменённый или новый файл присылай ЦЕЛИКОМ в отдельном блоке ровно такого вида:\n```file:main.deathMinutes\n...весь код файла...\n```\n- Путь — относительно папки скрипта. Главный файл — main.deathMinutes, остальные подключаются через include(\"имя.deathMinutes\").\n- main.deathMinutes начинается с шапки: // @name, // @author, // @version, // @description, // @api 3 (можно // @tags a,b; для скриптов в маркет — // @permissions и // @net).\n- Для http.* домены обязательно перечисли в шапке: // @net example.com, api.site.org — иначе запрос отклонится.\n- Если правишь существующий скрипт — сохрани его имя и поднимай @version. Не присылай файлы, которые не менялись.\n- Если просят объяснить или спрашивают — отвечай без блоков файлов.\n\nЧастые ошибки — не делай так:\n- Сущности (player, entity, world.players()) отдают значения МЕТОДАМИ: player.x(), e.health(), e.name(). Не e.x.\n- Предметы, блоки, эффекты — снимки с ПОЛЯМИ: item.id, item.count, item.block, block.air, block.id. Не item.id().\n- world.block(x,y,z) и world.blockAt(x,y,z) возвращают объект блока (block.air, block.solid, block.id); world.blockId(...) — строку id.\n- player.place(x,y,z) ставит блок из руки В точку и требует опору рядом (земля снизу или стена сбоку): строй снизу вверх,\n  первый слой на уровне ног Math.floor(player.y()), не выше 5 блоков от игрока. place возвращает true/false — проверяй.\n- Блок в руку: var i = player.inventory.findBlock(); if (i >= 0) player.inventory.toHotbar(i); — индексы инвентаря 0-35 (0-8 хотбар).\n- Долгие действия (постройка, копание) делай по одному шагу за тик в events.update с задержкой, а не циклом за один вызов:\n  у одного вызова лимит 250 мс, и сервер не примет 50 блоков за тик.\n- Модуль: читай настройки через .get(), проверяй mod.enabled() в обработчиках, в mod.onEnable готовь состояние.\n- render.* работает только внутри events.render2d, render3d.* — только внутри events.render3d.\n- Цвета — 0xAARRGGBB, все 8 цифр (0xFFFF0000 — красный).\n- Свои картинки и звуки игрок кладёт в папку скрипта (images/, sounds/); если их нет — используй ванильные звуки,\n  particles.text/burst с символами и image.create.\n\n"
      );

      try {
         Path var2 = var0.IlIIlllIIIlllI1Il1Il11llI1lll();
         if (Files.isRegularFile(var2)) {
            var1.append("# Справочник API\n\n").append(Files.readString(var2, StandardCharsets.UTF_8)).append("\n\n");
         }
      } catch (IOException var11) {
      }

      Map var12 = var0.llI11I1ll11IlI();
      if (!var12.isEmpty()) {
         var1.append("# Точный список глобалов и их членов (из движка — используй только их)\n");

         for (Entry var4 : var12.entrySet()) {
            var1.append((String)var4.getKey()).append(": ").append(String.join(", ", (Iterable<? extends CharSequence>)var4.getValue())).append('\n');
         }

         var1.append('\n');
      }

      var1.append("# Пример рабочего скрипта\n```file:main.deathMinutes\n").append(var0.III11IllIIIIlII1Il1IIlI()).append("```\n\n");
      if (var0.script() == null) {
         var1.append("# Текущий скрипт\nПока нет: игрок создаёт новый. Придумай короткое понятное @name.\n");
         return var1.toString();
      }

      var1.append(var0.I11Ill1I1I1llll11Il1I1I());
      int var13 = 0;
      int var14 = 0;
      Path var5 = var0.III1lI11Ill111lIl1l1IIlI();

      for (Path var7 : var0.IlllIl1IIII()) {
         if (var14++ >= 40) {
            break;
         }

         try {
            String var8 = Files.readString(var7, StandardCharsets.UTF_8);
            if (var13 + var8.length() > 160000) {
               var1.append("(файл ").append(var5.relativize(var7)).append(" не показан — лимит контекста)\n");
            } else {
               var13 += var8.length();
               String var9 = var0.lII1llI111II1lllI() ? "main.deathMinutes" : var5.relativize(var7).toString().replace('\\', '/');
               var1.append("```file:").append(var9).append('\n').append(var8).append(var8.endsWith("\n") ? "" : "\n").append("```\n\n");
            }
         } catch (IOException var10) {
         }
      }

      List var15 = var0.lI1lIIIl1IlIl1I();
      if (!var15.isEmpty()) {
         var1.append("# Последние строки журнала скрипта\n");

         for (org.zenith.base.scripting.lIIl11l111lIIl1ll.l1I1IlllIlI var17 : var15.subList(Math.max(0, var15.size() - 10), var15.size())) {
            var1.append('[').append(var17.llIIIII1Il11llIllI1I1l1ll1lll()).append("] ").append(var17.text()).append('\n');
         }
      }

      return var1.toString();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void II1Il11l111II11IIl(org.zenith.base.scripting.lIIl11l111lIIl1ll var1, llI1lI1I11lllIIllll.II1Il11l111II11IIl var2, String var3, boolean var4) {
      this.II1Il11l111II11IIl(var1, var2, var3, var4, List.of());
   }

   public void ll1IlIIIII11l(String var1) {
      if (var1 == null
         ? this.l111Illl1I11I1I11ll1ll1I.Illll111l1llll1l1IIl1111I1I != null
         : !var1.equals(this.l111Illl1I11I1I11ll1ll1I.Illll111l1llll1l1IIl1111I1I)) {
         this.l111Illl1I11I1I11ll1ll1I.Illll111l1llll1l1IIl1111I1I = var1;
         if (!this.l111Illl1I11I1I11ll1ll1I.empty()) {
            this.l1lll11l1l(this.l111Illl1I11I1I11ll1ll1I);
         }

         this.revision++;
      }
   }

   public llI1lI1I11lllIIllll.II1Il11l111II11IIl lIl1I111II11() {
      return this.l111Illl1I11I1I11ll1ll1I;
   }

   public void II1Il11l111II11IIl(org.zenith.base.scripting.lIIl11l111lIIl1ll var1) {
      llI1lI1I11lllIIllll.II1Il11l111II11IIl var2 = this.l111Illl1I11I1I11ll1ll1I;
      if (!this.busy && !var2.I1l1IIlI11I1I111111I1.isEmpty()) {
         int var3 = var2.I1l1IIlI11I1I111111I1.size() - 1;
         if (!var2.I1l1IIlI11I1I111111I1.get(var3).I1lIIlI1I11I1ll1l11II1llI1lIl1()) {
            var2.I1l1IIlI11I1I111111I1.remove(var3);
            llI1lI1I11lllIIllll.IllI1l1l1 var4 = null;

            for (int var5 = var2.I1l1IIlI11I1I111111I1.size() - 1; var5 >= 0; var5--) {
               if (var2.I1l1IIlI11I1I111111I1.get(var5).I1lIIlI1I11I1ll1l11II1llI1lIl1()) {
                  var4 = var2.I1l1IIlI11I1I111111I1.remove(var5);
                  break;
               }
            }

            if (var4 != null) {
               this.II1Il11l111II11IIl(var1, var2, var4.text(), var4.II11ll1l1Il111lIllIlIl11111, new ArrayList<>(var4.I1llllI111ll11IllIII11));
            }
         }
      }
   }

   public boolean IlIIII1l1IIIll11IIllI11ll() {
      return this.busy;
   }

   private void IllI1l1l1(llI1lI1I11lllIIllll.II1Il11l111II11IIl var1) {
      if (!var1.deleted) {
         var1.l1II1I111lIlIIl1 = System.currentTimeMillis();
         if (!this.ll11IllIl1I.contains(var1)) {
            this.ll11IllIl1I.add(var1);
         }

         while (this.ll11IllIl1I.size() > 80) {
            llI1lI1I11lllIIllll.II1Il11l111II11IIl var2 = this.ll11IllIl1I
               .stream()
               .min(Comparator.comparingLong(llI1lI1I11lllIIllll.II1Il11l111II11IIl::Il11lIII1l1lI))
               .orElse(null);
            if (var2 == null || var2 == this.l111Illl1I11I1I11ll1ll1I) {
               break;
            }

            this.l1I1IlllIlI(var2);
         }
      }
   }

   private synchronized void ll1IlIIl1l1lI11lI111l() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (!this.loaded) {
         this.loaded = true;

         try {
            Files.createDirectories(this.II1Il11l1lIlIIlIIl);

            try (Stream var1 = Files.list(this.II1Il11l1lIlIIlIIl)) {
               for (Path var3 : var1.filter(var0 -> var0.toString().endsWith(".json")).toList()) {
                  try {
                     JsonObject var4 = JsonParser.parseString(Files.readString(var3, StandardCharsets.UTF_8)).getAsJsonObject();
                     llI1lI1I11lllIIllll.II1Il11l111II11IIl var5 = new llI1lI1I11lllIIllll.II1Il11l111II11IIl(
                        var4.get("id").getAsString(), var4.get("createdAt").getAsLong()
                     );
                     var5.l1II1I111lIlIIl1 = var4.has("updatedAt") ? var4.get("updatedAt").getAsLong() : var5.lI1lIl11l1lII;
                     var5.title = var4.has("title") ? var4.get("title").getAsString() : "";
                     var5.Illll111l1llll1l1IIl1111I1I = var4.has("target") ? var4.get("target").getAsString() : null;

                     for (JsonElement var7 : var4.getAsJsonArray("messages")) {
                        var5.I1l1IIlI11I1I111111I1.add(llI1lI1I11lllIIllll.IllI1l1l1.lllllll1II111IlII1(var7.getAsJsonObject()));
                     }

                     if (!var5.I1l1IIlI11I1I111111I1.isEmpty()) {
                        this.ll11IllIl1I.add(var5);
                     }
                  } catch (Exception var9) {
                  }
               }
            }
         } catch (IOException var11) {
         }

         this.ll11IllIl1I.sort(Comparator.comparingLong(llI1lI1I11lllIIllll.II1Il11l111II11IIl::Il11lIII1l1lI).reversed());
         this.l111Illl1I11I1I11ll1ll1I = new llI1lI1I11lllIIllll.II1Il11l111II11IIl(I11II1Il1IIIl(), System.currentTimeMillis());
      }
   }

   public String Ill1lI1III1() {
      for (int var1 = this.l111Illl1I11I1I11ll1ll1I.I1l1IIlI11I1I111111I1.size() - 1; var1 >= 0; var1--) {
         if (this.l111Illl1I11I1I11ll1ll1I.I1l1IIlI11I1I111111I1.get(var1).I1lIIlI1I11I1ll1l11II1llI1lIl1()
            && !this.l111Illl1I11I1I11ll1ll1I.I1l1IIlI11I1I111111I1.get(var1).I1lIIIIl11Il1II1ll11llII()) {
            return this.l111Illl1I11I1I11ll1ll1I.I1l1IIlI11I1I111111I1.get(var1).text();
         }
      }

      return "";
   }

   public static List<llI1lI1I11lllIIllll.l1I1IlllIlI> IIlI1I11II1l1l11Il(String var0) {
      ArrayList var1 = new ArrayList();
      Matcher var2 = llI11l1I11l1IlI1lI.matcher(var0);

      while (var2.find()) {
         String var3 = var2.group(1).strip().replace('\\', '/');

         while (var3.startsWith("./") || var3.startsWith("/")) {
            var3 = var3.substring(var3.startsWith("./") ? 2 : 1);
         }

         if (!var3.isEmpty() && !var3.contains("..")) {
            String var4 = var2.group(2);
            String var5 = var3;
            var1.removeIf(var1x -> var1x.l1ll11llI11ll11l().equals(var5));
            var1.add(new llI1lI1I11lllIIllll.l1I1IlllIlI(var5, var4.endsWith("\n") ? var4 : var4 + "\n"));
         }
      }

      return var1;
   }

   public Path l111IIlIl1l1() throws IOException {
      llI1lI1I11lllIIllll.II1Il11l111II11IIl var1 = this.l111Illl1I11I1I11ll1ll1I;
      StringBuilder var2 = new StringBuilder("# ").append(var1.title.isEmpty() ? "Чат" : var1.title).append("\n\n");
      SimpleDateFormat var3 = new SimpleDateFormat("dd.MM.yyyy HH:mm");

      for (llI1lI1I11lllIIllll.IllI1l1l1 var5 : var1.I1l1IIlI11I1I111111I1) {
         var2.append("### ")
            .append(var5.llIIIll11lIl1I ? "Ты" : (var5.lI1I1II11I111l1 ? "Заметка" : (var5.II1lI111l1ll1l1l1lIl.isEmpty() ? "AI" : var5.II1lI111l1ll1l1l1lIl)))
            .append(" · ")
            .append(var3.format(new Date(var5.I1l1I1lIIlIll)))
            .append("\n\n");

         for (String var7 : var5.I1llllI111ll11IllIII11) {
            var2.append("![картинка](../images/").append(var7).append(")\n\n");
         }

         var2.append(var5.text()).append("\n\n");
         if (!var5.error.isEmpty()) {
            var2.append("> ошибка: ").append(var5.error).append("\n\n");
         }

         if (!var5.llIl1Ill1IIII.isEmpty()) {
            var2.append("> ").append(var5.llIl1Ill1IIII).append("\n\n");
         }
      }

      Path var8 = this.II1Il11l1lIlIIlIIl.resolve("exports");
      Files.createDirectories(var8);
      String var9 = (var1.title.isEmpty() ? "chat" : var1.title).replaceAll("[^\\p{L}\\p{N} _-]", "").strip();
      if (var9.length() > 40) {
         var9 = var9.substring(0, 40).strip();
      }

      Path var10 = var8.resolve((var9.isEmpty() ? "chat" : var9) + "-" + var1.l1I11l1l + ".sizeList");
      Files.writeString(var10, var2.toString(), StandardCharsets.UTF_8);
      return var10;
   }

   public void II1Il11l111II11IIl(org.zenith.base.scripting.lIIl11l111lIIl1ll var1, String var2, List<String> var3) {
      this.II1Il11l111II11IIl(var1, this.l111Illl1I11I1I11ll1ll1I, var2, false, var3);
   }

   private void II1Il11l111II11IIl(
      org.zenith.base.scripting.lIIl11l111lIIl1ll var1, llI1lI1I11lllIIllll.II1Il11l111II11IIl var2, String var3, boolean var4, List<String> var5
   ) {
      if (!this.busy && var3 != null && var1 != null && (!var3.isBlank() || !var5.isEmpty())) {
         IlIl1llI1II11lI111lIl1 var6 = IlIl1llI1II11lI111lIl1.llI1lII1lllI1l();
         l11l1111lll var7 = var6.lll11l11111l1l1();
         if (!var4) {
            var2.IlIllllI1 = 0;
         }

         if (var2.title.isEmpty()) {
            var2.title = var3.isBlank() ? "Картинка" : l1Ill1lI1Il1IllIIIIllI1(var3);
         }

         llI1lI1I11lllIIllll.IllI1l1l1 var8 = new llI1lI1I11lllIIllll.IllI1l1l1(true, var3.strip(), System.currentTimeMillis());
         var8.II11ll1l1Il111lIllIlIl11111 = var4;
         var8.I1llllI111ll11IllIII11.addAll(var5);
         var2.I1l1IIlI11I1I111111I1.add(var8);
         llI1lI1I11lllIIllll.IllI1l1l1 var9 = new llI1lI1I11lllIIllll.IllI1l1l1(false, "", System.currentTimeMillis());
         var9.II1lI111l1ll1l1l1lIl = var7.title() + " · " + var6.l1IIl11lI(var7);
         var9.ll11I1lIIlI1Illllll = true;
         var2.I1l1IIlI11I1I111111I1.add(var9);
         this.IllI1l1l1(var2);
         this.revision++;
         if (!var6.lIIl11l111lIIl1ll(var7)) {
            var9.ll11I1lIIlI1Illllll = false;
            var9.error = "nokey";
            this.l1lll11l1l(var2);
            this.revision++;
         } else {
            llI1lI1I11lllIIllll.lIIl11l111lIIl1ll var10 = II1Il11l111II11IIl(var1, var2);
            ArrayList var11 = new ArrayList();
            ArrayList var12 = new ArrayList<>(var2.I1l1IIlI11I1I111111I1);
            var12.remove(var12.size() - 1);
            int var13 = Math.max(0, var12.size() - 24);
            List var14 = var12.subList(var13, var12.size());

            for (int var15 = 0; var15 < var14.size(); var15++) {
               llI1lI1I11lllIIllll.IllI1l1l1 var16 = (llI1lI1I11lllIIllll.IllI1l1l1)var14.get(var15);
               if (!var16.lI1I1II11I111l1 && (var16.llIIIll11lIl1I || var16.error.isEmpty() || !var16.text().isEmpty())) {
                  List var17 = var16.llIIIll11lIl1I && !var16.I1llllI111ll11IllIII11.isEmpty() && var14.size() - var15 <= 8
                     ? List.copyOf(var16.I1llllI111ll11IllIII11)
                     : List.of();
                  var11.add(new llI1lI1I11lllIIllll.l1lll11l1l(var16.llIIIll11lIl1I, var16.text(), var17));
               }
            }

            String var18 = var6.l1lll11l1l(var7);
            String var19 = var6.l1IIl11lI(var7);
            String var20 = var6.I1lIIII1III1lIlIl1l(var7);
            this.busy = true;
            this.ll1ll11ll1I11l1 = false;
            this.I1lI11IIlllI = var2;
            Thread.ofPlatform()
               .daemon(true)
               .name("zenith-ai")
               .start(
                  () -> {
                     try {
                        String var10x = II1Il11l111II11IIl(var10);
                        ArrayList var11x = new ArrayList();
                        int var12x = 6;

                        for (llI1lI1I11lllIIllll.l1lll11l1l var14x : var11) {
                           ArrayList var15x = new ArrayList();
                           Iterator var16x = var14x.Ill1I11IIIlII1().iterator();

                           while (true) {
                              if (var16x.hasNext()) {
                                 String var17x = (String)var16x.next();
                                 if (var12x > 0) {
                                    try {
                                       var15x.add(l1I1Ill1lI1ll1l111Il.l111lIl1l11lll11Ill11Il1111II1(var17x));
                                       var12x--;
                                    } catch (IOException var30) {
                                    }
                                    continue;
                                 }
                              }

                              if (!var14x.text().isBlank() || !var15x.isEmpty()) {
                                 var11x.add(new lIIlIIl11Ill1l1l1IIIIII.IllI1l1l1(var14x.I1lIIlI1I11I1ll1l11II1llI1lIl1(), var14x.text(), var15x));
                              }
                              break;
                           }
                        }

                        while (!var11x.isEmpty() && !((lIIlIIl11Ill1l1l1IIIIII.IllI1l1l1)var11x.get(0)).I1lIIlI1I11I1ll1l11II1llI1lIl1()) {
                           var11x.remove(0);
                        }

                        if (!this.ll1ll11ll1I11l1) {
                           lIIlIIl11Ill1l1l1IIIIII.II1Il11l111II11IIl(var7, var18, var19, var20, var10x, var11x, var2xx -> {
                              var9.IIIlIlI1llI1I11lIlIlllIIII1III(var2xx);
                              this.revision++;
                           }, () -> this.ll1ll11ll1I11l1);
                        }

                        if (this.ll1ll11ll1I11l1 && var9.text().isEmpty()) {
                           var9.error = "остановлено";
                        }
                     } catch (Exception var32) {
                        var9.error = var32.getMessage() == null ? var32.getClass().getSimpleName() : var32.getMessage();
                     } finally {
                        var9.ll11I1lIIlI1Illllll = false;
                        this.busy = false;
                        this.I1lI11IIlllI = null;
                        synchronized (this) {
                           if (!var2.deleted) {
                              this.IllI1l1l1(var2);
                              this.l1lll11l1l(var2);
                           }
                        }

                        this.revision++;
                        if (!this.ll1ll11ll1I11l1
                           && !var2.deleted
                           && var9.error.isEmpty()
                           && !var9.IlllIl1IIII().isEmpty()
                           && IlIl1llI1II11lI111lIl1.llI1lII1lllI1l().I1I11l1l11()) {
                           MinecraftClient.getInstance().execute(() -> {
                              if (!var2.deleted) {
                                 this.II1Il11l111II11IIl(var1, var9);
                              }
                           });
                        }
                     }
                  }
               );
         }
      }
   }

   public void II1Il11l111II11IIl(org.zenith.base.scripting.lIIl11l111lIIl1ll var1, llI1lI1I11lllIIllll.IllI1l1l1 var2) {
      List var3 = var2.IlllIl1IIII();
      if (!var3.isEmpty() && var1 != null) {
         llI1lI1I11lllIIllll.II1Il11l111II11IIl var4 = this.II1Il11l111II11IIl(var2);

         try {
            org.zenith.base.scripting.IllI1l1l1 var5 = var4.Illll111l1llll1l1IIl1111I1I == null
               ? null
               : var1.I1lIIl1Il1lIll1lIl1l11lIlI(var4.Illll111l1llll1l1IIl1111I1I);
            if (var5 == null) {
               String var6 = "ai-script";

               for (llI1lI1I11lllIIllll.l1I1IlllIlI var8 : var3) {
                  Matcher var9 = I1lIllI1lI1II11.matcher(var8.Ill1lI1l1IlI1ll1llll());
                  if (var8.l1ll11llI11ll11l().endsWith("main.deathMinutes") && var9.find()) {
                     var6 = var9.group(1).strip();
                     break;
                  }
               }

               String var12 = org.zenith.base.scripting.lIIl11l111lIIl1ll.I1lIII1I1l1I(var6);
               String var15 = var12;

               for (int var17 = 2; var1.I1lIIl1Il1lIll1lIl1l11lIlI(var15) != null || Files.exists(var1.IlI1I1l1l1llIl1l1l1l1ll().resolve(var15)); var17++) {
                  var15 = var12 + "_" + var17;
               }

               var5 = var1.IIlIlll11I1III1IIlIl111111ll(var15, "empty");
               if (var5 == null) {
                  throw new IOException("не удалось создать скрипт");
               }

               var4.Illll111l1llll1l1IIl1111I1I = var5.getId();
            }

            int var11 = 0;

            for (llI1lI1I11lllIIllll.l1I1IlllIlI var16 : var3) {
               Path var18 = var5.l1I1l1lIlIl1l1IlI1l11l() == null && var16.l1ll11llI11ll11l().endsWith(".deathMinutes")
                  ? var5.I1lllI11lI1I11Il1Il11I11()
                  : var1.MojangApi(var5, var16.l1ll11llI11ll11l());
               var1.II1Il11l111II11IIl(var5, var18, var16.Ill1lI1l1IlI1ll1llll());
               var11++;
            }

            if (!var1.II1Il11l111II11IIl(var5)) {
               var1.II1Il11l111II11IIl(var5, true);
            } else {
               var1.l1I1IlllIlI(var5);
            }

            var2.ll11IllllI1I1I1I1IIIlIl1Il = true;
            String var14 = var5.IlIl1lIIIlIlI1ll1II1l11l1l();
            if (var14 != null && !var14.isBlank()) {
               var2.llIl1Ill1IIII = "записал " + lllI1IIllI1II1(var11) + ", но скрипт упал: " + var14;
               var2.lIlI1lI11l111 = true;
               if (IlIl1llI1II11lI111lIl1.llI1lII1lllI1l().IIlIIIl1lI1l() && var4.IlIllllI1 < 2) {
                  var4.IlIllllI1++;
                  this.l1lll11l1l(var4);
                  this.revision++;
                  this.II1Il11l111II11IIl(
                     var1, var4, "Скрипт после применения упал с ошибкой:\n" + var14 + "\nИсправь и пришли исправленные файлы целиком.", true
                  );
                  return;
               }
            } else {
               var2.llIl1Ill1IIII = "готово: " + lllI1IIllI1II1(var11) + " → «" + var5.PreRenderTickEvent() + "» запущен";
               var2.lIlI1lI11l111 = false;
            }
         } catch (Exception var10) {
            var2.llIl1Ill1IIII = "не применилось: " + var10.getMessage();
            var2.lIlI1lI11l111 = true;
         }

         this.l1lll11l1l(var4);
         this.revision++;
      }
   }

   public void l1I1IlllIlI(org.zenith.base.scripting.lIIl11l111lIIl1ll var1) {
      org.zenith.base.scripting.IllI1l1l1 var2 = this.l111Illl1I11I1I11ll1ll1I.Illll111l1llll1l1IIl1111I1I == null
         ? null
         : var1.I1lIIl1Il1lIll1lIl1l11lIlI(this.l111Illl1I11I1I11ll1ll1I.Illll111l1llll1l1IIl1111I1I);
      if (var2 != null) {
         StringBuilder var3 = new StringBuilder("Вот что пишет скрипт:\n");
         if (!var2.IlIl1lIIIlIlI1ll1II1l11l1l().isBlank()) {
            var3.append("Ошибка: ").append(var2.IlIl1lIIIlIlI1ll1II1l11l1l()).append('\n');
         }

         List var4 = var1.I1I1lI111lII1(var2);

         for (org.zenith.base.scripting.lIIl11l111lIIl1ll.l1I1IlllIlI var6 : var4.subList(Math.max(0, var4.size() - 15), var4.size())) {
            var3.append('[').append(var6.llIIIII1Il11llIllI1I1l1ll1lll()).append("] ").append(var6.text()).append('\n');
         }

         var3.append("Разберись и исправь.");
         this.II1Il11l111II11IIl(var1, var3.toString());
      }
   }

   private static String I11II1Il1IIIl() {
      return Long.toString(System.currentTimeMillis(), 36) + UUID.randomUUID().toString().substring(0, 4);
   }

   private static List II1Il11l111II11IIl() {
      return null;
   }

   private static llI1lI1I11lllIIllll.lIIl11l111lIIl1ll II1Il11l111II11IIl(
      org.zenith.base.scripting.lIIl11l111lIIl1ll var0, llI1lI1I11lllIIllll.II1Il11l111II11IIl var1
   ) {
      Path var2 = var0.IlI1I1l1l1llIl1l1l1l1ll().resolve("API.sizeList");

      Map var3;
      try {
         var3 = var0.lIlIlIII1I11l11II11ll1();
      } catch (RuntimeException var8) {
         var3 = Map.of();
      }

      String var4 = org.zenith.base.scripting.Animation.l11II1IIl1IIlIll1IIl("hud", "Пример");
      org.zenith.base.scripting.IllI1l1l1 var5 = var1.Illll111l1llll1l1IIl1111I1I == null
         ? null
         : var0.I1lIIl1Il1lIll1lIl1l11lIlI(var1.Illll111l1llll1l1IIl1111I1I);
      if (var5 == null) {
         return new llI1lI1I11lllIIllll.lIIl11l111lIIl1ll(var2, var3, var4, null, "", null, false, List.of(), List.of());
      }

      String var6 = "# Текущий скрипт: "
         + var5.PreRenderTickEvent()
         + " (папка "
         + var5.getId()
         + ")\nСостояние: "
         + var5.Ill111IlIll1l1l1l1l1l()
         + (var5.IlIl1lIIIlIlI1ll1II1l11l1l().isBlank() ? "" : ", ошибка: " + var5.IlIl1lIIIlIlI1ll1II1l11l1l())
         + "\n\n";
      Path var7 = var5.l1I1l1lIlIl1l1IlI1l11l() == null ? var5.I1lllI11lI1I11Il1Il11I11().getParent() : var5.l1I1l1lIlIl1l1IlI1l11l();
      return new llI1lI1I11lllIIllll.lIIl11l111lIIl1ll(
         var2, var3, var4, var5, var6, var7, var5.l1I1l1lIlIl1l1IlI1l11l() == null, var0.I1l11IIlIIIll1l1lI1II(var5), var0.I1I1lI111lII1(var5)
      );
   }

   public List<llI1lI1I11lllIIllll.II1Il11l111II11IIl> II11IIlIl1ll11IIIIl1I1lIlI() {
      ArrayList var1 = new ArrayList<>(this.ll11IllIl1I);
      var1.sort(Comparator.comparingLong(llI1lI1I11lllIIllll.II1Il11l111II11IIl::Il11lIII1l1lI).reversed());
      return var1;
   }

   public void II1Il11l111II11IIl(org.zenith.base.scripting.lIIl11l111lIIl1ll var1, String var2) {
      this.II1Il11l111II11IIl(var1, this.l111Illl1I11I1I11ll1ll1I, var2, false, List.of());
   }

   public void ll1IIIIIIl11l() {
      for (llI1lI1I11lllIIllll.II1Il11l111II11IIl var2 : new ArrayList<>(this.ll11IllIl1I)) {
         this.l1I1IlllIlI(var2);
      }

      this.l111Illl1I11I1I11ll1ll1I = new llI1lI1I11lllIIllll.II1Il11l111II11IIl(I11II1Il1IIIl(), System.currentTimeMillis());
      this.revision++;
   }

   private llI1lI1I11lllIIllll.II1Il11l111II11IIl II1Il11l111II11IIl(llI1lI1I11lllIIllll.IllI1l1l1 var1) {
      for (llI1lI1I11lllIIllll.II1Il11l111II11IIl var3 : this.ll11IllIl1I) {
         if (var3.I1l1IIlI11I1I111111I1.contains(var1)) {
            return var3;
         }
      }

      return this.l111Illl1I11I1I11ll1ll1I;
   }

   private static String lllI1IIllI1II1(int var0) {
      int var1 = var0 % 10;
      int var2 = var0 % 100;
      String var3 = var1 == 1 && var2 != 11 ? "файл" : (var1 < 2 || var1 > 4 || var2 >= 12 && var2 <= 14 ? "файлов" : "файла");
      return var0 + " " + var3;
   }

   public void clear() {
      this.Il11II1lIl1II1l1IIlI(this.l111Illl1I11I1I11ll1ll1I.Illll111l1llll1l1IIl1111I1I);
   }

   public void II1Il11l111II11IIl(llI1lI1I11lllIIllll.II1Il11l111II11IIl var1) {
      if (var1 != null && var1 != this.l111Illl1I11I1I11ll1ll1I) {
         if (this.l111Illl1I11I1I11ll1ll1I.empty()) {
            this.ll11IllIl1I.remove(this.l111Illl1I11I1I11ll1ll1I);
         }

         this.l111Illl1I11I1I11ll1ll1I = var1;
         this.revision++;
      }
   }

   private void l1lll11l1l(llI1lI1I11lllIIllll.II1Il11l111II11IIl var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("id", var1.l1I11l1l);
      var2.addProperty("createdAt", var1.lI1lIl11l1lII);
      var2.addProperty("updatedAt", var1.l1II1I111lIlIIl1);
      var2.addProperty("title", var1.title);
      if (var1.Illll111l1llll1l1IIl1111I1I != null) {
         var2.addProperty("target", var1.Illll111l1llll1l1IIl1111I1I);
      }

      JsonArray var3 = new JsonArray();

      for (llI1lI1I11lllIIllll.IllI1l1l1 var5 : var1.I1l1IIlI11I1I111111I1) {
         if (!var5.streaming()) {
            var3.add(var5.lIll1II1l111IIIIII1l());
         }
      }

      var2.add("messages", var3);
      String var6 = var2.toString();
      IllI11l1lllll11.execute(() -> {
         try {
            Files.createDirectories(this.II1Il11l1lIlIIlIIl);
            Files.writeString(this.II1Il11l1lIlIIlIIl.resolve(var1.l1I11l1l + ".json"), var6, StandardCharsets.UTF_8);
         } catch (IOException var4) {
         }
      });
   }

   public static final class II1Il11l111II11IIl {
      private final String l1I11l1l;
      private final long lI1lIl11l1lII;
      private volatile long l1II1I111lIlIIl1;
      private volatile String title = "";
      private volatile String Illll111l1llll1l1IIl1111I1I;
      private final List<llI1lI1I11lllIIllll.IllI1l1l1> I1l1IIlI11I1I111111I1 = new CopyOnWriteArrayList<>();
      private int IlIllllI1;
      private volatile boolean deleted;
      private static final int __avt = 23070;

      public String IIIlIllI1l1Il111IIII() {
         return this.Illll111l1llll1l1IIl1111I1I;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String RotationManager() {
         if (__avt == 23070) {
            return this.l1I11l1l;
         } else {
            throw new IllegalStateException();
         }
      }

      public List<llI1lI1I11lllIIllll.IllI1l1l1> Il1ll111lIIlI1ll11lIIl() {
         return this.I1l1IIlI11I1I111111I1;
      }

      public boolean empty() {
         return this.I1l1IIlI11I1I111111I1.isEmpty();
      }

      public long Ill11lI1lIlllIl() {
         return this.lI1lIl11l1lII;
      }

      public String lllIlll1Ill111l111Il11II11lII() {
         for (int var1 = this.I1l1IIlI11I1I111111I1.size() - 1; var1 >= 0; var1--) {
            llI1lI1I11lllIIllll.IllI1l1l1 var2 = this.I1l1IIlI11I1I111111I1.get(var1);
            String var3 = var2.lllIlll1Ill111l111Il11II11lII();
            if (!var3.isEmpty()) {
               return (var2.I1lIIlI1I11I1ll1l11II1llI1lIl1() ? "ты: " : "") + var3;
            }
         }

         return "";
      }

      private void empty(Item var1, Hand var2) {
      }

      public String title() {
         if (__avt == 23070) {
            return this.title;
         } else {
            throw new IllegalStateException();
         }
      }

      private II1Il11l111II11IIl(String var1, long var2) {
         this.l1I11l1l = var1;
         this.lI1lIl11l1lII = var2;
         this.l1II1I111lIlIIl1 = var2;
      }

      public long Il11lIII1l1lI() {
         return this.l1II1I111lIlIIl1;
      }
   }

   public static final class IllI1l1l1 {
      private final boolean llIIIll11lIl1I;
      private final StringBuilder lII11lI11IIl1lllllI = new StringBuilder();
      private final long I1l1I1lIIlIll;
      private volatile boolean ll11I1lIIlI1Illllll;
      private volatile String error = "";
      private volatile String llIl1Ill1IIII = "";
      private volatile boolean lIlI1lI11l111;
      private volatile boolean ll11IllllI1I1I1I1IIIlIl1Il;
      private volatile boolean II11ll1l1Il111lIllIlIl11111;
      private volatile String II1lI111l1ll1l1l1lIl = "";
      private volatile boolean lI1I1II11I111l1;
      private final List<String> I1llllI111ll11IllIII11 = new CopyOnWriteArrayList<>();
      private String IIIl11I1I1IllIl1lI1l1I1Il11ll;
      private String l1111l1I1I11II1lI1ll11I;
      private int IIIlll11lIlllllIll = -1;
      private List<llI1lI1I11lllIIllll.l1I1IlllIlI> files = List.of();
      private int II11Il11l1Il11lll = -1;
      private static final int __avt = 23070;

      private IllI1l1l1(boolean var1, String var2, long var3) {
         this.llIIIll11lIl1I = var1;
         this.lII11lI11IIl1lllllI.append(var2);
         this.I1l1I1lIIlIll = var3;
      }

      public String IIIlllIl1I1() {
         return this.II1lI111l1ll1l1l1lIl;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private synchronized void IIIlIlI1llI1I11lIlIlllIIII1III(String var1) {
         this.lII11lI11IIl1lllllI.append(var1);
         this.IIIl11I1I1IllIl1lI1l1I1Il11ll = null;
      }

      public boolean I1lIIIIl11Il1II1ll11llII() {
         return this.II11ll1l1Il111lIllIlIl11111;
      }

      public boolean I1I1IIlIll() {
         return this.lIlI1lI11l111;
      }

      public String result() {
         return this.llIl1Ill1IIII;
      }

      private static llI1lI1I11lllIIllll.IllI1l1l1 lllllll1II111IlII1(JsonObject var0) {
         llI1lI1I11lllIIllll.IllI1l1l1 var1 = new llI1lI1I11lllIIllll.IllI1l1l1(
            var0.get("user").getAsBoolean(), var0.get("text").getAsString(), var0.get("at").getAsLong()
         );
         if (var0.has("error")) {
            var1.error = var0.get("error").getAsString();
         }

         if (var0.has("result")) {
            var1.llIl1Ill1IIII = var0.get("result").getAsString();
         }

         var1.lIlI1lI11l111 = var0.has("resultError") && var0.get("resultError").getAsBoolean();
         var1.ll11IllllI1I1I1I1IIIlIl1Il = var0.has("applied") && var0.get("applied").getAsBoolean();
         var1.II11ll1l1Il111lIllIlIl11111 = var0.has("automatic") && var0.get("automatic").getAsBoolean();
         if (var0.has("provider")) {
            var1.II1lI111l1ll1l1l1lIl = var0.get("provider").getAsString();
         }

         var1.lI1I1II11I111l1 = var0.has("note") && var0.get("note").getAsBoolean();
         if (var0.has("images")) {
            for (JsonElement var3 : var0.getAsJsonArray("images")) {
               var1.I1llllI111ll11IllIII11.add(var3.getAsString());
            }
         }

         return var1;
      }

      public long at() {
         return this.I1l1I1lIIlIll;
      }

      public List<String> Ill1I11IIIlII1() {
         return this.I1llllI111ll11IllIII11;
      }

      public boolean lIIIl1IIllIlllIl111l() {
         return this.ll11IllllI1I1I1I1IIIlIl1Il;
      }

      public boolean I1lIIlI1I11I1ll1l11II1llI1lIl1() {
         if (__avt == 23070) {
            return this.llIIIll11lIl1I;
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean streaming() {
         return this.ll11I1lIIlI1Illllll;
      }

      public List<llI1lI1I11lllIIllll.l1I1IlllIlI> IlllIl1IIII() {
         String var1;
         synchronized (this) {
            if (this.II11Il11l1Il11lll == this.lII11lI11IIl1lllllI.length()) {
               return this.files;
            }

            var1 = this.text();
         }

         List var2 = List.copyOf(llI1lI1I11lllIIllll.IIlI1I11II1l1l11Il(var1));
         synchronized (this) {
            this.files = var2;
            this.II11Il11l1Il11lll = var1.length();
            return var2;
         }
      }

      public boolean note() {
         return this.lI1I1II11I111l1;
      }

      private JsonObject lIll1II1l111IIIIII1l() {
         JsonObject var1 = new JsonObject();
         var1.addProperty("user", this.llIIIll11lIl1I);
         var1.addProperty("text", this.text());
         var1.addProperty("at", this.I1l1I1lIIlIll);
         if (!this.error.isEmpty()) {
            var1.addProperty("error", this.error);
         }

         if (!this.llIl1Ill1IIII.isEmpty()) {
            var1.addProperty("result", this.llIl1Ill1IIII);
         }

         if (this.lIlI1lI11l111) {
            var1.addProperty("resultError", true);
         }

         if (this.ll11IllllI1I1I1I1IIIlIl1Il) {
            var1.addProperty("applied", true);
         }

         if (this.II11ll1l1Il111lIllIlIl11111) {
            var1.addProperty("automatic", true);
         }

         if (!this.II1lI111l1ll1l1l1lIl.isEmpty()) {
            var1.addProperty("provider", this.II1lI111l1ll1l1l1lIl);
         }

         if (this.lI1I1II11I111l1) {
            var1.addProperty("note", true);
         }

         if (!this.I1llllI111ll11IllIII11.isEmpty()) {
            JsonArray var2 = new JsonArray();
            this.I1llllI111ll11IllIII11.forEach(var2::add);
            var1.add("images", var2);
         }

         return var1;
      }

      public String error() {
         return this.error;
      }

      private synchronized String lllIlll1Ill111l111Il11II11lII() {
         if (this.IIIlll11lIlllllIll != this.lII11lI11IIl1lllllI.length()) {
            this.l1111l1I1I11II1lI1ll11I = llI1lI1I11lllIIllll.II1II1IlI1l111l1IIIlIIllI11I
               .matcher(this.lII11lI11IIl1lllllI)
               .replaceAll(" [код] ")
               .replace('\n', ' ')
               .strip();
            this.IIIlll11lIlllllIll = this.lII11lI11IIl1lllllI.length();
         }

         return this.l1111l1I1I11II1lI1ll11I;
      }

      public synchronized String text() {
         if (__avt == 23070) {
            if (this.IIIl11I1I1IllIl1lI1l1I1Il11ll == null) {
               this.IIIl11I1I1IllIl1lI1l1I1Il11ll = this.lII11lI11IIl1lllllI.toString();
            }

            return this.IIIl11I1I1IllIl1lI1l1I1Il11ll;
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class l1I1IlllIlI {
      private final String IIlI1l1I1l1lI;
      private final String I1lIlIl111IIIIlIl1II11lll;
      private static final int __avt = 23070;

      public l1I1IlllIlI(String var1, String var2) {
         this.IIlI1l1I1l1lI = var1;
         this.I1lIlIl111IIIIlIl1II11lll = var2;
      }

      public String Ill1lI1l1IlI1ll1llll() {
         return this.I1lIlIl111IIIIlIl1II11lll;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String l1ll11llI11ll11l() {
         return this.IIlI1l1I1l1lI;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IIlI1l1I1l1lI, this.I1lIlIl111IIIIlIl1II11lll);
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "path=" + this.IIlI1l1I1l1lI + ", " + "code=" + this.I1lIlIl111IIIIlIl1II11lll + "]";
      }
   }

   public static final class l1lll11l1l {
      private final boolean llI1l1l1lII1ll11I;
      private final String II1lllll1Il1III1IlII1lIIIll1I;
      private final List<String> l11I1lIl111II1I11l11I11;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public List<String> Ill1I11IIIlII1() {
         return this.l11I1lIl111II1I11l11I11;
      }

      public boolean I1lIIlI1I11I1ll1l11II1llI1lIl1() {
         return this.llI1l1l1lII1ll11I;
      }

      public String text() {
         return this.II1lllll1Il1III1IlII1lIIIll1I;
      }

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "user=" + this.llI1l1l1lII1ll11I + ", " + "text=" + this.II1lllll1Il1III1IlII1lIIIll1I + ", " + "images=" + this.l11I1lIl111II1I11l11I11 + "]";
      }

      private l1lll11l1l(boolean var1, String var2, List<String> var3) {
         this.llI1l1l1lII1ll11I = var1;
         this.II1lllll1Il1III1IlII1lIIIll1I = var2;
         this.l11I1lIl111II1I11l11I11 = var3;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.llI1l1l1lII1ll11I, this.II1lllll1Il1III1IlII1lIIIll1I, this.l11I1lIl111II1I11l11I11);
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final Path l111lll11I1I;
      private final Map<String, List<String>> lIlll11l1lll;
      private final String Il1I1II11lII11llllIl1111lI1;
      private final org.zenith.base.scripting.IllI1l1l1 Il1IIlIllIIII1IlllIll11;
      private final String lI1lI1l1lIIl;
      private final Path I1IIlllI1l1l11IIIl1l;
      private final boolean l111l11II11;
      private final List<Path> I1IIlI1IIl11lllIllIl1l;
      private final List<org.zenith.base.scripting.lIIl11l111lIIl1ll.l1I1IlllIlI> lIlIlll1I1111llI11llIII;
      private static final int __avt = 23070;

      private lIIl11l111lIIl1ll(
         Path var1,
         Map<String, List<String>> var2,
         String var3,
         org.zenith.base.scripting.IllI1l1l1 var4,
         String var5,
         Path var6,
         boolean var7,
         List<Path> var8,
         List<org.zenith.base.scripting.lIIl11l111lIIl1ll.l1I1IlllIlI> var9
      ) {
         this.l111lll11I1I = var1;
         this.lIlll11l1lll = var2;
         this.Il1I1II11lII11llllIl1111lI1 = var3;
         this.Il1IIlIllIIII1IlllIll11 = var4;
         this.lI1lI1l1lIIl = var5;
         this.I1IIlllI1l1l11IIIl1l = var6;
         this.l111l11II11 = var7;
         this.I1IIlI1IIl11lllIllIl1l = var8;
         this.lIlIlll1I1111llI11llIII = var9;
      }

      public List<org.zenith.base.scripting.lIIl11l111lIIl1ll.l1I1IlllIlI> lI1lIIIl1IlIl1I() {
         return this.lIlIlll1I1111llI11llIII;
      }

      public org.zenith.base.scripting.IllI1l1l1 script() {
         return this.Il1IIlIllIIII1IlllIll11;
      }

      public String III11IllIIIIlII1Il1IIlI() {
         return this.Il1I1II11lII11llllIl1111lI1;
      }

      public Map<String, List<String>> llI11I1ll11IlI() {
         return this.lIlll11l1lll;
      }

      public Path III1lI11Ill111lIl1l1IIlI() {
         return this.I1IIlllI1l1l11IIIl1l;
      }

      public String I11Ill1I1I1llll11Il1I1I() {
         return this.lI1lI1l1lIIl;
      }

      public boolean lII1llI111II1lllI() {
         return this.l111l11II11;
      }

      public List<Path> IlllIl1IIII() {
         return this.I1IIlI1IIl11lllIllIl1l;
      }

      public Path IlIIlllIIIlllI1Il1Il11llI1lll() {
         return this.l111lll11I1I;
      }

      @Override
      public final String toString() {
         return "lIIl11l111lIIl1ll[" + "docs=" + this.l111lll11I1I + ", " + "members=" + this.lIlll11l1lll + ", " + "example=" + this.Il1I1II11lII11llllIl1111lI1 + ", " + "script=" + this.Il1IIlIllIIII1IlllIll11 + ", " + "header=" + this.lI1lI1l1lIIl + ", " + "base=" + this.I1IIlllI1l1l11IIIl1l + ", " + "single=" + this.l111l11II11 + ", " + "files=" + this.I1IIlI1IIl11lllIllIl1l + ", " + "log=" + this.lIlIlll1I1111llI11llIII + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l111lll11I1I, this.lIlll11l1lll, this.Il1I1II11lII11llllIl1111lI1, this.Il1IIlIllIIII1IlllIll11, this.lI1lI1l1lIIl, this.I1IIlllI1l1l11IIIl1l, this.l111l11II11, this.I1IIlI1IIl11lllIllIl1l, this.lIlIlll1I1111llI11llIII);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
