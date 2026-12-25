package org.zenith;

import lombok.Generated;

public enum ModuleCategory {
   COMBAT("Combat", "3"),
   MOVEMENT("Movement", "4"),
   MISC("Misc", "5"),
   RENDER("Visuals", "6"),
   PLAYER("PvE", "7"),
   THEMES("Themes", "G");

   private final String name;
   private final String icon;
   private static final int __avt = __aetherealVaultGate();

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public String getIcon() {
      return this.icon;
   }

   ModuleCategory(String var3, String var4) {
      this.name = var3;
      this.icon = var4;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
