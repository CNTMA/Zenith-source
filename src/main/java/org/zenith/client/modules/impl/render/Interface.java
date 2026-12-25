package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.entity.LivingEntity;
import org.joml.Vector2f;
import org.lwjgl.glfw.GLFW;
import org.zenith.Color;
import org.zenith.I1111lIlll1lI11IIl;
import org.zenith.I111I11Illl1lllI11I1I11lI11111;
import org.zenith.I11l11lllllI11I111Il1;
import org.zenith.I11lIIl1I1;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ButtonSetting;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.II1lIIlIII1;
import org.zenith.ColorSetting;
import org.zenith.IIl11IIII1;
import org.zenith.IIll1ll1I111lI;
import org.zenith.IIllll1I1I;
import org.zenith.ListSetting;
import org.zenith.Il11Il111I11lIl1I1I;
import org.zenith.Il11lIII1l1lI;
import org.zenith.Il11llII1l1;
import org.zenith.IlI1I11lIlll1111Il;
import org.zenith.IlI1IlIl1l1llll1IIIIIlll1Il;
import org.zenith.GroupSetting;
import org.zenith.NumberSetting;
import org.zenith.IllIl11l111Il11IlI1Il;
import org.zenith.Module;
import org.zenith.l111llIIl1IlIll1l1I11lI;
import org.zenith.l1IIlllI1II11l;
import org.zenith.l1Illl11lI1l11I1lI1llII1l11I1;
import org.zenith.BooleanSetting;
import org.zenith.lI111l1l1I1l1;
import org.zenith.lI1Il1I111IIIlllIIlII;
import org.zenith.Setting;
import org.zenith.lII1l1IlI11Ill1l1;
import org.zenith.lII1l1lll1;
import org.zenith.PlayerTickEvent;
import org.zenith.lIl11IlII1Ill111llIll;
import org.zenith.lIl1I1I1l1Il;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.RenderScreenEvent;
import org.zenith.lIllIlIIlIlIl1I;
import org.zenith.ll1I1lI1l11ll;
import org.zenith.ll1lIl1II1IIl1l;
import org.zenith.ll1ll1l1I1lI;
import org.zenith.ModeSetting;
import org.zenith.client.screens.nlgui.NLMenuScreen;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.HudQueuedContext;
import org.zenith.utility.render.display.base.I1lIIII1III1lIlIl1l;
import org.zenith.utility.render.display.base.Animation;

@ModuleInfo(name = "Interface", category = ModuleCategory.RENDER, description = "module.interface.description", llIIl1lllllII = true)
public final class Interface extends Module {
   private final List<ll1lIl1II1IIl1l> hn = new ArrayList<>();
   private final Map<String, ll1lIl1II1IIl1l> ho = new HashMap<>();
   private final IIll1ll1I111lI hp = new IIll1ll1I111lI();
   private final I111I11Illl1lllI11I1I11lI11111 hq = new I111I11Illl1lllI11I1I11lI11111();
   public static final Interface hr = new Interface();
   private ll1lIl1II1IIl1l hs = null;
   private float ht;
   private float hu;
   private float hv;
   private float hw;
   private float hx;
   private long hy = 0L;
   private boolean hz = false;
   private final ListSetting cosmetics = new ListSetting("module.interface.cosmetics");
   private final ListSetting.II1Il11l111II11IIl hB = new ListSetting.II1Il11l111II11IIl(this.cosmetics, "module.interface.blur", true);
   private final ListSetting.II1Il11l111II11IIl hC = new ListSetting.II1Il11l111II11IIl(this.cosmetics, "module.interface.glass", false);
   private final ListSetting.II1Il11l111II11IIl hD = new ListSetting.II1Il11l111II11IIl(this.cosmetics, "module.interface.glow", true);
   private final ListSetting.II1Il11l111II11IIl hE = new ListSetting.II1Il11l111II11IIl(this.cosmetics, "module.interface.whiteNoise", false);
   private final ModeSetting glowMode = new ModeSetting(
      "module.interface.glowMode", "module.interface.glowMode.desc", () -> true, "module.interface.glowMode.outline", "module.interface.fill"
   );
   private final NumberSetting glowRadius = new NumberSetting(
      "module.interface.glowRadius", 8.0F, 5.0F, 15.0F, 1.0F, "module.interface.glowRadius.desc", "px", () -> true, null
   );
   private final GroupSetting glowSettings = new GroupSetting(
      "module.interface.glowSettings", "module.interface.glowSettings.desc", this.hD::isEnabled, this.glowMode, this.glowRadius
   );
   private final NumberSetting glareSpeed = new NumberSetting(
      "module.interface.glareSpeed", 0.2F, 0.05F, 1.0F, 0.05F, "module.interface.glareSpeed.desc", "x", () -> true, null
   );
   private final ModeSetting glareMode = new ModeSetting(
      "module.interface.glareMode",
      "module.interface.glareMode.desc",
      () -> true,
      "module.interface.glare.diagonal",
      "module.interface.glare.sweep",
      "module.interface.glare.double",
      "module.interface.glare.edge",
      "module.interface.glare.spotlight",
      "module.interface.glare.aurora",
      "module.interface.glare.off"
   );
   private static final int[] hK = new int[]{0, 1, 2, 3, 5, 6, 11};
   private final ModeSetting glareTexture = new ModeSetting(
      "module.interface.glareTexture",
      "module.interface.glareTexture.desc",
      () -> true,
      "module.interface.glareTexture.plain",
      "module.interface.glareTexture.prism",
      "module.interface.glareTexture.bloom",
      "module.interface.glareTexture.neon",
      "module.interface.glareTexture.chrome",
      "module.interface.glareTexture.rays"
   );
   private final GroupSetting glassSettings = new GroupSetting(
      "module.interface.glassSettings", "module.interface.glassSettings.desc", this.hC::isEnabled, this.glareMode, this.glareTexture, this.glareSpeed
   );
   public final NumberSetting volume = new NumberSetting(
      "module.interface.volume", 0.5F, 0.1F, 1.0F, 0.1F, "module.interface.volume.desc", "%", this::l1111II111lIlIIII1ll1l, null
   );
   private final NumberSetting round = new NumberSetting("module.interface.round", 6.0F, 0.0F, 6.0F, 0.1F, "module.interface.round.desc", "px");
   private final BooleanSetting corners = new BooleanSetting("module.interface.corners", "module.interface.corners.desc", true);
   private final BooleanSetting saturation = new BooleanSetting("module.interface.saturation", "module.interface.saturation.desc", true);
   private final BooleanSetting hideScoreBoard = new BooleanSetting("module.interface.hideScoreBoard", "module.interface.hideScoreBoard.desc", false);
   private final NumberSetting density = new NumberSetting(
      "module.interface.hud.density", 100.0F, 0.0F, 150.0F, 5.0F, "module.interface.hud.density.desc", "%"
   );
   private final NumberSetting blur = new NumberSetting(
      "module.interface.hud.blur", 21.0F, 0.0F, 40.0F, 1.0F, "module.interface.hud.blur.desc", "px"
   );
   private final ModeSetting outline = new ModeSetting(
      "module.interface.hud.outline",
      "module.interface.hud.outline.desc",
      "module.interface.hud.outline.none",
      "module.interface.hud.outline.soft",
      "module.interface.hud.outline.accent",
      "module.interface.hud.outline.custom"
   );
   private final NumberSetting outlineWidth = new NumberSetting(
      "module.interface.hud.outlineWidth", 0.6F, 0.2F, 2.0F, 0.1F, "module.interface.hud.outlineWidth.desc", "px", () -> !this.outline.lI1IlIl1I11II111l11l(0)
   );
   private final ColorSetting outlineColor = new ColorSetting(
      "module.interface.hud.outlineColor",
      "module.interface.hud.outlineColor.desc",
      new Color(255, 255, 255, 90),
      () -> this.outline.lI1IlIl1I11II111l11l(3)
   );
   private final BooleanSetting fade = new BooleanSetting("module.interface.hud.fade", "module.interface.hud.fade.desc", true);
   private final NumberSetting fadeTime = new NumberSetting(
      "module.interface.hud.fadeTime", 220.0F, 60.0F, 800.0F, 20.0F, "module.interface.hud.fadeTime.desc", "ms", this.fade::isEnabled
   );
   private final BooleanSetting hideInScreens = new BooleanSetting("module.interface.hud.hideInScreens", "module.interface.hud.hideInScreens.desc", false);
   private final NumberSetting combatTime = new NumberSetting(
      "module.interface.hud.combatTime", 6.0F, 2.0F, 20.0F, 1.0F, "module.interface.hud.combatTime.desc", "s"
   );
   private final BooleanSetting guides = new BooleanSetting("module.interface.hud.guides", "module.interface.hud.guides.desc", true);
   private final NumberSetting grid = new NumberSetting(
      "module.interface.hud.grid", 0.0F, 0.0F, 16.0F, 1.0F, "module.interface.hud.grid.desc", "px"
   );
   private final NumberSetting margin = new NumberSetting(
      "module.interface.hud.margin", 0.0F, 0.0F, 24.0F, 1.0F, "module.interface.hud.margin.desc", "px"
   );
   private final ButtonSetting editor = new ButtonSetting("module.interface.hud.editor", this::lll11l1ll11I1I11I1III1l1l111);
   private final ButtonSetting showAll = new ButtonSetting("module.interface.hud.showAll", () -> this.Il11lIIlI111Il(true));
   private final ButtonSetting hideAll = new ButtonSetting("module.interface.hud.hideAll", () -> this.Il11lIIlI111Il(false));
   private final ButtonSetting resetLayout = new ButtonSetting("module.interface.hud.resetLayout", this::IllIIIII111I1I1I);
   private long IlII111Il1Il = -4611686018427387904L;
   private final NumberSetting scale = new NumberSetting(
      "module.interface.hudElement.scale", 100.0F, 50.0F, 250.0F, 1.0F, "module.interface.hudElement.scale.desc", "%", () -> true, (var1x, var2) -> {
         for (ll1lIl1II1IIl1l var4 : this.hn) {
            var4.l1lllIl1IIllI1l1l11IlI().IllIIlIlllIIIIl1lIIl(var2);
         }
      }
   );
   private static final int im = 64;
   private static final int __avt = __aetherealVaultGate();

   public List<Setting> IIlIIl1ll1lIl1ll111I() {
      return List.of(this.cosmetics, this.glowSettings, this.glassSettings, this.round, this.corners);
   }

   private void l1lll11l1l(ll1lIl1II1IIl1l var1) {
      this.hn.add(var1);
      this.ho.put(var1.getName(), var1);
   }

   public float l1111IIll11l1l() {
      return GC.getWindow().getScaleFactor();
   }

   public Vector2f II1Il11I11lIlII1I1l11lIlIIl1l(float var1, float var2) {
      float var3 = Float.MAX_VALUE;
      float var4 = Float.MAX_VALUE;
      float var5 = 2.0F;
      Vector2f var6 = new Vector2f(-1.0F, -1.0F);
      float var7 = GC.getWindow().getScaledWidth() / 2.0F;
      float var8 = GC.getWindow().getScaledHeight() / 2.0F;
      boolean var9 = false;
      if (lIlIIlI1IlllI11.CosmeticsConfig(var7, var1) < var5) {
         var6.x = var7;
         var9 = true;
      }

      if (lIlIIlI1IlllI11.CosmeticsConfig(var8, var2) < var5) {
         var6.y = var8;
         var9 = true;
      }

      if (!var9 && this.guides.isEnabled()) {
         for (ll1lIl1II1IIl1l var11 : this.hn) {
            if (!var11.equals(this.hq.IllIllIII1lI11II1Il11lIll1II()) && this.l1IIl11lI(var11)) {
               float var12 = var11.llll1Il11Il1II11Ill1I1l1II();
               float var13 = var11.lIl11lIIIlI1lI1llll();
               float var14 = var12 + var11.llI1I1l1III1III1l1();
               float var15 = var13 + var11.lIl1IlllI1I1l1I1l();
               float var16 = var12 + var11.llI1I1l1III1III1l1() / 2.0F;
               float var17 = var13 + var11.lIl1IlllI1I1l1I1l() / 2.0F;
               float var18 = this.FriendPreferences(var12, var14, var16, var1);
               float var19 = this.FriendPreferences(var13, var15, var17, var2);
               float var20 = lIlIIlI1IlllI11.CosmeticsConfig(var18, var1);
               float var21 = lIlIIlI1IlllI11.CosmeticsConfig(var19, var2);
               if (var20 < var3) {
                  var3 = var20;
                  if (var3 < var5) {
                     var6.x = var18;
                  }
               }

               if (var21 < var4) {
                  var4 = var21;
                  if (var4 < var5) {
                     var6.y = var19;
                  }
               }
            }
         }

         return var6;
      } else {
         return var6;
      }
   }

   public boolean llI1l111l11IIII1llI11llII() {
      return this.ll1111Il1l1l1lII111("HootBar");
   }

   public boolean I11IIlI111Il() {
      return (float)(System.currentTimeMillis() - this.IlII111Il1Il) < this.combatTime.IlIIl1IIl1IlI1IIl1Il1() * 1000.0F;
   }

   public boolean IllIl1Il1l() {
      return this.corners.isEnabled();
   }

   private void lI1llIllll1I1lIIIlI1Il11ll1() {
      if (GC.player != null) {
         boolean var1 = GC.player.hurtTime > 0;
         boolean var2 = GC.player.handSwinging && GC.targetedEntity instanceof LivingEntity;
         if (var1 || var2) {
            this.IlII111Il1Il = System.currentTimeMillis();
         }
      }
   }

   private void I1lIIII1III1lIlIl1l(ll1lIl1II1IIl1l var1) {
      NLMenuScreen var2 = II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI();
      if (var2 != null && var1 != null) {
         if (GC.currentScreen != var2) {
            if (!Menu.iH.isEnabled()) {
               Menu.iH.toggle();
            } else {
               GC.setScreen(var2);
            }
         }

         var2.openHudElementSettings(var1);
      }
   }

   public float III11l11Il1() {
      return this.grid.IlIIl1IIl1IlI1IIl1Il1();
   }

   public List<Setting> Illl1II1l1IlIl1ll11l() {
      return List.of(this.editor, this.showAll, this.hideAll, this.resetLayout);
   }

   public Color I1Ill11l1l() {
      ZenithStyle var1 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();

      return switch (this.outline.getIndex()) {
         case 1 -> var1.getTextTertiary().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(70);
         case 2 -> var1.getPrimaryColor().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(150);
         default -> this.outlineColor.lI11lIl11Il11111llll();
      };
   }

   @Override
   public void load(JsonObject var1) {
      super.load(var1);
      if (var1 != null) {
         if (var1.has("HudLook") && var1.get("HudLook").isJsonObject()) {
            JsonObject var2 = var1.getAsJsonObject("HudLook");

            for (Setting var4 : this.llIlII111lIIIllI1l11lll()) {
               if (var2.has(var4.getKey())) {
                  var4.load(var2);
               }
            }
         }

         if (var1.has("HudElements") && var1.get("HudElements").isJsonObject()) {
            JsonObject var6 = var1.getAsJsonObject("HudElements");

            for (ll1lIl1II1IIl1l var8 : this.hn) {
               String var5 = var8.getName();
               if (var6.has(var5) && var6.get(var5).isJsonObject()) {
                  var8.load(var6.getAsJsonObject(var5));
               }
            }
         }
      }
   }

   public static float IlIll1l111II1I() {
      return hr.round.IlIIl1IIl1IlI1IIl1Il1();
   }

   @Override
   protected boolean isConfigExcluded(Setting var1) {
      return var1 == this.scale || this.llIlII111lIIIllI1l11lll().contains(var1);
   }

   public int III1lllIll() {
      return (int)this.glowRadius.IlIIl1IIl1IlI1IIl1Il1();
   }

   public boolean ll1lII11Il111I1IIll1I() {
      return this.hC.isEnabled();
   }

   @EventTarget
   public void onRenderScreen(RenderScreenEvent var1) {
      if (GC.world != null && GC.interactionManager != null && GC.player != null && !GC.options.hudHidden) {
         boolean var2 = GC.currentScreen instanceof ChatScreen;
         if (!var2) {
            this.hq.cancel();
            this.hs = null;
            this.II1Il1llI1III11l1lII11111l11();
         }

         Animation var3 = var1.II1IlI1l11I1llI11IllI1lI1l();
         HudQueuedContext var4 = HudQueuedContext.of(var3);
         float var5 = GC.getWindow().getScaledWidth();
         float var6 = GC.getWindow().getScaledHeight();
         this.lI1llIllll1I1lIIIlI1Il11ll1();
         net.minecraft.client.util.math.Vector2f var7 = this.I1lIIl1111lIIIl1II();
         var3.pushMatrix();
         IIll1ll1I111lI.II1Il11l111II11IIl(this.hp);

         try {
            for (ll1lIl1II1IIl1l var9 : this.hn) {
               try {
                  if (!this.hq.II1Il11l111II11IIl(var9)) {
                     var9.NetRegionManager(var5, var6);
                  }

                  if (this.l1IIl11lI(var9)) {
                     var9.II1Il11l111II11IIl(var4);
                  }
               } catch (Exception var20) {
                  IlI1I11lIlll1111Il.IllI1l1l1("HUD " + var9.getName(), var20);
               }
            }

            try {
               ArrayList var23 = new ArrayList();

               for (ll1lIl1II1IIl1l var10 : this.hn) {
                  if (this.l1IIl11lI(var10) && var10.llI1I1l1III1III1l1() > 0.0F && var10.lIl1IlllI1I1l1I1l() > 0.0F) {
                     var23.add(var10);
                  }
               }

               this.hq.II1Il11l111II11IIl(var4, var23, var7.x(), var7.y(), var5, var6, var2);
            } catch (Exception var21) {
               IlI1I11lIlll1111Il.IllI1l1l1("HUD editor", var21);

               try {
                  this.hq.cancel();
               } catch (Exception var19) {
               }
            }

            this.hp.flush();
         } finally {
            IIll1ll1I111lI.l1I1IlllIlI(this.hp);
            var3.popMatrix();
         }

         if (var2) {
            float var24 = var7.x();
            float var26 = var7.y();
            if (this.hs != null) {
               float var27 = this.ht - this.hv;
               float var11 = this.hu - this.hw;
               float var12 = var27 * var27 + var11 * var11;
               if (var12 > 1.0F) {
                  float var13 = ((var24 - this.hv) * var27 + (var26 - this.hw) * var11) / var12;
                  float var14 = this.hx * var13;
                  if (Float.isFinite(var14)) {
                     var14 = Math.clamp(
                        var14, this.hs.l1lllIl1IIllI1l1l11IlI().l1I1l1lIIlI1I1lIl11lI1I(), this.hs.l1lllIl1IIllI1l1l11IlI().III11ll1llIlIlI1lllIIl111I1()
                     );
                     this.hs.l1lllIl1IIllI1l1l11IlI().IllIIlIlllIIIIl1lIIl(var14);
                  }
               }
            }

            ll1lIl1II1IIl1l var28 = this.NbtItemFilter(var24, var26);
            if (this.hs == null && (var28 == null || var28.II1IIII11lI11() || !var28.IIIlll111l111(var24, var26))) {
               this.II1Il1llI1III11l1lII11111l11();
            } else {
               this.l1l1III1l1Il111l();
            }
         } else {
            this.II1Il1llI1III11l1lII11111l11();
         }
      }
   }

   public float lI1IIIIIll() {
      return this.fadeTime.IlIIl1IIl1IlI1IIl1Il1();
   }

   public float IIlIllIllIl1() {
      return 0.0F;
   }

   public boolean IIlIlIlI1lIlII1I1l1() {
      if (__avt == 23070) {
         return this.hideScoreBoard.isEnabled();
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean ll1111Il1l1l1lII111(String var1) {
      ll1lIl1II1IIl1l var2 = this.ho.get(var1);
      return var2 != null && var2.isEnabled();
   }

   private List<Setting> llIlII111lIIIllI1l11lll() {
      ArrayList var1 = new ArrayList<>(this.Ill1I1ll1Il1I1l1I1IllIIII());
      var1.remove(this.scale);
      var1.addAll(this.IIIII1lllIlIIlIl1111lll11l11l());
      var1.addAll(this.I1l11II1ll());
      return var1;
   }

   public boolean II11IIIlIIIlI() {
      return this.hD.isEnabled() && this.glowMode.lI1IlIl1I11II111l11l(0);
   }

   public float lI1I1llII11llllllI1IIIIIl() {
      return this.margin.IlIIl1IIl1IlI1IIl1Il1();
   }

   public float IlllI1llllII1II111IlI(float var1) {
      float var2 = this.blur.IlIIl1IIl1IlI1IIl1Il1();
      return var2 <= 0.0F ? 0.0F : var1 * var2 / 21.0F;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (Il11Il111I11lIl1I1I.Qs.size() > 64) {
         Il11Il111I11lIl1I1I.Qs.values().removeIf(var0 -> {
            if (var0.l111IIIlIIl1II1I1lIll()) {
               var0.I11ll1IlI1I1l1l();
               return true;
            } else {
               return false;
            }
         });
      }

      for (ll1lIl1II1IIl1l var3 : this.hn) {
         if (this.l1IIl11lI(var3)) {
            try {
               var3.tick();
            } catch (Throwable var5) {
               System.out.println(var3.getName());
               var5.printStackTrace();
            }
         }
      }
   }

   private void II1Il1llI1III11l1lII11111l11() {
      if (this.hz) {
         GLFW.glfwSetCursor(GC.getWindow().getHandle(), 0L);
         this.hz = false;
      }
   }

   public boolean I1II1I11lI1ll1lIl111ll1lI() {
      return this.ll1111Il1l1l1lII111("ScoreBoard");
   }

   public List<Setting> IIIII1lllIlIIlIl1111lll11l11l() {
      return List.of(this.guides, this.grid, this.margin);
   }

   public boolean IlIIl1llll1ll11llIIl1lIl1I() {
      return this.ll1111Il1l1l1lII111("Potions");
   }

   public boolean I1Ill1l11I1lIIl1lllIlII() {
      return this.saturation.isEnabled();
   }

   private Interface() {
      this.l1lll11l1l(new Il11llII1l1("ItemBinds", 349.0F, 0.0F, 960.0F, 495.5F, -11.5F, 146.0F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.lllll1111I11IIl1));
      this.l1lll11l1l(new l1IIlllI1II11l("Watermark", 0.0F, 0.0F, 960.0F, 495.5F, 10.0F, 10.0F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.IIll1I111IlIIIIIl));
      this.l1lll11l1l(
         new IlI1IlIl1l1llll1IIIIIlll1Il("Potions", 0.0F, 0.0F, 960.0F, 495.5F, 119.15234F, 73.0F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.IIll1I111IlIIIIIl)
      );
      this.l1lll11l1l(new I11l11lllllI11I111Il1("Staffs", 0.0F, 0.0F, 960.0F, 495.5F, 10.0F, 73.0F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.IIll1I111IlIIIIIl));
      lII1l1IlI11Ill1l1 var1 = new lII1l1IlI11Ill1l1(
         "Notifications", 181.80615F, 135.5F, 960.0F, 495.5F, 157.03516F, -72.5F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.II11llII1Il111llIl11
      );
      this.l1lll11l1l(var1);
      II1Il11l111II11IIl.l1I1IlllIlI().CaptchaLogger().II1Il11l111II11IIl(var1);
      this.l1lll11l1l(new lIl11IlII1Ill111llIll("Inventory", 269.0F, 229.0F, 960.0F, 495.5F, -11.5F, -74.0F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.l11I1II1lI1I));
      this.l1lll11l1l(new II1lIIlIII1("Cooldowns", 349.0F, 0.0F, 960.0F, 495.5F, -11.5F, 73.0F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.lllll1111I11IIl1));
      this.l1lll11l1l(new Il11lIII1l1lI("Information", 0.0F, 0.0F, 960.0F, 495.5F, 10.0F, 41.5F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.IIll1I111IlIIIIIl));
      this.l1lll11l1l(new lI1Il1I111IIIlllIIlII("TimerBar", 0.0F, 0.0F, 960.0F, 495.5F, 10.0F, 57.5F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.IIll1I111IlIIIIIl));
      this.l1lll11l1l(new lII1l1lll1("Coordinates", 0.0F, 0.0F, 960.0F, 495.5F, 10.0F, 41.5F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.IIll1I111IlIIIIIl));
      this.l1lll11l1l(new lIl1I1I1l1Il("Keybinds", 349.0F, 0.0F, 960.0F, 495.5F, -122.0F, 73.0F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.lllll1111I11IIl1));
      this.l1lll11l1l(
         new I1111lIlll1lI11IIl("TargetHud", 166.5F, 128.5F, 960.0F, 495.5F, 0.0F, 31.75F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.II11llII1Il111llIl11)
      );
      this.l1lll11l1l(
         new l1Illl11lI1l11I1lI1llII1l11I1("MusicInfo", 342.0F, 257.0F, 960.0F, 495.5F, -11.5F, -16.5F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.l11I1II1lI1I)
      );
      this.l1lll11l1l(new ll1I1lI1l11ll("HootBar", 116.5F, 265.0F, 960.0F, 495.5F, 0.0F, -16.5F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.ll111IllllII));
      this.l1lll11l1l(new ll1ll1l1I1lI("ScoreBoard", 0.0F, 0.0F, 960.0F, 495.5F, -10.0F, 10.0F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.ll1IllI1l1llIlIlIllIII));
      this.l1lll11l1l(new lI111l1l1I1l1("AnimatedTab"));
      this.l1lll11l1l(new IIl11IIII1("ArmorHud", 0.0F, 0.0F, 960.0F, 495.5F, -10.0F, 10.0F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.ll1IllI1l1llIlIlIllIII));
      this.l1lll11l1l(new IIllll1I1I("Totems", 0.0F, 0.0F, 960.0F, 495.5F, 0.0F, -40.0F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.ll111IllllII));
      this.l1lll11l1l(
         new l111llIIl1IlIll1l1I11lI("TargetPotions", 0.0F, 0.0F, 960.0F, 495.5F, 119.15234F, 90.0F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.IIll1I111IlIIIIIl)
      );
      this.l1lll11l1l(new lIllIlIIlIlIl1I("Events", 116.5F, 265.0F, 960.0F, 495.5F, 0.0F, -16.5F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.ll111IllllII));
      this.l1lll11l1l(new I11lIIl1I1("Party", 0.0F, 0.0F, 960.0F, 495.5F, 10.0F, 150.0F, ll1lIl1II1IIl1l.II1Il11l111II11IIl.IIll1I111IlIIIIIl));
   }

   private net.minecraft.client.util.math.Vector2f I1lIIl1111lIIIl1II() {
      return I1lIIII1III1lIlIl1l.ll1l1II1ll1lI1Il(this.l1111IIll11l1l());
   }

   @EventTarget
   public void IllI1l1l1(IllIl11l111Il11IlI1Il var1) {
      if (!(GC.currentScreen instanceof ChatScreen)) {
         this.hq.cancel();
         if (this.hs != null) {
            this.hs = null;
            this.II1Il1llI1III11l1lII11111l11();
         }
      } else {
         net.minecraft.client.util.math.Vector2f var2 = this.I1lIIl1111lIIIl1II();
         double var3 = var2.x();
         double var5 = var2.y();
         if (var1.I1IlllII1ll1() == 0 && var1.l11I1I11I1() == 1) {
            ll1lIl1II1IIl1l var8 = this.NbtItemFilter(var3, var5);
            if (var8 != null) {
               this.hq.cancel();
               this.I1lIIII1III1lIlIl1l(var8);
            }
         } else {
            if (var1.I1IlllII1ll1() == 1 && var1.l11I1I11I1() == 0) {
               ll1lIl1II1IIl1l var7 = this.NbtItemFilter(var3, var5);
               if (var7 != null) {
                  if (var7.II1IIII11lI11()) {
                     var7.l1I1IlllIlI(var1);
                  } else if (var7.IIIlll111l111(var3, var5)) {
                     this.hs = var7;
                     this.ht = (float)var3;
                     this.hu = (float)var5;
                     this.hv = var7.llll1Il11Il1II11Ill1I1l1II() + var7.llI1I1l1III1III1l1() / 2.0F;
                     this.hw = var7.lIl11lIIIlI1lI1llll() + var7.lIl1IlllI1I1l1I1l() / 2.0F;
                     this.hx = var7.l1lllIl1IIllI1l1l11IlI().IlIIl1IIl1IlI1IIl1Il1();
                  } else if (!var7.l1I1IlllIlI(var1)) {
                     this.hq.II1Il11l111II11IIl(var7, (float)var3, (float)var5);
                  }
               }
            } else if (var1.I1IlllII1ll1() == 0) {
               if (this.hs != null) {
                  this.hs = null;
                  this.II1Il1llI1III11l1lII11111l11();
               }

               this.hq.end();
            }
         }
      }
   }

   public boolean IlIl11lll1l1Il() {
      return this.hE.isEnabled();
   }

   public Color l11IIll1l1l1111IllllIlI() {
      return II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getGlareColor().lI11lIl11Il11111llll();
   }

   public void IllIIIII111I1I1I() {
      for (ll1lIl1II1IIl1l var2 : this.hn) {
         var2.lI111l1II111l1I();
      }
   }

   @Override
   public void toggle() {
      if (!this.isEnabledRaw()) {
         super.toggle();
      }
   }

   public float II1l1II11lIII11Il() {
      return this.glareSpeed.IlIIl1IIl1IlI1IIl1Il1();
   }

   public float Il11IIlIIIIllIl() {
      return this.density.IlIIl1IIl1IlI1IIl1Il1() / 100.0F;
   }

   public float lI11l1I1lllIII111IIll1IlIl() {
      return this.outlineWidth.IlIIl1IIl1IlI1IIl1Il1();
   }

   public int l1lllllll1lI1l1lIlIl() {
      int var1 = this.glareMode.getIndex();
      return var1 >= 0 && var1 < hK.length ? hK[var1] : 0;
   }

   public boolean lI11IIlII1l11IIll11lllI() {
      return this.hD.isEnabled();
   }

   private boolean l1IIl11lI(ll1lIl1II1IIl1l var1) {
      return var1.isEnabled();
   }

   public boolean Il11lllIlllllI() {
      return this.ll1111Il1l1l1lII111("AnimatedTab");
   }

   public boolean l1111II111lIlIIII1ll1l() {
      return this.ll1111Il1l1l1lII111("Notifications");
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return List.of(this.cosmetics, this.glowSettings, this.glassSettings, this.round, this.corners, this.saturation, this.hideScoreBoard, this.volume);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean l1111llI1llll1lII1() {
      return this.fade.isEnabled();
   }

   public float FriendPreferences(float var1, float var2, float var3, float var4) {
      float var5 = var1;
      if (lIlIIlI1IlllI11.CosmeticsConfig(var2, var4) < lIlIIlI1IlllI11.CosmeticsConfig(var5, var4)) {
         var5 = var2;
      }

      if (lIlIIlI1IlllI11.CosmeticsConfig(var3, var4) < lIlIIlI1IlllI11.CosmeticsConfig(var5, var4)) {
         var5 = var3;
      }

      return var5;
   }

   public List<ll1lIl1II1IIl1l> ll1IIlII1Ill() {
      return Collections.unmodifiableList(this.hn);
   }

   public int lIIIlIII11I1l() {
      return Math.max(0, this.glareTexture.getIndex());
   }

   public boolean lIIl11l111lIIl1ll(ll1lIl1II1IIl1l var1) {
      return this.hq.II1Il11l111II11IIl(var1) || var1 != null && var1 == this.hs;
   }

   public boolean llIlIl1lIIlIlllI() {
      return !this.outline.lI1IlIl1I11II111l11l(0);
   }

   @Override
   public JsonObject save() {
      JsonObject var1 = super.save();
      JsonObject var2 = new JsonObject();

      for (Setting var4 : this.llIlII111lIIIllI1l11lll()) {
         var4.safe(var2);
      }

      var1.add("HudLook", var2);
      JsonObject var6 = new JsonObject();

      for (ll1lIl1II1IIl1l var5 : this.hn) {
         var6.add(var5.getName(), var5.save());
      }

      var1.add("HudElements", var6);
      return var1;
   }

   private void l1l1III1l1Il111l() {
      if (!this.hz) {
         if (this.hy == 0L) {
            this.hy = GLFW.glfwCreateStandardCursor(221191);
         }

         if (this.hy != 0L) {
            GLFW.glfwSetCursor(GC.getWindow().getHandle(), this.hy);
            this.hz = true;
         }
      }
   }

   @Override
   public void setKeyCode(int var1) {
      super.setKeyCode(-1);
   }

   public boolean lIIl11111IIlI1lI1Il1I11lI1() {
      return this.hB.isEnabled();
   }

   public List<Setting> Ill1I1ll1Il1I1l1I1IllIIII() {
      return List.of(this.density, this.blur, this.outline, this.outlineWidth, this.outlineColor, this.scale);
   }

   public List<Setting> IIlII11ll1lII11l1llllIlllIII() {
      return List.of(this.saturation, this.hideScoreBoard, this.volume);
   }

   public boolean lII1l1I11llIlIlI1I() {
      return false;
   }

   public List<Setting> I1l11II1ll() {
      return List.of(this.fade, this.fadeTime, this.hideInScreens, this.combatTime);
   }

   public void Il11lIIlI111Il(boolean var1) {
      for (ll1lIl1II1IIl1l var3 : this.hn) {
         var3.setEnabled(var1);
      }
   }

   private void lll11l1ll11I1I11I1III1l1l111() {
      GC.setScreen(new ChatScreen("", false));
   }

   public boolean I11Ill1llI1IlI11lI111ll11I1I() {
      return this.hideInScreens.isEnabled();
   }

   @Override
   public boolean isRenderSetting() {
      return false;
   }

   private ll1lIl1II1IIl1l NbtItemFilter(double var1, double var3) {
      for (int var5 = this.hn.size() - 1; var5 >= 0; var5--) {
         ll1lIl1II1IIl1l var6 = this.hn.get(var5);
         if (this.l1IIl11lI(var6) && var6.l1I1IIl111Il1l1l(var1, var3)) {
            return var6;
         }
      }

      return null;
   }
}
