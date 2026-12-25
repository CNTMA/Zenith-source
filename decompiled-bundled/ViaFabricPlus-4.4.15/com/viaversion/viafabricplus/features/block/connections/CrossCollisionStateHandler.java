package com.viaversion.viafabricplus.features.block.connections;

import java.util.function.Predicate;
import net.minecraft.class_1922;
import net.minecraft.class_2310;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2510;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_4538;

public record CrossCollisionStateHandler(Predicate<class_2680> customAllowed) implements IBlockStateHandler {
   @Override
   public class_2680 connect(class_2680 blockState, class_4538 levelReader, class_2338 blockPos) {
      return (class_2680)((class_2680)((class_2680)((class_2680)blockState.method_11657(
                  class_2310.field_10905, this.connectsTo(levelReader, blockPos.method_10095(), class_2350.field_11043)
               ))
               .method_11657(class_2310.field_10904, this.connectsTo(levelReader, blockPos.method_10072(), class_2350.field_11035)))
            .method_11657(class_2310.field_10903, this.connectsTo(levelReader, blockPos.method_10067(), class_2350.field_11039)))
         .method_11657(class_2310.field_10907, this.connectsTo(levelReader, blockPos.method_10078(), class_2350.field_11034));
   }

   private boolean connectsTo(class_1922 blockGetter, class_2338 blockPos, class_2350 direction) {
      class_2680 neighborState = blockGetter.method_8320(blockPos);
      boolean bl = false;
      if (neighborState.method_26164(class_3481.field_15459)) {
         bl = neighborState.method_11654(class_2510.field_11571) == direction.method_10153();
      }

      return !this.isExceptionForConnection(neighborState) && (this.customAllowed.test(neighborState) || bl || neighborState.method_26216());
   }
}
