package com.viaversion.viafabricplus.features.block.connections;

import net.minecraft.class_2338;
import net.minecraft.class_2462;
import net.minecraft.class_2680;
import net.minecraft.class_4538;

public final class RedStoneRepeaterStateHandler implements IBlockStateHandler {
   @Override
   public class_2680 connect(class_2680 blockState, class_4538 levelReader, class_2338 blockPos) {
      return (class_2680)blockState.method_11657(class_2462.field_11452, ((class_2462)blockState.method_26204()).method_9996(levelReader, blockPos, blockState));
   }
}
