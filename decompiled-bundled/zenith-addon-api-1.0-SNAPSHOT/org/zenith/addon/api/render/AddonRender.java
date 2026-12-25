package org.zenith.addon.api.render;

import java.util.Objects;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class AddonRender {
   private static volatile AddonRenderBackend backend = new AddonRender.VanillaFallback();

   private AddonRender() {
   }

   public static void installBackend(AddonRenderBackend backend) {
      AddonRender.backend = Objects.requireNonNull(backend, "backend");
   }

   public static AddonFont msdfFont(String namespace, String basePath) {
      return AddonFont.msdf(namespace, basePath);
   }

   public static AddonFont msdfFont(class_2960 data, class_2960 atlas) {
      return AddonFont.msdf(data, atlas);
   }

   public static void prepareBlur(class_332 context, float strength) {
      backend.prepareBlur(Objects.requireNonNull(context, "context"), Math.max(0.0F, finite(strength)));
   }

   public static void blur(class_332 context, float x, float y, float width, float height, float radius, int argb) {
      if (drawable(width, height)) {
         backend.blur(
            Objects.requireNonNull(context, "context"), x, y, width, height, Math.max(0.0F, Math.min(finite(radius), Math.min(width, height) / 2.0F)), argb
         );
      }
   }

   public static void rect(class_332 context, float x, float y, float width, float height, int argb) {
      if (drawable(width, height)) {
         backend.rect(Objects.requireNonNull(context, "context"), x, y, width, height, argb);
      }
   }

   public static void roundedRect(class_332 context, float x, float y, float width, float height, float radius, int argb) {
      if (drawable(width, height)) {
         backend.roundedRect(
            Objects.requireNonNull(context, "context"), x, y, width, height, Math.max(0.0F, Math.min(finite(radius), Math.min(width, height) / 2.0F)), argb
         );
      }
   }

   public static void text(class_332 context, String text, float x, float y, float size, int argb) {
      backend.text(Objects.requireNonNull(context, "context"), Objects.requireNonNullElse(text, ""), x, y, Math.max(1.0F, finite(size)), argb);
   }

   public static void text(class_332 context, AddonFont font, String text, float x, float y, float size, int argb) {
      backend.text(
         Objects.requireNonNull(context, "context"),
         Objects.requireNonNull(font, "font"),
         Objects.requireNonNullElse(text, ""),
         x,
         y,
         Math.max(1.0F, finite(size)),
         argb
      );
   }

   public static void centeredText(class_332 context, String text, float centerX, float y, float size, int argb) {
      text(context, text, centerX - textWidth(text, size) / 2.0F, y, size, argb);
   }

   public static void centeredText(class_332 context, AddonFont font, String text, float centerX, float y, float size, int argb) {
      text(context, font, text, centerX - textWidth(font, text, size) / 2.0F, y, size, argb);
   }

   public static float textWidth(String text, float size) {
      return backend.textWidth(Objects.requireNonNullElse(text, ""), Math.max(1.0F, finite(size)));
   }

   public static float textWidth(AddonFont font, String text, float size) {
      return backend.textWidth(Objects.requireNonNull(font, "font"), Objects.requireNonNullElse(text, ""), Math.max(1.0F, finite(size)));
   }

   public static float textHeight(float size) {
      return backend.textHeight(Math.max(1.0F, finite(size)));
   }

   public static float textHeight(AddonFont font, float size) {
      return backend.textHeight(Objects.requireNonNull(font, "font"), Math.max(1.0F, finite(size)));
   }

   public static void pushClip(class_332 context, float x, float y, float width, float height) {
      if (drawable(width, height)) {
         context.method_44379((int)Math.floor(x), (int)Math.floor(y), (int)Math.ceil(x + width), (int)Math.ceil(y + height));
      }
   }

   public static void popClip(class_332 context) {
      Objects.requireNonNull(context, "context").method_44380();
   }

   private static boolean drawable(float width, float height) {
      return Float.isFinite(width) && Float.isFinite(height) && width > 0.0F && height > 0.0F;
   }

   private static float finite(float value) {
      return Float.isFinite(value) ? value : 0.0F;
   }

   private static final class VanillaFallback implements AddonRenderBackend {
      @Override
      public void rect(class_332 context, float x, float y, float width, float height, int argb) {
         context.method_25294(floor(x), floor(y), ceil(x + width), ceil(y + height), argb);
      }

      @Override
      public void roundedRect(class_332 context, float x, float y, float width, float height, float radius, int argb) {
         int left = floor(x);
         int top = floor(y);
         int right = ceil(x + width);
         int bottom = ceil(y + height);
         int checked = Math.max(0, Math.round(radius));
         if (checked == 0) {
            context.method_25294(left, top, right, bottom, argb);
         } else {
            for (int row = 0; row < bottom - top; row++) {
               int edge = Math.min(row, bottom - top - row - 1);
               int inset = 0;
               if (edge < checked) {
                  double dy = checked - edge - 0.5;
                  inset = (int)Math.ceil(checked - Math.sqrt(checked * checked - dy * dy));
               }

               context.method_25294(left + inset, top + row, right - inset, top + row + 1, argb);
            }
         }
      }

      @Override
      public void text(class_332 context, String text, float x, float y, float size, int argb) {
         class_327 renderer = class_310.method_1551().field_1772;
         float scale = size / 9.0F;
         context.method_51448().method_22903();
         context.method_51448().method_46416(x, y, 0.0F);
         context.method_51448().method_22905(scale, scale, 1.0F);
         context.method_51433(renderer, text, 0, 0, argb, false);
         context.method_51448().method_22909();
      }

      @Override
      public float textWidth(String text, float size) {
         class_327 renderer = class_310.method_1551().field_1772;
         return renderer.method_1727(text) * size / 9.0F;
      }

      @Override
      public float textHeight(float size) {
         return size;
      }

      private static int floor(float value) {
         return (int)Math.floor(value);
      }

      private static int ceil(float value) {
         return (int)Math.ceil(value);
      }
   }
}
