package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2488;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2758;
import net.minecraft.class_3726;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2488.class)
public abstract class MixinSnowLayerBlock {
   @Unique
   private static final class_265[] viaFabricPlus$layers_to_shape_r1_12_2 = new class_265[]{
      class_2248.method_9541(0.0, -1.0E-5, 0.0, 16.0, 0.0, 16.0),
      class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 2.0, 16.0),
      class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 4.0, 16.0),
      class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 6.0, 16.0),
      class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 8.0, 16.0),
      class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 10.0, 16.0),
      class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 12.0, 16.0),
      class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 14.0, 16.0),
      class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 16.0, 16.0)
   };
   @Shadow
   @Final
   public static class_2758 field_11518;

   @Inject(method = "method_9549", at = @At("HEAD"), cancellable = true)
   private void changeCollisionShape(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         cir.setReturnValue(viaFabricPlus$layers_to_shape_r1_12_2[state.method_11654(field_11518) - 1]);
      }
   }
}
