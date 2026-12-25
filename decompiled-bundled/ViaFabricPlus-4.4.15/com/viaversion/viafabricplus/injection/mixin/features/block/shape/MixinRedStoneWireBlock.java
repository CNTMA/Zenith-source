package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2457;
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

@Mixin(class_2457.class)
public abstract class MixinRedStoneWireBlock extends class_2248 {
   @Unique
   private final class_265 viaFabricPlus$outline_shape_r1_8_x = class_259.method_1081(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0);

   public MixinRedStoneWireBlock(class_2251 properties) {
      super(properties);
   }

   @Inject(method = "method_9530", at = @At("HEAD"), cancellable = true)
   private void changeOutlineShape(
      class_2680 blockState, class_1922 blockGetter, class_2338 blockPos, class_3726 collisionContext, CallbackInfoReturnable<class_265> cir
   ) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         cir.setReturnValue(this.viaFabricPlus$outline_shape_r1_8_x);
      }
   }
}
