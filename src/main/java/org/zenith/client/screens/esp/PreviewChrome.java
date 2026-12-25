package org.zenith.client.screens.esp;

import net.minecraft.client.MinecraftClient;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.render.WorldWeather;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.Animation;

final class PreviewChrome {
   private static final float CHIP_HEIGHT = 13.0F;
   private static final float CHIP_PAD = 5.0F;
   private static final float CHIP_DOT = 3.5F;
   private static final float CHIP_GAP = 3.5F;
   private static int clockMinute = -1;
   private static String clockText = "";
   private static final int __avt = __aetherealVaultGate();

   static String translate(String var0, String var1) {
      String var2 = II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
      return var2 != null && !var2.equals(var0) ? var2 : var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static void clock(Animation var0, float var1, float var2, float var3) {
   }

   static float chip(Animation var0, float var1, float var2, int var3, String var4, String var5, float var6) {
      if (__avt == 23070) {
         ZenithStyle var7 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         if (var7 != null && !(var6 <= 0.01F)) {
            Font var8 = Fonts.NEW_MEDIUM.getFont(5.0F);
            Font var9 = Fonts.NEW_REGULAR.getFont(4.3F);
            float var10 = var8.width(var4);
            float var11 = var5 == null ? 0.0F : var9.width(var5);
            float var12 = 12.0F + var10 + (var5 == null ? 0.0F : 8.2F + var11) + 5.0F;
            float var13 = 13.0F;
            org.zenith.utility.render.display.base.II1Il11l111II11IIl var14 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
               var13 / 2.0F
            );
            Color var15 = var7.getHudBackground().lI11lIl11Il11111llll();
            var0.drawRoundedRect(var1, var2, var12, var13, var14, var15.CosmeticsCatalog(Math.min(1.0F, 0.72F * var6)));
            var0.drawRoundedBorder(var1, var2, var12, var13, 0.5F, var14, var7.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var6 * 2.0F));
            float var16 = var2 + (var13 - 3.5F) / 2.0F;
            var0.drawRoundedRect(
               var1 + 5.0F,
               var16,
               3.5F,
               3.5F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.75F),
               new Color(0xFF000000 | var3).I1lllIIlIlll(var6)
            );
            float var17 = var1 + 5.0F + 3.5F + 3.5F;
            var0.drawText(var8, var4, var17, var2 + (var13 - var8.height()) / 2.0F, var7.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6));
            if (var5 != null) {
               float var18 = var17 + var10 + 3.5F;
               var0.drawRoundedRect(
                  var18,
                  var2 + (var13 - 1.2F) / 2.0F,
                  1.2F,
                  1.2F,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.6F),
                  var7.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
               );
               var0.drawText(
                  var9, var5, var18 + 1.2F + 3.5F, var2 + (var13 - var9.height()) / 2.0F, var7.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
               );
            }

            return var12;
         } else {
            return 0.0F;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   static void offChip(Animation var0, float var1, float var2, float var3) {
      if (__avt == 23070) {
         ZenithStyle var4 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         if (var4 != null && !(var3 <= 0.01F)) {
            Font var5 = Fonts.NEW_REGULAR.getFont(4.6F);
            String var6 = translate("esp.preview.disabled", "off");
            float var7 = var5.width(var6) + 10.0F;
            float var8 = var1 - var7 / 2.0F;
            org.zenith.utility.render.display.base.II1Il11l111II11IIl var9 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.5F);
            var0.drawRoundedRect(
               var8, var2, var7, 13.0F, var9, var4.getHudBackground().lI11lIl11Il11111llll().CosmeticsCatalog(Math.min(1.0F, 0.8F * var3))
            );
            var0.drawRoundedBorder(var8, var2, var7, 13.0F, 0.5F, var9, var4.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var3 * 2.0F));
            var0.drawText(var5, var6, var8 + 5.0F, var2 + (13.0F - var5.height()) / 2.0F, var4.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var3));
         }
      } else {
         throw new IllegalStateException();
      }
   }

   static float wrap(float var0) {
      float var1 = var0 % 24.0F;
      return var1 < 0.0F ? var1 + 24.0F : var1;
   }

   static String clock(float var0) {
      int var1 = Math.floorMod(Math.round(wrap(var0) * 60.0F), 1440);
      if (var1 != clockMinute) {
         clockMinute = var1;
         int var2 = var1 / 60;
         int var3 = var1 % 60;
         clockText = new String(new char[]{(char)(48 + var2 / 10), (char)(48 + var2 % 10), ':', (char)(48 + var3 / 10), (char)(48 + var3 % 10)});
      }

      return clockText;
   }

   static float clockNow() {
      float var0 = WorldWeather.mY.III1lI1lIllIIIl1I1111l1II();
      if (var0 != -1.0F) {
         return wrap(var0);
      } else {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1.world != null) {
            long var2 = Math.floorMod(var1.world.getTimeOfDay(), 24000L);
            return ((float)var2 / 1000.0F + 6.0F) % 24.0F;
         } else {
            return 12.0F;
         }
      }
   }

   private PreviewChrome() {
   }
}
