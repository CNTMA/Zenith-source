package com.viaversion.viafabricplus.screen;

import net.minecraft.class_11909;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_3532;
import net.minecraft.class_4280.class_4281;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;

public abstract class VFPListEntry extends class_4281<VFPListEntry> {
   protected static final int SCISSORS_OFFSET = 4;
   public static final int SLOT_MARGIN = 3;
   private class_332 context;

   public void mappedRender(class_332 context, int x, int y, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hovered, float tickDelta) {
   }

   public void mappedMouseClicked(double mouseX, double mouseY, int button) {
   }

   public boolean method_25402(class_11909 click, boolean doubled) {
      this.mappedMouseClicked(click.comp_4798(), click.comp_4799(), click.method_74245());
      class_339.method_62888(class_310.method_1551().method_1483());
      return super.method_25402(click, doubled);
   }

   public void renderScrollableText(class_2561 name, int offset) {
      class_327 font = class_310.method_1551().field_1772;
      this.renderScrollableText(name, this.method_73384() / 2 - 9 / 2, offset);
   }

   public void renderScrollableText(class_2561 text, int textY, int offset) {
      class_327 font = class_310.method_1551().field_1772;
      int fontWidth = font.method_27525(text);
      if (fontWidth > this.method_73387() - offset) {
         double time = class_156.method_658() / 1000.0;
         double interpolateEnd = fontWidth - (this.method_73387() - offset - 7);
         double interpolatedValue = Math.sin((Math.PI / 2) * Math.cos((Math.PI * 2) * time / Math.max(interpolateEnd * 0.5, 3.0))) / 2.0 + 0.5;
         this.context.method_44379(0, 0, this.method_73387() - offset - 4, this.method_73384());
         this.context.method_27535(font, text, 3 - (int)class_3532.method_16436(interpolatedValue, 0.0, interpolateEnd), textY, -1);
         this.context.method_44380();
      } else {
         this.context.method_27535(font, text, 3, textY, -1);
      }
   }

   public void renderTooltip(@Nullable class_2561 tooltip, int mouseX, int mouseY) {
      if (tooltip != null
         && mouseX >= this.method_46426()
         && mouseX <= this.method_46426() + this.method_25368()
         && mouseY >= this.method_46427()
         && mouseY <= this.method_46427() + this.method_25364()) {
         this.context.method_51438(class_310.method_1551().field_1772, tooltip, mouseX, mouseY);
      }
   }

   public void method_25343(class_332 context, int mouseX, int mouseY, boolean hovered, float deltaTicks) {
      this.context = context;
      Matrix3x2fStack matrices = context.method_51448();
      matrices.pushMatrix();
      matrices.translate(this.method_73380(), this.method_73382());
      context.method_25294(0, 0, this.method_73387(), this.method_73384(), Integer.MIN_VALUE);
      this.mappedRender(context, this.method_73380(), this.method_73382(), this.method_73387(), this.method_73384(), mouseX, mouseY, hovered, deltaTicks);
      matrices.popMatrix();
   }
}
