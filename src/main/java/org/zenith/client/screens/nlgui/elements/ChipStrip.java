package org.zenith.client.screens.nlgui.elements;

import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;

public final class ChipStrip {
   public static final float CHIP_HEIGHT = 11.0F;
   private static final float GAP = 3.0F;
   private static final float PAD = 5.0F;
   private static final float FONT_SIZE = 4.6F;
   private static final float TIGHT_PAD = 3.5F;
   private static final float TIGHT_GAP = 2.0F;
   private static final float ICON_ROOM = 8.5F;
   private final String[] labels;
   private MenuGlyph[] icons;
   private boolean iconsShown;
   private float pad = 5.0F;
   private float gap = 3.0F;
   private final MojangApi[] bounds;
   private final Animation[] hot;
   private int hovered = -1;
   private final Animation plateX = new Animation(160L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation plateY = new Animation(160L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation plateWidth = new Animation(160L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private boolean plateReady;
   private int lastSelected = Integer.MIN_VALUE;
   private long pulseAt;
   private static final int __avt = 23070;

   public int hovered() {
      return this.hovered;
   }

   public float height(float var1) {
      return this.layout(0.0F, 0.0F, var1);
   }

   private static String t(String var0) {
      return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
   }

   private static String hasIcon(int var0) {
      return null;
   }

   private String text(int var1) {
      return t(this.labels[var1]);
   }

   public ChipStrip(String... var1) {
      this.labels = var1;
      this.bounds = new MojangApi[var1.length];
      this.hot = new Animation[var1.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         this.hot[var2] = new Animation(130L, 0.0F, Ill111IlI11l.ll1I1II1Il);
      }
   }

   private static Font font() {
      return Fonts.NEW_MEDIUM.getFont(4.6F);
   }

   private boolean hasIcon_R1(int var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.iconsShown && this.icons != null && var1 < this.icons.length && this.icons[var1] != null;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void render(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      int var7,
      float var8,
      ZenithStyle var9
   ) {
      this.layout(var4, var5, var6);
      this.hovered = -1;

      for (int var10 = 0; var10 < this.labels.length; var10++) {
         if (this.bounds[var10].contains(var2, var3)) {
            this.hovered = var10;
         }
      }

      if (var7 >= 0 && var7 < this.labels.length) {
         MojangApi var18 = this.bounds[var7];
         float var11 = var18.WeatherRenderer() - var4;
         float var12 = var18.WeatherPresets() - var5;
         if (!this.plateReady) {
            this.plateX.l1I1IlllIlI(var11);
            this.plateY.l1I1IlllIlI(var12);
            this.plateWidth.l1I1IlllIlI(var18.width());
            this.plateReady = true;
         }

         if (this.lastSelected != var7) {
            if (this.lastSelected != Integer.MIN_VALUE) {
               this.pulseAt = System.currentTimeMillis();
            }

            this.lastSelected = var7;
         }

         float var13 = var4 + this.plateX.II1Il11l111II11IIl(var11);
         float var14 = var5 + this.plateY.II1Il11l111II11IIl(var12);
         float var15 = this.plateWidth.II1Il11l111II11IIl(var18.width());
         float var16 = this.pulseAt == 0L ? 0.0F : Math.max(0.0F, 1.0F - (float)(System.currentTimeMillis() - this.pulseAt) / 380.0F);
         var16 *= var16;
         float var17 = (float)Math.sin(var16 * Math.PI) * 1.2F;
         var1.drawRoundedRect(
            var13 - var17,
            var14 - var17 * 0.5F,
            var15 + var17 * 2.0F,
            11.0F + var17,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.5F + var17 * 0.5F),
            var9.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var8)
         );
         if (var16 > 0.01F) {
            var1.drawRoundedRect(
               var13,
               var14,
               var15,
               11.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.5F),
               var9.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.22F * var16).I1lllIIlIlll(var8)
            );
         }
      }

      Font var19 = font();

      for (int var20 = 0; var20 < this.labels.length; var20++) {
         MojangApi var21 = this.bounds[var20];
         boolean var22 = var20 == var7;
         float var23 = this.hot[var20].II1Il11l111II11IIl(var20 == this.hovered && !var22 ? 1.0F : 0.0F);
         if (var23 > 0.01F) {
            var1.drawRoundedRect(
               var21.WeatherRenderer(),
               var21.WeatherPresets(),
               var21.width(),
               11.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.5F),
               var9.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * 0.45F * var23)
            );
         }

         Color var24 = var22
            ? var9.getTextEnable().lI11lIl11Il11111llll()
            : var9.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var9.getTextSecondary().lI11lIl11Il11111llll(), var23);
         float var26 = var21.WeatherRenderer() + this.pad;
         if (this.hasIcon_R1(var20)) {
            this.icons[var20].draw(var1, var26, var21.WeatherPresets() + 2.5F, var24.I1lllIIlIlll(var8));
            var26 += 8.5F;
         }

         var1.drawText(var19, this.text(var20), var26, var21.WeatherPresets() + (11.0F - var19.height()) / 2.0F, var24.I1lllIIlIlll(var8));
      }
   }

   private void fit(Font var1, float var2) {
      this.iconsShown = false;
      this.pad = 5.0F;
      this.gap = 3.0F;
      if (this.icons != null) {
         if (this.rowWidth(var1, true, 5.0F, 3.0F) <= var2 + 0.01F) {
            this.iconsShown = true;
         } else if (this.rowWidth(var1, true, 3.5F, 2.0F) <= var2 + 0.01F) {
            this.iconsShown = true;
            this.pad = 3.5F;
            this.gap = 2.0F;
         }
      }
   }

   public ChipStrip icons(MenuGlyph... var1) {
      if (__avt == 23070) {
         this.icons = var1;
         return this;
      } else {
         throw new IllegalStateException();
      }
   }

   private float rowWidth(Font var1, boolean var2, float var3, float var4) {
      float var5 = 0.0F;

      for (int var6 = 0; var6 < this.labels.length; var6++) {
         boolean var7 = var2 && this.icons != null && var6 < this.icons.length && this.icons[var6] != null;
         var5 += var1.width(this.text(var6)) + var3 * 2.0F + (var7 ? 8.5F : 0.0F) + (var6 == 0 ? 0.0F : var4);
      }

      return var5;
   }

   private float layout(float var1, float var2, float var3) {
      Font var4 = font();
      this.fit(var4, var3);
      float var5 = var1;
      float var6 = var2;

      for (int var7 = 0; var7 < this.labels.length; var7++) {
         float var8 = var4.width(this.text(var7)) + this.pad * 2.0F + (this.hasIcon_R1(var7) ? 8.5F : 0.0F);
         if (var5 > var1 && var5 + var8 > var1 + var3 + 0.01F) {
            var5 = var1;
            var6 += 11.0F + this.gap;
         }

         this.bounds[var7] = new MojangApi(var5, var6, var8, 11.0F);
         var5 += var8 + this.gap;
      }

      return var6 - var2 + 11.0F;
   }

   public float width() {
      return this.rowWidth(font(), this.icons != null, 5.0F, 3.0F);
   }

   public String label(int var1) {
      return var1 >= 0 && var1 < this.labels.length ? this.text(var1) : "";
   }
}
