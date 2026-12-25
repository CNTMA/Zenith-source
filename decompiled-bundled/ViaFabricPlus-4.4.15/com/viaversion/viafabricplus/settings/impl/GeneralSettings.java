package com.viaversion.viafabricplus.settings.impl;

import com.viaversion.viafabricplus.api.settings.SettingGroup;
import com.viaversion.viafabricplus.api.settings.type.BooleanSetting;
import com.viaversion.viafabricplus.api.settings.type.ModeSetting;
import net.minecraft.class_2561;
import net.minecraft.class_5250;

public final class GeneralSettings extends SettingGroup {
   public static final GeneralSettings INSTANCE = new GeneralSettings();
   private final class_5250[] ORIENTATION_OPTIONS = new class_5250[]{
      class_2561.method_43471("base.viafabricplus.none"),
      class_2561.method_43471("base.viafabricplus.left_top"),
      class_2561.method_43471("base.viafabricplus.right_top"),
      class_2561.method_43471("base.viafabricplus.left_bottom"),
      class_2561.method_43471("base.viafabricplus.right_bottom")
   };
   public final ModeSetting multiplayerScreenButtonOrientation = new ModeSetting(
      this, class_2561.method_43471("general_settings.viafabricplus.multiplayer_screen_button_orientation"), 2, this.ORIENTATION_OPTIONS
   );
   public final ModeSetting addServerScreenButtonOrientation = new ModeSetting(
      this, class_2561.method_43471("general_settings.viafabricplus.add_server_screen_button_orientation"), 2, this.ORIENTATION_OPTIONS
   );
   public final ModeSetting directConnectScreenButtonOrientation = new ModeSetting(
      this, class_2561.method_43471("general_settings.viafabricplus.direct_connect_screen_button_orientation"), 2, this.ORIENTATION_OPTIONS
   );
   public final ModeSetting removeNotAvailableItemsFromCreativeTab = new ModeSetting(
      this,
      class_2561.method_43471("general_settings.viafabricplus.filter_creative_tabs"),
      new class_5250[]{
         class_2561.method_43471("base.viafabricplus.vanilla_and_modded"),
         class_2561.method_43471("base.viafabricplus.vanilla_only"),
         class_2561.method_43471("base.viafabricplus.off")
      }
   );
   public final BooleanSetting saveSelectedProtocolVersion = new BooleanSetting(
      this, class_2561.method_43471("general_settings.viafabricplus.save_selected_protocol_version"), true
   );
   public final BooleanSetting showClassicLoadingProgressInConnectScreen = new BooleanSetting(
      this, class_2561.method_43471("general_settings.viafabricplus.show_classic_loading_progress"), true
   );
   public final BooleanSetting showAdvertisedServerVersion = new BooleanSetting(
      this, class_2561.method_43471("general_settings.viafabricplus.show_advertised_server_version"), true
   );
   public final ModeSetting ignorePacketTranslationErrors = new ModeSetting(
      this,
      class_2561.method_43471("general_settings.viafabricplus.ignore_packet_translation_errors"),
      new class_5250[]{
         class_2561.method_43471("base.viafabricplus.kick"),
         class_2561.method_43471("base.viafabricplus.cancel_and_notify"),
         class_2561.method_43471("base.viafabricplus.cancel")
      }
   );
   public final BooleanSetting loadSkinsAndSkullsInLegacyVersions = new BooleanSetting(
      this, class_2561.method_43471("general_settings.viafabricplus.load_skins_and_skulls_in_legacy_versions"), true
   );
   public final BooleanSetting emulateInventoryActionsInAlphaVersions = new BooleanSetting(
      this, class_2561.method_43471("general_settings.viafabricplus.emulate_inventory_actions_in_alpha_versions"), true
   );
   public final BooleanSetting saveScrollPositionInSlotScreens = new BooleanSetting(
      this, class_2561.method_43471("general_settings.viafabricplus.save_scroll_position_in_slot_screens"), true
   );
   public final BooleanSetting experimentalBlockConnections = new BooleanSetting(
      this, class_2561.method_43471("general_settings.viafabricplus.experimental_block_connections"), false
   );

   public GeneralSettings() {
      super(class_2561.method_43471("setting_group_name.viafabricplus.general"));
      this.emulateInventoryActionsInAlphaVersions.lockValue();
      this.experimentalBlockConnections.lockValue();
   }

   public static void setOrientation(GeneralSettings.Position position, int orientationIndex, int width, int height) {
      switch (orientationIndex) {
         case 1:
            position.setPosition(5, 5);
            break;
         case 2:
            position.setPosition(width - 98 - 5, 5);
            break;
         case 3:
            position.setPosition(5, height - 20 - 5);
            break;
         case 4:
            position.setPosition(width - 98 - 5, height - 20 - 5);
      }
   }

   @FunctionalInterface
   public interface Position {
      void setPosition(int var1, int var2);
   }
}
