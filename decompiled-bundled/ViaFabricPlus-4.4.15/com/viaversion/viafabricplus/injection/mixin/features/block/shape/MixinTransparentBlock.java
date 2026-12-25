package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2373;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_8923;
import net.minecraft.class_4970.class_2251;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_8923.class)
public abstract class MixinTransparentBlock extends class_2373 {
   protected MixinTransparentBlock(class_2251 properties) {
      super(properties);
   }

   @Inject(method = "method_26159", at = @At("HEAD"), cancellable = true)
   private void useCollisionVisualShape(
      class_2680 blockState, class_1922 blockGetter, class_2338 blockPos, class_3726 collisionContext, CallbackInfoReturnable<class_265> cir
   ) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2)) {
         cir.setReturnValue(this.method_9549(blockState, blockGetter, blockPos, collisionContext));
      }
   }
}
