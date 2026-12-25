package org.zenith.client.screens.override.button;

import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Il11Il111I11lIl1I1I;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.client.screens.override.main.MainMenuBlurRenderer;
import org.zenith.utility.render.display.base.lIIl11l111lIIl1ll;

public class DefaultButton extends ButtonScreen {
   private final Animation hoverAnimation = new Animation(300L, Ill111IlI11l.I1I11lIII111lIll1);
   private final String name;
   private final String icon;
   private final Runnable onClick;
   private final MainMenuBlurRenderer blurRenderer;
   private static final int __avt = 23070;

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5) {
      if (__avt == 23070) {
         super.render(var1, var2, var3, var4, var5);
         ZenithStyle var6 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         this.hoverAnimation.II1Il11l111II11IIl(this.bounds.contains(var2, var3));
         Il11Il111I11lIl1I1I.II1Il11l111II11IIl(
            l11llIIll11l11I1IIllIll1.l1lll11l1l(var1),
            var4,
            var5,
            this.getWidth(),
            this.getHeight(),
            10,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F),
            lIIl11l111lIIl1ll.IIlIlll11I1III1IIlIl111111ll(
               Color.Sh.IllI1l1l1(Color.Sa.I1lllIIlIlll(0.2F), this.hoverAnimation.I1IlII1l1l1lll())
            )
         );
         this.blurRenderer
            .render(
               l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
               var4,
               var5,
               this.getWidth(),
               this.getHeight(),
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F),
               Color.Sa
            );
         var1.drawRoundedRect(
            var4,
            var5,
            this.getWidth(),
            this.getHeight(),
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F),
            var6.getFieldSurfaceBackground().lI11lIl11Il11111llll()
         );
         var1.drawRoundedBorder(
            var4,
            var5,
            this.getWidth(),
            this.getHeight(),
            -0.1F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F),
            var6.getFieldBorder().lI11lIl11Il11111llll()
         );
         Font var7 = Fonts.NEW_MEDIUM.getFont(6.0F);
         Font var8 = Fonts.ICONS.getFont(6.0F);
         float var9 = 4.0F;
         float var10 = var8.width(this.icon);
         float var11 = var7.width(this.name);
         float var12 = var11;
         float var13 = var4 + (this.getWidth() - var12) / 2.0F;
         float var14 = var5 + (this.getHeight() - var7.height()) / 2.0F;
         float var15 = var5 + (this.getHeight() - var8.height()) / 2.0F;
         if (!this.name.equals("Exit")) {
            var1.drawText(
               var8,
               this.icon,
               var4 + 25.0F,
               var15,
               var6.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var6.getPrimaryColor().lI11lIl11Il11111llll(), this.hoverAnimation.I1IlII1l1l1lll())
            );
         }

         var1.drawText(
            var7,
            this.name,
            var13,
            var14,
            var6.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(var6.getTextEnable().lI11lIl11Il11111llll(), this.hoverAnimation.I1IlII1l1l1lll())
         );
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void onClick(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (__avt == 23070) {
         this.onClick.run();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public DefaultButton(String var1, String var2, float var3, float var4, Runnable var5, MainMenuBlurRenderer var6) {
      super(var3, var4);
      this.name = var1;
      this.icon = var2;
      this.onClick = var5;
      this.blurRenderer = var6;
   }
}
