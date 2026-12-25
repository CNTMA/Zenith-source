package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.injection.access.block.shape.ICrossCollisionBlock;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.class_2310;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(class_2310.class)
public abstract class MixinCrossCollisionBlock implements ICrossCollisionBlock {
   @Unique
   private final Object2IntMap<class_2680> viaFabricPlus$SHAPE_INDEX_CACHE = new Object2IntOpenHashMap();

   @Override
   public int viaFabricPlus$getShapeIndex(class_2680 blockState) {
      return this.viaFabricPlus$SHAPE_INDEX_CACHE.computeIfAbsent(blockState, statex -> {
         int index = 0;
         if ((Boolean)blockState.method_11654(class_2310.field_10905)) {
            index |= 1 << class_2350.field_11043.method_10161();
         }

         if ((Boolean)blockState.method_11654(class_2310.field_10907)) {
            index |= 1 << class_2350.field_11034.method_10161();
         }

         if ((Boolean)blockState.method_11654(class_2310.field_10904)) {
            index |= 1 << class_2350.field_11035.method_10161();
         }

         if ((Boolean)blockState.method_11654(class_2310.field_10903)) {
            index |= 1 << class_2350.field_11039.method_10161();
         }

         return index;
      });
   }
}
