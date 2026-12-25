package com.viaversion.viafabricplus.features.block.connections;

import net.minecraft.class_2338;
import net.minecraft.class_2510;
import net.minecraft.class_2680;
import net.minecraft.class_4538;

public final class StairsStateHandler implements IBlockStateHandler {
   @Override
   public class_2680 connect(class_2680 blockState, class_4538 levelReader, class_2338 blockPos) {
      return (class_2680)blockState.method_11657(class_2510.field_11565, class_2510.method_10675(blockState, levelReader, blockPos));
   }
}
