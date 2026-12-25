package dev.firstdark.rpc.utils;

import dev.firstdark.rpc.enums.OSType;

public class OSDetector {
   public static final OSDetector INSTANCE = new OSDetector();

   public OSType detectOs() {
      String var1 = System.getProperty("os.name").toLowerCase();
      if (var1.contains("win")) {
         return OSType.WINDOWS;
      } else if (var1.contains("mac")) {
         return OSType.MAC;
      } else {
         return !var1.contains("nix") && !var1.contains("nux") ? OSType.UNKNOWN : OSType.LINUX;
      }
   }

   protected OSDetector() {
   }
}
