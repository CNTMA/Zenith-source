package com.viaversion.viafabricplus.injection.mixin.features.movement.liquid;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.protocoltranslator.impl.ViaFabricPlusMappingDataLoader;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1922;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2397;
import net.minecraft.class_2480;
import net.minecraft.class_2506;
import net.minecraft.class_2510;
import net.minecraft.class_2533;
import net.minecraft.class_2680;
import net.minecraft.class_3609;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_3609.class)
public abstract class MixinFlowingFluid {
   @Redirect(
      method = "method_15749",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2680;method_26206(Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z"
      )
   )
   private boolean modifyIsSolidBlock(class_2680 instance, class_1922 blockView, class_2338 blockPos, class_2350 direction) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_11_1)) {
         ViaFabricPlusMappingDataLoader.Material material = ViaFabricPlusMappingDataLoader.MATERIALS
            .get(ViaFabricPlusMappingDataLoader.getBlockMaterial(instance.method_26204()));
         return material.solid();
      }

      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2)) {
         class_2248 block = instance.method_26204();
         if (block instanceof class_2480
            || block instanceof class_2397
            || block instanceof class_2533
            || block == class_2246.field_10327
            || block == class_2246.field_10593
            || block == class_2246.field_10033
            || block == class_2246.field_10171
            || block == class_2246.field_10295
            || block == class_2246.field_10174
            || block instanceof class_2506
            || block == class_2246.field_10560
            || block == class_2246.field_10615
            || block == class_2246.field_10379
            || block instanceof class_2510) {
            return false;
         }
      }

      return instance.method_26206(blockView, blockPos, direction);
   }
}
