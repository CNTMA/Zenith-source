package org.zenith.base.font;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.client.modules.impl.misc.NameProtect;

public class FormattedTextProcessor {
   private static final int __avt = 23070;

   public static List<FormattedTextProcessor.TextSegment> processText(Text var0, int var1) {
      if (__avt == 23070) {
         ArrayList var2 = new ArrayList();
         var0.visit((var2x, var3) -> {
            if (!var3.isEmpty()) {
               int var4 = extractColor(var2x, var1);
               var3 = NameProtect.NumberSetting(var3);
               boolean var5 = var2x.isBold();
               boolean var6 = var2x.isItalic();
               boolean var7 = var2x.isUnderlined();
               boolean var8 = var2x.isStrikethrough();
               var2.add(new FormattedTextProcessor.TextSegment(var3, var4, var5, var6, var7, var8));
            }

            return Optional.empty();
         }, Style.EMPTY);
         return var2;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int extractColor(Style var0, int var1) {
      if (__avt == 23070) {
         TextColor var2 = var0.getColor();
         if (var2 != null) {
            int var3 = var2.getRgb() | 0xFF000000;
            return var3 != -1 ? l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var3, l1lII1IIl1lllll1II11l11IIl.lIlI1I111IIlI11I1I1l(var1)) : var1;
         } else {
            return var1;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static final class TextSegment {
      private final String text;
      private final int color;
      private final boolean bold;
      private final boolean italic;
      private final boolean underlined;
      private final boolean strikethrough;
      private static final int __avt = 23070;

      public TextSegment(String var1, int var2, boolean var3, boolean var4, boolean var5, boolean var6) {
         this.text = var1;
         this.color = var2;
         this.bold = var3;
         this.italic = var4;
         this.underlined = var5;
         this.strikethrough = var6;
      }

      @Override
      public final String toString() {
         return "TextSegment[" + "text=" + this.text + ", " + "color=" + this.color + ", " + "bold=" + this.bold + ", " + "italic=" + this.italic + ", " + "underlined=" + this.underlined + ", " + "strikethrough=" + this.strikethrough + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.text, this.color, this.bold, this.italic, this.underlined, this.strikethrough);
      }
   }
}
