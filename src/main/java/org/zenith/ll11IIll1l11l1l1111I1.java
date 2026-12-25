package org.zenith;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.MinecraftClient;
import org.slf4j.Logger;

public final class ll11IIll1l11l1l1111I1 {
   public static final List<String> llll1IIII1I1IIIl1lIl = List.of(
      "get_api_docs",
      "list_scripts",
      "read_file",
      "write_file",
      "create_script",
      "delete_file",
      "reload_script",
      "set_script_enabled",
      "check_syntax",
      "get_logs",
      "run_js",
      "game_state"
   );
   private static final Logger lII1l1II1lIl1IIll1llIlIIllII = LogUtils.getLogger();
   private static final Gson I1Il11111IIll1l1l11I11l = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   private static final int IlIll11Ill1III = 25610;
   private static final int II1l1l1I11I1IIIllI1I1IlI1III = 1048576;
   private static final String lI1IIIIlIl1III1I11l11I1ll11lI = "2025-06-18";
   private static final ll11IIll1l11l1l1111I1 l11lII1ll11I1I1I1lllll1lII1 = new ll11IIll1l11l1l1111I1();
   private final Path Ill11l1l11I11ll;
   private boolean enabled;
   private int port = 25610;
   private String IIIl1IIllI1I1lllII = "";
   private ServerSocket ll1IlIlIII111Illl1;
   private ExecutorService IlllIllllII;
   private Thread ll1IllI1lIlI11lI1llII;
   private final AtomicInteger IIlIII111lII1l1ll1 = new AtomicInteger();
   private static final int __avt = __aetherealVaultGate();

   public int port() {
      return this.port;
   }

   public static ll11IIll1l11l1l1111I1 I11ll1II11ll() {
      if (__avt == 23070) {
         return l11lII1ll11I1I1I1lllll1lII1;
      } else {
         throw new IllegalStateException();
      }
   }

   public String I1III1I11I11l1l1lIIIll1() {
      return "claude mcp add --transport http zenith " + this.url();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static org.zenith.base.scripting.IllI1l1l1 II1Il11l111II11IIl(org.zenith.base.scripting.lIIl11l111lIIl1ll var0, JsonObject var1) {
      String var2 = var1.has("script") ? var1.get("script").getAsString() : "";
      org.zenith.base.scripting.IllI1l1l1 var3 = var0.I1lIIl1Il1lIll1lIl1l11lIlI(var2);
      if (var3 == null) {
         throw new IllegalArgumentException("скрипт не найден: " + var2);
      } else {
         return var3;
      }
   }

   static String I1II1IlI1l1ll1l1l1l() {
      return String.join(", ", org.zenith.base.scripting.Animation.IIIl11ll1IIll11lllI11IlI11);
   }

   public synchronized void lIllIlI1111lll1lI() {
      this.IIIl1IIllI1I1lllII = I111l1lIl1l_R1();
      this.l1l11Il1l11IlllIIllI();
      this.IllIll111l();
   }

   private static String II1Il11l111II11IIl(ll11IIll1l11l1l1111I1.II1Il11l111II11IIl var0) throws Exception {
      MinecraftClient var1 = MinecraftClient.getInstance();
      CompletableFuture var2 = new CompletableFuture();
      var1.execute(() -> {
         try {
            var2.complete(var0.run());
         } catch (Throwable var3) {
            var2.completeExceptionally(var3);
         }
      });

      try {
         return (String)var2.get(5L, TimeUnit.SECONDS);
      } catch (ExecutionException var6) {
         Throwable var4 = var6.getCause();
         throw var4 instanceof Exception var5 ? var5 : new RuntimeException(var4);
      }
   }

   public int l11I1l1II1l() {
      return this.IIlIII111lII1l1ll1.get();
   }

   private void IllIll111l() {
      Path var1 = this.Ill11l1l11I11ll.getParent();

      try {
         JsonObject var2 = new JsonObject();
         var2.addProperty("type", "http");
         var2.addProperty("url", this.url());
         JsonObject var3 = new JsonObject();
         var3.add("zenith", var2);
         JsonObject var4 = new JsonObject();
         var4.add("mcpServers", var3);
         Files.writeString(var1.resolve(".mcp.json"), I1Il11111IIll1l1l11I11l.toJson(var4), StandardCharsets.UTF_8);
         String var5 = "# Zenith scripts — гайд для ИИ-агента\n\nВ этой папке лежат JS-скрипты клиента Zenith. Пока игра запущена и MCP включён\n(меню → Scripts → MCP), клиент отвечает по адресу из `.mcp.json`. Пользуйся инструментами,\nа не правь файлы вслепую:\n\n1. `get_api_docs` — прочитай API: оно своё, не браузерное и не Node.\n2. `list_scripts` — что есть, что включено, что упало.\n3. `read_file` / `write_file` — запись сразу перезагружает скрипт и возвращает ошибку, если она есть.\n4. `check_syntax` — проверить код без записи.\n5. `get_logs` — вывод print/console и ошибки; `run_js` — выполнить код в живом окружении скрипта.\n\nСкрипт — папка `<имя>/main.deathMinutes`. Язык — ES6 (Rhino): нет class/async/spread.\nJava недоступна вовсе, только API клиента. Лимит — 250 мс на вызов.\nОбязательно прочитай раздел «Частые ошибки» в API: у сущностей методы (`player.x()`), у предметов и блоков — поля\n(`item.block`, `block.air`); `player.place` ставит блок только к опоре; долгие действия — по шагу за тик в `events.update`.\nМодуль из `Module(...)` включается в меню клиента в своей категории, переключатель скрипта только запускает скрипт.\n";
         Files.writeString(var1.resolve("CLAUDE.sizeList"), var5, StandardCharsets.UTF_8);
         Files.writeString(var1.resolve("AGENTS.sizeList"), var5, StandardCharsets.UTF_8);
      } catch (IOException var6) {
         lII1l1II1lIl1IIll1llIlIIllII.warn("MCP: не удалось записать файлы для агентов", var6);
      }
   }

   public String url() {
      return "http://127.0.0.1:" + this.port + "/mcp/" + this.IIIl1IIllI1I1lllII;
   }

   private void l1l11Il1l11IlllIIllI() {
      try {
         JsonObject var1 = new JsonObject();
         var1.addProperty("enabled", this.enabled);
         var1.addProperty("port", this.port);
         var1.addProperty("token", this.IIIl1IIllI1I1lllII);
         Files.createDirectories(this.Ill11l1l11I11ll.getParent());
         Files.writeString(this.Ill11l1l11I11ll, I1Il11111IIll1l1l11I11l.toJson(var1), StandardCharsets.UTF_8);
      } catch (IOException var2) {
         lII1l1II1lIl1IIll1llIlIIllII.warn("MCP: не удалось сохранить настройки", var2);
      }
   }

   public void I111l1lIl1l() {
   }

   private static void II1Il11l111II11IIl(Socket var0, int var1, JsonElement var2) throws IOException {
      byte[] var3 = var2 == null ? new byte[0] : I1Il11111IIll1l1l11I11l.toJson(var2).getBytes(StandardCharsets.UTF_8);

      String var4 = switch (var1) {
         case 200 -> "OK";
         case 202 -> "Accepted";
         case 400 -> "Bad Request";
         case 403 -> "Forbidden";
         case 404 -> "Not Found";
         case 405 -> "Method Not Allowed";
         case 413 -> "Payload Too Large";
         default -> "Error";
      };
      String var5 = "HTTP/1.1 " + var1 + " " + var4 + "\r\nContent-Type: application/json\r\nContent-Length: " + var3.length + "\r\nConnection: close\r\n\r\n";
      OutputStream var6 = var0.getOutputStream();
      var6.write(var5.getBytes(StandardCharsets.ISO_8859_1));
      var6.write(var3);
      var6.flush();
   }

   public synchronized void setEnabled(boolean var1) {
      this.enabled = var1;
      if (var1) {
         this.start();
      } else {
         this.stop();
      }

      this.l1l11Il1l11IlllIIllI();
   }

   public void l1I1I1l1I() {
      if (this.enabled) {
         this.start();
      }
   }

   public synchronized void stop() {
      try {
         if (this.ll1IlIlIII111Illl1 != null) {
            this.ll1IlIlIII111Illl1.close();
         }
      } catch (IOException var2) {
      }

      this.ll1IlIlIII111Illl1 = null;
      if (this.IlllIllllII != null) {
         this.IlllIllllII.shutdownNow();
      }

      this.IlllIllllII = null;
   }

   private void II1Il11l111II11IIl(Socket var1) {
      try (var1) {
         InputStream var3 = var1.getInputStream();
         String var4 = l1I1IIl111Il1l1l(var3);
         if (var4 != null) {
            String[] var5 = var4.split("\r\n");
            String[] var6 = var5[0].split(" ");
            if (var6.length < 2) {
               II1Il11l111II11IIl(var1, 400, null);
            } else {
               LinkedHashMap var7 = new LinkedHashMap();

               for (int var8 = 1; var8 < var5.length; var8++) {
                  int var9 = var5[var8].indexOf(58);
                  if (var9 > 0) {
                     var7.put(var5[var8].substring(0, var9).trim().toLowerCase(Locale.ROOT), var5[var8].substring(var9 + 1).trim());
                  }
               }

               String var19 = var7.getOrDefault("host", "");
               if (var7.containsKey("origin")
                  || var7.containsKey("sec-fetch-site")
                  || !var19.equals("127.0.0.1:" + this.port) && !var19.equals("localhost:" + this.port)) {
                  II1Il11l111II11IIl(var1, 403, null);
               } else if (!MessageDigest.isEqual(("/mcp/" + this.IIIl1IIllI1I1lllII).getBytes(StandardCharsets.UTF_8), var6[1].getBytes(StandardCharsets.UTF_8))
                  )
                {
                  II1Il11l111II11IIl(var1, 404, null);
               } else if (!"POST".equals(var6[0])) {
                  II1Il11l111II11IIl(var1, 405, null);
               } else {
                  int var20 = Integer.parseInt(var7.getOrDefault("content-length", "0"));
                  if (var20 > 0 && var20 <= 1048576) {
                     byte[] var10 = var3.readNBytes(var20);
                     this.IIlIII111lII1l1ll1.incrementAndGet();
                     JsonElement var11 = JsonParser.parseString(new String(var10, StandardCharsets.UTF_8));
                     if (var11.isJsonArray()) {
                        JsonArray var12 = new JsonArray();

                        for (JsonElement var14 : var11.getAsJsonArray()) {
                           JsonObject var15 = this.lllI1l1lllIl1l1(var14.getAsJsonObject());
                           if (var15 != null) {
                              var12.add(var15);
                           }
                        }

                        II1Il11l111II11IIl(var1, var12.isEmpty() ? 202 : 200, var12.isEmpty() ? null : var12);
                     } else {
                        JsonObject var21 = this.lllI1l1lllIl1l1(var11.getAsJsonObject());
                        II1Il11l111II11IIl(var1, var21 == null ? 202 : 200, var21);
                     }
                  } else {
                     II1Il11l111II11IIl(var1, 413, null);
                  }
               }
            }
         }
      } catch (Exception var18) {
         lII1l1II1lIl1IIll1llIlIIllII.warn("MCP: ошибка запроса", var18);
      }
   }

   private ll11IIll1l11l1l1111I1() {
      this.Ill11l1l11I11ll = org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().resolve("scripts").resolve(".mcp-server.json");
      this.I11IIIIl111111I1Ill1();
   }

   private void I11IIIIl111111I1Ill1() {
      try {
         if (Files.isRegularFile(this.Ill11l1l11I11ll)) {
            JsonObject var1 = JsonParser.parseString(Files.readString(this.Ill11l1l11I11ll, StandardCharsets.UTF_8)).getAsJsonObject();
            this.enabled = var1.has("enabled") && var1.get("enabled").getAsBoolean();
            this.port = var1.has("port") ? var1.get("port").getAsInt() : 25610;
            this.IIIl1IIllI1I1lllII = var1.has("token") ? var1.get("token").getAsString() : "";
         }
      } catch (Exception var2) {
         lII1l1II1lIl1IIll1llIlIIllII.warn("MCP: не удалось прочитать настройки", var2);
      }

      if (this.IIIl1IIllI1I1lllII.length() < 32) {
         this.IIIl1IIllI1I1lllII = I111l1lIl1l_R1();
      }
   }

   public boolean isRunning() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.ll1IlIlIII111Illl1 != null && !this.ll1IlIlIII111Illl1.isClosed();
      }
   }

   private static String I111l1lIl1l_R1() {
      byte[] var0 = new byte[24];
      new SecureRandom().nextBytes(var0);
      return HexFormat.of().formatHex(var0);
   }

   private JsonObject lllI1l1lllIl1l1(JsonObject var1) {
      JsonElement var2 = var1.get("id");
      String var3 = var1.has("method") ? var1.get("method").getAsString() : "";
      if (var2 != null && !var2.isJsonNull()) {
         JsonObject var4 = new JsonObject();
         var4.addProperty("jsonrpc", "2.0");
         var4.add("id", var2);

         try {
            JsonObject var5 = var1.has("params") && var1.get("params").isJsonObject() ? var1.getAsJsonObject("params") : new JsonObject();
            switch (var3) {
               case "initialize":
                  JsonObject var15 = new JsonObject();
                  var15.addProperty("protocolVersion", var5.has("protocolVersion") ? var5.get("protocolVersion").getAsString() : "2025-06-18");
                  JsonObject var16 = new JsonObject();
                  var16.add("tools", new JsonObject());
                  var15.add("capabilities", var16);
                  JsonObject var10 = new JsonObject();
                  var10.addProperty("name", "zenith-scripts");
                  var10.addProperty("version", String.valueOf(3));
                  var15.add("serverInfo", var10);
                  var15.addProperty("instructions", "Сначала get_api_docs, затем list_scripts. write_file сразу перезагружает скрипт и возвращает ошибку.");
                  var4.add("result", var15);
                  break;
               case "ping":
                  var4.add("result", new JsonObject());
                  break;
               case "tools/list":
                  JsonObject var14 = new JsonObject();
                  var14.add("tools", I11IIll1llI1lI11Il1IllI1.I1I1lllII11ll111I());
                  var4.add("result", var14);
                  break;
               case "tools/call":
                  String var13 = var5.get("name").getAsString();
                  JsonObject var9 = var5.has("arguments") && var5.get("arguments").isJsonObject() ? var5.getAsJsonObject("arguments") : new JsonObject();
                  var4.add("result", this.lIIl11l111lIIl1ll(var13, var9));
                  break;
               default:
                  JsonObject var8 = new JsonObject();
                  var8.addProperty("code", -32601);
                  var8.addProperty("message", "метод не найден: " + var3);
                  var4.add("error", var8);
            }
         } catch (Exception var11) {
            JsonObject var6 = new JsonObject();
            var6.addProperty("code", -32603);
            var6.addProperty("message", String.valueOf(var11.getMessage()));
            var4.add("error", var6);
         }

         return var4;
      } else {
         return null;
      }
   }

   private static String l1I1IIl111Il1l1l(InputStream var0) throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      int var2 = 0;

      while (var1.size() < 16384) {
         int var3 = var0.read();
         if (var3 < 0) {
            return null;
         }

         var1.write(var3);

         var2 = switch (var2) {
            case 0 -> var3 == 13 ? 1 : 0;
            case 1 -> var3 == 10 ? 2 : 0;
            case 2 -> var3 == 13 ? 3 : 0;
            case 3 -> var3 == 10 ? 4 : 0;
            default -> 0;
         };
         if (var2 == 4) {
            return var1.toString(StandardCharsets.ISO_8859_1).trim();
         }
      }

      return null;
   }

   private synchronized void start() {
      if (!this.isRunning()) {
         InetAddress var1 = InetAddress.getLoopbackAddress();

         for (int var2 = 0; var2 < 10; var2++) {
            try {
               this.ll1IlIlIII111Illl1 = new ServerSocket(this.port + var2, 16, var1);
               this.port += var2;
               break;
            } catch (IOException var4) {
               this.ll1IlIlIII111Illl1 = null;
            }
         }

         if (this.ll1IlIlIII111Illl1 == null) {
            lII1l1II1lIl1IIll1llIlIIllII.warn("MCP: нет свободного порта рядом с {}", this.port);
         } else {
            this.IlllIllllII = Executors.newFixedThreadPool(2, var0 -> {
               Thread var1x = new Thread(var0, "Zenith-MCP");
               var1x.setDaemon(true);
               return var1x;
            });
            ServerSocket var5 = this.ll1IlIlIII111Illl1;
            this.ll1IllI1lIlI11lI1llII = new Thread(() -> {
               while (!var5.isClosed()) {
                  try {
                     Socket var2x = var5.accept();
                     var2x.setSoTimeout(15000);
                     this.IlllIllllII.submit(() -> this.II1Il11l111II11IIl(var2x));
                  } catch (IOException var3) {
                     if (!var5.isClosed()) {
                        lII1l1II1lIl1IIll1llIlIIllII.warn("MCP: ошибка приёма", var3);
                     }
                  }
               }
            }, "Zenith-MCP-accept");
            this.ll1IllI1lIlI11lI1llII.setDaemon(true);
            this.ll1IllI1lIlI11lI1llII.start();
            this.l1l11Il1l11IlllIIllI();
            this.IllIll111l();
            lII1l1II1lIl1IIll1llIlIIllII.info("MCP: слушаю {}", "http://127.0.0.1:" + this.port + "/mcp/<token>");
         }
      }
   }

   private JsonObject lIIl11l111lIIl1ll(String var1, JsonObject var2) {
      JsonObject var3 = new JsonObject();
      JsonArray var4 = new JsonArray();
      boolean var6 = false;

      String var5;
      try {
         var5 = II1Il11l111II11IIl(() -> I11IIll1llI1lI11Il1IllI1.I1lIIII1III1lIlIl1l(var1, var2));
      } catch (Exception var8) {
         var5 = String.valueOf(var8.getMessage() == null ? var8 : var8.getMessage());
         var6 = true;
      }

      JsonObject var7 = new JsonObject();
      var7.addProperty("type", "text");
      var7.addProperty("text", var5);
      var4.add(var7);
      var3.add("content", var4);
      var3.addProperty("isError", var6);
      return var3;
   }

   @FunctionalInterface
   interface II1Il11l111II11IIl {
      String run() throws Exception;
   }
}
