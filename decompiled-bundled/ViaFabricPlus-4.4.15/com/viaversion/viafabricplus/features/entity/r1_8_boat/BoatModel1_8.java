package com.viaversion.viafabricplus.features.entity.r1_8_boat;

import net.minecraft.class_10004;
import net.minecraft.class_2960;
import net.minecraft.class_5601;
import net.minecraft.class_5603;
import net.minecraft.class_5606;
import net.minecraft.class_5607;
import net.minecraft.class_5609;
import net.minecraft.class_5610;
import net.minecraft.class_583;
import net.minecraft.class_630;

public final class BoatModel1_8 extends class_583<class_10004> {
   public static final class_5601 MODEL_LAYER = new class_5601(class_2960.method_60655("viafabricplus", "boat1_8"), "main");

   public BoatModel1_8(class_630 root) {
      super(root);
   }

   public static class_5607 getTexturedModelData() {
      class_5609 modelData = new class_5609();
      class_5610 root = modelData.method_32111();
      float width = 24.0F;
      float wallHeight = 6.0F;
      float baseWidth = 20.0F;
      float pivotY = 4.0F;
      root.method_32117(
         "bottom",
         class_5606.method_32108().method_32101(0, 8).method_32097(-12.0F, -8.0F, -3.0F, 24.0F, 16.0F, 4.0F),
         class_5603.method_32091(0.0F, 4.0F, 0.0F, (float) (Math.PI / 2), 0.0F, 0.0F)
      );
      root.method_32117(
         "back",
         class_5606.method_32108().method_32101(0, 0).method_32097(-10.0F, -7.0F, -1.0F, 20.0F, 6.0F, 2.0F),
         class_5603.method_32091(-11.0F, 4.0F, 0.0F, 0.0F, (float) (Math.PI * 3.0 / 2.0), 0.0F)
      );
      root.method_32117(
         "front",
         class_5606.method_32108().method_32101(0, 0).method_32097(-10.0F, -7.0F, -1.0F, 20.0F, 6.0F, 2.0F),
         class_5603.method_32091(11.0F, 4.0F, 0.0F, 0.0F, (float) (Math.PI / 2), 0.0F)
      );
      root.method_32117(
         "right",
         class_5606.method_32108().method_32101(0, 0).method_32097(-10.0F, -7.0F, -1.0F, 20.0F, 6.0F, 2.0F),
         class_5603.method_32091(0.0F, 4.0F, -9.0F, 0.0F, (float) Math.PI, 0.0F)
      );
      root.method_32117(
         "left", class_5606.method_32108().method_32101(0, 0).method_32097(-10.0F, -7.0F, -1.0F, 20.0F, 6.0F, 2.0F), class_5603.method_32090(0.0F, 4.0F, 9.0F)
      );
      return class_5607.method_32110(modelData, 64, 32);
   }

   public void setupAnim(class_10004 state) {
   }
}
