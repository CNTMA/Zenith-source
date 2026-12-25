package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.features.block.interaction.Block1_14;
import com.viaversion.viafabricplus.injection.access.block.shape.ICrossCollisionBlock;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2310;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2354;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970.class_2251;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2354.class)
public abstract class MixinFenceBlock extends class_2310 implements ICrossCollisionBlock {
   @Unique
   private final class_265[] viaFabricPlus$outline_shape_r1_12_2 = new class_265[]{
      class_259.method_1081(0.375, 0.0, 0.375, 0.625, 1.0, 0.625),
      class_259.method_1081(0.375, 0.0, 0.375, 0.625, 1.0, 1.0),
      class_259.method_1081(0.0, 0.0, 0.375, 0.625, 1.0, 0.625),
      class_259.method_1081(0.0, 0.0, 0.375, 0.625, 1.0, 1.0),
      class_259.method_1081(0.375, 0.0, 0.0, 0.625, 1.0, 0.625),
      class_259.method_1081(0.375, 0.0, 0.0, 0.625, 1.0, 1.0),
      class_259.method_1081(0.0, 0.0, 0.0, 0.625, 1.0, 0.625),
      class_259.method_1081(0.0, 0.0, 0.0, 0.625, 1.0, 1.0),
      class_259.method_1081(0.375, 0.0, 0.375, 1.0, 1.0, 0.625),
      class_259.method_1081(0.375, 0.0, 0.375, 1.0, 1.0, 1.0),
      class_259.method_1081(0.0, 0.0, 0.375, 1.0, 1.0, 0.625),
      class_259.method_1081(0.0, 0.0, 0.375, 1.0, 1.0, 1.0),
      class_259.method_1081(0.375, 0.0, 0.0, 1.0, 1.0, 0.625),
      class_259.method_1081(0.375, 0.0, 0.0, 1.0, 1.0, 1.0),
      class_259.method_1081(0.0, 0.0, 0.0, 1.0, 1.0, 0.625),
      class_259.method_1081(0.0, 0.0, 0.0, 1.0, 1.0, 1.0)
   };
   @Unique
   private final class_265 viaFabricPlus$shape_b1_8_1 = class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 24.0, 16.0);
   @Unique
   private class_265[] viaFabricPlus$collision_shape_r1_4_7;
   @Unique
   private class_265[] viaFabricPlus$outline_shape_r1_4_7;

   protected MixinFenceBlock(float radius1, float radius2, float boundingHeight1, float boundingHeight2, float collisionHeight, class_2251 settings) {
      super(radius1, radius2, boundingHeight1, boundingHeight2, collisionHeight, settings);
   }

   @Inject(method = "<init>", at = @At("RETURN"))
   private void init1_4_7Shapes(class_2251 settings, CallbackInfo ci) {
      this.viaFabricPlus$collision_shape_r1_4_7 = this.viaFabricPlus$createShapes1_4_7(24.0F);
      this.viaFabricPlus$outline_shape_r1_4_7 = this.viaFabricPlus$createShapes1_4_7(16.0F);
   }

   @Inject(method = "method_10184", at = @At("RETURN"), cancellable = true)
   private void canConnect1_14(class_2680 state, boolean neighborIsFullSquare, class_2350 dir, CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14) && !Block1_14.isExceptBlockForAttachWithPiston(state.method_26204())) {
         cir.setReturnValue(false);
      }
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.b1_8tob1_8_1)) {
         return class_259.method_1077();
      } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_4_6tor1_4_7)) {
         return this.viaFabricPlus$outline_shape_r1_4_7[this.viaFabricPlus$getShapeIndex(state)];
      } else {
         return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)
            ? this.viaFabricPlus$outline_shape_r1_12_2[this.viaFabricPlus$getShapeIndex(state)]
            : super.method_9530(state, world, pos, context);
      }
   }

   public class_265 method_9549(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.b1_8tob1_8_1)) {
         return this.viaFabricPlus$shape_b1_8_1;
      } else {
         return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_4_6tor1_4_7)
            ? this.viaFabricPlus$collision_shape_r1_4_7[this.viaFabricPlus$getShapeIndex(state)]
            : super.method_9549(state, world, pos, context);
      }
   }

   @Unique
   private class_265[] viaFabricPlus$createShapes1_4_7(float height) {
      float f = 6.0F;
      float g = 10.0F;
      float h = 6.0F;
      float i = 10.0F;
      class_265 baseShape = class_2248.method_9541(6.0, 0.0, 6.0, 10.0, height, 10.0);
      class_265 northShape = class_2248.method_9541(6.0, 0.0, 0.0, 10.0, height, 10.0);
      class_265 southShape = class_2248.method_9541(6.0, 0.0, 6.0, 10.0, height, 16.0);
      class_265 westShape = class_2248.method_9541(0.0, 0.0, 6.0, 10.0, height, 10.0);
      class_265 eastShape = class_2248.method_9541(6.0, 0.0, 6.0, 16.0, height, 10.0);
      class_265[] voxelShapes = new class_265[]{
         class_259.method_1073(),
         class_2248.method_9541(6.0, 0.0, 6.0, 10.0, height, 16.0),
         class_2248.method_9541(0.0, 0.0, 6.0, 10.0, height, 10.0),
         class_2248.method_9541(0.0, 0.0, 6.0, 10.0, height, 16.0),
         class_2248.method_9541(6.0, 0.0, 0.0, 10.0, height, 10.0),
         class_259.method_1084(southShape, northShape),
         class_2248.method_9541(0.0, 0.0, 0.0, 10.0, height, 10.0),
         class_2248.method_9541(0.0, 0.0, 1.0, 10.0, height, 16.0),
         class_2248.method_9541(6.0, 0.0, 6.0, 16.0, height, 10.0),
         class_2248.method_9541(6.0, 0.0, 6.0, 16.0, height, 16.0),
         class_259.method_1084(westShape, eastShape),
         class_2248.method_9541(1.0, 0.0, 6.0, 16.0, height, 16.0),
         class_2248.method_9541(6.0, 0.0, 0.0, 16.0, height, 10.0),
         class_2248.method_9541(6.0, 0.0, 0.0, 16.0, height, 15.0),
         class_2248.method_9541(1.0, 0.0, 0.0, 16.0, height, 10.0),
         class_2248.method_9541(0.0, 0.0, 0.0, 16.0, height, 16.0)
      };

      for (int j = 0; j < 16; j++) {
         voxelShapes[j] = class_259.method_1084(baseShape, voxelShapes[j]);
      }

      return voxelShapes;
   }
}
