package com.viaversion.viafabricplus.injection.mixin.features.bedrock.block;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2472;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2758;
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

@Mixin(class_2472.class)
public abstract class MixinSeaPickleBlock extends class_2248 {
   @Unique
   private static final class_265 viaFabricPlus$shape_bedrock = class_2248.method_66404(16.0, 0.0, 6.0);
   @Shadow
   @Final
   private static class_265 field_11473;
   @Shadow
   @Final
   private static class_265 field_11470;
   @Shadow
   @Final
   private static class_265 field_11471;
   @Shadow
   @Final
   private static class_265 field_11474;
   @Shadow
   @Final
   public static class_2758 field_11472;

   public MixinSeaPickleBlock(class_2251 settings) {
      super(settings);
   }

   @Inject(method = "method_9530", at = @At("HEAD"), cancellable = true)
   private void changeOutlineShape(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         cir.setReturnValue(viaFabricPlus$shape_bedrock);
      }
   }

   public class_265 method_9549(class_2680 state, class_1922 world, class_2338 pos, class_3726 context) {
      return ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)
         ? class_259.method_1073()
         : super.method_9549(state, world, pos, context);
   }

   public class_265 method_9571(class_2680 state) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         return switch (state.method_11654(field_11472)) {
            case 2 -> field_11470;
            case 3 -> field_11471;
            case 4 -> field_11474;
            default -> field_11473;
         };
      } else {
         return super.method_9571(state);
      }
   }
}
