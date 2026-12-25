package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_2241;
import net.minecraft.class_2248;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_4970.class_2251;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_2241.class)
public abstract class MixinBaseRailBlock extends class_2248 {
   @Shadow
   @Final
   private static class_265 field_9960;
   @Unique
   private static final class_265 viaFabricPlus$ascending_shape_r1_10_x = class_259.method_1077();
   @Unique
   private static final class_265 viaFabricPlus$ascending_shape_r1_9_x = class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 2.5, 16.0);
   @Unique
   private static final class_265 viaFabricPlus$ascending_shape_r1_8_x = class_2248.method_9541(0.0, 0.0, 0.0, 16.0, 10.0, 16.0);

   public MixinBaseRailBlock(class_2251 settings) {
      super(settings);
   }

   @Redirect(method = "method_9530", at = @At(value = "FIELD", target = "Lnet/minecraft/class_2241;field_9960:Lnet/minecraft/class_265;"))
   private class_265 changeOutlineShape() {
      if (ProtocolTranslator.getTargetVersion().equalTo(ProtocolVersion.v1_10)) {
         return viaFabricPlus$ascending_shape_r1_10_x;
      } else if (ProtocolTranslator.getTargetVersion().betweenInclusive(ProtocolVersion.v1_9, ProtocolVersion.v1_9_3)) {
         return viaFabricPlus$ascending_shape_r1_9_x;
      } else {
         return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) ? viaFabricPlus$ascending_shape_r1_8_x : field_9960;
      }
   }
}
