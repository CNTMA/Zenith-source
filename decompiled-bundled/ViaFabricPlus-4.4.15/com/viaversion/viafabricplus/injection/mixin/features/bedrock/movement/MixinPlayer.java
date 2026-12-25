package com.viaversion.viafabricplus.injection.mixin.features.bedrock.movement;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_1299;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1657.class)
public abstract class MixinPlayer extends com.viaversion.viafabricplus.injection.mixin.features.movement.liquid.MixinLivingEntity {
   @Unique
   private int viaFabricPlus$ticksSinceSwimming;

   public MixinPlayer(class_1299<?> type, class_1937 world) {
      super(type, world);
   }

   @Redirect(method = "method_6091", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_2338;method_49637(DDD)Lnet/minecraft/class_2338;"))
   private class_2338 modifyWaterAbovePosition(double x, double y, double z) {
      return ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)
         ? class_2338.method_49637(x, y - 0.9, z)
         : class_2338.method_49637(x, y, z);
   }

   @WrapWithCondition(
      method = "method_6091",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_18799(Lnet/minecraft/class_243;)V", ordinal = 0)
   )
   private boolean preventSwimmingMotionWhenJumping(class_1657 instance, class_243 vec3d) {
      return !ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) || !instance.method_70673();
   }

   @Inject(method = "method_6091", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_31549()Lnet/minecraft/class_1656;"))
   private void preventJumpingWhenStartedSwimming(class_243 movementInput, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         if (this.method_5681()) {
            this.viaFabricPlus$ticksSinceSwimming++;
         } else {
            this.viaFabricPlus$ticksSinceSwimming = 0;
         }

         if (this.viaFabricPlus$ticksSinceSwimming > 0 && this.viaFabricPlus$ticksSinceSwimming < 10 && this.method_70673()) {
            this.method_18800(this.method_18798().method_10216(), 0.0, this.method_18798().method_10215());
         }
      }
   }

   @Redirect(method = "method_6091", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_5681()Z"))
   private boolean preventSwimmingResurface(class_1657 instance) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) && instance.method_5681()) {
         double d = this.method_5720().field_1351;
         if (this.method_73183().method_8316(class_2338.method_49637(this.method_23317(), this.method_23318() + 0.4, this.method_23321())).method_15769()
            && d > 0.0
            && d < 0.55) {
            instance.method_18800(instance.method_18798().method_10216(), 0.0, instance.method_18798().method_10215());
            return false;
         } else {
            return true;
         }
      } else {
         return instance.method_5681();
      }
   }

   @Redirect(method = "method_6091", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_18799(Lnet/minecraft/class_243;)V", ordinal = 1))
   private void removeFlySlipperiness(class_1657 instance, class_243 vec3d, @Local(argsOnly = true) class_243 movementInput) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) && movementInput.method_37268() == 0.0) {
         instance.method_18799(new class_243(0.0, vec3d.field_1351, 0.0));
      } else {
         instance.method_18799(vec3d);
      }
   }
}
