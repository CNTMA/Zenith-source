package com.viaversion.viafabricplus.screen.impl.settings;

import com.viaversion.viafabricplus.api.settings.type.ButtonSetting;
import com.viaversion.viafabricplus.screen.VFPListEntry;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class ButtonListEntry extends VFPListEntry {
   private final ButtonSetting value;

   public ButtonListEntry(ButtonSetting value) {
      this.value = value;
   }

   public class_2561 method_37006() {
      return this.value.displayValue();
   }

   @Override
   public void mappedMouseClicked(double mouseX, double mouseY, int button) {
      ((Runnable)this.value.getValue()).run();
   }

   @Override
   public void mappedRender(class_332 context, int x, int y, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hovered, float tickDelta) {
      class_327 textRenderer = class_310.method_1551().field_1772;
      context.method_27534(textRenderer, this.value.displayValue(), entryWidth / 2, entryHeight / 2 - 9 / 2, -1);
      this.renderTooltip(this.value.getTooltip(), mouseX, mouseY);
   }
}
