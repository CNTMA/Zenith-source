package org.zenith.init;

import java.io.File;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public final class ZenithPreLaunch implements PreLaunchEntrypoint {
   public void onPreLaunch() {
      if (FabricLoader.getInstance().isDevelopmentEnvironment() && System.getProperty("jdk.net.unixdomain.tmpdir") == null) {
         File var1 = FabricLoader.getInstance().getGameDir().resolve(".nio-tmp").toFile();
         if (var1.isDirectory() || var1.mkdirs()) {
            System.setProperty("jdk.net.unixdomain.tmpdir", var1.getAbsolutePath());
         }
      }
   }
}
