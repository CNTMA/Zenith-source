package org.zenith;

import java.awt.Color;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.base.font.MsdfFont;
import org.zenith.utility.render.display.base.CustomDrawContext;

public final class Ill1lI1l1IlI1ll1llll {
   private static CustomDrawContext III1111l11l1lIIl1I1II;
   private static boolean ll11Illllll11lI1Il;
   private static int lIllIII1l1llIlIIIIlI;
   private static int Illl11IIIlI1Il1II1l11l11lI;
   private static final int ll11111l111ll1I111Il1lI1I = 20000;
   private static final int __avt = 23070;

   static Scriptable I1I1lI111lII1(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var3.II1Il11l111II11IIl(
         "text",
         var0x -> {
            String var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "");
            Font var2x = II1Il11l111II11IIl(
               org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 5), (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 7.0)
            );
            IIII1l1IlII1I11l11l()
               .drawText(
                  var2x,
                  var1x,
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0),
                  IllI1l1l1(var0x, 3, -1)
               );
            return (double)var2x.width(var1x);
         }
      );
      var3.II1Il11l111II11IIl(
         "textCenter",
         var0x -> {
            String var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "");
            Font var2x = II1Il11l111II11IIl(
               org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 5), (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 7.0)
            );
            float var3x = var2x.width(var1x);
            IIII1l1IlII1I11l11l()
               .drawText(
                  var2x,
                  var1x,
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0) - var3x / 2.0F,
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0),
                  IllI1l1l1(var0x, 3, -1)
               );
            return (double)var3x;
         }
      );
      var3.II1Il11l111II11IIl(
         "textRight",
         var0x -> {
            String var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "");
            Font var2x = II1Il11l111II11IIl(
               org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 5), (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 7.0)
            );
            float var3x = var2x.width(var1x);
            IIII1l1IlII1I11l11l()
               .drawText(
                  var2x,
                  var1x,
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0) - var3x,
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0),
                  IllI1l1l1(var0x, 3, -1)
               );
            return (double)var3x;
         }
      );
      var3.II1Il11l111II11IIl(
         "textWidth",
         var0x -> (double)II1Il11l111II11IIl(
               org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 2), (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 7.0)
            )
            .width(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, ""))
      );
      var3.II1Il11l111II11IIl(
         "textHeight",
         var0x -> (double)II1Il11l111II11IIl(
               org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 1), (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 7.0)
            )
            .height()
      );
      var3.II1Il11l111II11IIl("rect", var0x -> {
         float var1x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 5, 0.0);
         Color var2x = IllI1l1l1(var0x, 4, -1);
         float var3x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0);
         float var4 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
         float var5 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0);
         float var6 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 0.0);
         if (var1x <= 0.0F) {
            IIII1l1IlII1I11l11l().drawRect(var3x, var4, var5, var6, var2x);
         } else {
            IIII1l1IlII1I11l11l().drawRoundedRect(var3x, var4, var5, var6, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var1x), var2x);
         }

         return null;
      });
      var3.II1Il11l111II11IIl(
         "outline",
         var0x -> {
            IIII1l1IlII1I11l11l()
               .drawRoundedBorder(
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0),
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0),
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 0.0),
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 1.0),
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
                     (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 6, 0.0)
                  ),
                  IllI1l1l1(var0x, 5, -1)
               );
            return null;
         }
      );
      var3.II1Il11l111II11IIl(
         "circle",
         var0x -> {
            float var1x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0);
            float var2x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
            float var3x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 1.0);
            IIII1l1IlII1I11l11l()
               .drawRoundedRect(
                  var1x - var3x,
                  var2x - var3x,
                  var3x * 2.0F,
                  var3x * 2.0F,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var3x),
                  IllI1l1l1(var0x, 3, -1)
               );
            return null;
         }
      );
      var3.II1Il11l111II11IIl(
         "arc",
         var0x -> {
            float var1x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0);
            float var2x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
            float var3x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 5.0);
            IIII1l1IlII1I11l11l()
               .drawArcBorder(
                  var1x - var3x,
                  var2x - var3x,
                  var3x * 2.0F,
                  var3x * 2.0F,
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 1.5),
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 360.0),
                  1.0F,
                  IllI1l1l1(var0x, 5, -1)
               );
            return null;
         }
      );
      var3.II1Il11l111II11IIl(
         "blur",
         var0x -> {
            IIII1l1IlII1I11l11l()
               .drawBlurHud(
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0),
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0),
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 0.0),
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 5, 12.0),
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
                     (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 0.0)
                  ),
                  IllI1l1l1(var0x, 6, 1711276032)
               );
            return null;
         }
      );
      var3.II1Il11l111II11IIl(
         "item",
         var0x -> {
            ItemStack var1x = Ill111IlI11l(
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, ""), org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 1)
            );
            if (var1x.isEmpty()) {
               return null;
            }

            float var2x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
            float var3x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0);
            float var4 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 16.0);
            CustomDrawContext var5 = IIII1l1IlII1I11l11l();
            var5.getMatrices().pushMatrix();
            var5.getMatrices().translate(var2x, var3x);
            var5.getMatrices().scale(var4 / 16.0F, var4 / 16.0F);
            var5.drawItem(var1x, 0, 0);
            if (var1x.getCount() > 1) {
               var5.drawStackOverlay(MinecraftClient.getInstance().textRenderer, var1x, 0, 0);
            }

            var5.getMatrices().popMatrix();
            return null;
         }
      );
      var3.II1Il11l111II11IIl(
         "clip",
         var1x -> {
            Function var2x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 4);
            CustomDrawContext var3x = IIII1l1IlII1I11l11l();
            float var4 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0);
            float var5 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0);
            var3x.enableScissor(
               var4,
               var5,
               var4 + (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0),
               var5 + (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 0.0)
            );
            lIllIII1l1llIlIIIIlI++;

            try {
               var2x.call(Context.getCurrentContext(), var2, var2, new Object[0]);
            } finally {
               var3x.disableScissor();
               lIllIII1l1llIlIIIIlI--;
            }

            return null;
         }
      );
      var3.II1Il11l111II11IIl("width", var0x -> (double)l1II1lIIlII.mc().getWindow().getScaledWidth());
      var3.II1Il11l111II11IIl("height", var0x -> (double)l1II1lIIlII.mc().getWindow().getScaledHeight());
      var3.II1Il11l111II11IIl(
         "toScreen",
         var1x -> {
            Vec3d var2x = ll1IIIII1I11l11.lllI1l1lllIl1l1(
               new Vec3d(
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0)
               )
            );
            return !(var2x.z <= 0.0) && !(var2x.z >= 1.0)
               ? org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
                  .l1I1IlllIlI("x", var2x.x)
                  .l1I1IlllIlI("y", var2x.y)
                  .ll11Il1II1III1lIll11ll11lIIl()
               : null;
         }
      );
      return var3.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static int l1111I1lIl1lllll11IlII1111lI() {
      try {
         return II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI();
      } catch (RuntimeException var1) {
         return -9663233;
      }
   }

   private static int II1Il11l111II11IIl(int var0, int var1, double var2) {
      return (int)Math.round(var0 + (var1 - var0) * var2);
   }

   static CustomDrawContext ll11ll1llIlIlIIII11l() {
      return IIII1l1IlII1I11l11l();
   }

   static int I1IIIII1IIlI111Il1II11111I() {
      return l1111I1lIl1lllll11IlII1111lI();
   }

   private Ill1lI1l1IlI1ll1llll() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static Scriptable lIll1Il1lll111l11l1I1llllI(Scriptable var0) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var1 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      var1.II1Il11l111II11IIl(
         "box",
         var0x -> {
            lll11ll1Ill1IllIllIllIIIll();
            Box var1x = new Box(
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 5, 0.0)
            );
            II1Il11l111II11IIl(var1x, var0x, 6);
            return null;
         }
      );
      var1.II1Il11l111II11IIl("blockBox", var0x -> {
         lll11ll1Ill1IllIllIllIIIll();
         double var1x = Math.floor(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0));
         double var3 = Math.floor(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0));
         double var5 = Math.floor(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0));
         II1Il11l111II11IIl(new Box(var1x, var3, var5, var1x + 1.0, var3 + 1.0, var5 + 1.0), var0x, 3);
         return null;
      });
      var1.II1Il11l111II11IIl("entityBox", var0x -> {
         lll11ll1Ill1IllIllIllIIIll();
         Entity var1x = IIlI1lIlI1I1l1I11l1lII1IIlI.lIll1Il1lll111l11l1I1llllI(org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 0));
         if (var1x == null) {
            return null;
         }

         float var2 = l1II1lIIlII.l1IIl11I1l11l1I1lI111I1IIII();
         double var3 = var1x.lastX + (var1x.getX() - var1x.lastX) * var2 - var1x.getX();
         double var5 = var1x.lastY + (var1x.getY() - var1x.lastY) * var2 - var1x.getY();
         double var7 = var1x.lastZ + (var1x.getZ() - var1x.lastZ) * var2 - var1x.getZ();
         II1Il11l111II11IIl(var1x.getBoundingBox().offset(var3, var5, var7), var0x, 1);
         return null;
      });
      var1.II1Il11l111II11IIl(
         "line",
         var0x -> {
            lll11ll1Ill1IllIllIllIIIll();
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
               new Vec3d(
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0)
               ),
               new Vec3d(
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 5, 0.0)
               ),
               org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 6, -1),
               (float)Math.max(0.5, Math.min(10.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 7, 2.0))),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 8, false)
            );
            return null;
         }
      );
      return var1.ll11Il1II1III1lIll11ll11lIIl();
   }

   static void IllI1l1l1(CustomDrawContext var0) {
      if (__avt == 23070) {
         III1111l11l1lIIl1I1II = var0;
         lIllIII1l1llIlIIIIlI = 0;
         Illl11IIIlI1Il1II1l11l11lI = 0;
      } else {
         throw new IllegalStateException();
      }
   }

   static List ll1lI1l111lllllI1() {
      return null;
   }

   public void lIll1Il1lll111l11l1I1llllI(Box var1, Object[] var2, int var3) {
   }

   private static void lll11ll1Ill1IllIllIllIIIll() {
      if (!ll11Illllll11lI1Il) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("render3d.* работает только внутри events.render3d");
      }

      if (++Illl11IIIlI1Il1II1l11l11lI > 20000) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("больше 20000 вызовов отрисовки за кадр");
      }
   }

   static void l1111lI1l1I1Illl1Il1Ill1IllII() {
      lll11ll1Ill1IllIllIllIIIll();
   }

   static void end() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (III1111l11l1lIIl1I1II != null) {
         while (lIllIII1l1llIlIIIIlI > 0) {
            III1111l11l1lIIl1I1II.disableScissor();
            lIllIII1l1llIlIIIIlI--;
         }
      }

      III1111l11l1lIIl1I1II = null;
   }

   private static int II1Il11l111II11IIl(int var0, int var1, int var2, int var3) {
      return Ill1lI1III11I111IlIIl(var0) << 24 | Ill1lI1III11I111IlIIl(var1) << 16 | Ill1lI1III11I111IlIIl(var2) << 8 | Ill1lI1III11I111IlIIl(var3);
   }

   static Scriptable lIIIlI1III1(Scriptable var0) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var1 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      var1.II1Il11l111II11IIl(
         "rgb",
         var0x -> (double)II1Il11l111II11IIl(
            org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 255),
            org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 255),
            org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 255),
            org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 255)
         )
      );
      var1.II1Il11l111II11IIl("hex", var0x -> {
         String var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "").replace("#", "");

         try {
            long var2 = Long.parseLong(var1x, 16);
            if (var1x.length() <= 6) {
               var2 |= 4278190080L;
            }

            return (double)((int)var2);
         } catch (NumberFormatException var4) {
            return -1.0;
         }
      });
      var1.II1Il11l111II11IIl("alpha", var0x -> {
         int var1x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 0, -1);
         int var2 = (int)Math.round(Math.max(0.0, Math.min(1.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 1.0))) * 255.0);
         return (double)(var1x & 16777215 | var2 << 24);
      });
      var1.II1Il11l111II11IIl(
         "mix",
         var0x -> {
            int var1x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 0, -1);
            int var2 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 1, -1);
            double var3 = Math.max(0.0, Math.min(1.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.5)));
            return (double)II1Il11l111II11IIl(
               II1Il11l111II11IIl(var1x >>> 24, var2 >>> 24, var3),
               II1Il11l111II11IIl(var1x >> 16 & 0xFF, var2 >> 16 & 0xFF, var3),
               II1Il11l111II11IIl(var1x >> 8 & 0xFF, var2 >> 8 & 0xFF, var3),
               II1Il11l111II11IIl(var1x & 0xFF, var2 & 0xFF, var3)
            );
         }
      );
      var1.II1Il11l111II11IIl(
         "hsb",
         var0x -> {
            int var1x = Color.HSBtoRGB(
               (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0),
               (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 1.0),
               (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 1.0)
            );
            int var2 = (int)Math.round(Math.max(0.0, Math.min(1.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 1.0))) * 255.0);
            return (double)(var1x & 16777215 | var2 << 24);
         }
      );
      var1.II1Il11l111II11IIl("rainbow", var0x -> {
         double var1x = Math.max(1.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 10.0));
         double var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
         float var5 = (float)((System.currentTimeMillis() / var1x + var3) % 360.0 / 360.0);
         return (double)(Color.HSBtoRGB(var5, (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.8), 1.0F) | 0xFF000000);
      });
      var1.II1Il11l111II11IIl("accent", var0x -> (double)l1111I1lIl1lllll11IlII1111lI());
      var1.II1Il11l111II11IIl("red", var0x -> (double)(org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 0, 0) >> 16 & 0xFF));
      var1.II1Il11l111II11IIl("green", var0x -> (double)(org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 0, 0) >> 8 & 0xFF));
      var1.II1Il11l111II11IIl("blue", var0x -> (double)(org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 0, 0) & 0xFF));
      var1.II1Il11l111II11IIl("alphaOf", var0x -> (double)(org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 0, 0) >>> 24));
      return var1.ll11Il1II1III1lIll11ll11lIIl();
   }

   static ItemStack Ill111IlI11l(String var0, int var1) {
      if (var0.isBlank()) {
         return ItemStack.EMPTY;
      } else {
         Identifier var2 = Identifier.tryParse(var0.contains(":") ? var0 : "minecraft:" + var0);
         if (var2 != null && Registries.ITEM.containsId(var2)) {
            ItemStack var3 = ((Item)Registries.ITEM.get(var2)).getDefaultStack();
            var3.setCount(Math.max(1, Math.min(99, var1)));
            return var3;
         } else {
            return ItemStack.EMPTY;
         }
      }
   }

   private static Color IllI1l1l1(Object[] var0, int var1, int var2) {
      return new Color(org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0, var1, var2));
   }

   private static CustomDrawContext IIII1l1IlII1I11l11l() {
      if (III1111l11l1lIIl1I1II == null) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("render.* работает только внутри events.render2d");
      } else if (++Illl11IIIlI1Il1II1l11l11lI > 20000) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("больше 20000 вызовов отрисовки за кадр");
      } else {
         return III1111l11l1lIIl1I1II;
      }
   }

   private static int Ill1lI1III11I111IlIIl(int var0) {
      return Math.max(0, Math.min(255, var0));
   }

   static void lII1lIlI11l1IIl111I1l1I1Illll() {
      ll11Illllll11lI1Il = false;
   }

   private static void II1Il11l111II11IIl(Box var0, Object[] var1, int var2) {
      int var3 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1, var2, 1090519039);
      int var4 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1, var2 + 1, 0);
      float var5 = (float)Math.max(0.5, Math.min(10.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2 + 2, 2.0)));
      boolean var6 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2 + 3, false);
      if (var3 >>> 24 != 0) {
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var0, var3, var5, false, true, var6);
      }

      if (var4 >>> 24 != 0) {
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var0, var4, var5, true, false, var6);
      }
   }

   static void II1Il11l111II11IIl(MatrixStack var0) {
      ll11Illllll11lI1Il = true;
      Illl11IIIlI1Il1II1l11l11lI = 0;
   }

   static Font II1Il11l111II11IIl(Object var0, float var1) {
      MsdfFont var2 = switch (org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var0)
         ? "medium"
         : org.zenith.base.scripting.l1I1IlllIlI.Animation(var0).toLowerCase(Locale.ROOT)) {
         case "bold" -> Fonts.NEW_SEMIBOLD;
         case "semibold" -> Fonts.SEMIBOLD;
         case "regular" -> Fonts.NEW_REGULAR;
         case "icons" -> Fonts.NEW_ICONS;
         default -> Fonts.NEW_MEDIUM;
      };
      return var2.getFont(Math.max(3.0F, Math.min(64.0F, var1)));
   }
}
