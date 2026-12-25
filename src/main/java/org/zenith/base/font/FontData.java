package org.zenith.base.font;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public final class FontData {
   private FontData.AtlasData atlas;
   private FontData.MetricsData metrics;
   private List<FontData.GlyphData> glyphs;
   @SerializedName("kerning")
   private List<FontData.KerningData> kernings;
   private static final int __avt = 23070;

   public FontData.MetricsData metrics() {
      if (__avt == 23070) {
         return this.metrics;
      } else {
         throw new IllegalStateException();
      }
   }

   public List<FontData.GlyphData> glyphs() {
      return this.glyphs;
   }

   public FontData.AtlasData atlas() {
      if (__avt == 23070) {
         return this.atlas;
      } else {
         throw new IllegalStateException();
      }
   }

   public List<FontData.KerningData> kernings() {
      return this.kernings;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static final class AtlasData {
      @SerializedName("distanceRange")
      private float range;
      private float width;
      private float height;
      private static final int __avt = 23070;

      public float range() {
         if (__avt == 23070) {
            return this.range;
         } else {
            throw new IllegalStateException();
         }
      }

      public float width() {
         if (__avt == 23070) {
            return this.width;
         } else {
            throw new IllegalStateException();
         }
      }

      public float height() {
         return this.height;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class BoundsData {
      private float left;
      private float top;
      private float right;
      private float bottom;
      private static final int __avt = 23070;

      public float left() {
         if (__avt == 23070) {
            return this.left;
         } else {
            throw new IllegalStateException();
         }
      }

      public float bottom() {
         return this.bottom;
      }

      public float right() {
         return this.right;
      }

      public float top() {
         if (__avt == 23070) {
            return this.top;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class GlyphData {
      private int unicode;
      private float advance;
      private FontData.BoundsData planeBounds;
      private FontData.BoundsData atlasBounds;
      private static final int __avt = 23070;

      public FontData.BoundsData planeBounds() {
         return this.planeBounds;
      }

      public float advance() {
         if (__avt == 23070) {
            return this.advance;
         } else {
            throw new IllegalStateException();
         }
      }

      public int unicode() {
         if (__avt == 23070) {
            return this.unicode;
         } else {
            throw new IllegalStateException();
         }
      }

      public FontData.BoundsData atlasBounds() {
         return this.atlasBounds;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class KerningData {
      @SerializedName("unicode1")
      private int leftChar;
      @SerializedName("unicode2")
      private int rightChar;
      private float advance;
      private static final int __avt = 23070;

      public int rightChar() {
         if (__avt == 23070) {
            return this.rightChar;
         } else {
            throw new IllegalStateException();
         }
      }

      public int leftChar() {
         if (__avt == 23070) {
            return this.leftChar;
         } else {
            throw new IllegalStateException();
         }
      }

      public float advance() {
         return this.advance;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class MetricsData {
      private float lineHeight;
      private float ascender;
      private float descender;
      private static final int __avt = 23070;

      public float ascender() {
         if (__avt == 23070) {
            return this.ascender;
         } else {
            throw new IllegalStateException();
         }
      }

      public float descender() {
         return this.descender;
      }

      public float lineHeight() {
         if (__avt == 23070) {
            return this.lineHeight;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float baselineHeight() {
         return this.lineHeight + this.descender;
      }
   }
}
