package com.viaversion.viafabricplus.screen.impl;

import com.viaversion.viafabricplus.screen.VFPList;
import com.viaversion.viafabricplus.screen.VFPListEntry;
import com.viaversion.viafabricplus.screen.VFPScreen;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.awt.Color;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_5250;

public final class PerServerVersionScreen extends VFPScreen {
   private final Consumer<ProtocolVersion> selectionConsumer;
   private final Supplier<ProtocolVersion> selectionSupplier;

   public PerServerVersionScreen(class_437 prevScreen, Consumer<ProtocolVersion> selectionConsumer, Supplier<ProtocolVersion> selectionSupplier) {
      super(class_2561.method_43471("screen.viafabricplus.force_version"), false);
      this.prevScreen = prevScreen;
      this.selectionConsumer = selectionConsumer;
      this.selectionSupplier = selectionSupplier;
      this.setupSubtitle(class_2561.method_43471("force_version.viafabricplus.title"));
   }

   @Override
   protected void method_25426() {
      super.method_25426();
      this.method_37063(new PerServerVersionScreen.SlotList(this.field_22787, this.field_22789, this.field_22790, 6 + (9 + 2) * 3, -5, 9 + 4));
   }

   public final class ProtocolSlot extends PerServerVersionScreen.SharedSlot {
      private final ProtocolVersion protocolVersion;

      public ProtocolSlot(final ProtocolVersion protocolVersion) {
         this.protocolVersion = protocolVersion;
      }

      public class_2561 method_37006() {
         return class_2561.method_30163(this.protocolVersion.getName());
      }

      @Override
      public void mappedMouseClicked(double mouseX, double mouseY, int button) {
         PerServerVersionScreen.this.selectionConsumer.accept(this.protocolVersion);
      }

      @Override
      public void method_25343(class_332 context, int mouseX, int mouseY, boolean hovered, float deltaTicks) {
         boolean isSelected = this.protocolVersion.equals(PerServerVersionScreen.this.selectionSupplier.get());
         class_327 textRenderer = class_310.method_1551().field_1772;
         context.method_25300(
            textRenderer, this.protocolVersion.getName(), this.method_73388(), this.method_73385() - 9 / 2, isSelected ? Color.GREEN.getRGB() : -1
         );
      }
   }

   public final class ResetSlot extends PerServerVersionScreen.SharedSlot {
      public class_2561 method_37006() {
         return class_2561.method_43471("base.viafabricplus.cancel_and_reset");
      }

      @Override
      public void mappedMouseClicked(double mouseX, double mouseY, int button) {
         PerServerVersionScreen.this.selectionConsumer.accept(null);
      }

      @Override
      public void method_25343(class_332 context, int mouseX, int mouseY, boolean hovered, float deltaTicks) {
         class_327 textRenderer = class_310.method_1551().field_1772;
         context.method_27534(
            textRenderer, ((class_5250)this.method_37006()).method_27692(class_124.field_1065), this.method_73388(), this.method_73385() - 9 / 2, -1
         );
      }
   }

   public abstract class SharedSlot extends VFPListEntry {
      @Override
      public void mappedMouseClicked(double mouseX, double mouseY, int button) {
         PerServerVersionScreen.this.method_25419();
      }
   }

   public final class SlotList extends VFPList {
      public SlotList(class_310 minecraftClient, int width, int height, int top, int bottom, int entryHeight) {
         super(minecraftClient, width, height, top, bottom, entryHeight);
         this.method_25321(PerServerVersionScreen.this.new ResetSlot());
         ProtocolVersion.getReversedProtocols().stream().map(x$0 -> PerServerVersionScreen.this.new ProtocolSlot(x$0)).forEach(x$0 -> this.method_25321(x$0));
      }
   }
}
