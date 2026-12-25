package org.zenith.base.figura.model.rendertasks;

import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_327.class_6415;
import org.joml.Matrix4f;
import org.luaj.vm2.LuaError;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.lua.LuaNotNil;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.docs.LuaMethodDoc;
import org.zenith.base.figura.lua.docs.LuaMethodOverload;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;
import org.zenith.base.figura.math.vector.FiguraVec3;
import org.zenith.base.figura.math.vector.FiguraVec4;
import org.zenith.base.figura.model.FiguraModelPart;
import org.zenith.base.figura.utils.ColorUtils;
import org.zenith.base.figura.utils.LuaUtils;
import org.zenith.base.figura.utils.TextUtils;

@LuaWhitelist
@LuaTypeDoc(name = "TextTask", value = "text_task")
public class TextTask extends RenderTask {
   private String textCached;
   private List<class_2561> text;
   private TextUtils.Alignment alignment = TextUtils.Alignment.LEFT;
   private boolean shadow = false;
   private boolean outline = false;
   private boolean background = false;
   private boolean seeThrough = false;
   private Integer outlineColor;
   private Integer backgroundColor;
   private int opacity = 255;
   private int width = 0;
   private boolean wrap = true;
   private int cachedComplexity;
   private int cacheWidth;
   private int cacheHeight;

   public TextTask(String name, Avatar owner, FiguraModelPart parent) {
      super(name, owner, parent);
   }

   @Override
   public void render(class_4587 poseStack, class_11659 queue, class_4597 buffer, int light, int overlay) {
      if (this.opacity != 0) {
         Matrix4f matrix = poseStack.method_23760().method_23761();
         matrix.scale(-1.0F, -1.0F, -1.0F);
         class_327 font = class_310.method_1551().field_1772;
         int l = this.customization.light != null ? this.customization.light : light;
         int bg = this.backgroundColor != null
            ? ColorUtils.intRGBAToIntARGB(this.backgroundColor)
            : (this.background ? (int)(class_310.method_1551().field_1690.method_19343(0.25F) * 255.0F) << 24 : 0);
         int out = this.outlineColor != null ? this.outlineColor : 2105376;
         int op = this.opacity << 24 | 16777215;
         class_6415 displayMode = this.seeThrough ? class_6415.field_33994 : class_6415.field_33995;
         float vertexOffset = this.outline ? -5.0E-4F : 0.0F;
         if (bg != 0) {
            int offset = this.alignment.apply(this.cacheWidth);
            float x1 = -1 - offset;
            float x2 = this.cacheWidth - offset;
            class_4588 vertexConsumer = buffer.method_73477(this.seeThrough ? class_12249.method_76001() : class_12249.method_75999());
            vertexConsumer.method_22918(matrix, x1, -1.0F, vertexOffset).method_39415(bg).method_60803(l);
            vertexConsumer.method_22918(matrix, x1, this.cacheHeight, vertexOffset).method_39415(bg).method_60803(l);
            vertexConsumer.method_22918(matrix, x2, this.cacheHeight, vertexOffset).method_39415(bg).method_60803(l);
            vertexConsumer.method_22918(matrix, x2, -1.0F, vertexOffset).method_39415(bg).method_60803(l);
         }

         int i = 0;

         for (int j = 0; i < this.text.size(); j += 10) {
            class_2561 text = this.text.get(i);
            int x = -this.alignment.apply(font, text);
            if (this.outline) {
               font.method_37296(text.method_30937(), x, j, -1, out, matrix, buffer, l);
               if (this.seeThrough) {
                  font.method_27522(text, x, j, op, this.shadow, matrix, buffer, displayMode, 0, l);
               }
            } else {
               font.method_27522(text, x, j, op, this.shadow, matrix, buffer, displayMode, 0, l);
            }

            i++;
            Objects.requireNonNull(font);
         }
      }
   }

   @Override
   public int getComplexity() {
      return this.cachedComplexity;
   }

   @Override
   public boolean shouldRender() {
      return super.shouldRender() && this.text != null && this.text.size() != 0;
   }

   private void updateText() {
      if (this.textCached == null) {
         this.text = null;
      } else {
         class_2561 component = TextUtils.tryParseJson(this.textCached);
         this.text = TextUtils.formatInBounds(component, class_310.method_1551().field_1772, this.width, this.wrap);
         class_327 font = class_310.method_1551().field_1772;
         this.cacheWidth = TextUtils.getWidth(this.text, font);
         this.cacheHeight = TextUtils.getHeight(this.text, font);
      }
   }

   @LuaWhitelist
   @LuaMethodDoc("text_task.get_text")
   public String getText() {
      return this.textCached;
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = String.class, argumentNames = "text"), aliases = "text", value = "text_task.set_text")
   public TextTask setText(String text) {
      this.textCached = text;
      this.updateText();
      if (text != null) {
         this.cachedComplexity = text.length() + 1;
      }

      return this;
   }

   @LuaWhitelist
   public TextTask text(String text) {
      return this.setText(text);
   }

   @LuaWhitelist
   @LuaMethodDoc("text_task.get_alignment")
   public String getAlignment() {
      return this.alignment.name();
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(argumentTypes = String.class, argumentNames = "alignment"),
      aliases = "alignment",
      value = "text_task.set_alignment"
   )
   public TextTask setAlignment(@LuaNotNil String alignment) {
      try {
         this.alignment = TextUtils.Alignment.valueOf(alignment.toUpperCase(Locale.US));
         return this;
      } catch (Exception var3) {
         throw new LuaError("Invalid alignment type \"" + alignment + "\"");
      }
   }

   @LuaWhitelist
   public TextTask alignment(@LuaNotNil String alignment) {
      return this.setAlignment(alignment);
   }

   @LuaWhitelist
   @LuaMethodDoc("text_task.has_shadow")
   public boolean hasShadow() {
      return this.shadow;
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = Boolean.class, argumentNames = "shadow"), aliases = "shadow", value = "text_task.set_shadow")
   public TextTask setShadow(boolean shadow) {
      this.shadow = shadow;
      return this;
   }

   @LuaWhitelist
   public TextTask shadow(boolean shadow) {
      return this.setShadow(shadow);
   }

   @LuaWhitelist
   @LuaMethodDoc("text_task.has_outline")
   public boolean hasOutline() {
      return this.outline;
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(argumentTypes = Boolean.class, argumentNames = "outline"),
      aliases = "outline",
      value = "text_task.set_outline"
   )
   public TextTask setOutline(boolean outline) {
      this.outline = outline;
      return this;
   }

   @LuaWhitelist
   public TextTask outline(boolean outline) {
      return this.setOutline(outline);
   }

   @LuaWhitelist
   @LuaMethodDoc("text_task.get_outline_color")
   public FiguraVec3 getOutlineColor() {
      return this.outlineColor != null ? ColorUtils.intToRGB(this.outlineColor) : FiguraVec3.of();
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = FiguraVec3.class, argumentNames = "color"),
            @LuaMethodOverload(argumentTypes = {Double.class, Double.class, Double.class}, argumentNames = {"r", "g", "b"})
      },
      aliases = "outlineColor",
      value = "text_task.set_outline_color"
   )
   public TextTask setOutlineColor(Object x, Double y, Double z) {
      FiguraVec3 vec = LuaUtils.parseVec3("setOutlineColor", x, y, z);
      this.outlineColor = ColorUtils.rgbToInt(vec);
      return this;
   }

   @LuaWhitelist
   public TextTask outlineColor(Object x, Double y, Double z) {
      return this.setOutlineColor(x, y, z);
   }

   @LuaWhitelist
   @LuaMethodDoc("text_task.get_width")
   public int getWidth() {
      return this.width;
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = Integer.class, argumentNames = "width"), aliases = "width", value = "text_task.set_width")
   public TextTask setWidth(int width) {
      this.width = width;
      this.updateText();
      return this;
   }

   @LuaWhitelist
   public TextTask width(int width) {
      return this.setWidth(width);
   }

   @LuaWhitelist
   @LuaMethodDoc("text_task.has_wrap")
   public boolean hasWrap() {
      return this.wrap;
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = Boolean.class, argumentNames = "wrap"), aliases = "wrap", value = "text_task.set_wrap")
   public TextTask setWrap(boolean wrap) {
      this.wrap = wrap;
      this.updateText();
      return this;
   }

   @LuaWhitelist
   public TextTask wrap(boolean wrap) {
      return this.setWrap(wrap);
   }

   @LuaWhitelist
   @LuaMethodDoc("text_task.is_see_through")
   public boolean isSeeThrough() {
      return this.seeThrough;
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(argumentTypes = Boolean.class, argumentNames = "seeThrough"),
      aliases = "seeThrough",
      value = "text_task.set_see_through"
   )
   public TextTask setSeeThrough(boolean seeThrough) {
      this.seeThrough = seeThrough;
      return this;
   }

   @LuaWhitelist
   public TextTask seeThrough(boolean seeThrough) {
      return this.setSeeThrough(seeThrough);
   }

   @LuaWhitelist
   @LuaMethodDoc("text_task.has_background")
   public boolean hasBackground() {
      return this.background;
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = @LuaMethodOverload(argumentTypes = Boolean.class, argumentNames = "background"),
      aliases = "background",
      value = "text_task.set_background"
   )
   public TextTask setBackground(boolean background) {
      this.background = background;
      return this;
   }

   @LuaWhitelist
   public TextTask background(boolean background) {
      return this.setBackground(background);
   }

   @LuaWhitelist
   @LuaMethodDoc("text_task.get_background_color")
   public FiguraVec4 getBackgroundColor() {
      return this.backgroundColor == null ? null : ColorUtils.intToRGBA(this.backgroundColor);
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = FiguraVec4.class, argumentNames = "rgba"),
            @LuaMethodOverload(argumentTypes = {Double.class, Double.class, Double.class, Double.class}, argumentNames = {"r", "g", "b", "a"})
      },
      aliases = "backgroundColor",
      value = "text_task.set_background_color"
   )
   public TextTask setBackgroundColor(Object r, Double g, Double b, Double a) {
      FiguraVec4 vec = LuaUtils.parseVec4("setBackgroundColor", r, g, b, a, 0.0, 0.0, 0.0, class_310.method_1551().field_1690.method_19343(0.25F));
      this.backgroundColor = ColorUtils.rgbaToInt(vec);
      return this;
   }

   @LuaWhitelist
   public TextTask backgroundColor(Object r, Double g, Double b, Double a) {
      return this.setBackgroundColor(r, g, b, a);
   }

   @LuaWhitelist
   @LuaMethodDoc("text_task.get_opacity")
   public float getOpacity() {
      return this.opacity / 255.0F;
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = Float.class, argumentNames = "opacity"), aliases = "opacity", value = "text_task.set_opacity")
   public TextTask setOpacity(float opacity) {
      this.opacity = (int)(opacity * 255.0F);
      return this;
   }

   @LuaWhitelist
   public TextTask opacity(float opacity) {
      return this.setOpacity(opacity);
   }

   @Override
   public String toString() {
      return this.name + " (Text Render Task)";
   }
}
