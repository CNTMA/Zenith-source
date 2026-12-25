package org.zenith.client.screens.nlgui.elements;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.ButtonSetting;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.ColorSetting;
import org.zenith.Il111IlI1lI1I1IIIl11lll11l1I;
import org.zenith.ListSetting;
import org.zenith.GroupSetting;
import org.zenith.NumberSetting;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.KeybindSetting;
import org.zenith.StringSetting;
import org.zenith.BooleanSetting;
import org.zenith.Setting;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.ModeSetting;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.elements.api.Element;
import org.zenith.client.screens.nlgui.elements.api.GuiSetting;
import org.zenith.client.screens.nlgui.elements.setting.GuiBooleanSetting;
import org.zenith.client.screens.nlgui.elements.setting.GuiButtonSetting;
import org.zenith.client.screens.nlgui.elements.setting.GuiColorSetting;
import org.zenith.client.screens.nlgui.elements.setting.GuiItemSelectSetting;
import org.zenith.client.screens.nlgui.elements.setting.GuiKeySetting;
import org.zenith.client.screens.nlgui.elements.setting.GuiModeSetting;
import org.zenith.client.screens.nlgui.elements.setting.GuiMultiBooleanSetting;
import org.zenith.client.screens.nlgui.elements.setting.GuiNumberSetting;
import org.zenith.client.screens.nlgui.elements.setting.GuiStringSetting;
import org.zenith.client.screens.nlgui.elements.setting.GuiWindowSetting;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;
import org.zenith.utility.render.display.base.lIIl11l111lIIl1ll;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public class GuiStyleElement extends Element {
   private static final float HEADER_HEIGHT = 23.0F;
   private static final int HEADER_SETTINGS_COUNT = 2;
   private final ZenithStyle style;
   private final Animation animationEnable = new Animation(200L, Ill111IlI11l.I1I11lIII111lIll1);
   private final Animation expandedAnimation = new Animation(200L, Ill111IlI11l.I1I11lIII111lIll1);
   private final Animation animationPosX = new Animation(150L, Ill111IlI11l.ClientTickEvent);
   private final Animation animationPosY = new Animation(150L, Ill111IlI11l.ClientTickEvent);
   private MojangApi bounds;
   private boolean expanded;
   private boolean animated = false;
   private boolean positionInitialized = false;
   private float lastX;
   private float lastY;
   private int lastIndex;
   private final List<GuiSetting<?>> settings = new ArrayList<>();
   private static final int __avt = 23070;

   public boolean onMousePriorityClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      boolean var6 = false;

      for (int var7 = 0; var7 < this.settings.size(); var7++) {
         GuiSetting var8 = this.settings.get(var7);
         if (var8.isVisible() && var8.onMousePriorityClicked(var1, var3, var5)) {
            var6 = true;
         }
      }

      return var6;
   }

   public boolean isEnable() {
      return II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle() == this.style;
   }

   @Override
   public boolean charTyped(char var1, int var2) {
      for (int var3 = 0; var3 < Math.min(2, this.settings.size()); var3++) {
         GuiSetting var4 = this.settings.get(var3);
         if (var4.isVisible() && var4.charTyped(var1, var2)) {
            return true;
         }
      }

      if (this.expandedAnimation.I1IlII1l1l1lll() <= 0.01F) {
         return super.charTyped(new CharInput(var1, var2));
      }

      for (int var5 = 2; var5 < this.settings.size(); var5++) {
         GuiSetting var6 = this.settings.get(var5);
         if (var6.isVisible() && var6.charTyped(var1, var2)) {
            return true;
         }
      }

      return super.charTyped(new CharInput(var1, var2));
   }

   public boolean hasSettings() {
      return !this.settings.isEmpty() && this.settings.stream().anyMatch(GuiSetting::isVisible);
   }

   @Override
   public float getWidth() {
      return 178.0F;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onMouseReleased(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      for (int var6 = 0; var6 < Math.min(2, this.settings.size()); var6++) {
         this.settings.get(var6).onMouseReleased(var1, var3, var5);
      }

      if (this.expandedAnimation.I1IlII1l1l1lll() <= 0.01F) {
         super.onMouseReleased(var1, var3, var5);
      } else {
         for (int var8 = 2; var8 < this.settings.size(); var8++) {
            GuiSetting var7 = this.settings.get(var8);
            var7.onMouseReleased(var1, var3, var5);
         }

         super.onMouseReleased(var1, var3, var5);
      }
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      return this.keyPressed(var1.key(), var1.scancode(), var1.modifiers());
   }

   @Override
   public float getHeight() {
      if (__avt == 23070) {
         this.expandedAnimation.II1Il11l111II11IIl(this.expanded);
         float var1 = this.expandedAnimation.I1IlII1l1l1lll();
         return 23.0F + this.getExpandedSettingsHeight() * var1;
      } else {
         throw new IllegalStateException();
      }
   }

   private void renderHeaderSettings(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6
   ) {
      float var7 = var6;
      float var8 = var4 + GuiStyle.PADDING * 2;
      float var9 = var5 + (23.0F - this.settings.getFirst().getHeight()) / 2.0F;
      var1.enableScissor(
         var4 + 150.0F, 0.0F, MinecraftClient.getInstance().getWindow().getScaledWidth(), MinecraftClient.getInstance().getWindow().getScaledHeight()
      );
      GuiSetting var10 = this.settings.get(0);
      var10.render(var1, var2, var3, var8 - 10.0F, var9, var7);
      var10 = this.settings.get(1);
      var10.render(var1, var2, var3, var8, var9, var7);
      var1.disableScissor();
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      for (int var9 = 0; var9 < Math.min(2, this.settings.size()); var9++) {
         GuiSetting var10 = this.settings.get(var9);
         if (var10.isVisible() && var10.onMousePriorityScroll(var1, var3, var5, var7)) {
            return true;
         }
      }

      if (this.expandedAnimation.I1IlII1l1l1lll() <= 0.01F) {
         return false;
      }

      boolean var12 = false;

      for (int var13 = 2; var13 < this.settings.size(); var13++) {
         GuiSetting var11 = this.settings.get(var13);
         if (var11.isVisible() && var11.onMousePriorityScroll(var1, var3, var5, var7)) {
            var12 = true;
         }
      }

      return var12;
   }

   @Override
   public boolean charTyped(CharInput var1) {
      return this.charTyped((char)var1.codepoint(), var1.modifiers());
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      for (int var6 = Math.min(2, this.settings.size()) - 1; var6 >= 0; var6--) {
         GuiSetting var7 = this.settings.get(var6);
         if (var7.isVisible() && var7.onMouseClicked(var1, var3, var5)) {
            return true;
         }
      }

      if (this.bounds != null && this.bounds.contains(var1, var3)) {
         if (var5 == ll1111Il1l1l1lII111.vZ) {
            II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().setCurrentStyle(this.style);
         } else if (var5 == ll1111Il1l1l1lII111.wa) {
            this.expanded = !this.expanded;
         }

         return true;
      } else {
         if (this.expandedAnimation.I1IlII1l1l1lll() <= 0.01F) {
            return false;
         }

         for (int var8 = 2; var8 < this.settings.size(); var8++) {
            GuiSetting var9 = this.settings.get(var8);
            if (var9.isVisible() && var9.onMouseClicked(var1, var3, var5)) {
               return true;
            }
         }

         return false;
      }
   }

   public boolean isPriority() {
      return this.expandedAnimation.I1IlII1l1l1lll() > 0.01F;
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      for (int var4 = 0; var4 < Math.min(2, this.settings.size()); var4++) {
         GuiSetting var5 = this.settings.get(var4);
         if (var5.isVisible() && var5.keyPressed(var1, var2, var3)) {
            return true;
         }
      }

      if (this.expandedAnimation.I1IlII1l1l1lll() <= 0.01F) {
         return super.keyPressed(new KeyInput(var1, var2, var3));
      }

      for (int var6 = 2; var6 < this.settings.size(); var6++) {
         GuiSetting var7 = this.settings.get(var6);
         if (var7.isVisible() && var7.keyPressed(var1, var2, var3)) {
            return true;
         }
      }

      return super.keyPressed(new KeyInput(var1, var2, var3));
   }

   @Override
   public String getName() {
      if (__avt == 23070) {
         return this.style.getName();
      } else {
         throw new IllegalStateException();
      }
   }

   private float getExpandedSettingsHeight() {
      if (!this.hasSettings()) {
         return 0.0F;
      }

      float var1 = 0.0F;
      int var2 = 0;

      for (int var3 = 2; var3 < this.settings.size(); var3++) {
         GuiSetting var4 = this.settings.get(var3);
         if (var4.isVisible()) {
            var1 += var4.getAnimHeight() + 6.0F * var4.getVisibleProgress();
            var2++;
         }
      }

      return var2 == 0 ? 0.0F : GuiStyle.PADDING * 2 + var1 - 6.0F + GuiStyle.PADDING * 2;
   }

   @Generated
   public ZenithStyle getStyle() {
      return this.style;
   }

   @Generated
   public void setPositionInitialized(boolean var1) {
      this.positionInitialized = var1;
   }

   public void renderPriority(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6) {
      this.expandedAnimation.II1Il11l111II11IIl(this.expanded);
      float var7 = this.expandedAnimation.I1IlII1l1l1lll();
      this.renderHeaderSettingsPriority(var1, var2, var3, var4, var5, var6);
      if (!(var7 <= 0.01F)) {
         float var8 = var5 + 23.0F;
         float var9 = this.getExpandedSettingsHeight() * var7;
         float var10 = var4 + GuiStyle.PADDING * 2;
         float var11 = var5 + 23.0F + GuiStyle.PADDING * 2;
         float var12 = GuiStyle.PADDING * 2;
         float var13 = (float)(MathHelper.lerp(this.animationEnable.I1IlII1l1l1lll(), 0.5, 1.0) * var6);

         for (int var14 = 2; var14 < this.settings.size(); var14++) {
            GuiSetting var15 = this.settings.get(var14);
            if (var15.isVisible()) {
               float var16 = var15.getAnimHeight() + 6.0F * var15.getVisibleProgress();
               float var17 = MathHelper.clamp((var9 - var12) / Math.max(var16, 1.0E-4F), 0.0F, 1.0F);
               var15.renderPriority(var1, var2, var3, var10, var11, var6, var13);
               var11 += var16;
               var12 += var16;
            }
         }
      }
   }

   private void renderHeaderSettingsPriority(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6
   ) {
      float var7 = (float)(MathHelper.lerp(this.animationEnable.I1IlII1l1l1lll(), 0.5, 1.0) * var6);
      float var8 = var4 + GuiStyle.PADDING * 2;
      float var9 = var5 + 8.0F;

      for (int var10 = 0; var10 < Math.min(2, this.settings.size()); var10++) {
         GuiSetting var11 = this.settings.get(var10);
         if (var11.isVisible()) {
            var11.renderPriority(var1, var2, var3, var8, var9, var6, var7);
         }
      }
   }

   public GuiStyleElement(ZenithStyle var1) {
      this.style = var1;
      float var2 = this.getWidth() - GuiStyle.PADDING * 4;

      for (Setting var4 : var1.getSettings()) {
         if (var4 instanceof NumberSetting var5) {
            this.settings.add(new GuiNumberSetting(var5, var2));
         } else if (var4 instanceof ModeSetting var6) {
            this.settings.add(new GuiModeSetting(var6, var2));
         } else if (var4 instanceof ListSetting var7) {
            this.settings.add(new GuiMultiBooleanSetting(var7, var2));
         } else if (var4 instanceof BooleanSetting var8) {
            this.settings.add(new GuiBooleanSetting(var8, var2));
         } else if (var4 instanceof ColorSetting var9) {
            this.settings.add(new GuiColorSetting(var9, var2));
         } else if (var4 instanceof ButtonSetting var10) {
            this.settings.add(new GuiButtonSetting(var10, var2));
         } else if (var4 instanceof Il111IlI1lI1I1IIIl11lll11l1I var11) {
            this.settings.add(new GuiItemSelectSetting(var11, var2));
         } else if (var4 instanceof KeybindSetting var12) {
            this.settings.add(new GuiKeySetting(var12, var2));
         } else if (var4 instanceof StringSetting var13) {
            this.settings.add(new GuiStringSetting(var13, var2));
         } else if (var4 instanceof GroupSetting var14) {
            this.settings.add(new GuiWindowSetting(var14, var2));
         }
      }
   }

   public void render(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6, int var7
   ) {
      if (!this.positionInitialized) {
         this.animationPosX.reset(var4);
         this.animationPosY.reset(var5);
         this.lastX = var4;
         this.lastY = var5;
         this.positionInitialized = true;
         this.lastIndex = var7;
      } else if ((var4 != this.lastX || var5 != this.lastY) && var7 != this.lastIndex) {
         this.animated = true;
         this.animationPosX.IllI1l1l1(var4);
         this.animationPosY.IllI1l1l1(var5);
         this.lastX = var4;
         this.lastY = var5;
      }

      if (this.animated) {
         var4 = this.animationPosX.II1Il11l111II11IIl(var4);
         var5 = this.animationPosY.II1Il11l111II11IIl(var5);
         if (this.animationPosX.isDone() && this.animationPosY.isDone()) {
            this.animated = false;
         }
      } else {
         this.animationPosX.reset(var4);
         this.animationPosY.reset(var5);
      }

      this.lastIndex = var7;
      ZenithStyle var8 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var8 != null) {
         this.expandedAnimation.II1Il11l111II11IIl(this.expanded);
         float var9 = this.expandedAnimation.I1IlII1l1l1lll();
         this.bounds = new MojangApi(var4, var5, this.getWidth(), 23.0F);
         this.animationEnable.II1Il11l111II11IIl(this.style == var8);
         float var10 = this.bounds.width();
         float var11 = this.getHeight();
         var1.drawRoundedRectBatched(
            var4,
            var5,
            var10,
            var11,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue()),
            var8.getSurfaceDisableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
         );
         var1.drawRoundedRectBatched(
            var4,
            var5,
            var10,
            23.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue()),
            var8.getHeaderDisableBackground()
               .lI11lIl11Il11111llll()
               .IllI1l1l1(var8.getSurfaceEnableBackground().lI11lIl11Il11111llll(), this.animationEnable.I1IlII1l1l1lll())
               .I1lllIIlIlll(var6)
         );
         var1.flushRoundedRects();
         float var12 = 0.5F;
         float var13 = 2.0F;
         float var14 = 4.0F;
         var1.enableScissor(var4 + var14, var5 + 23.0F - 2.0F, var4 + var10 - var14, var5 + 23.0F + 10.0F);
         var1.drawRoundedBorder(
            var4,
            var5,
            var10,
            23.0F,
            0.15F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue()),
            lIIl11l111lIIl1ll.II1Il11l111II11IIl(
               this.style.getPrimaryColor().l1111IlIlIII1ll1I(var6),
               this.style.getPrimaryColor().l1111IlIlIII1ll1I(var6),
               this.style.getSecondaryPrimaryColor().l1111IlIlIII1ll1I(var6),
               this.style.getSecondaryPrimaryColor().l1111IlIlIII1ll1I(var6)
            )
         );
         var1.disableScissor();
         var14 = var4 + GuiStyle.PADDING * 2 + MathHelper.lerp(this.animationEnable.I1IlII1l1l1lll(), 0, 5 + GuiStyle.PADDING);
         Font var15 = Fonts.NEW_MEDIUM.getFont(6.0F);
         Font var16 = Fonts.NEW_ICONS.getFont(6.0F);
         var1.drawText(
            var15,
            var15.clip(this.style.getName(), var4 + 150.0F - GuiStyle.PADDING.intValue() - var14),
            var14,
            var5 + (23.0F - var15.height()) / 2.0F,
            var8.getTextSecondary()
               .lI11lIl11Il11111llll()
               .IllI1l1l1(var8.getTextEnable().lI11lIl11Il11111llll(), this.animationEnable.I1IlII1l1l1lll())
               .I1lllIIlIlll(var6)
         );
         var1.drawText(
            var16,
            "`",
            var4 + GuiStyle.PADDING * 2,
            var5 + (23.0F - var16.height()) / 2.0F,
            Color.Sh.IllI1l1l1(var8.getPrimaryColor().lI11lIl11Il11111llll(), this.animationEnable.I1IlII1l1l1lll()).I1lllIIlIlll(var6)
         );
         this.renderHeaderSettings(var1, var2, var3, var4, var5, var6);

         try {
            if (var9 <= 0.01F) {
               return;
            }

            float var17 = var5 + 23.0F;
            float var18 = this.getExpandedSettingsHeight() * var9;
            float var19 = var4 + GuiStyle.PADDING * 2;
            float var20 = var5 + 23.0F + GuiStyle.PADDING * 2;
            float var21 = GuiStyle.PADDING * 2;
            float var22 = (float)(MathHelper.lerp(this.animationEnable.I1IlII1l1l1lll(), 0.5, 1.0) * var6);
            var1.enableScissor(var4, var17, var4 + var10, var17 + var18);

            for (int var23 = 2; var23 < this.settings.size(); var23++) {
               GuiSetting var24 = this.settings.get(var23);
               if (var24.isVisible()) {
                  float var25 = var24.getAnimHeight() + 6.0F * var24.getVisibleProgress();
                  float var26 = MathHelper.clamp((var18 - var21) / Math.max(var25, 1.0E-4F), 0.0F, 1.0F);
                  if (var26 > 0.0F) {
                     var24.render(var1, var2, var3, var19, var20, var22 * var26);
                  }

                  var20 += var25;
                  var21 += var25;
               }
            }

            var1.disableScissor();
         } catch (Exception var27) {
            var27.printStackTrace();
         }
      }
   }
}
