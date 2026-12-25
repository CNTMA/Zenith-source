package org.zenith.client.screens.override.main;

import org.zenith.base.font.Font;
import org.zenith.base.font.SvgIcon;

public final class MenuIcon {
   private final String glyph;
   private final boolean legacy;
   private final boolean vector;
   private static final int __avt = 23070;

   public static MenuIcon legacy(char var0) {
      if (__avt == 23070) {
         return new MenuIcon(String.valueOf(var0), true);
      } else {
         throw new IllegalStateException();
      }
   }

   public float width(float var1) {
      return this.font(var1).width(this.glyph);
   }

   public Font font(float var1) {
      if (this.vector) {
         return SvgIcon.font(MenuTheme.px(var1));
      } else {
         return this.legacy ? MenuTheme.legacyIcon(var1) : MenuTheme.icon(var1);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public float height(float var1) {
      return this.font(var1).height();
   }

   public static MenuIcon of(char var0) {
      if (__avt == 23070) {
         return new MenuIcon(String.valueOf(var0), false);
      } else {
         throw new IllegalStateException();
      }
   }

   public MenuIcon(String var1, boolean var2) {
      this(var1, var2, false);
   }

   public static MenuIcon svg(SvgIcon var0) {
      return new MenuIcon(var0.glyph(), false, true);
   }

   public MenuIcon(String var1, boolean var2, boolean var3) {
      this.glyph = var1;
      this.legacy = var2;
      this.vector = var3;
   }

   public static boolean height(boolean var0, String var1, int var2) {
      return false;
   }
}
