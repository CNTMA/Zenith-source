package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import java.awt.Color;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.utility.render.display.base.CustomDrawContext;

final class I1lIlIIIII11IllIl {
   private static long IlIIlIIIIlIIIIlIl;
   private static float IIllllI11I1I1lI11 = Float.NaN;
   private static float IlI11IIl1lllI1lI111l11I = Float.NaN;
   private static long I1Illl1II1IlI1llI11llIIIl1lIII = -1L;
   private static boolean lI1lIIl1Il11Ill1I11ll;
   private static float l1111l11I11Il;
   private static float IlI1llll11II1111I1ll1ll1l1;
   private static final Map<org.zenith.base.scripting.IllI1l1l1, Map<String, Object>> Ill1I1l1I1l1 = new WeakHashMap<>();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, String> l1l11lII11II1ll1II = new WeakHashMap<>();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, String> lI1l11l11 = new WeakHashMap<>();
   private static final List<I1lIlIIIII11IllIl.IllI1l1l1> IIl11llIl1l11l1lIIl11 = new CopyOnWriteArrayList<>();
   private static final List<I1lIlIIIII11IllIl.l1lll11l1l> II1ll1ll1IlI1lI111 = new CopyOnWriteArrayList<>();
   private static final List<Object[]> Ill11ll11II11I1I = new ArrayList<>();
   private static I1lIlIIIII11IllIl.II1Il11l111II11IIl I1l1IlI1III1lllIIIIllllI;
   private static boolean I111I1I1II1I1lllll1I1IlI11;
   private static final int __avt = __aetherealVaultGate();

   private static MinecraftClient mc() {
      if (__avt == 23070) {
         return MinecraftClient.getInstance();
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean l1IIIlIIl11II1() {
      I1lIlIIIII11IllIl.II1Il11l111II11IIl var0 = I1l1IlI1III1lllIIIIllllI;
      if (var0 == null) {
         return false;
      } else if (!var0.l1lI1lllIlIIII111l111IIIll1ll.isRunning()) {
         I1l1IlI1III1lllIIIIllllI = null;
         return false;
      } else {
         return true;
      }
   }

   private static int l1111I1lIl1lllll11IlII1111lI() {
      return Ill1lI1l1IlI1ll1llll.I1IIIII1IIlI111Il1II11111I();
   }

   private static Map<String, Object> I1II1Il1I1ll11Il1I1llI11(org.zenith.base.scripting.IllI1l1l1 var0) {
      return Ill1I1l1I1l1.computeIfAbsent(var0, var0x -> new HashMap<>());
   }

   static void l1lll11l1l(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2, ScriptableObject var3) {
      lI11lI1lI1I11IllI1();
      var0.II1Il11l111II11IIl(() -> {
         Ill1I1l1I1l1.remove(var0);
         l1l11lII11II1ll1II.remove(var0);
         lI1l11l11.remove(var0);
         IIl11llIl1l11l1lIIl11.removeIf(var1x -> var1x.llllIIll1IIlIIIlI1I == var0);
         if (I1l1IlI1III1lllIIIIllllI != null && I1l1IlI1III1lllIIIIllllI.l1lI1lllIlIIII111l111IIIll1ll == var0) {
            I1l1IlI1III1lllIIIIllllI = null;
         }
      });
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var3);
      var4.II1Il11l111II11IIl(
         "checkbox",
         var1x -> {
            CustomDrawContext var2x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
            String var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "check");
            String var4x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, "");
            float var5x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0);
            float var6x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 0.0);
            Map var7 = I1II1Il1I1ll11Il1I1llI11(var0);
            boolean var8 = var7.computeIfAbsent("cb:" + var3x, var1xx -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 4, false));
            Font var9 = font(6.0F);
            float var10 = 12.0F + var9.width(var4x) + 4.0F;
            if (CloudAvatarApi(var5x, var6x, var10, 10.0F)) {
               var8 = !var8;
               var7.put("cb:" + var3x, var8);
            }

            var2x.drawRoundedRect(
               var5x,
               var6x + 1.0F,
               8.0F,
               8.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0F),
               new Color(var8 ? l1111I1lIl1lllll11IlII1111lI() : 1090519039)
            );
            if (var8) {
               var2x.drawRoundedRect(
                  var5x + 2.5F,
                  var6x + 3.5F,
                  3.0F,
                  3.0F,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
                  new Color(-1)
               );
            }

            var2x.drawText(
               var9,
               var4x,
               var5x + 12.0F,
               var6x + (10.0F - var9.height()) / 2.0F,
               new Color(l1I1lI1I11(var5x, var6x, var10, 10.0F) ? -1 : -788529153)
            );
            return var8;
         }
      );
      var4.II1Il11l111II11IIl(
         "slider",
         var1x -> {
            CustomDrawContext var2x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
            String var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "slider");
            float var4x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0);
            float var5x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0);
            float var6x = (float)Math.max(20.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 80.0));
            double var7 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 4, 0.0);
            double var9 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 5, 1.0);
            double var11 = Math.max(0.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 7, 0.0));
            Map var13 = I1II1Il1I1ll11Il1I1llI11(var0);
            double var14 = var13.computeIfAbsent(
               "sl:" + var3x,
               var5xx -> MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 6, var7), Math.min(var7, var9), Math.max(var7, var9))
            );
            if (CloudAvatarApi(var4x - 2.0F, var5x - 3.0F, var6x + 4.0F, 10.0F)) {
               lI1l11l11.put(var0, var3x);
            }

            if (var3x.equals(lI1l11l11.get(var0))) {
               if (!Illll1I1lllI1IIlll1IllIIIl1()) {
                  lI1l11l11.remove(var0);
               } else {
                  double var16 = MathHelper.clamp((lIl1I1I111llll11() - var4x) / var6x, 0.0F, 1.0F);
                  var14 = var7 + (var9 - var7) * var16;
                  if (var11 > 0.0) {
                     var14 = Math.round(var14 / var11) * var11;
                  }

                  var13.put("sl:" + var3x, var14);
               }
            }

            double var18 = var9 == var7 ? 0.0 : MathHelper.clamp((var14 - var7) / (var9 - var7), 0.0, 1.0);
            var2x.drawRoundedRect(
               var4x,
               var5x + 1.5F,
               var6x,
               3.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F),
               new Color(1090519039)
            );
            var2x.drawRoundedRect(
               var4x,
               var5x + 1.5F,
               (float)(var6x * var18),
               3.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F),
               new Color(l1111I1lIl1lllll11IlII1111lI())
            );
            var2x.drawRoundedRect(
               var4x + (float)(var6x * var18) - 3.0F,
               var5x,
               6.0F,
               6.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
               new Color(-1)
            );
            return var14;
         }
      );
      var4.II1Il11l111II11IIl(
         "input",
         var1x -> {
            CustomDrawContext var2x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
            String var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "input");
            float var4x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0);
            float var5x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0);
            float var6x = (float)Math.max(30.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 100.0));
            String var7 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 4, "");
            Map var8 = I1II1Il1I1ll11Il1I1llI11(var0);
            var8.computeIfAbsent("in:" + var3x, var1xx -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 5, ""));
            float var9 = 14.0F;
            if (CloudAvatarApi(var4x, var5x, var6x, var9)) {
               l1l11lII11II1ll1II.put(var0, var3x);
            } else if (I1Illl1II1IlI1llI11llIIIl1lIII == IlIIlIIIIlIIIIlIl && !Float.isNaN(IIllllI11I1I1lI11) && var3x.equals(l1l11lII11II1ll1II.get(var0))) {
               l1l11lII11II1ll1II.remove(var0);
            }

            boolean var10 = var3x.equals(l1l11lII11II1ll1II.get(var0));
            String var11 = String.valueOf(var8.get("in:" + var3x));
            Font var12 = font(6.0F);
            var2x.drawRoundedRect(
               var4x,
               var5x,
               var6x,
               var9,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
               new Color(1342177280)
            );
            var2x.drawRoundedBorder(
               var4x,
               var5x,
               var6x,
               var9,
               0.5F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
               new Color(var10 ? l1111I1lIl1lllll11IlII1111lI() : 822083583)
            );
            String var13 = var11.isEmpty() && !var10 ? var7 : var11;

            while (var13.length() > 1 && var12.width(var13) > var6x - 10.0F) {
               var13 = var13.substring(1);
            }

            var2x.drawText(
               var12, var13, var4x + 4.0F, var5x + (var9 - var12.height()) / 2.0F, new Color(var11.isEmpty() && !var10 ? -2130706433 : -1)
            );
            if (var10 && System.currentTimeMillis() / 500L % 2L == 0L) {
               var2x.drawRect(var4x + 4.0F + var12.width(var13) + 1.0F, var5x + 3.0F, 0.7F, var9 - 6.0F, new Color(-1));
            }

            return var11;
         }
      );
      var4.II1Il11l111II11IIl(
         "submitted",
         var1x -> Boolean.TRUE
            .equals(I1II1Il1I1ll11Il1I1llI11(var0).remove("submit:" + org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "input")))
      );
      var4.II1Il11l111II11IIl(
         "tabs",
         var1x -> {
            CustomDrawContext var2x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
            String var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "tabs");
            List var4x = org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 1));
            float var5x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0);
            float var6x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 0.0);
            float var7 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 4, 120.0);
            float var8 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 5, 14.0);
            Map var9 = I1II1Il1I1ll11Il1I1llI11(var0);
            int var10 = var9.computeIfAbsent("tb:" + var3x, var0xx -> 0);
            if (var4x.isEmpty()) {
               return (double)var10;
            }

            float var11 = var7 / var4x.size();
            Font var12 = font(Math.min(7.0F, var8 * 0.45F));
            var2x.drawRoundedRect(
               var5x,
               var6x,
               var7,
               var8,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var8 / 2.0F),
               new Color(1073741824)
            );

            for (int var13 = 0; var13 < var4x.size(); var13++) {
               float var14 = var5x + var11 * var13;
               if (CloudAvatarApi(var14, var6x, var11, var8)) {
                  var10 = var13;
                  var9.put("tb:" + var3x, var13);
               }

               if (var13 == var10) {
                  var2x.drawRoundedRect(
                     var14 + 1.0F,
                     var6x + 1.0F,
                     var11 - 2.0F,
                     var8 - 2.0F,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent((var8 - 2.0F) / 2.0F),
                     new Color(l1111I1lIl1lllll11IlII1111lI() & 16777215 | -1728053248)
                  );
               }

               String var15 = org.zenith.base.scripting.l1I1IlllIlI.Animation(var4x.get(var13));
               var2x.drawText(
                  var12,
                  var12.clip(var15, var11 - 6.0F),
                  var14 + (var11 - Math.min(var11 - 6.0F, var12.width(var15))) / 2.0F,
                  var6x + (var8 - var12.height()) / 2.0F,
                  new Color(var13 != var10 && !l1I1lI1I11(var14, var6x, var11, var8) ? -1593835521 : -1)
               );
            }

            return (double)var10;
         }
      );
      var4.II1Il11l111II11IIl(
         "list",
         var1x -> {
            CustomDrawContext var2x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
            String var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "list");
            List var4x = org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 1));
            float var5x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0);
            float var6x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 0.0);
            float var7 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 4, 100.0);
            float var8 = (float)Math.max(8.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 5, 12.0));
            int var9 = Math.max(1, Math.min(200, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 6, 10)));
            Map var10 = I1II1Il1I1ll11Il1I1llI11(var0);
            int var11 = var10.computeIfAbsent("ls:" + var3x, var0xx -> -1);
            int var12 = var10.computeIfAbsent("lo:" + var3x, var0xx -> 0);
            var12 = Math.max(0, Math.min(var12, Math.max(0, var4x.size() - var9)));
            Font var13 = font(Math.min(7.0F, var8 * 0.55F));

            for (int var14 = 0; var14 < Math.min(var9, var4x.size() - var12); var14++) {
               int var15 = var14 + var12;
               float var16 = var6x + var14 * var8;
               boolean var17 = l1I1lI1I11(var5x, var16, var7, var8);
               if (CloudAvatarApi(var5x, var16, var7, var8)) {
                  var11 = var15;
                  var10.put("ls:" + var3x, var15);
               }

               if (var15 == var11 || var17) {
                  var2x.drawRoundedRect(
                     var5x,
                     var16,
                     var7,
                     var8,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
                     new Color(var15 == var11 ? l1111I1lIl1lllll11IlII1111lI() & 16777215 | 1879048192 : 637534207)
                  );
               }

               var2x.drawText(
                  var13,
                  var13.clip(org.zenith.base.scripting.l1I1IlllIlI.Animation(var4x.get(var15)), var7 - 8.0F),
                  var5x + 4.0F,
                  var16 + (var8 - var13.height()) / 2.0F,
                  new Color(-251658241)
               );
            }

            if (var4x.size() > var9) {
               float var19 = var9 * var8;
               float var20 = var19 * var9 / var4x.size();
               float var21 = var6x + (var19 - var20) * var12 / Math.max(1, var4x.size() - var9);
               var2x.drawRoundedRect(
                  var5x + var7 - 2.0F,
                  var21,
                  2.0F,
                  var20,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
                  new Color(1627389951)
               );
            }

            return (double)var11;
         }
      );
      var4.II1Il11l111II11IIl("scrollList", var1x -> {
         Map var2x = I1II1Il1I1ll11Il1I1llI11(var0);
         String var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "list");
         int var4x = var2x.getOrDefault("lo:" + var3x, 0);
         var2x.put("lo:" + var3x, Math.max(0, var4x + org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 1)));
         return null;
      });
      var4.II1Il11l111II11IIl("graph", var0x -> {
         CustomDrawContext var1x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
         List var2x = org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 0));
         float var3x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
         float var4x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0);
         float var5x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 100.0);
         float var6x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 40.0);
         int var7 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 5, l1111I1lIl1lllll11IlII1111lI());
         Scriptable var8 = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var0x, 6);
         if (var2x.size() < 2) {
            return null;
         }

         double[] var9 = new double[Math.min(var2x.size(), 512)];
         double var10 = Double.MAX_VALUE;
         double var12 = -Double.MAX_VALUE;

         for (int var14 = 0; var14 < var9.length; var14++) {
            var9[var14] = Context.toNumber(var2x.get(var2x.size() - var9.length + var14));
            var10 = Math.min(var10, var9[var14]);
            var12 = Math.max(var12, var9[var14]);
         }

         if (var8 != null) {
            var10 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var8, "min", var10);
            var12 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var8, "max", var12);
         }

         if (var12 - var10 < 1.0E-9) {
            var12 = var10 + 1.0;
         }

         boolean var26 = var8 == null || org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var8, "fill", true);
         float var15 = var5x / (var9.length - 1);
         Color var16 = new Color(var7 & 16777215 | 805306368);
         Color var17 = new Color(var7);

         for (int var18 = 0; var18 < var9.length; var18++) {
            float var19 = var3x + var15 * var18;
            float var20 = (float)(var4x + var6x - (var9[var18] - var10) / (var12 - var10) * var6x);
            if (var26) {
               var1x.drawRect(var19, var20, Math.max(1.0F, var15), var4x + var6x - var20, var16);
            }

            if (var18 > 0) {
               float var21 = var3x + var15 * (var18 - 1);
               float var22 = (float)(var4x + var6x - (var9[var18 - 1] - var10) / (var12 - var10) * var6x);
               float var23 = Math.max(1.0F, Math.abs(var20 - var22));

               for (int var24 = 0; var24 <= var23; var24++) {
                  float var25 = var24 / var23;
                  var1x.drawRect(var21 + (var19 - var21) * var25, var22 + (var20 - var22) * var25, Math.max(1.0F, var15 * 0.6F), 1.0F, var17);
               }
            }
         }

         return null;
      });
      var4.II1Il11l111II11IIl(
         "progress",
         var0x -> {
            CustomDrawContext var1x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
            float var2x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0);
            float var3x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
            float var4x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 80.0);
            float var5x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 4.0);
            double var6x = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 0.0), 0.0, 1.0);
            var1x.drawRoundedRect(
               var2x,
               var3x,
               var4x,
               var5x,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var5x / 2.0F),
               new Color(1090519039)
            );
            var1x.drawRoundedRect(
               var2x,
               var3x,
               (float)(var4x * var6x),
               var5x,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var5x / 2.0F),
               new Color(org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 5, l1111I1lIl1lllll11IlII1111lI()))
            );
            return null;
         }
      );
      var4.II1Il11l111II11IIl("value", var1x -> {
         String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "");
         Map var3x = I1II1Il1I1ll11Il1I1llI11(var0);

         for (String var7 : new String[]{"cb:", "sl:", "in:", "tb:", "ls:"}) {
            Object var8 = var3x.get(var7 + var2x);
            if (var8 != null) {
               return var8 instanceof Integer var9 ? (double)var9.intValue() : var8;
            }
         }

         return null;
      });
      var4.II1Il11l111II11IIl("setValue", var1x -> {
         String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "");
         Object var3x = org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 1);
         Map var4x = I1II1Il1I1ll11Il1I1llI11(var0);
         if (var3x instanceof Boolean var5x) {
            var4x.put("cb:" + var2x, var5x);
         } else if (var3x instanceof Number var6x) {
            var4x.put("sl:" + var2x, var6x.doubleValue());
            var4x.put("tb:" + var2x, var6x.intValue());
            var4x.put("ls:" + var2x, var6x.intValue());
         } else {
            var4x.put("in:" + var2x, org.zenith.base.scripting.l1I1IlllIlI.Animation(var3x));
         }

         return null;
      });
      var4.II1Il11l111II11IIl(
         "island",
         var1x -> {
            String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, var0.PreRenderTickEvent());
            String var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, "");
            long var4x = (long)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 3000.0), 500.0, 20000.0);
            Scriptable var6x = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var1x, 3);
            int var7 = var6x == null
               ? l1111I1lIl1lllll11IlII1111lI()
               : (int)((long)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6x, "color", l1111I1lIl1lllll11IlII1111lI() & 4294967295L));
            l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var8 = null;
            if (var6x != null
               && !org.zenith.base.scripting.l1I1IlllIlI.MojangApi(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6x, "icon"))) {
               var8 = l1Ill1lI1Il1IllIIIIllI1.IIl1IlII1III1IIl1IIl(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6x, "icon"));
            }

            IIl11llIl1l11l1lIIl11.removeIf(var1xx -> var1xx.llllIIll1IIlIIIlI1I == var0);
            if (IIl11llIl1l11l1lIIl11.size() >= 3) {
               IIl11llIl1l11l1lIIl11.remove(0);
            }

            IIl11llIl1l11l1lIIl11.add(new I1lIlIIIII11IllIl.IllI1l1l1(var0, var2x, var3x, var7, var8, System.currentTimeMillis(), var4x));
            return null;
         }
      );
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var5 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var5.II1Il11l111II11IIl("hide", var2x -> {
         I1l1IlI1III1lllIIIIllllI = II1Il11l111II11IIl(var0, var1);
         I1l1IlI1III1lllIIIIllllI.lIllll1IIIl1l1lIIll11111111lII = true;
         return null;
      });
      var5.II1Il11l111II11IIl("set", var2x -> {
         I1lIlIIIII11IllIl.II1Il11l111II11IIl var3x = II1Il11l111II11IIl(var0, var1);
         Object var4x = org.zenith.base.scripting.l1I1IlllIlI.arg(var2x, 0);
         if (var4x instanceof Function var5x) {
            var3x.lI11II1ll1lll1III1I1 = var5x;
         } else {
            var3x.I11Il1l111I1IIlllllIII1I = l1Ill1lI1Il1IllIIIIllI1.IIl1IlII1III1IIl1IIl(var4x);
         }

         var3x.size = (float)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 1, 16.0), 2.0, 128.0);
         I1l1IlI1III1lllIIIIllllI = var3x;
         return null;
      });
      var5.II1Il11l111II11IIl("reset", var1x -> {
         if (I1l1IlI1III1lllIIIIllllI != null && I1l1IlI1III1lllIIIIllllI.l1lI1lllIlIIII111l111IIIll1ll == var0) {
            I1l1IlI1III1lllIIIIllllI = null;
         }

         return null;
      });
      var5.II1Il11l111II11IIl("custom", var0x -> I1l1IlI1III1lllIIIIllllI != null);
      ScriptableObject var6 = (ScriptableObject)var2;
      org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var6).l1I1IlllIlI("crosshair", var5.ll11Il1II1III1lIll11ll11lIIl());
   }

   private static I1lIlIIIII11IllIl.II1Il11l111II11IIl II1Il11l111II11IIl(
      org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1
   ) {
      I1lIlIIIII11IllIl.II1Il11l111II11IIl var2 = new I1lIlIIIII11IllIl.II1Il11l111II11IIl();
      var2.l1lI1lllIlIIII111l111IIIll1ll = var0;
      var2.ll111ll1l11llI1I1l11ll111l1I = var1;
      return var2;
   }

   static void l1lll11l1l(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1, ScriptableObject var2) {
      lI11lI1lI1I11IllI1();
      var0.II1Il11l111II11IIl(() -> II1ll1ll1IlI1lI111.removeIf(var1x -> var1x.l1lI1lllIlIIII111l111IIIll1ll == var0));
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2);
      var3.II1Il11l111II11IIl("trail", var1x -> {
         Entity var2x = IIlI1lIlI1I1l1I11l1lII1IIlI.lIll1Il1lll111l11l1I1llllI(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0));
         if (var2x == null) {
            return false;
         }

         II1ll1ll1IlI1lI111.removeIf(var2xx -> var2xx.l1lI1lllIlIIII111l111IIIll1ll == var0 && var2xx.l1ll11Ill1 == var2x.getId());
         if (II1ll1ll1IlI1lI111.stream().filter(var1xx -> var1xx.l1lI1lllIlIIII111l111IIIll1ll == var0).count() >= 32L) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("больше 32 следов");
         }

         I1lIlIIIII11IllIl.l1lll11l1l var3x = new I1lIlIIIII11IllIl.l1lll11l1l();
         var3x.l1lI1lllIlIIII111l111IIIll1ll = var0;
         var3x.l1ll11Ill1 = var2x.getId();
         var3x.ll1I11llIlI11IIl = (long)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 1500.0), 100.0, 20000.0);
         var3x.color = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 2, l1111I1lIl1lllll11IlII1111lI());
         var3x.width = (float)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 2.0), 0.5, 8.0);
         II1ll1ll1IlI1lI111.add(var3x);
         return true;
      });
      var3.II1Il11l111II11IIl("clearTrails", var1x -> {
         II1ll1ll1IlI1lI111.removeIf(var1xx -> var1xx.l1lI1lllIlIIII111l111IIIll1ll == var0);
         return null;
      });
      var3.II1Il11l111II11IIl(
         "sphere",
         var0x -> {
            Ill1lI1l1IlI1ll1llll.l1111lI1l1I1Illl1Il1Ill1IllII();
            double var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0);
            double var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
            double var5 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0);
            double var7 = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 1.0), 0.05, 64.0);
            int var9 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 4, l1111I1lIl1lllll11IlII1111lI());
            int var10 = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 5, 16), 6, 48);
            float var11 = (float)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 6, 1.5), 0.5, 6.0);

            for (int var12 = 1; var12 < var10 / 2; var12++) {
               double var13 = Math.PI * var12 / (var10 / 2.0);
               double var15 = Math.sin(var13) * var7;
               double var17 = var3x + Math.cos(var13) * var7;
               Vec3d var19 = null;

               for (int var20 = 0; var20 <= var10; var20++) {
                  double var21 = (Math.PI * 2) * var20 / var10;
                  Vec3d var23 = new Vec3d(var1x + Math.cos(var21) * var15, var17, var5 + Math.sin(var21) * var15);
                  if (var19 != null) {
                     l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var19, var23, var9, var11, false);
                  }

                  var19 = var23;
               }
            }

            for (int var24 = 0; var24 < var10 / 2; var24++) {
               double var25 = (Math.PI * 2) * var24 / (var10 / 2.0);
               Vec3d var26 = null;

               for (int var16 = 0; var16 <= var10; var16++) {
                  double var27 = Math.PI * var16 / var10;
                  Vec3d var28 = new Vec3d(
                     var1x + Math.sin(var27) * Math.cos(var25) * var7, var3x + Math.cos(var27) * var7, var5 + Math.sin(var27) * Math.sin(var25) * var7
                  );
                  if (var26 != null) {
                     l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var26, var28, var9, var11, false);
                  }

                  var26 = var28;
               }
            }

            return null;
         }
      );
      var3.II1Il11l111II11IIl(
         "beam",
         var0x -> {
            Ill1lI1l1IlI1ll1llll.l1111lI1l1I1Illl1Il1Ill1IllII();
            double var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0);
            double var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
            double var5 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0);
            double var7 = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 64.0), 0.1, 512.0);
            int var9 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 4, l1111I1lIl1lllll11IlII1111lI());
            float var10 = (float)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 5, 3.0), 0.5, 10.0);
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Vec3d(var1x, var3x, var5), new Vec3d(var1x, var3x + var7, var5), var9, var10, false);
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
               new Vec3d(var1x, var3x, var5), new Vec3d(var1x, var3x + var7, var5), var9 & 16777215 | 805306368, var10 * 4.0F, false
            );
            return null;
         }
      );
      var3.II1Il11l111II11IIl(
         "item",
         var0x -> {
            ItemStack var1x = Ill1lI1l1IlI1ll1llll.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, ""), 1);
            if (!var1x.isEmpty() && Ill11ll11II11I1I.size() < 256) {
               Ill11ll11II11I1I.add(
                  new Object[]{
                     var1x,
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0),
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 0.0),
                     (float)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 16.0), 4.0, 64.0)
                  }
               );
               return true;
            } else {
               return false;
            }
         }
      );
   }

   private static float lIl1I1I111llll11() {
      return I1lIlIIIII11IllIl.l1I1IlllIlI.lIl1I1I111llll11() - l1111l11I11Il;
   }

   static void lI1IlIl1I11II111l11l(org.zenith.base.scripting.IllI1l1l1 var0, String var1) {
      String var2 = l1l11lII11II1ll1II.get(var0);
      if (var2 != null) {
         Map var3 = I1II1Il1I1ll11Il1I1llI11(var0);
         String var4 = String.valueOf(var3.getOrDefault("in:" + var2, ""));
         if (var4.length() + var1.length() <= 256) {
            var3.put("in:" + var2, var4 + var1);
         }
      }
   }

   static void lIIl11l111lIIl1ll(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1, ScriptableObject var2) {
      var0.II1Il11l111II11IIl(() -> I1IlII1l1II1lI.l11Il1Il1IIl(var0));
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2);
      var3.II1Il11l111II11IIl("skin", var1x -> {
         Object var2x = org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0);
         if (!org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var2x) && !(var2x instanceof Boolean)) {
            l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var3x = l1Ill1lI1Il1IllIIIIllI1.IIl1IlII1III1IIl1IIl(var2x);
            if (var3x.width() == 64 && (var3x.height() == 64 || var3x.height() == 32)) {
               Identifier var4 = var3x.texture();
               if (var4 == null) {
                  throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("картинка ещё не готова");
               }

               I1IlII1l1II1lI.II1Il11l111II11IIl(var0, var4, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, false));
               return null;
            } else {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("скин — картинка 64×64 (или 64×32)");
            }
         } else {
            I1IlII1l1II1lI.II1Il11l111II11IIl(var0, null, false);
            return null;
         }
      });
      var3.II1Il11l111II11IIl("cape", var1x -> {
         Object var2x = org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0);
         if (!org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var2x) && !(var2x instanceof Boolean)) {
            l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var3x = l1Ill1lI1Il1IllIIIIllI1.IIl1IlII1III1IIl1IIl(var2x);
            if (var3x.width() != 64 * var3x.height() / 32 && var3x.width() != 2 * var3x.height()) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("плащ — картинка 64×32 (или кратная)");
            }

            Identifier var4 = var3x.texture();
            if (var4 == null) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("картинка ещё не готова");
            }

            I1IlII1l1II1lI.II1Il11l111II11IIl(var0, var4);
            return null;
         } else {
            I1IlII1l1II1lI.II1Il11l111II11IIl(var0, null);
            return null;
         }
      });
   }

   private static float lIl1IlI111() {
      return I1lIlIIIII11IllIl.l1I1IlllIlI.lIl1IlI111() - IlI1llll11II1111I1ll1ll1l1;
   }

   static synchronized void lI11lI1lI1I11IllI1() {
      if (__avt == 23070) {
         if (!I111I1I1II1I1lllll1I1IlI11) {
            I111I1I1II1I1lllll1I1IlI11 = true;
            EventManager.main().subscribe(Render2DEvent.class, (byte)0, (var0, var1) -> beginFrame());
            EventManager.main().subscribe(Render2DEvent.class, (byte)4, (var0, var1) -> l1lll11l1l(((Render2DEvent)var1).l1llII1IIlIlIIlI1()));
            EventManager.main().subscribe(Render3DEvent.class, (byte)4, (var0, var1) -> l1I1ll111Illl11lIlll());
            EventManager.main().subscribe(ClientTickEvent.class, (byte)4, (var0, var1) -> l1l1ll11lIl11I11I11I1());
            EventManager.main().subscribe(IllIl11l111Il11IlI1Il.class, (byte)0, (var0, var1) -> {
               IllIl11l111Il11IlI1Il var2 = (IllIl11l111Il11IlI1Il)var1;
               if (var2.l11I1I11I1() == 0 && var2.I1IlllII1ll1() == 1) {
                  CaptchaLogger(I1lIlIIIII11IllIl.l1I1IlllIlI.lIl1I1I111llll11(), I1lIlIIIII11IllIl.l1I1IlllIlI.lIl1IlI111());
               }
            });
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean l1I1lI1I11(float var0, float var1, float var2, float var3) {
      float var4 = lIl1I1I111llll11();
      float var5 = lIl1IlI111();
      return var4 >= var0 && var4 <= var0 + var2 && var5 >= var1 && var5 <= var1 + var3;
   }

   static boolean CosmeticsLoader(org.zenith.base.scripting.IllI1l1l1 var0) {
      return l1l11lII11II1ll1II.get(var0) != null;
   }

   static void l1lll11l1l(Scriptable var0, ScriptableObject var1) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var1);
      var2.II1Il11l111II11IIl(
         "glow",
         var0x -> {
            CustomDrawContext var1x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
            float var2x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0);
            float var3 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
            float var4 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0);
            float var5 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 0.0);
            int var6 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 4, l1111I1lIl1lllll11IlII1111lI());
            float var7 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 5, 4.0);
            int var8 = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 6, 8), 1, 24);
            int var9 = var6 >>> 24;

            for (int var10 = var8; var10 >= 1; var10--) {
               float var11 = (float)var10 / var8;
               int var12 = (int)(var9 * 0.18F * (1.0F - var11) * (1.0F - var11) + 2.0F);
               var1x.drawRoundedRect(
                  var2x - var10,
                  var3 - var10,
                  var4 + var10 * 2,
                  var5 + var10 * 2,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var7 + var10),
                  new Color(var12 << 24 | var6 & 16777215)
               );
            }

            return null;
         }
      );
      var2.II1Il11l111II11IIl(
         "glowText",
         var0x -> {
            CustomDrawContext var1x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
            String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "");
            float var3 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
            float var4 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0);
            int var5 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 3, -1);
            Font var6 = Ill1lI1l1IlI1ll1llll.II1Il11l111II11IIl(
               org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 5), (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 8.0)
            );
            int var7 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 6, l1111I1lIl1lllll11IlII1111lI());
            float var8 = (float)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 7, 1.5), 0.5, 4.0);
            Color var9 = new Color((var7 >>> 24) / 6 << 24 | var7 & 16777215);

            for (int var10 = 1; var10 <= 2; var10++) {
               float var11 = var8 * var10 / 2.0F;

               for (int var12 = 0; var12 < 8; var12++) {
                  double var13 = (Math.PI / 4) * var12;
                  var1x.drawText(var6, var2x, var3 + (float)Math.cos(var13) * var11, var4 + (float)Math.sin(var13) * var11, var9);
               }
            }

            var1x.drawText(var6, var2x, var3, var4, new Color(var5));
            return (double)var6.width(var2x);
         }
      );
      var2.II1Il11l111II11IIl(
         "outlineText",
         var0x -> {
            CustomDrawContext var1x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
            String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "");
            float var3 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
            float var4 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0);
            Font var5 = Ill1lI1l1IlI1ll1llll.II1Il11l111II11IIl(
               org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 6), (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 5, 8.0)
            );
            Color var6 = new Color(org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 4, -16777216));
            float var7 = Math.max(0.4F, var5.height() / 14.0F);
            var1x.drawText(var5, var2x, var3 - var7, var4, var6);
            var1x.drawText(var5, var2x, var3 + var7, var4, var6);
            var1x.drawText(var5, var2x, var3, var4 - var7, var6);
            var1x.drawText(var5, var2x, var3, var4 + var7, var6);
            var1x.drawText(var5, var2x, var3, var4, new Color(org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 3, -1)));
            return (double)var5.width(var2x);
         }
      );
      var2.II1Il11l111II11IIl(
         "chromaText",
         var0x -> {
            CustomDrawContext var1x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
            String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "");
            float var3 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
            float var4 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0);
            Font var5 = Ill1lI1l1IlI1ll1llll.II1Il11l111II11IIl(
               org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 4), (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 8.0)
            );
            double var6 = Math.max(1.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 5, 8.0));
            double var8 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 6, 12.0);
            float var10 = var3;

            for (int var11 = 0; var11 < var2x.length(); var11++) {
               String var12 = String.valueOf(var2x.charAt(var11));
               float var13 = (float)((System.currentTimeMillis() / var6 + var11 * var8) % 360.0 / 360.0);
               var1x.drawText(var5, var12, var10, var4, new Color(Color.HSBtoRGB(var13, 0.75F, 1.0F) | 0xFF000000));
               var10 += var5.width(var12);
            }

            return (double)(var10 - var3);
         }
      );
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void l1lll11l1l(CustomDrawContext var0) {
      try {
         lIIl11l111lIIl1ll(var0);
      } finally {
         Ill11ll11II11I1I.clear();
      }
   }

   private static void beginFrame() {
      IlIIlIIIIlIIIIlIl++;
      if (lI1lIIl1Il11Ill1I11ll) {
         lI1lIIl1Il11Ill1I11ll = false;
         I1Illl1II1IlI1llI11llIIIl1lIII = IlIIlIIIIlIIIIlIl;
      } else if (I1Illl1II1IlI1llI11llIIIl1lIII != IlIIlIIIIlIIIIlIl) {
         IIllllI11I1I1lI11 = Float.NaN;
      }
   }

   static void CloudAvatarApi(float var0, float var1) {
      l1111l11I11Il = var0;
      IlI1llll11II1111I1ll1ll1l1 = var1;
   }

   private static void lIIl11l111lIIl1ll(ResourceFactory var0, List var1) {
   }

   private static Font font(float var0) {
      return Fonts.NEW_MEDIUM.getFont(Math.max(3.0F, Math.min(24.0F, var0)));
   }

   private static void lIIl11l111lIIl1ll(CustomDrawContext var0) {
      int var1 = mc().getWindow().getScaledWidth();
      int var2 = mc().getWindow().getScaledHeight();
      I1lIlIIIII11IllIl.II1Il11l111II11IIl var3 = I1l1IlI1III1lllIIIIllllI;
      if (var3 != null && var3.l1lI1lllIlIIII111l111IIIll1ll.isRunning() && !var3.lIllll1IIIl1l1lIIll11111111lII && mc().currentScreen == null) {
         float var4 = var1 / 2.0F;
         float var5 = var2 / 2.0F;
         if (var3.I11Il1l111I1IIlllllIII1I != null && !var3.I11Il1l111I1IIlllllIII1I.IIIIIlIl111I1lIl) {
            Identifier var6 = var3.I11Il1l111I1IIlllllIII1I.texture();
            if (var6 != null) {
               var0.drawRoundedTexture(
                  var6,
                  var4 - var3.size / 2.0F,
                  var5 - var3.size / 2.0F,
                  var3.size,
                  var3.size,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.0F),
                  new Color(-1)
               );
            }
         } else if (var3.lI11II1ll1lll1III1I1 != null) {
            Ill1lI1l1IlI1ll1llll.IllI1l1l1(var0);

            try {
               var3.ll111ll1l11llI1I1l11ll111l1I.II1Il11l111II11IIl(var3.l1lI1lllIlIIII111l111IIIll1ll, var3.lI11II1ll1lll1III1I1, (double)var4, (double)var5);
            } finally {
               Ill1lI1l1IlI1ll1llll.end();
            }
         }
      }

      for (Object[] var26 : Ill11ll11II11I1I) {
         Vec3d var27 = ll1IIIII1I11l11.lllI1l1lllIl1l1(new Vec3d((Double)var26[1], (Double)var26[2], (Double)var26[3]));
         if (!(var27.z <= 0.0) && !(var27.z >= 1.0)) {
            float var7 = (Float)var26[4];
            var0.getMatrices().pushMatrix();
            var0.getMatrices().translate((float)var27.x - var7 / 2.0F, (float)var27.y - var7 / 2.0F);
            var0.getMatrices().scale(var7 / 16.0F, var7 / 16.0F);
            var0.drawItem((ItemStack)var26[0], 0, 0);
            var0.getMatrices().popMatrix();
         }
      }

      long var25 = System.currentTimeMillis();
      float var28 = 6.0F;

      for (I1lIlIIIII11IllIl.IllI1l1l1 var8 : IIl11llIl1l11l1lIIl11) {
         long var9 = var25 - var8.lIl1IllII1l11I11I1l1;
         if (var9 <= var8.I11III11llII1lIIlIIl11II && var8.llllIIll1IIlIIIlI1I.isRunning()) {
            float var11 = (float)Math.min(1.0, Math.min(var9, var8.I11III11llII1lIIlIIl11II - var9) / 220.0);
            float var12 = 1.0F - (1.0F - var11) * (1.0F - var11) * (1.0F - var11);
            Font var13 = Fonts.NEW_SEMIBOLD.getFont(6.5F);
            Font var14 = Fonts.NEW_MEDIUM.getFont(5.5F);
            float var15 = var8.l1IIllIII11IlI11IIl == null ? 0.0F : 16.0F;
            float var16 = Math.max(var13.width(var8.llIIIIl1I1I1l), var14.width(var8.llIIl1Il11llIIIIlIll1lIIl)) + 20.0F + var15 + (var15 > 0.0F ? 6 : 0);
            float var17 = var8.llIIl1Il11llIIIIlIll1lIIl.isEmpty() ? 18.0F : 26.0F;
            float var18 = (var1 - var16 * (0.6F + 0.4F * var12)) / 2.0F;
            float var19 = var16 * (0.6F + 0.4F * var12);
            var0.drawBlurHud(
               var18,
               var28,
               var19,
               var17,
               14.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var17 / 2.0F),
               new Color(-1341387758).I1lllIIlIlll(var12)
            );
            var0.drawRoundedRect(
               var18 + 6.0F,
               var28 + var17 / 2.0F - 2.0F,
               4.0F,
               4.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0F),
               new Color(var8.color).I1lllIIlIlll(var12)
            );
            float var20 = var18 + 14.0F;
            if (var8.l1IIllIII11IlI11IIl != null && !var8.l1IIllIII11IlI11IIl.IIIIIlIl111I1lIl && var8.l1IIllIII11IlI11IIl.texture() != null) {
               var0.drawRoundedTexture(
                  var8.l1IIllIII11IlI11IIl.texture(),
                  var20,
                  var28 + (var17 - var15) / 2.0F,
                  var15,
                  var15,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F),
                  new Color(-1).I1lllIIlIlll(var12)
               );
               var20 += var15 + 6.0F;
            }

            if (var12 > 0.5F) {
               float var21 = (var12 - 0.5F) * 2.0F;
               var0.drawText(
                  var13,
                  var13.clip(var8.llIIIIl1I1I1l, var19 - (var20 - var18) - 8.0F),
                  var20,
                  var28 + (var8.llIIl1Il11llIIIIlIll1lIIl.isEmpty() ? (var17 - var13.height()) / 2.0F : 4.0F),
                  new Color(-1).I1lllIIlIlll(var21)
               );
               if (!var8.llIIl1Il11llIIIIlIll1lIIl.isEmpty()) {
                  var0.drawText(
                     var14,
                     var14.clip(var8.llIIl1Il11llIIIIlIll1lIIl, var19 - (var20 - var18) - 8.0F),
                     var20,
                     var28 + 6.0F + var13.height(),
                     new Color(-1325400065).I1lllIIlIlll(var21)
                  );
               }
            }

            var28 += (var17 + 4.0F) * var12;
         } else {
            IIl11llIl1l11l1lIIl11.remove(var8);
         }
      }
   }

   static void CaptchaLogger(float var0, float var1) {
      IIllllI11I1I1lI11 = var0;
      IlI11IIl1lllI1lI111l11I = var1;
      lI1lIIl1Il11Ill1I11ll = true;
   }

   private static boolean CloudAvatarApi(float var0, float var1, float var2, float var3) {
      if (I1Illl1II1IlI1llI11llIIIl1lIII == IlIIlIIIIlIIIIlIl && !Float.isNaN(IIllllI11I1I1lI11)) {
         float var4 = IIllllI11I1I1lI11 - l1111l11I11Il;
         float var5 = IlI11IIl1lllI1lI111l11I - IlI1llll11II1111I1ll1ll1l1;
         if (var4 >= var0 && var4 <= var0 + var2 && var5 >= var1 && var5 <= var1 + var3) {
            IIllllI11I1I1lI11 = Float.NaN;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void l1I1ll111Illl11lIlll() {
      for (I1lIlIIIII11IllIl.l1lll11l1l var1 : II1ll1ll1IlI1lI111) {
         double[] var2 = null;
         int var3 = 0;
         int var4 = var1.lIll1111IIll1IIl1lI11.size();

         for (double[] var6 : var1.lIll1111IIll1IIl1lI11) {
            if (var2 != null) {
               float var7 = (float)var3 / Math.max(1, var4);
               int var8 = (int)((var1.color >>> 24) * var7);
               l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
                  var2[0], var2[1], var2[2], var6[0], var6[1], var6[2], var8 << 24 | var1.color & 16777215, var1.width, false
               );
            }

            var2 = var6;
            var3++;
         }
      }
   }

   private I1lIlIIIII11IllIl() {
   }

   static boolean IllI1l1l1(org.zenith.base.scripting.IllI1l1l1 var0, int var1) {
      String var2 = l1l11lII11II1ll1II.get(var0);
      if (var2 == null) {
         return false;
      }

      Map var3 = I1II1Il1I1ll11Il1I1llI11(var0);
      String var4 = String.valueOf(var3.getOrDefault("in:" + var2, ""));
      if (var1 == 259) {
         if (!var4.isEmpty()) {
            var3.put("in:" + var2, var4.substring(0, var4.length() - 1));
         }

         return true;
      } else {
         if (var1 != 257 && var1 != 335 && var1 != 258) {
            return var1 != 256;
         }

         l1l11lII11II1ll1II.remove(var0);
         var3.put("submit:" + var2, true);
         return true;
      }
   }

   private static void l1l1ll11lIl11I11I11I1() {
      if (mc().world == null) {
         II1ll1ll1IlI1lI111.clear();
      } else {
         long var0 = System.currentTimeMillis();

         for (I1lIlIIIII11IllIl.l1lll11l1l var3 : II1ll1ll1IlI1lI111) {
            if (!var3.l1lI1lllIlIIII111l111IIIll1ll.isRunning()) {
               II1ll1ll1IlI1lI111.remove(var3);
            } else {
               Entity var4 = mc().world.getEntityById(var3.l1ll11Ill1);
               if (var4 != null) {
                  var3.lIll1111IIll1IIl1lI11.addLast(new double[]{var4.getX(), var4.getY() + var4.getHeight() * 0.1, var4.getZ(), var0});
               }

               while (!var3.lIll1111IIll1IIl1lI11.isEmpty() && var0 - ((double[])var3.lIll1111IIll1IIl1lI11.peekFirst())[3] > var3.ll1I11llIlI11IIl) {
                  var3.lIll1111IIll1IIl1lI11.pollFirst();
               }

               while (var3.lIll1111IIll1IIl1lI11.size() > 400) {
                  var3.lIll1111IIll1IIl1lI11.pollFirst();
               }
            }
         }
      }
   }

   private static boolean Illll1I1lllI1IIlll1IllIIIl1() {
      return GLFW.glfwGetMouseButton(mc().getWindow().getHandle(), 0) == 1;
   }

   public static final class II1Il11l111II11IIl {
      org.zenith.base.scripting.IllI1l1l1 l1lI1lllIlIIII111l111IIIll1ll;
      org.zenith.base.scripting.lIIl11l111lIIl1ll ll111ll1l11llI1I1l11ll111l1I;
      l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl I11Il1l111I1IIlllllIII1I;
      Function lI11II1ll1lll1III1I1;
      float size;
      boolean lIllll1IIIl1l1lIIll11111111lII;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class IllI1l1l1 {
      private final org.zenith.base.scripting.IllI1l1l1 llllIIll1IIlIIIlI1I;
      private final String llIIIIl1I1I1l;
      private final String llIIl1Il11llIIIIlIll1lIIl;
      private final int color;
      private final l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl l1IIllIII11IlI11IIl;
      private final long lIl1IllII1l11I11I1l1;
      private final long I11III11llII1lIIlIIl11II;
      private static final int __avt = 23070;

      public l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl title() {
         return null;
      }

      public org.zenith.base.scripting.IllI1l1l1 I1lIIl1lI1IlI11I1llIll11() {
         return this.llllIIll1IIlIIIlI1I;
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "owner=" + this.llllIIll1IIlIIIlI1I + ", " + "title=" + this.llIIIIl1I1I1l + ", " + "text=" + this.llIIl1Il11llIIIIlIll1lIIl + ", " + "color=" + this.color + ", " + "icon=" + this.l1IIllIII11IlI11IIl + ", " + "start=" + this.lIl1IllII1l11I11I1l1 + ", " + "duration=" + this.I11III11llII1lIIlIIl11II + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.llllIIll1IIlIIIlI1I, this.llIIIIl1I1I1l, this.llIIl1Il11llIIIIlIll1lIIl, this.color, this.l1IIllIII11IlI11IIl, this.lIl1IllII1l11I11I1l1, this.I11III11llII1lIIlIIl11II);
      }

      public String title_R1() {
         return this.llIIIIl1I1I1l;
      }

      private IllI1l1l1(
         org.zenith.base.scripting.IllI1l1l1 var1, String var2, String var3, int var4, l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var5, long var6, long var8
      ) {
         this.llllIIll1IIlIIIlI1I = var1;
         this.llIIIIl1I1I1l = var2;
         this.llIIl1Il11llIIIIlIll1lIIl = var3;
         this.color = var4;
         this.l1IIllIII11IlI11IIl = var5;
         this.lIl1IllII1l11I11I1l1 = var6;
         this.I11III11llII1lIIlIIl11II = var8;
      }

      public long IIIIl11111I1I11I() {
         return this.lIl1IllII1l11I11I1l1;
      }

      public int color() {
         return this.color;
      }

      public long I11lIIlllIl() {
         return this.I11III11llII1lIIlIIl11II;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl I1lIIl1111l() {
         return this.l1IIllIII11IlI11IIl;
      }

      public String text() {
         return this.llIIl1Il11llIIIIlIll1lIIl;
      }
   }

   public static final class l1I1IlllIlI {
      private static final int __avt = 23070;

      static float lIl1I1I111llll11() {
         if (__avt == 23070) {
            MinecraftClient var0 = MinecraftClient.getInstance();
            return (float)(var0.mouse.getX() * var0.getWindow().getScaledWidth() / Math.max(1, var0.getWindow().getWidth()));
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      static float lIl1IlI111() {
         if (__avt == 23070) {
            MinecraftClient var0 = MinecraftClient.getInstance();
            return (float)(var0.mouse.getY() * var0.getWindow().getScaledHeight() / Math.max(1, var0.getWindow().getHeight()));
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class l1lll11l1l {
      org.zenith.base.scripting.IllI1l1l1 l1lI1lllIlIIII111l111IIIll1ll;
      int l1ll11Ill1;
      long ll1I11llIlI11IIl;
      int color;
      float width;
      final Deque<double[]> lIll1111IIll1IIl1lI11 = new ArrayDeque<>();
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
