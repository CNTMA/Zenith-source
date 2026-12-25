package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.injection.ViaFabricPlusMixinPlugin;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2199;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2346;
import net.minecraft.class_2350;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2754;
import net.minecraft.class_3726;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_4970.class_2251;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2199.class)
public abstract class MixinAnvilBlock extends class_2346 {
   @Unique
   private static final class_265 viaFabricPlus$x_axis_shape_r1_12_2 = class_2248.method_9541(0.0, 0.0, 2.0, 16.0, 16.0, 14.0);
   @Unique
   private static final class_265 viaFabricPlus$z_axis_shape_r1_12_2 = class_2248.method_9541(2.0, 0.0, 0.0, 14.0, 16.0, 16.0);
   @Shadow
   @Final
   public static class_2754<class_2350> field_9883;
   @Unique
   private boolean viaFabricPlus$requireOriginalShape;

   public MixinAnvilBlock(class_2251 settings) {
      super(settings);
   }

   @Inject(method = "method_9530", at = @At("HEAD"), cancellable = true)
   private void changeOutlineShape(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if (ViaFabricPlusMixinPlugin.MORE_CULLING_PRESENT && this.viaFabricPlus$requireOriginalShape) {
         this.viaFabricPlus$requireOriginalShape = false;
      } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(
            ((class_2350)state.method_11654(field_9883)).method_10166() == class_2351.field_11048
               ? viaFabricPlus$x_axis_shape_r1_12_2
               : viaFabricPlus$z_axis_shape_r1_12_2
         );
      }
   }

   protected class_265 method_9571(class_2680 state) {
      this.viaFabricPlus$requireOriginalShape = true;
      return super.method_9571(state);
   }
}
