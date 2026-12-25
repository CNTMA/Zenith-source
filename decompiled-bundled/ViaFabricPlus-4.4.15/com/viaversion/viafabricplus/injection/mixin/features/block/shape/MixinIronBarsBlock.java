package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.injection.access.block.shape.ICrossCollisionBlock;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2310;
import net.minecraft.class_2338;
import net.minecraft.class_2389;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970.class_2251;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2389.class)
public abstract class MixinIronBarsBlock extends class_2310 implements ICrossCollisionBlock {
   @Unique
   private class_265[] viaFabricPlus$shape_r1_12_2;
   @Unique
   private class_265[] viaFabricPlus$shape_r1_8;

   protected MixinIronBarsBlock(float radius1, float radius2, float boundingHeight1, float boundingHeight2, float collisionHeight, class_2251 settings) {
      super(radius1, radius2, boundingHeight1, boundingHeight2, collisionHeight, settings);
   }

   @Inject(method = "method_26159", at = @At("HEAD"), cancellable = true)
   private void useCollisionVisualShape(
      class_2680 blockState, class_1922 blockGetter, class_2338 blockPos, class_3726 collisionContext, CallbackInfoReturnable<class_265> cir
   ) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2)) {
         cir.setReturnValue(this.method_9549(blockState, blockGetter, blockPos, collisionContext));
      }
   }

   @Inject(method = "<init>", at = @At("RETURN"))
   private void initShapes1_8(class_2251 settings, CallbackInfo ci) {
      float f = 7.0F;
      float g = 9.0F;
      float h = 7.0F;
      float i = 9.0F;
      class_265 baseShape = class_2248.method_9541(7.0, 0.0, 7.0, 9.0, 16.0, 9.0);
      this.viaFabricPlus$shape_r1_12_2 = new class_265[]{
         baseShape,
         class_2248.method_9541(7.0, 0.0, 7.0, 9.0, 16.0, 16.0),
         class_2248.method_9541(0.0, 0.0, 7.0, 9.0, 16.0, 9.0),
         class_2248.method_9541(0.0, 0.0, 7.0, 9.0, 16.0, 16.0),
         class_2248.method_9541(7.0, 0.0, 0.0, 9.0, 16.0, 9.0),
         class_2248.method_9541(7.0, 0.0, 0.0, 9.0, 16.0, 16.0),
         class_2248.method_9541(0.0, 0.0, 0.0, 9.0, 16.0, 9.0),
         class_2248.method_9541(0.0, 0.0, 0.0, 9.0, 16.0, 16.0),
         class_2248.method_9541(7.0, 0.0, 7.0, 16.0, 16.0, 9.0),
         class_2248.method_9541(7.0, 0.0, 7.0, 16.0, 16.0, 16.0),
         class_2248.method_9541(0.0, 0.0, 7.0, 16.0, 16.0, 9.0),
         class_2248.method_9541(0.0, 0.0, 7.0, 16.0, 16.0, 16.0),
         class_2248.method_9541(7.0, 0.0, 0.0, 16.0, 16.0, 9.0),
         class_2248.method_9541(7.0, 0.0, 0.0, 16.0, 16.0, 16.0),
         class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 16.0, 9.0),
         class_259.method_1077()
      };
      class_265 northShape = class_2248.method_9541(7.0, 0.0, 0.0, 9.0, 16.0, 8.0);
      class_265 southShape = class_2248.method_9541(7.0, 0.0, 8.0, 9.0, 16.0, 16.0);
      class_265 westShape = class_2248.method_9541(0.0, 0.0, 7.0, 8.0, 16.0, 9.0);
      class_265 eastShape = class_2248.method_9541(8.0, 0.0, 7.0, 16.0, 16.0, 9.0);
      class_265 northEastCornerShape = class_259.method_1084(northShape, eastShape);
      class_265 southWestCornerShape = class_259.method_1084(southShape, westShape);
      this.viaFabricPlus$shape_r1_8 = new class_265[]{
         baseShape,
         southShape,
         westShape,
         southWestCornerShape,
         northShape,
         class_259.method_1084(southShape, northShape),
         class_259.method_1084(westShape, northShape),
         class_259.method_1084(southWestCornerShape, northShape),
         eastShape,
         class_259.method_1084(southShape, eastShape),
         class_259.method_1084(westShape, eastShape),
         class_259.method_1084(southWestCornerShape, eastShape),
         northEastCornerShape,
         class_259.method_1084(southShape, northEastCornerShape),
         class_259.method_1084(westShape, northEastCornerShape),
         class_259.method_1084(southWestCornerShape, northEastCornerShape)
      };
   }

   public class_265 method_9530(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return DebugSettings.INSTANCE.legacyPaneOutlines.isEnabled()
         ? this.viaFabricPlus$shape_r1_12_2[this.viaFabricPlus$getShapeIndex(state)]
         : super.method_9530(state, world, pos, context);
   }

   public class_265 method_9549(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)
         ? this.viaFabricPlus$shape_r1_8[this.viaFabricPlus$getShapeIndex(state)]
         : super.method_9549(state, world, pos, context);
   }
}
