package com.viaversion.viafabricplus.features.block.connections;

import net.minecraft.class_2338;
import net.minecraft.class_2493;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_4538;

public final class SnowyGrassStateHandler implements IBlockStateHandler {
   @Override
   public class_2680 connect(class_2680 blockState, class_4538 levelReader, class_2338 blockPos) {
      return (class_2680)blockState.method_11657(class_2493.field_11522, levelReader.method_8320(blockPos.method_10084()).method_26164(class_3481.field_29823));
   }
}
