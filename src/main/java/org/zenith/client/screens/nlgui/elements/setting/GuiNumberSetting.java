package org.zenith.client.screens.nlgui.elements.setting;

import java.math.BigDecimal;
import java.math.RoundingMode;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.NumberSetting;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.TextBox;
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
public class GuiNumberSetting extends GuiSetting<NumberSetting> {
   private static final double HANDLE_GRAB = 4.0;
   private static final double FINE_FACTOR = 0.25;
   private static final long SHAKE_DURATION = 320L;
   private final Animation hoverAnimation = new Animation(160L, Ill111IlI11l.ll1I1II1Il);
   private final Animation dragAnimation = new Animation(160L, Ill111IlI11l.ll1I1II1Il);
   private final Animation focusAnimation = new Animation(180L, Ill111IlI11l.ClientTickEvent);
   private final Animation numberAnimation;
   private final Animation boxWidthAnimation = new Animation(160L, -1.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation editAnimation = new Animation(220L, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
   private final Animation commitFlash = new Animation(420L, Ill111IlI11l.ll1I1II1Il);
   private TextBox valueBox;
   private MojangApi bounds;
   private MojangApi selectedBounds;
   private boolean selected;
   private boolean editing;
   private double anchorPercent;
   private double anchorMouseX;
   private boolean fineDrag;
   private long shakeStart = -1L;
   public float applayValue;
   private static final int __avt = 23070;

   public final double getDecimals(double var1) {
      return 0.0;
   }

   public GuiNumberSetting(NumberSetting var1) {
      this(var1, 166.0F);
   }

   private void finishEditing() {
      this.editing = false;
      this.valueBox.I1lIl1II11ll111l1lI1Il(false);
      this.valueBox.lIIl1llIlI1I11Il1I1Illll(false);
      this.applayValue = this.setting.IlIIl1IIl1IlI1IIl1Il1();
      String var1 = this.formatValue(this.setting.IlIIl1IIl1IlI1IIl1Il1());
      this.valueBox.setText(var1);
      this.valueBox.llIl1l1lII1IllIIlI1(var1.length());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void updateInputPreview() {
      this.sanitizeInput();
      Float var1 = this.parseInput(this.valueBox.getText());
      if (var1 != null) {
         this.applayValue = this.normalizeValue(var1.floatValue());
      }
   }

   private boolean isFineDrag() {
      return InputUtil.isKeyPressed(GC.getWindow(), 340) || InputUtil.isKeyPressed(GC.getWindow(), 344);
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      return this.keyPressed(var1.key(), var1.scancode(), var1.modifiers());
   }

   private double pointerAt(double var1) {
      return this.selectedBounds != null && !(this.selectedBounds.width() <= 0.0F)
         ? MathHelper.clamp((var1 - this.selectedBounds.WeatherRenderer()) / this.selectedBounds.width(), 0.0, 1.0)
         : 0.0;
   }

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6) {
      if (this.valueBox == null) {
         this.valueBox = new TextBox(new Vector2f(0.0F, 0.0F), Fonts.NEW_MEDIUM.getFont(5.5F), "", 40.0F);
         this.valueBox.II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl.Rp);
         this.valueBox.setMaxLength(32);
      }

      ZenithStyle var7 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var7 != null) {
         if (!this.editing && !this.selected) {
            this.applayValue = this.setting.IlIIl1IIl1IlI1IIl1Il1();
         }

         this.animationVisible.II1Il11l111II11IIl(this.setting.isVisible());
         var6 *= this.animationVisible.I1IlII1l1l1lll();
         Font var8 = Fonts.NEW_MEDIUM.getFont(5.5F);
         Font var9 = Fonts.NEW_REGULAR.getFont(5.4F);
         float var10 = this.width / 2.0F - GuiStyle.PADDING.intValue();
         Color var11 = var7.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var12 = var7.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var13 = var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         this.drawDefault(var1, var2, var3, "u", this.setting.getName(), this.setting.getDescription(), var8, var9, var4, var5, var10, var11, var12, var13);
         float var14 = this.editing ? this.applayValue : this.setting.IlIIl1IIl1IlI1IIl1Il1();
         float var15;
         if (this.selected) {
            this.numberAnimation.l1I1IlllIlI(var14);
            var15 = var14;
         } else {
            var15 = this.numberAnimation.II1Il11l111II11IIl(var14);
         }

         this.editAnimation.II1Il11l111II11IIl(this.editing);
         this.commitFlash.II1Il11l111II11IIl(0.0F);
         String var16 = this.editing ? this.valueBox.getText() : this.formatValue(this.selected ? var14 : var15);
         if (!this.editing) {
            this.valueBox.setText(var16);
            this.valueBox.llIl1l1lII1IllIIlI1(var16.length());
         }

         float var17 = var8.width(this.setting.getSuffix());
         float var18 = Math.max(
            var8.width(this.formatValue(this.setting.l1I1l1lIIlI1I1lIl11lI1I())), var8.width(this.formatValue(this.setting.III11ll1llIlIlI1lllIIl111I1()))
         );
         float var19 = Math.max(12.0F, var10 - GuiStyle.PADDING.intValue() - 12.0F);
         float var20 = Math.min(var19, GuiStyle.PADDING.intValue() + var18 + var17 + 1.0F);
         float var21 = Math.min(var19, GuiStyle.PADDING.intValue() + Math.max(this.editing ? 8.0F : 4.0F, var8.width(var16)) + var17 + 1.0F);
         if (this.boxWidthAnimation.I1IlII1l1l1lll() < 0.0F) {
            this.boxWidthAnimation.l1I1IlllIlI(var21);
         }

         float var22 = this.boxWidthAnimation.II1Il11l111II11IIl(var21);
         float var23 = 9.0F;
         float var24 = var4 + this.width;
         float var25 = this.shakeOffset();
         this.bounds = new MojangApi(var24 - var22, var5 + (this.getHeight() - var23) / 2.0F, var22, var23);
         boolean var26 = this.bounds.l1I1IlllIlI(var2, var3, 1.5F);
         this.focusAnimation.II1Il11l111II11IIl(this.editing || var26);
         float var27 = this.focusAnimation.I1IlII1l1l1lll();
         float var28 = this.editAnimation.I1IlII1l1l1lll();
         float var29 = this.commitFlash.I1IlII1l1l1lll();
         float var30 = Math.max(var27, var29);
         Color var31 = var7.getPrimaryColor().lI11lIl11Il11111llll();
         if (var30 > 0.01F) {
            Color var32 = var7.getFieldSurfaceBackground()
               .lI11lIl11Il11111llll()
               .IllI1l1l1(var31.I1lllIIlIlll(0.14F + 0.08F * var28), var28)
               .IllI1l1l1(var31.I1lllIIlIlll(0.4F), var29)
               .I1lllIIlIlll(var6 * var30);
            Color var33 = var7.getFieldBorder()
               .lI11lIl11Il11111llll()
               .IllI1l1l1(var31.I1lllIIlIlll(0.8F), var28)
               .I1lllIIlIlll(var6 * var30);
            float var34 = 0.85F + 0.15F * var30;
            float var35 = var22 * var34;
            float var36 = var24 - var35 + var25;
            var1.drawRoundedRectBatched(
               var36, this.bounds.WeatherPresets(), var35, var23, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F), var32
            );
            var1.flushRoundedRects();
            var1.drawRoundedBorder(
               var36,
               this.bounds.WeatherPresets(),
               var35,
               var23,
               0.1F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F),
               var33
            );
            if (var28 > 0.01F) {
               float var37 = (var35 - 3.0F) * var28;
               var1.drawRoundedRectBatched(
                  var36 + (var35 - var37) / 2.0F,
                  this.bounds.WeatherPresets() + var23 - 0.9F,
                  var37,
                  0.6F,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.3F),
                  var31.I1lllIIlIlll(var6 * var28)
               );
               var1.flushRoundedRects();
            }
         }

         float var50 = this.bounds.WeatherPresets() + (var23 - var8.height()) / 2.0F;
         float var51 = var24 - GuiStyle.PADDING.intValue() / 2.0F - var17 + var25;
         float var52 = Math.max(1.0F, var22 - GuiStyle.PADDING.intValue() - var17 - 1.0F);
         float var53 = var51 - var8.width(var16) - (var17 > 0.0F ? 0.6F : 0.0F);
         float var54 = this.bounds.WeatherRenderer() + GuiStyle.PADDING.intValue() / 2.0F + var25;
         float var55 = MathHelper.lerp(var28, var53, var54);
         Color var38 = var7.getTextSecondary()
            .lI11lIl11Il11111llll()
            .IllI1l1l1(var7.getTextEnable().lI11lIl11Il11111llll(), Math.max(Math.max(var30, var28), this.dragAnimation.I1IlII1l1l1lll()))
            .IllI1l1l1(var31, var29 * 0.6F)
            .I1lllIIlIlll(var6);
         this.valueBox.II1Il11l111II11IIl(var8);
         this.valueBox.setWidth(var52);
         this.valueBox.II1Il11l111II11IIl(var1, var55, var50, var38, var31.I1lllIIlIlll(0.7F * var6));
         var1.drawText(
            var8,
            this.setting.getSuffix(),
            var51,
            var50,
            var7.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var7.getTextSecondary().lI11lIl11Il11111llll(), var30).I1lllIIlIlll(var6)
         );
         float var39 = Math.max(1.0F, var10 - var20 - GuiStyle.PADDING.intValue());
         float var40 = 2.0F;
         float var41 = var4 + this.width - var20 - var39 - GuiStyle.PADDING.intValue();
         float var42 = var5 + (this.getHeight() - var40) / 2.0F;
         this.selectedBounds = new MojangApi(var41, var42, var39, var40);
         this.updateSlider(var2);
         this.hoverAnimation.II1Il11l111II11IIl(this.selected || this.selectedBounds.l1I1IlllIlI(var2, var3, 3.0F));
         this.dragAnimation.II1Il11l111II11IIl(this.selected);
         float var43 = this.hoverAnimation.I1IlII1l1l1lll();
         float var44 = this.dragAnimation.I1IlII1l1l1lll();
         float var45 = this.getProgress(this.selected ? this.applayValue : var15);
         float var46 = var39 * var45;
         Color var47 = var7.getFieldSurfaceBackground()
            .lI11lIl11Il11111llll()
            .IllI1l1l1(var7.getFieldBorder().lI11lIl11Il11111llll(), 0.35F * var43)
            .I1lllIIlIlll(var6);
         Color var48 = var31.I1lllIIlIlll(0.82F + 0.18F * Math.max(var43, var44)).I1lllIIlIlll(var6);
         var1.drawRoundedRectBatched(var41, var42, var39, var40, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.04F), var47);
         if (var46 > 0.01F) {
            var1.drawRoundedRectBatched(
               var41, var42, var46, var40, org.zenith.utility.render.display.base.II1Il11l111II11IIl.lll11lIl1IlllI11lIlI1IlIlIIIIl(0.04F, 0.04F), var48
            );
         }

         var1.flushRoundedRects();
      }
   }

   @Override
   public boolean charTyped(char var1, int var2) {
      if (!this.editing) {
         return false;
      }

      boolean var3 = this.valueBox.charTyped(var1, var2);
      this.updateInputPreview();
      return var3;
   }

   private void commitEditing() {
      String var1 = this.valueBox.getText();
      Float var2 = this.parseInput(var1);
      if (var2 != null) {
         float var3 = this.normalizeValue(var2.floatValue());
         if (Float.compare(this.setting.IlIIl1IIl1IlI1IIl1Il1(), var3) != 0) {
            this.setting.IllIIlIlllIIIIl1lIIl(var3);
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().I1II1Il1I1ll11Il1I1llI11(this.getProgress(var3));
         }

         this.commitFlash.l1I1IlllIlI(1.0F);
         this.finishEditing();
      } else {
         if (var1 != null && !var1.isBlank()) {
            this.shakeStart = System.currentTimeMillis();
         } else {
            this.finishEditing();
         }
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

   public GuiNumberSetting(NumberSetting var1, float var2) {
      super(var2, var1);
      this.numberAnimation = new Animation(220L, var1.IlIIl1IIl1IlI1IIl1Il1(), Ill111IlI11l.II1ll11lIl1l1I1ll1lllI1l);
      this.applayValue = var1.IlIIl1IIl1IlI1IIl1Il1();
   }

   private float normalizeValue(double var1) {
      double var3 = Math.min(this.setting.l1I1l1lIIlI1I1lIl11lI1I(), this.setting.III11ll1llIlIlI1lllIIl111I1());
      double var5 = Math.max(this.setting.l1I1l1lIIlI1I1lIl11lI1I(), this.setting.III11ll1llIlIlI1lllIIl111I1());
      double var7 = Math.abs(this.setting.I1IlIIl1lI1Il1ll11lI1II1l1lI1I());
      double var9 = var1;
      if (var7 > 0.0 && Double.isFinite(var7)) {
         var9 = Math.round((var9 - var3) / var7) * var7 + var3;
         var9 = BigDecimal.valueOf(var9).setScale(this.getDecimals(), RoundingMode.HALF_UP).doubleValue();
      }

      return (float)MathHelper.clamp(var9, var3, var5);
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      if (!this.editing) {
         return false;
      } else if (var1 == 257 || var1 == 335) {
         this.commitEditing();
         return true;
      } else if (var1 == 256) {
         this.cancelEditing();
         return true;
      } else if (var1 != 265 && var1 != 264) {
         boolean var9 = this.valueBox.keyPressed(var1, var2, var3);
         this.updateInputPreview();
         return var9;
      } else {
         Float var4 = this.parseInput(this.valueBox.getText());
         float var5 = var4 != null ? this.normalizeValue(var4.floatValue()) : this.applayValue;
         float var6 = Math.abs(this.setting.I1IlIIl1lI1Il1ll11lI1II1l1lI1I()) * ((var3 & 1) != 0 ? 10.0F : 1.0F);
         float var7 = this.normalizeValue(var5 + (var1 == 265 ? var6 : -var6));
         String var8 = this.formatValue(var7);
         this.valueBox.setText(var8);
         this.valueBox.llIl1l1lII1IllIIlI1(var8.length());
         this.valueBox.lIIl1llIlI1I11Il1I1Illll(false);
         this.applayValue = var7;
         return true;
      }
   }

   private int getDecimals() {
      return Float.isFinite(this.setting.I1IlIIl1lI1Il1ll11lI1II1l1lI1I()) && this.setting.I1IlIIl1lI1Il1ll11lI1II1l1lI1I() != 0.0F
         ? MathHelper.clamp(new BigDecimal(Float.toString(Math.abs(this.setting.I1IlIIl1lI1Il1ll11lI1II1l1lI1I()))).stripTrailingZeros().scale(), 0, 8)
         : 0;
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (var5 != ll1111Il1l1l1lII111.vZ) {
         return false;
      }

      if (this.bounds != null && this.valueBox != null && this.bounds.l1I1IlllIlI(var1, var3, 1.5F)) {
         if (!this.editing) {
            this.beginEditing();
         } else if (!this.valueBox.onMouseClicked(var1, var3, var5)) {
            this.valueBox.I1lIl1II11ll111l1lI1Il(true);
         }

         return true;
      } else {
         if (this.editing) {
            this.commitEditing();
         }

         if (this.selectedBounds != null && this.selectedBounds.l1I1IlllIlI(var1, var3, 3.0F)) {
            this.selected = true;
            this.fineDrag = this.isFineDrag();
            double var6 = this.pointerAt(var1);
            double var8 = this.getProgress(this.setting.IlIIl1IIl1IlI1IIl1Il1());
            this.anchorPercent = Math.abs(var6 - var8) * this.selectedBounds.width() <= 4.0 ? var8 : var6;
            this.anchorMouseX = var1;
            II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().lockGuiScale();
            this.updateSlider(var1);
            return true;
         } else {
            return false;
         }
      }
   }

   private void sanitizeInput() {
      String var1 = this.valueBox.getText();
      int var2 = MathHelper.clamp(this.valueBox.getCursor(), 0, var1.length());
      int var3 = 0;
      boolean var4 = false;
      StringBuilder var5 = new StringBuilder(var1.length());

      for (int var6 = 0; var6 < var1.length(); var6++) {
         char var7 = var1.charAt(var6);
         boolean var8 = Character.isDigit(var7);
         if ((var7 == '.' || var7 == ',') && !var4) {
            var7 = '.';
            var4 = true;
            var8 = true;
         } else if (var7 == '-' && var5.isEmpty() && this.setting.l1I1l1lIIlI1I1lIl11lI1I() < 0.0F) {
            var8 = true;
         }

         if (var8) {
            var5.append(var7);
            if (var6 < var2) {
               var3++;
            }
         }
      }

      String var9 = var5.toString();
      if (!var9.equals(var1)) {
         this.valueBox.setText(var9);
         this.valueBox.llIl1l1lII1IllIIlI1(var3);
      }
   }

   public float getApplayValue() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return !this.selected && !this.editing ? this.setting.IlIIl1IIl1IlI1IIl1Il1() : this.applayValue;
      }
   }

   @Override
   public void renderPriority(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6, float var7
   ) {
   }

   private void beginEditing() {
      this.editing = true;
      this.selected = false;
      String var1 = this.formatValue(this.setting.IlIIl1IIl1IlI1IIl1Il1());
      this.valueBox.setText(var1);
      this.valueBox.llIl1l1lII1IllIIlI1(var1.length());
      this.valueBox.I1lIl1II11ll111l1lI1Il(true);
      this.valueBox.lIIl1llIlI1I11Il1I1Illll(true);
      this.applayValue = this.setting.IlIIl1IIl1IlI1IIl1Il1();
   }

   private Float parseInput(String var1) {
      if (var1 == null) {
         return null;
      }

      String var2 = var1.trim().replace(',', '.');
      if (!var2.isEmpty() && !var2.equals("-") && !var2.equals(".") && !var2.equals("-.")) {
         try {
            float var3 = Float.parseFloat(var2);
            return Float.isFinite(var3) ? var3 : null;
         } catch (NumberFormatException var4) {
            return null;
         }
      } else {
         return null;
      }
   }

   private String formatValue(float var1) {
      int var2 = this.getDecimals();
      double var3 = 0.5 * Math.pow(10.0, -var2);
      double var5 = Math.abs(var1) < var3 ? 0.0 : var1;
      return BigDecimal.valueOf(var5).setScale(var2, RoundingMode.HALF_UP).toPlainString();
   }

   @Override
   public void onMouseReleased(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      this.selected = false;
      if (this.editing) {
         this.updateInputPreview();
      } else {
         this.applayValue = this.setting.IlIIl1IIl1IlI1IIl1Il1();
      }
   }

   private float shakeOffset() {
      if (this.shakeStart < 0L) {
         return 0.0F;
      } else {
         long var1 = System.currentTimeMillis() - this.shakeStart;
         if (var1 >= 320L) {
            this.shakeStart = -1L;
            return 0.0F;
         } else {
            float var3 = (float)var1 / 320.0F;
            return (float)Math.sin(var3 * Math.PI * 6.0) * 1.6F * (1.0F - var3);
         }
      }
   }

   public void updateSlider(double var1) {
      if (this.selected && this.selectedBounds != null && !(this.selectedBounds.width() <= 0.0F)) {
         boolean var3 = this.isFineDrag();
         if (var3 != this.fineDrag) {
            this.anchorPercent = MathHelper.clamp(this.dragPercent(var1), 0.0, 1.0);
            this.anchorMouseX = var1;
            this.fineDrag = var3;
         }

         double var4 = this.dragPercent(var1);
         if (var4 < 0.0 || var4 > 1.0) {
            this.anchorPercent = MathHelper.clamp(var4, 0.0, 1.0);
            this.anchorMouseX = var1;
         }

         double var6 = MathHelper.clamp(var4, 0.0, 1.0);
         float var8 = this.normalizeValue(
            this.setting.l1I1l1lIIlI1I1lIl11lI1I() + (this.setting.III11ll1llIlIlI1lllIIl111I1() - this.setting.l1I1l1lIIlI1I1lIl11lI1I()) * var6
         );
         this.applayValue = var8;
         if (Float.compare(this.setting.IlIIl1IIl1IlI1IIl1Il1(), var8) != 0) {
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().I1II1Il1I1ll11Il1I1llI11(this.getProgress(var8));
            this.setting.IllIIlIlllIIIIl1lIIl(var8);
         }
      }
   }

   private void cancelEditing() {
      this.finishEditing();
   }

   private float getProgress(float var1) {
      float var2 = this.setting.III11ll1llIlIlI1lllIIl111I1() - this.setting.l1I1l1lIIlI1I1lIl11lI1I();
      return var2 == 0.0F ? 0.0F : MathHelper.clamp((var1 - this.setting.l1I1l1lIIlI1I1lIl11lI1I()) / var2, 0.0F, 1.0F);
   }

   private double dragPercent(double var1) {
      double var3 = this.fineDrag ? 0.25 : 1.0;
      return this.anchorPercent + (var1 - this.anchorMouseX) / this.selectedBounds.width() * var3;
   }

   @Override
   public boolean charTyped(CharInput var1) {
      return this.charTyped((char)var1.codepoint(), var1.modifiers());
   }
}
