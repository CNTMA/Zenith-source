package com.viaversion.viafabricplus.injection.mixin.features.bedrock.movement;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2244;
import net.minecraft.class_243;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_2244.class)
public abstract class MixinBedBlock {
   @Inject(method = "method_21838", at = @At("HEAD"), cancellable = true)
   private void collisionChanges(class_1297 entity, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         ci.cancel();
         class_243 velocity = entity.method_18798();
         if (velocity.field_1351 < 0.0) {
            double d = entity instanceof class_1309 ? 1.0 : 0.8;
            entity.method_18800(velocity.field_1352, Math.min(-velocity.field_1351 * 0.75 * d, 0.75), velocity.field_1350);
         }
      }
   }
}
