package org.zenith.client.screens.nlgui.elements.setting;

import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.math.Vector2f;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.TextBox;
import org.zenith.StringSetting;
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
public class GuiStringSetting extends GuiSetting<StringSetting> {
   private final Animation focusAnimation = new Animation(200L, Ill111IlI11l.ClientTickEvent);
   private MojangApi bounds;
   private TextBox textBox;
   private static final int __avt = 23070;

   @Override
   public float getHeight() {
      return 14.0F;
   }

   public GuiStringSetting(StringSetting var1) {
      super(166.0F, var1);
   }

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6) {
      ZenithStyle var7 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var7 != null) {
         this.animationVisible.II1Il11l111II11IIl(this.setting.isVisible());
         var6 *= this.animationVisible.I1IlII1l1l1lll();
         TextBox var8 = this.getBox();
         if (!var8.isSelected()) {
            var8.setText(this.setting.getValue());
            var8.llIl1l1lII1IllIIlI1(this.setting.getValue().length());
         }

         Font var9 = Fonts.NEW_MEDIUM.getFont(5.5F);
         Font var10 = Fonts.NEW_REGULAR.getFont(5.4F);
         float var11 = this.width / 2.0F - GuiStyle.PADDING.intValue();
         Color var12 = var7.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var13 = var7.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var14 = var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         this.drawDefault(var1, var2, var3, "M", this.setting.getName(), this.setting.getDescription(), var9, var10, var4, var5, var11, var12, var13, var14);
         float var15 = this.width / 2.0F;
         float var16 = this.getHeight();
         this.bounds = new MojangApi(var4 + this.width - var15, var5 + (this.getHeight() - var16) / 2.0F, var15, var16);
         this.focusAnimation.II1Il11l111II11IIl(var8.isSelected() || this.bounds.contains(var2, var3));
         var1.drawRoundedRect(
            this.bounds.WeatherRenderer(),
            this.bounds.WeatherPresets(),
            var15,
            var16,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 2.0F),
            var7.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
         );
         var1.drawRoundedBorder(
            this.bounds.WeatherRenderer(),
            this.bounds.WeatherPresets(),
            var15,
            var16,
            0.1F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 2.0F),
            var7.getFieldBorder()
               .lI11lIl11Il11111llll()
               .IllI1l1l1(var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(0.5F), this.focusAnimation.I1IlII1l1l1lll())
               .I1lllIIlIlll(var6)
         );
         Font var17 = Fonts.NEW_MEDIUM.getFont(5.3F);
         var8.II1Il11l111II11IIl(var17);
         var8.setWidth(var15 - GuiStyle.PADDING.intValue() * 2.0F);
         var8.setMaxLength(this.setting.lllII11l1I1().IlII1I1Ill1IIlll111I1Il11lI1I());
         var8.IIIlI11l111Il1ll1I1l1I1lllll(this.setting.lIIIII1I1I1I1I11I11l1());
         var8.l1l11lll1IIIlll11I1IIlI(II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(this.setting.Il1l1l1lIll11Il111IlIIlIIll()));
         var8.II1Il11l111II11IIl(
            var1,
            this.bounds.WeatherRenderer() + GuiStyle.PADDING.intValue(),
            this.bounds.WeatherPresets() + (var16 - var17.height()) / 2.0F,
            var7.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6),
            var7.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
         );
      }
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      TextBox var4 = this.getBox();
      if (var4.isSelected()) {
         if (var1 == 257) {
            this.setting.l1Illl11lI1l11I1lI1llII1l11I1(var4.getText());
            var4.I1lIl1II11ll111l1lI1Il(false);
            return true;
         }

         if (var1 == 256) {
            var4.I1lIl1II11ll111l1lI1Il(false);
            return true;
         }
      }

      boolean var5 = var4.keyPressed(var1, var2, var3);
      this.pushLive(var4);
      return var5;
   }

   private TextBox getBox() {
      if (this.textBox == null) {
         this.textBox = new TextBox(new Vector2f(0.0F, 0.0F), Fonts.NEW_MEDIUM.getFont(5.3F), this.setting.Il1l1l1lIll11Il111IlIIlIIll(), 40.0F);
      }

      return this.textBox;
   }

   public GuiStringSetting(StringSetting var1, float var2) {
      super(var2, var1);
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      return this.keyPressed(var1.key(), var1.scancode(), var1.modifiers());
   }

   public void charTyped(StringSetting var1) {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (__avt == 23070) {
         if (this.bounds != null && this.bounds.contains(var1, var3) && var5 == ll1111Il1l1l1lII111.vZ) {
            this.getBox().I1lIl1II11ll111l1lI1Il(true);
            return true;
         }

         if (!this.getBox().onMouseClicked(var1, var3, var5)) {
            this.setting.l1Illl11lI1l11I1lI1llII1l11I1(this.getBox().getText());
         }

         return false;
      } else {
         throw new IllegalStateException();
      }
   }

   private void pushLive(TextBox var1) {
      if (this.setting.isLive()) {
         this.setting.l1Illl11lI1l11I1lI1llII1l11I1(var1.getText());
      }
   }

   @Override
   public boolean charTyped(CharInput var1) {
      return this.charTyped((char)var1.codepoint(), var1.modifiers());
   }

   @Override
   public String getName() {
      if (__avt == 23070) {
         return this.setting.getName();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public boolean charTyped(char var1, int var2) {
      TextBox var3 = this.getBox();
      boolean var4 = var3.charTyped(var1, var2);
      this.pushLive(var3);
      return var4;
   }
}
