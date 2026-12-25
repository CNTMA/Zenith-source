package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.events.Cancellable;
import com.darkmagician6.eventapi.events.Event;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BiFunction;
import net.minecraft.network.packet.Packet;
import net.minecraft.text.Text;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec3d;
import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

public final class l1l1Il1Il1l11II {
   static final Map<String, l1l1Il1Il1l11II.II1Il11l111II11IIl> I11lII111IIIlIlIlIl = new LinkedHashMap<>();
   static final Map<String, org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1> ll11I11llIl1IllIlIlI1I11I1llI = new LinkedHashMap<>();
   static final Map<String, String> ll1llll11I1 = new LinkedHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   private static void II1Il11l111II11IIl(String var0, org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1 var1, String var2) {
      if (__avt == 23070) {
         ll11I11llIl1IllIlIlI1I11I1llI.put(var0, var1);
         ll1llll11I1.put(var0, var2);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void II1Il11l111II11IIl(
      org.zenith.base.scripting.lIIl11l111lIIl1ll var0,
      org.zenith.base.scripting.IllI1l1l1 var1,
      l1l1Il1Il1l11II.II1Il11l111II11IIl var2,
      Function var3,
      Event var4
   ) {
      if (var1.isRunning() && l1II1lIIlII.mc().isOnThread()) {
         if (!(var4 instanceof PacketEvent var5 && !var5.l1IlIl1lllllllI1l1())) {
            if (!(var4 instanceof Cancellable var21 && var21.isCancelled() && var2.lll1ll11IIIll1II1l11l11IIl())) {
               Scriptable var22 = IIlI1lIlI1I1l1I11l1lII1IIlI.UserSearchApi(var1);
               if (var22 != null) {
                  if (var4 instanceof Render2DEvent var6) {
                     Ill1lI1l1IlI1ll1llll.IllI1l1l1(var6.l1llII1IIlIlIIlI1());
                     l1II1lIIlII.Il1II11Ill1Il11l1llIl11lIIIIl(var6.getTickDelta());
                  }

                  if (var4 instanceof Render3DEvent var23) {
                     Ill1lI1l1IlI1ll1llll.II1Il11l111II11IIl(var23.IIlIIl1I111lIl11l());
                     l1II1lIIlII.Il1II11Ill1Il11l1llIl11lIIIIl(var23.I1l1I1I11Il1IllIl1());
                  }

                  try {
                     Context var7 = org.zenith.base.scripting.I1lIIII1III1lIlIl1l.IlI1Il111lIlIl11I();

                     Scriptable var8;
                     try {
                        var8 = var2.IlllIllllII().apply(var22, var4);
                     } catch (RuntimeException var18) {
                        return;
                     } finally {
                        Context.exit();
                     }

                     Object var24 = var0.II1Il11l111II11IIl(var1, var3, var8);
                     if (var2.lll1ll11IIIll1II1l11l11IIl()
                        && var4 instanceof Cancellable var9
                        && var24 != null
                        && !org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var24)
                        && Context.toBoolean(var24)) {
                        var9.setCancelled(true);
                     }
                  } finally {
                     if (var4 instanceof Render2DEvent) {
                        Ill1lI1l1IlI1ll1llll.end();
                     }

                     if (var4 instanceof Render3DEvent) {
                        Ill1lI1l1IlI1ll1llll.lII1lIlI11l1IIl111I1l1I1Illll();
                     }
                  }
               }
            }
         }
      }
   }

   private static org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 II1Il11l111II11IIl(Scriptable var0, Event var1) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      if (var1 instanceof Cancellable var3) {
         var2.II1Il11l111II11IIl(
            "cancel",
            var1x -> {
               var3.setCancelled(
                  !org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0)
                     || org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, true)
               );
               return null;
            }
         );
         var2.II1Il11l111II11IIl("cancelled", var1x -> var3.isCancelled());
      }

      return var2;
   }

   public static List<String> IIlI1l11lIlI11I() {
      ArrayList var0 = new ArrayList();

      for (l1l1Il1Il1l11II.II1Il11l111II11IIl var2 : I11lII111IIIlIlIlIl.values()) {
         var0.add("`" + var2.name() + "`" + (var2.lll1ll11IIIll1II1l11l11IIl() ? " *(отменяемое)*" : "") + " — " + var2.I111Il11llI1lI());
      }

      for (Entry var4 : ll1llll11I1.entrySet()) {
         var0.add("`" + (String)var4.getKey() + "` — " + (String)var4.getValue());
      }

      return var0;
   }

   static byte I1I1lI111lII1(Object var0) {
      if (org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var0)) {
         return 2;
      }

      return switch (org.zenith.base.scripting.l1I1IlllIlI.Animation(var0).toLowerCase(Locale.ROOT)) {
         case "highest" -> 0;
         case "high" -> 1;
         case "normal", "medium" -> 2;
         case "low" -> 3;
         case "lowest" -> 4;
         default -> throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI(
            "неизвестный приоритет: " + org.zenith.base.scripting.l1I1IlllIlI.Animation(var0)
         );
      };
   }

   private static void II1Il11l111II11IIl(String var0, Class<? extends Event> var1, boolean var2, String var3, BiFunction<Scriptable, Event, Scriptable> var4) {
      if (__avt == 23070) {
         I11lII111IIIlIlIlIl.put(var0, new l1l1Il1Il1l11II.II1Il11l111II11IIl(var0, var1, var2, true, var4, var3, List.of()));
      } else {
         throw new IllegalStateException();
      }
   }

   static {
      II1Il11l111II11IIl(
         "tick",
         ClientTickEvent.class,
         false,
         "каждый тик клиента (20/с), и в меню",
         (var0, var1) -> II1Il11l111II11IIl(var0, var1).ll11Il1II1III1lIll11ll11lIIl()
      );
      II1Il11l111II11IIl(
         "update",
         PlayerTickEvent.class,
         false,
         "тик своего игрока, до физики",
         (var0, var1) -> II1Il11l111II11IIl(var0, var1).ll11Il1II1III1lIll11ll11lIIl()
      );
      II1Il11l111II11IIl(
         "render2d",
         Render2DEvent.class,
         false,
         "каждый кадр поверх HUD: рисуй render.* ; e.partial",
         (var0, var1) -> II1Il11l111II11IIl(var0, var1).l1I1IlllIlI("partial", (double)((Render2DEvent)var1).getTickDelta()).ll11Il1II1III1lIll11ll11lIIl()
      );
      II1Il11l111II11IIl(
         "render3d",
         Render3DEvent.class,
         false,
         "каждый кадр мира: рисуй render3d.* ; e.partial",
         (var0, var1) -> II1Il11l111II11IIl(var0, var1)
            .l1I1IlllIlI("partial", (double)((Render3DEvent)var1).I1l1I1I11Il1IllIl1())
            .ll11Il1II1III1lIll11ll11lIIl()
      );
      II1Il11l111II11IIl(
         "key",
         KeyEvent.class,
         false,
         "клавиша: key, action, mods, press, release, repeat, screenOpen",
         (var0, var1) -> {
            KeyEvent var2 = (KeyEvent)var1;
            return II1Il11l111II11IIl(var0, var1)
               .l1I1IlllIlI("key", (double)var2.getKeyCode())
               .l1I1IlllIlI("action", (double)var2.I1IlllII1ll1())
               .l1I1IlllIlI("mods", (double)var2.getModifiers())
               .l1I1IlllIlI("press", var2.I1IlllII1ll1() == 1)
               .l1I1IlllIlI("release", var2.I1IlllII1ll1() == 0)
               .l1I1IlllIlI("repeat", var2.I1IlllII1ll1() == 2)
               .l1I1IlllIlI("screenOpen", l1II1lIIlII.mc().currentScreen != null)
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      II1Il11l111II11IIl(
         "mouse",
         IllIl11l111Il11IlI1Il.class,
         true,
         "кнопка мыши: button, press, release, screenOpen",
         (var0, var1) -> {
            IllIl11l111Il11IlI1Il var2 = (IllIl11l111Il11IlI1Il)var1;
            return II1Il11l111II11IIl(var0, var1)
               .l1I1IlllIlI("button", (double)var2.l11I1I11I1())
               .l1I1IlllIlI("press", var2.I1IlllII1ll1() == 1)
               .l1I1IlllIlI("release", var2.I1IlllII1ll1() == 0)
               .l1I1IlllIlI("screenOpen", l1II1lIIlII.mc().currentScreen != null)
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      II1Il11l111II11IIl(
         "scroll",
         l1II1IlIlIlIlI11I1.class,
         true,
         "прокрутка колеса в игре: vertical, horizontal",
         (var0, var1) -> {
            l1II1IlIlIlIlI11I1 var2 = (l1II1IlIlIlIlI11I1)var1;
            return II1Il11l111II11IIl(var0, var1)
               .l1I1IlllIlI("vertical", var2.ll1llIll1l1lllI1I1llI1II())
               .l1I1IlllIlI("horizontal", var2.I11l1IIIllIl())
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      II1Il11l111II11IIl(
         "look",
         lllll1l1IlIIIIIIIlIlII11.class,
         true,
         "поворот мышью за кадр: dx, dy; setDx(v), setDy(v)",
         (var0, var1) -> {
            lllll1l1IlIIIIIIIlIlII11 var2 = (lllll1l1IlIIIIIIIlIlII11)var1;
            return II1Il11l111II11IIl(var0, var1)
               .l1I1IlllIlI("dx", var2.lllllIIll1Ill11l1111l1l11())
               .l1I1IlllIlI("dy", var2.I1Ill1Il1I1lIlIIIl11llI())
               .II1Il11l111II11IIl("setDx", var1x -> {
                  var2.l1lll11l1l(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, var2.lllllIIll1Ill11l1111l1l11()));
                  return null;
               })
               .II1Il11l111II11IIl("setDy", var1x -> {
                  var2.lIIl11l111lIIl1ll(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, var2.I1Ill1Il1I1lIlIIIl11llI()));
                  return null;
               })
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      II1Il11l111II11IIl(
         "attack",
         AttackEntityEvent.class,
         true,
         "удар по сущности: target, stage ('pre'/'post')",
         (var0, var1) -> {
            AttackEntityEvent var2 = (AttackEntityEvent)var1;
            return II1Il11l111II11IIl(var0, var1)
               .l1I1IlllIlI("target", l1II1lIIlII.II1Il11l111II11IIl(var0, var2.I1l1lII1ll11II1lll11l1l1I()))
               .l1I1IlllIlI("stage", var2.l1I1l11llIIlIIl111l1lllI1I().name().toLowerCase(Locale.ROOT))
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      II1Il11l111II11IIl(
         "move",
         I1I1l1I11l.class,
         true,
         "вектор движения тика: x, y, z; set(x, y, z)",
         (var0, var1) -> {
            I1I1l1I11l var2 = (I1I1l1I11l)var1;
            Vec3d var3 = var2.IlIlIIIIIl1ll111();
            return II1Il11l111II11IIl(var0, var1)
               .l1I1IlllIlI("x", var3.x)
               .l1I1IlllIlI("y", var3.y)
               .l1I1IlllIlI("z", var3.z)
               .II1Il11l111II11IIl(
                  "set",
                  var1x -> {
                     Vec3d var2x = var2.IlIlIIIIIl1ll111();
                     var2.l1I1IlllIlI(
                        new Vec3d(
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, var2x.x),
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, var2x.y),
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, var2x.z)
                        )
                     );
                     return null;
                  }
               )
               .II1Il11l111II11IIl("setX", var1x -> {
                  Vec3d var2x = var2.IlIlIIIIIl1ll111();
                  var2.l1I1IlllIlI(new Vec3d(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, var2x.x), var2x.y, var2x.z));
                  return null;
               })
               .II1Il11l111II11IIl("setY", var1x -> {
                  Vec3d var2x = var2.IlIlIIIIIl1ll111();
                  var2.l1I1IlllIlI(new Vec3d(var2x.x, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, var2x.y), var2x.z));
                  return null;
               })
               .II1Il11l111II11IIl("setZ", var1x -> {
                  Vec3d var2x = var2.IlIlIIIIIl1ll111();
                  var2.l1I1IlllIlI(new Vec3d(var2x.x, var2x.y, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, var2x.z)));
                  return null;
               })
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      II1Il11l111II11IIl(
         "move_input",
         PlayerInputEvent.class,
         true,
         "ввод движения: forward, back, left, right, jump, sneak, sprint; setForward(b)... set(forward, strafe), none()",
         (var0, var1) -> {
            PlayerInputEvent var2 = (PlayerInputEvent)var1;
            PlayerInput var3 = var2.Il1l11I1I1Il1lIl1lI1l();
            return II1Il11l111II11IIl(var0, var1)
               .l1I1IlllIlI("forward", var3.forward())
               .l1I1IlllIlI("back", var3.backward())
               .l1I1IlllIlI("left", var3.left())
               .l1I1IlllIlI("right", var3.right())
               .l1I1IlllIlI("jump", var3.jump())
               .l1I1IlllIlI("sneak", var3.sneak())
               .l1I1IlllIlI("sprint", var3.sprint())
               .II1Il11l111II11IIl("setForward", var1x -> {
                  var2.IllI1l1l1(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, true));
                  return null;
               })
               .II1Il11l111II11IIl("setBack", var1x -> {
                  var2.Animation(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, true));
                  return null;
               })
               .II1Il11l111II11IIl("setLeft", var1x -> {
                  var2.I1lIIII1III1lIlIl1l(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, true));
                  return null;
               })
               .II1Il11l111II11IIl("setRight", var1x -> {
                  var2.MojangApi(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, true));
                  return null;
               })
               .II1Il11l111II11IIl("setJump", var1x -> {
                  var2.l1IIl11lI(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, true));
                  return null;
               })
               .II1Il11l111II11IIl("setSneak", var1x -> {
                  var2.lIIl11l111lIIl1ll(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, true));
                  return null;
               })
               .II1Il11l111II11IIl("setSprint", var1x -> {
                  var2.l1lll11l1l(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, true));
                  return null;
               })
               .II1Il11l111II11IIl(
                  "set",
                  var1x -> {
                     var2.l1I1IlllIlI(
                        (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
                        (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0)
                     );
                     return null;
                  }
               )
               .II1Il11l111II11IIl("none", var1x -> {
                  var2.IllIIll11lIIll1lIl111();
                  return null;
               })
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      II1Il11l111II11IIl(
         "jump", IIl111l1IIl11I1IIII11.class, false, "игрок прыгает", (var0, var1) -> II1Il11l111II11IIl(var0, var1).ll11Il1II1III1lIll11ll11lIIl()
      );
      II1Il11l111II11IIl("sprint", I1llIIIll1Il1l1lIlII1lIIl.class, true, "можно ли бежать: canSprint; setCanSprint(b)", (var0, var1) -> {
         I1llIIIll1Il1l1lIlII1lIIl var2 = (I1llIIIll1Il1l1lIlII1lIIl)var1;
         return II1Il11l111II11IIl(var0, var1).l1I1IlllIlI("canSprint", var2.II1Illl11l1I1lIlIIIIllI1IIllI()).II1Il11l111II11IIl("setCanSprint", var1x -> {
            var2.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, true));
            return null;
         }).ll11Il1II1III1lIll11ll11lIIl();
      });
      II1Il11l111II11IIl(
         "fov",
         llllII1lIII1I1ll1lIIIl.class,
         true,
         "поле зрения: fov; setFov(n)",
         (var0, var1) -> {
            llllII1lIII1I1ll1lIIIl var2 = (llllII1lIII1I1ll1lIIIl)var1;
            return II1Il11l111II11IIl(var0, var1)
               .l1I1IlllIlI("fov", (double)var2.lll1lI111I1lII1I1I1lllI1())
               .II1Il11l111II11IIl(
                  "setFov",
                  var1x -> {
                     var2.SkullItemFilter(
                        Math.max(1, Math.min(179, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, var2.lll1lI111I1lII1I1I1lllI1())))
                     );
                     return null;
                  }
               )
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      II1Il11l111II11IIl(
         "click_slot",
         lIllI1IlIlIlII1I1.class,
         true,
         "клик по слоту: windowId, slot, button, action",
         (var0, var1) -> {
            lIllI1IlIlIlII1I1 var2 = (lIllI1IlIlIlII1I1)var1;
            return II1Il11l111II11IIl(var0, var1)
               .l1I1IlllIlI("windowId", (double)var2.llIIlIllI1llI1l1())
               .l1I1IlllIlI("slot", (double)var2.IIIl1lllllIl1lIIIlI1lI())
               .l1I1IlllIlI("button", (double)var2.l11I1I11I1())
               .l1I1IlllIlI("action", var2.I111IIl1I111IIII() == null ? "" : var2.I111IIl1I111IIII().name().toLowerCase(Locale.ROOT))
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      II1Il11l111II11IIl(
         "break_block",
         ll11II1I1l1.class,
         true,
         "ломание блока: x, y, z, side",
         (var0, var1) -> {
            ll11II1I1l1 var2 = (ll11II1I1l1)var1;
            return II1Il11l111II11IIl(var0, var1)
               .l1I1IlllIlI("x", (double)var2.IlI1Il111Il1I1I1I1lII().getX())
               .l1I1IlllIlI("y", (double)var2.IlI1Il111Il1I1I1I1lII().getY())
               .l1I1IlllIlI("z", (double)var2.IlI1Il111Il1I1I1I1lII().getZ())
               .l1I1IlllIlI("side", var2.lIllllI1IlI1l11III1IIl() == null ? "" : var2.lIllllI1IlI1l11III1IIl().asString())
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      II1Il11l111II11IIl(
         "chat",
         ChatReceiveEvent.class,
         true,
         "входящее сообщение чата: text; setText(s) — подменить",
         (var0, var1) -> {
            ChatReceiveEvent var2 = (ChatReceiveEvent)var1;
            return II1Il11l111II11IIl(var0, var1)
               .l1I1IlllIlI("text", var2.I1I1111111I1l1lIll11() == null ? "" : var2.I1I1111111I1l1lIll11().getString())
               .II1Il11l111II11IIl("setText", var1x -> {
                  var2.II1Il11l111II11IIl(Text.literal(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "")));
                  return null;
               })
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      II1Il11l111II11IIl(
         "chat_send",
         IIlIlIl11II1I.class,
         true,
         "своё сообщение перед отправкой: text, command",
         (var0, var1) -> {
            IIlIlIl11II1I var2 = (IIlIlIl11II1I)var1;
            return II1Il11l111II11IIl(var0, var1)
               .l1I1IlllIlI("text", var2.getMessage() == null ? "" : var2.getMessage())
               .l1I1IlllIlI("command", var2.l1l111ll1111lII())
               .l1I1IlllIlI("pre", var2.I1lll1IlllI1l1IlIl11ll11())
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      I11lII111IIIlIlIlIl.put(
         "packet",
         new l1l1Il1Il1l11II.II1Il11l111II11IIl(
            "packet",
            PacketEvent.class,
            true,
            true,
            (var0, var1) -> {
               Packet var2 = var1 instanceof PacketEvent var3 ? var3.lII11l1II11lllI111I1l1I1l1() : ((l111IlI1IIIl11I1II1l1l)var1).lII11l1II11lllI111I1l1I1l1();
               boolean var5 = var1 instanceof PacketEvent var4 && var4.l1IlIl1lllllllI1l1();
               return II1Il11l111II11IIl(var0, var1)
                  .l1I1IlllIlI("name", IlllI11IlII1llIllll1.IllI1l1l1(var2))
                  .l1I1IlllIlI("send", var5)
                  .l1I1IlllIlI("receive", !var5)
                  .II1Il11l111II11IIl("data", var2x -> IlllI11IlII1llIllll1.II1Il11l111II11IIl(var0, var2))
                  .ll11Il1II1III1lIll11ll11lIIl();
            },
            "пакет: name, send, receive, data(); отмена работает в обе стороны",
            List.of(l111IlI1IIIl11I1II1l1l.class)
         )
      );
      II1Il11l111II11IIl(
         "respawn", l11llIlIl1.class, false, "возрождение или смена измерения", (var0, var1) -> II1Il11l111II11IIl(var0, var1).ll11Il1II1III1lIll11ll11lIIl()
      );
      II1Il11l111II11IIl(
         "entity_spawn",
         ll1I1II1Il.class,
         false,
         "сущность появилась: entity",
         (var0, var1) -> II1Il11l111II11IIl(var0, var1)
            .l1I1IlllIlI("entity", l1II1lIIlII.II1Il11l111II11IIl(var0, ((ll1I1II1Il)var1).lII111IlIl1l1l()))
            .ll11Il1II1III1lIll11ll11lIIl()
      );
      II1Il11l111II11IIl(
         "entity_death",
         lII1llllIIIl111IllIlI.class,
         false,
         "сущность умерла: entity",
         (var0, var1) -> II1Il11l111II11IIl(var0, var1)
            .l1I1IlllIlI("entity", l1II1lIIlII.II1Il11l111II11IIl(var0, ((lII1llllIIIl111IllIlI)var1).ll1l111lI1IIll()))
            .ll11Il1II1III1lIll11ll11lIIl()
      );
      II1Il11l111II11IIl(
         "module_toggle",
         ll1l11l11l1llI1.class,
         false,
         "модуль переключён: name, enabled",
         (var0, var1) -> {
            ll1l11l11l1llI1 var2 = (ll1l11l11l1llI1)var1;
            return II1Il11l111II11IIl(var0, var1)
               .l1I1IlllIlI("name", var2.getModule().getName())
               .l1I1IlllIlI("enabled", var2.isEnabled())
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      II1Il11l111II11IIl(
         "set_screen",
         EventSetScreen.class,
         false,
         "открывается экран: screen (имя класса или '')",
         (var0, var1) -> {
            EventSetScreen var2 = (EventSetScreen)var1;
            return II1Il11l111II11IIl(var0, var1)
               .l1I1IlllIlI("screen", IIlI1lIlI1I1l1I11l1lII1IIlI.l1I1IlllIlI(var2.l111l1IllIlI1l1()))
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      II1Il11l111II11IIl("enable", org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.l11l1Il1I1I1IlI1l11l1l1ll1, "скрипт запущен");
      II1Il11l111II11IIl("disable", org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.III1Ill11I1l1III, "скрипт остановлен или перезагружается");
      II1Il11l111II11IIl("world_change", org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.lI11l1ll1IlII1lllI11Il1IlI, "сменился мир (вход, измерение)");
      II1Il11l111II11IIl("health_change", org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.lIl1IlI, "здоровье изменилось: e.from, e.to");
      II1Il11l111II11IIl("death", org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.I1lI1l11I1llI1ll, "свой игрок умер");
      II1Il11l111II11IIl(
         "title", org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.l11lII1I1II11I1111lIllII1IIIl, "титр на экране: e.kind (title/subtitle), e.text"
      );
      II1Il11l111II11IIl("actionbar", org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.IIl11l1lll, "надпись над хотбаром: e.text");
      II1Il11l111II11IIl("bossbar", org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.llll1III1IIl, "изменились боссбары: e.bars[{name, percent, color}]");
      II1Il11l111II11IIl(
         "sound_received",
         org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.l1l1Il11IlI1Il1l1II1,
         "сервер проиграл звук: e.id, e.category, e.x, e.y, e.z, e.volume, e.pitch"
      );
      II1Il11l111II11IIl(
         "item_pickup", org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.l1111l1lIIlIllIllII1l, "ты подобрал предмет: e — предмет, e.picked — сколько"
      );
      II1Il11l111II11IIl("block_update", org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.lIl1I1IIIlll11Ill1, "блок изменился: e.x, e.y, e.z, e.id, e.previous");
      II1Il11l111II11IIl(
         "container_open", org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.I1IIlIIIIIIll11llI1, "сервер открыл контейнер: e.type, e.title, e.syncId"
      );
      II1Il11l111II11IIl("server_join", org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.lIl1111llll1llIl11l1ll, "вход на сервер: e.address");
      II1Il11l111II11IIl("server_leave", org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.l11Il11lIl1111IIll11lll11llI11, "выход с сервера");
      II1Il11l111II11IIl("screen", org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.llIl1l11I1, "сменился экран: e.screen, e.previous");
   }

   private l1l1Il1Il1l11II() {
   }

   static Scriptable II1Il11l111II11IIl(org.zenith.base.scripting.lIIl11l111lIIl1ll var0, org.zenith.base.scripting.IllI1l1l1 var1, Scriptable var2) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      int[] var4 = new int[]{0};
      LinkedHashMap var5 = new LinkedHashMap();
      BiFunction var6 = (var4x, var5x) -> {
         Function var6x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var5x, 1);
         org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1 var7 = ll11I11llIl1IllIlIlI1I11I1llI.get(var4x);
         if (var7 != null) {
            IIlI1lIlI1I1l1I11l1lII1IIlI.II1Il11l111II11IIl(var1, var7, var6x);
            return -1.0;
         }

         l1l1Il1Il1l11II.II1Il11l111II11IIl var8x = I11lII111IIIlIlIlIl.get(var4x);
         if (var8x == null) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("неизвестное событие: " + var4x + " (список — events.names())");
         }

         byte var9 = I1I1lI111lII1(org.zenith.base.scripting.l1I1IlllIlI.arg(var5x, 2));
         ArrayList var10x = new ArrayList();
         var10x.add(
            EventManager.main().subscribe(var8x.l1I1lllll1I1lI11l1I(), var9, (var4xx, var5xx) -> II1Il11l111II11IIl(var0, var1, var8x, var6x, (Event)var5xx))
         );

         for (Class var12 : var8x.llllIll1l11l11I1l11l11()) {
            var10x.add(EventManager.main().subscribe(var12, var9, (var4xx, var5xx) -> II1Il11l111II11IIl(var0, var1, var8x, var6x, (Event)var5xx)));
         }

         int var13 = ++var4[0];
         AutoCloseable var14 = () -> var10x.forEach(Runnable::run);
         var5.put(var13, var14);
         var1.II1Il11l111II11IIl(var14);
         return (double)var13;
      };
      var3.II1Il11l111II11IIl("on", var1x -> var6.apply(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, ""), var1x));
      var3.II1Il11l111II11IIl("once", var3x -> {
         String var4x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, "");
         Function var5x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var3x, 1);
         int[] var6x = new int[]{0};
         boolean[] var7 = new boolean[]{false};
         BaseFunction var8x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, "once", var5xx -> {
            if (var7[0]) {
               return null;
            }

            var7[0] = true;
            AutoCloseable var6xx = (AutoCloseable)var5.remove(var6x[0]);
            if (var6xx != null) {
               try {
                  var6xx.close();
               } catch (Exception var8xx) {
               }
            }

            return var5x.call(Context.getCurrentContext(), var2, var2, var5xx);
         });
         Object var9 = var6.apply(var4x, new Object[]{var4x, var8x, org.zenith.base.scripting.l1I1IlllIlI.arg(var3x, 2)});
         var6x[0] = (int)Context.toNumber(var9);
         return var9;
      });
      var3.II1Il11l111II11IIl("off", var1x -> {
         AutoCloseable var2x = (AutoCloseable)var5.remove(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, -1));
         if (var2x == null) {
            return false;
         }

         try {
            var2x.close();
         } catch (Exception var4x) {
         }

         return true;
      });
      var3.II1Il11l111II11IIl("names", var1x -> {
         ArrayList var2x = new ArrayList<>(I11lII111IIIlIlIlIl.keySet());
         var2x.addAll(ll11I11llIl1IllIlIlI1I11I1llI.keySet());
         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var2x);
      });

      for (String var8 : I11lII111IIIlIlIlIl.keySet()) {
         var3.II1Il11l111II11IIl(
            var8,
            var2x -> var6.apply(
               var8, new Object[]{var8, org.zenith.base.scripting.l1I1IlllIlI.arg(var2x, 0), org.zenith.base.scripting.l1I1IlllIlI.arg(var2x, 1)}
            )
         );
      }

      for (String var10 : ll11I11llIl1IllIlIlI1I11I1llI.keySet()) {
         var3.II1Il11l111II11IIl(var10, var2x -> var6.apply(var10, new Object[]{var10, org.zenith.base.scripting.l1I1IlllIlI.arg(var2x, 0)}));
      }

      return var3.ll11Il1II1III1lIll11ll11lIIl();
   }

   public static final class II1Il11l111II11IIl {
      private final String I1l1IIl1lIl1IllI111I1Il1;
      private final Class<? extends Event> IIllI11IIII11I1I1llIlI1lll;
      private final boolean llllIll11IIIl11lI;
      private final boolean l1l11ll1lI1III1IIllI1IIII;
      private final BiFunction<Scriptable, Event, Scriptable> l1I1I1I1l11;
      private final String I1l1l1l1llI;
      private final List<Class<? extends Event>> llI1lIllIl1Il1l1I1lIIl1Il;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1l1IIl1lIl1IllI111I1Il1, this.IIllI11IIII11I1I1llIlI1lll, this.llllIll11IIIl11lI, this.l1l11ll1lI1III1IIllI1IIII, this.l1I1I1I1l11, this.I1l1l1l1llI, this.llI1lIllIl1Il1l1I1lIIl1Il);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String I111Il11llI1lI() {
         return this.I1l1l1l1llI;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "name=" + this.I1l1IIl1lIl1IllI111I1Il1 + ", " + "type=" + this.IIllI11IIII11I1I1llIlI1lll + ", " + "cancellable=" + this.llllIll11IIIl11lI + ", " + "prioritized=" + this.l1l11ll1lI1III1IIllI1IIII + ", " + "adapter=" + this.l1I1I1I1l11 + ", " + "doc=" + this.I1l1l1l1llI + ", " + "extra=" + this.llI1lIllIl1Il1l1I1lIIl1Il + "]";
      }

      public boolean lll1ll11IIIll1II1l11l11IIl() {
         return this.llllIll11IIIl11lI;
      }

      public boolean Il1IIl11I1Il1l1II1III1() {
         return this.l1l11ll1lI1III1IIllI1IIII;
      }

      II1Il11l111II11IIl(
         String var1,
         Class<? extends Event> var2,
         boolean var3,
         boolean var4,
         BiFunction<Scriptable, Event, Scriptable> var5,
         String var6,
         List<Class<? extends Event>> var7
      ) {
         this.I1l1IIl1lIl1IllI111I1Il1 = var1;
         this.IIllI11IIII11I1I1llIlI1lll = var2;
         this.llllIll11IIIl11lI = var3;
         this.l1l11ll1lI1III1IIllI1IIII = var4;
         this.l1I1I1I1l11 = var5;
         this.I1l1l1l1llI = var6;
         this.llI1lIllIl1Il1l1I1lIIl1Il = var7;
      }

      public Class<? extends Event> l1I1lllll1I1lI11l1I() {
         return this.IIllI11IIII11I1I1llIlI1lll;
      }

      public String name() {
         return this.I1l1IIl1lIl1IllI111I1Il1;
      }

      public BiFunction<Scriptable, Event, Scriptable> IlllIllllII() {
         return this.l1I1I1I1l11;
      }

      public List<Class<? extends Event>> llllIll1l11l11I1l11l11() {
         return this.llI1lIllIl1Il1l1I1lIIl1Il;
      }
   }
}
