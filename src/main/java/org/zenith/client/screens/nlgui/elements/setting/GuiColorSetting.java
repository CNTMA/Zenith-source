package org.zenith.client.screens.nlgui.elements.setting;

import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.ColorSetting;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.elements.ColorPicker;
import org.zenith.client.screens.nlgui.elements.api.GuiSetting;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;
import org.zenith.utility.render.display.base.lIIl11l111lIIl1ll;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public class GuiColorSetting extends GuiSetting<ColorSetting> {
   private static final float BOX_SIZE = 4.0F;
   private final ColorPicker picker;
   private final Animation animationExpanded = new Animation(200L, 0.0F, Ill111IlI11l.ClientTickEvent);
   private boolean expanded;
   private float pickerHeight;
   private MojangApi rowBounds;
   private MojangApi boxBounds;
   private static final int __avt = 23070;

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
      return this.expanded && this.picker.charTyped(var1, var2) ? true : super.charTyped(new CharInput(var1, var2));
   }

   @Override
   public boolean charTyped(CharInput var1) {
      return this.charTyped((char)var1.codepoint(), var1.modifiers());
   }

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6) {
      ZenithStyle var7 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var7 != null) {
         this.animationVisible.II1Il11l111II11IIl(this.setting.isVisible());
         var6 *= this.animationVisible.I1IlII1l1l1lll();
         float var8 = this.rowHeight();
         this.rowBounds = new MojangApi(var4, var5, this.width, var8);
         Font var9 = Fonts.NEW_MEDIUM.getFont(5.5F);
         Font var10 = Fonts.NEW_REGULAR.getFont(5.4F);
         float var11 = this.width / 1.4F - GuiStyle.PADDING.intValue();
         Color var12 = var7.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var13 = var7.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var14 = var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         this.drawDefault(var1, var2, var3, "x", this.setting.getName(), this.setting.getDescription(), var9, var10, var4, var5, var11, var12, var13, var14);
         this.boxBounds = new MojangApi(var4 + this.width - 4.0F, var5 + (var8 - 4.0F) / 2.0F, 4.0F, 4.0F);
         float var15 = 1.5F;
         Color var16 = this.setting.l1111IlIlIII1ll1I(var6);
         Color var17 = Color.Si.I1lllIIlIlll(var6);
         var1.drawRoundedBorder(
            this.boxBounds.WeatherRenderer() - var15,
            this.boxBounds.WeatherPresets() - var15,
            4.0F + var15 * 2.0F,
            4.0F + var15 * 2.0F,
            0.1F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
            var16
         );
         var1.drawRoundedRect(
            this.boxBounds.WeatherRenderer(),
            this.boxBounds.WeatherPresets(),
            4.0F,
            4.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
            lIIl11l111lIIl1ll.II1Il11l111II11IIl(var17, var16, var16, var17)
         );
         float var18 = this.animationExpanded.II1Il11l111II11IIl(this.expanded ? 1.0F : 0.0F);
         if (!(var18 <= 0.001F)) {
            float var19 = var5 + var8;
            this.pickerHeight = this.picker.height(this.width);
            float var20 = this.pickerHeight * var18;
            var1.enableScissor(var4, var19, var4 + this.width, var19 + var20);
            this.picker.render(var1, var2, var3, var4, var19, this.width, var6);
            var1.disableScissor();
         }
      }
   }

   @Override
   public void onMouseReleased(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      this.picker.onMouseReleased();
      super.onMouseReleased(var1, var3, var5);
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (this.expanded && this.picker.onMouseClicked(var1, var3, var5)) {
         return true;
      }

      if (this.rowBounds != null && this.rowBounds.contains(var1, var3)) {
         this.expanded = !this.expanded;
         if (!this.expanded) {
            this.picker.remember();
         }

         II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public float getHeight() {
      if (__avt == 23070) {
         return this.rowHeight() + this.pickerHeight * this.animationExpanded.I1IlII1l1l1lll();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      return this.keyPressed(var1.key(), var1.scancode(), var1.modifiers());
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      return this.expanded && this.picker.keyPressed(var1, var2, var3) ? true : super.keyPressed(new KeyInput(var1, var2, var3));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public GuiColorSetting(ColorSetting var1, float var2) {
      super(var2, var1);
      this.picker = new ColorPicker(var1);
      this.pickerHeight = this.picker.height(var2);
   }

   public GuiColorSetting(ColorSetting var1) {
      this(var1, 166.0F);
   }
}
