package org.zenith;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

public final class I1llI11ll1 {
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static void II1Il11l111II11IIl(
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var0,
      org.zenith.base.scripting.IllI1l1l1 var1,
      org.zenith.base.scripting.lIIl11l111lIIl1ll var2,
      Scriptable var3,
      I1llI11ll1.II1Il11l111II11IIl var4
   ) {
      if (__avt == 23070) {
         BooleanSetting[] var5 = new BooleanSetting[]{null};
         Consumer var6 = var2x -> {
            if (var5[0] != null) {
               BooleanSetting var3x = var5[0];
               var2x.setVisible(var3x::isEnabled);
            }

            if (var4.contains(var2x.getKey())) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("настройка «" + var2x.getKey() + "» уже есть");
            }

            JsonObject var6x = var4.II1IIII11II1l1l1ll11111();
            if (var6x != null) {
               try {
                  if (var6x.has(var2x.getKey()) || var2x instanceof ListSetting) {
                     var2x.load(var6x);
                  }
               } catch (RuntimeException var5x) {
               }
            }

            var4.l1I1IlllIlI(var2x);
         };
         var0.II1Il11l111II11IIl(
            "checkbox",
            var4x -> {
               BooleanSetting var5x = new BooleanSetting(
                  ll1111II11lIlIlI1l1ll1l11II1(var4x), org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, 1, false)
               );
               var6.accept(var5x);
               return II1Il11l111II11IIl(var3, var5x, var1, var2);
            }
         );
         var0.II1Il11l111II11IIl(
            "slider",
            var4x -> {
               float var5x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, 2, 0.0);
               float var6x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, 3, 1.0);
               if (var6x < var5x) {
                  float var7 = var5x;
                  var5x = var6x;
                  var6x = var7;
               }

               float var10 = (float)Math.max(1.0E-4, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, 4, 0.1));
               float var8 = (float)Math.max(var5x, Math.min(var6x, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, 1, var5x)));
               NumberSetting var9 = new NumberSetting(
                  ll1111II11lIlIlI1l1ll1l11II1(var4x),
                  var8,
                  var5x,
                  var6x,
                  var10,
                  "",
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, 5, ""),
                  (Supplier<Boolean>)null,
                  (NumberSetting.l1I1IlllIlI)null
               );
               var6.accept(var9);
               return II1Il11l111II11IIl(var3, var9, var1, var2);
            }
         );
         var0.II1Il11l111II11IIl("mode", var4x -> {
            List var5x = org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.arg(var4x, 1));
            if (var5x.isEmpty()) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("mode: нужен массив вариантов");
            }

            String[] var6x = var5x.stream().map(org.zenith.base.scripting.l1I1IlllIlI::Animation).toArray(String[]::new);
            ModeSetting var7 = new ModeSetting(ll1111II11lIlIlI1l1ll1l11II1(var4x), "", var6x);
            String var8 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, 2, var6x[0]);
            var7.set(var8);
            var6.accept(var7);
            return II1Il11l111II11IIl(var3, var7, var1, var2);
         });
         var0.II1Il11l111II11IIl(
            "multi",
            var4x -> {
               List var5x = org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.arg(var4x, 1));
               if (var5x.isEmpty()) {
                  throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("multi: нужен массив вариантов");
               }

               List var6x = var5x.stream().map(org.zenith.base.scripting.l1I1IlllIlI::Animation).toList();
               ListSetting var7 = ListSetting.l1lll11l1l(ll1111II11lIlIlI1l1ll1l11II1(var4x), var6x);
               List var8 = org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.arg(var4x, 2))
                  .stream()
                  .map(org.zenith.base.scripting.l1I1IlllIlI::Animation)
                  .toList();

               for (ListSetting.II1Il11l111II11IIl var10 : var7.l1l1lII1Il1ll()) {
                  var10.setEnabled(var8.stream().anyMatch(var1xx -> var1xx.equalsIgnoreCase(var10.getKey())));
               }

               var6.accept(var7);
               return II1Il11l111II11IIl(var3, var7, var1, var2);
            }
         );
         var0.II1Il11l111II11IIl(
            "color",
            var4x -> {
               ColorSetting var5x = new ColorSetting(
                  ll1111II11lIlIlI1l1ll1l11II1(var4x), new Color(org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var4x, 1, -1))
               );
               var6.accept(var5x);
               return II1Il11l111II11IIl(var3, var5x, var1, var2);
            }
         );
         var0.II1Il11l111II11IIl(
            "text",
            var4x -> {
               StringSetting var5x = new StringSetting(
                  ll1111II11lIlIlI1l1ll1l11II1(var4x),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, 1, ""),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, 2, ""),
                  StringSetting.II1Il11l111II11IIl.lIIl1llIlI1I11Il1I1Illll(256)
               );
               var6.accept(var5x);
               return II1Il11l111II11IIl(var3, var5x, var1, var2);
            }
         );
         var0.II1Il11l111II11IIl(
            "bind",
            var4x -> {
               KeybindSetting var5x = new KeybindSetting(
                  ll1111II11lIlIlI1l1ll1l11II1(var4x), org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, 1, -1)
               );
               var6.accept(var5x);
               return II1Il11l111II11IIl(var3, var5x, var1, var2);
            }
         );
         var0.II1Il11l111II11IIl("button", var4x -> {
            Function var5x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var4x, 1);
            ButtonSetting var6x = new ButtonSetting(ll1111II11lIlIlI1l1ll1l11II1(var4x), () -> var2.II1Il11l111II11IIl(var1, var5x));
            var6.accept(var6x);
            return II1Il11l111II11IIl(var3, var6x, var1, var2);
         });
         var0.II1Il11l111II11IIl(
            "group",
            var6x -> {
               BooleanSetting var7 = new BooleanSetting(
                  "▾ " + ll1111II11lIlIlI1l1ll1l11II1(var6x),
                  !org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6x, 1)
                     || org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6x, 1, true)
               );
               var6.accept(var7);
               ScriptableObject var8 = var0.ll11Il1II1III1lIll11ll11lIIl();
               org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var9 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3);

               for (String var13 : new String[]{"checkbox", "slider", "mode", "multi", "color", "text", "bind", "button"}) {
                  var9.II1Il11l111II11IIl(var13, var5xx -> {
                     Function var6xx = (Function)var8.get(var13, var8);
                     BooleanSetting var7x = var5[0];
                     var5[0] = var7;

                     try {
                        return var6xx.call(Context.getCurrentContext(), var3, var8, var5xx);
                     } finally {
                        var5[0] = var7x;
                     }
                  });
               }

               var9.l1I1IlllIlI("toggle", II1Il11l111II11IIl(var3, var7, var1, var2));
               var9.II1Il11l111II11IIl("open", var1xx -> var7.isEnabled());
               return var9.ll11Il1II1III1lIll11ll11lIIl();
            }
         );
      } else {
         throw new IllegalStateException();
      }
   }

   static I1llI11ll1.II1Il11l111II11IIl II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, final JsonObject var1) {
      final Map var2 = IlI11I1llI1IIlIIIIlII1l1.Il11I1lI1llll1I1111ll(var0);
      return new I1llI11ll1.II1Il11l111II11IIl() {
         private static final int __avt = 23070;

         private static int __aetherealVaultGate() {
            return 23070;
         }

         @Override
         public JsonObject II1IIII11II1l1l1ll11111() {
            if (__avt == 23070) {
               return var1;
            } else {
               throw new IllegalStateException();
            }
         }

         @Override
         public void l1I1IlllIlI(Setting var1x) {
            if (__avt == 23070) {
               var2.put(var1x.getKey(), var1x);
            } else {
               throw new IllegalStateException();
            }
         }

         @Override
         public boolean contains(String var1x) {
            return var2.containsKey(var1x);
         }
      };
   }

   static Scriptable II1Il11l111II11IIl(Scriptable var0, Setting var1) {
      return II1Il11l111II11IIl(var0, var1, null, null);
   }

   static I1llI11ll1.II1Il11l111II11IIl II1Il11l111II11IIl(
      final List<Setting> var0, final JsonObject var1, final Consumer<Setting> var2
   ) {
      return new I1llI11ll1.II1Il11l111II11IIl() {
         private static final int __avt = 23070;

         @Override
         public void l1I1IlllIlI(Setting var1x) {
            if (__avt == 23070) {
               var0.add(var1x);
               var2.accept(var1x);
            } else {
               throw new IllegalStateException();
            }
         }

         @Override
         public JsonObject II1IIII11II1l1l1ll11111() {
            if (__avt == 23070) {
               return var1;
            } else {
               throw new IllegalStateException();
            }
         }

         private static int __aetherealVaultGate() {
            return 23070;
         }

         @Override
         public boolean contains(String var1x) {
            return var0.stream().anyMatch(var1xxx -> var1xxx.getKey().equalsIgnoreCase(var1x));
         }
      };
   }

   private I1llI11ll1() {
   }

   static Scriptable II1Il11l111II11IIl(
      Scriptable var0, Setting var1, org.zenith.base.scripting.IllI1l1l1 var2, org.zenith.base.scripting.lIIl11l111lIIl1ll var3
   ) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      var4.l1I1IlllIlI("name", var1.getKey());
      if (var2 != null) {
         Supplier var5 = var1.getVisible();
         var4.II1Il11l111II11IIl("visibleIf", var5x -> {
            Function var6x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var5x, 0);
            ScriptableObject var7x = var4.ll11Il1II1III1lIll11ll11lIIl();
            var1.setVisible(() -> {
               if (var5 != null && !(Boolean)var5.get()) {
                  return false;
               }

               if (!var2.isRunning()) {
                  return true;
               }

               Object var4xx = var3.II1Il11l111II11IIl(var2, var6x);
               return var4xx == null || Context.toBoolean(var4xx);
            });
            return var7x;
         });
      }

      var4.II1Il11l111II11IIl("visible", var1x -> var1.isVisible());
      if (var1 instanceof BooleanSetting var13) {
         var4.l1I1IlllIlI("type", "checkbox");
         var4.II1Il11l111II11IIl("get", var1x -> var13.isEnabled());
         var4.II1Il11l111II11IIl("set", var1x -> {
            var13.setEnabled(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, true));
            return null;
         });
         var4.II1Il11l111II11IIl("toggle", var1x -> {
            var13.setEnabled(!var13.isEnabled());
            return var13.isEnabled();
         });
      } else if (var1 instanceof NumberSetting var6) {
         var4.l1I1IlllIlI("type", "slider");
         var4.l1I1IlllIlI("min", (double)var6.l1I1l1lIIlI1I1lIl11lI1I())
            .l1I1IlllIlI("max", (double)var6.III11ll1llIlIlI1lllIIl111I1())
            .l1I1IlllIlI("step", (double)var6.I1IlIIl1lI1Il1ll11lI1II1l1lI1I());
         var4.II1Il11l111II11IIl("get", var1x -> (double)var6.IlIIl1IIl1IlI1IIl1Il1());
         var4.II1Il11l111II11IIl("set", var1x -> {
            var6.IllIIlIlllIIIIl1lIIl((float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, var6.IlIIl1IIl1IlI1IIl1Il1()));
            return null;
         });
      } else if (var1 instanceof ModeSetting var7) {
         var4.l1I1IlllIlI("type", "mode");
         var4.II1Il11l111II11IIl("get", var1x -> var7.get());
         var4.II1Il11l111II11IIl("set", var1x -> {
            var7.set(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, var7.get()));
            return null;
         });
         var4.II1Il11l111II11IIl("is", var1x -> var7.lIl11IlII1Ill111llIll(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "")));
         var4.II1Il11l111II11IIl("options", var2x -> {
            ArrayList var3x = new ArrayList();

            for (ModeSetting.II1Il11l111II11IIl var5x : var7.getValues()) {
               var3x.add(var5x.getKey());
            }

            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var3x);
         });
      } else if (var1 instanceof ListSetting var8) {
         var4.l1I1IlllIlI("type", "multi");
         var4.II1Il11l111II11IIl("get", var2x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, new ArrayList<>(var8.lI1ll11lll1I1Il1())));
         var4.II1Il11l111II11IIl("enabled", var1x -> {
            ListSetting.II1Il11l111II11IIl var2x = var8.Il11llII1l1(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, ""));
            return var2x != null && var2x.isEnabled();
         });
         var4.II1Il11l111II11IIl(
            "set",
            var1x -> {
               List var2x = org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0))
                  .stream()
                  .map(org.zenith.base.scripting.l1I1IlllIlI::Animation)
                  .toList();

               for (ListSetting.II1Il11l111II11IIl var4x : var8.l1l1lII1Il1ll()) {
                  var4x.setEnabled(var2x.stream().anyMatch(var1xx -> var1xx.equalsIgnoreCase(var4x.getKey())));
               }

               return null;
            }
         );
      } else if (var1 instanceof ColorSetting var9) {
         var4.l1I1IlllIlI("type", "color");
         var4.II1Il11l111II11IIl("get", var1x -> (double)var9.IIlI1l1l1Il1());
         var4.II1Il11l111II11IIl("set", var1x -> {
            var9.IIIlll111l111(org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 0, var9.IIlI1l1l1Il1()));
            return null;
         });
      } else if (var1 instanceof StringSetting var10) {
         var4.l1I1IlllIlI("type", "text");
         var4.II1Il11l111II11IIl("get", var1x -> var10.getValue() == null ? "" : var10.getValue());
         var4.II1Il11l111II11IIl("set", var1x -> {
            var10.l1Illl11lI1l11I1lI1llII1l11I1(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, ""));
            return null;
         });
      } else if (var1 instanceof KeybindSetting var11) {
         var4.l1I1IlllIlI("type", "bind");
         var4.II1Il11l111II11IIl("get", var1x -> (double)var11.getKeyCode());
         var4.II1Il11l111II11IIl("set", var1x -> {
            var11.setKeyCode(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, -1));
            return null;
         });
         var4.II1Il11l111II11IIl(
            "isKey", var1x -> var11.getKeyCode() >= 0 && var11.getKeyCode() == org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, -2)
         );
      } else if (var1 instanceof ButtonSetting var12) {
         var4.l1I1IlllIlI("type", "button");
         var4.II1Il11l111II11IIl("press", var1x -> {
            var12.ll11111lI11l11IlI().run();
            return null;
         });
      } else {
         var4.l1I1IlllIlI("type", "other");
      }

      return var4.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static String ll1111II11lIlIlI1l1ll1l11II1(Object[] var0) {
      if (__avt == 23070) {
         String var1 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, 0, "").trim();
         if (!var1.isEmpty() && var1.length() <= 64) {
            return var1;
         } else {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("имя настройки: от 1 до 64 символов");
         }
      } else {
         throw new IllegalStateException();
      }
   }

   interface II1Il11l111II11IIl {
      void l1I1IlllIlI(Setting var1);

      JsonObject II1IIII11II1l1l1ll11111();

      boolean contains(String var1);
   }
}
