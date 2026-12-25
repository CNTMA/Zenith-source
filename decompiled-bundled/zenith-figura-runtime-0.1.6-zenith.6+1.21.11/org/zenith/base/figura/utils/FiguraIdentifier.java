package org.zenith.base.figura.utils;

import net.minecraft.class_156;
import net.minecraft.class_2960;

public final class FiguraIdentifier {
   private FiguraIdentifier() {
   }

   public static class_2960 of(String path) {
      return class_2960.method_60655("figura", formatPath(path));
   }

   public static String formatPath(String path) {
      return class_156.method_30309(path, class_2960::method_29184);
   }
}
