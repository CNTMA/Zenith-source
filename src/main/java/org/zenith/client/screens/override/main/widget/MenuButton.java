package org.zenith.client.screens.override.main.widget;

import org.zenith.Color;
import org.zenith.base.font.Font;
import org.zenith.client.screens.override.main.MenuIcon;
import org.zenith.client.screens.override.main.MenuSkin;
import org.zenith.client.screens.override.main.MenuSurface;
import org.zenith.client.screens.override.main.MenuTheme;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.Animation;

public class MenuButton extends MenuWidget {
   public static final float HEIGHT = MenuSkin.HEADER_HEIGHT;
   public static final float RADIUS = MenuSkin.radius(HEIGHT);
   public static final float PADDING = MenuTheme.px(20.0F);
   public static final float GAP = MenuTheme.px(8.0F);
   public static final float ICON_SIZE = 12.0F;
   public static final float LABEL_SIZE = 12.0F;
   private MenuIcon icon;
   private String label;
   private MenuButton.Style style_R1;
   private Runnable action = () -> {};
   private static final int __avt = __aetherealVaultGate();

   public static MenuButton ghost(MenuIcon var0, String var1) {
      if (__avt == 23070) {
         return new MenuButton(var0, var1, MenuButton.Style.GHOST);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public MenuButton(MenuIcon var1, String var2, MenuButton.Style var3) {
      this.icon = var1;
      this.label = var2;
      this.style_R1 = var3;
   }

   public MenuButton setStyle(MenuButton.Style var1) {
      this.style_R1 = var1;
      return this;
   }

   public static void getStyle() {
   }

   public float preferredWidth() {
      if (this.label != null && !this.label.isEmpty()) {
         Font var1 = MenuTheme.medium(12.0F);
         float var2 = var1.width(this.label);
         if (this.icon != null) {
            var2 += this.icon.width(12.0F) + GAP;
         }

         return PADDING * 2.0F + var2;
      } else {
         return HEIGHT;
      }
   }

   public MenuButton onClick(Runnable var1) {
      this.action = var1;
      return this;
   }

   public MenuButton setIcon(MenuIcon var1) {
      this.icon = var1;
      return this;
   }

   public static MenuButton accent(MenuIcon var0, String var1) {
      if (__avt == 23070) {
         return new MenuButton(var0, var1, MenuButton.Style.ACCENT);
      } else {
         throw new IllegalStateException();
      }
   }

   public MenuButton setLabel(String var1) {
      this.label = var1;
      return this;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (this.visible && this.enabled && var5 == 0 && this.contains(var1, var3)) {
         this.action.run();
         return true;
      } else {
         return false;
      }
   }

   public static MenuButton iconOnly(MenuIcon var0, MenuButton.Style var1) {
      return new MenuButton(var0, null, var1);
   }

   @Override
   protected void draw(Animation var1, float var2, float var3) {
      float var4 = this.enabled ? this.hover() : 0.0F;
      II1Il11l111II11IIl var5 = II1Il11l111II11IIl.RenderScreenEvent(RADIUS);
      Color var6;
      Color var7;
      Color var8;
      switch (this.style_R1) {
         case ACCENT:
            var6 = MenuTheme.accent().III1lII1lI1llIlllIl11lI1I1I1l1(var4 * 0.12F);
            var7 = MenuTheme.onAccent();
            var8 = MenuTheme.onAccent();
            break;
         case DANGER:
            var6 = MenuTheme.danger().III1lII1lI1llIlllIl11lI1I1I1l1(var4 * 0.12F);
            var7 = MenuTheme.onAccent();
            var8 = MenuTheme.onAccent();
            break;
         default:
            var6 = MenuTheme.plate().IllI1l1l1(MenuTheme.track(), var4);
            var7 = MenuTheme.textTertiary().IllI1l1l1(MenuTheme.accent(), var4);
            var8 = MenuTheme.textSecondary().IllI1l1l1(MenuTheme.text(), var4);
      }

      if (!this.enabled) {
         var6 = var6.I1lllIIlIlll(0.5F);
         var7 = var7.I1lllIIlIlll(0.5F);
         var8 = var8.I1lllIIlIlll(0.5F);
      }

      if (this.style_R1 == MenuButton.Style.GHOST) {
         var1.drawRoundedRect(this.x, this.y, this.width, this.height, var5, var6);
      } else {
         MenuSurface.glow(var1, this.x, this.y, this.width, this.height, RADIUS, var6, 0.35F + var4 * 0.25F);
         var1.drawRoundedRect(this.x, this.y, this.width, this.height, var5, var6);
      }

      Font var9 = MenuTheme.medium(12.0F);
      boolean var10 = this.label != null && !this.label.isEmpty();
      float var11 = this.icon == null ? 0.0F : this.icon.width(12.0F);
      float var12 = var10 ? var9.width(this.label) : 0.0F;
      float var13 = var11 + var12 + (this.icon != null && var10 ? GAP : 0.0F);
      float var14 = this.x + (this.width - var13) / 2.0F;
      if (this.icon != null) {
         Font var15 = this.icon.font(12.0F);
         var1.drawText(var15, this.icon.glyph(), var14, this.y + (this.height - var15.height()) / 2.0F, var7);
         var14 += var11 + (var10 ? GAP : 0.0F);
      }

      if (var10) {
         var1.drawText(var9, this.label, var14, this.y + (this.height - var9.height()) / 2.0F, var8);
      }
   }

   public MenuButton.Style getStyle_R1() {
      return this.style_R1;
   }

   public enum Style {
      ACCENT,
      GHOST,
      DANGER;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
