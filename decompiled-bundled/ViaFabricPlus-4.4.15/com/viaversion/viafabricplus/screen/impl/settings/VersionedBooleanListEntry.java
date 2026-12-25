package com.viaversion.viafabricplus.screen.impl.settings;

import com.viaversion.viafabricplus.api.settings.type.VersionedBooleanSetting;
import com.viaversion.viafabricplus.screen.VFPListEntry;
import java.awt.Color;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class VersionedBooleanListEntry extends VFPListEntry {
   private final VersionedBooleanSetting value;

   public VersionedBooleanListEntry(VersionedBooleanSetting value) {
      this.value = value;
   }

   public class_2561 method_37006() {
      return this.value.getName();
   }

   @Override
   public void mappedMouseClicked(double mouseX, double mouseY, int button) {
      this.value.setValue((Integer)this.value.getCurrentValue() + 1);
      if ((Integer)this.value.getCurrentValue() % 3 == 0) {
         this.value.setValue(0);
      }
   }

   @Override
   public void mappedRender(class_332 context, int x, int y, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hovered, float tickDelta) {
      class_327 textRenderer = class_310.method_1551().field_1772;
      boolean isAuto = (Integer)this.value.getCurrentValue() == 2;
      boolean isEnabled = this.value.isEnabled((Integer)this.value.getCurrentValue());
      class_2561 text = class_2561.method_43471("base.viafabricplus." + (isAuto ? "auto" : (isEnabled ? "on" : "off")));
      Color color = isAuto ? Color.ORANGE : (isEnabled ? Color.GREEN : Color.RED);
      int offset = textRenderer.method_27525(text) + 2;
      this.renderScrollableText(
         class_2561.method_30163(
            class_124.field_1080 + this.value.getName().getString() + " " + class_124.field_1070 + this.value.getProtocolRange().toString()
         ),
         offset
      );
      context.method_27535(textRenderer, text, entryWidth - offset, entryHeight / 2 - 9 / 2, color.getRGB());
      this.renderTooltip(this.value.getTooltip(), mouseX, mouseY);
   }
}
