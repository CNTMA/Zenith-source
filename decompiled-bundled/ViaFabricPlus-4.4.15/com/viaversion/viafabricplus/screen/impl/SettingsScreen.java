package com.viaversion.viafabricplus.screen.impl;

import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import com.viaversion.viafabricplus.api.settings.AbstractSetting;
import com.viaversion.viafabricplus.api.settings.SettingGroup;
import com.viaversion.viafabricplus.api.settings.type.BooleanSetting;
import com.viaversion.viafabricplus.api.settings.type.ButtonSetting;
import com.viaversion.viafabricplus.api.settings.type.ModeSetting;
import com.viaversion.viafabricplus.api.settings.type.VersionedBooleanSetting;
import com.viaversion.viafabricplus.screen.VFPList;
import com.viaversion.viafabricplus.screen.VFPScreen;
import com.viaversion.viafabricplus.screen.impl.settings.BooleanListEntry;
import com.viaversion.viafabricplus.screen.impl.settings.ButtonListEntry;
import com.viaversion.viafabricplus.screen.impl.settings.ModeListEntry;
import com.viaversion.viafabricplus.screen.impl.settings.TitleEntry;
import com.viaversion.viafabricplus.screen.impl.settings.VersionedBooleanListEntry;
import com.viaversion.viafabricplus.settings.SettingsManager;
import net.minecraft.class_2561;
import net.minecraft.class_310;

public final class SettingsScreen extends VFPScreen {
   public static final SettingsScreen INSTANCE = new SettingsScreen();

   public SettingsScreen() {
      super(class_2561.method_43471("screen.viafabricplus.settings"), true);
   }

   @Override
   protected void method_25426() {
      this.setupDefaultSubtitle();
      this.method_37063(new SettingsScreen.SlotList(this.field_22787, this.field_22789, this.field_22790, 6 + (9 + 2) * 3, -5, (9 + 2) * 2));
      super.method_25426();
   }

   public static class SlotList extends VFPList {
      private static double scrollAmount;

      public SlotList(class_310 minecraftClient, int width, int height, int top, int bottom, int entryHeight) {
         super(minecraftClient, width, height, top, bottom, entryHeight);

         for (SettingGroup group : SettingsManager.INSTANCE.getGroups()) {
            this.method_25321(new TitleEntry(group.getName()));

            for (AbstractSetting<?> setting : group.getSettings()) {
               switch (setting) {
                  case BooleanSetting booleanSetting:
                     this.method_25321(new BooleanListEntry(booleanSetting));
                     break;
                  case ButtonSetting buttonSetting:
                     this.method_25321(new ButtonListEntry(buttonSetting));
                     break;
                  case ModeSetting modeSetting:
                     this.method_25321(new ModeListEntry(modeSetting));
                     break;
                  case VersionedBooleanSetting versionedBooleanSetting:
                     this.method_25321(new VersionedBooleanListEntry(versionedBooleanSetting));
                     break;
                  default:
                     ViaFabricPlusImpl.INSTANCE.getLogger().warn("Unknown setting type: {}", setting.getClass().getName());
               }
            }
         }

         this.initScrollY(scrollAmount);
      }

      public int method_25322() {
         return super.method_25322() + 140;
      }

      @Override
      protected void updateSlotAmount(double amount) {
         scrollAmount = amount;
      }
   }
}
