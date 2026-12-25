package com.viaversion.viafabricplus.injection.mixin.features.bedrock.movement;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_6880;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1309.class)
public abstract class MixinLivingEntity {
   @Shadow
   @Nullable
   public abstract class_1293 method_6112(class_6880<class_1291> var1);

   @Redirect(method = "method_26317", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_5624()Z"))
   private boolean changeFluidGravityCondition(class_1309 instance) {
      return ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) ? instance.method_5681() : instance.method_5624();
   }

   @Inject(method = "method_26317", at = @At("HEAD"), cancellable = true)
   private void applyLevitationVelocity(double gravity, boolean movingDown, class_243 velocity, CallbackInfoReturnable<class_243> ci) {
      class_1293 effect = this.method_6112(class_1294.field_5902);
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest) && effect != null) {
         ci.setReturnValue(
            new class_243(velocity.field_1352, velocity.field_1351 + ((effect.method_5578() + 1) * 0.05 - velocity.field_1351) * 0.2, velocity.field_1350)
         );
      }
   }
}
