package com.viaversion.viafabricplus.features.block.interaction;

import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2397;
import net.minecraft.class_2480;
import net.minecraft.class_2506;
import net.minecraft.class_2533;

public final class Block1_14 {
   public static boolean isExceptBlockForAttachWithPiston(class_2248 block) {
      return block instanceof class_2480
         || block instanceof class_2397
         || block instanceof class_2533
         || block instanceof class_2506
         || block == class_2246.field_10327
         || block == class_2246.field_10593
         || block == class_2246.field_10033
         || block == class_2246.field_10171
         || block == class_2246.field_10295
         || block == class_2246.field_10174
         || block == class_2246.field_10560
         || block == class_2246.field_10615
         || block == class_2246.field_10379;
   }
}
