package org.zenith.client.screens.override.main;

import org.zenith.Color;
import org.zenith.base.font.Font;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.MojangApi;

public final class MenuSkin {
   public static final float HEADER_HEIGHT = MenuTheme.px(42.0F);
   public static final float ROW_HEIGHT = MenuTheme.px(31.0F);
   public static final float TILE_INSET = MenuTheme.px(7.0F);
   public static final float HEADER_TILE = HEADER_HEIGHT - TILE_INSET * 2.0F;
   public static final float ROW_TILE = MenuTheme.px(21.0F);
   public static final float EDGE = MenuTheme.px(12.0F);
   public static final float GAP = MenuTheme.px(6.0F);
   public static final float LIST_PAD = MenuTheme.px(10.0F);
   private static final int __avt = __aetherealVaultGate();

   public static float radius(float var0) {
      if (__avt == 23070) {
         float var1 = Interface.IlIll1l111II1I() * 2.0F;
         return Math.max(MenuTheme.px(4.0F), Math.min(var1, var0 / 2.0F));
      } else {
         throw new IllegalStateException();
      }
   }

   public static void iconCentered(
      Animation var0, MenuIcon var1, float var2, float var3, float var4, float var5, Color var6
   ) {
      Font var7 = var1.font(var2);
      String var8 = var1.glyph();
      float[] var9 = var7.inkBounds(var8);
      if (var9 == null) {
         var0.drawText(var7, var8, var3 + (var5 - var7.width(var8)) / 2.0F, var4 + (var5 - var7.height()) / 2.0F, var6);
      } else {
         var0.drawText(var7, var8, var3 + (var5 - var9[0]) / 2.0F, var4 + (var5 - var9[1]) / 2.0F - var7.baseline() + var9[2], var6);
      }
   }

   public static float dividerWidth() {
      return GAP * 2.0F + 1.0F;
   }

   public static float tileRadius(float var0) {
      if (__avt == 23070) {
         return var0 * 0.3F;
      } else {
         throw new IllegalStateException();
      }
   }

   public static float stagger(float var0, int var1) {
      float var2 = Math.min(0.55F, var1 * 0.07F);
      return Math.clamp((var0 - var2) / Math.max(0.05F, 1.0F - var2), 0.0F, 1.0F);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static float header(Animation var0, float var1, float var2, MenuIcon var3, String var4) {
      float var5 = var2 + TILE_INSET;
      accentTile(var0, var1 + TILE_INSET, var5, HEADER_TILE, var3);
      float var6 = divider(var0, var1 + TILE_INSET + HEADER_TILE, var2, HEADER_HEIGHT);
      Font var7 = MenuTheme.medium(12.0F);
      var0.drawText(var7, var4, var6, var2 + (HEADER_HEIGHT - var7.height()) / 2.0F, MenuTheme.text());
      return var6 + var7.width(var4);
   }

   public static void panel(Animation var0, float var1, float var2, float var3, float var4) {
      panel(var0, var1, var2, var3, var4, radius(var4));
   }

   public static float valuePillWidth(String var0) {
      return Math.max(ROW_TILE, MenuTheme.semibold(10.0F).width(var0) + MenuTheme.px(10.0F));
   }

   public static float divider(Animation var0, float var1, float var2, float var3) {
      float var4 = var3 * 0.45F;
      var0.drawRect(var1 + GAP, var2 + (var3 - var4) / 2.0F, 1.0F, var4, MenuTheme.textTertiary().I1lllIIlIlll(0.45F));
      return var1 + dividerWidth();
   }

   public static void accentTile(Animation var0, float var1, float var2, float var3, MenuIcon var4) {
      var0.drawRoundedRect(var1, var2, var3, var3, II1Il11l111II11IIl.RenderScreenEvent(tileRadius(var3)), MenuTheme.accent());
      iconCentered(var0, var4, var4.vector() ? var3 * 1.25F : var3 * 0.5F, var1, var2, var3, MenuTheme.onAccent());
   }

   public static void panel(Animation var0, float var1, float var2, float var3, float var4, float var5) {
      II1Il11l111II11IIl var6 = II1Il11l111II11IIl.RenderScreenEvent(var5);
      MenuSurface.blur(var0, var1, var2, var3, var4, var6, 1.0F);
      var0.drawRoundedRect(var1, var2, var3, var4, var6, MenuTheme.panel());
   }

   public static MojangApi listArea(Animation var0, MojangApi var1, float var2) {
      panel(var0, var1.WeatherRenderer(), var1.WeatherPresets(), var1.width(), var2);
      return new MojangApi(
         var1.WeatherRenderer() + LIST_PAD, var1.WeatherPresets() + LIST_PAD, var1.width() - LIST_PAD * 2.0F, var2 - LIST_PAD * 2.0F
      );
   }

   public static float valuePill(Animation var0, float var1, float var2, float var3, String var4) {
      Font var5 = MenuTheme.semibold(10.0F);
      float var6 = valuePillWidth(var4);
      float var7 = ROW_TILE;
      float var8 = var1 - var6;
      float var9 = var2 + (var3 - var7) / 2.0F;
      var0.drawRoundedRect(var8, var9, var6, var7, II1Il11l111II11IIl.RenderScreenEvent(tileRadius(var7)), MenuTheme.plate());
      var0.drawText(var5, var4, var8 + (var6 - var5.width(var4)) / 2.0F, var9 + (var7 - var5.height()) / 2.0F, MenuTheme.text());
      return var8;
   }

   public static void mutedTile(Animation var0, float var1, float var2, float var3, MenuIcon var4, Color var5) {
      var0.drawRoundedRect(var1, var2, var3, var3, II1Il11l111II11IIl.RenderScreenEvent(tileRadius(var3)), MenuTheme.plate());
      if (var4 != null) {
         iconCentered(var0, var4, var4.vector() ? var3 * 1.25F : var3 * 0.5F, var1, var2, var3, var5);
      }
   }

   private MenuSkin() {
   }

   public static float headerWidth(String var0) {
      return TILE_INSET + HEADER_TILE + dividerWidth() + MenuTheme.medium(12.0F).width(var0) + EDGE;
   }

   public static float enterOffset(float var0, int var1) {
      float var2 = stagger(var0, var1);
      return (1.0F - var2) * MenuTheme.px(14.0F);
   }

   public static void plate(Animation var0, float var1, float var2, float var3, float var4, Color var5) {
      var0.drawRoundedRect(var1, var2, var3, var4, II1Il11l111II11IIl.RenderScreenEvent(radius(var4)), var5);
   }
}
