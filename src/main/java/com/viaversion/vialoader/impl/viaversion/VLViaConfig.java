package com.viaversion.vialoader.impl.viaversion;

import com.viaversion.viaversion.configuration.AbstractViaConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class VLViaConfig extends AbstractViaConfig {
   protected final List<String> UNSUPPORTED = new ArrayList<>();

   public VLViaConfig(File var1, Logger var2) {
      super(var1, var2);
      this.UNSUPPORTED.addAll(BUKKIT_ONLY_OPTIONS);
      this.UNSUPPORTED.addAll(VELOCITY_ONLY_OPTIONS);
      this.UNSUPPORTED.add("check-for-updates");
   }

   protected void handleConfig(Map<String, Object> var1) {
   }

   public List<String> getUnsupportedOptions() {
      return Collections.unmodifiableList(this.UNSUPPORTED);
   }

   public boolean isCheckForUpdates() {
      return false;
   }
}
