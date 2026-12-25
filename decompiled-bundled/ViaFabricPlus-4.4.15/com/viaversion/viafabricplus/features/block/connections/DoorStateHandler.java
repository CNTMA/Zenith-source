package com.viaversion.viafabricplus.features.block.connections;

import net.minecraft.class_2323;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2750;
import net.minecraft.class_2756;
import net.minecraft.class_4538;

public final class DoorStateHandler implements IBlockStateHandler {
   @Override
   public class_2680 connect(class_2680 blockState, class_4538 levelReader, class_2338 blockPos) {
      boolean lowerHalf = blockState.method_11654(class_2323.field_10946) == class_2756.field_12607;
      class_2680 halfState = levelReader.method_8320(lowerHalf ? blockPos.method_10084() : blockPos.method_10074());
      if (!halfState.method_27852(blockState.method_26204())) {
         return blockState;
      } else {
         return lowerHalf
            ? (class_2680)((class_2680)blockState.method_11657(class_2323.field_10941, (class_2750)halfState.method_11654(class_2323.field_10941)))
               .method_11657(class_2323.field_10940, (Boolean)halfState.method_11654(class_2323.field_10940))
            : (class_2680)((class_2680)blockState.method_11657(class_2323.field_10938, (class_2350)halfState.method_11654(class_2323.field_10938)))
               .method_11657(class_2323.field_10945, (Boolean)halfState.method_11654(class_2323.field_10945));
      }
   }
}
