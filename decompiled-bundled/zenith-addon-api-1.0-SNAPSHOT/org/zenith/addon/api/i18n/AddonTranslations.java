package org.zenith.addon.api.i18n;

import java.util.Objects;
import net.minecraft.class_1074;

public final class AddonTranslations {
   private AddonTranslations() {
   }

   public static boolean has(String key) {
      return class_1074.method_4663(Objects.requireNonNullElse(key, ""));
   }

   public static String translate(String key, Object... arguments) {
      String checkedKey = Objects.requireNonNullElse(key, "");
      Object[] checkedArguments = arguments == null ? new Object[0] : arguments;
      return class_1074.method_4662(checkedKey, checkedArguments);
   }

   public static String resolve(String keyOrText, Object... arguments) {
      String value = Objects.requireNonNullElse(keyOrText, "");
      return has(value) ? translate(value, arguments) : value;
   }
}
