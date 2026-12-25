package org.zenith.client.screens.nlgui.elements.setting;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.ListSetting;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.client.screens.nlgui.elements.api.GuiSetting;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public class GuiMultiBooleanSetting extends GuiSetting<ListSetting> {
   private final Animation animationExpanded = new Animation(200L, Ill111IlI11l.ClientTickEvent);
   private final Animation textFadeAnimation = new Animation(130L, 1.0F, Ill111IlI11l.I1I11lIII111lIll1);
   private final List<GuiMultiBooleanSetting.RenderValue> renderValues = new ArrayList<>();
   private MojangApi bounds;
   private MojangApi rectBounds;
   private boolean expanded;
   private String displayedValueText = "";
   private String pendingValueText = "";
   private boolean textSwitchPending;
   private static final int __avt = 23070;

   @Override
   public boolean onMousePriorityScroll(double var1, double var3, double var5, double var7) {
      this.expanded = false;
      return false;
   }

   @Override
   public float getHeight() {
      return 14.0F;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (__avt == 23070) {
         if (this.bounds != null && this.bounds.contains(var1, var3)) {
            this.expanded = !this.expanded;
            return true;
         }

         if (this.expanded && this.rectBounds != null && this.rectBounds.contains(var1, var3)) {
            return true;
         }

         this.expanded = false;
         return false;
      } else {
         throw new IllegalStateException();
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
         float var10 = this.width / 2.0F - GuiStyle.PADDING.intValue();
         Color var11 = var7.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var12 = var7.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var13 = var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         this.drawDefault(var1, var2, var3, "v", this.setting.getName(), this.setting.getDescription(), var8, var9, var4, var5, var10, var11, var12, var13);
         float var14 = this.width / 2.0F;
         float var15 = this.getHeight();
         this.bounds = new MojangApi(var4 + this.width - var14, var5 + (this.getHeight() - var15) / 2.0F, var14, var15);
         var1.drawRoundedRectBatched(
            this.bounds.WeatherRenderer(),
            this.bounds.WeatherPresets(),
            var14,
            var15,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 2.0F),
            var7.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
         );
         var1.flushRoundedRects();
         var1.drawRoundedBorder(
            this.bounds.WeatherRenderer(),
            this.bounds.WeatherPresets(),
            var14,
            var15,
            0.1F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 2.0F),
            var7.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
         );
         String var16 = this.collectCurrentValueText();
         if (this.displayedValueText.isEmpty()) {
            this.displayedValueText = var16;
            this.textFadeAnimation.l1I1IlllIlI(1.0F);
         }

         if (!this.textSwitchPending && !var16.equals(this.displayedValueText)) {
            this.pendingValueText = var16;
            this.textSwitchPending = true;
            this.textFadeAnimation.IllI1l1l1(0.0F);
         } else if (this.textSwitchPending && !var16.equals(this.pendingValueText)) {
            this.pendingValueText = var16;
         }

         if (this.textSwitchPending && this.textFadeAnimation.update() <= 0.02F) {
            this.displayedValueText = this.pendingValueText;
            this.textSwitchPending = false;
            this.textFadeAnimation.l1I1IlllIlI(0.0F);
            this.textFadeAnimation.IllI1l1l1(1.0F);
         } else if (!this.textSwitchPending) {
            this.textFadeAnimation.II1Il11l111II11IIl(1.0F);
         }

         Font var17 = Fonts.NEW_MEDIUM.getFont(5.3F);
         var10 = var14 - GuiStyle.PADDING * 2;
         float var18 = 0.4F;
         float var19 = this.textFadeAnimation.I1IlII1l1l1lll();
         MsdfRenderer.renderText(
            var17.getFont(),
            this.displayedValueText,
            var17.getSize(),
            var11.I1lllIIlIlll(var19).II11IllIIll1Ill1llIIlllIlI(),
            l11llIIll11l11I1IIllIll1.l1lll11l1l(var1),
            this.bounds.WeatherRenderer() + GuiStyle.PADDING.intValue(),
            this.bounds.WeatherPresets() + (var15 - var17.height()) / 2.0F,
            0.0F,
            true,
            var18,
            1.0F,
            var10
         );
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

   public GuiMultiBooleanSetting(ListSetting var1, float var2) {
      super(var2, var1);

      for (ListSetting.II1Il11l111II11IIl var4 : var1.l1l1lII1Il1ll()) {
         this.renderValues.add(new GuiMultiBooleanSetting.RenderValue(var4));
      }

      this.displayedValueText = this.collectCurrentValueText();
   }

   @Override
   public void renderPriority(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6, float var7
   ) {
      var6 *= this.animationExpanded.I1IlII1l1l1lll() * this.animationVisible.I1IlII1l1l1lll();
      float var8 = this.width / 2.0F;
      float var9 = this.getHeight();
      this.bounds = new MojangApi(var4 + this.width - var8, var5 + (this.getHeight() - var9) / 2.0F, var8, var9);
      this.animationExpanded.II1Il11l111II11IIl(this.expanded);
      if (this.animationExpanded.I1IlII1l1l1lll() > 0.0F) {
         float var10 = this.getWidth();
         float var11 = GuiStyle.PADDING.intValue() / 2.0F + this.renderValues.size() * (10.0F + GuiStyle.PADDING.intValue() / 2.0F);
         float var12 = this.bounds.WeatherPresets() + var9 + GuiStyle.PADDING.intValue();
         var1.getMatrices().pushMatrix();
         var1.getMatrices().translate(this.bounds.WeatherRenderer() + var8 / 2.0F, var12);
         var1.getMatrices().scale(this.animationExpanded.I1IlII1l1l1lll(), this.animationExpanded.I1IlII1l1l1lll());
         var1.getMatrices().translate(-(this.bounds.WeatherRenderer() + var8 / 2.0F), -var12);
         this.rectBounds = new MojangApi(this.bounds.WeatherRenderer(), var12, var8, var11);
         IlI111l1l1IlllIIl111I1Il1IIl.l1IIl11lI(
            l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
            this.bounds.WeatherRenderer(),
            var12,
            var8,
            var11,
            12.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 2.0F),
            Color.Sa.I1lllIIlIlll(var6)
         );
         ZenithStyle var13 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         if (var13 != null) {
            var1.drawRoundedRectBatched(
               this.bounds.WeatherRenderer(),
               var12,
               var8,
               var11,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F),
               var13.getLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
            );
            var1.flushRoundedRects();
            var1.drawRoundedBorder(
               this.bounds.WeatherRenderer(),
               var12,
               var8,
               var11,
               0.1F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 2.0F),
               var13.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var6 * 2.0F)
            );
         }

         var12 += GuiStyle.PADDING.intValue() / 2.0F;
         Font var14 = Fonts.NEW_MEDIUM.getFont(5.3F);
         Font var15 = Fonts.NEW_ICONS.getFont(5.01F);

         for (GuiMultiBooleanSetting.RenderValue var17 : this.renderValues) {
            var17.addRectToBatch(var1, var2, var3, this.bounds.WeatherRenderer(), var12, var6);
            var12 += 10.0F + GuiStyle.PADDING.intValue() / 2.0F;
         }

         var1.flushRoundedRects();
         float var21 = this.bounds.WeatherPresets() + var9 + GuiStyle.PADDING.intValue() + GuiStyle.PADDING.intValue() / 2.0F;

         for (GuiMultiBooleanSetting.RenderValue var18 : this.renderValues) {
            var18.renderText(var1, this.bounds.WeatherRenderer(), var21, var6, var14, var15);
            var21 += 10.0F + GuiStyle.PADDING.intValue() / 2.0F;
         }

         var1.getMatrices().popMatrix();
      }
   }

   @Override
   public boolean onMousePriorityClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (this.expanded && this.rectBounds != null && this.rectBounds.contains(var1, var3) && var5.II11llI1lllIII11llIIllIIIIl() == 0) {
         for (GuiMultiBooleanSetting.RenderValue var7 : this.renderValues) {
            if (var7.onMouseClicked(var1, var3, var5)) {
               return true;
            }
         }

         return true;
      } else if ((this.bounds == null || !this.bounds.contains(var1, var3)) && this.expanded) {
         this.expanded = false;
         return false;
      } else {
         return super.onMousePriorityClicked(var1, var3, var5);
      }
   }

   public String getHeight_R1() {
      return null;
   }

   private String collectCurrentValueText() {
      String var1 = this.setting
         .l1l1lII1Il1ll()
         .stream()
         .filter(ListSetting.II1Il11l111II11IIl::isEnabled)
         .map(ListSetting.II1Il11l111II11IIl::getName)
         .collect(Collectors.joining(",  "));
      return var1.isEmpty() ? "---------" : var1;
   }

   public GuiMultiBooleanSetting(ListSetting var1) {
      this(var1, 166.0F);
   }

   class RenderValue {
      private final ListSetting.II1Il11l111II11IIl value;
      private final Animation animationEnable;
      private MojangApi bounds;
      private static final int __avt = 23070;

      public void addRectToBatch(
         org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6
      ) {
         if (__avt == 23070) {
            ZenithStyle var7 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
            if (var7 != null) {
               float var8 = GuiMultiBooleanSetting.this.width / 2.0F - GuiStyle.PADDING.intValue();
               this.bounds = new MojangApi(var4 + GuiStyle.PADDING.intValue() / 2.0F, var5, var8, this.getHeight());
               this.animationEnable.II1Il11l111II11IIl(this.value.isEnabled() ? 1.0F : (this.bounds.contains(var2, var3) ? 0.5F : 0.0F));
               var1.drawRoundedRectBatched(
                  this.bounds.WeatherRenderer(),
                  this.bounds.WeatherPresets(),
                  this.bounds.width(),
                  this.bounds.height(),
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 4.0F),
                  Color.Sh
                     .IllI1l1l1(var7.getFieldSurfaceBackground().lI11lIl11Il11111llll(), this.animationEnable.I1IlII1l1l1lll())
                     .I1lllIIlIlll(var6)
               );
            }
         } else {
            throw new IllegalStateException();
         }
      }

      public void renderText(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, Font var5, Font var6) {
         if (__avt == 23070) {
            ZenithStyle var7 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
            if (var7 != null) {
               float var8 = GuiMultiBooleanSetting.this.width / 2.0F - GuiStyle.PADDING.intValue();
               float var9 = var2 + GuiStyle.PADDING.intValue();
               float var10 = var2 + GuiStyle.PADDING.intValue() / 2.0F + var8 - var6.width("<") - GuiStyle.PADDING.intValue() - var9;
               var1.drawText(
                  var5,
                  var5.clip(this.value.getName(), var10),
                  var9,
                  var3 + (this.getHeight() - var5.height()) / 2.0F,
                  var7.getTextSecondary()
                     .lI11lIl11Il11111llll()
                     .IllI1l1l1(var7.getTextEnable().lI11lIl11Il11111llll(), this.animationEnable.I1IlII1l1l1lll())
                     .I1lllIIlIlll(var4)
               );
               var1.drawText(
                  var6,
                  "<",
                  var2 + GuiStyle.PADDING.intValue() / 2.0F + var8 - var6.width("<") - GuiStyle.PADDING.intValue() / 2.0F,
                  var3 + (this.getHeight() - var6.height()) / 2.0F,
                  Color.Sh
                     .IllI1l1l1(var7.getPrimaryColor().lI11lIl11Il11111llll(), this.animationEnable.I1IlII1l1l1lll())
                     .I1lllIIlIlll(var4)
               );
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public RenderValue(ListSetting.II1Il11l111II11IIl var2) {
         this.value = var2;
         this.animationEnable = new Animation(200L, var2.isEnabled() ? 1.0F : 0.0F, Ill111IlI11l.I1I11lIII111lIll1);
      }

      public float getHeight() {
         return 10.0F;
      }

      public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
         if (this.bounds != null && this.bounds.l1I1IlllIlI(var1, var3, GuiStyle.PADDING.intValue() / 2.0F)) {
            this.value.toggle();
            return true;
         } else {
            return false;
         }
      }
   }
}
