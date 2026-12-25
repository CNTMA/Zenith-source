package org.zenith.client.screens.nlgui.elements.setting;

import org.zenith.ButtonSetting;
import org.zenith.ColorSetting;
import org.zenith.Il111IlI1lI1I1IIIl11lll11l1I;
import org.zenith.ListSetting;
import org.zenith.GroupSetting;
import org.zenith.NumberSetting;
import org.zenith.KeybindSetting;
import org.zenith.StringSetting;
import org.zenith.BooleanSetting;
import org.zenith.Setting;
import org.zenith.ModeSetting;
import org.zenith.client.screens.nlgui.elements.api.GuiSetting;

public final class GuiSettingFactory {
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static GuiSetting<?> create(Setting var0, float var1) {
      if (__avt == 23070) {
         if (var0 instanceof NumberSetting var11) {
            return new GuiNumberSetting(var11, var1);
         } else if (var0 instanceof ModeSetting var10) {
            return new GuiModeSetting(var10, var1);
         } else if (var0 instanceof ListSetting var9) {
            return new GuiMultiBooleanSetting(var9, var1);
         } else if (var0 instanceof BooleanSetting var8) {
            return new GuiBooleanSetting(var8, var1);
         } else if (var0 instanceof ColorSetting var7) {
            return new GuiColorSetting(var7, var1);
         } else if (var0 instanceof ButtonSetting var6) {
            return new GuiButtonSetting(var6, var1);
         } else if (var0 instanceof Il111IlI1lI1I1IIIl11lll11l1I var5) {
            return new GuiItemSelectSetting(var5, var1);
         } else if (var0 instanceof KeybindSetting var4) {
            return new GuiKeySetting(var4, var1);
         } else if (var0 instanceof StringSetting var3) {
            return new GuiStringSetting(var3, var1);
         } else {
            return var0 instanceof GroupSetting var2 ? new GuiWindowSetting(var2, var1) : null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private GuiSettingFactory() {
   }
}
