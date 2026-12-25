package org.zenith.addon.api.render;

import java.util.Objects;
import net.minecraft.class_2960;

public record AddonFont(class_2960 data, class_2960 atlas) {
   public AddonFont {
      Objects.requireNonNull(data, "data");
      Objects.requireNonNull(atlas, "atlas");
   }

   public static AddonFont msdf(String namespace, String basePath) {
      String path = normalizeBasePath(basePath);
      return new AddonFont(class_2960.method_60655(namespace, path + ".json"), class_2960.method_60655(namespace, path + ".png"));
   }

   public static AddonFont msdf(class_2960 data, class_2960 atlas) {
      return new AddonFont(data, atlas);
   }

   private static String normalizeBasePath(String basePath) {
      String path = Objects.requireNonNull(basePath, "basePath").trim().replace('\\', '/');
      if (path.endsWith(".json") || path.endsWith(".png")) {
         path = path.substring(0, path.length() - 5);
      }

      if (path.isEmpty()) {
         throw new IllegalArgumentException("Font basePath must not be empty");
      } else {
         return path;
      }
   }
}
