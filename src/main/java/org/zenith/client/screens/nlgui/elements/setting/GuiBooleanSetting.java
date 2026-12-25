package org.zenith.client.screens.nlgui.elements.setting;

import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.BooleanSetting;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.elements.api.GuiSetting;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public class GuiBooleanSetting extends GuiSetting<BooleanSetting> {
   private final Animation animationEnable = new Animation(200L, Ill111IlI11l.I1I11lIII111lIll1);
   private MojangApi bounds;
   private static final int __avt = 23070;

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6) {
      ZenithStyle var7 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var7 != null) {
         this.animationVisible.II1Il11l111II11IIl(this.setting.isVisible());
         var6 *= this.animationVisible.I1IlII1l1l1lll();
         Font var8 = Fonts.NEW_MEDIUM.getFont(5.5F);
         Font var9 = Fonts.NEW_REGULAR.getFont(5.4F);
         float var10 = this.width / 1.4F - GuiStyle.PADDING.intValue();
         Color var11 = var7.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var12 = var7.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var13 = var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         this.drawDefault(var1, var2, var3, "t", this.setting.getName(), this.setting.getDescription(), var8, var9, var4, var5, var10, var11, var12, var13);
         this.animationEnable.II1Il11l111II11IIl(this.setting.isEnabled());
         if (!this.isShort()) {
            float var14 = 6.0F;
            float var15 = 6.0F;
            this.bounds = new MojangApi(var4 + this.width - var14, var5 + (this.getHeight() - var15) / 2.0F, var14, var15);
            var1.drawRoundedRectBatched(
               this.bounds.WeatherRenderer(),
               this.bounds.WeatherPresets(),
               var14,
               var15,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
               var7.getFieldSurfaceBackground()
                  .lI11lIl11Il11111llll()
                  .I1lllIIlIlll(2.0F)
                  .IllI1l1l1(var7.getPrimaryColor().lI11lIl11Il11111llll(), this.animationEnable.I1IlII1l1l1lll())
                  .I1lllIIlIlll(var6)
            );
            var1.flushRoundedRects();
            var1.drawRoundedBorder(
               this.bounds.WeatherRenderer(),
               this.bounds.WeatherPresets(),
               var14,
               var15,
               -0.5F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
               var7.getFieldBorder().lI11lIl11Il11111llll().IllI1l1l1(Color.Sh, this.animationEnable.I1IlII1l1l1lll()).I1lllIIlIlll(var6)
            );
            Font var16 = Fonts.NEW_ICONS.getFont(4.0F);
            var1.drawText(
               var16,
               "<",
               this.bounds.WeatherRenderer() + 1.5F - 0.8F,
               this.bounds.WeatherPresets() + (var15 - var16.height()) / 2.0F,
               Color.Sh.IllI1l1l1(var7.getTextEnable().lI11lIl11Il11111llll(), this.animationEnable.I1IlII1l1l1lll()).I1lllIIlIlll(var6)
            );
         } else {
            float var19 = 12.0F;
            float var20 = 7.0F;
            float var21 = var4 + this.width - var19;
            this.bounds = new MojangApi(var21, var5 + (this.getHeight() - var20) / 2.0F, var19, var20);
            var1.drawRoundedRectBatched(
               var21,
               this.bounds.WeatherPresets(),
               var19,
               var20,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.5F),
               var7.getDisableActiveBg()
                  .lI11lIl11Il11111llll()
                  .IllI1l1l1(var7.getPrimaryColor().lI11lIl11Il11111llll(), this.animationEnable.I1IlII1l1l1lll())
                  .I1lllIIlIlll(var6)
            );
            float var17 = MathHelper.lerp(this.animationEnable.I1IlII1l1l1lll(), 1.0F, var19 - 1.0F - 5.0F);
            var1.drawRoundedRectBatched(
               var21 + var17,
               this.bounds.WeatherPresets() + 1.0F,
               5.0F,
               5.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F),
               var7.getTextTertiary()
                  .lI11lIl11Il11111llll()
                  .IllI1l1l1(var7.getTextEnable().lI11lIl11Il11111llll(), this.animationEnable.I1IlII1l1l1lll())
                  .I1lllIIlIlll(var6)
            );
            var1.flushRoundedRects();
         }
      }
   }

   public GuiBooleanSetting(BooleanSetting var1, float var2) {
      super(var2, var1);
   }

   public GuiBooleanSetting(BooleanSetting var1) {
      super(166.0F, var1);
   }

   @Override
   public String getName() {
      if (__avt == 23070) {
         return this.setting.getName();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (__avt == 23070) {
         if (this.bounds != null && this.bounds.contains(var1, var3)) {
            this.setting.toggle();
            II1Il11l111II11IIl.l1I1IlllIlI()
               .Animation()
               .II1Il11l111II11IIl(
                  this.setting.isEnabled()
                     ? II1Il11l111II11IIl.l1I1IlllIlI().Animation().IlI1l1IIlIlI1llI1IllI1II1
                     : II1Il11l111II11IIl.l1I1IlllIlI().Animation().ll1l1IlII
               );
            return true;
         } else {
            return false;
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
