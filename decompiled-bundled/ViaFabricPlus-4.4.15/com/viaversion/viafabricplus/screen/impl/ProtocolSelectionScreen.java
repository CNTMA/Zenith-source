package com.viaversion.viafabricplus.screen.impl;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.screen.VFPList;
import com.viaversion.viafabricplus.screen.VFPListEntry;
import com.viaversion.viafabricplus.screen.VFPScreen;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.awt.Color;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4185;

public final class ProtocolSelectionScreen extends VFPScreen {
   public static final ProtocolSelectionScreen INSTANCE = new ProtocolSelectionScreen();

   private ProtocolSelectionScreen() {
      super("ViaFabricPlus", true);
   }

   @Override
   protected void method_25426() {
      this.setupDefaultSubtitle();
      this.method_37063(new ProtocolSelectionScreen.SlotList(this.field_22787, this.field_22789, this.field_22790, 6 + (9 + 2) * 3, 30, 9 + 4));
      this.method_37063(
         class_4185.method_46430(class_2561.method_43471("base.viafabricplus.settings"), button -> SettingsScreen.INSTANCE.open(this))
            .method_46433(this.field_22789 - 98 - 5, 5)
            .method_46437(98, 20)
            .method_46431()
      );
      class_4185 serverList = (class_4185)this.method_37063(
         class_4185.method_46430(ServerListScreen.INSTANCE.method_25440(), button -> ServerListScreen.INSTANCE.open(this))
            .method_46433(5, this.field_22790 - 25)
            .method_46437(98, 20)
            .method_46431()
      );
      serverList.field_22763 = class_310.method_1551().method_1562() == null;
      this.method_37063(
         class_4185.method_46430(class_2561.method_43471("report.viafabricplus.button"), button -> ReportIssuesScreen.INSTANCE.open(this))
            .method_46433(this.field_22789 - 98 - 5, this.field_22790 - 25)
            .method_46437(98, 20)
            .method_46431()
      );
      super.method_25426();
   }

   public static class ProtocolSlot extends VFPListEntry {
      private final ProtocolVersion protocolVersion;

      public ProtocolSlot(ProtocolVersion protocolVersion) {
         this.protocolVersion = protocolVersion;
      }

      public class_2561 method_37006() {
         return class_2561.method_30163(this.protocolVersion.getName());
      }

      @Override
      public void mappedMouseClicked(double mouseX, double mouseY, int button) {
         if (class_310.method_1551().method_1562() == null) {
            ProtocolTranslator.setTargetVersion(this.protocolVersion);
         }
      }

      @Override
      public void method_25343(class_332 context, int mouseX, int mouseY, boolean hovered, float deltaTicks) {
         boolean isSelected = ProtocolTranslator.getTargetVersion().equals(this.protocolVersion);
         Color color = isSelected ? Color.GREEN : Color.RED;
         if (class_310.method_1551().method_1562() != null) {
            color = color.darker();
         }

         class_327 textRenderer = class_310.method_1551().field_1772;
         context.method_25300(textRenderer, this.protocolVersion.getName(), this.method_73388(), this.method_73385() - 9 / 2, color.getRGB());
      }
   }

   public static class SlotList extends VFPList {
      private static double scrollAmount;

      public SlotList(class_310 minecraftClient, int width, int height, int top, int bottom, int entryHeight) {
         super(minecraftClient, width, height, top, bottom, entryHeight);
         ProtocolVersion.getReversedProtocols().stream().map(ProtocolSelectionScreen.ProtocolSlot::new).forEach(x$0 -> this.method_25321(x$0));
         this.initScrollY(scrollAmount);
      }

      @Override
      protected void updateSlotAmount(double amount) {
         scrollAmount = amount;
      }
   }
}
