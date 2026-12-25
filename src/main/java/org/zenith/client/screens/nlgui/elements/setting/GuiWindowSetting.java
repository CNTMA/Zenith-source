package org.zenith.client.screens.nlgui.elements.setting;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.input.KeyInput;
import org.zenith.Color;
import org.zenith.ButtonSetting;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.ColorSetting;
import org.zenith.Il111IlI1lI1I1IIIl11lll11l1I;
import org.zenith.ListSetting;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.GroupSetting;
import org.zenith.NumberSetting;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.KeybindSetting;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.StringSetting;
import org.zenith.BooleanSetting;
import org.zenith.Setting;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.ModeSetting;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.elements.api.GuiSetting;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public class GuiWindowSetting extends GuiSetting<GroupSetting> {
   private final Animation animationExpanded = new Animation(200L, Ill111IlI11l.ClientTickEvent);
   private final List<GuiSetting<?>> renderableSettings = new ArrayList<>();
   private MojangApi bounds;
   private MojangApi rectBounds;
   private MojangApi exitBounds;
   private boolean expanded;
   private static final int __avt = 23070;

   @Generated
   public void setExpanded(boolean var1) {
      this.expanded = var1;
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      for (GuiSetting var5 : this.renderableSettings) {
         if (var5.isVisible() && var5.keyPressed(var1, var2, var3)) {
            return true;
         }
      }

      return super.keyPressed(new KeyInput(var1, var2, var3));
   }

   @Override
   public boolean onMousePriorityScroll(double var1, double var3, double var5, double var7) {
      if (!this.expanded) {
         return false;
      }

      this.expanded = false;

      for (GuiSetting var10 : this.renderableSettings) {
         if (var10.isVisible() && var10.onMousePriorityScroll(var1, var3, var5, var7)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (__avt == 23070) {
         if (this.bounds != null && this.bounds.contains(var1, var3)) {
            if (this.animationExpanded.ll1lI11I11l1Il1II() == 0.0F) {
               this.expanded = true;
            } else {
               this.expanded = false;
            }

            return true;
         } else {
            return this.expanded;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void renderPriority(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6, float var7
   ) {
      this.animationExpanded.II1Il11l111II11IIl(this.expanded);
      if (!(this.animationExpanded.I1IlII1l1l1lll() <= 0.0F)) {
         float var8 = GuiStyle.PADDING * 4 + this.getHeight();
         float var9 = GuiStyle.PADDING.intValue();
         float var10 = 182.0F;
         float var11 = 0.0F;

         for (GuiSetting var13 : this.renderableSettings) {
            if (var13.isVisible()) {
               var11 += var13.getAnimHeight() + 6.0F;
            }
         }

         if (var11 > 0.0F) {
            var11 -= 6.0F;
         }

         float var30 = var8 + var9 * 2.0F + var11;
         float var31 = this.bounds.WeatherRenderer() + GuiStyle.PADDING * 2;
         float var14 = this.bounds.WeatherPresets() - var30 / 2.0F;
         this.rectBounds = new MojangApi(var31, var14, var10, var30);
         var6 *= this.animationExpanded.I1IlII1l1l1lll();
         var1.getMatrices().pushMatrix();
         var1.getMatrices().translate(this.bounds.WeatherRenderer(), this.bounds.WeatherPresets());
         var1.getMatrices().scale(this.animationExpanded.I1IlII1l1l1lll(), this.animationExpanded.I1IlII1l1l1lll());
         var1.getMatrices().translate(-this.bounds.WeatherRenderer(), -this.bounds.WeatherPresets());
         ZenithStyle var15 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         if (var15 != null) {
            IlI111l1l1IlllIIl111I1Il1IIl.l1IIl11lI(
               l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
               var31,
               var14,
               var10,
               var30,
               12.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 2.0F),
               Color.Sa.I1lllIIlIlll(var6)
            );
            var1.drawRoundedRect(
               var31,
               var14 + var8,
               var10,
               var30 - var8,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.lIl11I1111lIll1lIll(GuiStyle.ROUND.intValue() / 2.0F, GuiStyle.ROUND.intValue() / 2.0F),
               var15.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
            );
            var1.drawRoundedRect(
               var31,
               var14,
               var10,
               var8,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.lIl1IllIII1lI(GuiStyle.ROUND.intValue() / 2.0F, GuiStyle.ROUND.intValue() / 2.0F),
               var15.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
            );
            Font var16 = Fonts.NEW_ICONS.getFont(4.0F);
            float var17 = var31 + var10 - var16.width("2") - var9 * 2.0F;
            float var18 = var14 + var9 + var16.height();
            this.exitBounds = new MojangApi(var17, var18, 5.0F, 5.0F);
            var1.drawText(var16, "2", var17, var18, var15.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var6));
            Font var19 = Fonts.NEW_MEDIUM.getFont(5.5F);
            Font var20 = Fonts.NEW_MEDIUM.getFont(5.4F);
            Font var21 = Fonts.NEW_REGULAR.getFont(5.3F);
            Color var22 = var15.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            Color var23 = var15.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            Color var24 = var15.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            this.drawDefault(
               var1,
               var2,
               var3,
               "w",
               this.setting.getName(),
               this.setting.getDescription(),
               var20,
               var21,
               var31 + var9 * 2.0F,
               var14 + var9 * 2.0F,
               var10 / 2.0F,
               var22,
               var23,
               var24
            );
            float var25 = var31 + var9 * 2.0F;
            float var26 = var14 + var8 + var9;

            for (GuiSetting var28 : this.renderableSettings) {
               if (var28.isVisible()) {
                  var28.render(var1, var2, var3, var25, var26, var6);
                  var26 += var28.getAnimHeight() + 6.0F;
               }
            }

            var26 = var14 + var8 + var9;

            for (GuiSetting var34 : this.renderableSettings) {
               if (var34.isVisible()) {
                  var34.renderPriority(var1, var2, var3, var25, var26, var6, 1.0F);
                  var26 += var34.getAnimHeight() + 6.0F;
               }
            }

            var1.getMatrices().popMatrix();
         }
      }
   }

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
         float var14 = 6.0F;
         float var15 = 6.0F;
         this.bounds = new MojangApi(var4 + this.width - var14, var5 + (this.getHeight() - var15) / 2.0F, var14, var15);
         var1.drawRoundedRect(
            this.bounds.WeatherRenderer(),
            this.bounds.WeatherPresets(),
            var14,
            var15,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
            var7.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
         );
         var1.drawRoundedBorder(
            this.bounds.WeatherRenderer(),
            this.bounds.WeatherPresets(),
            var14,
            var15,
            -0.5F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
            var7.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
         );
         Font var16 = Fonts.NEW_ICONS.getFont(5.5F);
         var1.drawText(
            var16,
            "w",
            this.bounds.WeatherRenderer() + (var14 - var16.width("w")) / 2.0F,
            this.bounds.WeatherPresets() + (var15 - var16.height()) / 2.0F,
            var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
         );
      }
   }

   @Override
   public void onMouseReleased(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      for (GuiSetting var7 : this.renderableSettings) {
         if (var7.isVisible()) {
            var7.onMouseReleased(var1, var3, var5);
         }
      }

      super.onMouseReleased(var1, var3, var5);
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      return this.keyPressed(var1.key(), var1.scancode(), var1.modifiers());
   }

   public GuiWindowSetting(GroupSetting var1, float var2) {
      super(var2, var1);
      var2 = 182.0F - GuiStyle.PADDING * 4;

      for (Setting var4 : var1.getSettings()) {
         if (var4 instanceof NumberSetting var5) {
            this.renderableSettings.add(new GuiNumberSetting(var5, var2));
         } else if (var4 instanceof ModeSetting var6) {
            this.renderableSettings.add(new GuiModeSetting(var6, var2));
         } else if (var4 instanceof ListSetting var7) {
            this.renderableSettings.add(new GuiMultiBooleanSetting(var7, var2));
         } else if (var4 instanceof BooleanSetting var8) {
            this.renderableSettings.add(new GuiBooleanSetting(var8, var2));
         } else if (var4 instanceof ColorSetting var9) {
            this.renderableSettings.add(new GuiColorSetting(var9, var2));
         } else if (var4 instanceof ButtonSetting var10) {
            this.renderableSettings.add(new GuiButtonSetting(var10, var2));
         } else if (var4 instanceof Il111IlI1lI1I1IIIl11lll11l1I var11) {
            this.renderableSettings.add(new GuiItemSelectSetting(var11, var2));
         } else if (var4 instanceof KeybindSetting var12) {
            this.renderableSettings.add(new GuiKeySetting(var12, var2));
         } else if (var4 instanceof StringSetting var13) {
            this.renderableSettings.add(new GuiStringSetting(var13, var2));
         } else if (var4 instanceof GroupSetting var14) {
            this.renderableSettings.add(new GuiWindowSetting(var14, var2));
         }
      }
   }

   @Override
   public boolean onMousePriorityClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (this.expanded && this.rectBounds != null) {
         boolean var6 = false;

         for (GuiSetting var8 : this.renderableSettings) {
            if (var8.isVisible() && var8.onMousePriorityClicked(var1, var3, var5)) {
               var6 = true;
            }
         }

         if (var6) {
            return true;
         }

         if (!this.rectBounds.contains(var1, var3)) {
            this.expanded = false;
            return false;
         }

         if (this.exitBounds != null && this.exitBounds.l1I1IlllIlI(var1, var3, 2.0F)) {
            this.expanded = false;
            return true;
         }

         for (GuiSetting var10 : this.renderableSettings) {
            if (var10.isVisible() && var10.onMouseClicked(var1, var3, var5)) {
               System.out.println(var10);
               return true;
            }
         }

         return true;
      } else if (this.expanded) {
         this.expanded = false;
         return false;
      } else {
         return false;
      }
   }

   @Override
   public String getName() {
      if (__avt == 23070) {
         return this.setting.getName();
      } else {
         throw new IllegalStateException();
      }
   }

   public GuiWindowSetting(GroupSetting var1) {
      this(var1, 166.0F);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
