package org.zenith.base.figura.utils;

import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_327;
import net.minecraft.class_5250;
import net.minecraft.class_5348;
import net.minecraft.class_5455;
import net.minecraft.class_5481;
import net.minecraft.class_8824;

public final class TextUtils {
   private TextUtils() {
   }

   public static class_2561 tryParseJson(String value) {
      if (value == null) {
         return class_2561.method_43473();
      }

      try {
         class_2561 parsed = (class_2561)class_8824.field_46597
            .parse(class_5455.field_40585.method_57093(JsonOps.INSTANCE), JsonParser.parseString(value))
            .getOrThrow();
         return (class_2561)(parsed == null ? class_2561.method_43470(value) : parsed);
      } catch (Exception var2) {
         return class_2561.method_43470(value);
      }
   }

   public static List<class_2561> formatInBounds(class_5348 text, class_327 font, int maxWidth, boolean wrap) {
      if (maxWidth <= 0) {
         return splitText(text, "\\n");
      }

      if (wrap) {
         List<class_2561> result = new ArrayList<>();

         for (class_2561 line : splitText(text, "\\n")) {
            for (class_5481 ordered : font.method_1728(line, maxWidth)) {
               result.add(fromOrderedText(ordered));
            }
         }

         return result;
      } else {
         List<class_2561> result = new ArrayList<>();

         for (class_2561 line : splitText(text, "\\n")) {
            result.add(fromVisitable(font.method_1714(line, maxWidth)));
         }

         return result;
      }
   }

   public static int getWidth(List<?> lines, class_327 font) {
      int width = 0;

      for (Object line : lines) {
         if (line instanceof class_2561 text) {
            width = Math.max(width, font.method_27525(text));
         } else if (line instanceof class_5481 ordered) {
            width = Math.max(width, font.method_30880(ordered));
         } else if (line instanceof String string) {
            width = Math.max(width, font.method_1727(string));
         }
      }

      return width;
   }

   public static int getHeight(List<?> lines, class_327 font) {
      int count = lines.size();
      return count * 9 + Math.max(count - 1, 0);
   }

   public static List<class_2561> splitText(class_5348 text, String regex) {
      List<class_2561> result = new ArrayList<>();
      class_5250[] current = new class_5250[]{class_2561.method_43473()};
      text.method_27658((style, string) -> {
         String[] pieces = string.split(regex, -1);

         for (int i = 0; i < pieces.length; i++) {
            if (i > 0) {
               result.add(current[0]);
               current[0] = class_2561.method_43473();
            }

            current[0].method_10852(class_2561.method_43470(pieces[i]).method_10862(style));
         }

         return Optional.empty();
      }, class_2583.field_24360);
      result.add(current[0]);
      return result;
   }

   private static class_2561 fromVisitable(class_5348 source) {
      class_5250 result = class_2561.method_43473();
      source.method_27658((style, string) -> {
         result.method_10852(class_2561.method_43470(string).method_10862(style));
         return Optional.empty();
      }, class_2583.field_24360);
      return result;
   }

   private static class_2561 fromOrderedText(class_5481 source) {
      class_5250 result = class_2561.method_43473();
      source.accept((index, style, codePoint) -> {
         result.method_10852(class_2561.method_43470(Character.toString(codePoint)).method_10862(style));
         return true;
      });
      return result;
   }

   public enum Alignment {
      LEFT((font, text) -> 0, width -> 0),
      RIGHT(class_327::method_27525, width -> width),
      CENTER((font, text) -> font.method_27525(text) / 2, width -> width / 2);

      private final BiFunction<class_327, class_5348, Integer> textFunction;
      private final Function<Integer, Integer> widthFunction;

      Alignment(BiFunction<class_327, class_5348, Integer> textFunction, Function<Integer, Integer> widthFunction) {
         this.textFunction = textFunction;
         this.widthFunction = widthFunction;
      }

      public int apply(class_327 font, class_5348 text) {
         return this.textFunction.apply(font, text);
      }

      public int apply(int width) {
         return this.widthFunction.apply(width);
      }
   }
}
