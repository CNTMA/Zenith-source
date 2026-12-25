package org.zenith.client.screens.override.main.component;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import org.joml.Matrix4f;
import org.zenith.Color;
import org.zenith.Ill111IlI11l;
import org.zenith.base.font.Font;
import org.zenith.client.screens.override.main.MenuIcon;
import org.zenith.client.screens.override.main.MenuSkin;
import org.zenith.client.screens.override.main.MenuSurface;
import org.zenith.client.screens.override.main.MenuTheme;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.MojangApi;
import org.zenith.utility.render.display.base.lIIl11l111lIIl1ll;

public final class MenuNavigationBar {
   public static final float HEIGHT = MenuSkin.HEADER_HEIGHT;
   private static final float GAP = MenuTheme.px(8.0F);
   private static final float ACTIVE_PADDING = MenuTheme.px(20.0F);
   private static final float ICON_LABEL_GAP = MenuTheme.px(8.0F);
   private static final float ICON_SIZE = 12.0F;
   private static final float LABEL_SIZE = 12.0F;
   private final List<MenuNavigationBar.Entry> entries = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean mouseClicked(double var1, double var3) {
      for (MenuNavigationBar.Entry var6 : this.entries) {
         if (var6.contains(var1, var3)) {
            var6.item.action().run();
            return true;
         }
      }

      return false;
   }

   public MojangApi boundsOf(int var1) {
      MenuNavigationBar.Entry var2 = this.entries.get(var1);
      return new MojangApi(var2.x, var2.y, var2.width, HEIGHT);
   }

   private static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public float measureWidth(int var1) {
      if (__avt == 23070) {
         float var2 = GAP * (this.entries.size() - 1);

         for (int var3 = 0; var3 < this.entries.size(); var3++) {
            MenuNavigationBar.Entry var4 = this.entries.get(var3);
            var2 += lerp(HEIGHT, this.activeWidth(var4.item), var3 == var1 ? 1.0F : var4.activity.I1IlII1l1l1lll());
         }

         return var2;
      } else {
         throw new IllegalStateException();
      }
   }

   public void render(Animation var1, float var2, float var3, float var4, float var5, int var6) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      for (int var7 = 0; var7 < this.entries.size(); var7++) {
         this.entries.get(var7).activity.II1Il11l111II11IIl(var7 == var6);
      }

      float var19 = GAP * (this.entries.size() - 1);

      for (MenuNavigationBar.Entry var9 : this.entries) {
         var19 += lerp(HEIGHT, this.activeWidth(var9.item), var9.activity.I1IlII1l1l1lll());
      }

      float var20 = var4 - var19 / 2.0F;
      Color var21 = MenuTheme.accent();

      for (MenuNavigationBar.Entry var11 : this.entries) {
         float var12 = var11.activity.I1IlII1l1l1lll();
         float var13 = this.activeWidth(var11.item);
         float var14 = lerp(HEIGHT, var13, var12);
         var11.x = var20;
         var11.y = var5;
         var11.width = var14;
         var11.hover.II1Il11l111II11IIl(var11.contains(var2, var3));
         float var15 = MenuSkin.radius(HEIGHT);
         II1Il11l111II11IIl var16 = II1Il11l111II11IIl.RenderScreenEvent(var15);
         Color var17 = MenuTheme.panel().IllI1l1l1(MenuTheme.plate(), var11.hover.I1IlII1l1l1lll() * (1.0F - var12));
         Color var18 = var17.IllI1l1l1(var21, var12);
         MenuSurface.blur(var1, var20, var5, var14, HEIGHT, var16, 1.0F - var12);
         if (var12 > 0.01F) {
            MenuSurface.glow(var1, var20, var5, var14, HEIGHT, var15, var21, 0.4F * var12);
         }

         var1.drawRoundedRect(var20, var5, var14, HEIGHT, var16, var18);
         this.drawContent(var1, var11, var13, var12, var21);
         var20 += var14 + GAP;
      }
   }

   private void drawContent(Animation var1, MenuNavigationBar.Entry var2, float var3, float var4, Color var5) {
      MenuIcon var6 = var2.item.icon();
      Font var7 = var6.font(12.0F);
      Font var8 = MenuTheme.medium(12.0F);
      String var9 = var2.item.label();
      float var10 = var6.width(12.0F);
      float var11 = var8.width(var9);
      float var12 = var2.x + (HEIGHT - var10) / 2.0F;
      float var13 = var10 + ICON_LABEL_GAP + var11;
      float var14 = var2.x + (var3 - var13) / 2.0F;
      float var15 = lerp(var12, var14, var4);
      Color var16 = MenuTheme.textTertiary().IllI1l1l1(var5, var2.hover.I1IlII1l1l1lll() * (1.0F - var4));
      Color var17 = var16.IllI1l1l1(MenuTheme.onAccent(), var4);
      var1.enableScissor(var2.x, var2.y, var2.x + var2.width, var2.y + HEIGHT);
      var1.drawText(var7, var6.glyph(), var15, var2.y + (HEIGHT - var7.height()) / 2.0F, var17);
      if (var4 > 0.01F) {
         var1.drawText(var8, var9, var15 + var10 + ICON_LABEL_GAP, var2.y + (HEIGHT - var8.height()) / 2.0F, MenuTheme.onAccent().I1lllIIlIlll(var4));
      }

      var1.disableScissor();
   }

   private float activeWidth(MenuNavigationBar.Item var1) {
      Font var2 = MenuTheme.medium(12.0F);
      return ACTIVE_PADDING * 2.0F + var1.icon().width(12.0F) + ICON_LABEL_GAP + var2.width(var1.label());
   }

   public MenuNavigationBar(List<MenuNavigationBar.Item> var1) {
      for (MenuNavigationBar.Item var3 : var1) {
         this.entries.add(new MenuNavigationBar.Entry(var3));
      }
   }

   public static final class Entry {
      private final MenuNavigationBar.Item item;
      private final org.zenith.Animation activity = new org.zenith.Animation(220L, Ill111IlI11l.Illl1IlIlI1Il11ll11);
      private final org.zenith.Animation hover = new org.zenith.Animation(160L, Ill111IlI11l.ll1I1II1Il);
      private float x;
      private float y;
      private float width;
      private static final int __avt = 23070;

      private Entry(MenuNavigationBar.Item var1) {
         this.item = var1;
      }

      private boolean contains(double var1, double var3) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return var1 >= this.x && var1 <= this.x + this.width && var3 >= this.y && var3 <= this.y + MenuNavigationBar.HEIGHT;
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class Item {
      private final MenuIcon icon;
      private final String labelKey;
      private final Runnable action;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public void action(Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, lIIl11l111lIIl1ll var9) {
      }

      public Item(MenuIcon var1, String var2, Runnable var3) {
         this.icon = var1;
         this.labelKey = var2;
         this.action = var3;
      }

      @Override
      public final String toString() {
         return "Item[" + "icon=" + this.icon + ", " + "labelKey=" + this.labelKey + ", " + "action=" + this.action + "]";
      }

      public String label() {
         if (__avt == 23070) {
            return MenuTheme.t(this.labelKey);
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
