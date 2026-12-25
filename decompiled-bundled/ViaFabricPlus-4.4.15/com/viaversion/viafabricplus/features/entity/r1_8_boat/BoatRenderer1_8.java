package com.viaversion.viafabricplus.features.entity.r1_8_boat;

import net.minecraft.class_10004;
import net.minecraft.class_10262;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_583;
import net.minecraft.class_7833;
import net.minecraft.class_5617.class_5618;

public final class BoatRenderer1_8 extends class_10262 {
   private static final class_2960 TEXTURE = class_2960.method_60655("viafabricplus", "textures/boat1_8.png");
   private final BoatModel1_8 model;

   public BoatRenderer1_8(class_5618 ctx) {
      super(ctx);
      this.field_4673 = 0.5F;
      this.model = new BoatModel1_8(ctx.method_32167(BoatModel1_8.MODEL_LAYER));
   }

   protected class_583<class_10004> method_64517() {
      return this.model;
   }

   protected class_1921 method_64520() {
      return this.model.method_23500(TEXTURE);
   }

   public void method_64519(class_10004 state, class_4587 matrices, class_11659 orderedRenderCommandQueue, class_12075 cameraRenderState) {
      matrices.method_22903();
      matrices.method_22904(0.0, 0.25, 0.0);
      matrices.method_22907(class_7833.field_40716.rotationDegrees(180.0F - state.field_53274));
      if (state.field_53276 > 0.0F) {
         matrices.method_22907(
            class_7833.field_40714
               .rotationDegrees(class_3532.method_15374(state.field_53276) * state.field_53276 * state.field_53277 / 10.0F * state.field_53275)
         );
      }

      matrices.method_22905(-1.0F, -1.0F, 1.0F);
      this.model.setupAnim(state);
      orderedRenderCommandQueue.method_73489(
         this.method_64517(), state, matrices, this.method_64520(), state.field_61820, class_4608.field_21444, state.field_61821, null
      );
      matrices.method_22909();
   }
}
