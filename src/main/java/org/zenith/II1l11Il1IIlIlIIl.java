package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.List;
import net.minecraft.item.ItemStack;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public final class II1l11Il1IIlIlIIl {
   public static final float lIIIIl1I1Il1llI11Illllll1I = 20.0F;
   public static final float I1l11IlIIIIII1ll1IIlII1l1IIl1 = 14.0F;
   public static final float ll111lIlI11lll1I1l = 3.5F;
   public static final float llI1IIllIlIIIII1llI111I1II11 = 13.0F;
   public static final float llI1IIl111IIll1l1II1l11I1Ill = 10.0F;
   public static final float llIIll1IIIIIlII1Il1ll1llI1IIl = 6.0F;
   public static final float ll1Ill1III1IllII11 = GuiStyle.PADDING.intValue() * 1.5F;
   public static final String l1I11lIIll1Il1l = "m";
   public static final float Il1IIl11IIIIlII1 = 22.0F;
   public static final float I1l11IIIlllI1IIllll1Il1IIIIl1 = 17.0F;
   private static final float lllIII1III1l1Ill1 = 2.0F;
   private static final int __avt = __aetherealVaultGate();

   public static Font l1l1I1lII111II11I1I() {
      return Fonts.NEW_ICONS.getFont(5.0F);
   }

   public static void II1Il11l111II11IIl(CustomDrawContext var0, float var1, float var2, float var3, String var4, String var5) {
      ZenithStyle var6 = style();
      Font var7 = l1lllI1II1lll1();
      Font var8 = l1I1I1l1ll1lI1l11IlIllllIIll();
      float var9 = var2 + 3.5F;
      var0.drawRoundedRect(
         var1 + 3.5F,
         var9,
         13.0F,
         13.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.9F),
         var6.getPrimaryColor().lI11lIl11Il11111llll()
      );
      II1Il11l111II11IIl(var0, var7, var4, var1 + 3.5F, var9, 13.0F, Color.Sa);
      float var10 = II1Il11l111II11IIl(var0, var1 + 3.5F + 13.0F, var2, 20.0F);
      var0.drawText(var8, var5, var10, var2 + (20.0F - var8.height()) / 2.0F, var6.getTextEnable().lI11lIl11Il11111llll());
      var0.drawText(var7, "m", var1 + var3 - 6.0F - var7.width("m"), var2 + (20.0F - var7.height()) / 2.0F, var6.getTextTertiary().lI11lIl11Il11111llll());
   }

   public static float l1IIlIlI1111llIl1III11l1ll11() {
      return 16.0F + dividerWidth();
   }

   public static void l1I1IlllIlI(CustomDrawContext var0, float var1, float var2, String var3) {
      Font var4 = nameFont();
      var0.drawText(var4, var3, var1, var2 + (14.0F - var4.height()) / 2.0F, style().getTextEnable().lI11lIl11Il11111llll());
   }

   public static float lII1lll1Il1I11l() {
      return 7.0F;
   }

   public static float II1Il11l111II11IIl(CustomDrawContext var0, float var1, float var2, String var3) {
      II1Il11l111II11IIl(var0, var1, var2);
      II1Il11l111II11IIl(var0, l1lllI1II1lll1(), var3, lI1lIIlIIll1(var1), Il11lIIlI111Il(var2), 10.0F, style().getPrimaryColor().lI11lIl11Il11111llll());
      return ll1lII1l1I1IlIl1II1(var1);
   }

   public static void II1Il11l111II11IIl(CustomDrawContext var0, float var1, float var2, float var3, String var4, int var5) {
      ZenithStyle var6 = style();
      Font var7 = Fonts.NEW_MEDIUM.getFont(5.0F);
      float var8 = lII1lll1Il1I11l();
      var0.drawText(var7, var4, var1 + 6.0F, var2 + (var8 - var7.height()) / 2.0F, var6.getTextTertiary().lI11lIl11Il11111llll());
      String var9 = String.valueOf(var5);
      var0.drawText(var7, var9, var1 + var3 - 6.0F - var7.width(var9), var2 + (var8 - var7.height()) / 2.0F, var6.getTextTertiary().lI11lIl11Il11111llll());
   }

   public static void II1Il11l111II11IIl(CustomDrawContext var0, ItemStack var1, float var2, float var3) {
      var0.pushMatrix();
      var0.getMatrices().translate((float)(var2 + 4.6), (float)(var3 + 4.6));
      var0.getMatrices().scale(0.8F, 0.8F);
      var0.drawItem(var1, 0, 0);
      var0.drawItemBar(var1, 0, 0);
      var0.drawCooldownProgress(var1, 0, 0);
      var0.popMatrix();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void II1Il11l111II11IIl(CustomDrawContext var0, float var1, float var2, List<II1l11Il1IIlIlIIl.II1Il11l111II11IIl> var3) {
      if (!var3.isEmpty()) {
         ZenithStyle var4 = style();
         Font var5 = l1l1I1lII111II11I1I();
         Font var6 = l1ll1ll1IIIIlIII1ll111lI1();
         Font var7 = IIIllI11Il1l1l1();
         Color var8 = var4.getPrimaryColor().lI11lIl11Il11111llll();
         Color var9 = var4.getTextEnable().lI11lIl11Il11111llll();
         Color var10 = var4.getTextTertiary().lI11lIl11Il11111llll();
         II1Il11l111II11IIl(var0, var1, var2, CloudAvatarApi(var3), 17.0F);
         float var11 = var1 + 6.0F;

         for (int var12 = 0; var12 < var3.size(); var12++) {
            if (var12 > 0) {
               var11 = II1Il11l111II11IIl(var0, var11, var2, 17.0F);
            }

            II1l11Il1IIlIlIIl.II1Il11l111II11IIl var13 = (II1l11Il1IIlIlIIl.II1Il11l111II11IIl)var3.get(var12);
            var0.drawText(var5, var13.I1IlII1l1II1lI(), var11, var2 + (17.0F - var5.height()) / 2.0F, var8);
            var11 += var5.width(var13.I1IlII1l1II1lI()) + 2.0F;

            for (II1l11Il1IIlIlIIl.l1I1IlllIlI var15 : var13.lIllIll1IIlIl1lllIIl1IlIll11ll()) {
               Font var16 = var15.II111lllllI1llllI11Ill1lIl() ? var7 : var6;
               Color var17 = var15.II111lllllI1llllI11Ill1lIl() ? var10 : var9;
               var0.drawText(var16, var15.text(), var11, var2 + (17.0F - var16.height()) / 2.0F, var17);
               var11 += var16.width(var15.text());
            }
         }
      }
   }

   public static float II1Il11l111II11IIl(CustomDrawContext var0, float var1, float var2, float var3, String var4) {
      ZenithStyle var5 = style();
      Font var6 = I1IlIIl1lll1IlIlI();
      float var7 = var6.width(var4);
      float var8 = llIll1lI1llIIIlIII1I(var4);
      float var9 = var1 + var3 - 6.0F - var8;
      float var10 = var2 + 2.0F;
      var0.drawRoundedRect(
         var9,
         var10,
         var8,
         10.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
         var5.getHeaderHudBackground().lI11lIl11Il11111llll()
      );
      var0.drawText(var6, var4, var9 + (var8 - var7) / 2.0F, var10 + (10.0F - var6.height()) / 2.0F, var5.getTextEnable().lI11lIl11Il11111llll());
      return var9;
   }

   public static float lI1lIIlIIll1(float var0) {
      return var0 + 6.0F;
   }

   public static Font I1IlIIl1lll1IlIlI() {
      return Fonts.NEW_SEMIBOLD.getFont(5.4F);
   }

   public static Font IIIllI11Il1l1l1() {
      return Fonts.NEW_REGULAR.getFont(5.4F);
   }

   public static Font l1I1I1l1ll1lI1l11IlIllllIIll() {
      return Fonts.NEW_MEDIUM.getFont(6.0F);
   }

   public static float l1II1IIlII1I11lIll1lll(String var0) {
      return GuiStyle.PADDING.intValue() / 2.0F
         + I1IlIIl1lll1IlIlI().width(var0)
         + GuiStyle.PADDING.intValue() / 2.0F
         + 8.0F
         + GuiStyle.PADDING.intValue() / 2.0F;
   }

   public static float II1Il11I11lIlII1I1l11lIlIIl1l(String var0, String var1) {
      return l1IIlIlI1111llIl1III11l1ll11() + nameFont().width(var0) + ll1Ill1III1IllII11 + llIll1lI1llIIIlIII1I(var1) + 6.0F;
   }

   public static float II1Il11l111II11IIl(CustomDrawContext var0, float var1, float var2) {
      var0.drawRoundedRect(
         lI1lIIlIIll1(var1),
         Il11lIIlI111Il(var2),
         10.0F,
         10.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
         style().getHeaderHudBackground().lI11lIl11Il11111llll()
      );
      return II1Il11l111II11IIl(var0, var1 + 6.0F + 10.0F, var2, 14.0F);
   }

   public static Font II1Il11l111II11IIl() {
      return null;
   }

   public static void II1Il11l111II11IIl(CustomDrawContext var0, Font var1, String var2, float var3, float var4, float var5, Color var6) {
      float[] var7 = var1.inkBounds(var2);
      if (var7 == null) {
         var0.drawText(var1, var2, var3 + (var5 - var1.width(var2)) / 2.0F, var4 + (var5 - var1.height()) / 2.0F, var6);
      } else {
         float var8 = var3 + (var5 - var7[0]) / 2.0F;
         float var9 = var4 + (var5 - var7[1]) / 2.0F - var1.baseline() + var7[2];
         var0.drawText(var1, var2, var8, var9, var6);
      }
   }

   public static float II1Il11l111II11IIl(CustomDrawContext var0, float var1, float var2, float var3) {
      float var4 = var3 * 0.45F;
      var0.drawRect(var1 + ll1Ill1III1IllII11, var2 + (var3 - var4) / 2.0F, 1.0F, var4, style().getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(0.45F));
      return var1 + dividerWidth();
   }

   public static float CloudAvatarApi(List<II1l11Il1IIlIlIIl.II1Il11l111II11IIl> var0) {
      if (var0.isEmpty()) {
         return 0.0F;
      }

      float var1 = 12.0F;

      for (int var2 = 0; var2 < var0.size(); var2++) {
         var1 += II1Il11l111II11IIl((II1l11Il1IIlIlIIl.II1Il11l111II11IIl)var0.get(var2));
         if (var2 > 0) {
            var1 += dividerWidth();
         }
      }

      return var1;
   }

   public static Font l1lllI1II1lll1() {
      if (__avt == 23070) {
         return Fonts.NEW_ICONS.getFont(5.5F);
      } else {
         throw new IllegalStateException();
      }
   }

   public static float II1Il11l111II11IIl(II1l11Il1IIlIlIIl.II1Il11l111II11IIl var0) {
      float var1 = l1l1I1lII111II11I1I().width(var0.I1IlII1l1II1lI()) + 2.0F;

      for (II1l11Il1IIlIlIIl.l1I1IlllIlI var3 : var0.lIllIll1IIlIl1lllIIl1IlIll11ll()) {
         var1 += (var3.II111lllllI1llllI11Ill1lIl() ? IIIllI11Il1l1l1() : l1ll1ll1IIIIlIII1ll111lI1()).width(var3.text());
      }

      return var1;
   }

   public static float Il11lIIlI111Il(float var0) {
      return var0 + 2.0F;
   }

   public static Font l1ll1ll1IIIIlIII1ll111lI1() {
      return Fonts.NEW_MEDIUM.getFont(6.0F);
   }

   public static Font nameFont() {
      return Fonts.NEW_MEDIUM.getFont(5.6F);
   }

   public static void II1Il11l111II11IIl(CustomDrawContext var0, float var1, float var2, float var3, float var4) {
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var5 = IlIIlll1();
      var0.drawBlurHud(var1, var2, var3, var4, 21.0F, var5, Color.Sa);
      var0.drawRoundedRect(var1, var2, var3, var4, var5, style().getHudBackground().lI11lIl11Il11111llll().I1lllIIlIlll(Interface.hr.Il11IIlIIIIllIl()));
   }

   public static float I1lll11Il1l1lIllIll(String var0, String var1) {
      return 16.5F + dividerWidth() + l1I1I1l1ll1lI1l11IlIllllIIll().width(var1) + ll1Ill1III1IllII11 + l1lllI1II1lll1().width("m") + 6.0F;
   }

   public static float dividerWidth() {
      return ll1Ill1III1IllII11 * 2.0F + 1.0F;
   }

   public static float StoreManager(String var0, String var1) {
      return l1IIlIlI1111llIl1III11l1ll11() + nameFont().width(var0) + ll1Ill1III1IllII11 + l1II1IIlII1I11lIll1lll(var1) + 6.0F;
   }

   public static org.zenith.utility.render.display.base.II1Il11l111II11IIl IlIIlll1() {
      return org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(Interface.IlIll1l111II1I());
   }

   public static float II1Il11l111II11IIl(CustomDrawContext var0, float var1, float var2, float var3, String var4, float var5) {
      ZenithStyle var6 = style();
      Font var7 = I1IlIIl1lll1IlIlI();
      float var8 = l1II1IIlII1I11lIll1lll(var4);
      float var9 = var1 + var3 - 6.0F - var8;
      float var10 = Il11lIIlI111Il(var2);
      float var11 = 8.0F;
      float var12 = var9 + var8 - GuiStyle.PADDING.intValue() / 2.0F - var11;
      float var13 = var10 + (10.0F - var11) / 2.0F;
      var0.drawRoundedRect(
         var9,
         var10,
         var8,
         10.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
         var6.getHeaderHudBackground().lI11lIl11Il11111llll()
      );
      var0.drawText(var7, var4, var9 + GuiStyle.PADDING.intValue() / 2.0F, var10 + (10.0F - var7.height()) / 2.0F, var6.getTextEnable().lI11lIl11Il11111llll());
      var0.drawArcBorder(var12, var13, var11, var11, 1.0F, 360.0F, 0.5F, var6.getFieldBorder().lI11lIl11Il11111llll());
      var0.drawArcBorder(var12, var13, var11, var11, 1.0F, 360.0F * var5, 0.5F, var6.getPrimaryColor().lI11lIl11Il11111llll());
      return var9;
   }

   private II1l11Il1IIlIlIIl() {
   }

   public static void l1I1IlllIlI(CustomDrawContext var0, float var1, float var2, float var3) {
      var0.getMatrices().translate(var1, var2);
      var0.getMatrices().scale(var3, var3);
      var0.getMatrices().translate(-var1, -var2);
   }

   public static float ll1lII1l1I1IlIl1II1(float var0) {
      return var0 + l1IIlIlI1111llIl1III11l1ll11();
   }

   public static ZenithStyle style() {
      if (__avt == 23070) {
         return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      } else {
         throw new IllegalStateException();
      }
   }

   public static float llIll1lI1llIIIlIII1I(String var0) {
      return Math.max(10.0F, I1IlIIl1lll1IlIlI().width(var0) + GuiStyle.PADDING.intValue());
   }

   public static final class II1Il11l111II11IIl {
      private final String llIIlIIIl1111III;
      private final List<II1l11Il1IIlIlIIl.l1I1IlllIlI> ll1lIIll11II1I1IllIII1I1I;
      private static final int __avt = 23070;

      public static II1l11Il1IIlIlIIl.l1I1IlllIlI I1l1II1IIl111IIlI1ll1l111II(String var0) {
         if (__avt == 23070) {
            return new II1l11Il1IIlIlIIl.l1I1IlllIlI(var0, false);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String I1IlII1l1II1lI() {
         return this.llIIlIIIl1111III;
      }

      public static II1l11Il1IIlIlIIl.II1Il11l111II11IIl l1IIl11lI(String var0, String var1, String var2) {
         return new II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var0, List.of(I1l1II1IIl111IIlI1ll1l111II(var1), lllIlIlI1lI1111l(var2)));
      }

      public List<II1l11Il1IIlIlIIl.l1I1IlllIlI> lIllIll1IIlIl1lllIIl1IlIll11ll() {
         return this.ll1lIIll11II1I1IllIII1I1I;
      }

      public II1Il11l111II11IIl(String var1, List<II1l11Il1IIlIlIIl.l1I1IlllIlI> var2) {
         this.llIIlIIIl1111III = var1;
         this.ll1lIIll11II1I1IllIII1I1I = var2;
      }

      public static II1l11Il1IIlIlIIl.l1I1IlllIlI lllIlIlI1lI1111l(String var0) {
         if (__avt == 23070) {
            return new II1l11Il1IIlIlIIl.l1I1IlllIlI(var0, true);
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class l1I1IlllIlI {
      private final String lII11lI11Ill;
      private final boolean l1I11l1lIIII;
      private static final int __avt = 23070;

      public l1I1IlllIlI(String var1, boolean var2) {
         this.lII11lI11Ill = var1;
         this.l1I11l1lIIII = var2;
      }

      public String text() {
         return this.lII11lI11Ill;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "text=" + this.lII11lI11Ill + ", " + "suffix=" + this.l1I11l1lIIII + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean II111lllllI1llllI11Ill1lIl() {
         return this.l1I11l1lIIII;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lII11lI11Ill, this.l1I11l1lIIII);
      }
   }
}
