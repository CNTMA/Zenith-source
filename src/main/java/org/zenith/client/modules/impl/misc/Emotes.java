package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import net.minecraft.client.option.Perspective;
import org.zenith.Color;
import org.zenith.I1I1lI1Illl1I1Il;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.NumberSetting;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.KeybindSetting;
import org.zenith.IllIl11l111Il11IlI1Il;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.l1II1IlIlIlIlI11I1;
import org.zenith.BooleanSetting;
import org.zenith.lIII1111lIIII1lll1ll11Il1;
import org.zenith.PlayerTickEvent;
import org.zenith.RenderScreenEvent;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.emote.EmoteFavoriteScreen;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "Emotes", category = ModuleCategory.MISC, description = "module.emotes.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class Emotes extends Module {
   public static final Emotes l1l1IlIIIIIlIll11l = new Emotes();
   private static final int IIIl11ll11 = 8;
   private static final int l11I111II1I1l1I1I = 15;
   private static final float I1IIl1llll1l1IIl1lI11Illl1llI = 54.0F;
   private static final float IIlIIIll11I1IlIII11 = 104.0F;
   private static final float IIl1lII1IIlI1l1I = 2.4F;
   private final KeybindSetting wheelBind = new KeybindSetting("module.emotes.wheelBind", "module.emotes.wheelBind.desc", -1);
   private final BooleanSetting autoF5 = new BooleanSetting("module.emotes.autoF5", "module.emotes.autoF5.desc", false);
   private final NumberSetting autoF5Duration = new NumberSetting(
      "module.emotes.autoF5Duration", 5.0F, 1.0F, 30.0F, 0.5F, "module.emotes.autoF5Duration.desc", "s"
   );
   private final String[] llIlII1I = new String[120];
   private boolean IlIllIll1lIlIlI1IlII11;
   private boolean lI111lIlII1II1lI1I11l;
   private boolean lIIII1l1llIl;
   private long Il11I1lI11l11llIIII1Il11ll;
   private int II11lIl1llI;
   private int hovered = -1;
   private final Animation lIIlI111ll1 = new Animation(280L, 0.0F, Ill111IlI11l.I1llIIIll1Il1l1lIlII1lIIl);
   private final Animation[] I1I1IIIl11I1III11II1IIII11I1l = new Animation[8];
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (this.lIIII1l1llIl && (!this.autoF5.isEnabled() || System.nanoTime() >= this.Il11I1lI11l11llIIII1Il11ll)) {
         this.I1IIl1llIllIIIlll1();
      }
   }

   private void l111IIlII1II11Ill1ll1IlII(int var1) {
   }

   private int ll11l1I1l1II(int var1) {
      return this.II11lIl1llI * 8 + var1;
   }

   private I1I1lI1Illl1I1Il I1llIIIll1Il1l1lIlII1lIIl(int var1) {
      if (var1 >= 0 && var1 < 8) {
         String var2 = this.llIlII1I[this.ll11l1I1l1II(var1)];
         return var2 == null ? null : lIII1111lIIII1lll1ll11Il1.llllII11l1111IlI1l(var2).orElse(null);
      } else {
         return null;
      }
   }

   private void PlayerTickEvent(int var1) {
      this.I1Il11I1111I1I1ll111IIIlIll();
      GC.setScreen(new EmoteFavoriteScreen(this, var1));
   }

   private void II1Il11l111II11IIl(org.zenith.utility.render.display.base.Animation var1, Emotes.II1Il11l111II11IIl var2, float var3) {
      float var4 = Gy.lIll1Il1lll111l11l1I1llllI().getBlurPower();
      if (!(var4 <= 0.0F)) {
         float var5 = var2.IlIl11Il1111IlllIIIl1Il + 7.0F;
         IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
            l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
            var2.llllII11II1llIlll - var5,
            var2.lI11lll1llll11l11I1l11 - var5,
            var5 * 2.0F,
            var5 * 2.0F,
            var4,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var5),
            Color.Sa.I1lllIIlIlll(var3 * 0.92F),
            true,
            false
         );
      }
   }

   @EventTarget(4)
   public void onRenderScreen(RenderScreenEvent var1) {
      if (GC.player != null && GC.world != null && GC.currentScreen == null) {
         if (this.IlIllIll1lIlIlI1IlII11) {
            this.lllI1IIllI1II1(true);
            Emotes.II1Il11l111II11IIl var2 = this.I1I1I1llIlIlII1IIlIIl1111I();
            this.hovered = this.II1Il11l111II11IIl(var1.II1IlI1l11I1llI11IllI1lI1l().getMouseX(), var1.II1IlI1l11I1llI11IllI1lI1l().getMouseY(), var2);
            this.II1Il11l111II11IIl(var1.II1IlI1l11I1llI11IllI1lI1l(), var2);
         }
      } else {
         if (this.IlIllIll1lIlIlI1IlII11) {
            this.I1Il11IlI(false);
         }
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.I1Il11IlI(false);
         this.I1IIl1llIllIIIlll1();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private void Animation(int var1, boolean var2) {
      if (var1 != 0) {
         int var3 = this.II11lIl1llI + Integer.signum(var1);
         this.II11lIl1llI = var2 ? Math.floorMod(var3, 15) : Math.clamp(var3, 0, 14);
         this.hovered = -1;
      }
   }

   public void PlayerTickEndEvent(int var1) {
      if (var1 >= 0 && var1 < this.llIlII1I.length) {
         this.llIlII1I[var1] = null;
      }
   }

   private static float I1IIlll1lIlI11lll11l11lI1l(int var0) {
      return (float)((-Math.PI / 2) + (Math.PI * 2) * ((var0 + 0.5) / 8.0));
   }

   private float IIl11ll11IIIllI1I11111l1I() {
      return (float)(GC.mouse.getX() * GC.getWindow().getScaledWidth() / GC.getWindow().getWidth());
   }

   @EventTarget
   public void IllI1l1l1(IllIl11l111Il11IlI1Il var1) {
      if (this.IlIllIll1lIlIlI1IlII11 && var1.I1IlllII1ll1() == 1) {
         if (var1.l11I1I11I1() == 0 || var1.l11I1I11I1() == 1) {
            var1.setCancelled(true);
            int var2 = this.II1Il11l111II11IIl(this.IIl11ll11IIIllI1I11111l1I(), this.Il1II1lI(), this.I1I1I1llIlIlII1IIlIIl1111I());
            if (var2 != -1) {
               this.hovered = var2;
               int var5 = this.ll11l1I1l1II(var2);
               I1I1lI1Illl1I1Il var4 = this.I1llIIIll1Il1l1lIlII1lIIl(var2);
               if (var4 == null) {
                  this.PlayerTickEvent(var5);
               } else if (var1.l11I1I11I1() == 1) {
                  this.PlayerTickEndEvent(var5);
               } else {
                  this.l1I1IlllIlI(var4);
                  this.I1Il11IlI(false);
               }
            } else {
               int var3 = this.l1I1IlllIlI(this.IIl11ll11IIIllI1I11111l1I(), this.Il1II1lI(), this.I1I1I1llIlIlII1IIlIIl1111I());
               if (var3 != 0 && var1.l11I1I11I1() == 0) {
                  this.Animation(var3, true);
               } else if (var1.l11I1I11I1() == 1 && GC.player != null) {
                  lIII1111lIIII1lll1ll11Il1.I1l11IIlIIIll1l1lI1II(GC.player.getUuid());
               }
            }
         }
      }
   }

   private void l1lll11l1l(org.zenith.utility.render.display.base.Animation var1, Emotes.II1Il11l111II11IIl var2, ZenithStyle var3, float var4) {
      I1I1lI1Illl1I1Il var5 = this.I1llIIIll1Il1l1lIlII1lIIl(this.hovered);
      String var6 = this.hovered == -1 ? "Колесо эмоций" : (var5 == null ? "Пустой слот" : var5.l1111IlIlIII1ll1I());
      String var7 = this.hovered == -1
         ? "Колесо мыши — сменить страницу"
         : (var5 == null ? "ЛКМ — выбрать эмоцию" : "Отпустите бинт — воспроизвести  •  ПКМ — удалить");
      Font var8 = Fonts.NEW_SEMIBOLD.getFont(7.5F);
      Font var9 = Fonts.NEW_MEDIUM.getFont(5.5F);
      float var10 = Math.max(var8.width(var6), var9.width(var7)) + 20.0F;
      float var11 = var2.llllII11II1llIlll - var10 / 2.0F;
      float var12 = var2.lI11lll1llll11l11I1l11 - var2.IlIl11Il1111IlllIIIl1Il - 38.0F;
      Color var13 = var3.getLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var4 * 0.92F);
      float var14 = Gy.lIll1Il1lll111l11l1I1llllI().getBlurPower();
      if (var14 > 0.0F) {
         IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
            l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
            var11,
            var12,
            var10,
            27.0F,
            var14,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(7.0F),
            Color.Sa.I1lllIIlIlll(var4),
            true,
            false
         );
      }

      var1.drawRoundedRect(var11, var12, var10, 27.0F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(7.0F), var13);
      var1.drawText(var8, var6, var2.llllII11II1llIlll - var8.width(var6) / 2.0F, var12 + 5.0F, var3.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var4));
      var1.drawText(
         var9, var7, var2.llllII11II1llIlll - var9.width(var7) / 2.0F, var12 + 16.0F, var3.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var4)
      );
   }

   public void MojangApi(int var1, String var2) {
      if (var1 >= 0 && var1 < this.llIlII1I.length && !lIII1111lIIII1lll1ll11Il1.lIl1111Il1I1lIl1IIIIl1IlIIII().stream().noneMatch(var2::equals)) {
         for (int var3 = 0; var3 < this.llIlII1I.length; var3++) {
            if (var2.equals(this.llIlII1I[var3])) {
               this.llIlII1I[var3] = null;
            }
         }

         this.llIlII1I[var1] = var2;
      }
   }

   @Override
   public JsonObject save() {
      JsonObject var1 = super.save();
      JsonArray var2 = new JsonArray();

      for (String var6 : this.llIlII1I) {
         var2.add((JsonElement)(var6 == null ? JsonNull.INSTANCE : new JsonPrimitive(var6)));
      }

      var1.add("FavoriteEmotes", var2);
      return var1;
   }

   private void I1Il11IlI(boolean var1) {
      if (var1 && this.IlIllIll1lIlIlI1IlII11) {
         I1I1lI1Illl1I1Il var2 = this.I1llIIIll1Il1l1lIlII1lIIl(this.hovered);
         if (var2 != null) {
            this.l1I1IlllIlI(var2);
         }
      }

      this.IlIllIll1lIlIlI1IlII11 = false;
      this.hovered = -1;
      this.lllI1IIllI1II1(false);
   }

   private void l1I1IlllIlI(org.zenith.utility.render.display.base.Animation var1, Emotes.II1Il11l111II11IIl var2, ZenithStyle var3, float var4) {
      float var5 = (var2.lI1lIlIlI1IlI1l1llIIl11 + var2.IlIl11Il1111IlllIIIl1Il) / 2.0F;

      for (int var6 = 0; var6 < 8; var6++) {
         I1I1lI1Illl1I1Il var7 = this.I1llIIIll1Il1l1lIlII1lIIl(var6);
         float var8 = this.I1I1IIIl11I1III11II1IIII11I1l[var6].I1IlII1l1l1lll();
         float var9 = I1IIlll1lIlI11lll11l11lI1l(var6);
         float var10 = var5 + var8 * 4.0F;
         float var11 = var2.llllII11II1llIlll + (float)Math.cos(var9) * var10;
         float var12 = var2.lI11lll1llll11l11I1l11 + (float)Math.sin(var9) * var10;
         float var13 = 36.0F + var8 * 4.0F;
         Color var14 = var3.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var4 * (0.72F + var8 * 0.22F));
         var1.drawRoundedRect(
            var11 - var13 / 2.0F,
            var12 - var13 / 2.0F,
            var13,
            var13,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(9.0F + var8 * 2.0F),
            var14
         );
         if (var7 != null) {
            float var15 = 31.0F + var8 * 4.0F;
            var1.drawTexture(
               var7.I111lIlIl1111I1IIIIII11I(), var11 - var15 / 2.0F, var12 - var15 / 2.0F, var15, var15, Color.Sa.I1lllIIlIlll(var4)
            );
         } else {
            float var17 = 5.0F + var8 * 1.5F;
            Color var16 = var3.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var4 * (0.62F + var8 * 0.38F));
            var1.drawRoundedRect(
               var11 - var17, var12 - 0.75F, var17 * 2.0F, 1.5F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.75F), var16
            );
            var1.drawRoundedRect(
               var11 - 0.75F, var12 - var17, 1.5F, var17 * 2.0F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.75F), var16
            );
         }
      }
   }

   private float Il1II1lI() {
      return (float)(GC.mouse.getY() * GC.getWindow().getScaledHeight() / GC.getWindow().getHeight());
   }

   private void I1IIl1llIllIIIlll1() {
      if (this.lIIII1l1llIl) {
         GC.options.setPerspective(Perspective.FIRST_PERSON);
         this.lIIII1l1llIl = false;
         this.Il11I1lI11l11llIIII1Il11ll = 0L;
      }
   }

   private int l1I1IlllIlI(float var1, float var2, Emotes.II1Il11l111II11IIl var3) {
      if (var2 < var3.lI11lll1llll11l11I1l11 - 11.0F || var2 > var3.lI11lll1llll11l11I1l11 + 11.0F) {
         return 0;
      } else if (var1 >= var3.llllII11II1llIlll - 33.0F && var1 <= var3.llllII11II1llIlll - 15.0F) {
         return -1;
      } else {
         return var1 >= var3.llllII11II1llIlll + 15.0F && var1 <= var3.llllII11II1llIlll + 33.0F ? 1 : 0;
      }
   }

   private void lllI1IIllI1II1(boolean var1) {
      if (GC.mouse != null) {
         if (var1 && !this.lI111lIlII1II1lI1I11l) {
            GC.mouse.unlockCursor();
            this.lI111lIlII1II1lI1I11l = true;
         } else if (!var1 && this.lI111lIlII1II1lI1I11l) {
            if (GC.currentScreen == null) {
               GC.mouse.lockCursor();
            }

            this.lI111lIlII1II1lI1I11l = false;
         }
      }
   }

   private void l111IIlII1II11Ill1ll1IlII() {
      if (GC.player != null && GC.world != null && GC.currentScreen == null && !lIII1111lIIII1lll1ll11Il1.ll1I11ll1l11l11IlI1l1I().isEmpty()) {
         this.IlIllIll1lIlIlI1IlII11 = true;
         this.hovered = -1;

         for (Animation var4 : this.I1I1IIIl11I1III11II1IIII11I1l) {
            var4.l1I1IlllIlI(0.0F);
         }

         this.lIIlI111ll1.l1I1IlllIlI(0.0F);
         this.lIIlI111ll1.II1Il11l111II11IIl(1.0F);
         this.lllI1IIllI1II1(true);
      }
   }

   private void I1Il11I1111I1I1ll111IIIlIll() {
      this.I1Il11IlI(false);
   }

   public String l1I1lII1llI1Il1I11lII1lll(int var1) {
      return var1 >= 0 && var1 < this.llIlII1I.length ? this.llIlII1I[var1] : null;
   }

   private Emotes() {
      this.autoF5Duration.setVisible(this.autoF5::isEnabled);

      for (int var1 = 0; var1 < this.I1I1IIIl11I1III11II1IIII11I1l.length; var1++) {
         this.I1I1IIIl11I1III11II1IIII11I1l[var1] = new Animation(160L, 0.0F, Ill111IlI11l.I1II11IlIl1Il1II);
      }
   }

   @EventTarget
   public void l1I1IlllIlI(l1II1IlIlIlIlI11I1 var1) {
      if (this.IlIllIll1lIlIlI1IlII11 && var1.ll1llIll1l1lllI1I1llI1II() != 0.0) {
         this.Animation(var1.ll1llIll1l1lllI1I1llI1II() < 0.0 ? 1 : -1, false);
         var1.setCancelled(true);
      }
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (var1.lI1IlIl1I11II111l11l(this.wheelBind.getKeyCode()) && this.wheelBind.getKeyCode() != -1) {
         if (var1.I1IlllII1ll1() == 1) {
            this.l111IIlII1II11Ill1ll1IlII();
         } else if (var1.I1IlllII1ll1() == 0) {
            this.I1Il11IlI(true);
         }
      }
   }

   private void II1Il11l111II11IIl(org.zenith.utility.render.display.base.Animation var1, Emotes.II1Il11l111II11IIl var2) {
      ZenithStyle var3 = Gy.MojangApi().getCurrentStyle();
      if (var3 != null) {
         float var4 = Math.clamp(this.lIIlI111ll1.II1Il11l111II11IIl(1.0F), 0.0F, 1.0F);
         float var5 = 0.82F + 0.18F * var4;
         var1.getMatrices().pushMatrix();
         var1.getMatrices().translate(var2.llllII11II1llIlll, var2.lI11lll1llll11l11I1l11);
         var1.getMatrices().scale(var5, var5);
         var1.getMatrices().translate(-var2.llllII11II1llIlll, -var2.lI11lll1llll11l11I1l11);
         this.II1Il11l111II11IIl(var1, var2, var4);
         this.II1Il11l111II11IIl(var1, var2, var3, var4);
         this.l1I1IlllIlI(var1, var2, var3, var4);
         this.IllI1l1l1(var1, var2, var3, var4);
         var1.getMatrices().popMatrix();
         this.l1lll11l1l(var1, var2, var3, var4);
      }
   }

   private Emotes.II1Il11l111II11IIl I1I1I1llIlIlII1IIlIIl1111I() {
      float var1 = Math.min(GC.getWindow().getScaledWidth(), GC.getWindow().getScaledHeight());
      float var2 = Math.min(1.0F, var1 / 270.0F);
      float var3 = GC.getWindow().getScaledWidth() / 2.0F;
      float var4 = GC.getWindow().getScaledHeight() / 2.0F;
      return new Emotes.II1Il11l111II11IIl(var3, var4, 54.0F * var2, 104.0F * var2);
   }

   private void II1Il11l111II11IIl(
      org.zenith.utility.render.display.base.Animation var1, Emotes.II1Il11l111II11IIl var2, ZenithStyle var3, float var4
   ) {
      float var5 = 45.0F;
      float var6 = var5 - 2.4F;
      Color var7 = var3.getSurfaceDisableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var4);
      Color var8 = var3.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var4 * 0.92F);
      Color var9 = var3.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var4);

      for (int var10 = 0; var10 < 8; var10++) {
         float var11 = this.I1I1IIIl11I1III11II1IIII11I1l[var10].II1Il11l111II11IIl(this.hovered == var10 ? 1.0F : 0.0F);
         float var12 = var2.IlIl11Il1111IlllIIIl1Il + var11 * 6.0F;
         Color var13 = var7.IllI1l1l1(var3.getSurfaceEnableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var4), var11);
         Color var14 = var8.IllI1l1l1(var9.IIIIlIllI1111I1lIl(0.48F), var11 * 0.86F);
         var1.getMatrices().pushMatrix();
         var1.getMatrices().translate(var2.llllII11II1llIlll, var2.lI11lll1llll11l11I1l11);
         var1.getMatrices().rotate((float)Math.toRadians(var10 * var5 + 1.2F));
         var1.getMatrices().translate(-var2.llllII11II1llIlll, -var2.lI11lll1llll11l11I1l11);
         IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(
            l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
            var2.llllII11II1llIlll - var12,
            var2.lI11lll1llll11l11I1l11 - var12,
            var12 * 2.0F,
            var12 * 2.0F,
            var12 - var2.lI1lIlIlI1IlI1l1llIIl11,
            var6,
            0.0F,
            var13,
            var14,
            var14,
            var13
         );
         if (var11 > 0.01F) {
            IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
               l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
               var2.llllII11II1llIlll - var12,
               var2.lI11lll1llll11l11I1l11 - var12,
               var12 * 2.0F,
               var12 * 2.0F,
               1.35F + var11,
               var6,
               0.0F,
               var9.I1lllIIlIlll(var11 * 0.8F)
            );
         }

         var1.getMatrices().popMatrix();
      }
   }

   @Override
   public void load(JsonObject var1) {
      super.load(var1);
      if (var1 != null && var1.has("FavoriteEmotes") && var1.get("FavoriteEmotes").isJsonArray()) {
         JsonArray var2 = var1.getAsJsonArray("FavoriteEmotes");
         Arrays.fill(this.llIlII1I, null);

         for (int var3 = 0; var3 < var2.size() && var3 < this.llIlII1I.length; var3++) {
            JsonElement var4 = var2.get(var3);
            if (var4.isJsonPrimitive() && var4.getAsJsonPrimitive().isString()) {
               String var5 = var4.getAsString();
               if (lIII1111lIIII1lll1ll11Il1.IllIl1Illl1Il(var5)) {
                  this.llIlII1I[var3] = var5;
               }
            }
         }
      }
   }

   private int II1Il11l111II11IIl(float var1, float var2, Emotes.II1Il11l111II11IIl var3) {
      float var4 = var1 - var3.llllII11II1llIlll;
      float var5 = var2 - var3.lI11lll1llll11l11I1l11;
      double var6 = Math.sqrt(var4 * var4 + var5 * var5);
      if (!(var6 < var3.lI1lIlIlI1IlI1l1llIIl11) && !(var6 > var3.IlIl11Il1111IlllIIIl1Il + 7.0F)) {
         double var8 = Math.atan2(var5, var4) + (Math.PI / 2);
         if (var8 < 0.0) {
            var8 += Math.PI * 2;
         }

         return (int)Math.floor(var8 / (Math.PI * 2) * 8.0);
      } else {
         return -1;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void IllI1l1l1(org.zenith.utility.render.display.base.Animation var1, Emotes.II1Il11l111II11IIl var2, ZenithStyle var3, float var4) {
      float var5 = 36.0F;
      Color var6 = var3.getLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var4 * 0.97F);
      Color var7 = var3.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var4);
      Color var8 = var3.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var4);
      var1.drawRoundedRect(
         var2.llllII11II1llIlll - var5,
         var2.lI11lll1llll11l11I1l11 - var5,
         var5 * 2.0F,
         var5 * 2.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var5),
         var6
      );
      Font var9 = Fonts.NEW_SEMIBOLD.getFont(9.0F);
      String var10 = Integer.toString(this.II11lIl1llI + 1);
      var1.drawText(var9, var10, var2.llllII11II1llIlll - var9.width(var10) / 2.0F, var2.lI11lll1llll11l11I1l11 - var9.height() / 2.0F - 3.0F, var7);
      Font var11 = Fonts.NEW_MEDIUM.getFont(4.8F);
      String var12 = "СТРАНИЦА";
      var1.drawText(var11, var12, var2.llllII11II1llIlll - var11.width(var12) / 2.0F, var2.lI11lll1llll11l11I1l11 + 9.0F, var8);
      Font var13 = Fonts.NEW_SEMIBOLD.getFont(7.0F);
      Color var14 = this.II11lIl1llI > 0 ? var7 : var8.I1lllIIlIlll(0.45F);
      Color var15 = this.II11lIl1llI < 14 ? var7 : var8.I1lllIIlIlll(0.45F);
      var1.drawText(var13, "‹", var2.llllII11II1llIlll - 24.0F - var13.width("‹") / 2.0F, var2.lI11lll1llll11l11I1l11 - var13.height() / 2.0F, var14);
      var1.drawText(var13, "›", var2.llllII11II1llIlll + 24.0F - var13.width("›") / 2.0F, var2.lI11lll1llll11l11I1l11 - var13.height() / 2.0F, var15);
   }

   private void l1I1IlllIlI(I1I1lI1Illl1I1Il var1) {
      lIII1111lIIII1lll1ll11Il1.I1lllIIlIlll(var1.RotationManager());
      if (this.autoF5.isEnabled() && GC.options.getPerspective().isFirstPerson()) {
         this.lIIII1l1llIl = true;
         GC.options.setPerspective(Perspective.THIRD_PERSON_BACK);
         this.Il11I1lI11l11llIIII1Il11ll = System.nanoTime() + (long)(this.autoF5Duration.IlIIl1IIl1IlI1IIl1Il1() * 1.0E9F);
      }
   }

   public static final class II1Il11l111II11IIl {
      private final float llllII11II1llIlll;
      private final float lI11lll1llll11l11I1l11;
      private final float lI1lIlIlI1IlI1l1llIIl11;
      private final float IlIl11Il1111IlllIIIl1Il;
      private static final int __avt = 23070;

      private II1Il11l111II11IIl(float var1, float var2, float var3, float var4) {
         this.llllII11II1llIlll = var1;
         this.lI11lll1llll11l11I1l11 = var2;
         this.lI1lIlIlI1IlI1l1llIIl11 = var3;
         this.IlIl11Il1111IlllIIIl1Il = var4;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float l1lI1lIlI111llIIllIl1lIIl1() {
         return this.lI1lIlIlI1IlI1l1llIIl11;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.llllII11II1llIlll, this.lI11lll1llll11l11I1l11, this.lI1lIlIlI1IlI1l1llIIl11, this.IlIl11Il1111IlllIIIl1Il);
      }

      public float Il1l11l1111() {
         return this.IlIl11Il1111IlllIIIl1Il;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "centerX=" + this.llllII11II1llIlll + ", " + "centerY=" + this.lI11lll1llll11l11I1l11 + ", " + "innerRadius=" + this.lI1lIlIlI1IlI1l1llIIl11 + ", " + "outerRadius=" + this.IlIl11Il1111IlllIIIl1Il + "]";
      }

      public float centerY() {
         return this.lI11lll1llll11l11I1l11;
      }

      public float centerX() {
         return this.llllII11II1llIlll;
      }

      public void toString(float var1, float var2, float var3, float var4) {
      }
   }
}
