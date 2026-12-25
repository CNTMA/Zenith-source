package com.viaversion.viafabricplus.screen.impl.classic4j;

import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import com.viaversion.viafabricplus.injection.access.base.IEditBox;
import com.viaversion.viafabricplus.save.SaveManager;
import com.viaversion.viafabricplus.save.impl.AccountsSave;
import com.viaversion.viafabricplus.screen.VFPScreen;
import de.florianreuth.classic4j.ClassiCubeHandler;
import de.florianreuth.classic4j.api.LoginProcessHandler;
import de.florianreuth.classic4j.model.classicube.account.CCAccount;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_407;
import net.minecraft.class_4185;

public final class ClassiCubeLoginScreen extends VFPScreen {
   public static final ClassiCubeLoginScreen INSTANCE = new ClassiCubeLoginScreen();
   private class_342 nameField;
   private class_342 passwordField;

   public ClassiCubeLoginScreen() {
      super(class_2561.method_43471("screen.viafabricplus.classicube_login"), true);
   }

   @Override
   protected void method_25426() {
      super.method_25426();
      if (this.getSubtitle() == null) {
         this.setupSubtitle(
            class_2561.method_43471("classicube.viafabricplus.account"), class_407.method_49625(this, ClassiCubeHandler.CLASSICUBE_ROOT_URI.toString())
         );
      }

      this.method_37063(this.nameField = new class_342(this.field_22793, this.field_22789 / 2 - 150, 80, 300, 20, class_2561.method_43473()));
      this.method_37063(
         this.passwordField = new class_342(
            this.field_22793, this.field_22789 / 2 - 150, this.nameField.method_46427() + 20 + 5, 300, 20, class_2561.method_43473()
         )
      );
      this.passwordField.method_73210((s, integer) -> class_2561.method_30163("*".repeat(s.length())).method_30937());
      this.nameField.method_47404(class_2561.method_43471("base.viafabricplus.name"));
      this.passwordField.method_47404(class_2561.method_43471("base.viafabricplus.password"));
      this.nameField.method_1880(Integer.MAX_VALUE);
      this.passwordField.method_1880(Integer.MAX_VALUE);
      ((IEditBox)this.nameField).viaFabricPlus$unlockForbiddenCharacters();
      ((IEditBox)this.passwordField).viaFabricPlus$unlockForbiddenCharacters();
      AccountsSave accountsSave = SaveManager.INSTANCE.getAccountsSave();
      if (accountsSave.getClassicubeAccount() != null) {
         this.nameField.method_1852(accountsSave.getClassicubeAccount().username());
         this.passwordField.method_1852(accountsSave.getClassicubeAccount().username());
      }

      this.method_37063(class_4185.method_46430(class_2561.method_43471("base.viafabricplus.login"), button -> {
         accountsSave.setClassicubeAccount(new CCAccount(this.nameField.method_1882(), this.passwordField.method_1882()));
         this.setupSubtitle(class_2561.method_43471("classicube.viafabricplus.loading"));
         ClassiCubeHandler.requestAuthentication(accountsSave.getClassicubeAccount(), null, new LoginProcessHandler() {
            public void handleMfa(CCAccount account) {
               ClassiCubeMFAScreen.INSTANCE.open(ClassiCubeLoginScreen.this.prevScreen);
            }

            public void handleSuccessfulLogin(CCAccount account) {
               ClassiCubeServerListScreen.INSTANCE.open(ClassiCubeLoginScreen.this.prevScreen);
            }

            public void handleException(Throwable throwable) {
               ViaFabricPlusImpl.INSTANCE.getLogger().error("Error while logging in to ClassiCube!", throwable);
               ClassiCubeLoginScreen.this.setupSubtitle(class_2561.method_30163(throwable.getMessage()));
            }
         });
      }).method_46433(this.field_22789 / 2 - 75, this.passwordField.method_46427() + 80 + 5).method_46437(150, 20).method_46431());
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
