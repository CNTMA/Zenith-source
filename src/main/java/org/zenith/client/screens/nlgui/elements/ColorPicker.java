package org.zenith.client.screens.nlgui.elements;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.ColorSetting;
import org.zenith.TextBox;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.MojangApi;
import org.zenith.utility.render.display.base.lIIl11l111lIIl1ll;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public final class ColorPicker {
   private static final float TOP_PAD = 4.0F;
   private static final float BOTTOM_PAD = 6.0F;
   private static final float GAP = 5.0F;
   private static final float BAR_GAP = 6.0F;
   private static final float SECTION_GAP = 6.0F;
   private static final float BAR_HEIGHT = 4.0F;
   private static final float ROW_HEIGHT = 11.0F;
   private static final float CAPTION_HEIGHT = 8.0F;
   private static final float BUTTON = 11.0F;
   private static final float BUTTON_GAP = 3.0F;
   private static final float SWATCH = 7.0F;
   private static final float SWATCH_GAP = 2.0F;
   private static final float MIN_FIELD = 30.0F;
   private static final float MAX_FIELD = 56.0F;
   private static final int PALETTE_LIMIT = 12;
   private static final int RECENT_LIMIT = 6;
   private static final List<Color> RECENT = new ArrayList<>();
   private final ColorSetting setting;
   private final List<Color> palette = new ArrayList<>();
   private final List<MojangApi> paletteBounds = new ArrayList<>();
   private TextBox hexField;
   private float hue;
   private float saturation;
   private float brightness;
   private int alphaValue = 255;
   private Color applied;
   private ColorPicker.Drag drag = ColorPicker.Drag.NONE;
   private MojangApi bounds;
   private MojangApi fieldBounds;
   private MojangApi hueBounds;
   private MojangApi alphaBounds;
   private MojangApi hexBounds;
   private MojangApi copyBounds;
   private MojangApi pasteBounds;
   private MojangApi resetBounds;
   private static final int __avt = __aetherealVaultGate();

   public boolean contains(double var1, double var3) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.bounds != null && this.bounds.contains(var1, var3);
      }
   }

   private void drawHandle(Animation var1, float var2, float var3, float var4) {
      drawFrame(var1, var2 - 3.5F, var3 - 3.5F, 7.0F, 7.0F, Color.Sb.I1lllIIlIlll(0.45F * var4));
      drawFrame(var1, var2 - 2.5F, var3 - 2.5F, 5.0F, 5.0F, Color.Sa.I1lllIIlIlll(var4));
   }

   private void ensureField() {
      if (this.hexField == null) {
         this.hexField = new TextBox(new Vector2f(0.0F, 0.0F), Fonts.NEW_MEDIUM.getFont(5.01F), "000000", 0.0F);
         this.hexField.II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl.Rk);
         this.hexField.setMaxLength(6);
      }
   }

   private void syncFromField(Color var1) {
      if (this.hexField.isSelected()) {
         Color var2 = l1lII1IIl1lllll1II11l11IIl.II1Il11l111II11IIl(this.hexField.getText(), null);
         if (var2 != null && !sameRgb(var2, var1)) {
            this.adopt(var2.IlI11I1llI1IIlIIIIlII1l1(this.alphaValue));
            this.commit();
         }
      } else {
         this.hexField.setText(l1lII1IIl1lllll1II11l11IIl.CloudPresence(var1));
         this.hexField.llIl1l1lII1IllIIlI1(6);
      }
   }

   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (this.bounds != null && this.bounds.contains(var1, var3)) {
         this.ensureField();
         this.hexField.I1lIl1II11ll111l1lI1Il(false);
         if (this.hexBounds != null && this.hexBounds.contains(var1, var3)) {
            this.hexField.onMouseClicked(var1, var3, var5);
            this.hexField.I1lIl1II11ll111l1lI1Il(true);
            return true;
         }

         for (int var6 = 0; var6 < this.paletteBounds.size() && var6 < this.palette.size(); var6++) {
            if (this.paletteBounds.get(var6).contains(var1, var3)) {
               this.adopt(this.palette.get(var6).IlI11I1llI1IIlIIIIlII1l1(this.alphaValue));
               this.commit();
               II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
               return true;
            }
         }

         if (this.copyBounds != null && this.copyBounds.contains(var1, var3)) {
            MinecraftClient.getInstance()
               .keyboard
               .setClipboard("#" + l1lII1IIl1lllll1II11l11IIl.CloudPresence(this.setting.lI11lIl11Il11111llll()));
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
         }

         if (this.pasteBounds != null && this.pasteBounds.contains(var1, var3)) {
            this.paste();
            return true;
         }

         if (this.resetBounds != null && this.resetBounds.contains(var1, var3)) {
            this.setting.reset();
            this.applied = null;
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
            return true;
         }

         if (this.fieldBounds != null && this.fieldBounds.contains(var1, var3)) {
            this.drag = ColorPicker.Drag.FIELD;
         } else if (this.hueBounds != null && this.hueBounds.l1I1IlllIlI(var1, var3, 3.0F)) {
            this.drag = ColorPicker.Drag.HUE;
         } else if (this.alphaBounds != null && this.alphaBounds.l1I1IlllIlI(var1, var3, 3.0F)) {
            this.drag = ColorPicker.Drag.ALPHA;
         }

         if (this.drag != ColorPicker.Drag.NONE) {
            this.applyDrag((float)var1, (float)var3);
         }

         return true;
      } else {
         return false;
      }
   }

   private static void drawFrame(Animation var0, float var1, float var2, float var3, float var4, Color var5) {
      var0.drawRect(var1, var2, var3, 1.0F, var5);
      var0.drawRect(var1, var2 + var4 - 1.0F, var3, 1.0F, var5);
      var0.drawRect(var1, var2, 1.0F, var4, var5);
      var0.drawRect(var1 + var3 - 1.0F, var2, 1.0F, var4, var5);
   }

   private void drawChecker(Animation var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = 2.0F;
      var1.drawRect(var2, var3, var4, var5, Color.Sb.I1lllIIlIlll(0.45F * var6));
      Color var8 = Color.Sa.I1lllIIlIlll(0.2F * var6);

      for (int var9 = 0; var9 * var7 < var5; var9++) {
         for (int var10 = 0; var10 * var7 < var4; var10++) {
            if ((var9 + var10) % 2 == 0) {
               float var11 = var2 + var10 * var7;
               float var12 = var3 + var9 * var7;
               var1.drawRect(var11, var12, Math.min(var7, var2 + var4 - var11), Math.min(var7, var3 + var5 - var12), var8);
            }
         }
      }
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      return this.hexField != null && this.hexField.keyPressed(var1, var2, var3);
   }

   private static void remember(Color var0) {
      if (var0 != null) {
         Color var1 = var0.IlI11I1llI1IIlIIIIlII1l1(255);
         RECENT.removeIf(var1x -> sameRgb(var1x, var1));
         RECENT.add(0, var1);

         while (RECENT.size() > 6) {
            RECENT.remove(RECENT.size() - 1);
         }
      }
   }

   private static boolean sameRgb(Color var0, Color var1) {
      return var0 != null
         && var1 != null
         && var0.ll1Il1I111I1II11l1() == var1.ll1Il1I111I1II11l1()
         && var0.I11l1III1l11l1llII() == var1.I11l1III1l11l1llII()
         && var0.l111lIlll1l() == var1.l111lIlll1l();
   }

   private int paletteRows(float var1) {
      ZenithStyle var2 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var2 == null) {
         return 1;
      }

      this.buildPalette(var2);
      int var3 = this.paletteColumns(var1);
      return Math.max(1, (this.palette.size() + var3 - 1) / var3);
   }

   private void renderHueBar(Animation var1, float var2, float var3, float var4, float var5) {
      this.hueBounds = new MojangApi(var2, var3, var4, 4.0F);
      float var6 = var4 / 6.0F;

      for (int var7 = 0; var7 < 6; var7++) {
         Color var8 = Color.CloudAvatarApi(var7 / 6.0F, 1.0F, 1.0F).I1lllIIlIlll(var5);
         Color var9 = Color.CloudAvatarApi((var7 + 1) / 6.0F, 1.0F, 1.0F).I1lllIIlIlll(var5);
         var1.drawRoundedRect(
            var2 + var7 * var6,
            var3,
            var6,
            4.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO,
            lIIl11l111lIIl1ll.II1Il11l111II11IIl(var8, var8, var9, var9)
         );
      }

      this.drawTick(var1, var2 + var4 * this.hue, var3, var5);
   }

   private void buildPalette(ZenithStyle var1) {
      this.palette.clear();
      this.addPaletteColor(var1.getPrimaryColor().lI11lIl11Il11111llll());
      this.addPaletteColor(var1.getSecondaryPrimaryColor().lI11lIl11Il11111llll());
      this.addPaletteColor(var1.getFriendColor().lI11lIl11Il11111llll());
      this.addPaletteColor(Color.Sa);
      this.addPaletteColor(Color.Sb);

      for (Color var3 : RECENT) {
         this.addPaletteColor(var3);
      }
   }

   public void remember() {
      remember(this.setting.lI11lIl11Il11111llll());
      if (this.hexField != null) {
         this.hexField.I1lIl1II11ll111l1lI1Il(false);
      }

      this.drag = ColorPicker.Drag.NONE;
   }

   private void adopt(Color var1) {
      float[] var2 = Color.RGBtoHSB(var1.ll1Il1I111I1II11l1(), var1.I11l1III1l11l1llII(), var1.l111lIlll1l(), null);
      if (var2[1] > 0.0F) {
         this.hue = var2[0];
      }

      if (var2[2] > 0.0F) {
         this.saturation = var2[1];
      }

      this.brightness = var2[2];
      this.alphaValue = var1.I1I111Il11l11lIlIll11I11l();
   }

   public boolean charTyped(CharInput var1) {
      return this.charTyped((char)var1.codepoint(), var1.modifiers());
   }

   private boolean drawHandle(char var1, int var2) {
      return false;
   }

   public ColorPicker(ColorSetting var1) {
      this.setting = var1;
      this.syncFromSetting();
   }

   private void applyDrag(float var1, float var2) {
      if (this.drag != ColorPicker.Drag.NONE) {
         switch (this.drag) {
            case FIELD:
               if (this.fieldBounds == null) {
                  return;
               }

               this.saturation = MathHelper.clamp((var1 - this.fieldBounds.WeatherRenderer()) / this.fieldBounds.width(), 0.0F, 1.0F);
               this.brightness = 1.0F - MathHelper.clamp((var2 - this.fieldBounds.WeatherPresets()) / this.fieldBounds.height(), 0.0F, 1.0F);
               break;
            case HUE:
               if (this.hueBounds == null) {
                  return;
               }

               this.hue = MathHelper.clamp((var1 - this.hueBounds.WeatherRenderer()) / this.hueBounds.width(), 0.0F, 1.0F);
               break;
            case ALPHA:
               if (this.alphaBounds == null) {
                  return;
               }

               this.alphaValue = Math.round(MathHelper.clamp((var1 - this.alphaBounds.WeatherRenderer()) / this.alphaBounds.width(), 0.0F, 1.0F) * 255.0F);
               break;
            default:
               return;
         }

         this.commit();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void drawTick(Animation var1, float var2, float var3, float var4) {
      var1.drawRect(var2 - 1.25F, var3 - 2.0F, 2.5F, 8.0F, Color.Sb.I1lllIIlIlll(0.5F * var4));
      var1.drawRect(var2 - 0.75F, var3 - 1.5F, 1.5F, 7.0F, Color.Sa.I1lllIIlIlll(var4));
   }

   private void drawButton(Animation var1, MojangApi var2, MenuGlyph var3, float var4, float var5, ZenithStyle var6, float var7) {
      boolean var8 = var2.contains(var4, var5);
      if (var8) {
         var1.drawRect(
            var2.WeatherRenderer(),
            var2.WeatherPresets(),
            var2.width(),
            var2.height(),
            var6.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 3.0F)
         );
      }

      var1.drawRoundedBorder(
         var2.WeatherRenderer(),
         var2.WeatherPresets(),
         var2.width(),
         var2.height(),
         0.1F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F),
         var6.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 4.0F)
      );
      var3.draw(
         var1,
         var2.WeatherRenderer() + (var2.width() - 6.0F) / 2.0F,
         var2.WeatherPresets() + (var2.height() - 6.0F) / 2.0F,
         (var8 ? var6.getTextEnable() : var6.getTextTertiary()).lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
   }

   private void renderHexRow(
      Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      ZenithStyle var7,
      Color var8,
      Color var9,
      Color var10,
      float var11
   ) {
      float var12 = 39.0F;
      float var13 = Math.max(20.0F, var6 - var12 - 3.0F);
      this.hexBounds = new MojangApi(var4, var5, var13, 11.0F);
      var1.drawRect(var4, var5, var13, 11.0F, var7.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var11 * 2.0F));
      var1.drawRoundedBorder(
         var4,
         var5,
         var13,
         11.0F,
         0.1F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F),
         this.hexField.isSelected() ? var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var11) : var10
      );
      Font var14 = Fonts.NEW_MEDIUM.getFont(5.01F);
      float var15 = var5 + (11.0F - var14.height()) / 2.0F;
      float var16 = var14.width("#");
      var1.drawText(var14, "#", var4 + 4.0F, var15, var9);
      this.hexField.setWidth(var13 - 8.0F - var16);
      this.hexField.II1Il11l111II11IIl(var1, var4 + 4.0F + var16 + 1.0F, var15, var8, var9);
      float var17 = var4 + var6 - var12;
      this.copyBounds = new MojangApi(var17, var5, 11.0F, 11.0F);
      this.pasteBounds = new MojangApi(var17 + 11.0F + 3.0F, var5, 11.0F, 11.0F);
      this.resetBounds = new MojangApi(var17 + 28.0F, var5, 11.0F, 11.0F);
      this.drawButton(var1, this.copyBounds, MenuGlyph.COPY, var2, var3, var7, var11);
      this.drawButton(var1, this.pasteBounds, MenuGlyph.PASTE, var2, var3, var7, var11);
      this.drawButton(var1, this.resetBounds, MenuGlyph.RESET, var2, var3, var7, var11);
   }

   private int paletteColumns(float var1) {
      return Math.max(1, (int)((var1 + 2.0F) / 9.0F));
   }

   private void renderPalette(
      Animation var1,
      float var2,
      float var3,
      float var4,
      Color var5,
      ZenithStyle var6,
      Color var7,
      float var8
   ) {
      this.buildPalette(var6);
      this.paletteBounds.clear();
      int var9 = this.paletteColumns(var4);

      for (int var10 = 0; var10 < this.palette.size(); var10++) {
         float var11 = var2 + var10 % var9 * 9.0F;
         float var12 = var3 + var10 / var9 * 9.0F;
         this.paletteBounds.add(new MojangApi(var11, var12, 7.0F, 7.0F));
         Color var13 = this.palette.get(var10);
         var1.drawRect(var11 + 0.5F, var12 + 0.5F, 6.0F, 6.0F, var13.I1lllIIlIlll(var8));
         var1.drawRoundedBorder(var11, var12, 7.0F, 7.0F, 0.1F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO, var7);
         if (sameRgb(var13, var5)) {
            var1.drawRoundedBorder(
               var11 - 1.5F,
               var12 - 1.5F,
               10.0F,
               10.0F,
               0.1F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO,
               var6.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var8)
            );
         }
      }
   }

   public void onMouseReleased() {
      this.drag = ColorPicker.Drag.NONE;
   }

   private void syncFromSetting() {
      Color var1 = this.setting.lI11lIl11Il11111llll();
      if (this.applied == null || !var1.equals(this.applied)) {
         this.adopt(var1);
         this.applied = var1;
      }
   }

   public boolean keyPressed(KeyInput var1) {
      return this.keyPressed(var1.key(), var1.scancode(), var1.modifiers());
   }

   private void renderCaption(Animation var1, float var2, float var3, float var4, ZenithStyle var5, float var6) {
      Font var7 = Fonts.NEW_MEDIUM.getFont(4.0F);
      Color var8 = var5.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var6 * 0.9F);
      String var9 = II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("gui.picker.palette").toUpperCase(Locale.ROOT);
      var1.drawText(var7, HoverInfo.spaced(var9), var2, var3, var8);
      String var10 = "A " + Math.round(this.alphaValue / 255.0F * 100.0F) + "%";
      var1.drawText(var7, var10, var2 + var4 - var7.width(var10), var3, var8);
   }

   private void renderField(Animation var1, float var2, float var3, float var4, float var5, Color var6, float var7) {
      this.fieldBounds = new MojangApi(var2, var3, var4, var5);
      Color var8 = Color.CloudAvatarApi(this.hue, 1.0F, 1.0F).I1lllIIlIlll(var7);
      Color var9 = Color.Sa.I1lllIIlIlll(var7);
      Color var10 = Color.Sb.IlI11I1llI1IIlIIIIlII1l1(0);
      Color var11 = Color.Sb.I1lllIIlIlll(var7);
      var1.drawRoundedRect(
         var2, var3, var4, var5, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO, lIIl11l111lIIl1ll.II1Il11l111II11IIl(var9, var9, var8, var8)
      );
      var1.drawRoundedRect(
         var2, var3, var4, var5, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO, lIIl11l111lIIl1ll.II1Il11l111II11IIl(var10, var11, var10, var11)
      );
      var1.drawRoundedBorder(var2, var3, var4, var5, 0.1F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO, var6);
      this.drawHandle(var1, var2 + var4 * this.saturation, var3 + var5 * (1.0F - this.brightness), var7);
   }

   private float addPaletteColor(float var1) {
      return 0.0F;
   }

   private void paste() {
      String var1 = MinecraftClient.getInstance().keyboard.getClipboard();
      if (var1 != null) {
         Color var2 = l1lII1IIl1lllll1II11l11IIl.II1Il11l111II11IIl(var1.replace("#", "").trim(), null);
         if (var2 != null) {
            this.adopt(var2.IlI11I1llI1IIlIIIIlII1l1(this.alphaValue));
            this.commit();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
         }
      }
   }

   private void renderAlphaBar(Animation var1, float var2, float var3, float var4, Color var5, float var6) {
      this.alphaBounds = new MojangApi(var2, var3, var4, 4.0F);
      this.drawChecker(var1, var2, var3, var4, 4.0F, var6);
      Color var7 = var5.IlI11I1llI1IIlIIIIlII1l1(255).I1lllIIlIlll(var6);
      Color var8 = var5.IlI11I1llI1IIlIIIIlII1l1(0);
      var1.drawRoundedRect(
         var2, var3, var4, 4.0F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO, lIIl11l111lIIl1ll.II1Il11l111II11IIl(var8, var8, var7, var7)
      );
      this.drawTick(var1, var2 + var4 * (this.alphaValue / 255.0F), var3, var6);
   }

   public float height(float var1) {
      if (__avt == 23070) {
         float var2 = this.paletteRows(var1);
         return 4.0F + this.fieldHeight(var1) + 5.0F + 4.0F + 6.0F + 4.0F + 6.0F + 11.0F + 6.0F + 8.0F + var2 * 7.0F + (var2 - 1.0F) * 2.0F + 6.0F;
      } else {
         throw new IllegalStateException();
      }
   }

   private void commit() {
      Color var1 = Color.CloudAvatarApi(this.hue, this.saturation, this.brightness)
         .IlI11I1llI1IIlIIIIlII1l1(this.alphaValue);
      this.setting.IllI1l1l1(var1);
      this.applied = var1;
   }

   private float fieldHeight(float var1) {
      return MathHelper.clamp(var1 * 0.44F, 30.0F, 56.0F);
   }

   private void addPaletteColor(Color var1) {
      if (var1 != null && this.palette.size() < 12) {
         Color var2 = var1.IlI11I1llI1IIlIIIIlII1l1(255);

         for (Color var4 : this.palette) {
            if (sameRgb(var4, var2)) {
               return;
            }
         }

         this.palette.add(var2);
      }
   }

   public boolean charTyped(char var1, int var2) {
      return this.hexField != null && this.hexField.charTyped(var1, var2);
   }

   public void render(Animation var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      ZenithStyle var8 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var8 != null && !(var7 <= 0.001F) && !(var6 <= 0.0F)) {
         this.ensureField();
         this.syncFromSetting();
         this.applyDrag(var2, var3);
         this.bounds = new MojangApi(var4, var5, var6, this.height(var6));
         Color var9 = this.setting.lI11lIl11Il11111llll();
         Color var10 = var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 4.0F);
         Color var11 = var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7);
         Color var12 = var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7);
         float var13 = this.fieldHeight(var6);
         float var14 = var5 + 4.0F;
         this.renderField(var1, var4, var14, var6, var13, var10, var7);
         float var15 = var14 + var13 + 5.0F;
         this.renderHueBar(var1, var4, var15, var6, var7);
         float var16 = var15 + 4.0F + 6.0F;
         this.renderAlphaBar(var1, var4, var16, var6, var9, var7);
         float var17 = var16 + 4.0F + 6.0F;
         this.renderHexRow(var1, var2, var3, var4, var17, var6, var8, var11, var12, var10, var7);
         float var18 = var17 + 11.0F + 6.0F;
         this.renderCaption(var1, var4, var18, var6, var8, var7);
         this.renderPalette(var1, var4, var18 + 8.0F, var6, var9, var8, var10, var7);
         this.syncFromField(var9);
      }
   }

   enum Drag {
      NONE,
      FIELD,
      HUE,
      ALPHA;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
