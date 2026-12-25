package com.viaversion.viafabricplus.injection.mixin.features.bedrock.block;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2746;
import net.minecraft.class_3726;
import net.minecraft.class_3749;
import net.minecraft.class_4970.class_2251;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_3749.class)
public abstract class MixinLanternBlock extends class_2248 {
   @Unique
   private static final class_265 viaFabricPlus$shape_bedrock = class_259.method_1081(0.3125, 0.0, 0.3125, 0.6875, 0.5, 0.6875);
   @Unique
   private static final class_265 viaFabricPlus$shape_hanging_bedrock = class_259.method_1081(0.3125, 0.125, 0.3125, 0.6875, 0.625, 0.6875);
   @Shadow
   @Final
   public static class_2746 field_16545;
   @Shadow
   @Final
   private static class_265 field_16546;
   @Shadow
   @Final
   private static class_265 field_16544;

   public MixinLanternBlock(class_2251 settings) {
      super(settings);
   }

   @Inject(method = "method_9530", at = @At("RETURN"), cancellable = true)
   private void modifyCollisionShape(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         cir.setReturnValue(state.method_11654(field_16545) ? viaFabricPlus$shape_hanging_bedrock : viaFabricPlus$shape_bedrock);
      }
   }

   public class_265 method_9571(class_2680 state) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         return state.method_11654(field_16545) ? field_16544 : field_16546;
      } else {
         return super.method_9571(state);
      }
   }
}
