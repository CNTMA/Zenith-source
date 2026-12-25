package com.viaversion.viafabricplus.settings.impl;

import com.viaversion.viafabricplus.api.settings.SettingGroup;
import com.viaversion.viafabricplus.api.settings.type.BooleanSetting;
import com.viaversion.viafabricplus.api.settings.type.ButtonSetting;
import com.viaversion.viafabricplus.injection.access.base.bedrock.IConfirmScreen;
import com.viaversion.viafabricplus.save.SaveManager;
import com.viaversion.viafabricplus.save.impl.AccountsSave;
import com.viaversion.viafabricplus.screen.VFPScreen;
import com.viaversion.viafabricplus.screen.impl.SettingsScreen;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.Objects;
import java.util.function.Consumer;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_410;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.raphimc.minecraftauth.MinecraftAuth;
import net.raphimc.minecraftauth.bedrock.BedrockAuthManager;
import net.raphimc.minecraftauth.bedrock.model.MinecraftMultiplayerToken;
import net.raphimc.minecraftauth.msa.model.MsaDeviceCode;
import net.raphimc.minecraftauth.msa.service.impl.DeviceCodeMsaAuthService;
import net.raphimc.minecraftauth.util.holder.listener.ChangeListener;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;

public final class BedrockSettings extends SettingGroup {
   private static final class_2561 TITLE = class_2561.method_30163("Microsoft Bedrock login");
   public static final BedrockSettings INSTANCE = new BedrockSettings();
   private Thread thread;
   private final ButtonSetting clickToSetBedrockAccount = new ButtonSetting(
      this, class_2561.method_43471("bedrock_settings.viafabricplus.click_to_set_bedrock_account"), () -> {
         this.thread = new Thread(this::openBedrockAccountLogin);
         this.thread.start();
      }
   ) {
      public class_5250 displayValue() {
         BedrockAuthManager account = SaveManager.INSTANCE.getAccountsSave().getBedrockAccount();
         return account != null && account.getMinecraftMultiplayerToken().hasValue()
            ? class_2561.method_43469(
               "click_to_set_bedrock_account.viafabricplus.display",
               new Object[]{((MinecraftMultiplayerToken)account.getMinecraftMultiplayerToken().getCached()).getDisplayName()}
            )
            : super.displayValue();
      }
   };
   public final BooleanSetting replaceDefaultPort = new BooleanSetting(
      this, class_2561.method_43471("bedrock_settings.viafabricplus.replace_default_port"), true
   );
   public final BooleanSetting experimentalFeatures = new BooleanSetting(
      this, class_2561.method_43471("bedrock_settings.viafabricplus.experimental_features"), true
   );

   public BedrockSettings() {
      super(class_2561.method_43471("setting_group_name.viafabricplus.bedrock"));
   }

   private void openBedrockAccountLogin() {
      AccountsSave accountsSave = SaveManager.INSTANCE.getAccountsSave();
      class_310 client = class_310.method_1551();
      class_437 prevScreen = client.field_1755;

      try {
         final BedrockAuthManager bedrockAccount = BedrockAuthManager.create(MinecraftAuth.createHttpClient(), "1.26.30")
            .login(
               DeviceCodeMsaAuthService::new,
               (Consumer<MsaDeviceCode>)msaDeviceCode -> {
                  VFPScreen.setScreen(
                     new class_410(
                        copyUrl -> {
                           if (copyUrl) {
                              client.field_1774.method_1455(msaDeviceCode.getDirectVerificationUri());
                           } else {
                              client.method_1507(prevScreen);
                              this.thread.interrupt();
                           }
                        },
                        TITLE,
                        class_2561.method_43471("click_to_set_bedrock_account.viafabricplus.notice"),
                        class_2561.method_43471("base.viafabricplus.copy_link"),
                        class_2561.method_43471("base.viafabricplus.cancel")
                     )
                  );
                  class_156.method_668().method_670(msaDeviceCode.getDirectVerificationUri());
               }
            );
         bedrockAccount.getChangeListeners().add(new ChangeListener() {
            public <T> void onChange(T oldValue, T newValue) {
               if (newValue == bedrockAccount.getMsaToken().getCached()) {
                  BedrockSettings.updateLoginStatusMessage("msatoken");
               } else if (newValue == bedrockAccount.getXblDeviceToken().getCached()) {
                  BedrockSettings.updateLoginStatusMessage("xbldevicetoken");
               } else if (newValue == bedrockAccount.getXblUserToken().getCached()) {
                  BedrockSettings.updateLoginStatusMessage("xblusertoken");
               } else if (newValue == bedrockAccount.getXblTitleToken().getCached()) {
                  BedrockSettings.updateLoginStatusMessage("xbltitletoken");
               } else if (newValue == bedrockAccount.getBedrockXstsToken().getCached()) {
                  BedrockSettings.updateLoginStatusMessage("bedrockxststoken");
               } else if (newValue == bedrockAccount.getPlayFabXstsToken().getCached()) {
                  BedrockSettings.updateLoginStatusMessage("playfabxststoken");
               } else if (newValue == bedrockAccount.getRealmsXstsToken().getCached()) {
                  BedrockSettings.updateLoginStatusMessage("realmsxststoken");
               } else if (newValue == bedrockAccount.getPlayFabToken().getCached()) {
                  BedrockSettings.updateLoginStatusMessage("playfabtoken");
               } else if (newValue == bedrockAccount.getMinecraftSession().getCached()) {
                  BedrockSettings.updateLoginStatusMessage("minecraftsession");
               } else if (newValue == bedrockAccount.getMinecraftMultiplayerToken().getCached()) {
                  BedrockSettings.updateLoginStatusMessage("minecraftmultiplayertoken");
               } else if (newValue == bedrockAccount.getMinecraftCertificateChain().getCached()) {
                  BedrockSettings.updateLoginStatusMessage("minecraftcertificatechain");
               }
            }
         });
         bedrockAccount.getMinecraftMultiplayerToken().refreshIfExpired();
         bedrockAccount.getMinecraftCertificateChain().refreshIfExpired();
         accountsSave.setBedrockAccount(bedrockAccount);
         VFPScreen.setScreen(prevScreen);
      } catch (Exception e) {
         if (e instanceof InterruptedException) {
            return;
         }

         this.thread.interrupt();
         if (client.field_1755 instanceof SettingsScreen) {
            VFPScreen.showErrorScreen(TITLE, e, prevScreen);
         }
      }
   }

   public static String replaceDefaultPort(String address, ProtocolVersion version) {
      return INSTANCE.replaceDefaultPort.getValue() && Objects.equals(version, BedrockProtocolVersion.bedrockLatest) && !address.contains(":")
         ? address + ":19132"
         : address;
   }

   private static void updateLoginStatusMessage(String stepName) {
      class_310.method_1551().execute(() -> {
         if (class_310.method_1551().field_1755 instanceof class_410 confirmScreen) {
            ((IConfirmScreen)confirmScreen).viaFabricPlus$updateMessage(class_2561.method_43471("minecraftauth_library.viafabricplus." + stepName));
         }
      });
   }
}
