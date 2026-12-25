package com.viaversion.viafabricplus.features.block.connections;

import net.minecraft.class_1922;
import net.minecraft.class_2246;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2745;
import net.minecraft.class_4538;
import net.minecraft.class_2350.class_2353;

public final class DoubleChestStateHandler implements IBlockStateHandler {
   @Override
   public class_2680 connect(class_2680 blockState, class_4538 levelReader, class_2338 blockPos) {
      return !blockState.method_27852(class_2246.field_10443)
         ? (class_2680)blockState.method_11657(class_2281.field_10770, this.getChestType(blockState, levelReader, blockPos))
         : blockState;
   }

   private class_2745 getChestType(class_2680 blockState, class_1922 blockGetter, class_2338 blockPos) {
      class_2350 facing = (class_2350)blockState.method_11654(class_2281.field_10768);

      for (class_2350 direction : class_2353.field_11062) {
         class_2680 neighborState = blockGetter.method_8320(blockPos.method_10093(direction));
         if (neighborState.method_27852(blockState.method_26204()) && ((class_2350)neighborState.method_11654(class_2281.field_10768)).equals(facing)) {
            if (direction == facing.method_10170()) {
               return class_2745.field_12574;
            }

            if (direction == facing.method_10160()) {
               return class_2745.field_12571;
            }
         }
      }

      return class_2745.field_12569;
   }
}
