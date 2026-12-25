package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.features.block.interaction.Block1_14;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.function.Function;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2544;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4778;
import net.minecraft.class_4970.class_2251;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2544.class)
public abstract class MixinWallBlock extends class_2248 {
   @Unique
   private final Object2IntMap<class_2680> viaFabricPlus$shapeIndexCache_r1_12_2 = new Object2IntOpenHashMap();
   @Shadow
   @Final
   private Function<class_2680, class_265> field_55820;
   @Unique
   private class_265[] viaFabricPlus$collision_shape_r1_12_2;
   @Unique
   private class_265[] viaFabricPlus$outline_shape_r1_12_2;

   public MixinWallBlock(class_2251 settings) {
      super(settings);
   }

   @Unique
   private static class_2680 viaFabricPlus$oldWallPlacementLogic(class_2680 state) {
      boolean addUp = false;
      if (state.method_11654(class_2544.field_55816) == class_4778.field_22180) {
         state = (class_2680)state.method_11657(class_2544.field_55816, class_4778.field_22179);
         addUp = true;
      }

      if (state.method_11654(class_2544.field_55815) == class_4778.field_22180) {
         state = (class_2680)state.method_11657(class_2544.field_55815, class_4778.field_22179);
         addUp = true;
      }

      if (state.method_11654(class_2544.field_55817) == class_4778.field_22180) {
         state = (class_2680)state.method_11657(class_2544.field_55817, class_4778.field_22179);
         addUp = true;
      }

      if (state.method_11654(class_2544.field_55818) == class_4778.field_22180) {
         state = (class_2680)state.method_11657(class_2544.field_55818, class_4778.field_22179);
         addUp = true;
      }

      if (addUp) {
         state = (class_2680)state.method_11657(class_2544.field_11717, true);
      }

      return state;
   }

   @Unique
   private static int viaFabricPlus$getDirectionMask(class_2350 dir) {
      return 1 << dir.method_10161();
   }

   @Inject(method = "<init>", at = @At("RETURN"))
   private void initShapes1_12_2(class_2251 settings, CallbackInfo ci) {
      this.viaFabricPlus$collision_shape_r1_12_2 = this.viaFabricPlus$createShapes1_12_2(24.0F, 24.0F);
      this.viaFabricPlus$outline_shape_r1_12_2 = this.viaFabricPlus$createShapes1_12_2(16.0F, 14.0F);
   }

   @Inject(method = "method_9605", at = @At("RETURN"), cancellable = true)
   private void modifyPlacementState(CallbackInfoReturnable<class_2680> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2)) {
         cir.setReturnValue(viaFabricPlus$oldWallPlacementLogic((class_2680)cir.getReturnValue()));
      }
   }

   @Inject(
      method = "method_9559(Lnet/minecraft/class_2680;Lnet/minecraft/class_4538;Lnet/minecraft/class_10225;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_5819;)Lnet/minecraft/class_2680;",
      at = @At("RETURN"),
      cancellable = true
   )
   private void modifyBlockState(CallbackInfoReturnable<class_2680> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2)) {
         cir.setReturnValue(viaFabricPlus$oldWallPlacementLogic((class_2680)cir.getReturnValue()));
      }
   }

   @Inject(method = "method_16704", at = @At("RETURN"), cancellable = true)
   private void shouldConnectTo1_14(class_2680 state, boolean neighborIsFullSquare, class_2350 dir, CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14) && !Block1_14.isExceptBlockForAttachWithPiston(state.method_26204())) {
         cir.setReturnValue(false);
      }
   }

   @Inject(method = "method_9549", at = @At("HEAD"), cancellable = true)
   private void changeCollisionShape(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if ((Boolean)state.method_11654(class_2544.field_11717) && ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(this.viaFabricPlus$collision_shape_r1_12_2[this.viaFabricPlus$getShapeIndex(state)]);
      }
   }

   @Inject(method = "method_9530", at = @At("HEAD"), cancellable = true)
   private void changeOutlineShape(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if ((Boolean)state.method_11654(class_2544.field_11717) && ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(this.viaFabricPlus$outline_shape_r1_12_2[this.viaFabricPlus$getShapeIndex(state)]);
      }
   }

   public class_265 method_9571(class_2680 state) {
      return state.method_11654(class_2544.field_11717) && ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)
         ? this.field_55820.apply(state)
         : super.method_9571(state);
   }

   @Unique
   private class_265[] viaFabricPlus$createShapes1_12_2(float height1, float height2) {
      float f = 4.0F;
      float g = 12.0F;
      float h = 5.0F;
      float i = 11.0F;
      class_265 baseShape = class_2248.method_9541(4.0, 0.0, 4.0, 12.0, height1, 12.0);
      class_265 northShape = class_2248.method_9541(5.0, 0.0, 0.0, 11.0, height2, 11.0);
      class_265 southShape = class_2248.method_9541(5.0, 0.0, 5.0, 11.0, height2, 16.0);
      class_265 westShape = class_2248.method_9541(0.0, 0.0, 5.0, 11.0, height2, 11.0);
      class_265 eastShape = class_2248.method_9541(5.0, 0.0, 5.0, 16.0, height2, 11.0);
      class_265[] voxelShapes = new class_265[]{
         class_259.method_1073(),
         class_2248.method_9541(4.0, 0.0, 5.0, 12.0, height1, 16.0),
         class_2248.method_9541(0.0, 0.0, 4.0, 11.0, height1, 12.0),
         class_2248.method_9541(0.0, 0.0, 4.0, 12.0, height1, 16.0),
         class_2248.method_9541(4.0, 0.0, 0.0, 12.0, height1, 11.0),
         class_259.method_1084(southShape, northShape),
         class_2248.method_9541(0.0, 0.0, 0.0, 12.0, height1, 12.0),
         class_2248.method_9541(0.0, 0.0, 0.0, 12.0, height1, 16.0),
         class_2248.method_9541(5.0, 0.0, 4.0, 16.0, height1, 12.0),
         class_2248.method_9541(4.0, 0.0, 4.0, 16.0, height1, 16.0),
         class_259.method_1084(westShape, eastShape),
         class_2248.method_9541(0.0, 0.0, 4.0, 16.0, height1, 16.0),
         class_2248.method_9541(4.0, 0.0, 0.0, 16.0, height1, 12.0),
         class_2248.method_9541(4.0, 0.0, 0.0, 16.0, height1, 16.0),
         class_2248.method_9541(0.0, 0.0, 0.0, 16.0, height1, 12.0),
         class_2248.method_9541(0.0, 0.0, 0.0, 16.0, height1, 16.0)
      };

      for (int j = 0; j < 16; j++) {
         voxelShapes[j] = class_259.method_1084(baseShape, voxelShapes[j]);
      }

      return voxelShapes;
   }

   @Unique
   private int viaFabricPlus$getShapeIndex(class_2680 state) {
      return this.viaFabricPlus$shapeIndexCache_r1_12_2.computeIntIfAbsent(state, statex -> {
         int i = 0;
         if (!class_4778.field_22178.equals(statex.method_11654(class_2544.field_55816))) {
            i |= viaFabricPlus$getDirectionMask(class_2350.field_11043);
         }

         if (!class_4778.field_22178.equals(statex.method_11654(class_2544.field_55815))) {
            i |= viaFabricPlus$getDirectionMask(class_2350.field_11034);
         }

         if (!class_4778.field_22178.equals(statex.method_11654(class_2544.field_55817))) {
            i |= viaFabricPlus$getDirectionMask(class_2350.field_11035);
         }

         if (!class_4778.field_22178.equals(statex.method_11654(class_2544.field_55818))) {
            i |= viaFabricPlus$getDirectionMask(class_2350.field_11039);
         }

         return i;
      });
   }
}
