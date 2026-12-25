package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2237;
import net.minecraft.class_2248;
import net.minecraft.class_2334;
import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970.class_2251;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2334.class)
public abstract class MixinEndPortalBlock extends class_2237 {
   @Unique
   private static final class_265 viaFabricPlus$shape_r1_8_x = class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 1.0, 16.0);
   @Unique
   private static final class_265 viaFabricPlus$shape_r1_16_5 = class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 12.0, 16.0);

   protected MixinEndPortalBlock(class_2251 settings) {
      super(settings);
   }

   @Inject(method = "method_9530", at = @At("HEAD"), cancellable = true)
   private void changeOutlineShape(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         cir.setReturnValue(viaFabricPlus$shape_r1_8_x);
      } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_16_4)) {
         cir.setReturnValue(viaFabricPlus$shape_r1_16_5);
      }
   }
}
