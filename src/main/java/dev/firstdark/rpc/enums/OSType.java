package dev.firstdark.rpc.enums;

public enum OSType {
   WINDOWS,
   LINUX,
   MAC,
   UNKNOWN;

   public boolean isWindows() {
      return this == WINDOWS;
   }

   public boolean isLinux() {
      return this == LINUX;
   }

   public boolean isMac() {
      return this == MAC;
   }

   public boolean isUnknown() {
      return this == UNKNOWN;
   }
}
