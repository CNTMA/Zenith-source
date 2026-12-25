package com.viaversion.viafabricplus.screen.impl.realms;

import com.viaversion.viafabricplus.screen.VFPScreen;
import java.util.function.Consumer;
import net.minecraft.class_2561;
import net.minecraft.class_342;
import net.minecraft.class_4185;

public final class AcceptInvitationCodeScreen extends VFPScreen {
   private final Consumer<String> serviceHandler;

   public AcceptInvitationCodeScreen(Consumer<String> serviceHandler) {
      super(class_2561.method_43471("screen.viafabricplus.accept_invite"), true);
      this.serviceHandler = serviceHandler;
   }

   @Override
   protected void method_25426() {
      super.method_25426();
      this.setupDefaultSubtitle();
      class_342 codeField = new class_342(this.field_22793, this.field_22789 / 2 - 100, this.field_22790 / 2 - 10, 200, 20, class_2561.method_43473());
      codeField.method_47404(class_2561.method_43471("base.viafabricplus.code"));
      this.method_37063(codeField);
      this.method_37063(class_4185.method_46430(class_2561.method_43471("base.viafabricplus.accept"), button -> {
         this.serviceHandler.accept(codeField.method_1882());
         this.method_25419();
      }).method_46433(this.field_22789 / 2 - 75, this.field_22790 / 2 + 20).method_46431());
   }
}
