package org.zenith.client.screens.nlgui.elements;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.I1llIl11Il;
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
import org.zenith.Module;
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
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public class GuiModuleElement extends Element {
   private final Module module;
   private final Animation animationEnable = new Animation(200L, Ill111IlI11l.I1I11lIII111lIll1);
   private final Animation animationHovered = new Animation(200L, Ill111IlI11l.I1I11lIII111lIll1);
   private final Animation bindAnimation = new Animation(300L, Ill111IlI11l.I1I11lIII111lIll1);
   private final Animation searchVisibleAnimation = new Animation(180L, 1.0F, Ill111IlI11l.ClientTickEvent);
   private float animationPosX = 0.0F;
   private float animationPosY = 0.0F;
   private MojangApi bounds;
   private MojangApi bindBounds;
   private boolean binding;
   private boolean animated = false;
   private boolean positionInitialized = false;
   private boolean searchVisible = true;
   private float lastX;
   private float lastY;
   private int lastIndex;
   private final List<GuiSetting<?>> settings = new ArrayList<>();
   private static final int __avt = 23070;

   @Override
   public boolean charTyped(CharInput var1) {
      return this.charTyped((char)var1.codepoint(), var1.modifiers());
   }

   public void setSearchVisible(boolean var1) {
      this.searchVisible = var1;
   }

   public boolean isEnable() {
      return this.module.isEnabled();
   }

   public GuiModuleElement(Module var1) {
      this.module = var1;
      if (var1.isEnabled()) {
         this.animationEnable.l1I1IlllIlI(1.0F);
      }

      if (var1.isRenderSetting()) {
         for (Setting var3 : var1.getSettings()) {
            if (var3 instanceof NumberSetting var4) {
               this.settings.add(new GuiNumberSetting(var4));
            } else if (var3 instanceof ModeSetting var5) {
               this.settings.add(new GuiModeSetting(var5));
            } else if (var3 instanceof ListSetting var6) {
               this.settings.add(new GuiMultiBooleanSetting(var6));
            } else if (var3 instanceof BooleanSetting var7) {
               this.settings.add(new GuiBooleanSetting(var7));
            } else if (var3 instanceof ColorSetting var8) {
               this.settings.add(new GuiColorSetting(var8));
            } else if (var3 instanceof ButtonSetting var9) {
               this.settings.add(new GuiButtonSetting(var9));
            } else if (var3 instanceof Il111IlI1lI1I1IIIl11lll11l1I var10) {
               this.settings.add(new GuiItemSelectSetting(var10));
            } else if (var3 instanceof KeybindSetting var11) {
               this.settings.add(new GuiKeySetting(var11));
            } else if (var3 instanceof StringSetting var12) {
               this.settings.add(new GuiStringSetting(var12));
            } else if (var3 instanceof GroupSetting var13) {
               this.settings.add(new GuiWindowSetting(var13));
            }
         }
      }
   }

   public void render(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      MojangApi var8
   ) {
      if (!this.positionInitialized) {
         this.animationPosX = var4;
         this.animationPosY = var5;
         this.lastX = var4;
         this.lastY = var5;
         this.positionInitialized = true;
         this.lastIndex = var7;
      } else if ((var4 != this.lastX || var5 != this.lastY) && var7 != this.lastIndex) {
         this.animated = true;
         this.lastX = var4;
         this.lastY = var5;
      }

      if (this.animated) {
         this.animationPosX = Math.round(MathHelper.lerp(0.4F, this.animationPosX, var4));
         this.animationPosY = Math.round(MathHelper.lerp(0.4F, this.animationPosY, var5));
         if (Math.abs(this.animationPosX - var4) < 2.0F && Math.abs(this.animationPosY - var5) < 2.0F) {
            this.animated = false;
         } else {
            var4 = this.animationPosX;
            var5 = this.animationPosY;
         }
      } else {
         this.animationPosX = var4;
         this.animationPosY = var5;
      }

      this.lastIndex = var7;
      ZenithStyle var9 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var9 != null) {
         this.bounds = new MojangApi(var4, var5, this.getWidth(), 23.0F);
         float var10 = this.bounds.width();
         float var11 = this.getHeight();
         boolean var12 = this.isEnable();
         this.animationEnable.II1Il11l111II11IIl(var12);
         boolean var13 = this.bounds.contains(var2, var3) && (var8 == null || var8.contains(var2, var3));
         this.animationHovered.II1Il11l111II11IIl(var12 ? 1.0F : (var13 ? 0.6F : 0.0F));
         float var14 = this.animationHovered.I1IlII1l1l1lll();
         float var15 = var5 + GuiStyle.PADDING * 2;
         float var16 = MathHelper.lerp(this.animationEnable.I1IlII1l1l1lll(), 0, 5 + GuiStyle.PADDING);
         Color var17 = var9.getPrimaryColor().lI11lIl11Il11111llll();
         Color var18 = var9.getTextSecondary().lI11lIl11Il11111llll();
         Color var19 = var9.getTextEnable().lI11lIl11Il11111llll();
         var1.drawRoundedRectBatched(
            var4,
            var5,
            var10,
            var11,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue()),
            var9.getSurfaceDisableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
         );
         var1.drawRoundedRectBatched(
            var4,
            var5,
            var10,
            23.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue()),
            var9.getHeaderDisableBackground()
               .lI11lIl11Il11111llll()
               .IllI1l1l1(var9.getSurfaceEnableBackground().lI11lIl11Il11111llll(), this.animationEnable.I1IlII1l1l1lll())
               .I1lllIIlIlll(var6)
         );
         var1.flushRoundedRects();
         float var20 = var4 + GuiStyle.PADDING * 2 + var16;
         Font var21 = Fonts.NEW_MEDIUM.getFont(6.0F);
         Font var22 = Fonts.NEW_ICONS.getFont(6.0F);
         float var23 = var4 + var10 - GuiStyle.PADDING * 3 - 12.0F - var20;
         var1.drawText(
            var21, var21.clip(this.module.getName(), var23), var20, var5 + (23.0F - var21.height()) / 2.0F, var18.IllI1l1l1(var19, var14).I1lllIIlIlll(var6)
         );
         var1.drawText(
            var22,
            "O",
            var4 + GuiStyle.PADDING * 2,
            var5 + (23.0F - var22.height()) / 2.0F,
            Color.Sh.IllI1l1l1(var17, this.animationEnable.I1IlII1l1l1lll()).I1lllIIlIlll(var6)
         );
         float var24 = 12.0F;
         float var25 = 7.0F;
         float var26 = var4 + var10 - GuiStyle.PADDING * 2 - var24;
         var1.drawRoundedRectBatched(
            var26,
            var15,
            var24,
            var25,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.5F),
            var9.getDisableActiveBg().lI11lIl11Il11111llll().IllI1l1l1(var17, this.animationEnable.I1IlII1l1l1lll()).I1lllIIlIlll(var6)
         );
         float var27 = MathHelper.lerp(this.animationEnable.I1IlII1l1l1lll(), 1.0F, var24 - 1.0F - 5.0F);
         var1.drawRoundedRectBatched(
            var26 + var27,
            var15 + 1.0F,
            5.0F,
            5.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F),
            var9.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var19, var14).I1lllIIlIlll(var6)
         );
         String var35 = this.getBindText();
         this.bindAnimation.II1Il11l111II11IIl(this.binding || this.module.getKeyCode() != -1);
         Font var28 = Fonts.NEW_MEDIUM.getFont(4.5F);
         Font var29 = Fonts.NEW_ICONS.getFont(4.2F);
         float var30 = var28.width(var35);
         float var31 = GuiStyle.PADDING.intValue() / 2.0F + var30 + GuiStyle.PADDING.intValue() / 3.0F + 3.75F + GuiStyle.PADDING.intValue() / 2.0F;
         float var32 = var26 - GuiStyle.PADDING.intValue() - 7.0F - GuiStyle.PADDING.intValue() / 2.0F - var31;
         float var33 = var15;
         this.bindBounds = new MojangApi(var32, var33, var31, var25);
         var1.drawRoundedRectBatched(
            var32,
            var33,
            var31,
            var25,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F),
            var9.getDisableActiveBg().lI11lIl11Il11111llll().IllI1l1l1(var17.I1lllIIlIlll(0.15F), this.bindAnimation.I1IlII1l1l1lll()).I1lllIIlIlll(var6)
         );
         var1.flushRoundedRects();
         var1.drawText(
            var28,
            var35,
            var32 + GuiStyle.PADDING.intValue() / 2.0F,
            var33 + (var25 - var28.height()) / 2.0F,
            var9.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var17, this.bindAnimation.I1IlII1l1l1lll()).I1lllIIlIlll(var6)
         );
         var1.drawText(
            var29,
            "N",
            var32 + GuiStyle.PADDING.intValue() / 2.0F + var30 + GuiStyle.PADDING.intValue() / 3.0F,
            var33 + GuiStyle.PADDING.intValue() / 2.0F,
            var9.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var17, this.bindAnimation.I1IlII1l1l1lll()).I1lllIIlIlll(var6)
         );

         try {
            var27 = var4 + GuiStyle.PADDING * 2;
            float var37 = var5 + 23.0F + GuiStyle.PADDING * 2;
            float var38 = MathHelper.lerp(this.animationEnable.I1IlII1l1l1lll(), MathHelper.lerp(this.animationHovered.I1IlII1l1l1lll(), 0.5F, 1.0F), 1.0F)
               * var6;
            var30 = 6.0F;

            for (GuiSetting var41 : this.settings) {
               if (var41.isVisible()) {
                  var41.render(var1, var2, var3, var27, var37, var38);
                  var37 += var41.getAnimHeight() + var30 * var41.getVisibleProgress();
               }
            }
         } catch (Exception var34) {
            var34.printStackTrace();
         }
      }
   }

   private String getBindingDots() {
      int var1 = (int)(System.currentTimeMillis() / 500L % 3L);
      if (var1 == 0) {
         return ".";
      } else {
         return var1 == 1 ? ".." : "...";
      }
   }

   public void render(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6, int var7
   ) {
      this.render(var1, var2, var3, var4, var5, var6, var7, null);
   }

   private String getBindText() {
      if (this.binding) {
         return this.getBindingDots();
      }

      String var1 = "n/a";
      int var2 = this.module.getKeyCode();
      if (var2 != -1 && var2 != 0) {
         try {
            String var3 = I1llIl11Il.IIlI1I11II1l1l11Il(var2);
            if (var3 != null && !var3.isBlank()) {
               var1 = var3.toUpperCase();
            }
         } catch (Exception var4) {
         }
      }

      return var1;
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      return this.keyPressed(var1.key(), var1.scancode(), var1.modifiers());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      if (!this.binding) {
         for (GuiSetting var5 : this.settings) {
            if (var5.isVisible() && var5.keyPressed(var1, var2, var3)) {
               return true;
            }
         }

         return super.keyPressed(new KeyInput(var1, var2, var3));
      } else {
         if (var1 != 256 && var1 != 261 && var1 != 259) {
            this.module.setKeyCode(var1);
         } else {
            this.module.setKeyCode(-1);
         }

         this.binding = false;
         return true;
      }
   }

   @Override
   public float getHeight() {
      if (__avt == 23070) {
         return (float)(
            23.0
               + (
                  this.hasSettings()
                     ? GuiStyle.PADDING * 2
                        + this.settings
                           .stream()
                           .filter(GuiSetting::isVisible)
                           .mapToDouble(var0 -> var0.getAnimHeight() + 6.0F * var0.getVisibleProgress())
                           .sum()
                        + -6.0
                        + GuiStyle.PADDING * 2
                     : 0.0
               )
         );
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (this.bindBounds != null && this.bindBounds.contains(var1, var3)) {
         this.binding = true;
         return true;
      }

      if (this.binding && var5.II11llI1lllIII11llIIllIIIIl() > 2) {
         this.module.setKeyCode(var5.II11llI1lllIII11llIIllIIIIl());
         this.binding = false;
         return true;
      }

      if (this.bounds != null && this.bounds.contains(var1, var3)) {
         if (var5 == ll1111Il1l1l1lII111.vZ || var5 == ll1111Il1l1l1lII111.wa) {
            this.module.toggle();
         } else if (var5 == ll1111Il1l1l1lII111.wb) {
            this.binding = true;
         }

         return true;
      } else {
         for (GuiSetting var7 : this.settings) {
            if (var7.isVisible() && var7.onMouseClicked(var1, var3, var5)) {
               return true;
            }
         }

         return false;
      }
   }

   @Generated
   public Module getModule() {
      return this.module;
   }

   @Override
   public boolean charTyped(char var1, int var2) {
      for (GuiSetting var4 : this.settings) {
         if (var4.isVisible() && var4.charTyped(var1, var2)) {
            return true;
         }
      }

      return super.charTyped(new CharInput(var1, var2));
   }

   @Generated
   public void setPositionInitialized(boolean var1) {
      this.positionInitialized = var1;
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      boolean var9 = false;

      for (GuiSetting var11 : this.settings) {
         if (var11.isVisible() && var11.onMousePriorityScroll(var1, var3, var5, var7)) {
            var9 = true;
         }
      }

      return var9;
   }

   public void renderPriority(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var4 + GuiStyle.PADDING * 2;
      float var8 = var5 + 23.0F + GuiStyle.PADDING * 2;
      float var9 = (float)(MathHelper.lerp(this.animationEnable.I1IlII1l1l1lll(), 0.5, 1.0) * var6);
      float var10 = 6.0F;

      for (GuiSetting var12 : this.settings) {
         if (var12.isVisible()) {
            var12.renderPriority(var1, var2, var3, var7, var8, var6, var9);
            var8 += var12.getAnimHeight() + var10 * var12.getVisibleProgress();
         }
      }
   }

   public boolean hasSettings() {
      return !this.settings.isEmpty() && this.settings.stream().anyMatch(GuiSetting::isVisible);
   }

   public float getSearchVisibleProgress() {
      return this.searchVisibleAnimation.I1IlII1l1l1lll();
   }

   @Override
   public String getName() {
      if (__avt == 23070) {
         return this.module.getName();
      } else {
         throw new IllegalStateException();
      }
   }

   public void resetSearchVisible(boolean var1) {
      this.searchVisible = var1;
      this.searchVisibleAnimation.l1I1IlllIlI(var1 ? 1.0F : 0.0F);
   }

   @Override
   public void onMouseReleased(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      for (GuiSetting var7 : this.settings) {
         var7.onMouseReleased(var1, var3, var5);
      }

      super.onMouseReleased(var1, var3, var5);
   }

   public boolean onMousePriorityClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      boolean var6 = false;

      for (GuiSetting var8 : this.settings) {
         if (var8.isVisible() && var8.onMousePriorityClicked(var1, var3, var5)) {
            var6 = true;
         }
      }

      return var6;
   }

   public boolean shouldRenderInSearch() {
      return this.searchVisible || this.searchVisibleAnimation.I1IlII1l1l1lll() > 0.01F;
   }

   public float updateSearchVisible() {
      return this.searchVisibleAnimation.II1Il11l111II11IIl(this.searchVisible ? 1.0F : 0.0F);
   }

   @Override
   public float getWidth() {
      return 182.0F;
   }
}
