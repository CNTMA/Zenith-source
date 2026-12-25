package com.viaversion.viafabricplus.features.block.connections;

import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2349;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_4538;
import net.minecraft.class_2350.class_2351;

public final class FenceGateStateHandler implements IBlockStateHandler {
   @Override
   public class_2680 connect(class_2680 blockState, class_4538 levelReader, class_2338 blockPos) {
      class_2351 axis = ((class_2350)blockState.method_11654(class_2349.field_11177)).method_10166();
      class_2680 westState = levelReader.method_8320(blockPos.method_10067());
      class_2680 eastState = levelReader.method_8320(blockPos.method_10078());
      class_2680 northState = levelReader.method_8320(blockPos.method_10095());
      class_2680 southState = levelReader.method_8320(blockPos.method_10072());
      return (axis != class_2351.field_11051 || !westState.method_27852(class_2246.field_10625) && !eastState.method_27852(class_2246.field_10625))
            && (axis != class_2351.field_11048 || !northState.method_27852(class_2246.field_10625) && !southState.method_27852(class_2246.field_10625))
         ? blockState
         : (class_2680)blockState.method_11657(class_2349.field_11024, true);
   }
}
