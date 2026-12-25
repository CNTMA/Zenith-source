package com.viaversion.viafabricplus.features.block.shape;

import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.class_10594;
import net.minecraft.class_2199;
import net.minecraft.class_2244;
import net.minecraft.class_2248;
import net.minecraft.class_2260;
import net.minecraft.class_2281;
import net.minecraft.class_2302;
import net.minecraft.class_2333;
import net.minecraft.class_2334;
import net.minecraft.class_2336;
import net.minecraft.class_2344;
import net.minecraft.class_2349;
import net.minecraft.class_2354;
import net.minecraft.class_2377;
import net.minecraft.class_2389;
import net.minecraft.class_2397;
import net.minecraft.class_2399;
import net.minecraft.class_2488;
import net.minecraft.class_2544;
import net.minecraft.class_2553;
import net.minecraft.class_2577;
import net.minecraft.class_2665;
import net.minecraft.class_2671;
import net.minecraft.class_2680;
import net.minecraft.class_5546;
import net.minecraft.class_7923;

public final class CollisionShapes {
   public static void reloadBlockShapes() {
      for (class_2248 block : class_7923.field_41175) {
         if (block instanceof class_2199
            || block instanceof class_2244
            || block instanceof class_2260
            || block instanceof class_2577
            || block instanceof class_5546
            || block instanceof class_2281
            || block instanceof class_2336
            || block instanceof class_2334
            || block instanceof class_2333
            || block instanceof class_2344
            || block instanceof class_2354
            || block instanceof class_2349
            || block instanceof class_2377
            || block instanceof class_2399
            || block instanceof class_2397
            || block instanceof class_2553
            || block instanceof class_2389
            || block instanceof class_2665
            || block instanceof class_2671
            || block instanceof class_2488
            || block instanceof class_2544
            || block instanceof class_2302
            || block instanceof class_10594) {
            UnmodifiableIterator var2 = block.method_9595().method_11662().iterator();

            while (var2.hasNext()) {
               class_2680 state = (class_2680)var2.next();
               state.method_26200();
            }
         }
      }
   }
}
