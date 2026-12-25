package org.zenith.client.screens.nlgui.elements;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix3x2fStack;
import org.zenith.Color;
import org.zenith.I1111lII1IIl1Il1I1lIIIlI11llI;
import org.zenith.I1llIl11Il;
import org.zenith.ButtonSetting;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.ColorSetting;
import org.zenith.Il111IlI1lI1I1IIIl11lll11l1I;
import org.zenith.ListSetting;
import org.zenith.Il1Ill11IllII1;
import org.zenith.GroupSetting;
import org.zenith.NumberSetting;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.KeybindSetting;
import org.zenith.StringSetting;
import org.zenith.BooleanSetting;
import org.zenith.lI1llIl1lllIl111Il11l;
import org.zenith.Setting;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.ModeSetting;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.base.font.SvgIcon;
import org.zenith.client.screens.nlgui.BindCapture;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.MouseBindTarget;
import org.zenith.client.screens.nlgui.SettingIcons;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;
import org.zenith.utility.render.display.base.lIIl11l111lIIl1ll;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public class InspectorRow implements MouseBindTarget {
   private static final float INSET = 8.0F;
   private static final float INDENT = 8.0F;
   private static final float VALUE_COLUMN = 30.0F;
   private static final float TRACK_WIDTH = 34.0F;
   private static final float TRACK_MIN = 18.0F;
   private static final float SWATCH = 7.0F;
   private static final float SWATCH_FILL_INSET = 0.5F;
   private static final float ICON_COLUMN = 9.0F;
   private static final float SWITCH_WIDTH = 9.0F;
   private static final float SWITCH_HEIGHT = 5.0F;
   private static final float CHEVRON_SIZE = 5.0F;
   private static final float CHEVRON_COLUMN = 7.0F;
   private static final float TRACK_GRAB = 4.0F;
   private static final float HANDLE_GRAB = 5.0F;
   private final Setting setting;
   private final int depth;
   private final List<InspectorRow> children = new ArrayList<>();
   private final Animation expandAnimation = new Animation(180L, 0.0F, Ill111IlI11l.ClientTickEvent);
   private final Animation visibleAnimation;
   private final Animation toggleAnimation;
   private final RollingText valueRoll = new RollingText();
   private final RollingText hexRoll = new RollingText();
   private long lastFrameAt;
   private float frameDt;
   private final Animation hoverAnimation = new Animation(120L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private HoverScrollText labelScroll;
   private float springPos = Float.NaN;
   private float springVel;
   private float lastNumber = Float.NaN;
   private int numberDirection = 1;
   private float numberTextValue = Float.NaN;
   private NumberSetting.II1Il11l111II11IIl numberTextDisplay;
   private String numberText;
   private int hexKey = -1;
   private String hexText;
   private final Animation dragAnimation = new Animation(140L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private long edgeHitAt = -1L;
   private int edgeSide;
   private boolean edgePinned;
   private long flashAt = -1L;
   private long shakeAt = -1L;
   private long editStartAt = -1L;
   private long typedAt = -1L;
   private Color shownColor;
   private long pickerToggledAt = -1L;
   private static final int KEY_SET = 1;
   private static final int KEY_CLEAR = 2;
   private static final long KEY_ANIM_MS = 720L;
   private int keyAnim;
   private long keyAnimAt;
   private String keyFrom;
   private String keyBeforeBinding;
   private final Animation keyCapWidth = new Animation(200L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private boolean keyCapKnown;
   private final Animation keyHover = new Animation(140L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private static final long FLASH_MS = 520L;
   private static final long SHAKE_MS = 360L;
   private static final long EDGE_MS = 380L;
   private float trackLeftPx = Float.NaN;
   private float trackSpanPx = 34.0F;
   private float sharedTrackSpan = Float.NaN;
   private float valueLeftPx = Float.NaN;
   private boolean expanded;
   private boolean dragging;
   private float anchorPercent;
   private double anchorMouseX;
   private boolean fineDrag;
   private static final float FINE_FACTOR = 0.25F;
   private static InspectorRow numberEditRow;
   private static final int NUMBER_MAX_CHARS = 12;
   private MojangApi numberTextBounds;
   private boolean editReplace;
   private final Animation numberHover = new Animation(140L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation editOpen = new Animation(220L, 0.0F, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
   private boolean binding;
   private final KeybindSetting bindSetting;
   private final BindLabel bindLabel = new BindLabel();
   private boolean editing;
   private StringBuilder editBuffer;
   private String editOriginal = "";
   private final SvgIcon subjectGlyph;
   private final ColorPicker picker;
   private final ModeOptions modeOptions;
   private final BlockPicker blockPicker;
   private boolean modeHoverAllowed = true;
   private float pickerHeight;
   private MojangApi bounds;
   private MojangApi valueBounds;
   private String lastCounter;
   private static final int LETTERS_RISE = 0;
   private static final int LETTERS_DROP = 1;
   private static final int LETTERS_CRUMBLE = 2;
   private static final int __avt = 23070;

   public boolean keyPressed(int var1, int var2, int var3) {
      if (this.binding && BindCapture.owner() != this) {
         this.binding = false;
      }

      if (this.binding && this.bindSetting != null) {
         if (var1 == 256) {
            this.bindSetting.setBind(-1, 0);
            this.bindLabel.cleared();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().lIIl111111l1I11l11I11l1l1Il();
         } else {
            this.bindSetting.setBind(var1, I1llIl11Il.IIIl1llll1lIIlI1lIlII1l1lI1III(var1, var3));
            this.bindLabel.set();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().IIlII11l1I1I11ll();
         }

         this.binding = false;
         BindCapture.end(this);
         return true;
      } else if (this.editing && this.setting instanceof NumberSetting var7) {
         if (numberEditRow != this) {
            this.editing = false;
            return false;
         } else {
            return this.numberKeyPressed(var7, var1, var3);
         }
      } else if (this.editing && this.setting instanceof StringSetting var6) {
         if (var1 == 259) {
            if (!this.editBuffer.isEmpty()) {
               this.editBuffer.deleteCharAt(this.editBuffer.length() - 1);
               this.publishEdit(var6);
            }

            return true;
         } else if (var1 == 257 || var1 == 335) {
            var6.l1Illl11lI1l11I1lI1llII1l11I1(this.editBuffer.toString());
            this.editing = false;
            this.flashAt = System.currentTimeMillis();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().lIIIII1IIlIll1Il11();
            return true;
         } else if (var1 == 256) {
            var6.setValue(this.editOriginal);
            this.editBuffer.setLength(0);
            this.editBuffer.append(this.editOriginal);
            this.editing = false;
            this.shakeAt = System.currentTimeMillis();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().II1I1III1IIlI1IlI();
            return true;
         } else {
            return true;
         }
      } else {
         if (this.expanded && this.picker != null && this.picker.keyPressed(var1, var2, var3)) {
            return true;
         }

         if (this.expanded && this.blockPicker != null && this.blockPicker.keyPressed(var1, var2, var3)) {
            return true;
         }

         if (this.expanded) {
            for (InspectorRow var9 : this.children) {
               if (var9.isVisible() && var9.keyPressed(var1, var2, var3)) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (!this.setting.isVisible()) {
         this.cancelBinding();
         return false;
      }

      if (!MouseBindTarget.bindable(var5)) {
         this.cancelModuleBindingOutside(var1, var3);
      }

      if (this.modeOptions != null) {
         if (!this.setting.isVisible() || this.visibleAnimation.I1IlII1l1l1lll() < 0.99F) {
            return false;
         }

         if (this.expanded && this.modeOptions.onMouseClicked(var1, var3, var5)) {
            return true;
         }
      }

      if (this.expanded && this.picker != null && this.picker.onMouseClicked(var1, var3, var5)) {
         return true;
      }

      if (this.expanded && this.blockPicker != null && this.blockPicker.onMouseClicked(var1, var3, var5)) {
         return true;
      }

      if (this.expanded
         && this.bounds != null
         && var1 >= this.bounds.WeatherRenderer()
         && var1 <= this.bounds.WeatherRenderer() + this.bounds.width()
         && var3 >= this.bounds.WeatherPresets() + this.bounds.height()
         && var3 <= this.bounds.WeatherPresets() + this.height()) {
         for (InspectorRow var7 : this.children) {
            if (var7.isVisible() && var7.onMouseClicked(var1, var3, var5)) {
               return true;
            }
         }
      }

      if (this.bounds == null || !this.bounds.contains(var1, var3)) {
         return false;
      }

      if (this.picker != null) {
         this.expanded = !this.expanded;
         if (!this.expanded) {
            this.picker.remember();
         } else {
            this.pickerToggledAt = System.currentTimeMillis();
         }

         II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
         return true;
      } else if (this.blockPicker != null) {
         if (var5 != ll1111Il1l1l1lII111.vZ && var5 != ll1111Il1l1l1lII111.wa) {
            return false;
         }

         this.expanded = !this.expanded;
         if (this.expanded) {
            this.blockPicker.open();
         } else {
            this.blockPicker.close();
         }

         II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
         return true;
      } else if (this.setting instanceof NumberSetting var12) {
         if (var5 == ll1111Il1l1l1lII111.vZ && this.numberTextBounds != null && this.numberTextBounds.contains(var1, var3)) {
            if (this.editing && numberEditRow == this) {
               this.editReplace = false;
            } else {
               this.beginNumberEdit(var12);
            }

            return true;
         } else if (this.valueBounds != null && this.valueBounds.l1I1IlllIlI(var1, var3, 4.0F)) {
            this.dragging = true;
            this.fineDrag = I1111lII1IIl1Il1I1lIIIlI11llI.II1lIlI1Il();
            float var17 = this.pointerAt(var1);
            float var8 = normalized(var12, var12.IlIIl1IIl1IlI1IIl1Il1());
            this.anchorPercent = Math.abs(var17 - var8) * this.trackSpanPx <= 5.0F ? var8 : var17;
            this.anchorMouseX = var1;
            II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().lockGuiScale();
            this.applyDrag(var1);
            return true;
         } else {
            return true;
         }
      } else if (this.setting instanceof BooleanSetting var11) {
         var11.toggle();
         this.flashAt = var11.isEnabled() ? System.currentTimeMillis() : -1L;
         playToggleSound(var11.isEnabled());
         return true;
      } else if (this.modeOptions != null) {
         if (var5 != ll1111Il1l1l1lII111.vZ && var5 != ll1111Il1l1l1lII111.wa) {
            return false;
         }

         this.expanded = !this.expanded;
         this.modeOptions.clearBounds();
         II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
         return true;
      } else if (this.bindSetting == null || this.setting instanceof Il1Ill11IllII1 && (this.valueBounds == null || !this.valueBounds.contains(var1, var3))) {
         if (this.setting instanceof ButtonSetting var10) {
            var10.toggle();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().ll1IIl1l1IlIIIl();
            return true;
         } else if (this.setting instanceof StringSetting var9) {
            this.editing = true;
            this.editBuffer = new StringBuilder(var9.getValue() == null ? "" : var9.getValue());
            this.editOriginal = this.editBuffer.toString();
            this.editStartAt = System.currentTimeMillis();
            this.typedAt = -1L;
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
         } else if (!this.children.isEmpty()) {
            this.expanded = !this.expanded;
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
         } else {
            return true;
         }
      } else {
         if (this.bindMouse(var5)) {
            return true;
         }

         if (var5 == ll1111Il1l1l1lII111.wa) {
            this.cancelBinding();
            this.bindSetting.setBind(-1, 0);
            this.bindLabel.cleared();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().lIIl111111l1I11l11I11l1l1Il();
         } else {
            this.keyBeforeBinding = this.binding
               ? this.keyBeforeBinding
               : BindLabel.text(false, this.bindSetting.getKeyCode(), this.bindSetting.getModifiers());
            this.binding = true;
            this.bindLabel.waiting();
            BindCapture.begin(this);
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
         }

         return true;
      }
   }

   private void commitNumberEdit(boolean var1) {
      if (this.setting instanceof NumberSetting var2) {
         String var6 = this.editBuffer == null ? "" : this.editBuffer.toString().trim();
         Float var4 = parseNumber(var6);
         if (var4 == null) {
            if (!var1 && !var6.isEmpty()) {
               this.shakeAt = System.currentTimeMillis();
               II1Il11l111II11IIl.l1I1IlllIlI().Animation().II1I1III1IIlI1IlI();
            } else {
               this.endNumberEdit();
            }
         } else {
            float var5 = snap(var2, var4);
            if (Float.compare(var2.IlIIl1IIl1IlI1IIl1Il1(), var5) != 0) {
               var2.IllIIlIlllIIIIl1lIIl(var5);
            }

            this.endNumberEdit();
            this.flashAt = System.currentTimeMillis();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().lIIIII1IIlIll1Il11();
         }
      } else {
         this.endNumberEdit();
      }
   }

   public void beginEdit() {
      if (!this.editing && this.setting instanceof StringSetting var1) {
         this.editing = true;
         this.editBuffer = new StringBuilder(var1.getValue() == null ? "" : var1.getValue());
         this.editOriginal = this.editBuffer.toString();
         this.editStartAt = System.currentTimeMillis();
         this.typedAt = -1L;
      }
   }

   private static Float parseNumber(String var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = var0.trim().replace(',', '.');
      if (!var1.isEmpty() && !var1.equals("-") && !var1.equals(".") && !var1.equals("-.")) {
         try {
            float var2 = Float.parseFloat(var1);
            return Float.isFinite(var2) ? var2 : null;
         } catch (NumberFormatException var3) {
            return null;
         }
      } else {
         return null;
      }
   }

   private boolean valueStrong() {
      if (this.setting instanceof BooleanSetting var3) {
         return var3.isEnabled();
      } else {
         return this.setting instanceof KeybindSetting var1 ? var1.getKeyCode() != -1 : true;
      }
   }

   private String label() {
      return this.setting.getName();
   }

   private float dragPercent(double var1) {
      if (!Float.isNaN(this.trackLeftPx) && !(this.trackSpanPx <= 0.0F)) {
         float var3 = this.fineDrag ? 0.25F : 1.0F;
         return this.anchorPercent + (float)(var1 - this.anchorMouseX) / this.trackSpanPx * var3;
      } else {
         return this.anchorPercent;
      }
   }

   private float labelLimit(float var1, float var2, float var3) {
      float var4 = var1 + var2 - 8.0F - var3;
      Font var6 = Fonts.NEW_MEDIUM.getFont(5.01F);
      float var5;
      if (this.setting instanceof NumberSetting) {
         float var8 = Float.isNaN(this.sharedTrackSpan) ? 18.0F : this.sharedTrackSpan;
         var5 = 30.0F + var8;
      } else if (this.setting instanceof BooleanSetting) {
         lI1llIl1lllIl111Il11l var9 = II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll();
         var5 = Math.max(var6.width(var9.translate("gui.inspector.on")), var6.width(var9.translate("gui.inspector.off"))) + GuiStyle.PADDING.intValue() + 9.0F;
      } else if (this.setting instanceof ColorSetting) {
         var5 = var6.width("FFFFFF") + GuiStyle.PADDING.intValue() + 7.0F + 1.0F;
      } else if (this.bindSetting != null) {
         String var10 = BindLabel.text(this.binding, this.bindSetting.getKeyCode(), this.bindSetting.getModifiers());
         var5 = Math.max(30.0F, var6.width(var10 == null ? "+" : var10));
      } else if (this.setting instanceof ModeSetting var7) {
         String var12 = this.expanded ? String.valueOf(var7.getValues().size()) : (var7.IlI1ll1lIIl1() == null ? "—" : var7.IlI1ll1lIIl1().getName());
         var5 = Math.min(Math.max(0.0F, var4 * 0.45F), Math.max(10.0F, var6.width(var12)));
      } else if (this.blockPicker != null) {
         var5 = var6.width(this.valueText()) + GuiStyle.PADDING.intValue() + 17.0F;
      } else {
         var5 = Math.max(30.0F, Math.min(var6.width(this.valueText()), var4 * 0.45F));
      }

      return Math.max(0.0F, var4 - var5 - GuiStyle.PADDING.intValue() - (this.expandable() ? 7.0F : 0.0F));
   }

   private void cancelNumberEdit() {
      this.endNumberEdit();
      this.shakeAt = System.currentTimeMillis();
      II1Il11l111II11IIl.l1I1IlllIlI().Animation().II1I1III1IIlI1IlI();
   }

   private float pickerWidth(float var1) {
      return Math.max(40.0F, var1 - 16.0F - this.depth * 8.0F);
   }

   private void renderTrack(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      String var8,
      Font var9,
      float var10,
      float var11,
      float var12,
      ZenithStyle var13,
      boolean var14
   ) {
      Color var15 = var13.getPrimaryColor().lI11lIl11Il11111llll();
      float var16 = this.dragAnimation.II1Il11l111II11IIl(this.dragging ? 1.0F : 0.0F);
      float var17 = var11 - 30.0F;
      this.numberTextBounds = new MojangApi(var17 + 2.0F, var4, var11 + 8.0F - var17 - 2.0F, var5);
      boolean var18 = !this.dragging && this.numberTextBounds.contains(var2, var3);
      float var19 = this.numberHover.II1Il11l111II11IIl(!var18 && !var14 ? 0.0F : 1.0F);
      float var20 = this.editOpen.II1Il11l111II11IIl(var14 ? 1.0F : 0.0F);
      if (!var14 && !(var20 > 0.01F)) {
         Color var21 = var13.getTextEnable().lI11lIl11Il11111llll().IllI1l1l1(var15, Math.max(var16 * 0.6F, var19 * 0.35F));
         float var22 = this.valueRoll.draw(var1, var9, var8, var11 + this.shakeOffset(), var10, var21.I1lllIIlIlll(var6), this.numberDirection);
         if (var19 > 0.01F) {
            float var23 = var22 * var19;
            float var24 = var10 + var9.height() + 1.0F;

            for (float var25 = 0.0F; var25 < var23; var25 += 2.0F) {
               var1.drawRect(var11 - var23 + var25, var24, Math.min(1.0F, var23 - var25), 0.5F, var15.I1lllIIlIlll(0.6F * var19 * var6));
            }
         }
      } else {
         this.renderNumberEditing(var1, var9, var11, var10, var6, var13, var20, var14, var8);
      }

      this.trackSpanPx = Float.isNaN(this.sharedTrackSpan) ? MathHelper.clamp(var17 - var12 - GuiStyle.PADDING.intValue(), 18.0F, 34.0F) : this.sharedTrackSpan;
      this.trackLeftPx = var17 - this.trackSpanPx;
      boolean var32 = this.bounds != null && this.trackBounds(var4, var5).l1I1IlllIlI(var2, var3, 4.0F);
      float var33 = Math.max(var16, var32 ? 0.4F : 0.0F);
      float var34 = 1.0F;
      float var35 = var4 + var5 / 2.0F - var34 / 2.0F;
      var1.drawRect(this.trackLeftPx, var35, this.trackSpanPx, var34, var13.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var6 * 3.0F));
      float var36 = this.edgeHitAt < 0L ? 1.0F : MathHelper.clamp((float)(System.currentTimeMillis() - this.edgeHitAt) / 380.0F, 0.0F, 1.0F);
      if (var36 >= 1.0F) {
         this.edgeHitAt = -1L;
      }

      float var26 = var36 >= 1.0F ? 0.0F : MathHelper.sin(var36 * (float) Math.PI * 3.0F) * (1.0F - var36) * 2.2F * this.edgeSide;
      float var27 = MathHelper.clamp(var7, 0.0F, 1.0F);
      float var28 = this.trackLeftPx + this.trackSpanPx * var27 + var26;
      var1.drawRect(this.trackLeftPx, var35, Math.max(0.0F, var28 - this.trackLeftPx), var34, var15.I1lllIIlIlll(var6));
      if (var36 < 1.0F) {
         float var29 = this.edgeSide < 0 ? this.trackLeftPx : this.trackLeftPx + this.trackSpanPx;
         float var30 = 3.5F * (1.0F - var36) + 1.0F;
         var1.drawRoundedRect(
            var29 - var30,
            var4 + var5 / 2.0F - var30,
            var30 * 2.0F,
            var30 * 2.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var30),
            var15.I1lllIIlIlll(0.35F * (1.0F - var36) * var6)
         );
      }

      float var37 = 5.0F;
      float var38 = 1.5F;
      if (var16 > 0.01F) {
         float var31 = 3.5F;
         var1.drawRoundedRect(
            var28 - var31 + var38 / 2.0F,
            var4 + var5 / 2.0F - var31,
            var31 * 2.0F,
            var31 * 2.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var31),
            var15.I1lllIIlIlll(0.2F * var16 * var6)
         );
      }

      var1.drawRect(
         var28 - var38 / 2.0F + 0.25F,
         var4 + var5 / 2.0F - var37 / 2.0F,
         var38,
         var37,
         var15.IllI1l1l1(Color.Sa, 0.15F * var33 + 0.15F * var16).I1lllIIlIlll(var6)
      );
   }

   @Override
   public boolean bindMouse(ll1111Il1l1l1lII111 var1) {
      if (this.binding && BindCapture.owner() != this) {
         this.binding = false;
      }

      if (this.binding && this.bindSetting != null && this.setting.isVisible() && MouseBindTarget.bindable(var1)) {
         this.bindSetting.setBind(var1.II11llI1lllIII11llIIllIIIIl(), 0);
         this.binding = false;
         BindCapture.end(this);
         this.bindLabel.set();
         II1Il11l111II11IIl.l1I1IlllIlI().Animation().IIlII11l1I1I11ll();
         return true;
      } else {
         return false;
      }
   }

   public boolean isVisible() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.visibleAnimation.I1IlII1l1l1lll() > 0.001F || this.setting.isVisible();
      }
   }

   private boolean expandable() {
      return !this.children.isEmpty() || this.picker != null || this.modeOptions != null || this.blockPicker != null;
   }

   private void renderValue(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9,
      float var10
   ) {
      Font var11 = Fonts.NEW_MEDIUM.getFont(5.01F);
      float var12 = var4 + var6 - 8.0F;
      float var13 = var12 - var10 - GuiStyle.PADDING.intValue();
      float var14 = var5 + (var7 - var11.height()) / 2.0F;
      if (this.setting instanceof NumberSetting var32) {
         float var42 = var32.IlIIl1IIl1IlI1IIl1Il1();
         if (!Float.isNaN(this.lastNumber) && var42 != this.lastNumber) {
            this.numberDirection = var42 > this.lastNumber ? 1 : -1;
         }

         this.lastNumber = var42;
         boolean var48 = this.editing && numberEditRow == this;
         Float var53 = var48 ? parseNumber(this.editBuffer.toString()) : null;
         float var57 = var53 != null ? snap(var32, var53) : var42;
         this.renderTrack(
            var1, var2, var3, var5, var7, var8, this.springNumber(var32, var57), this.numberText(var32, var42), var11, var14, var12, var10, var9, var48
         );
         this.valueBounds = this.trackBounds(var5, var7);
      } else if (this.setting instanceof ColorSetting var31) {
         boolean var41 = this.expanded;
         Color var47 = var31.lI11lIl11Il11111llll();
         this.shownColor = this.shownColor == null ? var47 : this.shownColor.IllI1l1l1(var47, 1.0F - (float)Math.exp(-this.frameDt * 18.0F));
         int var52 = var47.ll1Il1I111I1II11l1() << 16 | var47.I11l1III1l11l1llII() << 8 | var47.l111lIlll1l();
         if (this.hexText == null || var52 != this.hexKey) {
            this.hexKey = var52;
            this.hexText = String.format("%02X%02X%02X", var47.ll1Il1I111I1II11l1(), var47.I11l1III1l11l1llII(), var47.l111lIlll1l());
         }

         String var56 = this.hexText;
         float var58 = this.hexRoll.draw(var1, var11, var56, var12, var14, var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var8), 1);
         float var21 = this.expandAnimation.I1IlII1l1l1lll();
         float var22 = 7.0F + var21;
         float var23 = var12 - var58 - GuiStyle.PADDING.intValue() - var22;
         float var24 = var5 + (var7 - var22) / 2.0F;
         float var25 = this.pickerToggledAt < 0L ? 1.0F : MathHelper.clamp((float)(System.currentTimeMillis() - this.pickerToggledAt) / 420.0F, 0.0F, 1.0F);
         if (var25 < 1.0F && var41) {
            float var26 = var25 * 4.0F;
            var1.drawRoundedBorder(
               var23 - var26,
               var24 - var26,
               var22 + var26 * 2.0F,
               var22 + var26 * 2.0F,
               0.5F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var26 * 0.6F),
               this.shownColor.CosmeticsCatalog(1.0F).I1lllIIlIlll((1.0F - var25) * (1.0F - var25) * var8)
            );
         }

         var1.drawRect(var23 + 0.5F, var24 + 0.5F, var22 - 1.0F, var22 - 1.0F, this.shownColor.I1lllIIlIlll(var8));
         var1.drawRoundedBorder(
            var23,
            var24,
            var22,
            var22,
            0.1F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO,
            var9.getFieldBorder()
               .lI11lIl11Il11111llll()
               .I1lllIIlIlll(var8 * 3.0F)
               .IllI1l1l1(var9.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var8), var21)
         );
         this.valueBounds = new MojangApi(var23, var5, var12 - var23, var7);
         this.valueLeftPx = var23;
      } else if (this.setting instanceof BooleanSetting var30) {
         String var40 = this.valueText();
         float var46 = this.valueRoll
            .draw(
               var1,
               var11,
               var40,
               var12,
               var14,
               var30.isEnabled()
                  ? var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var8)
                  : var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8),
               var30.isEnabled() ? 1 : -1
            );
         float var51 = var12 - var46 - GuiStyle.PADDING.intValue() - 9.0F;
         this.renderSwitch(var1, var51, var5 + (var7 - 5.0F) / 2.0F, this.toggleAnimation.II1Il11l111II11IIl(var30.isEnabled() ? 1.0F : 0.0F), var8, var9);
         this.valueBounds = new MojangApi(var51, var5, var12 - var51, var7);
      } else if (this.bindSetting == null) {
         if (this.setting instanceof ModeSetting var29) {
            this.renderModeValue(var1, var29, var12, var14, var5, var7, var11, var8, var9, var13);
         } else if (this.editing && this.setting instanceof StringSetting) {
            this.renderEditing(var1, var11, var12, var14, var5, var7, var8, var9, var13);
         } else if (this.blockPicker != null && this.setting instanceof Il111IlI1lI1I1IIIl11lll11l1I var28) {
            String var39 = this.valueText();
            float var45 = this.valueRoll
               .draw(
                  var1,
                  var11,
                  var39,
                  var12,
                  var14,
                  (var28.ll1l1l1I1l1II111l1IIllIl1lI1I().isEmpty() ? var9.getTextTertiary() : var9.getTextEnable()).lI11lIl11Il11111llll().I1lllIIlIlll(var8),
                  this.counterDirection(var39)
               );
            float var50 = var12 - var45;
            float var55 = var50 - GuiStyle.PADDING.intValue();
            float var20 = this.blockPicker.renderSummary(var1, var55, var5 + var7 / 2.0F, var8);
            this.valueLeftPx = var20 < var55 ? var20 : var50;
            this.valueBounds = new MojangApi(this.valueLeftPx, var5, var12 - this.valueLeftPx + 8.0F, var7);
         } else {
            Color var27 = this.valueStrong() ? var9.getTextEnable().lI11lIl11Il11111llll() : var9.getTextTertiary().lI11lIl11Il11111llll();
            float var38 = this.flashProgress();
            if (var38 < 1.0F) {
               var27 = var27.IllI1l1l1(var9.getPrimaryColor().lI11lIl11Il11111llll(), (1.0F - var38) * (1.0F - var38));
            }

            float var44 = var12 + this.shakeOffset();
            if (this.setting instanceof ButtonSetting) {
               var44 += 1.5F * this.hoverAnimation.I1IlII1l1l1lll();
            }

            String var49 = fit(var11, this.valueText(), var13);
            float var54 = this.valueRoll.draw(var1, var11, var49, var44, var14, var27.I1lllIIlIlll(var8), this.counterDirection(var49));
            this.valueBounds = new MojangApi(var12 - Math.max(var54, 30.0F), var5, Math.max(var54, 30.0F) + 8.0F, var7);
            this.valueLeftPx = var12 - var54;
         }
      } else {
         boolean var15 = this.bounds != null && this.bounds.contains(var2, var3);
         ScreenRect var35 = var1.scissorStack.peekLast();
         if (var35 != null) {
            Matrix3x2fStack var17 = var1.getMatrices();
            float var18 = var17.m00() * var2 + var17.m10() * var3 + var17.m20();
            float var19 = var17.m01() * var2 + var17.m11() * var3 + var17.m21();
            var15 &= var18 >= var35.getLeft() && var18 < var35.getRight() && var19 >= var35.getTop() && var19 < var35.getBottom();
         }

         String var43 = BindLabel.text(this.binding, this.bindSetting.getKeyCode(), this.bindSetting.getModifiers());
         if (var43 == null && this.setting instanceof Il1Ill11IllII1) {
            var43 = "+";
         }

         this.valueBounds = this.bindLabel
            .render(
               var1,
               var15 ? var2 : Float.NaN,
               var15 ? var3 : Float.NaN,
               var5,
               var7,
               var12,
               var43,
               this.binding,
               var11,
               var10 + GuiStyle.PADDING.intValue(),
               var15,
               var8,
               null,
               var9
            );
         if (var15 && this.setting instanceof Il1Ill11IllII1 && this.valueBounds != null && this.valueBounds.contains(var2, var3)) {
            HoverInfo.request(this.bindSetting.getName(), this.bindSetting.getDescription());
         }
      }
   }

   private static String plainNumber(NumberSetting var0, float var1) {
      return String.format(Locale.US, "%." + decimals(var0) + "f", var1);
   }

   private String numberText(NumberSetting var1, float var2) {
      NumberSetting.II1Il11l111II11IIl var3 = var1.l11llI1II1Il1l1III1();
      if (this.numberText == null || Float.floatToIntBits(var2) != Float.floatToIntBits(this.numberTextValue) || var3 != this.numberTextDisplay) {
         this.numberText = formatNumber(var1, var2) + var1.getSuffix();
         this.numberTextValue = var2;
         this.numberTextDisplay = var3;
      }

      return this.numberText;
   }

   private MojangApi trackBounds(float var1, float var2) {
      return new MojangApi(this.trackLeftPx, var1, this.trackSpanPx, var2);
   }

   private static void drawKeyLetters(
      org.zenith.utility.render.display.base.Animation var0,
      Font var1,
      String var2,
      float var3,
      float var4,
      long var5,
      Color var7,
      Color var8,
      int var9
   ) {
      float var10 = var3 - var1.width(var2) / 2.0F;
      int var11 = var2.length();
      boolean var12 = var9 == 1;
      boolean var13 = var9 == 2;

      for (int var14 = 0; var14 < var11; var14++) {
         String var15 = String.valueOf(var2.charAt(var14));
         float var16 = var1.width(var15);
         float var17 = 0.0F;
         float var18 = 0.0F;
         float var19 = 1.0F;
         Color var20 = var7;
         if (var5 != Long.MAX_VALUE) {
            if (var12) {
               float var21 = MathHelper.clamp((float)(var5 - var14 * 35L) / 420.0F, 0.0F, 1.0F);
               var18 = -4.0F * (float)(Math.exp(-7.0F * var21) * Math.cos(11.0F * var21));
               var19 = Math.min(1.0F, var21 * 4.0F);
               var20 = var7.IllI1l1l1(
                  var8.IllI1l1l1(Color.Sa, 0.5F).IlI11I1llI1IIlIIIIlII1l1(var7.I1I111Il11l11lIlIll11I11l()),
                  (1.0F - var21) * (1.0F - var21)
               );
            } else if (var13) {
               float var23 = MathHelper.clamp((float)(var5 - (var11 - 1 - var14) * 28L) / 340.0F, 0.0F, 1.0F);
               var18 = 4.5F * var23 * var23;
               var17 = (hash01(var14 * 31 + var11) - 0.5F) * 3.5F * var23;
               var19 = 1.0F - var23;
            } else {
               float var24 = MathHelper.clamp((float)(var5 - var14 * 18L) / 200.0F, 0.0F, 1.0F);
               float var22 = 1.0F - var24;
               var18 = var22 * var22 * var22 * 3.0F;
               var19 = var24;
            }
         }

         if (var19 > 0.01F) {
            var0.drawText(var1, var15, var10 + var17, var4 + var18, var20.I1lllIIlIlll(var19));
         }

         var10 += var16;
      }
   }

   public boolean keyPressed(KeyInput var1) {
      return this.keyPressed(var1.key(), var1.scancode(), var1.modifiers());
   }

   public void render(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6, float var7
   ) {
      if (this.binding && BindCapture.owner() != this) {
         this.binding = false;
      }

      if (this.modeOptions != null) {
         this.modeOptions.clearBounds();
      }

      this.visibleAnimation.II1Il11l111II11IIl(this.setting.isVisible() ? 1.0F : 0.0F);
      float var8 = this.visibleAnimation.I1IlII1l1l1lll();
      if (this.blockPicker != null && !this.setting.isVisible()) {
         this.blockPicker.close();
      }

      if (!(var8 <= 0.001F)) {
         ZenithStyle var9 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         if (var9 != null) {
            long var10 = System.currentTimeMillis();
            this.frameDt = this.lastFrameAt == 0L ? 0.0F : Math.min(0.05F, (float)(var10 - this.lastFrameAt) / 1000.0F);
            this.lastFrameAt = var10;
            float var12 = var7 * var8;
            float var13 = this.ownHeight() * var8;
            this.bounds = new MojangApi(var4, var5, var6, var13);
            boolean var14 = this.bounds.contains(var2, var3);
            float var15 = this.hoverAnimation.II1Il11l111II11IIl(var14 ? 1.0F : 0.0F);
            if (var15 > 0.01F) {
               var1.drawRect(var4, var5, var6, var13, var9.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(2.0F).I1lllIIlIlll(var12 * var15));
            }

            if (var14) {
               HoverInfo.request(this.label(), this.setting.getDescription());
            }

            this.renderFlash(var1, var4, var5, var6, var13, var10, var12, var9);
            var4 += (1.0F - var8) * 8.0F;
            float var16 = var4 + 8.0F + this.depth * 8.0F;
            Font var17 = Fonts.NEW_MEDIUM.getFont(5.2F);
            float var18 = var5 + (var13 - var17.height()) / 2.0F;
            Color var19 = var9.getTextSecondary()
               .lI11lIl11Il11111llll()
               .IllI1l1l1(var9.getTextEnable().lI11lIl11Il11111llll(), var14 ? 0.6F : 0.0F)
               .I1lllIIlIlll(var12);
            if (II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().isRenderIcon()) {
               this.subjectGlyph.draw(var1, var16, var5 + (var13 - 6.0F) / 2.0F, 6.0F, var19);
            }

            float var20 = var4 + this.labelOffset();
            String var21 = this.label();
            float var22 = this.labelLimit(var4, var6, var20);
            if (this.labelScroll == null) {
               this.labelScroll = new HoverScrollText();
            }

            float var23 = this.labelScroll.render(var1, var17, var21, var20, var18, var22, var19, var14);
            float var24 = var20 + var23;
            this.valueLeftPx = Float.NaN;
            this.renderValue(var1, var2, var3, var4, var5, var6, var13, var12, var9, this.expandable() ? var24 + 7.0F : var24);
            if (this.expandable() && !Float.isNaN(this.valueLeftPx)) {
               MenuGlyph.drawChevron(
                  var1, this.valueLeftPx - GuiStyle.PADDING.intValue() - 5.0F, var5 + var13 / 2.0F, this.expandAnimation.I1IlII1l1l1lll(), var19
               );
            }

            float var25 = this.expandAnimation.II1Il11l111II11IIl(this.expanded ? 1.0F : 0.0F);
            if (!(var25 <= 0.001F)) {
               if (this.modeOptions != null) {
                  float var45 = Math.max(0.0F, var6 - 16.0F - this.depth * 8.0F);
                  float var49 = var5 + var13;
                  float var53 = this.modeOptions.height(var45) * var25 * var8;
                  var1.enableScissor(var4, var49, var4 + var6, var49 + var53);

                  try {
                     this.modeOptions
                        .render(
                           var1,
                           this.modeHoverAllowed ? var2 : Float.NaN,
                           this.modeHoverAllowed ? var3 : Float.NaN,
                           var4 + 8.0F + this.depth * 8.0F,
                           var49,
                           var45,
                           var53,
                           var12 * var25,
                           this.expanded && var8 > 0.99F && var7 > 0.99F,
                           var9
                        );
                  } finally {
                     var1.disableScissor();
                  }
               } else if (this.picker != null) {
                  float var44 = this.pickerWidth(var6);
                  this.pickerHeight = this.picker.height(var44);
                  float var48 = this.pickerHeight * var25 * var8;
                  float var52 = var5 + var13;
                  var1.enableScissor(var4, var52, var4 + var6, var52 + var48);
                  this.picker.render(var1, var2, var3, var4 + 8.0F + this.depth * 8.0F, var52, var44, var12);
                  var1.disableScissor();
               } else if (this.blockPicker != null) {
                  float var43 = this.pickerWidth(var6);
                  this.pickerHeight = this.blockPicker.height(var43);
                  float var47 = this.pickerHeight * var25 * var8;
                  float var51 = var5 + var13;
                  var1.enableScissor(var4, var51, var4 + var6, var51 + var47);

                  try {
                     this.blockPicker.render(var1, var2, var3, var4 + 8.0F + this.depth * 8.0F, var51, var43, var12);
                  } finally {
                     var1.disableScissor();
                  }
               } else if (!this.children.isEmpty()) {
                  float var26 = 0.0F;

                  for (InspectorRow var28 : this.children) {
                     if (var28.isVisible()) {
                        var26 += var28.height();
                     }
                  }

                  float var46 = var26 * var25;
                  float var50 = var5 + var13;
                  var1.enableScissor(var4, var50, var4 + var6, var50 + var46);
                  boolean var29 = var2 >= var4 && var2 <= var4 + var6 && var3 >= var50 && var3 <= var50 + var46;
                  float var30 = var50;
                  int var31 = 0;

                  for (InspectorRow var33 : this.children) {
                     if (var33.isVisible()) {
                        float var34 = MathHelper.clamp(var25 * 1.5F - var31 * 0.07F, 0.0F, 1.0F);
                        float var35 = 1.0F - (1.0F - var34) * (1.0F - var34);
                        var33.modeHoverAllowed = this.modeHoverAllowed && var29;
                        var33.render(var1, var2, var3, var4 + (1.0F - var35) * 7.0F, var30, var6, var12 * var35);
                        var30 += var33.height();
                        var31++;
                     }
                  }

                  var1.disableScissor();
               }
            }
         }
      }
   }

   private String valueText() {
      if (this.setting instanceof BooleanSetting var11) {
         return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var11.isEnabled() ? "gui.inspector.on" : "gui.inspector.off");
      } else if (this.setting instanceof ModeSetting var10) {
         return var10.IlI1ll1lIIl1() == null ? "-" : var10.IlI1ll1lIIl1().getName().toLowerCase(Locale.ROOT);
      } else if (this.setting instanceof KeybindSetting var9) {
         if (this.binding) {
            return "...";
         }

         int var20 = var9.getKeyCode();
         if (var20 != -1 && var20 != 0) {
            try {
               String var21 = I1llIl11Il.lI1lIIlIIll1(var20, var9.getModifiers());
               return var21 != null && !var21.isBlank() ? var21.toUpperCase() : "-";
            } catch (Exception var5) {
               return "-";
            }
         } else {
            return "-";
         }
      } else if (this.setting instanceof ListSetting var8) {
         int var19 = 0;

         for (ListSetting.II1Il11l111II11IIl var4 : var8.l1l1lII1Il1ll()) {
            if (var4.isEnabled()) {
               var19++;
            }
         }

         return var19 + "/" + var8.l1l1lII1Il1ll().size();
      } else if (this.setting instanceof GroupSetting var7) {
         return String.valueOf(var7.getSettings().size());
      } else if (this.setting instanceof StringSetting var6) {
         if (this.editing) {
            return this.editBuffer + "_";
         }

         String var18 = var6.getValue();
         return var18 != null && !var18.isBlank() ? var18 : "-";
      } else if (this.setting instanceof Il111IlI1lI1I1IIIl11lll11l1I var1) {
         return String.valueOf(var1.ll1l1l1I1l1II111l1IIllIl1lI1I().size());
      } else {
         return this.setting instanceof ButtonSetting ? "›" : "";
      }
   }

   private float shakeOffset() {
      if (this.shakeAt < 0L) {
         return 0.0F;
      } else {
         float var1 = MathHelper.clamp((float)(System.currentTimeMillis() - this.shakeAt) / 360.0F, 0.0F, 1.0F);
         if (var1 >= 1.0F) {
            this.shakeAt = -1L;
            return 0.0F;
         } else {
            return MathHelper.sin(var1 * (float) Math.PI * 6.0F) * 2.0F * (1.0F - var1);
         }
      }
   }

   private static float normalized(NumberSetting var0, float var1) {
      float var2 = var0.III11ll1llIlIlI1lllIIl111I1() - var0.l1I1l1lIIlI1I1lIl11lI1I();
      return var2 <= 0.0F ? 0.0F : MathHelper.clamp((var1 - var0.l1I1l1lIIlI1I1lIl11lI1I()) / var2, 0.0F, 1.0F);
   }

   private static void band(
      org.zenith.utility.render.display.base.Animation var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      Color var7,
      Color var8
   ) {
      float var9 = Math.max(var1, var3);
      float var10 = Math.min(var2, var3 + var5);
      if (!(var10 - var9 <= 0.1F)) {
         float var11 = var2 - var1;
         Color var12 = var7.IllI1l1l1(var8, (var9 - var1) / var11);
         Color var13 = var7.IllI1l1l1(var8, (var10 - var1) / var11);
         var0.drawRoundedRect(
            var9,
            var4,
            var10 - var9,
            var6,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO,
            lIIl11l111lIIl1ll.II1Il11l111II11IIl(var12, var12, var13, var13)
         );
      }
   }

   public static void alignTracks(List<InspectorRow> var0, float var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      float var2 = 34.0F;

      for (InspectorRow var4 : var0) {
         var4.prepareLayout(var1);
         var2 = Math.min(var2, var4.narrowestTrack(var1));
      }

      for (InspectorRow var6 : var0) {
         var6.shareTrack(var2);
      }
   }

   public boolean isEditing() {
      return this.editing;
   }

   private void renderNumberEditing(
      org.zenith.utility.render.display.base.Animation var1,
      Font var2,
      float var3,
      float var4,
      float var5,
      ZenithStyle var6,
      float var7,
      boolean var8,
      String var9
   ) {
      long var10 = System.currentTimeMillis();
      Color var12 = var6.getPrimaryColor().lI11lIl11Il11111llll();
      float var13 = this.shakeOffset();
      float var14 = 27.0F;
      String var15 = this.setting instanceof NumberSetting var16 ? var16.getSuffix() : "";
      String var34 = var8 ? this.editBuffer.toString() : var9;
      float var35 = var8 && !var15.isEmpty() ? var2.width(var15) : 0.0F;
      String var18 = var34;

      while (!var18.isEmpty() && var2.width(var18) > var14 - var35 - 2.0F) {
         var18 = var18.substring(1);
      }

      float var19 = var8 ? 1.0F : 0.0F;
      float var20 = var3 + var13;
      float var21 = var20 - var35;
      float var22 = var21 - var19;
      float var23 = var2.width(var18);
      float var24 = var22 - var23;
      float var25 = Math.max(var23 + var35 + var19 + 4.0F, 12.0F);
      float var26 = var20 - var25 + 1.5F;
      float var27 = var4 - 1.5F;
      float var28 = var2.height() + 3.0F;
      var1.drawRoundedRect(
         var26,
         var27,
         var25,
         var28,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
         var6.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(2.5F).IllI1l1l1(var12.I1lllIIlIlll(0.12F), 0.6F).I1lllIIlIlll(var5 * var7)
      );
      Color var29 = var6.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var5);
      if (var8 && this.editReplace && !var18.isEmpty()) {
         var1.drawRoundedRect(
            var24 - 0.5F,
            var4 - 0.5F,
            var23 + 1.0F,
            var2.height() + 1.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.5F),
            var12.I1lllIIlIlll(0.35F * var5 * var7)
         );
      }

      float var30 = var8 && this.typedAt >= 0L ? MathHelper.clamp((float)(var10 - this.typedAt) / 160.0F, 0.0F, 1.0F) : 1.0F;
      if (var30 < 1.0F && !var18.isEmpty()) {
         String var31 = var18.substring(0, var18.length() - 1);
         String var32 = var18.substring(var18.length() - 1);
         var1.drawText(var2, var31, var24, var4, var29);
         float var33 = 1.0F - (1.0F - var30) * (1.0F - var30);
         var1.drawText(
            var2, var32, var24 + var2.width(var31), var4 + (1.0F - var33) * 2.5F, var29.IllI1l1l1(var12.I1lllIIlIlll(var5), 1.0F - var33).I1lllIIlIlll(var33)
         );
      } else {
         var1.drawText(var2, var18, var24, var4, var29);
      }

      if (var35 > 0.0F) {
         var1.drawText(var2, var15, var21, var4, var6.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var5 * var7));
      }

      if (var8 && !this.editReplace) {
         float var36 = 0.35F + 0.65F * (0.5F + 0.5F * MathHelper.cos((float)var10 / 170.0F));
         var1.drawRect(var22 + 0.2F, var4 - 0.5F, 0.6F, var2.height() + 1.0F, var12.I1lllIIlIlll(var36 * var5));
      }

      float var37 = var25 * var7;
      var1.drawRect(var26 + var25 - var37, var27 + var28 - 0.5F, var37, 0.5F, var12.I1lllIIlIlll(0.8F * var5 * var7));
   }

   public void onMouseReleased(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      this.dragging = false;
      this.edgePinned = false;
      if (this.picker != null) {
         this.picker.onMouseReleased();
      }

      if (this.blockPicker != null) {
         this.blockPicker.onMouseReleased();
      }

      for (InspectorRow var7 : this.children) {
         var7.onMouseReleased(var1, var3, var5);
      }
   }

   private float labelOffset() {
      float var1 = 8.0F + this.depth * 8.0F;
      if (II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().isRenderIcon()) {
         var1 += 9.0F;
      }

      return var1;
   }

   private void renderModeValue(
      org.zenith.utility.render.display.base.Animation var1,
      ModeSetting var2,
      float var3,
      float var4,
      float var5,
      float var6,
      Font var7,
      float var8,
      ZenithStyle var9,
      float var10
   ) {
      String var11 = this.expanded ? String.valueOf(var2.getValues().size()) : (var2.IlI1ll1lIIl1() == null ? "—" : var2.IlI1ll1lIIl1().getName());
      String var12 = fit(var7, var11, Math.max(0.0F, var10));
      float var13 = this.valueRoll
         .draw(
            var1,
            var7,
            var12,
            var3 + this.shakeOffset(),
            var4,
            (this.expanded ? var9.getTextTertiary().lI11lIl11Il11111llll() : var9.getTextEnable().lI11lIl11Il11111llll()).I1lllIIlIlll(var8),
            1
         );
      this.valueLeftPx = var3 - var13;
      this.valueBounds = new MojangApi(this.valueLeftPx, var5, var13 + 8.0F, var6);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static float hash01(int var0) {
      int var1 = var0 * 668265261;
      var1 ^= var1 >>> 15;
      var1 *= -2048144789;
      var1 ^= var1 >>> 13;
      return (var1 >>> 8) / 1.6777216E7F;
   }

   public boolean charTyped(char var1, int var2) {
      if (this.editing && this.setting instanceof NumberSetting var6) {
         if (numberEditRow != this) {
            this.editing = false;
            return false;
         } else {
            this.numberCharTyped(var6, var1);
            return true;
         }
      } else if (this.editing) {
         this.editBuffer.append(var1);
         this.typedAt = System.currentTimeMillis();
         if (this.setting instanceof StringSetting var5) {
            this.publishEdit(var5);
         }

         return true;
      } else {
         if (this.expanded && this.picker != null && this.picker.charTyped(var1, var2)) {
            return true;
         }

         if (this.expanded && this.blockPicker != null && this.blockPicker.charTyped(var1, var2)) {
            return true;
         }

         if (this.expanded) {
            for (InspectorRow var7 : this.children) {
               if (var7.isVisible() && var7.charTyped(var1, var2)) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   private static float snap(NumberSetting var0, float var1) {
      float var2 = Math.min(var0.l1I1l1lIIlI1I1lIl11lI1I(), var0.III11ll1llIlIlI1lllIIl111I1());
      float var3 = Math.max(var0.l1I1l1lIIlI1I1lIl11lI1I(), var0.III11ll1llIlIlI1lllIIl111I1());
      double var4 = var1;
      double var6 = Math.abs(var0.I1IlIIl1lI1Il1ll11lI1II1l1lI1I());
      if (var6 > 0.0 && Double.isFinite(var6)) {
         var4 = Math.round((var4 - var2) / var6) * var6 + var2;
         double var8 = Math.pow(10.0, decimals(var0));
         var4 = Math.round(var4 * var8) / var8;
      }

      return (float)MathHelper.clamp(var4, var2, var3);
   }

   private float flashProgress() {
      if (this.flashAt < 0L) {
         return 1.0F;
      }

      float var1 = MathHelper.clamp((float)(System.currentTimeMillis() - this.flashAt) / 520.0F, 0.0F, 1.0F);
      if (var1 >= 1.0F) {
         this.flashAt = -1L;
      }

      return var1;
   }

   private void endNumberEdit() {
      this.editing = false;
      this.editReplace = false;
      if (numberEditRow == this) {
         numberEditRow = null;
      }
   }

   private boolean parseNumber() {
      return false;
   }

   private void renderKeyCap(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      Font var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9
   ) {
      long var10 = System.currentTimeMillis();
      Color var12 = var9.getPrimaryColor().lI11lIl11Il11111llll();
      Color var13 = var9.getTextEnable().lI11lIl11Il11111llll();
      String var14 = this.binding ? null : this.valueText();
      boolean var15 = var14 != null && !"-".equals(var14);
      float var16 = this.binding ? 17.0F : Math.max(var4.width(var14) + 6.0F, 10.0F);
      if (!this.keyCapKnown) {
         this.keyCapKnown = true;
         this.keyCapWidth.l1I1IlllIlI(var16);
      }

      float var17 = this.keyCapWidth.II1Il11l111II11IIl(var16);
      float var18 = 8.0F;
      float var19 = 1.1F;
      float var20 = var5 - var17 + this.shakeOffset();
      float var21 = var6 + (var7 - var18 - var19) / 2.0F;
      MojangApi var22 = new MojangApi(var20, var6, var17, var7);
      boolean var23 = var22.contains(var2, var3);
      float var24 = this.keyHover.II1Il11l111II11IIl(var23 && !this.binding ? 1.0F : 0.0F);
      long var25 = this.keyAnim == 0 ? Long.MAX_VALUE : var10 - this.keyAnimAt;
      if (var25 >= 720L) {
         this.keyAnim = 0;
         this.keyFrom = null;
      }

      float var27 = 0.0F;
      if (this.keyAnim == 1 && var25 < 320L) {
         float var28 = (float)var25 / 320.0F;
         var27 = var28 < 0.3F ? var28 / 0.3F : 1.0F - (var28 - 0.3F) / 0.7F;
      }

      float var40 = var21 - var24 * 0.6F + var27 * var19;
      if (this.binding) {
         float var29 = (float)(var10 % 950L) / 950.0F;
         float var30 = var29 * 4.0F;
         var1.drawRoundedBorder(
            var20 - var30,
            var40 - var30,
            var17 + var30 * 2.0F,
            var18 + var30 * 2.0F,
            0.5F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F + var30),
            var12.I1lllIIlIlll((1.0F - var29) * (1.0F - var29) * 0.6F * var8)
         );
      }

      if (this.keyAnim == 1 && var25 < 480L) {
         float var41 = (float)var25 / 480.0F;
         float var43 = (1.0F - (1.0F - var41) * (1.0F - var41)) * 5.0F;
         var1.drawRoundedBorder(
            var20 - var43,
            var40 - var43,
            var17 + var43 * 2.0F,
            var18 + var43 * 2.0F,
            0.6F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F + var43),
            var12.IllI1l1l1(Color.Sa, 0.3F).I1lllIIlIlll((1.0F - var41) * (1.0F - var41) * var8)
         );
      }

      var1.drawRoundedRect(
         var20,
         var21 + var19,
         var17,
         var18,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F),
         Color.Sb.I1lllIIlIlll((0.35F + 0.15F * var24) * var8)
      );
      Color var42 = var9.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(2.4F).IllI1l1l1(var13, 0.06F * var24);
      Color var44 = var9.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(4.0F).IllI1l1l1(var13.I1lllIIlIlll(0.5F), 0.4F * var24);
      if (this.binding) {
         float var31 = 0.5F + 0.5F * MathHelper.sin((float)var10 / 170.0F);
         var42 = var42.IllI1l1l1(var12.I1lllIIlIlll(0.35F), 0.5F + 0.25F * var31);
         var44 = var12.I1lllIIlIlll(0.5F + 0.5F * var31);
      }

      if (this.keyAnim == 1 && var25 < 520L) {
         float var45 = 1.0F - (float)var25 / 520.0F;
         var42 = var42.IllI1l1l1(var12.IllI1l1l1(Color.Sa, 0.35F), 0.6F * var45 * var45);
         var44 = var44.IllI1l1l1(var12, var45);
      }

      var1.drawRoundedRect(var20, var40, var17, var18, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F), var42.I1lllIIlIlll(var8));
      var1.drawRoundedBorder(
         var20, var40, var17, var18, 0.1F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F), var44.I1lllIIlIlll(var8)
      );
      float var46 = var20 + var17 / 2.0F;
      float var32 = var40 + (var18 - var4.height()) / 2.0F;
      if (this.binding) {
         for (int var33 = 0; var33 < 3; var33++) {
            float var34 = Math.max(0.0F, MathHelper.sin((float)var10 / 130.0F - var33 * 0.9F)) * 1.2F;
            var1.drawRoundedRect(
               var46 + (var33 - 1) * 2.8F - 0.6F,
               var40 + var18 / 2.0F - 0.6F - var34,
               1.2F,
               1.2F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.6F),
               var12.IllI1l1l1(Color.Sa, 0.3F).I1lllIIlIlll(var8)
            );
         }
      } else {
         Color var47 = (var15 ? var13 : var9.getTextTertiary().lI11lIl11Il11111llll()).IllI1l1l1(var13, 0.3F * var24);
         if (this.keyAnim == 2 && this.keyFrom != null) {
            drawKeyLetters(var1, var4, this.keyFrom, var46, var32, var25, var47.I1lllIIlIlll(var8), var12, 2);
         }

         long var49 = this.keyAnim == 2 ? var25 - 150L : (this.keyAnim == 1 ? var25 - 60L : Long.MAX_VALUE);
         drawKeyLetters(var1, var4, var14, var46, var32, var49, var47.I1lllIIlIlll(var8), var12, this.keyAnim == 1 ? 1 : 0);
      }

      if (this.keyAnim == 1 && var25 < 460L) {
         float var48 = (float)var25 / 460.0F;
         float var50 = 1.0F - (1.0F - var48) * (1.0F - var48) * (1.0F - var48);
         float var35 = var40 + var18 / 2.0F;

         for (int var36 = 0; var36 < 6; var36++) {
            float var37 = (var36 * 60.0F + 30.0F) * (float) (Math.PI / 180.0);
            float var38 = var50 * (var17 / 2.0F + 4.0F + var36 % 2 * 2.0F);
            float var39 = 1.2F * (1.0F - var48);
            if (!(var39 < 0.05F)) {
               var1.drawRoundedRect(
                  var46 + MathHelper.cos(var37) * var38 - var39 / 2.0F,
                  var35 + MathHelper.sin(var37) * var38 * 0.7F - var39 / 2.0F,
                  var39,
                  var39,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var39 / 2.0F),
                  (var36 % 2 == 0 ? var12 : var12.IllI1l1l1(Color.Sa, 0.5F)).I1lllIIlIlll((1.0F - var48) * var8)
               );
            }
         }
      }

      this.valueBounds = new MojangApi(var5 - var17, var6, var17, var7);
   }

   private static String formatNumber(NumberSetting var0, float var1) {
      NumberSetting.II1Il11l111II11IIl var2 = var0.l11llI1II1Il1l1III1();
      return var2 != null ? var2.text(var1) : plainNumber(var0, var1);
   }

   private static String fit(Font var0, String var1, float var2) {
      if (var1 != null && !var1.isEmpty() && !(var0.width(var1) <= var2)) {
         String var3 = "...";
         float var4 = var0.width(var3);
         int var5 = var1.length();

         while (var5 > 0 && var0.width(var1.substring(0, var5)) + var4 > var2) {
            var5--;
         }

         return var5 <= 0 ? "" : var1.substring(0, var5).stripTrailing() + var3;
      } else {
         return var1 == null ? "" : var1;
      }
   }

   public float height() {
      float var1 = this.ownHeight() * this.visibleAnimation.I1IlII1l1l1lll();
      if (this.modeOptions != null) {
         return var1 + this.modeOptions.height() * this.expandAnimation.I1IlII1l1l1lll() * this.visibleAnimation.I1IlII1l1l1lll();
      }

      if (this.picker == null && this.blockPicker == null) {
         if (this.children.isEmpty()) {
            return var1;
         }

         float var2 = 0.0F;

         for (InspectorRow var4 : this.children) {
            if (var4.isVisible()) {
               var2 += var4.height();
            }
         }

         return var1 + var2 * this.expandAnimation.I1IlII1l1l1lll();
      } else {
         return var1 + this.pickerHeight * this.expandAnimation.I1IlII1l1l1lll() * this.visibleAnimation.I1IlII1l1l1lll();
      }
   }

   private float springNumber(NumberSetting var1, float var2) {
      float var3 = var1.III11ll1llIlIlI1lllIIl111I1() - var1.l1I1l1lIIlI1I1lIl11lI1I();
      float var4 = var3 <= 0.0F ? 0.0F : (var2 - var1.l1I1l1lIIlI1I1lIl11lI1I()) / var3;
      if (!Float.isNaN(this.springPos) && !this.dragging) {
         float var5 = this.frameDt;
         float var6 = 0.004166667F;

         while (var5 > 0.0F) {
            float var7 = Math.min(var6, var5);
            this.springVel = this.springVel + (380.0F * (var4 - this.springPos) - 30.0F * this.springVel) * var7;
            this.springPos = this.springPos + this.springVel * var7;
            var5 -= var7;
         }

         if (Math.abs(var4 - this.springPos) < 5.0E-4F && Math.abs(this.springVel) < 0.002F) {
            this.springPos = var4;
            this.springVel = 0.0F;
         }

         return this.springPos;
      } else {
         this.springPos = var4;
         this.springVel = 0.0F;
         return var4;
      }
   }

   public void cancelBinding() {
      this.binding = false;
      BindCapture.end(this);

      for (InspectorRow var2 : this.children) {
         var2.cancelBinding();
      }
   }

   private static int decimals(NumberSetting var0) {
      String var1 = String.valueOf(var0.I1IlIIl1lI1Il1ll11lI1II1l1lI1I());
      int var2 = var1.indexOf(46);
      return var2 == -1 || var1.charAt(var2 + 1) == 48 && (var1.length() <= var2 + 2 || var1.charAt(var2 + 2) == 48) ? 0 : var1.length() - var2 - 1;
   }

   private float narrowestTrack(float var1) {
      float var2 = 34.0F;
      if (this.setting instanceof NumberSetting && this.setting.isVisible()) {
         Font var3 = Fonts.NEW_MEDIUM.getFont(5.2F);
         float var4 = this.labelOffset() + var3.width(this.label());
         var2 = MathHelper.clamp(var1 - 8.0F - 30.0F - var4 - GuiStyle.PADDING.intValue(), 18.0F, 34.0F);
      }

      for (InspectorRow var6 : this.children) {
         var2 = Math.min(var2, var6.narrowestTrack(var1));
      }

      return var2;
   }

   private void startKeyAnim(int var1, String var2) {
      this.keyAnim = var1;
      this.keyAnimAt = System.currentTimeMillis();
      this.keyFrom = var2 != null && !"-".equals(var2) ? var2 : null;
   }

   public void cancelModuleBindingOutside(double var1, double var3) {
      if (this.setting instanceof Il1Ill11IllII1 && (this.valueBounds == null || !this.valueBounds.contains(var1, var3))) {
         this.cancelBinding();
      }
   }

   private float ownHeight() {
      return 16.0F;
   }

   public void endEdit() {
      this.editing = false;
   }

   private void beginNumberEdit(NumberSetting var1) {
      if (numberEditRow != null && numberEditRow != this) {
         numberEditRow.commitNumberEdit(true);
      }

      numberEditRow = this;
      this.editing = true;
      this.editReplace = true;
      this.editBuffer = new StringBuilder(plainNumber(var1, var1.IlIIl1IIl1IlI1IIl1Il1()));
      this.editOriginal = this.editBuffer.toString();
      this.editStartAt = System.currentTimeMillis();
      this.typedAt = -1L;
      II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
   }

   public static void commitNumberEditOutside(double var0, double var2) {
      InspectorRow var4 = numberEditRow;
      if (var4 != null) {
         if (var4.editing && var4.setting.isVisible()) {
            if (var4.numberTextBounds == null || !var4.numberTextBounds.contains(var0, var2)) {
               var4.commitNumberEdit(true);
            }
         } else {
            numberEditRow = null;
            var4.editing = false;
         }
      }
   }

   private void numberCharTyped(NumberSetting var1, char var2) {
      if (this.editReplace) {
         this.editBuffer.setLength(0);
         this.editReplace = false;
      }

      if (var2 == ',') {
         var2 = '.';
      }

      boolean var3 = Character.isDigit(var2)
         || var2 == '.' && this.editBuffer.indexOf(".") < 0
         || var2 == '-' && this.editBuffer.isEmpty() && var1.l1I1l1lIIlI1I1lIl11lI1I() < 0.0F;
      if (var3 && this.editBuffer.length() < 12) {
         this.editBuffer.append(var2);
         this.typedAt = System.currentTimeMillis();
      } else {
         this.shakeAt = System.currentTimeMillis();
      }
   }

   private InspectorRow(Setting var1, int var2, String var3, String var4) {
      this.setting = var1;
      this.bindSetting = var1 instanceof Il1Ill11IllII1 var6 ? var6.lI11lIIl1l111II1I1llI1llI() : (var1 instanceof KeybindSetting var5 ? var5 : null);
      this.depth = var2;
      this.subjectGlyph = SettingIcons.resolve(var1, var3, var4);
      this.picker = var1 instanceof ColorSetting var9 ? new ColorPicker(var9) : null;
      this.modeOptions = var1 instanceof ModeSetting var10 ? new ModeOptions(var10) : null;
      this.blockPicker = var1 instanceof Il111IlI1lI1I1IIIl11lll11l1I var11 ? new BlockPicker(var11) : null;
      this.pickerHeight = this.picker != null
         ? this.picker.height(this.pickerWidth(144.0F))
         : (this.blockPicker != null ? this.blockPicker.height(this.pickerWidth(144.0F)) : 0.0F);
      this.visibleAnimation = new Animation(160L, var1 != null && var1.isVisible() ? 1.0F : 0.0F, Ill111IlI11l.ClientTickEvent);
      this.toggleAnimation = new Animation(
         220L, var1 instanceof BooleanSetting var12 && var12.isEnabled() ? 1.0F : 0.0F, Ill111IlI11l.I1I11lIII111lIll1
      );
      if (var1 instanceof GroupSetting var13) {
         for (Setting var8 : var13.getSettings()) {
            this.children.add(new InspectorRow(var8, var2 + 1, var1.getKey(), var4));
         }
      } else if (var1 instanceof ListSetting var14) {
         for (ListSetting.II1Il11l111II11IIl var16 : var14.l1l1lII1Il1ll()) {
            this.children.add(new InspectorRow(new InspectorRow.MultiValueAdapter(var14, var16), var2 + 1, var1.getKey(), var4));
         }
      }
   }

   public InspectorRow(Setting var1, int var2, String var3) {
      this(var1, var2, "", var3);
   }

   private void prepareLayout(float var1) {
      if (this.modeOptions != null) {
         this.modeOptions.prepare(Math.max(0.0F, var1 - 16.0F - this.depth * 8.0F));
      }

      for (InspectorRow var3 : this.children) {
         var3.prepareLayout(var1);
      }
   }

   public boolean charTyped(CharInput var1) {
      return this.charTyped((char)var1.codepoint(), var1.modifiers());
   }

   private void shareTrack(float var1) {
      this.sharedTrackSpan = var1;

      for (InspectorRow var3 : this.children) {
         var3.shareTrack(var1);
      }
   }

   private void publishEdit(StringSetting var1) {
      var1.setValue(this.editBuffer.toString());
   }

   private float pointerAt(double var1) {
      return this.bounds != null && !Float.isNaN(this.trackLeftPx) && !(this.trackSpanPx <= 0.0F)
         ? MathHelper.clamp((float)(var1 - this.trackLeftPx) / this.trackSpanPx, 0.0F, 1.0F)
         : 0.0F;
   }

   private void renderFlash(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      long var6,
      float var8,
      ZenithStyle var9
   ) {
      if (this.flashAt >= 0L) {
         float var10 = MathHelper.clamp((float)(var6 - this.flashAt) / 520.0F, 0.0F, 1.0F);
         if (!(var10 >= 1.0F)) {
            Color var11 = var9.getPrimaryColor().lI11lIl11Il11111llll();
            var1.drawRect(var2, var3, var4, var5, var11.I1lllIIlIlll(0.07F * (1.0F - var10) * var8));
            float var12 = 1.0F - (1.0F - var10) * (1.0F - var10);
            float var13 = var2 - 20.0F + (var4 + 40.0F) * var12;
            float var14 = 18.0F;
            float var15 = 0.16F * MathHelper.sin(var10 * (float) Math.PI) * var8;
            if (!(var15 <= 0.002F)) {
               Color var16 = var11.I1lllIIlIlll(0.0F);
               Color var17 = var11.IllI1l1l1(Color.Sa, 0.3F).I1lllIIlIlll(var15);
               band(var1, var13 - var14, var13, var2, var3, var4, var5, var16, var17);
               band(var1, var13, var13 + var14, var2, var3, var4, var5, var17, var16);
            }
         }
      }
   }

   private boolean numberKeyPressed(NumberSetting var1, int var2, int var3) {
      switch (var2) {
         case 65:
            if ((var3 & 2) != 0) {
               this.editReplace = true;
            }
            break;
         case 256:
            this.cancelNumberEdit();
            break;
         case 257:
         case 335:
            this.commitNumberEdit(false);
            break;
         case 259:
            if (this.editReplace || (var3 & 2) != 0) {
               this.editBuffer.setLength(0);
            } else if (!this.editBuffer.isEmpty()) {
               this.editBuffer.deleteCharAt(this.editBuffer.length() - 1);
            }

            this.editReplace = false;
            break;
         case 264:
         case 265:
            Float var4 = parseNumber(this.editBuffer.toString());
            float var5 = var4 != null ? snap(var1, var4) : var1.IlIIl1IIl1IlI1IIl1Il1();
            float var6 = Math.abs(var1.I1IlIIl1lI1Il1ll11lI1II1l1lI1I()) * ((var3 & 1) != 0 ? 10.0F : 1.0F);
            float var7 = snap(var1, var5 + (var2 == 265 ? var6 : -var6));
            this.editBuffer.setLength(0);
            this.editBuffer.append(plainNumber(var1, var7));
            this.editReplace = false;
            this.typedAt = System.currentTimeMillis();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().I1II1Il1I1ll11Il1I1llI11(normalized(var1, var7));
      }

      return true;
   }

   private float renderModeValue(NumberSetting var1, float var2) {
      return 0.0F;
   }

   private void renderEditing(
      org.zenith.utility.render.display.base.Animation var1,
      Font var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8,
      float var9
   ) {
      long var10 = System.currentTimeMillis();
      Color var12 = var8.getPrimaryColor().lI11lIl11Il11111llll();
      Color var13 = var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7);
      float var14 = 1.5F;
      String var15 = this.editBuffer.toString();
      String var16 = var15;

      while (!var16.isEmpty() && var2.width(var16) > var9 - var14 - 2.0F) {
         var16 = var16.substring(1);
      }

      float var17 = var3 - var14 - 1.0F;
      float var18 = var2.width(var16);
      float var19 = var17 - var18;
      float var20 = this.typedAt < 0L ? 1.0F : MathHelper.clamp((float)(var10 - this.typedAt) / 160.0F, 0.0F, 1.0F);
      if (var20 < 1.0F && !var16.isEmpty()) {
         String var21 = var16.substring(0, var16.length() - 1);
         String var22 = var16.substring(var16.length() - 1);
         var1.drawText(var2, var21, var19, var4, var13);
         float var23 = 1.0F - (1.0F - var20) * (1.0F - var20);
         var1.drawText(
            var2, var22, var19 + var2.width(var21), var4 + (1.0F - var23) * 2.5F, var13.IllI1l1l1(var12.I1lllIIlIlll(var7), 1.0F - var23).I1lllIIlIlll(var23)
         );
      } else {
         var1.drawText(var2, var16, var19, var4, var13);
      }

      float var24 = 0.35F + 0.65F * (0.5F + 0.5F * MathHelper.cos((float)var10 / 170.0F));
      var1.drawRect(var17 + var14 - 0.5F, var4 - 0.5F, 0.6F, var2.height() + 1.0F, var12.I1lllIIlIlll(var24 * var7));
      float var25 = this.editStartAt < 0L ? 1.0F : MathHelper.clamp((float)(var10 - this.editStartAt) / 240.0F, 0.0F, 1.0F);
      float var26 = Math.max(var18 + var14 + 2.0F, 14.0F) * (1.0F - (1.0F - var25) * (1.0F - var25));
      var1.drawRect(var3 - var26, var4 + var2.height() + 1.0F, var26, 0.5F, var12.I1lllIIlIlll(0.7F * var7));
      this.valueBounds = new MojangApi(var3 - Math.max(var18, 30.0F), var5, Math.max(var18, 30.0F) + 8.0F, var6);
   }

   private static int leadingNumber(String var0) {
      int var1 = 0;

      while (var1 < var0.length() && Character.isDigit(var0.charAt(var1))) {
         var1++;
      }

      return var1 != 0 && var1 <= 9 ? Integer.parseInt(var0.substring(0, var1)) : -1;
   }

   public boolean onMouseDragged(double var1, double var3) {
      if (this.dragging) {
         this.applyDrag(var1);
         return true;
      }

      if (this.expanded && this.blockPicker != null && this.blockPicker.onMouseDragged(var3)) {
         return true;
      }

      boolean var5 = false;
      if (this.expanded) {
         for (InspectorRow var7 : this.children) {
            if (var7.onMouseDragged(var1, var3)) {
               var5 = true;
            }
         }
      }

      return var5;
   }

   private void applyDrag(double var1) {
      if (this.bounds != null) {
         boolean var3 = I1111lII1IIl1Il1I1lIIIlI11llI.II1lIlI1Il();
         if (var3 != this.fineDrag) {
            this.anchorPercent = MathHelper.clamp(this.dragPercent(var1), 0.0F, 1.0F);
            this.anchorMouseX = var1;
            this.fineDrag = var3;
         }

         float var4 = this.dragPercent(var1);
         float var5 = MathHelper.clamp(var4, 0.0F, 1.0F);
         if (!Float.isNaN(this.trackLeftPx) && this.trackSpanPx > 0.0F) {
            int var6 = var4 < -0.02F ? -1 : (var4 > 1.02F ? 1 : 0);
            if (var6 != 0 && !this.edgePinned) {
               this.edgePinned = true;
               this.edgeSide = var6;
               this.edgeHitAt = System.currentTimeMillis();
            } else if (var6 == 0) {
               this.edgePinned = false;
            }
         }

         if (this.setting instanceof NumberSetting var9) {
            float var10 = snap(var9, var9.l1I1l1lIIlI1I1lIl11lI1I() + (var9.III11ll1llIlIlI1lllIIl111I1() - var9.l1I1l1lIIlI1I1lIl11lI1I()) * var5);
            float var8 = var9.IlIIl1IIl1IlI1IIl1Il1();
            if (Float.compare(var8, var10) != 0) {
               var9.IllIIlIlllIIIIl1lIIl(var10);
            }

            if (var9.IlIIl1IIl1IlI1IIl1Il1() != var8) {
               II1Il11l111II11IIl.l1I1IlllIlI().Animation().I1II1Il1I1ll11Il1I1llI11(var5);
            }
         }
      }
   }

   private int counterDirection(String var1) {
      byte var2 = 1;
      if (this.lastCounter != null && !this.lastCounter.equals(var1)) {
         int var3 = leadingNumber(this.lastCounter);
         int var4 = leadingNumber(var1);
         if (var3 >= 0 && var4 >= 0 && var4 < var3) {
            var2 = -1;
         }
      }

      this.lastCounter = var1;
      return var2;
   }

   public InspectorRow(Setting var1, int var2) {
      this(var1, var2, "");
   }

   public boolean mouseScrolled(double var1, double var3, double var5) {
      if (this.setting.isVisible() && this.expanded) {
         if (this.blockPicker != null) {
            return this.blockPicker.mouseScrolled(var1, var3, var5);
         }

         for (InspectorRow var8 : this.children) {
            if (var8.isVisible() && var8.mouseScrolled(var1, var3, var5)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static void playToggleSound(boolean var0) {
      II1Il11l111II11IIl.l1I1IlllIlI()
         .Animation()
         .II1Il11l111II11IIl(
            var0
               ? II1Il11l111II11IIl.l1I1IlllIlI().Animation().IlI1l1IIlIlI1llI1IllI1II1
               : II1Il11l111II11IIl.l1I1IlllIlI().Animation().ll1l1IlII
         );
   }

   private void renderSwitch(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, ZenithStyle var6
   ) {
      var1.drawRect(var2, var3, 9.0F, 5.0F, var6.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var5 * 3.0F));
      var1.drawRoundedBorder(
         var2,
         var3,
         9.0F,
         5.0F,
         0.1F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO,
         var6.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var5 * 4.0F)
      );
      float var7 = var4 < 0.5F ? 2.0F * var4 * var4 : 1.0F - (float)Math.pow(-2.0F * var4 + 2.0F, 2.0) / 2.0F;
      float var8 = 3.0F + 1.8F * MathHelper.sin(var4 * (float) Math.PI);
      float var9 = MathHelper.lerp(var7, var2 + 1.0F, var2 + 9.0F - var8 - 1.0F);
      Color var10 = var6.getTextTertiary().lI11lIl11Il11111llll();
      Color var11 = var6.getPrimaryColor().lI11lIl11Il11111llll();
      var1.drawRect(var9, var3 + 1.0F, var8, 3.0F, var10.IllI1l1l1(var11, var4).I1lllIIlIlll(var5));
      float var12 = this.flashProgress();
      if (var12 < 1.0F && var4 > 0.5F) {
         float var13 = var12 * 4.0F;
         var1.drawRoundedBorder(
            var2 - var13,
            var3 - var13,
            9.0F + var13 * 2.0F,
            5.0F + var13 * 2.0F,
            0.5F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var13 * 0.7F),
            var11.I1lllIIlIlll((1.0F - var12) * (1.0F - var12) * 0.8F * var5)
         );
      }
   }

   public static final class MultiValueAdapter extends BooleanSetting {
      private final ListSetting.II1Il11l111II11IIl value;
      private static final int __avt = 23070;

      @Override
      public String getName() {
         return this.value.getName();
      }

      @Override
      public void toggle() {
         this.value.setEnabled(!this.value.isEnabled());
      }

      private MultiValueAdapter(ListSetting var1, ListSetting.II1Il11l111II11IIl var2) {
         super(var2.getKey(), var1.getDescription(), var2.isEnabled());
         this.value = var2;
      }

      @Override
      public void load(JsonObject var1) {
      }

      @Override
      public void safe(JsonObject var1) {
      }

      @Override
      public boolean isEnabled() {
         if (__avt == 23070) {
            return this.value.isEnabled();
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public void setEnabled(boolean var1) {
         if (__avt == 23070) {
            this.value.setEnabled(var1);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
