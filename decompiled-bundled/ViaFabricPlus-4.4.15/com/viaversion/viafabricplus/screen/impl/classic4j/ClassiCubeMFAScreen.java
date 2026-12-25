package com.viaversion.viafabricplus.screen.impl.classic4j;

import com.viaversion.viafabricplus.save.SaveManager;
import com.viaversion.viafabricplus.screen.VFPScreen;
import de.florianreuth.classic4j.ClassiCubeHandler;
import de.florianreuth.classic4j.api.LoginProcessHandler;
import de.florianreuth.classic4j.model.classicube.account.CCAccount;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_4185;

public final class ClassiCubeMFAScreen extends VFPScreen {
   public static final ClassiCubeMFAScreen INSTANCE = new ClassiCubeMFAScreen();
   private class_342 mfaField;

   public ClassiCubeMFAScreen() {
      super(class_2561.method_43471("screen.viafabricplus.classicube_mfa"), true);
   }

   @Override
   protected void method_25426() {
      super.method_25426();
      if (this.getSubtitle() == null) {
         this.setupSubtitle(class_2561.method_43471("classic4j_library.viafabricplus.error.logincode"));
      }

      this.method_37063(this.mfaField = new class_342(this.field_22793, this.field_22789 / 2 - 150, 80, 300, 20, class_2561.method_43473()));
      this.mfaField.method_47404(class_2561.method_30163("MFA"));
      this.method_37063(class_4185.method_46430(class_2561.method_43471("base.viafabricplus.login"), button -> {
         this.setupSubtitle(class_2561.method_43471("classicube.viafabricplus.loading"));
         CCAccount account = SaveManager.INSTANCE.getAccountsSave().getClassicubeAccount();
         ClassiCubeHandler.requestAuthentication(account, this.mfaField.method_1882(), new LoginProcessHandler() {
            public void handleMfa(CCAccount account) {
            }

            public void handleSuccessfulLogin(CCAccount account) {
               ClassiCubeServerListScreen.INSTANCE.open(ClassiCubeMFAScreen.this.prevScreen);
            }

            public void handleException(Throwable throwable) {
               ClassiCubeMFAScreen.this.setupSubtitle(class_2561.method_30163(throwable.getMessage()));
            }
         });
      }).method_46433(this.field_22789 / 2 - 75, this.mfaField.method_46427() + 80 + 5).method_46437(150, 20).method_46431());
   }

   @Override
   public void method_25419() {
      SaveManager.INSTANCE.getAccountsSave().setClassicubeAccount(null);
      super.method_25419();
   }

   @Override
   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      super.method_25394(context, mouseX, mouseY, delta);
      this.renderScreenTitle(context);
   }
}
