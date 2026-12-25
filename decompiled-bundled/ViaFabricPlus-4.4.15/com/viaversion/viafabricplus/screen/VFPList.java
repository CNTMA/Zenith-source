package com.viaversion.viafabricplus.screen;

import com.viaversion.viafabricplus.settings.impl.GeneralSettings;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4280;

public class VFPList extends class_4280<VFPListEntry> {
   public VFPList(class_310 minecraftClient, int width, int height, int top, int bottom, int entryHeight) {
      super(minecraftClient, width, height - top - bottom, top, entryHeight);
   }

   public void initScrollY(double scrollY) {
      if ((Boolean)GeneralSettings.INSTANCE.saveScrollPositionInSlotScreens.getValue()) {
         this.method_44382(scrollY);
      }
   }

   public void method_44382(double scrollY) {
      super.method_44382(scrollY);
      this.updateSlotAmount(this.method_44387());
   }

   protected void renderSelection(class_332 context, VFPListEntry entry, int color) {
   }

   protected void updateSlotAmount(double amount) {
   }
}
