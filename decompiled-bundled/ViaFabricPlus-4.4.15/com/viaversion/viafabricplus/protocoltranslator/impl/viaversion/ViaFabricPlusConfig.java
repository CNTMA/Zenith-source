package com.viaversion.viafabricplus.protocoltranslator.impl.viaversion;

import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import com.viaversion.viafabricplus.settings.impl.GeneralSettings;
import com.viaversion.viaversion.configuration.AbstractViaConfig;
import com.viaversion.viaversion.util.ConfigSection;
import java.io.File;
import java.util.List;
import java.util.logging.Logger;

public final class ViaFabricPlusConfig extends AbstractViaConfig {
   public ViaFabricPlusConfig(File configFile, Logger logger) {
      super(configFile, logger);
   }

   protected boolean updateConfig() {
      boolean modified = false;
      ConfigSection existingConfig = this.originalRootSection();
      if (existingConfig == null) {
         this.set("fix-infested-block-breaking", false);
         this.set("shield-blocking", false);
         this.set("no-delay-shield-blocking", true);
         this.set("handle-invalid-item-count", true);
         this.set("chunk-border-fix", true);
         modified = true;
      }

      if (modified || !existingConfig.contains("send-player-details")) {
         this.set("send-player-details", false);
         modified = true;
      }

      return super.updateConfig() || modified;
   }

   public List<String> getUnsupportedOptions() {
      List<String> unsupported = super.getUnsupportedOptions();
      unsupported.add("simulate-pt");
      unsupported.add("fix-1_21-placement-rotation");
      unsupported.add("team-colour-fix");
      unsupported.add("cancel-swing-in-inventory");
      unsupported.add("use-1_8-hitbox-margin");
      return unsupported;
   }

   public boolean isCheckForUpdates() {
      return false;
   }

   public boolean isSimulatePlayerTick() {
      return false;
   }

   public boolean isServersideBlockConnections() {
      return GeneralSettings.INSTANCE.experimentalBlockConnections.getValue() ? false : super.isServersideBlockConnections();
   }

   public boolean fix1_21PlacementRotation() {
      return false;
   }

   public boolean is1_13TeamColourFix() {
      return false;
   }

   public boolean cancelSwingInInventory() {
      return false;
   }

   public boolean cancelBlockSounds() {
      return DebugSettings.INSTANCE.serversidePlaceSounds.isEnabled() ? false : super.cancelBlockSounds();
   }

   public boolean use1_8HitboxMargin() {
      return false;
   }
}
