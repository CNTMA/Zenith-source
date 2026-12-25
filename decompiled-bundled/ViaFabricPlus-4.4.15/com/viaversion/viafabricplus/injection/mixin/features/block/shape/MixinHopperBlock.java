package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.injection.ViaFabricPlusMixinPlugin;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2237;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2377;
import net.minecraft.class_247;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970.class_2251;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2377.class)
public abstract class MixinHopperBlock extends class_2237 {
   @Unique
   private static final class_265 viaFabricPlus$inside_shape_r1_12_2 = class_2248.method_9541(2.0, 10.0, 2.0, 14.0, 16.0, 14.0);
   @Unique
   private static final class_265 viaFabricPlus$hopper_shape_r1_12_2 = class_259.method_1072(
      class_259.method_1077(), viaFabricPlus$inside_shape_r1_12_2, class_247.field_16886
   );
   @Unique
   private boolean viaFabricPlus$requireOriginalShape;

   public MixinHopperBlock(class_2251 settings) {
      super(settings);
   }

   @Inject(method = "method_9530", at = @At("HEAD"), cancellable = true)
   private void changeOutlineShape(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if (ViaFabricPlusMixinPlugin.MORE_CULLING_PRESENT && this.viaFabricPlus$requireOriginalShape) {
         this.viaFabricPlus$requireOriginalShape = false;
      } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(viaFabricPlus$hopper_shape_r1_12_2);
      }
   }

   @Inject(method = "method_9584", at = @At("HEAD"), cancellable = true)
   private void changeRaycastShape(class_2680 state, class_1922 world, class_2338 pos, CallbackInfoReturnable<class_265> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(viaFabricPlus$inside_shape_r1_12_2);
      }
   }

   public class_265 method_9571(class_2680 state) {
      this.viaFabricPlus$requireOriginalShape = true;
      return super.method_9571(state);
   }
}
