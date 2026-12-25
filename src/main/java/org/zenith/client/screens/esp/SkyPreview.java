package org.zenith.client.screens.esp;

import org.zenith.Color;
import org.zenith.l1111IIIII1l;
import org.zenith.l1I11Il1lllI;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.render.WorldSeasons;
import org.zenith.client.modules.impl.render.WorldSky;
import org.zenith.client.modules.impl.render.WorldWeather;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.Animation;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
final class SkyPreview {
   private static final float DAY_SECONDS = 36.0F;
   private static final float HOUR_STEP = 0.016666668F;
   private static final long REFRESH_NANOS = 250000000L;
   private static final long HOLD_NANOS = 1800000000L;
   private float hour = Float.NaN;
   private long lastNanos;
   private long holdUntil;
   private l1111IIIII1l cached;
   private float cachedHour = Float.NaN;
   private long cachedAt;
   private static final long STRIP_NANOS = 40000000L;
   private final Color[] strip = new Color[24];
   private int stripCursor;
   private long stripStamp;
   private static final String[] HOUR_LABELS = new String[]{"06", "12", "18"};
   private static final int __avt = __aetherealVaultGate();

   void reset() {
      if (__avt == 23070) {
         this.hour = Float.NaN;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   void scrub(float var1) {
      if (__avt == 23070) {
         if (!Float.isNaN(this.hour)) {
            this.hour = PreviewChrome.wrap(this.hour + var1);
            this.holdUntil = System.nanoTime() + 1800000000L;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void refreshStrip(long var1) {
      for (int var3 = 0; var3 < 4; var3++) {
         int var4 = this.stripCursor;
         boolean var5 = this.strip[var4] == null;
         if (!var5 && var1 - this.stripStamp < 40000000L) {
            return;
         }

         this.stripCursor = (this.stripCursor + 1) % this.strip.length;
         this.stripStamp = var1;
         l1111IIIII1l var6 = WorldWeather.mY.I1II11IlIl1Il1II(var4 + 0.5F);
         this.strip[var4] = new Color(skyColor(var6));
         if (!var5) {
            return;
         }
      }
   }

   private static int tone(float var0) {
      float var1 = 1.0F - (float)Math.exp(-Math.max(0.0F, var0) * 2.2F);
      return Math.clamp((int)(var1 * 255.0F + 0.5F), 0, 255);
   }

   private l1111IIIII1l presetFor(float var1, long var2) {
      float var4 = Math.round(var1 / 0.016666668F) * 0.016666668F;
      if (this.cached == null || var4 != this.cachedHour || var2 - this.cachedAt > 250000000L) {
         this.cached = WorldWeather.mY.I1II11IlIl1Il1II(var4);
         this.cachedHour = var4;
         this.cachedAt = var2;
      }

      return this.cached;
   }

   private void timeline(Animation var1, ZenithStyle var2, float var3, float var4, float var5, float var6, l1111IIIII1l var7, float var8) {
      float var9 = var3 + 10.0F;
      float var10 = var3 + var5 - 10.0F;
      float var11 = var10 - var9;
      float var12 = 3.0F;
      float var13 = var4 + var6 - 18.0F;
      II1Il11l111II11IIl var14 = II1Il11l111II11IIl.RenderScreenEvent((var12 + 6.0F) / 2.0F);
      var1.drawRoundedRect(
         var9 - 4.0F, var13 - 3.0F, var11 + 8.0F, var12 + 6.0F, var14, var2.getHudBackground().lI11lIl11Il11111llll().CosmeticsCatalog(0.7F * var8)
      );
      float var15 = var11 / this.strip.length;

      for (int var16 = 0; var16 < this.strip.length; var16++) {
         Color var17 = this.strip[var16];
         if (var17 != null) {
            var1.drawRect(var9 + var16 * var15, var13, var15 + 0.25F, var12, var17.I1lllIIlIlll(var8));
         }
      }

      float var30 = 12.0F;
      WorldSeasons var31 = WorldSeasons.mf;
      if (var31.ll111I1Il1llIlIlIlI1()) {
         var30 = var31.Illll1llIl1llIl1().aai;
      }

      Color var18 = new Color(-14220).I1lllIIlIlll(0.9F * var8);
      var1.drawRect(var9 + (12.0F - var30 * 0.5F) / 24.0F * var11 - 0.5F, var13 - 2.0F, 1.0F, var12 + 4.0F, var18);
      var1.drawRect(var9 + (12.0F + var30 * 0.5F) / 24.0F * var11 - 0.5F, var13 - 2.0F, 1.0F, var12 + 4.0F, var18);
      float var19 = var9 + PreviewChrome.clockNow() / 24.0F * var11;
      var1.drawRect(var19 - 0.75F, var13 - 3.0F, 1.5F, var12 + 6.0F, var2.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var8));
      float var20 = 6.0F;
      float var21 = var9 + this.hour / 24.0F * var11 - var20 / 2.0F;
      float var22 = var13 + var12 / 2.0F - var20 / 2.0F;
      float var23 = Math.clamp((var7.ajl - 0.2F) / 0.4F, 0.0F, 1.0F);
      Color var24 = new Color(-3646).IllI1l1l1(new Color(-3549441), 1.0F - var23);
      var1.drawRoundedRect(
         var21 - 1.0F,
         var22 - 1.0F,
         var20 + 2.0F,
         var20 + 2.0F,
         II1Il11l111II11IIl.RenderScreenEvent(var20 / 2.0F + 1.0F),
         new Color(-15856112).CosmeticsCatalog(0.75F * var8)
      );
      var1.drawRoundedRect(var21, var22, var20, var20, II1Il11l111II11IIl.RenderScreenEvent(var20 / 2.0F), var24.I1lllIIlIlll(var8));
      Font var25 = Fonts.NEW_REGULAR.getFont(3.8F);
      Color var26 = var2.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8);
      float var27 = var13 + var12 + 4.0F;

      for (int var28 = 0; var28 < HOUR_LABELS.length; var28++) {
         String var29 = HOUR_LABELS[var28];
         var1.drawText(var25, var29, var9 + (var28 + 1) * 6.0F / 24.0F * var11 - var25.width(var29) / 2.0F, var27, var26);
      }
   }

   private static int skyColor(l1111IIIII1l var0) {
      float var1 = var0.aiH[0] * 0.6F + var0.aiG[0] * 0.4F;
      float var2 = var0.aiH[1] * 0.6F + var0.aiG[1] * 0.4F;
      float var3 = var0.aiH[2] * 0.6F + var0.aiG[2] * 0.4F;
      return 0xFF000000 | tone(var1) << 16 | tone(var2) << 8 | tone(var3);
   }

   void render(Animation var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
      long var8 = System.nanoTime();
      float var10 = this.lastNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var8 - this.lastNanos) / 1.0E9F);
      this.lastNanos = var8;
      if (!var7 || Float.isNaN(this.hour)) {
         this.hour = PreviewChrome.clockNow();
      } else if (var8 > this.holdUntil) {
         this.hour = PreviewChrome.wrap(this.hour + var10 * 24.0F / 36.0F);
      }

      l1111IIIII1l var11 = this.presetFor(this.hour, var8);
      l1I11Il1lllI.II1Il11l111II11IIl(var1, var2, var3, var4, var5, var11, 1.0F, 0.0F, WorldWeather.mY.ll11IIII11lI1Il1llllI1lI(), var7 ? var6 : var6 * 0.5F);
      ZenithStyle var12 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var12 != null) {
         if (!var7) {
            var1.drawRect(var2, var3, var4, var5, new Color(-15856112).CosmeticsCatalog(0.35F * var6));
            PreviewChrome.offChip(var1, var2 + var4 / 2.0F, var3 + var5 * 0.42F, var6);
         } else {
            this.refreshStrip(var8);
            this.timeline(var1, var12, var2, var3, var4, var5, var11, var6);
            int var13 = Math.clamp(WorldSky.mB.Illll111II(), 0, WorldSky.mA.length - 1);
            String var14 = WorldSky.mA[var13];
            String var15 = PreviewChrome.translate("module.sky.style." + var14, var14);
            PreviewChrome.chip(
               var1,
               var2 + 6.0F,
               var3 + 6.0F,
               var12.getPrimaryColor().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI() & 16777215,
               var15,
               PreviewChrome.clock(this.hour),
               var6
            );
         }
      }
   }
}
