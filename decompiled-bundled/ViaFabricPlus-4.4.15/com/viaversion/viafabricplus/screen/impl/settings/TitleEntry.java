package com.viaversion.viafabricplus.screen.impl.settings;

import com.viaversion.viafabricplus.screen.VFPListEntry;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public final class TitleEntry extends VFPListEntry {
   private final class_2561 name;

   public TitleEntry(class_2561 name) {
      this.name = name;
   }

   public class_2561 method_37006() {
      return this.name;
   }

   @Override
   public void method_25343(class_332 context, int mouseX, int mouseY, boolean hovered, float deltaTicks) {
      Matrix3x2fStack matrices = context.method_51448();
      matrices.pushMatrix();
      matrices.translate(this.method_46426(), this.method_46427());
      this.mappedRender(context, this.method_46426(), this.method_46427(), this.method_25368(), this.method_25364(), mouseX, mouseY, hovered, deltaTicks);
      matrices.popMatrix();
   }

   @Override
   public void mappedRender(class_332 context, int x, int y, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hovered, float tickDelta) {
      class_327 textRenderer = class_310.method_1551().field_1772;
      context.method_27535(textRenderer, this.name.method_27661().method_27692(class_124.field_1067), 3, entryHeight / 2 - 9 / 2, -1);
   }
}
