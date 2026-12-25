package com.viaversion.viafabricplus.injection.mixin.features.entity.r1_8_boat;

import com.google.common.collect.ImmutableMap.Builder;
import com.viaversion.viafabricplus.features.entity.r1_8_boat.BoatModel1_8;
import net.minecraft.class_5600;
import net.minecraft.class_5601;
import net.minecraft.class_5607;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(class_5600.class)
public abstract class MixinLayerDefinitions {
   @ModifyVariable(method = "method_32073", at = @At(value = "STORE", ordinal = 0), ordinal = 0)
   private static Builder<class_5601, class_5607> addBoatModel(Builder<class_5601, class_5607> builder) {
      return builder.put(BoatModel1_8.MODEL_LAYER, BoatModel1_8.getTexturedModelData());
   }
}
