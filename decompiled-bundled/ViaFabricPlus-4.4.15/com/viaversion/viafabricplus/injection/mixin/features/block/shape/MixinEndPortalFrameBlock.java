package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2333;
import net.minecraft.class_2338;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2746;
import net.minecraft.class_3726;
import net.minecraft.class_4970.class_2251;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2333.class)
public abstract class MixinEndPortalFrameBlock extends class_2248 {
   @Shadow
   @Final
   private static class_265 field_10956;
   @Shadow
   @Final
   public static class_2746 field_10958;
   @Unique
   private static final class_265 viaFabricPlus$eye_shape_r1_12_2 = class_2248.method_9541(5.0, 13.0, 5.0, 11.0, 16.0, 11.0);
   @Unique
   private static final class_265 viaFabricPlus$frame_with_eye_shape_r1_12_2 = class_259.method_1084(field_10956, viaFabricPlus$eye_shape_r1_12_2);
   @Unique
   private static final class_265 viaFabricPlus$shape_frame_bedrock = class_259.method_1081(0.0, 0.0, 0.0, 1.0, 0.8125, 1.0);

   public MixinEndPortalFrameBlock(class_2251 settings) {
      super(settings);
   }

   @Inject(method = "method_9530", at = @At("HEAD"), cancellable = true)
   private void changeOutlineShape(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(field_10956);
      } else if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         cir.setReturnValue(viaFabricPlus$shape_frame_bedrock);
      }
   }

   public class_265 method_9549(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         return state.method_11654(field_10958) ? viaFabricPlus$frame_with_eye_shape_r1_12_2 : field_10956;
      } else {
         return super.method_9549(state, world, pos, context);
      }
   }

   public class_265 method_9571(class_2680 state) {
      return ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) ? field_10956 : super.method_9571(state);
   }
}
