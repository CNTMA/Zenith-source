package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Callable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.NLMenuScreen;
import org.zenith.utility.render.display.base.CustomDrawContext;

public final class l1Il1IlI1IllIl1I {
   private static final Map<org.zenith.base.scripting.IllI1l1l1, Map<String, Function>> IlIlIl1lll = new WeakHashMap<>();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, Map<String, String>> l1Il1I1IIll1111l111II = new WeakHashMap<>();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, Boolean> lIll11I1lllIl = new WeakHashMap<>();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, Map<String, double[]>> I1IIlIllII = new WeakHashMap<>();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, Map<String, Long>> lllllllIl11I1I11lI1111l111IIlI = new WeakHashMap<>();
   private static final List<Object[]> l1lI11l1l11lI1I1llllIlI = new CopyOnWriteArrayList<>();
   private static boolean I111I1I1II1I1lllll1I1IlI11;
   private static final int __avt = __aetherealVaultGate();

   public static String II1Il11l111II11IIl(org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1) {
      Map var2 = IlIlIl1lll.get(var1);
      if (var2 != null && !var2.isEmpty()) {
         int var3 = 0;
         ArrayList var4 = new ArrayList();

         for (Entry var6 : new LinkedHashMap(var2).entrySet()) {
            if (!var1.isRunning() || var1.lllIll1IlIIII11llll() == null) {
               break;
            }

            try {
               org.zenith.base.scripting.I1lIIII1III1lIlIl1l.II1Il11l111II11IIl(1000L, (Callable)var6.getValue(), var1.lllIll1IlIIII11llll(), new Object[0]);
               var3++;
               var0.II1Il11l111II11IIl(var1, "info", "✔ " + (String)var6.getKey());
            } catch (Throwable var9) {
               String var8 = org.zenith.base.scripting.lIIl11l111lIIl1ll.Ill111IlI11l(var9);
               var4.add((String)var6.getKey() + ": " + var8);
               var0.II1Il11l111II11IIl(var1, "error", "✘ " + (String)var6.getKey() + " — " + var8);
            }
         }

         return "тесты «"
            + var1.PreRenderTickEvent()
            + "»: прошло "
            + var3
            + " из "
            + (var3 + var4.size())
            + (var4.isEmpty() ? "" : " · упали: " + String.join("; ", var4));
      } else {
         return "в скрипте нет тестов: test(\"имя\", function () { assert(...) })";
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private l1Il1IlI1IllIl1I() {
   }

   private static void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, String var1, double var2) {
      Map var4 = I1IIlIllII.computeIfAbsent(var0, var0x -> new LinkedHashMap<>());
      if (var4.size() < 200 || var4.containsKey(var1)) {
         double[] var5 = var4.computeIfAbsent(var1, var0x -> new double[3]);
         var5[0]++;
         var5[1] += var2;
         var5[2] = Math.max(var5[2], var2);
      }
   }

   private static void lI111I1l1ll11Ill111IIIIl() {
      for (Object[] var1 : l1lI11l1l11lI1I1llllIlI) {
         double[] var2 = (double[])var1[2];
         int var3 = (Integer)var1[3];
         switch ((String)var1[1]) {
            case "line":
               l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Vec3d(var2[0], var2[1], var2[2]), new Vec3d(var2[3], var2[4], var2[5]), var3, 2.0F, false);
               break;
            case "box":
               double var6 = Math.floor(var2[0]);
               double var8 = Math.floor(var2[1]);
               double var10 = Math.floor(var2[2]);
               l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(var6, var8, var10, var6 + 1.0, var8 + 1.0, var10 + 1.0), var3, 2.0F, true, false, false);
               break;
            case "point":
               l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
                  new Box(var2[0] - 0.08, var2[1] - 0.08, var2[2] - 0.08, var2[0] + 0.08, var2[1] + 0.08, var2[2] + 0.08), var3, 1.0F, false, true, false
               );
         }
      }
   }

   private static synchronized void lI11lI1lI1I11IllI1() {
      if (__avt == 23070) {
         if (!I111I1I1II1I1lllll1I1IlI11) {
            I111I1I1II1I1lllll1I1IlI11 = true;
            EventManager.main().subscribe(Render2DEvent.class, (byte)3, (var0, var1) -> II1Il11l111II11IIl(((Render2DEvent)var1).l1llII1IIlIlIIlI1()));
            EventManager.main().subscribe(Render3DEvent.class, (byte)3, (var0, var1) -> lI111I1l1ll11Ill111IIIIl());
         }
      } else {
         throw new IllegalStateException();
      }
   }

   static void II1Il11l111II11IIl(org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1, ScriptableObject var2) {
      if (__avt == 23070) {
         lI11lI1lI1I11IllI1();
         var1.II1Il11l111II11IIl(() -> {
            l1Il1I1IIll1111l111II.remove(var1);
            lIll11I1lllIl.remove(var1);
            l1lI11l1l11lI1I1llllIlI.removeIf(var1x -> var1x[0] == var1);
            IlIlIl1lll.remove(var1);
         });
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var2);
         var3.II1Il11l111II11IIl("test", var1x -> {
            String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "тест");
            Map var3x = IlIlIl1lll.computeIfAbsent(var1, var0xx -> new LinkedHashMap<>());
            if (var3x.size() >= 200 && !var3x.containsKey(var2x)) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("больше 200 тестов");
            }

            var3x.put(var2x, org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 1));
            return null;
         });
         IlIlIl1lll.remove(var1);
         var3.II1Il11l111II11IIl(
            "assert",
            var0x -> {
               if (!org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, false)) {
                  throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI(
                     "проверка не прошла"
                        + (
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1)
                              ? ": " + org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, "")
                              : ""
                        )
                  );
               } else {
                  return true;
               }
            }
         );
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(
            var2, (ScriptableObject)var2.get("assert", var2)
         );
         var4.II1Il11l111II11IIl(
            "eq",
            var0x -> {
               String var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 0), 0).toString();
               String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 1), 0).toString();
               if (!var1x.equals(var2x)) {
                  throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI(
                     "ожидалось "
                        + var2x
                        + ", получено "
                        + var1x
                        + (
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2)
                              ? " — " + org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, "")
                              : ""
                        )
                  );
               } else {
                  return true;
               }
            }
         );
         var4.II1Il11l111II11IIl("near", var0x -> {
            double var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0);
            double var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
            double var5x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 1.0E-6);
            if (Math.abs(var1x - var3x) > var5x) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("ожидалось ≈" + var3x + ", получено " + var1x);
            } else {
               return true;
            }
         });
         var4.II1Il11l111II11IIl(
            "throws",
            var1x -> {
               Function var2x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 0);

               try {
                  var2x.call(Context.getCurrentContext(), var2, var2, new Object[0]);
               } catch (RhinoException var4x) {
                  return true;
               }

               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI(
                  "ожидалась ошибка"
                     + (
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1)
                           ? ": " + org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, "")
                           : ""
                     )
               );
            }
         );
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var5 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
         var5.II1Il11l111II11IIl(
            "watch",
            var1x -> {
               Map var2x = l1Il1I1IIll1111l111II.computeIfAbsent(var1, var0xx -> new LinkedHashMap<>());
               String var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "value");
               if (var2x.size() >= 40 && !var2x.containsKey(var3x)) {
                  throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("больше 40 наблюдений");
               }

               Object var4x = org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 1);
               String var5x = var4x instanceof Scriptable var6x && !(var4x instanceof Function)
                  ? org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6x, 0).toString()
                  : org.zenith.base.scripting.l1I1IlllIlI.Animation(var4x);
               var2x.put(var3x, var5x.length() > 120 ? var5x.substring(0, 120) + "…" : var5x);
               return null;
            }
         );
         var5.II1Il11l111II11IIl("unwatch", var1x -> {
            Map var2x = l1Il1I1IIll1111l111II.get(var1);
            if (var2x != null) {
               var2x.remove(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, ""));
            }

            return null;
         });
         var5.II1Il11l111II11IIl(
            "panel",
            var1x -> {
               boolean var2x = !org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0)
                  || org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, true);
               lIll11I1lllIl.put(var1, var2x);
               return var2x;
            }
         );
         var5.II1Il11l111II11IIl(
            "line",
            var1x -> II1Il11l111II11IIl(
               var1,
               "line",
               new double[]{
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 4, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 5, 0.0)
               },
               org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 6, -43691),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 7, 2000.0),
               null
            )
         );
         var5.II1Il11l111II11IIl(
            "box",
            var1x -> II1Il11l111II11IIl(
               var1,
               "box",
               new double[]{
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0)
               },
               org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 3, -43691),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 4, 2000.0),
               null
            )
         );
         var5.II1Il11l111II11IIl(
            "point",
            var1x -> II1Il11l111II11IIl(
               var1,
               "point",
               new double[]{
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0)
               },
               org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 3, -171),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 4, 2000.0),
               null
            )
         );
         var5.II1Il11l111II11IIl(
            "text",
            var1x -> II1Il11l111II11IIl(
               var1,
               "text",
               new double[]{
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 0.0)
               },
               org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 4, -1),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 5, 2000.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "")
            )
         );
         var5.II1Il11l111II11IIl("clear", var1x -> {
            l1lI11l1l11lI1I1llllIlI.removeIf(var1xx -> var1xx[0] == var1);
            Map var2x = l1Il1I1IIll1111l111II.get(var1);
            if (var2x != null) {
               var2x.clear();
            }

            return null;
         });
         var3.l1I1IlllIlI("debug", var5.ll11Il1II1III1lIll11ll11lIIl());
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var6 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
         var6.II1Il11l111II11IIl(
            "mark",
            var1x -> {
               lllllllIl11I1I11lI1111l111IIlI.computeIfAbsent(var1, var0xx -> new LinkedHashMap<>())
                  .put(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "mark"), System.nanoTime());
               return null;
            }
         );
         var6.II1Il11l111II11IIl("end", var1x -> {
            String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "mark");
            Map var3x = lllllllIl11I1I11lI1111l111IIlI.get(var1);
            Long var4x = var3x == null ? null : (Long)var3x.remove(var2x);
            if (var4x == null) {
               return null;
            }

            double var5x = (System.nanoTime() - var4x) / 1000000.0;
            II1Il11l111II11IIl(var1, var2x, var5x);
            return var5x;
         });
         var6.II1Il11l111II11IIl("measure", var2x -> {
            String var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, "measure");
            Function var4x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var2x, 1);
            long var5x = System.nanoTime();

            try {
               return var4x.call(Context.getCurrentContext(), var2, var2, new Object[0]);
            } finally {
               II1Il11l111II11IIl(var1, var3x, (System.nanoTime() - var5x) / 1000000.0);
            }
         });
         var6.II1Il11l111II11IIl(
            "report",
            var2x -> {
               ArrayList var3x = new ArrayList();
               Map var4x = I1IIlIllII.get(var1);
               if (var4x != null) {
                  var4x.forEach(
                     (var2xx, var3xx) -> var3x.add(
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
                           .l1I1IlllIlI("name", var2xx)
                           .l1I1IlllIlI("count", var3xx[0])
                           .l1I1IlllIlI("totalMs", var3xx[1])
                           .l1I1IlllIlI("avgMs", var3xx[0] == 0.0 ? 0.0 : var3xx[1] / var3xx[0])
                           .l1I1IlllIlI("maxMs", var3xx[2])
                           .ll11Il1II1III1lIll11ll11lIIl()
                     )
                  );
               }

               return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var3x);
            }
         );
         var6.II1Il11l111II11IIl("reset", var1x -> {
            I1IIlIllII.remove(var1);
            lllllllIl11I1I11lI1111l111IIlI.remove(var1);
            return null;
         });
         var3.l1I1IlllIlI("profile", var6.ll11Il1II1III1lIll11ll11lIIl());
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var7 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(
            var2, (ScriptableObject)var2.get("events", var2)
         );
         var7.II1Il11l111II11IIl("every", var2x -> {
            int var3x = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, 20), 1, 72000);
            return (double)var0.II1Il11l111II11IIl(var1, org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var2x, 1), var3x * 50L, true);
         });
         var7.II1Il11l111II11IIl(
            "debounce",
            var3x -> {
               long var4x = (long)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, 200.0), 1.0, 600000.0);
               Function var6x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var3x, 1);
               Object[][] var7x = new Object[][]{new Object[0]};
               int[] var8x = new int[]{-1};
               BaseFunction var9x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(
                  var2, "debounced", var3xx -> var6x.call(Context.getCurrentContext(), var2, var2, var7x[0])
               );
               return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, "debounce", var7xx -> {
                  var7x[0] = (Object[])var7xx.clone();
                  if (var8x[0] >= 0) {
                     var0.II1Il11l111II11IIl(var1, var8x[0]);
                  }

                  var8x[0] = var0.II1Il11l111II11IIl(var1, var9x, var4x, false);
                  return null;
               });
            }
         );
         var7.II1Il11l111II11IIl("throttle", var1x -> {
            long var2x = (long)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 200.0), 1.0, 600000.0);
            Function var4x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 1);
            long[] var5x = new long[]{0L};
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, "throttle", var5xx -> {
               long var6x = System.currentTimeMillis();
               if (var6x - var5x[0] < var2x) {
                  return null;
               }

               var5x[0] = var6x;
               return var4x.call(Context.getCurrentContext(), var2, var2, var5xx);
            });
         });
         ScriptableObject var8 = (ScriptableObject)var2.get("script", var2);
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var9 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var8);
         var9.II1Il11l111II11IIl(
            "keep",
            var3x -> {
               String var4x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, "state");
               if (var1.I11ll1llII11Il11I1I().size() >= 64 && !var1.I11ll1llII11Il11I1I().containsKey(var4x)) {
                  throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("больше 64 сохраняемых значений");
               }

               JsonElement var5x = var0.l1lll11l1l(var1, var4x);
               Object var6x = var5x != null
                  ? org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var5x)
                  : org.zenith.base.scripting.l1I1IlllIlI.arg(var3x, 1);
               var1.I11ll1llII11Il11I1I().put(var4x, var6x);
               return var6x;
            }
         );
         var9.II1Il11l111II11IIl("forget", var2x -> {
            String var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, "state");
            var1.I11ll1llII11Il11I1I().remove(var3x);
            var0.lIIl11l111lIIl1ll(var1, var3x);
            return null;
         });
         var9.II1Il11l111II11IIl("settingsUI", var1x -> {
            MinecraftClient.getInstance().execute(() -> {
               NLMenuScreen var1xx = II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI();
               if (var1xx != null) {
                  var1xx.openScriptSettings(var1);
               }
            });
            return null;
         });
      } else {
         throw new IllegalStateException();
      }
   }

   private static void II1Il11l111II11IIl(CustomDrawContext var0) {
      float var1 = 40.0F;

      for (Entry var3 : new ArrayList<>(lIll11I1lllIl.entrySet())) {
         org.zenith.base.scripting.IllI1l1l1 var4 = (org.zenith.base.scripting.IllI1l1l1)var3.getKey();
         if (Boolean.TRUE.equals(var3.getValue()) && var4.isRunning()) {
            Map var5 = l1Il1I1IIll1111l111II.getOrDefault(var4, Map.of());
            Map var6 = I1IIlIllII.getOrDefault(var4, Map.of());
            Font var7 = Fonts.NEW_SEMIBOLD.getFont(6.0F);
            Font var8 = Fonts.NEW_MEDIUM.getFont(5.0F);
            ArrayList var9 = new ArrayList();
            var5.forEach((var1x, var2) -> var9.add(var1x + " = " + var2));
            var6.forEach(
               (var1x, var2) -> var9.add(
                  "⏱ " + var1x + ": " + String.format(Locale.ROOT, "%.2f мс (макс %.2f)", var2[0] == 0.0 ? 0.0 : var2[1] / var2[0], var2[2])
               )
            );
            long[] var10 = var4.lIIIlll11ll1l();
            double var11 = Math.max(0.001, (System.currentTimeMillis() - var10[3]) / 1000.0);
            var9.add(String.format(Locale.ROOT, "нагрузка: %.1f мс/с · вызовов %range", var10[0] / 1000000.0 / var11, var10[1]));
            float var13 = var7.width(var4.PreRenderTickEvent()) + 12.0F;

            for (String var15 : var9) {
               var13 = Math.max(var13, var8.width(var15) + 12.0F);
            }

            var13 = Math.min(var13, 260.0F);
            float var26 = 12.0F + var9.size() * (var8.height() + 2.0F) + 4.0F;
            var0.drawRoundedRect(
               6.0F,
               var1,
               var13,
               var26,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F),
               new Color(-1072952302)
            );
            var0.drawText(var7, var4.PreRenderTickEvent(), 12.0F, var1 + 4.0F, new Color(Ill1lI1l1IlI1ll1llll.I1IIIII1IIlI111Il1II11111I()));
            float var27 = var1 + 12.0F;

            for (String var17 : var9) {
               var0.drawText(var8, var8.clip(var17, var13 - 12.0F), 12.0F, var27, new Color(-419430401));
               var27 += var8.height() + 2.0F;
            }

            var1 += var26 + 4.0F;
         }
      }

      long var18 = System.currentTimeMillis();

      for (Object[] var20 : l1lI11l1l11lI1I1llllIlI) {
         if (var18 > (Long)var20[4] || !((org.zenith.base.scripting.IllI1l1l1)var20[0]).isRunning()) {
            l1lI11l1l11lI1I1llllIlI.remove(var20);
         } else if ("text".equals(var20[1])) {
            double[] var21 = (double[])var20[2];
            Vec3d var22 = ll1IIIII1I11l11.lllI1l1lllIl1l1(new Vec3d(var21[0], var21[1], var21[2]));
            if (!(var22.z <= 0.0) && !(var22.z >= 1.0)) {
               Font var23 = Fonts.NEW_MEDIUM.getFont(6.0F);
               String var24 = (String)var20[5];
               var0.drawText(var23, var24, (float)var22.x - var23.width(var24) / 2.0F, (float)var22.y, new Color((Integer)var20[3]));
            }
         }
      }
   }

   private static Object II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, String var1, double[] var2, int var3, double var4, String var6) {
      if (l1lI11l1l11lI1I1llllIlI.stream().filter(var1x -> var1x[0] == var0).count() >= 500L) {
         return false;
      }

      l1lI11l1l11lI1I1llllIlI.add(new Object[]{var0, var1, var2, var3, System.currentTimeMillis() + (long)MathHelper.clamp(var4, 50.0, 120000.0), var6});
      return true;
   }
}
