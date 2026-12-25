package com.viaversion.viafabricplus.features.font;

import net.minecraft.class_310;
import net.minecraft.class_377;

public final class FontCacheReload {
   public static void reload() {
      if (class_310.method_1551() != null) {
         for (class_377 storage : class_310.method_1551().field_1708.field_2259.values()) {
            storage.field_61612.method_51597();
         }
      }
   }
}
