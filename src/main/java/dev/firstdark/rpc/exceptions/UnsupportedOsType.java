package dev.firstdark.rpc.exceptions;

import dev.firstdark.rpc.enums.OSType;

public class UnsupportedOsType extends Exception {
   private static final long serialVersionUID = 1L;

   public UnsupportedOsType(OSType var1) {
      super("Unsupported Operating System: " + var1.name());
   }
}
