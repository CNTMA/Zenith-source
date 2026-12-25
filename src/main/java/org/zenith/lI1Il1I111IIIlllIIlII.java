package org.zenith;

import net.minecraft.util.math.MathHelper;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.movement.Timer;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class lI1Il1I111IIIlllIIlII extends ll1lIl1II1IIl1l {
   private static final float I1ll1l11 = 26.0F;
   private static final float III1lIllIll1I1l11 = 26.0F;
   private static final float III11ll11IIIlI1I1lIII1Il1lIl = 2.0F;
   private static final float llIlIlllIl1lIIIl1IIl1IlI1ll = 76.0F;
   private final Animation lI1II11l11l1III1III = new Animation(200L, 0.0F, Ill111IlI11l.ClientTickEvent);
   private final Animation III1IIll1lIlIl1I1111lI = new Animation(180L, 0.0F, Ill111IlI11l.I1I11lIII111lIll1);
   private static final int __avt = 23070;

   public lI1Il1I111IIIlllIIlII(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
      this.width = 26.0F + GuiStyle.PADDING.intValue() * 2.0F + 76.0F;
      this.height = 26.0F;
   }

   @Override
   protected float l1l11I11l11l1Il11I1l() {
      if (__avt == 23070) {
         return this.lI1II11l11l1III1III.I1IlII1l1l1lll();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt == 23070) {
         Timer var2 = Timer.l111l1IlI11IllIllIl1I1IIl;
         boolean var3 = var2.isEnabled();
         float var4 = var2.IIllll1lll1();
         String var5 = "Timer";
         String var6 = Math.round(var4 * 100.0F) + "%";
         this.lI1II11l11l1III1III.II1Il11l111II11IIl(var3);
         if (!(this.lI1II11l11l1III1III.I1IlII1l1l1lll() <= 0.01F)) {
            ZenithStyle var7 = II1l11Il1IIlIlIIl.style();
            Font var8 = Fonts.NEW_ICONS.getFont(6.2F);
            Font var9 = Fonts.NEW_MEDIUM.getFont(5.5F);
            Font var10 = Fonts.NEW_SEMIBOLD.getFont(5.3F);
            float var11 = MathHelper.clamp(this.III1IIll1lIlIl1I1111lI.II1Il11l111II11IIl(var4), 0.0F, 1.0F);
            float var12 = var10.width(var6);
            float var13 = Math.max(18.0F, var12 + GuiStyle.PADDING.intValue() * 1.5F);
            float var14 = Math.max(76.0F, var9.width(var5) + GuiStyle.PADDING.intValue() + var13);
            this.width = 26.0F + GuiStyle.PADDING.intValue() * 2.0F + var14;
            this.height = 26.0F;
            float var15 = Interface.IlIll1l111II1I();
            float var16 = this.x + 26.0F + GuiStyle.PADDING.intValue();
            float var17 = this.x + this.width - GuiStyle.PADDING.intValue();
            float var18 = var17 - var13;
            float var19 = this.y + 8.0F;
            float var20 = 8.0F;
            float var21 = this.y + 7.5F;
            float var22 = var17 - var16;
            float var23 = this.y + this.height - 5.0F;
            var1.pushMatrix();
            II1l11Il1IIlIlIIl.l1I1IlllIlI(var1, this.x + this.width / 2.0F, this.y + this.height / 2.0F, this.lI1II11l11l1III1III.I1IlII1l1l1lll());
            II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, this.x, this.y, this.width, this.height);
            var1.drawRoundedRect(
               this.x,
               this.y,
               26.0F,
               this.height,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.lll11lIl1IlllI11lIlI1IlIlIIIIl(var15, var15),
               var7.getHeaderHudBackground().lI11lIl11Il11111llll()
            );
            var1.drawRoundedRect(
               var18,
               var21,
               var13,
               var20,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.4F),
               var7.getHeaderHudBackground().lI11lIl11Il11111llll()
            );
            String var24 = var2.getCategory().getIcon();
            var1.drawText(
               var8,
               var24,
               this.x + (26.0F - var8.width(var24)) / 2.0F,
               this.y + (this.height - var8.height()) / 2.0F,
               var7.getPrimaryColor().lI11lIl11Il11111llll()
            );
            var1.drawText(var9, var5, var16, var19, var7.getTextEnable().lI11lIl11Il11111llll());
            var1.drawText(var10, var6, var18 + (var13 - var12) / 2.0F, var21 + (var20 - var10.height()) / 2.0F, var7.getPrimaryColor().lI11lIl11Il11111llll());
            var1.drawRoundedRect(
               var16,
               var23,
               var22,
               2.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.6F),
               var7.getFieldBorder().lI11lIl11Il11111llll()
            );
            if (var11 > 0.0F) {
               var1.drawRoundedRect(
                  var16,
                  var23,
                  var22 * var11,
                  2.0F,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.6F),
                  var7.getPrimaryColor().lI11lIl11Il11111llll()
               );
            }

            var1.popMatrix();
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
