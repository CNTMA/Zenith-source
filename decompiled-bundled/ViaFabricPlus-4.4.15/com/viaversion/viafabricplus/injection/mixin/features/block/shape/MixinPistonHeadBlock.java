package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2318;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2671;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970.class_2251;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2671.class)
public abstract class MixinPistonHeadBlock extends class_2318 {
   @Unique
   private static final class_265 viaFabricPlus$east_head_shape = class_2248.method_9541(12.0, 0.0, 0.0, 16.0, 16.0, 16.0);
   @Unique
   private static final class_265 viaFabricPlus$west_head_shape = class_2248.method_9541(0.0, 0.0, 0.0, 4.0, 16.0, 16.0);
   @Unique
   private static final class_265 viaFabricPlus$south_head_shape = class_2248.method_9541(0.0, 0.0, 12.0, 16.0, 16.0, 16.0);
   @Unique
   private static final class_265 viaFabricPlus$north_head_shape = class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 16.0, 4.0);
   @Unique
   private static final class_265 viaFabricPlus$up_head_shape = class_2248.method_9541(0.0, 12.0, 0.0, 16.0, 16.0, 16.0);
   @Unique
   private static final class_265 viaFabricPlus$down_head_shape = class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 4.0, 16.0);
   @Unique
   private static final class_265 viaFabricPlus$up_arm_shape_r1_8_x = class_2248.method_9541(6.0, 0.0, 6.0, 10.0, 12.0, 10.0);
   @Unique
   private static final class_265 viaFabricPlus$down_arm_shape_r1_8_x = class_2248.method_9541(6.0, 4.0, 6.0, 10.0, 16.0, 10.0);
   @Unique
   private static final class_265 viaFabricPlus$south_arm_shape_r1_8_x = class_2248.method_9541(4.0, 6.0, 0.0, 12.0, 10.0, 12.0);
   @Unique
   private static final class_265 viaFabricPlus$north_arm_shape_r1_8_x = class_2248.method_9541(4.0, 6.0, 4.0, 12.0, 10.0, 16.0);
   @Unique
   private static final class_265 viaFabricPlus$east_arm_shape_r1_8_x = class_2248.method_9541(0.0, 6.0, 4.0, 12.0, 10.0, 12.0);
   @Unique
   private static final class_265 viaFabricPlus$west_arm_shape_r1_8_x = class_2248.method_9541(6.0, 4.0, 4.0, 10.0, 12.0, 16.0);
   @Unique
   private boolean viaFabricPlus$selfInflicted = false;

   protected MixinPistonHeadBlock(class_2251 settings) {
      super(settings);
   }

   @Inject(method = "method_9530", at = @At("HEAD"), cancellable = true)
   private void changeOutlineShape(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if (this.viaFabricPlus$selfInflicted) {
         this.viaFabricPlus$selfInflicted = false;
      } else {
         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
            cir.setReturnValue(switch ((class_2350)state.method_11654(class_2671.field_10927)) {
               case field_11033 -> viaFabricPlus$down_head_shape;
               case field_11036 -> viaFabricPlus$up_head_shape;
               case field_11043 -> viaFabricPlus$north_head_shape;
               case field_11035 -> viaFabricPlus$south_head_shape;
               case field_11039 -> viaFabricPlus$west_head_shape;
               case field_11034 -> viaFabricPlus$east_head_shape;
               default -> throw new MatchException(null, null);
            });
         }
      }
   }

   public class_265 method_9549(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         return switch ((class_2350)state.method_11654(class_2671.field_10927)) {
            case field_11033 -> class_259.method_1084(viaFabricPlus$down_head_shape, viaFabricPlus$down_arm_shape_r1_8_x);
            case field_11036 -> class_259.method_1084(viaFabricPlus$up_head_shape, viaFabricPlus$up_arm_shape_r1_8_x);
            case field_11043 -> class_259.method_1084(viaFabricPlus$north_head_shape, viaFabricPlus$north_arm_shape_r1_8_x);
            case field_11035 -> class_259.method_1084(viaFabricPlus$south_head_shape, viaFabricPlus$south_arm_shape_r1_8_x);
            case field_11039 -> class_259.method_1084(viaFabricPlus$west_head_shape, viaFabricPlus$west_arm_shape_r1_8_x);
            case field_11034 -> class_259.method_1084(viaFabricPlus$east_head_shape, viaFabricPlus$east_arm_shape_r1_8_x);
            default -> throw new MatchException(null, null);
         };
      } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         this.viaFabricPlus$selfInflicted = true;
         return this.method_9530(state, world, pos, context);
      } else {
         return super.method_9549(state, world, pos, context);
      }
   }
}
