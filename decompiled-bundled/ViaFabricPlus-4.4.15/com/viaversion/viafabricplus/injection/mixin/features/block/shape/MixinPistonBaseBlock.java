package com.viaversion.viafabricplus.injection.mixin.features.block.shape;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import java.util.Map;
import net.minecraft.class_1922;
import net.minecraft.class_2318;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2665;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_4970.class_2251;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2665.class)
public abstract class MixinPistonBaseBlock extends class_2318 {
   @Shadow
   @Final
   private static Map<class_2350, class_265> field_55824;

   protected MixinPistonBaseBlock(class_2251 settings) {
      super(settings);
   }

   @Inject(method = "method_9530", at = @At("HEAD"), cancellable = true)
   private void changeOutlineShape(class_2680 state, class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_1)) {
         cir.setReturnValue(class_259.method_1077());
      }
   }

   public class_265 method_9571(class_2680 state) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_1)) {
         return state.method_11654(class_2665.field_12191) ? field_55824.get(state.method_11654(field_10927)) : class_259.method_1077();
      } else {
         return super.method_9571(state);
      }
   }
}
