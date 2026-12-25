package com.viaversion.viafabricplus.features.block.connections;

import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2358;
import net.minecraft.class_2680;
import net.minecraft.class_4538;

public final class FireStateHandler implements IBlockStateHandler {
   @Override
   public class_2680 connect(class_2680 blockState, class_4538 levelReader, class_2338 blockPos) {
      boolean canBurn = !levelReader.method_8320(blockPos.method_10074()).method_26216()
         && !((class_2358)class_2246.field_10036).method_10195(levelReader.method_8320(blockPos.method_10074()));
      if (canBurn) {
         class_2358 fireBlock = (class_2358)blockState.method_26204();
         return (class_2680)((class_2680)((class_2680)((class_2680)((class_2680)blockState.method_11657(
                        class_2358.field_11096, fireBlock.method_10195(levelReader.method_8320(blockPos.method_10095()))
                     ))
                     .method_11657(class_2358.field_11094, fireBlock.method_10195(levelReader.method_8320(blockPos.method_10078()))))
                  .method_11657(class_2358.field_11089, fireBlock.method_10195(levelReader.method_8320(blockPos.method_10072()))))
               .method_11657(class_2358.field_11088, fireBlock.method_10195(levelReader.method_8320(blockPos.method_10067()))))
            .method_11657(class_2358.field_11093, fireBlock.method_10195(levelReader.method_8320(blockPos.method_10084())));
      } else {
         return blockState;
      }
   }
}
