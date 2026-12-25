package com.viaversion.viafabricplus.features.block.connections;

import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2457;
import net.minecraft.class_2680;
import net.minecraft.class_4538;

public final class RedStoneStateHandler implements IBlockStateHandler {
   @Override
   public class_2680 connect(class_2680 blockState, class_4538 levelReader, class_2338 blockPos) {
      class_2457 redStoneWireBlock = (class_2457)blockState.method_26204();
      return (class_2680)((class_2680)((class_2680)((class_2680)blockState.method_11657(
                  class_2457.field_11439, redStoneWireBlock.method_10477(levelReader, blockPos, class_2350.field_11039)
               ))
               .method_11657(class_2457.field_11436, redStoneWireBlock.method_10477(levelReader, blockPos, class_2350.field_11034)))
            .method_11657(class_2457.field_11440, redStoneWireBlock.method_10477(levelReader, blockPos, class_2350.field_11043)))
         .method_11657(class_2457.field_11437, redStoneWireBlock.method_10477(levelReader, blockPos, class_2350.field_11035));
   }
}
