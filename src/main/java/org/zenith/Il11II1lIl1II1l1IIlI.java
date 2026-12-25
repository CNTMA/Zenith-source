package org.zenith;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.minecraft.util.math.Vec3d;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

public final class Il11II1lIl1II1l1IIlI {
   private static final int __avt = 23070;

   public void II1Il11l111II11IIl(int var1) {
   }

   public static List<String> IIlI1l11lIlI11I() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      ArrayList var0 = new ArrayList();

      for (Entry var2 : IIl1111llIIIl1lII1lIlI.lll1II1lIl().entrySet()) {
         var0.add("`" + (String)var2.getKey() + "` — " + ((HookManager)var2.getValue()).I111Il11llI1lI());
      }

      return var0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static Scriptable II1Il11l111II11IIl(org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1, Scriptable var2) {
      if (__avt == 23070) {
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
         var3.II1Il11l111II11IIl("on", var3x -> {
            String var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, "");
            HookManager var5 = IIl1111llIIIl1lII1lIlI.lll1II1lIl().get(var4);
            if (var5 == null) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("неизвестный хук: " + var4 + " (список — hooks.names())");
            }

            Function var6 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var3x, 1);
            String var7 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 2, "late").toLowerCase(Locale.ROOT);

            byte var8 = switch (var7) {
               case "early", "before" -> -100;
               case "late", "after" -> 100;
               default -> throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("порядок хука: early или late");
            };
            Runnable var11 = II1Il11l111II11IIl(var5, var8, var0, var1, var2, var6);
            var1.II1Il11l111II11IIl(var11::run);
            return null;
         });
         var3.II1Il11l111II11IIl(
            "names", var1x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, new ArrayList<>(IIl1111llIIIl1lII1lIlI.lll1II1lIl().keySet()))
         );
         return var3.ll11Il1II1III1lIll11ll11lIIl();
      } else {
         throw new IllegalStateException();
      }
   }

   private static void II1Il11l111II11IIl(
      org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1, Function var2, Supplier<Scriptable> var3, Runnable var4
   ) {
      if (var1.isRunning() && l1II1lIIlII.mc().isOnThread()) {
         org.zenith.base.scripting.I1lIIII1III1lIlIl1l.IlI1Il111lIlIl11I();

         Scriptable var5;
         try {
            var5 = (Scriptable)var3.get();
         } finally {
            Context.exit();
         }

         Object var6 = var0.II1Il11l111II11IIl(var1, var2, var5);
         if (var4 != null && var6 != null && !org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var6) && Context.toBoolean(var6)) {
            var4.run();
         }
      }
   }

   private static Runnable II1Il11l111II11IIl(
      HookManager<?> var0,
      int var1,
      org.zenith.base.scripting.lIIl11l111lIIl1ll var2,
      org.zenith.base.scripting.IllI1l1l1 var3,
      Scriptable var4,
      Function var5
   ) {
      Class var6 = var0.l1I1lllll1I1lI11l1I();
      if (var6 == IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll.class) {
         return var0.II1Il11l111II11IIl(
            var1,
            var4x -> II1Il11l111II11IIl(
               var2,
               var3,
               var5,
               () -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4)
                  .l1I1IlllIlI("value", var4x.value)
                  .l1I1IlllIlI("vanilla", var4x.l1lll1IIIIII1l)
                  .II1Il11l111II11IIl("set", var1xxx -> {
                     var4x.value = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xxx, 0, var4x.value);
                     return null;
                  })
                  .ll11Il1II1III1lIll11ll11lIIl(),
               null
            )
         );
      } else if (var6 == IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl.class) {
         return var0.II1Il11l111II11IIl(
            var1,
            var4x -> II1Il11l111II11IIl(
               var2,
               var3,
               var5,
               () -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4)
                  .II1Il11l111II11IIl(
                     "cancel",
                     var1xxx -> {
                        var4x.cancelled = !org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xxx, 0)
                           || org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xxx, 0, true);
                        return null;
                     }
                  )
                  .II1Il11l111II11IIl("cancelled", var1xxx -> var4x.cancelled)
                  .ll11Il1II1III1lIll11ll11lIIl(),
               () -> var4x.cancelled = true
            )
         );
      } else if (var6 == IIl1111llIIIl1lII1lIlI.l1I1IlllIlI.class) {
         return var0.II1Il11l111II11IIl(
            var1,
            var4x -> II1Il11l111II11IIl(
               var2,
               var3,
               var5,
               () -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4)
                  .l1I1IlllIlI("kind", var4x.llI1ll1ll1IIl11Il1llI1)
                  .II1Il11l111II11IIl(
                     "cancel",
                     var1xxx -> {
                        var4x.cancelled = !org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xxx, 0)
                           || org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xxx, 0, true);
                        return null;
                     }
                  )
                  .II1Il11l111II11IIl("cancelled", var1xxx -> var4x.cancelled)
                  .ll11Il1II1III1lIll11ll11lIIl(),
               () -> var4x.cancelled = true
            )
         );
      } else if (var6 == IIl1111llIIIl1lII1lIlI.l1lll11l1l.class) {
         return var0.II1Il11l111II11IIl(
            var1,
            var4x -> II1Il11l111II11IIl(
               var2,
               var3,
               var5,
               () -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4).l1I1IlllIlI("text", var4x.text).II1Il11l111II11IIl("setText", var1xxx -> {
                  var4x.text = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xxx, 0, "");
                  return null;
               }).II1Il11l111II11IIl("replace", var1xxx -> {
                  String var2xx = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xxx, 0, "");
                  if (!var2xx.isEmpty()) {
                     var4x.text = var4x.text.replace(var2xx, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xxx, 1, ""));
                  }

                  return null;
               }).ll11Il1II1III1lIll11ll11lIIl(),
               null
            )
         );
      } else if (var6 == IIl1111llIIIl1lII1lIlI.l1IIl11lI.class) {
         return var0.II1Il11l111II11IIl(
            var1,
            var4x -> II1Il11l111II11IIl(
               var2,
               var3,
               var5,
               () -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4)
                  .l1I1IlllIlI(
                     "velocity",
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(
                        var4, var4x.I1IllI1II1l11lI1IlIII1.x, var4x.I1IllI1II1l11lI1IlIII1.y, var4x.I1IllI1II1l11lI1IlIII1.z
                     )
                  )
                  .l1I1IlllIlI(
                     "player", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4, var4x.l1I11l1I1l1.x, var4x.l1I11l1I1l1.y, var4x.l1I11l1I1l1.z)
                  )
                  .l1I1IlllIlI(
                     "look",
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(
                        var4, var4x.III1Ill111I1lIllll1I.x, var4x.III1Ill111I1lIllll1I.y, var4x.III1Ill111I1lIllll1I.z
                     )
                  )
                  .l1I1IlllIlI("life", (double)var4x.I11II111l11I1II11l)
                  .II1Il11l111II11IIl(
                     "set",
                     var1xxx -> {
                        var4x.I1IllI1II1l11lI1IlIII1 = new Vec3d(
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xxx, 0, var4x.I1IllI1II1l11lI1IlIII1.x),
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xxx, 1, var4x.I1IllI1II1l11lI1IlIII1.y),
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xxx, 2, var4x.I1IllI1II1l11lI1IlIII1.z)
                        );
                        return null;
                     }
                  )
                  .ll11Il1II1III1lIll11ll11lIIl(),
               null
            )
         );
      } else if (var6 == IIl1111llIIIl1lII1lIlI.IllI1l1l1.class) {
         return var0.II1Il11l111II11IIl(
            var1,
            var4x -> II1Il11l111II11IIl(
               var2,
               var3,
               var5,
               () -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4)
                  .l1I1IlllIlI("id", var4x.lIll111l111I1l11)
                  .l1I1IlllIlI("category", var4x.lI1l1l1111l1I1I1II1IIlll)
                  .l1I1IlllIlI("x", var4x.lIl1IIlI1111IlIIlIIl1l1)
                  .l1I1IlllIlI("y", var4x.IlIIl11I1lllI1I1lI)
                  .l1I1IlllIlI("z", var4x.l1111lll1l1IlI111)
                  .l1I1IlllIlI("volume", (double)var4x.IlllI111lllIII1Il1IllIll1Ill)
                  .l1I1IlllIlI("pitch", (double)var4x.I1ll111Ill1II1IllIIl1I)
                  .II1Il11l111II11IIl(
                     "cancel",
                     var1xxx -> {
                        var4x.cancelled = !org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xxx, 0)
                           || org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xxx, 0, true);
                        return null;
                     }
                  )
                  .II1Il11l111II11IIl("cancelled", var1xxx -> var4x.cancelled)
                  .ll11Il1II1III1lIll11ll11lIIl(),
               () -> var4x.cancelled = true
            )
         );
      } else {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("хук " + var0.name() + " не поддерживается");
      }
   }

   private Il11II1lIl1II1l1IIlI() {
   }
}
