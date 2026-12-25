package org.zenith.client.screens.esp;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.Setting;

public final class SectionSettings {
   private static final int __avt = 23070;

   public static List<Setting> of(Module var0) {
      if (__avt == 23070) {
         ArrayList var1 = new ArrayList();
         var1.add(new SectionSettings.ModuleToggle("module.esp.section.enabled", var0));
         var1.addAll(var0.getSettings());
         return var1;
      } else {
         throw new IllegalStateException();
      }
   }

   private SectionSettings() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static final class ModuleToggle extends BooleanSetting {
      private final Module module;
      private static final int __avt = 23070;

      private ModuleToggle(String var1, Module var2) {
         super(var1, var2.isEnabled());
         this.module = var2;
      }

      @Override
      public boolean isEnabled() {
         if (__avt == 23070) {
            return this.module.isEnabled();
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public void safe(JsonObject var1) {
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public void load(JsonObject var1) {
      }

      @Override
      public void toggle() {
         if (__avt == 23070) {
            this.module.toggle();
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
