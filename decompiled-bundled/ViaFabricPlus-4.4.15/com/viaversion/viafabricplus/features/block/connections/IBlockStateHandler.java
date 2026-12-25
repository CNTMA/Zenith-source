package com.viaversion.viafabricplus.features.block.connections;

import com.viaversion.viafabricplus.features.block.interaction.Block1_14;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_4538;

public interface IBlockStateHandler {
   class_2680 connect(class_2680 var1, class_4538 var2, class_2338 var3);

   default boolean isExceptionForConnection(class_2680 blockState) {
      return blockState.method_26215()
         || Block1_14.isExceptBlockForAttachWithPiston(blockState.method_26204())
         || blockState.method_27852(class_2246.field_46283)
         || blockState.method_27852(class_2246.field_46282)
         || blockState.method_27852(class_2246.field_10147)
         || blockState.method_27852(class_2246.field_10009)
         || blockState.method_27852(class_2246.field_10499);
   }
}
