package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiFunction;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.utility.render.display.base.CustomDrawContext;

public final class l1lIII1I1l {
   private static final int llI1Illll1lI1l11II11IlI11lI1 = 2500;
   private static final int lIIlllI1I1I11III = 400;
   private static final int I1Il11I1I1II111lI1lI1l = 64;
   private static final List<l1lIII1I1l.IllI1l1l1> III1111II1ll = new CopyOnWriteArrayList<>();
   private static final List<l1lIII1I1l.II1Il11l111II11IIl> llIII1l1l1I1lII11Il11l1IIIl = new ArrayList<>();
   private static final List<l1lIII1I1l.l1lll11l1l> IlII111I111111lIllI1l1II11 = new CopyOnWriteArrayList<>();
   private static final Map<String, l1lIII1I1l.lIIl11l111lIIl1ll> IIIlIIIIIllI = new ConcurrentHashMap<>();
   private static boolean I111I1I1II1I1lllll1I1IlI11;
   private static final Map<org.zenith.base.scripting.IllI1l1l1, Long> ll11lII1l1 = new WeakHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   private static void tick() {
      boolean var0 = false;

      for (l1lIII1I1l.IllI1l1l1 var2 : III1111II1ll) {
         var2.l11lll1lllI1l1I++;
         if (II1Il11l111II11IIl(var2)) {
            var0 = true;
         } else {
            var2.Il11IIII11IlI1I1IIIl11l11 = var2.Il11IIII11IlI1I1IIIl11l11 - var2.lI11l1Ill11llIIl1l111IlI;
            var2.IlI1111lI1IllIl = var2.IlI1111lI1IllIl * var2.l1lIl1Illl1IlI1II1;
            var2.Il11IIII11IlI1I1IIIl11l11 = var2.Il11IIII11IlI1I1IIIl11l11 * var2.l1lIl1Illl1IlI1II1;
            var2.llI111ll1IlI1II = var2.llI111ll1IlI1II * var2.l1lIl1Illl1IlI1II1;
            var2.I1IIl1l1I = var2.I1IIl1l1I + var2.IlI1111lI1IllIl;
            var2.I11IlIIlI11l111lIIlIl1lIl = var2.I11IlIIlI11l111lIIlIl1lIl + var2.Il11IIII11IlI1I1IIIl11l11;
            var2.lIlIlI1l11lI1ll1lIll1I = var2.lIlIlI1l11lI1ll1lIll1I + var2.llI111ll1IlI1II;
            var2.llIIIII11I1 = var2.llIIIII11I1 + var2.I1l1IIlllI1IlIl1IllI1I;
         }
      }

      if (var0) {
         III1111II1ll.removeIf(l1lIII1I1l::II1Il11l111II11IIl);
      }
   }

   private static void II1Il11l111II11IIl(Render2DEvent var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      CustomDrawContext var2 = var0.l1llII1IIlIlIIlI1();
      if (var1.player != null && (!III1111II1ll.isEmpty() || !llIII1l1l1I1lII11Il11l1IIIl.isEmpty() || !IlII111I111111lIllI1l1II11.isEmpty())) {
         Vec3d var3 = var1.gameRenderer.getCamera().getCameraPos();
         float var4 = var0.getTickDelta();
         int var5 = var1.getWindow().getScaledHeight();
         double var6 = 2.0 * Math.tan(Math.toRadians(((Integer)var1.options.getFov().getValue()).intValue()) / 2.0);

         for (l1lIII1I1l.IllI1l1l1 var9 : III1111II1ll) {
            double var10 = var9.I1IIl1l1I + var9.IlI1111lI1IllIl * var4;
            double var12 = var9.I11IlIIlI11l111lIIlIl1lIl + var9.Il11IIII11IlI1I1IIIl11l11 * var4;
            double var14 = var9.lIlIlI1l11lI1ll1lIll1I + var9.llI111ll1IlI1II * var4;
            Vec3d var16 = new Vec3d(var10, var12, var14);
            Vec3d var17 = ll1IIIII1I11l11.lllI1l1lllIl1l1(var16);
            if (!(var17.z <= 0.0) && !(var17.z >= 1.0)) {
               float var18 = var9.size * II1Il11l111II11IIl(var5, var6, var3.distanceTo(var16));
               if (!(var18 < 0.5F) && !(var18 > 600.0F)) {
                  float var19 = var9.I1IIllll1111I11l ? 1.0F - (var9.l11lll1lllI1l1I + var4) / var9.I11II111l11I1II11l : 1.0F;
                  Color var20 = new Color(var9.color).I1lllIIlIlll(Math.max(0.0F, var19));
                  if (var9.I11Il1l111I1IIlllllIII1I != null && !var9.I11Il1l111I1IIlllllIII1I.IIIIIlIl111I1lIl) {
                     Identifier var31 = var9.I11Il1l111I1IIlllllIII1I.texture();
                     if (var31 != null) {
                        float var22 = var18;
                        float var23 = var18 * var9.I11Il1l111I1IIlllllIII1I.height() / Math.max(1, var9.I11Il1l111I1IIlllllIII1I.width());
                        var2.getMatrices().pushMatrix();
                        var2.getMatrices().translate((float)var17.x, (float)var17.y);
                        if (var9.llIIIII11I1 != 0.0F) {
                           var2.getMatrices().rotate((float)Math.toRadians(var9.llIIIII11I1));
                        }

                        var2.drawRoundedTexture(
                           var31,
                           -var22 / 2.0F,
                           -var23 / 2.0F,
                           var22,
                           var23,
                           org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.0F),
                           var20
                        );
                        var2.getMatrices().popMatrix();
                     }
                  } else if (var9.text != null) {
                     Font var21 = Fonts.NEW_SEMIBOLD.getFont(Math.max(3.0F, Math.min(48.0F, var18)));
                     var2.drawText(var21, var9.text, (float)var17.x - var21.width(var9.text) / 2.0F, (float)var17.y - var21.height() / 2.0F, var20);
                  }
               }
            }
         }

         for (l1lIII1I1l.II1Il11l111II11IIl var26 : llIII1l1l1I1lII11Il11l1IIIl) {
            II1Il11l111II11IIl(
               var2,
               var3,
               var5,
               var6,
               var26.text,
               var26.llI1I11l1llII,
               var26.II1lllIllIllIl1ll111III,
               var26.lIl1II1Il1I1,
               var26.II1l1I11lIlII1IlII,
               var26.color,
               var26.IIlIllIll1I1IIlIl
            );
         }

         llIII1l1l1I1lII11Il11l1IIIl.clear();

         for (l1lIII1I1l.l1lll11l1l var27 : IlII111I111111lIllI1l1II11) {
            if (var27.l1IIllI1I11IIll1ll11II.isRunning()) {
               double var28 = var1.player.getEntityPos().distanceTo(new Vec3d(var27.lllIlI1lIllIIIlIIl11ll, var27.lI1l111IlIlIIIlI11IIII, var27.lIlIIIlll1llI));
               String var29 = var27.name + "  " + (int)var28 + "m";
               Vec3d var13 = ll1IIIII1I11l11.lllI1l1lllIl1l1(new Vec3d(var27.lllIlI1lIllIIIlIIl11ll, var27.lI1l111IlIlIIIlI11IIII + 1.2, var27.lIlIIIlll1llI));
               if (!(var13.z <= 0.0) && !(var13.z >= 1.0)) {
                  Font var30 = Fonts.NEW_MEDIUM.getFont(6.0F);
                  float var15 = var30.width(var29) + 10.0F;
                  var2.drawRoundedRect(
                     (float)var13.x - var15 / 2.0F,
                     (float)var13.y - 6.0F,
                     var15,
                     12.0F,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.0F),
                     new Color(-1341124588)
                  );
                  var2.drawRoundedRect(
                     (float)var13.x - var15 / 2.0F + 3.0F,
                     (float)var13.y - 1.5F,
                     3.0F,
                     3.0F,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F),
                     new Color(var27.IllIlII11I1lI)
                  );
                  var2.drawText(var30, var29, (float)var13.x - var15 / 2.0F + 8.0F, (float)var13.y - var30.height() / 2.0F, new Color(-1));
               }
            }
         }
      } else {
         llIII1l1l1I1lII11Il11l1IIIl.clear();
      }

      l1I1IlllIlI(var2);
   }

   static synchronized void lI11lI1lI1I11IllI1() {
      if (__avt == 23070) {
         if (!I111I1I1II1I1lllll1I1IlI11) {
            I111I1I1II1I1lllll1I1IlI11 = true;
            EventManager.main().subscribe(ClientTickEvent.class, (byte)4, (var0, var1) -> tick());
            EventManager.main().subscribe(Render2DEvent.class, (byte)4, (var0, var1) -> II1Il11l111II11IIl((Render2DEvent)var1));
            EventManager.main().subscribe(Render3DEvent.class, (byte)4, (var0, var1) -> IlllIII11II11Il11());
            EventManager.main().subscribe(IllIl11l111Il11IlI1Il.class, (byte)0, (var0, var1) -> II1Il11l111II11IIl((IllIl11l111Il11IlI1Il)var1));
         }
      } else {
         throw new IllegalStateException();
      }
   }

   static float IllI1l1l1() {
      return 0.0F;
   }

   private static float lIl1I1I111llll11() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return (float)(var0.mouse.getX() * var0.getWindow().getScaledWidth() / Math.max(1, var0.getWindow().getWidth()));
   }

   private static void l1I1IlllIlI(CustomDrawContext var0) {
      if (!IIIlIIIIIllI.isEmpty()) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         boolean var2 = var1.currentScreen instanceof ChatScreen;
         float var3 = lIl1I1I111llll11();
         float var4 = lIl1IlI111();

         for (l1lIII1I1l.lIIl11l111lIIl1ll var6 : IIIlIIIIIllI.values()) {
            if (var6.l1lI1lllIlIIII111l111IIIll1ll.isRunning() && var6.visible) {
               if (var6.dragging) {
                  var6.x = Math.max(0.0F, Math.min(var1.getWindow().getScaledWidth() - var6.IIII11l111I1IlI1lIl1l, var3 - var6.lll1ll11III1));
                  var6.y = Math.max(0.0F, Math.min(var1.getWindow().getScaledHeight() - 12, var4 - var6.l11IIIl1Il11l1I1IIIIl1));
               }

               float var7 = var6.IIIlIIlI1IIlll ? 12.0F : 0.0F;
               if (var6.IIIlIIlI1IIlll) {
                  var0.drawBlurHud(
                     var6.x,
                     var6.y,
                     var6.IIII11l111I1IlI1lIl1l,
                     var6.lII1llIlIIl1lIl1lIlIIII1lII1I + var7,
                     12.0F,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.0F),
                     new Color(2047609874)
                  );
                  var0.drawRoundedBorder(
                     var6.x,
                     var6.y,
                     var6.IIII11l111I1IlI1lIl1l,
                     var6.lII1llIlIIl1lIl1lIlIIII1lII1I + var7,
                     0.5F,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.0F),
                     new Color(var2 ? 1728053247 : 587202559)
                  );
                  Font var8 = Fonts.NEW_MEDIUM.getFont(5.0F);
                  var0.drawText(
                     var8,
                     var8.clip(var6.title, var6.IIII11l111I1IlI1lIl1l - 10.0F),
                     var6.x + 5.0F,
                     var6.y + (var7 - var8.height()) / 2.0F,
                     new Color(-419430401)
                  );
                  if (var2) {
                     var0.drawRoundedRect(
                        var6.x + var6.IIII11l111I1IlI1lIl1l - 9.0F,
                        var6.y + 4.5F,
                        4.0F,
                        4.0F,
                        org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0F),
                        new Color(-1426063361)
                     );
                  }
               }

               if (var6.Il1I1llI1I11I11lIIIIII != null) {
                  var0.getMatrices().pushMatrix();
                  var0.getMatrices().translate(var6.x, var6.y + var7);
                  Ill1lI1l1IlI1ll1llll.IllI1l1l1(var0);
                  I1lIlIIIII11IllIl.CloudAvatarApi(var6.x, var6.y + var7);

                  try {
                     var0.enableScissor(0.0F, 0.0F, var6.IIII11l111I1IlI1lIl1l, var6.lII1llIlIIl1lIl1lIlIIII1lII1I);
                     var6.ll111ll1l11llI1I1l11ll111l1I
                        .II1Il11l111II11IIl(
                           var6.l1lI1lllIlIIII111l111IIIll1ll,
                           var6.Il1I1llI1I11I11lIIIIII,
                           (double)var6.IIII11l111I1IlI1lIl1l,
                           (double)var6.lII1llIlIIl1lIl1lIlIIII1lII1I,
                           (double)(var3 - var6.x),
                           (double)(var4 - var6.y - var7)
                        );
                  } finally {
                     I1lIlIIIII11IllIl.CloudAvatarApi(0.0F, 0.0F);
                     var0.disableScissor();
                     Ill1lI1l1IlI1ll1llll.end();
                     var0.getMatrices().popMatrix();
                  }
               }
            }
         }
      }
   }

   static void l1I1IlllIlI(Scriptable var0, ScriptableObject var1) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var1);
      var2.II1Il11l111II11IIl(
         "text",
         var0x -> {
            if (llIII1l1l1I1lII11Il11l1IIIl.size() >= 400) {
               return null;
            }

            Scriptable var1x = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var0x, 4);
            float var2x = var1x == null
               ? (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 1.0)
               : (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, "scale", 1.0);
            int var3 = var1x == null ? -1 : (int)((long)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, "color", 4.294967295E9));
            int var4 = var1x == null
               ? Integer.MIN_VALUE
               : (int)((long)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, "background", 2.1474836E9F));
            llIII1l1l1I1lII11Il11l1IIIl.add(
               new l1lIII1I1l.II1Il11l111II11IIl(
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, ""),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 0.0),
                  var2x,
                  var3,
                  var4
               )
            );
            return null;
         }
      );
      var2.II1Il11l111II11IIl("circle", var0x -> {
         Ill1lI1l1IlI1ll1llll.l1111lI1l1I1Illl1Il1Ill1IllII();
         double var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0);
         double var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
         double var5 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0);
         double var7 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 1.0);
         int var9 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 4, -1);
         float var10 = (float)Math.max(0.5, Math.min(10.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 5, 2.0)));
         int var11 = Math.max(6, Math.min(128, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 6, 48)));
         Vec3d var12 = null;

         for (int var13 = 0; var13 <= var11; var13++) {
            double var14 = (Math.PI * 2) * var13 / var11;
            Vec3d var16 = new Vec3d(var1x + Math.cos(var14) * var7, var3, var5 + Math.sin(var14) * var7);
            if (var12 != null) {
               l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var12, var16, var9, var10, false);
            }

            var12 = var16;
         }

         return null;
      });
      var2.II1Il11l111II11IIl(
         "path",
         var0x -> {
            Ill1lI1l1IlI1ll1llll.l1111lI1l1I1Illl1Il1Ill1IllII();
            List var1x = org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 0));
            int var2x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 1, -1);
            float var3 = (float)Math.max(0.5, Math.min(10.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 2.0)));
            Vec3d var4 = null;
            int var5 = 0;

            for (Object var7 : var1x) {
               if (++var5 > 2048) {
                  break;
               }

               List var8 = org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(var7);
               Vec3d var9;
               if (var8.size() >= 3) {
                  var9 = new Vec3d(
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(new Object[]{var8.get(0)}, 0, 0.0),
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(new Object[]{var8.get(1)}, 0, 0.0),
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(new Object[]{var8.get(2)}, 0, 0.0)
                  );
               } else {
                  if (!(var7 instanceof Scriptable var10)) {
                     continue;
                  }

                  var9 = new Vec3d(
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var10, "x", 0.0),
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var10, "y", 0.0),
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var10, "z", 0.0)
                  );
               }

               if (var4 != null) {
                  l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var4, var9, var2x, var3, false);
               }

               var4 = var9;
            }

            return null;
         }
      );
   }

   private static void II1Il11l111II11IIl(
      CustomDrawContext var0, Vec3d var1, int var2, double var3, String var5, double var6, double var8, double var10, float var12, int var13, int var14
   ) {
      Vec3d var15 = new Vec3d(var6, var8, var10);
      Vec3d var16 = ll1IIIII1I11l11.lllI1l1lllIl1l1(var15);
      if (!(var16.z <= 0.0) && !(var16.z >= 1.0)) {
         float var17 = Math.max(3.0F, Math.min(40.0F, var12 * II1Il11l111II11IIl(var2, var3, var1.distanceTo(var15)) * 0.25F));
         Font var18 = Fonts.NEW_MEDIUM.getFont(var17);
         float var19 = var18.width(var5);
         if (var14 >>> 24 != 0) {
            var0.drawRoundedRect(
               (float)var16.x - var19 / 2.0F - var17 * 0.4F,
               (float)var16.y - var18.height() / 2.0F - var17 * 0.25F,
               var19 + var17 * 0.8F,
               var18.height() + var17 * 0.5F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var17 * 0.3F),
               new Color(var14)
            );
         }

         var0.drawText(var18, var5, (float)var16.x - var19 / 2.0F, (float)var16.y - var18.height() / 2.0F, new Color(var13));
      }
   }

   private static float lIl1IlI111() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return (float)(var0.mouse.getY() * var0.getWindow().getScaledHeight() / Math.max(1, var0.getWindow().getHeight()));
   }

   private l1lIII1I1l() {
   }

   private static int II1Il11l111II11IIl(int var0, int var1, double var2) {
      int var4 = (int)Math.round((var0 >>> 24) + ((var1 >>> 24) - (var0 >>> 24)) * var2);
      int var5 = (int)Math.round((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var2);
      int var6 = (int)Math.round((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var2);
      int var7 = (int)Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return var4 << 24 | var5 << 16 | var6 << 8 | var7;
   }

   private static void II1Il11l111II11IIl(l1lIII1I1l.lIIl11l111lIIl1ll var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("x", var0.x);
      var1.addProperty("y", var0.y);
      var0.l1lI1lllIlIIII111l111IIIll1ll.I1II11l1I11Illl11IIl1l1lIl1II().II1Il11l111II11IIl("__window." + var0.name, var1);
   }

   static Scriptable IllI1l1l1(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2) {
      lI11lI1lI1I11IllI1();
      var0.II1Il11l111II11IIl(() -> {
         IIIlIIIIIllI.values().removeIf(var1xx -> var1xx.l1lI1lllIlIIII111l111IIIll1ll == var0);
         MinecraftClient var1x = MinecraftClient.getInstance();
         if (var1x.currentScreen instanceof l1lIII1I1l.l1I1IlllIlI var2x && var2x.IlI1lIl1lll1IlI1l11I111I == var0) {
            var1x.execute(() -> var1x.setScreen(null));
         }
      });
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var3.II1Il11l111II11IIl("toast", var1x -> {
         String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, var0.PreRenderTickEvent());
         String var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, "");
         long var4x = (long)Math.max(500.0, Math.min(15000.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 3000.0)));
         MutableText var6 = Text.literal(var3x.isEmpty() ? var2x : var2x + " — " + var3x);
         Il1II1lIlll11II1111II1.l1IllIIlIIl11l1I1IlI1IIl11Il1l().II1Il11l111II11IIl("i", var6, var4x);
         return null;
      });
      BiFunction var4 = (var3x, var4x) -> {
         String var5 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, "window");
         Scriptable var6 = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var3x, 1);
         String var7 = var0.getId() + ":" + var5;
         l1lIII1I1l.lIIl11l111lIIl1ll var8 = IIIlIIIIIllI.getOrDefault(var7, new l1lIII1I1l.lIIl11l111lIIl1ll());
         var8.l1lI1lllIlIIII111l111IIIll1ll = var0;
         var8.ll111ll1l11llI1I1l11ll111l1I = var1;
         var8.scope = var2;
         var8.name = var5;
         var8.IIIlIIlI1IIlll = var4x && (var6 == null || org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6, "frame", true));
         var8.title = var6 == null ? var5 : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6, "title", var5);
         var8.IIII11l111I1IlI1lIl1l = var6 == null
            ? 120.0F
            : (float)Math.max(20.0, Math.min(1000.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6, "width", 120.0)));
         var8.lII1llIlIIl1lIl1lIlIIII1lII1I = var6 == null
            ? 60.0F
            : (float)Math.max(10.0, Math.min(800.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6, "height", 60.0)));
         JsonElement var9 = var0.I1II11l1I11Illl11IIl1l1lIl1II().IlIl1llI1II11lI111lIl1("__window." + var5);
         if (var9 != null && var9.isJsonObject()) {
            var8.x = var9.getAsJsonObject().get("x").getAsFloat();
            var8.y = var9.getAsJsonObject().get("y").getAsFloat();
         } else if (!IIIlIIIIIllI.containsKey(var7)) {
            var8.x = var6 == null ? 10.0F : (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6, "x", 10.0);
            var8.y = var6 == null ? 40.0F : (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6, "y", 40.0);
         }

         var8.Il1I1llI1I11I11lIIIIII = org.zenith.base.scripting.l1I1IlllIlI.IllI1l1l1(var3x, 2);
         var8.l11I1l1IIlI1lll111lII1I1IlI1 = org.zenith.base.scripting.l1I1IlllIlI.IllI1l1l1(var3x, 3);
         IIIlIIIIIllI.put(var7, var8);
         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
            .II1Il11l111II11IIl("show", var1xx -> {
               var8.visible = true;
               return null;
            })
            .II1Il11l111II11IIl("hide", var1xx -> {
               var8.visible = false;
               return null;
            })
            .II1Il11l111II11IIl("visible", var1xx -> var8.visible)
            .II1Il11l111II11IIl("toggle", var1xx -> {
               var8.visible = !var8.visible;
               return var8.visible;
            })
            .II1Il11l111II11IIl(
               "resize",
               var1xx -> {
                  var8.IIII11l111I1IlI1lIl1l = (float)Math.max(
                     20.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xx, 0, var8.IIII11l111I1IlI1lIl1l)
                  );
                  var8.lII1llIlIIl1lIl1lIlIIII1lII1I = (float)Math.max(
                     10.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xx, 1, var8.lII1llIlIIl1lIl1lIlIIII1lII1I)
                  );
                  return null;
               }
            )
            .II1Il11l111II11IIl("move", var1xx -> {
               var8.x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xx, 0, var8.x);
               var8.y = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xx, 1, var8.y);
               II1Il11l111II11IIl(var8);
               return null;
            })
            .II1Il11l111II11IIl("setTitle", var1xx -> {
               var8.title = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1xx, 0, var8.title);
               return null;
            })
            .II1Il11l111II11IIl("x", var1xx -> (double)var8.x)
            .II1Il11l111II11IIl("y", var1xx -> (double)var8.y)
            .II1Il11l111II11IIl("close", var1xx -> {
               IIIlIIIIIllI.remove(var7);
               return null;
            })
            .ll11Il1II1III1lIll11ll11lIIl();
      };
      var3.II1Il11l111II11IIl("window", var1x -> var4.apply(var1x, true));
      var3.II1Il11l111II11IIl("hud", var1x -> var4.apply(var1x, false));
      var3.II1Il11l111II11IIl(
         "screen",
         var2x -> {
            Long var3x = ll11lII1l1.get(var0);
            if (var3x != null && System.currentTimeMillis() - var3x < 3000L) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("игрок только что закрыл экран — открыть снова можно через 3 секунды");
            }

            Scriptable var4x = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var2x, 0);
            if (var4x == null) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI(
                  "ui.screen({ title, render(w, h, mx, my), click(x, y, button), key(code), char(c), close() })"
               );
            }

            l1lIII1I1l.l1I1IlllIlI var5 = new l1lIII1I1l.l1I1IlllIlI(
               var0,
               var1,
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "title", var0.PreRenderTickEvent()),
               l1I1IlllIlI(var4x, "render"),
               l1I1IlllIlI(var4x, "click"),
               l1I1IlllIlI(var4x, "release"),
               l1I1IlllIlI(var4x, "scroll"),
               l1I1IlllIlI(var4x, "key"),
               l1I1IlllIlI(var4x, "char"),
               l1I1IlllIlI(var4x, "close"),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "pause", false),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "blur", true)
            );
            MinecraftClient.getInstance().execute(() -> MinecraftClient.getInstance().setScreen(var5));
            return null;
         }
      );
      var3.II1Il11l111II11IIl("close", var1x -> {
         MinecraftClient var2x = MinecraftClient.getInstance();
         if (var2x.currentScreen instanceof l1lIII1I1l.l1I1IlllIlI var3x && var3x.IlI1lIl1lll1IlI1l11I111I == var0) {
            var2x.execute(() -> var2x.setScreen(null));
         }

         return null;
      });
      var3.II1Il11l111II11IIl(
         "isOpen", var1x -> MinecraftClient.getInstance().currentScreen instanceof l1lIII1I1l.l1I1IlllIlI var2x && var2x.IlI1lIl1lll1IlI1l11I111I == var0
      );
      var3.II1Il11l111II11IIl(
         "button",
         var0x -> {
            CustomDrawContext var1x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
            float var2x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
            float var3x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0);
            float var4x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 60.0);
            float var5 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 16.0);
            float var6 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 5, -1.0);
            float var7 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 6, -1.0);
            boolean var8 = var6 >= var2x && var6 <= var2x + var4x && var7 >= var3x && var7 <= var3x + var5;
            int var9 = Ill1lI1l1IlI1ll1llll.I1IIIII1IIlI111Il1II11111I();
            var1x.drawRoundedRect(
               var2x,
               var3x,
               var4x,
               var5,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(Math.min(var5 / 2.0F, 5.0F)),
               new Color(var8 ? var9 & 16777215 | 1711276032 : 1090519039)
            );
            Font var10 = Fonts.NEW_MEDIUM.getFont(Math.max(4.0F, Math.min(9.0F, var5 * 0.42F)));
            String var11 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "");
            var1x.drawText(
               var10, var11, var2x + (var4x - var10.width(var11)) / 2.0F, var3x + (var5 - var10.height()) / 2.0F, new Color(-1)
            );
            return var8;
         }
      );
      return var3.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static void II1Il11l111II11IIl(IllIl11l111Il11IlI1Il var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.currentScreen instanceof ChatScreen && !IIIlIIIIIllI.isEmpty()) {
         float var10 = lIl1I1I111llll11();
         float var11 = lIl1IlI111();
         boolean var4 = var0.I1IlllII1ll1() == 1;

         for (l1lIII1I1l.lIIl11l111lIIl1ll var6 : IIIlIIIIIllI.values()) {
            if (var4) {
               if (var6.visible && var6.l1lI1lllIlIIII111l111IIIll1ll.isRunning()) {
                  float var7 = var6.IIIlIIlI1IIlll ? 12.0F : 0.0F;
                  boolean var8 = var10 >= var6.x
                     && var10 <= var6.x + var6.IIII11l111I1IlI1lIl1l
                     && var11 >= var6.y
                     && var11 <= var6.y + (var6.IIIlIIlI1IIlll ? var7 : var6.lII1llIlIIl1lIl1lIlIIII1lII1I);
                  boolean var9 = var10 >= var6.x
                     && var10 <= var6.x + var6.IIII11l111I1IlI1lIl1l
                     && var11 >= var6.y + var7
                     && var11 <= var6.y + var7 + var6.lII1llIlIIl1lIl1lIlIIII1lII1I;
                  if (var0.l11I1I11I1() == 0 && var8 && (var6.IIIlIIlI1IIlll || var6.l11I1l1IIlI1lll111lII1I1IlI1 == null)) {
                     var6.dragging = true;
                     var6.lll1ll11III1 = var10 - var6.x;
                     var6.l11IIIl1Il11l1I1IIIIl1 = var11 - var6.y;
                     var0.setCancelled(true);
                     return;
                  }

                  if (var9 && var6.l11I1l1IIlI1lll111lII1I1IlI1 != null) {
                     var6.ll111ll1l11llI1I1l11ll111l1I
                        .II1Il11l111II11IIl(
                           var6.l1lI1lllIlIIII111l111IIIll1ll,
                           var6.l11I1l1IIlI1lll111lII1I1IlI1,
                           (double)(var10 - var6.x),
                           (double)(var11 - var6.y - var7),
                           (double)var0.l11I1I11I1()
                        );
                     var0.setCancelled(true);
                     return;
                  }
               }
            } else if (var6.dragging) {
               var6.dragging = false;
               II1Il11l111II11IIl(var6);
            }
         }
      } else {
         for (l1lIII1I1l.lIIl11l111lIIl1ll var3 : IIIlIIIIIllI.values()) {
            var3.dragging = false;
         }
      }
   }

   static Scriptable l1I1IlllIlI(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2) {
      lI11lI1lI1I11IllI1();
      var0.II1Il11l111II11IIl(() -> III1111II1ll.removeIf(var1x -> var1x.l1lI1lllIlIIII111l111IIIll1ll == var0));
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var3.II1Il11l111II11IIl(
         "spawn",
         var0x -> {
            MinecraftClient var1x = MinecraftClient.getInstance();
            if (var1x.world == null) {
               return false;
            }

            String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "flame");
            Identifier var3x = Identifier.tryParse(var2x.contains(":") ? var2x : "minecraft:" + var2x);
            if (var3x != null && Registries.PARTICLE_TYPE.containsId(var3x)) {
               if (Registries.PARTICLE_TYPE.get(var3x) instanceof SimpleParticleType var4x) {
                  int var15 = Math.max(1, Math.min(200, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 7, 1)));
                  double var6 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 8, 0.0);

                  for (int var8 = 0; var8 < var15; var8++) {
                     double var9 = var6 == 0.0 ? 0.0 : (Math.random() - 0.5) * var6;
                     double var11 = var6 == 0.0 ? 0.0 : (Math.random() - 0.5) * var6;
                     double var13 = var6 == 0.0 ? 0.0 : (Math.random() - 0.5) * var6;
                     var1x.world
                        .addParticleClient(
                           var4x,
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0) + var9,
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0) + var11,
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 0.0) + var13,
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, 0.0),
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 5, 0.0),
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 6, 0.0)
                        );
                  }

                  return true;
               } else {
                  throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("частица " + var2x + " требует параметров — возьми простую");
               }
            } else {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("нет частицы " + var2x + " (список — particles.ids())");
            }
         }
      );
      var3.II1Il11l111II11IIl("ids", var1x -> {
         ArrayList var2x = new ArrayList();

         for (Identifier var4x : Registries.PARTICLE_TYPE.getIds()) {
            if (Registries.PARTICLE_TYPE.get(var4x) instanceof SimpleParticleType) {
               var2x.add(var4x.getPath());
            }
         }

         var2x.sort(null);
         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var2x);
      });
      BiFunction var4 = (var1x, var2x) -> {
         if (III1111II1ll.size() >= 2500) {
            return false;
         }

         l1lIII1I1l.IllI1l1l1 var3x = new l1lIII1I1l.IllI1l1l1();
         var3x.l1lI1lllIlIIII111l111IIIll1ll = var0;
         if (var2x) {
            var3x.text = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "");
         } else {
            var3x.I11Il1l111I1IIlllllIII1I = l1Ill1lI1Il1IllIIIIllI1.IIl1IlII1III1IIl1IIl(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0));
         }

         var3x.I1IIl1l1I = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0);
         var3x.I11IlIIlI11l111lIIlIl1lIl = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0);
         var3x.lIlIlI1l11lI1ll1lIll1I = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 0.0);
         Scriptable var4x = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var1x, 4);
         var3x.IlI1111lI1IllIl = var4x == null ? 0.0 : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "vx", 0.0) / 20.0;
         var3x.Il11IIII11IlI1I1IIIl11l11 = var4x == null ? 0.0 : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "vy", 0.0) / 20.0;
         var3x.llI111ll1IlI1II = var4x == null ? 0.0 : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "vz", 0.0) / 20.0;
         var3x.lI11l1Ill11llIIl1l111IlI = var4x == null ? 0.0 : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "gravity", 0.0) / 400.0;
         var3x.l1lIl1Illl1IlI1II1 = var4x == null
            ? 1.0
            : Math.max(0.0, Math.min(1.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "drag", 1.0)));
         var3x.size = var4x == null
            ? 0.5F
            : (float)Math.max(0.01, Math.min(20.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "size", 0.5)));
         var3x.I1l1IIlllI1IlIl1IllI1I = var4x == null ? 0.0F : (float)(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "spin", 0.0) / 20.0);
         var3x.I11II111l11I1II11l = var4x == null
            ? 40
            : (int)Math.max(1.0, Math.min(1200.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "life", 2.0) * 20.0));
         var3x.I1IIllll1111I11l = var4x == null || org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "fade", true);
         var3x.color = var4x == null ? -1 : (int)((long)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var4x, "color", 4.294967295E9));
         III1111II1ll.add(var3x);
         return true;
      };
      var3.II1Il11l111II11IIl("image", var1x -> var4.apply(var1x, false));
      var3.II1Il11l111II11IIl("text", var1x -> var4.apply(var1x, true));
      var3.II1Il11l111II11IIl(
         "burst",
         var1x -> {
            l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var2x = org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0) instanceof String
               ? null
               : l1Ill1lI1Il1IllIIIIllI1.IIl1IlII1III1IIl1IIl(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0));
            String var3x = var2x == null ? org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "") : null;
            int var4x = Math.max(1, Math.min(200, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 4, 12)));
            double var5 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 5, 3.0);
            Scriptable var7 = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var1x, 6);
            ArrayList var8 = new ArrayList(var4x);

            for (int var9 = 0; var9 < var4x && III1111II1ll.size() + var8.size() < 2500; var9++) {
               l1lIII1I1l.IllI1l1l1 var10 = new l1lIII1I1l.IllI1l1l1();
               var10.l1lI1lllIlIIII111l111IIIll1ll = var0;
               var10.I11Il1l111I1IIlllllIII1I = var2x;
               var10.text = var3x;
               var10.I1IIl1l1I = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0);
               var10.I11IlIIlI11l111lIIlIl1lIl = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0);
               var10.lIlIlI1l11lI1ll1lIll1I = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 0.0);
               double var11 = Math.random() * Math.PI * 2.0;
               double var13 = Math.acos(2.0 * Math.random() - 1.0);
               double var15 = var5 * (0.5 + Math.random() * 0.5) / 20.0;
               var10.IlI1111lI1IllIl = Math.sin(var13) * Math.cos(var11) * var15;
               var10.Il11IIII11IlI1I1IIIl11l11 = Math.abs(Math.cos(var13)) * var15 + var15 * 0.5;
               var10.llI111ll1IlI1II = Math.sin(var13) * Math.sin(var11) * var15;
               var10.lI11l1Ill11llIIl1l111IlI = var7 == null ? 0.02 : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var7, "gravity", 8.0) / 400.0;
               var10.l1lIl1Illl1IlI1II1 = var7 == null ? 0.96 : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var7, "drag", 0.96);
               var10.size = var7 == null ? 0.35F : (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var7, "size", 0.35);
               var10.I1l1IIlllI1IlIl1IllI1I = (float)(
                  (Math.random() - 0.5) * (var7 == null ? 20.0 : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var7, "spin", 20.0))
               );
               var10.I11II111l11I1II11l = (int)(
                  20.0 * (var7 == null ? 1.5 : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var7, "life", 1.5)) * (0.7 + Math.random() * 0.6)
               );
               var10.I1IIllll1111I11l = true;
               var10.color = var7 == null ? -1 : (int)((long)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var7, "color", 4.294967295E9));
               var8.add(var10);
            }

            III1111II1ll.addAll(var8);
            return null;
         }
      );
      var3.II1Il11l111II11IIl("clear", var1x -> {
         III1111II1ll.removeIf(var1xx -> var1xx.l1lI1lllIlIIII111l111IIIll1ll == var0);
         return null;
      });
      var3.II1Il11l111II11IIl("count", var1x -> (double)III1111II1ll.stream().filter(var1xx -> var1xx.l1lI1lllIlIIII111l111IIIll1ll == var0).count());
      return var3.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static float II1Il11l111II11IIl(int var0, double var1, double var3) {
      return (float)(var0 / (var1 * Math.max(0.3, var3)));
   }

   private static void IlllIII11II11Il11() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0.player != null) {
         for (l1lIII1I1l.l1lll11l1l var2 : IlII111I111111lIllI1l1II11) {
            if (var2.IIIllIIl11I1111I1l1I && var2.l1IIllI1I11IIll1ll11II.isRunning()) {
               l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
                  new Vec3d(var2.lllIlI1lIllIIIlIIl11ll, var2.lI1l111IlIlIIIlI11IIII, var2.lIlIIIlll1llI),
                  new Vec3d(var2.lllIlI1lIllIIIlIIl11ll, var2.lI1l111IlIlIIIlI11IIII + 64.0, var2.lIlIIIlll1llI),
                  var2.IllIlII11I1lI,
                  2.0F,
                  false
               );
            }
         }
      }
   }

   private static boolean II1Il11l111II11IIl(l1lIII1I1l.IllI1l1l1 var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var0.l11lll1lllI1l1I >= var0.I11II111l11I1II11l || !var0.l1lI1lllIlIIII111l111IIIll1ll.isRunning();
      }
   }

   static Scriptable l1I1IlllIlI(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1) {
      lI11lI1lI1I11IllI1();
      var0.II1Il11l111II11IIl(() -> IlII111I111111lIllI1l1II11.removeIf(var1x -> var1x.l1IIllI1I11IIll1ll11II == var0));
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1);
      var2.II1Il11l111II11IIl(
         "add",
         var1x -> {
            String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "метка");
            IlII111I111111lIllI1l1II11.removeIf(var2xx -> var2xx.l1IIllI1I11IIll1ll11II == var0 && var2xx.name.equals(var2x));
            if (IlII111I111111lIllI1l1II11.stream().filter(var1xx -> var1xx.l1IIllI1I11IIll1ll11II == var0).count() >= 64L) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("больше 64 меток");
            }

            IlII111I111111lIllI1l1II11.add(
               new l1lIII1I1l.l1lll11l1l(
                  var0,
                  var2x,
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 4, -7686913),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 5, true)
               )
            );
            return null;
         }
      );
      var2.II1Il11l111II11IIl("remove", var1x -> {
         String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "");
         IlII111I111111lIllI1l1II11.removeIf(var2xx -> var2xx.l1IIllI1I11IIll1ll11II == var0 && var2xx.name.equals(var2x));
         return null;
      });
      var2.II1Il11l111II11IIl("clear", var1x -> {
         IlII111I111111lIllI1l1II11.removeIf(var1xx -> var1xx.l1IIllI1I11IIll1ll11II == var0);
         return null;
      });
      var2.II1Il11l111II11IIl(
         "list",
         var2x -> {
            ArrayList var3 = new ArrayList();

            for (l1lIII1I1l.l1lll11l1l var5 : IlII111I111111lIllI1l1II11) {
               if (var5.l1IIllI1I11IIll1ll11II == var0) {
                  var3.add(
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
                        .l1I1IlllIlI("name", var5.name)
                        .l1I1IlllIlI("x", var5.lllIlI1lIllIIIlIIl11ll)
                        .l1I1IlllIlI("y", var5.lI1l111IlIlIIIlI11IIII)
                        .l1I1IlllIlI("z", var5.lIlIIIlll1llI)
                        .ll11Il1II1III1lIll11ll11lIIl()
                  );
               }
            }

            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var3);
         }
      );
      return var2.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static Function l1I1IlllIlI(Scriptable var0, String var1) {
      return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var1) instanceof Function var3 ? var3 : null;
   }

   static void II1Il11l111II11IIl(
      org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2, ScriptableObject var3
   ) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var3);
      var4.II1Il11l111II11IIl(
         "image",
         var0x -> {
            CustomDrawContext var1x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
            l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl var2x = l1Ill1lI1Il1IllIIIIllI1.IIl1IlII1III1IIl1IIl(org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 0));
            Identifier var3x = var2x.texture();
            if (var3x == null) {
               return null;
            }

            float var4x = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
            float var5 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0);
            float var6 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, (double)var2x.width());
            float var7 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, (double)var2x.height());
            Scriptable var8 = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var0x, 5);
            float var9 = var8 == null ? 0.0F : (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var8, "radius", 0.0);
            int var10 = var8 == null ? -1 : (int)((long)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var8, "color", 4.294967295E9));
            double var11 = var8 == null ? 0.0 : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var8, "rotation", 0.0);
            float var13 = var8 == null ? 0.0F : (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var8, "u1", 0.0);
            float var14 = var8 == null ? 0.0F : (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var8, "v1", 0.0);
            float var15 = var8 == null ? 1.0F : (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var8, "u2", 1.0);
            float var16 = var8 == null ? 1.0F : (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var8, "v2", 1.0);
            var1x.getMatrices().pushMatrix();

            try {
               var1x.getMatrices().translate(var4x + var6 / 2.0F, var5 + var7 / 2.0F);
               if (var11 != 0.0) {
                  var1x.getMatrices().rotate((float)Math.toRadians(var11));
               }

               var1x.drawRoundedTexture(
                  var3x,
                  -var6 / 2.0F,
                  -var7 / 2.0F,
                  var6,
                  var7,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var9),
                  new Color(var10),
                  var13,
                  var14,
                  var15,
                  var16
               );
            } finally {
               var1x.getMatrices().popMatrix();
            }

            return null;
         }
      );
      var4.II1Il11l111II11IIl(
         "head",
         var0x -> {
            CustomDrawContext var1x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
            MinecraftClient var2x = MinecraftClient.getInstance();
            if (var2x.getNetworkHandler() == null) {
               return false;
            }

            Object var3x = org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 0);
            String var4x = var3x instanceof Scriptable
               ? String.valueOf(
                  IIlI1lIlI1I1l1I11l1lII1IIlI.lIll1Il1lll111l11l1I1llllI(var3x) == null
                     ? ""
                     : IIlI1lIlI1I1l1I11l1lII1IIlI.lIll1Il1lll111l11l1I1llllI(var3x).getName().getString()
               )
               : org.zenith.base.scripting.l1I1IlllIlI.Animation(var3x);
            PlayerListEntry var5 = var2x.getNetworkHandler().getPlayerListEntry(var4x);
            if (var5 == null) {
               return false;
            }

            float var6 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 16.0);
            var1x.drawPlayerHeadWithRoundedShader(
               var5.getSkinTextures().body().texturePath(),
               (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
               (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0),
               var6,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
                  (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 4, var6 * 0.2F)
               ),
               new Color(-1)
            );
            return true;
         }
      );
      var4.II1Il11l111II11IIl("gradient", var0x -> {
         CustomDrawContext var1x = Ill1lI1l1IlI1ll1llll.ll11ll1llIlIlIIII11l();
         int var2x = (int)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0);
         int var3x = (int)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0);
         int var4x = (int)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0);
         int var5 = (int)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, 0.0);
         int var6 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 4, -1);
         int var7 = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var0x, 5, -16777216);
         if (org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 6, true)) {
            var1x.fillGradient(var2x, var3x, var2x + var4x, var3x + var5, var6, var7);
         } else {
            int var8 = Math.max(1, Math.min(64, var4x));

            for (int var9 = 0; var9 < var8; var9++) {
               int var10 = II1Il11l111II11IIl(var6, var7, (double)var9 / Math.max(1, var8 - 1));
               int var11 = var2x + var4x * var9 / var8;
               int var12 = var2x + var4x * (var9 + 1) / var8;
               var1x.fill(var11, var3x, var12, var3x + var5, var10);
            }
         }

         return null;
      });
      var4.II1Il11l111II11IIl(
         "mouse",
         var1x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
            .l1I1IlllIlI("x", (double)lIl1I1I111llll11())
            .l1I1IlllIlI("y", (double)lIl1IlI111())
            .l1I1IlllIlI("left", GLFW.glfwGetMouseButton(MinecraftClient.getInstance().getWindow().getHandle(), 0) == 1)
            .l1I1IlllIlI("right", GLFW.glfwGetMouseButton(MinecraftClient.getInstance().getWindow().getHandle(), 1) == 1)
            .ll11Il1II1III1lIll11ll11lIIl()
      );
   }

   public static final class II1Il11l111II11IIl {
      private final String text;
      private final double llI1I11l1llII;
      private final double II1lllIllIllIl1ll111III;
      private final double lIl1II1Il1I1;
      private final float II1l1I11lIlII1IlII;
      private final int color;
      private final int IIlIllIll1I1IIlIl;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public double ll1I1I1Il1l111l1I11Ill11I11l1() {
         return this.llI1I11l1llII;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.text, this.llI1I11l1llII, this.II1lllIllIllIl1ll111III, this.lIl1II1Il1I1, this.II1l1I11lIlII1IlII, this.color, this.IIlIllIll1I1IIlIl);
      }

      public String text() {
         return this.text;
      }

      public int ll1IlIl1IIIIl11l() {
         return this.IIlIllIll1I1IIlIl;
      }

      public double ll1II11l1lI1llI() {
         return this.II1lllIllIllIl1ll111III;
      }

      public double l11I1l1l11l111IIl1() {
         return this.lIl1II1Il1I1;
      }

      float ll1I1I1Il1l111l1I11Ill11I11l1_R1() {
         return 0.0F;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "text=" + this.text + ", " + "x=" + this.llI1I11l1llII + ", " + "y=" + this.II1lllIllIllIl1ll111III + ", " + "z=" + this.lIl1II1Il1I1 + ", " + "scale=" + this.II1l1I11lIlII1IlII + ", " + "color=" + this.color + ", " + "background=" + this.IIlIllIll1I1IIlIl + "]";
      }

      II1Il11l111II11IIl(String var1, double var2, double var4, double var6, float var8, int var9, int var10) {
         this.text = var1;
         this.llI1I11l1llII = var2;
         this.II1lllIllIllIl1ll111III = var4;
         this.lIl1II1Il1I1 = var6;
         this.II1l1I11lIlII1IlII = var8;
         this.color = var9;
         this.IIlIllIll1I1IIlIl = var10;
      }

      public float I1ll1Ill1l1I1() {
         return this.II1l1I11lIlII1IlII;
      }

      public int color() {
         return this.color;
      }
   }

   public static final class IllI1l1l1 {
      org.zenith.base.scripting.IllI1l1l1 l1lI1lllIlIIII111l111IIIll1ll;
      l1Ill1lI1Il1IllIIIIllI1.II1Il11l111II11IIl I11Il1l111I1IIlllllIII1I;
      String text;
      double I1IIl1l1I;
      double I11IlIIlI11l111lIIlIl1lIl;
      double lIlIlI1l11lI1ll1lIll1I;
      double IlI1111lI1IllIl;
      double Il11IIII11IlI1I1IIIl11l11;
      double llI111ll1IlI1II;
      double lI11l1Ill11llIIl1l111IlI;
      double l1lIl1Illl1IlI1II1;
      float size;
      float I1l1IIlllI1IlIl1IllI1I;
      float llIIIII11I1;
      int color;
      int I11II111l11I1II11l;
      int l11lll1lllI1l1I;
      boolean I1IIllll1111I11l;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1I1IlllIlI extends Screen {
      final org.zenith.base.scripting.IllI1l1l1 IlI1lIl1lll1IlI1l11I111I;
      private final org.zenith.base.scripting.lIIl11l111lIIl1ll IIIlIll11Il;
      private final Function Il1I1llI1I11I11lIIIIII;
      private final Function l11I1l1IIlI1lll111lII1I1IlI1;
      private final Function l1lIII1I1I1l;
      private final Function lllIIll11;
      private final Function II1I1IllIl;
      private final Function lIllII1llIlIIlll;
      private final Function I1111lII1l1III1l;
      private final boolean IlI1II1III1I;
      private final boolean llIIlI1lIII111lllI1lIlIllll;
      private static final int __avt = 23070;

      public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
         if (__avt == 23070) {
            if (this.Il1I1llI1I11I11lIIIIII != null && this.IlI1lIl1lll1IlI1l11I111I.isRunning()) {
               CustomDrawContext var5 = CustomDrawContext.of(context);
               Ill1lI1l1IlI1ll1llll.IllI1l1l1(var5);
               I1lIlIIIII11IllIl.CloudAvatarApi(0.0F, 0.0F);

               try {
                  this.IIIlIll11Il
                     .II1Il11l111II11IIl(
                        this.IlI1lIl1lll1IlI1l11I111I, this.Il1I1llI1I11I11lIIIIII, (double)this.width, (double)this.height, (double)mouseX, (double)mouseY
                     );
               } finally {
                  Ill1lI1l1IlI1ll1llll.end();
               }
            }
         } else {
            throw new IllegalStateException();
         }
      }

      public void method_25394(
         org.zenith.base.scripting.IllI1l1l1 var1,
         org.zenith.base.scripting.lIIl11l111lIIl1ll var2,
         String var3,
         Function var4,
         Function var5,
         Function var6,
         Function var7,
         Function var8,
         Function var9,
         Function var10,
         boolean var11,
         boolean var12
      ) {
      }

      public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
         if (this.lllIIll11 != null && this.IlI1lIl1lll1IlI1l11I111I.isRunning()) {
            this.IIIlIll11Il.II1Il11l111II11IIl(this.IlI1lIl1lll1IlI1l11I111I, this.lllIIll11, verticalAmount, mouseX, mouseY);
         }

         return true;
      }

      public boolean mouseReleased(Click click) {
         if (this.l1lIII1I1I1l != null && this.IlI1lIl1lll1IlI1l11I111I.isRunning()) {
            this.IIIlIll11Il.II1Il11l111II11IIl(this.IlI1lIl1lll1IlI1l11I111I, this.l1lIII1I1I1l, click.x(), click.y(), (double)click.button());
         }

         return true;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public void removed() {
         if (this.I1111lII1l1III1l != null && this.IlI1lIl1lll1IlI1l11I111I.isRunning()) {
            this.IIIlIll11Il.II1Il11l111II11IIl(this.IlI1lIl1lll1IlI1l11I111I, this.I1111lII1l1III1l);
         }
      }

      public boolean keyPressed(KeyInput input) {
         if (input.key() == 256) {
            l1lIII1I1l.ll11lII1l1.put(this.IlI1lIl1lll1IlI1l11I111I, System.currentTimeMillis());
            this.close();
            return true;
         }

         if (I1lIlIIIII11IllIl.CosmeticsLoader(this.IlI1lIl1lll1IlI1l11I111I) && I1lIlIIIII11IllIl.IllI1l1l1(this.IlI1lIl1lll1IlI1l11I111I, input.key())) {
            return true;
         }

         if (this.II1I1IllIl != null && this.IlI1lIl1lll1IlI1l11I111I.isRunning()) {
            this.IIIlIll11Il.II1Il11l111II11IIl(this.IlI1lIl1lll1IlI1l11I111I, this.II1I1IllIl, (double)input.key(), (double)input.modifiers());
         }

         return true;
      }

      public boolean charTyped(CharInput input) {
         if (I1lIlIIIII11IllIl.CosmeticsLoader(this.IlI1lIl1lll1IlI1l11I111I)) {
            I1lIlIIIII11IllIl.lI1IlIl1I11II111l11l(this.IlI1lIl1lll1IlI1l11I111I, new String(Character.toChars(input.codepoint())));
            return true;
         }

         if (this.lIllII1llIlIIlll != null && this.IlI1lIl1lll1IlI1l11I111I.isRunning()) {
            this.IIIlIll11Il.II1Il11l111II11IIl(this.IlI1lIl1lll1IlI1l11I111I, this.lIllII1llIlIIlll, new String(Character.toChars(input.codepoint())));
         }

         return true;
      }

      l1I1IlllIlI(
         org.zenith.base.scripting.IllI1l1l1 var1,
         org.zenith.base.scripting.lIIl11l111lIIl1ll var2,
         String var3,
         Function var4,
         Function var5,
         Function var6,
         Function var7,
         Function var8,
         Function var9,
         Function var10,
         boolean var11,
         boolean var12
      ) {
         super(Text.literal(var3));
         this.IlI1lIl1lll1IlI1l11I111I = var1;
         this.IIIlIll11Il = var2;
         this.Il1I1llI1I11I11lIIIIII = var4;
         this.l11I1l1IIlI1lll111lII1I1IlI1 = var5;
         this.l1lIII1I1I1l = var6;
         this.lllIIll11 = var7;
         this.II1I1IllIl = var8;
         this.lIllII1llIlIIlll = var9;
         this.I1111lII1l1III1l = var10;
         this.IlI1II1III1I = var11;
         this.llIIlI1lIII111lllI1lIlIllll = var12;
      }

      public boolean mouseClicked(Click click, boolean doubled) {
         if (click.button() == 0) {
            I1lIlIIIII11IllIl.CaptchaLogger((float)click.x(), (float)click.y());
         }

         if (this.l11I1l1IIlI1lll111lII1I1IlI1 != null && this.IlI1lIl1lll1IlI1l11I111I.isRunning()) {
            this.IIIlIll11Il.II1Il11l111II11IIl(this.IlI1lIl1lll1IlI1l11I111I, this.l11I1l1IIlI1lll111lII1I1IlI1, click.x(), click.y(), (double)click.button());
         }

         return true;
      }

      public boolean shouldPause() {
         return this.IlI1II1III1I;
      }

      public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
         if (__avt == 23070) {
            if (this.llIIlI1lIII111lllI1lIlIllll) {
               super.renderBackground(context, mouseX, mouseY, deltaTicks);
            }
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class l1lll11l1l {
      private final org.zenith.base.scripting.IllI1l1l1 l1IIllI1I11IIll1ll11II;
      private final String name;
      private final double lllIlI1lIllIIIlIIl11ll;
      private final double lI1l111IlIlIIIlI11IIII;
      private final double lIlIIIlll1llI;
      private final int IllIlII11I1lI;
      private final boolean IIIllIIl11I1111I1l1I;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "owner=" + this.l1IIllI1I11IIll1ll11II + ", " + "name=" + this.name + ", " + "x=" + this.lllIlI1lIllIIIlIIl11ll + ", " + "y=" + this.lI1l111IlIlIIIlI11IIII + ", " + "z=" + this.lIlIIIlll1llI + ", " + "color=" + this.IllIlII11I1lI + ", " + "beam=" + this.IIIllIIl11I1111I1l1I + "]";
      }

      public double ll1II11l1lI1llI() {
         return this.lI1l111IlIlIIIlI11IIII;
      }

      public double ll1I1I1Il1l111l1I11Ill11I11l1() {
         return this.lllIlI1lIllIIIlIIl11ll;
      }

      public String name() {
         return this.name;
      }

      public int color() {
         return this.IllIlII11I1lI;
      }

      public org.zenith.base.scripting.IllI1l1l1 I1lIIl1lI1IlI11I1llIll11() {
         return this.l1IIllI1I11IIll1ll11II;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l1IIllI1I11IIll1ll11II, this.name, this.lllIlI1lIllIIIlIIl11ll, this.lI1l111IlIlIIIlI11IIII, this.lIlIIIlll1llI, this.IllIlII11I1lI, this.IIIllIIl11I1111I1l1I);
      }

      public double l11I1l1l11l111IIl1() {
         return this.lIlIIIlll1llI;
      }

      l1lll11l1l(org.zenith.base.scripting.IllI1l1l1 var1, String var2, double var3, double var5, double var7, int var9, boolean var10) {
         this.l1IIllI1I11IIll1ll11II = var1;
         this.name = var2;
         this.lllIlI1lIllIIIlIIl11ll = var3;
         this.lI1l111IlIlIIIlI11IIII = var5;
         this.lIlIIIlll1llI = var7;
         this.IllIlII11I1lI = var9;
         this.IIIllIIl11I1111I1l1I = var10;
      }

      public boolean II111l1llI1l1111IlIllI1l1Il1() {
         return this.IIIllIIl11I1111I1l1I;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      org.zenith.base.scripting.IllI1l1l1 l1lI1lllIlIIII111l111IIIll1ll;
      org.zenith.base.scripting.lIIl11l111lIIl1ll ll111ll1l11llI1I1l11ll111l1I;
      Scriptable scope;
      String name;
      String title;
      float x;
      float y;
      float IIII11l111I1IlI1lIl1l;
      float lII1llIlIIl1lIl1lIlIIII1lII1I;
      boolean visible = true;
      boolean IIIlIIlI1IIlll = true;
      Function Il1I1llI1I11I11lIIIIII;
      Function l11I1l1IIlI1lll111lII1I1IlI1;
      boolean dragging;
      float lll1ll11III1;
      float l11IIIl1Il11l1I1IIIIl1;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
