package org.zenith;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Base64;
import java.util.Date;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.NativeArray;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

final class l111lIl1l11lll11Ill11Il1111II1 {
   private static final int lIII11IlllIl = 10;
   private static final Map<String, Deque<Long>> lII1I1llll11lI1I1l = new ConcurrentHashMap<>();
   private static final int llIl1llIl1lllIII11ll1IlIlI = 150;
   private static final Map<String, long[]> lIl11IlI11l1l11l1lI1I111lIl1I = new ConcurrentHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void Animation() {
   }

   private static Scriptable IllI1l1l1(Scriptable var0) {
      HashMap var1 = new HashMap();
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      var2.II1Il11l111II11IIl("to", var1x -> {
         String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "");
         double var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0);
         double var5 = Math.max(1.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 250.0));
         String var7 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, "cubicOut");
         long var8 = System.currentTimeMillis();
         double[] var10 = var1.computeIfAbsent(var2x, var4 -> new double[]{var3, var3, var3, var8});
         double var11 = var10[0] + (var10[1] - var10[0]) * l1I1IlllIlI(var7, (var8 - var10[3]) / var5);
         if (var10[1] != var3) {
            var10[0] = var11;
            var10[1] = var3;
            var10[3] = var8;
         }

         var10[2] = var10[0] + (var10[1] - var10[0]) * l1I1IlllIlI(var7, (var8 - var10[3]) / var5);
         return var10[2];
      });
      var2.II1Il11l111II11IIl(
         "ease",
         var0x -> l1I1IlllIlI(
            org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "linear"),
            org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0)
         )
      );
      var2.II1Il11l111II11IIl(
         "pulse",
         var0x -> 0.5
            + 0.5 * Math.sin(System.currentTimeMillis() / Math.max(1.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 500.0)) * Math.PI)
      );
      var2.II1Il11l111II11IIl("reset", var1x -> {
         var1.remove(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, ""));
         return null;
      });
      return var2.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static Object II1Il11l111II11IIl(
      org.zenith.base.scripting.lIIl11l111lIIl1ll var0, Scriptable var1, org.zenith.base.scripting.IllI1l1l1 var2, Object var3, int var4
   ) {
      if (__avt == 23070) {
         if (var4 > 6 || org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var3)) {
            return null;
         } else if (var3 instanceof Function var15) {
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(
               var1,
               "exported",
               var4x -> {
                  if (var2.isRunning() && var2.lllIll1IlIIII11llll() != null) {
                     ScriptableObject var5x = var2.lllIll1IlIIII11llll();
                     Object[] var6x = new Object[var4x.length];

                     for (int var7x = 0; var7x < var4x.length; var7x++) {
                        var6x[var7x] = var4x[var7x] instanceof Function
                           ? null
                           : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(
                              var5x, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x[var7x], 0)
                           );
                     }

                     Object var8 = var0.II1Il11l111II11IIl(var2, var15, var6x);
                     return var8 instanceof Function
                        ? null
                        : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var8, 0));
                  } else {
                     throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("скрипт «" + var2.PreRenderTickEvent() + "» выключен");
                  }
               }
            );
         } else if (var3 instanceof Scriptable var5 && !(var3 instanceof NativeArray)) {
            org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var6 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1);
            Object[] var7 = var5.getIds();
            if (var7.length > 2000) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("exports больше 2000 ключей");
            }

            for (Object var11 : var7) {
               String var12 = org.zenith.base.scripting.l1I1IlllIlI.Animation(var11);
               Object var13 = var11 instanceof Number var14 ? var5.get(var14.intValue(), var5) : var5.get(var12, var5);
               var6.l1I1IlllIlI(var12, II1Il11l111II11IIl(var0, var1, var2, var13, var4 + 1));
            }

            return var6.ll11Il1II1III1lIll11ll11lIIl();
         } else {
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3, 0));
         }
      } else {
         throw new IllegalStateException();
      }
   }

   static void II1Il11l111II11IIl(org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1, ScriptableObject var2) {
      if (__avt == 23070) {
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var2);
         var3.l1I1IlllIlI("exports", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2).ll11Il1II1III1lIll11ll11lIIl());
         var3.II1Il11l111II11IIl("require", var3x -> {
            String var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, "");
            org.zenith.base.scripting.IllI1l1l1 var5 = var0.I1lIIl1Il1lIll1lIl1l11lIlI(var4);
            if (var5 == null) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("скрипт «" + var4 + "» не установлен");
            } else if (var5 == var1) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("нельзя подключить самого себя");
            } else if (!var5.isRunning()) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("скрипт «" + var5.PreRenderTickEvent() + "» выключен — включи его");
            } else {
               Scriptable var6 = var5.llIIII11l1lllI1l();
               if (var6 == null) {
                  throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("скрипт «" + var5.PreRenderTickEvent() + "» ничего не экспортирует");
               } else {
                  return II1Il11l111II11IIl(var0, var2, var5, var6, 0);
               }
            }
         });
         var3.l1I1IlllIlI("i18n", II1Il11l111II11IIl(var1, var2));
         var3.l1I1IlllIlI("anim", IllI1l1l1(var2));
         var3.l1I1IlllIlI("util", l1lll11l1l(var2));
         var3.l1I1IlllIlI("ai", II1Il11l111II11IIl(var1, var0, var2));
      } else {
         throw new IllegalStateException();
      }
   }

   private static Scriptable II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2) {
      Deque var3 = lII1I1llll11lI1I1l.computeIfAbsent(var0.getId(), var0x -> new ArrayDeque<>());
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var4.II1Il11l111II11IIl(
         "ready", var0x -> IlIl1llI1II11lI111lIl1.llI1lII1lllI1l().lIIl11l111lIIl1ll(IlIl1llI1II11lI111lIl1.llI1lII1lllI1l().lll11l11111l1l1())
      );
      var4.II1Il11l111II11IIl(
         "usage",
         var2x -> {
            long[] var3x = lIl11IlI11l1l11l1lI1I111lIl1I.get(var0.getId());
            long var4x = var3x != null && var3x[0] == System.currentTimeMillis() / 86400000L ? var3x[1] : 0L;
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
               .l1I1IlllIlI("today", (double)var4x)
               .l1I1IlllIlI("limit", 150.0)
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      var4.II1Il11l111II11IIl(
         "ask",
         var3x -> {
            String var4x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, "");
            Function var5 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var3x, 1);
            Scriptable var6 = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var3x, 2);
            org.zenith.base.scripting.l1IIl11lI.lIll1Il1lll111l11l1I1llllI(var0, "ai");
            if (var4x.isBlank()) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("ai.ask: пустой запрос");
            }

            if (var4x.length() > 8000) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("ai.ask: запрос длиннее 8000 символов");
            }

            long var7 = System.currentTimeMillis();

            while (!var3.isEmpty() && var7 - var3.peekFirst() > 60000L) {
               var3.pollFirst();
            }

            if (var3.size() >= 10) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("ai.ask: не чаще 10 раз в минуту");
            }

            long var9 = var7 / 86400000L;
            long[] var11 = lIl11IlI11l1l11l1lI1I111lIl1I.computeIfAbsent(var0.getId(), var2xx -> new long[]{var9, 0L});
            if (var11[0] != var9) {
               var11[0] = var9;
               var11[1] = 0L;
            }

            if (var11[1] >= 150L) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("ai.ask: дневной лимит 150 запросов исчерпан — он защищает твой ключ");
            }

            var11[1]++;
            var3.addLast(var7);
            if (var11[1] == 1L || var11[1] % 25L == 0L) {
               var1.II1Il11l111II11IIl(var0, "info", "ai.ask: запрос " + var11[1] + " из 150 за сутки к ключу игрока");
            }

            IlIl1llI1II11lI111lIl1 var12 = IlIl1llI1II11lI111lIl1.llI1lII1lllI1l();
            l11l1111lll var13 = var12.lll11l11111l1l1();
            if (!var12.lIIl11l111lIIl1ll(var13)) {
               l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl(var1, var0, var5, null, "нет ключа нейросети — вставь его во вкладке Scripts → AI");
               return null;
            } else {
               String var14 = var6 == null
                  ? "Отвечай кратко и по делу."
                  : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6, "system", "Отвечай кратко и по делу.");
               String var15 = var12.l1lll11l1l(var13);
               String var16 = var12.l1IIl11lI(var13);
               String var17 = var12.I1lIIII1III1lIlIl1l(var13);
               Thread.ofPlatform()
                  .daemon(true)
                  .name("zenith-script-ai")
                  .start(
                     () -> {
                        StringBuilder var9x = new StringBuilder();
                        String var10 = null;

                        try {
                           lIIlIIl11Ill1l1l1IIIIII.II1Il11l111II11IIl(
                              var13,
                              var15,
                              var16,
                              var17,
                              var14,
                              List.of(new lIIlIIl11Ill1l1l1IIIIII.IllI1l1l1(true, var4x)),
                              var9x::append,
                              () -> !var0.isRunning()
                           );
                        } catch (Exception var13x) {
                           var10 = var13x.getMessage() == null ? var13x.getClass().getSimpleName() : var13x.getMessage();
                        }

                        String var11x = var9x.toString();
                        String var12x = var10;
                        l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl(var1, var0, var5, var12x == null ? var11x : null, var12x);
                     }
                  );
               return null;
            }
         }
      );
      return var4.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static Scriptable II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1) {
      HashMap var2 = new HashMap();
      java.util.function.Function var3 = var2x -> var2.computeIfAbsent(var2x, var1xx -> {
         if (var0.l1I1l1lIlIl1l1IlI1l11l() == null) {
            return new JsonObject();
         }

         Path var2xx = var0.l1I1l1lIlIl1l1IlI1l11l().resolve("lang").resolve(var1xx + ".json");

         try {
            if (Files.isRegularFile(var2xx) && Files.size(var2xx) < 524288L) {
               JsonElement var3x = JsonParser.parseString(Files.readString(var2xx, StandardCharsets.UTF_8));
               if (var3x.isJsonObject()) {
                  return var3x.getAsJsonObject();
               }
            }
         } catch (Exception var4x) {
         }

         return new JsonObject();
      });
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1);
      var4.II1Il11l111II11IIl("lang", var0x -> II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().getLanguageName().toLowerCase(Locale.ROOT));
      var4.II1Il11l111II11IIl(
         "t",
         var1x -> {
            String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "");
            String var3x = II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().getLanguageName().toLowerCase(Locale.ROOT);
            String var4x = null;

            for (String var8 : new String[]{var3x, "en", "ru"}) {
               JsonObject var9 = (JsonObject)var3.apply(var8);
               if (var9.has(var2x) && var9.get(var2x).isJsonPrimitive()) {
                  var4x = var9.get(var2x).getAsString();
                  break;
               }
            }

            Scriptable var10 = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var1x, 1);
            if (var4x == null) {
               var4x = var10 == null ? org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, var2x) : var2x;
            }

            if (var10 != null) {
               for (Object var14 : var10.getIds()) {
                  var4x = var4x.replace(
                     "{" + var14 + "}", org.zenith.base.scripting.l1I1IlllIlI.Animation(var10.get(String.valueOf(var14), var10))
                  );
               }
            }

            return var4x;
         }
      );
      return var4.ll11Il1II1III1lIll11ll11lIIl();
   }

   static double l1I1IlllIlI(String var0, double var1) {
      var1 = Math.max(0.0, Math.min(1.0, var1));

      return switch (var0.toLowerCase(Locale.ROOT)) {
         case "in", "quadin" -> var1 * var1;
         case "out", "quadout" -> 1.0 - (1.0 - var1) * (1.0 - var1);
         case "inout", "quadinout" -> var1 < 0.5 ? 2.0 * var1 * var1 : 1.0 - Math.pow(-2.0 * var1 + 2.0, 2.0) / 2.0;
         case "cubicout" -> 1.0 - Math.pow(1.0 - var1, 3.0);
         case "cubicin" -> var1 * var1 * var1;
         case "expoout" -> var1 == 1.0 ? 1.0 : 1.0 - Math.pow(2.0, -10.0 * var1);
         case "backout" -> {
            double var13 = 1.70158;
            double var14 = var13 + 1.0;
            yield 1.0 + var14 * Math.pow(var1 - 1.0, 3.0) + var13 * Math.pow(var1 - 1.0, 2.0);
         }
         case "elastic", "elasticout" -> var1 != 0.0 && var1 != 1.0
            ? Math.pow(2.0, -10.0 * var1) * Math.sin((var1 * 10.0 - 0.75) * (Math.PI * 2.0 / 3.0)) + 1.0
            : var1;
         case "bounce", "bounceout" -> {
            double var5 = 7.5625;
            double var7 = 2.75;
            if (var1 < 1.0 / var7) {
               yield var5 * var1 * var1;
            } else if (var1 < 2.0 / var7) {
               var1 -= 1.5 / var7;
               yield var5 * var1 * var1 + 0.75;
            } else if (var1 < 2.5 / var7) {
               var1 -= 2.25 / var7;
               yield var5 * var1 * var1 + 0.9375;
            } else {
               var1 -= 2.625 / var7;
               yield var5 * var1 * var1 + 0.984375;
            }
         }
         default -> var1;
      };
   }

   private static Scriptable l1lll11l1l(Scriptable var0) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var1 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      var1.II1Il11l111II11IIl(
         "lerp",
         var0x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0)
            + (
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0)
                     - org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0)
               )
               * org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0)
      );
      var1.II1Il11l111II11IIl(
         "clamp",
         var0x -> Math.max(
            org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
            Math.min(
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 1.0), org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0)
            )
         )
      );
      var1.II1Il11l111II11IIl(
         "random",
         var0x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0)
            + Math.random()
               * (
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 1.0)
                     - org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0)
               )
      );
      var1.II1Il11l111II11IIl(
         "randomInt",
         var0x -> (double)(
            (int)Math.floor(
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0)
                  + Math.random()
                     * (
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 1.0)
                           - org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0)
                           + 1.0
                     )
            )
         )
      );
      var1.II1Il11l111II11IIl("pick", var0x -> {
         List var1x = org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 0));
         return var1x.isEmpty() ? null : var1x.get((int)(Math.random() * var1x.size()));
      });
      var1.II1Il11l111II11IIl("now", var0x -> (double)System.currentTimeMillis());
      var1.II1Il11l111II11IIl("format", var0x -> {
         double var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0);
         int var3 = Math.max(0, Math.min(6, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 1)));
         return String.format(Locale.ROOT, "%." + var3 + "f", var1x);
      });
      var1.II1Il11l111II11IIl(
         "time", var0x -> new SimpleDateFormat(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "HH:mm:ss")).format(new Date())
      );
      var1.II1Il11l111II11IIl(
         "distance",
         var0x -> {
            double var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0)
               - org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 0.0);
            double var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0)
               - org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 0.0);
            double var5 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0)
               - org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 5, 0.0);
            return Math.sqrt(var1x * var1x + var3 * var3 + var5 * var5);
         }
      );
      var1.II1Il11l111II11IIl("uuid", var0x -> UUID.randomUUID().toString());
      var1.II1Il11l111II11IIl(
         "base64",
         var0x -> Base64.getEncoder().encodeToString(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "").getBytes(StandardCharsets.UTF_8))
      );
      var1.II1Il11l111II11IIl("unbase64", var0x -> {
         try {
            return new String(Base64.getDecoder().decode(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "")), StandardCharsets.UTF_8);
         } catch (IllegalArgumentException var2) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("это не base64");
         }
      });
      return var1.ll11Il1II1III1lIll11ll11lIIl();
   }

   static void II1Il11l111II11IIl(
      org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1, Scriptable var2, ScriptableObject var3
   ) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var3);
      var4.II1Il11l111II11IIl(
         "stats",
         var2x -> {
            long[] var3x = var1.lIIIlll11ll1l();
            double var4x = Math.max(0.001, (System.currentTimeMillis() - var3x[3]) / 1000.0);
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
               .l1I1IlllIlI("totalMs", var3x[0] / 1000000.0)
               .l1I1IlllIlI("calls", (double)var3x[1])
               .l1I1IlllIlI("avgMs", var3x[1] == 0L ? 0.0 : var3x[0] / 1000000.0 / var3x[1])
               .l1I1IlllIlI("peakMs", var3x[2] / 1000000.0)
               .l1I1IlllIlI("msPerSecond", var3x[0] / 1000000.0 / var4x)
               .l1I1IlllIlI("seconds", var4x)
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      var4.II1Il11l111II11IIl("resetStats", var1x -> {
         var1.IlII1I1llIllIl1IIl();
         return null;
      });
      var4.II1Il11l111II11IIl("dir", var1x -> var1.l1I1l1lIlIl1l1IlI1l11l() == null ? "" : var1.getId());
      var4.II1Il11l111II11IIl(
         "checkUpdate",
         var3x -> {
            Function var4x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var3x, 0);
            lIlI1I111IIlI11I1I1l.IllI1l1l1 var5 = lIlI1I111IIlI11I1I1l.lIl11I1111lIll1lIll(var1);
            StoreManager var6 = II1Il11l111II11IIl.l1I1IlllIlI().CloudManager();
            if (var5 != null && var6 != null) {
               II1Il11l111II11IIl(
                  var6,
                  var5,
                  var5x -> MinecraftClient.getInstance()
                     .execute(
                        () -> {
                           if (var1.isRunning()) {
                              org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var6x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
                              if (var5x == null) {
                                 var6x.l1I1IlllIlI("available", false).l1I1IlllIlI("reason", "запись не найдена в маркете");
                              } else {
                                 var6x.l1I1IlllIlI("available", !var5.lIIIlIIl1llI1IllI1l1().equals(var5x.lIllIlIIlIlIl1I()))
                                    .l1I1IlllIlI("version", lIlI1I111IIlI11I1I1l.l1I1IlllIlI(var5x).version())
                                    .l1I1IlllIlI("revision", (double)var5x.lI11lIlllIIlIIl1IlIll1II1());
                              }

                              var0.II1Il11l111II11IIl(var1, var4x, var6x.ll11Il1II1III1lIll11ll11lIIl());
                           }
                        }
                     )
               );
               return null;
            } else {
               l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl(
                  var0,
                  var1,
                  var4x,
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
                     .l1I1IlllIlI("available", false)
                     .l1I1IlllIlI("reason", "скрипт не из маркета")
                     .ll11Il1II1III1lIll11ll11lIIl()
               );
               return null;
            }
         }
      );
      var4.II1Il11l111II11IIl("update", var2x -> {
         lIlI1I111IIlI11I1I1l.IllI1l1l1 var3x = lIlI1I111IIlI11I1I1l.lIl11I1111lIll1lIll(var1);
         StoreManager var4x = II1Il11l111II11IIl.l1I1IlllIlI().CloudManager();
         if (var3x != null && var4x != null) {
            II1Il11l111II11IIl(var4x, var3x, var4xx -> {
               if (var4xx != null && !var3x.lIIIlIIl1llI1IllI1l1().equals(var4xx.lIllIlIIlIlIl1I())) {
                  var4x.l1lll11l1l(var4xx.llIllll1I1I11IIII1II11Il()).whenComplete((var3xxx, var4xxx) -> {
                     if (var4xxx == null) {
                        MinecraftClient.getInstance().execute(() -> {
                           try {
                              lIlI1I111IIlI11I1I1l.II1Il11l111II11IIl(var0, var4xx, var3xxx);
                           } catch (Exception var5) {
                              var0.II1Il11l111II11IIl(var1, "error", "обновление не удалось: " + var5.getMessage());
                           }
                        });
                     }
                  });
               }
            });
            return null;
         } else {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("скрипт не из маркета");
         }
      });
   }

   private static void II1Il11l111II11IIl(
      StoreManager var0, lIlI1I111IIlI11I1I1l.IllI1l1l1 var1, Consumer<StoreManager.IllI1l1l1> var2
   ) {
      var0.Ill111IlI11l("PUBLIC", "script").whenComplete((var3, var4) -> {
         if (var3 != null) {
            for (StoreManager.IllI1l1l1 var6 : var3) {
               if (var6.llIllll1I1I11IIII1II11Il().equals(var1.llIllll1I1I11IIII1II11Il())) {
                  var2.accept(var6);
                  return;
               }
            }
         }

         var0.Ill111IlI11l("LIBRARY", "script").whenComplete((var2xx, var3x) -> {
            if (var2xx != null) {
               for (StoreManager.IllI1l1l1 var5 : var2xx) {
                  if (var5.llIllll1I1I11IIII1II11Il().equals(var1.llIllll1I1I11IIII1II11Il())) {
                     var2.accept(var5);
                     return;
                  }
               }
            }

            var2.accept(null);
         });
      });
   }

   private l111lIl1l11lll11Ill11Il1111II1() {
   }
}
