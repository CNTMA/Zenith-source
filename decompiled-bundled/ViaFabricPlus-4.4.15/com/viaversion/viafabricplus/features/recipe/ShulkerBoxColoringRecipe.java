package com.viaversion.viafabricplus.features.recipe;

import net.minecraft.class_1769;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1852;
import net.minecraft.class_1865;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2480;
import net.minecraft.class_7710;
import net.minecraft.class_9694;
import net.minecraft.class_1852.class_1866;
import net.minecraft.class_7225.class_7874;

public final class ShulkerBoxColoringRecipe extends class_1852 {
   public static final class_1865<ShulkerBoxColoringRecipe> SERIALIZER = new class_1866(ShulkerBoxColoringRecipe::new);

   public ShulkerBoxColoringRecipe(class_7710 craftingRecipeCategory) {
      super(craftingRecipeCategory);
   }

   public boolean matches(class_9694 input, class_1937 world) {
      int i = 0;
      int j = 0;

      for (int k = 0; k < input.method_59983(); k++) {
         class_1799 stack = input.method_59984(k);
         if (!stack.method_7960()) {
            if (class_2248.method_9503(stack.method_7909()) instanceof class_2480) {
               i++;
            } else {
               if (!(stack.method_7909() instanceof class_1769)) {
                  return false;
               }

               j++;
            }

            if (j > 1 || i > 1) {
               return false;
            }
         }
      }

      return i == 1 && j == 1;
   }

   public class_1799 assemble(class_9694 input, class_7874 wrapperLookup) {
      class_1799 result = class_1799.field_8037;
      class_1769 dyeItem = (class_1769)class_1802.field_8446;

      for (int i = 0; i < input.method_59983(); i++) {
         class_1799 stack = input.method_59984(i);
         if (!stack.method_7960()) {
            class_1792 item = stack.method_7909();
            if (class_2248.method_9503(item) instanceof class_2480) {
               result = stack;
            } else if (item instanceof class_1769) {
               dyeItem = (class_1769)item;
            }
         }
      }

      return result.method_56701(class_2480.method_10525(dyeItem.method_7802()), 1);
   }

   public class_1865<ShulkerBoxColoringRecipe> method_8119() {
      return SERIALIZER;
   }
}
