package com.viaversion.viafabricplus.screen.impl.settings;

import com.viaversion.viafabricplus.api.settings.type.ModeSetting;
import com.viaversion.viafabricplus.screen.VFPListEntry;
import java.util.Arrays;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5348;

public final class ModeListEntry extends VFPListEntry {
   private final ModeSetting value;

   public ModeListEntry(ModeSetting value) {
      this.value = value;
   }

   public class_2561 method_37006() {
      return this.value.getName();
   }

   @Override
   public void mappedMouseClicked(double mouseX, double mouseY, int button) {
      int currentIndex = Arrays.stream(this.value.getOptions()).toList().indexOf(this.value.getCurrentValue()) + 1;
      this.value.setValue(currentIndex > this.value.getOptions().length - 1 ? 0 : currentIndex);
   }

   @Override
   public void mappedRender(class_332 context, int x, int y, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hovered, float tickDelta) {
      class_327 textRenderer = class_310.method_1551().field_1772;
      int offset = textRenderer.method_27525((class_5348)this.value.getCurrentValue()) + 2;
      this.renderScrollableText(this.value.getName().method_27692(class_124.field_1080), offset);
      context.method_27535(textRenderer, (class_2561)this.value.getCurrentValue(), entryWidth - offset, entryHeight / 2 - 9 / 2, -1);
      this.renderTooltip(this.value.getTooltip(), mouseX, mouseY);
   }
}
