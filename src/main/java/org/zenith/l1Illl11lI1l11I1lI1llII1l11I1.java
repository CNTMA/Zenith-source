package org.zenith;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.screens.media.MediaGlyphs;
import org.zenith.client.screens.media.NowPlayingScreen;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class l1Illl11lI1l11I1lI1llII1l11I1 extends ll1lIl1II1IIl1l {
   private static l1Illl11lI1l11I1lI1llII1l11I1 llIlllllIII1ll1;
   private static final float I1IllI1IIlll = 122.0F;
   private static final float ll1l11IIIlIll11lIl1I1I1l1I1 = 250.0F;
   private static final float I1IIIIlIlII = 4.0F;
   private static final float lIll11IIIlII11lI1I1l1lIl1II = 17.0F;
   private static final float I111IlIll1I1llII1l11 = 25.0F;
   private static final float lI11lII11l11I = 22.0F;
   private static final float I1I1I1Illl1lI1lll = 15.0F;
   private static final float Il1Ill1llll = 8.0F;
   private static final long IlI1lllI1II1lIllI = 520L;
   private static final float I1lI111ll1I1lIlIIIl1IIll1 = 10.0F;
   private static final float Il1I11lI1l11IIl1Il1IllI1Il = 300.0F;
   private static final float llIII1IIl11l1lIII11lIlll1I = 200.0F;
   private static final float Il1IIll1l1llI11l1IIII1I1 = 0.6F;
   private final BooleanSetting colors = new BooleanSetting("module.interface.music.colors", "module.interface.music.colors.desc", true);
   private final BooleanSetting equalizer = new BooleanSetting("module.interface.music.equalizer", "module.interface.music.equalizer.desc", true);
   private final BooleanSetting vinyl = new BooleanSetting("module.interface.music.vinyl", "module.interface.music.vinyl.desc", true);
   private final BooleanSetting lyrics = new BooleanSetting("module.interface.music.lyrics", "module.interface.music.lyrics.desc", true);
   private final BooleanSetting duck = new BooleanSetting("module.interface.music.duck", "module.interface.music.duck.desc", true);
   private final NumberSetting duckLevel = new NumberSetting(
      "module.interface.music.duckLevel", 30.0F, 0.0F, 90.0F, 5.0F, "module.interface.music.duckLevel.desc", "%", this.duck::isEnabled, null
   );
   private final NumberSetting lyricsOffset = new NumberSetting(
      "module.interface.music.lyricsOffset", 0.0F, -3.0F, 3.0F, 0.1F, "module.interface.music.lyricsOffset.desc", "s", this.lyrics::isEnabled, null
   );
   private final KeybindSetting openKey = new KeybindSetting("module.interface.music.openKey", "module.interface.music.openKey.desc");
   private final Animation l1l1lIlI11I1Ill111lI1Ill = new Animation(420L, 0.0F, Ill111IlI11l.l1IlI1lll);
   private final Animation IIIll1111lIIIII = new Animation(240L, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
   private final Animation I1lllI111I = new Animation(160L, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
   private final float[] IIII11IIlIl1III1Ill11IIIll = new float[3];
   private long lastFrame;
   private long lastPoll;
   private float lIII11II11lIll1ll111Ill1I1I = 122.0F;
   private float I1l1IIlllI1IlIl1IllI1I;
   private float l1I1ll1IlII1l1I;
   private final l1Illl11lI1l11I1lI1llII1l11I1.II1Il11l111II11IIl I1III11l1IlIlI = new l1Illl11lI1l11I1lI1llII1l11I1.II1Il11l111II11IIl();
   private final l1Illl11lI1l11I1lI1llII1l11I1.II1Il11l111II11IIl l1lll1IlIlI1111IIIIII1I = new l1Illl11lI1l11I1lI1llII1l11I1.II1Il11l111II11IIl();
   private boolean II1l1IIl11II11Il;
   private float seekPreview;
   private boolean lI1II1I111IlIlllIII1lIlIl;
   private org.zenith.utility.render.display.base.MojangApi ll1111lIIllI1l1lIl1l1;
   private org.zenith.utility.render.display.base.MojangApi I11IIllIl1Il1I;
   private boolean IlII1l1l1lll1111;
   private org.zenith.utility.render.display.base.MojangApi lIIl11lI1lIlIIlIllll1l;
   private org.zenith.utility.render.display.base.MojangApi I111Il1lI1l1IIIlI1IIIl;
   private org.zenith.utility.render.display.base.MojangApi l1II1lIIIl1Ill11111l11l1l1I;
   private org.zenith.utility.render.display.base.MojangApi playBounds;
   private org.zenith.utility.render.display.base.MojangApi Il1IIll1Ill1ll1lll1lI1;
   private org.zenith.utility.render.display.base.MojangApi llIlIIllIII1l11I1ll1lIl;
   private static final int __avt = 23070;

   private void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, long var4, Color var6, Color var7) {
      float var8 = Math.min(1.0F, (float)(1400L - (var4 - Il1ll1Il1I1IlII1.l1Il1lIl1Il1IlI1l1IIIIl1l1().IIll1I111())) / 250.0F);
      float var9 = Il1ll1Il1I1IlII1.l1Il1lIl1Il1IlI1l1IIIIl1l1().ll1lIIIIIl1();
      float var10 = 11.0F;
      Font var11 = Fonts.NEW_SEMIBOLD.getFont(4.5F);
      String var12 = String.valueOf(Math.round(var9 * 100.0F));
      var1.drawText(var11, var12, var2 + (var10 - var11.width(var12)) / 2.0F, var3, var6.I1lllIIlIlll(var8));
      float var13 = var3 + 8.0F;
      var1.drawRoundedRect(
         var2,
         var13,
         var10,
         1.6F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.8F),
         Color.Sa.CosmeticsCatalog(0.18F * var8)
      );
      var1.drawRoundedRect(
         var2,
         var13,
         Math.max(1.6F, var10 * var9),
         1.6F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.8F),
         var7.IllI1l1l1(Color.Sa, 0.2F).CosmeticsCatalog(var8)
      );
   }

   private void II1Il11l111II11IIl(
      CustomDrawContext var1, Font var2, String var3, float var4, float var5, float var6, Color var7, boolean var8
   ) {
      float var9 = var2.width(var3);
      if (var9 <= var6) {
         var1.drawText(var2, var3, var4, var5, var7);
      } else if (var8) {
         float var10 = 18.0F;
         float var11 = var9 + var10;
         long var12 = (long)(var11 / 22.0F * 1000.0F);
         long var14 = 900L;
         long var16 = System.currentTimeMillis() % (var12 + var14);
         float var18 = var16 < var14 ? 0.0F : (float)(var16 - var14) / (float)var12 * var11;
         var1.drawText(var2, var3, var4 - var18, var5, var7);
         var1.drawText(var2, var3, var4 - var18 + var11, var5, var7);
      } else {
         var1.drawText(var2, MediaGlyphs.ellipsize(var2, var3, var6), var4, var5, var7);
      }
   }

   private static float backOut(float var0) {
      float var1 = 1.9F;
      float var2 = var1 + 1.0F;
      float var3 = var0 - 1.0F;
      return 1.0F + var2 * var3 * var3 * var3 + var1 * var3 * var3;
   }

   private org.zenith.utility.render.display.base.MojangApi I1I1lI111lII1(float var1, float var2, float var3) {
      return new org.zenith.utility.render.display.base.MojangApi(var1 - var3 / 2.0F, var2 - var3 / 2.0F, var3, var3);
   }

   private boolean II1Il11l111II11IIl(org.zenith.utility.render.display.base.MojangApi var1, float var2, float var3) {
      return var1 != null && var1.contains(var2, var3);
   }

   private void II1Il11l111II11IIl(
      CustomDrawContext var1, Font var2, String var3, float var4, float var5, Color var6, float var7, boolean var8
   ) {
      float var9 = var4;

      for (int var10 = 0; var10 < var3.length(); var10++) {
         String var11 = String.valueOf(var3.charAt(var10));
         float var12 = var2.width(var11);
         if (!var11.isBlank()) {
            if (var8) {
               float var13 = clamp01((var7 - var10 * 10.0F) / 300.0F);
               if (var13 > 0.0F) {
                  float var14 = backOut(var13);
                  float var15 = 1.0F - (1.0F - var13) * (1.0F - var13);
                  var1.drawText(var2, var11, var9 - (1.0F - var13) * 1.5F, var5 + (1.0F - var14) * 6.0F, var6.I1lllIIlIlll(var15));
               }
            } else {
               float var16 = clamp01((var7 - var10 * 10.0F * 0.5F) / 200.0F);
               if (var16 < 1.0F) {
                  float var17 = var16 * var16;
                  var1.drawText(var2, var11, var9 + var17 * 1.0F, var5 - var17 * 5.0F, var6.I1lllIIlIlll(1.0F - var16));
               }
            }
         }

         var9 += var12;
      }
   }

   private static float clamp01(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }

   private void II1Il11l111II11IIl(
      CustomDrawContext var1,
      float var2,
      float var3,
      double var4,
      double var6,
      Color var8,
      Color var9,
      ZenithStyle var10,
      boolean var11,
      boolean var12
   ) {
      float var13 = var6 > 0.0 ? (float)Math.max(0.0, Math.min(1.0, var4 / var6)) : 0.0F;
      if (this.II1l1IIl11II11Il) {
         var13 = this.seekPreview;
      }

      if (var12) {
         var1.drawRoundedRect(
            var2,
            var3,
            15.0F,
            15.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(7.5F),
            Color.Sa.CosmeticsCatalog(0.08F)
         );
      }

      var1.drawArcBorder(var2, var3, 15.0F, 15.0F, 1.1F, 360.0F, 0.5F, var10.getFieldBorder().lI11lIl11Il11111llll());
      if (var13 > 0.001F) {
         var1.drawArcBorder(var2, var3, 15.0F, 15.0F, 1.1F, 360.0F * var13, 0.5F, var8.IllI1l1l1(Color.Sa, 0.15F));
      }

      MediaGlyphs.playPause(var1, var2 + 7.5F, var3 + 7.5F, 5.6F, var11, var12 ? var9 : var9.I1lllIIlIlll(0.85F));
   }

   private boolean I11ll1111lIl11I(long var1) {
      return Il1ll1Il1I1IlII1.l1Il1lIl1Il1IlI1l1IIIIl1l1().lI11IIIl111lI1IIII1lIIII()
         && var1 - Il1ll1Il1I1IlII1.l1Il1lIl1Il1IlI1l1IIIIl1l1().IIll1I111() < 1400L;
   }

   private void clearBounds() {
      this.ll1111lIIllI1l1lIl1l1 = this.I11IIllIl1Il1I = this.lIIl11lI1lIlIIlIllll1l = this.I111Il1lI1l1IIIlI1IIIl = this.l1II1lIIIl1Ill11111l11l1l1I = this.playBounds = this.Il1IIll1Ill1ll1lll1lI1 = this.llIlIIllIII1l11I1ll1lIl = null;
   }

   private float llI1lIII(float var1) {
      return this.lIIl11lI1lIlIIlIllll1l != null && !(this.lIIl11lI1lIlIIlIllll1l.width() <= 0.0F)
         ? clamp01((var1 - this.lIIl11lI1lIlIIlIllll1l.WeatherRenderer()) / this.lIIl11lI1lIlIIlIllll1l.width())
         : 0.0F;
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, ll1I1I1Il1l111l1I11Ill11I11l1 var2, float var3, float var4, long var5, float var7, boolean var8) {
      boolean var9 = this.vinyl.isEnabled();
      float var10 = var9 && var2.II1III1I1llII1Ill1ll1l111II1() ? 55.0F : 0.0F;
      this.l1I1ll1IlII1l1I = this.l1I1ll1IlII1l1I + (var10 - this.l1I1ll1IlII1l1I) * Math.min(1.0F, var7 * (var10 > this.l1I1ll1IlII1l1I ? 2.2F : 3.5F));
      this.I1l1IIlllI1IlIl1IllI1I = (this.I1l1IIlllI1IlIl1IllI1I + this.l1I1ll1IlII1l1I * var7) % 360.0F;
      Identifier var11 = var8 ? var2.I11lllll1() : null;
      Identifier var12 = var2.I111lIlI1llIlIIl1I1l1l11lI();
      float var13 = Math.min(1.0F, (float)(var5 - var2.Il11I1IIIlI1111IIIIl()) / 520.0F);
      float var14 = 1.0F - (1.0F - var13) * (1.0F - var13) * (1.0F - var13);
      float var15 = var3 + 8.5F;
      float var16 = var4 + 8.5F;
      if (var11 == null) {
         var1.drawRoundedRect(
            var3,
            var4,
            17.0F,
            17.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var9 ? 8.5F : 3.0F),
            Color.Sa.CosmeticsCatalog(0.08F)
         );
         MediaGlyphs.playPause(var1, var15, var16, 7.0F, false, Color.Sa.CosmeticsCatalog(0.45F));
      } else {
         if (var14 < 1.0F && var12 != null) {
            this.II1Il11l111II11IIl(var1, var12, var15, var16, 17.0F * (1.0F - 0.35F * var14), 1.0F - var14, var9);
         }

         this.II1Il11l111II11IIl(var1, var11, var15, var16, 17.0F * (0.65F + 0.35F * backOut(var14)), var14, var9);
         if (var9) {
            float var17 = 3.6F;
            var1.drawArcBorder(
               var15 - 6.1200004F,
               var16 - 6.1200004F,
               12.240001F,
               12.240001F,
               0.4F,
               360.0F,
               0.5F,
               Color.Sa.CosmeticsCatalog(0.08F)
            );
            var1.drawRoundedRect(
               var15 - var17 / 2.0F,
               var16 - var17 / 2.0F,
               var17,
               var17,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var17 / 2.0F),
               new Color(14, 14, 18).CosmeticsCatalog(0.92F)
            );
            var1.drawArcBorder(
               var15 - var17 / 2.0F - 0.5F,
               var16 - var17 / 2.0F - 0.5F,
               var17 + 1.0F,
               var17 + 1.0F,
               0.5F,
               360.0F,
               0.5F,
               Color.Sa.CosmeticsCatalog(0.3F)
            );
         }
      }
   }

   @Override
   public void tick() {
      if (GC.player != null) {
         long var1 = System.currentTimeMillis();
         if (var1 - this.lastPoll > 500L) {
            this.lastPoll = var1;
            ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII().EventEntityHitBox();
         }

         II11IlIlIlI1ll1 var3 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().I1lIl1lIIl1l111lllIlIIlIIlI1();
         boolean var4 = var3 != null && var3.IlllI11III1llllllll1I111lII1();
         Il1ll1Il1I1IlII1.l1Il1lIl1Il1IlI1l1IIIIl1l1()
            .II1Il11l111II11IIl(var4, this.duckLevel.IlIIl1IIl1IlI1IIl1Il1() / 100.0F, this.duck.isEnabled());
         boolean var5 = this.openKey.getKeyCode() > 0
            && GC.currentScreen == null
            && IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.openKey);
         if (var5 && !this.lI1II1I111IlIlllIII1lIlIl) {
            GC.setScreen(new NowPlayingScreen());
         }

         this.lI1II1I111IlIlllIII1lIlIl = var5;
      }
   }

   public static float I11l1lll1lll() {
      if (__avt == 23070) {
         l1Illl11lI1l11I1lI1llII1l11I1 var0 = llIlllllIII1ll1;
         return 0.6F + (var0 == null ? 0.0F : var0.lyricsOffset.IlIIl1IIl1IlI1IIl1Il1());
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(
      CustomDrawContext var1,
      Font var2,
      l1Illl11lI1l11I1lI1llII1l11I1.II1Il11l111II11IIl var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      Color var9,
      Color var10,
      long var11,
      boolean var13
   ) {
      float var14 = (float)(var11 - var3.changedAt);
      var1.enableScissor((int)Math.floor(var4 - 1.0F), (int)Math.floor(var7), (int)Math.ceil(var4 + var6 + 1.0F), (int)Math.ceil(var8));
      if (!var3.previous.isEmpty()) {
         String var15 = MediaGlyphs.ellipsize(var2, var3.previous, var6);
         if (var14 < 200.0F + var15.length() * 10.0F * 0.5F) {
            this.II1Il11l111II11IIl(var1, var2, var15, var4, var5, var3.l1lIlIlIlllIllIlI1I1II11111l ? var10 : var9, var14, false);
         }
      }

      if (!var3.text.isEmpty()) {
         float var19 = !var3.previous.isEmpty() && !var3.I1lI1II11l1III ? 60.0F : 0.0F;
         float var16 = var14 - var19;
         float var17 = 300.0F + var3.text.length() * 10.0F;
         Color var18 = var3.I1lI1II11l1III ? var10 : var9;
         if (var16 >= var17) {
            this.II1Il11l111II11IIl(var1, var2, var3.text, var4, var5, var6, var18, var13);
         } else if (var16 > 0.0F) {
            this.II1Il11l111II11IIl(var1, var2, MediaGlyphs.ellipsize(var2, var3.text, var6), var4, var5, var18, var16, true);
         }
      }

      var1.disableScissor();
   }

   public l1Illl11lI1l11I1lI1llII1l11I1(
      String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8
   ) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
      llIlllllIII1ll1 = this;
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1x -> this.II11l1lIlll111l1lI1lIl());
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> {
         if (Il1ll1Il1I1IlII1.l1Il1lIl1Il1IlI1l1IIIIl1l1().llI11I1IlIl1I1l1l1ll1lIlI()) {
            Il1ll1Il1I1IlII1.l1Il1lIl1Il1IlI1l1IIIIl1l1().II1Il11l111II11IIl(false, 0.0F, false);
         }
      });
   }

   private Color II1Il11l111II11IIl(
      Color var1, org.zenith.utility.render.display.base.MojangApi var2, float var3, float var4
   ) {
      return this.II1Il11l111II11IIl(var2, var3, var4)
         ? var1.IllI1l1l1(Color.Sa.IlI11I1llI1IIlIIIIlII1l1(var1.I1I111Il11l11lIlIll11I11l()), 0.5F)
         : var1;
   }

   private boolean inside(double var1, double var3, float var5, float var6, float var7, float var8) {
      return var1 >= var5 && var1 <= var5 + var7 && var3 >= var6 && var3 <= var6 + var8;
   }

   @Override
   public boolean l1I1IlllIlI(IllIl11l111Il11IlI1Il var1) {
      if (var1.I1IlllII1ll1() == 1 && var1.l11I1I11I1() == 0 && ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII().active()) {
         Vector2f var2 = this.I1lIIl1111lIIIl1II();
         float var3 = var2.x();
         float var4 = var2.y();
         ll1I1I1Il1l111l1I11Ill11I11l1 var5 = ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII();
         if (this.II1Il11l111II11IIl(this.ll1111lIIllI1l1lIl1l1, var3, var4)) {
            GC.setScreen(new NowPlayingScreen());
            return true;
         } else if (this.lIIl11lI1lIlIIlIllll1l != null
            && this.inside(
               var3,
               var4,
               this.lIIl11lI1lIlIIlIllll1l.WeatherRenderer(),
               this.lIIl11lI1lIlIIlIllll1l.WeatherPresets() - 3.0F,
               this.lIIl11lI1lIlIIlIllll1l.width(),
               this.lIIl11lI1lIlIIlIllll1l.height() + 6.0F
            )
            && var5.IlII1111lllIlllIlllII() > 0.0) {
            this.II1l1IIl11II11Il = true;
            this.seekPreview = this.llI1lIII(var3);
            return true;
         } else if (this.II1Il11l111II11IIl(this.playBounds, var3, var4) || this.II1Il11l111II11IIl(this.I11IIllIl1Il1I, var3, var4)) {
            var5.playPause();
            return true;
         } else if (this.II1Il11l111II11IIl(this.l1II1lIIIl1Ill11111l11l1l1I, var3, var4)) {
            var5.previous();
            return true;
         } else if (this.II1Il11l111II11IIl(this.Il1IIll1Ill1ll1lll1lI1, var3, var4)) {
            var5.next();
            return true;
         } else if (this.II1Il11l111II11IIl(this.I111Il1lI1l1IIIlI1IIIl, var3, var4) && var5.Ill11I1l1II11ll1l1() != null) {
            ll1II11l1lI1llI.IlIIIII1lI1ll().I1ll1lllIII11l1(var5.Ill11I1l1II11ll1l1().getOwner());
            return true;
         } else if (this.II1Il11l111II11IIl(this.llIlIIllIII1l11I1ll1lIl, var3, var4) && var5.Ill11I1l1II11ll1l1() != null) {
            ll1II11l1lI1llI.IlIIIII1lI1ll().RotationManager(var5.Ill11I1l1II11ll1l1().getOwner());
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void II11l1lIlll111l1lI1lIl() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (Il1ll1Il1I1IlII1.l1Il1lIl1Il1IlI1l1IIIIl1l1().llI11I1IlIl1I1l1l1ll1lIlI() && (GC.player == null || !this.isEnabled() || !Interface.hr.isEnabled())) {
         Il1ll1Il1I1IlII1.l1Il1lIl1Il1IlI1l1IIIIl1l1().II1Il11l111II11IIl(false, 0.0F, false);
      }
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, Identifier var2, float var3, float var4, float var5, float var6, boolean var7) {
      if (!(var6 <= 0.01F)) {
         var1.pushMatrix();
         var1.getMatrices().translate(var3, var4);
         if (var7) {
            var1.getMatrices().rotate((float)Math.toRadians(this.I1l1IIlllI1IlIl1IllI1I));
         }

         var1.drawRoundedTexture(
            var2,
            -var5 / 2.0F,
            -var5 / 2.0F,
            var5,
            var5,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var7 ? var5 / 4.0F : 1.5F),
            Color.Sa.CosmeticsCatalog(var6)
         );
         var1.popMatrix();
      }
   }

   @Override
   protected float l1l11I11l11l1Il11I1l() {
      return this.l1l1lIlI11I1Ill111lI1Ill.I1IlII1l1l1lll();
   }

   public float l1IIl11lI() {
      return 0.0F;
   }

   private void II1Il11l111II11IIl(
      CustomDrawContext var1,
      ll1I1I1Il1l111l1I11Ill11I11l1 var2,
      float var3,
      Color var4,
      Color var5,
      Color var6,
      float var7,
      float var8,
      double var9,
      double var11
   ) {
      if (this.II1l1IIl11II11Il) {
         if (GLFW.glfwGetMouseButton(GC.getWindow().getHandle(), 0) == 1) {
            this.seekPreview = this.llI1lIII(var7);
         } else {
            this.II1l1IIl11II11Il = false;
            ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII().Ill111IlI11l(this.seekPreview * var11);
         }
      }

      if (var3 <= 0.02F) {
         this.lIIl11lI1lIlIIlIllll1l = this.I111Il1lI1l1IIIlI1IIIl = this.l1II1lIIIl1Ill11111l11l1l1I = this.playBounds = this.Il1IIll1Ill1ll1lll1lI1 = this.llIlIIllIII1l11I1ll1lIl = null;
      } else {
         float var13 = var3;
         float var14 = (1.0F - var3) * 4.0F;
         float var15 = this.x + 4.0F + 2.0F;
         float var16 = this.width - 8.0F - 4.0F;
         float var17 = this.y + 25.0F + 3.0F - var14;
         boolean var18 = this.inside(var7, var8, var15, var17 - 3.0F, var16, 8.0F);
         this.I1lllI111I.II1Il11l111II11IIl(var18 || this.II1l1IIl11II11Il);
         float var19 = 1.6F + 1.2F * this.I1lllI111I.I1IlII1l1l1lll();
         this.lIIl11lI1lIlIIlIllll1l = new org.zenith.utility.render.display.base.MojangApi(var15, var17, var16, var19);
         float var20 = this.II1l1IIl11II11Il ? this.seekPreview : (var11 > 0.0 ? clamp01((float)(var9 / var11)) : 0.0F);
         float var21 = var17 + (2.8F - var19) / 2.0F;
         var1.drawRoundedRect(
            var15,
            var21,
            var16,
            var19,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var19 / 2.0F),
            Color.Sa.CosmeticsCatalog(0.14F * var13)
         );
         var1.drawRoundedRect(
            var15,
            var21,
            Math.max(var19, var16 * var20),
            var19,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var19 / 2.0F),
            var4.IllI1l1l1(Color.Sa, 0.2F).I1lllIIlIlll(var13)
         );
         if (this.I1lllI111I.I1IlII1l1l1lll() > 0.02F) {
            float var22 = 4.0F * this.I1lllI111I.I1IlII1l1l1lll();
            var1.drawRoundedRect(
               var15 + var16 * var20 - var22 / 2.0F,
               var21 + var19 / 2.0F - var22 / 2.0F,
               var22,
               var22,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var22 / 2.0F),
               var5.I1lllIIlIlll(var13)
            );
         }

         float var32 = var17 + 11.0F;
         Font var23 = Fonts.NEW_MEDIUM.getFont(4.6F);
         double var24 = this.II1l1IIl11II11Il ? this.seekPreview * var11 : var9;
         String var26 = "-" + MediaGlyphs.time(Math.max(0.0, var11 - var24));
         var1.drawText(var23, MediaGlyphs.time(var24), var15, var32 - var23.height() / 2.0F, var6.I1lllIIlIlll(var13));
         var1.drawText(var23, var26, var15 + var16 - var23.width(var26), var32 - var23.height() / 2.0F, var6.I1lllIIlIlll(var13));
         float var27 = 15.0F;
         float var28 = this.x + this.width / 2.0F;
         this.I111Il1lI1l1IIIlI1IIIl = this.I1I1lI111lII1(var28 - var27 * 2.0F, var32, 11.0F);
         this.l1II1lIIIl1Ill11111l11l1l1I = this.I1I1lI111lII1(var28 - var27, var32, 11.0F);
         this.playBounds = this.I1I1lI111lII1(var28, var32, 13.0F);
         this.Il1IIll1Ill1ll1lll1lI1 = this.I1I1lI111lII1(var28 + var27, var32, 11.0F);
         this.llIlIIllIII1l11I1ll1lIl = this.I1I1lI111lII1(var28 + var27 * 2.0F, var32, 11.0F);
         ll1II11l1lI1llI var29 = ll1II11l1lI1llI.IlIIIII1lI1ll();
         Color var30 = var4.IllI1l1l1(Color.Sa, 0.3F).I1lllIIlIlll(var13);
         Color var31 = var5.I1lllIIlIlll(var13 * 0.5F);
         MediaGlyphs.shuffle(
            var1, var28 - var27 * 2.0F, var32, 6.0F, this.II1Il11l111II11IIl(var29.l1II1ll1II1() ? var30 : var31, this.I111Il1lI1l1IIIlI1IIIl, var7, var8)
         );
         MediaGlyphs.skip(
            var1, var28 - var27, var32, 7.0F, false, this.II1Il11l111II11IIl(var5.I1lllIIlIlll(var13), this.l1II1lIIIl1Ill11111l11l1l1I, var7, var8)
         );
         MediaGlyphs.playPause(
            var1, var28, var32, 8.0F, var2.II1III1I1llII1Ill1ll1l111II1(), this.II1Il11l111II11IIl(var5.I1lllIIlIlll(var13), this.playBounds, var7, var8)
         );
         MediaGlyphs.skip(var1, var28 + var27, var32, 7.0F, true, this.II1Il11l111II11IIl(var5.I1lllIIlIlll(var13), this.Il1IIll1Ill1ll1lll1lI1, var7, var8));
         MediaGlyphs.repeat(
            var1,
            var28 + var27 * 2.0F,
            var32,
            6.0F,
            var29.lIlIlIlI111IlII1lI1I11() == 1,
            this.II1Il11l111II11IIl(var29.lIlIlIlI111IlII1lI1I11() != 0 ? var30 : var31, this.llIlIIllIII1l11I1ll1lIl, var7, var8)
         );
      }
   }

   private String II1Il11l111II11IIl(ll1I1I1Il1l111l1I11Ill11I11l1 var1, boolean var2, double var3, double var5) {
      if (this.lyrics.isEnabled() && var2) {
         ll1111II11lIlIlI1l1ll1l11II1.IllI1l1l1 var7 = ll1111II11lIlIlI1l1ll1l11II1.II1Il11l111II11IIl(var1.title(), var1.IIIIIlllIIlI1llIIIl11(), var5);
         if (!var7.llI11lIl1lIII11()) {
            return null;
         }

         int var8 = var7.MojangApi(var3 + I11l1lll1lll());
         if (var8 < 0) {
            return null;
         }

         String var9 = var7.lines().get(var8).text().trim();
         return var9.isEmpty() ? null : var9;
      } else {
         return null;
      }
   }

   private void II1Il11l111II11IIl(
      CustomDrawContext var1, float var2, float var3, ll1I1I1Il1l111l1I11Ill11I11l1 var4, float var5, Color var6
   ) {
      float var7 = Il1ll1Il1I1IlII1.l1Il1lIl1Il1IlI1l1IIIIl1l1().l111l1lI1ll();
      boolean var8 = var4.II1III1I1llII1Ill1ll1l111II1();
      float var9;
      if (!var8) {
         var9 = 0.0F;
      } else if (var7 >= 0.0F) {
         double var10 = 20.0 * Math.log10(Math.max(var7, 1.0E-4F));
         var9 = (float)Math.max(0.0, Math.min(1.0, (var10 + 38.0) / 36.0));
      } else {
         var9 = 0.62F;
      }

      double var24 = System.currentTimeMillis() / 1000.0;
      float var12 = 9.0F;
      float var13 = 1.6F;
      float var14 = (8.0F - var13 * this.IIII11IIlIl1III1Ill11IIIll.length) / (this.IIII11IIlIl1III1Ill11IIIll.length - 1);
      float var15 = var3 + var12;
      Color var16 = var6.IllI1l1l1(Color.Sa, 0.2F);

      for (int var17 = 0; var17 < this.IIII11IIlIl1III1Ill11IIIll.length; var17++) {
         double var18 = 0.5 + 0.3 * Math.sin(var24 * (7.1 + var17 * 2.3) + var17 * 1.9) + 0.2 * Math.sin(var24 * (13.7 - var17 * 1.7) + var17);
         float var20 = (float)(var9 * (0.35 + 0.65 * var18));
         float var21 = var20 > this.IIII11IIlIl1III1Ill11IIIll[var17] ? 22.0F : 7.0F;
         this.IIII11IIlIl1III1Ill11IIIll[var17] = this.IIII11IIlIl1III1Ill11IIIll[var17]
            + (var20 - this.IIII11IIlIl1III1Ill11IIIll[var17]) * Math.min(1.0F, var5 * var21);
         float var22 = 1.6F + (var12 - 1.6F) * clamp01(this.IIII11IIlIl1III1Ill11IIIll[var17]);
         float var23 = var2 + var17 * (var13 + var14);
         var1.drawRoundedRect(
            var23,
            var15 - var22,
            var13,
            var22,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.8F),
            var16.CosmeticsCatalog(var8 ? 0.95F : 0.4F)
         );
      }
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (!(GC.currentScreen instanceof GameMenuScreen)) {
         ll1I1I1Il1l111l1I11Ill11I11l1 var2 = ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII();
         long var3 = System.currentTimeMillis();
         if (var3 - this.lastPoll > 500L) {
            this.lastPoll = var3;
            var2.EventEntityHitBox();
         }

         float var5 = this.lastFrame == 0L ? 0.016F : Math.min(0.1F, (float)(var3 - this.lastFrame) / 1000.0F);
         this.lastFrame = var3;
         boolean var6 = GC.currentScreen instanceof ChatScreen;
         boolean var7 = var2.active();
         boolean var8 = var7 && (var2.II1III1I1llII1Ill1ll1l111II1() || var3 - var2.lI1III11II1I11111III1IIII() < 1500L);
         boolean var9 = var8 && var3 - var2.IIIIll1l1l1l() < 1200L || this.IlII11IIl1Ill11I1Ill1ll();
         if (var9 && !this.IlII1l1l1lll1111) {
            this.I1III11l1IlIlI.previous = "";
            this.I1III11l1IlIlI.changedAt = var3 + 120L;
            this.l1lll1IlIlI1111IIIIII1I.previous = "";
            this.l1lll1IlIlI1111IIIIII1I.changedAt = var3 + 200L;
         }

         this.IlII1l1l1lll1111 = var9;
         this.l1l1lIlI11I1Ill111lI1Ill.II1Il11l111II11IIl(var9);
         if (this.l1l1lIlI11I1Ill111lI1Ill.I1IlII1l1l1lll() <= 0.001F) {
            this.II1l1IIl11II11Il = false;
            this.clearBounds();
         } else {
            Vector2f var10 = this.I1lIIl1111lIIIl1II();
            float var11 = var10.x();
            float var12 = var10.y();
            boolean var13 = var6 || this.IlII11IIl1Ill11I1Ill1ll();
            boolean var14 = var13
               && var7
               && (this.inside(var11, var12, this.x, this.y, this.lIII11II11lIll1ll111Ill1I1I, this.height) || this.II1l1IIl11II11Il);
            this.IIIll1111lIIIII.II1Il11l111II11IIl(var14);
            float var15 = this.IIIll1111lIIIII.I1IlII1l1l1lll();
            double var16 = var2.lII1Il1lI11l1();
            double var18 = var2.IlII1111lllIlllIlllII();
            String var20 = var7 ? var2.title() : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("gui.music.nothing");
            String var21 = this.II1Il11l111II11IIl(var2, var7, var16, var18);
            this.I1III11l1IlIlI.II1Il11l111II11IIl(var20, false, var3);
            this.l1lll1IlIlI1111IIIIII1I.II1Il11l111II11IIl(var21 != null ? var21 : (var7 ? var2.IIIIIlllIIlI1llIIIl11() : ""), var21 != null, var3);
            Font var22 = Fonts.NEW_SEMIBOLD.getFont(6.0F);
            Font var23 = Fonts.NEW_MEDIUM.getFont(5.5F);
            float var24 = 63.0F;
            float var25 = Math.max(var22.width(this.I1III11l1IlIlI.text), var23.width(this.l1lll1IlIlI1111IIIIII1I.text)) + var24 + 2.0F;
            float var26 = Math.max(122.0F, Math.min(250.0F, var25));
            this.lIII11II11lIll1ll111Ill1I1I = this.lIII11II11lIll1ll111Ill1I1I + (var26 - this.lIII11II11lIll1ll111Ill1I1I) * Math.min(1.0F, var5 * 7.0F);
            if (Math.abs(var26 - this.lIII11II11lIll1ll111Ill1I1I) < 0.2F) {
               this.lIII11II11lIll1ll111Ill1I1I = var26;
            }

            this.width = this.lIII11II11lIll1ll111Ill1I1I;
            this.height = 25.0F + 22.0F * var15;
            ZenithStyle var27 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
            Color var28 = var27.getPrimaryColor().lI11lIl11Il11111llll();
            boolean var29 = this.colors.isEnabled() && var7;
            Color var30 = var29 ? var2.color(0) : var28;
            Color var31 = var27.getTextEnable().lI11lIl11Il11111llll();
            Color var32 = var27.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(var31, 0.35F);
            Color var33 = var29
               ? var31.IllI1l1l1(var30.IllI1l1l1(Color.Sa, 0.45F).IlI11I1llI1IIlIIIIlII1l1(var31.I1I111Il11l11lIlIll11I11l()), 0.4F)
               : var31;
            float var34 = Interface.IlIll1l111II1I();
            float var35 = Math.max(0.0F, this.l1l1lIlI11I1Ill111lI1Ill.I1IlII1l1l1lll());
            var1.pushMatrix();
            float var36 = this.x + this.width / 2.0F;
            float var37 = this.y + this.height / 2.0F;
            float var38 = 0.55F + 0.45F * var35;
            float var39 = 0.35F + 0.65F * var35;
            var1.getMatrices().translate(var36, var37 + (1.0F - Math.min(1.0F, var35)) * 6.0F);
            var1.getMatrices().scale(var38, var39);
            var1.getMatrices().translate(-var36, -var37);
            float var40 = 25.0F;
            II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, this.x, this.y, this.width, this.height);
            Color var41 = var27.getHeaderHudBackground().lI11lIl11Il11111llll();
            if (var29) {
               var41 = var41.IllI1l1l1(var30.IlI11I1llI1IIlIIIIlII1l1(var41.I1I111Il11l11lIlIll11I11l()), 0.16F);
            }

            var1.drawRoundedRect(this.x, this.y, var40, 25.0F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var34), var41);
            this.ll1111lIIllI1l1lIl1l1 = new org.zenith.utility.render.display.base.MojangApi(this.x, this.y, var40, 25.0F);
            this.II1Il11l111II11IIl(var1, var2, this.x + 4.0F, this.y + 4.0F, var3, var5, var7);
            float var42 = this.x + this.width - 4.0F - 15.0F;
            float var43 = this.y + 5.0F;
            float var44 = this.x + var40 + 4.0F;
            boolean var45 = this.equalizer.isEnabled() && var7;
            float var46 = var42 - 4.0F - 8.0F;
            float var47 = !var45 && !this.I11ll1111lIl11I(var3) ? var42 - 3.0F : var46 - 3.0F;
            float var48 = Math.max(10.0F, var47 - var44);
            boolean var49 = var14 && this.inside(var11, var12, var44, this.y, var48, 25.0F);
            float var50 = this.y + 5.5F;
            float var51 = var50 + var22.height() + 1.5F;
            this.II1Il11l111II11IIl(var1, var22, this.I1III11l1IlIlI, var44, var50, var48, this.y + 1.0F, var51 - 0.5F, var31, var31, var3, var49);
            this.II1Il11l111II11IIl(
               var1, var23, this.l1lll1IlIlI1111IIIIII1I, var44, var51, var48, var51 - 0.5F, this.y + 25.0F - 1.0F, var32, var33, var3, var49
            );
            if (this.I11ll1111lIl11I(var3)) {
               this.II1Il11l111II11IIl(var1, var46 - 3.0F, var43 + 2.0F, var3, var31, var30);
            } else if (var45) {
               this.II1Il11l111II11IIl(var1, var46, this.y + 8.0F, var2, var5, var30);
            }

            this.I11IIllIl1Il1I = new org.zenith.utility.render.display.base.MojangApi(var42 - 1.0F, var43 - 1.0F, 17.0F, 17.0F);
            this.II1Il11l111II11IIl(
               var1,
               var42,
               var43,
               var16,
               var18,
               var30,
               var31,
               var27,
               var7 && var2.II1III1I1llII1Ill1ll1l111II1(),
               this.II1Il11l111II11IIl(this.I11IIllIl1Il1I, var11, var12) && var6
            );
            this.II1Il11l111II11IIl(var1, var2, var15, var30, var31, var32, var11, var12, var16, var18);
            var1.popMatrix();
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean l1l1I1I1II1Il1l1lI(double var0) {
      l1Illl11lI1l11I1lI1llII1l11I1 var2 = llIlllllIII1ll1;
      if (var2 != null
         && var2.isEnabled()
         && ll1I1I1Il1l111l1I11Ill11I11l1.I1II1III1lII11lII().active()
         && !(var2.l1l1lIlI11I1Ill111lI1Ill.I1IlII1l1l1lll() <= 0.01F)) {
         Vector2f var3 = var2.I1lIIl1111lIIIl1II();
         if (!var2.inside(var3.x(), var3.y(), var2.x, var2.y, var2.width, var2.height)) {
            return false;
         }

         Il1ll1Il1I1IlII1.l1Il1lIl1Il1IlI1l1IIIIl1l1().IlIlII1l1lI1I1l1III1llllI1111((float)Math.signum(var0) * 0.05F);
         return true;
      } else {
         return false;
      }
   }

   public static final class II1Il11l111II11IIl {
      String text = "";
      String previous = "";
      long changedAt;
      boolean I1lI1II11l1III;
      boolean l1lIlIlIlllIllIlI1I1II11111l;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      void II1Il11l111II11IIl(String var1, boolean var2, long var3) {
         if (__avt == 23070) {
            String var5 = var1 == null ? "" : var1;
            if (!var5.equals(this.text)) {
               this.previous = this.text;
               this.l1lIlIlIlllIllIlI1I1II11111l = this.I1lI1II11l1III;
               this.text = var5;
               this.changedAt = var3;
            }

            this.I1lI1II11l1III = var2;
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
