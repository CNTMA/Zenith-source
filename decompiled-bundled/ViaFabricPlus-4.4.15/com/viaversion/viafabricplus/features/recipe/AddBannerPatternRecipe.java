package com.viaversion.viafabricplus.features.recipe;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1746;
import net.minecraft.class_1767;
import net.minecraft.class_1769;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1852;
import net.minecraft.class_1865;
import net.minecraft.class_1937;
import net.minecraft.class_2582;
import net.minecraft.class_7710;
import net.minecraft.class_7924;
import net.minecraft.class_9307;
import net.minecraft.class_9334;
import net.minecraft.class_9694;
import net.minecraft.class_1852.class_1866;
import net.minecraft.class_6880.class_6883;
import net.minecraft.class_7225.class_7874;
import net.minecraft.class_9307.class_3750;
import net.minecraft.class_9307.class_9308;

public final class AddBannerPatternRecipe extends class_1852 {
   public static final class_1865<AddBannerPatternRecipe> SERIALIZER = new class_1866(AddBannerPatternRecipe::new);

   public AddBannerPatternRecipe(class_7710 craftingRecipeCategory) {
      super(craftingRecipeCategory);
   }

   public boolean matches(class_9694 input, class_1937 world) {
      boolean foundBanner = false;

      for (int i = 0; i < input.method_59983(); i++) {
         class_1799 stack = input.method_59984(i);
         if (stack.method_7909() instanceof class_1746) {
            if (foundBanner) {
               return false;
            }

            if (((class_9307)stack.method_58695(class_9334.field_49619, class_9307.field_49404)).comp_2428().size() >= 6) {
               return false;
            }

            foundBanner = true;
         }
      }

      return foundBanner && getBannerPattern(input) != null;
   }

   public class_1799 assemble(class_9694 input, class_7874 lookup) {
      class_1799 result = class_1799.field_8037;

      for (int i = 0; i < input.method_59983(); i++) {
         class_1799 stack = input.method_59984(i);
         if (!stack.method_7960() && stack.method_7909() instanceof class_1746) {
            result = stack.method_7972();
            result.method_7939(1);
            break;
         }
      }

      BannerPattern_1_13_2 pattern = getBannerPattern(input);
      if (pattern != null) {
         class_6883<class_2582> patternKey = lookup.method_46762(class_7924.field_41252).method_46747(pattern.getKey());
         class_1767 color = ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2) ? class_1767.field_7963 : class_1767.field_7952;

         for (int i = 0; i < input.method_59983(); i++) {
            if (input.method_59984(i).method_7909() instanceof class_1769 dyeItem) {
               color = dyeItem.method_7802();
            }
         }

         class_3750 patternsBuilder = new class_3750();
         if (result.method_57826(class_9334.field_49619)) {
            patternsBuilder.method_57575((class_9307)result.method_58694(class_9334.field_49619));
         }

         patternsBuilder.method_57574(new class_9308(patternKey, color));
         result.method_57379(class_9334.field_49619, patternsBuilder.method_57573());
      }

      return result;
   }

   public class_1865<AddBannerPatternRecipe> method_8119() {
      return SERIALIZER;
   }

   private static BannerPattern_1_13_2 getBannerPattern(class_9694 input) {
      for (BannerPattern_1_13_2 pattern : BannerPattern_1_13_2.values()) {
         if (pattern.isCraftable()) {
            boolean matches = true;
            if (pattern.hasBaseStack()) {
               boolean foundBaseItem = false;
               boolean foundDye = false;

               for (int i = 0; i < input.method_59983(); i++) {
                  class_1799 stack = input.method_59984(i);
                  if (!stack.method_7960() && !(stack.method_7909() instanceof class_1746)) {
                     if (stack.method_7909() instanceof class_1769) {
                        if (foundDye) {
                           matches = false;
                           break;
                        }

                        foundDye = true;
                     } else {
                        if (foundBaseItem || !class_1799.method_7984(stack, pattern.getBaseStack())) {
                           matches = false;
                           break;
                        }

                        foundBaseItem = true;
                     }
                  }
               }

               if (!foundBaseItem || !foundDye && ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_10)) {
                  matches = false;
               }
            } else if (input.method_59983() == pattern.getRecipePattern().length * pattern.getRecipePattern()[0].length()) {
               class_1767 patternColor = null;

               for (int i = 0; i < input.method_59983(); i++) {
                  int row = i / 3;
                  int col = i % 3;
                  class_1799 stack = input.method_59984(i);
                  class_1792 item = stack.method_7909();
                  if (!stack.method_7960() && !(item instanceof class_1746)) {
                     if (!(item instanceof class_1769)) {
                        matches = false;
                        break;
                     }

                     class_1767 color = ((class_1769)item).method_7802();
                     if (patternColor != null && color != patternColor) {
                        matches = false;
                        break;
                     }

                     if (pattern.getRecipePattern()[row].charAt(col) == ' ') {
                        matches = false;
                        break;
                     }

                     patternColor = color;
                  } else if (pattern.getRecipePattern()[row].charAt(col) != ' ') {
                     matches = false;
                     break;
                  }
               }
            } else {
               matches = false;
            }

            if (matches) {
               return pattern;
            }
         }
      }

      return null;
   }
}
