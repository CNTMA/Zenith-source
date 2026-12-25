package org.zenith.base.scripting;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import io.netty.channel.Channel;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Deque;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.EcmaError;
import org.mozilla.javascript.EvaluatorException;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.JavaScriptException;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.slf4j.Logger;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.IIlIlIl11II1I;
import org.zenith.IlI11I1llI1IIlIIIIlII1l1;
import org.zenith.IlIl1llI1II11lI111lIl1;
import org.zenith.Module;
import org.zenith.ClientTickEvent;
import org.zenith.Setting;
import org.zenith.lIlI1I111IIlI11I1I1l;
import org.zenith.ll11IIll1l11l1l1111I1;
import org.zenith.llI1lI1I11lllIIllll;

public final class lIIl11l111lIIl1ll {
   public static final int l1l1IlI1I11I1ll = 3;
   public static final int IIlIIl11I111IIl111l111IIl1I = 1048576;
   public static final int II11IllIIll1Ill1llIIlllIlI = 5;
   private static final int l1Ill1llllI1II11lIl11 = 1000;
   private static final Logger lIll11Il11 = LogUtils.getLogger();
   private static final Gson IlIIlllII11lIIIIllIIIlIlllIl = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   private final Path IIlllll1lIll1IlIlIll1Il;
   private final Path llllI1ll1Il1IIlIl11I11llI;
   private final Map<String, org.zenith.base.scripting.IllI1l1l1> ll1Il1I111I1II11l1 = new LinkedHashMap<>();
   private final Deque<lIIl11l111lIIl1ll.l1I1IlllIlI> I11l1III1l11l1llII = new ArrayDeque<>();
   private JsonObject l111lIlll1l = new JsonObject();
   private boolean I1I111Il11l11lIlIll11I11l;
   private int ticks;
   private int IIll1lIl1lllI1IlllII1lI1l;
   private boolean l1llIll1I1I1IIlIII11lllI1;
   private final List<Module> I111Il11I1IlIIlIl = new ArrayList<>();
   private final Ill111IlI11l llIl1l11lllIIlIll1l11IlIIIl = new Ill111IlI11l(this);
   private final Map<String, Map<String, JsonElement>> IlI1llll1lI1IlII111111I1IIlI1l = new HashMap<>();
   private static final long l1lIIIlIllII1Il1lIII1I1lI = 350000000L;
   private static final int l111l111l1lIl = 20;
   private final Map<String, long[]> III11lI1ll1llII1II1 = new HashMap<>();
   private long IlI11lIl11I;
   private org.zenith.base.scripting.IllI1l1l1 Ill1lIIlIlIll1III1l1;
   private Map<String, List<String>> I11IlIIIIlIIlll1IIllIl1;
   private static final Pattern Ill1llIlIII11IlIIl1IlIl11Il1 = Pattern.compile("\\(([^():]+):(\\range+)\\)");
   public static final List<String> l1l1IlI11lI1lI = List.of("name", "author", "version", "description", "tags", "link", "color", "api");
   private static final lIIl11l111lIIl1ll.II1Il11l111II11IIl lI1III1III = new lIIl11l111lIIl1ll.II1Il11l111II11IIl(-1L, -1L, List.of());
   private final Map<Path, lIIl11l111lIIl1ll.II1Il11l111II11IIl> llI1IIlll1llI1l = new ConcurrentHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   private void l11IllI1I11(boolean var1) {
      ArrayList var2 = new ArrayList();

      try (Stream var3 = Files.list(this.IIlllll1lIll1IlIlIll1Il)) {
         var3.sorted().forEach(var2::add);
      } catch (IOException | UncheckedIOException var10) {
         return;
      }

      LinkedHashMap var11 = new LinkedHashMap();

      for (Path var5 : var2) {
         String var6 = var5.getFileName().toString();
         if (!var6.startsWith(".")) {
            if (Files.isDirectory(var5)) {
               Path var7 = var5.resolve("main.deathMinutes");
               if (!Files.isRegularFile(var7)) {
                  var7 = var5.resolve("src").resolve("main.deathMinutes");
               }

               if (Files.isRegularFile(var7)) {
                  var11.put(this.II1Il11l111II11IIl(var11, I1lIII1I1l1I(var6), var5), new Path[]{var5, var7});
               }
            } else if (var6.toLowerCase(Locale.ROOT).endsWith(".deathMinutes")) {
               String var17 = I1lIII1I1l1I(var6.substring(0, var6.length() - 3));
               if (!var11.containsKey(var17)) {
                  var11.put(var17, new Path[]{null, var5});
               }
            }
         }
      }

      Iterator var12 = this.ll1Il1I111I1II11l1.entrySet().iterator();

      while (var12.hasNext()) {
         Entry var14 = (Entry)var12.next();
         if (!var11.containsKey(var14.getKey())) {
            this.l1I1IlllIlI((org.zenith.base.scripting.IllI1l1l1)var14.getValue(), true);
            var12.remove();
            this.II1Il11l111II11IIl((org.zenith.base.scripting.IllI1l1l1)var14.getValue(), "info", "скрипт удалён с диска");
         }
      }

      for (Entry var15 : var11.entrySet()) {
         if (!this.ll1Il1I111I1II11l1.containsKey(var15.getKey())) {
            org.zenith.base.scripting.IllI1l1l1 var16 = new org.zenith.base.scripting.IllI1l1l1(
               this, (String)var15.getKey(), ((Path[])var15.getValue())[0], ((Path[])var15.getValue())[1]
            );
            this.ll1Il1I111I1II11l1.put(var16.getId(), var16);
            var16.I11l1lI1l111llII1111l1 = this.IllI1l1l1(var16);
            this.II1Il11l111II11IIl(var16, this.l1lll11l1l(var16));
            var16.Il1I11I1IlllIII1 = org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.I11111ll11III1l11Il1lIllIII1l1;
            if (!var1) {
               this.II1Il11l111II11IIl(var16, "info", "найден новый скрипт");
            }

            if (this.II1Il11l111II11IIl(var16)) {
               this.l1I1IlllIlI(var16, (String)null);
            }
         }
      }
   }

   private String II1Il11l111II11IIl(Map<String, Path[]> var1, String var2, Path var3) {
      org.zenith.base.scripting.IllI1l1l1 var4 = this.ll1Il1I111I1II11l1.get(var2);
      if (var1.containsKey(var2) || var4 != null && !var3.equals(var4.l1I1l1lIlIl1l1IlI1l11l())) {
         int var5 = 2;

         while (true) {
            String var6 = var2 + "~" + var5;
            org.zenith.base.scripting.IllI1l1l1 var7 = this.ll1Il1I111I1II11l1.get(var6);
            if (!var1.containsKey(var6) && (var7 == null || var3.equals(var7.l1I1l1lIlIl1l1IlI1l11l()))) {
               return var6;
            }

            var5++;
         }
      } else {
         return var2;
      }
   }

   private void Il1I1111Illll1IIII() {
      try {
         if (Files.isRegularFile(this.llllI1ll1Il1IIlIl11I11llI)) {
            JsonElement var1 = JsonParser.parseString(Files.readString(this.llllI1ll1Il1IIlIl11I11llI, StandardCharsets.UTF_8));
            if (var1.isJsonObject()) {
               this.l111lIlll1l = var1.getAsJsonObject();
            }
         }
      } catch (Exception var2) {
         lIll11Il11.warn("Не удалось прочитать состояние скриптов", var2);
      }
   }

   public Object I1lIIII1III1lIlIl1l(org.zenith.base.scripting.IllI1l1l1 var1, String var2) {
      if (var2.length() > 32768) {
         throw new IllegalArgumentException("код слишком длинный");
      }

      org.zenith.base.scripting.IllI1l1l1 var4 = var1;
      ScriptableObject var3;
      if (var4 != null && var4.isRunning()) {
         var3 = var4.scope;
      } else {
         var4 = this.l1IIlIIlI11lII1();
         var3 = var4.scope;
      }

      Script var5 = I111IIll11l(var2, "console");
      return I1lIIII1III1lIlIl1l.II1Il11l111II11IIl(250L, (var1x, var2x, var3x, var4x) -> {
         Object var5x = var5.exec(var1x, var2x);
         if (var5x instanceof Scriptable var6 && !(var5x instanceof Function)) {
            try {
               return IlIIlllII11lIIIIllIIIlIlllIl.toJson(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6, 0));
            } catch (RuntimeException var8) {
               return Context.toString(var5x);
            }
         } else {
            return org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var5x) ? "undefined" : Context.toString(var5x);
         }
      }, var3, new Object[0]);
   }

   @EventTarget(0)
   public void II1Il11l111II11IIl(IIlIlIl11II1I var1) {
      if (var1.I1lll1IlllI1l1IlIl11ll11() && var1.getMessage() != null) {
         String var2 = var1.getMessage().trim();
         String var3 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudAvatarApi().getPrefix();
         if (var2.startsWith(var3) && var2.length() > var3.length()) {
            String var4 = var2.substring(var3.length());
            int var5 = var4.indexOf(32);
            String var6 = (var5 < 0 ? var4 : var4.substring(0, var5)).toLowerCase(Locale.ROOT);
            String var7 = var5 < 0 ? "" : var4.substring(var5 + 1).trim();

            for (org.zenith.base.scripting.IllI1l1l1 var9 : new ArrayList<>(this.ll1Il1I111I1II11l1.values())) {
               Function var10 = var9.isRunning() ? var9.I1II11lll1lIl11Il11l1111I.get(var6) : null;
               if (var10 != null) {
                  var1.cancel();
                  this.II1Il11l111II11IIl(
                     var9,
                     var10,
                     var7,
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var9.scope, var7.isEmpty() ? new Object[0] : var7.split("\\s+"))
                  );
                  return;
               }
            }
         }
      }
   }

   private void l1IIl11lI(org.zenith.base.scripting.IllI1l1l1 var1, String var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3 != null && var3.player != null) {
         String var4 = var2.length() > 160 ? var2.substring(0, 160) + "…" : var2;
         I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vU, "[JS] " + var1.PreRenderTickEvent() + ": " + var4);
      }
   }

   public org.zenith.base.scripting.IllI1l1l1 I1lIIl1Il1lIll1lIl1l11lIlI(String var1) {
      if (var1 == null) {
         return null;
      }

      org.zenith.base.scripting.IllI1l1l1 var2 = this.ll1Il1I111I1II11l1.get(var1);
      if (var2 != null) {
         return var2;
      }

      for (org.zenith.base.scripting.IllI1l1l1 var4 : this.ll1Il1I111I1II11l1.values()) {
         if (var4.getId().equalsIgnoreCase(var1) || var4.PreRenderTickEvent().equalsIgnoreCase(var1)) {
            return var4;
         }
      }

      return null;
   }

   public String CloudPresence(Path var1) throws IOException {
      if (Files.size(var1) > 1048576L) {
         throw new IOException("файл больше 1 МБ");
      }

      String var2 = Files.readString(var1, StandardCharsets.UTF_8);
      return var2.startsWith("\ufeff") ? var2.substring(1) : var2;
   }

   public void lIll1Il1lll111l11l1I1llllI(org.zenith.base.scripting.IllI1l1l1 var1) throws IOException {
      if (var1.I11lII1l1l11IlIl1I1l1I1() != null) {
         Files.deleteIfExists(var1.I11lII1l1l11IlIl1I1l1I1());
      }
   }

   public void l1I1IlllIlI(org.zenith.base.scripting.IllI1l1l1 var1) {
      if (this.II1Il11l111II11IIl(var1)) {
         this.l1I1IlllIlI(var1, var1.isRunning() ? var1.source : null);
      } else {
         var1.I11l1lI1l111llII1111l1 = this.IllI1l1l1(var1);
         this.II1Il11l111II11IIl(var1, this.l1lll11l1l(var1));
      }
   }

   public org.zenith.base.scripting.IllI1l1l1 Animation(org.zenith.base.scripting.IllI1l1l1 var1, String var2) throws IOException {
      String var3 = I1lIII1I1l1I(var2);
      if (var1.l1I1l1lIlIl1l1IlI1l11l() == null) {
         throw new IOException("переименовать можно только скрипт-папку");
      }

      if (!var3.isBlank() && !var3.equals(var1.getId())) {
         if (this.I1lIIl1Il1lIll1lIl1l11lIlI(var3) == null && !Files.exists(this.IIlllll1lIll1IlIlIll1Il.resolve(var3))) {
            boolean var4 = this.II1Il11l111II11IIl(var1);
            this.l1I1IlllIlI(var1, true);
            var1.Il1I11I1IlllIII1 = org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.I11111ll11III1l11Il1lIllIII1l1;

            try {
               Files.move(var1.l1I1l1lIlIl1l1IlI1l11l(), this.IIlllll1lIll1IlIlIll1Il.resolve(var3));
            } catch (IOException var7) {
               if (var4) {
                  this.l1I1IlllIlI(var1, (String)null);
               }

               this.l1llIll1I1I1IIlIII11lllI1 = true;
               throw var7;
            }

            JsonElement var5 = this.l111lIlll1l.remove(var1.getId());
            this.ll1Il1I111I1II11l1.remove(var1.getId());
            if (var5 != null) {
               this.l111lIlll1l.add(var3, var5);
            }

            this.I1I111Il11l11lIlIll11I11l = true;
            this.l11IllI1I11(false);
            org.zenith.base.scripting.IllI1l1l1 var6 = this.I1lIIl1Il1lIll1lIl1l11lIlI(var3);
            if (var6 != null && var4 && !var6.isRunning()) {
               this.l1I1IlllIlI(var6, (String)null);
            }

            this.l1llIll1I1I1IIlIII11lllI1 = true;
            return var6;
         } else {
            throw new IOException("папка " + var3 + " уже есть");
         }
      } else {
         return var1;
      }
   }

   public void lIIl11l111lIIl1ll(org.zenith.base.scripting.IllI1l1l1 var1, String var2) {
      Map var3 = this.IlI1llll1lI1IlII111111I1IIlI1l.get(var1.getId());
      if (var3 != null) {
         var3.remove(var2);
      }
   }

   JsonObject lIIlIIl11Ill1l1l1IIIIII(String var1) {
      JsonElement var2 = this.l111lIlll1l.get(var1);
      if (var2 != null && var2.isJsonObject()) {
         return var2.getAsJsonObject();
      }

      JsonObject var3 = new JsonObject();
      this.l111lIlll1l.add(var1, var3);
      return var3;
   }

   public void lIlIIIl1Il1l1l() {
      this.l11IllI1I11(false);

      for (org.zenith.base.scripting.IllI1l1l1 var2 : new ArrayList<>(this.ll1Il1I111I1II11l1.values())) {
         this.l1I1IlllIlI(var2);
      }
   }

   private void I1lIIl1I1l11l1IlIIII11lIlIll1() {
      long var1 = System.currentTimeMillis();

      for (org.zenith.base.scripting.IllI1l1l1 var4 : new ArrayList<>(this.ll1Il1I111I1II11l1.values())) {
         if (var4.isRunning() && !var4.l1lllllIIllll1Il11lIII111.isEmpty()) {
            for (lIIl11l111lIIl1ll.IllI1l1l1 var6 : new ArrayList<>(var4.l1lllllIIllll1Il11lIII111)) {
               if (!var6.cancelled && var1 >= var6.I1l1lIll1Il) {
                  if (var6.IlI1Illll1l11llI11Il11lIl) {
                     var6.I1l1lIll1Il = var1 + var6.Ill1llIIIlI11I;
                  } else {
                     var6.cancelled = true;
                  }

                  this.II1Il11l111II11IIl(var4, var6.I111111IIII);
                  if (!var4.isRunning()) {
                     break;
                  }
               }
            }

            var4.l1lllllIIllll1Il11lIII111.removeIf(var0 -> var0.cancelled);
         }
      }
   }

   public static String Ill111IlI11l(Throwable var0) {
      if (var0 instanceof JavaScriptException var10) {
         Object var2 = var10.getValue();

         String var3;
         try {
            var3 = String.valueOf(I1lIIII1III1lIlIl1l.II1Il11l111II11IIl(250L, (var1x, var2x, var3x, var4) -> {
               if (var2 instanceof Scriptable var5x) {
                  Object var6x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var5x, "message");
                  return org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var6x) ? Context.toString(var2) : Context.toString(var6x);
               } else {
                  return Context.toString(var2);
               }
            }, null, new Object[0]));
         } catch (Throwable var6) {
            var3 = var2 instanceof Scriptable var5 ? "[object " + var5.getClassName() + "]" : String.valueOf(var2);
         }

         return var3 + II1Il11l111II11IIl(var10);
      } else if (var0 instanceof EcmaError var9) {
         return var9.getName() + ": " + var9.getErrorMessage() + II1Il11l111II11IIl(var9);
      } else if (var0 instanceof EvaluatorException var8) {
         return var8.details() + II1Il11l111II11IIl(var8);
      } else if (var0 instanceof RhinoException var7) {
         return var7.details() + II1Il11l111II11IIl(var7);
      } else {
         if (var0 instanceof I1lIIII1III1lIlIl1l.II1Il11l111II11IIl) {
            return var0.getMessage();
         }

         String var1 = var0.getMessage();
         return var0.getClass().getSimpleName() + (var1 == null ? "" : ": " + var1);
      }
   }

   private void l1I1IlllIlI(org.zenith.base.scripting.IllI1l1l1 var1, String var2) {
      String var3;
      try {
         var3 = this.CloudPresence(var1.I1lllI11lI1I11Il1Il11I11());
      } catch (Exception var10) {
         this.II1Il11l111II11IIl(var1, "не удалось прочитать файл: " + var10.getMessage(), true);
         return;
      }

      var1.I11l1lI1l111llII1111l1 = this.IllI1l1l1(var1);

      Script var4;
      try {
         var4 = I111IIll11l(var3, var1.getId() + "/main.deathMinutes");
      } catch (RhinoException var11) {
         String var6 = Ill111IlI11l(var11);
         if (var2 != null && var1.isRunning()) {
            var1.error = var6;
            this.II1Il11l111II11IIl(var1, "error", "не собрался, работает прошлая версия: " + var6);
            this.l1IIl11lI(var1, var6);
            return;
         }

         this.II1Il11l111II11IIl(var1, var6, true);
         return;
      }

      if (var1.isRunning() || !var1.I11IIllIIIIl.isEmpty()) {
         this.l1I1IlllIlI(var1, true);
      }

      lIlI1I111IIlI11I1I1l.IllI1l1l1 var5 = lIlI1I111IIlI11I1I1l.lIl11I1111lIll1lIll(var1);
      var1.IlIl1lIIllII1l111I = var5 != null && !var5.mine();
      this.II1Il11l111II11IIl(var1, var3);
      if (var1.IIIIII1l11111I1I > 3) {
         this.II1Il11l111II11IIl(var1, "скрипту нужна версия API " + var1.IIIIII1l11111I1I + ", у клиента 3", true);
      } else {
         String var12 = this.II1Il11l111II11IIl(var1, var4, var3);
         if (var12 != null) {
            if (var2 != null) {
               this.II1Il11l111II11IIl(var1, "error", "ошибка при запуске, возвращаю прошлую версию: " + var12);
               this.l1IIl11lI(var1, var12);

               try {
                  Script var7 = I111IIll11l(var2, var1.getId() + "/main.deathMinutes");
                  this.II1Il11l111II11IIl(var1, var2);
                  String var8 = this.II1Il11l111II11IIl(var1, var7, var2);
                  if (var8 == null) {
                     var1.error = var12;
                     return;
                  }
               } catch (RhinoException var9) {
               }
            }

            this.II1Il11l111II11IIl(var1, var12, true);
         }
      }
   }

   public Path IlI1I1l1l1llIl1l1l1l1ll() {
      if (__avt == 23070) {
         return this.IIlllll1lIll1IlIlIll1Il;
      } else {
         throw new IllegalStateException();
      }
   }

   private void IIIlII1Il1l111lI1() {
      try {
         Path var1 = this.llllI1ll1Il1IIlIl11I11llI.resolveSibling(".state.json.tmp");
         Files.writeString(var1, IlIIlllII11lIIIIllIIIlIlllIl.toJson(this.l111lIlll1l), StandardCharsets.UTF_8);
         Files.move(var1, this.llllI1ll1Il1IIlIl11I11llI, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      } catch (Exception var2) {
         lIll11Il11.warn("Не удалось сохранить состояние скриптов", var2);
      }
   }

   void l1I1IlllIlI(org.zenith.base.scripting.IllI1l1l1 var1, boolean var2) {
      if (var2 && var1.isRunning()) {
         this.II1Il11l111II11IIl(var1, org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.III1Ill11I1l1III);
      }

      this.Animation(var1);
      this.MojangApi(var1);

      for (ScriptModule var4 : var1.I11IIllIIIIl.values()) {
         var4.release();
         if (var4.isEnabledRaw()) {
            var4.toggle();
         }

         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().IllI1l1l1(var4);
         this.I111Il11I1IlIIlIl.add(var4);
      }

      if (!var1.I11IIllIIIIl.isEmpty()) {
         this.l1llIll1I1I1IIlIII11lllI1 = true;
      }

      var1.I11IIllIIIIl.clear();
      this.Ill111IlI11l(var1);
      var1.l1lllllIIllll1Il11lIII111.clear();
      var1.llII1111111lll1l1l.clear();
      var1.l1lIlIlIIIllllll1II1II1I1.clear();
      var1.I1II11lll1lIl11Il11l1111I.clear();
      var1.I1lIlII1IIlIlI.clear();
      if (var1.llll1lII1IIl1lI1Ill1I1Il11ll1l != null) {
         var1.llll1lII1IIl1lI1Ill1I1Il11ll1l.flush();
      }

      var1.scope = null;
      if (var1.Il1I11I1IlllIII1 == org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.lll1I11Illll111lIIlllII) {
         var1.Il1I11I1IlllIII1 = org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.I11111ll11III1l11Il1lIllIII1l1;
      }
   }

   public static String I1lIII1I1l1I(String var0) {
      String var1 = var0.replaceAll("[^\\p{L}\\p{N}_.-]", "_");
      return var1.length() > 48 ? var1.substring(0, 48) : var1;
   }

   public void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1, int var2) {
      for (lIIl11l111lIIl1ll.IllI1l1l1 var4 : var1.l1lllllIIllll1Il11lIII111) {
         if (var4.l111IlIlllIlIIl1lllI1II1 == var2) {
            var4.cancelled = true;
         }
      }
   }

   public void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1, Map<String, String> var2) throws IOException {
      String var3 = this.CloudPresence(var1.I1lllI11lI1I11Il1Il11I11());
      String[] var4 = var3.split("\n", -1);
      LinkedHashMap var5 = new LinkedHashMap(var2);
      ArrayList var6 = new ArrayList();
      int var7 = 0;

      for (int var8 = 0; var8 < var4.length; var8++) {
         String var9 = var4[var8];
         String var10 = var9.trim();
         if (var8 < 30 && var10.startsWith("//")) {
            String var11 = var10.substring(2).trim();
            if (var11.startsWith("@")) {
               int var12 = var11.indexOf(32);
               String var13 = (var12 < 0 ? var11.substring(1) : var11.substring(1, var12)).toLowerCase(Locale.ROOT);
               if (var5.containsKey(var13)) {
                  String var14 = clean((String)var5.remove(var13));
                  if (!var14.isEmpty()) {
                     var6.add("// @" + var13 + " " + var14);
                  }

                  var7 = var6.size();
               } else {
                  var6.add(var9);
                  var7 = var6.size();
               }
               continue;
            }
         }

         var6.add(var9);
      }

      ArrayList var15 = new ArrayList();

      for (Entry var17 : var5.entrySet()) {
         String var18 = clean((String)var17.getValue());
         if (!var18.isEmpty()) {
            var15.add("// @" + (String)var17.getKey() + " " + var18);
         }
      }

      var6.addAll(var7, var15);
      this.II1Il11l111II11IIl(var1, var1.I1lllI11lI1I11Il1Il11I11(), String.join("\n", var6));
      this.II1Il11l111II11IIl(var1, this.CloudPresence(var1.I1lllI11lI1I11Il1Il11I11()));
      var1.I11l1lI1l111llII1111l1 = this.IllI1l1l1(var1);
   }

   public void flush() {
      for (org.zenith.base.scripting.IllI1l1l1 var2 : this.ll1Il1I111I1II11l1.values()) {
         if (var2.isRunning()) {
            this.MojangApi(var2);
         }

         if (var2.llll1lII1IIl1lI1Ill1I1Il11ll1l != null) {
            var2.llll1lII1IIl1lI1Ill1I1Il11ll1l.flush();
         }
      }

      if (this.I1I111Il11l11lIlIll11I11l) {
         this.I1I111Il11l11lIlIll11I11l = false;
         this.IIIlII1Il1l111lI1();
      }
   }

   private void lIIIl1IllIlIIll1II() {
      this.l11IllI1I11(false);

      for (org.zenith.base.scripting.IllI1l1l1 var2 : new ArrayList<>(this.ll1Il1I111I1II11l1.values())) {
         long var3 = this.IllI1l1l1(var2);
         if (var3 != var2.I11l1lI1l111llII1111l1) {
            var2.I11l1lI1l111llII1111l1 = var3;
            if (this.II1Il11l111II11IIl(var2)) {
               this.II1Il11l111II11IIl(var2, "info", "файл изменён, перезагружаю");
               this.l1I1IlllIlI(var2, var2.isRunning() ? var2.source : null);
            } else {
               this.II1Il11l111II11IIl(var2, this.l1lll11l1l(var2));
            }
         }
      }
   }

   void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1, org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1 var2, Object... var3) {
      for (Function var5 : new ArrayList<>(var1.II1Il11l111II11IIl(var2))) {
         if (!var1.isRunning() && var2 != org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.III1Ill11I1l1III) {
            return;
         }

         if (var2 == org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.III1Ill11I1l1III) {
            org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI var6 = var1.Il1I11I1IlllIII1;
            var1.Il1I11I1IlllIII1 = org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.lll1I11Illll111lIIlllII;
            this.II1Il11l111II11IIl(var1, var5, var3);
            if (var1.Il1I11I1IlllIII1 == org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.lll1I11Illll111lIIlllII) {
               var1.Il1I11I1IlllIII1 = var6;
            }
         } else {
            this.II1Il11l111II11IIl(var1, var5, var3);
         }
      }
   }

   public Path MojangApi(org.zenith.base.scripting.IllI1l1l1 var1, String var2) throws IOException {
      if (var1.l1I1l1lIlIl1l1IlI1l11l() == null) {
         Path var7 = var1.I1lllI11lI1I11Il1Il11I11().toAbsolutePath().normalize();
         if (!var7.getFileName().toString().equals(Path.of(var2).getFileName().toString())) {
            throw new IOException("у одиночного скрипта есть только " + var7.getFileName());
         } else {
            return var7;
         }
      } else {
         Path var3 = var1.l1I1l1lIlIl1l1IlI1l11l().toAbsolutePath().normalize();
         Path var4 = var3.resolve(var2).toAbsolutePath().normalize();
         if (!var4.startsWith(var3)) {
            throw new IOException("путь вне папки скрипта");
         }

         for (Path var6 : var3.relativize(var4)) {
            if (var6.toString().startsWith(".")) {
               throw new IOException("служебные файлы с точкой в начале имени трогать нельзя");
            }
         }

         return var4;
      }
   }

   public org.zenith.base.scripting.IllI1l1l1 lIIIlI1III1(org.zenith.base.scripting.IllI1l1l1 var1) throws IOException {
      if (var1.l1I1l1lIlIl1l1IlI1l11l() == null) {
         throw new IOException("одиночный .deathMinutes дублируется копированием файла");
      }

      String var2 = var1.getId() + "_copy";
      String var3 = var2;

      for (int var4 = 2; this.I1lIIl1Il1lIll1lIl1l11lIlI(var3) != null || Files.exists(this.IIlllll1lIll1IlIlIll1Il.resolve(var3)); var4++) {
         var3 = var2 + var4;
      }

      Path var12 = this.IIlllll1lIll1IlIlIll1Il.resolve(var3);

      try (Stream var5 = Files.walk(var1.l1I1l1lIlIl1l1IlI1l11l())) {
         for (Path var7 : var5::iterator) {
            String var8 = var7.getFileName().toString();
            if (!var8.equals("storage.json") && !var8.endsWith(".tmp") && !var8.equals(".origin.json")) {
               Path var9 = var12.resolve(var1.l1I1l1lIlIl1l1IlI1l11l().relativize(var7).toString());
               if (Files.isDirectory(var7)) {
                  Files.createDirectories(var9);
               } else {
                  Files.copy(var7, var9);
               }
            }
         }
      }

      this.l11IllI1I11(false);
      org.zenith.base.scripting.IllI1l1l1 var13 = this.I1lIIl1Il1lIll1lIl1l11lIlI(var3);
      if (var13 != null) {
         this.II1Il11l111II11IIl(var13, Map.of("name", var1.PreRenderTickEvent() + " (копия)"));
      }

      return var13;
   }

   public void IIl1IlII1III1IIl1IIl(org.zenith.base.scripting.IllI1l1l1 var1) throws IOException {
      this.l1I1IlllIlI(var1, true);
      var1.Il1I11I1IlllIII1 = org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.I11111ll11III1l11Il1lIllIII1l1;
      Path var2 = this.IIlllll1lIll1IlIlIll1Il.resolve(".trash");
      Files.createDirectories(var2);
      String var3 = new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date());
      Path var4 = var1.l1I1l1lIlIl1l1IlI1l11l() == null ? var1.I1lllI11lI1I11Il1Il11I11() : var1.l1I1l1lIlIl1l1IlI1l11l();
      Files.move(var4, var2.resolve(var1.getId() + "-" + var3 + (var1.l1I1l1lIlIl1l1IlI1l11l() == null ? ".deathMinutes" : "")));
      this.l111lIlll1l.remove(var1.getId());
      this.I1I111Il11l11lIlIll11I11l = true;
      this.ll1Il1I111I1II11l1.remove(var1.getId());
      this.l1llIll1I1I1IIlIII11lllI1 = true;
   }

   private void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1, long var2) {
      long var4 = System.nanoTime();
      if (var4 - var1.Il1IIIlll1IIl1l1I11Ill11lI >= 1000000000L) {
         if (var1.Il1IIIlll1IIl1l1I11Ill11lI != 0L) {
            if (var1.lIlI11I1lIIlI1l > 350000000L) {
               var1.IllllII1llllII1l1++;
               if (var1.IllllII1llllII1l1 == 2) {
                  this.II1Il11l111II11IIl(var1, "warn", "скрипт занимает " + var1.lIlI11I1lIIlI1l / 1000000L + " мс в секунду — игра тормозит");
               }

               if (var1.IllllII1llllII1l1 >= 5 && var1.isRunning()) {
                  var1.Il1IIIlll1IIl1l1I11Ill11lI = var4;
                  var1.lIlI11I1lIIlI1l = 0L;
                  var1.IllllII1llllII1l1 = 0;
                  this.II1Il11l111II11IIl(var1, "пять секунд подряд занимал больше 350 мс в секунду и тормозил игру", true);
                  return;
               }
            } else {
               var1.IllllII1llllII1l1 = 0;
            }
         }

         var1.Il1IIIlll1IIl1l1I11Ill11lI = var4;
         var1.lIlI11I1lIIlI1l = 0L;
      }

      var1.lIlI11I1lIIlI1l += var2;
   }

   private void l1IIl11lI(org.zenith.base.scripting.IllI1l1l1 var1) {
      JsonObject var2 = var1.lIIIl1ll11ll1IlIII.has("modules") && var1.lIIIl1ll11ll1IlIII.get("modules").isJsonObject()
         ? var1.lIIIl1ll11ll1IlIII.getAsJsonObject("modules")
         : new JsonObject();

      for (ScriptModule var4 : var1.I11IIllIIIIl.values()) {
         JsonObject var5 = var2.has(var4.getName()) && var2.get(var4.getName()).isJsonObject() ? var2.getAsJsonObject(var4.getName()) : null;
         if (var5 == null) {
            if (var4.III1l1ll1ll11I1I11l1l && !var4.isEnabledRaw()) {
               var4.toggle();
            }
         } else {
            if (var5.has("keyCode")) {
               var4.setKeyCode(var5.get("keyCode").getAsInt());
            }

            if (var5.has("keyModifiers")) {
               var4.setKeyModifiers(var5.get("keyModifiers").getAsInt());
            }

            if (var5.has("enabled") && var5.get("enabled").getAsBoolean() && !var4.isEnabledRaw()) {
               var4.toggle();
            }
         }
      }
   }

   private void Ill111IlI11l(org.zenith.base.scripting.IllI1l1l1 var1) {
      for (int var2 = var1.lIIIIl1lIl11I1l1I1lIllIl.size() - 1; var2 >= 0; var2--) {
         try {
            var1.lIIIIl1lIl11I1l1I1lIllIl.get(var2).close();
         } catch (Throwable var4) {
            lIll11Il11.warn("Скрипт {}: ошибка при снятии ресурса", var1.getId(), var4);
         }
      }

      var1.lIIIIl1lIl11I1l1I1lIllIl.clear();
   }

   public void lambda$new$0(Channel var1, int var2) {
   }

   public List<lIIl11l111lIIl1ll.l1I1IlllIlI> I1I1lI111lII1(org.zenith.base.scripting.IllI1l1l1 var1) {
      ArrayList var2 = new ArrayList();
      String var3 = var1 == null ? null : var1.PreRenderTickEvent();
      synchronized (this.I11l1III1l11l1llII) {
         for (lIIl11l111lIIl1ll.l1I1IlllIlI var6 : this.I11l1III1l11l1llII) {
            if (var3 == null || var6.II1I11IIl().equals(var3)) {
               var2.add(var6);
            }
         }

         return var2;
      }
   }

   private String l1lll11l1l(org.zenith.base.scripting.IllI1l1l1 var1) {
      try {
         return this.CloudPresence(var1.I1lllI11lI1I11Il1Il11I11());
      } catch (Exception var3) {
         return "";
      }
   }

   public boolean II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1) {
      JsonObject var2 = this.lIIlIIl11Ill1l1l1IIIIII(var1.getId());
      return var2.has("enabled") && var2.get("enabled").getAsBoolean();
   }

   private void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1, String var2) {
      var1.name = var1.getId();
      var1.lI1l11Il111IIllIII1l1 = "";
      var1.version = "";
      var1.description = "";
      var1.ll1111I11IIll1 = "";
      var1.lll11llI1llIllllI1l11 = "";
      var1.l1IIIIIl1Il1I = "";
      var1.II11lIl1111I1 = "";
      var1.color = -1;
      String[] var3 = var2.split("\n", 40);

      for (int var4 = 0; var4 < Math.min(var3.length, 30); var4++) {
         String var5 = var3[var4].trim();
         if (var5.startsWith("//")) {
            var5 = var5.substring(2).trim();
            if (var5.startsWith("@")) {
               int var6 = var5.indexOf(32);
               if (var6 >= 0) {
                  String var7 = var5.substring(1, var6).toLowerCase(Locale.ROOT);
                  String var8 = var5.substring(var6 + 1).trim();
                  if (var8.length() > 120) {
                     var8 = var8.substring(0, 120);
                  }

                  switch (var7) {
                     case "name":
                        var1.name = var8;
                        break;
                     case "author":
                        var1.lI1l11Il111IIllIII1l1 = var8;
                        break;
                     case "version":
                        var1.version = var8;
                        break;
                     case "description":
                        var1.description = var8;
                        break;
                     case "tags":
                        var1.ll1111I11IIll1 = var8;
                        break;
                     case "link":
                        var1.lll11llI1llIllllI1l11 = var8;
                        break;
                     case "net":
                        var1.l1IIIIIl1Il1I = var8;
                        break;
                     case "permissions":
                     case "perms":
                        var1.II11lIl1111I1 = var8;
                        break;
                     case "color":
                        try {
                           var1.color = (int)Long.parseLong(var8.replace("#", ""), 16) | 0xFF000000;
                        } catch (NumberFormatException var13) {
                        }
                        break;
                     case "api":
                        try {
                           var1.IIIIII1l11111I1I = Integer.parseInt(var8);
                        } catch (NumberFormatException var12) {
                        }
                  }
               }
            }
         }
      }
   }

   private long IllI1l1l1(org.zenith.base.scripting.IllI1l1l1 var1) {
      long var2 = 17L;

      try {
         if (var1.l1I1l1lIlIl1l1IlI1l11l() == null) {
            BasicFileAttributes var8 = Files.readAttributes(var1.I1lllI11lI1I11Il1Il11I11(), BasicFileAttributes.class);
            var2 = var2 * 31L + var8.lastModifiedTime().toMillis();
            return var2 * 31L + var8.size();
         }

         final TreeMap var4 = new TreeMap();
         Files.walkFileTree(var1.l1I1l1lIlIl1l1IlI1l11l(), EnumSet.noneOf(FileVisitOption.class), 4, new SimpleFileVisitor<Path>() {
            private static final int __avt = 23070;

            private static int __aetherealVaultGate() {
               return 23070;
            }

            public FileVisitResult postVisitDirectory(Path var1, IOException var2x) {
               return FileVisitResult.CONTINUE;
            }

            public FileVisitResult visitFile(Path var1, BasicFileAttributes var2x) {
               if (__avt == 23070) {
                  if (!var1.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".deathMinutes")) {
                     return FileVisitResult.CONTINUE;
                  }

                  BasicFileAttributes var3 = var2x;
                  if (var2x.isSymbolicLink()) {
                     try {
                        var3 = Files.readAttributes(var1, BasicFileAttributes.class);
                     } catch (IOException var5) {
                        return FileVisitResult.CONTINUE;
                     }
                  }

                  if (var3.isRegularFile()) {
                     var4.put(var1, new long[]{var3.lastModifiedTime().toMillis(), var3.size()});
                  }

                  return FileVisitResult.CONTINUE;
               } else {
                  throw new IllegalStateException();
               }
            }

            public FileVisitResult visitFileFailed(Path var1, IOException var2x) {
               if (__avt == 23070) {
                  return FileVisitResult.CONTINUE;
               } else {
                  throw new IllegalStateException();
               }
            }
         });

         for (Entry var6 : var4.entrySet()) {
            var2 = var2 * 31L + ((Path)var6.getKey()).toString().hashCode();
            var2 = var2 * 31L + ((long[])var6.getValue())[0];
            var2 = var2 * 31L + ((long[])var6.getValue())[1];
         }
      } catch (IOException | UncheckedIOException var7) {
      }

      return var2;
   }

   public void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1, String var2, String var3) {
      String var4 = var1 == null ? "deathMinutes" : var1.PreRenderTickEvent();
      if (var3.length() > 2000) {
         var3 = var3.substring(0, 2000) + "…";
      }

      boolean var5 = "error".equals(var2) || "warn".equals(var2);
      boolean var6 = var5;
      long var7 = 0L;
      long var9 = System.currentTimeMillis();
      synchronized (this.I11l1III1l11l1llII) {
         this.I11l1III1l11l1llII.addLast(new lIIl11l111lIIl1ll.l1I1IlllIlI(var9, var4, var2, var3));

         while (this.I11l1III1l11l1llII.size() > 1000) {
            this.I11l1III1l11l1llII.removeFirst();
         }

         this.IlI11lIl11I++;
         if (!var5) {
            long[] var12 = this.III11lI1ll1llII1II1.computeIfAbsent(var4, var0 -> new long[3]);
            if (var9 - var12[0] >= 1000L) {
               var7 = var12[2];
               var12[0] = var9;
               var12[1] = 0L;
               var12[2] = 0L;
            }

            if (var12[1] < 20L) {
               var12[1]++;
               var6 = true;
            } else {
               var12[2]++;
            }
         }
      }

      if (var7 > 0L) {
         lIll11Il11.info("[JS:{}] … ещё {} строк не продублировано в лог игры (смотри консоль скриптов)", var4, var7);
      }

      if (var6) {
         if (var5) {
            lIll11Il11.warn("[JS:{}] {}", var4, var3);
         } else {
            lIll11Il11.info("[JS:{}] {}", var4, var3);
         }
      }
   }

   public List<lIIl11l111lIIl1ll.l1I1IlllIlI> l1llII1lll1I1II() {
      synchronized (this.I11l1III1l11l1llII) {
         return new ArrayList<>(this.I11l1III1l11l1llII);
      }
   }

   private void lIlI1ll1I1lIIII1() {
      ArrayList var1 = new ArrayList<>(this.I111Il11I1IlIIlIl);
      this.I111Il11I1IlIIlIl.clear();

      try {
         if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI() != null) {
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().refreshModules(var1);
         }
      } catch (Throwable var3) {
         lIll11Il11.warn("Не удалось обновить меню после скриптов", var3);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public org.zenith.base.scripting.IllI1l1l1 II1Il11l111II11IIl_R1(org.zenith.base.scripting.IllI1l1l1 var1) {
      return null;
   }

   public void l1I1IIl111Il1l1l(org.zenith.base.scripting.IllI1l1l1 var1) {
      JsonObject var2 = this.lIIlIIl11Ill1l1l1IIIIII(var1.getId());
      boolean var3 = var1.isRunning();
      if (var3) {
         this.l1I1IlllIlI(var1, true);
         var1.Il1I11I1IlllIII1 = org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.I11111ll11III1l11Il1lIllIII1l1;
      }

      var2.remove("modules");
      var2.remove("settings");
      this.I1I111Il11l11lIlIll11I11l = true;
      if (var3) {
         this.l1I1IlllIlI(var1, (String)null);
      }
   }

   public org.zenith.base.scripting.IllI1l1l1 IIlIlll11I1III1IIlIl111111ll(String var1, String var2) throws IOException {
      String var3 = I1lIII1I1l1I(var1);
      if (!var3.isBlank() && this.I1lIIl1Il1lIll1lIl1l11lIlI(var3) == null && !Files.exists(this.IIlllll1lIll1IlIlIll1Il.resolve(var3))) {
         Path var4 = this.IIlllll1lIll1IlIlIll1Il.resolve(var3);
         Files.createDirectories(var4);
         Files.writeString(var4.resolve("main.deathMinutes"), Animation.l11II1IIl1IIlIll1IIl(var2, var1), StandardCharsets.UTF_8);
         this.l11IllI1I11(false);
         return this.I1lIIl1Il1lIll1lIl1l11lIlI(var3);
      } else {
         throw new IOException("скрипт с таким именем уже есть");
      }
   }

   public void l1I1IlllIlI(org.zenith.base.scripting.IllI1l1l1 var1, Path var2) throws IOException {
      if (var1.l1I1l1lIlIl1l1IlI1l11l() == null) {
         throw new IOException("у одиночного .deathMinutes нет папки для аватарки");
      }

      if (Files.size(var2) > 4194304L) {
         throw new IOException("картинка больше 4 МБ");
      }

      byte[] var3 = Files.readAllBytes(var2);
      int[] var4 = org.zenith.base.scripting.II1Il11l111II11IIl.lI1IlIl1I11II111l11l(var3);
      if (var4[0] <= 2048 && var4[1] <= 2048) {
         try {
            NativeImage var5 = NativeImage.read(new ByteArrayInputStream(var3));

            try {
               if (var5.getWidth() > 2048 || var5.getHeight() > 2048) {
                  throw new IOException("картинка больше 2048×2048");
               }
            } catch (Throwable var9) {
               if (var5 != null) {
                  try {
                     var5.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }
               }

               throw var9;
            }

            if (var5 != null) {
               var5.close();
            }
         } catch (IOException var10) {
            throw var10;
         } catch (Exception var11) {
            throw new IOException("нужен PNG");
         }

         Files.write(var1.I11lII1l1l11IlIl1I1l1I1(), var3);
      } else {
         throw new IOException("картинка больше 2048×2048");
      }
   }

   @EventTarget(0)
   public void onClientTick(ClientTickEvent var1) {
      this.ticks++;
      if (this.ticks % 20 == 0) {
         this.lIIIl1IllIlIIll1II();
      }

      this.I1lIIl1I1l11l1IlIIII11lIlIll1();
      this.llIl1l11lllIIlIll1l11IlIIIl.tick();
      if (this.ticks % 100 == 0) {
         this.flush();
      }

      if (this.l1llIll1I1I1IIlIII11lllI1) {
         this.l1llIll1I1I1IIlIII11lllI1 = false;
         this.lIlI1ll1I1lIIII1();
      }
   }

   void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1, String var2, boolean var3) {
      boolean var4 = var1.isRunning();
      var1.error = var2;
      var1.llllllIlIIlIll11ll11ll1llll1 = System.currentTimeMillis();
      this.II1Il11l111II11IIl(var1, "error", var2);
      if (var4 || !var1.I11IIllIIIIl.isEmpty()) {
         var1.Il1I11I1IlllIII1 = org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.Illl111IlllIlllI1IIII1l11;
         this.l1I1IlllIlI(var1, false);
      }

      var1.Il1I11I1IlllIII1 = org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.Illl111IlllIlllI1IIII1l11;
      if (var3) {
         this.l1IIl11lI(var1, "остановлен: " + var2);
      }
   }

   public List<Path> I1l11IIlIIIll1l1lI1II(org.zenith.base.scripting.IllI1l1l1 var1) {
      ArrayList var2 = new ArrayList();
      if (var1.l1I1l1lIlIl1l1IlI1l11l() == null) {
         var2.add(var1.I1lllI11lI1I11Il1Il11I11());
         return var2;
      }

      try (Stream var3 = Files.walk(var1.l1I1l1lIlIl1l1IlI1l11l(), 4)) {
         var3.filter(var0 -> Files.isRegularFile(var0))
            .filter(
               var0 -> {
                  String var1x = var0.getFileName().toString().toLowerCase(Locale.ROOT);
                  return !var1x.equals("storage.json")
                     && !var1x.endsWith(".tmp")
                     && !var1x.startsWith(".")
                     && (var1x.endsWith(".deathMinutes") || var1x.endsWith(".json") || var1x.endsWith(".sizeList") || var1x.endsWith(".txt"));
               }
            )
            .sorted(
               (var1x, var2x) -> var1x.equals(var1.I1lllI11lI1I11Il1Il11I11())
                  ? -1
                  : (var2x.equals(var1.I1lllI11lI1I11Il1Il11I11()) ? 1 : var1x.compareTo(var2x))
            )
            .limit(200L)
            .forEach(var2::add);
      } catch (IOException | UncheckedIOException var8) {
      }

      return var2;
   }

   public void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1, Path var2, String var3) throws IOException {
      Path var4 = (var1.l1I1l1lIlIl1l1IlI1l11l() == null ? this.IIlllll1lIll1IlIlIll1Il : var1.l1I1l1lIlIl1l1IlI1l11l()).toAbsolutePath().normalize();
      Path var5 = var2.toAbsolutePath().normalize();
      if (!var5.startsWith(var4)) {
         throw new IOException("путь вне папки скрипта");
      }

      for (Path var7 : var4.relativize(var5)) {
         if (var7.toString().startsWith(".")) {
            throw new IOException("служебные файлы с точкой в начале имени трогать нельзя");
         }
      }

      if (MojangApi.II1Il11l111II11IIl(var3) > 1048576) {
         throw new IOException("файл больше 1 МБ");
      }

      Files.createDirectories(var5.getParent());
      Path var8 = var5.resolveSibling(var5.getFileName() + ".tmp");
      Files.writeString(var8, var3, StandardCharsets.UTF_8);
      Files.move(var8, var5, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      if (var5.getFileName().toString().equalsIgnoreCase("CHANGELOG.sizeList")) {
         this.llI1IIlll1llI1l.clear();
      }
   }

   public Path IIIlll111l111(org.zenith.base.scripting.IllI1l1l1 var1) throws IOException {
      Path var2 = this.IIlllll1lIll1IlIlIll1Il.resolve(".exports");
      Files.createDirectories(var2);
      String var3 = var1.IllIIlIl11llIIlIIl1().isBlank() ? "" : "-v" + var1.IllIIlIl11llIIlIIl1();
      Path var4 = var2.resolve(var1.getId() + var3 + ".zjs");
      Files.write(var4, lIlI1I111IIlI11I1I1l.Ill1lI1III11I111IlIIl(var1));
      return var4;
   }

   public List<String> l1I1IlllIlI(org.zenith.base.scripting.IllI1l1l1 var1, int var2) {
      ArrayList var3 = new ArrayList();
      if (var1.l1I1l1lIlIl1l1IlI1l11l() == null) {
         return var3;
      }

      Path var4 = var1.l1I1l1lIlIl1l1IlI1l11l().resolve("CHANGELOG.sizeList");
      lIIl11l111lIIl1ll.II1Il11l111II11IIl var5 = this.llI1IIlll1llI1l.get(var4);

      lIIl11l111lIIl1ll.II1Il11l111II11IIl var6;
      try {
         BasicFileAttributes var7 = Files.readAttributes(var4, BasicFileAttributes.class);
         if (!var7.isRegularFile()) {
            var6 = lI1III1III;
         } else {
            long var8 = var7.lastModifiedTime().toMillis();
            if (var5 != null && var5.modified() == var8 && var5.size() == var7.size()) {
               var6 = var5;
            } else {
               ArrayList var10 = new ArrayList();

               for (String var14 : this.CloudPresence(var4).split("\n")) {
                  String var15 = var14.trim();
                  if (var15.startsWith("## ") || var15.startsWith("- ")) {
                     var10.add(var15);
                  }
               }

               var6 = new lIIl11l111lIIl1ll.II1Il11l111II11IIl(var8, var7.size(), List.copyOf(var10));
            }
         }
      } catch (IOException var16) {
         var6 = lI1III1III;
      }

      if (var6 != var5) {
         this.llI1IIlll1llI1l.put(var4, var6);
      }

      for (String var18 : var6.lines()) {
         var3.add(var18);
         if (var3.size() >= var2) {
            break;
         }
      }

      return var3;
   }

   private static String II1Il11l111II11IIl(RhinoException var0) {
      String var1 = var0.sourceName();
      int var2 = var0.lineNumber();
      if (var1 != null && var2 > 0) {
         int var3 = var1.lastIndexOf(47);
         return " (" + (var3 >= 0 ? var1.substring(var3 + 1) : var1) + ":" + var2 + ")";
      } else {
         return "";
      }
   }

   public Map<String, List<String>> lIlIlIII1I11l11II11ll1() {
      if (this.I11IlIIIIlIIlll1IIllIl1 != null) {
         return this.I11IlIIIIlIIlll1IIllIl1;
      }

      LinkedHashMap var1 = new LinkedHashMap();

      try {
         org.zenith.base.scripting.IllI1l1l1 var2 = this.l1IIlIIlI11lII1();
         ScriptableObject var3 = var2.scope;

         for (String var7 : IlI11I1llI1IIlIIIIlII1l1.l1IllIlIII1IIl11ll1Illl1llll) {
            Object var8 = ScriptableObject.getProperty(var3, var7);
            var1.put(var7, I1l11IIlIIIll1l1lI1II(var8));
            if (var8 instanceof ScriptableObject var9) {
               for (Object var13 : var9.getAllIds()) {
                  Object var14 = var9.get(String.valueOf(var13), var9);
                  if (var14 instanceof ScriptableObject var15 && !(var14 instanceof Function)) {
                     var1.put(var7 + "." + var13, I1l11IIlIIIll1l1lI1II(var15));
                  }
               }
            }
         }
      } catch (Throwable var16) {
         lIll11Il11.warn("Не удалось собрать подсказки API", var16);
      }

      this.I11IlIIIIlIIlll1IIllIl1 = var1;
      return var1;
   }

   public JsonElement l1lll11l1l(org.zenith.base.scripting.IllI1l1l1 var1, String var2) {
      Map var3 = this.IlI1llll1lI1IlII111111I1IIlI1l.get(var1.getId());
      return var3 == null ? null : (JsonElement)var3.get(var2);
   }

   private String II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1, Script var2, String var3) {
      var1.error = "";
      var1.lIIl1IIll111I = 0;
      var1.lIIIl1ll11ll1IlIII = this.lIIlIIl11Ill1l1l1IIIIII(var1.getId());
      var1.llll1lII1IIl1lI1Ill1I1Il11ll1l = new MojangApi(this.lIIl11l111lIIl1ll(var1));
      Context var4 = I1lIIII1III1lIlIl1l.IlI1Il111lIlIl11I();

      try {
         var1.scope = I1lIIII1III1lIlIl1l.II1Il11l111II11IIl(var4);
         IlI11I1llI1IIlIIIIlII1l1.II1Il11l111II11IIl(this, var1, var1.scope);
      } catch (RuntimeException var7) {
         Context.exit();
         this.Ill111IlI11l(var1);
         return "не удалось подготовить окружение: " + var7.getMessage();
      }

      Context.exit();
      var1.Il1I11I1IlllIII1 = org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.lll1I11Illll111lIIlllII;

      try {
         I1lIIII1III1lIlIl1l.II1Il11l111II11IIl(3000L, (var1x, var2x, var3x, var4x) -> var2.exec(var1x, var2x), var1.scope, new Object[0]);
      } catch (Throwable var6) {
         var1.Il1I11I1IlllIII1 = org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.Illl111IlllIlllI1IIII1l11;
         this.l1I1IlllIlI(var1, false);
         return Ill111IlI11l(var6);
      }

      var1.source = var3;
      this.l1IIl11lI(var1);
      this.II1Il11l111II11IIl(var1, org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.l11l1Il1I1I1IlI1l11l1l1ll1);
      this.l1llIll1I1I1IIlIII11lllI1 = true;
      this.II1Il11l111II11IIl(var1, "info", "запущен" + (var1.version.isBlank() ? "" : " v" + var1.version));
      return null;
   }

   public static int II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, Path var1) {
      String var2 = var0.IlIl1lIIIlIlI1ll1II1l11l1l();
      if (var2 != null && !var2.isEmpty() && var1 != null) {
         Matcher var3 = Ill1llIlIII11IlIIl1IlIl11Il1.matcher(var2);
         int var4 = -1;

         while (var3.find()) {
            if (var1.getFileName().toString().equals(var3.group(1))) {
               var4 = Integer.parseInt(var3.group(2));
            }
         }

         return var4;
      } else {
         return -1;
      }
   }

   public Object II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1, Function var2, Object... var3) {
      if (var1 != null && var2 != null && var1.isRunning() && var1.scope != null) {
         MinecraftClient var4 = MinecraftClient.getInstance();
         if (var4 != null && !var4.isOnThread()) {
            return null;
         }

         long var5 = System.nanoTime();

         try {
            Object var7 = I1lIIII1III1lIlIl1l.II1Il11l111II11IIl(250L, var2, var1.scope, var3);
            var1.lIIl1IIll111I = 0;
            return var7;
         } catch (I1lIIII1III1lIlIl1l.II1Il11l111II11IIl var18) {
            long var22 = System.currentTimeMillis();
            if (var18.getMessage() != null && var18.getMessage().contains("памят")) {
               this.II1Il11l111II11IIl(var1, var18.getMessage(), true);
            } else {
               if (var22 - var1.lI1l1lIl1lIlII11IIlllII > 30000L) {
                  var1.lI1l1lIl1lIlII11IIlllII = var22;
                  var1.lI1l1IIIllIIlll1I1I111II1l = 0;
               }

               var1.lI1l1IIIllIIlll1I1I111II1l++;
               var1.error = var18.getMessage();
               if (var1.lI1l1IIIllIIlll1I1I111II1l >= 3) {
                  this.II1Il11l111II11IIl(var1, "трижды за 30 секунд превысил лимит времени — " + var18.getMessage(), true);
               } else {
                  this.II1Il11l111II11IIl(var1, "warn", "вызов прерван: " + var18.getMessage() + " (" + var1.lI1l1IIIllIIlll1I1I111II1l + "/3)");
               }
            }
         } catch (StackOverflowError var19) {
            this.II1Il11l111II11IIl(var1, "переполнение стека (бесконечная рекурсия?)", true);
         } catch (Throwable var20) {
            String var8 = Ill111IlI11l(var20);
            var1.lIIl1IIll111I++;
            var1.error = var8;
            this.II1Il11l111II11IIl(var1, "error", var8);
            if (var1.lIIl1IIll111I >= 5) {
               this.II1Il11l111II11IIl(var1, "5 ошибок подряд, последняя: " + var8, true);
            } else if (var1.lIIl1IIll111I == 1) {
               this.l1IIl11lI(var1, var8);
            }
         } finally {
            long var12 = System.nanoTime() - var5;
            var1.lI1lIl1Il1II1 += var12;
            var1.l1IllIIllIlI1111I++;
            if (var12 > var1.Il11llll1I1l1l1llI) {
               var1.Il11llll1I1l1l1llI = var12;
            }

            this.II1Il11l111II11IIl(var1, var12);
         }

         return null;
      } else {
         return null;
      }
   }

   public long Il1IIl1II1I1Il11l1lIIll11() {
      synchronized (this.I11l1III1l11l1llII) {
         return this.IlI11lIl11I;
      }
   }

   public void l11II1IIl1IIlIll1IIl(org.zenith.base.scripting.IllI1l1l1 var1) throws IOException {
      Path var2 = this.lIIl11l111lIIl1ll(var1);
      var1.llll1lII1IIl1lI1Ill1I1Il11ll1l = null;
      Files.deleteIfExists(var2);
      this.l1I1IlllIlI(var1);
   }

   public Collection<org.zenith.base.scripting.IllI1l1l1> IIlIIll11ll1l11Il1l1I() {
      return this.ll1Il1I111I1II11l1.values();
   }

   private static String clean(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = var0.replace("\r", " ").replace("\n", " ").trim();
      return var1.length() > 120 ? var1.substring(0, 120) : var1;
   }

   public void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1, boolean var2) {
      this.lIIlIIl11Ill1l1l1IIIIII(var1.getId()).addProperty("enabled", var2);
      this.I1I111Il11l11lIlIll11I11l = true;
      if (var2) {
         if (!var1.isRunning()) {
            this.l1I1IlllIlI(var1, (String)null);
         }
      } else if (var1.Il1I11I1IlllIII1 != org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.I11111ll11III1l11Il1lIllIII1l1 || !var1.I11IIllIIIIl.isEmpty()) {
         this.l1I1IlllIlI(var1, true);
         var1.Il1I11I1IlllIII1 = org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.I11111ll11III1l11Il1lIllIII1l1;
         var1.error = "";
      }
   }

   private void II1Il11l111II11IIl_R2(org.zenith.base.scripting.IllI1l1l1 var1, Path var2) {
   }

   private org.zenith.base.scripting.IllI1l1l1 l1IIlIIlI11lII1() {
      if (this.Ill1lIIlIlIll1III1l1 != null && this.Ill1lIIlIlIll1III1l1.isRunning()) {
         return this.Ill1lIIlIlIll1III1l1;
      }

      this.Ill1lIIlIlIll1III1l1 = new org.zenith.base.scripting.IllI1l1l1(this, "console", null, this.IIlllll1lIll1IlIlIll1Il.resolve(".console.deathMinutes"));
      this.Ill1lIIlIlIll1III1l1.lIIIl1ll11ll1IlIII = new JsonObject();
      this.Ill1lIIlIlIll1III1l1.llll1lII1IIl1lI1Ill1I1Il11ll1l = new MojangApi(this.IIlllll1lIll1IlIlIll1Il.resolve(".data").resolve(".console.json"));
      Context var1 = I1lIIII1III1lIlIl1l.IlI1Il111lIlIl11I();

      try {
         this.Ill1lIIlIlIll1III1l1.scope = I1lIIII1III1lIlIl1l.II1Il11l111II11IIl(var1);
         IlI11I1llI1IIlIIIIlII1l1.II1Il11l111II11IIl(this, this.Ill1lIIlIlIll1III1l1, this.Ill1lIIlIlIll1III1l1.scope);
      } finally {
         Context.exit();
      }

      this.Ill1lIIlIlIll1III1l1.Il1I11I1IlllIII1 = org.zenith.base.scripting.IllI1l1l1.l1I1IlllIlI.lll1I11Illll111lIIlllII;
      return this.Ill1lIIlIlIll1III1l1;
   }

   private void Animation(org.zenith.base.scripting.IllI1l1l1 var1) {
      if (!var1.lll1II1IIII1111IIl111Il1II1I1.isEmpty()) {
         Map var2 = this.IlI1llll1lI1IlII111111I1IIlI1l.computeIfAbsent(var1.getId(), var0 -> new HashMap<>());

         try {
            I1lIIII1III1lIlIl1l.II1Il11l111II11IIl(250L, (var2x, var3, var4x, var5) -> {
               for (Entry var7 : var1.lll1II1IIII1111IIl111Il1II1I1.entrySet()) {
                  try {
                     var2.put((String)var7.getKey(), org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var7.getValue(), 0));
                  } catch (Throwable var9) {
                  }
               }

               return null;
            }, var1.scope, new Object[0]);
         } catch (Throwable var4) {
         }

         var1.lll1II1IIII1111IIl111Il1II1I1.clear();
      }
   }

   public void I1Il1llI1l11() {
      synchronized (this.I11l1III1l11l1llII) {
         this.I11l1III1l11l1llII.clear();
         this.IlI11lIl11I++;
      }
   }

   public lIIl11l111lIIl1ll() {
      this.IIlllll1lIll1IlIlIll1Il = org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().resolve("scripts");
      this.llllI1ll1Il1IIlIl11I11llI = this.IIlllll1lIll1IlIlIll1Il.resolve(".state.json");

      try {
         Files.createDirectories(this.IIlllll1lIll1IlIlIll1Il);
         Files.createDirectories(this.IIlllll1lIll1IlIlIll1Il.resolve(".data"));
      } catch (IOException var2) {
         lIll11Il11.error("Не удалось создать папку скриптов", var2);
      }

      this.Il1I1111Illll1IIII();
      l1lll11l1l.CloudSocial(this.IIlllll1lIll1IlIlIll1Il);
      EventManager.register(this);
      this.l11IllI1I11(true);
      ll11IIll1l11l1l1111I1.I11ll1II11ll().l1I1I1l1I();
      Thread.ofPlatform().daemon(true).name("zenith-ai-preload").start(() -> {
         IlIl1llI1II11lI111lIl1.llI1lII1lllI1l();
         llI1lI1I11lllIIllll.lIl1IIl11I1Il1llIII1();
      });
   }

   public String II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1, int var2, String var3) throws IOException {
      String var4 = var1.IllIIlIl11llIIlIIl1().isBlank() ? "1.0.0" : var1.IllIIlIl11llIIlIIl1();
      String[] var5 = var4.split("\\.");
      int[] var6 = new int[3];

      for (int var7 = 0; var7 < 3; var7++) {
         try {
            var6[var7] = var7 < var5.length ? Integer.parseInt(var5[var7].replaceAll("[^0-9]", "")) : 0;
         } catch (NumberFormatException var14) {
            var6[var7] = 0;
         }
      }

      var6[var2]++;

      for (int var15 = var2 + 1; var15 < 3; var15++) {
         var6[var15] = 0;
      }

      String var16 = var6[0] + "." + var6[1] + "." + var6[2];
      this.II1Il11l111II11IIl(var1, Map.of("version", var16));
      if (var1.l1I1l1lIlIl1l1IlI1l11l() != null) {
         Path var8 = var1.l1I1l1lIlIl1l1IlI1l11l().resolve("CHANGELOG.sizeList");
         String var9 = Files.isRegularFile(var8) ? this.CloudPresence(var8) : "# " + var1.PreRenderTickEvent() + "\n";
         String var10 = new SimpleDateFormat("dd.MM.yyyy").format(new Date());
         String var11 = "\n## v" + var16 + " — " + var10 + "\n" + (var3 != null && !var3.isBlank() ? "- " + clean(var3) : "- обновление") + "\n";
         int var12 = var9.indexOf("\n## ");
         String var13 = var12 < 0 ? var9 + var11 : var9.substring(0, var12) + var11 + var9.substring(var12);
         this.II1Il11l111II11IIl(var1, var8, var13);
      }

      this.l1I1IlllIlI(var1);
      return var16;
   }

   public JsonObject I1lIIII1III1lIlIl1l(org.zenith.base.scripting.IllI1l1l1 var1) {
      return var1.lIIIl1ll11ll1IlIII.has("settings") && var1.lIIIl1ll11ll1IlIII.get("settings").isJsonObject()
         ? var1.lIIIl1ll11ll1IlIII.getAsJsonObject("settings")
         : null;
   }

   public JsonObject IllI1l1l1(org.zenith.base.scripting.IllI1l1l1 var1, String var2) {
      JsonObject var3 = var1.lIIIl1ll11ll1IlIII.has("modules") && var1.lIIIl1ll11ll1IlIII.get("modules").isJsonObject()
         ? var1.lIIIl1ll11ll1IlIII.getAsJsonObject("modules")
         : null;
      return var3 != null && var3.has(var2) && var3.get(var2).isJsonObject() ? var3.getAsJsonObject(var2) : null;
   }

   public void llII111111(String var1) {
      if (__avt == 23070) {
         if (var1.length() > 1048576) {
            throw new IllegalArgumentException("код больше 1 МБ");
         }

         I111IIll11l(var1, "check.deathMinutes");
      } else {
         throw new IllegalStateException();
      }
   }

   private Path lIIl11l111lIIl1ll(org.zenith.base.scripting.IllI1l1l1 var1) {
      return var1.l1I1l1lIlIl1l1IlI1l11l() != null
         ? var1.l1I1l1lIlIl1l1IlI1l11l().resolve("storage.json")
         : this.IIlllll1lIll1IlIlIll1Il.resolve(".data").resolve(var1.getId() + ".json");
   }

   public int II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var1, Function var2, long var3, boolean var5) {
      if (var1.l1lllllIIllll1Il11lIII111.size() >= 256) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("у скрипта больше 256 таймеров");
      }

      lIIl11l111lIIl1ll.IllI1l1l1 var6 = new lIIl11l111lIIl1ll.IllI1l1l1(++this.IIll1lIl1lllI1IlllII1lI1l, var2, var5 ? Math.max(50L, var3) : var3, var5);
      var1.l1lllllIIllll1Il11lIII111.add(var6);
      return var6.l111IlIlllIlIIl1lllI1II1;
   }

   static Script I111IIll11l(String var0, String var1) {
      Context var2 = I1lIIII1III1lIlIl1l.IlI1Il111lIlIl11I();

      try {
         return var2.compileString(var0, var1, 1, null);
      } finally {
         Context.exit();
      }
   }

   private void MojangApi(org.zenith.base.scripting.IllI1l1l1 var1) {
      if (!var1.I11IIllIIIIl.isEmpty() || !var1.l1lIlIlIIIllllll1II1II1I1.isEmpty()) {
         JsonObject var2 = this.lIIlIIl11Ill1l1l1IIIIII(var1.getId());
         boolean var3 = false;
         JsonObject var4;
         if (var2.has("modules") && var2.get("modules").isJsonObject()) {
            var4 = var2.getAsJsonObject("modules");
         } else {
            var4 = new JsonObject();
            var2.add("modules", var4);
            var3 = true;
         }

         for (ScriptModule var6 : var1.I11IIllIIIIl.values()) {
            JsonObject var7 = var6.save();
            if (!var7.equals(var4.get(var6.getName()))) {
               var4.add(var6.getName(), var7);
               var3 = true;
            }
         }

         if (!var1.l1lIlIlIIIllllll1II1II1I1.isEmpty()) {
            JsonObject var8 = new JsonObject();

            for (Setting var10 : var1.l1lIlIlIIIllllll1II1II1I1.values()) {
               var10.safe(var8);
            }

            if (!var8.equals(var2.get("settings"))) {
               var2.add("settings", var8);
               var3 = true;
            }
         }

         if (var3) {
            this.I1I111Il11l11lIlIll11I11l = true;
         }
      }
   }

   private static List<String> I1l11IIlIIIll1l1lI1II(Object var0) {
      ArrayList var1 = new ArrayList();
      if (var0 instanceof ScriptableObject var2) {
         for (Object var6 : var2.getAllIds()) {
            var1.add(String.valueOf(var6));
         }
      }

      var1.sort(String.CASE_INSENSITIVE_ORDER);
      return var1;
   }

   public void II1Il11l111II11IIl(
      org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1 var1, java.util.function.Function<org.zenith.base.scripting.IllI1l1l1, Object[]> var2
   ) {
      for (org.zenith.base.scripting.IllI1l1l1 var4 : new ArrayList<>(this.ll1Il1I111I1II11l1.values())) {
         if (var4.isRunning() && !var4.II1Il11l111II11IIl(var1).isEmpty()) {
            this.II1Il11l111II11IIl(var4, var1, (Object[])var2.apply(var4));
         }
      }
   }

   public void shutdown() {
      ll11IIll1l11l1l1111I1.I11ll1II11ll().stop();

      for (org.zenith.base.scripting.IllI1l1l1 var2 : this.ll1Il1I111I1II11l1.values()) {
         if (var2.isRunning()) {
            this.MojangApi(var2);
         }

         if (var2.llll1lII1IIl1lI1Ill1I1Il11ll1l != null) {
            var2.llll1lII1IIl1lI1Ill1I1Il11ll1l.flush();
         }
      }

      this.I1I111Il11l11lIlIll11I11l = true;
      this.flush();
   }

   public static final class II1Il11l111II11IIl {
      private final long l1I11lIl1llI1llIIlI;
      private final long IlIl11I111lIllIIlIllI1l1;
      private final List<String> I11I1IIIl111Il1I1llIII1Il1II;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l1I11lIl1llI1llIIlI, this.IlIl11I111lIllIIlIllI1l1, this.I11I1IIIl111Il1I1llIII1Il1II);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private II1Il11l111II11IIl(long var1, long var3, List<String> var5) {
         this.l1I11lIl1llI1llIIlI = var1;
         this.IlIl11I111lIllIIlIllI1l1 = var3;
         this.I11I1IIIl111Il1I1llIII1Il1II = var5;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "modified=" + this.l1I11lIl1llI1llIIlI + ", " + "size=" + this.IlIl11I111lIllIIlIllI1l1 + ", " + "lines=" + this.I11I1IIIl111Il1I1llIII1Il1II + "]";
      }

      public long size() {
         return this.IlIl11I111lIllIIlIllI1l1;
      }

      public long modified() {
         return this.l1I11lIl1llI1llIIlI;
      }

      public List<String> lines() {
         return this.I11I1IIIl111Il1I1llIII1Il1II;
      }
   }

   public static final class IllI1l1l1 {
      final Function I111111IIII;
      final long Ill1llIIIlI11I;
      long I1l1lIll1Il;
      final boolean IlI1Illll1l11llI11Il11lIl;
      final int l111IlIlllIlIIl1lllI1II1;
      boolean cancelled;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      IllI1l1l1(int var1, Function var2, long var3, boolean var5) {
         this.l111IlIlllIlIIl1lllI1II1 = var1;
         this.I111111IIII = var2;
         this.Ill1llIIIlI11I = Math.max(0L, var3);
         this.I1l1lIll1Il = System.currentTimeMillis() + this.Ill1llIIIlI11I;
         this.IlI1Illll1l11llI11Il11lIl = var5;
      }
   }

   public static final class l1I1IlllIlI {
      private final long Il1IllII1IlI11I1I1l11Il11l1l;
      private final String IIIIlllI111l1I11Ill;
      private final String II1Ill1llIl1Il1lIlIlI;
      private final String ll11IlIlll1I1lllI11l;
      private static final int __avt = 23070;

      public String text() {
         return this.ll11IlIlll1I1lllI11l;
      }

      public String llIIIII1Il11llIllI1I1l1ll1lll() {
         return this.II1Ill1llIl1Il1lIlIlI;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "time=" + this.Il1IllII1IlI11I1I1l11Il11l1l + ", " + "script=" + this.IIIIlllI111l1I11Ill + ", " + "level=" + this.II1Ill1llIl1Il1lIlIlI + ", " + "text=" + this.ll11IlIlll1I1lllI11l + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Il1IllII1IlI11I1I1l11Il11l1l, this.IIIIlllI111l1I11Ill, this.II1Ill1llIl1Il1lIlIlI, this.ll11IlIlll1I1lllI11l);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String II1I11IIl() {
         return this.IIIIlllI111l1I11Ill;
      }

      public l1I1IlllIlI(long var1, String var3, String var4, String var5) {
         this.Il1IllII1IlI11I1I1l11Il11l1l = var1;
         this.IIIIlllI111l1I11Ill = var3;
         this.II1Ill1llIl1Il1lIlIlI = var4;
         this.ll11IlIlll1I1lllI11l = var5;
      }

      public long time() {
         return this.Il1IllII1IlI11I1I1l11Il11l1l;
      }
   }
}
