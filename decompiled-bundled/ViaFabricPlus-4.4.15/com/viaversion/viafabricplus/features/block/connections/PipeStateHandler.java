package com.viaversion.viafabricplus.features.block.connections;

import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2429;
import net.minecraft.class_2680;
import net.minecraft.class_4538;

public final class PipeStateHandler implements IBlockStateHandler {
   @Override
   public class_2680 connect(class_2680 blockState, class_4538 levelReader, class_2338 blockPos) {
      class_2248 block = blockState.method_26204();
      class_2680 belowState = levelReader.method_8320(blockPos.method_10074());
      class_2680 aboveState = levelReader.method_8320(blockPos.method_10084());
      class_2680 northState = levelReader.method_8320(blockPos.method_10095());
      class_2680 eastState = levelReader.method_8320(blockPos.method_10078());
      class_2680 southState = levelReader.method_8320(blockPos.method_10072());
      class_2680 westState = levelReader.method_8320(blockPos.method_10067());
      return (class_2680)((class_2680)((class_2680)((class_2680)((class_2680)((class_2680)blockState.method_11657(
                        class_2429.field_11330,
                        belowState.method_27852(block) || belowState.method_27852(class_2246.field_10528) || belowState.method_27852(class_2246.field_10471)
                     ))
                     .method_11657(class_2429.field_11327, aboveState.method_27852(block) || aboveState.method_27852(class_2246.field_10528)))
                  .method_11657(class_2429.field_11332, northState.method_27852(block) || northState.method_27852(class_2246.field_10528)))
               .method_11657(class_2429.field_11335, eastState.method_27852(block) || eastState.method_27852(class_2246.field_10528)))
            .method_11657(class_2429.field_11331, southState.method_27852(block) || southState.method_27852(class_2246.field_10528)))
         .method_11657(class_2429.field_11328, westState.method_27852(block) || westState.method_27852(class_2246.field_10528));
   }
}
