package com.viaversion.viafabricplus.screen.impl;

import com.viaversion.viafabricplus.save.SaveManager;
import com.viaversion.viafabricplus.screen.VFPScreen;
import com.viaversion.viafabricplus.screen.impl.classic4j.BetaCraftScreen;
import com.viaversion.viafabricplus.screen.impl.classic4j.ClassiCubeLoginScreen;
import com.viaversion.viafabricplus.screen.impl.classic4j.ClassiCubeServerListScreen;
import com.viaversion.viafabricplus.screen.impl.realms.BedrockRealmsScreen;
import net.minecraft.class_2561;
import net.minecraft.class_4185;
import net.minecraft.class_7919;
import net.minecraft.class_4185.class_7840;

public final class ServerListScreen extends VFPScreen {
   public static final ServerListScreen INSTANCE = new ServerListScreen();

   public ServerListScreen() {
      super(class_2561.method_43471("screen.viafabricplus.server_list"), true);
   }

   @Override
   protected void method_25426() {
      super.method_25426();
      this.setupDefaultSubtitle();
      boolean loggedIn = SaveManager.INSTANCE.getAccountsSave().getClassicubeAccount() != null;
      class_7840 classiCubeBuilder = class_4185.method_46430(ClassiCubeServerListScreen.INSTANCE.method_25440(), button -> {
         if (!loggedIn) {
            ClassiCubeLoginScreen.INSTANCE.open(this);
         } else {
            ClassiCubeServerListScreen.INSTANCE.open(this);
         }
      }).method_46433(this.field_22789 / 2 - 100, this.field_22790 / 2 - 25).method_46437(200, 20);
      if (!loggedIn) {
         classiCubeBuilder.method_46436(class_7919.method_47407(class_2561.method_43471("classicube.viafabricplus.warning")));
      }

      this.method_37063(classiCubeBuilder.method_46431());
      class_7840 betaCraftBuilder = class_4185.method_46430(BetaCraftScreen.INSTANCE.method_25440(), button -> BetaCraftScreen.INSTANCE.open(this))
         .method_46433(this.field_22789 / 2 - 100, this.field_22790 / 2 - 25 + 20 + 3)
         .method_46437(200, 20);
      if (BetaCraftScreen.SERVER_LIST == null) {
         betaCraftBuilder.method_46436(class_7919.method_47407(class_2561.method_43471("betacraft.viafabricplus.warning")));
      }

      this.method_37063(betaCraftBuilder.method_46431());
      class_7840 bedrockRealmsBuilder = class_4185.method_46430(BedrockRealmsScreen.INSTANCE.method_25440(), button -> BedrockRealmsScreen.INSTANCE.open(this))
         .method_46433(this.field_22789 / 2 - 100, this.field_22790 / 2 - 25 + 40 + 6)
         .method_46437(200, 20);
      boolean missingAccount = SaveManager.INSTANCE.getAccountsSave().getBedrockAccount() == null;
      if (missingAccount) {
         bedrockRealmsBuilder.method_46436(class_7919.method_47407(class_2561.method_43471("bedrock_realms.viafabricplus.warning")));
      }

      class_4185 bedrockRealmsButton = bedrockRealmsBuilder.method_46431();
      this.method_37063(bedrockRealmsButton);
      if (missingAccount) {
         bedrockRealmsButton.field_22763 = false;
      }
   }
}
