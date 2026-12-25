package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.injection.ViaFabricPlusMixinPlugin;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2275;
import net.minecraft.class_2338;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970.class_2251;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2275.class)
public abstract class MixinAbstractCauldronBlock extends class_2248 {
   @Unique
   private static final class_265 viaFabricPlus$collision_shape_r1_12_2_bedrock = class_259.method_17786(
      class_259.method_1081(0.0, 0.0, 0.0, 1.0, 0.3125, 1.0),
      new class_265[]{
         class_259.method_1081(0.0, 0.0, 0.0, 0.125, 1.0, 1.0),
         class_259.method_1081(0.0, 0.0, 0.0, 1.0, 1.0, 0.125),
         class_259.method_1081(0.875, 0.0, 0.0, 1.0, 1.0, 1.0),
         class_259.method_1081(0.0, 0.0, 0.875, 1.0, 1.0, 1.0)
      }
   );
   @Unique
   private boolean viaFabricPlus$requireOriginalShape;

   public MixinAbstractCauldronBlock(class_2251 properties) {
      super(properties);
   }

   @Inject(method = "method_9530", at = @At("HEAD"), cancellable = true)
   private void changeOutlineShape(
      class_2680 blockState, class_1922 blockGetter, class_2338 blockPos, class_3726 collisionContext, CallbackInfoReturnable<class_265> cir
   ) {
      if (ViaFabricPlusMixinPlugin.MORE_CULLING_PRESENT && this.viaFabricPlus$requireOriginalShape) {
         this.viaFabricPlus$requireOriginalShape = false;
      } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(class_259.method_1077());
      } else if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         cir.setReturnValue(viaFabricPlus$collision_shape_r1_12_2_bedrock);
      }
   }

   protected class_265 method_9549(class_2680 blockState, class_1922 blockGetter, class_2338 blockPos, class_3726 collisionContext) {
      return !ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)
            && !ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)
         ? super.method_9549(blockState, blockGetter, blockPos, collisionContext)
         : viaFabricPlus$collision_shape_r1_12_2_bedrock;
   }

   public class_265 method_9571(class_2680 state) {
      this.viaFabricPlus$requireOriginalShape = true;
      return super.method_9571(state);
   }
}
