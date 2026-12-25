package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2320;
import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2754;
import net.minecraft.class_2756;
import net.minecraft.class_2758;
import net.minecraft.class_3726;
import net.minecraft.class_8237;
import net.minecraft.class_4970.class_2251;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_8237.class)
public abstract class MixinPitcherCropBlock extends class_2320 {
   @Shadow
   @Final
   public static class_2758 field_43239;
   @Shadow
   @Final
   public static class_2754<class_2756> field_55784;
   @Shadow
   @Final
   private static class_265 field_43246;
   @Shadow
   @Final
   private static class_265 field_43247;
   @Unique
   private static final class_265 viaFabricPlus$grown_upper_outline_shape_r1_21_4 = class_2248.method_9541(3.0, 0.0, 3.0, 13.0, 15.0, 13.0);
   @Unique
   private static final class_265 viaFabricPlus$grown_lower_outline_shape_r1_21_4 = class_2248.method_9541(3.0, -1.0, 3.0, 13.0, 16.0, 13.0);
   @Unique
   private static final class_265[] viaFabricPlus$upper_outline_shapes_r1_21_4 = new class_265[]{
      class_2248.method_9541(3.0, 0.0, 3.0, 13.0, 11.0, 13.0), viaFabricPlus$grown_upper_outline_shape_r1_21_4
   };
   @Unique
   private static final class_265[] viaFabricPlus$lower_outline_shapes_r1_21_4 = new class_265[]{
      field_43246,
      class_2248.method_9541(3.0, -1.0, 3.0, 13.0, 14.0, 13.0),
      viaFabricPlus$grown_lower_outline_shape_r1_21_4,
      viaFabricPlus$grown_lower_outline_shape_r1_21_4,
      viaFabricPlus$grown_lower_outline_shape_r1_21_4
   };

   public MixinPitcherCropBlock(class_2251 settings) {
      super(settings);
   }

   @Inject(method = "method_9530", at = @At("HEAD"), cancellable = true)
   private void changeOutlineShape(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
         int age = (Integer)state.method_11654(field_43239);
         if (state.method_11654(field_55784) == class_2756.field_12609) {
            cir.setReturnValue(
               viaFabricPlus$upper_outline_shapes_r1_21_4[Math.min(Math.abs(4 - (age + 1)), viaFabricPlus$upper_outline_shapes_r1_21_4.length - 1)]
            );
         } else {
            cir.setReturnValue(viaFabricPlus$lower_outline_shapes_r1_21_4[age]);
         }
      }
   }

   @Inject(method = "method_9549", at = @At("HEAD"), cancellable = true)
   private void changeBlockStatePropertyPriority(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
         if ((Integer)state.method_11654(field_43239) == 0) {
            cir.setReturnValue(field_43246);
         } else {
            cir.setReturnValue(state.method_11654(field_55784) == class_2756.field_12607 ? field_43247 : super.method_9549(state, world, pos, context));
         }
      }
   }
}
