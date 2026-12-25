package com.viaversion.viafabricplus.injection.mixin.features.bedrock.block;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2289;
import net.minecraft.class_2338;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970.class_2251;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2289.class)
public abstract class MixinConduitBlock extends class_2248 {
   @Unique
   private static final class_265 viaFabricPlus$shape_bedrock = class_259.method_1081(0.25, 0.0, 0.25, 0.75, 0.5, 0.75);
   @Shadow
   @Final
   private static class_265 field_10795;

   public MixinConduitBlock(class_2251 settings) {
      super(settings);
   }

   @Inject(method = "method_9530", at = @At("RETURN"), cancellable = true)
   private void changeOutlineShape(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         cir.setReturnValue(viaFabricPlus$shape_bedrock);
      }
   }

   public class_265 method_9571(class_2680 state) {
      return ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) ? field_10795 : super.method_9571(state);
   }
}
