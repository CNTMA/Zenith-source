package com.viaversion.viafabricplus.injection.mixin.features.block.interaction;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1750;
import net.minecraft.class_2310;
import net.minecraft.class_2389;
import net.minecraft.class_2680;
import net.minecraft.class_4970.class_2251;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2389.class)
public abstract class MixinIronBarsBlock extends class_2310 {
   protected MixinIronBarsBlock(float radius1, float radius2, float boundingHeight1, float boundingHeight2, float collisionHeight, class_2251 settings) {
      super(radius1, radius2, boundingHeight1, boundingHeight2, collisionHeight, settings);
   }

   @WrapOperation(method = "method_9605", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_2389;method_10281(Lnet/minecraft/class_2680;Z)Z"))
   private boolean countConnections(
      class_2389 instance, class_2680 state, boolean sideSolidFullSquare, Operation<Boolean> original, @Share("count") LocalIntRef countRef
   ) {
      boolean connectsTo = (Boolean)original.call(new Object[]{instance, state, sideSolidFullSquare});
      if (connectsTo) {
         countRef.set(countRef.get() + 1);
      }

      return connectsTo;
   }

   @Inject(method = "method_9605", at = @At("RETURN"), cancellable = true)
   private void changePlacementState(class_1750 ctx, CallbackInfoReturnable<class_2680> cir, @Share("count") LocalIntRef countRef) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) && countRef.get() == 0) {
         cir.setReturnValue(
            (class_2680)((class_2680)((class_2680)((class_2680)((class_2680)cir.getReturnValue()).method_11657(field_10905, true))
                     .method_11657(field_10904, true))
                  .method_11657(field_10903, true))
               .method_11657(field_10907, true)
         );
      }
   }
}
