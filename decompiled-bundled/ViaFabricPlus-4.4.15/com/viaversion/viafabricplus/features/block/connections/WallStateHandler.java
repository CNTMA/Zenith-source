package com.viaversion.viafabricplus.features.block.connections;

import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2349;
import net.minecraft.class_2350;
import net.minecraft.class_2490;
import net.minecraft.class_2510;
import net.minecraft.class_2544;
import net.minecraft.class_2680;
import net.minecraft.class_4538;
import net.minecraft.class_4778;

public final class WallStateHandler implements IBlockStateHandler {
   @Override
   public class_2680 connect(class_2680 blockState, class_4538 levelReader, class_2338 blockPos) {
      boolean north = this.connectsTo(levelReader, blockPos.method_10095(), class_2350.field_11043);
      boolean south = this.connectsTo(levelReader, blockPos.method_10072(), class_2350.field_11035);
      boolean west = this.connectsTo(levelReader, blockPos.method_10067(), class_2350.field_11039);
      boolean east = this.connectsTo(levelReader, blockPos.method_10078(), class_2350.field_11034);
      boolean up = (!south || west || !north || east) && (south || !west || north || !east) || !levelReader.method_8320(blockPos.method_10084()).method_26215();
      return (class_2680)((class_2680)((class_2680)((class_2680)((class_2680)blockState.method_11657(class_2544.field_11717, up))
                  .method_11657(class_2544.field_55816, this.getWallSide(north)))
               .method_11657(class_2544.field_55817, this.getWallSide(south)))
            .method_11657(class_2544.field_55818, this.getWallSide(west)))
         .method_11657(class_2544.field_55815, this.getWallSide(east));
   }

   private boolean connectsTo(class_1922 blockGetter, class_2338 blockPos, class_2350 direction) {
      class_2680 neighborState = blockGetter.method_8320(blockPos);
      class_2248 block = neighborState.method_26204();
      return block instanceof class_2510
         ? neighborState.method_11654(class_2510.field_11571) == direction.method_10153()
         : !this.isExceptionForConnection(neighborState)
            && (block instanceof class_2544 || block instanceof class_2349 || block instanceof class_2490 || neighborState.method_26216());
   }

   private class_4778 getWallSide(boolean value) {
      return value ? class_4778.field_22179 : class_4778.field_22178;
   }
}
