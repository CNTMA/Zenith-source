package org.zenith.client.screens.override.main;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.style.ZenithStyle;

public final class MenuTheme {
   public static final float SCALE = 0.5F;
   private static final int __avt = 23070;

   public static Font regular(float var0) {
      return Fonts.NEW_REGULAR.getFont(px(var0));
   }

   public static Color accentSecondary() {
      return style().getSecondaryPrimaryColor().lI11lIl11Il11111llll();
   }

   public static Color panel() {
      return style().getHudBackground().lI11lIl11Il11111llll();
   }

   public static Color border() {
      return style().getFieldBorder().lI11lIl11Il11111llll();
   }

   private MenuTheme() {
   }

   public static List<String> wrap(Font var0, String var1, float var2) {
      ArrayList var3 = new ArrayList();
      if (var1 != null && !var1.isEmpty()) {
         if (var0.width(var1) <= var2) {
            var3.add(var1);
            return var3;
         }

         StringBuilder var4 = new StringBuilder();

         for (String var8 : var1.split(" ")) {
            String var9 = var4.isEmpty() ? var8 : var4 + " " + var8;
            if (var0.width(var9) > var2 && !var4.isEmpty()) {
               var3.add(var4.toString());
               var4 = new StringBuilder(var8);
            } else {
               var4 = new StringBuilder(var9);
            }
         }

         if (!var4.isEmpty()) {
            var3.add(var4.toString());
         }

         return var3;
      } else {
         return var3;
      }
   }

   public float track(float var1) {
      return 0.0F;
   }

   public static Color borderSubtle() {
      return border().I1lllIIlIlll(0.5F);
   }

   public static Color onAccent() {
      return Color.Sa;
   }

   public static Font icon(float var0) {
      return Fonts.NEW_ICONS.getFont(px(var0));
   }

   public static Color plate() {
      return style().getHeaderHudBackground().lI11lIl11Il11111llll();
   }

   public static Font medium(float var0) {
      return Fonts.NEW_MEDIUM.getFont(px(var0));
   }

   public static float snap(float var0) {
      Window var1 = MinecraftClient.getInstance().getWindow();
      if (var1 == null) {
         return var0;
      }

      double var2 = var1.getScaleFactor();
      return var2 <= 0.0 ? var0 : (float)(Math.round(var0 * var2) / var2);
   }

   public static Font semibold(float var0) {
      return Fonts.NEW_SEMIBOLD.getFont(px(var0));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static float px(float var0) {
      if (__avt == 23070) {
         return var0 * 0.5F;
      } else {
         throw new IllegalStateException();
      }
   }

   public static Color danger() {
      return style().getHeartIcon().lI11lIl11Il11111llll();
   }

   public static Font legacyIcon(float var0) {
      return Fonts.ICONS.getFont(px(var0));
   }

   public static Color track() {
      return style().getDisableActiveBg().lI11lIl11Il11111llll();
   }

   public static String t(String var0) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   public static Color text() {
      return style().getTextEnable().lI11lIl11Il11111llll();
   }

   public static Color accent() {
      return style().getPrimaryColor().lI11lIl11Il11111llll();
   }

   public static Color textSecondary() {
      return style().getTextSecondary().lI11lIl11Il11111llll();
   }

   public static ZenithStyle style() {
      return II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
   }

   public static Color textTertiary() {
      return style().getTextTertiary().lI11lIl11Il11111llll();
   }

   public static Color surface() {
      return style().getHudBackground().lI11lIl11Il11111llll();
   }
}
