package com.viaversion.viafabricplus.injection.mixin.features.bedrock.block;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_1922;
import net.minecraft.class_2211;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2758;
import net.minecraft.class_3726;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2211.class)
public abstract class MixinBambooStalkBlock {
   @Shadow
   @Final
   public static int field_31004;
   @Shadow
   @Final
   public static class_2758 field_9914;
   @Unique
   private static final class_265 viaFabricPlus$shape_small_bedrock = class_2248.method_9541(8.0, 0.0, 8.0, 10.0, 16.0, 10.0);
   @Unique
   private static final class_265 viaFabricPlus$shape_large_bedrock = class_2248.method_9541(8.0, 0.0, 8.0, 11.0, 16.0, 11.0);

   @Inject(method = {"method_9530", "method_9549"}, at = @At("HEAD"), cancellable = true)
   private void fixBambooShape(class_2680 blockState, class_1922 world, class_2338 blockPos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         class_265 voxelShape = blockState.method_11654(field_9914) == field_31004 ? viaFabricPlus$shape_large_bedrock : viaFabricPlus$shape_small_bedrock;
         cir.setReturnValue(voxelShape.method_64034(blockState.method_26226(blockPos)));
      }
   }
}
