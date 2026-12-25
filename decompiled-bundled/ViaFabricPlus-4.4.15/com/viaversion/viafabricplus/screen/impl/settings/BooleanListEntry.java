package com.viaversion.viafabricplus.screen.impl.settings;

import com.viaversion.viafabricplus.api.settings.type.BooleanSetting;
import com.viaversion.viafabricplus.screen.VFPListEntry;
import java.awt.Color;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class BooleanListEntry extends VFPListEntry {
   private final BooleanSetting value;

   public BooleanListEntry(BooleanSetting value) {
      this.value = value;
   }

   public class_2561 method_37006() {
      return this.value.getName();
   }

   @Override
   public void mappedMouseClicked(double mouseX, double mouseY, int button) {
      this.value.setValue(!(Boolean)this.value.getCurrentValue());
   }

   @Override
   public void mappedRender(class_332 context, int x, int y, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hovered, float tickDelta) {
      class_327 textRenderer = class_310.method_1551().field_1772;
      class_2561 text = this.value.getCurrentValue() ? class_2561.method_43471("base.viafabricplus.on") : class_2561.method_43471("base.viafabricplus.off");
      int offset = textRenderer.method_27525(text) + 2;
      this.renderScrollableText(this.value.getName().method_27692(class_124.field_1080), offset);
      context.method_27535(
         textRenderer, text, entryWidth - offset, entryHeight / 2 - 9 / 2, this.value.getCurrentValue() ? Color.GREEN.getRGB() : Color.RED.getRGB()
      );
      this.renderTooltip(this.value.getTooltip(), mouseX, mouseY);
   }
}
